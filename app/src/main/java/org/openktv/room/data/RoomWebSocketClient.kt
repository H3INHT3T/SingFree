package org.openktv.room.data

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import java.util.concurrent.TimeUnit

/**
 * Clean-room WebSocket room transport supporting both open JSON messages and
 * legacy MI5/MI7 command tags (`-CTRL`, `-LIGHTCTRL`, `-EASYCASHIER`, `-SendOrder`, `-RequestBill`).
 */
class RoomWebSocketClient(
    private val onConnected: () -> Unit,
    private val onMessageJson: (JsonObject) -> Unit,
    private val onDisconnected: (String) -> Unit
) {
    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(4, TimeUnit.SECONDS)
        .readTimeout(0, TimeUnit.MILLISECONDS)
        .pingInterval(15, TimeUnit.SECONDS)
        .build()

    private val json = Json { ignoreUnknownKeys = true }
    private var activeSocket: WebSocket? = null

    fun connect(url: String, roomName: String) {
        disconnect()
        val request = try {
            Request.Builder().url(url.trim()).build()
        } catch (e: IllegalArgumentException) {
            onDisconnected("Invalid WebSocket URL: check ws://host:port format.")
            return
        }

        activeSocket = httpClient.newWebSocket(
            request,
            object : WebSocketListener() {
                override fun onOpen(webSocket: WebSocket, response: Response) {
                    onConnected()
                    sendAction(
                        action = "room_hello",
                        legacyCmd = "-CTRL",
                        payload = mapOf(
                            "device" to "MI7Tablet",
                            "client" to "SingFree-Android/1.0.0",
                            "room" to roomName
                        )
                    )
                }

                override fun onMessage(webSocket: WebSocket, text: String) {
                    runCatching {
                        val parsed = json.parseToJsonElement(text) as? JsonObject
                        if (parsed != null) onMessageJson(parsed)
                    }
                }

                override fun onClosing(webSocket: WebSocket, code: Int, reason: String) {
                    webSocket.close(code, reason)
                    onDisconnected("Server closed connection ($code). Running in offline demo mode.")
                }

                override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                    onDisconnected(
                        "Could not reach $url (${t.message ?: "network unreachable"}). Offline mode stays active."
                    )
                }
            }
        )
    }

    fun sendAction(
        action: String,
        payload: Map<String, String>,
        legacyCmd: String = "-CTRL"
    ) {
        val socket = activeSocket ?: return
        val packet = buildJsonObject {
            put("action", action)
            put("_CMD_2", legacyCmd)
            payload.forEach { (k, v) -> put(k, v) }
        }
        socket.send(packet.toString())
    }

    fun disconnect() {
        activeSocket?.close(1000, "Client switched to offline mode")
        activeSocket = null
    }
}

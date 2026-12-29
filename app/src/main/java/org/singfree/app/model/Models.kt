package org.singfree.app.model

enum class UiLanguage(val shortLabel: String, val fullName: String) {
    ENGLISH("EN", "English"),
    MYANMAR("မြန်မာ", "မြန်မာ"),
    CHINESE("中文", "中文")
}

enum class RoomDestination {
    SONGS,
    ARTISTS,
    MENU,
    LIGHTING,
    ROOM
}

enum class SongLanguage(val badge: String, val nativeLabel: String) {
    ALL("All", "All Scripts"),
    MYANMAR("Myanmar", "မြန်မာ"),
    ENGLISH("English", "English"),
    CHINESE("Chinese", "中文"),
    SHAN("Shan", "ရှမ်း"),
    THAI("Thai", "ไทย"),
    KOREAN("Korean", "한국어"),
    JAPANESE("Japanese", "日本語"),
    KACHIN("Kachin", "Kachin"),
    KAYIN("Kayin", "Kayin"),
    PAO("Pa-O", "Pa-O"),
    RAKHINE("Rakhine", "Rakhine"),
    HINDI("India", "Hindi"),
    VIETNAMESE("Vietnam", "Tiếng Việt")
}

enum class SongCategory {
    ALL,
    POPULAR,
    DUETS,
    THINGYAN,
    ACOUSTIC,
    DISCO_MP3
}

enum class ArtistCategory(val label: String) {
    ALL("All Singers"),
    MALE("Male"),
    FEMALE("Female"),
    DUET_GROUP("Duet & Band"),
    ALBUMS("Albums")
}

enum class VocalChannelMode(val shortTag: String, val fullLabel: String) {
    INSTRUMENTAL("INST", "Instrumental (KTV)"),
    ORIGINAL("ORIG", "Original Vocal"),
    LEFT_CH("L-CH", "Left Audio Channel"),
    RIGHT_CH("R-CH", "Right Audio Channel")
}

data class Song(
    val id: String,
    val code: String,
    val title: String,
    val subtitle: String,
    val artist: String,
    val abbreviation: String,
    val language: SongLanguage,
    val category: SongCategory,
    val durationSec: Int,
    val popularityScore: Int,
    val isDuet: Boolean = false,
    val artistCategory: ArtistCategory = ArtistCategory.MALE
) {
    val wordCount: Int
        get() = title.trim().split(Regex("\\s+")).count { it.isNotBlank() }.coerceAtLeast(1)
}

data class ArtistSummary(
    val name: String,
    val language: SongLanguage,
    val category: ArtistCategory,
    val songCount: Int,
    val sampleTrackTitle: String
)

data class QueuedTrack(
    val queueId: Long,
    val song: Song,
    val isPriority: Boolean = false,
    val requestedBy: String = "Room 07"
)

data class PlayedHistoryEntry(
    val song: Song,
    val playCount: Int
)

enum class EqPreset(
    val labelEn: String,
    val labelMm: String,
    val labelZh: String,
    val bandGainsDb: List<Int>
) {
    STUDIO_FLAT("Studio Flat", "စတူဒီယို", "录音室原声", listOf(0, 0, 0, 0, 0)),
    WARM_VOCAL("Warm Vocal", "အသံနွေး", "温暖人声", listOf(-1, 2, 4, 2, 0)),
    LOUNGE_BASS("Lounge Bass", "ဘေ့စ်မြှင့်", "低音律动", listOf(5, 3, 0, 1, 2)),
    BRIGHT_STAGE("Bright Stage", "စတိတ်အသံ", "清亮舞台", listOf(2, 1, 2, 4, 5))
}

data class PlaybackState(
    val currentSong: Song,
    val isPlaying: Boolean = true,
    val isMuted: Boolean = false,
    val elapsedSec: Int = 98,
    val vocalChannel: VocalChannelMode = VocalChannelMode.INSTRUMENTAL,
    val pitchSemitones: Int = 0,
    val masterVolume: Int = 72,
    val micVolume: Int = 78,
    val eqPreset: EqPreset = EqPreset.WARM_VOCAL,
    val eqBandsDb: List<Int> = EqPreset.WARM_VOCAL.bandGainsDb
) {
    val instrumentalOnly: Boolean
        get() = vocalChannel == VocalChannelMode.INSTRUMENTAL
}

enum class MenuCategory {
    ALL,
    SPECIALS,
    DRINKS,
    SNACKS,
    PLATTERS
}

data class UnitTier(
    val labelEn: String,
    val labelMm: String,
    val labelZh: String,
    val priceMmk: Int
) {
    fun localizedLabel(lang: UiLanguage): String = when (lang) {
        UiLanguage.ENGLISH -> labelEn
        UiLanguage.MYANMAR -> labelMm
        UiLanguage.CHINESE -> labelZh
    }
}

data class MenuItem(
    val id: String,
    val code: String,
    val nameEn: String,
    val nameMm: String,
    val nameZh: String,
    val category: MenuCategory,
    val descriptionEn: String,
    val tiers: List<UnitTier>,
    val isTodaySpecial: Boolean = false,
    val discountPercent: Int = 0
) {
    fun localizedName(lang: UiLanguage): String = when (lang) {
        UiLanguage.ENGLISH -> nameEn
        UiLanguage.MYANMAR -> nameMm
        UiLanguage.CHINESE -> nameZh
    }
}

data class CartLine(
    val item: MenuItem,
    val tierIndex: Int,
    val quantity: Int
) {
    val unitPriceMmk: Int
        get() {
            val base = item.tiers.getOrElse(tierIndex) { item.tiers.first() }.priceMmk
            return if (item.discountPercent > 0) {
                (base * (100 - item.discountPercent)) / 100
            } else {
                base
            }
        }

    val lineTotalMmk: Int
        get() = unitPriceMmk * quantity
}

data class SubmittedOrder(
    val id: String,
    val placedAt: String,
    val lines: List<CartLine>,
    val statusLabel: String
) {
    val totalMmk: Int get() = lines.sumOf { it.lineTotalMmk }
}

enum class LightingPreset(val labelEn: String, val labelMm: String, val labelZh: String, val description: String) {
    STUDIO_CUE("Studio Cue", "စတူဒီယိုမီး", "静谧录音室", "Low-glare warm Spot & White perimeter at 35%"),
    WARM_LOUNGE("Warm Lounge", "အနားယူမီး", "暖调酒廊", "Soft Spot & White wash at 45%, Flash/Laser off"),
    ACOUSTIC_SET("Acoustic Set", "အကူးစတစ်", "不插电现场", "Focused Spot Light at 70% with subtle Disco glow"),
    PARTY_PULSE("Festival Pulse", "ပွဲတော်မီး", "律动派对", "Flash, Laser, and Disco lights active for upbeat sets"),
    SERVICE_BRIGHT("Room Service", "ဝန်ဆောင်မှုမီး", "明亮清洁", "White & Spot lights at 90% for dining and table service")
}

/**
 * Matches the 5 hardware relay/dimmer outputs (`Output_1`..`Output_5`) of the MI7 lighting controller.
 */
data class LightZone(
    val id: String,
    val outputKey: String,
    val nameEn: String,
    val nameMm: String,
    val nameZh: String,
    val isEnabled: Boolean,
    val brightnessPercent: Int
) {
    fun localizedName(lang: UiLanguage): String = when (lang) {
        UiLanguage.ENGLISH -> nameEn
        UiLanguage.MYANMAR -> nameMm
        UiLanguage.CHINESE -> nameZh
    }
}

data class RgbSwatch(
    val id: String,
    val name: String,
    val colorHex: Long
)

enum class ConnectionMode {
    OFFLINE_DEMO,
    CONNECTING,
    CONNECTED,
    ERROR
}

data class ServerConfig(
    val roomName: String = "R-07",
    val endpointUrl: String = "ws://192.168.1.50:8088",
    val videoStreamBaseUrl: String = "",
    val mode: ConnectionMode = ConnectionMode.OFFLINE_DEMO,
    val statusDetail: String = "Offline demo catalog active (local SQLite persistence enabled)"
)

enum class QueuePaneTab {
    UP_NEXT,
    HISTORY_POPULAR
}

data class AppStrings(
    val navSongs: String,
    val navArtists: String,
    val navMenu: String,
    val navLighting: String,
    val navRoom: String,
    val songbookTitle: String,
    val searchPlaceholder: String,
    val savedFilter: String,
    val catPopular: String,
    val catDuets: String,
    val catThingyan: String,
    val catAcoustic: String,
    val catDiscoMp3: String,
    val azWordsFilter: String,
    val colCode: String,
    val colTrackAlbum: String,
    val colArtist: String,
    val upNextTitle: String,
    val historyTabTitle: String,
    val openRoomBill: String,
    val queueAction: String,
    val topAction: String,
    val playingBadge: String,
    val vocalInst: String,
    val vocalOrig: String,
    val skipNext: String,
    val menuTitle: String,
    val menuSearchPlaceholder: String,
    val menuCatAll: String,
    val menuCatSpecials: String,
    val menuCatDrinks: String,
    val menuCatSnacks: String,
    val menuCatPlatters: String,
    val trayTitle: String,
    val submittedOrdersTitle: String,
    val openBalance: String,
    val sendOrder: String,
    val requestBill: String,
    val lightingTitle: String,
    val roomScenesTitle: String,
    val ambientRgbTitle: String,
    val roomSettingsTitle: String,
    val appearanceTitle: String,
    val switchToLight: String,
    val switchToDark: String,
    val dynamicColorLabel: String,
    val savedSongsCardTitle: String,
    val savedSongsFreeSubtitle: String,
    val queueAllSaved: String,
    val clearSaved: String,
    val localDbCardTitle: String,
    val serverCardTitle: String,
    val connectServer: String,
    val offlineDemoMode: String
)

fun stringsFor(lang: UiLanguage): AppStrings = when (lang) {
    UiLanguage.ENGLISH -> AppStrings(
        navSongs = "Songs",
        navArtists = "Artists",
        navMenu = "Service",
        navLighting = "Lights",
        navRoom = "Room",
        songbookTitle = "Songbook",
        searchPlaceholder = "Title, artist, abbr (MRM), or 5-digit code…",
        savedFilter = "Saved",
        catPopular = "Popular",
        catDuets = "Duets",
        catThingyan = "Thingyan",
        catAcoustic = "Acoustic",
        catDiscoMp3 = "Disco / MP3",
        azWordsFilter = "A-Z / Words",
        colCode = "Code",
        colTrackAlbum = "Track & Album",
        colArtist = "Artist",
        upNextTitle = "Up Next",
        historyTabTitle = "History",
        openRoomBill = "Open room bill",
        queueAction = "+ Queue",
        topAction = "Top",
        playingBadge = "Playing",
        vocalInst = "Vocal: INST",
        vocalOrig = "Vocal: ORIG",
        skipNext = "Skip",
        menuTitle = "Food & Drink",
        menuSearchPlaceholder = "Search drinks, snacks, platters, or code…",
        menuCatAll = "All Items",
        menuCatSpecials = "Today's Specials",
        menuCatDrinks = "Drinks & Tea",
        menuCatSnacks = "Lounge Snacks",
        menuCatPlatters = "Sharing Platters",
        trayTitle = "Order Tray & Bill",
        submittedOrdersTitle = "Submitted Room Orders",
        openBalance = "Open balance",
        sendOrder = "Send Order",
        requestBill = "Request Bill",
        lightingTitle = "Room Lighting",
        roomScenesTitle = "Room Scenes",
        ambientRgbTitle = "Ambient RGB Wash",
        roomSettingsTitle = "Room Settings",
        appearanceTitle = "Interface Language & Appearance",
        switchToLight = "Switch to Light Mode",
        switchToDark = "Switch to Dark Room Mode",
        dynamicColorLabel = "Dynamic Color",
        savedSongsCardTitle = "Saved Songs",
        savedSongsFreeSubtitle = "100% free on-device favorites — no account or membership required.",
        queueAllSaved = "Queue All Saved",
        clearSaved = "Clear Saved",
        localDbCardTitle = "Local KTV .db3 / SQLite Song & Menu Catalog",
        serverCardTitle = "Venue Room Server (MI5/MI7 WebSocket)",
        connectServer = "Connect Server",
        offlineDemoMode = "Offline Demo Mode"
    )
    UiLanguage.MYANMAR -> AppStrings(
        navSongs = "သီချင်း",
        navArtists = "အဆိုတော်",
        navMenu = "အစားအသောက်",
        navLighting = "အခန်းမီး",
        navRoom = "အခန်း",
        songbookTitle = "သီချင်းစာအုပ်",
        searchPlaceholder = "သီချင်းအမည်၊ အတိုကောက် သို့မဟုတ် နံပါတ်ရှာရန်…",
        savedFilter = "သိမ်းထားသော",
        catPopular = "လူကြိုက်များ",
        catDuets = "စုံတွဲ",
        catThingyan = "သင်္ကြန်",
        catAcoustic = "အကူးစတစ်",
        catDiscoMp3 = "ဒစ္စကို / MP3",
        azWordsFilter = "A-Z / စာလုံးရေ",
        colCode = "ကုဒ်",
        colTrackAlbum = "သီချင်းနှင့် အယ်လ်ဘမ်",
        colArtist = "အဆိုတော်",
        upNextTitle = "အလှည့်ကျ",
        historyTabTitle = "မှတ်တမ်း",
        openRoomBill = "လက်ရှိအခန်းဘေလ်",
        queueAction = "+ ထည့်မည်",
        topAction = "ဦးစားပေး",
        playingBadge = "ဖွင့်နေသည်",
        vocalInst = "တီးလုံးသီးသန့်",
        vocalOrig = "မူရင်းအသံ",
        skipNext = "ကျော်မည်",
        menuTitle = "အစားအသောက်မီနူး",
        menuSearchPlaceholder = "အစားအသောက် သို့မဟုတ် ကုဒ်ရှာရန်…",
        menuCatAll = "အားလုံး",
        menuCatSpecials = "အထူးဟင်းလျာ",
        menuCatDrinks = "အအေးနှင့် လက်ဖက်ရည်",
        menuCatSnacks = "အဆာပြေမုန့်",
        menuCatPlatters = "အဖွဲ့လိုက်ပွဲကြီး",
        trayTitle = "မှာယူမှုနှင့် ဘေလ်",
        submittedOrdersTitle = "မှာယူပြီးသော အော်ဒါများ",
        openBalance = "ကျသင့်ငွေစုစုပေါင်း",
        sendOrder = "အော်ဒါပို့မည်",
        requestBill = "ဘေလ်တောင်းမည်",
        lightingTitle = "အခန်းမီးထိန်းချုပ်မှု",
        roomScenesTitle = "အခန်းမီးပုံစံများ",
        ambientRgbTitle = "RGB မီးရောင်စုံ",
        roomSettingsTitle = "အခန်းဆက်တင်",
        appearanceTitle = "ဘာသာစကားနှင့် အသွင်အပြင်",
        switchToLight = "အလင်းမုဒ်သို့ ပြောင်းရန်",
        switchToDark = "အမှောင်မုဒ်သို့ ပြောင်းရန်",
        dynamicColorLabel = "Dynamic အရောင်",
        savedSongsCardTitle = "သိမ်းထားသော သီချင်းများ",
        savedSongsFreeSubtitle = "အသင်းဝင် သို့မဟုတ် အကောင့်မလိုဘဲ အခမဲ့သိမ်းဆည်းနိုင်သည်",
        queueAllSaved = "သိမ်းထားသမျှ ထည့်မည်",
        clearSaved = "စာရင်းရှင်းမည်",
        localDbCardTitle = "ပြည်တွင်း .db3 / SQLite သီချင်းနှင့် မီနူး ဒေတာဘေ့စ်",
        serverCardTitle = "အခန်းဆာဗာ ချိတ်ဆက်မှု (MI5/MI7 WebSocket)",
        connectServer = "ဆာဗာချိတ်မည်",
        offlineDemoMode = "အော့ဖ်လိုင်း ဒီမိုမုဒ်"
    )
    UiLanguage.CHINESE -> AppStrings(
        navSongs = "点歌",
        navArtists = "歌手",
        navMenu = "酒水餐饮",
        navLighting = "灯光",
        navRoom = "包厢",
        songbookTitle = "点歌台",
        searchPlaceholder = "歌名、歌手、首字母或5位编号…",
        savedFilter = "已收藏",
        catPopular = "热门金曲",
        catDuets = "情歌对唱",
        catThingyan = "泼水节金曲",
        catAcoustic = "不插电",
        catDiscoMp3 = "舞曲 / MP3",
        azWordsFilter = "A-Z / 字数",
        colCode = "编号",
        colTrackAlbum = "歌曲与专辑",
        colArtist = "歌手",
        upNextTitle = "已点",
        historyTabTitle = "历史热歌",
        openRoomBill = "当前包厢账单",
        queueAction = "+ 点歌",
        topAction = "置顶",
        playingBadge = "播放中",
        vocalInst = "伴奏",
        vocalOrig = "原唱",
        skipNext = "切歌",
        menuTitle = "包厢餐饮",
        menuSearchPlaceholder = "搜索饮品、小食、拼盘或编号…",
        menuCatAll = "全部餐品",
        menuCatSpecials = "今日特惠",
        menuCatDrinks = "特调茶饮",
        menuCatSnacks = "佐酒小食",
        menuCatPlatters = "分享拼盘",
        trayTitle = "点单与账单",
        submittedOrdersTitle = "已提交订单",
        openBalance = "待结金额",
        sendOrder = "提交点单",
        requestBill = "呼叫买单",
        lightingTitle = "包厢灯光调节",
        roomScenesTitle = "灯光场景",
        ambientRgbTitle = "RGB 氛围光色",
        roomSettingsTitle = "包厢设置",
        appearanceTitle = "界面语言与外观",
        switchToLight = "切换浅色模式",
        switchToDark = "切换暗室模式",
        dynamicColorLabel = "系统动态配色",
        savedSongsCardTitle = "本地收藏歌单",
        savedSongsFreeSubtitle = "完全免费本地收藏，无需会员或账号登录。",
        queueAllSaved = "一键点播全部收藏",
        clearSaved = "清空收藏",
        localDbCardTitle = "本地 .db3 / SQLite 曲库与菜单导入",
        serverCardTitle = "包厢服务器连接 (MI5/MI7 WebSocket)",
        connectServer = "连接服务器",
        offlineDemoMode = "离线演示模式"
    )
}

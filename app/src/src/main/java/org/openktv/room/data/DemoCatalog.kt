package org.openktv.room.data

import org.openktv.room.model.ArtistCategory
import org.openktv.room.model.CartLine
import org.openktv.room.model.LightZone
import org.openktv.room.model.MenuCategory
import org.openktv.room.model.MenuItem
import org.openktv.room.model.PlayedHistoryEntry
import org.openktv.room.model.QueuedTrack
import org.openktv.room.model.RgbSwatch
import org.openktv.room.model.Song
import org.openktv.room.model.SongCategory
import org.openktv.room.model.SongLanguage
import org.openktv.room.model.SubmittedOrder
import org.openktv.room.model.UnitTier

/**
 * Clean-room synthetic demonstration dataset for offline/demo operation across
 * Myanmar, English, Chinese, Shan, Thai, Korean, and Japanese KTV catalogs.
 */
object DemoCatalog {

    val songs: List<Song> = listOf(
        Song(
            id = "s-10482",
            code = "10482",
            title = "မန္တလေးညမိုး (Midnight Rain in Mandalay)",
            subtitle = "Studio Acoustic Anthology",
            artist = "Ko Thura",
            abbreviation = "MRM",
            language = SongLanguage.MYANMAR,
            category = SongCategory.POPULAR,
            durationSec = 258,
            popularityScore = 98,
            artistCategory = ArtistCategory.MALE
        ),
        Song(
            id = "s-20914",
            code = "20914",
            title = "City Lights After Hours",
            subtitle = "Velvet Lounge Sessions",
            artist = "Nora Lin",
            abbreviation = "CLAH",
            language = SongLanguage.ENGLISH,
            category = SongCategory.POPULAR,
            durationSec = 234,
            popularityScore = 95,
            artistCategory = ArtistCategory.FEMALE
        ),
        Song(
            id = "s-30519",
            code = "30519",
            title = "ရွှေမြစ်လေပြည် (Golden River Breeze)",
            subtitle = "Thingyan Water Festival Live",
            artist = "Aung Kyaw & May Thu",
            abbreviation = "GRB",
            language = SongLanguage.MYANMAR,
            category = SongCategory.THINGYAN,
            durationSec = 252,
            popularityScore = 94,
            isDuet = true,
            artistCategory = ArtistCategory.DUET_GROUP
        ),
        Song(
            id = "s-40812",
            code = "40812",
            title = "港湾月光 (Moonlight Over Harbour)",
            subtitle = "Late Night Mandopop Classics",
            artist = "Lin Wei",
            abbreviation = "MOH",
            language = SongLanguage.CHINESE,
            category = SongCategory.POPULAR,
            durationSec = 270,
            popularityScore = 92,
            artistCategory = ArtistCategory.MALE
        ),
        Song(
            id = "s-11805",
            code = "11805",
            title = "ညနေခင်းမီးပုံး (Paper Lanterns at Dusk)",
            subtitle = "Unplugged Guitar & Piano",
            artist = "Thiri San",
            abbreviation = "PLD",
            language = SongLanguage.MYANMAR,
            category = SongCategory.ACOUSTIC,
            durationSec = 228,
            popularityScore = 90,
            artistCategory = ArtistCategory.FEMALE
        ),
        Song(
            id = "s-51204",
            code = "51204",
            title = "တောင်ကြီးချယ်ရီ (Cherry Hills of Shan)",
            subtitle = "Shan Highland Acoustic",
            artist = "Sai Hein",
            abbreviation = "CHS",
            language = SongLanguage.SHAN,
            category = SongCategory.ACOUSTIC,
            durationSec = 237,
            popularityScore = 91,
            artistCategory = ArtistCategory.MALE
        ),
        Song(
            id = "s-22410",
            code = "22410",
            title = "Two Voices on the Balcony",
            subtitle = "Modern Acoustic Duets",
            artist = "Nora Lin & Daniel Cho",
            abbreviation = "TVOB",
            language = SongLanguage.ENGLISH,
            category = SongCategory.DUETS,
            durationSec = 241,
            popularityScore = 88,
            isDuet = true,
            artistCategory = ArtistCategory.DUET_GROUP
        ),
        Song(
            id = "s-41906",
            code = "41906",
            title = "星夜列车 (Starlight Express)",
            subtitle = "Synth & Disco Room Mix",
            artist = "Chen Yu",
            abbreviation = "SE",
            language = SongLanguage.CHINESE,
            category = SongCategory.DISCO_MP3,
            durationSec = 216,
            popularityScore = 87,
            artistCategory = ArtistCategory.FEMALE
        ),
        Song(
            id = "s-13209",
            code = "13209",
            title = "ပိတောက်ပွင့်ချိန် (Padauk Blossom Season)",
            subtitle = "Classic Thingyan Chorus",
            artist = "Mandalay Ensemble",
            abbreviation = "PBS",
            language = SongLanguage.MYANMAR,
            category = SongCategory.THINGYAN,
            durationSec = 246,
            popularityScore = 93,
            isDuet = true,
            artistCategory = ArtistCategory.DUET_GROUP
        ),
        Song(
            id = "s-60318",
            code = "60318",
            title = "서울의 밤바람 (Seoul Night Breeze)",
            subtitle = "K-Ballad Studio Session",
            artist = "Min Seo",
            abbreviation = "SNB",
            language = SongLanguage.KOREAN,
            category = SongCategory.POPULAR,
            durationSec = 244,
            popularityScore = 86,
            artistCategory = ArtistCategory.FEMALE
        ),
        Song(
            id = "s-70411",
            code = "70411",
            title = "ลมหนาวเชียงใหม่ (Chiang Mai Breeze)",
            subtitle = "Thai Indie Acoustic",
            artist = "Nattapong",
            abbreviation = "CMB",
            language = SongLanguage.THAI,
            category = SongCategory.ACOUSTIC,
            durationSec = 232,
            popularityScore = 84,
            artistCategory = ArtistCategory.MALE
        ),
        Song(
            id = "s-80522",
            code = "80522",
            title = "夜明けの街角 (Daybreak Street Corner)",
            subtitle = "City Pop Night Drive",
            artist = "Haruka Sato",
            abbreviation = "DSC",
            language = SongLanguage.JAPANESE,
            category = SongCategory.DISCO_MP3,
            durationSec = 249,
            popularityScore = 85,
            artistCategory = ArtistCategory.FEMALE
        ),
        Song(
            id = "s-24108",
            code = "24108",
            title = "Glass & Neon Boulevard",
            subtitle = "Midnight Tempo Mix",
            artist = "Studio Horizon",
            abbreviation = "GNB",
            language = SongLanguage.ENGLISH,
            category = SongCategory.DISCO_MP3,
            durationSec = 205,
            popularityScore = 83,
            artistCategory = ArtistCategory.DUET_GROUP
        ),
        Song(
            id = "s-43315",
            code = "43315",
            title = "微风与茶馆 (Breeze at the Teahouse)",
            subtitle = "Duet Ballad Series",
            artist = "Lin Wei & Su Qing",
            abbreviation = "BATT",
            language = SongLanguage.CHINESE,
            category = SongCategory.DUETS,
            durationSec = 264,
            popularityScore = 86,
            isDuet = true,
            artistCategory = ArtistCategory.DUET_GROUP
        )
    )

    val initialQueue: List<QueuedTrack> = listOf(
        QueuedTrack(queueId = 1L, song = songs[1], isPriority = true, requestedBy = "Guest · Priority"),
        QueuedTrack(queueId = 2L, song = songs[2], isPriority = false, requestedBy = "Room 07"),
        QueuedTrack(queueId = 3L, song = songs[4], isPriority = false, requestedBy = "Room 07")
    )

    val initialHistory: List<PlayedHistoryEntry> = listOf(
        PlayedHistoryEntry(song = songs[0], playCount = 4),
        PlayedHistoryEntry(song = songs[3], playCount = 3),
        PlayedHistoryEntry(song = songs[8], playCount = 2)
    )

    val menuItems: List<MenuItem> = listOf(
        MenuItem(
            id = "m-101",
            code = "F101",
            nameEn = "Shan Pomelo & Mint Cooler",
            nameMm = "ရှမ်းကျွဲကောသီးနှင့် ပူဒီနာဖျော်ရည်",
            nameZh = "掸邦柚子薄荷特饮",
            category = MenuCategory.DRINKS,
            descriptionEn = "Fresh pressed pomelo, lime, crushed mint, sparkling soda",
            tiers = listOf(
                UnitTier("Glass", "တစ်ခွက်", "单杯", 6500),
                UnitTier("Carafe (1L)", "တစ်ကရား", "一壶 (1L)", 16000),
                UnitTier("Tower (2.5L)", "တာဝါကြီး", "派对塔 (2.5L)", 34000)
            ),
            isTodaySpecial = true,
            discountPercent = 10
        ),
        MenuItem(
            id = "m-102",
            code = "F102",
            nameEn = "Crispy Tea Leaf & Peanut Crisps",
            nameMm = "လက်ဖက်သုပ်နှင့် မြေပဲကြော်ပွဲ",
            nameZh = "缅甸茶叶沙拉佐香脆花生",
            category = MenuCategory.SNACKS,
            descriptionEn = "House fermented highland tea leaves, roasted garlic, sesame, lime",
            tiers = listOf(
                UnitTier("Regular", "ပုံမှန်ပွဲ", "标准份", 8500),
                UnitTier("Sharing Platter", "အဖွဲ့လိုက်ပွဲ", "分享大份", 14500)
            ),
            isTodaySpecial = true
        ),
        MenuItem(
            id = "m-103",
            code = "F103",
            nameEn = "Charcoal Skewered Chicken Satay",
            nameMm = "ကြက်သားကင် စတေးချောင်း",
            nameZh = "炭烤沙爹鸡肉串",
            category = MenuCategory.PLATTERS,
            descriptionEn = "Lemongrass glaze, toasted peanut dip, pickled cucumber",
            tiers = listOf(
                UnitTier("6 Skewers", "၆ ချောင်း", "6串", 12000),
                UnitTier("12 Skewers", "၁၂ ချောင်း", "12串", 22000),
                UnitTier("24 Party Tray", "၂၄ ချောင်းဗန်း", "24串派对盘", 40000)
            )
        ),
        MenuItem(
            id = "m-104",
            code = "F104",
            nameEn = "Cold-Brew Jasmine Oolong Pitcher",
            nameMm = "စံပယ်အူလုံ လက်ဖက်ရည်အေး",
            nameZh = "冷萃茉莉乌龙茶壶",
            category = MenuCategory.DRINKS,
            descriptionEn = "Unsweetened or light honey syrup on the side, throat-soothing",
            tiers = listOf(
                UnitTier("Cup", "တစ်ခွက်", "单杯", 5000),
                UnitTier("Pitcher", "တစ်အိုး", "整壶", 13000)
            )
        ),
        MenuItem(
            id = "m-105",
            code = "F105",
            nameEn = "Truffle Sea-Salt Shoestring Fries",
            nameMm = "အာလူးချောင်းကြော်",
            nameZh = "海盐松露细薯条",
            category = MenuCategory.SNACKS,
            descriptionEn = "Crisp hand-cut fries, black pepper aioli",
            tiers = listOf(
                UnitTier("Basket", "တစ်ခြင်း", "单篮", 9000),
                UnitTier("Double Basket", "နှစ်ဆပွဲ", "双倍大篮", 16000)
            )
        ),
        MenuItem(
            id = "m-106",
            code = "F106",
            nameEn = "Seasonal Tropical Fruit Board",
            nameMm = "ရာသီပေါ် သစ်သီးစုံပွဲ",
            nameZh = "时令鲜果拼盘",
            category = MenuCategory.PLATTERS,
            descriptionEn = "Chilled mango, dragonfruit, watermelon, pomelo, plum salt",
            tiers = listOf(
                UnitTier("Medium (2-4)", "အလတ်ပွဲ", "中份 (2-4人)", 15000),
                UnitTier("Room Platter (6+)", "အခန်းပွဲကြီး", "包厢大盘", 25000)
            ),
            isTodaySpecial = true
        )
    )

    val initialOrders: List<SubmittedOrder> = listOf(
        SubmittedOrder(
            id = "ORD-071",
            placedAt = "20:05",
            lines = listOf(
                CartLine(item = menuItems[3], tierIndex = 1, quantity = 1),
                CartLine(item = menuItems[1], tierIndex = 1, quantity = 1)
            ),
            statusLabel = "Served"
        )
    )

    // Exact 5 MI7 hardware lighting outputs: Output_1..Output_5
    val initialLightZones: List<LightZone> = listOf(
        LightZone("z-spot", "Output_4", "Spot Light (Output 4)", "စပေါ့မီး (၄)", "射灯 (通道4)", isEnabled = true, brightnessPercent = 45),
        LightZone("z-white", "Output_5", "White Light (Output 5)", "အဖြူရောင်မီး (၅)", "白光照明 (通道5)", isEnabled = true, brightnessPercent = 35),
        LightZone("z-disco", "Output_3", "Disco Light (Output 3)", "ဒစ္စကိုမီး (၃)", "迪斯科灯 (通道3)", isEnabled = false, brightnessPercent = 0),
        LightZone("z-laser", "Output_2", "Laser Light (Output 2)", "လေဆာမီး (၂)", "激光灯 (通道2)", isEnabled = false, brightnessPercent = 0),
        LightZone("z-flash", "Output_1", "Flash Light (Output 1)", "ဖလက်ရှ်မီး (၁)", "频闪灯 (通道1)", isEnabled = false, brightnessPercent = 0)
    )

    val rgbSwatches: List<RgbSwatch> = listOf(
        RgbSwatch("jade", "Studio Jade", 0xFF2DD4BF),
        RgbSwatch("amber", "Warm Tungsten", 0xFFF59E0B),
        RgbSwatch("coral", "Sunset Coral", 0xFFFB7185),
        RgbSwatch("indigo", "Midnight Indigo", 0xFF818CF8),
        RgbSwatch("ice", "Cool Daylight", 0xFF7DD3FC),
        RgbSwatch("mint", "Soft Sage", 0xFF6EE7B7)
    )
}

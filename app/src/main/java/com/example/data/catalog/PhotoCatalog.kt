package com.example.data.catalog

import com.example.data.model.PhotoCategory
import com.example.data.model.PhotoItem

object PhotoCatalog {

    val items: List<PhotoItem> = listOf(
        // NATURE (7)
        PhotoItem(
            id = "nat_01",
            title = "Emerald Waterfall Cliff",
            category = PhotoCategory.NATURE,
            unsplashPhotoId = "photo-1439066615861-d1af74d74000",
            aspectRatio = 0.68f,
            author = "@arif_clicks",
            tags = listOf("nature", "waterfall", "cliff", "ocean", "landscape"),
            baseDownloads = 2480
        ),
        PhotoItem(
            id = "nat_02",
            title = "Yosemite Alpine Lake",
            category = PhotoCategory.NATURE,
            unsplashPhotoId = "photo-1506744038136-46273834b3fb",
            aspectRatio = 0.78f,
            author = "@tanvir_lens",
            tags = listOf("nature", "lake", "mountain", "reflection", "valley"),
            baseDownloads = 3190
        ),
        PhotoItem(
            id = "nat_03",
            title = "Pine Forest Highway",
            category = PhotoCategory.NATURE,
            unsplashPhotoId = "photo-1500530855697-b586d89ba3ee",
            aspectRatio = 1.12f,
            author = "@sadia_frames",
            tags = listOf("nature", "forest", "road", "trees", "adventure"),
            baseDownloads = 1840
        ),
        PhotoItem(
            id = "nat_04",
            title = "Misty Peak Sunrise",
            category = PhotoCategory.NATURE,
            unsplashPhotoId = "photo-1493246507139-91e8fad9978e",
            aspectRatio = 0.66f,
            author = "@rafiq_outdoor",
            tags = listOf("nature", "mountain", "sunrise", "mist", "peaks"),
            baseDownloads = 2760
        ),
        PhotoItem(
            id = "nat_05",
            title = "Sunlit Woodland Canopy",
            category = PhotoCategory.NATURE,
            unsplashPhotoId = "photo-1441974231531-c6227db76b6e",
            aspectRatio = 0.80f,
            author = "@mehedi_art",
            tags = listOf("nature", "forest", "sunlight", "green", "woods"),
            baseDownloads = 2950
        ),
        PhotoItem(
            id = "nat_06",
            title = "Tropical Sunset Shore",
            category = PhotoCategory.NATURE,
            unsplashPhotoId = "photo-1507525428034-b723cf961d3e",
            aspectRatio = 0.74f,
            author = "@farhan_visuals",
            tags = listOf("nature", "beach", "ocean", "sunset", "waves"),
            baseDownloads = 3420
        ),
        PhotoItem(
            id = "nat_07",
            title = "Spring Cherry Blossoms",
            category = PhotoCategory.NATURE,
            unsplashPhotoId = "photo-1522383225653-ed111181a951",
            aspectRatio = 0.88f,
            author = "@lamia_shoots",
            tags = listOf("nature", "cherry blossom", "flowers", "pink", "spring"),
            baseDownloads = 2640
        ),

        // BIKE (7)
        PhotoItem(
            id = "bike_01",
            title = "Classic Custom Scrambler",
            category = PhotoCategory.BIKE,
            unsplashPhotoId = "photo-1558981403-c5f9899a28bc",
            aspectRatio = 0.68f,
            author = "@rider_dhaka",
            tags = listOf("bike", "motorcycle", "custom", "scrambler", "road"),
            baseDownloads = 4120
        ),
        PhotoItem(
            id = "bike_02",
            title = "Crimson Sportbike Close-Up",
            category = PhotoCategory.BIKE,
            unsplashPhotoId = "photo-1568772585407-9361f9bf3a87",
            aspectRatio = 0.84f,
            author = "@motocraft_bd",
            tags = listOf("bike", "motorcycle", "sportbike", "ducati", "racing"),
            baseDownloads = 3840
        ),
        PhotoItem(
            id = "bike_03",
            title = "Mountain Road Cruiser",
            category = PhotoCategory.BIKE,
            unsplashPhotoId = "photo-1558980664-3a031cf67ea8",
            aspectRatio = 0.65f,
            author = "@trail_nomad",
            tags = listOf("bike", "motorcycle", "touring", "mountain", "ride"),
            baseDownloads = 2590
        ),
        PhotoItem(
            id = "bike_04",
            title = "Midnight Street Motorcycle",
            category = PhotoCategory.BIKE,
            unsplashPhotoId = "photo-1558981359-219d6364c9c8",
            aspectRatio = 0.96f,
            author = "@apex_garage",
            tags = listOf("bike", "motorcycle", "night", "urban", "street"),
            baseDownloads = 3580
        ),
        PhotoItem(
            id = "bike_05",
            title = "Open Highway Chopper",
            category = PhotoCategory.BIKE,
            unsplashPhotoId = "photo-1558981806-ec527fa84c39",
            aspectRatio = 0.74f,
            author = "@cox_riders",
            tags = listOf("bike", "motorcycle", "cruiser", "highway", "harley"),
            baseDownloads = 2210
        ),
        PhotoItem(
            id = "bike_06",
            title = "Track Day Superbike",
            category = PhotoCategory.BIKE,
            unsplashPhotoId = "photo-1609630875171-b1321377ee65",
            aspectRatio = 0.70f,
            author = "@speed_studio",
            tags = listOf("bike", "motorcycle", "superbike", "track", "speed"),
            baseDownloads = 3140
        ),
        PhotoItem(
            id = "bike_07",
            title = "Red Racing Motorcycle",
            category = PhotoCategory.BIKE,
            unsplashPhotoId = "photo-1591637333184-19aa84b3e01f",
            aspectRatio = 0.80f,
            author = "@turbo_bd",
            tags = listOf("bike", "motorcycle", "red", "sport", "kawasaki"),
            baseDownloads = 2890
        ),

        // CAR (7)
        PhotoItem(
            id = "car_01",
            title = "Black Porsche Dusk Drive",
            category = PhotoCategory.CAR,
            unsplashPhotoId = "photo-1503376780353-7e6692767b70",
            aspectRatio = 0.70f,
            author = "@jdm_vault",
            tags = listOf("car", "porsche", "black", "sports", "luxury"),
            baseDownloads = 5130
        ),
        PhotoItem(
            id = "car_02",
            title = "Silver Muscle Coupe",
            category = PhotoCategory.CAR,
            unsplashPhotoId = "photo-1492144534655-ae79c964c9d7",
            aspectRatio = 0.88f,
            author = "@exotic_motors",
            tags = listOf("car", "muscle", "coupe", "garage", "silver"),
            baseDownloads = 4680
        ),
        PhotoItem(
            id = "car_03",
            title = "Amber Forest Supercar",
            category = PhotoCategory.CAR,
            unsplashPhotoId = "photo-1511919884226-fd3cad34687c",
            aspectRatio = 1.08f,
            author = "@retro_wheels",
            tags = listOf("car", "supercar", "yellow", "exotic", "speed"),
            baseDownloads = 3390
        ),
        PhotoItem(
            id = "car_04",
            title = "White Hypercar Frontline",
            category = PhotoCategory.CAR,
            unsplashPhotoId = "photo-1544636331-e26879cd4d9b",
            aspectRatio = 0.66f,
            author = "@dark_garage",
            tags = listOf("car", "hypercar", "white", "city", "supercar"),
            baseDownloads = 3820
        ),
        PhotoItem(
            id = "car_05",
            title = "Rosso Ferrari Sports Car",
            category = PhotoCategory.CAR,
            unsplashPhotoId = "photo-1583121274602-3e2820c69888",
            aspectRatio = 0.76f,
            author = "@touring_club",
            tags = listOf("car", "ferrari", "red", "supercar", "italian"),
            baseDownloads = 5490
        ),
        PhotoItem(
            id = "car_06",
            title = "BMW M4 Performance Coupe",
            category = PhotoCategory.CAR,
            unsplashPhotoId = "photo-1555215695-3004980ad54e",
            aspectRatio = 0.82f,
            author = "@bimmer_bd",
            tags = listOf("car", "bmw", "coupe", "sport", "luxury"),
            baseDownloads = 4110
        ),
        PhotoItem(
            id = "car_07",
            title = "Mercedes AMG Luxury GT",
            category = PhotoCategory.CAR,
            unsplashPhotoId = "photo-1618843479313-40f8afb4b4d8",
            aspectRatio = 0.74f,
            author = "@auto_atelier",
            tags = listOf("car", "mercedes", "amg", "luxury", "gt"),
            baseDownloads = 3740
        ),

        // ISLAMIC (6)
        PhotoItem(
            id = "isl_01",
            title = "Ornate Mosque Lanterns",
            category = PhotoCategory.ISLAMIC,
            unsplashPhotoId = "photo-1758573795557-24dd2ad652de",
            aspectRatio = 0.65f,
            author = "@noor_gallery",
            tags = listOf("islamic", "mosque", "lantern", "interior", "architecture"),
            baseDownloads = 6420
        ),
        PhotoItem(
            id = "isl_02",
            title = "Grand Mosque Domes",
            category = PhotoCategory.ISLAMIC,
            unsplashPhotoId = "photo-1564104279-111197825227",
            aspectRatio = 0.76f,
            author = "@iman_frames",
            tags = listOf("islamic", "mosque", "ramadan", "dome", "eid"),
            baseDownloads = 5390
        ),
        PhotoItem(
            id = "isl_03",
            title = "Sacred Prayer Sanctuary",
            category = PhotoCategory.ISLAMIC,
            unsplashPhotoId = "photo-1584551246679-0daf3d275d0f",
            aspectRatio = 0.84f,
            author = "@andalus_art",
            tags = listOf("islamic", "mosque", "prayer", "arch", "peace"),
            baseDownloads = 4810
        ),
        PhotoItem(
            id = "isl_04",
            title = "Madinah Twilight Courtyard",
            category = PhotoCategory.ISLAMIC,
            unsplashPhotoId = "photo-1591604129939-f1efa4d9f7fa",
            aspectRatio = 0.70f,
            author = "@khat_studio",
            tags = listOf("islamic", "mosque", "madinah", "umrah", "twilight"),
            baseDownloads = 6910
        ),
        PhotoItem(
            id = "isl_05",
            title = "Masjid al-Haram Serenity",
            category = PhotoCategory.ISLAMIC,
            unsplashPhotoId = "photo-1564769625905-50e93615e769",
            aspectRatio = 0.62f,
            author = "@salam_visuals",
            tags = listOf("islamic", "mosque", "makkah", "kaaba", "spiritual"),
            baseDownloads = 7520
        ),
        PhotoItem(
            id = "isl_06",
            title = "Quran & Mosque Heritage",
            category = PhotoCategory.ISLAMIC,
            unsplashPhotoId = "photo-1542816417-0983c9c9ad53",
            aspectRatio = 0.88f,
            author = "@fajr_lens",
            tags = listOf("islamic", "mosque", "quran", "jummah", "morning"),
            baseDownloads = 5280
        ),

        // ANIME (7)
        PhotoItem(
            id = "ani_01",
            title = "Anime Neon Fantasy",
            category = PhotoCategory.ANIME,
            unsplashPhotoId = "photo-1578632767115-351597cf2477",
            aspectRatio = 0.66f,
            author = "@otaku_canvas",
            tags = listOf("anime", "fantasy", "neon", "art", "aesthetic"),
            baseDownloads = 5840
        ),
        PhotoItem(
            id = "ani_02",
            title = "Manga Otaku World",
            category = PhotoCategory.ANIME,
            unsplashPhotoId = "photo-1607604276583-eef5d076aa5f",
            aspectRatio = 0.78f,
            author = "@kawaii_ink",
            tags = listOf("anime", "manga", "japan", "aesthetic", "art"),
            baseDownloads = 4920
        ),
        PhotoItem(
            id = "ani_03",
            title = "Tokyo Cyberpunk Alley",
            category = PhotoCategory.ANIME,
            unsplashPhotoId = "photo-1503899036084-c55cdd92da26",
            aspectRatio = 0.64f,
            author = "@manga_forge",
            tags = listOf("anime", "tokyo", "neon", "cyberpunk", "night"),
            baseDownloads = 6150
        ),
        PhotoItem(
            id = "ani_04",
            title = "Shibuya Night Lights",
            category = PhotoCategory.ANIME,
            unsplashPhotoId = "photo-1542051841857-5f90071e7989",
            aspectRatio = 0.86f,
            author = "@senpai_art",
            tags = listOf("anime", "shibuya", "tokyo", "neon", "city"),
            baseDownloads = 4740
        ),
        PhotoItem(
            id = "ani_05",
            title = "Shinjuku Neon Rain",
            category = PhotoCategory.ANIME,
            unsplashPhotoId = "photo-1540959733332-eab4deabeeaf",
            aspectRatio = 0.96f,
            author = "@lofi_frames",
            tags = listOf("anime", "shinjuku", "japan", "neon", "night"),
            baseDownloads = 4390
        ),
        PhotoItem(
            id = "ani_06",
            title = "Tokyo Tower Skyline",
            category = PhotoCategory.ANIME,
            unsplashPhotoId = "photo-1536098561742-ca998e48cbcc",
            aspectRatio = 0.72f,
            author = "@studio_zero",
            tags = listOf("anime", "tokyo", "tower", "skyline", "japan"),
            baseDownloads = 3890
        ),
        PhotoItem(
            id = "ani_07",
            title = "Crimson Ronin Chronicles",
            category = PhotoCategory.ANIME,
            unsplashPhotoId = "photo-1580477667995-2b94f01c9516",
            aspectRatio = 0.70f,
            author = "@akira_studio",
            tags = listOf("anime", "samurai", "japan", "red", "artwork"),
            baseDownloads = 4460
        ),

        // LOVE (7)
        PhotoItem(
            id = "lov_01",
            title = "Golden Hour Embrace",
            category = PhotoCategory.LOVE,
            unsplashPhotoId = "photo-1516589178581-6cd7833ae3b2",
            aspectRatio = 0.70f,
            author = "@dil_frames",
            tags = listOf("love", "couple", "sunset", "romance", "warm"),
            baseDownloads = 4520
        ),
        PhotoItem(
            id = "lov_02",
            title = "Timeless Love Celebration",
            category = PhotoCategory.LOVE,
            unsplashPhotoId = "photo-1519741497674-611481863552",
            aspectRatio = 0.82f,
            author = "@flora_poetics",
            tags = listOf("love", "wedding", "couple", "flowers", "romantic"),
            baseDownloads = 3980
        ),
        PhotoItem(
            id = "lov_03",
            title = "Promise of Forever",
            category = PhotoCategory.LOVE,
            unsplashPhotoId = "photo-1515934751635-c81c6bc9a2d8",
            aspectRatio = 0.68f,
            author = "@monsoon_stories",
            tags = listOf("love", "couple", "ring", "romantic", "aesthetic"),
            baseDownloads = 3610
        ),
        PhotoItem(
            id = "lov_04",
            title = "Connected Hearts Walk",
            category = PhotoCategory.LOVE,
            unsplashPhotoId = "photo-1522673607200-164d1b6ce486",
            aspectRatio = 0.94f,
            author = "@tania_studio",
            tags = listOf("love", "couple", "outdoor", "romance", "sunset"),
            baseDownloads = 3240
        ),
        PhotoItem(
            id = "lov_05",
            title = "Sweet Forever Moments",
            category = PhotoCategory.LOVE,
            unsplashPhotoId = "photo-1511285560929-80b456fea0bc",
            aspectRatio = 0.75f,
            author = "@paper_bloom",
            tags = listOf("love", "romance", "couple", "celebration", "sweet"),
            baseDownloads = 3350
        ),
        PhotoItem(
            id = "lov_06",
            title = "Valentine Heart Glow",
            category = PhotoCategory.LOVE,
            unsplashPhotoId = "photo-1518199266791-5375a83190b7",
            aspectRatio = 0.66f,
            author = "@ocean_vows",
            tags = listOf("love", "valentine", "heart", "romantic", "red"),
            baseDownloads = 4170
        ),
        PhotoItem(
            id = "lov_07",
            title = "Blooming Rose Petals",
            category = PhotoCategory.LOVE,
            unsplashPhotoId = "photo-1490750967868-88aa4486c946",
            aspectRatio = 0.86f,
            author = "@petal_verse",
            tags = listOf("love", "flowers", "roses", "pink", "romantic"),
            baseDownloads = 3790
        ),

        // DP (7)
        PhotoItem(
            id = "dp_01",
            title = "Minimalist Studio Portrait",
            category = PhotoCategory.DP,
            unsplashPhotoId = "photo-1633332755192-727a05c4013d",
            aspectRatio = 1.0f,
            author = "@aura_avatars",
            tags = listOf("dp", "profile", "portrait", "avatar", "clean"),
            baseDownloads = 6890
        ),
        PhotoItem(
            id = "dp_02",
            title = "Aesthetic Soft Portrait",
            category = PhotoCategory.DP,
            unsplashPhotoId = "photo-1534528741775-53994a69daeb",
            aspectRatio = 0.90f,
            author = "@noir_dp",
            tags = listOf("dp", "portrait", "aesthetic", "face", "profile"),
            baseDownloads = 5910
        ),
        PhotoItem(
            id = "dp_03",
            title = "Warm Sunlit Smile",
            category = PhotoCategory.DP,
            unsplashPhotoId = "photo-1507003211169-0a1dd7228f2d",
            aspectRatio = 1.0f,
            author = "@soft_vibes",
            tags = listOf("dp", "portrait", "smile", "boy", "profile"),
            baseDownloads = 4720
        ),
        PhotoItem(
            id = "dp_04",
            title = "Golden Hour Girl DP",
            category = PhotoCategory.DP,
            unsplashPhotoId = "photo-1494790108377-be9c29b29330",
            aspectRatio = 0.94f,
            author = "@street_icon",
            tags = listOf("dp", "portrait", "girl", "aesthetic", "avatar"),
            baseDownloads = 6190
        ),
        PhotoItem(
            id = "dp_05",
            title = "Monochrome Attitude Look",
            category = PhotoCategory.DP,
            unsplashPhotoId = "photo-1506794778202-cad84cf45f1d",
            aspectRatio = 0.86f,
            author = "@analog_soul",
            tags = listOf("dp", "portrait", "attitude", "moody", "stylish"),
            baseDownloads = 5290
        ),
        PhotoItem(
            id = "dp_06",
            title = "Clean Urban Avatar",
            category = PhotoCategory.DP,
            unsplashPhotoId = "photo-1500648767791-00dcc994a43e",
            aspectRatio = 1.0f,
            author = "@vibe_check",
            tags = listOf("dp", "portrait", "avatar", "urban", "profile"),
            baseDownloads = 4630
        ),
        PhotoItem(
            id = "dp_07",
            title = "Artistic Shadow Frame",
            category = PhotoCategory.DP,
            unsplashPhotoId = "photo-1508247967583-7d982ea01526",
            aspectRatio = 0.92f,
            author = "@lens_craft",
            tags = listOf("dp", "portrait", "artistic", "shadow", "cool"),
            baseDownloads = 4180
        ),

        // WALLPAPER (7)
        PhotoItem(
            id = "wal_01",
            title = "AMOLED Cosmic Nebula",
            category = PhotoCategory.WALLPAPER,
            unsplashPhotoId = "photo-1462331940025-496dfbfc7564",
            aspectRatio = 0.56f,
            author = "@pixel_orbit",
            tags = listOf("wallpaper", "amoled", "nebula", "space", "4k"),
            baseDownloads = 8420
        ),
        PhotoItem(
            id = "wal_02",
            title = "Starry Night Galaxy",
            category = PhotoCategory.WALLPAPER,
            unsplashPhotoId = "photo-1504333638930-c8787321eee0",
            aspectRatio = 0.58f,
            author = "@mesh_studio",
            tags = listOf("wallpaper", "galaxy", "stars", "dark", "hd"),
            baseDownloads = 6310
        ),
        PhotoItem(
            id = "wal_03",
            title = "Milky Way Alpine Peak",
            category = PhotoCategory.WALLPAPER,
            unsplashPhotoId = "photo-1519681393784-d120267933ba",
            aspectRatio = 0.62f,
            author = "@form_minimal",
            tags = listOf("wallpaper", "milkyway", "mountain", "night", "4k"),
            baseDownloads = 7140
        ),
        PhotoItem(
            id = "wal_04",
            title = "3D Fluid Abstract Waves",
            category = PhotoCategory.WALLPAPER,
            unsplashPhotoId = "photo-1618005182384-a83a8bd57fbe",
            aspectRatio = 0.56f,
            author = "@synth_arts",
            tags = listOf("wallpaper", "abstract", "3d", "waves", "gradient"),
            baseDownloads = 5870
        ),
        PhotoItem(
            id = "wal_05",
            title = "Prism Gradient Aura",
            category = PhotoCategory.WALLPAPER,
            unsplashPhotoId = "photo-1579546929518-9e396f3cc809",
            aspectRatio = 0.64f,
            author = "@stone_atelier",
            tags = listOf("wallpaper", "gradient", "colorful", "smooth", "aesthetic"),
            baseDownloads = 5230
        ),
        PhotoItem(
            id = "wal_06",
            title = "Midnight Mesh Gradient",
            category = PhotoCategory.WALLPAPER,
            unsplashPhotoId = "photo-1635776062360-af423602aff3",
            aspectRatio = 0.60f,
            author = "@night_sky_bd",
            tags = listOf("wallpaper", "dark", "mesh", "gradient", "minimal"),
            baseDownloads = 4960
        ),
        PhotoItem(
            id = "wal_07",
            title = "Deep Space Starfield",
            category = PhotoCategory.WALLPAPER,
            unsplashPhotoId = "photo-1534796636912-3b95b3ab5986",
            aspectRatio = 0.58f,
            author = "@cosmos_4k",
            tags = listOf("wallpaper", "space", "stars", "amoled", "dark"),
            baseDownloads = 6790
        )
    )

    // Interleaved feed for the "All" home view so users immediately see diverse Pinterest-like pins
    val homeFeed: List<PhotoItem> by lazy {
        val byCat = PhotoCategory.entries
            .filter { it != PhotoCategory.ALL }
            .map { cat -> items.filter { it.category == cat } }
        val maxLen = byCat.maxOfOrNull { it.size } ?: 0
        buildList {
            for (i in 0 until maxLen) {
                for (group in byCat) {
                    if (i < group.size) add(group[i])
                }
            }
        }
    }

    fun findById(id: String): PhotoItem? = items.firstOrNull { it.id == id }
}

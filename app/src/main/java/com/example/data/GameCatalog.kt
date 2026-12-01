package com.example.data

import com.example.model.*

object GameCatalog {

    val funnySuccessMessages = listOf(
        "آخ جون! پیداش کردم!",
        "مادر بزرگ اینجا هم قایمش کرده؟!",
        "ایول! چه چشم تیزی داری ننه!",
        "مادر بزرگ همه‌چی رو می‌دونه!"
    )

    val missions: List<Mission> = listOf(
        Mission(
            id = "m1_glasses",
            order = 1,
            titleFa = "عینک گمشده مادربزرگ",
            descriptionFa = "عینک مادربزرگ توی اتاق نشیمن گم شده! زیر پشتی‌ها و میزها رو بگرد.",
            hintFa = "فکر کنم زیر پشتی قرمز مخملی جا مونده ننه!",
            roomId = RoomId.LIVING_ROOM,
            targetType = MissionTargetType.FIND_ITEM,
            targetIds = listOf("lr_glasses"),
            rewardCoins = 60,
            rewardCollectibleId = "col_glasses"
        ),
        Mission(
            id = "m2_cookie_jar",
            order = 2,
            titleFa = "شیشه کلوچه قایم‌شده",
            descriptionFa = "مادربزرگ کلوچه‌های تازه رو قایم کرده تا قبل شام نخوری! پیداش کن.",
            hintFa = "پشت یخچال قدیمی یا توی کابینت چوبی رو چک کن!",
            roomId = RoomId.KITCHEN,
            targetType = MissionTargetType.FIND_ITEM,
            targetIds = listOf("kt_cookie_jar"),
            rewardCoins = 75,
            rewardCollectibleId = "col_cookie_jar"
        ),
        Mission(
            id = "m3_tea",
            order = 3,
            titleFa = "چای تازه‌دم برای مادربزرگ",
            descriptionFa = "اول روی سماور بزن تا چای بریزه، بعد سینی چای رو بده به مادربزرگ!",
            hintFa = "اول سماور برنجی، بعد سینی استکان کمر باریک!",
            roomId = RoomId.KITCHEN,
            targetType = MissionTargetType.MAKE_AND_SERVE_TEA,
            targetIds = listOf("kt_samovar", "kt_tea_tray"),
            rewardCoins = 90,
            rewardCollectibleId = "col_samovar"
        ),
        Mission(
            id = "m4_remote",
            order = 4,
            titleFa = "کنترل تلویزیون کجاست؟",
            descriptionFa = "سریال شبانه داره شروع میشه و کنترل نیست! مبل و اطرافش رو بگرد.",
            hintFa = "مبل گل‌گلی راحتیه، حتماً لای دسته‌هاش افتاده!",
            roomId = RoomId.LIVING_ROOM,
            targetType = MissionTargetType.FIND_ITEM,
            targetIds = listOf("lr_remote"),
            rewardCoins = 85,
            rewardCollectibleId = "col_tv"
        ),
        Mission(
            id = "m5_knitting",
            order = 5,
            titleFa = "میل‌های بافتنی گمشده",
            descriptionFa = "مادربزرگ میخواد شال‌گردن ببافه ولی میل‌های بافتنی پیدا نمیشن!",
            hintFa = "توی اتاق خواب، صندوقچه چوبی جهاز رو یه نگاهی بنداز!",
            roomId = RoomId.BEDROOM,
            targetType = MissionTargetType.FIND_ITEM,
            targetIds = listOf("bd_knitting"),
            rewardCoins = 100,
            rewardCollectibleId = "col_yarn"
        ),
        Mission(
            id = "m6_secret_key",
            order = 6,
            titleFa = "کلید مخفی خونه",
            descriptionFa = "کلید برنجی قدیمی انباری توی حیاط قایم شده! گلدان‌ها و حوض رو بگرد.",
            hintFa = "زیر گلدان شمعدانی کنار حوض رو بلند کن ببین چی اونجاست!",
            roomId = RoomId.COURTYARD,
            targetType = MissionTargetType.FIND_ITEM,
            targetIds = listOf("cy_secret_key"),
            rewardCoins = 120,
            rewardCollectibleId = "col_key"
        ),
        Mission(
            id = "m7_walnuts",
            order = 7,
            titleFa = "شکار ۵ گردوی پنهان",
            descriptionFa = "۵ تا گردوی تازه توی حیاط پخش شده قبل از اینکه سنجاب و پیشی ببرنشون!",
            hintFa = "پای درخت انار، کنار حوض، روی تخت چوبی و کنار پیشی رو بگرد!",
            roomId = RoomId.COURTYARD,
            targetType = MissionTargetType.COLLECT_WALNUTS,
            targetIds = listOf("cy_walnut_1", "cy_walnut_2", "cy_walnut_3", "cy_walnut_4", "cy_walnut_5"),
            rewardCoins = 140,
            rewardCollectibleId = "col_walnut"
        ),
        Mission(
            id = "m8_memory_album",
            order = 8,
            titleFa = "آلبوم خاطرات قدیمی",
            descriptionFa = "تو انباری پر از وسایل قدیمیه! تار عنکبوت‌ها رو بزن کنار و آلبوم عکس رو پیدا کن.",
            hintFa = "چمدان قدیمی یا گرامافون گوشه انباری رو باز کن!",
            roomId = RoomId.STORAGE,
            targetType = MissionTargetType.FIND_ITEM,
            targetIds = listOf("st_album"),
            rewardCoins = 180,
            rewardCollectibleId = "col_album"
        )
    )

    val roomObjects: List<RoomObject> = listOf(
        // === LIVING ROOM ===
        RoomObject(
            id = "lr_cushion_red",
            roomId = RoomId.LIVING_ROOM,
            labelFa = "پشتی مخملی",
            xFraction = 0.25f,
            yFraction = 0.34f,
            visualType = ObjectVisualType.SOFA_CUSHION,
            tapQuips = listOf(
                "زیر پشتی پر از پوست تخمه‌ست!",
                "مادر بزرگ اینجا هم قایمش کرده؟!",
                "این پشتی از خود من قدیمی‌تره!"
            )
        ),
        RoomObject(
            id = "lr_glasses",
            roomId = RoomId.LIVING_ROOM,
            labelFa = "عینک مادربزرگ",
            xFraction = 0.29f,
            yFraction = 0.37f,
            visualType = ObjectVisualType.GLASSES,
            tapQuips = listOf("آخ جون! پیداش کردم! عینک روی سرش نبوده، زیر پشتی بوده!"),
            soundEffect = SoundEffectType.FOUND_TARGET,
            hiddenInsideObjectId = "lr_cushion_red",
            collectibleId = "col_glasses"
        ),
        RoomObject(
            id = "lr_armchair",
            roomId = RoomId.LIVING_ROOM,
            labelFa = "مبل گل‌گلی",
            xFraction = 0.74f,
            yFraction = 0.56f,
            visualType = ObjectVisualType.ARMCHAIR,
            tapQuips = listOf(
                "جای دنج مادربزرگ برای بافتنی!",
                "مبل انقدر نرمه که آدم خوابش میبره...",
                "یه سکه بین تشکش گیر کرده بود!"
            )
        ),
        RoomObject(
            id = "lr_remote",
            roomId = RoomId.LIVING_ROOM,
            labelFa = "کنترل تلویزیون",
            xFraction = 0.72f,
            yFraction = 0.62f,
            visualType = ObjectVisualType.TV_REMOTE,
            tapQuips = listOf("آخ جون! پیداش کردم! همش لای مبل قایم میشه!"),
            soundEffect = SoundEffectType.FOUND_TARGET,
            hiddenInsideObjectId = "lr_armchair",
            collectibleId = "col_tv"
        ),
        RoomObject(
            id = "lr_tv",
            roomId = RoomId.LIVING_ROOM,
            labelFa = "تلویزیون قدیمی",
            xFraction = 0.50f,
            yFraction = 0.17f,
            visualType = ObjectVisualType.VINTAGE_TV,
            tapQuips = listOf(
                "تلویزیون با یه ضربه کوچیک صاف میشه!",
                "برنامه آشپزی قدیمی داره پخش میشه!",
                "آنتنش رو تکون نده، الان برفکی میشه!"
            )
        ),
        RoomObject(
            id = "lr_clock",
            roomId = RoomId.LIVING_ROOM,
            labelFa = "ساعت پاندولی",
            xFraction = 0.17f,
            yFraction = 0.16f,
            visualType = ObjectVisualType.WALL_CLOCK,
            tapQuips = listOf(
                "تیک‌تاک ساعت قدیمی آرامش خونه رو میده...",
                "ساعت همیشه ۵ دقیقه جلوئه که دیر نرسیم!"
            )
        ),
        RoomObject(
            id = "lr_radio",
            roomId = RoomId.LIVING_ROOM,
            labelFa = "رادیو شهاب",
            xFraction = 0.80f,
            yFraction = 0.22f,
            visualType = ObjectVisualType.VINTAGE_RADIO,
            tapQuips = listOf(
                "صدای قصه شب از رادیو میاد!",
                "دست به اون نزن، آنتنش حساسه!"
            ),
            collectibleId = "col_radio"
        ),
        RoomObject(
            id = "lr_geranium",
            roomId = RoomId.LIVING_ROOM,
            labelFa = "گلدان شمعدانی",
            xFraction = 0.16f,
            yFraction = 0.72f,
            visualType = ObjectVisualType.GERANIUM_POT,
            tapQuips = listOf(
                "بوی برگ شمعدانی کل خونه رو برداشته!",
                "مادربزرگ هر روز صبح باهاشون حرف میزنه!"
            ),
            collectibleId = "col_geranium"
        ),
        RoomObject(
            id = "lr_bookshelf",
            roomId = RoomId.LIVING_ROOM,
            labelFa = "طاقچه و کتاب‌ها",
            xFraction = 0.48f,
            yFraction = 0.78f,
            visualType = ObjectVisualType.BOOKSHELF,
            tapQuips = listOf(
                "دیوان حافظ مادربزرگ اینجاست! یه فال بگیریم؟",
                "یه عالمه عکس قدیمی لای کتاب‌هاست!"
            )
        ),
        RoomObject(
            id = "lr_grandma",
            roomId = RoomId.LIVING_ROOM,
            labelFa = "مادربزرگ",
            xFraction = 0.50f,
            yFraction = 0.48f,
            visualType = ObjectVisualType.GRANDMA_NPC,
            tapQuips = listOf(
                "ننه جون، خسته نشدی؟ بیا یه چای بخور!",
                "مادر بزرگ همه‌چی رو می‌دونه!",
                "قربونت برم که انقدر باهوشی!"
            )
        ),

        // === KITCHEN ===
        RoomObject(
            id = "kt_samovar",
            roomId = RoomId.KITCHEN,
            labelFa = "سماور برنجی",
            xFraction = 0.22f,
            yFraction = 0.28f,
            visualType = ObjectVisualType.SAMOVAR,
            tapQuips = listOf(
                "چای با عطر هل و گل‌محمدی آماده شد!",
                "سماور داره قل‌قل میکنه! به به چه چایی!"
            ),
            soundEffect = SoundEffectType.TEA_POUR,
            collectibleId = "col_samovar"
        ),
        RoomObject(
            id = "kt_tea_tray",
            roomId = RoomId.KITCHEN,
            labelFa = "سینی چای",
            xFraction = 0.48f,
            yFraction = 0.50f,
            visualType = ObjectVisualType.TEAPOT_TRAY,
            tapQuips = listOf(
                "استکان کمر باریک و قند پهلو! آماده پذیرایی!",
                "اول از سماور چای بریز، بعد سینی رو ببر ننه!"
            ),
            soundEffect = SoundEffectType.TEA_POUR
        ),
        RoomObject(
            id = "kt_fridge",
            roomId = RoomId.KITCHEN,
            labelFa = "یخچال فیروزه‌ای",
            xFraction = 0.80f,
            yFraction = 0.24f,
            visualType = ObjectVisualType.RETRO_FRIDGE,
            tapQuips = listOf(
                "توی یخچال شربت آلبالو و مربای به هست!",
                "درش رو زیاد باز نذار، مادربزرگ دعوامون میکنه!"
            )
        ),
        RoomObject(
            id = "kt_cabinet",
            roomId = RoomId.KITCHEN,
            labelFa = "کابینت چوبی",
            xFraction = 0.77f,
            yFraction = 0.62f,
            visualType = ObjectVisualType.WOODEN_CABINET,
            tapQuips = listOf(
                "اینجا فقط قابلمه‌های مهمونی و قوری گل‌سرخیه!",
                "مادر بزرگ اینجا هم قایمش کرده؟!"
            )
        ),
        RoomObject(
            id = "kt_cookie_jar",
            roomId = RoomId.KITCHEN,
            labelFa = "شیشه کلوچه",
            xFraction = 0.74f,
            yFraction = 0.68f,
            visualType = ObjectVisualType.COOKIE_JAR,
            tapQuips = listOf("آخ جون! پیداش کردم! بوی کلوچه گردویی میاد!"),
            soundEffect = SoundEffectType.FOUND_TARGET,
            hiddenInsideObjectId = "kt_cabinet",
            collectibleId = "col_cookie_jar"
        ),
        RoomObject(
            id = "kt_copper_pot",
            roomId = RoomId.KITCHEN,
            labelFa = "قابلمه مسی",
            xFraction = 0.24f,
            yFraction = 0.68f,
            visualType = ObjectVisualType.COPPER_POT,
            tapQuips = listOf(
                "قورمه‌سبزی ناهار داره جا میفته! عجب بویی!",
                "دست به اون نزن، داغه ننه!"
            )
        ),
        RoomObject(
            id = "kt_pomegranate",
            roomId = RoomId.KITCHEN,
            labelFa = "کاسه انار",
            xFraction = 0.50f,
            yFraction = 0.24f,
            visualType = ObjectVisualType.POMEGRANATE_BOWL,
            tapQuips = listOf(
                "انارهای یاقوتی با گلپر! دهنم آب افتاد!",
                "یه دونه انار برداریم، کسی نمی‌فهمه!"
            )
        ),
        RoomObject(
            id = "kt_spices",
            roomId = RoomId.KITCHEN,
            labelFa = "ادویه‌جات و زعفران",
            xFraction = 0.50f,
            yFraction = 0.77f,
            visualType = ObjectVisualType.SPICE_JARS,
            tapQuips = listOf(
                "عطر زعفران قائنات و دارچین!",
                "راز خوشمزگی غذاهای مادربزرگ اینجاست!"
            ),
            collectibleId = "col_saffron"
        ),

        // === BEDROOM ===
        RoomObject(
            id = "bd_bed",
            roomId = RoomId.BEDROOM,
            labelFa = "تخت با لحاف چهل‌تیکه",
            xFraction = 0.28f,
            yFraction = 0.34f,
            visualType = ObjectVisualType.PATCHWORK_BED,
            tapQuips = listOf(
                "لحاف چهل‌تیکه با دست‌دوزی مادربزرگ!",
                "زیر بالش تمیز و مرتبه، چیزی قایم نشده."
            )
        ),
        RoomObject(
            id = "bd_chest",
            roomId = RoomId.BEDROOM,
            labelFa = "صندوقچه جهاز",
            xFraction = 0.76f,
            yFraction = 0.36f,
            visualType = ObjectVisualType.DOWRY_CHEST,
            tapQuips = listOf(
                "دست به اون نزن، مال جهازه!",
                "با اجازه مادربزرگ در صندوقچه رو باز کردم!"
            )
        ),
        RoomObject(
            id = "bd_knitting",
            roomId = RoomId.BEDROOM,
            labelFa = "میل‌های بافتنی",
            xFraction = 0.73f,
            yFraction = 0.42f,
            visualType = ObjectVisualType.KNITTING_NEEDLES,
            tapQuips = listOf("آخ جون! پیداش کردم! توی صندوقچه دنبال کاموا بودن!"),
            soundEffect = SoundEffectType.FOUND_TARGET,
            hiddenInsideObjectId = "bd_chest",
            collectibleId = "col_yarn"
        ),
        RoomObject(
            id = "bd_vanity",
            roomId = RoomId.BEDROOM,
            labelFa = "آینه و شمعدان",
            xFraction = 0.50f,
            yFraction = 0.17f,
            visualType = ObjectVisualType.VANITY_MIRROR,
            tapQuips = listOf(
                "آینه و شمعدان یادگاری ۵۰ سال پیش!",
                "عطر یاس قدیمی مادربزرگ روی میزه!"
            ),
            collectibleId = "col_mirror"
        ),
        RoomObject(
            id = "bd_prayer",
            roomId = RoomId.BEDROOM,
            labelFa = "سجاده و تسبیح",
            xFraction = 0.25f,
            yFraction = 0.72f,
            visualType = ObjectVisualType.PRAYER_RUG,
            tapQuips = listOf(
                "تسبیح فیروزه‌ای خوش‌رنگ! چه آرامشی داره اینجا!",
                "مادربزرگ همیشه برامون دعا میکنه."
            ),
            collectibleId = "col_tasbih"
        ),
        RoomObject(
            id = "bd_yarn",
            roomId = RoomId.BEDROOM,
            labelFa = "سبد کاموا",
            xFraction = 0.74f,
            yFraction = 0.73f,
            visualType = ObjectVisualType.YARN_BASKET,
            tapQuips = listOf(
                "گلوله‌های کاموای رنگی رنگی!",
                "پیشی یه بار همه‌شون رو باز کرده بود!"
            )
        ),
        RoomObject(
            id = "bd_slippers",
            roomId = RoomId.BEDROOM,
            labelFa = "دمپایی ابری",
            xFraction = 0.48f,
            yFraction = 0.62f,
            visualType = ObjectVisualType.SLIPPERS,
            tapQuips = listOf(
                "دمپایی مخملی مادربزرگ! پاش کنی دلت نمیاد دربیاری!"
            )
        ),

        // === COURTYARD ===
        RoomObject(
            id = "cy_pool",
            roomId = RoomId.COURTYARD,
            labelFa = "حوض فیروزه‌ای",
            xFraction = 0.50f,
            yFraction = 0.50f,
            visualType = ObjectVisualType.TURQUOISE_POOL,
            tapQuips = listOf(
                "ماهی قرمزها دارن برامون باله می‌رقصن!",
                "چه آب خنکی! صدای فواره حال آدم رو جا میاره!"
            )
        ),
        RoomObject(
            id = "cy_watermelon",
            roomId = RoomId.COURTYARD,
            labelFa = "هندوانه توی حوض",
            xFraction = 0.56f,
            yFraction = 0.54f,
            visualType = ObjectVisualType.WATERMELON,
            tapQuips = listOf(
                "هندوانه خنک‌شده توی حوض! بهترین حس تابستونه!",
                "انگار مثل طبل صدا میده، حتماً قرمز و شیرینه!"
            )
        ),
        RoomObject(
            id = "cy_geranium_pot",
            roomId = RoomId.COURTYARD,
            labelFa = "گلدان سفالی کنار حوض",
            xFraction = 0.22f,
            yFraction = 0.56f,
            visualType = ObjectVisualType.GERANIUM_POT,
            tapQuips = listOf(
                "زیر گلدان یه چیز براق برق میزنه!",
                "گل‌های شمعدانی حیاط سرحالن!"
            )
        ),
        RoomObject(
            id = "cy_secret_key",
            roomId = RoomId.COURTYARD,
            labelFa = "کلید مخفی خونه",
            xFraction = 0.25f,
            yFraction = 0.61f,
            visualType = ObjectVisualType.SECRET_KEY,
            tapQuips = listOf("آخ جون! پیداش کردم! کلید انباری زیر گلدان بود!"),
            soundEffect = SoundEffectType.FOUND_TARGET,
            hiddenInsideObjectId = "cy_geranium_pot",
            collectibleId = "col_key"
        ),
        RoomObject(
            id = "cy_takht",
            roomId = RoomId.COURTYARD,
            labelFa = "تخت چوبی حیاط",
            xFraction = 0.78f,
            yFraction = 0.26f,
            visualType = ObjectVisualType.WOODEN_TAKHT,
            tapQuips = listOf(
                "عصرها چای و هندوانه روی این تخت مزه میده!",
                "فرش روی تخت تازه تکونده شده!"
            )
        ),
        RoomObject(
            id = "cy_tree",
            roomId = RoomId.COURTYARD,
            labelFa = "درخت انار",
            xFraction = 0.20f,
            yFraction = 0.22f,
            visualType = ObjectVisualType.POMEGRANATE_TREE,
            tapQuips = listOf(
                "پرنده‌ها روی شاخه انار آواز میخونن!",
                "چند تا انار درشت آویزونه!"
            )
        ),
        RoomObject(
            id = "cy_cat",
            roomId = RoomId.COURTYARD,
            labelFa = "پیشی ملوس",
            xFraction = 0.78f,
            yFraction = 0.72f,
            visualType = ObjectVisualType.NAUGHTY_CAT,
            tapQuips = listOf(
                "میو! پیشی دنبال کلوچه و گردو میگرده!",
                "نازش کن تا برات خرخر کنه!",
                "پیشی کلک! نگو که گردوها رو تو قایم کردی!"
            ),
            soundEffect = SoundEffectType.CAT_MEOW
        ),
        RoomObject(
            id = "cy_watering_can",
            roomId = RoomId.COURTYARD,
            labelFa = "آبپاش فلزی",
            xFraction = 0.26f,
            yFraction = 0.80f,
            visualType = ObjectVisualType.WATERING_CAN,
            tapQuips = listOf(
                "باغچه همین الان آب خورده و بوی خاک نم‌خورده میاد!"
            )
        ),
        // 5 Hidden Walnuts in Courtyard (for Mission 7)
        RoomObject(
            id = "cy_walnut_1",
            roomId = RoomId.COURTYARD,
            labelFa = "گردوی اول",
            xFraction = 0.16f,
            yFraction = 0.30f,
            visualType = ObjectVisualType.WALNUT,
            tapQuips = listOf("یه گردوی درشت پای درخت انار!"),
            soundEffect = SoundEffectType.COIN
        ),
        RoomObject(
            id = "cy_walnut_2",
            roomId = RoomId.COURTYARD,
            labelFa = "گردوی دوم",
            xFraction = 0.84f,
            yFraction = 0.34f,
            visualType = ObjectVisualType.WALNUT,
            tapQuips = listOf("زیر تخت چوبی قایم شده بود!"),
            soundEffect = SoundEffectType.COIN
        ),
        RoomObject(
            id = "cy_walnut_3",
            roomId = RoomId.COURTYARD,
            labelFa = "گردوی سوم",
            xFraction = 0.44f,
            yFraction = 0.35f,
            visualType = ObjectVisualType.WALNUT,
            tapQuips = listOf("لب حوض داشت آبتنی میکرد!"),
            soundEffect = SoundEffectType.COIN
        ),
        RoomObject(
            id = "cy_walnut_4",
            roomId = RoomId.COURTYARD,
            labelFa = "گردوی چهارم",
            xFraction = 0.34f,
            yFraction = 0.77f,
            visualType = ObjectVisualType.WALNUT,
            tapQuips = listOf("پشت آبپاش پنهان شده بود!"),
            soundEffect = SoundEffectType.COIN
        ),
        RoomObject(
            id = "cy_walnut_5",
            roomId = RoomId.COURTYARD,
            labelFa = "گردوی پنجم",
            xFraction = 0.70f,
            yFraction = 0.78f,
            visualType = ObjectVisualType.WALNUT,
            tapQuips = listOf("پیشی میخواست باهاش بازی کنه!"),
            soundEffect = SoundEffectType.COIN
        ),

        // === STORAGE ROOM ===
        RoomObject(
            id = "st_trunk",
            roomId = RoomId.STORAGE,
            labelFa = "چمدان قدیمی",
            xFraction = 0.25f,
            yFraction = 0.35f,
            visualType = ObjectVisualType.VINTAGE_TRUNK,
            tapQuips = listOf(
                "چمدون مسافرت‌های شمال قدیم!",
                "بوی نفتالین و خاطره میده!"
            )
        ),
        RoomObject(
            id = "st_album",
            roomId = RoomId.STORAGE,
            labelFa = "آلبوم خاطرات",
            xFraction = 0.30f,
            yFraction = 0.41f,
            visualType = ObjectVisualType.MEMORY_ALBUM,
            tapQuips = listOf("آخ جون! پیداش کردم! پر از عکس‌های سیاه‌وسفید خنده‌داره!"),
            soundEffect = SoundEffectType.FOUND_TARGET,
            hiddenInsideObjectId = "st_trunk",
            collectibleId = "col_album"
        ),
        RoomObject(
            id = "st_pickles",
            roomId = RoomId.STORAGE,
            labelFa = "شیشه‌های ترشی و مربا",
            xFraction = 0.76f,
            yFraction = 0.25f,
            visualType = ObjectVisualType.PICKLE_JARS,
            tapQuips = listOf(
                "ترشی هفت‌بیجار دهن‌آب‌انداز!",
                "دست به اون نزن، مال زمستونه!"
            )
        ),
        RoomObject(
            id = "st_lantern",
            roomId = RoomId.STORAGE,
            labelFa = "فانوس قدیمی",
            xFraction = 0.50f,
            yFraction = 0.22f,
            visualType = ObjectVisualType.COPPER_LANTERN,
            tapQuips = listOf(
                "فانوس نفتی روزهای برف و بارون!",
                "چقدر قشنگ نور میده!"
            ),
            collectibleId = "col_lantern"
        ),
        RoomObject(
            id = "st_gramophone",
            roomId = RoomId.STORAGE,
            labelFa = "گرامافون قدیمی",
            xFraction = 0.74f,
            yFraction = 0.65f,
            visualType = ObjectVisualType.GRAMOPHONE,
            tapQuips = listOf(
                "یه صفحه گرامافون سنتی هنوز روشه!",
                "مادر بزرگ همه‌چی رو می‌دونه!"
            ),
            collectibleId = "col_gramophone"
        ),
        RoomObject(
            id = "st_rug",
            roomId = RoomId.STORAGE,
            labelFa = "قالیچه لوله‌شده",
            xFraction = 0.24f,
            yFraction = 0.73f,
            visualType = ObjectVisualType.ROLLED_RUG,
            tapQuips = listOf(
                "قالیچه دستباف کاشان! چه نقش‌ونگاری!"
            )
        ),
        RoomObject(
            id = "st_cobweb",
            roomId = RoomId.STORAGE,
            labelFa = "تار عنکبوت گوشه",
            xFraction = 0.52f,
            yFraction = 0.66f,
            visualType = ObjectVisualType.COBWEB,
            tapQuips = listOf(
                "پوف! گرد و خاک‌ها رو تمیز کردیم!",
                "مادربزرگ ببینه کلی خوشحال میشه که انباری رو تمیز کردی!"
            )
        )
    )

    val collectibles: List<CollectibleItem> = listOf(
        CollectibleItem("col_glasses", "عینک دورطلایی", "عینکی که همیشه روی سر مادربزرگ گم میشه!", ObjectVisualType.GLASSES, "رایج"),
        CollectibleItem("col_cookie_jar", "شیشه کلوچه گردویی", "کلوچه‌های داغی که بوی هل و دارچین میدن.", ObjectVisualType.COOKIE_JAR, "خوشمزه"),
        CollectibleItem("col_samovar", "سماور برنجی ذغالی", "قلب تپنده آشپزخانه خونه مادربزرگ.", ObjectVisualType.SAMOVAR, "کلاسیک"),
        CollectibleItem("col_tv", "کنترل جادویی تلویزیون", "فقط با ضربه کف دست کار میکنه!", ObjectVisualType.TV_REMOTE, "نوستالژی"),
        CollectibleItem("col_radio", "رادیو شهاب", "صدای گرم قصه شب و موسیقی اصیل.", ObjectVisualType.VINTAGE_RADIO, "کمیاب"),
        CollectibleItem("col_geranium", "شمعدانی لب حوض", "نماد صفا و طراوت خانه‌های قدیمی ایرانی.", ObjectVisualType.GERANIUM_POT, "باصفا"),
        CollectibleItem("col_saffron", "زعفران سرگل", "ادویه طلایی آشپزی‌های بی‌رقیب مادربزرگ.", ObjectVisualType.SPICE_JARS, "طلایی"),
        CollectibleItem("col_yarn", "میل و کاموای رنگی", "برای بافتن گرم‌ترین ژاکت‌های دنیا.", ObjectVisualType.KNITTING_NEEDLES, "نوستالژی"),
        CollectibleItem("col_tasbih", "تسبیح فیروزه نیشابور", "یادگار سفر زیارتی مادربزرگ.", ObjectVisualType.PRAYER_RUG, "ارزشمند"),
        CollectibleItem("col_key", "کلید برنجی اسرارآمیز", "دروازه گنجینه انباری قدیمی را باز میکنه.", ObjectVisualType.SECRET_KEY, "کمیاب"),
        CollectibleItem("col_walnut", "گردوی پوست‌کاغذی", "محصول باغچه حیاط؛ فقط حواست به پیشی باشه!", ObjectVisualType.WALNUT, "طبیعی"),
        CollectibleItem("col_album", "آلبوم عکس‌های قدیمی", "تمام خاطرات شیرین فامیل تو این دفتره!", ObjectVisualType.MEMORY_ALBUM, "افسانه‌ای")
    )

    val badges: List<AchievementBadge> = listOf(
        AchievementBadge("b_first_mission", "نوه تیزبین", "اولین ماموریت خونه مادربزرگ رو تموم کن.", 30, 1),
        AchievementBadge("b_tapper", "کنجکاو همه‌جا", "۲۰ بار با وسایل خونه تعامل کن.", 40, 20),
        AchievementBadge("b_tea_master", "استاد چای‌دم‌کن", "چای تازه‌دم رو برای مادربزرگ بیار.", 45, 1),
        AchievementBadge("b_walnut_hunter", "شکارچی گردو", "۵ گردوی پنهان حیاط رو جمع کن.", 60, 5),
        AchievementBadge("b_surprise_fan", "عاشق سورپرایز", "۳ بار سورپرایز مادربزرگ رو ببین.", 50, 3),
        AchievementBadge("b_explorer", "کلیددار عمارت", "حداقل ۴ اتاق خونه رو باز کن.", 80, 4),
        AchievementBadge("b_collector", "گنج‌شناس نوستالژی", "۸ شیء نوستالژیک رو جمع‌آوری کن.", 100, 8),
        AchievementBadge("b_grandmaster", "نوه نمونه سال", "تمام ۸ ماموریت اصلی رو کامل کن!", 150, 8)
    )

    val surprises: List<GrandmaSurprise> = listOf(
        GrandmaSurprise(
            id = "sur_grandma_pop",
            titleFa = "مادربزرگ یهو سر رسید!",
            messageFa = "ننه جون! باز اومدی سرِ شیشه کلوچه‌ها؟ بیا اینم یه جایزه چون بچه خوبی هستی!",
            bonusCoins = 20,
            visual = SurpriseVisual.GRANDMA_SURPRISED
        ),
        GrandmaSurprise(
            id = "sur_cat_cookie",
            titleFa = "پیشی کلوچه رو دزدید!",
            messageFa = "ای وای! پیشی ملوس یه کلوچه برداشت و دوید تو حیاط! بیا تا ازش پس بگیریم!",
            bonusCoins = 25,
            visual = SurpriseVisual.NAUGHTY_CAT
        ),
        GrandmaSurprise(
            id = "sur_tv_on",
            titleFa = "تلویزیون خودبه‌خود روشن شد!",
            messageFa = "تلویزیون قدیمی یهو روشن شد و داره کارتون‌های دهه ۶۰ رو نشون میده!",
            bonusCoins = 15,
            visual = SurpriseVisual.TV_STATIC
        ),
        GrandmaSurprise(
            id = "sur_wisdom",
            titleFa = "پند طلایی مادربزرگ",
            messageFa = "مادربزرگ میگه: «ننه، با یه استکان چای قندپهلو و لبخند، هر گره‌ای باز میشه!»",
            bonusCoins = 18,
            visual = SurpriseVisual.GRANDMA_WISDOM
        ),
        GrandmaSurprise(
            id = "sur_gift",
            titleFa = "هدیه مخفی زیر فرش!",
            messageFa = "به به! زیر لبه فرش لاکی یه مشت سکه و شکلات قدیمی پیدا شد!",
            bonusCoins = 30,
            visual = SurpriseVisual.HIDDEN_GIFT
        ),
        GrandmaSurprise(
            id = "sur_everything",
            titleFa = "حس ششم مادربزرگ",
            messageFa = "مادربزرگ از آشپزخونه داد زد: «دست به شیشه ترشی نزنیا، می‌بینمت!» مادر بزرگ همه‌چی رو می‌دونه!",
            bonusCoins = 22,
            visual = SurpriseVisual.GRANDMA_SURPRISED
        )
    )

    val dailyRewards: List<Pair<Int, Int>> = listOf(
        1 to 30,
        2 to 45,
        3 to 60,
        4 to 80,
        5 to 100,
        6 to 125,
        7 to 200
    )

    fun buildFamilyLeaderboard(playerScore: Int): List<LeaderboardEntry> {
        val list = listOf(
            LeaderboardEntry("مادربزرگ عزیز", "صاحب خونه و استاد مخفی‌کاری", 1850),
            LeaderboardEntry("خاله مهین", "قهرمان پیدا کردن کنترل", 1250),
            LeaderboardEntry("دایی اکبر", "شکارچی گردو و هندوانه", 920),
            LeaderboardEntry("پسرخاله نیما", "دوست صمیمی پیشی", 640),
            LeaderboardEntry("شما (نوه زرنگ)", "کاشف خونه مادربزرگ", playerScore, isPlayer = true)
        )
        return list.sortedByDescending { it.score }
    }

    fun generateBonusMission(roomId: RoomId, seedIndex: Int): Mission {
        val candidates = roomObjects.filter {
            it.roomId == roomId && it.visualType != ObjectVisualType.GRANDMA_NPC
        }
        val target = candidates[seedIndex % candidates.size]
        return Mission(
            id = "bonus_${roomId.name}_${seedIndex}",
            order = 99,
            titleFa = "شکار فوری: ${target.labelFa}",
            descriptionFa = "یه چالش اضافه! سریع ${target.labelFa} رو توی ${roomId.titleFa} پیدا کن و جایزه بگیر!",
            hintFa = "دقت کن! ${target.labelFa} همین اطراف توی ${roomId.titleFa} هست!",
            roomId = roomId,
            targetType = MissionTargetType.FIND_ITEM,
            targetIds = listOf(target.id),
            rewardCoins = 45,
            isBonusEndless = true
        )
    }
}

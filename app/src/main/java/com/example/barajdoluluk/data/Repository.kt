package com.example.damtracker.data

object Repository {
    // Manuel veriler – hazır JSON / API bağlayana kadar buradan güncelle
    fun loadCities(): List<City> = listOf(
        // İSTANBUL
        City(
            name = "İstanbul",
            percent = 28,
            history = listOf(51f, 49f, 47f, 45f, 43f, 41f, 38f),
            dams = listOf(
                Dam("Alibey", 16),
                Dam("Darlık", 42),
                Dam("Elmalı", 50),
                Dam("Ömerli", 19),
                Dam("Terkos", 34),
                Dam("Büyükçekmece", 32),
                Dam("Istrancalar", 21),
                Dam("Kazandere", 2),
                Dam("Pabuçdere", 15),
                Dam("Sazlıdere", 30)
            ),
            // ÖRNEK ilçeler (istersen çoğalt/sil)
            districts = listOf(
                District("Kadıköy", 27),
                District("Üsküdar", 25),
                District("Beşiktaş", 23),
                District("Başakşehir", 19)
            )
        ),

        // ANKARA
        City(
            name = "Ankara",
            percent = 42,
            history = listOf(46f, 44f, 43f, 43f, 42f),
            dams = listOf(
                Dam("Çamlıdere", 39),
                Dam("Kavşakkaya", 9),
                Dam("Çubuk 2. Baraj", 10),
                Dam("Eğrekkaya Barajı", 21),
                Dam("Kargalı Barajı", 29),
                Dam("Kesikköprü Barajı", 100),
                Dam("Kurtboğazı Barajı", 12),
                Dam("Peçenek Barajı", 14),
                Dam("Türkşerefli Barajı", 6),
                Dam("Uludere Barajı", 36),
                Dam("Akyar", 12)
            ),
            districts = listOf(
                District("Çankaya", 41),
                District("Keçiören", 39),
                District("Yenimahalle", 37)
            )
        ),

        // İZMİR (İZSU tablosu)
        City(
            name = "İzmir",
            percent = 10, // ~9.9 ≈ 10
            history = listOf(12f, 11f, 11f, 10f, 10f),
            dams = listOf(
                Dam("Güzelhisar", 49),
                Dam("Balçova", 5),
                Dam("Tahtalı", 3),
                Dam("Ürkmez", 3),
                Dam("Gördes", 0),
                Dam("Alaçatı Kutlu Aktaş", 0)
            )
        ),
        City(
            name = "Bursa",
            percent = 1,
            history = listOf(21f, 20f, 20f, 19f, 19f),
            dams = listOf(

            )
        ),

        // DENİZLİ
        City(
            name = "Denizli",
            percent = 19,
            history = listOf(21f, 20f, 20f, 19f, 19f),
            dams = listOf(
                Dam("Akbaş Barajı", 19)
            )
        ),

        // KAHRAMANMARAŞ
        City(
            name = "Kahramanmaraş",
            percent = 1,
            history = listOf(2f, 2f, 1f, 1f, 1f),
            dams = listOf(
                Dam("Ayvalı Barajı", 1)
            )
        ),

        // ADANA
        City(
            name = "Adana",
            percent = 65,
            history = listOf(66f, 66f, 65f, 65f, 65f),
            dams = listOf(
                Dam("Çatalan Barajı", 65)
            )
        ),

        // DİYARBAKIR
        City(
            name = "Diyarbakır",
            percent = 80,
            history = listOf(82f, 81f, 80f, 80f, 80f),
            dams = listOf(
                Dam("Dicle Barajı (HES)", 80)
            )
        ),

        // MARDİN
        City(
            name = "Mardin",
            percent = 48,
            history = listOf(50f, 49f, 48f, 48f, 48f),
            dams = listOf(
                Dam("Ilısu Barajı", 50),
                Dam("Subaşı Barajı", 45)
            )
        ),

        // ERZURUM
        City(
            name = "Erzurum",
            percent = 44,
            history = listOf(46f, 45f, 45f, 44f, 44f),
            dams = listOf(
                Dam("Palandöken Barajı", 44)
            )
        ),

        // KONYA
        City(
            name = "Konya",
            percent = 16,
            history = listOf(18f, 17f, 16f, 16f, 16f),
            dams = listOf(
                Dam("Altınapa Barajı", 6),
                Dam("Bağbaşı Barajı", 13),
                Dam("Bozkır Barajı", 4),
                Dam("Afşar Barajı", 39)
            )
        )
    )

    // >>> Şehir adına göre ilçeleri döndür (DetailActivity bunu çağırıyor)
    fun getDistrictsFor(cityName: String): List<District> =
        loadCities().firstOrNull { it.name == cityName }?.districts.orEmpty()
}

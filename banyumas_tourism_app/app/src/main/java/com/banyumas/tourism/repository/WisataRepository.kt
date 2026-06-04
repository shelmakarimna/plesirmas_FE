package com.banyumas.tourism.repository

import com.banyumas.tourism.model.Category
import com.banyumas.tourism.model.Promo
import com.banyumas.tourism.model.Wisata

object WisataRepository {

    private val dummyWisata = listOf(
        Wisata(
            id = 1,
            name = "Baturraden",
            category = "Hutan",
            description = "Baturraden adalah salah satu destinasi wisata alam paling populer di Banyumas, terletak di ketinggian 1.286 meter di atas permukaan laut di lereng selatan Gunung Slamet. Taman alam ini menawarkan pemandangan spektakuler berupa hutan pinus yang rindang, air terjun jernih, kolam renang alami, serta udara pegunungan yang segar dan sejuk. Sangat cocok untuk wisata keluarga, trekking ringan, hingga menikmati keindahan alam Jawa Tengah.",
            location = "Jalan Raya Baturraden, Banyumas",
            ticketPrice = 50000,
            rating = 4.8f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/lokawisata-baturraden.JPG",
            galleryImages = listOf(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTWVjb6Wd0uTRTl2keh9qewhk9lgjybYYnX_w&s",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTlx7irVpnxhZH7fVv6imBrrP0Lvu7qqirP8Q&s",
                "https://www.cimbniaga.co.id/content/dam/cimb/inspirasi/wisata-baturraden.webp"
            ),
            facilities = listOf("Toilet", "Parkir", "Rumah Makan", "Mushola", "Toko Souvenir"),
            latitude = -7.315003,
            longitude = 109.232356
        ),
        Wisata(
            id = 2,
            name = "Curug Jenggala",
            category = "Curug",
            description = "Curug Jenggala adalah air terjun tersembunyi yang memukau dengan ketinggian sekitar 30 meter, dikelilingi oleh hutan tropis lebat dan batu-batu besar yang eksotis. Suara gemuruh air yang jatuh deras, percikan halus yang menyejukkan, serta nuansa alam yang masih sangat alami menjadikan tempat ini surga tersembunyi bagi para pecinta alam dan pendaki. Akses trekking menuju curug juga menambah kesan petualangan yang tak terlupakan.",
            location = "Desa Karangkembar, Banyumas",
            ticketPrice = 25000,
            rating = 4.6f,
            imageUrl = "https://ik.imagekit.io/tvlk/blog/2024/07/vSCLWXUJ-shutterstock_2491251665.jpg?tr=q-70,c-at_max,w-1000,h-600",
            galleryImages = listOf(
                "https://asset.kompas.com/crops/vz0cyYnm5q3faqfFPfpdFbLpAUI=/0x83:1000x750/750x500/data/photo/2022/06/02/62980a78e6a0d.jpg",
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/curug-jenggala.png"
            ),
            facilities = listOf("Toilet", "Parkir Gratis", "Warung Makan", "Area Camping"),
            latitude = -7.313838,
            longitude = 109.215284
        ),
        Wisata(
            id = 3,
            name = "Curug Cipendok",
            category = "Curug",
            description = "Curug Cipendok merupakan air terjun tertinggi di Jawa Tengah dengan ketinggian mencapai 92 meter, mengalirkan air jernih yang bersumber langsung dari mata air pegunungan. Dikelilingi hutan lindung yang masih sangat alami, suasana di sekitar curug terasa sejuk, segar, dan menenangkan. Kolam alami di bawah air terjun sangat cocok untuk berenang dan bermain air, menjadikannya destinasi favorit wisatawan dari berbagai penjuru.",
            location = "Desa Cipendok, Banyumas",
            ticketPrice = 30000,
            rating = 4.7f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/curug-cipendok.png",
            galleryImages = listOf(
                "https://ik.imagekit.io/tvlk/blog/2025/07/Curug-Cipendok.jpg?tr=q-70,c-at_max,w-1000,h-600",
                "https://ik.imagekit.io/tvlk/blog/2025/07/curug-dipendok.jpg.webp"
            ),
            facilities = listOf("Toilet", "Parkir", "Rumah Makan", "Pemandu Wisata", "Area Camping"),
            latitude = -7.3672,
            longitude = 109.1964
        ),
        Wisata(
            id = 4,
            name = "Curug Gomblang",
            category = "Curug",
            description = "Curug Gomblang adalah air terjun yang spektakuler dengan daya tarik unik berupa sebuah goa cantik yang terletak tepat di balik aliran air terjunnya. Pengunjung dapat menelusuri goa sembari merasakan kesegaran percikan air terjun dari dalam, menciptakan pengalaman yang benar-benar berbeda dari destinasi lain. Keindahan tebing berlumut dan suara gemuruh air menciptakan suasana yang dramatis dan menakjubkan.",
            location = "Desa Lebaksiu, Banyumas",
            ticketPrice = 35000,
            rating = 4.5f,
            imageUrl = "https://asset.kompas.com/crops/gRKzJDqEcmVSh8i1pHxAz3oXQhY=/0x199:564x575/1200x800/data/photo/2022/06/02/629808c5b746d.jpg",
            galleryImages = listOf(
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/curug-gomblang.jpg",
                "https://images.squarespace-cdn.com/content/v1/5bd462a701232cf431767ab5/1556961875376-624CMX7HDFOYON7GEU6U/gomblang.jpg",
                "https://radarbanyumas.disway.id/upload/daf93c2da0f0a639aeaf4e4b2c10abf0.jpg"
            ),
            facilities = listOf("Toilet", "Parkir", "Warung", "Pemandu Wisata"),
            latitude = -7.3439,
            longitude = 109.1417
        ),
        Wisata(
            id = 5,
            name = "Hutan Pinus Limpakuwus",
            category = "Hutan",
            description = "Hutan Pinus Limpakuwus adalah destinasi wisata alam yang menonjol dengan deretan pohon pinus menjulang tinggi dan udara pegunungan yang sejuk menyegarkan. Tempatnya sangat ideal untuk trekking santai, sesi fotografi estetik, maupun piknik bersama keluarga di bawah naungan pepohonan. Sinar matahari yang menembus celah daun pinus menciptakan panorama yang indah dan menjadi favorit para fotografer alam.",
            location = "Desa Limpakuwus, Banyumas",
            ticketPrice = 40000,
            rating = 4.7f,
            imageUrl = "https://radarbanyumas.disway.id//upload/c04de0e8730a0580395330adfb8a7a09.jpg",
            galleryImages = listOf(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTQ-Noy93FAMa-iimUIqMA9kkiulK1p7MKx6w&s",
                "https://radarbanyumas.disway.id/upload/3d4d41aceebe3c5b08ff8d0dd7b09585.jpg",
                "https://visitjawatengah.jatengprov.go.id/assets/images/f6355195-20f9-423f-822e-949d1aa766d2.jpg"
            ),
            facilities = listOf("Toilet", "Parkir", "Rumah Makan", "Area Camping", "Area Piknik"),
            latitude = -7.2908,
            longitude = 109.2059
        ),
        Wisata(
            id = 6,
            name = "Telaga Sunyi",
            category = "Hidden Gem",
            description = "Telaga Sunyi adalah danau tersembunyi di ketinggian pegunungan Banyumas dengan air yang sangat jernih dan tenang. Dikelilingi oleh pepohonan lebat dan suasana yang sunyi jauh dari keramaian kota, tempat ini menjadi oasis sempurna untuk relaksasi dan fotografi alam. Pemandangan refleksi pegunungan di permukaan danau menciptakan keindahan yang benar-benar memukau dan sulit dilupakan.",
            location = "Dusun Telaga, Banyumas",
            ticketPrice = 20000,
            rating = 4.6f,
            imageUrl = "https://www.jogjasuper.co.id/wp-content/uploads/2024/11/Telaga-Sunyi.png",
            galleryImages = listOf(
                "https://radarbanyumas.disway.id/upload/4371879a0ecce6b1fa9adb2b068d6685.jpg",
                "https://asset.kompas.com/crop/0x0:1000x667/750x500/data/photo/2019/04/25/3382861744.jpg",
                "https://ik.imagekit.io/tvlk/blog/2024/05/shutterstock_2365040399.jpg?tr=q-70,c-at_max,w-1000,h-600"
            ),
            facilities = listOf("Toilet", "Parkir", "Gazebo", "Area Istirahat"),
            latitude = -7.3256,
            longitude = 109.1882
        ),
        Wisata(
            id = 7,
            name = "Pancuran Pitu",
            category = "Curug",
            description = "Pancuran Pitu atau Pancuran Tujuh adalah destinasi wisata kesehatan yang khas di kawasan Baturraden, memanfaatkan tujuh pancuran air panas alami mengandung belerang yang dipercaya berkhasiat menyehatkan kulit dan meredakan berbagai penyakit. Tersedia pula layanan pijat tradisional berbahan belerang yang sudah dikenal sejak turun-temurun. Suasana alami di sekitar pancuran menambah pengalaman relaksasi yang menyenangkan dan unik.",
            location = "Desa Kranji, Banyumas",
            ticketPrice = 25000,
            rating = 4.5f,
            imageUrl = "https://cda.1001malam.com/uploads/landmarks/f0fb978bc7012e6db0560919c1b9478373bdc19f.jpg",
            galleryImages = listOf(
                "https://awsimages.detik.net.id/community/media/visual/2021/02/04/dev-legenda-pancuran-pitu-di-baturraden.jpeg?w=1200",
                "https://imgcdn.espos.id/@espos/images/2023/06/Pancuran-Baturaden-Banyumas.jpg?quality=60",
                "https://asset.kompas.com/crop/0x0:780x520/750x500/data/photo/2019/04/24/2762138692.jpg"
            ),
            facilities = listOf("Toilet", "Parkir Gratis", "Warung", "Area Camping"),
            latitude = -7.3034,
            longitude = 109.2107
        ),
        Wisata(
            id = 8,
            name = "Curug Gemawang",
            category = "Hidden Gem",
            description = "Curug Gemawang adalah hidden gem sejati yang tersembunyi jauh di pelosok Desa Kemawi, Kecamatan Somagede, memancarkan pesona air terjun bertingkat tujuh yang luar biasa megah dengan total ketinggian mencapai 50–60 meter. Nama 'Gemawang' sendiri berasal dari kata 'gema' dan 'awang-awang' (angkasa), merujuk pada suara gemuruh air yang jatuh begitu keras hingga terdengar bergema sampai ke desa-desa tetangga di kejauhan. Daya tarik paling ikonik dari destinasi langka ini adalah keberadaan kolam alami di bawah jatuhan air yang airnya berubah menjadi warna biru tosca memukau saat musim kemarau tiba — fenomena alam yang sangat langka dan menjadi incaran para fotografer alam. Tujuh tingkatan air terjun ini masing-masing memiliki kedung (genangan) bernama unik: Kedung Tumbak, Kedung Tumbu, Kedung Dhandhang, Kedung Wuluh, Kedung Wungu, Kedung Nyai Gendur, dan Kedung Jojogan. Lokasinya yang terpencil dan jauh dari keramaian menjadikannya surga ketenangan bagi petualang sejati.",
            location = "Karangbanar, Kemawi, Kec. Somagede, Kabupaten Banyumas",
            ticketPrice = 5000,
            rating = 4.2f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/curug-gemawang.jpg",
            galleryImages = listOf(
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/curug-gemawang.jpg",
                "https://djavatoday.com/wp-content/uploads/2024/06/IMG-20240603-WA0039.jpg"
            ),
            facilities = listOf("Jalur Trekking", "Kolam Alami Biru Tosca", "Parkir Luas"),
            latitude = -7.3801,
            longitude = 109.1148
        ),
        Wisata(
            id = 9,
            name = "The Village Purwokerto",
            category = "Wisata Keluarga",
            description = "The Village Purwokerto adalah taman hiburan keluarga modern yang menawarkan beragam wahana seru dan fasilitas lengkap untuk semua usia. Dengan konsep yang modern namun tetap ramah keluarga, tempat ini hadir sebagai destinasi rekreasi terpadu yang cocok untuk menghabiskan akhir pekan bersama orang tersayang. Berbagai aktivitas menarik dari wahana permainan hingga spot kuliner tersedia dalam satu kawasan yang nyaman.",
            location = "Jalan Raya Purwokerto, Banyumas",
            ticketPrice = 75000,
            rating = 4.6f,
            imageUrl = "https://thevillagepurwokerto.my.id/wp-content/uploads/2022/11/Banner-tv.png",
            galleryImages = listOf(
                "https://thevillagepurwokerto.my.id/wp-content/uploads/2022/07/The-Village-Baturaden-Purwokerto-Adien-Akhmad.jpg",
                "https://asset.kompas.com/crops/DJuLOFzhIDJS_00aSH1VrwWtd64=/11x3:716x473/1200x800/data/photo/2023/02/04/63de309e94ae6.jpeg"
            ),
            facilities = listOf("Toilet", "Parkir", "Restoran", "ATM", "Mushola", "Toko Souvenir"),
            latitude = -7.4203,
            longitude = 109.2356
        ),
        Wisata(
            id = 10,
            name = "Museum Jenderal Soedirman",
            category = "Sejarah",
            description = "Museum Jenderal Soedirman adalah museum sejarah yang didedikasikan untuk mengabadikan jasa dan perjuangan Panglima Besar Jenderal Soedirman, putra asli Banyumas. Museum ini menyimpan koleksi benda bersejarah, artefak, foto dokumentasi, dan replika yang menceritakan perjalanan hidup beliau dari masa kecil hingga memimpin perang gerilya. Wajib dikunjungi bagi siapa pun yang ingin mendalami sejarah perjuangan bangsa Indonesia.",
            location = "Jalan Soedirman, Purwokerto",
            ticketPrice = 30000,
            rating = 4.4f,
            imageUrl = "https://assetd.kompas.id/gN0NP7_gGKIuU8eSlwhGL_7gUqM=/1024x683/smart/filters:format(webp):quality(80)/https://asset.kgnewsroom.com/photo/pre/2022/11/28/7134a1b6-e37d-43ea-aef3-0d33f3c8152f_jpg.jpg",
            galleryImages = listOf(
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/objek_wisata/galeri/1630547251.JPG",
                "https://radarbanyumas.disway.id/upload/3506bb81891ab8e7cbda4b95629ef3e1.jpg"
            ),
            facilities = listOf("Toilet", "Parkir", "Cafe", "Perpustakaan"),
            latitude = -7.4301,
            longitude = 109.2398
        ),
        Wisata(
            id = 11,
            name = "Desa Wisata Ketenger",
            category = "Desa Wisata",
            description = "Desa Wisata Ketenger menawarkan pengalaman autentik hidup di pedesaan Jawa yang masih menjaga tradisi dan kearifan lokal dengan sangat baik. Pengunjung dapat belajar langsung tentang pertanian tradisional, kerajinan tangan lokal, adat istiadat masyarakat, hingga mencicipi kuliner desa yang lezat. Suasana pedesaan yang asri, ramah, dan penuh kehangatan menjadikan Ketenger destinasi wisata yang menyentuh hati dan berkesan mendalam.",
            location = "Desa Ketenger, Banyumas",
            ticketPrice = 20000,
            rating = 4.5f,
            imageUrl = "https://static.promediateknologi.id/crop/0x0:0x0/1200x0/webp/photo/p1/396/2023/12/23/desa-wisata-ketenger-1363456125.jpg",
            galleryImages = listOf(
                "https://wahananews.co/photo/berita/dir052022/desa-wisata-ketenger-miliki-panorama-alam-asri-khas-pedesaan-seperti-swiss_oNkZELh2i5.jpg",
                "https://img.inews.co.id/media/600/files/inews_new/2018/11/16/ketenger1.jpg"
            ),
            facilities = listOf("Toilet", "Parkir", "Rumah Makan", "Homestay", "Area Outbound"),
            latitude = -7.2958,
            longitude = 109.2146
        ),
        Wisata(
            id = 12,
            name = "Taman Andhang Pangrenan",
            category = "Taman",
            description = "Taman Andhang Pangrenan adalah taman rekreasi tematik yang menawarkan berbagai wahana dan atraksi menarik untuk seluruh anggota keluarga. Dengan konsep unik yang memadukan area bermain, ruang terbuka hijau, dan berbagai spot foto estetik, taman ini menjadi destinasi favorit wisatawan lokal maupun dari luar kota. Suasananya yang hidup dan ramai namun tetap nyaman menjadikannya pilihan sempurna untuk melepas penat.",
            location = "Jalan Andhang, Purwokerto",
            ticketPrice = 60000,
            rating = 4.7f,
            imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTYPLVrDt5vyadBiIrMcnxzHtpVSmFnMGFL0g&s",
            galleryImages = listOf(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQkZ8sPohsP1vuBAyABIxuLqPYpFllW2hrg3w&s",
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/taman-andhang-pangrenan.jpg"
            ),
            facilities = listOf("Toilet", "Parkir", "Restoran", "ATM", "Toko Souvenir"),
            latitude = -7.4217,
            longitude = 109.2351
        ),
        Wisata(
            id = 13,
            name = "Small World Purwokerto",
            category = "Wisata Keluarga",
            description = "Small World Purwokerto adalah taman miniatur edukatif yang menampilkan replika berbagai landmark terkenal dari seluruh penjuru dunia dalam skala yang diperkecil namun sangat detail dan memukau. Cocok untuk edukasi anak-anak tentang geografi dan bangunan bersejarah dunia, sekaligus menjadi destinasi foto yang menarik bagi semua kalangan. Pengalaman keliling dunia dalam satu taman yang menyenangkan dan informatif.",
            location = "Jalan Raya Purwokerto, Banyumas",
            ticketPrice = 45000,
            rating = 4.5f,
            imageUrl = "https://img2.beritasatu.com/cache/investor/480x310-3/1631431145.jpg",
            galleryImages = listOf(
                "https://jatengtravelguide.info/images/1665716786.png",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQtBcHtp08Xhhl9UHtqKwMnDDjs8shvI5f3nQ&s"
            ),
            facilities = listOf("Toilet", "Parkir", "Cafe", "Area Bermain", "Toko Mainan"),
            latitude = -7.4252,
            longitude = 109.2169
        ),
        Wisata(
            id = 14,
            name = "Menara Pandang Teratai",
            category = "Hidden Gem",
            description = "Menara Pandang Teratai adalah hidden gem Banyumas yang menawarkan pemandangan unik dari sebuah menara tinggi yang menghadap langsung ke danau penuh hamparan bunga teratai berwarna-warni. Kombinasi antara arsitektur menara yang elegan dengan keindahan danau teratai menciptakan panorama yang sangat fotogenik dan eksotis. Destinasi ini sangat cocok untuk fotografi, relaksasi sore hari, dan menikmati keindahan alam yang berbeda dari tempat lainnya.",
            location = "Desa Ajibarang, Banyumas",
            ticketPrice = 25000,
            rating = 4.6f,
            imageUrl = "https://www.jogjasuper.co.id/wp-content/uploads/2024/11/Menara-Pandang-Teratai.jpg",
            galleryImages = listOf(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSkLDXInqqcm5Vquv_UJ-Y8kU3F8H5cG6c-Iw&s",
                "https://asset.kompas.com/crops/4lwSYEJ1LY1N6SrXs6WXpzkCRfs=/122x2:1280x774/1200x800/data/photo/2023/11/11/654f9e00d9ccd.jpg",
                "https://ik.imagekit.io/tvlk/blog/2025/05/Daya-Tarik-Utama-Menara-Pandang-Purwokerto.jpg?tr=q-70,c-at_max,w-1000,h-600"
            ),
            facilities = listOf("Toilet", "Parkir", "Cafe", "Area Fotografi"),
            latitude = -7.4239,
            longitude = 109.0395
        ),
        Wisata(
            id = 15,
            name = "Curug Bayan",
            category = "Curug",
            description = "Curug Bayan adalah air terjun yang dikelilingi tebing batu kokoh nan menawan, menghadirkan panorama alam yang dramatis dan memesona bagi para pecinta petualangan. Aliran airnya yang deras dan jernih jatuh ke kolam alami di bawahnya, menciptakan suasana yang menyegarkan dan penuh energi alam. Jalur trekking menuju Curug Bayan juga melewati hutan tropis yang rapat, menambah kesan petualangan yang sesungguhnya.",
            location = "Desa Bayan, Banyumas",
            ticketPrice = 28000,
            rating = 4.4f,
            imageUrl = "https://visitjawatengah.jatengprov.go.id/assets/images/f2485019-bb7c-4460-8a39-988ffe1aba1e.jpg",
            galleryImages = listOf(
                "https://awsimages.detik.net.id/community/media/visual/2024/06/28/curug-bayan-banyumas_169.jpeg?w=1200",
                "https://travelspromo.com/wp-content/uploads/2020/06/curug-bayan-banyumas-Yudi-Syahrullah.jpg"
            ),
            facilities = listOf("Toilet", "Parkir Gratis", "Warung", "Area Camping"),
            latitude = -7.2829,
            longitude = 109.1957
        ),
        Wisata(
            id = 16,
            name = "Curug Gede",
            category = "Curug",
            description = "Curug Gede adalah salah satu air terjun paling populer dan mudah diakses di kawasan Baturraden, dengan kolam penampungan air yang luas dan dikelilingi pemandangan alam yang asri dan menyegarkan. Debit airnya yang besar menciptakan suasana yang dramatis dan menyejukkan, menjadikannya destinasi wajib bagi wisatawan lokal maupun luar kota. Fasilitas yang tersedia cukup lengkap sehingga nyaman dikunjungi bersama keluarga maupun rombongan.",
            location = "Desa Melung, Kec. Kedungbanteng, Kabupaten Banyumas",
            ticketPrice = 10000,
            rating = 4.6f,
            imageUrl = "https://nativeindonesia.com/foto/2022/06/curug-yang-masih-perawan.jpg",
            galleryImages = listOf(
                "https://nativeindonesia.com/foto/2022/06/berfoto-bersama-curug.jpg",
                "https://www.jogjasuper.co.id/wp-content/uploads/2024/11/wisata-Curug-Gede.jpg"
            ),
            facilities = listOf("Toilet", "Warung Makan", "Parkir", "Gazebo"),
            latitude = -7.3296,
            longitude = 109.2068
        ),
        Wisata(
            id = 17,
            name = "Curug Nangga",
            category = "Curug",
            description = "Curug Nangga adalah salah satu air terjun paling ikonik di Banyumas berkat keunikannya yang memiliki tujuh tingkatan undakan air terjun yang berurutan dan saling menyambung, menciptakan pemandangan yang sangat eksotis dan memukau. Bebatuan alami besar yang tersebar di sekitar aliran air, dipadukan dengan suasana pedesaan lereng Gunung Slamet yang masih sangat asri, menjadikan Curug Nangga sebagai surga fotografi alam yang tiada duanya di Banyumas.",
            location = "Desa Petahunan, Kec. Pekuncen, Kabupaten Banyumas",
            ticketPrice = 10000,
            rating = 4.8f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/curug-nangga.png",
            galleryImages = listOf(
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/curug-nangga.png",
                "https://www.newshanter.com/wp-content/uploads/2020/08/WhatsApp-Image-2020-08-03-at-17.26.14.jpeg"
            ),
            facilities = listOf("Toilet", "Area Parkir", "Warung Wisata", "Spot Foto", "Gazebo"),
            latitude = -7.3447,
            longitude = 109.1559
        ),
        Wisata(
            id = 18,
            name = "Bukit Tengtung Baturraden",
            category = "Taman",
            description = "Bukit Tengtung adalah destinasi wisata populer di Baturraden yang menawarkan pengalaman camping modern dengan dua panorama memukau: pemandangan Gunung Slamet yang megah saat siang hari dan kerlap-kerlip gemerlap lampu kota Purwokerto yang indah di malam hari. Camping ground yang nyaman dan terorganisir dengan baik menjadikan Bukit Tengtung pilihan favorit para camper pemula maupun berpengalaman yang ingin menikmati keindahan alam Banyumas dari ketinggian.",
            location = "Karangsalam, Baturraden",
            ticketPrice = 10000,
            rating = 4.4f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/bukit-tengtung.png",
            galleryImages = listOf(
                "https://djavatoday.com/wp-content/uploads/2024/12/tengtung.jpg",
                "https://jogja.disway.id/upload/7938d17f0911d6b41c8753c622a47352.jpg",
                "https://radarbanyumas.disway.id//upload/80d3f323f620c2faa35256fc2a36e1b8.jpg"
            ),
            facilities = listOf("Camping Ground", "Playground", "Mushola", "Warung", "Toilet"),
            latitude = -7.3318,
            longitude = 109.2142
        ),
        Wisata(
            id = 19,
            name = "Telaga Kumpe",
            category = "Pegunungan",
            description = "Telaga Kumpe adalah danau alami yang tersembunyi di dataran tinggi lereng Gunung Slamet, memancarkan suasana sunyi, syahdu, dan sering diselimuti kabut tipis yang menciptakan nuansa mistis dan magis yang memukau. Pengunjung dapat bersantai menikmati ketenangan telaga, menaiki perahu dayung tradisional melintasi permukaannya yang tenang, atau sekadar piknik sambil menghirup udara pegunungan yang segar dan bersih. Surga tersembunyi yang sempurna untuk melepas penat jauh dari hiruk pikuk kota.",
            location = "Dusun III, Gununglurah, Kec. Cilongok, Kabupaten Banyumas",
            ticketPrice = 10000,
            rating = 4.7f,
            imageUrl = "https://asset.kompas.com/crops/EzMOwBVHaGLDzFk1c3y-uIoUrnA=/0x43:700x393/1200x800/data/photo/2024/03/06/65e88e2777c43.jpg",
            galleryImages = listOf(
                "https://ik.imagekit.io/tvlk/blog/2024/05/shutterstock_1924134260.jpg?tr=q-70,c-at_max,w-1000,h-600",
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/telaga-kumpe.png"
            ),
            facilities = listOf("Toilet", "Sewa Perahu Dayung", "Warung Kopi", "Area Parkir", "Camping Ground"),
            latitude = -7.3357,
            longitude = 109.1018
        ),
        Wisata(
            id = 20,
            name = "Curug Pete",
            category = "Curug",
            description = "Curug Pete adalah air terjun tersembunyi yang menawarkan ketenangan sejati di tengah rimbunnya pepohonan lereng Baturraden, dengan aliran air yang jernih dan dingin serta suasana yang masih sangat alami dan belum banyak terjamah. Perjalanan trekking singkat untuk mencapai curug ini melewati jalur hutan yang asri dan menyegarkan. Tempat ideal bagi mereka yang mencari pelarian dari keramaian dan ingin menikmati kesegaran alam yang autentik.",
            location = "Kemutug Lor, Baturraden",
            ticketPrice = 5000,
            rating = 4.7f,
            imageUrl = "https://static.promediateknologi.id/crop/0x0:0x0/1200x0/webp/photo/p1/328/2025/09/13/WhatsApp-Image-2025-09-12-at-222255-2741622938.jpeg",
            galleryImages = listOf(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcToK8XMgTJWi5fsvuy32aJHyzWcAWOk1XpzCA&s",
                "https://bmstv.id/wp-content/uploads/2026/01/WhatsApp-Image-2026-01-17-at-16.51.42.jpeg"
            ),
            facilities = listOf("Area Parkir", "Jalur Trekking", "Spot Foto", "Warung"),
            latitude = -7.2838,
            longitude = 109.2051
        ),
        Wisata(
            id = 21,
            name = "Dermaga Tambaknegara",
            category = "Wisata Keluarga",
            description = "Dermaga Tambaknegara adalah destinasi wisata tepi Sungai Serayu yang menawarkan pemandangan air yang luas dan menenangkan, wahana perahu motor yang seru, serta area bersantai yang nyaman untuk menghabiskan waktu bersama keluarga di akhir pekan. Suasana pinggir sungai yang sejuk dan pemandangan alam khas pedesaan Banyumas memberikan pengalaman wisata yang menyenangkan dan berbeda dari destinasi lainnya. Cocok untuk semua usia, dari anak-anak hingga lansia.",
            location = "Desa Tambaknegara, Kec. Rawalo, Banyumas",
            ticketPrice = 10000,
            rating = 4.4f,
            imageUrl = "https://asset.tribunnews.com/H6K-yHSNl84FQP6x5Kc37r6Ewzk=/1200x675/filters:upscale():quality(30):format(webp):focal(0.5x0.5:0.5x0.5)/banyumas/foto/bank/originals/dermaga-wisata-sungai-serayu-di-desa-tambaknegara-rawalo-banyuma.jpg",
            galleryImages = listOf(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRKOP6MIfG4L7jqCfaCMqSRnn6JGnADpo68Sw&s",
                "https://asset.tribunnews.com/J03CEBbbfJqjtiTVcultzMdGvfw=/1200x675/filters:upscale():quality(30):format(webp):focal(0.5x0.5:0.5x0.5)/banyumas/foto/bank/originals/dermaga-dan-kapal-wisata-susur-sungai-serayu-banyumas-mulai-beroperasi-selasa-5102021.jpg"
            ),
            facilities = listOf("Toilet", "Parkir", "Warung Makan", "Sewa Perahu", "Spot Foto"),
            latitude = -7.5812,
            longitude = 109.0876
        ),
        Wisata(
            id = 22,
            name = "Curug Song Kalisalak",
            category = "Curug",
            description = "Curug Song Kalisalak adalah destinasi wisata yang sangat unik karena secara cerdas menggabungkan kesejukan air terjun alami yang dikelilingi hutan pinus luas dengan berbagai wahana rekreasi modern seperti sepeda gantung, flying fox, jembatan gantung, hingga mini zoo dalam satu kawasan yang terpadu. Kombinasi antara alam yang indah dan fasilitas hiburan yang lengkap menjadikan Curug Song destinasi favorit yang mampu memuaskan semua kalangan, dari pecinta alam sejati hingga keluarga dengan anak-anak.",
            location = "Desa Kalisalak, Kec. Kebasen, Kabupaten Banyumas",
            ticketPrice = 13000,
            rating = 4.7f,
            imageUrl = "https://salsawisata.com/wp-content/uploads/2023/02/Curug-Song-Banyumas.jpg",
            galleryImages = listOf(
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/curug-song.png",
                "https://travelspromo.com/wp-content/uploads/2021/01/jalur-trekking-yang-aman-dan-nyaman-Bandang-Darmawan.jpg"
            ),
            facilities = listOf("Toilet", "Area Parkir Luas", "Wahana Outbound", "Warung Makan", "Camping Ground", "Mushola"),
            latitude = -7.5342,
            longitude = 109.1463
        ),
        Wisata(
            id = 23,
            name = "Safari See to Sky",
            category = "Pegunungan",
            description = "Safari See to Sky adalah destinasi wisata modern kekinian yang berdiri megah di kawasan dataran tinggi strategis Baturraden, menawarkan sensasi petualangan visual yang mendebarkan melalui jembatan kaca transparan yang menggantung dramatis di atas jurang. Dari jembatan ini, pengunjung dapat menikmati panorama lembah hijau dan perbukitan Banyumas yang luar biasa indah dari ketinggian. Spot ini menjadi ikon wisata adrenalin sekaligus fotografi terpopuler di Banyumas saat ini.",
            location = "Kawasan Limpakuwus, Kec. Sumbang, Kabupaten Banyumas",
            ticketPrice = 20000,
            rating = 4.7f,
            imageUrl = "https://radarbanyumas.disway.id/upload/233551ac2ff36e7bec8e92ec7eac682d.jpg",
            galleryImages = listOf(
                "https://nativeindonesia.com/foto/2022/07/fasilitas-safari-see-to-sky.jpg",
                "https://img.inews.co.id/media/600/files/networks/2023/10/22/eb22a_gunung-slamet.jpeg"
            ),
            facilities = listOf("Toilet", "Jembatan Kaca", "Cafe Populer", "Spot Foto Selfie", "Area Parkir"),
            latitude = -7.2689,
            longitude = 109.2025
        ),
        Wisata(
            id = 24,
            name = "Alas Pitu Baturraden",
            category = "Taman",
            description = "Alas Pitu Baturraden merupakan kawasan wisata alam asri yang tersembunyi di balik rimbunnya vegetasi lereng pegunungan Banyumas, menawarkan pengalaman wisata petualangan murni yang menyatu dengan ekosistem hutan pinus purba. Udara yang segar, suasana yang tenang, serta lanskap hutan yang memanjakan mata menjadikan Alas Pitu pilihan tepat untuk melarikan diri dari kepadatan kota dan meresapi kedamaian alam sejati.",
            location = "Karangmangu, Baturraden",
            ticketPrice = 10000,
            rating = 4.4f,
            imageUrl = "https://www.goersapp.com/blog/wp-content/uploads/2025/11/Rekomendasi-Tempat-di-Sekitar-Alas-Pitu.webp",
            galleryImages = listOf(
                "https://www.goersapp.com/blog/wp-content/uploads/2025/11/Rekomendasi-Tempat-di-Sekitar-Alas-Pitu.webp",
                "https://rricoid-assets.obs.ap-southeast-4.myhuaweicloud.com/berita/Purwokerto/o/1755836920294-WhatsApp_Image_2025-08-20_at_13.57.11/y13fkcbp2lfce32.jpeg"
            ),
            facilities = listOf("Area Parkir", "Spot Foto", "Warung Kuliner", "Gazebo"),
            latitude = -7.2994,
            longitude = 109.2178
        ),
        Wisata(
            id = 25,
            name = "Manggala Ranch",
            category = "Wisata Keluarga",
            description = "Manggala Ranch, yang dijuluki 'New Zealand-nya Banyumas', menyuguhkan mahakarya lanskap agrowisata berupa hamparan bukit padang rumput hijau yang luas dan bergelombang layaknya peternakan dataran tinggi Selandia Baru. Pengunjung dapat berfoto di tengah padang rumput nan indah, menikmati pemandangan alam terbuka yang lega, serta merasakan kesegaran udara pegunungan yang murni. Destinasi ini sangat populer sebagai lokasi foto prewedding dan wisata keluarga.",
            location = "Tumiyang, Kec. Pekuncen, Kabupaten Banyumas",
            ticketPrice = 15000,
            rating = 4.6f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/menggala-ranch.png",
            galleryImages = listOf(
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/menggala-ranch.png",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSRLvbFXsZIOWiJgqaNWqRmOq3ljsOSN7XxSw&s"
            ),
            facilities = listOf("Toilet", "Area Gembala", "Warung Kecil", "Spot Foto Bukit", "Parkir Kendaraan"),
            latitude = -7.3579,
            longitude = 109.1054
        ),
        Wisata(
            id = 26,
            name = "Pagubugan Melung",
            category = "Wisata Keluarga",
            description = "Pagubugan Melung adalah destinasi wisata pedesaan berbasis alam yang menawarkan sensasi unik berendam dan berenang tepat di tengah-tengah hamparan sawah terasering yang hijau dan indah dengan latar Gunung Slamet yang megah. Konsep kolam renang alami yang menyatu dengan alam persawahan menciptakan pengalaman wisata yang segar, berbeda, dan sangat instagramable. Sangat cocok untuk wisata keluarga dan anak-anak yang ingin mengenal alam desa.",
            location = "Desa Melung, Kec. Kedungbanteng, Kabupaten Banyumas",
            ticketPrice = 10000,
            rating = 4.8f,
            imageUrl = "https://static.promediateknologi.id/crop/0x0:0x0/1200x0/webp/photo/p1/09/2024/11/01/31jjalanjalankolamrenang-K37-pwk-14JPG-2676766298.jpg",
            galleryImages = listOf(
                "https://asset.kompas.com/crops/6knEoQamZtXejg_Zpu8qkhiuCOc=/8x11:1265x849/1200x800/data/photo/2024/06/01/665b25de1f696.jpeg",
                "https://awsimages.detik.net.id/community/media/visual/2024/06/26/pagubugan-melung-di-banyumas_169.png?w=1200"
            ),
            facilities = listOf("Toilet", "Kolam Renang Sawah", "Gazebo", "Warung Tradisional", "Spot Foto"),
            latitude = -7.3586,
            longitude = 109.1913
        ),
        Wisata(
            id = 27,
            name = "Curug Kanesia",
            category = "Curug",
            description = "Curug Kanesia adalah rahasia alam yang tersembunyi jauh di dalam rimbunnya hutan hujan tropis lereng Gunung Slamet, memancarkan pesona magis sebagai oasis kedamaian yang belum banyak terjamah wisatawan. Air terjunnya yang jernih dan tenang mengalir di antara bebatuan berlumut hijau yang menambah kesan alami dan mistis. Bagi pencinta alam sejati yang ingin merasakan kesunyian dan kemurnian alam, Curug Kanesia adalah pilihan yang sempurna.",
            location = "Kawasan Lereng Gunung Slamet, Banyumas",
            ticketPrice = 10000,
            rating = 4.5f,
            imageUrl = "https://ik.imagekit.io/tvlk/dam/i/01kj4s27g1yyge9tmj3ep5smvw.png",
            galleryImages = listOf(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSIafXR41any3IifiZ-0yn--A4S2Zrq4Sos-Q&s",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQINIV0-CnoOrFubfZZ6dFyeVw8hH0Jc-pGkA&s"
            ),
            facilities = listOf("Toilet", "Jalur Trekking Alami", "Warung Warga"),
            latitude = -7.3124,
            longitude = 109.1835
        ),
        Wisata(
            id = 28,
            name = "Baturraden Adventure Forest",
            category = "Edukasi",
            description = "Baturraden Adventure Forest (BAF) adalah kawasan ekowisata dan pusat pelatihan petualangan luar ruangan terpadu yang memanfaatkan keasrian hutan pinus lereng selatan Gunung Slamet. Menawarkan berbagai aktivitas seru mulai dari outbound, trekking, hingga camping dengan fasilitas yang memadai dan dipandu oleh pemandu profesional berpengalaman. Tempat ini ideal untuk kegiatan team building, sekolah alam, maupun liburan petualangan yang penuh tantangan.",
            location = "Karangsalam, Baturraden",
            ticketPrice = 35000,
            rating = 4.7f,
            imageUrl = "https://radarbanyumas.disway.id/upload/c572e1957a3376bbfdc698e5b624d979.jpg",
            galleryImages = listOf(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSTlry0O6B4WDya8JewiSyKJwxGppfBZM-Z_w&s",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ-JtKbVU11f-sr2Bz8z3Ef3B3xzI56m4lAsA&s"
            ),
            facilities = listOf("Outbound Area", "Trekking Track", "Camping Ground", "Toilet", "Pemandu Profesional"),
            latitude = -7.2978,
            longitude = 109.2149
        ),
        Wisata(
            id = 29,
            name = "Taman Mas Kemambang",
            category = "Taman",
            description = "Taman Mas Kemambang adalah ruang publik hijau kontemporer yang terletak strategis di jantung kota Purwokerto Utara, menghadirkan taman rekreasi keluarga terpadu dengan danau buatan yang indah dan berbagai fasilitas modern. Tersedia jogging track, playground anak, dermaga apung, hingga area kuliner yang ramai dan menyenangkan. Menjadi ruang bersosialisasi favorit warga Purwokerto untuk berolahraga, bersantai, dan menikmati udara segar di tengah kota.",
            location = "Karangwangkul, Purwokerto Utara",
            ticketPrice = 10000,
            rating = 4.5f,
            imageUrl = "https://radarbanyumas.disway.id//upload/2761377d3b801c600b54092e1c375dc2.png",
            galleryImages = listOf(
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/objek_wisata/galeri/1650860506.JPG",
                "https://static.republika.co.id/uploads/images/inpicture_slide/lokawisata-balai-taman-mas-kemambang-banyumas_220211151207-338.jpg",
                "https://radarbanyumas.disway.id/upload/b4899f190f6f66af6190569a5928b227.jpg"
            ),
            facilities = listOf("Jogging Track", "Playground", "Dermaga Apung", "Warung Kuliner", "Toilet", "Mushola"),
            latitude = -7.4211,
            longitude = 109.2474
        ),
        Wisata(
            id = 30,
            name = "Taman Edukasi Sumber Air",
            category = "Taman",
            description = "Taman Edukasi Sumber Air (TESDA) adalah ruang terbuka hijau tematik yang secara harmonis memadukan fungsi estetika taman kota dengan misi edukasi ekologis pentingnya melestarikan sumber mata air alami. Pengunjung dapat belajar tentang siklus air, pentingnya penghijauan, dan upaya pelestarian lingkungan hidup melalui papan informasi yang menarik dan interaktif. Sangat cocok untuk kunjungan edukatif bersama anak-anak dan pelajar.",
            location = "Purwokerto Utara, Kabupaten Banyumas",
            ticketPrice = 5000,
            rating = 4.4f,
            imageUrl = "https://assets-a1.kompasiana.com/items/album/2021/06/05/snapshot931-60bb8b3f8ede485b796650b2.png?t=o&v=1200",
            galleryImages = listOf(
                "https://radarbanyumas.disway.id/upload/2019/02/Rumput-Liar-Penuhi-Taman-TESDA-yang-Tanpa-Penjagaan.jpg",
                "https://imgcdn.espos.id/@espos/images/2021/07/Pemandangan-Taman-Edukasi-Sumber-Daya-Air-TESDA-Banyumas.jpg?quality=60"
            ),
            facilities = listOf("Area Bermain Anak", "Papan Informasi Edukasi", "Bangku Taman", "Toilet"),
            latitude = -7.4326,
            longitude = 109.2431
        ),
        Wisata(
            id = 31,
            name = "Curug Sendang Bidadari",
            category = "Curug",
            description = "Curug Sendang Bidadari memancarkan pesona visual geologis yang sangat eksotis, menampilkan aliran air terjun murni yang bermuara langsung ke dalam lubuk alami berdiameter lebar dengan air yang jernih kehijauan. Tebing batu purba yang melingkupinya bagaikan amphitheater alam yang megah dan misterius. Kolam alaminya yang dalam dan tenang menjadi spot snorkeling dan berenang yang digemari wisatawan petualang.",
            location = "Desa Karangsalam, Kec. Baturraden, Kabupaten Banyumas",
            ticketPrice = 10000,
            rating = 4.6f,
            imageUrl = "https://radarbanyumas.disway.id/upload/fecfa4253605a847fb86c6ede3771d3e.jpeg",
            galleryImages = listOf(
                "https://cdn1-production-images-kly.akamaized.net/dOy_RMHltCPyQqO0eJB0yAyF2hA=/1280x720/smart/filters:quality(75):strip_icc()/kly-media-production/medias/1154528/original/059871100_1456482681-sendangbidadaricov.jpg",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSwpTdRSLsDDgrG9KkC3EuOBeO1NvBQtm_aSg&s"
            ),
            facilities = listOf("Toilet", "Warung Makan Tradisional", "Penyewaan Pelampung Ban"),
            latitude = -7.2875,
            longitude = 109.2062
        ),
        Wisata(
            id = 32,
            name = "Bukit Cendana",
            category = "Camping",
            description = "Bukit Cendana adalah surga perkemahan bertingkat yang paling favorit di kalangan pencinta alam Banyumas, menawarkan sensasi menginap yang damai di tengah keasrian alam pegunungan dengan pemandangan lembah hijau yang memanjakan mata. Camping ground berlevel-level di antara pepohonan pinus besar menciptakan suasana yang romantis dan menenangkan di malam hari. Sunrise dari puncak Bukit Cendana menjadi momen tak terlupakan bagi para pengunjung.",
            location = "Kawasan Baturraden, Banyumas",
            ticketPrice = 15000,
            rating = 4.6f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/bukit-cendana.jpg",
            galleryImages = listOf(
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/bukit-cendana.jpg",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT7N1mP9Dq7Qy1GgP3J6QfYv5R7m8J4ZrQ2Yg&s"
            ),
            facilities = listOf("Camping Ground", "Toilet", "Gazebo", "Warung", "Spot Sunrise"),
            latitude = -7.2871,
            longitude = 109.2079
        ),
        Wisata(
            id = 33,
            name = "Kebun Raya Baturraden",
            category = "Wisata Edukasi",
            description = "Kebun Raya Baturraden adalah pusat konservasi botani berskala nasional yang didedikasikan untuk melindungi keanekaragaman flora dataran tinggi lereng selatan Gunung Slamet. Di sini pengunjung dapat mengeksplorasi ratusan koleksi tanaman langka dan endemik Indonesia, belajar tentang ekosistem hutan hujan tropis, serta menikmati keindahan taman botani yang terawat dengan baik. Destinasi yang sempurna untuk wisata edukasi dan penelitian ilmiah.",
            location = "Jl. Pancuran Tujuh, Wanawisata Baturraden",
            ticketPrice = 15000,
            rating = 4.6f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/kebun-raya-baturraden.png",
            galleryImages = listOf(
                "https://www.kemutuglor-baturraden.desa.id/wp-content/uploads/Mengenal-Lebih-Dekat-Balai-Kebun-Raya-Baturraden-Banyumas.jpeg",
                "https://busdiscovery.id/wp-content/uploads/2024/06/kebun-raya-baturraden.jpg",
                "https://javawisata.com/wp-content/uploads/2021/01/Kebun-Raya-Baturaden.jpg"
            ),
            facilities = listOf("Greenhouse", "Toilet", "Area Parkir", "Papan Informasi Tanaman"),
            latitude = -7.3392,
            longitude = 109.2224
        ),
        Wisata(
            id = 34,
            name = "Taman Botani Baturraden",
            category = "Taman",
            description = "Taman Botani Baturraden menyajikan konsep revolusioner pariwisata botani modern dengan empat kubah kaca tematik berdesain arsitektur kontemporer yang memamerkan koleksi tanaman hias kelas dunia. Setiap kubah menghadirkan ekosistem yang berbeda, mulai dari tanaman tropis, kaktus, hingga bunga-bunga eksotis dari berbagai belahan dunia. Tempat ini menjadi perpaduan sempurna antara ilmu pengetahuan alam dan keindahan estetika yang menawan.",
            location = "Jl. Raya Baturraden, Karangmangu",
            ticketPrice = 20000,
            rating = 4.7f,
            imageUrl = "https://radarbanyumas.disway.id/upload/d18b62e6eff51f9bf6aa3f342cd9d356.jpg",
            galleryImages = listOf(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQUDBEXNDBw7Nw8iXkOtqbvjNkhzMeF9EWXMw&s",
                "https://asset.kompas.com/crops/SQjbWUVze-YoIn04en8G6oYvSbY=/0x84:1000x751/750x500/data/photo/2023/12/17/657ed9df16dc3.jpg"
            ),
            facilities = listOf("Greenhouse", "Spot Foto", "Toilet", "Parkir", "Cafe"),
            latitude = -7.3347,
            longitude = 109.2196
        ),
        Wisata(
            id = 35,
            name = "Taman Panemon",
            category = "Wisata Keluarga",
            description = "Taman Panemon adalah destinasi wisata keluarga paling hits di Banyumas yang menyuguhkan konsep pemandian air terbuka spektakuler di kawasan Desa Windujaya dengan latar hamparan sawah hijau dan kemegahan Gunung Slamet di kejauhan. Kolam renang yang bersih dan segar dikelilingi panorama alam terbuka yang memanjakan, menciptakan pengalaman berenang yang unik dan tak terlupakan. Pilihan sempurna untuk bersantai bersama keluarga di akhir pekan.",
            location = "Desa Windujaya, Kec. Kedungbanteng",
            ticketPrice = 10000,
            rating = 4.7f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/taman-panemon.jpg",
            galleryImages = listOf(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQMqYmVpJHeGaEub_f7WmMqdMn220rZCH85wg&s",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTfqmbgwxqssciJRH_AEgfjkRT_-oU-y-k7QQ&s"
            ),
            facilities = listOf("Kolam Renang", "Area Bilas", "Warung Makan", "Parkir Luas"),
            latitude = -7.3508,
            longitude = 109.1915
        ),
        Wisata(
            id = 36,
            name = "Curug Telu",
            category = "Curug",
            description = "Curug Telu menyajikan fenomena hidrologi alam yang sangat unik dan memukau berupa tiga aliran air terjun alami berukuran sedang yang mengalir turun secara simultan dari celah tebing batu purba yang sama, lalu bermuara ke satu kolam alami yang jernih dan segar. Keunikan formasi tiga air terjun sejajar ini menjadikannya destinasi yang berbeda dari curug-curug lainnya dan sangat menarik untuk diabadikan dalam foto.",
            location = "Karangsalam, Baturraden",
            ticketPrice = 7000,
            rating = 4.6f,
            imageUrl = "https://img.inews.co.id/media/1200/files/inews_new/2018/06/09/curugtelu.jpg",
            galleryImages = listOf(
                "https://visitjawatengah.jatengprov.go.id/assets/images/9c3e2dbd-dc43-4e89-bd60-4f515e34bf51.jpg",
                "https://assets.pikiran-rakyat.com/crop/0x0:0x0/750x500/photo/2023/05/21/2972986873.jpg"
            ),
            facilities = listOf("Toilet", "Parkir", "Warung", "Gazebo"),
            latitude = -7.2938,
            longitude = 109.2148
        ),
        Wisata(
            id = 37,
            name = "Watu Meja",
            category = "Pegunungan",
            description = "Bukit Watu Meja adalah salah satu titik pandang lanskap terbaik di wilayah Kebasen, menyajikan panorama alam yang dramatis berupa lekukan eksotis aliran Sungai Serayu yang membelah tebing-tebing bukit karst hijau dari ketinggian. Pemandangan sungai berwarna biru kehijauan yang berkelok di antara perbukitan menciptakan komposisi visual yang luar biasa indah, terutama saat matahari terbit dan terbenam. Destinasi yang sempurna bagi fotografer lanskap dan pecinta alam.",
            location = "Tumiyang, Kebasen, Banyumas",
            ticketPrice = 5000,
            rating = 4.7f,
            imageUrl = "https://www.gotravelly.com/blog/wp-content/uploads/2018/08/bukit-watu-meja.jpg",
            galleryImages = listOf(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT8-0UJ91zH0qDbHC5tealk-B5djb657WOFZw&s",
                "https://radarbanyumas.disway.id/upload/dad6bfd5f50031ea7732341bd492dafe.jpg"
            ),
            facilities = listOf("Toilet", "Area Parkir", "Spot Foto", "Gazebo"),
            latitude = -7.5471,
            longitude = 109.1246
        ),
        Wisata(
            id = 38,
            name = "Pemandian Air Panas Kalibacin",
            category = "Pemandian Air Panas",
            description = "Pemandian Air Panas Kalibacin adalah situs wisata kesehatan yang paling legendaris di Banyumas, menawarkan pengalaman berendam di air panas alami mengandung belerang yang telah terbukti secara tradisional berkhasiat menyehatkan kulit, meredakan nyeri sendi, dan melancarkan sirkulasi darah. Dengan suasana yang tenang dan alami di kawasan Rawalo, tempat ini cocok untuk relaksasi dan pemulihan stamina tubuh.",
            location = "Kalibacin, Rawalo, Banyumas",
            ticketPrice = 7000,
            rating = 4.3f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/objek_wisata/galeri/1632193646.jpg",
            galleryImages = listOf(
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/tirta-husada-kalibacin.jpg",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTenmv0EsoO7f9ZTnySjrAAsJ4U_NRVjmBP5w&s"
            ),
            facilities = listOf("Toilet", "Kamar Mandi Umum", "Parkir", "Warung"),
            latitude = -7.5824,
            longitude = 109.0698
        ),
        Wisata(
            id = 39,
            name = "Curug Pengantin",
            category = "Curug",
            description = "Curug Pengantin memancarkan pesona romantisme alam liar yang sangat memukau, menyandang nama unik karena memiliki formasi dua aliran air terjun kembar berskala identik yang mengalir jatuh secara berdampingan layaknya sepasang pengantin. Suasana di sekitarnya yang hijau, tenang, dan sejuk menambah kesan romantis dan damai. Destinasi yang cocok untuk pasangan, keluarga, maupun solo traveler yang mencari kedamaian di tengah alam.",
            location = "Baturraden, Banyumas",
            ticketPrice = 5000,
            rating = 4.6f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/curug-penganten-lumbir.png",
            galleryImages = listOf(
                "https://assets.pikiran-rakyat.com/crop/0x0:0x0/x/photo/2023/03/18/3038008037.jpeg",
                "https://djavatoday.com/wp-content/uploads/2024/06/penganten.jpg"
            ),
            facilities = listOf("Toilet", "Warung Kecil", "Jalur Trekking"),
            latitude = -7.2889,
            longitude = 109.2087
        ),
        Wisata(
            id = 40,
            name = "Damar Payung",
            category = "Camping",
            description = "Damar Payung adalah kawasan bumi perkemahan bertema alam estetik yang didirikan secara kreatif di bawah naungan rindangnya pohon-pohon pinus merkusi berukuran besar di wilayah Sumbang. Suasana camping yang tenang, temaram cahaya lampu di antara pepohonan besar, serta udara malam yang sejuk menciptakan pengalaman berkemah yang estetik dan menenangkan jiwa. Spot foto di antara batang-batang pinus besar juga menjadi daya tarik tersendiri.",
            location = "Sumbang, Kabupaten Banyumas",
            ticketPrice = 10000,
            rating = 4.7f,
            imageUrl = "https://awsimages.detik.net.id/community/media/visual/2020/08/31/curug-gede-damar-payung-4_169.jpeg?w=620",
            galleryImages = listOf(
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/damar-payung-adventure.png",
                "https://aabs.sch.id/wp-content/uploads/2022/11/DSC08021-101-scaled.jpg"
            ),
            facilities = listOf("Camping Ground", "Toilet", "Warung", "Spot Foto", "Parkir"),
            latitude = -7.2668,
            longitude = 109.1912
        ),
        Wisata(
            id = 41,
            name = "River Tubing Baturraden",
            category = "Petualang",
            description = "River Tubing Baturraden menghadirkan petualangan air penantang adrenalin yang luar biasa seru, memanfaatkan aliran deras Sungai Logawa yang berair murni dan jernih di kaki lereng Kedungbanteng. Peserta akan mengarungi jeram-jeram sungai menggunakan ban pelampung besar dengan didampingi pemandu berpengalaman yang memastikan keselamatan dan kenyamanan sepanjang perjalanan. Pengalaman river tubing ini menjadi aktivitas favorit kelompok remaja, keluarga, dan tim corporate outing.",
            location = "Area Sungai Logawa, Kedungbanteng, Banyumas",
            ticketPrice = 50000,
            rating = 4.8f,
            imageUrl = "https://asset.kompas.com/crops/J1nI7nLHbJLBmj92ZacHHO4W4YE=/0x6:1017x684/750x500/data/photo/2023/12/17/657f21d75c5f6.png",
            galleryImages = listOf(
                "https://asset.kompas.com/crops/PTvXN4wldHPsmtK-3WS1LV0jGCk=/0x13:1017x691/750x500/data/photo/2023/12/17/657f21d6dc10a.png",
                "https://statik.tempo.co/data/2014/03/01/id_268196/268196_620.jpg"
            ),
            facilities = listOf("Peralatan Tubing", "Pemandu", "Ruang Ganti", "Parkir", "Warung"),
            latitude = -7.3174,
            longitude = 109.1919
        ),
        Wisata(
            id = 42,
            name = "Curug Lawa",
            category = "Curug",
            description = "Curug Lawa adalah air terjun purba rahasia yang letaknya tersembunyi jauh di balik labirin tebing batu cadas berskala masif di pedalaman Kecamatan Cilongok. Perjalanan trekking menuju curug melewati jalur hutan yang menantang dan indah, memberikan sensasi petualangan autentik yang memuaskan jiwa penjelajah. Ketenangan dan kealamian Curug Lawa yang belum banyak tersentuh menjadikannya destinasi impian bagi pencinta alam sejati.",
            location = "Kecamatan Cilongok, Banyumas",
            ticketPrice = 5000,
            rating = 4.5f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/curug-lawa.png",
            galleryImages = listOf(
                "https://static.promediateknologi.id/crop/0x0:0x0/1200x0/webp/photo/p1/328/2025/09/30/WhatsApp-Image-2025-09-29-at-211222-1490327548.jpeg",
                "https://djavatoday.com/wp-content/uploads/2024/06/IMG-20240622-WA0026.jpg"
            ),
            facilities = listOf("Jalur Trekking", "Parkir"),
            latitude = -7.2926,
            longitude = 109.1104
        ),
        Wisata(
            id = 43,
            name = "Curug Ceheng",
            category = "Curug",
            description = "Curug Ceheng berdiri gagah di area perbatasan perkebunan tradisional dan hutan lindung terisolasi kawasan Gandatapa, memancarkan estetika air terjun yang artistik dengan formasi tebing berbentuk amfiteater alami yang dipenuhi lumut hijau tebal. Debit air yang deras dan suara gemuruh yang memenuhi seluruh lembah menciptakan suasana yang megah dan memukau. Menjadi favorit para fotografer alam yang memburu keindahan sudut-sudut curug yang dramatis.",
            location = "Gandatapa, Sumbang",
            ticketPrice = 5000,
            rating = 4.5f,
            imageUrl = "https://zjglidcehtsqqqhbdxyp.supabase.co/storage/v1/object/public/atourin/images/destination/banyumas/curug-ceheng-profile1672683867.jpeg?x-image-process=image/resize,p_100,limit_1/imageslim",
            galleryImages = listOf(
                "https://visitcentraljava.com/wp-content/uploads/2021/12/CURUG-CEHENG-2.jpg",
                "https://awsimages.detik.net.id/community/media/visual/2021/02/03/dev-segarnya-mandi-di-curug-ceheng-2.jpeg?w=600&q=90"
            ),
            facilities = listOf("Toilet", "Parkir", "Jalur Trekking"),
            latitude = -7.2788,
            longitude = 109.2261
        ),
        Wisata(
            id = 44,
            name = "Goa Maria Kaliori",
            category = "Religi",
            description = "Goa Maria Kaliori adalah destinasi wisata religi Katolik yang paling terkenal di Kabupaten Banyumas dan menjadi tempat ziarah favorit umat dari berbagai daerah di Jawa Tengah. Tempat suci ini memancarkan suasana yang sangat tenang, damai, dan penuh nuansa spiritual yang mendalam, dikelilingi taman religi yang terawat indah dan jalan salib yang bermakna. Kunjungan ke Goa Maria Kaliori memberikan ketenangan batin dan pengalaman spiritual yang tak terlupakan.",
            location = "Kaliori, Kec. Kalibagor, Kabupaten Banyumas",
            ticketPrice = 5000,
            rating = 4.7f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/objek_wisata/galeri/1630545935.jpg",
            galleryImages = listOf(
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/goa-maria-kaliori.jpg",
                "https://www.harapanrakyat.com/wp-content/uploads/2022/09/Gua-Maria-Kaliori-Banyumas.jpg"
            ),
            facilities = listOf("Area Doa", "Jalan Salib", "Toilet", "Area Parkir", "Taman Religi", "Warung"),
            latitude = -7.5354,
            longitude = 109.2697
        ),
        Wisata(
            id = 45,
            name = "Camp Area Germanggis",
            category = "Camping",
            description = "Camp Area Germanggis merupakan camping ground yang tersembunyi di kawasan perbukitan hijau Desa Wisata Karangtengah, Cilongok, berdiri di ketinggian strategis 650 mdpl dengan pemandangan kota Purwokerto yang memanjakan mata. Kawasan perkemahan ini dirancang untuk mendekatkan pengunjung dengan keasrian ekosistem alam pedesaan Banyumas, dilingkungi hamparan kebun dan vegetasi hijau yang memberikan udara segar bebas polusi. Keistimewaan utama tempat ini adalah perpaduan antara pengalaman berkemah yang autentik dengan view kota yang estetis — siang hari tersaji lanskap hijau pegunungan, sementara malam hari kota Purwokerto berkilauan indah dari kejauhan. Bagian dari ekosistem Desa Wisata Karangtengah yang terus berkembang, camping ground ini cocok untuk kelompok keluarga maupun komunitas pencinta alam yang menginginkan suasana alam tanpa meninggalkan kenyamanan fasilitas dasar.",
            location = "Desa Karangtengah, Kec. Cilongok, Kabupaten Banyumas",
            ticketPrice = 50000,
            rating = 4.4f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/agro-wisata-germanggis.jpg",
            galleryImages = listOf(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSjI-K6qR7JjTUA9tvyU1KdFyDicApBtugZwg&s",
                "https://www.jogjasuper.co.id/wp-content/uploads/2024/11/Camp-Area-Agro-Wisata-Germanggis.jpg",
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/objek_wisata/galeri/1643609736.jpg"
            ),
            facilities = listOf("Camping Ground", "View Kota Purwokerto", "Area Parkir", "Toilet"),
            latitude = -7.3398,
            longitude = 109.1026
        ),
        Wisata(
            id = 46,
            name = "Masjid Saka Tunggal Cikakak",
            category = "Religi",
            description = "Masjid Saka Tunggal atau Masjid Baitussalam adalah salah satu masjid tertua di Pulau Jawa yang berdiri megah di Desa Cikakak sejak ratusan tahun silam, dibangun oleh Kyai Mustolih pada tahun 1288 dan menjadi simbol penyebaran Islam tertua di wilayah Banyumas. Keunikan arsitekturalnya yang sangat langka membedakannya dari masjid-masjid lain: seluruh dinding bangunan terbuat dari anyaman bambu bermotif wajik yang indah, dengan tiang-tiang penyangga kayu jati setinggi 5 meter yang sudah berusia berabad-abad. Di dalam ruangan, pengunjung merasakan ketenangan spiritual yang luar biasa diiringi semilir angin pegunungan yang menembus celah dinding bambu. Daya tarik tambahan yang sangat unik adalah kawanan monyet ekor panjang yang hidup bebas di lereng bukit sekitar masjid dan kerap turun berinteraksi dengan para pengunjung, menjadikan perpaduan wisata religi dan alam yang tak tertandingi di Banyumas.",
            location = "Desa Cikakak, Kec. Wangon, Kabupaten Banyumas",
            ticketPrice = 0,
            rating = 4.7f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/objek_wisata/galeri/1630939525.JPG",
            galleryImages = listOf(
                "https://asset.kompas.com/crops/L-dsSrA1XEu4O13rw3iksrbxedk=/0x33:640x460/1200x800/data/photo/2023/03/27/6421ab7466c90.jpeg",
                "https://www.masjidnusantara.org/wp-content/uploads/2019/11/masjid-saka-tunggal-saksi-syiar-islam-abad-ke-11.jpg",
                "http://dinporabudpar.banyumaskab.go.id/news/52860/masjid-saka-tunggal-cikakak-wangon"
            ),
            facilities = listOf("Area Ibadah Bersejarah", "Toilet", "Parkir", "Warung", "Pemandu Lokal"),
            latitude = -7.3619,
            longitude = 109.1056
        ),
        Wisata(
            id = 47,
            name = "Makam Raden Joko Kahiman",
            category = "Religi",
            description = "Makam Raden Joko Kahiman (Adipati Mrapat) merupakan destinasi wisata religi dan sejarah yang sangat penting di Banyumas. Raden Joko Kahiman adalah bupati pertama sekaligus pendiri Kabupaten Banyumas yang dikenal dengan sifat kepemimpinannya yang arif dan bijaksana. Kompleks makam ini selalu ramai dikunjungi peziarah, terutama pada momen-momen peringatan hari jadi Banyumas. Suasana di area makam sangat tenang dan teduh, dikelilingi oleh pepohonan besar yang memberikan kesan sakral dan damai. Berziarah ke sini tidak hanya menjadi bentuk penghormatan kepada leluhur, tetapi juga cara untuk meresapi nilai-nilai sejarah perjuangan pembentukan wilayah Banyumas.",
            location = "Desa Dawuhan, Kec. Banyumas, Kabupaten Banyumas",
            ticketPrice = 0,
            rating = 4.6f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/makam-djoko-kahiman.png",
            galleryImages = listOf(
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/makam-djoko-kahiman.png",
                "https://2.bp.blogspot.com/-AC1O6lUhQAs/XV6UoG02rYI/AAAAAAAAq9o/byhL3PB75Ukvvzm03It4E-xGPLNtjcr9QCLcBGAs/s1600/makam-joko-kaiman-1.jpg",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQdTS-Uekh_iF1HtcaBqsjBFD_QFKzGw9kHHw&s"
            ),
            facilities = listOf("Area Parkir", "Area Istirahat", "Toilet", "Papan Informasi Sejarah", "Pedagang Souvenir"),
            latitude = -7.5368,
            longitude = 109.2924
        ),
        Wisata(
            id = 48,
            name = "Masjid Agung Nur Sulaiman",
            category = "Religi",
            description = "Masjid Agung Nur Sulaiman merupakan masjid bersejarah yang menjadi peninggalan era kepemimpinan Adipati Banyumas. Masjid ini memiliki arsitektur klasik Jawa dengan atap tumpang tiga yang melambangkan filosofi Islam, Iman, dan Ihsan. Terletak strategis di kompleks pusat pemerintahan lama Banyumas, masjid ini bukan hanya tempat ibadah, tetapi juga saksi bisu perkembangan syiar Islam di wilayah Banyumas sejak masa kolonial. Suasananya yang tenang dan megah dengan detail ukiran kayu tradisional menjadikannya destinasi wisata religi yang sangat edukatif sekaligus menyejukkan hati.",
            location = "Jl. Masjid, Sudagaran, Kec. Banyumas, Kabupaten Banyumas",
            ticketPrice = 0,
            rating = 4.7f,
            imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTyt4TlIY08oDxvXqRNd6MPs5b3aCaFP90Meg&s",
            galleryImages = listOf(
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/masjid-agung-nur-sulaeman.jpg",
                "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/objek_wisata/galeri/1632194035.jpg"
            ),
            facilities = listOf("Area Ibadah", "Tempat Wudhu Luas", "Parkir", "Toilet", "Perpustakaan Mini"),
            latitude = -7.5322,
            longitude = 109.2951
        ),
        Wisata(
            id = 49,
            name = "Perpustakaan Daerah Banyumas",
            category = "Edukasi",
            description = "Perpustakaan Daerah Kabupaten Banyumas bukan sekadar tempat penyimpanan buku, melainkan pusat literasi modern yang sangat representatif. Dengan koleksi ribuan judul buku, akses internet untuk riset, serta ruangan yang nyaman dan modern, tempat ini menjadi destinasi edukasi bagi pelajar dan mahasiswa untuk belajar dan menggali ilmu. Sering diadakan berbagai kegiatan edukatif seperti diskusi literasi dan pelatihan bagi masyarakat, menjadikannya salah satu titik penting pengembangan sumber daya manusia di Banyumas.",
            location = "Jl. Kabupaten No.1, Purwokerto, Kabupaten Banyumas",
            ticketPrice = 0,
            rating = 4.5f,
            imageUrl = "https://rricoid-assets.obs.ap-southeast-4.myhuaweicloud.com/berita/Purwokerto/o/1749629263280-IMG_20250611_103811_087/5tqq0eanqjo4tp4.jpeg",
            galleryImages = listOf(
                "https://radarbanyumas.disway.id/upload/132dcaaf2e87b82c4881dbbfa0428d39.jpg",
                "https://radarbanyumas.disway.id/upload/9761e01e670621e076375ab4d22a2d6d.jpg"
            ),
            facilities = listOf("Area Ibadah", "Tempat Wudhu Luas", "Parkir", "Toilet", "Perpustakaan Mini"),
            latitude = -7.4298,
            longitude = 109.2417
        ),
        Wisata(
            id = 50,
            name = "Pemandian Air Panas Pancuran Tujuh",
            category = "Pemandian Air Panas",
            description = "Pancuran Pitu adalah destinasi pemandian air panas alami eksotis di lereng Gunung Slamet, Baturaden, Banyumas. Tempat ini terkenal unik karena memiliki tujuh pancuran air belerang yang mengalir langsung dari tebing batuan alami, dikelilingi hutan pinus yang sejuk dan berkabut syahdu.",
            location = "Jl. Dusun III Kalipagu, Ketenger, Kec. Baturaden, Kabupaten Banyumas",
            ticketPrice = 25000,
            rating = 4.5f,
            imageUrl = "https://lalerijo.com/wp-content/uploads/2018/12/8.jpg",
            galleryImages = listOf(
                "https://purwokertokita.com/wp-content/uploads/2017/09/pancuran-tujuh-baturraden.jpg",
                "https://www.goersapp.com/blog/wp-content/uploads/2025/09/Story-Mistis-Mitos-Pancuran-7.webp"
            ),
            facilities = listOf("Area Ibadah", "Parkir", "Toilet", "Warung Makan"),
            latitude = -7.3046,
            longitude = 109.2089
        ),
        Wisata(
            id = 51,
            name = "Pemandian Pancuran Telu Baturaden",
            category = "Pemandian Air Panas",
            description = "Pancuran Telu Baturraden adalah pemandian air panas alami berkhasiat di dalam kawasan Lokawisata Baturraden, Banyumas. Tempat ini menjadi favorit wisatawan karena akses jalannya yang sangat mudah dijangkau dari gerbang utama.",
            location = "Dusun III Kalipagu, Ketenger, kec. Baturaden, Kabupaten Banyumas",
            ticketPrice = 15000,
            rating = 4.5f,
            imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQSM1nAq9kpWRRxVgLORswOqRCpu9BTZxIzxg&s",
            galleryImages = listOf(
                "https://nativeindonesia.com/foto/2022/06/selalu-ramai-dikunjungi-wisatawan.jpg",
                "https://nativeindonesia.com/wp-content/uploads/2022/06/image-2.jpg"
            ),
            facilities = listOf("Area Ibadah", "Toilet", "Ruang Ganti", "Warung Makan"),
            latitude = -7.3041,
            longitude = 109.2101
        ),
        Wisata(
            id = 52,
            name = "Hutan Pinus Sawangan",
            category = "Hutan",
            description = "Destinasi wisata alam asri yang terletak di Desa Sawangan, Kecamatan Ajibarang, Kabupaten Banyumas. Berada di bawah pengelolaan Perhutani KPH Banyumas Timur, wana wisata ini berdiri di lahan seluas 12 hektar dengan ketinggian sekitar 700 mdpl. Tempat ini menjadi salah satu pilihan utama warga Ajibarang untuk mencari ketenangan karena suasana hutannya yang sangat sejuk, rindang, dan jauh dari kebisingan kota.",
            location = "Jl. Hutan pinus, Dukuhbawang, Sawangan, Kec. Ajibarang, Kabupaten Banyumas",
            ticketPrice = 5000,
            rating = 4.5f,
            imageUrl = "https://wisatapurwokerto.com/wp-content/uploads/2025/08/hutan-pinus-sawangan.jpg",
            galleryImages = listOf(
                "https://assets-a1.kompasiana.com/items/album/2024/04/19/untitled-6622876ede948f2813143b82.jpg",
                "https://wisatapurwokerto.com/wp-content/uploads/2025/08/Hutan-pinus-Limpakuwus-310x165.jpg"
            ),
            facilities = listOf("Area Ibadah", "Parkir", "Taman Baca", "Parkir", "Toilet", "Playground"),
            latitude = -7.3235,
            longitude = 109.1258
        ),
        Wisata(
            id = 52,
            name = "Bhumi Bambu",
            category = "Hutan",
            description = "Bhumi Bambu Baturraden adalah destinasi wisata alam berbasis lingkungan seluas 5 hektar yang menawarkan konsep ramah lingkungan yang asri dan tenang Bhumi Bambu | Pemerintah Kabupaten Banyumas.",
            location = "Jl. Dusun II, Karangsalam, Kec. Baturaden, Kabupaten Banyumas",
            ticketPrice = 25000,
            rating = 4.5f,
            imageUrl = "https://assetd.kompas.id/6Gu0BwftDa1zK3C1wR18YspoCis=/1024x576/smart/filters:format(webp):quality(80)/https://asset.kgnewsroom.com/photo/pre/2023/03/20/eae50e08-f83d-407a-a7c8-c660e89c9f93_jpg.jpg",
            galleryImages = listOf(
                "https://blue.kumparan.com/image/upload/fl_progressive,fl_lossy,c_fill,f_auto,q_auto:best,w_640/v1634025439/01h4561npv2fjk4knw1xgszr5d.jpg",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT_45Bnw3Ko1fhkEAOnOzGteLRWxDfXYh4EZA&s"
            ),
            facilities = listOf("Area Ibadah", "Area Piknik", "Parkir", "Toilet"),
            latitude = -7.3381,
            longitude = 109.2187
        ),
        Wisata(
            id = 53,
            name = "River Tubing Dayung Adventure",
            category = "Petualangan",
            description = "River Tubing Dayung Adventure (juga populer dikenal sebagai Damar Payung Adventure) adalah destinasi wisata petualangan air ekstrem yang memanfaatkan aliran sungai berjeram dari mata air alami Gunung Slamet Dolan Banyumas, tempat wisata ini menawarkan sensasi memacu adrenalin menyusuri arus sungai menggunakan ban karet modifikasi.",
            location = "Jl. RT.7/RW.3, Genting, Kotayasa, Kec. Sumbang, Kabupaten Banyumas",
            ticketPrice = 75000,
            rating = 4.5f,
            imageUrl = "https://aabs.sch.id/wp-content/uploads/2022/11/DSC08021-101-scaled.jpg",
            galleryImages = listOf(
                "https://blue.kumparan.com/image/upload/fl_progressive,fl_lossy,c_fill,f_auto,q_auto:best,w_640/v1634025439/01h4561npv2fjk4knw1xgszr5d.jpg",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT_45Bnw3Ko1fhkEAOnOzGteLRWxDfXYh4EZA&s"
            ),
            facilities = listOf("Area Ibadah", "Warung Makan", "Parkir", "Toilet"),
            latitude = -7.3231,
            longitude = 109.1829
        ),
        Wisata(
            id = 54,
            name = "Mampir Pawon",
            category = "Kuliner",
            description = "Destinasi kuliner populer yang mengusung konsep prasmanan tradisional khas Jawa dan ramesan ala pedesaan di tengah kota. Rumah makan ini sangat terkenal sebagai \"penyelamat kantong\" bagi mahasiswa dan warga lokal karena menyajikan makanan lezat dengan harga yang sangat bersahabat.",
            location = "Jl. Gelora Indah 01, Mangunjaya, Purwokerto Lor, Kecamatan Purwokerto Timur, Kabupaten Banyumas",
            ticketPrice = 0,
            rating = 4.5f,
            imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQaJPMHSouWqqGrKBQ0zFr2qIIJ0xZMyNhC3g&s",
            galleryImages = listOf(
                "https://blue.kumparan.com/image/upload/fl_progressive,fl_lossy,c_fill,f_auto,q_auto:best,w_640/v1634025439/01hkq3r6kqdzfk99zkq2xfxh8z.jpg",
                "https://blue.kumparan.com/image/upload/fl_progressive,fl_lossy,c_fill,f_auto,q_auto:best,w_640/v1634025439/01hkq4j4q9xk7kxmzs0y1r7sh2.jpg"
            ),
            facilities = listOf("Area Ibadah", "Parkir", "Toilet"),
            latitude = -7.4306,
            longitude = 109.2448
        ),
        Wisata(
            id = 55,
            name = "Special Soto Boyolali (SSB)",
            category = "Kuliner",
            description = "Spesial Soto Boyolali (SSB) Hj. Hesti Widodo Purwokerto adalah destinasi kuliner legendaris yang menyajikan kehangatan soto kuah bening otentik khas Boyolali. Rumah makan ini menjadi rujukan utama warga lokal maupun wisatawan untuk sarapan segar sehabis berolahraga atau makan siang yang memuaskan.",
            location = "Jl. Prof. Dr. Suharso, Mangunjaya, Purwokerto Lor, Kecamatan Purwokerto Timur, Kabupaten Banyumas",
            ticketPrice = 0,
            rating = 4.5f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/spesial-soto-boyolali-ssb-hj-hesti.png",
            galleryImages = listOf(
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSa2PyS-wiG1680HmDeGNSZm5pLrIY7QWowgg&s",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTl7utcdZruwjHci85W2SIkMDhCFBiZ1nZxyA&s"
            ),
            facilities = listOf("Parkir", "Toilet"),
            latitude = -7.4259,
            longitude = 109.2461
        ),
        Wisata(
            id = 56,
            name = "Djago Jowo Purwokerto",
            category = "Kuliner",
            description = "Djago Jowo Purwokerto (sering disebut Djogo Jowo) adalah salah satu restoran keluarga legendaris di Purwokerto yang mengusung konsep kuliner tradisional Jawa dengan nuansa pedesaan klasik. Restoran ini sangat terkenal dengan menu spesialisasi olahan daging ayam jago asli yang empuk dan kaya rempah.",
            location = "Jl. Gelora Indah I, Mangunjaya, Purwokerto Lor, Kecamatan Purwokerto Timur, Kabupaten Banyumas",
            ticketPrice = 0,
            rating = 4.5f,
            imageUrl = "https://dolanbanyumas.banyumaskab.go.id/assets/gambar_objek/djago-jowo.png",
            galleryImages = listOf(
                "https://dynamic-media-cdn.tripadvisor.com/media/photo-o/1a/8f/5b/c4/djago-jowo.jpg?w=1000&h=1000&s=1",
                "https://d2kihw5e8drjh5.cloudfront.net/eyJidWNrZXQiOiJ1dGEtaW1hZ2VzIiwia2V5IjoicGxhY2VfaW1nL2l4MUhkZEhyUUZpb2N6QW00MHVITWciLCJlZGl0cyI6eyJyZXNpemUiOnsid2lkdGgiOjY0MCwiaGVpZ2h0Ijo2NDAsImZpdCI6Imluc2lkZSJ9LCJyb3RhdGUiOm51bGwsInRvRm9ybWF0IjogIndlYnAifX0="
            ),
            facilities = listOf("Area Ibadah", "Hiburan live music", "Parkir", "Toilet"),
            latitude = -7.4268,
            longitude = 109.2479
        ),
        Wisata(
            id = 57,
            name = "Madhang Maning Park",
            category = "Kuliner",
            description = "Madhang Maning Park Purwokerto (sering salah ditulis sebagai Madhan Maning) adalah sentra kuliner dan UMKM terpadu modern terbesar di Kabupaten Banyumas. Tempat ini dibangun oleh pemerintah daerah sebagai pusat food court berkonsep rekreasi terbuka (outdoor lifestyle park) yang ramah keluarga dan anak muda.",
            location = "Jl. Baru Ir. Soekarno, Kawasan Kota Baru, Sawangan, Kedungwuluh, Kecamatan Purwokerto Barat, Kabupaten Banyumas",
            ticketPrice = 0,
            rating = 4.5f,
            imageUrl = "https://assets-a1.kompasiana.com/items/album/2024/08/12/1-66b9a67634777c73a317f4b3.jpg",
            galleryImages = listOf(
                "https://www.gotravelly.com/assets/img/culinary/gallery/2022/06/a65be909b3a318c065138197ad8b0dd0.jpg",
                "https://assets.kompasiana.com/items/album/2024/08/12/2-66b9a67c34777c7313414f12.jpg?t=o&v=300"
            ),
            facilities = listOf("Area Ibadah", "Panggung Live Music", "Parkir", "Toilet"),
            latitude = -7.4237,
            longitude = 109.2489
        ),
        Wisata(
            id = 58,
            name = "Cafe Serayu",
            category = "Kuliner",
            description = "Serayu Cafe Eatery & The Beauty Creation (populer disebut Cafe Serayu) adalah kafe hits berkonsep modern estetik yang menawarkan sensasi nongkrong unik di tepi Sungai Serayu. Atraksi utama kafe ini adalah posisinya yang berada tepat di bawah lintasan jembatan rel kereta api ganda (double track).",
            location = "Jl. Losari, Desa Gambarsari, Kecamatan Kebasen, Kabupaten Banyumas",
            ticketPrice = 0,
            rating = 4.5f,
            imageUrl = "https://i.ytimg.com/vi/Cs-r4Q4L_fE/maxresdefault.jpg",
            galleryImages = listOf(
                "https://radarbanyumas.disway.id/upload/7bec2b4104bbb75ca9bf116020a3a33d.jpg",
                "https://radarbanyumas.disway.id/upload/f3e0454d13f2532f8bbe383e5e312cf4.jpg"
            ),
            facilities = listOf("Area Ibadah", "Live Music Rutin", "Parkir", "Toilet"),
            latitude = -7.5962,
            longitude = 109.1408
        ),
        Wisata(
            id = 59,
            name = "Desa Wisata Pekunden",
            category = "Desa Wisata",
            description = "Desa Wisata Kreatif Pekunden adalah destinasi wisata berbasis edukasi, budaya, dan kreativitas unggulan yang terletak di Kecamatan Banyumas, Kabupaten Banyumas. Mengusung jargon Kuncara (Sohor/Terkenal), desa ini berhasil menyabet Juara 1 Gelar Desa Wisata Jawa Tengah 2022 serta menembus 75 Besar Anugerah Desa Wisata Indonesia (ADWI) 2023.",
            location = "Jl. Jaya Sirayu No.71, Pekunden Tengah, Pekunden, Kecamatan Banyumas, Kabupaten Banyumas",
            ticketPrice = 50000,
            rating = 4.5f,
            imageUrl = "https://rricoid-assets.obs.ap-southeast-4.myhuaweicloud.com/berita/Pusat_Pemberitaan/o/1732435785973-images_-_2024-11-24T150940.053/cpzdur9cipukacv.jpeg",
            galleryImages = listOf(
                "https://radarbanyumas.disway.id/upload/9b4dfcab4d8eb66fde63d0897c9d4dea.jpg",
                "https://asset.kompas.com/crops/wSU69fGz6VZyhoT3Cc0tUp3oj24=/0x0:1800x1200/1200x800/data/photo/2023/06/11/6485f5b0d092c.jpg"
            ),
            facilities = listOf("Area Ibadah", "Homestay", "Parkir", "Toilet"),
            latitude = -7.5376,
            longitude = 109.2899
        ),

    )
        private val dummyCategories = listOf(
                Category(1, "Hutan", "🌲"),
                Category(2, "Curug", "💧"),
                Category(3, "Pegunungan", "⛰️"),
                Category(4, "Pemandian Air Panas", "♨️"),
                Category(5, "Camping", "⛺"),
                Category(6, "Taman", "🌳"),
                Category(7, "Wisata Keluarga", "👨‍👩‍👧‍👦"),
                Category(8, "Sejarah", "📜"),
                Category(9, "Religi", "🕌"),
                Category(10, "Kuliner", "🍜"),
                Category(11, "Desa Wisata", "🏘️"),
                Category(12, "Petualangan", "🧗"),
                Category(13, "Edukasi", "📚")
        )

                    private val dummyPromos = listOf(
                Promo(
                    id = 1,
                    title = "Paket Keluarga",
                    subtitle = "Diskon hingga 40% untuk tiket keluarga",
                    imageUrl = "https://dynamic-media-cdn.tripadvisor.com/media/photo-o/27/62/cd/e4/lobby.jpg?w=500&h=-1&s=1",
                    discount = "40%"
                ),
                Promo(
                    id = 2,
                    title = "Bulan Wisata",
                    subtitle = "Nikmati berbagai penawaran menarik sepanjang bulan",
                    imageUrl = "https://blue.kumparan.com/image/upload/fl_progressive,fl_lossy,c_fill,f_auto,q_auto:best,w_640/v1634025439/01h2zr2es6ktpk65smvjntrbzg.jpg",
                    discount = "35%"
                ),
                Promo(
                    id = 3,
                    title = "Flash Sale",
                    subtitle = "Kesempatan terbatas untuk penawaran eksklusif",
                    imageUrl = "https://www.djkn.kemenkeu.go.id/files/images/2022/05/116.jpg",
                    discount = "50%"
                )
            )

            fun getAllWisata(): List<Wisata> = dummyWisata
            fun getWisataById(id: Int): Wisata? = dummyWisata.find { it.id == id }
            fun getWisataByCategory(category: String): List<Wisata> =
                dummyWisata.filter { it.category == category }
            fun searchWisata(query: String): List<Wisata> =
                dummyWisata.filter { wisata ->
                    wisata.name.contains(query, ignoreCase = true) ||
                            wisata.category.contains(query, ignoreCase = true) ||
                            wisata.description.contains(query, ignoreCase = true)
                }
            fun getAllCategories(): List<Category> = dummyCategories
            fun getAllPromos(): List<Promo> = dummyPromos
}
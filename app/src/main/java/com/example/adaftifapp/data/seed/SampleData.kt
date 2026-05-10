package com.example.adaftifapp.data.seed

import com.example.adaftifapp.domain.models.Materi
import com.example.adaftifapp.domain.models.Soal
import com.example.adaftifapp.utils.IdGenerator

object SampleData {

    private val adminUserId = "admin_user_001"

    /**
     * Sample Materi (Learning Materials)
     */
    fun getSampleMateri(): List<Materi> {
        return listOf(
            // Penjelajahan Samudra
            Materi(
                idMateri = "materi_001",
                judul = "Pengenalan Penjelajahan Samudra",
                deskripsi = "Materi tentang sejarah penjelajahan samudra di abad ke-15 dan 16",
                isiMateri = """
                    Penjelajahan samudra dimulai pada abad ke-15 sebagai bagian dari upaya Eropa untuk menemukan rute perdagangan baru.
                    Para penjelajah terkenal seperti Vasco da Gama, Christopher Columbus, dan Ferdinand Magellan memimpin ekspedisi-ekspedisi penting.
                    Penjelajahan ini membawa dampak besar pada peta dunia dan hubungan antar negara.
                """.trimIndent(),
                gambar = null,
                videoUrl = null,
                kategori = "penjelajahan samudra",
                tingkatKesulitan = "mudah",
                createdBy = adminUserId
            ),
            Materi(
                idMateri = "materi_002",
                judul = "Dampak Penjelajahan Samudra",
                deskripsi = "Analisis mendalam tentang dampak sosial, ekonomi, dan budaya penjelajahan samudra",
                isiMateri = """
                    Penjelajahan samudra membawa perubahan besar dalam dunia:
                    1. Perdagangan: Pembukaan rute perdagangan baru
                    2. Kolonialisme: Dimulainya era kolonial
                    3. Budaya: Pertukaran budaya antara benua
                    4. Teknologi: Kemajuan teknologi navigasi
                """.trimIndent(),
                gambar = null,
                videoUrl = null,
                kategori = "penjelajahan samudra",
                tingkatKesulitan = "sedang",
                createdBy = adminUserId
            ),

            // Kolonialisme
            Materi(
                idMateri = "materi_003",
                judul = "Pengertian Kolonialisme",
                deskripsi = "Pengenalan konsep dan definisi kolonialisme",
                isiMateri = """
                    Kolonialisme adalah sistem pemerintahan dimana sebuah negara menguasai wilayah lain sepenuhnya.
                    Negara penjajah (metropol) mengeksploitasi sumber daya dan penduduk wilayah jajahan untuk kepentingannya sendiri.
                    Kolonialisme di Asia dimulai sejak abad ke-16 dengan kedatangan bangsa Eropa.
                """.trimIndent(),
                gambar = null,
                videoUrl = null,
                kategori = "kolonialisme",
                tingkatKesulitan = "mudah",
                createdBy = adminUserId
            ),

            // Imperialisme
            Materi(
                idMateri = "materi_004",
                judul = "Perbedaan Kolonialisme dan Imperialisme",
                deskripsi = "Memahami perbedaan antara kolonialisme dan imperialisme",
                isiMateri = """
                    Kolonialisme: Penguasaan langsung oleh negara penjajah terhadap wilayah jajahan
                    Imperialisme: Sistem ekonomi dan politik untuk memperluas kekuatan dan pengaruh negara
                    Imperialisme lebih luas dari kolonialisme dan bisa bersifat ekonomi maupun politik.
                """.trimIndent(),
                gambar = null,
                videoUrl = null,
                kategori = "imperialisme",
                tingkatKesulitan = "sedang",
                createdBy = adminUserId
            ),

            // Nasionalisme Indonesia
            Materi(
                idMateri = "materi_005",
                judul = "Kebangkitan Nasionalisme Indonesia",
                deskripsi = "Sejarah munculnya semangat nasionalisme di Indonesia",
                isiMateri = """
                    Nasionalisme Indonesia muncul pada akhir abad ke-19 sebagai respons terhadap penjajahan Belanda.
                    Organisasi-organisasi seperti Budi Utomo (1908) dan Sarekat Islam (1911) menjadi pelopor gerakan nasional.
                    Semangat nasionalisme terus berkembang dan menghasilkan Sumpah Pemuda (1928).
                """.trimIndent(),
                gambar = null,
                videoUrl = null,
                kategori = "nasionalisme indonesia",
                tingkatKesulitan = "sedang",
                createdBy = adminUserId
            ),

            // Jati Diri Bangsa
            Materi(
                idMateri = "materi_006",
                judul = "Jati Diri Bangsa Indonesia",
                deskripsi = "Memahami identitas dan karakteristik bangsa Indonesia",
                isiMateri = """
                    Jati diri bangsa Indonesia tercermin dalam:
                    1. Pancasila sebagai ideologi negara
                    2. Bhinneka Tunggal Ika sebagai semboyan persatuan dalam keberagaman
                    3. Batik, wayang, dan kesenian tradisional
                    4. Bahasa Indonesia sebagai bahasa persatuan
                    5. Nilai-nilai gotong royong dan musyawarah
                """.trimIndent(),
                gambar = null,
                videoUrl = null,
                kategori = "jati diri bangsa",
                tingkatKesulitan = "mudah",
                createdBy = adminUserId
            )
        )
    }

    /**
     * Sample Soal (Quiz Questions)
     */
    fun getSampleSoal(): List<Soal> {
        return listOf(
            // Soal Penjelajahan Samudra - Mudah
            Soal(
                idSoal = "soal_001",
                pertanyaan = "Siapakah pelaut Portugis yang pertama kali mencapai India dengan berlayar mengelilingi Afrika?",
                opsiA = "Vasco da Gama",
                opsiB = "Christopher Columbus",
                opsiC = "Ferdinand Magellan",
                opsiD = "Bartholomeus Diaz",
                jawabanBenar = "A",
                tingkatKesulitan = "mudah",
                kategori = "penjelajahan samudra",
                pembahasan = "Vasco da Gama berhasil mencapai India pada tahun 1498 dengan berlayar mengelilingi tanjung Harapan di Afrika.",
                poin = 10,
                createdBy = adminUserId
            ),
            Soal(
                idSoal = "soal_002",
                pertanyaan = "Abad berapa mulai penjelajahan samudra yang dimulai oleh bangsa Eropa?",
                opsiA = "Abad ke-13",
                opsiB = "Abad ke-15",
                opsiC = "Abad ke-17",
                opsiD = "Abad ke-19",
                jawabanBenar = "B",
                tingkatKesulitan = "mudah",
                kategori = "penjelajahan samudra",
                pembahasan = "Penjelajahan samudra Eropa dimulai pada abad ke-15, dengan Portugal memimpin eksplorasi.",
                poin = 10,
                createdBy = adminUserId
            ),

            // Soal Kolonialisme - Mudah
            Soal(
                idSoal = "soal_003",
                pertanyaan = "Apa pengertian kolonialisme?",
                opsiA = "Sistem ekonomi perdagangan bebas",
                opsiB = "Penguasaan penuh oleh satu negara atas negara lain",
                opsiC = "Aliansi militer antara dua negara",
                opsiD = "Perjanjian dagang antar negara",
                jawabanBenar = "B",
                tingkatKesulitan = "mudah",
                kategori = "kolonialisme",
                pembahasan = "Kolonialisme adalah sistem di mana negara penjajah menguasai sepenuhnya wilayah jajahan dan mengeksploitasi sumber dayanya.",
                poin = 10,
                createdBy = adminUserId
            ),

            // Soal Nasionalisme - Sedang
            Soal(
                idSoal = "soal_004",
                pertanyaan = "Organisasi yang dimulai dengan nama Budi Utomo adalah organisasi nasional pertama Indonesia yang didirikan pada tahun?",
                opsiA = "1900",
                opsiB = "1905",
                opsiC = "1908",
                opsiD = "1912",
                jawabanBenar = "C",
                tingkatKesulitan = "sedang",
                kategori = "nasionalisme indonesia",
                pembahasan = "Budi Utomo didirikan pada 20 Mei 1908 oleh Dr. Soetomo dan temannya, menjadi organisasi nasional pertama yang memperjuangkan kemerdekaan Indonesia.",
                poin = 10,
                createdBy = adminUserId
            ),
            Soal(
                idSoal = "soal_005",
                pertanyaan = "Apakah makna Sumpah Pemuda yang diucapkan pada 28 Oktober 1928?",
                opsiA = "Janji untuk setia kepada Raja Belanda",
                opsiB = "Janji persatuan dan kesatuan bangsa Indonesia",
                opsiC = "Perjanjian perdagangan dengan negara lain",
                opsiD = "Komitmen untuk mendominasi Asia Tenggara",
                jawabanBenar = "B",
                tingkatKesulitan = "sedang",
                kategori = "nasionalisme indonesia",
                pembahasan = "Sumpah Pemuda adalah deklarasi persatuan dan kesatuan bangsa Indonesia dengan satu bahasa, satu tanah air, dan satu bangsa Indonesia.",
                poin = 10,
                createdBy = adminUserId
            ),

            // Soal Jati Diri Bangsa - Mudah
            Soal(
                idSoal = "soal_006",
                pertanyaan = "Apa semboyan pemersatu keberagaman bangsa Indonesia?",
                opsiA = "Merah Putih Selamanya",
                opsiB = "Bhinneka Tunggal Ika",
                opsiC = "Merdeka Sejahtera",
                opsiD = "Bersatu Kita Maju",
                jawabanBenar = "B",
                tingkatKesulitan = "mudah",
                kategori = "jati diri bangsa",
                pembahasan = "Bhinneka Tunggal Ika berarti 'banyak tetapi satu', mencerminkan kesatuan dalam keberagaman bangsa Indonesia.",
                poin = 10,
                createdBy = adminUserId
            ),
            Soal(
                idSoal = "soal_007",
                pertanyaan = "Berapa jumlah sila dalam Pancasila?",
                opsiA = "3 sila",
                opsiB = "5 sila",
                opsiC = "7 sila",
                opsiD = "10 sila",
                jawabanBenar = "B",
                tingkatKesulitan = "mudah",
                kategori = "jati diri bangsa",
                pembahasan = "Pancasila memiliki 5 sila yang menjadi fondasi ideologi negara Indonesia.",
                poin = 10,
                createdBy = adminUserId
            ),

            // Soal Penjelajahan Samudra - Sedang
            Soal(
                idSoal = "soal_008",
                pertanyaan = "Apa tujuan utama dari penjelajahan samudra yang dilakukan bangsa Eropa pada abad ke-15?",
                opsiA = "Menyebarkan agama Kristen ke seluruh dunia",
                opsiB = "Mencari rute perdagangan baru menuju Asia",
                opsiC = "Menemukan benua baru di Amerrika",
                opsiD = "Menghindari peperangan di Eropa",
                jawabanBenar = "B",
                tingkatKesulitan = "sedang",
                kategori = "penjelajahan samudra",
                pembahasan = "Tujuan utama adalah mencari rute perdagangan baru yang lebih aman dan menguntungkan untuk memperoleh rempah-rempah dan barang dagangan dari Asia.",
                poin = 10,
                createdBy = adminUserId
            ),

            // Soal Imperialisme - Sedang
            Soal(
                idSoal = "soal_009",
                pertanyaan = "Apa perbedaan utama antara kolonialisme dan imperialisme?",
                opsiA = "Kolonialisme adalah penguasaan militer, imperialisme adalah penguasaan ekonomi",
                opsiB = "Kolonialisme adalah penguasaan langsung, imperialisme adalah penguasaan tidak langsung melalui ekonomi dan politik",
                opsiC = "Keduanya sama, tidak ada perbedaan",
                opsiD = "Imperialisme lebih lama dari kolonialisme",
                jawabanBenar = "B",
                tingkatKesulitan = "sedang",
                kategori = "imperialisme",
                pembahasan = "Kolonialisme = penguasaan langsung atas wilayah jajahan; Imperialisme = penguasaan melalui sistem ekonomi, politik, dan budaya yang lebih luas.",
                poin = 10,
                createdBy = adminUserId
            ),

            // Soal Pergerakan Nasional - Sulit
            Soal(
                idSoal = "soal_010",
                pertanyaan = "Organisasi mana yang menjadi pelopor gerakan nasional Indonesia dan didirikan oleh kalangan priyayi?",
                opsiA = "Sarekat Islam (SI)",
                opsiB = "Indische Partij (IP)",
                opsiC = "Budi Utomo",
                opsiD = "Partai Nasional Indonesia (PNI)",
                jawabanBenar = "C",
                tingkatKesulitan = "sulit",
                kategori = "pergerakan nasional",
                pembahasan = "Budi Utomo adalah organisasi pertama yang menjadi pelopor gerakan nasional, didirikan oleh kalangan priyayi/terpelajar pada 1908.",
                poin = 10,
                createdBy = adminUserId
            )
        )
    }

    fun getMateriCount(): Int = getSampleMateri().size
    fun getSoalCount(): Int = getSampleSoal().size
}


data class Mahasiswa(
    val nim: String,
    val nama: String,
    val jurusan: String,
    val nilai: Int
)

fun main() {

    val mahasiswaList = listOf(
        Mahasiswa("230001", "Budi Santoso", "Pemrograman", 85),
        Mahasiswa("230002", "Ani Wijaya", "Pemrograman", 92),
        Mahasiswa("230003", "Citra Dewi", "Pemrograman", 68),

    println("===== DATA NILAI MAHASISWA =====")
    println("No  NIM      Nama            Jurusan        Nilai")

    mahasiswaList.forEachIndexed { index, m ->
        println("${index + 1}   ${m.nim}   ${m.nama}   ${m.jurusan}   ${m.nilai}")
    }

    val rataRata = mahasiswaList.map { it.nilai }.average()
    val tertinggi = mahasiswaList.maxByOrNull { it.nilai }
    val terendah = mahasiswaList.minByOrNull { it.nilai }

    println("\n===== STATISTIK =====")
    println("Total Mahasiswa : ${mahasiswaList.size}")
    println("Nilai Rata-rata : $rataRata")
    println("Nilai Tertinggi : ${tertinggi?.nilai} (${tertinggi?.nama})")
    println("Nilai Terendah  : ${terendah?.nilai} (${terendah?.nama})")

    val lulus = mahasiswaList.filter { it.nilai >= 70 }

    println("\n===== MAHASISWA LULUS =====")
    lulus.forEach {
        println("${it.nama} - ${it.nilai}")
    }

    val ascending = mahasiswaList.sortedBy { it.nilai }

    println("\n===== URUT NILAI ASCENDING =====")
    ascending.forEach {
        println("${it.nama} - ${it.nilai}")
    }

    val descending = mahasiswaList.sortedByDescending { it.nilai }

    println("\n===== URUT NILAI DESCENDING =====")
    descending.forEach {
        println("${it.nama} - ${it.nilai}")
    }

    val gradeGroup = mahasiswaList.groupBy {
        when (it.nilai) {
            in 85..100 -> "A"
            in 70..84 -> "B"
            in 60..69 -> "C"
            in 50..59 -> "D"
            else -> "E"
        }
    }

    println("\n===== JUMLAH PER GRADE =====")
    gradeGroup.forEach { (grade, list) ->
        println("Grade $grade : ${list.size} mahasiswa")
    }

    val cari = mahasiswaList.filter { it.nama.contains("Budi") }

    println("\n===== PENCARIAN NAMA =====")
    cari.forEach {
        println("${it.nama} - ${it.nilai}")
    }
}
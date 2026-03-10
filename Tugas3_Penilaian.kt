fun main() {

    println("===== SISTEM PENILAIAN =====")

    print("Masukkan Nama Mahasiswa: ")
    val nama = readLine()

    print("Masukkan Nilai UTS (0-100): ")
    val uts = readLine()!!.toDouble()

    print("Masukkan Nilai UAS (0-100): ")
    val uas = readLine()!!.toDouble()

    print("Masukkan Nilai Tugas (0-100): ")
    val tugas = readLine()!!.toDouble()

    val nilaiAkhir = (uts * 0.3) + (uas * 0.4) + (tugas * 0.3)

    val grade = when (nilaiAkhir) {
        in 85.0..100.0 -> "A"
        in 70.0..84.9 -> "B"
        in 60.0..69.9 -> "C"
        in 50.0..59.9 -> "D"
        else -> "E"
    }

    val keterangan = when (grade) {
        "A" -> "Sangat Baik"
        "B" -> "Baik"
        "C" -> "Cukup"
        "D" -> "Kurang"
        else -> "Sangat Kurang"
    }

    val status = if (nilaiAkhir >= 60) "LULUS" else "TIDAK LULUS"

    println("\n===== HASIL PENILAIAN =====")
    println("Nama        : $nama")
    println("Nilai UTS   : $uts")
    println("Nilai UAS   : $uas")
    println("Nilai Tugas : $tugas")
    println("---------------------------")
    println("Nilai Akhir : $nilaiAkhir")
    println("Grade       : $grade")
    println("Keterangan  : $keterangan")
    println("Status      : $status")

    if (status == "LULUS") {
        println("\nSelamat! Anda dinyatakan LULUS.")
    } else {
        println("\nMaaf, Anda belum lulus.")
    }
}
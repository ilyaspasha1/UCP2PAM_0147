package com.ilyas.ternakku.utils

import androidx.compose.runtime.staticCompositionLocalOf

interface AppStrings {
    val appName: String get() = "TernakKU"
    val loading: String
    val retry: String
    val back: String
    val save: String
    val cancel: String
    val optional: String
    val networkError: String
    val generalError: String

    // Auth
    val welcomeBack: String
    val email: String
    val password: String
    val hide: String
    val show: String
    val login: String
    val noAccount: String
    val registerTitle: String
    val registerSubtitle: String
    val username: String
    val register: String
    val haveAccount: String
    val loginSuccess: String
    val registerSuccess: String
    val tokenNotFound: String

    // Home
    val livestockList: String
    val logout: String
    val refresh: String
    val noData: String
    val addLivestock: String
    val typeLabel: String
    val priceLabel: String
    val birthDateLabel: String
    val langToggle: String

    // Form & Detail
    val editLivestock: String
    val addLivestockTitle: String
    val nameLabel: String
    val typeHint: String
    val birthDateHint: String
    val statusLabel: String
    val priceInvalid: String
    val requiredFields: String
    val addSuccess: String
    val updateSuccess: String
    val detailTitle: String
    val deleteTitle: String
    val deleteConfirm: String
    val delete: String
    val deleteSuccess: String
    val statusAvailable: String
    val statusSold: String

    // Backend translations
    val emailUsed: String
    val usernameUsed: String
    val userNotFound: String
    val wrongPassword: String
    val invalidToken: String
    val usernameRequired: String
    val usernameMinLength: String
    val usernameNoSpaces: String
    val emailInvalid: String
    val passwordMinLength: String
    val animalNameRequired: String
    val priceMustBeNumber: String
    val dateInvalid: String

    fun translateStatus(status: String): String = when (status.lowercase()) {
        "tersedia" -> statusAvailable
        "terjual" -> statusSold
        else -> status
    }

    fun translateBackendError(msg: String): String = when (msg) {
        "Email sudah digunakan" -> emailUsed
        "Username sudah digunakan" -> usernameUsed
        "User tidak ditemukan" -> userNotFound
        "Password salah" -> wrongPassword
        "Token tidak valid atau kadaluarsa" -> invalidToken
        "Username wajib diisi" -> usernameRequired
        "Username minimal 3 karakter" -> usernameMinLength
        "Username tidak boleh mengandung spasi" -> usernameNoSpaces
        "Format email salah" -> emailInvalid
        "Password minimal 8 karakter" -> passwordMinLength
        "Nama hewan wajib diisi" -> animalNameRequired
        "Harga harus berupa angka" -> priceMustBeNumber
        "Format tanggal salah (YYYY-MM-DD)" -> dateInvalid
        else -> msg
    }
}

object StringsId : AppStrings {
    override val loading = "Memuat..."
    override val retry = "Coba Lagi"
    override val back = "Kembali"
    override val save = "Simpan"
    override val cancel = "Batal"
    override val optional = "Opsional"
    override val networkError = "Terjadi kesalahan jaringan"
    override val generalError = "Terjadi kesalahan"
    
    override val welcomeBack = "Selamat datang kembali!"
    override val email = "Email"
    override val password = "Password"
    override val hide = "Sembunyikan"
    override val show = "Lihat"
    override val login = "Masuk"
    override val noAccount = "Belum punya akun? Daftar sekarang"
    override val registerTitle = "Daftar TernakKU"
    override val registerSubtitle = "Buat akun baru untuk memulai"
    override val username = "Username"
    override val register = "Daftar"
    override val haveAccount = "Sudah punya akun? Masuk"
    override val loginSuccess = "Login Berhasil"
    override val registerSuccess = "Registrasi berhasil. Silakan masuk."
    override val tokenNotFound = "Token tidak ditemukan dari server"

    override val livestockList = "Daftar Hewan"
    override val logout = "Logout"
    override val refresh = "Refresh"
    override val noData = "Belum ada data hewan."
    override val addLivestock = "Tambah Hewan"
    override val typeLabel = "Jenis: "
    override val priceLabel = "Harga: "
    override val birthDateLabel = "Tanggal Lahir: "
    override val langToggle = "ID"

    override val editLivestock = "Edit Hewan"
    override val addLivestockTitle = "Tambah Hewan"
    override val nameLabel = "Nama Hewan"
    override val typeHint = "Jenis Hewan (mis: Sapi, Kambing)"
    override val birthDateHint = "Tanggal Lahir (YYYY-MM-DD)"
    override val statusLabel = "Status"
    override val priceInvalid = "Harga harus berupa angka valid di atas 0"
    override val requiredFields = "Nama, Jenis, dan Harga wajib diisi"
    override val addSuccess = "Data hewan berhasil ditambahkan"
    override val updateSuccess = "Data hewan berhasil diperbarui"
    override val detailTitle = "Detail Hewan"
    override val deleteTitle = "Hapus Hewan"
    override val deleteConfirm = "Apakah Anda yakin ingin menghapus data hewan ini? Tindakan ini tidak dapat dibatalkan."
    override val delete = "Hapus"
    override val deleteSuccess = "Data hewan berhasil dihapus"
    override val statusAvailable = "TERSEDIA"
    override val statusSold = "TERJUAL"

    override val emailUsed = "Email sudah digunakan"
    override val usernameUsed = "Username sudah digunakan"
    override val userNotFound = "User tidak ditemukan"
    override val wrongPassword = "Password salah"
    override val invalidToken = "Token tidak valid atau kadaluarsa"
    override val usernameRequired = "Username wajib diisi"
    override val usernameMinLength = "Username minimal 3 karakter"
    override val usernameNoSpaces = "Username tidak boleh mengandung spasi"
    override val emailInvalid = "Format email salah"
    override val passwordMinLength = "Password minimal 8 karakter"
    override val animalNameRequired = "Nama hewan wajib diisi"
    override val priceMustBeNumber = "Harga harus berupa angka"
    override val dateInvalid = "Format tanggal salah (YYYY-MM-DD)"
}

object StringsEn : AppStrings {
    override val loading = "Loading..."
    override val retry = "Retry"
    override val back = "Back"
    override val save = "Save"
    override val cancel = "Cancel"
    override val optional = "Optional"
    override val networkError = "A network error occurred"
    override val generalError = "An error occurred"
    
    override val welcomeBack = "Welcome back!"
    override val email = "Email"
    override val password = "Password"
    override val hide = "Hide"
    override val show = "Show"
    override val login = "Login"
    override val noAccount = "Don't have an account? Register now"
    override val registerTitle = "Register TernakKU"
    override val registerSubtitle = "Create a new account to get started"
    override val username = "Username"
    override val register = "Register"
    override val haveAccount = "Already have an account? Login"
    override val loginSuccess = "Login Successful"
    override val registerSuccess = "Registration successful. Please login."
    override val tokenNotFound = "Token not found from server"

    override val livestockList = "Livestock List"
    override val logout = "Logout"
    override val refresh = "Refresh"
    override val noData = "No livestock data available."
    override val addLivestock = "Add Livestock"
    override val typeLabel = "Type: "
    override val priceLabel = "Price: "
    override val birthDateLabel = "Birth Date: "
    override val langToggle = "EN"

    override val editLivestock = "Edit Livestock"
    override val addLivestockTitle = "Add Livestock"
    override val nameLabel = "Livestock Name"
    override val typeHint = "Type (e.g. Cow, Goat)"
    override val birthDateHint = "Birth Date (YYYY-MM-DD)"
    override val statusLabel = "Status"
    override val priceInvalid = "Price must be a valid number greater than 0"
    override val requiredFields = "Name, Type, and Price are required"
    override val addSuccess = "Livestock data successfully added"
    override val updateSuccess = "Livestock data successfully updated"
    override val detailTitle = "Livestock Details"
    override val deleteTitle = "Delete Livestock"
    override val deleteConfirm = "Are you sure you want to delete this livestock data? This action cannot be undone."
    override val delete = "Delete"
    override val deleteSuccess = "Livestock data successfully deleted"
    override val statusAvailable = "AVAILABLE"
    override val statusSold = "SOLD"

    override val emailUsed = "Email is already in use"
    override val usernameUsed = "Username is already in use"
    override val userNotFound = "User not found"
    override val wrongPassword = "Incorrect password"
    override val invalidToken = "Token is invalid or expired"
    override val usernameRequired = "Username is required"
    override val usernameMinLength = "Username must be at least 3 characters"
    override val usernameNoSpaces = "Username cannot contain spaces"
    override val emailInvalid = "Invalid email format"
    override val passwordMinLength = "Password must be at least 8 characters"
    override val animalNameRequired = "Livestock name is required"
    override val priceMustBeNumber = "Price must be a number"
    override val dateInvalid = "Invalid date format (YYYY-MM-DD)"
}

val LocalAppStrings = staticCompositionLocalOf<AppStrings> { StringsId }

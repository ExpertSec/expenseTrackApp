<div align="center">

# 💸 TrackApp

### Aplikasi Pencatat Keuangan Pribadi untuk Android

[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-2024.11-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose)
[![API](https://img.shields.io/badge/Min_API-26-3DDC84?style=flat-square&logo=android&logoColor=white)](https://developer.android.com/studio/releases/platforms)
[![Architecture](https://img.shields.io/badge/Clean_Architecture-✓-FF6B35?style=flat-square)](https://developer.android.com/topic/architecture)
[![License](https://img.shields.io/badge/License-MIT-brightgreen?style=flat-square)](LICENSE)

<br/>

> Catat pemasukan & pengeluaran, pantau statistik bulanan, dan kelola keuangan harianmu dengan mudah.

</div>

---

## 📱 Fitur

- **➕ Tambah / ✏️ Edit / 🗑️ Hapus** transaksi dengan validasi input
- **↩️ Undo delete** — batalkan penghapusan via snackbar
- **📊 Statistik bulanan** — grafik pemasukan vs pengeluaran + breakdown per kategori
- **🔍 Pencarian real-time** berdasarkan judul dan catatan
- **🔽 Filter** berdasarkan tipe transaksi dan kategori
- **📅 Navigasi bulan** — prev/next untuk melihat histori
- **🌙 Dark mode** — toggle langsung dari beranda
- **🏷️ 9 kategori** — Makanan 🍔, Transportasi 🚗, Belanja 🛍️, Kesehatan 💊, Hiburan 🎬, Pendidikan 📚, Tagihan 🧾, Gaji 💼, Lainnya 📦

---

## 🏗️ Arsitektur

Proyek ini menggunakan **Clean Architecture** dengan 3 layer yang sepenuhnya terpisah:

```
┌──────────────────────────────────────┐
│          PRESENTATION LAYER          │
│   Jetpack Compose · ViewModel        │
│   StateFlow · Hilt Navigation        │
└─────────────────┬────────────────────┘
                  │ memanggil
┌─────────────────▼────────────────────┐
│            DOMAIN LAYER              │
│   Use Cases · Repository Interface   │
│   Domain Models                      │
│   ✦ Pure Kotlin — no Android deps ✦  │
└─────────────────┬────────────────────┘
                  │ diimplementasi oleh
┌─────────────────▼────────────────────┐
│             DATA LAYER               │
│   Room Database · DAO · Entities     │
│   Repository Implementation          │
└──────────────────────────────────────┘
```

**Prinsip yang diterapkan:**
- Domain layer murni Kotlin — tidak bergantung pada Android atau Room
- Dependency Inversion — domain hanya tahu interface, bukan implementasi
- Unidirectional Data Flow — `StateFlow` dari ViewModel ke UI
- Single Source of Truth — Room sebagai satu-satunya sumber data lokal

---

## 📁 Struktur Folder

```
com.example.trackapp
│
├── domain/
│   ├── model/
│   │   ├── Transaction.kt                  ← Data class + enum Category & TransactionType
│   │   └── MonthSummary.kt                 ← Model ringkasan bulan & kategori
│   ├── repository/
│   │   └── TransactionRepository.kt        ← Interface abstraksi (tidak tahu Room)
│   └── usecase/
│       ├── TransactionUseCases.kt          ← Wrapper data class semua use case
│       ├── AddTransactionUseCase.kt        ← Validasi title & amount
│       ├── UpdateTransactionUseCase.kt
│       ├── DeleteTransactionUseCase.kt
│       ├── GetAllTransactionsUseCase.kt
│       ├── GetTransactionByIdUseCase.kt
│       ├── GetTransactionsByMonthUseCase.kt
│       ├── SearchTransactionsUseCase.kt
│       ├── GetMonthSummaryUseCase.kt
│       └── GetCategorySummaryUseCase.kt
│
├── data/
│   ├── local/
│   │   ├── dao/
│   │   │   └── TransactionDao.kt           ← Room DAO + SQL queries
│   │   ├── entity/
│   │   │   └── TransactionEntity.kt        ← Room Entity + mapper toDomain/toEntity
│   │   └── database/
│   │       └── ExpenseDatabase.kt          ← Room Database abstract class
│   └── repository/
│       └── TransactionRepositoryImpl.kt    ← Implementasi interface domain
│
├── presentation/
│   ├── viewmodel/
│   │   └── TransactionViewModel.kt         ← @HiltViewModel + StateFlow
│   └── ui/
│       ├── Navigation.kt                   ← Sealed class Screen + bottom nav items
│       ├── ExpenseTrackerApp.kt            ← NavHost + Scaffold utama
│       ├── screens/
│       │   ├── HomeScreen.kt               ← Summary card + list transaksi + swipe delete
│       │   ├── AddEditTransactionScreen.kt ← Form input + date picker + kategori grid
│       │   ├── StatisticsScreen.kt         ← Grafik bar + progress kategori
│       │   └── SearchScreen.kt             ← Search field + filter bottom sheet
│       ├── components/
│       │   └── TransactionItem.kt          ← TransactionItem, SummaryCard, MonthSelector
│       └── theme/
│           ├── Theme.kt                    ← Light & Dark color scheme Material3
│           └── Typography.kt              ← Text styles
│
├── di/
│   └── AppModule.kt                        ← DatabaseModule (@Provides) + RepositoryModule (@Binds)
│
├── TrackAppApplication.kt                  ← @HiltAndroidApp
└── MainActivity.kt                         ← @AndroidEntryPoint + edge-to-edge
```

---

## 🛠️ Tech Stack

| Library | Versi | Kegunaan |
|---------|-------|---------|
| Kotlin | 2.0.21 | Bahasa utama |
| Jetpack Compose BOM | 2024.11.00 | Declarative UI |
| Material3 | - | Design system |
| Room | 2.6.1 | Local database |
| Hilt | 2.52 | Dependency Injection |
| Navigation Compose | 2.8.4 | Navigasi antar screen |
| Lifecycle ViewModel | 2.8.7 | State + lifecycle aware |
| Coroutines + Flow | 1.9.0 | Async & reaktif |
| KSP | 2.0.21-1.0.27 | Kotlin Symbol Processing |

---

## 🚀 Cara Menjalankan

### Prasyarat
- Android Studio **Ladybug** atau lebih baru
- JDK **17**
- Perangkat / emulator **API 26+**

### Langkah

```bash
# Clone repository
git clone https://github.com/username/TrackApp.git

# Buka di Android Studio
# File → Open → pilih folder TrackApp

# Tunggu Gradle sync selesai, lalu Run (Shift+F10)
```

---

## 🗄️ Database Schema

```sql
TABLE transactions (
    id       INTEGER  PRIMARY KEY AUTOINCREMENT,
    title    TEXT     NOT NULL,
    amount   REAL     NOT NULL,
    category TEXT     NOT NULL,   -- nama enum: FOOD, TRANSPORT, dll
    type     TEXT     NOT NULL,   -- INCOME atau EXPENSE
    date     TEXT     NOT NULL,   -- format ISO: yyyy-MM-dd
    note     TEXT     DEFAULT ''
)
```

---

## 📐 Alur Data

```
User Action
     ↓
Compose Screen
     ↓
ViewModel (viewModelScope.launch)
     ↓
UseCase (validasi + business logic)
     ↓
Repository Interface
     ↓
RepositoryImpl → Room DAO
     ↓
Flow<List<Entity>> → map toDomain()
     ↓
StateFlow di ViewModel
     ↓
collectAsStateWithLifecycle()
     ↓
Recomposition UI
```

---

## 💡 Rencana Pengembangan

- [ ] Export laporan ke CSV / PDF
- [ ] Budget limit per kategori + notifikasi
- [ ] Recurring transaction otomatis
- [ ] Home screen widget (Jetpack Glance)
- [ ] Backup ke Google Drive
- [ ] Grafik tren 6 bulan
- [ ] Multi-currency

---

## 📄 Lisensi

Distributed under the MIT License. See `LICENSE` for more information.

---

<div align="center">
Dibuat dengan ❤️ menggunakan Jetpack Compose & Clean Architecture
</div>

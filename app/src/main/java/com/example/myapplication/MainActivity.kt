package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.benchmark.traceprocessor.Row
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Cyan
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            AnimalList()
            NameInputScreen()
//            TodoApp()
//            MyApplicationTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()
//                ){innerPadding ->
//
//                    Column(
////                      name = "Selamat Datang",
//                        modifier = Modifier.padding(innerPadding),
//                        horizontalAlignment = Alignment.CenterHorizontally,
//                        verticalArrangement = Arrangement.spacedBy(20.dp)
//                    ){
//                }
////                    Greeting()
////                    ProfileCard()
////                    CounterButton()
////                    StyledButton()
////                    MyApp()
//                    AnimalList()
//                }
//            }
        }
    }

    @Composable
    fun Greeting(name: String, modifier: Modifier = Modifier) {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
    }

    @Preview(showBackground = true)
    @Composable
    fun PreviewStyledButton() {
        StyledButton()
    }

    @Composable
    fun ProfileCard() {
        // Membuat susunan vertikal
        Column(
            modifier = Modifier.padding(16.dp) // Memberi jarak 16dp
        ) {
            Text(text = "Nama: Budi Santoso", fontSize = 24.sp)
            Text(text = "Pekerjaan: Android Developer", fontSize = 16.sp)

            // Spacer memberi jarak kosong
            Spacer(modifier = Modifier.height(8.dp))

            // Membuatan susunan horizontal
            Row {
                Text(text = "Umur: 25")
                Spacer(modifier = Modifier.width(16.dp))
                Text(text = "Kota: Jakarta")
            }
        }
    }

    @Composable
    fun StyledButton() {
        Column(
            modifier = Modifier.padding(16.dp) // Memberi jarak 16dp
        ) {
            Text(
                text = "Klik Saya",
                color = Color.White,
                modifier = Modifier
                    .padding(20.dp)
                    .background(Color.Blue)
                    .padding(10.dp)
                    .clickable { println("Tombol diklik") }
            )
        }
    }

    @Composable
    fun CounterButton() {
        // 'remenber' menyimpan nilai saat UI digambar ulang
        // 'mutableStateOf' membuat nilai ini bisa diamati perubahannya
        var count by remember { mutableStateOf(0) }

        Column() {
            Text(text = "Angka saat ini: $count", fontSize = 30.sp)

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = { count++ }) {
                Text(text = "Tambah +1")
            }
            Button(onClick = { count-- }) {
                Text(text = "Kurang -1")
            }
        }
    }


    @Composable
    fun MyApp() {
        // State untuk menyimpan status online/offline
        var isOnline by remember { mutableStateOf(false) }

        // Layout utama (layar penuh ditengah)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            //Kartu Profil
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.LightGray)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Nama Pengguna",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    //Text Status berubah sesuai variabel 'iisOnline'
                    Text(
                        text = if (isOnline) "Status: Online" else "Status: Offline",
                        fontSize = 18.sp
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    //Tombol untuk mengubah status
                    Button(onClick = { isOnline = !isOnline }) {
                        Text(text = "Ubah Status")
                    }
                }
            }
        }
    }
}

@Composable
fun AnimalList(){
    val animals = listOf(
        "Kucing", "Anjing", "Burung", "Ikan", "Ular", "Gajah", "Harimau", "Singa", "Kuda", "Kelinci",
        "Kambing", "Sapi", "Kerbau", "Ayam", "Bebek", "Angsa", "Merpati", "Elang", "Rajawali", "Cendrawasih",
        "Kuda Laut", "Paus", "Lumba-lumba", "Hiu", "Gurita", "Ubur-ubur", "Kepiting", "Udang", "Belut", "Lele",
        "Katak", "Kadal", "Buaya", "Komodo", "Tokek", "Iguana", "Penyu", "Kura-kura", "Kalajengking", "Laba-laba",
        "Kupu-kupu", "Lebah", "Tawon", "Semut", "Belalang", "Jangkrik", "Capung", "Nyamuk", "Lalat", "Kecoak",
        "Panda", "Koala", "Kanguru", "Beruang", "Serigala", "Rubah", "Cheetah", "Macan Tutul", "Jaguar", "Hyena",
        "Badak", "Zebra", "Jerapah", "Antelop", "Bison", "Tapir", "Kuda Nil", "Landak", "Musang", "Rakoon",
        "Tupai", "Hamster", "Marmut", "Kelelawar", "Monyet", "Simpanse", "Gorila", "Orangutan", "Lemur", "Tarsius",
        "Flamingo", "Bangau", "Pelikan", "Albatros", "Penguin", "Burung Hantu", "Kakatua", "Nuri", "Parkit", "Kenari",
        "Salmon", "Tuna", "Sarden", "Makarel", "Kakap", "Kerapu", "Patin", "Gabus", "Bandeng", "Teri"
    )

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // items () adalah fungsi untuk mengiterasi data
        items(animals){ animal ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.Cyan)
            ){
                Text(
                    text = animal,
                    fontSize = 24.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

    }
}

@Composable
fun NameInputScreen(){
    // State disimpan di sini (induk)
    var name by remember {mutableStateOf("")}

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(text = "Halo, $name!", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        // OutlinedTextField menerima 'value' dan 'onValueChange'
        OutlinedTextField(
            value = name, // Nilai saat ini
            onValueChange = { newText ->
                name = newText // Aksi saat user mengetik
        },
            label = { Text("Masukkan Nama")},
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun TodoApp() {
    var tasks by remember { mutableStateOf(listOf<String>()) }
    var inputText by remember { mutableStateOf("") }

    Scaffold(
        // 1. Top App Bar (Header)
        topBar = {
            TopAppBar(
                title = { Text("Aplikasi Tugas Saya") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    titleContentColor = Color.White
                )
            )
        },
        // 2. Floating Action Button (Tombol aksi bawah)
        floatingActionButton = {
            FloatingActionButton(onClick = {
                if (inputText.isNotBlank()) {
                    tasks = tasks + inputText // Tambah tugas baru
                    inputText = "" // Kosongkan input
                }
            }) {
                Icon(Icons.Default.Add, contentDescription = "Tambah")
            }
        }
    ) { innerPadding ->
        // 3. Content Area (Isi utama)
        Column(
            modifier = Modifier
                .padding(innerPadding) // Penting agar konten tidak tertutup AppBar
                .padding(16.dp)
        ) {
            //Input Area
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                label = { Text("Tugas Baru") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Daftar Tugas
            LazyColumn {
                items(tasks) { task ->
                    TaskItem(task)
                }
            }
        }
    }
}
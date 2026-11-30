package com.latihan.mobilelanjut

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color(0xFFFDF7FA)
                ) { innerPadding ->
                    DashboardP1Screen(paddingValues = innerPadding)
                }
            }
        }
    }
}

@Composable
fun DashboardP1Screen(paddingValues: PaddingValues) {
    // Palet warna kustom pilihan sendiri
    val themeColor = Color(0xFFAD1457)
    val softCardColor = Color(0xFFFCE4EC)

    // Mengambil teks dari strings.xml
    val nama = stringResource(R.string.student_name)
    val kelas = stringResource(R.string.student_class)
    val targetTitle = stringResource(R.string.learning_target_title)
    val targetDesc = stringResource(R.string.learning_target_desc)

    // State jumlah klik tombol
    var klikCount by remember { mutableIntStateOf(0) }
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .verticalScroll(scrollState)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Kartu 1: Identitas Mahasiswa
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = themeColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.22f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = nama.trim().take(2).uppercase(),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = nama,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = kelas,
                        color = Color.White.copy(alpha = 0.92f),
                        fontSize = 13.sp
                    )
                }
            }
        }

        // Kartu 2: Informasi Proyek
        ElevatedCard(
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Informasi Proyek Latihan P1",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = themeColor
                )
                Text(
                    text = "Package: com.latihan.mobilelanjut",
                    fontSize = 13.sp
                )
                Text(
                    text = "Status Tombol Uji: Diklik $klikCount kali",
                    fontSize = 13.sp
                )
            }
        }

        // Tombol Uji Klik & Logcat
        Button(
            onClick = {
                klikCount++
                Log.d("LatihanP1", "Tombol diklik ke-$klikCount oleh $nama")
            },
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = themeColor),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(
                text = "Uji Klik & Catat ke Logcat ($klikCount)",
                fontWeight = FontWeight.SemiBold
            )
        }

        // Kartu 3: Target Belajar & Ide Aplikasi Mobile
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = softCardColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = targetTitle,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = themeColor
                )
                Text(
                    text = targetDesc,
                    fontSize = 13.sp,
                    lineHeight = 19.sp,
                    color = Color(0xFF1E293B)
                )
            }
        }
    }
}
package com.akshara.presentation.ui.compose

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.akshara.R
import com.akshara.data.model.Subject
import com.akshara.presentation.ui.*
import com.akshara.presentation.viewmodel.MainViewModel
import com.github.mikephil.charting.charts.RadarChart
import com.github.mikephil.charting.data.RadarData
import com.github.mikephil.charting.data.RadarDataSet
import com.github.mikephil.charting.data.RadarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainActivityScreen(viewModel: MainViewModel) {
    val context = LocalContext.current
    val subjects by viewModel.allSubjects.observeAsState(initial = emptyList())
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = Color(0xFFF5F5F5) // Approximate @color/colorBackground
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = android.R.drawable.ic_menu_agenda),
                    contentDescription = "App Logo",
                    modifier = Modifier.size(32.dp),
                    colorFilter = ColorFilter.tint(Color(0xFF6200EE)) // @color/colorPrimary
                )
                Text(
                    text = "Akshara Deepa",
                    color = Color(0xFF6200EE),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .weight(1f)
                )
                Image(
                    painter = painterResource(id = android.R.drawable.ic_menu_preferences),
                    contentDescription = "Profile",
                    modifier = Modifier
                        .size(36.dp)
                        .clickable {
                            context.startActivity(Intent(context, ProfileActivity::class.java))
                        },
                    colorFilter = ColorFilter.tint(Color.Gray) // @color/textSecondary
                )
            }

            Text(
                text = "Welcome Back! Your Offline Study Hub",
                color = Color.Gray,
                fontSize = 16.sp,
                modifier = Modifier.padding(top = 8.dp)
            )

            // Quick Actions Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
                    .horizontalScroll(rememberScrollState())
            ) {
                FilledTonalButton(
                    onClick = { context.startActivity(Intent(context, FlashcardsActivity::class.java)) },
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Text("🃏 Flashcards")
                }
                FilledTonalButton(
                    onClick = { context.startActivity(Intent(context, GlossaryActivity::class.java)) },
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Text("📖 Glossary")
                }
                FilledTonalButton(
                    onClick = { context.startActivity(Intent(context, ProfileActivity::class.java)) }
                ) {
                    Text("👤 Profile & Settings")
                }
            }

            // Fact of the Day Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "💡 Fact of the Day",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE65100)
                    )
                    Text(
                        text = "Did you know? Honey never spoils. Archaeologists have found pots of honey in ancient Egyptian tombs that are over 3,000 years old and still perfectly edible!",
                        fontSize = 14.sp,
                        color = Color(0xFFE65100),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            // Strength Map Card
            if (subjects.isNotEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White) // @color/colorSurface
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Strength Map",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black // @color/textPrimary
                        )
                        StrengthRadarChart(subjects = subjects)
                    }
                }
            }

            // Subjects List
            Text(
                text = "Subjects",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black, // @color/textPrimary
                modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
            )

            // Render subjects directly in Column instead of RecyclerView
            subjects.forEach { subject ->
                SubjectItem(subject) {
                    val intent = Intent(context, ChapterListActivity::class.java)
                    intent.putExtra("SUBJECT_ID", subject.id)
                    intent.putExtra("SUBJECT_NAME", subject.name)
                    context.startActivity(intent)
                }
            }
        }
    }
}

@Composable
fun StrengthRadarChart(subjects: List<Subject>) {
    AndroidView(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
            .padding(top = 8.dp),
        factory = { context ->
            RadarChart(context).apply {
                description.isEnabled = false
                webLineWidth = 1f
                webColor = android.graphics.Color.LTGRAY
                webLineWidthInner = 1f
                webColorInner = android.graphics.Color.LTGRAY
                
                yAxis.apply {
                    axisMinimum = 0f
                    axisMaximum = 100f
                    setDrawLabels(false)
                }
            }
        },
        update = { chart ->
            val entries = ArrayList<RadarEntry>()
            val labels = ArrayList<String>()
            val scores = listOf(80f, 60f, 90f)

            for (i in subjects.indices) {
                val score = if (i < scores.size) scores[i] else 50f
                entries.add(RadarEntry(score))
                labels.add(subjects[i].name)
            }

            val dataSet = RadarDataSet(entries, "Mastery Level").apply {
                color = android.graphics.Color.parseColor("#6200EE")
                fillColor = android.graphics.Color.parseColor("#BB86FC")
                setDrawFilled(true)
                fillAlpha = 180
                lineWidth = 2f
                isDrawHighlightCircleEnabled = true
                setDrawHighlightIndicators(false)
            }

            val radarData = RadarData(dataSet).apply {
                setValueTextSize(8f)
                setDrawValues(false)
            }

            chart.data = radarData
            chart.xAxis.apply {
                valueFormatter = IndexAxisValueFormatter(labels)
                textSize = 12f
            }
            chart.animateXY(1400, 1400)
            chart.invalidate()
        }
    )
}

@Composable
fun SubjectItem(subject: Subject, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = subject.name,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.Black
            )
            Text(
                text = subject.description,
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

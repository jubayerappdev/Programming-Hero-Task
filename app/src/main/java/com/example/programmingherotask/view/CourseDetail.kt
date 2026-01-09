package com.example.programmingherotask.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.programmingherotask.viewmodel.CourseDetailViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseDetailScreen(
    onBackClick: () -> Unit,
    viewModel: CourseDetailViewModel = hiltViewModel()
) {
    val course by viewModel.course.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Course Details") },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text("← Back")
                    }
                }
            )
        }
    ) { padding ->
        course?.let { c ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = c.title,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = c.descriptionShort,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.DarkGray
                )

                Divider()

                DetailRow("Instructor", c.instructorName)
                DetailRow("Expertise", c.instructorExpertise)
                DetailRow("Duration", "${c.durationWeeks} weeks")
                DetailRow("Price", "$${c.priceUsd}")
                DetailRow("Rating", "⭐ ${c.rating}")
                DetailRow("Premium", if (c.isPremium) "Yes" else "No")

                Text("Tags:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    c.tags.forEach { tag ->
                        Box(
                            modifier = Modifier
                                .background(Color(0xFFE3F2FD), RoundedCornerShape(6.dp))
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(tag, color = Color(0xFF1976D2))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = { viewModel.markAsEnrolled() },
                    enabled = !c.isEnrolled,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (c.isEnrolled) Color.Gray else MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text(if (c.isEnrolled) "Already Enrolled" else "Mark as Enrolled")
                }
            }
        }
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontWeight = FontWeight.SemiBold)
        Text(value, color = Color.Gray)
    }
}
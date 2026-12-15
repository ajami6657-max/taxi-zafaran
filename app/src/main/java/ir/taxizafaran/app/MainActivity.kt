package ir.taxizafaran.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val saffron = androidx.compose.ui.graphics.Color(0xFFE0A323)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme(colorScheme = lightColorScheme(primary = saffron)) { TaxiHome() } }
    }
}

@Composable
fun TaxiHome() {
    var service by remember { mutableStateOf("سفر شهری") }
    var county by remember { mutableStateOf("بیرجند") }
    var countyMenu by remember { mutableStateOf(false) }
    var origin by remember { mutableStateOf("") }
    var destination by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }

    val counties = listOf(
        "بیرجند", "قائنات", "طبس", "فردوس", "نهبندان",
        "سربیشه", "درمیان", "سرایان", "بشرویه", "خوسف", "زیرکوه"
    )
    val services = listOf("سفر شهری", "سفر بین‌شهری", "تاکسی بانوان", "ارسال بسته و پیک", "وانت‌بار و حمل بار", "یدک‌کش و امداد خودرو")

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("تاکسی زعفران", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("سامانه حمل‌ونقل تمام استان خراسان جنوبی", style = MaterialTheme.typography.bodyLarge)
        Text("محدوده خدمت", fontWeight = FontWeight.Bold)
        Box {
            OutlinedButton(onClick = { countyMenu = true }, modifier = Modifier.fillMaxWidth()) {
                Text("شهرستان: $county")
            }
            DropdownMenu(expanded = countyMenu, onDismissRequest = { countyMenu = false }) {
                counties.forEach { item ->
                    DropdownMenuItem(text = { Text(item) }, onClick = {
                        county = item
                        countyMenu = false
                    })
                }
            }
        }
        Text("نوع خدمت", fontWeight = FontWeight.Bold)
        services.forEach { item ->
            FilterChip(selected = service == item, onClick = { service = item }, label = { Text(item) })
        }
        OutlinedTextField(
            value = origin,
            onValueChange = { origin = it },
            label = { Text("مبدأ؛ شهر، روستا یا نشانی دقیق") },
            placeholder = { Text("مثلاً روستای ...، خیابان ...") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2
        )
        OutlinedTextField(
            value = destination,
            onValueChange = { destination = it },
            label = { Text("مقصد؛ شهر، روستا یا نشانی دقیق") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2
        )
        Text("نیازی به روشن‌کردن GPS نیست؛ می‌توانید نشانی روستا یا محل خود را دستی بنویسید.", style = MaterialTheme.typography.bodySmall)
        OutlinedTextField(
            value = note,
            onValueChange = { note = it },
            label = { Text("توضیحات تکمیلی (اختیاری)") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                status = when {
                    origin.isBlank() -> "لطفاً مبدأ را وارد کنید."
                    destination.isBlank() -> "لطفاً مقصد را وارد کنید."
                    else -> "اطلاعات مسیر آماده است؛ ارسال واقعی درخواست پس از راه‌اندازی سرور و سامانه رانندگان فعال می‌شود."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("بررسی درخواست") }
        if (status.isNotBlank()) Text(status, color = MaterialTheme.colorScheme.primary)
        HorizontalDivider()
        Text("پوشش برنامه‌ریزی‌شده: هر ۱۱ شهرستان خراسان جنوبی؛ شامل شهرها و روستاها.", style = MaterialTheme.typography.bodySmall)
        Text("تعرفه و زمان رسیدن پس از اتصال به سامانه رانندگان نمایش داده می‌شود.", style = MaterialTheme.typography.bodySmall)
        Text("نسخه آزمایشی ۰٫۲٫۰", style = MaterialTheme.typography.labelSmall)
    }
}

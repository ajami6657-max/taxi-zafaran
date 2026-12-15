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
    var origin by remember { mutableStateOf("مبدأ را وارد کنید") }
    var destination by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    val services = listOf("سفر شهری", "ارسال بسته", "وانت‌بار", "یدک‌کش", "بانوان")
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("تاکسی زعفران", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("سامانه درخواست سفر در بیرجند", style = MaterialTheme.typography.bodyLarge)
        Text("انتخاب خدمت", fontWeight = FontWeight.Bold)
        services.forEach { item ->
            FilterChip(selected = service == item, onClick = { service = item }, label = { Text(item) })
        }
        OutlinedTextField(value = origin, onValueChange = { origin = it }, label = { Text("مبدأ / نشانی یا توضیحات مسیر") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = destination, onValueChange = { destination = it }, label = { Text("مقصد") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text("توضیحات تکمیلی (اختیاری)") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = { note = if (destination.isBlank()) "لطفاً مقصد را وارد کنید." else "درخواست شما در نسخه آزمایشی ثبت آنلاین نمی‌شود؛ اتصال سرور در مرحله بعد اضافه می‌شود." }, modifier = Modifier.fillMaxWidth()) { Text("بررسی درخواست") }
        if (note.startsWith("درخواست شما") || note.startsWith("لطفاً")) Text(note, color = MaterialTheme.colorScheme.primary)
        HorizontalDivider()
        Text("تعرفه و زمان رسیدن پس از اتصال به سامانه رانندگان نمایش داده می‌شود.", style = MaterialTheme.typography.bodySmall)
        Text("نسخه آزمایشی ۰٫۱٫۰", style = MaterialTheme.typography.labelSmall)
    }
}

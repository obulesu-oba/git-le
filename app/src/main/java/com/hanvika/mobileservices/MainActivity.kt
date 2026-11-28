package com.hanvika.mobileservices

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HanvikaApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HanvikaApp() {
    var device by remember { mutableStateOf("Android") }
    var model by remember { mutableStateOf("") }
    var service by remember { mutableStateOf("Display Replacement") }
    var customer by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var area by remember { mutableStateOf("") }
    var issue by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("1000") }
    var advance by remember { mutableStateOf("300") }
    var payment by remember { mutableStateOf("Advance payment") }
    var distance by remember { mutableStateOf("0–5 km") }
    var fulfilment by remember { mutableStateOf("Pickup and delivery") }
    var confirmation by remember { mutableStateOf(false) }

    val delivery = when (distance) {
        "0–5 km" -> "2–3 days"
        "5–15 km" -> "3–4 days"
        else -> "4–5 days or confirmation"
    }
    val total = amount.toDoubleOrNull() ?: 0.0
    val advanceValue = advance.toDoubleOrNull() ?: 0.0
    val remaining = if (payment == "Full payment") 0.0 else (total - advanceValue).coerceAtLeast(0.0)

    MaterialTheme(colorScheme = lightColorScheme(primary = androidx.compose.ui.graphics.Color(0xFF174A70))) {
        Scaffold(topBar = {
            CenterAlignedTopAppBar(title = {
                Column {
                    Text("HANVIKA", fontWeight = FontWeight.Bold)
                    Text("MOBILE SERVICES • HYDERABAD", style = MaterialTheme.typography.labelSmall)
                }
            })
        }) { padding ->
            Column(
                Modifier.padding(padding).padding(16.dp).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Your Phone, Our Care.", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text("Android & iPhone repair booking")
                Card {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Book a repair", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Phone type")
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilterChip(selected = device == "Android", onClick = { device = "Android" }, label = { Text("Android") })
                            FilterChip(selected = device == "iPhone", onClick = { device = "iPhone" }, label = { Text("iPhone") })
                        }
                        OutlinedTextField(model, { model = it }, label = { Text("Phone model") }, modifier = Modifier.fillMaxWidth())
                        Text("Repair service")
                        listOf("Display Replacement", "Battery Replacement", "Charging Repair", "Software Problems", "Water Damage", "Speaker & Mic Repair", "Other Repair").forEach {
                            FilterChip(selected = service == it, onClick = { service = it }, label = { Text(it) })
                        }
                        OutlinedTextField(customer, { customer = it }, label = { Text("Customer name") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(phone, { phone = it }, label = { Text("Mobile number") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone), modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(area, { area = it }, label = { Text("Area / PIN code") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(issue, { issue = it }, label = { Text("Describe the issue") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
                    }
                }
                Card {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Pickup & delivery", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        listOf("Pickup and delivery", "Shop visit only").forEach {
                            Row {
                                RadioButton(selected = fulfilment == it, onClick = { fulfilment = it })
                                Text(it, Modifier.padding(top = 12.dp))
                            }
                        }
                        Text("Distance from shop")
                        listOf("0–5 km", "5–15 km", "Above 15 km").forEach {
                            Row {
                                RadioButton(selected = distance == it, onClick = { distance = it })
                                Text(it, Modifier.padding(top = 12.dp))
                            }
                        }
                        Text("Estimated delivery: $delivery", fontWeight = FontWeight.Bold)
                        Text("This is an estimate; final date depends on repair complexity and spare-parts availability.")
                    }
                }
                Card {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Payment", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        OutlinedTextField(amount, { amount = it }, label = { Text("Estimated total amount (₹)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth())
                        listOf("Advance payment", "Full payment").forEach {
                            Row {
                                RadioButton(selected = payment == it, onClick = { payment = it })
                                Text(it, Modifier.padding(top = 12.dp))
                            }
                        }
                        if (payment == "Advance payment") {
                            OutlinedTextField(advance, { advance = it }, label = { Text("Advance amount (₹)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth())
                            Text("Balance due at delivery: ₹${"%.2f".format(remaining)}")
                        } else {
                            Text("Payable upfront: ₹${"%.2f".format(total)}")
                        }
                        Text("Payment collection is not connected in this first version. Do not treat this screen as proof of payment.")
                    }
                }
                Button(
                    onClick = { confirmation = true },
                    enabled = customer.isNotBlank() && phone.isNotBlank() && model.isNotBlank() && area.isNotBlank(),
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Review booking") }
                if (confirmation) {
                    Card {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("Booking summary", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text("$customer • $phone")
                            Text("$device $model")
                            Text("Service: $service")
                            Text("Area: $area • Distance: $distance")
                            Text("Delivery estimate: $delivery")
                            Text("Payment: $payment • Total: ₹${"%.2f".format(total)}")
                            if (payment == "Advance payment") Text("Advance: ₹${"%.2f".format(advanceValue)} • Balance: ₹${"%.2f".format(remaining)}")
                            Text("Fulfilment: $fulfilment")
                            Text("This summary is currently shown on this device only. Online booking storage, notifications, live distance calculation and payment gateway must be integrated before public launch.")
                        }
                    }
                }
                Text("Hanvika Mobile Services • Hyderabad", style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

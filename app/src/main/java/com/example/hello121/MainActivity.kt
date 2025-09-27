package com.example.hello121

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.hello121.ui.theme.Hello121Theme
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.layout.size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Divider
import androidx.compose.material3.ListItem
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
import kotlin.random.Random
import androidx.compose.material3.TextButton
import androidx.compose.ui.graphics.Brush

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Hello121Theme {
                val navController = rememberNavController()
                AppNavHost(navController = navController)
            }
        }
    }
}

private object Routes {
    const val Login = "login"
    const val Register = "register"
    const val Forgot = "forgot"
    const val Home = "home"
    const val Contacts = "contacts"
    const val Tips = "tips"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Routes.Login) {
        composable(Routes.Login) { LoginScreen(
            onLoginSuccess = { navController.navigate(Routes.Home) { popUpTo(Routes.Login) { inclusive = true } } },
            onRegister = { navController.navigate(Routes.Register) },
            onForgot = { navController.navigate(Routes.Forgot) }
        ) }
        composable(Routes.Register) { RegisterScreen(onBack = { navController.popBackStack() }) }
        composable(Routes.Forgot) { ForgotScreen(onBack = { navController.popBackStack() }) }
        composable(Routes.Home) { HomeScaffold(
            onLogout = { navController.navigate(Routes.Login) { popUpTo(0) } },
            onOpenContacts = { navController.navigate(Routes.Contacts) },
            onOpenTips = { navController.navigate(Routes.Tips) }
        ) }
        composable(Routes.Contacts) { EmergencyContactsScreen(onBack = { navController.popBackStack() }) }
        composable(Routes.Tips) { SafetyTipsScreen(onBack = { navController.popBackStack() }) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(onLoginSuccess: () -> Unit, onRegister: () -> Unit, onForgot: () -> Unit) {
	var emailOrPhone by remember { mutableStateOf("") }
	var password by remember { mutableStateOf("") }
	var showPassword by remember { mutableStateOf(false) }

	Scaffold(topBar = { }) { inner ->
		Box(
			modifier = Modifier
				.padding(inner)
				.fillMaxSize()
				.background(
					Brush.linearGradient(
						colors = listOf(
							Color(0xFF0F2027),
							Color(0xFF203A43),
							Color(0xFF2C5364)
						)
					)
				),
			contentAlignment = Alignment.Center
		) {
			Card(
				modifier = Modifier
					.padding(horizontal = 24.dp)
					.fillMaxWidth(),
				shape = RoundedCornerShape(20.dp),
				colors = CardDefaults.cardColors(
					containerColor = Color.White.copy(alpha = 0.96f)
				),
				elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
			) {
				Column(
					modifier = Modifier.padding(24.dp),
					horizontalAlignment = Alignment.CenterHorizontally
				) {
					Text(
						text = "Collision Catcher",
						style = MaterialTheme.typography.headlineMedium,
						fontWeight = FontWeight.Bold
					)
					Spacer(Modifier.height(6.dp))
					Text(
						text = "Welcome back",
						style = MaterialTheme.typography.bodyMedium,
						color = MaterialTheme.colorScheme.onSurfaceVariant
					)
					Spacer(Modifier.height(20.dp))

					OutlinedTextField(
						value = emailOrPhone,
						onValueChange = { emailOrPhone = it },
						label = { Text("Email or Phone") },
						leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
						modifier = Modifier.fillMaxWidth()
					)
					Spacer(Modifier.height(12.dp))
					OutlinedTextField(
						value = password,
						onValueChange = { password = it },
						label = { Text("Password") },
						leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
						visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
						trailingIcon = {
							IconButton(onClick = { showPassword = !showPassword }) {
								Icon(
									imageVector = if (showPassword) Icons.Default.VisibilityOff else Icons.Default.Visibility,
									contentDescription = if (showPassword) "Hide password" else "Show password"
								)
							}
						},
						modifier = Modifier.fillMaxWidth()
					)

					Spacer(Modifier.height(6.dp))
					Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
						TextButton(onClick = onForgot) { Text("Forgot Password?") }
					}

					Spacer(Modifier.height(6.dp))
					Button(onClick = onLoginSuccess, modifier = Modifier.fillMaxWidth()) { Text("Sign in") }
					Spacer(Modifier.height(10.dp))
					OutlinedCard(
						modifier = Modifier.fillMaxWidth(),
						onClick = onRegister
					) {
						Box(modifier = Modifier.padding(12.dp), contentAlignment = Alignment.Center) {
							Text("Don't have an account? Register")
						}
					}
				}
			}
		}
	}
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(onBack: () -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Register") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null) } }) }) { inner ->
        Column(modifier = Modifier.padding(inner).padding(16.dp)) {
            var name by remember { mutableStateOf("") }
            var email by remember { mutableStateOf("") }
            var phone by remember { mutableStateOf("") }
            var vehicleNo by remember { mutableStateOf("") }
            var password by remember { mutableStateOf("") }
            var confirmPassword by remember { mutableStateOf("") }

            Text(text = "Create Account", style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = vehicleNo, onValueChange = { vehicleNo = it }, label = { Text("Vehicle Registration Number") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = confirmPassword, onValueChange = { confirmPassword = it }, label = { Text("Confirm Password") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))
            Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Register") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForgotScreen(onBack: () -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Forgot Password") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null) } }) }) { inner ->
        Column(modifier = Modifier.padding(inner).padding(16.dp)) {
            var contact by remember { mutableStateOf("") }
            var otp by remember { mutableStateOf("") }
            var newPass by remember { mutableStateOf("") }
            var step by remember { mutableStateOf(1) }
            when (step) {
                1 -> {
                    Text("Enter registered Email or Phone", style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(value = contact, onValueChange = { contact = it }, label = { Text("Email / Phone") }, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = { step = 2 }, modifier = Modifier.fillMaxWidth()) { Text("Send OTP") }
                }
                2 -> {
                    Text("Verify OTP", style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(value = otp, onValueChange = { otp = it }, label = { Text("OTP") }, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = { step = 3 }, modifier = Modifier.fillMaxWidth()) { Text("Verify") }
                }
                else -> {
                    Text("Reset Password", style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(value = newPass, onValueChange = { newPass = it }, label = { Text("New Password") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Update Password") }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScaffold(onLogout: () -> Unit, onOpenContacts: () -> Unit, onOpenTips: () -> Unit) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf(
        TabItem("Home", Icons.Default.Home),
        TabItem("Speed", Icons.Default.Speed),
        TabItem("Location", Icons.Default.LocationOn),
        TabItem("Theft", Icons.Default.Security),
        TabItem("Profile", Icons.Default.Person)
    )
    Scaffold(
        topBar = { TopAppBar(title = { Text("Collision Catcher") }, actions = { Button(onClick = onLogout) { Text("Logout") } }) },
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Icon(item.icon, contentDescription = item.title) },
                        label = { Text(item.title) }
                    )
                }
            }
        }
    ) { inner ->
        Column(modifier = Modifier.padding(inner).padding(16.dp)) {
            when (selectedTab) {
                0 -> HomeDashboard(onOpenContacts = onOpenContacts, onOpenTips = onOpenTips)
                1 -> SpeedScreen()
                2 -> LocationScreen()
                3 -> TheftScreen()
                else -> ProfileScreen()
            }
        }
    }
}

private data class TabItem(val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

@Composable
fun HomeDashboard(onOpenContacts: () -> Unit, onOpenTips: () -> Unit) {
    var currentSpeed by remember { mutableStateOf(0) }
    var isMonitoring by remember { mutableStateOf(true) }
    var collisionRisk by remember { mutableStateOf("LOW") }
    var lastUpdate by remember { mutableStateOf("2 min ago") }
    
    // Simulate real-time data updates
    LaunchedEffect(Unit) {
        while (true) {
            delay(2000)
            currentSpeed = Random.nextInt(0, 120)
            collisionRisk = when {
                currentSpeed > 100 -> "HIGH"
                currentSpeed > 80 -> "MEDIUM"
                else -> "LOW"
            }
            lastUpdate = "Just now"
        }
    }
    
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            // Welcome Header
            Text(
                text = "Welcome to Collision Catcher",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Your vehicle safety companion",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        
        item {
            // Main Status Card
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = when (collisionRisk) {
                        "HIGH" -> Color(0xFFFFEBEE)
                        "MEDIUM" -> Color(0xFFFFF3E0)
                        else -> Color(0xFFE8F5E8)
                    }
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 140.dp)
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            when (collisionRisk) {
                                "HIGH" -> Icons.Default.Warning
                                "MEDIUM" -> Icons.Default.Warning
                                else -> Icons.Default.CheckCircle
                            },
                            contentDescription = null,
                            modifier = Modifier.size(48.dp),
                            tint = when (collisionRisk) {
                                "HIGH" -> Color(0xFFD32F2F)
                                "MEDIUM" -> Color(0xFFFF9800)
                                else -> Color(0xFF4CAF50)
                            }
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Collision Risk: $collisionRisk",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = when (collisionRisk) {
                                "HIGH" -> Color(0xFFD32F2F)
                                "MEDIUM" -> Color(0xFFFF9800)
                                else -> Color(0xFF4CAF50)
                            }
                        )
                        Text(
                            text = "Last updated: $lastUpdate",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
        
        item {
            // Real-time Metrics Grid
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ModernMetricCard(
                    title = "Current Speed",
                    value = "$currentSpeed km/h",
                    icon = Icons.Default.Speed,
                    color = Color(0xFF1E3A8A),
                    modifier = Modifier.weight(1f)
                )
                ModernMetricCard(
                    title = "Monitoring",
                    value = if (isMonitoring) "ACTIVE" else "INACTIVE",
                    icon = Icons.Default.Security,
                    color = if (isMonitoring) Color(0xFF059669) else Color(0xFFDC2626),
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ModernMetricCard(
                    title = "Location",
                    value = "TRACKING",
                    icon = Icons.Default.LocationOn,
                    color = Color(0xFF0EA5E9),
                    modifier = Modifier.weight(1f)
                )
                ModernMetricCard(
                    title = "Battery",
                    value = "85%",
                    icon = Icons.Default.Settings,
                    color = Color(0xFF7C3AED),
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        item {
            // Quick Actions
            Text(
                text = "Quick Actions",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ActionButton(
                    text = "Emergency\nContacts",
                    icon = Icons.Default.Phone,
                    color = Color(0xFFDC2626),
                    onClick = onOpenContacts,
                    modifier = Modifier.weight(1f)
                )
                ActionButton(
                    text = "Safety\nTips",
                    icon = Icons.Default.DirectionsCar,
                    color = Color(0xFF059669),
                    onClick = onOpenTips,
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        item {
            // Recent Alerts
            Text(
                text = "Recent Alerts",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        item {
            OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    AlertItem(
                        title = "Speed Alert",
                        description = "Exceeded speed limit by 15 km/h",
                        time = "5 minutes ago",
                        severity = "MEDIUM"
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    AlertItem(
                        title = "Location Update",
                        description = "Vehicle location updated successfully",
                        time = "12 minutes ago",
                        severity = "LOW"
                    )
                }
            }
        }
    }
}

@Composable
private fun ModernMetricCard(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier,
        colors = CardDefaults.elevatedCardColors(
            containerColor = color.copy(alpha = 0.1f)
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 100.dp)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = color
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = color,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = color,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun ActionButton(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier,
        colors = CardDefaults.elevatedCardColors(
            containerColor = color.copy(alpha = 0.1f)
        ),
        onClick = onClick
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 100.dp)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    tint = color
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = color,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun AlertItem(
    title: String,
    description: String,
    time: String,
    severity: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = when (severity) {
                "HIGH" -> Icons.Default.Warning
                "MEDIUM" -> Icons.Default.Warning
                else -> Icons.Default.CheckCircle
            },
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = when (severity) {
                "HIGH" -> Color(0xFFD32F2F)
                "MEDIUM" -> Color(0xFFFF9800)
                else -> Color(0xFF4CAF50)
            }
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(
            text = time,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun SpeedScreen() {
    var currentSpeed by remember { mutableStateOf(0) }
    var maxSpeed by remember { mutableStateOf(0) }
    var avgSpeed by remember { mutableStateOf(0) }
    var speedLimit by remember { mutableStateOf(60) }
    var isSpeeding by remember { mutableStateOf(false) }
    
    // Simulate real-time speed updates
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            val newSpeed = Random.nextInt(0, 120)
            currentSpeed = newSpeed
            if (newSpeed > maxSpeed) maxSpeed = newSpeed
            avgSpeed = (avgSpeed + newSpeed) / 2
            isSpeeding = newSpeed > speedLimit
        }
    }
    
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Speed Monitor",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Real-time speed tracking and alerts",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        
        item {
            // Speed Gauge Card
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = if (isSpeeding) Color(0xFFFFEBEE) else Color(0xFFE8F5E8)
                )
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Current Speed",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(16.dp))
                    
                    // Speed Display
                    Box(
                        modifier = Modifier
                            .size(200.dp)
                            .background(
                                color = if (isSpeeding) Color(0xFFD32F2F).copy(alpha = 0.1f) else Color(0xFF4CAF50).copy(alpha = 0.1f),
                                shape = RoundedCornerShape(100.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "$currentSpeed",
                                style = MaterialTheme.typography.displayLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (isSpeeding) Color(0xFFD32F2F) else Color(0xFF4CAF50)
                            )
                            Text(
                                text = "km/h",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    
                    Spacer(Modifier.height(16.dp))
                    
                    if (isSpeeding) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = null,
                                tint = Color(0xFFD32F2F),
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "Speed Limit Exceeded!",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFD32F2F)
                            )
                        }
                    } else {
                        Text(
                            text = "Within Speed Limit",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color(0xFF4CAF50)
                        )
                    }
                }
            }
        }
        
        item {
            // Speed Statistics
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SpeedStatCard(
                    title = "Max Speed",
                    value = "$maxSpeed km/h",
                    color = Color(0xFFDC2626),
                    modifier = Modifier.weight(1f)
                )
                SpeedStatCard(
                    title = "Avg Speed",
                    value = "$avgSpeed km/h",
                    color = Color(0xFF1E3A8A),
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SpeedStatCard(
                    title = "Speed Limit",
                    value = "$speedLimit km/h",
                    color = Color(0xFF059669),
                    modifier = Modifier.weight(1f)
                )
                SpeedStatCard(
                    title = "Over Limit",
                    value = if (isSpeeding) "${currentSpeed - speedLimit} km/h" else "0 km/h",
                    color = if (isSpeeding) Color(0xFFD32F2F) else Color(0xFF4CAF50),
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        item {
            // Speed History
            Text(
                text = "Speed History",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        item {
            OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SpeedHistoryItem(
                        time = "2:30 PM",
                        speed = "85 km/h",
                        location = "Highway 101",
                        isOverLimit = true
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    SpeedHistoryItem(
                        time = "2:25 PM",
                        speed = "45 km/h",
                        location = "Main Street",
                        isOverLimit = false
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    SpeedHistoryItem(
                        time = "2:20 PM",
                        speed = "95 km/h",
                        location = "Highway 101",
                        isOverLimit = true
                    )
                }
            }
        }
    }
}

@Composable
private fun SpeedStatCard(
    title: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier,
        colors = CardDefaults.elevatedCardColors(
            containerColor = color.copy(alpha = 0.1f)
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 100.dp)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = color,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = color,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun SpeedHistoryItem(
    time: String,
    speed: String,
    location: String,
    isOverLimit: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = if (isOverLimit) Icons.Default.Warning else Icons.Default.CheckCircle,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = if (isOverLimit) Color(0xFFD32F2F) else Color(0xFF4CAF50)
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "$speed at $location",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = time,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (isOverLimit) {
            Text(
                text = "OVER LIMIT",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFD32F2F)
            )
        }
        }
    }


@Composable
fun TheftScreen() {
    var isArmed by remember { mutableStateOf(true) }
    var lastArmedTime by remember { mutableStateOf("2 hours ago") }
    var batteryLevel by remember { mutableStateOf(85) }
    var signalStrength by remember { mutableStateOf("Strong") }
    var alertsCount by remember { mutableStateOf(2) }
    
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Theft Protection",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Advanced vehicle security monitoring",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        
        item {
            // Security Status Card
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = if (isArmed) Color(0xFFE8F5E8) else Color(0xFFFFEBEE)
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = if (isArmed) Icons.Default.Security else Icons.Default.Warning,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp),
                        tint = if (isArmed) Color(0xFF4CAF50) else Color(0xFFD32F2F)
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = if (isArmed) "Security System ARMED" else "Security System DISARMED",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = if (isArmed) Color(0xFF4CAF50) else Color(0xFFD32F2F)
                    )
                    Text(
                        text = "Last armed: $lastArmedTime",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        
        item {
            // Security Metrics
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SecurityMetricCard(
                    title = "Battery",
                    value = "$batteryLevel%",
                    icon = Icons.Default.Settings,
                    color = if (batteryLevel > 20) Color(0xFF4CAF50) else Color(0xFFD32F2F),
                    modifier = Modifier.weight(1f)
                )
                SecurityMetricCard(
                    title = "Signal",
                    value = signalStrength,
                    icon = Icons.Default.LocationOn,
                    color = Color(0xFF1976D2),
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SecurityMetricCard(
                    title = "Alerts",
                    value = "$alertsCount",
                    icon = Icons.Default.Notifications,
                    color = if (alertsCount > 0) Color(0xFFD32F2F) else Color(0xFF4CAF50),
                    modifier = Modifier.weight(1f)
                )
                SecurityMetricCard(
                    title = "Status",
                    value = if (isArmed) "ACTIVE" else "INACTIVE",
                    icon = Icons.Default.Security,
                    color = if (isArmed) Color(0xFF4CAF50) else Color(0xFFD32F2F),
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        item {
            // Security Controls
            Text(
                text = "Security Controls",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        item {
            OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Arm/Disarm System",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = if (isArmed) "System is currently armed" else "System is currently disarmed",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = isArmed,
                            onCheckedChange = { isArmed = it }
                        )
                    }
                }
            }
        }
        
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = { },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Panic Button")
                }
                Button(
                    onClick = { },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Silent Alert")
                }
            }
        }
        
        item {
            // Recent Alerts
            Text(
                text = "Recent Security Alerts",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        item {
            OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SecurityAlertItem(
                        title = "Motion Detected",
                        description = "Vehicle movement detected in parking lot",
                        time = "2 hours ago",
                        severity = "HIGH"
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    SecurityAlertItem(
                        title = "System Armed",
                        description = "Security system activated successfully",
                        time = "3 hours ago",
                        severity = "LOW"
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    SecurityAlertItem(
                        title = "Battery Low",
                        description = "Device battery level below 20%",
                        time = "1 day ago",
                        severity = "MEDIUM"
                    )
                }
            }
        }
        
        item {
            // Security Features
            Text(
                text = "Security Features",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        item {
            OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SecurityFeatureItem(
                        title = "Motion Detection",
                        description = "Detects unauthorized vehicle movement",
                        isEnabled = true
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    SecurityFeatureItem(
                        title = "GPS Tracking",
                        description = "Real-time location monitoring",
                        isEnabled = true
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    SecurityFeatureItem(
                        title = "Remote Lock",
                        description = "Remotely lock/unlock vehicle",
                        isEnabled = false
                    )
                }
            }
        }
    }
}

@Composable
private fun SecurityMetricCard(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier,
        colors = CardDefaults.elevatedCardColors(
            containerColor = color.copy(alpha = 0.1f)
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 100.dp)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = color
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = color,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = color,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun SecurityAlertItem(
    title: String,
    description: String,
    time: String,
    severity: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = when (severity) {
                "HIGH" -> Icons.Default.Warning
                "MEDIUM" -> Icons.Default.Warning
                else -> Icons.Default.CheckCircle
            },
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = when (severity) {
                "HIGH" -> Color(0xFFD32F2F)
                "MEDIUM" -> Color(0xFFFF9800)
                else -> Color(0xFF4CAF50)
            }
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = time,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = severity,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                color = when (severity) {
                    "HIGH" -> Color(0xFFD32F2F)
                    "MEDIUM" -> Color(0xFFFF9800)
                    else -> Color(0xFF4CAF50)
                }
            )
        }
    }
}

@Composable
private fun SecurityFeatureItem(
    title: String,
    description: String,
    isEnabled: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Security,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = if (isEnabled) Color(0xFF4CAF50) else Color(0xFF9E9E9E)
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(
            text = if (isEnabled) "ON" else "OFF",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            color = if (isEnabled) Color(0xFF4CAF50) else Color(0xFF9E9E9E)
        )
    }
}

@Composable
fun LocationScreen() {
    var currentLocation by remember { mutableStateOf("123 Main St, City") }
    var isTracking by remember { mutableStateOf(true) }
    var lastUpdate by remember { mutableStateOf("2 minutes ago") }
    var batteryLevel by remember { mutableStateOf(85) }
    
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Live Location Tracking",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Real-time vehicle location monitoring",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        
        item {
            // Location Status Card
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = if (isTracking) Color(0xFFE8F5E8) else Color(0xFFFFEBEE)
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = if (isTracking) Icons.Default.LocationOn else Icons.Default.Warning,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp),
                        tint = if (isTracking) Color(0xFF4CAF50) else Color(0xFFD32F2F)
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = if (isTracking) "Location Tracking Active" else "Tracking Disabled",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = if (isTracking) Color(0xFF4CAF50) else Color(0xFFD32F2F)
                    )
                    Text(
                        text = "Last update: $lastUpdate",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        
        item {
            // Map Placeholder
            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            color = Color(0xFFE3F2FD),
                            shape = RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            modifier = Modifier.size(48.dp),
                            tint = Color(0xFF1976D2)
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Interactive Map",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "Tap to view full map",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
        
        item {
            // Location Details
            Text(
                text = "Location Details",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        item {
            OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    LocationDetailItem(
                        label = "Current Address",
                        value = currentLocation,
                        icon = Icons.Default.LocationOn
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    LocationDetailItem(
                        label = "Coordinates",
                        value = "40.7128° N, 74.0060° W",
                        icon = Icons.Default.Settings
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    LocationDetailItem(
                        label = "Accuracy",
                        value = "±3 meters",
                        icon = Icons.Default.CheckCircle
                    )
                }
            }
        }
        
        item {
            // Tracking Controls
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = { isTracking = !isTracking },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (isTracking) "Stop Tracking" else "Start Tracking")
                }
                Button(
                    onClick = { },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Share Location")
                }
            }
        }
        
        item {
            // Route History
            Text(
                text = "Recent Routes",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        item {
            OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    RouteHistoryItem(
                        route = "Home → Office",
                        distance = "12.5 km",
                        duration = "25 min",
                        time = "Today, 8:30 AM"
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    RouteHistoryItem(
                        route = "Office → Mall",
                        distance = "8.2 km",
                        duration = "18 min",
                        time = "Yesterday, 6:15 PM"
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    RouteHistoryItem(
                        route = "Mall → Home",
                        distance = "15.8 km",
                        duration = "32 min",
                        time = "Yesterday, 8:45 PM"
                    )
                }
            }
        }
    }
}

@Composable
private fun LocationDetailItem(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = Color(0xFF1976D2)
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun RouteHistoryItem(
    route: String,
    distance: String,
    duration: String,
    time: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.DirectionsCar,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = Color(0xFF1976D2)
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = route,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "$distance • $duration",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(
            text = time,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun ProfileScreen() {
    var userName by remember { mutableStateOf("Sudhanshu Dwivedi") }
    var userEmail by remember { mutableStateOf("dwivedi.sudhanshu123@gmail.com") }
    var userPhone by remember { mutableStateOf("+91 8303224528") }
    var vehicleInfo by remember { mutableStateOf("BMW M5 Competition - UK10 4506") }
    var memberSince by remember { mutableStateOf("January 2024") }
    var totalTrips by remember { mutableStateOf(127) }
    var safetyScore by remember { mutableStateOf(95) }
    
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Profile",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Manage your account and preferences",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        
        item {
            // User Profile Card
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = Color(0xFFE3F2FD)
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Profile Avatar
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(
                                color = Color(0xFF1976D2),
                                shape = RoundedCornerShape(40.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = userName.take(2).uppercase(),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = userName,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = userEmail,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Member since $memberSince",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
        
        item {
            // User Stats
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ProfileStatCard(
                    title = "Total Trips",
                    value = "$totalTrips",
                    icon = Icons.Default.DirectionsCar,
                    color = Color(0xFF1976D2),
                    modifier = Modifier.weight(1f)
                )
                ProfileStatCard(
                    title = "Safety Score",
                    value = "$safetyScore%",
                    icon = Icons.Default.CheckCircle,
                    color = Color(0xFF4CAF50),
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        item {
            // Personal Information
            Text(
                text = "Personal Information",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        item {
            OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    ProfileInfoItem(
                        label = "Full Name",
                        value = userName,
                        icon = Icons.Default.Person
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    ProfileInfoItem(
                        label = "Email Address",
                        value = userEmail,
                        icon = Icons.Default.Settings
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    ProfileInfoItem(
                        label = "Phone Number",
                        value = userPhone,
                        icon = Icons.Default.Phone
                    )
                }
            }
        }
        
        item {
            // Vehicle Information
            Text(
                text = "Vehicle Information",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        item {
            OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    ProfileInfoItem(
                        label = "Vehicle Details",
                        value = vehicleInfo,
                        icon = Icons.Default.DirectionsCar
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    ProfileInfoItem(
                        label = "Registration Status",
                        value = "Active",
                        icon = Icons.Default.CheckCircle
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    ProfileInfoItem(
                        label = "Insurance Status",
                        value = "Valid until Dec 2024",
                        icon = Icons.Default.Security
                    )
                }
            }
        }
        
        item {
            // App Settings
            Text(
                text = "App Settings",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        item {
            OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SettingItem(
                        title = "Push Notifications",
                        description = "Receive alerts and updates",
                        isEnabled = true
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    SettingItem(
                        title = "Location Services",
                        description = "Allow location tracking",
                        isEnabled = true
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    SettingItem(
                        title = "Auto Speed Alerts",
                        description = "Get notified when speeding",
                        isEnabled = false
                    )
                }
            }
        }
        
        item {
            // Action Buttons
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = { },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Edit Profile")
                }
                Button(
                    onClick = { },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Settings")
                }
            }
        }
        
        item {
            // Additional Options
            OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    ProfileOptionItem(
                        title = "Help & Support",
                        icon = Icons.Default.Phone,
                        onClick = { }
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    ProfileOptionItem(
                        title = "Privacy Policy",
                        icon = Icons.Default.Security,
                        onClick = { }
                    )
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    ProfileOptionItem(
                        title = "Terms of Service",
                        icon = Icons.Default.Settings,
                        onClick = { }
                    )
                }
            }
        }
    }
}

@Composable
private fun ProfileStatCard(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier,
        colors = CardDefaults.elevatedCardColors(
            containerColor = color.copy(alpha = 0.1f)
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 100.dp)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = color
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = color,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = color,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun ProfileInfoItem(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = Color(0xFF1976D2)
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun SettingItem(
    title: String,
    description: String,
    isEnabled: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = isEnabled,
            onCheckedChange = { }
        )
    }
}

@Composable
private fun ProfileOptionItem(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = Color(0xFF1976D2)
        )
        Spacer(Modifier.width(12.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmergencyContactsScreen(onBack: () -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Emergency Contacts") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null) } }) }) { inner ->
        Column(modifier = Modifier.padding(inner).padding(16.dp)) {
            Text("Contacts list (placeholder)")
            Spacer(Modifier.height(12.dp))
            Button(onClick = { }) { Text("Add Contact") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SafetyTipsScreen(onBack: () -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Safety Tips") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null) } }) }) { inner ->
        Column(modifier = Modifier.padding(inner).padding(16.dp)) {
            Text("Search and tips list (placeholder)")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Hello121Theme {
        LoginScreen(onLoginSuccess = {}, onRegister = {}, onForgot = {})
    }
}
package com.example.virasat

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.virasat.ui.AuthViewModel
import com.example.virasat.ui.HeritageViewModel
import com.example.virasat.ui.screens.LoginScreen
import com.example.virasat.ui.screens.RegisterScreen
import com.example.virasat.ui.screens.SiteDiscoveryScreen
import com.example.virasat.ui.screens.InformationHubScreen
import com.example.virasat.ui.screens.QRScannerScreen
import com.example.virasat.ui.theme.VIRASATTheme

class MainActivity : ComponentActivity() {
    private val heritageViewModel: HeritageViewModel by viewModels()
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VIRASATTheme {
                MainScreen(heritageViewModel, authViewModel)
            }
        }
    }
}

@Composable
fun MainScreen(heritageViewModel: HeritageViewModel, authViewModel: AuthViewModel) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val currentUser by authViewModel.currentUser.collectAsState()

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            navController.navigate("scanner")
        } else {
            Toast.makeText(context, "Camera permission is required to scan QR codes", Toast.LENGTH_SHORT).show()
        }
    }

    Scaffold(
        bottomBar = {
            // Show bottom navigation only when logged in and on specific routes
            if (currentUser != null && (currentRoute == "discovery" || currentRoute == "scanner")) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    NavigationBarItem(
                        icon = { 
                            Icon(
                                if (currentRoute == "discovery") Icons.Filled.Home else Icons.Outlined.Home, 
                                contentDescription = "Discovery"
                            ) 
                        },
                        label = { Text("Discovery") },
                        selected = currentRoute == "discovery",
                        onClick = { 
                            if (currentRoute != "discovery") {
                                navController.navigate("discovery") {
                                    popUpTo("discovery") { inclusive = true }
                                }
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { 
                            Icon(
                                if (currentRoute == "scanner") Icons.Filled.PhotoCamera else Icons.Outlined.PhotoCamera, 
                                contentDescription = "Scan QR"
                            ) 
                        },
                        label = { Text("Scan QR") },
                        selected = currentRoute == "scanner",
                        onClick = {
                            if (currentRoute != "scanner") {
                                if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                                    navController.navigate("scanner")
                                } else {
                                    permissionLauncher.launch(Manifest.permission.CAMERA)
                                }
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = if (currentUser == null) "login" else "discovery",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("login") {
                LoginScreen(
                    viewModel = authViewModel,
                    onNavigateToRegister = { navController.navigate("register") },
                    onLoginSuccess = { 
                        navController.navigate("discovery") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                )
            }
            composable("register") {
                RegisterScreen(
                    viewModel = authViewModel,
                    onNavigateToLogin = { navController.popBackStack() },
                    onRegisterSuccess = { 
                        navController.navigate("discovery") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                )
            }
            composable("discovery") {
                SiteDiscoveryScreen(
                    viewModel = heritageViewModel,
                    authViewModel = authViewModel,
                    onLogout = {
                        authViewModel.logout()
                        navController.navigate("login") {
                            popUpTo(0)
                        }
                    },
                    onSiteClick = { siteId ->
                        navController.navigate("info/$siteId")
                    }
                )
            }
            composable(
                route = "info/{siteId}",
                arguments = listOf(navArgument("siteId") { type = NavType.StringType })
            ) { backStackEntry ->
                val siteId = backStackEntry.arguments?.getString("siteId") ?: ""
                InformationHubScreen(
                    siteId = siteId,
                    viewModel = heritageViewModel,
                    authViewModel = authViewModel,
                    onBack = { navController.popBackStack() },
                    onCheckIn = {
                        heritageViewModel.markAsVisited(siteId)
                        Toast.makeText(context, "Checked into Travel Passport!", Toast.LENGTH_SHORT).show()
                    }
                )
            }
            composable("scanner") {
                QRScannerScreen(
                    viewModel = heritageViewModel,
                    onBack = { navController.popBackStack() },
                    onSiteFound = { siteId ->
                        navController.navigate("info/$siteId") {
                            popUpTo("scanner") { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}

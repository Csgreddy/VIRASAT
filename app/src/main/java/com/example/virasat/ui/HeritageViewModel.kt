package com.example.virasat.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.virasat.data.HeritageDatabase
import com.example.virasat.data.HeritageSite
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HeritageViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = HeritageDatabase.getDatabase(application).heritageDao()

    val allSites: StateFlow<List<HeritageSite>> = dao.getAllSites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _userStartLocation = MutableStateFlow("")
    val userStartLocation: StateFlow<String> = _userStartLocation

    fun setStartLocation(location: String) {
        _userStartLocation.value = location
    }

    fun getAiRoadmap(site: HeritageSite, start: String): String {
        if (start.isBlank()) return "Please enter your starting location to generate a roadmap."
        
        // Simulated AI response based on common Karnataka routes
        val destination = site.nameEn
        val category = site.category
        
        return """
            🚀 AI-PLANNED ROADMAP FROM $start TO $destination
            
            1. Departure: Start from $start early morning to avoid traffic.
            2. Primary Route: Head towards ${getDistrict(site)} via the nearest National Highway.
            3. Pit-Stop: AI recommends a break after 2 hours for local refreshments.
            4. Landmark Approach: As you enter the $category zone, follow signs for $destination.
            5. Final Stretch: Use local roads to reach the heritage site parking.
            
            💡 Travel Tip: This $category is best viewed between 9 AM and 4 PM. Don't forget your camera!
        """.trimIndent()
    }

    private fun getDistrict(site: HeritageSite): String {
        return when(site.id) {
            "1", "2" -> "Hassan District"
            "6" -> "Vijayanagara (Hampi)"
            "3" -> "Chitradurga"
            "4" -> "Sagara, Shimoga"
            "10", "13", "18", "19" -> "Mysuru"
            "7", "11" -> "North Karnataka"
            "8", "12", "16" -> "Kodagu (Coorg)"
            "5", "9", "14" -> "Bengaluru"
            else -> "Karnataka"
        }
    }

    init {
        // Pre-populate with simulated data if empty
        viewModelScope.launch {
            val sites = listOf(
                HeritageSite(
                    id = "1",
                    nameEn = "Chennakeshava Temple",
                    nameKn = "ಚನ್ನಕೇಶವ ದೇವಸ್ಥಾನ",
                    descriptionEn = "A 12th-century Hindu temple in Belur, Karnataka. It was commissioned by King Vishnuvardhana.",
                    descriptionKn = "ಬೇಲೂರಿನಲ್ಲಿರುವ ೧೨ನೇ ಶತಮಾನದ ಹಿಂದೂ ದೇವಸ್ಥಾನ. ಇದನ್ನು ರಾಜ ವಿಷ್ಣುವರ್ಧನ ನಿರ್ಮಿಸಿದನು.",
                    latitude = 13.1623,
                    longitude = 75.8596,
                    audioFileName = "belur_guide",
                    hiddenFactEn = "The temple features 48 unique pillars, each with intricate carvings.",
                    hiddenFactKn = "ದೇವಸ್ಥಾನದಲ್ಲಿ ೪೮ ಅನನ್ಯ ಸ್ತಂಭಗಳಿವೆ, ಪ್ರತಿಯೊಂದೂ ಸಂಕೀರ್ಣವಾದ ಕೆತ್ತನೆಗಳನ್ನು ಹೊಂದಿವೆ.",
                    qrCodeId = "SITE_001",
                    category = "Temple",
                    imageUrl = "https://encrypted-tbn1.gstatic.com/images?q=tbn:ANd9GcRXR8CUSFT2vJVlAK4odfA7aHIj6eVQEgjhlCNm7UbPkXCby5RoCY-04V32DO4c",
                    famousFoodEn = "Jolada Rotti and Akki Rotti",
                    famousFoodKn = "ಜೋಳದ ರೊಟ್ಟಿ ಮತ್ತು ಅಕ್ಕಿ ರೊಟ್ಟಿ"
                ),
                HeritageSite(
                    id = "2",
                    nameEn = "Hoysaleswara Temple",
                    nameKn = "ಹೊಯ್ಸಳೇಶ್ವರ ದೇವಸ್ಥಾನ",
                    descriptionEn = "A 12th-century Hindu temple dedicated to Shiva in Halebidu.",
                    descriptionKn = "ಹಳೇಬೀಡಿನಲ್ಲಿರುವ ಶಿವನಿಗೆ ಅರ್ಪಿತವಾದ ೧೨ನೇ ಶತಮಾನದ ಹಿಂದೂ ದೇವಸ್ಥಾನ.",
                    latitude = 13.2124,
                    longitude = 75.9942,
                    audioFileName = "halebidu_guide",
                    hiddenFactEn = "It is the largest monument in Halebidu and is known for its soapstone carvings.",
                    hiddenFactKn = "ಇದು ಹಳೇಬೀಡಿನ ಅತಿ ದೊಡ್ಡ ಸ್ಮಾರಕವಾಗಿದೆ ಮತ್ತು ಬಳಪದ ಕಲ್ಲಿನ ಕೆತ್ತನೆಗಳಿಗೆ ಹೆಸರುವಾಸಿಯಾಗಿದೆ.",
                    qrCodeId = "SITE_002",
                    category = "Temple",
                    imageUrl = "https://encrypted-tbn2.gstatic.com/images?q=tbn:ANd9GcRYnx0jZXBPaNQ_hlBVO2t4Omss8pCRJEf0pEGzDZSWuXUD9noAfedIPL7aXo1O",
                    famousFoodEn = "Thatte Idli and Filter Coffee",
                    famousFoodKn = "ತಟ್ಟೆ ಇಡ್ಲಿ ಮತ್ತು ಫಿಲ್ಟರ್ ಕಾಫಿ"
                ),
                HeritageSite(
                    id = "3",
                    nameEn = "Chitradurga Fort",
                    nameKn = "ಚಿತ್ರದುರ್ಗದ ಕೋಟೆ",
                    descriptionEn = "A massive fortification that straddles several hills and a peak overlooking a flat valley.",
                    descriptionKn = "ಚಿತ್ರದುರ್ಗದ ಹಲವಾರು ಬೆಟ್ಟಗಳ ಮೇಲೆ ಹರಡಿರುವ ಬೃಹತ್ ಕೋಟೆ.",
                    latitude = 14.2251,
                    longitude = 76.3995,
                    audioFileName = "chitradurga_guide",
                    hiddenFactEn = "Known as 'Yelu Suthina Kote' (the seven-circled fort).",
                    hiddenFactKn = "ಇದು 'ಏಳು ಸುತ್ತಿನ ಕೋಟೆ' ಎಂದು ಪ್ರಸಿದ್ಧವಾಗಿದೆ.",
                    qrCodeId = "SITE_003",
                    category = "Fort",
                    imageUrl = "https://encrypted-tbn2.gstatic.com/images?q=tbn:ANd9GcQutn-GhQDu9vDdzDVjOeXVpa7TiNhxPjdPeMGCfC3CzZLLlIxXVf7-LEnaSbLC",
                    famousFoodEn = "Chitradurga Benne Dosa",
                    famousFoodKn = "ಚಿತ್ರದುರ್ಗದ ಬೆಣ್ಣೆ ದೋಸೆ"
                ),
                HeritageSite(
                    id = "4",
                    nameEn = "Jog Falls",
                    nameKn = "ಜೋಗ ಜಲಪಾತ",
                    descriptionEn = "The second highest plunge waterfall in India located in Sagara, Karnataka.",
                    descriptionKn = "ಭಾರತದ ಎರಡನೇ ಅತಿ ಎತ್ತರದ ಜಲಪಾತ, ಕರ್ನಾಟಕದ ಸಾಗರದಲ್ಲಿದೆ.",
                    latitude = 14.2290,
                    longitude = 74.8115,
                    audioFileName = "jog_guide",
                    hiddenFactEn = "It is created by the Sharavathi River falling from a height of 253 m.",
                    hiddenFactKn = "ಇದು ಶರಾವತಿ ನದಿಯಿಂದ ನಿರ್ಮಾಣವಾಗಿದೆ ಮತ್ತು ೨೫೩ ಮೀಟರ್ ಎತ್ತರದಿಂದ ಬೀಳುತ್ತದೆ.",
                    qrCodeId = "SITE_004",
                    category = "Waterfall",
                    imageUrl = "https://encrypted-tbn3.gstatic.com/images?q=tbn:ANd9GcRn3kDlJT6wvMeuxV-7mF3cGkVh7PMTIsgOPm33JjSQcumg4kIfXk_0UgiMLD_t",
                    famousFoodEn = "Malnad Akki Rotti and Pathrode",
                    famousFoodKn = "ಮಲೆನಾಡು ಅಕ್ಕಿ ರೊಟ್ಟಿ ಮತ್ತು ಪಾತ್ರೋಡೆ"
                ),
                HeritageSite(
                    id = "5",
                    nameEn = "Government Museum Bangalore",
                    nameKn = "ಸರ್ಕಾರಿ ವಸ್ತುಸಂಗ್ರಹಾಲಯ ಬೆಂಗಳೂರು",
                    descriptionEn = "One of the oldest museums in India and the second oldest museum in South India.",
                    descriptionKn = "ಭಾರತದ ಹಳೆಯ ವಸ್ತುಸಂಗ್ರಹಾಲಯಗಳಲ್ಲಿ ಒಂದು.",
                    latitude = 12.9753,
                    longitude = 77.5925,
                    audioFileName = "museum_guide",
                    hiddenFactEn = "It contains rare collection of archaeological and geological artifacts.",
                    hiddenFactKn = "ಇಲ್ಲಿ ಪುರಾತತ್ವ ಮತ್ತು ಭೌಗೋಳಿಕ ಕಲಾಕೃತಿಗಳ ಅಪರೂಪದ ಸಂಗ್ರಹವಿದೆ.",
                    qrCodeId = "SITE_005",
                    category = "Museum",
                    imageUrl = "https://encrypted-tbn3.gstatic.com/images?q=tbn:ANd9GcTJ8xPADltj7woAiFR7upDcwLT17txc8lAdE1khghcVHej-dplQ73kVZNqrwtFJ",
                    famousFoodEn = "Bangalore Masala Dosa and Filter Coffee",
                    famousFoodKn = "ಬೆಂಗಳೂರು ಮಸಾಲ ದೋಸೆ ಮತ್ತು ಫಿಲ್ಟರ್ ಕಾಫಿ"
                ),
                HeritageSite(
                    id = "6",
                    nameEn = "Virupaksha Temple",
                    nameKn = "ವಿರೂಪಾಕ್ಷ ದೇವಸ್ಥಾನ",
                    descriptionEn = "Located in Hampi, it is part of the Group of Monuments at Hampi, a UNESCO World Heritage Site.",
                    descriptionKn = "ಹಂಪಿಯಲ್ಲಿರುವ ಈ ದೇವಸ್ಥಾನವು ಯುನೆಸ್ಕೋ ವಿಶ್ವ ಪರಂಪರೆಯ ತಾಣವಾದ ಹಂಪಿ ಸ್ಮಾರಕಗಳ ಸಮೂಹದ ಭಾಗವಾಗಿದೆ.",
                    latitude = 15.3350,
                    longitude = 76.4596,
                    audioFileName = "hampi_guide",
                    hiddenFactEn = "The temple has an inverted shadow of its main tower (Gopuram) falling on a wall inside.",
                    hiddenFactKn = "ದೇವಸ್ಥಾನದ ಮುಖ್ಯ ಗೋಪುರದ ತಲೆಕೆಳಗಾದ ನೆರಳು ಒಳಗಿನ ಗೋಡೆಯ ಮೇಲೆ ಬೀಳುತ್ತದೆ.",
                    qrCodeId = "SITE_006",
                    category = "Temple",
                    imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRbRb-96ltkbPuu4YgCgpKWANmNJ4ufgHbkea3Jj8adZ8qj7GY_RqsiMZN0x3De",
                    famousFoodEn = "Hampi Badane Kaayi and Jolada Rotti",
                    famousFoodKn = "ಹಂಪಿ ಬದನೆ ಕಾಯಿ ಮತ್ತು ಜೋಳದ ರೊಟ್ಟಿ"
                ),
                HeritageSite(
                    id = "7",
                    nameEn = "Bidar Fort",
                    nameKn = "ಬೀದರ್ ಕೋಟೆ",
                    descriptionEn = "A Bahmani-era fort in Bidar, Karnataka, featuring over 30 monuments inside its walls.",
                    descriptionKn = "ಕರ್ನಾಟಕದ ಬೀದರ್‌ನಲ್ಲಿರುವ ಬಹಮನಿ ಕಾಲದ ಕೋಟೆ, ಇದರ ಗೋಡೆಗಳ ಒಳಗೆ ೩೦ ಕ್ಕೂ ಹೆಚ್ಚು ಸ್ಮಾರಕಗಳಿವೆ.",
                    latitude = 17.9272,
                    longitude = 77.5256,
                    audioFileName = "bidar_guide",
                    hiddenFactEn = "The fort has a unique water supply system called Karez, which is a Persian technology.",
                    hiddenFactKn = "ಕೋಟೆಯು ಪರ್ಷಿಯನ್ ತಂತ್ರಜ್ಞಾನವಾದ 'ಕರೆಜ್' ಎಂಬ ವಿಶಿಷ್ಟ ನೀರು ಸರಬರಾಜು ವ್ಯವಸ್ಥೆಯನ್ನು ಹೊಂದಿದೆ.",
                    qrCodeId = "SITE_007",
                    category = "Fort",
                    imageUrl = "https://encrypted-tbn3.gstatic.com/images?q=tbn:ANd9GcR6w3ZWwa-fOLyoGl5IZM3EtGtblZX6y15JtHwzWcl9VTUbAoYazwauUd57Q5v4",
                    famousFoodEn = "Bidar Biryani and Jowar Rotti",
                    famousFoodKn = "ಬೀದರ್ ಬಿರಿಯಾನಿ ಮತ್ತು ಜೋಳದ ರೊಟ್ಟಿ"
                ),
                HeritageSite(
                    id = "8",
                    nameEn = "Abbey Falls",
                    nameKn = "ಅಬ್ಬೆ ಜಲಪಾತ",
                    descriptionEn = "A popular waterfall in Kodagu, where the Kaveri River cascades down from a height of 70 feet.",
                    descriptionKn = "ಕೊಡಗಿನ ಒಂದು ಜನಪ್ರಿಯ ಜಲಪಾತ, ಇಲ್ಲಿ ಕಾವೇರಿ ನದಿಯು ೭೦ ಅಡಿ ಎತ್ತರದಿಂದ ಧುಮುಕುತ್ತದೆ.",
                    latitude = 12.4504,
                    longitude = 75.7208,
                    audioFileName = "abbey_guide",
                    hiddenFactEn = "The waterfall is located amidst spice and coffee plantations.",
                    hiddenFactKn = "ಜಲಪಾತವು ಮಸಾಲೆ ಮತ್ತು ಕಾಫಿ ತೋಟಗಳ ನಡುವೆ ಇದೆ.",
                    qrCodeId = "SITE_008",
                    category = "Waterfall",
                    imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQA6vrvKqRDvXugS2f2GVCcaJeiRL4YL3oYfxuDLtyqaK_S2vWWlN0rDXP38tnH",
                    famousFoodEn = "Coorg Pandi Curry and Kadumbuttu",
                    famousFoodKn = "ಕೊಡಗು ಪಾಂಡಿ ಕರಿ ಮತ್ತು ಕಡುಂಬುಟ್ಟು"
                ),
                HeritageSite(
                    id = "9",
                    nameEn = "Visvesvaraya Museum",
                    nameKn = "ವಿಶ್ವೇಶ್ವರಯ್ಯ ವಸ್ತುಸಂಗ್ರಹಾಲಯ",
                    descriptionEn = "A science museum in Bangalore named after Sir M. Visvesvaraya.",
                    descriptionKn = "ಸರ್ ಎಂ. ವಿಶ್ವೇಶ್ವರಯ್ಯ ಅವರ ಹೆಸರಿನ ಬೆಂಗಳೂರಿನ ವಿಜ್ಞಾನ ವಸ್ತುಸಂಗ್ರಹಾಲಯ.",
                    latitude = 12.9751,
                    longitude = 77.5908,
                    audioFileName = "vismuseum_guide",
                    hiddenFactEn = "It houses a full-scale replica of the Wright Brothers' aircraft.",
                    hiddenFactKn = "ಇದು ರೈಟ್ ಬ್ರದರ್ಸ್ ವಿಮಾನದ ಪೂರ್ಣ ಪ್ರಮಾಣದ ಪ್ರತಿಕೃತಿಯನ್ನು ಹೊಂದಿದೆ.",
                    qrCodeId = "SITE_009",
                    category = "Museum",
                    imageUrl = "https://encrypted-tbn1.gstatic.com/images?q=tbn:ANd9GcRCP-xn8C9kKeYzrpz-fl3ly_QqOd9kvUqBhyyB2C1yOo9a6QKte_A9ObqQlThU",
                    famousFoodEn = "MTR Rava Idli",
                    famousFoodKn = "ಎಂ ಟಿ ಆರ್ ರವಾ ಇಡ್ಲಿ"
                ),
                HeritageSite(
                    id = "10",
                    nameEn = "Mysore Palace",
                    nameKn = "ಮೈಸೂರು ಅರಮನೆ",
                    descriptionEn = "The official residence of the Wadiyar dynasty and the seat of the Kingdom of Mysore.",
                    descriptionKn = "ಒಡೆಯರ್ ರಾಜವಂಶದ ಅಧಿಕೃತ ನಿವಾಸ ಮತ್ತು ಮೈಸೂರು ಸಂಸ್ಥಾನದ ಕೇಂದ್ರ.",
                    latitude = 12.3051,
                    longitude = 76.6551,
                    audioFileName = "mysore_guide",
                    hiddenFactEn = "The palace is illuminated by nearly 100,000 light bulbs during festivals.",
                    hiddenFactKn = "ಹಬ್ಬಗಳ ಸಮಯದಲ್ಲಿ ಅರಮನೆಯು ಸುಮಾರು ೧ ಲಕ್ಷ ಬಲ್ಬ್‌ಗಳಿಂದ ಬೆಳಗುತ್ತದೆ.",
                    qrCodeId = "SITE_010",
                    category = "Other",
                    imageUrl = "https://images.unsplash.com/photo-1590766940554-634a7ed41450?q=80&w=1000&auto=format&fit=crop",
                    famousFoodEn = "Mysore Pak and Mysore Masala Dosa",
                    famousFoodKn = "ಮೈಸೂರು ಪಾಕ್ ಮತ್ತು ಮೈಸೂರು ಮಸಾಲ ದೋಸೆ"
                ),
                HeritageSite(
                    id = "11",
                    nameEn = "Gol Gumbaz",
                    nameKn = "ಗೋಲ್ ಗುಂಬಜ್",
                    descriptionEn = "The mausoleum of king Mohammed Adil Shah, Sultan of Bijapur.",
                    descriptionKn = "ಬಿಜಾಪುರದ ಸುಲ್ತಾನ ಮೊಹಮ್ಮದ್ ಆದಿಲ್ ಶಾ ಅವರ ಸಮಾಧಿ.",
                    latitude = 16.8302,
                    longitude = 75.7360,
                    audioFileName = "golgumbaz_guide",
                    hiddenFactEn = "It has a 'Whispering Gallery' where even the softest sound can be heard on the other side.",
                    hiddenFactKn = "ಇಲ್ಲಿ 'ವಿಸ್ಪರಿಂಗ್ ಗ್ಯಾಲರಿ' ಇದೆ, ಅಲ್ಲಿ ಸಣ್ಣ ಶಬ್ದವೂ ಸಹ ಇನ್ನೊಂದು ಬದಿಯಲ್ಲಿ ಕೇಳಿಸುತ್ತದೆ.",
                    qrCodeId = "SITE_011",
                    category = "Fort",
                    imageUrl = "https://encrypted-tbn1.gstatic.com/images?q=tbn:ANd9GcS3k8GkoAf6XBwqSDtHLpkaooUG35SoTY5y5aLwA_CWYp9tyJz2WUoRvNwxPEn0",
                    famousFoodEn = "Bijapur Jolada Rotti and Yennegai",
                    famousFoodKn = "ಬಿಜಾಪುರ ಜೋಳದ ರೊಟ್ಟಿ ಮತ್ತು ಎಣ್ಣೆಗಾಯಿ"
                ),
                HeritageSite(
                    id = "12",
                    nameEn = "Hebbe Falls",
                    nameKn = "ಹೆಬ್ಬೆ ಜಲಪಾತ",
                    descriptionEn = "Located inside a coffee estate in Kemmanagundi, it flows in two stages: Chikka Hebbe and Dodda Hebbe.",
                    descriptionKn = "ಕೆಮ್ಮಣ್ಣುಗುಂಡಿಯ ಕಾಫಿ ಎಸ್ಟೇಟ್ ಒಳಗೆ ಇರುವ ಈ ಜಲಪಾತವು ಚಿಕ್ಕ ಹೆಬ್ಬೆ ಮತ್ತು ದೊಡ್ಡ ಹೆಬ್ಬೆ ಎಂದು ಎರಡು ಹಂತಗಳಲ್ಲಿ ಹರಿಯುತ್ತದೆ.",
                    latitude = 13.5417,
                    longitude = 75.7275,
                    audioFileName = "hebbe_guide",
                    hiddenFactEn = "The water is believed to contain medicinal herbs and can cure skin diseases.",
                    hiddenFactKn = "ನೀರು ಔಷಧೀಯ ಗುಣಗಳನ್ನು ಹೊಂದಿದೆ ಮತ್ತು ಚರ್ಮರೋಗಗಳನ್ನು ಗುಣಪಡಿಸುತ್ತದೆ ಎಂದು ನಂಬಲಾಗಿದೆ.",
                    qrCodeId = "SITE_012",
                    category = "Waterfall",
                    imageUrl = "https://encrypted-tbn2.gstatic.com/images?q=tbn:ANd9GcTD_HneZnFdzG4aR2gEJRHUsIzbZIrh3x1p-6tmzcjqT2C2Fh6ncYAdINkDFBJa",
                    famousFoodEn = "Malnad Filter Coffee and Akki Rotti",
                    famousFoodKn = "ಮಲೆನಾಡು ಫಿಲ್ಟರ್ ಕಾಫಿ ಮತ್ತು ಅಕ್ಕಿ ರೊಟ್ಟಿ"
                ),
                HeritageSite(
                    id = "13",
                    nameEn = "Folklore Museum Mysore",
                    nameKn = "ಜಾನಪದ ವಸ್ತುಸಂಗ್ರಹಾಲಯ ಮೈಸೂರು",
                    descriptionEn = "A museum which exhibits folk art and crafts from all over the state of Karnataka.",
                    descriptionKn = "ಕರ್ನಾಟಕದಾದ್ಯಂತದ ಜಾನಪದ ಕಲೆ ಮತ್ತು ಕರಕುಶಲ ವಸ್ತುಗಳನ್ನು ಪ್ರದರ್ಶಿಸುವ ವಸ್ತುಸಂಗ್ರಹಾಲಯ.",
                    latitude = 12.3041,
                    longitude = 76.6385,
                    audioFileName = "folklore_guide",
                    hiddenFactEn = "It is one of the oldest folklore museums in Asia.",
                    hiddenFactKn = "ಇದು ಏಷ್ಯಾದ ಅತ್ಯಂತ ಹಳೆಯ ಜಾನಪದ ವಸ್ತುಸಂಗ್ರಹಾಲಯಗಳಲ್ಲಿ ಒಂದಾಗಿದೆ.",
                    qrCodeId = "SITE_013",
                    category = "Museum",
                    imageUrl = "https://images.unsplash.com/photo-1566127444979-b3d2b654e3d7?q=80&w=1000&auto=format&fit=crop",
                    famousFoodEn = "Mysore Churumuri",
                    famousFoodKn = "ಮೈಸೂರು ಚುರುಮುರಿ"
                ),
                HeritageSite(
                    id = "14",
                    nameEn = "Lalbagh Botanical Garden",
                    nameKn = "ಲಾಲ್‌ಬಾಗ್ ಸಸ್ಯೋದ್ಯಾನ",
                    descriptionEn = "An old botanical garden in Bengaluru, first planned and laid out during the dalwaiship of Hyder Ali.",
                    descriptionKn = "ಹೈದರ್ ಅಲಿಯ ಕಾಲದಲ್ಲಿ ಮೊದಲು ಯೋಜಿಸಲಾದ ಬೆಂಗಳೂರಿನ ಹಳೆಯ ಸಸ್ಯೋದ್ಯಾನ.",
                    latitude = 12.9507,
                    longitude = 77.5848,
                    audioFileName = "lalbagh_guide",
                    hiddenFactEn = "It contains a 3000 million-year-old rock, one of the oldest in the world.",
                    hiddenFactKn = "ಇಲ್ಲಿ ೩೦೦೦ ಮಿಲಿಯನ್ ವರ್ಷ ಹಳೆಯ ಬಂಡೆಯಿದೆ, ಇದು ವಿಶ್ವದ ಅತ್ಯಂತ ಹಳೆಯ ಬಂಡೆಗಳಲ್ಲಿ ಒಂದಾಗಿದೆ.",
                    qrCodeId = "SITE_014",
                    category = "Other",
                    imageUrl = "https://encrypted-tbn3.gstatic.com/images?q=tbn:ANd9GcRTuvWSmuzvPo3dRA2Y5DnKRoh-2Sb_m4sKxkcVjCry5noedpvqKIcPHi96ECt6",
                    famousFoodEn = "Bangalore Street Food - Nippat Masala",
                    famousFoodKn = "ಬೆಂಗಳೂರು ಬೀದಿ ಆಹಾರ - ನಿಪ್ಪಟ್ಟು ಮಸಾಲ"
                ),
                HeritageSite(
                    id = "15",
                    nameEn = "Gommateshwara Statue",
                    nameKn = "ಗೊಮ್ಮಟೇಶ್ವರ ಪ್ರತಿಮೆ",
                    descriptionEn = "A 57-foot high monolithic statue on Vindyagiri Hill in Shravanabelagola.",
                    descriptionKn = "ಶ್ರವಣಬೆಳಗೊಳದ ವಿಂಧ್ಯಗಿರಿ ಬೆಟ್ಟದ ಮೇಲಿರುವ ೫೭ ಅಡಿ ಎತ್ತರದ ಏಕಶಿಲಾ ಪ್ರತಿಮೆ.",
                    latitude = 12.8573,
                    longitude = 76.4868,
                    audioFileName = "gommateshwara_guide",
                    hiddenFactEn = "It is one of the largest free-standing monolithic statues in the world.",
                    hiddenFactKn = "ಇದು ವಿಶ್ವದ ಅತಿ ದೊಡ್ಡ ಸ್ವತಂತ್ರ ಏಕಶಿಲಾ ಪ್ರತಿಮೆಗಳಲ್ಲಿ ಒಂದಾಗಿದೆ.",
                    qrCodeId = "SITE_015",
                    category = "Temple",
                    imageUrl = "https://encrypted-tbn3.gstatic.com/images?q=tbn:ANd9GcR6vf_uY4DyIOQ-_LQn_JzsHP9PJM69MC2AqHXmmA8z6pXUpGbowCERcGe72kJK",
                    famousFoodEn = "Jain Shravanabelagola Thali",
                    famousFoodKn = "ಜೈನ್ ಶ್ರವಣಬೆಳಗೊಳದ ಥಾಲಿ"
                ),
                HeritageSite(
                    id = "16",
                    nameEn = "Madikeri Fort",
                    nameKn = "ಮಡಿಕೇರಿ ಕೋಟೆ",
                    descriptionEn = "A fort first built by Mudduraja in the late 17th century and later rebuilt by Tipu Sultan.",
                    descriptionKn = "೧೭ನೇ ಶತಮಾನದ ಕೊನೆಯಲ್ಲಿ ಮುದ್ದುರಾಜ ನಿರ್ಮಿಸಿದ ಮತ್ತು ನಂತರ ಟಿಪ್ಪು ಸುಲ್ತಾನ್ ಪುನರ್ನಿರ್ಮಿಸಿದ ಕೋಟೆ.",
                    latitude = 12.4214,
                    longitude = 75.7397,
                    audioFileName = "madikeri_fort_guide",
                    hiddenFactEn = "The fort houses a palace, a chapel, and a museum inside its premises.",
                    hiddenFactKn = "ಕೋಟೆಯ ಆವರಣದಲ್ಲಿ ಅರಮನೆ, ಪ್ರಾರ್ಥನಾ ಮಂದಿರ ಮತ್ತು ವಸ್ತುಸಂಗ್ರಹಾಲಯವಿದೆ.",
                    qrCodeId = "SITE_016",
                    category = "Fort",
                    imageUrl = "https://images.unsplash.com/photo-1625505826533-5c80aca7d157?q=80&w=1000&auto=format&fit=crop",
                    famousFoodEn = "Kodagu Bamboo Shoot Curry",
                    famousFoodKn = "ಕೊಡಗು ಕಳಲೆ ಪಲ್ಯ"
                ),
                HeritageSite(
                    id = "17",
                    nameEn = "Gokak Falls",
                    nameKn = "ಗೋಕಾಕ್ ಜಲಪಾತ",
                    descriptionEn = "Known as the Niagara of India, it is located on the Ghataprabha River in Belagavi district.",
                    descriptionKn = "ಭಾರತದ ನಯಾಗರ ಎಂದು ಕರೆಯಲ್ಪಡುವ ಈ ಜಲಪಾತವು ಬೆಳಗಾವಿ ಜಿಲ್ಲೆಯ ಘಟಪ್ರಭಾ ನದಿಯಲ್ಲಿದೆ.",
                    latitude = 16.1834,
                    longitude = 74.8197,
                    audioFileName = "gokak_guide",
                    hiddenFactEn = "There is a hanging bridge above the falls that dates back to 1887.",
                    hiddenFactKn = "ಜಲಪಾತದ ಮೇಲೆ ೧೮೮೭ರಲ್ಲಿ ನಿರ್ಮಿಸಲಾದ ತೂಗು ಸೇತುವೆ ಇದೆ.",
                    qrCodeId = "SITE_017",
                    category = "Waterfall",
                    imageUrl = "https://images.unsplash.com/photo-1620803923412-23c21c32483d?q=80&w=1000&auto=format&fit=crop",
                    famousFoodEn = "Gokak Karadant and Belagavi Kunda",
                    famousFoodKn = "ಗೋಕಾಕ್ ಕರದಂಟು ಮತ್ತು ಬೆಳಗಾವಿ ಕುಂದ"
                ),
                HeritageSite(
                    id = "18",
                    nameEn = "Railway Museum Mysore",
                    nameKn = "ರೈಲ್ವೆ ವಸ್ತುಸಂಗ್ರಹಾಲಯ ಮೈಸೂರು",
                    descriptionEn = "Established in 1979, it is the second such museum in India after the National Railway Museum in Delhi.",
                    descriptionKn = "೧೯೭೯ರಲ್ಲಿ ಸ್ಥಾಪನೆಯಾದ ಇದು ಭಾರತದ ಎರಡನೇ ರೈಲ್ವೆ ವಸ್ತುಸಂಗ್ರಹಾಲಯವಾಗಿದೆ.",
                    latitude = 12.3164,
                    longitude = 76.6433,
                    audioFileName = "railway_museum_guide",
                    hiddenFactEn = "It features the Maharani's Saloon, a luxurious carriage built in 1899.",
                    hiddenFactKn = "ಇಲ್ಲಿ ೧೮೯೯ರಲ್ಲಿ ನಿರ್ಮಿಸಲಾದ ಮಹಾರಾಣಿಯವರ ಐಷಾರಾಮಿ ರೈಲು ಬೋಗಿ ಇದೆ.",
                    qrCodeId = "SITE_018",
                    category = "Museum",
                    imageUrl = "https://images.unsplash.com/photo-1533413304166-4874c7e6c0ca?q=80&w=1000&auto=format&fit=crop",
                    famousFoodEn = "Mysore Hanumanthu Pulav",
                    famousFoodKn = "ಮೈಸೂರು ಹನುಮಂತು ಪಲಾವ್"
                ),
                HeritageSite(
                    id = "19",
                    nameEn = "St. Philomena's Cathedral",
                    nameKn = "ಸೇಂಟ್ ಫಿಲೋಮಿನಾ ಚರ್ಚ್",
                    descriptionEn = "A Catholic church in Mysore, built in Neo-Gothic style inspired by the Cologne Cathedral.",
                    descriptionKn = "ಮೈಸೂರಿನಲ್ಲಿರುವ ಕ್ಯಾಥೋಲಿಕ್ ಚರ್ಚ್, ಇದನ್ನು ಜರ್ಮನಿಯ ಕಲೋನ್ ಕ್ಯಾಥೆಡ್ರಲ್‌ನಿಂದ ಪ್ರೇರಿತಗೊಂಡು ನಿಯೋ-ಗೋಥಿಕ್ ಶೈಲಿಯಲ್ಲಿ ನಿರ್ಮಿಸಲಾಗಿದೆ.",
                    latitude = 12.3208,
                    longitude = 76.6586,
                    audioFileName = "philomena_guide",
                    hiddenFactEn = "It is one of the tallest churches in Asia.",
                    hiddenFactKn = "ಇದು ಏಷ್ಯಾದ ಅತಿ ಎತ್ತರದ ಚರ್ಚ್‌ಗಳಲ್ಲಿ ಒಂದಾಗಿದೆ.",
                    qrCodeId = "SITE_019",
                    category = "Other",
                    imageUrl = "https://encrypted-tbn1.gstatic.com/images?q=tbn:ANd9GcQkG7MkpBTSjMiupgTXX18lxMEJZn6q0BGdQqOok2sAASWtSAIZgLtJmrwieVgm",
                    famousFoodEn = "Mysore Bonda Soup",
                    famousFoodKn = "ಮೈಸೂರು ಬೋಂಡಾ ಸೂಪ್"
                )
            )
            dao.insertSites(sites)
        }
    }

    fun markAsVisited(id: String) {
        viewModelScope.launch {
            dao.markAsVisited(id)
        }
    }

    suspend fun getSiteByQrCode(qrId: String): HeritageSite? {
        return dao.getSiteByQrCode(qrId)
    }
}

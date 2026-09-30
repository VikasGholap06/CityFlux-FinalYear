package com.example.cityflux.model

/**
 * Dummy live user locations on real Chhatrapati Sambhajinagar city roads.
 * Used to demonstrate live citizen tracking and traffic congestion on map screens.
 * 60 users spread across major Chhatrapati Sambhajinagar roads/areas with road-based congestion levels.
 */
object SolapurDummyData {

    // ═══════════════════════════════════════════════════════════════════
    // ROAD DEFINITIONS with center coordinates and congestion levels
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Road data class for congestion tracking
     */
    data class SolapurRoad(
        val id: String,
        val name: String,
        val centerLat: Double,
        val centerLng: Double,
        val congestionLevel: String, // HIGH, MEDIUM, LOW
        val avgSpeed: Int,
        val userCount: Int
    )

    /**
     * 12 major Chhatrapati Sambhajinagar roads with predefined congestion levels based on traffic patterns.
     * HIGH congestion: Market areas, bus stands, railway station (avg speed < 15 km/h)
     * MEDIUM congestion: Hospital roads, shopping areas (avg speed 15-35 km/h)
     * LOW congestion: Highways, outer roads (avg speed > 35 km/h)
     */
    val solapurRoads: List<SolapurRoad> = listOf(
        // ── HIGH CONGESTION (Red zones) ──
        SolapurRoad(
            id = "road_19.8762_75.3433",
            name = "Kranti Chowk",
            centerLat = 19.8762,
            centerLng = 75.3433,
            congestionLevel = "HIGH",
            avgSpeed = 12,
            userCount = 5
        ),
        SolapurRoad(
            id = "road_19.8460_75.3152",
            name = "City Chowk Market",
            centerLat = 19.8460,
            centerLng = 75.3152,
            congestionLevel = "HIGH",
            avgSpeed = 10,
            userCount = 5
        ),
        SolapurRoad(
            id = "road_19.8680_75.3490",
            name = "Central Bus Stand (MSRTC)",
            centerLat = 19.8680,
            centerLng = 75.3490,
            congestionLevel = "HIGH",
            avgSpeed = 12,
            userCount = 5
        ),
        SolapurRoad(
            id = "road_19.8853_75.3202",
            name = "Bibi Ka Maqbara Road",
            centerLat = 19.8853,
            centerLng = 75.3202,
            congestionLevel = "HIGH",
            avgSpeed = 5,
            userCount = 2
        ),

        // ── MEDIUM CONGESTION (Orange zones) ──
        SolapurRoad(
            id = "road_19.8590_75.3410",
            name = "Jalna Road (MGM Hospital)",
            centerLat = 19.8590,
            centerLng = 75.3410,
            congestionLevel = "MEDIUM",
            avgSpeed = 35,
            userCount = 5
        ),
        SolapurRoad(
            id = "road_19.8500_75.3300",
            name = "Gulmandi Shopping Area",
            centerLat = 19.8500,
            centerLng = 75.3300,
            congestionLevel = "MEDIUM",
            avgSpeed = 28,
            userCount = 5
        ),
        SolapurRoad(
            id = "road_19.8710_75.3550",
            name = "Nirala Bazar",
            centerLat = 19.8710,
            centerLng = 75.3550,
            congestionLevel = "MEDIUM",
            avgSpeed = 38,
            userCount = 5
        ),
        SolapurRoad(
            id = "road_19.8780_75.3700",
            name = "University Road (BAMU)",
            centerLat = 19.8780,
            centerLng = 75.3700,
            congestionLevel = "MEDIUM",
            avgSpeed = 21,
            userCount = 4
        ),
        SolapurRoad(
            id = "road_19.8650_75.3350",
            name = "Connaught Place / Samarth Nagar",
            centerLat = 19.8650,
            centerLng = 75.3350,
            congestionLevel = "MEDIUM",
            avgSpeed = 28,
            userCount = 5
        ),

        // ── LOW CONGESTION (Green zones) ──
        SolapurRoad(
            id = "road_19.8900_75.3600",
            name = "Jalna Road (East Highway)",
            centerLat = 19.8900,
            centerLng = 75.3600,
            congestionLevel = "LOW",
            avgSpeed = 45,
            userCount = 5
        ),
        SolapurRoad(
            id = "road_19.9000_75.3100",
            name = "Ahmednagar Road (North Highway)",
            centerLat = 19.9000,
            centerLng = 75.3100,
            congestionLevel = "LOW",
            avgSpeed = 50,
            userCount = 5
        ),
        SolapurRoad(
            id = "road_19.8300_75.3000",
            name = "Paithan Road (South)",
            centerLat = 19.8300,
            centerLng = 75.3000,
            congestionLevel = "LOW",
            avgSpeed = 65,
            userCount = 5
        )
    )

    /**
     * Get road congestion as TrafficStatus map (for use in ViewModels)
     * Returns road ID -> TrafficStatus mapping
     */
    val dummyTrafficMap: Map<String, TrafficStatus> = solapurRoads.associate { road ->
        road.id to TrafficStatus(
            congestionLevel = road.congestionLevel,
            lastUpdated = System.currentTimeMillis()
        )
    }

    /**
     * Dummy traffic cameras that mirror Firestore `traffic cameras` collection shape.
     * Used until real live vehicle counts are connected.
     */
    val dummyTrafficCameras: List<TrafficCamera> = listOf(
        TrafficCamera(
            id = "cam_kranti_chowk",
            name = "Kranti Chowk Camera",
            latitude = 19.8762,
            longitude = 75.3433,
            vehicleCount = 82,
            lastUpdated = System.currentTimeMillis()
        ),
        TrafficCamera(
            id = "cam_city_chowk",
            name = "City Chowk Camera",
            latitude = 19.8460,
            longitude = 75.3152,
            vehicleCount = 76,
            lastUpdated = System.currentTimeMillis()
        ),
        TrafficCamera(
            id = "cam_bus_stand",
            name = "Central Bus Stand Camera",
            latitude = 19.8680,
            longitude = 75.3490,
            vehicleCount = 68,
            lastUpdated = System.currentTimeMillis()
        ),
        TrafficCamera(
            id = "cam_mgm_hospital",
            name = "MGM Hospital Road Camera",
            latitude = 19.8590,
            longitude = 75.3410,
            vehicleCount = 49,
            lastUpdated = System.currentTimeMillis()
        ),
        TrafficCamera(
            id = "cam_connaught_place",
            name = "Connaught Place Camera",
            latitude = 19.8650,
            longitude = 75.3350,
            vehicleCount = 38,
            lastUpdated = System.currentTimeMillis()
        ),
        TrafficCamera(
            id = "cam_jalna_road",
            name = "Jalna Road Camera",
            latitude = 19.8900,
            longitude = 75.3600,
            vehicleCount = 22,
            lastUpdated = System.currentTimeMillis()
        ),
        TrafficCamera(
            id = "cam_ahmednagar_road",
            name = "Ahmednagar Road Camera",
            latitude = 19.9000,
            longitude = 75.3100,
            vehicleCount = 16,
            lastUpdated = System.currentTimeMillis()
        )
    )

    /**
     * Get congestion level for a specific road ID
     */
    fun getRoadCongestionLevel(roadId: String): String {
        return solapurRoads.find { it.id == roadId }?.congestionLevel ?: "LOW"
    }

    /**
     * Get road name from road ID - returns human-readable name
     */
    fun getRoadName(roadId: String): String {
        return solapurRoads.find { it.id == roadId }?.name ?: roadId
    }

    /**
     * Get road coordinates from road ID
     */
    fun getRoadCoordinates(roadId: String): Pair<Double, Double>? {
        val road = solapurRoads.find { it.id == roadId }
        return road?.let { Pair(it.centerLat, it.centerLng) }
    }

    /**
     * Get full road data from road ID
     */
    fun getRoad(roadId: String): SolapurRoad? {
        return solapurRoads.find { it.id == roadId }
    }

    /**
     * Get roads by congestion level
     */
    fun getRoadsByLevel(level: String): List<SolapurRoad> {
        return solapurRoads.filter { it.congestionLevel.equals(level, ignoreCase = true) }
    }

    /**
     * Analytics: Count roads by congestion level
     */
    val highCongestionCount: Int get() = solapurRoads.count { it.congestionLevel == "HIGH" }
    val mediumCongestionCount: Int get() = solapurRoads.count { it.congestionLevel == "MEDIUM" }
    val lowCongestionCount: Int get() = solapurRoads.count { it.congestionLevel == "LOW" }

    // ═══════════════════════════════════════════════════════════════════
    // DUMMY USER DATA
    // ═══════════════════════════════════════════════════════════════════

    // Marathi names for dummy users
    private val dummyNames = listOf(
        "Rahul Jadhav", "Priya Kulkarni", "Amit Shinde", "Sunita Patil", "Ravi Deshpande",
        "Meena Gaikwad", "Vijay Chavan", "Kavita More", "Suresh Pawar", "Anjali Bhosle",
        "Deepak Salunkhe", "Pooja Kamble", "Mahesh Mane", "Rekha Thorat", "Ganesh Waghmare",
        "Nisha Lokhande", "Sanjay Birajdar", "Smita Kale", "Anil Biradar", "Lata Jadhav",
        "Sachin Patil", "Varsha Desai", "Nilesh Ghole", "Swati Shelke", "Pravin Muthe",
        "Rohini Suryavanshi", "Ajay Shivajkar", "Archana Nale", "Santosh Yevale", "Madhuri Borde",
        "Tushar Kachare", "Manisha Raut", "Kiran Aher", "Sunanda Inamdar", "Ashok Kakade",
        "Neha Magar", "Vikram Sathe", "Sarika Pol", "Prasad Nalawade", "Shobha Tupe",
        "Manoj Gade", "Poonam Dhamal", "Rakesh Dandge", "Alka Hankare", "Sunil Sanas",
        "Geeta Bhalerao", "Hemant Ghuge", "Rupali Bhusare", "Dilip Kshirsagar", "Usha Bagi",
        "Rajesh Thombre", "Sneha Wagh", "Vinod Chaudhari", "Anita Khandale", "Prakash Dhage",
        "Shilpa Pardeshi", "Mohan Shirsat", "Jyoti Navale", "Arun Pande", "Kaveri Joshi"
    )

    /**
     * 60 dummy live users positioned on major Chhatrapati Sambhajinagar city roads.
     * Coordinates are on real Chhatrapati Sambhajinagar roads: Kranti Chowk, City Chowk,
     * Jalna Road, Gulmandi, Nirala Bazar, Paithan Road, etc.
     */
    val dummyUsers: Map<String, LiveUserLocation> = buildMap {

        // Data: (lat, lng, speed, heading)
        val roadUsers = listOf(
            // ── Kranti Chowk / Connaught Place / Samarth Nagar ──
            Triple(19.8762, 75.3433, 25 to 90.0),   // user_001 - Kranti Chowk
            Triple(19.8750, 75.3420, 30 to 92.0),   // user_002
            Triple(19.8740, 75.3410, 22 to 88.0),   // user_003
            Triple(19.8730, 75.3400, 28 to 270.0),  // user_004 (returning)
            Triple(19.8720, 75.3390, 35 to 270.0),  // user_005

            // ── Railway Station / CBS Area ──
            Triple(19.8680, 75.3490, 18 to 180.0),  // user_006 - CBS
            Triple(19.8670, 75.3480, 12 to 0.0),    // user_007
            Triple(19.8660, 75.3470, 20 to 180.0),  // user_008
            Triple(19.8690, 75.3500, 15 to 180.0),  // user_009
            Triple(19.8695, 75.3510, 22 to 0.0),    // user_010

            // ── City Chowk Market ──
            Triple(19.8460, 75.3152, 10 to 90.0),   // user_011 - City Chowk
            Triple(19.8455, 75.3145, 8  to 180.0),  // user_012
            Triple(19.8450, 75.3138, 12 to 0.0),    // user_013
            Triple(19.8465, 75.3160, 15 to 270.0),  // user_014
            Triple(19.8470, 75.3168, 6  to 90.0),   // user_015

            // ── Jalna Road / MGM Hospital ──
            Triple(19.8590, 75.3410, 35 to 315.0),  // user_016
            Triple(19.8580, 75.3400, 40 to 315.0),  // user_017
            Triple(19.8570, 75.3390, 30 to 135.0),  // user_018
            Triple(19.8600, 75.3420, 38 to 135.0),  // user_019
            Triple(19.8610, 75.3430, 42 to 315.0),  // user_020

            // ── Jalna Road East (Highway) ──
            Triple(19.8900, 75.3600, 50 to 90.0),   // user_021
            Triple(19.8910, 75.3650, 45 to 90.0),   // user_022
            Triple(19.8920, 75.3700, 38 to 270.0),  // user_023
            Triple(19.8930, 75.3750, 42 to 270.0),  // user_024
            Triple(19.8940, 75.3800, 30 to 90.0),   // user_025

            // ── Gulmandi Shopping Area ──
            Triple(19.8500, 75.3300, 28 to 225.0),  // user_026
            Triple(19.8490, 75.3290, 32 to 225.0),  // user_027
            Triple(19.8480, 75.3280, 25 to 45.0),   // user_028
            Triple(19.8510, 75.3310, 36 to 225.0),  // user_029
            Triple(19.8520, 75.3320, 20 to 45.0),   // user_030

            // ── Ahmednagar Road (North Highway) ──
            Triple(19.9000, 75.3100, 55 to 0.0),    // user_031
            Triple(19.9050, 75.3090, 50 to 0.0),    // user_032
            Triple(19.9100, 75.3080, 45 to 180.0),  // user_033
            Triple(19.9150, 75.3070, 52 to 180.0),  // user_034
            Triple(19.9200, 75.3060, 48 to 0.0),    // user_035

            // ── Paithan Road (South) ──
            Triple(19.8300, 75.3000, 65 to 180.0),  // user_036
            Triple(19.8250, 75.2990, 70 to 180.0),  // user_037
            Triple(19.8200, 75.2980, 68 to 0.0),    // user_038
            Triple(19.8150, 75.2970, 60 to 0.0),    // user_039
            Triple(19.8100, 75.2960, 72 to 180.0),  // user_040

            // ── Central Bus Stand / MSRTC Area ──
            Triple(19.8685, 75.3495, 15 to 0.0),    // user_041
            Triple(19.8675, 75.3485, 12 to 180.0),  // user_042
            Triple(19.8665, 75.3475, 18 to 0.0),    // user_043
            Triple(19.8655, 75.3465, 10 to 180.0),  // user_044
            Triple(19.8645, 75.3455, 8  to 0.0),    // user_045

            // ── Nirala Bazar / Shopping Complex ──
            Triple(19.8710, 75.3550, 40 to 315.0),  // user_046
            Triple(19.8705, 75.3540, 35 to 315.0),  // user_047
            Triple(19.8700, 75.3530, 45 to 135.0),  // user_048
            Triple(19.8715, 75.3560, 38 to 135.0),  // user_049
            Triple(19.8720, 75.3570, 30 to 315.0),  // user_050

            // ── Cidco / N-5 Area ──
            Triple(19.8820, 75.3500, 45 to 45.0),   // user_051
            Triple(19.8830, 75.3510, 50 to 45.0),   // user_052
            Triple(19.8840, 75.3520, 42 to 225.0),  // user_053
            Triple(19.8850, 75.3530, 48 to 225.0),  // user_054

            // ── University Road / BAMU Area ──
            Triple(19.8780, 75.3700, 20 to 90.0),   // user_055
            Triple(19.8785, 75.3710, 18 to 90.0),   // user_056
            Triple(19.8790, 75.3720, 22 to 270.0),  // user_057
            Triple(19.8795, 75.3730, 25 to 270.0),  // user_058

            // ── Bibi Ka Maqbara Area ──
            Triple(19.8853, 75.3202, 5  to 0.0),    // user_059 (nearly stopped)
            Triple(19.8860, 75.3210, 0  to 90.0)    // user_060 (stopped)
        )

        val now = System.currentTimeMillis()
        roadUsers.forEachIndexed { index, (lat, lng, speedHeading) ->
            val uid = "dummy_user_${String.format("%03d", index + 1)}"
            put(
                uid,
                LiveUserLocation(
                    lat = lat,
                    lng = lng,
                    speed = speedHeading.first,
                    heading = speedHeading.second,
                    name = dummyNames[index],
                    timestamp = now
                )
            )
        }
    }
}

// Backward compatibility alias for old code referencing AurangabadDummyData
@Deprecated("Use SolapurDummyData instead", ReplaceWith("SolapurDummyData"))
typealias AurangabadDummyData = SolapurDummyData

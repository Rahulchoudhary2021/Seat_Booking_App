package com.example.seatbookingapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeatBookingScreen(
    onNavigateToEmployee: () -> Unit,
    onBack: (() -> Unit)? = null
) {

    // =========================================================
    // DYNAMIC DATES
    // =========================================================

    // Current date
    val today = Calendar.getInstance()

    val todayDate = SimpleDateFormat(
        "dd-MMM-yyyy",
        Locale.ENGLISH
    ).format(today.time)

    // Tomorrow's date
    val tomorrow = Calendar.getInstance().apply {
        add(Calendar.DAY_OF_YEAR, 1)
    }

    val tomorrowDay = SimpleDateFormat(
        "EEE",
        Locale.ENGLISH
    ).format(tomorrow.time)

    val tomorrowDate = SimpleDateFormat(
        "dd MMM",
        Locale.ENGLISH
    ).format(tomorrow.time)


    // =========================================================
    // DYNAMIC BOOKING TIME SLOT
    //
    // 08:00 AM - 01:59 PM -> 08:00AM - 02:00PM
    // 02:00 PM - 07:59 PM -> 02:00PM - 08:00PM
    //
    // Outside these hours, default to first slot.
    // =========================================================

    val currentHour = Calendar.getInstance()
        .get(Calendar.HOUR_OF_DAY)

    val bookingTimeSlot = when {

        currentHour in 8..13 ->
            "08:00AM - 02:00PM"

        currentHour in 14..19 ->
            "02:00PM - 08:00PM"

        else ->
            "08:00AM - 02:00PM"
    }


    // =========================================================
    // DYNAMIC SEAT NUMBER
    //
    // 19-Aug-2026 = 121
    // 20-Aug-2026 = 122
    // 21-Aug-2026 = 123
    // =========================================================

    val baseDate = Calendar.getInstance().apply {

        set(
            2026,
            Calendar.DECEMBER ,
            12
        )

        set(
            Calendar.HOUR_OF_DAY,
            0
        )

        set(
            Calendar.MINUTE,
            0
        )

        set(
            Calendar.SECOND,
            0
        )

        set(
            Calendar.MILLISECOND,
            0
        )
    }

    val currentDate = Calendar.getInstance().apply {

        set(
            Calendar.HOUR_OF_DAY,
            0
        )

        set(
            Calendar.MINUTE,
            0
        )

        set(
            Calendar.SECOND,
            0
        )

        set(
            Calendar.MILLISECOND,
            0
        )
    }

    val millisecondsPerDay =
        24L * 60L * 60L * 1000L

    val daysDifference =
        (
                (
                        currentDate.timeInMillis -
                                baseDate.timeInMillis
                        ) / millisecondsPerDay
                ).toInt()

    val seatNumber = 120 + daysDifference


    // =========================================================
    // MENU / DROPDOWN STATES
    // =========================================================

    var menuExpanded by remember {
        mutableStateOf(false)
    }

    var cityExpanded by remember {
        mutableStateOf(false)
    }

    var dcExpanded by remember {
        mutableStateOf(false)
    }


    // =========================================================
    // SELECTED VALUES
    // =========================================================

    var selectedCity by remember {
        mutableStateOf("Noida")
    }

    var selectedDc by remember {
        mutableStateOf("NOIDA-STP")
    }


    // =========================================================
    // CITY LIST
    // =========================================================

    val cities = listOf(
        "Noida",
        "Delhi",
        "Bangalore",
        "Mumbai"
    )


    // =========================================================
    // DEVELOPMENT CENTERS
    // =========================================================

    val developmentCenters = listOf(
        "NOIDA-STP",
        "NOIDA-SEC-135",
        "NOIDA-SEZ"
    )


    // =========================================================
    // SCREEN
    // =========================================================

    Scaffold(

        containerColor = Color.White,

        // =====================================================
        // TOP BAR
        // =====================================================

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Book Seat for Time Slots",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.Black
                    )
                },


                // =================================================
                // BACK BUTTON
                // =================================================

                navigationIcon = {

                    IconButton(

                        onClick = {
                            onBack?.invoke()
                        },

                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                color = Color(0xFFF5F5F5),
                                shape = CircleShape
                            )
                    ) {

                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.Black,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                },


                // =================================================
                // THREE DOT MENU
                // =================================================

                actions = {

                    Box {

                        IconButton(

                            onClick = {
                                menuExpanded = true
                            },

                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    color = Color(0xFFF5F5F5),
                                    shape = CircleShape
                                )
                        ) {

                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "Menu",
                                tint = Color.Black,
                                modifier = Modifier.size(22.dp)
                            )
                        }


                        DropdownMenu(

                            expanded = menuExpanded,

                            onDismissRequest = {
                                menuExpanded = false
                            }

                        ) {

                            DropdownMenuItem(

                                text = {
                                    Text(
                                        text = "Employee Information"
                                    )
                                },

                                onClick = {

                                    menuExpanded = false

                                    onNavigateToEmployee()
                                }
                            )
                        }
                    }
                },


                colors =
                    TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.White
                    )
            )
        }

    ) { innerPadding ->


        // =========================================================
        // MAIN CONTENT
        // =========================================================

        Column(

            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(innerPadding)
                .padding(
                    horizontal = 20.dp
                )
        ) {


            Spacer(
                modifier = Modifier.height(10.dp)
            )


            // =====================================================
            // INFORMATION BOX
            // =====================================================

            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color(0xFFEAF2FF),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(
                        horizontal = 12.dp,
                        vertical = 14.dp
                    )

            ) {

                Text(

                    text =
                        buildAnnotatedString {

                            // -------------------------------------
                            // CLICK HERE
                            // DARK BLUE + UNDERLINE
                            // -------------------------------------

                            pushStyle(

                                SpanStyle(
                                    color = Color(0xFF0D47A1),
                                    textDecoration =
                                        TextDecoration.Underline
                                )
                            )

                            append("Click Here")

                            pop()


                            // -------------------------------------
                            // REMAINING TEXT
                            // -------------------------------------

                            append(
                                " to view the cities/DCs where only full-day " +
                                        "seat booking is enabled."
                            )
                        },

                    fontSize = 14.sp,

                    lineHeight = 20.sp,

                    color = Color.Black
                )
            }


            // =====================================================
            // DIVIDER BEFORE BOOKING UPDATES
            // =====================================================

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            HorizontalDivider(
                color = Color(0xFFE0E0E0),
                thickness = 1.dp
            )

            Spacer(
                modifier = Modifier.height(18.dp)
            )


            // =====================================================
            // BOOKING UPDATES
            // =====================================================

            Text(

                text = "Booking Updates",

                fontSize = 18.sp,

                fontWeight = FontWeight.Medium,

                color = Color.Black
            )


            Spacer(
                modifier = Modifier.height(10.dp)
            )


            // =====================================================
            // BOOKING CARD
            // =====================================================

            Card(

                modifier =
                    Modifier.fillMaxWidth(),

                shape =
                    RoundedCornerShape(14.dp),

                colors =
                    CardDefaults.cardColors(
                        containerColor =
                            Color.White
                    ),

                elevation =
                    CardDefaults.cardElevation(
                        defaultElevation =
                            2.dp
                    )
            ) {

                Column(

                    modifier =
                        Modifier.padding(14.dp)
                ) {


                    // =================================================
                    // TODAY'S DATE + BOOKED
                    // =================================================

                    Row(

                        modifier =
                            Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.SpaceBetween,

                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Text(

                            text =
                                todayDate,

                            fontSize =
                                14.sp,

                            color =
                                Color.Black
                        )


                        // =================================================
                        // BOOKED
                        // =================================================

                        Box(

                            modifier =
                                Modifier
                                    .background(
                                        color =
                                            Color(0xFFD8F5D5),

                                        shape =
                                            RoundedCornerShape(
                                                20.dp
                                            )
                                    )
                                    .padding(
                                        horizontal =
                                            9.dp,

                                        vertical =
                                            4.dp
                                    )
                        ) {

                            Text(

                                text =
                                    "Booked",

                                color =
                                    Color(0xFF087A0A),

                                fontSize =
                                    13.sp,

                                fontWeight =
                                    FontWeight.Medium
                            )
                        }
                    }


                    Spacer(
                        modifier =
                            Modifier.height(10.dp)
                    )


                    // =================================================
                    // SEAT NUMBER
                    // =================================================

                    Text(

                        text =
                            "NOSTP 01 10 C $seatNumber",

                        fontSize =
                            15.sp,

                        fontWeight =
                            FontWeight.Bold,

                        color =
                            Color.Black
                    )


                    Spacer(
                        modifier =
                            Modifier.height(4.dp)
                    )


                    // =================================================
                    // LOCATION
                    // =================================================

                    Text(

                        text =
                            "Noida, NOSTP, ACECAPITOL, FLOOR-10, C",

                        fontSize =
                            13.sp,

                        color =
                            Color.Black
                    )


                    Spacer(
                        modifier =
                            Modifier.height(4.dp)
                    )


                    // =================================================
                    // DYNAMIC TIME SLOT
                    // =================================================

                    Text(

                        text =
                            bookingTimeSlot,

                        fontSize =
                            13.sp,

                        color =
                            Color.Black
                    )


                    Spacer(
                        modifier =
                            Modifier.height(12.dp)
                    )


                    // =================================================
                    // CANCEL
                    // NO UNDERLINE
                    // =================================================

                    Text(

                        text =
                            "Cancel",

                        color =
                            Color(0xFF6A1B9A),

                        fontSize =
                            15.sp,

                        modifier =
                            Modifier.clickable {

                                // TODO:
                                // Cancel booking API
                            }
                    )
                }
            }


            Spacer(
                modifier =
                    Modifier.height(22.dp)
            )


            // =====================================================
            // DATE
            // =====================================================

            Text(

                text =
                    "Date",

                fontSize =
                    17.sp,

                fontWeight =
                    FontWeight.Medium,

                color =
                    Color.Black
            )


            Spacer(
                modifier =
                    Modifier.height(8.dp)
            )


            // =====================================================
            // TOMORROW DATE BOX
            // =====================================================

            Box(

                modifier =
                    Modifier
                        .background(
                            color =
                                Color(0xFFF5E9FA),

                            shape =
                                RoundedCornerShape(
                                    10.dp
                                )
                        )
                        .padding(
                            horizontal =
                                16.dp,

                            vertical =
                                10.dp
                        )
            ) {

                Column(

                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {

                    Text(

                        text =
                            tomorrowDay,

                        fontSize =
                            14.sp,

                        color =
                            Color.Black
                    )


                    Spacer(
                        modifier =
                            Modifier.height(4.dp)
                    )


                    Text(

                        text =
                            tomorrowDate,

                        fontSize =
                            14.sp,

                        color =
                            Color.Black
                    )
                }
            }


            Spacer(
                modifier =
                    Modifier.height(22.dp)
            )


            // =====================================================
            // CITY
            // =====================================================

            Text(

                text =
                    "City",

                fontSize =
                    17.sp,

                fontWeight =
                    FontWeight.Medium,

                color =
                    Color.Black
            )


            Spacer(
                modifier =
                    Modifier.height(4.dp)
            )


            // =====================================================
            // CITY DROPDOWN
            // =====================================================

            ExposedDropdownMenuBox(

                expanded =
                    cityExpanded,

                onExpandedChange = {

                    cityExpanded =
                        !cityExpanded
                }
            ) {

                OutlinedTextField(

                    value =
                        selectedCity,

                    onValueChange = {},

                    readOnly = true,

                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .menuAnchor(),

                    trailingIcon = {

                        ExposedDropdownMenuDefaults
                            .TrailingIcon(

                                expanded =
                                    cityExpanded
                            )
                    },

                    colors =
                        OutlinedTextFieldDefaults
                            .colors(

                                focusedBorderColor =
                                    Color.Transparent,

                                unfocusedBorderColor =
                                    Color.Transparent,

                                focusedContainerColor =
                                    Color.White,

                                unfocusedContainerColor =
                                    Color.White
                            ),

                    singleLine =
                        true
                )


                ExposedDropdownMenu(

                    expanded =
                        cityExpanded,

                    onDismissRequest = {

                        cityExpanded =
                            false
                    }
                ) {

                    cities.forEach { city ->

                        DropdownMenuItem(

                            text = {
                                Text(city)
                            },

                            onClick = {

                                selectedCity =
                                    city

                                cityExpanded =
                                    false
                            }
                        )
                    }
                }
            }


            // =====================================================
            // CITY DIVIDER
            // =====================================================

            HorizontalDivider(
                color =
                    Color(0xFFDDDDDD)
            )


            Spacer(
                modifier =
                    Modifier.height(20.dp)
            )


            // =====================================================
            // DEVELOPMENT CENTER
            // =====================================================

            Text(

                text =
                    "Development Center",

                fontSize =
                    17.sp,

                fontWeight =
                    FontWeight.Medium,

                color =
                    Color.Black
            )


            // =====================================================
            // DIVIDER UNDER DEVELOPMENT CENTER
            // =====================================================

            HorizontalDivider(

                color =
                    Color(0xFFDDDDDD)
            )


            Spacer(
                modifier =
                    Modifier.height(4.dp)
            )


            // =====================================================
            // DEVELOPMENT CENTER DROPDOWN
            // =====================================================

            ExposedDropdownMenuBox(

                expanded =
                    dcExpanded,

                onExpandedChange = {

                    dcExpanded =
                        !dcExpanded
                }
            ) {

                OutlinedTextField(

                    value =
                        selectedDc,

                    onValueChange = {},

                    readOnly =
                        true,

                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .menuAnchor(),

                    trailingIcon = {

                        ExposedDropdownMenuDefaults
                            .TrailingIcon(

                                expanded =
                                    dcExpanded
                            )
                    },

                    colors =
                        OutlinedTextFieldDefaults
                            .colors(

                                focusedBorderColor =
                                    Color.Transparent,

                                unfocusedBorderColor =
                                    Color.Transparent,

                                focusedContainerColor =
                                    Color.White,

                                unfocusedContainerColor =
                                    Color.White
                            ),

                    singleLine =
                        true
                )


                ExposedDropdownMenu(

                    expanded =
                        dcExpanded,

                    onDismissRequest = {

                        dcExpanded =
                            false
                    }
                ) {

                    developmentCenters.forEach { dc ->

                        DropdownMenuItem(

                            text = {
                                Text(dc)
                            },

                            onClick = {

                                selectedDc =
                                    dc

                                dcExpanded =
                                    false
                            }
                        )
                    }
                }
            }


            // =====================================================
            // NO DIVIDER AFTER NOIDA-STP
            // =====================================================

            Spacer(
                modifier =
                    Modifier.height(22.dp)
            )


            // =====================================================
            // GET SYSTEM ALLOCATED SEAT
            // =====================================================

            Button(

                onClick = {

                    // TODO:
                    // Allocate seat API

                },

                modifier =
                    Modifier
                        .fillMaxWidth()
                        .height(52.dp),

                shape =
                    RoundedCornerShape(12.dp),

                colors =
                    ButtonDefaults.buttonColors(

                        containerColor =
                            Color(0xFF555555)
                    )
            ) {

                Text(

                    text =
                        "Get System Allocated Seat",

                    color =
                        Color.White,

                    fontSize =
                        15.sp,

                    fontWeight =
                        FontWeight.Medium
                )
            }


            Spacer(
                modifier =
                    Modifier.height(30.dp)
            )
        }
    }
}
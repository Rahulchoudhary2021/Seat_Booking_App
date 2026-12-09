package com.example.seatbookingapp

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun EmployeeInfoScreen(
    onBack: () -> Unit
) {

    var selectedTab by remember {
        mutableStateOf("Official")
    }

    val purple = Color(0xFF673AB7)

    Scaffold(
        containerColor = Color.White,

        topBar = {

            Column {

                // =====================================================
                // HEADER
                // =====================================================

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp)
                        .background(
                            Color(0xFFF1E8FF)
                        )
                ) {

                    // Back button
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(
                                top = 28.dp,
                                start = 4.dp
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color(0xFF555555)
                        )
                    }


                    // =================================================
                    // PERSON ICON + RAHUL + QR
                    // =================================================

                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(top = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Box(
                            modifier = Modifier.size(72.dp),
                            contentAlignment = Alignment.Center
                        ) {

                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Employee",
                                tint = purple,
                                modifier = Modifier.size(56.dp)
                            )
                        }

                        Spacer(
                            modifier = Modifier.height(4.dp)
                        )

                        // Rahul + QR
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = "Rahul",
                                fontSize = 14.sp,
                                color = Color.Black,
                                fontWeight = FontWeight.Normal
                            )

                            Spacer(
                                modifier = Modifier.width(6.dp)
                            )

                            QrCodeIcon(
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }


                // =====================================================
                // TABS
                // =====================================================

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp)
                        .background(
                            Color.White,
                            RoundedCornerShape(
                                topStart = 28.dp,
                                topEnd = 28.dp
                            )
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    EmployeeTab(
                        text = "Dashboard",
                        selected = selectedTab == "Dashboard",
                        modifier = Modifier.weight(1f)
                    ) {
                        selectedTab = "Dashboard"
                    }

                    EmployeeTab(
                        text = "Personal",
                        selected = selectedTab == "Personal",
                        modifier = Modifier.weight(1f)
                    ) {
                        selectedTab = "Personal"
                    }

                    EmployeeTab(
                        text = "Official",
                        selected = selectedTab == "Official",
                        modifier = Modifier.weight(1f)
                    ) {
                        selectedTab = "Official"
                    }

                    EmployeeTab(
                        text = "Stripes",
                        selected = selectedTab == "Stripes",
                        modifier = Modifier.weight(1f)
                    ) {
                        selectedTab = "Stripes"
                    }

                    EmployeeTab(
                        text = "Financial",
                        selected = selectedTab == "Financial",
                        modifier = Modifier.weight(1f)
                    ) {
                        selectedTab = "Financial"
                    }
                }
            }
        }
    ) { innerPadding ->


        // =============================================================
        // OFFICIAL TAB
        // =============================================================

        if (selectedTab == "Official") {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(
                        rememberScrollState()
                    )
                    // WHITE BACKGROUND AFTER PERSONAL LEVEL
                    .background(Color.White)
            ) {

                // =====================================================
                // PERSONAL LEVEL - LIGHT GRAY
                // =====================================================

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Color(0xFFF5F5F5)
                        )
                        .padding(
                            horizontal = 20.dp,
                            vertical = 16.dp
                        )
                ) {

                    Text(
                        text = "Personal Level",
                        fontSize = 14.sp,
                        color = Color(0xFF777777)
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "4",
                        fontSize = 18.sp,
                        color = Color.Black
                    )
                }


                // =====================================================
                // WHITE AREA STARTS HERE
                // =====================================================

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(
                            horizontal = 20.dp,
                            vertical = 18.dp
                        )
                ) {

                    // =================================================
                    // EMPLOYEE INFORMATION
                    // =================================================

                    EmployeeInfoRow(
                        leftTitle = "First Name",
                        leftValue = "",
                        rightTitle = "Last Name",
                        rightValue = "Rahul"
                    )

                    EmployeeInfoRow(
                        leftTitle = "Known As",
                        leftValue = "Rahul",
                        rightTitle = "Date of Joining",
                        rightValue = "29 Jan 2026"
                    )

                    EmployeeInfoRow(
                        leftTitle = "Job Confirmation",
                        leftValue = "Y",
                        rightTitle = "Role",
                        rightValue = "Associate Consultant"
                    )

                    EmployeeInfoRow(
                        leftTitle = "Designation",
                        leftValue = "Senior Associate \nConsultant",
                        rightTitle = "Stream",
                        rightValue = "Process and \nDomain Consulting"
                    )

                    EmployeeInfoRow(
                        leftTitle = "Sub Stream",
                        leftValue = "Process and \nDomain Consulting",
                        rightTitle = "Base Location",
                        rightValue = "HTDSEZUnit4"
                    )

                    EmployeeInfoRow(
                        leftTitle = "Current Location",
                        leftValue = "",
                        rightTitle = "Unit",
                        rightValue = "CMEADMUS"
                    )

                    EmployeeInfoRow(
                        leftTitle = "Practice Unit(PU)",
                        leftValue = "CMEADMUS",
                        rightTitle = "PU Head",
                        rightValue = "Alok Maheshwari"
                    )


                    // =================================================
                    // DU CODE
                    // =================================================

                    EmployeeInfoRow(
                        leftTitle = "DU Code",
                        leftValue = "CMEUS-CB2",
                        rightTitle = "",
                        rightValue = ""
                    )


                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )


                    // =================================================
                    // CONFIRMATION DETAILS
                    // =================================================

                    ConfirmationDetailsCard()


                    Spacer(
                        modifier = Modifier.height(24.dp)
                    )


                    // =================================================
                    // DOCUMENTS
                    // =================================================

                    DocumentsCard()


                    Spacer(
                        modifier = Modifier.height(30.dp)
                    )
                }
            }

        } else {

            // =========================================================
            // OTHER TABS
            // =========================================================

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "$selectedTab information",
                    fontSize = 17.sp,
                    color = Color.Gray
                )
            }
        }
    }
}


// =====================================================================
// EMPLOYEE TAB
// =====================================================================

@Composable
private fun EmployeeTab(
    text: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    val purple = Color(0xFF673AB7)

    Column(
        modifier = modifier
            .fillMaxHeight()
            .clickable {
                onClick()
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {

        Text(
            text = text,
            fontSize = 14.sp,
            color = if (selected) {
                purple
            } else {
                Color(0xFF555555)
            },
            fontWeight = if (selected) {
                FontWeight.Medium
            } else {
                FontWeight.Normal
            }
        )

        Spacer(
            modifier = Modifier.height(9.dp)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth(0.65f)
                .height(3.dp)
                .background(
                    if (selected) {
                        purple
                    } else {
                        Color.Transparent
                    }
                )
        )
    }
}


// =====================================================================
// EMPLOYEE INFORMATION ROW
// =====================================================================

@Composable
private fun EmployeeInfoRow(
    leftTitle: String,
    leftValue: String,
    rightTitle: String,
    rightValue: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                bottom = 25.dp
            ),
        horizontalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        // LEFT
        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = leftTitle,
                fontSize = 14.sp,
                color = Color(0xFF777777)
            )

            if (leftValue.isNotEmpty()) {

                Spacer(
                    modifier = Modifier.height(7.dp)
                )

                Text(
                    text = leftValue,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    lineHeight = 21.sp
                )
            }
        }


        // RIGHT
        Column(
            modifier = Modifier.weight(1f)
        ) {

            if (rightTitle.isNotEmpty()) {

                Text(
                    text = rightTitle,
                    fontSize = 14.sp,
                    color = Color(0xFF777777)
                )

                if (rightValue.isNotEmpty()) {

                    Spacer(
                        modifier = Modifier.height(7.dp)
                    )

                    Text(
                        text = rightValue,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black,
                        lineHeight = 21.sp
                    )
                }
            }
        }
    }
}


// =====================================================================
// CONFIRMATION DETAILS CARD
// =====================================================================

@Composable
private fun ConfirmationDetailsCard() {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color(0xFFD0D0D0),
                shape = RoundedCornerShape(22.dp)
            ),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp)
        ) {

            Text(
                text = "Confirmation Details",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )


            Spacer(
                modifier = Modifier.height(28.dp)
            )


            // =========================================================
            // ROW 1
            // =========================================================

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "Confirmation Status",
                        fontSize = 14.sp,
                        color = Color(0xFF777777)
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "Confirmed",
                        fontSize = 17.sp,
                        color = Color.Black
                    )
                }


                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "Confirmation Date",
                        fontSize = 14.sp,
                        color = Color(0xFF777777)
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "28 Jul 2026",
                        fontSize = 17.sp,
                        color = Color.Black
                    )
                }
            }


            Spacer(
                modifier = Modifier.height(28.dp)
            )


            // =========================================================
            // ROW 2
            // =========================================================

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "Approver",
                        fontSize = 14.sp,
                        color = Color(0xFF777777)
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "Rathinakumar\nGandhirajan",
                        fontSize = 17.sp,
                        color = Color.Black,
                        lineHeight = 23.sp
                    )
                }


                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "Rating",
                        fontSize = 14.sp,
                        color = Color(0xFF777777)
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "NA",
                        fontSize = 17.sp,
                        color = Color.Black
                    )
                }
            }
        }
    }
}


// =====================================================================
// DOCUMENTS CARD
// =====================================================================

@Composable
private fun DocumentsCard() {

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp)
        ) {

            Text(
                text = "Documents (28)",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )


            Spacer(
                modifier = Modifier.height(24.dp)
            )


            Text(
                text = "CAG Documents",
                fontSize = 14.sp,
                color = Color(0xFF777777)
            )


            Spacer(
                modifier = Modifier.height(8.dp)
            )


            Text(
                text = "CAG",
                fontSize = 17.sp,
                color = Color.Black
            )


            Spacer(
                modifier = Modifier.height(28.dp)
            )


            Text(
                text = "Other Documents: Compensation and Benefit " +
                        "Related documents, Educational documents, " +
                        "Employee Related documents, Joining Related " +
                        "documents, Recruitment Related documents, " +
                        "Visa Related Documents, Work experience Related documents",
                fontSize = 14.sp,
                color = Color(0xFF777777),
                lineHeight = 20.sp
            )


            Spacer(
                modifier = Modifier.height(30.dp)
            )


            Text(
                text = "View All",
                fontSize = 16.sp,
                color = Color(0xFF673AB7),
                fontWeight = FontWeight.Medium,
                modifier = Modifier.clickable {

                    // TODO:
                    // Open all documents
                }
            )
        }
    }
}


// =====================================================================
// SMALL QR CODE ICON
// =====================================================================

@Composable
private fun QrCodeIcon(
    modifier: Modifier = Modifier
) {

    Canvas(
        modifier = modifier
    ) {

        val size = this.size.minDimension
        val cell = size / 7f

        val qrColor = Color(0xFF555555)


        // TOP LEFT
        drawRect(
            color = qrColor,
            topLeft = Offset(0f, 0f),
            size = Size(cell * 3, cell)
        )

        drawRect(
            color = qrColor,
            topLeft = Offset(0f, 0f),
            size = Size(cell, cell * 3)
        )

        drawRect(
            color = qrColor,
            topLeft = Offset(cell * 2, 0f),
            size = Size(cell, cell * 3)
        )

        drawRect(
            color = qrColor,
            topLeft = Offset(0f, cell * 2),
            size = Size(cell * 3, cell)
        )


        // TOP RIGHT
        drawRect(
            color = qrColor,
            topLeft = Offset(cell * 4, 0f),
            size = Size(cell * 3, cell)
        )

        drawRect(
            color = qrColor,
            topLeft = Offset(cell * 4, 0f),
            size = Size(cell, cell * 3)
        )

        drawRect(
            color = qrColor,
            topLeft = Offset(cell * 6, 0f),
            size = Size(cell, cell * 3)
        )

        drawRect(
            color = qrColor,
            topLeft = Offset(cell * 4, cell * 2),
            size = Size(cell * 3, cell)
        )


        // BOTTOM LEFT
        drawRect(
            color = qrColor,
            topLeft = Offset(0f, cell * 4),
            size = Size(cell * 3, cell)
        )

        drawRect(
            color = qrColor,
            topLeft = Offset(0f, cell * 4),
            size = Size(cell, cell * 3)
        )

        drawRect(
            color = qrColor,
            topLeft = Offset(cell * 2, cell * 4),
            size = Size(cell, cell * 3)
        )

        drawRect(
            color = qrColor,
            topLeft = Offset(0f, cell * 6),
            size = Size(cell * 3, cell)
        )


        // INNER QR BLOCKS
        drawRect(
            color = qrColor,
            topLeft = Offset(cell * 4, cell * 4),
            size = Size(cell, cell)
        )

        drawRect(
            color = qrColor,
            topLeft = Offset(cell * 6, cell * 4),
            size = Size(cell, cell)
        )

        drawRect(
            color = qrColor,
            topLeft = Offset(cell * 4, cell * 6),
            size = Size(cell, cell)
        )

        drawRect(
            color = qrColor,
            topLeft = Offset(cell * 5, cell * 5),
            size = Size(cell, cell)
        )
    }
}
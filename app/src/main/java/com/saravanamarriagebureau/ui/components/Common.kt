package com.saravanamarriagebureau.ui.components

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.compose.SubcomposeAsyncImage
import coil.compose.rememberAsyncImagePainter
import com.saravanamarriagebureau.R
import com.saravanamarriagebureau.data.enums.Gender
import com.saravanamarriagebureau.data.enums.InterestTab
import com.saravanamarriagebureau.data.model.AddMembershipPlanData
import com.saravanamarriagebureau.data.model.AdminInterestsData
import com.saravanamarriagebureau.data.model.EnquiryItem
import com.saravanamarriagebureau.data.model.MatchesData
import com.saravanamarriagebureau.data.model.PendingApprovalUser
import com.saravanamarriagebureau.data.model.UserInterestsData
import com.saravanamarriagebureau.ui.screens.interests.UserInterestsAcceptRejectUIState
import com.saravanamarriagebureau.ui.screens.interests.UserInterestsViewModel
import com.saravanamarriagebureau.ui.screens.matches.MatchesViewModel
import com.saravanamarriagebureau.ui.theme.Black
import com.saravanamarriagebureau.ui.theme.Gray
import com.saravanamarriagebureau.ui.theme.Maroon
import com.saravanamarriagebureau.ui.theme.Red
import com.saravanamarriagebureau.ui.theme.SoftRose
import com.saravanamarriagebureau.ui.theme.Success
import com.saravanamarriagebureau.ui.theme.SuccessSoft
import com.saravanamarriagebureau.ui.theme.TextSecondary
import com.saravanamarriagebureau.ui.theme.Warning
import com.saravanamarriagebureau.ui.theme.White
import com.saravanamarriagebureau.util.Constants.NA
import com.saravanamarriagebureau.util.ToastUtils
import java.text.NumberFormat
import java.time.Instant
import java.time.LocalDate
import java.time.Period
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun AppLogo(compact: Boolean = false) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(if (compact) 48.dp else 80.dp)
                .clip(CircleShape)
                .background(SoftRose),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.app_logo),
                contentDescription = "placeholder",
                contentScale = ContentScale.Crop,
            )

        }
        if (!compact) {
            Text(stringResource(id = R.string.shanmukha), color = Maroon, fontWeight = FontWeight.Bold, fontSize = 28.sp)
            Text(
                stringResource(id = R.string.marriage_bureau),
                color = Maroon,
                fontWeight = FontWeight.SemiBold,
                fontSize = 28.sp
            )
        }
    }
}

@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Maroon)
    ) {
        Text(text, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun SecondaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(text, color = Black, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun CustomButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    height: Dp,
    width: Dp,
    cornerRadius: Dp,
    textColor: Color,
    fontWeight: FontWeight,
    fontSize: TextUnit,
    backgroundColor: Color,
    borderStroke: Dp = 1.dp,
    borderColor: Color = Gray,

    ) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .width(width)
            .height(height),
        shape = RoundedCornerShape(size = cornerRadius),
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor),
        contentPadding = PaddingValues(0.dp),
        border = BorderStroke(borderStroke, borderColor)
    ) {
        Text(
            text, fontWeight = fontWeight, color = textColor,
            fontSize = fontSize, textAlign = TextAlign.Center
        )
    }
}

@Composable
fun BorderLineCustomButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    height: Dp,
    width: Dp,
    cornerRadius: Dp,
    textColor: Color,
    fontWeight: FontWeight,
    fontSize: TextUnit
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .width(width)
            .height(height),
        shape = RoundedCornerShape(size = cornerRadius)
    ) {
        Text(text, color = textColor, fontWeight = fontWeight, fontSize = fontSize)
    }
}

@Composable
fun ScreenHeader(
    title: String,
    onBack: (() -> Unit)? = null,
    action: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }
        }
        Text(
            title,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Normal
        )
        action?.invoke()
    }
}

@Composable
fun VerifiedBadge() {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(SuccessSoft)
            .padding(horizontal = 8.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Verified, null, tint = Success, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(4.dp))
        Text("Admin Verified", color = Success, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ProfilePhoto(
    defaultImage: Int,
    modifier: Modifier = Modifier
) {
    ProfilePhotoContent(
        modifier = modifier,
        imageContent = {
            Image(
                painter = rememberAsyncImagePainter(defaultImage),
                contentDescription = "Profile picture",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
    )
}

@Composable
fun ProfilePhoto(
    uri: Uri,
    modifier: Modifier = Modifier
) {
    ProfilePhotoContent(
        modifier = modifier,
        imageContent = {
            Image(
                painter = rememberAsyncImagePainter(uri),
                contentDescription = "Profile picture",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
    )
}


@Composable
fun ProfileImagePager(
    profilePhotos: List<String?>,
    modifier: Modifier = Modifier
) {
    if (profilePhotos.isEmpty()) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(Color.LightGray),
            contentAlignment = Alignment.Center
        ) {
            Text("No Profile Images")
        }
        return
    }

    val pagerState = rememberPagerState(
        pageCount = { profilePhotos.size }
    )

    Column(
        modifier = modifier.fillMaxWidth()
    ) {

        // Image ViewPager
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        ) { page ->

            SubcomposeAsyncImage(
                model = profilePhotos[page],
                contentDescription = "Profile Image ${page + 1}",
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop,

                loading = {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                },

                error = {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.LightGray),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.profile_image_placholder),
                            contentDescription = "placeholder",
                            contentScale = ContentScale.Crop,
                        )
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Page indicator: 1 / 5
        Text(
            text = "${pagerState.currentPage + 1} / ${profilePhotos.size}",
            modifier = Modifier.align(Alignment.CenterHorizontally),
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Dot indicators
        Row(
            modifier = Modifier.align(Alignment.CenterHorizontally),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            repeat(profilePhotos.size) { index ->

                Box(
                    modifier = Modifier
                        .size(
                            if (pagerState.currentPage == index) 10.dp
                            else 7.dp
                        )
                        .clip(CircleShape)
                        .background(
                            if (pagerState.currentPage == index)
                                Color(0xFF800020)
                            else
                                Color.LightGray
                        )
                )
            }
        }
    }
}


@Composable
fun ProfilePhoto(
    imageUrl: String,
    modifier: Modifier = Modifier
) {
    ProfilePhotoContent(
        modifier = modifier,
        imageContent = {
            AsyncImage(
                model = imageUrl,
                contentDescription = "Profile picture",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
    )
}

@Composable
private fun ProfilePhotoContent(
    modifier: Modifier = Modifier,
    imageContent: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(CircleShape)
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFFFE8DC),
                        Color(0xFFF6C3B0)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        imageContent()
    }
}

@Composable
fun ProfileCard(
    profile: MatchesData,
    onInterest: (String) -> Unit,
    onOpen: () -> Unit,
    viewModel: MatchesViewModel,
) {
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                if (profile.isAdminVerified) {
                    onOpen()
                } else {
                    ToastUtils.error(context = context, message = "Profile is under review")
                }
            },
        shape = RoundedCornerShape(5.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(10.dp)) {
            if (profile.isAdminVerified) {
                NetworkImage(
                    url = profile.profilePhotos.getOrNull(0).orEmpty(),
                    modifier = Modifier.size(75.dp)
                )
            } else {
                BlurredProfileImage(
                    R.drawable.profile_pic,
                    isBlurred = true,
                    modifier = Modifier.size(74.dp)
                )
            }
            Spacer(Modifier.width(10.dp))
            val age = if (profile.dateOfBirth.isNullOrEmpty()) {
                "NA"
            } else {
                calculateAge(profile.dateOfBirth).toString()
            }
            Column(Modifier.weight(1f)) {
                LabelName(
                    labelName = profile.fullName,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Maroon,
                    modifier = Modifier.padding(0.dp)
                )
                LabelName(
                    labelName = "$age yrs",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = TextSecondary,
                    modifier = Modifier.padding(0.dp)
                )
                LabelName(
                    labelName = profile.education ?: NA,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = TextSecondary,
                    modifier = Modifier.padding(0.dp)
                )
                if (profile.isInterested) {
                    LabelName(
                        labelName = "Interest already sent",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.Blue,
                        modifier = Modifier.padding(0.dp)
                    )
                }
                if (profile.isAdminVerified) {
                    LabelName(
                        labelName = "● " + stringResource(id = R.string.verified),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Success,
                        modifier = Modifier.padding(0.dp)
                    )
                } else {
                    LabelName(
                        labelName = "● " + stringResource(id = R.string.profile_under_review),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Warning
                    )
                }
            }
            if (profile.isAdminVerified && !profile.isInterested) {
                Icon(
                    Icons.Default.FavoriteBorder,
                    null, tint = TextSecondary,
                    modifier = Modifier
                        .size(30.dp)
                        .clickable {
                            onInterest(profile.id)
                        },
                )

            }

        }
    }
}

@Composable
fun AdminUserCard(
    profile: PendingApprovalUser,
    onOpen: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onOpen()
            },
        shape = RoundedCornerShape(5.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(10.dp)) {
            NetworkImage(
                url = profile.profilePhotos.getOrNull(0).orEmpty(),
                modifier = Modifier.size(75.dp)
            )
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                LabelName(
                    labelName = profile.fullName,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Maroon,
                    modifier = Modifier.padding(0.dp)
                )
                Spacer(Modifier.height(5.dp))
                LabelName(
                    labelName = profile.gender,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Black,
                    modifier = Modifier.padding(0.dp)
                )
                Spacer(Modifier.height(5.dp))
                LabelName(
                    labelName = profile.city ?: NA,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Black,
                    modifier = Modifier.padding(0.dp)
                )
            }
            Spacer(Modifier.weight(1f))
            AdminUserStatusContent(
                profile = profile
            )
        }
    }
}

@Composable
fun AdminUserStatusContent(
    profile: PendingApprovalUser
) {
    when (profile.status) {
        "PENDING_APPROVAL" -> {
            AdminStatusText(
                text = stringResource(R.string.pending),
                color = Warning
            )
        }

        "APPROVED" -> {
            AdminStatusText(
                text = stringResource(R.string.approved),
                color = Success
            )
        }

        "REJECTED" -> {

            AdminStatusText(
                text = stringResource(R.string.rejected),
                color = Red
            )
        }
        else -> {
            AdminStatusText(
                text = stringResource(R.string.blocked),
                color = Red
            )
        }

    }
}

@Composable
fun AdminMembershipCard(
    profile: AddMembershipPlanData,
    onEdit: (String) -> Unit,
    onDelete: (String) -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {

            },
        shape = RoundedCornerShape(5.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(10.dp)) {
            Column(Modifier.weight(0.6f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
//                    LabelName(
//                        labelName = "Plan Name:",
//                        fontSize = 14.sp,
//                        fontWeight = FontWeight.SemiBold,
//                        color = TextSecondary,
//                    )
//                    Spacer(Modifier.width(5.dp))
                    LabelName(
                        labelName = profile.name,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Black,
                    )
                }

                Spacer(Modifier.height(10.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
//                    LabelName(
//                        labelName = "Duration:",
//                        fontSize = 14.sp,
//                        fontWeight = FontWeight.SemiBold,
//                        color = TextSecondary,
//                    )
//                    Spacer(Modifier.width(5.dp))
                    LabelName(
                        labelName = "${profile.durationDays} days",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Black,
                    )
                }
                Spacer(Modifier.height(10.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
//                    LabelName(
//                        labelName = "Price:",
//                        fontSize = 14.sp,
//                        fontWeight = FontWeight.SemiBold,
//                        color = TextSecondary,
//                    )
//                    Spacer(Modifier.width(5.dp))
                    val price = formatPaiseToRupees(profile.priceMinorUnits.toLong())
                    LabelName(
                        labelName = price,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Black,
                    )
                }
                Spacer(Modifier.height(10.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
//                    LabelName(
//                        labelName = "Status:",
//                        fontSize = 14.sp,
//                        fontWeight = FontWeight.SemiBold,
//                        color = TextSecondary,
//                    )
//                    Spacer(Modifier.width(5.dp))
                    LabelName(
                        labelName = if (profile.isActive) stringResource(id = R.string.active) else stringResource(id = R.string.in_active),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (profile.isActive) Success else Red,
                    )
                }
            }
            Spacer(Modifier.weight(0.4f))
            Column {
                CustomButton(
                    text = stringResource(id = R.string.edit),
                    onClick = {
                        onEdit(profile.id)
                    },
                    modifier = Modifier,
                    height = 40.dp,
                    width = 80.dp,
                    cornerRadius = 20.dp,
                    textColor = Black,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    backgroundColor = White
                )

                Spacer(
                    Modifier.height(10.dp)
                )

                CustomButton(
                    text = stringResource(id = R.string.in_active),
                    onClick = {
                        if (profile.isActive) {
                            onDelete(profile.id)
                        }
                    },
                    modifier = Modifier,
                    height = 40.dp,
                    width = 85.dp,
                    cornerRadius = 20.dp,
                    textColor = White,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    backgroundColor = if (profile.isActive) Red else Gray
                )
            }

        }
    }
}


@Composable
fun EnquiryCard(
    enquiry: EnquiryItem,
    onOpen: () -> Unit,
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onOpen()
            },
        shape = RoundedCornerShape(5.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(10.dp)) {

            Column(Modifier.weight(0.8f)) {
                LabelName(
                    labelName = enquiry.fullName ?: NA,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Maroon,
                    modifier = Modifier.padding(0.dp)
                )
                Spacer(modifier = Modifier.height(5.dp))
                LabelName(
                    labelName = enquiry.subject ?: NA,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Black,
                    modifier = Modifier.padding(0.dp)
                )
                Spacer(modifier = Modifier.height(5.dp))

                LabelName(
                    labelName = enquiry.status,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (enquiry.status == "NEW") Warning else Red,
                    modifier = Modifier.padding(0.dp)
                )
            }

            Icon(
                Icons.Default.KeyboardArrowRight,
                null, tint = TextSecondary,
                modifier = Modifier
                    .weight(0.2f)
            )

        }
    }
}

fun formatPaiseToRupees(paise: Long): String {
    return NumberFormat.getCurrencyInstance(
        Locale("en", "IN")
    ).format(paise / 100.0)
}

@Composable
fun InterestCard(
    interest: UserInterestsData,
    selectedTab: InterestTab,
    onOpen: () -> Unit,
    onDelete: (String) -> Unit,
    viewModel: UserInterestsViewModel
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onOpen() },
        shape = RoundedCornerShape(5.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(5.dp)) {
            NetworkImage(
                url = interest.party.profilePhotos.getOrNull(0).orEmpty(),
                modifier = Modifier.size(75.dp)
            )
            Spacer(Modifier.width(10.dp))
            val age = if (interest.party.dateOfBirth.isNullOrEmpty()) {
                "NA"
            } else {
                calculateAge(interest.party.dateOfBirth).toString()
            }
            Column(Modifier.weight(1f)) {
                LabelName(
                    labelName = interest.party.fullName ?: NA,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Maroon,
                    modifier = Modifier.padding(0.dp)
                )
                LabelName(
                    labelName = "$age yrs",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = TextSecondary,
                    modifier = Modifier.padding(0.dp)
                )
                LabelName(
                    labelName = interest.party.profession ?: NA,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = TextSecondary,
                    modifier = Modifier.padding(0.dp)
                )
                if (interest.party.isAdminVerified) {
                    LabelName(
                        labelName = "● " + stringResource(id = R.string.verified),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Success,
                        modifier = Modifier.padding(0.dp)
                    )
                } else {
                    LabelName(
                        labelName = "● " + stringResource(id = R.string.profile_under_review),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Warning
                    )
                }


            }
            Spacer(modifier = Modifier.size(20.dp))
            Column {
                InterestStatusContent(
                    selectedTab,
                    interest = interest,
                    viewModel = viewModel
                )

                if (interest.status == "PENDING" && selectedTab == InterestTab.SENT) {
                    Icon(
                        Icons.Default.Favorite,
                        null, tint = Maroon,
                        modifier = Modifier
                            .size(30.dp)
                            .clickable {
                                onDelete(interest.id)
                            },
                    )
                }
            }
        }
    }
}

@Composable
fun InterestStatusContent(
    selectedTab: InterestTab,
    interest: UserInterestsData,
    viewModel: UserInterestsViewModel
) {

    val context = LocalContext.current
    val uiStateAcceptInterest by viewModel.uiStateAcceptInterest.collectAsStateWithLifecycle()
    val uiStateRejectInterest by viewModel.uiStateRejectInterest.collectAsStateWithLifecycle()
    var isLoading by remember {
        mutableStateOf(false)
    }

    val isPaidUser = remember {
        viewModel.isPaidUser()
    }

    when (interest.status) {
        "PENDING" -> {
            if (selectedTab == InterestTab.RECEIVED) {
                Column {
                    CustomButton(
                        text = stringResource(R.string.accept),
                        onClick = {
                            if (isPaidUser) {
                                viewModel.acceptReceivedInterest(interest.id)
                            } else {
                                ToastUtils.error(
                                    context = context,
                                    message = "Please upgrade your plan to access this feature"
                                )
                            }
                        },
                        modifier = Modifier,
                        height = 40.dp,
                        width = 80.dp,
                        cornerRadius = 20.dp,
                        textColor = White,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        backgroundColor = Success
                    )

                    Spacer(
                        Modifier.height(10.dp)
                    )

                    CustomButton(
                        text = stringResource(R.string.reject),
                        onClick = {
                            if (isPaidUser) {
                                viewModel.rejectReceivedInterest(interest.id)
                            } else {
                                ToastUtils.error(
                                    context = context,
                                    message = "Please upgrade your plan to access this feature"
                                )
                            }
                        },
                        modifier = Modifier,
                        height = 40.dp,
                        width = 85.dp,
                        cornerRadius = 20.dp,
                        textColor = White,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        backgroundColor = Red
                    )
                }

            } else {
                if (selectedTab == InterestTab.MATCH_FIXED) {
                    StatusText(
                        text = stringResource(id = R.string.payment_pending),
                        color = Warning
                    )
                } else {
                    // SENT + PENDING
                    StatusText(
                        text = stringResource(id = R.string.pending),
                        color = Warning
                    )
                }
            }
        }

        "ACCEPTED" -> {

            StatusText(
                text = stringResource(R.string.accepted),
                color = Success
            )
        }

        "REJECTED" -> {

            StatusText(
                text = stringResource(R.string.rejected),
                color = Red
            )
        }

        "DONE" -> {

            StatusText(
                text = stringResource(R.string.payment_completed),
                color = Success
            )
        }
    }

    when (val state = uiStateAcceptInterest) {

        is UserInterestsAcceptRejectUIState.Loading -> {
            isLoading = true
        }

        is UserInterestsAcceptRejectUIState.Success -> {
            isLoading = false
            viewModel.getReceivedInterests()
        }

        is UserInterestsAcceptRejectUIState.Error -> {
            isLoading = false
            ToastUtils.error(context, state.message)
        }

        else -> {
            isLoading = false
        }
    }

    when (val state = uiStateRejectInterest) {

        is UserInterestsAcceptRejectUIState.Loading -> {
            isLoading = true
        }

        is UserInterestsAcceptRejectUIState.Success -> {
            isLoading = false
            viewModel.getReceivedInterests()
        }

        is UserInterestsAcceptRejectUIState.Error -> {
            isLoading = false
            ToastUtils.error(context, state.message)
        }

        else -> {
            isLoading = false
        }
    }

    LoadingDialog(isLoading = isLoading)
}


@Composable
fun AdminInterestCard(
    interest: AdminInterestsData,
    onOpen: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onOpen() },
        shape = RoundedCornerShape(5.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(5.dp)) {
            NetworkImage(
                url = interest.sender?.profilePhotos?.getOrNull(0).orEmpty(),
                modifier = Modifier.size(75.dp)
            )
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                LabelName(
                    labelName = interest.sender?.fullName ?: NA,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Maroon,
                    modifier = Modifier.padding(0.dp)
                )
                val age = if (interest.sender?.dateOfBirth.isNullOrEmpty()) {
                    "NA"
                } else {
                    calculateAge(interest.sender.dateOfBirth).toString()
                }
                LabelName(
                    labelName = "$age yrs",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Black,
                    modifier = Modifier.padding(0.dp)
                )
                LabelName(
                    labelName = interest.sender?.education ?: NA,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Black,
                    modifier = Modifier.padding(0.dp)
                )

            }
            Spacer(modifier = Modifier.size(20.dp))
            AdminInterestStatusContent(
                interest = interest
            )
        }
    }
}

@Composable
fun AdminInterestStatusContent(
    interest: AdminInterestsData
) {
    when (interest.status) {
        "PENDING" -> {
            AdminStatusText(
                text = stringResource(id = R.string.pending),
                color = Warning
            )
        }

        "ACCEPTED" -> {
            AdminStatusText(
                text =  if(interest.isMatchFixed) stringResource(R.string.approved) else stringResource(R.string.accepted),
                color = if(interest.isMatchFixed) Success else Color.Blue
            )
        }

        "CANCELLED" -> {
            AdminStatusText(
                text = stringResource(R.string.rejected),
                color = Red
            )
        }


    }
}

@Composable
fun StatusText(
    text: String,
    color: Color
) {
    LabelName(
        labelName = text,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        color = color,
        modifier = Modifier.padding(end = 5.dp)
    )
}

@Composable
fun AdminStatusText(
    text: String,
    color: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        LabelName(
            labelName = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = color,
            modifier = Modifier.padding(end = 5.dp)
        )
        Spacer(Modifier.width(5.dp))
        Icon(
            imageVector = Icons.Default.KeyboardArrowRight,
            contentDescription = null, tint = TextSecondary,
        )
    }

}

@Composable
fun PlayButton(
) {
    Box(
        modifier = Modifier
            .size(58.dp)
            .clip(CircleShape)
            .background(Color.Black.copy(alpha = 0.72f)),
        contentAlignment = Alignment.Center
    ) {
        Icon(Icons.Default.PlayArrow, null, tint = Color.White, modifier = Modifier.size(34.dp))
    }
}

@Composable
fun ProfileInfoRow(
    label: String,
    value: String,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        LabelName(
            labelName = label,
            fontSize = 14.sp,
            color = TextSecondary,
            modifier = Modifier.weight(0.4f)
        )

        LabelName(
            labelName = value,
            fontSize = 16.sp,
            color = Black,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.weight(0.6f)
        )

    }
}

@Composable
fun DividerLine() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(color = Gray)
    )
}

@Composable
fun VerticalDivider() {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(15.dp)
            .background(color = Maroon)
    )
}

@Composable
fun LabelName(
    modifier: Modifier = Modifier,
    labelName: String,
    fontSize: TextUnit = 14.sp,
    fontWeight: FontWeight = FontWeight.Normal,
    color: Color = Maroon,
    textDecoration: TextDecoration = TextDecoration.None,
    textAlign: TextAlign = TextAlign.Start,
) {
    Text(
        text = labelName,
        fontSize = fontSize,
        color = color,
        fontWeight = fontWeight,
        modifier = modifier,
        textDecoration = textDecoration,
        textAlign = textAlign,
        maxLines = 2
    )
}

@Composable
fun BlurredProfileImage(
    imageRes: Int,
    isBlurred: Boolean,
    modifier: Modifier = Modifier
) {
    // Determine blur radius based on the toggle state
    val blurRadius = if (isBlurred) 16.dp else 0.dp

    Image(
        painter = painterResource(id = imageRes),
        contentDescription = "Profile Image",
        contentScale = ContentScale.Crop, // Ensures the profile image fills the circle properly
        modifier = modifier
            .size(120.dp)
            .clip(CircleShape) // Standard circular profile shape
            .blur(
                radius = blurRadius,
                // Bounding the blur to the circle shape prevents it from leaking out as a square blur
                edgeTreatment = BlurredEdgeTreatment(CircleShape)
            )
    )
}

@Composable
fun NetworkImage(
    url: String,
    modifier: Modifier = Modifier
) {
    SubcomposeAsyncImage(
        model = url,
        contentDescription = "Network image",
        contentScale = ContentScale.Crop,
        modifier = modifier
            .clip(CircleShape),
        loading = {
            CircularProgressIndicator()
        },
        error = {
            Image(
                painter = painterResource(id = R.drawable.profile_image_placholder),
                contentDescription = "placeholder",
                contentScale = ContentScale.Crop,
                modifier = modifier
                    .clip(CircleShape)
            )

        }
    )
}

@Composable
fun LoadingView() {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            CircularProgressIndicator()
            Spacer(Modifier.height(20.dp))
            Text(
                text = "Please wait...",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Composable
fun LoadingDialog(
    message: String = "Loading, please wait...",
    isLoading: Boolean = true
) {
    if (isLoading) {
        Dialog(
            onDismissRequest = { },
            properties = DialogProperties(
                dismissOnBackPress = false,
                dismissOnClickOutside = false,
                usePlatformDefaultWidth = true
            )
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                shape = RoundedCornerShape(20.dp),
                color = Color.White,
                shadowElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier.padding(
                        horizontal = 24.dp,
                        vertical = 28.dp
                    ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(44.dp),
                        color = Color(0xFF6750A4),
                        strokeWidth = 4.dp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Please wait",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF222222)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = message,
                        fontSize = 14.sp,
                        color = Color(0xFF777777),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun ErrorView(
    message: String,
    onRetry: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = message
        )

        Button(
            onClick = onRetry,
            modifier = Modifier.padding(top = 16.dp)
        ) {

            Text(
                text = "Retry"
            )
        }
    }
}

fun calculateAge(dateOfBirth: String): Int {
    val dob = LocalDate.parse(dateOfBirth) // yyyy-MM-dd
    val today = LocalDate.now()

    return Period.between(dob, today).years
}

fun isInternetAvailable(context: Context): Boolean {
    val connectivityManager =
        context.getSystemService(
            Context.CONNECTIVITY_SERVICE
        ) as ConnectivityManager

    val network = connectivityManager.activeNetwork
        ?: return false

    val capabilities =
        connectivityManager.getNetworkCapabilities(network)
            ?: return false

    return capabilities.hasCapability(
        NetworkCapabilities.NET_CAPABILITY_INTERNET
    ) && capabilities.hasCapability(
        NetworkCapabilities.NET_CAPABILITY_VALIDATED
    )
}

fun formatMembershipDate(date: String): String {

    return try {
        val instant = Instant.parse(date)

        val formatter = DateTimeFormatter.ofPattern(
            "dd MMM yyyy",
            Locale.ENGLISH
        )

        instant.atZone(ZoneId.systemDefault())
            .format(formatter)

    } catch (e: Exception) {
        ""
    }
}

fun isExpired(expiryDate: String): Boolean {
    return try {
        val expiry = Instant.parse(expiryDate)
        val current = Instant.now()

        !expiry.isAfter(current)
    } catch (e: Exception) {
        false
    }
}


@Composable
fun GenderSelection(
    selectedGender: Gender?,
    onGenderSelected: (Gender) -> Unit
) {
    Column {

        Text(
            text = "Gender",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Gender.entries.forEach { gender ->

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = selectedGender == gender,
                        onClick = {
                            onGenderSelected(gender)
                        },
                        role = Role.RadioButton
                    )
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                RadioButton(
                    selected = selectedGender == gender,
                    onClick = {
                        onGenderSelected(gender)
                    }
                )

                Spacer(
                    modifier = Modifier.width(8.dp)
                )

                Text(
                    text = gender.genderName,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}

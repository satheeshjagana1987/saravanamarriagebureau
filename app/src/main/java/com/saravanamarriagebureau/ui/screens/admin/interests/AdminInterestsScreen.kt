package com.saravanamarriagebureau.ui.screens.admin.interests

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.saravanamarriagebureau.R
import com.saravanamarriagebureau.data.model.AdminInterestsData
import com.saravanamarriagebureau.ui.components.AdminInterestCard
import com.saravanamarriagebureau.ui.components.CustomButton
import com.saravanamarriagebureau.ui.components.LoadingDialog
import com.saravanamarriagebureau.ui.theme.Black
import com.saravanamarriagebureau.ui.theme.Cream
import com.saravanamarriagebureau.ui.theme.Maroon
import com.saravanamarriagebureau.ui.theme.White
import com.saravanamarriagebureau.util.ToastUtils

@Composable
fun AdminInterestsScreen(
    onInterestItemClick: (AdminInterestsData) -> Unit,
    viewModel: AdminInterestsViewModel = hiltViewModel()
) {

    var selectedTab by remember {
        mutableStateOf("PENDING")
    }

    val context = LocalContext.current
    var isLoading by remember {
        mutableStateOf(false)
    }

    var pendingData by remember {
        mutableStateOf<List<AdminInterestsData>>(emptyList())
    }

    var acceptedData by remember {
        mutableStateOf<List<AdminInterestsData>>(emptyList())
    }

    var matchFixedData by remember {
        mutableStateOf<List<AdminInterestsData>>(emptyList())
    }

    var matchRejectedData by remember {
        mutableStateOf<List<AdminInterestsData>>(emptyList())
    }

    var pendingCount by remember {
        mutableStateOf("0")
    }

    var acceptedCount by remember {
        mutableStateOf("0")
    }

    var matchCount by remember {
        mutableStateOf("0")
    }

    var matchRejectedCount by remember {
        mutableStateOf("0")
    }

    val uiStateAdminPendingInterests by viewModel.uiStateAdminPendingInterests.collectAsStateWithLifecycle()
    val uiStateAdminAcceptedInterests by viewModel.uiStateAdminAcceptedInterests.collectAsStateWithLifecycle()
    val uiStateAdminRejectedInterests by viewModel.uiStateAdminRejectedInterests.collectAsStateWithLifecycle()

    val displayedInterests = when (selectedTab) {
        "PENDING" -> pendingData
        "ACCEPTED" -> acceptedData
        "MATCH" -> matchFixedData
        "REJECTED" -> matchRejectedData
        else -> pendingData
    }

    LaunchedEffect(Unit) {
        viewModel.getAdminPendingInterests()
        viewModel.getAdminAcceptedInterests()
        viewModel.getAdminRejectedInterests()
    }

    LoadingDialog(isLoading = isLoading)

    LaunchedEffect(uiStateAdminPendingInterests){
        when (val state = uiStateAdminPendingInterests) {

            is AdminInterestsUIState.Loading -> {
                isLoading = true
            }

            is AdminInterestsUIState.Success -> {
                isLoading = false
                pendingData = state.data
                pendingCount = state.data.size.toString()
            }

            is AdminInterestsUIState.Error -> {
                isLoading = false
                ToastUtils.error(context, state.message)
            }

            else -> {
                isLoading = false
            }
        }
    }

    LaunchedEffect(uiStateAdminAcceptedInterests) {

        when (val state = uiStateAdminAcceptedInterests) {

            is AdminInterestsUIState.Loading -> {
//                isLoading = true
            }

            is AdminInterestsUIState.Success -> {
                isLoading = false
                acceptedData = state.data
                matchFixedData = state.data
                acceptedData = acceptedData.filter {
                    it.status == "ACCEPTED" && !it.isMatchFixed
                }
                acceptedCount = acceptedData.size.toString()
                matchFixedData = matchFixedData.filter {
                    (it.status == "ACCEPTED" && it.isMatchFixed)
                }
                matchCount = matchFixedData.size.toString()
            }

            is AdminInterestsUIState.Error -> {
                isLoading = false
                ToastUtils.error(context, state.message)
            }

            else -> {
                isLoading = false
            }
        }
    }

    LaunchedEffect(uiStateAdminRejectedInterests) {

        when (val state = uiStateAdminRejectedInterests) {

            is AdminInterestsUIState.Loading -> {
//                isLoading = true
            }

            is AdminInterestsUIState.Success -> {
                isLoading = false
                matchRejectedData = state.data
                matchRejectedCount = state.data.size.toString()
            }

            is AdminInterestsUIState.Error -> {
                isLoading = false
                ToastUtils.error(context, state.message)
            }

            else -> {
                isLoading = false
            }
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(Cream),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(Modifier.padding(all = 16.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                InterestTabButton(
                    text = stringResource(id = R.string.pending),
                    count = pendingCount,
                    selected = selectedTab == "PENDING",
                    onClick = {
                        if (selectedTab == "PENDING") return@InterestTabButton
                        selectedTab = "PENDING"
                        viewModel.getAdminPendingInterests()
                    },
                    modifier = Modifier.weight(1f)
                )

                InterestTabButton(
                    text = stringResource(id = R.string.accepted),
                    count = acceptedCount,
                    selected = selectedTab == "ACCEPTED",
                    onClick = {
                        if (selectedTab == "ACCEPTED") return@InterestTabButton
                        selectedTab = "ACCEPTED"
                        viewModel.getAdminAcceptedInterests()
                    },
                    modifier = Modifier.weight(1f)
                )

                InterestTabButton(
                    text = stringResource(id = R.string.match),
                    count = matchCount,
                    selected = selectedTab == "MATCH",
                    onClick = {
                        if (selectedTab == "MATCH") return@InterestTabButton
                        selectedTab = "MATCH"
                        viewModel.getAdminAcceptedInterests()
                    },
                    modifier = Modifier.weight(1f)
                )
                InterestTabButton(
                    text = stringResource(id = R.string.rejected),
                    count = matchCount,
                    selected = selectedTab == "REJECTED",
                    onClick = {
                        if (selectedTab == "REJECTED") return@InterestTabButton
                        selectedTab = "REJECTED"
                        viewModel.getAdminRejectedInterests()
                    },
                    modifier = Modifier.weight(1f)
                )
            }
            LazyColumn(
                modifier = Modifier
                    .padding(vertical = 16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                if (displayedInterests.isEmpty()) {
                    item {
                        Text(
                            text = "No interests found",
                            modifier = Modifier.padding(16.dp),
                            color = Black,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    items(
                        items = displayedInterests,
                        key = { interest -> interest.id }
                    ) { interest ->
                        AdminInterestCard(
                            interest,
                            onOpen = { onInterestItemClick(interest) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun InterestTabButton(
    text: String,
    count:String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    CustomButton(
        text = "$text  $count",
        onClick = onClick,
        modifier = modifier,
        height = 40.dp,
        width = 0.dp,
        cornerRadius = 5.dp,

        textColor = if (selected) White else Black,

        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,

        backgroundColor = if (selected) Maroon else White,

        borderColor = if (selected) Maroon else Black,

        borderStroke = 0.2.dp
    )
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
fun AdminInterestsScreenPreview() {
    AdminInterestsScreen(onInterestItemClick = {})
}
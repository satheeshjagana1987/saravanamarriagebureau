package com.saravanamarriagebureau.ui.screens.interests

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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.saravanamarriagebureau.R
import com.saravanamarriagebureau.data.enums.InterestTab
import com.saravanamarriagebureau.data.model.UserInterestsData
import com.saravanamarriagebureau.ui.components.CustomButton
import com.saravanamarriagebureau.ui.components.InterestCard
import com.saravanamarriagebureau.ui.components.LoadingDialog
import com.saravanamarriagebureau.ui.theme.Black
import com.saravanamarriagebureau.ui.theme.Cream
import com.saravanamarriagebureau.ui.theme.Maroon
import com.saravanamarriagebureau.ui.theme.White
import com.saravanamarriagebureau.util.ToastUtils

@Composable
fun InterestsScreen(
    onInterestItemClick: (String, Boolean) -> Unit,
    viewModel: UserInterestsViewModel = hiltViewModel()
) {

    val context = LocalContext.current
    var selectedTab by remember {
        mutableStateOf(InterestTab.RECEIVED)
    }

    var receivedInterests by remember {
        mutableStateOf<List<UserInterestsData>>(emptyList())
    }

    var sentInterests by remember {
        mutableStateOf<List<UserInterestsData>>(emptyList())
    }

    var mutualInterests by remember {
        mutableStateOf<List<UserInterestsData>>(emptyList())
    }


    val displayedInterests = when (selectedTab) {
        InterestTab.RECEIVED -> receivedInterests
        InterestTab.SENT -> sentInterests
        InterestTab.MATCH_FIXED -> mutualInterests
    }

    var isLoading by remember {
        mutableStateOf(false)
    }

    var receivedCount by remember {
        mutableStateOf("0")
    }

    var sentCount by remember {
        mutableStateOf("0")
    }

    val uiStateReceived by viewModel.uiStateReceived.collectAsStateWithLifecycle()
    val uiStateSentInterest by viewModel.uiStateSentInterest.collectAsStateWithLifecycle()

    val uiStateDeleteInterest by
    viewModel.uiStateDeleteInterest.collectAsStateWithLifecycle()

    var deletingInterestId by remember {
        mutableStateOf<String?>(null)
    }

    LaunchedEffect(Unit) {
        viewModel.getReceivedInterests()
        viewModel.getSentInterests()
    }

    LaunchedEffect(uiStateDeleteInterest) {
        when (val state = uiStateDeleteInterest) {

            is SendInterestsUIState.Success -> {
                // Remove the deleted item immediately.
                deletingInterestId?.let { deletedId ->
                    sentInterests = sentInterests.filterNot {
                        it.id == deletedId
                    }
                }

                ToastUtils.success(
                    context = context,
                    message = state.message ?: "Interest removed successfully"
                )

                deletingInterestId = null
                viewModel.resetDeleteInterestState()

                // Refresh from the server to keep the list synchronized.
                viewModel.getSentInterests()
            }

            is SendInterestsUIState.Error -> {
                ToastUtils.error(context, state.message)

                deletingInterestId = null
                viewModel.resetDeleteInterestState()
            }

            else -> Unit
        }
    }

    LoadingDialog(isLoading = isLoading)

    Column(
        Modifier
            .fillMaxSize()
            .background(Cream),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(Modifier.padding(horizontal = 16.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                InterestTabButton(
                    text = stringResource(id = R.string.received),
                    count = receivedCount,
                    selected = selectedTab == InterestTab.RECEIVED,
                    onClick = {
                        if (selectedTab == InterestTab.RECEIVED) return@InterestTabButton
                        selectedTab = InterestTab.RECEIVED
                        viewModel.getReceivedInterests()
                    },
                    modifier = Modifier.weight(1f)
                )

                InterestTabButton(
                    text = stringResource(id = R.string.sent),
                    count = sentCount,
                    selected = selectedTab == InterestTab.SENT,
                    onClick = {
                        if (selectedTab == InterestTab.SENT) return@InterestTabButton
                        selectedTab = InterestTab.SENT
                        viewModel.getSentInterests()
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
                        InterestCard(
                            interest = interest,
                            selectedTab = selectedTab,
                            onOpen = {
                                if (selectedTab == InterestTab.RECEIVED) {
                                    onInterestItemClick(
                                        interest.senderProfileId,
                                        interest.isMatchFixed
                                    )
                                } else {
                                    onInterestItemClick(
                                        interest.receiverProfileId,
                                        interest.isMatchFixed
                                    )
                                }
                            },
                            onDelete = { interestId ->
                                deletingInterestId = interestId
                                viewModel.deleteInterest(interestId)
                            },
                            viewModel = viewModel
                        )
                    }
                }
            }
        }
        LaunchedEffect(uiStateReceived) {
            when (val state = uiStateReceived) {

                is UserInterestsUIState.Loading -> {
                    isLoading = true
                }

                is UserInterestsUIState.Success -> {
                    isLoading = false
                    receivedInterests = state.data
                    receivedCount = state.data.size.toString()
                }

                is UserInterestsUIState.Error -> {
                    isLoading = false
                    ToastUtils.error(context, state.message)
                }

                else -> {
                    isLoading = false
                }
            }
        }
        LaunchedEffect(uiStateSentInterest) {
            when (val state = uiStateSentInterest) {

                is UserInterestsUIState.Loading -> {
//                    isLoading = true
                }

                is UserInterestsUIState.Success -> {
                    isLoading = false
                    sentInterests = state.data
                    sentInterests = sentInterests.filterNot {
                        it.status == "CANCELLED"
                    }
                    sentCount = sentInterests.size.toString()
                }

                is UserInterestsUIState.Error -> {
                    isLoading = false
                    ToastUtils.error(context, state.message)
                }

                else -> {
                    isLoading = false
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
        text = "$text $count",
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

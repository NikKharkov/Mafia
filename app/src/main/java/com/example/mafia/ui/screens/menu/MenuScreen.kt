package com.example.mafia.ui.screens.menu

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.mafia.R
import com.example.mafia.data.remote.dto.friends.Friend
import com.example.mafia.data.remote.dto.friends.FriendRequest
import com.example.mafia.domain.models.RoleUiModel
import com.example.mafia.domain.models.User
import com.example.mafia.ui.screens.friends.FriendsPanel
import com.example.mafia.ui.screens.friends.FriendsViewModel
import com.example.mafia.ui.screens.friends.PrivateChatPanel
import com.example.mafia.ui.screens.menu.components.AddFriendDialog
import com.example.mafia.ui.screens.menu.components.BottomBar
import com.example.mafia.ui.screens.menu.components.BottomTab
import com.example.mafia.ui.screens.menu.components.MenuTopBar
import com.example.mafia.ui.screens.menu.components.RoleImageCarousel
import com.example.mafia.ui.screens.shop.ShopScreen
import com.example.mafia.ui.shared.Wallpapers
import com.example.mafia.util.MultiDevicePreview

@Composable
fun MenuScreen(
    onTabClick: (BottomTab) -> Unit,
    onCloseAppClick: () -> Unit,
    menuViewModel: MenuViewModel = hiltViewModel(),
    friendsViewModel: FriendsViewModel
) {
    val user by menuViewModel.user.collectAsState()
    val roles by menuViewModel.roles.collectAsState()
    val coins by menuViewModel.coinsBalance.collectAsState()
    val currentImageIndex by menuViewModel.currentImageIndex.collectAsState()
    val onlineCount by menuViewModel.onlineCount.collectAsState()
    val friends by friendsViewModel.friends.collectAsState()
    val friendRequests by friendsViewModel.friendRequests.collectAsState()

    var isFriendsPanelOpen by remember { mutableStateOf(false) }
    var isPrivateChatOpen by remember { mutableStateOf(false) }
    var isShopOpen by remember { mutableStateOf(false) }
    var selectedChatId by remember { mutableIntStateOf(-1) }
    var showAddFriendDialog by remember { mutableStateOf(false) }

    MenuScreenComponents(
        user = user,
        roles = roles,
        coins = coins,
        currentImageIndex = currentImageIndex,
        onlineCount = onlineCount,
        selectedChatId = selectedChatId,
        onTabClick = onTabClick,
        isFriendsPanelOpen = isFriendsPanelOpen,
        isPrivateChatOpen = isPrivateChatOpen,
        isShopOpen = isShopOpen,
        showAddFriendDialog = showAddFriendDialog,
        friends = friends,
        friendRequests = friendRequests,
        onAddFriendClick = { showAddFriendDialog = true },
        onDismissAddFriendDialog = { showAddFriendDialog = false },
        onFriendsPanelCloseClick = { isFriendsPanelOpen = false },
        onShopCloseClick = { isShopOpen = false },
        onDialogOpen = { tab ->
            when (tab) {
                BottomTab.FRIENDS -> {
                    isFriendsPanelOpen = !isFriendsPanelOpen
                }

                BottomTab.SHOP -> {
                    isShopOpen = !isShopOpen
                }
                else -> {}
            }
        },
        onFriendClick = { friendId ->
            selectedChatId = friendId
            isFriendsPanelOpen = false
            isPrivateChatOpen = true
        },
        onPrivateChatCloseClick = {
            isPrivateChatOpen = false
            selectedChatId = -1
            isFriendsPanelOpen = true
        },
        onCloseAppClick = onCloseAppClick,
        onPreviousClick = { menuViewModel.previousImage() },
        onNextClick = { menuViewModel.nextImage() },
        onSendClick = { username -> friendsViewModel.sendFriendRequest(username) },
        onRequestAccept = { requestId -> friendsViewModel.acceptFriendRequest(requestId) },
        onRequestDecline = { requestId -> friendsViewModel.declineFriendRequest(requestId) }
    )
}

@Composable
private fun MenuScreenComponents(
    user: User,
    roles: List<RoleUiModel>,
    coins: Int,
    currentImageIndex: Int,
    onlineCount: Int,
    selectedChatId: Int,
    isFriendsPanelOpen: Boolean,
    isPrivateChatOpen: Boolean,
    isShopOpen: Boolean,
    showAddFriendDialog: Boolean,
    friends: List<Friend>,
    friendRequests: List<FriendRequest>,
    onAddFriendClick: () -> Unit,
    onFriendClick: (Int) -> Unit,
    onDismissAddFriendDialog: () -> Unit,
    onTabClick: (BottomTab) -> Unit,
    onFriendsPanelCloseClick: () -> Unit,
    onPrivateChatCloseClick: () -> Unit,
    onShopCloseClick: () -> Unit,
    onDialogOpen: (BottomTab) -> Unit,
    onCloseAppClick: () -> Unit,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    onSendClick: (String) -> Unit,
    onRequestAccept: (Int) -> Unit,
    onRequestDecline: (Int) -> Unit
) {
    Wallpapers(backgroundImage = painterResource(R.drawable.menu_background))

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            bottomBar = {
                BottomBar(
                    modifier = Modifier.padding(bottom = 8.dp),
                    onTabClick = onTabClick,
                    onDialogOpen = onDialogOpen
                )
            },
            topBar = {
                MenuTopBar(
                    nickname = user.login,
                    peopleOnline = onlineCount,
                    coins = coins,
                    onCloseClick = onCloseAppClick
                )
            },
            containerColor = Color.Transparent,
            modifier = Modifier.padding(horizontal = 32.dp, vertical = 8.dp)
        ) { paddingValues ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                RoleImageCarousel(
                    roles = roles,
                    currentIndex = currentImageIndex,
                    onPreviousClick = onPreviousClick,
                    onNextClick = onNextClick
                )
            }
        }

        AnimatedVisibility(
            visible = isFriendsPanelOpen,
            enter = slideInHorizontally(
                initialOffsetX = { it },
                animationSpec = tween(500)
            ) + fadeIn(tween(500)),
            exit = slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(500)
            ) + fadeOut(tween(500)),
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .fillMaxWidth(0.33f)
        ) {
            FriendsPanel(
                onCloseClick = onFriendsPanelCloseClick,
                onAddClick = onAddFriendClick,
                onFriendClick = onFriendClick,
                onRequestAccept = onRequestAccept,
                onRequestDecline = onRequestDecline,
                friends = friends,
                friendRequests = friendRequests
            )
        }

        AnimatedVisibility(
            visible = isPrivateChatOpen,
            enter = slideInHorizontally(
                initialOffsetX = { it },
                animationSpec = tween(500)
            ) + fadeIn(tween(500)),
            exit = slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(500)
            ) + fadeOut(tween(500)),
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .fillMaxWidth(0.33f)
        ) {
            PrivateChatPanel(
                chatId = selectedChatId,
                onCloseClick = onPrivateChatCloseClick
            )
        }

        AnimatedVisibility(
            visible = isShopOpen,
            enter = slideInVertically(
                initialOffsetY = { -it },
                animationSpec = tween(300)
            ),
            exit = slideOutVertically(
                targetOffsetY = { -it },
                animationSpec = tween(300)
            ),
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.Black.copy(alpha = 0.9f))
        ) {
            ShopScreen(onCloseClick = onShopCloseClick)
        }
    }

    if (showAddFriendDialog) {
        AddFriendDialog(
            onSendClick = { username ->
                onSendClick(username)
                onDismissAddFriendDialog()
            },
            onDismiss = onDismissAddFriendDialog
        )
    }
}


@MultiDevicePreview
@Composable
private fun MenuScreenPreview() {
    MenuScreenComponents(
        user = User(login = "User"),
        roles = emptyList(),
        coins = 0,
        currentImageIndex = 0,
        onlineCount = 999,
        isFriendsPanelOpen = false,
        showAddFriendDialog = false,
        isShopOpen = true,
        onAddFriendClick = {},
        friends = emptyList(),
        friendRequests = emptyList(),
        onDismissAddFriendDialog = {},
        onTabClick = {},
        onFriendsPanelCloseClick = {},
        onDialogOpen = {},
        onCloseAppClick = {},
        onPreviousClick = {},
        onNextClick = {},
        onSendClick = {},
        onRequestAccept = {},
        onRequestDecline = {},
        selectedChatId = -1,
        isPrivateChatOpen = false,
        onFriendClick = {},
        onPrivateChatCloseClick = {},
        onShopCloseClick = {}
    )
}
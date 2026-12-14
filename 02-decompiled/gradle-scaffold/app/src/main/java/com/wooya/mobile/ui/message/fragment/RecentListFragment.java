package com.wooya.mobile.ui.message.fragment;

import com.wooya.mobile.R;

import androidx.fragment.app.a0;
import com.netease.nim.uikit.recent.RecentContactsFragment;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserClient;
import com.wooya.mobile.base.fragment.BaseFragment;
import kotlin.Metadata;

public final class RecentListFragment extends BaseFragment {
    public RecentContactsFragment f;

    public static void R6(RecentContact recentContact) {
        MsgService msgService = (MsgService) NIMClient.getService(MsgService.class);
        msgService.clearUnreadCount(recentContact.getContactId(), recentContact.getSessionType());
        msgService.deleteRecentContact(recentContact);
        msgService.clearChattingHistory(recentContact.getContactId(), recentContact.getSessionType());
    }

    public final void initiate() {
        RecentContactsFragment recentContactsFragment = this.f;
        recentContactsFragment.getClass();
        recentContactsFragment.setCallback(new n49(this, 13));
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        if (userInfo != null) {
            long j = userInfo.uid;
            RecentContactsFragment recentContactsFragment = this.f;
            if (recentContactsFragment != null) {
                recentContactsFragment.refreshUserInfo(kotlin.collections.a.b(String.valueOf(j)));
            }
        }
    }

    public final void onFindViews() {
        a0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        RecentContactsFragment recentContactsFragmentD = childFragmentManager.D(R.id.recent_container);
        RecentContactsFragment recentContactsFragment = recentContactsFragmentD instanceof RecentContactsFragment ? recentContactsFragmentD : null;
        if (recentContactsFragment == null) {
            recentContactsFragment = new RecentContactsFragment();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
            aVar.e(R.id.recent_container, recentContactsFragment, (String) null);
            aVar.j();
        }
        this.f = recentContactsFragment;
    }

    public final void onSetListener() {
    }
}
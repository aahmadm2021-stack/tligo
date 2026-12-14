package com.wooya.mobile.room.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.room.presenter.HomePartyUserListPresenter;
import com.tongdaxing.xchat_core.room.view.IHomePartyUserListView;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.wooya.mobile.room.avroom.adapter.video.VideoRoomOnlineUserAdapter;
import com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment;
import com.wooya.mobile.room.dialog.VideoRoomOnlineDialog;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import defpackage.b9d;
import defpackage.r6e;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(HomePartyUserListPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Video Live Room (Camera / Stream)
 */
public final class VideoRoomOnlineDialog extends BaseMvpStatusDialogFragment<IHomePartyUserListView, HomePartyUserListPresenter> implements l6b, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.RequestLoadMoreListener, IHomePartyUserListView, BaseQuickAdapter.OnItemChildClickListener {
    public RecyclerView a;
    public SSPullToRefreshLayout b;
    public final WeakReferenceDelegate c = new WeakReferenceDelegate();
    public final ta7 d = kotlin.a.a(LazyThreadSafetyMode.NONE, new b9d(this, 23));
    public static final /* synthetic */ kx6[] f = {new MutablePropertyReference1Impl(VideoRoomOnlineDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/dialog/VideoRoomOnlineDialogDelegate;", 0)};
    public static final nu9 e = new nu9(9);

    public final void R1() {
        VideoRoomOnlineUserAdapter videoRoomOnlineUserAdapterS6 = S6();
        videoRoomOnlineUserAdapterS6.a = false;
        videoRoomOnlineUserAdapterS6.b = false;
        videoRoomOnlineUserAdapterS6.c = false;
        videoRoomOnlineUserAdapterS6.d = false;
        SSPullToRefreshLayout sSPullToRefreshLayout = this.b;
        if (sSPullToRefreshLayout != null) {
            sSPullToRefreshLayout.setRefreshing(true);
        }
        HomePartyUserListPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.getVideoRoomOnlineMembers(0);
        }
    }

    public final VideoRoomOnlineUserAdapter S6() {
        return (VideoRoomOnlineUserAdapter) this.d.getValue();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
        view.findViewById(R.id.iv_close_dialog).setOnClickListener(new View.OnClickListener() { // from class: q6e
            public final void onClick(View view2) {
                nu9 nu9Var = VideoRoomOnlineDialog.e;
                this.a.dismiss();
            }
        });
        SSPullToRefreshLayout sSPullToRefreshLayoutFindViewById = view.findViewById(R.id.swipe_refresh);
        sSPullToRefreshLayoutFindViewById.setOnRefreshListener(this);
        this.b = sSPullToRefreshLayoutFindViewById;
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rv_list);
        DefaultItemAnimator itemAnimator = recyclerViewFindViewById.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this.mContext));
        recyclerViewFindViewById.setAdapter(S6());
        recyclerViewFindViewById.setHasFixedSize(true);
        this.a = recyclerViewFindViewById;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onDestroyView() {
        S6().setOnItemChildClickListener((BaseQuickAdapter.OnItemChildClickListener) null);
        S6().setOnItemClickListener((BaseQuickAdapter.OnItemClickListener) null);
        S6().getData().clear();
        super.onDestroyView();
    }

    @Override // com.tongdaxing.xchat_core.room.view.IHomePartyUserListView
    public final void onGetVideoRoomMembersListResult(List list, int i) {
        if (list != null && !list.isEmpty()) {
            if (i != 0) {
                S6().addData(list);
                S6().loadMoreComplete();
                return;
            }
            SSPullToRefreshLayout sSPullToRefreshLayout = this.b;
            if (sSPullToRefreshLayout != null) {
                sSPullToRefreshLayout.setRefreshing(false);
            }
            S6().setNewData(list);
            S6().disableLoadMoreIfNotFullPage(this.a);
            return;
        }
        if (i == 0) {
            SSPullToRefreshLayout sSPullToRefreshLayout2 = this.b;
            if (sSPullToRefreshLayout2 != null) {
                sSPullToRefreshLayout2.setRefreshing(false);
            }
            S6().setNewData(list);
            S6().disableLoadMoreIfNotFullPage(this.a);
            return;
        }
        if (!NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
            S6().loadMoreFail();
            return;
        }
        RecyclerView recyclerView = this.a;
        if (recyclerView == null || recyclerView.isComputingLayout()) {
            return;
        }
        S6().loadMoreEnd();
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view == null || view.getId() != R.id.tv_become_vip || sxe.E(S6().getData()) || i < 0 || i >= S6().getData().size() || ((IMChatRoomMember) S6().getData().get(i)) == null) {
            return;
        }
        int i2 = CommonWebViewActivity.S;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        f18.H0(contextRequireContext, BaseUrl.VIP_PRIVILEGE);
        dismiss();
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        IMChatRoomMember iMChatRoomMember;
        if (sxe.E(S6().getData()) || i < 0 || i >= S6().getData().size() || (iMChatRoomMember = (IMChatRoomMember) S6().getData().get(i)) == null) {
            return;
        }
        if (iMChatRoomMember.getItemType() != 0 && iMChatRoomMember.getItemType() != 1) {
            iMChatRoomMember = null;
        }
        if (iMChatRoomMember != null) {
            r6e r6eVar = (r6e) this.c.getValue(this, f[0]);
            if (r6eVar != null) {
                ((BaseRoomDetailsFragment) r6eVar).D8(iMChatRoomMember.getLongAccount());
            }
            dismiss();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onLoadData() {
        SSPullToRefreshLayout sSPullToRefreshLayout = this.b;
        if (sSPullToRefreshLayout != null) {
            sSPullToRefreshLayout.setRefreshing(true);
        }
        HomePartyUserListPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.getVideoRoomOnlineMembers(0);
        }
    }

    public final void onLoadMoreRequested() {
        int i;
        HomePartyUserListPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            VideoRoomOnlineUserAdapter videoRoomOnlineUserAdapterS6 = S6();
            if (sxe.E(videoRoomOnlineUserAdapterS6.getData())) {
                i = 0;
            } else {
                int size = videoRoomOnlineUserAdapterS6.getData().size();
                if (videoRoomOnlineUserAdapterS6.a) {
                    size--;
                }
                if (videoRoomOnlineUserAdapterS6.c) {
                    size--;
                }
                if (videoRoomOnlineUserAdapterS6.d) {
                    size--;
                }
                i = videoRoomOnlineUserAdapterS6.b ? size - 1 : size;
            }
            mvpPresenter.getVideoRoomOnlineMembers(i);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.layout_dialog_video_room_online;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setWindowAnimations() {
        return R.style.WindowBottomAnimationStyle;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.0f;
            }
            window.setLayout(-1, -2);
        }
    }
}
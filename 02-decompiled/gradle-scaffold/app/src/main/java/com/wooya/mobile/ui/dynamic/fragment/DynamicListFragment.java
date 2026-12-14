package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jph.takephoto.app.TakePhotoFragmentDialog;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.DynamicDetailUpdate;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.dynamic.DynamicAboutMeBean;
import com.tongdaxing.xchat_core.dynamic.DynamicCommentBean;
import com.tongdaxing.xchat_core.dynamic.DynamicConfig;
import com.tongdaxing.xchat_core.dynamic.DynamicCreateData;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailBean;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailMediaBean;
import com.tongdaxing.xchat_core.dynamic.DynamicGiftUserBean;
import com.tongdaxing.xchat_core.dynamic.DynamicListResponseBean;
import com.tongdaxing.xchat_core.dynamic.DynamicRecentTopicBean;
import com.tongdaxing.xchat_core.dynamic.DynamicShareRoomBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubListBean;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.family.FamilyShareDataBean;
import com.tongdaxing.xchat_core.home.BannerInfo;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_core.room.bean.LuckyPoundBannerInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.gift.fragment.SendGiftDialog;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.club.activity.DynamicClubDetailActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicDetailActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicLevelHelpActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicLoopVideoActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicTopicActivity;
import com.wooya.mobile.ui.dynamic.adapter.DynamicListAdapter;
import com.wooya.mobile.ui.dynamic.dialog.DynamicDeleteDialog;
import com.wooya.mobile.ui.dynamic.fragment.DynamicListFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.dynamic.view.DynamicStickyItemView;
import com.wooya.mobile.ui.family.FamilyHomePageActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFansActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFriendsActivity;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import com.wooya.mobile.ui.widget.dialog.CommonWarringDialog;
import defpackage.a34;
import defpackage.a74;
import defpackage.b63;
import defpackage.cq3;
import defpackage.gs7;
import defpackage.h94;
import defpackage.j56;
import defpackage.k74;
import defpackage.kia;
import defpackage.mxa;
import defpackage.n54;
import defpackage.s64;
import defpackage.t54;
import defpackage.t64;
import defpackage.u;
import defpackage.u64;
import defpackage.w64;
import defpackage.x34;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor), Family / Club Hierarchy (Leader vs Admin vs Member)
 * Self / Owner View Signals: currentUid, getCurrentUserId
 * Other-User / Visitor Signals: SendGiftDialog, sendGiftDialog, SendGiftDialog_RESULT
 * Domain Role Signals: FamilyHomePageActivity
 * Key Role Branches:
 *   - L397 [Self vs Other]: if (dynamicDetailBean.getVisible() == DynamicCreateData.Companion.getSEE_ME() && dynamicDetailBe
 */
public final class DynamicListFragment extends BaseMvpListFragment<DynamicListAdapter, j56, DynamicPresenter> implements j56, bg4, arb, u56 {
    public n54 A;
    public h94 B;
    public String C;
    public boolean D;
    public final p40 E;
    public Function2 f;
    public final ta7 g = kotlin.a.b(new u64(this, 1));
    public final ta7 h = kotlin.a.b(new u64(this, 3));
    public final ta7 i = kotlin.a.b(new u64(this, 4));
    public final ta7 j = kotlin.a.b(new u64(this, 5));
    public final ta7 k = kotlin.a.b(new u64(this, 6));
    public long l;
    public boolean m;
    public boolean n;
    public CommonSelectPopupDialog o;
    public CommonSelectPopupDialog p;
    public DynamicDeleteDialog q;
    public CommonSelectPopupDialog r;
    public CommonWarringDialog s;
    public final ta7 t;
    public int u;
    public int v;
    public k74 w;
    public boolean x;
    public String y;
    public View z;

    public DynamicListFragment() {
        kotlin.a.b(new u64(this, 7));
        this.t = kotlin.a.b(new u64(this, 8));
        this.u = 1;
        this.E = new p40(0);
    }

    @Override // defpackage.j56
    public final void B2(boolean z) {
        k74 k74Var = this.w;
        if (k74Var != null) {
            k74Var.d();
        }
        if (z) {
            return;
        }
        N4();
    }

    @Override // defpackage.j56
    public final void D6() {
        k74 k74Var = this.w;
        if (k74Var != null) {
            k74Var.d();
        }
        int i = this.v - 1;
        this.v = i;
        getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("DynamicListFragment_RESULT_COUNT", Integer.valueOf(i))}), "DynamicListFragment_RESULT");
    }

    public final void E3() {
        Object next;
        List data = ((BaseMvpListFragment) this).c.getData();
        data.getClass();
        Iterator it = data.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DynamicDetailBean) next).getId() != i7().A);
        DynamicDetailBean dynamicDetailBean = (DynamicDetailBean) next;
        if (dynamicDetailBean != null) {
            int i = ShareToFansActivity.l;
            Context contextRequireContext = requireContext();
            Intent intentPutExtra = t52.i(contextRequireContext, contextRequireContext, ShareToFansActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_DYNAMIC()).putExtra("dataJson", JsonParser.toJson(dynamicDetailBean));
            intentPutExtra.getClass();
            contextRequireContext.startActivity(intentPutExtra);
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_pop_up_window_click_forward_fan_list_v1_6_0_0);
        }
    }

    public final void H5() {
        Object next;
        List data = ((BaseMvpListFragment) this).c.getData();
        data.getClass();
        Iterator it = data.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DynamicDetailBean) next).getId() != i7().A);
        DynamicDetailBean dynamicDetailBean = (DynamicDetailBean) next;
        if (dynamicDetailBean != null) {
            int i = ShareToFriendsActivity.l;
            Context contextRequireContext = requireContext();
            Intent intentPutExtra = t52.i(contextRequireContext, contextRequireContext, ShareToFriendsActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_DYNAMIC()).putExtra("dataJson", JsonParser.toJson(dynamicDetailBean));
            intentPutExtra.getClass();
            contextRequireContext.startActivity(intentPutExtra);
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_pop_up_window_click_forward_friend_list_v1_6_0_0);
        }
    }

    @Override // defpackage.j56
    public final void K1(DynamicDetailBean dynamicDetailBean) {
        T6(y42.d(new DynamicDetailBean[]{dynamicDetailBean}));
    }

    @Override // defpackage.j56
    public final void M4() {
        k74 k74Var = this.w;
        if (k74Var != null) {
            k74Var.d();
        }
    }

    public final void N4() {
        if (isAdded() && ((BaseMvpFragment) this).isCreateView && !this.x && this.m) {
            R1();
        }
    }

    public final void R1() {
        this.l = 0L;
        super.R1();
    }

    @Override // defpackage.j56
    public final void S4(long j) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        TakePhotoFragmentDialog takePhotoFragmentDialog = this.s;
        if (takePhotoFragmentDialog != null) {
            takePhotoFragmentDialog.dismiss();
        }
    }

    public final boolean U6() {
        return (j7() == 3 || j7() == 9 || j7() == 8 || j7() == 11) ? false : true;
    }

    public final void W0() {
        Object next;
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        if (!appGlobalVariable.canDynamicPost()) {
            DynamicConfig dynamicConfig = appGlobalVariable.getDynamicConfig();
            int canPublishLevel = dynamicConfig != null ? dynamicConfig.getCanPublishLevel() : 10;
            SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_cant_post_tip, new Object[]{String.valueOf(canPublishLevel), String.valueOf(canPublishLevel)}));
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_pop_up_window_click_forward_my_news_v1_6_0_0);
        List data = ((BaseMvpListFragment) this).c.getData();
        data.getClass();
        Iterator it = data.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DynamicDetailBean) next).getId() != i7().A);
        DynamicDetailBean dynamicDetailBean = (DynamicDetailBean) next;
        if (dynamicDetailBean != null) {
            int i = DynamicCreateActivity.J;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            startActivity(x34.a(contextRequireContext, dynamicDetailBean, h7()));
        }
    }

    public final BaseQuickAdapter W6() {
        int iJ7 = j7();
        zg7 lifecycle = getLifecycle();
        lifecycle.getClass();
        final DynamicListAdapter dynamicListAdapter = new DynamicListAdapter(iJ7, lifecycle);
        dynamicListAdapter.f = new t64(this, dynamicListAdapter);
        dynamicListAdapter.g = new t64(dynamicListAdapter, this);
        int i = 2;
        dynamicListAdapter.h = new s64(this, i);
        ta7 ta7Var = this.k;
        if (((Number) ta7Var.getValue()).intValue() > 0) {
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            kia kiaVar = new kia(contextRequireContext, null);
            kiaVar.a = n10.I(requireContext(), ((Number) ta7Var.getValue()).intValue());
            dynamicListAdapter.addHeaderView(kiaVar);
        }
        dynamicListAdapter.setOnItemClickListener(new cq3(6, dynamicListAdapter, this));
        dynamicListAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.wooya.mobile.ui.dynamic.fragment.d
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                DynamicClubBean club;
                FamilyShareDataBean familyShareData;
                DynamicClubBean shareClub;
                DynamicRecentTopicBean shareTopic;
                DynamicShareRoomBean shareRoom;
                DynamicClubBean dynamicClubBeanH7;
                DynamicListFragment dynamicListFragment = this;
                p40 p40Var = dynamicListFragment.E;
                DynamicListAdapter dynamicListAdapter2 = dynamicListAdapter;
                int i3 = dynamicListAdapter2.a;
                if (i3 == 6) {
                    return;
                }
                List data = dynamicListAdapter2.getData();
                data.getClass();
                DynamicDetailBean dynamicDetailBean = (DynamicDetailBean) CollectionsKt.N(i2, data);
                if (dynamicDetailBean == null) {
                    return;
                }
                Long l = (Long) p40Var.get(Integer.valueOf(i2));
                long jLongValue = l != null ? l.longValue() : 0L;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - jLongValue > 500) {
                    p40Var.put(Integer.valueOf(i2), Long.valueOf(jCurrentTimeMillis));
                    int id = view.getId();
                    boolean z = false;
                    if (id == R.id.attention_img) {
                        dynamicListFragment.n = true;
                        if (dynamicDetailBean.getFollow()) {
                            IPraiseCore iPraiseCoreC = fo2.c(IPraiseCore.class);
                            if (iPraiseCoreC != null) {
                                List data2 = dynamicListAdapter2.getData();
                                data2.getClass();
                                DynamicDetailBean dynamicDetailBean2 = (DynamicDetailBean) CollectionsKt.N(i2, data2);
                                iPraiseCoreC.cancelPraise(String.valueOf(dynamicDetailBean2 != null ? dynamicDetailBean2.getUid() : 0L), false);
                                return;
                            }
                            return;
                        }
                        if (dynamicListFragment.h7() != null) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Inside_circle_follow_users_1700);
                        }
                        IPraiseCore iPraiseCoreC2 = fo2.c(IPraiseCore.class);
                        if (iPraiseCoreC2 != null) {
                            List data3 = dynamicListAdapter2.getData();
                            data3.getClass();
                            DynamicDetailBean dynamicDetailBean3 = (DynamicDetailBean) CollectionsKt.N(i2, data3);
                            iPraiseCoreC2.praise(String.valueOf(dynamicDetailBean3 != null ? dynamicDetailBean3.getUid() : 0L));
                            return;
                        }
                        return;
                    }
                    if (id == R.id.bt_edit || id == R.id.ivReply) {
                        if (dynamicListFragment.f7()) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_Square_click_shortcut_key_comment_v1_6_0_0);
                            List data4 = dynamicListAdapter2.getData();
                            data4.getClass();
                            DynamicDetailBean dynamicDetailBean4 = (DynamicDetailBean) CollectionsKt.N(i2, data4);
                            if (dynamicDetailBean4 != null) {
                                long id2 = dynamicDetailBean4.getId();
                                Bundle bundle = new Bundle();
                                bundle.putString("replayNick", (String) null);
                                bundle.putLong("replayUid", 0L);
                                bundle.putLong("RESULT_DYNAMIC_ID", id2);
                                bundle.putLong("commentId", 0L);
                                bundle.putBoolean("isQuick", true);
                                bundle.putBoolean("isComment", false);
                                DynamicInputFragment dynamicInputFragment = new DynamicInputFragment();
                                dynamicInputFragment.setArguments(bundle);
                                dynamicListFragment.showDialogFragment(dynamicInputFragment);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (id == R.id.iv_like) {
                        if (dynamicListFragment.f7()) {
                            if (i3 == 8 || i3 == 9) {
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Like_under_popular_tab_1660);
                            }
                            dynamicListFragment.getMvpPresenter().C(dynamicDetailBean);
                            return;
                        }
                        return;
                    }
                    if (id == R.id.iv_share) {
                        if (dynamicListFragment.f7()) {
                            if (dynamicListFragment.h7() != null && (dynamicClubBeanH7 = dynamicListFragment.h7()) != null && dynamicClubBeanH7.getRoleType() == 0) {
                                SingleToastUtil.showToast(R.string.dynamic_outtobe_tip);
                                return;
                            }
                            long currentUid = fo2.c(IAuthCore.class).getCurrentUid();
                            if (dynamicDetailBean.getVisible() == DynamicCreateData.Companion.getSEE_ME() && dynamicDetailBean.getUid() != currentUid && dynamicListFragment.D) { // [ROLE: Self vs Other]
                                SingleToastUtil.showToast(R.string.dynamic_can_not_op);
                                return;
                            }
                            DynamicClubBean club2 = dynamicDetailBean.getClub();
                            long clubId = club2 != null ? club2.getClubId() : 0L;
                            if (clubId == 0) {
                                dynamicListFragment.i7().dismiss();
                                dynamicListFragment.i7().A = dynamicDetailBean.getId();
                                dynamicListFragment.i7().j(dynamicListFragment);
                                dynamicListFragment.i7().show();
                            } else {
                                jm3 dialogManager = dynamicListFragment.getDialogManager();
                                if (dialogManager != null) {
                                    dialogManager.p();
                                }
                                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(dynamicListFragment), (dp2) null, new DynamicListFragment$initAdapter$1$5$2(dynamicListFragment, clubId, dynamicDetailBean, null), 1, (Object) null);
                            }
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_dynamic_forwarding_v1_6_0_0);
                            return;
                        }
                        return;
                    }
                    if (id == R.id.iv_more) {
                        k74 k74Var = dynamicListFragment.w;
                        if (k74Var != null) {
                            k74Var.d();
                        }
                        Context contextRequireContext2 = dynamicListFragment.requireContext();
                        contextRequireContext2.getClass();
                        k74 k74Var2 = new k74(contextRequireContext2, dynamicDetailBean, false, dynamicListFragment.h7());
                        k74Var2.v = new a74(dynamicListFragment, dynamicDetailBean, k74Var2);
                        dynamicListFragment.w = k74Var2;
                        a34.l(k74Var2, view);
                        return;
                    }
                    if (id == R.id.avatar) {
                        if (!dynamicDetailBean.getInRoom() || dynamicDetailBean.getRoomId() <= 0 || dynamicDetailBean.getRoomType() <= 0) {
                            int i4 = UserInfoActivity.x;
                            Context contextRequireContext3 = dynamicListFragment.requireContext();
                            contextRequireContext3.getClass();
                            rv1.K(contextRequireContext3, dynamicDetailBean.getUid());
                            return;
                        }
                        Context contextRequireContext4 = dynamicListFragment.requireContext();
                        contextRequireContext4.getClass();
                        long uid = dynamicDetailBean.getUid();
                        int roomType = dynamicDetailBean.getRoomType();
                        String avatar = dynamicDetailBean.getAvatar();
                        mxa.f(contextRequireContext4, uid, roomType, avatar == null ? UiStateKt.toastDefault : avatar, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_MAIN());
                        return;
                    }
                    if (id == R.id.cl_share) {
                        int i5 = DynamicDetailActivity.t;
                        Context contextRequireContext5 = dynamicListFragment.requireContext();
                        contextRequireContext5.getClass();
                        DynamicDetailBean transPondDetail = dynamicDetailBean.getTransPondDetail();
                        vu4.C(contextRequireContext5, transPondDetail != null ? transPondDetail.getId() : 0L, (DynamicClubBean) null);
                        return;
                    }
                    if (id == R.id.grid_imgs) {
                        dynamicListFragment.k7(dynamicDetailBean);
                        return;
                    }
                    if (id == R.id.tv_link) {
                        String linkUrl = dynamicDetailBean.getLinkUrl();
                        if (linkUrl != null) {
                            int i6 = CommonWebViewActivity.S;
                            Context contextRequireContext6 = dynamicListFragment.requireContext();
                            contextRequireContext6.getClass();
                            f18.H0(contextRequireContext6, linkUrl);
                            return;
                        }
                        return;
                    }
                    if (id == R.id.dynamicBannerView) {
                        int i7 = CommonWebViewActivity.S;
                        Context contextRequireContext7 = dynamicListFragment.requireContext();
                        contextRequireContext7.getClass();
                        f18.H0(contextRequireContext7, dynamicDetailBean.getBannerUrl());
                        return;
                    }
                    if (id == R.id.tv_text) {
                        dynamicListFragment.k7(dynamicDetailBean);
                        return;
                    }
                    if (id == R.id.cl_share_room) {
                        DynamicDetailMediaBean media = dynamicDetailBean.getMedia();
                        if (media == null || (shareRoom = media.getShareRoom()) == null) {
                            return;
                        }
                        if (shareRoom.getRoomUid() != fo2.c(IAuthCore.class).getCurrentUid()) {
                            Context contextRequireContext8 = dynamicListFragment.requireContext();
                            contextRequireContext8.getClass();
                            long roomUid = shareRoom.getRoomUid();
                            int roomType2 = shareRoom.getRoomType();
                            String roomHead = shareRoom.getRoomHead();
                            mxa.f(contextRequireContext8, roomUid, roomType2, roomHead == null ? UiStateKt.toastDefault : roomHead, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_USERPAGER());
                            return;
                        }
                        int roomType3 = shareRoom.getRoomType();
                        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                        if (currentRoomInfo == null || !currentRoomInfo.isAudioLiveRoom()) {
                            Context contextRequireContext9 = dynamicListFragment.requireContext();
                            contextRequireContext9.getClass();
                            mxa.d(contextRequireContext9, dynamicListFragment.getMvpPresenter().getCurrentUserId(), roomType3, UiStateKt.toastDefault, false, UiStateKt.toastDefault, UiStateKt.toastDefault, false, 0, 0, 0, null, null, false, null, 32256);
                            return;
                        } else if (roomType3 == 3) {
                            Context contextRequireContext10 = dynamicListFragment.requireContext();
                            contextRequireContext10.getClass();
                            mxa.d(contextRequireContext10, dynamicListFragment.getMvpPresenter().getCurrentUserId(), 3, UiStateKt.toastDefault, false, UiStateKt.toastDefault, UiStateKt.toastDefault, false, 0, 0, 0, null, null, false, null, 32256);
                            return;
                        } else {
                            jm3 dialogManager2 = dynamicListFragment.getDialogManager();
                            if (dialogManager2 != null) {
                                dialogManager2.m(dynamicListFragment.getString(R.string.audio_minimize_open_live_preview_tips), true, new g32(currentRoomInfo, dynamicListFragment, roomType3, 4));
                                return;
                            }
                            return;
                        }
                    }
                    if (id == R.id.tv_not_support) {
                        try {
                            FragmentActivity activity = dynamicListFragment.getActivity();
                            String str = "market://details?id=" + (activity != null ? activity.getPackageName() : null);
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setData(Uri.parse(str));
                            intent.addFlags(268435456);
                            intent.setPackage("com.android.vending");
                            dynamicListFragment.startActivity(intent);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    if (id == R.id.iv_video_logo) {
                        ArrayList arrayList = new ArrayList();
                        List data5 = dynamicListAdapter2.getData();
                        ArrayList arrayListX = zk3.x(data5);
                        for (Object obj : data5) {
                            DynamicDetailMediaBean media2 = ((DynamicDetailBean) obj).getMedia();
                            List videoList = media2 != null ? media2.getVideoList() : null;
                            if (videoList != null && !videoList.isEmpty()) {
                                arrayListX.add(obj);
                            }
                        }
                        arrayList.addAll(arrayListX);
                        int i8 = DynamicLoopVideoActivity.d;
                        Context contextRequireContext11 = dynamicListFragment.requireContext();
                        contextRequireContext11.getClass();
                        long id3 = dynamicDetailBean.getId();
                        if (i3 != 4 && i3 != 5 && i3 != 14) {
                            z = true;
                        }
                        Bundle arguments = dynamicListFragment.getArguments();
                        Pair pair = new Pair("topicId", Long.valueOf(arguments != null ? arguments.getLong("topicId") : 0L));
                        Bundle arguments2 = dynamicListFragment.getArguments();
                        Intent intentPutParcelableArrayListExtra = new Intent(contextRequireContext11, DynamicLoopVideoActivity.class).putExtra("enterType", i3).putExtra("showId", id3).putExtra("videoLoop", z).putExtra("exitBundle", ep.h(new Pair[]{pair, new Pair("country", arguments2 != null ? arguments2.getString("country") : null), new Pair("clubBean", dynamicListFragment.h7())})).putParcelableArrayListExtra("initDatas", arrayList);
                        intentPutParcelableArrayListExtra.getClass();
                        contextRequireContext11.startActivity(intentPutParcelableArrayListExtra);
                        return;
                    }
                    if (id == R.id.iv_gift) {
                        if (dynamicListFragment.f7()) {
                            if (i3 == 8 || i3 == 9) {
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Like_under_popular_tab_1660);
                            } else {
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamics_click_to_send_gifts_V1640);
                            }
                            SendGiftDialog sendGiftDialog = new SendGiftDialog();
                            Bundle bundle2 = new Bundle();
                            bundle2.putParcelable("DynamicDetailBean", dynamicDetailBean);
                            bundle2.putInt("showType", 1);
                            bundle2.putBoolean("isPrefecture", false);
                            sendGiftDialog.setArguments(bundle2);
                            a0 childFragmentManager = dynamicListFragment.getChildFragmentManager();
                            childFragmentManager.getClass();
                            sendGiftDialog.show(childFragmentManager, "SendGiftDialog");
                            return;
                        }
                        return;
                    }
                    if (id == R.id.dynamicShareTopicView) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_topic_page_card_1660);
                        DynamicDetailMediaBean media3 = dynamicDetailBean.getMedia();
                        if (media3 == null || (shareTopic = media3.getShareTopic()) == null) {
                            return;
                        }
                        int i9 = DynamicTopicActivity.k;
                        Context contextRequireContext12 = dynamicListFragment.requireContext();
                        contextRequireContext12.getClass();
                        hme.j0(contextRequireContext12, shareTopic.getName(), shareTopic.getId());
                        return;
                    }
                    if (id == R.id.dynamicShareClubView) {
                        DynamicDetailMediaBean media4 = dynamicDetailBean.getMedia();
                        if (media4 == null || (shareClub = media4.getShareClub()) == null) {
                            return;
                        }
                        int i10 = DynamicClubDetailActivity.n;
                        Context contextRequireContext13 = dynamicListFragment.requireContext();
                        contextRequireContext13.getClass();
                        c42.F(contextRequireContext13, shareClub.getClubId());
                        return;
                    }
                    if (id == R.id.dynamicShareFamilyView) {
                        DynamicDetailMediaBean media5 = dynamicDetailBean.getMedia();
                        if (media5 == null || (familyShareData = media5.getFamilyShareData()) == null) {
                            return;
                        }
                        int i11 = FamilyHomePageActivity.u;
                        Context contextRequireContext14 = dynamicListFragment.requireContext();
                        contextRequireContext14.getClass();
                        alb.u(contextRequireContext14, familyShareData.getFamilyTeamId(), false);
                        return;
                    }
                    if (id == R.id.ivDynamicLevel) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_the_level_logo_1660);
                        int i12 = DynamicLevelHelpActivity.e;
                        Context contextRequireContext15 = dynamicListFragment.requireContext();
                        contextRequireContext15.getClass();
                        l06.P(contextRequireContext15);
                        return;
                    }
                    if (id != R.id.clubTag || (club = dynamicDetailBean.getClub()) == null || club.getClubId() <= 0) {
                        return;
                    }
                    int i13 = DynamicClubDetailActivity.n;
                    Context contextRequireContext16 = dynamicListFragment.requireContext();
                    contextRequireContext16.getClass();
                    c42.F(contextRequireContext16, club.getClubId());
                }
            }
        });
        dynamicListAdapter.c = new s64(this, 3);
        dynamicListAdapter.e = new t54(this, 1);
        int i2 = dynamicListAdapter.a;
        if (i2 == 3) {
            View viewInflate = getLayoutInflater().inflate(R.layout.item_dynamic_list_foot_more, (ViewGroup) null);
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: v64
                public final void onClick(View view) {
                    this.a.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("DynamicListFragment_RESULT_TYPE", 1)}), "DynamicListFragment_RESULT");
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Discover_page_click_bottom_more_v1_6_0_0);
                }
            });
            dynamicListAdapter.addFooterView(viewInflate);
        }
        if (i2 == 2) {
            Context contextRequireContext2 = requireContext();
            contextRequireContext2.getClass();
            n54 n54Var = new n54(contextRequireContext2);
            n54Var.setCreateClick(new u64(this, i));
            n54Var.setClubClick(new s64(this, 4));
            n54Var.setMyClubClick(new u64(this, 0));
            this.A = n54Var;
            dynamicListAdapter.addHeaderView(n54Var);
        }
        dynamicListAdapter.d = new rd0(this, 6);
        return dynamicListAdapter;
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugLinearLayoutManager(context, 1);
    }

    @Override // defpackage.j56
    public final void c6(DynamicListResponseBean dynamicListResponseBean) {
        ArrayList arrayList;
        CountryInfo countryInfo;
        String str;
        CountryInfo countryInfo2;
        String str2;
        CountryInfo countryInfo3;
        List list;
        ta7 ta7Var = this.k;
        this.x = false;
        String countryShort = null;
        if (dynamicListResponseBean == null || (list = dynamicListResponseBean.getList()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : list) {
                arrayList.add(obj);
            }
        }
        if (((BaseMvpListFragment) this).e == 1) {
            this.v = Math.max(dynamicListResponseBean != null ? dynamicListResponseBean.getTotalCount() : 0, arrayList != null ? arrayList.size() : 0);
            getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("DynamicListFragment_RESULT_COUNT", Integer.valueOf(Math.max(dynamicListResponseBean != null ? dynamicListResponseBean.getTotalCount() : 0, arrayList != null ? arrayList.size() : 0)))}), "DynamicListFragment_RESULT");
            if ((arrayList == null || arrayList.isEmpty()) && j7() == 1) {
                if (this.C == null || (str2 = this.y) == null) {
                    l7();
                } else {
                    UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                    if (str2.equals((cacheLoginUserInfo == null || (countryInfo3 = cacheLoginUserInfo.countryInfo) == null) ? null : countryInfo3.getCountryShort())) {
                        m7(true);
                    } else {
                        m7(false);
                    }
                }
                if (!TextUtils.isEmpty(this.C)) {
                    this.C = null;
                    g7();
                }
            } else if (Intrinsics.b(this.C, this.y)) {
                l7();
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            if ((j7() == 9 || j7() == 8) && ((BaseMvpListFragment) this).e == 1) {
                String str3 = this.y;
                UserInfo cacheLoginUserInfo2 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                if (cacheLoginUserInfo2 != null && (countryInfo = cacheLoginUserInfo2.countryInfo) != null) {
                    countryShort = countryInfo.getCountryShort();
                }
                if (Intrinsics.b(str3, countryShort)) {
                    m7(true);
                } else {
                    m7(false);
                }
            }
            T6(new ArrayList());
            ((BaseMvpListFragment) this).c.loadMoreEnd(true);
            return;
        }
        this.l = dynamicListResponseBean.getLastId();
        if (j7() == 9 || j7() == 8) {
            if (!dynamicListResponseBean.getAllWorld() || (str = this.y) == null) {
                l7();
            } else {
                UserInfo cacheLoginUserInfo3 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                if (str.equals((cacheLoginUserInfo3 == null || (countryInfo2 = cacheLoginUserInfo3.countryInfo) == null) ? null : countryInfo2.getCountryShort())) {
                    m7(true);
                } else {
                    m7(false);
                }
            }
        }
        if (j7() == 3 && arrayList.size() > 10) {
            T6(arrayList.subList(0, 10));
            return;
        }
        if (j7() != 12) {
            T6(arrayList);
            return;
        }
        if (((BaseMvpListFragment) this).e != 1) {
            T6(arrayList);
            return;
        }
        List<DynamicDetailBean> arrayList2 = new ArrayList<>();
        for (Object obj2 : arrayList) {
            if (((DynamicDetailBean) obj2).getClubTop() == 1) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (((DynamicDetailBean) obj3).getClubTop() != 1) {
                arrayList3.add(obj3);
            }
        }
        if (!arrayList2.isEmpty() || ((BaseMvpListFragment) this).c.getHeaderLayoutCount() == 0) {
            if (this.B == null) {
                Context contextRequireContext = requireContext();
                contextRequireContext.getClass();
                h94 h94Var = new h94(contextRequireContext);
                this.B = h94Var;
                if (h94Var.getParent() == null) {
                    ((BaseMvpListFragment) this).c.removeAllHeaderView();
                    ((BaseMvpListFragment) this).c.addHeaderView(h94Var);
                }
                h94Var.setItemClick(new s64(this, 6));
            }
            h94 h94Var2 = this.B;
            if (h94Var2 != null) {
                if (h94Var2.getParent() == null) {
                    try {
                        ((BaseMvpListFragment) this).c.removeAllHeaderView();
                        ((BaseMvpListFragment) this).c.addHeaderView(h94Var2);
                    } catch (Exception unused) {
                    }
                }
                h94Var2.setData(arrayList2);
            }
        } else {
            h94 h94Var3 = this.B;
            if (h94Var3 != null) {
                try {
                    ((BaseMvpListFragment) this).c.removeHeaderView(h94Var3);
                    if (((Number) ta7Var.getValue()).intValue() > 0) {
                        Context contextRequireContext2 = requireContext();
                        contextRequireContext2.getClass();
                        kia kiaVar = new kia(contextRequireContext2, null);
                        kiaVar.a = n10.I(requireContext(), ((Number) ta7Var.getValue()).intValue());
                        ((BaseMvpListFragment) this).c.addHeaderView(kiaVar);
                    }
                } catch (Exception unused2) {
                }
            }
        }
        T6(arrayList3);
    }

    public final void c7() {
        g7();
    }

    @Override // defpackage.j56
    public final void d0(long j) {
        Object next;
        List data = ((BaseMvpListFragment) this).c.getData();
        data.getClass();
        Iterator it = data.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DynamicDetailBean) next).getId() != j);
        if (((DynamicDetailBean) next) == null) {
            return;
        }
        TakePhotoFragmentDialog takePhotoFragmentDialog = this.q;
        if (takePhotoFragmentDialog != null) {
            takePhotoFragmentDialog.dismiss();
        }
        int i = this.v - 1;
        this.v = i;
        getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("DynamicListFragment_RESULT_COUNT", Integer.valueOf(i))}), "DynamicListFragment_RESULT");
    }

    @Override // defpackage.j56
    public final void e1() {
        CommonSelectPopupDialog commonSelectPopupDialog = this.p;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
        CommonSelectPopupDialog commonSelectPopupDialog2 = this.r;
        if (commonSelectPopupDialog2 != null) {
            commonSelectPopupDialog2.dismiss();
        }
    }

    public final void e7(boolean z) {
        super.e7(z);
        if (z) {
            this.l = 0L;
            this.C = this.y;
            getParentFragmentManager().f0(ep.g(), "DynamicListFragment_RESULT_REFRESH");
        }
        g7();
    }

    public final boolean f7() {
        DynamicClubBean dynamicClubBeanH7;
        DynamicClubBean dynamicClubBeanH8;
        if (h7() == null || (dynamicClubBeanH7 = h7()) == null || dynamicClubBeanH7.getPrivacyType() != 0 || (dynamicClubBeanH8 = h7()) == null || dynamicClubBeanH8.getRoleType() != 0 || !this.D) {
            return true;
        }
        SingleToastUtil.showToast(R.string.dynamic_outtobe_tip);
        return false;
    }

    public final void g7() {
        if (this.x) {
            return;
        }
        this.x = true;
        int iJ7 = j7();
        ta7 ta7Var = this.h;
        switch (iJ7) {
            case 1:
                DynamicPresenter mvpPresenter = getMvpPresenter();
                mvpPresenter.getClass();
                DynamicPresenter.w(mvpPresenter, this.l, 1, ((BaseMvpListFragment) this).e, this.C, 0L, 2, 16);
                if (((BaseMvpListFragment) this).e == 1) {
                    final DynamicPresenter mvpPresenter2 = getMvpPresenter();
                    g74 g74Var = mvpPresenter2.a;
                    HttpRequestCallBack<List<? extends BannerInfo>> httpRequestCallBack = new HttpRequestCallBack<List<? extends BannerInfo>>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getDynamicBanner$1
                        public final void onFinish() {
                            j56 j56Var = (j56) mvpPresenter2.getMvpView();
                            if (j56Var != null) {
                                j56Var.dismissDialog();
                            }
                        }

                        public final void onSuccess(String str, Object obj) {
                            List list = (List) obj;
                            j56 j56Var = (j56) mvpPresenter2.getMvpView();
                            if (j56Var != null) {
                                j56Var.l4(list);
                            }
                        }

                        public final void onFailure(int i, String str) {
                        }
                    };
                    g74Var.getClass();
                    Map defaultParams = g74Var.getDefaultParams();
                    defaultParams.put("type", "11");
                    g74Var.getRequest(UriProvider.bannerList(), defaultParams, httpRequestCallBack);
                }
                break;
            case 2:
                DynamicPresenter mvpPresenter3 = getMvpPresenter();
                mvpPresenter3.getClass();
                DynamicPresenter.w(mvpPresenter3, this.l, 2, ((BaseMvpListFragment) this).e, null, 0L, 2, 24);
                final DynamicPresenter mvpPresenter4 = getMvpPresenter();
                g74 g74Var2 = mvpPresenter4.a;
                HttpRequestCallBack<DynamicClubListBean> httpRequestCallBack2 = new HttpRequestCallBack<DynamicClubListBean>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getClubRecentList$1
                    public final void onFailure(int i, String str) {
                        j56 j56Var = (j56) mvpPresenter4.getMvpView();
                        if (j56Var != null) {
                            j56Var.l5(EmptyList.INSTANCE);
                        }
                    }

                    public final void onSuccess(String str, Object obj) {
                        List list;
                        DynamicClubListBean dynamicClubListBean = (DynamicClubListBean) obj;
                        j56 j56Var = (j56) mvpPresenter4.getMvpView();
                        if (j56Var != null) {
                            if (dynamicClubListBean == null || (list = dynamicClubListBean.getList()) == null) {
                                list = EmptyList.INSTANCE;
                            }
                            j56Var.l5(list);
                        }
                    }
                };
                g74Var2.getClass();
                Map defaultParams2 = g74Var2.getDefaultParams();
                defaultParams2.put("size", "30");
                g74Var2.getRequest(UriProvider.clubGetRecentTop(), defaultParams2, httpRequestCallBack2);
                break;
            case 3:
                DynamicPresenter mvpPresenter5 = getMvpPresenter();
                mvpPresenter5.getClass();
                DynamicPresenter.w(mvpPresenter5, this.l, 1, ((BaseMvpListFragment) this).e, null, 0L, 1, 24);
                break;
            case 4:
                getMvpPresenter().y(this.u, ((BaseMvpListFragment) this).e, this.l, ((Number) ta7Var.getValue()).longValue(), 2);
                break;
            case 5:
                final DynamicPresenter mvpPresenter6 = getMvpPresenter();
                long j = this.l;
                ((Number) ta7Var.getValue()).longValue();
                g74 g74Var3 = mvpPresenter6.a;
                HttpRequestCallBack<DynamicListResponseBean> httpRequestCallBack3 = new HttpRequestCallBack<DynamicListResponseBean>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getDynamicRelated$1
                    public final void onFailure(int i, String str) {
                        j56 j56Var = (j56) mvpPresenter6.getMvpView();
                        if (j56Var != null) {
                            j56Var.c6(null);
                        }
                    }

                    public final void onSuccess(String str, Object obj) {
                        DynamicListResponseBean dynamicListResponseBean = (DynamicListResponseBean) obj;
                        j56 j56Var = (j56) mvpPresenter6.getMvpView();
                        if (j56Var != null) {
                            j56Var.c6(dynamicListResponseBean);
                        }
                    }
                };
                g74Var3.getClass();
                Map defaultParams3 = g74Var3.getDefaultParams();
                defaultParams3.put("lastId", String.valueOf(j));
                defaultParams3.put("pageSize", "10");
                g74Var3.postRequest(UriProvider.dynamicListRelevant(), defaultParams3, httpRequestCallBack3);
                break;
            case 6:
                final DynamicPresenter mvpPresenter7 = getMvpPresenter();
                long j2 = this.l;
                g74 g74Var4 = mvpPresenter7.a;
                HttpRequestCallBack<DynamicListResponseBean> httpRequestCallBack4 = new HttpRequestCallBack<DynamicListResponseBean>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getDynamicDelete$1
                    public final void onFailure(int i, String str) {
                        j56 j56Var = (j56) mvpPresenter7.getMvpView();
                        if (j56Var != null) {
                            j56Var.c6(null);
                        }
                    }

                    public final void onSuccess(String str, Object obj) {
                        DynamicListResponseBean dynamicListResponseBean = (DynamicListResponseBean) obj;
                        j56 j56Var = (j56) mvpPresenter7.getMvpView();
                        if (j56Var != null) {
                            j56Var.c6(dynamicListResponseBean);
                        }
                    }
                };
                g74Var4.getClass();
                Map defaultParams4 = g74Var4.getDefaultParams();
                defaultParams4.put("lastId", String.valueOf(j2));
                defaultParams4.put("pageSize", "10");
                g74Var4.postRequest(UriProvider.dynamicListDel(), defaultParams4, httpRequestCallBack4);
                break;
            case 8:
                getMvpPresenter().x(this.l, 1, ((BaseMvpListFragment) this).e, this.y);
                break;
            case 9:
                getMvpPresenter().x(this.l, 2, ((BaseMvpListFragment) this).e, this.y);
                break;
            case 10:
                DynamicPresenter mvpPresenter8 = getMvpPresenter();
                mvpPresenter8.getClass();
                DynamicPresenter.w(mvpPresenter8, this.l, 1, ((BaseMvpListFragment) this).e, null, ((Number) this.i.getValue()).longValue(), 0, 32);
                break;
            case 11:
                final DynamicPresenter mvpPresenter9 = getMvpPresenter();
                long j3 = this.l;
                int i = ((BaseMvpListFragment) this).e;
                String str = this.y;
                g74 g74Var5 = mvpPresenter9.a;
                HttpRequestCallBack<DynamicListResponseBean> httpRequestCallBack5 = new HttpRequestCallBack<DynamicListResponseBean>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getDynamicLastWeekTop$1
                    public final void onSuccess(String str2, Object obj) {
                        DynamicDetailBean lastWeekTopOne;
                        j56 j56Var;
                        DynamicListResponseBean dynamicListResponseBean = (DynamicListResponseBean) obj;
                        if (dynamicListResponseBean == null || (lastWeekTopOne = dynamicListResponseBean.getLastWeekTopOne()) == null || (j56Var = (j56) mvpPresenter9.getMvpView()) == null) {
                            return;
                        }
                        j56Var.K1(lastWeekTopOne);
                    }

                    public final void onFailure(int i2, String str2) {
                    }
                };
                g74Var5.getClass();
                Map defaultParams5 = g74Var5.getDefaultParams();
                defaultParams5.put("lastId", String.valueOf(j3));
                tbc.l(2, "pageSize", LuckyPoundBannerInfo.DEFAULT_ROCKET_GRADE, "rankType", defaultParams5);
                defaultParams5.put("pageNo", String.valueOf(i));
                if (!TextUtils.isEmpty(str)) {
                    defaultParams5.put("country", str);
                }
                g74Var5.postRequest(UriProvider.dynamicTopHotList(), defaultParams5, httpRequestCallBack5);
                break;
            case 12:
                final DynamicPresenter mvpPresenter10 = getMvpPresenter();
                long j4 = this.l;
                DynamicClubBean dynamicClubBeanH7 = h7();
                long clubId = dynamicClubBeanH7 != null ? dynamicClubBeanH7.getClubId() : 0L;
                int i2 = ((BaseMvpListFragment) this).e;
                g74 g74Var6 = mvpPresenter10.a;
                HttpRequestCallBack<DynamicListResponseBean> httpRequestCallBack6 = new HttpRequestCallBack<DynamicListResponseBean>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getClubDynamicList$1
                    public final void onFailure(int i3, String str2) {
                        j56 j56Var = (j56) mvpPresenter10.getMvpView();
                        if (j56Var != null) {
                            j56Var.c6(null);
                        }
                    }

                    public final void onSuccess(String str2, Object obj) {
                        DynamicListResponseBean dynamicListResponseBean = (DynamicListResponseBean) obj;
                        j56 j56Var = (j56) mvpPresenter10.getMvpView();
                        if (j56Var != null) {
                            j56Var.c6(dynamicListResponseBean);
                        }
                    }
                };
                g74Var6.getClass();
                Map defaultParams6 = g74Var6.getDefaultParams();
                defaultParams6.put("lastId", String.valueOf(j4));
                defaultParams6.put("pageSize", "10");
                defaultParams6.put("pageNo", gs7.j(clubId, defaultParams6, "clubId", i2));
                g74Var6.getRequest(UriProvider.clubDynamicList(), defaultParams6, httpRequestCallBack6);
                break;
            case 13:
                final DynamicPresenter mvpPresenter11 = getMvpPresenter();
                long j5 = this.l;
                int i3 = ((BaseMvpListFragment) this).e;
                g74 g74Var7 = mvpPresenter11.a;
                HttpRequestCallBack<DynamicListResponseBean> httpRequestCallBack7 = new HttpRequestCallBack<DynamicListResponseBean>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getClubMyDynamicList$1
                    public final void onFailure(int i4, String str2) {
                        j56 j56Var = (j56) mvpPresenter11.getMvpView();
                        if (j56Var != null) {
                            j56Var.c6(null);
                        }
                    }

                    public final void onSuccess(String str2, Object obj) {
                        DynamicListResponseBean dynamicListResponseBean = (DynamicListResponseBean) obj;
                        j56 j56Var = (j56) mvpPresenter11.getMvpView();
                        if (j56Var != null) {
                            j56Var.c6(dynamicListResponseBean);
                        }
                    }
                };
                g74Var7.getClass();
                Map defaultParams7 = g74Var7.getDefaultParams();
                defaultParams7.put("lastId", String.valueOf(j5));
                defaultParams7.put("pageSize", "10");
                defaultParams7.put("pageNo", String.valueOf(i3));
                g74Var7.getRequest(UriProvider.clubSelfDynamic(), defaultParams7, httpRequestCallBack7);
                break;
            case 14:
                getMvpPresenter().y(this.u, ((BaseMvpListFragment) this).e, this.l, ((Number) ta7Var.getValue()).longValue(), 1);
                break;
        }
    }

    public final int getRootLayoutId() {
        return R.layout.layout_base__dynamic_list;
    }

    public final DynamicClubBean h7() {
        return (DynamicClubBean) this.j.getValue();
    }

    public final com.wooya.mobile.ui.widget.dialog.d i7() {
        return (com.wooya.mobile.ui.widget.dialog.d) this.t.getValue();
    }

    public final int j7() {
        return ((Number) this.g.getValue()).intValue();
    }

    public final void k7(DynamicDetailBean dynamicDetailBean) {
        int i = DynamicDetailActivity.t;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        vu4.C(contextRequireContext, dynamicDetailBean.getId(), h7());
        if (j7() == 3) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Discover_latest_post);
        }
    }

    @Override // defpackage.j56
    public final void l4(List list) {
        Pair pair;
        if (list == null) {
            return;
        }
        DynamicListAdapter dynamicListAdapter = ((BaseMvpListFragment) this).c;
        dynamicListAdapter.getClass();
        List data = dynamicListAdapter.getData();
        data.getClass();
        Iterator it = data.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                pair = null;
                break;
            }
            int i2 = i + 1;
            Object next = it.next();
            try {
                if (((DynamicDetailBean) next).getBanner() != null) {
                    pair = new Pair(Integer.valueOf(i), next);
                    break;
                }
                continue;
            } catch (Exception unused) {
            }
            i = i2;
        }
        int iIntValue = pair != null ? ((Number) pair.getFirst()).intValue() : -1;
        dynamicListAdapter.l = list;
        if (dynamicListAdapter.getData().isEmpty() || list.isEmpty()) {
            return;
        }
        if (iIntValue > 0) {
            ((DynamicDetailBean) dynamicListAdapter.getData().get(iIntValue)).setBanner(list);
            dynamicListAdapter.notifyItemChanged(iIntValue);
            return;
        }
        List data2 = dynamicListAdapter.getData();
        DynamicDetailBean dynamicDetailBean = new DynamicDetailBean(0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (DefaultConstructorMarker) null);
        dynamicDetailBean.setBanner(list);
        Unit unit = Unit.a;
        data2.add(0, dynamicDetailBean);
    }

    @Override // defpackage.j56
    public final void l5(List list) {
        list.getClass();
        n54 n54Var = this.A;
        if (n54Var != null) {
            n54Var.setData(list);
        }
    }

    public final void l7() {
        View view = this.z;
        if (view != null) {
            if ((view != null ? view.getParent() : null) != null) {
                try {
                    ((BaseMvpListFragment) this).c.removeHeaderView(this.z);
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean m2() {
        DynamicListAdapter dynamicListAdapter;
        return !isAdded() || !((BaseMvpFragment) this).isCreateView || (dynamicListAdapter = ((BaseMvpListFragment) this).c) == null || dynamicListAdapter.getData().isEmpty() || ((BaseMvpListFragment) this).b.computeVerticalScrollOffset() == 0;
    }

    public final void m7(final boolean z) {
        TextView textViewFindViewById;
        View viewInflate = this.z;
        if (viewInflate == null) {
            viewInflate = View.inflate(requireContext(), R.layout.view_dynamic_empty_head, (ViewGroup) null);
            this.z = viewInflate;
        }
        if (viewInflate != null) {
            if (viewInflate.getParent() == null) {
                ((BaseMvpListFragment) this).c.addHeaderView(viewInflate);
            }
            if (z) {
                TextView textViewFindViewById2 = viewInflate.findViewById(R.id.tv_empty);
                if (textViewFindViewById2 != null) {
                    textViewFindViewById2.setText(R.string.dynamic_create_tip);
                }
            } else {
                TextView textViewFindViewById3 = viewInflate.findViewById(R.id.tv_empty);
                if (textViewFindViewById3 != null) {
                    textViewFindViewById3.setText(R.string.dynamic_create_tip2);
                }
            }
            int iJ7 = j7();
            if (iJ7 == 8) {
                TextView textViewFindViewById4 = viewInflate.findViewById(R.id.tv_dynamic_gloab);
                if (textViewFindViewById4 != null) {
                    textViewFindViewById4.setText(R.string.dynamic_hot_day);
                }
            } else if (iJ7 == 9 && (textViewFindViewById = viewInflate.findViewById(R.id.tv_dynamic_gloab)) != null) {
                textViewFindViewById.setText(R.string.dynamic_hot_week);
            }
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: r64
                public final void onClick(View view) {
                    if (z) {
                        int i = DynamicCreateActivity.J;
                        DynamicListFragment dynamicListFragment = this;
                        Context contextRequireContext = dynamicListFragment.requireContext();
                        Intent intentPutExtra = t52.i(contextRequireContext, contextRequireContext, DynamicCreateActivity.class).putExtra("localId", 0L);
                        intentPutExtra.getClass();
                        dynamicListFragment.startActivity(intentPutExtra);
                    }
                }
            });
        }
    }

    @Override // defpackage.j56
    public final void o4() {
        CommonSelectPopupDialog commonSelectPopupDialog = this.o;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraise(String str, boolean z) {
        Long lA0;
        if (this.n) {
            SingleToastUtil.showToast(R.string.cancel_attention_success);
            this.n = false;
        }
        ((BaseMvpListFragment) this).c.p((str == null || (lA0 = StringsKt.a0(str)) == null) ? 0L : lA0.longValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onCreate(Bundle bundle) {
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onCreate(bundle);
        AppViewModel.Companion companion = AppViewModel.Companion;
        int i = 9;
        companion.get().getDynamicUpdate().e(this, new u(i, new Function1() { // from class: com.wooya.mobile.ui.dynamic.fragment.e
            /* JADX WARN: Code duplicated, block: B:183:0x0168 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:69:0x010b  */
            /* JADX WARN: Code duplicated, block: B:79:0x0136  */
            /* JADX WARN: Code duplicated, block: B:80:0x013b  */
            /* JADX WARN: Code duplicated, block: B:83:0x0150  */
            /* JADX WARN: Code duplicated, block: B:89:0x016d  */
            public final Object invoke(Object obj) {
                DynamicDetailBean dynamicDetailBean;
                Object next;
                DynamicClubBean club;
                Iterator it;
                Object next2;
                Object next3;
                CountryInfo countryInfo;
                DynamicDetailUpdate dynamicDetailUpdate = (DynamicDetailUpdate) obj;
                if (dynamicDetailUpdate == null) {
                    return Unit.a;
                }
                DynamicListFragment dynamicListFragment = this.a;
                if (!dynamicListFragment.isAdded()) {
                    return Unit.a;
                }
                int op = dynamicDetailUpdate.getOp();
                boolean z = true;
                Object obj2 = null;
                DynamicDetailBean dynamicDetailBean2 = null;
                if (op == 0) {
                    int iJ7 = dynamicListFragment.j7();
                    if (iJ7 == 12) {
                        h94 h94Var = dynamicListFragment.B;
                        if (h94Var != null) {
                            long id = dynamicDetailUpdate.getData().getId();
                            Iterator it2 = h94Var.d.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (((DynamicDetailBean) next).getId() != id);
                            dynamicDetailBean = (DynamicDetailBean) next;
                        } else {
                            dynamicDetailBean = null;
                        }
                        if (dynamicDetailBean != null && dynamicDetailBean.getClubTop() == 1 && dynamicDetailUpdate.getData().getClubTop() == 0) {
                            dynamicListFragment.N4();
                            return Unit.a;
                        }
                        List data = ((BaseMvpListFragment) dynamicListFragment).c.getData();
                        data.getClass();
                        if (data.isEmpty()) {
                            z = false;
                            break;
                        }
                        Iterator it3 = data.iterator();
                        do {
                            if (!it3.hasNext()) {
                                z = false;
                                break;
                            }
                        } while (((DynamicDetailBean) it3.next()).getId() != dynamicDetailUpdate.getData().getId());
                        int clubTop = dynamicDetailUpdate.getData().getClubTop();
                        DynamicListAdapter dynamicListAdapter = ((BaseMvpListFragment) dynamicListFragment).c;
                        if (clubTop == 0) {
                            if (z) {
                                dynamicListAdapter.n(DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null));
                            } else {
                                dynamicListAdapter.l(DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null));
                            }
                            long id2 = dynamicDetailUpdate.getData().getId();
                            h94 h94Var2 = dynamicListFragment.B;
                            if (h94Var2 != null) {
                                e52.v(h94Var2.d, new mp(id2, 6));
                                h94Var2.a();
                            }
                        } else {
                            dynamicListAdapter.f(dynamicDetailUpdate.getData().getId());
                            DynamicDetailBean dynamicDetailBeanCopy$default = DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null);
                            dynamicDetailBeanCopy$default.getClass();
                            int i2 = 5;
                            if (dynamicListFragment.B == null) {
                                Context contextRequireContext = dynamicListFragment.requireContext();
                                contextRequireContext.getClass();
                                h94 h94Var3 = new h94(contextRequireContext);
                                dynamicListFragment.B = h94Var3;
                                if (h94Var3.getParent() == null) {
                                    ((BaseMvpListFragment) dynamicListFragment).c.removeAllHeaderView();
                                    ((BaseMvpListFragment) dynamicListFragment).c.addHeaderView(h94Var3);
                                }
                                h94Var3.setItemClick(new s64(dynamicListFragment, i2));
                            }
                            h94 h94Var4 = dynamicListFragment.B;
                            if (h94Var4 != null) {
                                if (h94Var4.getParent() == null) {
                                    try {
                                        ((BaseMvpListFragment) dynamicListFragment).c.removeAllHeaderView();
                                        ((BaseMvpListFragment) dynamicListFragment).c.addHeaderView(h94Var4);
                                    } catch (Exception unused) {
                                    }
                                }
                                ArrayList arrayList = h94Var4.d;
                                Iterator it4 = arrayList.iterator();
                                int i3 = 0;
                                while (true) {
                                    if (!it4.hasNext()) {
                                        i3 = -1;
                                        break;
                                    }
                                    if (((DynamicDetailBean) it4.next()).getId() == dynamicDetailBeanCopy$default.getId()) {
                                        break;
                                    }
                                    i3++;
                                }
                                if (i3 >= 0) {
                                    ((DynamicStickyItemView) h94Var4.c.get(i3)).setData(dynamicDetailBeanCopy$default);
                                    arrayList.set(i3, dynamicDetailBeanCopy$default);
                                } else {
                                    dynamicDetailBean2 = arrayList.size() >= 5 ? (DynamicDetailBean) arrayList.remove(4) : null;
                                    if (arrayList.isEmpty()) {
                                        arrayList.add(dynamicDetailBeanCopy$default);
                                    } else {
                                        arrayList.add(0, dynamicDetailBeanCopy$default);
                                    }
                                    h94Var4.a();
                                }
                                if (dynamicDetailBean2 != null) {
                                    dynamicDetailBean2.setClubTop(0);
                                    ((BaseMvpListFragment) dynamicListFragment).c.l(dynamicDetailBean2);
                                }
                            }
                        }
                    } else if (iJ7 != 13) {
                        CoroutineScopeExtKt.launchMain$default(androidx.lifecycle.c.a(dynamicListFragment), (dp2) null, new DynamicListFragment$onCreate$1$1(dynamicListFragment, dynamicDetailUpdate, null), 1, (Object) null);
                    } else {
                        List data2 = ((BaseMvpListFragment) dynamicListFragment).c.getData();
                        data2.getClass();
                        for (Object obj3 : data2) {
                            if (((DynamicDetailBean) obj3).getId() == dynamicDetailUpdate.getData().getId()) {
                                obj2 = obj3;
                                break;
                            }
                        }
                        DynamicDetailBean dynamicDetailBean3 = (DynamicDetailBean) obj2;
                        if (dynamicDetailBean3 == null) {
                            return Unit.a;
                        }
                        if (dynamicDetailBean3.getTopType() != dynamicDetailUpdate.getData().getTopType()) {
                            dynamicListFragment.N4();
                        } else {
                            ((BaseMvpListFragment) dynamicListFragment).c.n(DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null));
                        }
                    }
                } else if (op == 1) {
                    CoroutineScopeExtKt.launchMain$default(androidx.lifecycle.c.a(dynamicListFragment), (dp2) null, new DynamicListFragment$onCreate$1$2(dynamicListFragment, dynamicDetailUpdate, null), 1, (Object) null);
                } else if (op == 2) {
                    if (dynamicListFragment.j7() == 1) {
                        if (dynamicDetailUpdate.getData().getClub() != null && !dynamicDetailUpdate.getData().getSyncSquare()) {
                            return Unit.a;
                        }
                        if (dynamicListFragment.y != null) {
                            UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                            if (Intrinsics.b((cacheLoginUserInfo == null || (countryInfo = cacheLoginUserInfo.countryInfo) == null) ? null : countryInfo.getCountryShort(), dynamicListFragment.y)) {
                                if (dynamicListFragment.C == null) {
                                    dynamicListFragment.C = dynamicListFragment.y;
                                    dynamicListFragment.N4();
                                } else {
                                    List data3 = ((BaseMvpListFragment) dynamicListFragment).c.getData();
                                    data3.getClass();
                                    Iterator it5 = data3.iterator();
                                    do {
                                        if (!it5.hasNext()) {
                                            next3 = null;
                                            break;
                                        }
                                        next3 = it5.next();
                                    } while (((DynamicDetailBean) next3).getId() != dynamicDetailUpdate.getData().getId());
                                    if (((DynamicDetailBean) next3) == null) {
                                        CoroutineScopeExtKt.launchMain$default(androidx.lifecycle.c.a(dynamicListFragment), (dp2) null, new DynamicListFragment$onCreate$1$3(dynamicListFragment, dynamicDetailUpdate, null), 1, (Object) null);
                                    }
                                }
                                return Unit.a;
                            }
                        }
                    }
                    if ((dynamicListFragment.C == null && dynamicListFragment.j7() == 1) || ((dynamicListFragment.j7() == 4 || dynamicListFragment.j7() == 14) && ((Number) dynamicListFragment.h.getValue()).longValue() == dynamicDetailUpdate.getData().getUid())) {
                        if (dynamicDetailUpdate.getData().getClub() == null) {
                        }
                        if (((BaseMvpListFragment) dynamicListFragment).c.getData().isEmpty()) {
                            dynamicListFragment.N4();
                        } else {
                            List data4 = ((BaseMvpListFragment) dynamicListFragment).c.getData();
                            data4.getClass();
                            it = data4.iterator();
                            do {
                                if (it.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it.next();
                            } while (((DynamicDetailBean) next2).getId() != dynamicDetailUpdate.getData().getId());
                            if (((DynamicDetailBean) next2) == null) {
                                CoroutineScopeExtKt.launchMain$default(androidx.lifecycle.c.a(dynamicListFragment), (dp2) null, new DynamicListFragment$onCreate$1$4(dynamicListFragment, dynamicDetailUpdate, null), 1, (Object) null);
                            }
                        }
                    } else if (dynamicListFragment.j7() == 12 && (club = dynamicDetailUpdate.getData().getClub()) != null) {
                        long clubId = club.getClubId();
                        DynamicClubBean dynamicClubBeanH7 = dynamicListFragment.h7();
                        if (clubId == (dynamicClubBeanH7 != null ? dynamicClubBeanH7.getClubId() : 0L)) {
                            if (dynamicDetailUpdate.getData().getClub() == null && !dynamicDetailUpdate.getData().getSyncSquare() && dynamicListFragment.j7() != 12) {
                                return Unit.a;
                            }
                            if (((BaseMvpListFragment) dynamicListFragment).c.getData().isEmpty()) {
                                dynamicListFragment.N4();
                            } else {
                                List data5 = ((BaseMvpListFragment) dynamicListFragment).c.getData();
                                data5.getClass();
                                it = data5.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it.next();
                                } while (((DynamicDetailBean) next2).getId() != dynamicDetailUpdate.getData().getId());
                                if (((DynamicDetailBean) next2) == null) {
                                    CoroutineScopeExtKt.launchMain$default(androidx.lifecycle.c.a(dynamicListFragment), (dp2) null, new DynamicListFragment$onCreate$1$4(dynamicListFragment, dynamicDetailUpdate, null), 1, (Object) null);
                                }
                            }
                        }
                    }
                }
                return Unit.a;
            }
        }));
        companion.get().getDynamicUserUpdate().e(this, new u(i, new s64(this, 0 == true ? 1 : 0)));
        companion.get().getDynamicClubRecentUpdate().e(this, new u(i, new s64(this, 1)));
        getChildFragmentManager().g0("SendGiftDialog_RESULT", this, new b63(this, 15));
        Bundle arguments = getArguments();
        this.y = arguments != null ? arguments.getString("country") : null;
        Bundle arguments2 = getArguments();
        this.C = arguments2 != null ? arguments2.getString("country") : null;
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        this.D = cacheLoginUserInfo != null ? cacheLoginUserInfo.isOuterTube() : false;
    }

    public final void onDestroyView() {
        h94 h94Var = this.B;
        if (h94Var != null) {
            h94Var.setItemClick(null);
        }
        n54 n54Var = this.A;
        if (n54Var != null) {
            n54Var.setClubClick(null);
        }
        n54 n54Var2 = this.A;
        if (n54Var2 != null) {
            n54Var2.setCreateClick(null);
        }
        super.onDestroyView();
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onPraise(String str) {
        str.getClass();
        if (this.n) {
            this.n = false;
            SingleToastUtil.showToast(R.string.pay_attention_success);
        }
        DynamicListAdapter dynamicListAdapter = ((BaseMvpListFragment) this).c;
        Long lA0 = StringsKt.a0(str);
        dynamicListAdapter.o(lA0 != null ? lA0.longValue() : 0L);
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onPraiseFaith(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.n = false;
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.m) {
            return;
        }
        this.m = true;
        g7();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        ((BaseMvpListFragment) this).b.addOnScrollListener(new w64(this));
        if (j7() == 11) {
            ((BaseMvpListFragment) this).a.setEnabled(false);
        }
    }

    public final void y6() {
        if (isAdded() && ((BaseMvpFragment) this).isCreateView) {
            ((BaseMvpListFragment) this).b.smoothScrollToPosition(0);
        }
    }
}
package com.wooya.mobile.room.pks.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomVideoTeamPkData;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.im.pks.RoomVideoPkUserBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.pks.adapter.PkTeamItemInfoAdapter;
import com.wooya.mobile.room.presenter.video.PkViewPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.b9d;
import defpackage.iy1;
import defpackage.o66;
import defpackage.su9;
import defpackage.xo3;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@ev2(PkViewPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 */
public final class VideoTeamPkFightDialog extends BaseMvpListStatusDialogFragment<PkTeamItemInfoAdapter, o66, PkViewPresenter> implements o66 {
    public xo3 g;
    public boolean h;
    public boolean i;
    public String j;
    public final ta7 f = kotlin.a.b(new b9d(this, 29));
    public final p40 k = new p40(0);

    @Override // defpackage.o66
    public final void B6(ArrayList arrayList) {
        if (this.e != 1) {
            T6(arrayList);
        } else if (arrayList == null || arrayList.isEmpty()) {
            this.c.setNewData(arrayList);
        } else {
            RoomVideoPkUserBean roomVideoPkUserBean = new RoomVideoPkUserBean();
            roomVideoPkUserBean.setType(1);
            Unit unit = Unit.a;
            arrayList.add(0, roomVideoPkUserBean);
            T6(arrayList);
        }
        int size = arrayList != null ? arrayList.size() : 0;
        if ((this.c.getData().isEmpty() || (size < 10 && !this.i)) && size < 10) {
            this.i = true;
            final PkViewPresenter mvpPresenter = getMvpPresenter();
            if (mvpPresenter != null) {
                int i = this.e;
                su9 su9VarF = mvpPresenter.f();
                HttpRequestCallBack<ArrayList<RoomVideoPkUserBean>> httpRequestCallBack = new HttpRequestCallBack<ArrayList<RoomVideoPkUserBean>>() { // from class: com.wooya.mobile.room.presenter.video.PkViewPresenter$getTeamPkRecommendList$1
                    public final void onFailure(int i2, String str) {
                        o66 o66Var = (o66) mvpPresenter.getMvpView();
                        if (o66Var != null) {
                            o66Var.s6(null);
                        }
                    }

                    public final void onSuccess(String str, Object obj) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        o66 o66Var = (o66) mvpPresenter.getMvpView();
                        if (o66Var != null) {
                            o66Var.s6(arrayList2);
                        }
                    }
                };
                su9VarF.getClass();
                RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                if (currentRoomInfo != null) {
                    Map defaultParams = su9VarF.getDefaultParams();
                    defaultParams.put("pageNum", String.valueOf(i));
                    defaultParams.put("roomId", String.valueOf(currentRoomInfo.getRoomId()));
                    defaultParams.put("pageSize", "20");
                    su9VarF.getRequest(UriProvider.getTeamPkRecommendList(), defaultParams, httpRequestCallBack);
                }
            }
        }
    }

    @Override // defpackage.o66
    public final void F2(RoomVideoPkUserBean roomVideoPkUserBean) {
        this.c.e(roomVideoPkUserBean.getUid());
        getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("VideoTeamPkFightDialog_RESULT_ID", Long.valueOf(roomVideoPkUserBean.getErbanNo())), new Pair("VideoTeamPkFightDialog_RESULT_UID", Long.valueOf(roomVideoPkUserBean.getUid())), new Pair("VideoTeamPkFightDialog_RESULT_IS_LEADER", Boolean.TRUE)}), "VideoTeamPkFightDialog_RESULT");
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void R1() {
        this.i = false;
        this.k.clear();
        super.R1();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        PkTeamItemInfoAdapter pkTeamItemInfoAdapter = new PkTeamItemInfoAdapter(this.h);
        pkTeamItemInfoAdapter.setOnItemClickListener(this);
        pkTeamItemInfoAdapter.setOnItemChildClickListener(this);
        return pkTeamItemInfoAdapter;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        PkViewPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.e(this.e);
        }
    }

    @Override // defpackage.o66
    public final void Z3(RoomVideoPkUserBean roomVideoPkUserBean) {
        this.c.e(roomVideoPkUserBean.getUid());
        getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("VideoTeamPkFightDialog_RESULT_ID", Long.valueOf(roomVideoPkUserBean.getErbanNo())), new Pair("VideoTeamPkFightDialog_RESULT_UID", Long.valueOf(roomVideoPkUserBean.getUid())), new Pair("VideoTeamPkFightDialog_RESULT_IS_LEADER", Boolean.FALSE)}), "VideoTeamPkFightDialog_RESULT");
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        String string;
        this.i = false;
        if (TextUtils.isEmpty(this.j)) {
            PkViewPresenter mvpPresenter = getMvpPresenter();
            if (mvpPresenter != null) {
                mvpPresenter.e(this.e);
                return;
            }
            return;
        }
        PkViewPresenter mvpPresenter2 = getMvpPresenter();
        if (mvpPresenter2 != null) {
            xo3 xo3Var = this.g;
            if (xo3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            Editable text = xo3Var.b.getText();
            if (text == null || (string = text.toString()) == null) {
                string = UiStateKt.toastDefault;
            }
            mvpPresenter2.m(this.e, string);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        String string;
        if (this.i) {
            this.c.loadMoreEnd();
            return;
        }
        if (TextUtils.isEmpty(this.j)) {
            PkViewPresenter mvpPresenter = getMvpPresenter();
            if (mvpPresenter != null) {
                mvpPresenter.e(this.e);
                return;
            }
            return;
        }
        PkViewPresenter mvpPresenter2 = getMvpPresenter();
        if (mvpPresenter2 != null) {
            xo3 xo3Var = this.g;
            if (xo3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            Editable text = xo3Var.b.getText();
            if (text == null || (string = text.toString()) == null) {
                string = UiStateKt.toastDefault;
            }
            mvpPresenter2.m(this.e, string);
        }
    }

    public final void e7(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        PkTeamItemInfoAdapter pkTeamItemInfoAdapter = this.c;
        if (pkTeamItemInfoAdapter.a != z) {
            pkTeamItemInfoAdapter.a = z;
            pkTeamItemInfoAdapter.notifyDataSetChanged();
        }
        boolean z2 = this.h;
        xo3 xo3Var = this.g;
        if (z2) {
            if (xo3Var != null) {
                xo3Var.c.setText(getString(R.string.pks_enter_team));
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        if (xo3Var != null) {
            xo3Var.c.setText(getString(R.string.invate_friend));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.o66
    public final void h2(List list) {
        T6(list);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        this.h = !AvRoomVideoTeamPkData.INSTANCE.isInPK();
        xo3 xo3VarBind = xo3.bind(layoutInflater.inflate(R.layout.dialog_video_team_pk_fight, viewGroup, false));
        xo3VarBind.getClass();
        this.g = xo3VarBind;
        ConstraintLayout constraintLayout = xo3VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jLongValue = ((Number) this.f.getValue()).longValue();
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new VideoTeamPkFightDialog$onCreateView$$inlined$observeRoomEvent$1(jLongValue, null, this), 1, (Object) null);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomVideoPkUserBean roomVideoPkUserBean;
        if (b7()) {
            return;
        }
        List data = this.c.getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (roomVideoPkUserBean = (RoomVideoPkUserBean) data.get(i)) == null || !roomVideoPkUserBean.canInvite()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lValueOf = Long.valueOf(roomVideoPkUserBean.getUid());
        p40 p40Var = this.k;
        Object orDefault = p40Var.getOrDefault(lValueOf, 0L);
        orDefault.getClass();
        if (jCurrentTimeMillis - ((Number) orDefault).longValue() < 500) {
            return;
        }
        p40Var.put(Long.valueOf(roomVideoPkUserBean.getUid()), Long.valueOf(System.currentTimeMillis()));
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        if (this.h) {
            if (roomVideoPkUserBean.getStatus() == 3) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Invite_opponent_again_1670);
            } else {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_Teamfight_1670);
            }
            PkViewPresenter mvpPresenter = getMvpPresenter();
            if (mvpPresenter != null) {
                mvpPresenter.j(roomVideoPkUserBean);
                return;
            }
            return;
        }
        if (roomVideoPkUserBean.getStatus() == 3) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Invite_team_members_again_1670);
        } else {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Invite_team_members_1670);
        }
        PkViewPresenter mvpPresenter2 = getMvpPresenter();
        if (mvpPresenter2 != null) {
            mvpPresenter2.l(roomVideoPkUserBean);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomVideoPkUserBean roomVideoPkUserBean;
        if (b7()) {
            return;
        }
        List data = this.c.getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (roomVideoPkUserBean = (RoomVideoPkUserBean) data.get(i)) == null) {
            return;
        }
        int i2 = UserInfoActivity.x;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        rv1.K(contextRequireContext, roomVideoPkUserBean.getUid());
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(true);
        }
        boolean z = this.h;
        xo3 xo3Var = this.g;
        if (z) {
            if (xo3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            xo3Var.c.setText(getString(R.string.pks_enter_team));
        } else {
            if (xo3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            xo3Var.c.setText(getString(R.string.invate_friend));
        }
        xo3 xo3Var2 = this.g;
        if (xo3Var2 != null) {
            xo3Var2.b.setOnEditorActionListener(new iy1(this, 14));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.o66
    public final void s6(ArrayList arrayList) {
        this.a.setRefreshing(false);
        if (arrayList == null || arrayList.isEmpty()) {
            List data = this.c.getData();
            if (data == null || data.isEmpty()) {
                T6(arrayList);
                return;
            }
            return;
        }
        RoomVideoPkUserBean roomVideoPkUserBean = new RoomVideoPkUserBean();
        roomVideoPkUserBean.setType(2);
        Unit unit = Unit.a;
        arrayList.add(0, roomVideoPkUserBean);
        hideStatus();
        List data2 = this.c.getData();
        if (data2 == null || data2.isEmpty()) {
            this.c.setNewData(arrayList);
        } else {
            this.c.addData(arrayList);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return 0;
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
    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }
}
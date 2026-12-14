package com.wooya.mobile.ui.active.activity;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.discover.ActivityItemBean;
import com.tongdaxing.xchat_core.home.view.IMainView;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.home.MainPresenter;
import com.wooya.mobile.ui.active.activity.ActivityDetailActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFansActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFriendsActivity;
import defpackage.ab;
import defpackage.bl;
import defpackage.cc;
import defpackage.mxa;
import defpackage.rc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(MainPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId
 */
public final class ActivityDetailActivity extends BaseMvpActivity<IMainView, MainPresenter> implements IMainView, arb {
    public static final /* synthetic */ int g = 0;
    public com.wooya.mobile.ui.widget.dialog.d c;
    public com.wooya.mobile.ui.active.viewmodel.b d;
    public Fragment e;
    public ab f;

    public static final void L0(Context context, int i) {
        cg9.Z(context, i);
    }

    public final void E3() {
        qfa qfaVar;
        rc rcVar;
        ActivityItemBean activityItemBean;
        com.wooya.mobile.ui.active.viewmodel.b bVar = this.d;
        if (bVar == null || (qfaVar = bVar.d) == null || (rcVar = (rc) qfaVar.a.getValue()) == null || (activityItemBean = rcVar.a) == null) {
            return;
        }
        Intent intentPutExtra = new Intent(this, ShareToFansActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_ACTIVITY()).putExtra("data", activityItemBean).putExtra("dataJson", JsonParser.toJson(activityItemBean));
        intentPutExtra.getClass();
        startActivity(intentPutExtra);
    }

    public final void H5() {
        qfa qfaVar;
        rc rcVar;
        ActivityItemBean activityItemBean;
        com.wooya.mobile.ui.active.viewmodel.b bVar = this.d;
        if (bVar == null || (qfaVar = bVar.d) == null || (rcVar = (rc) qfaVar.a.getValue()) == null || (activityItemBean = rcVar.a) == null) {
            return;
        }
        Intent intentPutExtra = new Intent(this, ShareToFriendsActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_ACTIVITY()).putExtra("data", activityItemBean).putExtra("dataJson", JsonParser.toJson(activityItemBean));
        intentPutExtra.getClass();
        startActivity(intentPutExtra);
    }

    public final void N2() {
        qfa qfaVar;
        rc rcVar;
        ActivityItemBean activityItemBean;
        com.wooya.mobile.ui.active.viewmodel.b bVar = this.d;
        if (bVar == null || (qfaVar = bVar.d) == null || (rcVar = (rc) qfaVar.a.getValue()) == null || (activityItemBean = rcVar.a) == null) {
            return;
        }
        IShareCore iShareCoreC = fo2.c(IShareCore.class);
        Fragment fragment = this.e;
        if (fragment != null) {
            iShareCoreC.shareRoom(fragment, activityItemBean.getUid(), activityItemBean.getRoomType());
        } else {
            Intrinsics.h("shareFragment");
            throw null;
        }
    }

    public final void R0() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null || !currentRoomInfo.isAudioLiveRoom()) {
            mxa.d(this, getMvpPresenter().getCurrentUserId(), 6, UiStateKt.toastDefault, false, UiStateKt.toastDefault, UiStateKt.toastDefault, false, 0, 0, 0, null, null, false, null, 32256);
            return;
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.m(getString(R.string.audio_minimize_open_live_preview_tips), true, new cc(this));
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ab abVarInflate = ab.inflate(getLayoutInflater());
        abVarInflate.getClass();
        this.f = abVarInflate;
        setContentView(abVarInflate.getRoot());
        ab abVar = this.f;
        if (abVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar.b.setTitle(R.string.activity_detail);
        ab abVar2 = this.f;
        if (abVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar2.b.setOnBackBtnListener(new View.OnClickListener() { // from class: zb
            public final void onClick(View view) {
                int i = ActivityDetailActivity.g;
                this.a.finish();
            }
        });
        ab abVar3 = this.f;
        if (abVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar3.a.setContent(new androidx.compose.runtime.internal.a(332566174, true, new bl(this, 10)));
        this.e = new Fragment();
        a0 supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.a aVarF = zk3.f(supportFragmentManager, supportFragmentManager);
        Fragment fragment = this.e;
        if (fragment == null) {
            Intrinsics.h("shareFragment");
            throw null;
        }
        aVarF.d(0, fragment, "shareFragment", 1);
        aVarF.i(true, true);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
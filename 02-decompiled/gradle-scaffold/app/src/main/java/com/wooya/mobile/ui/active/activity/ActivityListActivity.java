package com.wooya.mobile.ui.active.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.ext.ActivityExtKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.active.activity.ActivityCreateActivity;
import com.wooya.mobile.ui.active.activity.ActivityListActivity;
import com.wooya.mobile.ui.active.activity.ActivityRuleActivity;
import defpackage.fu;
import defpackage.ha;
import defpackage.iee;
import defpackage.me;
import defpackage.oa6;
import defpackage.qb;
import defpackage.qxb;
import defpackage.te;
import defpackage.ue;
import defpackage.yp2;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.h0;

@ev2(BaseMvpPresenter.class)
public final class ActivityListActivity extends BaseMvpActivity<h66, BaseMvpPresenter<h66>> implements h66 {
    public static final /* synthetic */ int g = 0;
    public ue c;
    public qxb e;
    public final SparseArray d = new SparseArray();
    public final ta7 f = kotlin.a.a(LazyThreadSafetyMode.NONE, new ha(this, 2));

    public final void L0(bia biaVar) {
        qxb qxbVar = this.e;
        if (qxbVar != null) {
            h0 h0Var = qxbVar.c;
            h0Var.getClass();
            h0Var.l((Object) null, biaVar);
            return;
        }
        qxb qxbVar2 = new qxb(this);
        int i = (int) ((biaVar.c - biaVar.a) / 2.0f);
        androidx.compose.runtime.internal.a aVar = new androidx.compose.runtime.internal.a(-668902157, true, new qb(1, this, qxbVar2));
        me meVar = new me(qxbVar2, this);
        h0 h0Var2 = qxbVar2.c;
        h0Var2.getClass();
        h0Var2.l((Object) null, biaVar);
        qxbVar2.a = 0;
        qxbVar2.b.setContent(new androidx.compose.runtime.internal.a(-1414852173, true, new fu(kotlinx.coroutines.flow.d.b(h0Var2), qxbVar2, i, meVar, aVar)));
        FrameLayout decorView = ActivityExtKt.getDecorView(this);
        if (decorView != null) {
            decorView.addView(qxbVar2);
        }
        this.e = qxbVar2;
    }

    public final boolean handleBack() {
        qxb qxbVar = this.e;
        if (qxbVar != null) {
            ViewGroup parent = qxbVar.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? parent : null;
            if (viewGroup != null && viewGroup.indexOfChild(qxbVar) > -1) {
                return true;
            }
        }
        return super.handleBack();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ue ueVarInflate = ue.inflate(getLayoutInflater());
        ueVarInflate.getClass();
        this.c = ueVarInflate;
        setContentView(ueVarInflate.getRoot());
        ue ueVar = this.c;
        if (ueVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ueVar.c.setOnClickListener(new View.OnClickListener() { // from class: ne
            public final void onClick(View view) {
                int i = ActivityListActivity.g;
                this.a.finish();
            }
        });
        ue ueVar2 = this.c;
        if (ueVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ueVar2.b.setOnClickListener(new View.OnClickListener() { // from class: oe
            public final void onClick(View view) {
                int i = ActivityListActivity.g;
                int i2 = ActivityCreateActivity.f;
                jkf.k(0, 0, 254, 0L, this.a, (String) null, (String) null, (String) null);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click__Activity_Create_activity_1490);
            }
        });
        ue ueVar3 = this.c;
        if (ueVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ueVar3.d.setOnClickListener(new View.OnClickListener() { // from class: pe
            public final void onClick(View view) {
                int i = ActivityListActivity.g;
                int i2 = ActivityCreateActivity.f;
                jkf.k(0, 0, 254, 0L, this.a, (String) null, (String) null, (String) null);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click__Activity_Create_activity_1490);
            }
        });
        ue ueVar4 = this.c;
        if (ueVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ueVar4.e.setOnClickListener(new View.OnClickListener() { // from class: qe
            public final void onClick(View view) {
                int i = ActivityListActivity.g;
                ActivityListActivity activityListActivity = this.a;
                activityListActivity.startActivity(new Intent(activityListActivity, ActivityRuleActivity.class));
            }
        });
        ue ueVar5 = this.c;
        if (ueVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ueVar5.f.setOffscreenPageLimit(3);
        ue ueVar6 = this.c;
        if (ueVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ueVar6.f.setAdapter(new te((AppCompatActivity) this, 0));
        oa6 oa6Var = new oa6(this, (ArrayList) this.f.getValue());
        oa6Var.j = R.drawable.shape_f2f2f2_radis_15;
        oa6Var.i = R.drawable.shape_ff5e54_radis_15;
        oa6Var.l = 0.0f;
        oa6Var.d = 16.0f;
        oa6Var.g = R.color.white;
        oa6Var.f = R.color.color_999999;
        oa6Var.h = R.color.transparent;
        oa6Var.q = new xo2(this, 1);
        r82 r82Var = new r82(this);
        r82Var.setAdapter(oa6Var);
        r82Var.setAdjustMode(true);
        ue ueVar7 = this.c;
        if (ueVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ueVar7.a.setNavigator(r82Var);
        ue ueVar8 = this.c;
        if (ueVar8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        iee.b(ueVar8.a, ueVar8.f);
        yp2.a.a();
        ue ueVar9 = this.c;
        if (ueVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = ueVar9.b;
        appCompatImageView.getClass();
        if (!appCompatImageView.isLaidOut() || appCompatImageView.isLayoutRequested()) {
            appCompatImageView.addOnLayoutChangeListener(new se(this, 0));
        } else if (!DemoCache.hasShowActivityTip()) {
            L0(new bia(appCompatImageView.getLeft(), appCompatImageView.getTop(), appCompatImageView.getRight(), appCompatImageView.getBottom()));
        }
        if (getIntent().getIntExtra("type", 1) == 4) {
            ue ueVar10 = this.c;
            if (ueVar10 != null) {
                ueVar10.f.setCurrentItem(2);
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    public final void onDestroy() {
        yp2.a.b();
        super.onDestroy();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
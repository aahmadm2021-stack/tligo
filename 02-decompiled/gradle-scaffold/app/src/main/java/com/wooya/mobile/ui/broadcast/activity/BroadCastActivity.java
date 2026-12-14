package com.wooya.mobile.ui.broadcast.activity;

import com.wooya.mobile.R;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.broadcast.activity.BroadCastActivity;
import com.wooya.mobile.ui.broadcast.presenter.BroadCastPresenter;
import defpackage.hc1;
import defpackage.ic1;
import defpackage.iee;
import defpackage.o82;
import defpackage.oa;
import defpackage.t46;
import defpackage.te;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

@ev2(BroadCastPresenter.class)
public final class BroadCastActivity extends BaseMvpActivity<t46, BroadCastPresenter> implements t46 {
    public static final /* synthetic */ int h = 0;
    public boolean c;
    public int d;
    public oa e;
    public final SparseArray f = new SparseArray();
    public final ta7 g = a.a(LazyThreadSafetyMode.NONE, new p81(this, 3));

    public final ArrayList L0() {
        return (ArrayList) this.g.getValue();
    }

    public final boolean blackStatusBar() {
        return getIntent().getBooleanExtra("isBackPack", false);
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        oa oaVarInflate = oa.inflate(getLayoutInflater());
        oaVarInflate.getClass();
        this.e = oaVarInflate;
        setContentView(oaVarInflate.getRoot());
        int i = 0;
        this.c = getIntent().getBooleanExtra("isBackPack", false);
        this.d = getIntent().getIntExtra("recordType", 0);
        boolean z = this.c;
        oa oaVar = this.e;
        if (z) {
            if (oaVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            oaVar.d.setText(getString(R.string.gift_item_title_package));
            oa oaVar2 = this.e;
            if (oaVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            oaVar2.d.setTextColor(getColor(R.color.color_333333));
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(getColor(R.color.color_333333));
            colorStateListValueOf.getClass();
            oa oaVar3 = this.e;
            if (oaVar3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            oaVar3.b.setImageTintList(colorStateListValueOf);
            oa oaVar4 = this.e;
            if (oaVar4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(oaVar4.c);
        } else {
            if (oaVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            oaVar.d.setText(getString(R.string.all_broadcast));
        }
        o82 o82Var = new o82(L0());
        o82Var.g = 10.0f;
        o82Var.c = 16.0f;
        o82Var.e = R.color.color_fffa5e70;
        if (this.c) {
            o82Var.d = R.color.color_80828282;
        } else {
            o82Var.d = R.color.white_alpha_50;
        }
        o82Var.l = new ic1(this);
        r82 r82Var = new r82(this);
        r82Var.setAdapter(o82Var);
        oa oaVar5 = this.e;
        if (oaVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oaVar5.a.setNavigator(r82Var);
        oa oaVar6 = this.e;
        if (oaVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        iee.b(oaVar6.a, oaVar6.e);
        oa oaVar7 = this.e;
        if (oaVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oaVar7.e.setOffscreenPageLimit(L0().size());
        oa oaVar8 = this.e;
        if (oaVar8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oaVar8.e.setAdapter(new te((AppCompatActivity) this, 7));
        oa oaVar9 = this.e;
        if (oaVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oaVar9.e.registerOnPageChangeCallback(new hc1(this));
        oa oaVar10 = this.e;
        if (oaVar10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oaVar10.c.setOnClickListener(new View.OnClickListener() { // from class: fc1
            public final void onClick(View view) {
                int i2 = BroadCastActivity.h;
                z5f.z(this.a, true, 0);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click__Broadcast_Backpack_1490);
            }
        });
        oa oaVar11 = this.e;
        if (oaVar11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oaVar11.b.setOnClickListener(new View.OnClickListener() { // from class: gc1
            public final void onClick(View view) {
                int i2 = BroadCastActivity.h;
                this.a.finish();
            }
        });
        Iterator it = L0().iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((TabInfo) it.next()).getId() == this.d) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            oa oaVar12 = this.e;
            if (oaVar12 != null) {
                oaVar12.e.setCurrentItem(i);
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
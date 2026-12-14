package com.wooya.mobile.ui.dynamic.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tongdaxing.xchat_core.dynamic.DynamicCreateData;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicSeeSelectActivity;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.hd;
import defpackage.j56;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
public final class DynamicSeeSelectActivity extends BaseMvpActivity<j56, DynamicPresenter> implements j56 {
    public static final /* synthetic */ int e = 0;
    public hd c;
    public int d;

    public final void L0() {
        hd hdVar = this.c;
        if (hdVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        TextView textView = hdVar.h;
        int i = this.d;
        DynamicCreateData.Companion companion = DynamicCreateData.Companion;
        textView.setTextColor(i == companion.getSEE_ALL() ? -65441 : -13421773);
        hd hdVar2 = this.c;
        if (hdVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        hdVar2.i.setTextColor(this.d == companion.getSEE_FLLOW() ? -65441 : -13421773);
        hd hdVar3 = this.c;
        if (hdVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        hdVar3.j.setTextColor(this.d == companion.getSEE_ME() ? -65441 : -13421773);
        hd hdVar4 = this.c;
        if (hdVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        hdVar4.a.setImageResource(this.d == companion.getSEE_ALL() ? R.mipmap.ic_share_item_state_select : R.mipmap.ic_share_item_state_normal);
        hd hdVar5 = this.c;
        if (hdVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        hdVar5.b.setImageResource(this.d == companion.getSEE_FLLOW() ? R.mipmap.ic_share_item_state_select : R.mipmap.ic_share_item_state_normal);
        hd hdVar6 = this.c;
        if (hdVar6 != null) {
            hdVar6.c.setImageResource(this.d == companion.getSEE_ME() ? R.mipmap.ic_share_item_state_select : R.mipmap.ic_share_item_state_normal);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        hd hdVarInflate = hd.inflate(getLayoutInflater());
        hdVarInflate.getClass();
        this.c = hdVarInflate;
        this.d = getIntent().getIntExtra("type", 0);
        hd hdVar = this.c;
        if (hdVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        setContentView(hdVar.getRoot());
        hd hdVar2 = this.c;
        if (hdVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        hdVar2.g.setOnBackBtnListener(new View.OnClickListener() { // from class: n84
            public final void onClick(View view) {
                int i = DynamicSeeSelectActivity.e;
                this.a.finish();
            }
        });
        hd hdVar3 = this.c;
        if (hdVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        hdVar3.d.setOnClickListener(new View.OnClickListener() { // from class: o84
            public final void onClick(View view) {
                int i = DynamicSeeSelectActivity.e;
                int see_all = DynamicCreateData.Companion.getSEE_ALL();
                DynamicSeeSelectActivity dynamicSeeSelectActivity = this.a;
                dynamicSeeSelectActivity.d = see_all;
                dynamicSeeSelectActivity.L0();
                Intent intent = new Intent();
                intent.putExtra("type", dynamicSeeSelectActivity.d);
                Unit unit = Unit.a;
                dynamicSeeSelectActivity.setResult(-1, intent);
                dynamicSeeSelectActivity.finish();
            }
        });
        hd hdVar4 = this.c;
        if (hdVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        hdVar4.e.setOnClickListener(new View.OnClickListener() { // from class: p84
            public final void onClick(View view) {
                int i = DynamicSeeSelectActivity.e;
                int see_fllow = DynamicCreateData.Companion.getSEE_FLLOW();
                DynamicSeeSelectActivity dynamicSeeSelectActivity = this.a;
                dynamicSeeSelectActivity.d = see_fllow;
                dynamicSeeSelectActivity.L0();
                Intent intent = new Intent();
                intent.putExtra("type", dynamicSeeSelectActivity.d);
                Unit unit = Unit.a;
                dynamicSeeSelectActivity.setResult(-1, intent);
                dynamicSeeSelectActivity.finish();
            }
        });
        hd hdVar5 = this.c;
        if (hdVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        hdVar5.f.setOnClickListener(new View.OnClickListener() { // from class: q84
            public final void onClick(View view) {
                int i = DynamicSeeSelectActivity.e;
                int see_me = DynamicCreateData.Companion.getSEE_ME();
                DynamicSeeSelectActivity dynamicSeeSelectActivity = this.a;
                dynamicSeeSelectActivity.d = see_me;
                dynamicSeeSelectActivity.L0();
                Intent intent = new Intent();
                intent.putExtra("type", dynamicSeeSelectActivity.d);
                Unit unit = Unit.a;
                dynamicSeeSelectActivity.setResult(-1, intent);
                dynamicSeeSelectActivity.finish();
            }
        });
        L0();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
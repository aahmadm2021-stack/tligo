package com.wooya.mobile.ui.club.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.club.activity.DynamicClubMyDynamicActivity;
import com.wooya.mobile.ui.dynamic.fragment.DynamicListFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.j56;
import defpackage.xc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 * Other-User / Visitor Signals: targetUid
 */
public final class DynamicClubMyDynamicActivity extends BaseMvpActivity<j56, DynamicPresenter> implements j56 {
    public static final /* synthetic */ int d = 0;
    public xc c;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xc xcVarInflate = xc.inflate(getLayoutInflater());
        xcVarInflate.getClass();
        this.c = xcVarInflate;
        setContentView(xcVarInflate.a);
        xc xcVar = this.c;
        if (xcVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xcVar.c.setOnClickListener(new View.OnClickListener() { // from class: b24
            public final void onClick(View view) {
                int i = DynamicClubMyDynamicActivity.d;
                this.a.finish();
            }
        });
        xc xcVar2 = this.c;
        if (xcVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xcVar2.d.setText(getResources().getString(R.string.club_my_dynamic, new Object[]{UiStateKt.toastDefault}));
        xc xcVar3 = this.c;
        if (xcVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xcVar3.d.setText(getResources().getString(R.string.club_my_dynamic, new Object[]{ric.c(getIntent().getIntExtra("total", 0), "(", ")")}));
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        xc xcVar4 = this.c;
        if (xcVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int id = xcVar4.b.getId();
        DynamicListFragment dynamicListFragment = new DynamicListFragment();
        Bundle bundleG = yo2.g(13, "type", "targetUid", 0L);
        bundleG.putBoolean("showCreate", false);
        bundleG.putString("country", (String) null);
        dynamicListFragment.setArguments(bundleG);
        aVar.e(id, dynamicListFragment, (String) null);
        aVar.i(true, true);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
package com.wooya.mobile.ui.dynamic.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a0;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicUserActivity;
import com.wooya.mobile.ui.dynamic.fragment.DynamicMyPostFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.d24;
import defpackage.j56;
import defpackage.ld;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 * Other-User / Visitor Signals: targetUid
 */
public final class DynamicUserActivity extends BaseMvpActivity<j56, DynamicPresenter> implements j56 {
    public static final /* synthetic */ int e = 0;
    public final ta7 c = kotlin.a.b(new d24(this, 11));
    public ld d;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ld ldVarInflate = ld.inflate(getLayoutInflater());
        ldVarInflate.getClass();
        this.d = ldVarInflate;
        setContentView(ldVarInflate.getRoot());
        Fragment fragmentE = getSupportFragmentManager().E("DynamicMyPostFragment");
        DynamicMyPostFragment dynamicMyPostFragment = fragmentE instanceof DynamicMyPostFragment ? (DynamicMyPostFragment) fragmentE : null;
        if (dynamicMyPostFragment == null) {
            long jLongValue = ((Number) this.c.getValue()).longValue();
            dynamicMyPostFragment = new DynamicMyPostFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putLong("targetUid", jLongValue);
            bundle2.putBoolean("showEmptyTip", true);
            dynamicMyPostFragment.setArguments(bundle2);
        }
        ld ldVar = this.d;
        if (ldVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ldVar.a.setOnClickListener(new View.OnClickListener() { // from class: u94
            public final void onClick(View view) {
                int i = DynamicUserActivity.e;
                this.a.finish();
            }
        });
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        aVar.e(R.id.fl_body, dynamicMyPostFragment, "DynamicMyPostFragment");
        aVar.i(true, true);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
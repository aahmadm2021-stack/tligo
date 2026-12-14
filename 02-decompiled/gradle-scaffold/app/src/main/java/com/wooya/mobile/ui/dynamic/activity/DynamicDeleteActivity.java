package com.wooya.mobile.ui.dynamic.activity;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a0;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicDeleteActivity;
import com.wooya.mobile.ui.dynamic.fragment.DynamicListFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.b63;
import defpackage.j56;
import defpackage.yc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 * Other-User / Visitor Signals: targetUid
 */
public final class DynamicDeleteActivity extends BaseMvpActivity<j56, DynamicPresenter> implements j56 {
    public static final /* synthetic */ int d = 0;
    public yc c;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        yc ycVarInflate = yc.inflate(getLayoutInflater());
        ycVarInflate.getClass();
        this.c = ycVarInflate;
        setContentView(ycVarInflate.getRoot());
        yc ycVar = this.c;
        if (ycVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ycVar.b.setOnClickListener(new View.OnClickListener() { // from class: z34
            public final void onClick(View view) {
                int i = DynamicDeleteActivity.d;
                this.a.finish();
            }
        });
        getSupportFragmentManager().g0("DynamicListFragment_RESULT", this, new b63(this, 8));
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        yc ycVar2 = this.c;
        if (ycVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int id = ycVar2.a.getId();
        DynamicListFragment dynamicListFragment = new DynamicListFragment();
        Bundle bundleG = yo2.g(6, "type", "targetUid", 0L);
        bundleG.putBoolean("showCreate", false);
        bundleG.putString("country", (String) null);
        dynamicListFragment.setArguments(bundleG);
        aVar.e(id, dynamicListFragment, (String) null);
        aVar.i(true, true);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
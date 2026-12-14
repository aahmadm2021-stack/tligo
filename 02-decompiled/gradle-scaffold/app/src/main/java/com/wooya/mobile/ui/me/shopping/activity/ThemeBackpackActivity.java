package com.wooya.mobile.ui.me.shopping.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a;
import androidx.fragment.app.a0;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.ui.me.shopping.activity.ThemeBackpackActivity;
import com.wooya.mobile.ui.me.shopping.fragment.ThemeStoreFragment;
import defpackage.i56;
import defpackage.ni;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(DressUpPresenter.class)
public final class ThemeBackpackActivity extends BaseMvpActivity<i56, DressUpPresenter> implements i56 {
    public static final /* synthetic */ int d = 0;
    public ni c;

    public final boolean blackStatusBar() {
        return false;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ni niVarInflate = ni.inflate(getLayoutInflater());
        niVarInflate.getClass();
        this.c = niVarInflate;
        setContentView(niVarInflate.getRoot());
        ni niVar = this.c;
        if (niVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        niVar.a.setOnClickListener(new View.OnClickListener() { // from class: r7d
            public final void onClick(View view) {
                int i = ThemeBackpackActivity.d;
                this.a.finish();
            }
        });
        ThemeStoreFragment themeStoreFragmentE = getSupportFragmentManager().E("ThemeStoreFragment");
        if (themeStoreFragmentE == null) {
            themeStoreFragmentE = new ThemeStoreFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("type", 0);
            themeStoreFragmentE.setArguments(bundle2);
        }
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        a aVar = new a(supportFragmentManager);
        aVar.e(R.id.fl, themeStoreFragmentE, "ThemeStoreFragment");
        aVar.i(true, true);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
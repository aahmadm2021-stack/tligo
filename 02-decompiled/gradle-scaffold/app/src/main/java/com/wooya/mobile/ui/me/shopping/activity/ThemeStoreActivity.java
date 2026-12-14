package com.wooya.mobile.ui.me.shopping.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity;
import com.wooya.mobile.ui.me.shopping.activity.ThemeBackpackActivity;
import com.wooya.mobile.ui.me.shopping.activity.ThemeStoreActivity;
import com.wooya.mobile.ui.me.shopping.fragment.ThemeStoreFragment;
import defpackage.g2c;
import defpackage.g8d;
import defpackage.h8d;
import defpackage.i56;
import defpackage.mod;
import defpackage.qc0;
import defpackage.ri;
import defpackage.sbc;
import defpackage.yac;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(DressUpPresenter.class)
public final class ThemeStoreActivity extends BaseMvpActivity<i56, DressUpPresenter> implements i56 {
    public static final /* synthetic */ int f = 0;
    public ri c;
    public final ArrayList d = new ArrayList();
    public final h42 e = new h42(dka.a.b(sbc.class), new h8d(this, 1), new h8d(this, 0), new h8d(this, 2));

    @Override // defpackage.i56
    public final void Y4() {
        pia.S(this);
    }

    @Override // defpackage.i56
    public final void Z1(mod modVar) {
        AppViewModel viewModel;
        if (modVar == null || (viewModel = BaseApplication.INSTANCE.getViewModel(AppViewModel.class)) == null) {
            return;
        }
        viewModel.updateAppTheme(modVar.getTheme());
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ri riVarInflate = ri.inflate(getLayoutInflater());
        riVarInflate.getClass();
        this.c = riVarInflate;
        setContentView(riVarInflate.getRoot());
        ((sbc) this.e.getValue()).b.e(this, new qc0(25, new g2c(this, 14)));
        ThemeStoreFragment themeStoreFragment = new ThemeStoreFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("type", 2);
        themeStoreFragment.setArguments(bundle2);
        ArrayList arrayList = this.d;
        arrayList.add(themeStoreFragment);
        ThemeStoreFragment themeStoreFragment2 = new ThemeStoreFragment();
        Bundle bundle3 = new Bundle();
        bundle3.putInt("type", 1);
        themeStoreFragment2.setArguments(bundle3);
        arrayList.add(themeStoreFragment2);
        ri riVar = this.c;
        if (riVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        riVar.d.setOnClickListener(new View.OnClickListener() { // from class: a8d
            public final void onClick(View view) {
                int i = ThemeStoreActivity.f;
                this.a.finish();
            }
        });
        ri riVar2 = this.c;
        if (riVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        riVar2.e.setOnClickListener(new View.OnClickListener() { // from class: b8d
            public final void onClick(View view) {
                int i = ThemeStoreActivity.f;
                ThemeStoreActivity themeStoreActivity = this.a;
                themeStoreActivity.startActivity(new Intent(themeStoreActivity, ThemeBackpackActivity.class));
            }
        });
        ri riVar3 = this.c;
        if (riVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        riVar3.b.setOnClickListener(new View.OnClickListener() { // from class: c8d
            public final void onClick(View view) {
                int i = ThemeStoreActivity.f;
                ThemeStoreActivity themeStoreActivity = this.a;
                mod modVar = (mod) ((sbc) themeStoreActivity.e.getValue()).b.d();
                if (modVar != null) {
                    Intent intent = new Intent(themeStoreActivity, GiveAwayGoodsActivity.class);
                    intent.putExtra("DATA", modVar);
                    themeStoreActivity.startActivity(intent);
                }
            }
        });
        ri riVar4 = this.c;
        if (riVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        riVar4.a.setOnClickListener(new View.OnClickListener() { // from class: d8d
            public final void onClick(View view) {
                int i = ThemeStoreActivity.f;
                ThemeStoreActivity themeStoreActivity = this.a;
                mod modVar = (mod) ((sbc) themeStoreActivity.e.getValue()).b.d();
                if (modVar != null) {
                    String string = themeStoreActivity.getString(R.string.buy_mail_item, new Object[]{String.valueOf(modVar.getGoldPrice()), modVar.getName(), modVar.getEffectiveTime()});
                    string.getClass();
                    jm3 dialogManager = themeStoreActivity.getDialogManager();
                    if (dialogManager != null) {
                        dialogManager.m(string, true, new sq8(27, themeStoreActivity, modVar));
                    }
                }
            }
        });
        final ri riVar5 = this.c;
        if (riVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ViewPager2 viewPager2 = riVar5.j;
        viewPager2.setOffscreenPageLimit(arrayList.size());
        viewPager2.setAdapter(new yac(this, 4));
        viewPager2.registerOnPageChangeCallback(new g8d(this));
        riVar5.h.setOnClickListener(new View.OnClickListener() { // from class: e8d
            public final void onClick(View view) {
                int i = ThemeStoreActivity.f;
                riVar5.j.setCurrentItem(0);
            }
        });
        riVar5.i.setOnClickListener(new View.OnClickListener() { // from class: f8d
            public final void onClick(View view) {
                int i = ThemeStoreActivity.f;
                riVar5.j.setCurrentItem(1);
            }
        });
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
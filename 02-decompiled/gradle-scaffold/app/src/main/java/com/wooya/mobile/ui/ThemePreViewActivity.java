package com.wooya.mobile.ui;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.transition.Explode;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.ext.ActivityExtKt;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.home.ThemeConfigBean;
import com.tongdaxing.xchat_core.home.ThemeConfigJsonBean;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.ui.ThemePreViewActivity;
import com.wooya.mobile.ui.widget.tab.TabView;
import defpackage.ef;
import defpackage.i56;
import defpackage.mod;
import defpackage.y7d;
import defpackage.yac;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(DressUpPresenter.class)
public final class ThemePreViewActivity extends Hilt_ThemePreViewActivity<i56, DressUpPresenter> implements i56, w66, fzc {
    public static final /* synthetic */ int j = 0;
    public int f;
    public ef g;
    public ThemeConfigBean h;
    public final SparseArray i = new SparseArray();

    public final ef R0() {
        ef efVar = this.g;
        if (efVar != null) {
            return efVar;
        }
        Intrinsics.h("_binding");
        throw null;
    }

    @Override // defpackage.i56
    public final void Y4() {
        pia.S(this);
    }

    @Override // defpackage.i56
    public final void Z1(mod modVar) {
        BaseApplication.INSTANCE.getViewModel(AppViewModel.class).updateAppTheme(this.h);
        finish();
    }

    public final void g(int i) {
        R0().h.setCurrentItem(i);
    }

    public final boolean needMarginBottomBar() {
        return false;
    }

    @Override // com.wooya.mobile.ui.Hilt_ThemePreViewActivity
    public final void onCreate(Bundle bundle) {
        boe zneVar;
        boe zneVar2;
        ThemeConfigBean themeConfigBean;
        Bundle extras;
        super.onCreate(bundle);
        getWindow().setEnterTransition(new Explode());
        getWindow().setAllowEnterTransitionOverlap(true);
        ef efVarInflate = ef.inflate(getLayoutInflater());
        efVarInflate.getClass();
        this.g = efVarInflate;
        setContentView(efVarInflate.getRoot());
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.h = (ThemeConfigBean) lff.r(extras, "theme", ThemeConfigBean.class);
        }
        TabView tabView = R0().d;
        tabView.set_delegate(this);
        tabView.J(this.f);
        R0().g.setOnScrollListener(new h3b(this, 28));
        R0().b.setOnClickListener(new View.OnClickListener() { // from class: w7d
            public final void onClick(View view) {
                ThemePreViewActivity themePreViewActivity = this.a;
                ThemeConfigBean themeConfigBean2 = themePreViewActivity.h;
                if (themeConfigBean2 != null) {
                    if (themeConfigBean2.getOwning() || themeConfigBean2.getType() != 1) {
                        BaseApplication.INSTANCE.getViewModel(AppViewModel.class).updateAppTheme(themePreViewActivity.h);
                        SingleToastUtil.showToast(R.string.save_success);
                        themePreViewActivity.getOnBackPressedDispatcher().c();
                        return;
                    }
                    mod.Companion.getClass();
                    mod modVarB = lod.b(themeConfigBean2);
                    String string = themePreViewActivity.getString(R.string.buy_mail_item, new Object[]{String.valueOf(modVarB.getGoldPrice()), modVarB.getName(), modVarB.getEffectiveTime()});
                    string.getClass();
                    jm3 dialogManager = themePreViewActivity.getDialogManager();
                    if (dialogManager != null) {
                        dialogManager.m(string, true, new sq8(26, themePreViewActivity, modVarB));
                    }
                }
            }
        });
        R0().a.setOnClickListener(new View.OnClickListener() { // from class: x7d
            public final void onClick(View view) {
                int i = ThemePreViewActivity.j;
                this.a.getOnBackPressedDispatcher().c();
            }
        });
        ThemeConfigBean themeConfigBean2 = this.h;
        if (themeConfigBean2 != null) {
            sv8 appTheme = BaseApplication.INSTANCE.getViewModel(AppViewModel.class).getAppTheme();
            if (themeConfigBean2.getId() == ((appTheme == null || (themeConfigBean = (ThemeConfigBean) appTheme.d()) == null) ? -1 : themeConfigBean.getId())) {
                R0().b.setText(R.string.theme_store_using);
            } else if (!themeConfigBean2.getOwning() && themeConfigBean2.getType() == 1) {
                R0().b.setText(R.string.theme_store_buyuse);
            }
            String bottomBackgroundSvga = themeConfigBean2.getBottomBackgroundSvga();
            if (bottomBackgroundSvga == null || bottomBackgroundSvga.length() <= 0 || !themeConfigBean2.getBackgroundUseSvga()) {
                String bottomBackground = themeConfigBean2.getBottomBackground();
                if (bottomBackground != null && bottomBackground.length() > 0) {
                    CommonViewExtKt.setGone(R0().f);
                    CommonViewExtKt.setVisible(R0().c);
                    com.tongdaxing.erban.libcommon.glide.a.E(R0().c, themeConfigBean2.getBottomBackground(), 0);
                }
            } else {
                CommonViewExtKt.setVisible(R0().f);
                CommonViewExtKt.setGone(R0().c);
                SVGAImageView sVGAImageView = R0().f;
                sVGAImageView.getClass();
                a9b.e(sVGAImageView, themeConfigBean2.getBottomBackgroundSvga(), (SvgaLoading.SourceType) null, false, 14);
            }
            String bottomDebutIcon = themeConfigBean2.getBottomDebutIcon();
            if (bottomDebutIcon != null && bottomDebutIcon.length() > 0) {
                com.tongdaxing.erban.libcommon.glide.a.E(R0().e, themeConfigBean2.getBottomDebutIcon(), R.mipmap.icon_main_start_room);
            }
            ThemeConfigJsonBean colorBean = themeConfigBean2.getColorBean();
            if (colorBean != null) {
                Window window = getWindow();
                e3c e3cVar = new e3c(getWindow().getDecorView());
                int i = Build.VERSION.SDK_INT;
                if (i >= 35) {
                    zneVar = new boe(window, e3cVar);
                } else if (i >= 30) {
                    zneVar = new aoe(window, e3cVar);
                } else {
                    zneVar = i >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
                }
                zneVar.M(colorBean.getStatusBar() == 1);
                Window window2 = getWindow();
                e3c e3cVar2 = new e3c(getWindow().getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 35) {
                    zneVar2 = new boe(window2, e3cVar2);
                } else if (i2 >= 30) {
                    zneVar2 = new aoe(window2, e3cVar2);
                } else {
                    zneVar2 = i2 >= 26 ? new zne(window2, e3cVar2) : new yne(window2, e3cVar2);
                }
                zneVar2.L(colorBean.getBottomBar() == 1);
            }
            ja7 ja7Var = R0().d.b;
            ja7Var.c.J(themeConfigBean2);
            ja7Var.b.J(themeConfigBean2);
            ja7Var.e.J(themeConfigBean2);
            ja7Var.d.J(themeConfigBean2);
        }
        R0().h.setAdapter(new yac(this, 3));
        R0().h.registerOnPageChangeCallback(new y7d(this));
        R0().h.setOffscreenPageLimit(4);
    }

    @Override // com.wooya.mobile.ui.Hilt_ThemePreViewActivity
    public final void onDestroy() {
        super.onDestroy();
        ActivityExtKt.removeActivityFromTransitionManager(this);
    }

    public final void onRestoreInstanceState(Bundle bundle) {
        bundle.getClass();
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        this.f = bundle.getInt("key_main_position");
    }

    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super/*com.hule.core.mvp.base.AbstractMvpActivity*/.onSaveInstanceState(bundle);
        bundle.putInt("key_main_position", this.f);
    }

    public final void n(int i) {
    }

    @Override // com.wooya.mobile.ui.Hilt_ThemePreViewActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
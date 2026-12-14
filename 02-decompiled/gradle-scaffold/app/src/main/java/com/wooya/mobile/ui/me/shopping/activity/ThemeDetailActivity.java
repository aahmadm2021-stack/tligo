package com.wooya.mobile.ui.me.shopping.activity;

import com.wooya.mobile.R;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a0;
import com.tongdaxing.erban.libcommon.glide.a;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.home.ThemeConfigBean;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.ui.ThemePreViewActivity;
import com.wooya.mobile.ui.me.shopping.activity.ThemeDetailActivity;
import com.wooya.mobile.ui.me.shopping.fragment.ThemeStoreFragment;
import defpackage.g2c;
import defpackage.i56;
import defpackage.mod;
import defpackage.pi;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@ev2(DressUpPresenter.class)
public final class ThemeDetailActivity extends BaseMvpActivity<i56, DressUpPresenter> implements i56, w66 {
    public static final /* synthetic */ int i = 0;
    public pi c;
    public ThemeConfigBean d;
    public final ArrayList e = new ArrayList();
    public float f;
    public boolean g;
    public boolean h;

    public final void L0(mod modVar) {
        String string = getString(R.string.buy_mail_item, new Object[]{String.valueOf(modVar.getGoldPrice()), modVar.getName(), modVar.getEffectiveTime()});
        string.getClass();
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.m(string, true, new sq8(25, this, modVar));
        }
    }

    @Override // defpackage.i56
    public final void Y4() {
        pia.S(this);
    }

    @Override // defpackage.i56
    public final void Z1(mod modVar) {
        BaseApplication.INSTANCE.getViewModel(AppViewModel.class).updateAppTheme(this.d);
        if (this.h) {
            finish();
        }
    }

    public final void onCreate(Bundle bundle) {
        Bundle extras;
        super.onCreate(bundle);
        pi piVarInflate = pi.inflate(getLayoutInflater());
        piVarInflate.getClass();
        this.c = piVarInflate;
        setContentView(piVarInflate.getRoot());
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.d = (ThemeConfigBean) lff.r(extras, "theme", ThemeConfigBean.class);
        }
        ThemeConfigBean themeConfigBean = this.d;
        if (themeConfigBean != null) {
            pi piVar = this.c;
            if (piVar == null) {
                Intrinsics.h("binding");
                throw null;
            }
            piVar.n.setText(themeConfigBean.getShowName());
            int id = themeConfigBean.getId();
            pi piVar2 = this.c;
            if (id == -1) {
                if (piVar2 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                a.s(piVar2.m, R.mipmap.ic_default_theme_cover);
                pi piVar3 = this.c;
                if (piVar3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                View view = piVar3.m;
                if (view != null) {
                    if (!UIUtils.isValidContext(view.getContext())) {
                        view = null;
                    }
                    if (view != null) {
                        try {
                            coil3.a aVarA = lyb.a(view.getContext());
                            ba6 ba6Var = new ba6(view.getContext());
                            ba6Var.c = R.mipmap.ic_default_theme_cover;
                            ia6.g(ba6Var, view);
                            ha6.a(ba6Var, true);
                            float dimension = view.getContext().getResources().getDimension(R.dimen.dp_10);
                            ha6.b(ba6Var, new cfd[]{new k4b(dimension, dimension, dimension, dimension)});
                            aVarA.a(ba6Var.a());
                        } catch (Exception e) {
                            e.printStackTrace();
                            Unit unit = Unit.a;
                        }
                    }
                }
                pi piVar4 = this.c;
                if (piVar4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                a.s(piVar4.g, R.mipmap.icon_main_home_select);
                pi piVar5 = this.c;
                if (piVar5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                a.s(piVar5.h, R.mipmap.icon_main_discover_pressed);
                pi piVar6 = this.c;
                if (piVar6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                a.s(piVar6.i, R.mipmap.icon_main_start_room);
                pi piVar7 = this.c;
                if (piVar7 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                a.s(piVar7.j, R.mipmap.icon_main_message_select);
                pi piVar8 = this.c;
                if (piVar8 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                a.s(piVar8.k, R.mipmap.icon_main_person_select);
            } else {
                if (piVar2 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                a.F(piVar2.m, themeConfigBean.getCover(), R.dimen.dp_10);
                pi piVar9 = this.c;
                if (piVar9 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                a.q(piVar9.g, themeConfigBean.getBottomHomepageClick());
                pi piVar10 = this.c;
                if (piVar10 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                a.q(piVar10.h, themeConfigBean.getBottomFollowClick());
                pi piVar11 = this.c;
                if (piVar11 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                a.q(piVar11.i, themeConfigBean.getBottomDebutIcon());
                pi piVar12 = this.c;
                if (piVar12 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                a.q(piVar12.j, themeConfigBean.getBottomMessageClick());
                pi piVar13 = this.c;
                if (piVar13 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                a.q(piVar13.k, themeConfigBean.getBottomPersonClick());
            }
            ThemeConfigBean themeConfigBean2 = (ThemeConfigBean) BaseApplication.INSTANCE.getViewModel(AppViewModel.class).getAppTheme().d();
            if (themeConfigBean.getId() == (themeConfigBean2 != null ? themeConfigBean2.getId() : -1)) {
                pi piVar14 = this.c;
                if (piVar14 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                piVar14.c.setText(R.string.theme_store_using);
            } else if (!themeConfigBean.getOwning() && themeConfigBean.getType() == 1) {
                pi piVar15 = this.c;
                if (piVar15 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                piVar15.c.setText(R.string.theme_store_buyuse);
            }
            if (themeConfigBean.getOwning() && themeConfigBean.getType() == 1) {
                pi piVar16 = this.c;
                if (piVar16 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(piVar16.b);
            }
            int type = themeConfigBean.getType();
            pi piVar17 = this.c;
            if (type == 2) {
                if (piVar17 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                piVar17.o.setText(getString(R.string.free));
            } else {
                if (piVar17 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                piVar17.o.setText(BasicConfig.INSTANCE.getStringFromId(R.string.store_product_price, new Object[]{String.valueOf(themeConfigBean.getGoldPrice()), String.valueOf(themeConfigBean.getEffective())}));
            }
        }
        pi piVar18 = this.c;
        if (piVar18 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        piVar18.b.setOnClickListener(new View.OnClickListener() { // from class: s7d
            public final void onClick(View view2) {
                ThemeDetailActivity themeDetailActivity = this.a;
                ThemeConfigBean themeConfigBean3 = themeDetailActivity.d;
                if (themeConfigBean3 != null) {
                    themeDetailActivity.h = false;
                    mod.Companion.getClass();
                    themeDetailActivity.L0(lod.b(themeConfigBean3));
                }
            }
        });
        pi piVar19 = this.c;
        if (piVar19 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        piVar19.l.setOnClickListener(new View.OnClickListener() { // from class: t7d
            public final void onClick(View view2) {
                int i2 = ThemeDetailActivity.i;
                this.a.finish();
            }
        });
        pi piVar20 = this.c;
        if (piVar20 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        piVar20.c.setOnClickListener(new View.OnClickListener() { // from class: u7d
            public final void onClick(View view2) {
                sv8 appTheme;
                ThemeConfigBean themeConfigBean3;
                ThemeDetailActivity themeDetailActivity = this.a;
                ThemeConfigBean themeConfigBean4 = themeDetailActivity.d;
                if (themeConfigBean4 != null) {
                    int id2 = 0;
                    if (themeConfigBean4.getId() == -1) {
                        AppViewModel viewModel = BaseApplication.INSTANCE.getViewModel(AppViewModel.class);
                        if (viewModel != null && (appTheme = viewModel.getAppTheme()) != null && (themeConfigBean3 = (ThemeConfigBean) appTheme.d()) != null) {
                            id2 = themeConfigBean3.getId();
                        }
                        DressUpPresenter mvpPresenter = themeDetailActivity.getMvpPresenter();
                        mvpPresenter.getClass();
                        mod.Companion.getClass();
                        mod modVarB = lod.b(themeConfigBean4);
                        modVarB.setUse(true);
                        modVarB.setId(id2);
                        DressUpPresenter.useDress$default(mvpPresenter, modVarB, 0L, 2, null);
                        if (viewModel != null) {
                            viewModel.updateAppTheme((ThemeConfigBean) null);
                        }
                        SingleToastUtil.showToast(R.string.save_success);
                        themeDetailActivity.finish();
                        return;
                    }
                    if (!themeConfigBean4.getOwning() && themeConfigBean4.getType() == 1) {
                        themeDetailActivity.h = true;
                        mod.Companion.getClass();
                        themeDetailActivity.L0(lod.b(themeConfigBean4));
                        return;
                    }
                    AppViewModel viewModel2 = BaseApplication.INSTANCE.getViewModel(AppViewModel.class);
                    if (viewModel2 != null) {
                        viewModel2.updateAppTheme(themeDetailActivity.d);
                    }
                    DressUpPresenter mvpPresenter2 = themeDetailActivity.getMvpPresenter();
                    mvpPresenter2.getClass();
                    mod.Companion.getClass();
                    mod modVarB2 = lod.b(themeConfigBean4);
                    modVarB2.setUse(false);
                    DressUpPresenter.useDress$default(mvpPresenter2, modVarB2, 0L, 2, null);
                    themeDetailActivity.finish();
                    SingleToastUtil.showToast(R.string.save_success);
                }
            }
        });
        pi piVar21 = this.c;
        if (piVar21 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        piVar21.f.setLayoutParams(new LinearLayout.LayoutParams(-1, n10.N(this)));
        Fragment fragmentE = getSupportFragmentManager().E("ThemeStoreFragment");
        if (fragmentE == null) {
            ThemeConfigBean themeConfigBean3 = this.d;
            int id2 = themeConfigBean3 != null ? themeConfigBean3.getId() : -1;
            Fragment themeStoreFragment = new ThemeStoreFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("type", -1);
            bundle2.putInt("extendId", id2);
            themeStoreFragment.setArguments(bundle2);
            fragmentE = themeStoreFragment;
        }
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        aVar.e(R.id.fl_recommend, fragmentE, "ThemeStoreFragment");
        aVar.i(true, true);
        pi piVar22 = this.c;
        if (piVar22 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        piVar22.a.setOnTouchCallBack(new g2c(this, 13));
        pi piVar23 = this.c;
        if (piVar23 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        piVar23.d.setOnClickListener(new View.OnClickListener() { // from class: v7d
            public final void onClick(View view2) {
                ThemeDetailActivity themeDetailActivity = this.a;
                ThemeConfigBean themeConfigBean4 = themeDetailActivity.d;
                Intent intent2 = new Intent(themeDetailActivity, ThemePreViewActivity.class);
                intent2.putExtra("theme", themeConfigBean4);
                themeDetailActivity.startActivity(intent2, ActivityOptions.makeSceneTransitionAnimation(themeDetailActivity, new Pair[0]).toBundle());
            }
        });
        pi piVar24 = this.c;
        if (piVar24 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        piVar24.f.setFocusableInTouchMode(true);
        pi piVar25 = this.c;
        if (piVar25 != null) {
            piVar25.f.setDescendantFocusability(393216);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.i56
    public final void v1(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            mod modVar = (mod) obj;
            ThemeConfigBean themeConfigBean = this.d;
            if (themeConfigBean == null || modVar.getId() != themeConfigBean.getId()) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        pi piVar = this.c;
        if (piVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(piVar.p);
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        Intrinsics.h("adapter");
        throw null;
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
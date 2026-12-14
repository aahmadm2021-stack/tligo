package com.wooya.mobile.ui.me.shopping.activity;

import com.wooya.mobile.R;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a0;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity;
import com.wooya.mobile.ui.me.shopping.fragment.GiveGoodsAttentionFragment;
import com.wooya.mobile.ui.me.shopping.fragment.GiveGoodsFriendsFragment;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import com.wooya.mobile.ui.widget.viewpager.RtlViewPagerFixed;
import defpackage.ce;
import defpackage.dr4;
import defpackage.i56;
import defpackage.iee;
import defpackage.lv0;
import defpackage.mod;
import defpackage.n82;
import defpackage.o82;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(DressUpPresenter.class)
public final class GiveAwayGoodsActivity extends BaseMvpActivity<i56, DressUpPresenter> implements i56, n82 {
    public static final /* synthetic */ int h = 0;
    public ce c;
    public mod d;
    public final ta7 e;
    public final ta7 f;
    public dr4 g;

    public GiveAwayGoodsActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i = 0;
        this.e = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: ct5
            public final /* synthetic */ GiveAwayGoodsActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                GiveAwayGoodsActivity giveAwayGoodsActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = GiveAwayGoodsActivity.h;
                        ArrayList arrayList = new ArrayList(2);
                        GiveGoodsFriendsFragment giveGoodsFriendsFragment = new GiveGoodsFriendsFragment();
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("isWrite", false);
                        giveGoodsFriendsFragment.setArguments(bundle);
                        giveGoodsFriendsFragment.g = giveAwayGoodsActivity.g;
                        arrayList.add(giveGoodsFriendsFragment);
                        GiveGoodsAttentionFragment giveGoodsAttentionFragment = new GiveGoodsAttentionFragment();
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("isWrite", false);
                        giveGoodsAttentionFragment.setArguments(bundle2);
                        giveGoodsAttentionFragment.g = giveAwayGoodsActivity.g;
                        arrayList.add(giveGoodsAttentionFragment);
                        return arrayList;
                    default:
                        int i4 = GiveAwayGoodsActivity.h;
                        ArrayList arrayList2 = new ArrayList(2);
                        arrayList2.add(new TabInfo(1, giveAwayGoodsActivity.getString(R.string.friend)));
                        arrayList2.add(new TabInfo(2, giveAwayGoodsActivity.getString(R.string.attention)));
                        return arrayList2;
                }
            }
        });
        final int i2 = 1;
        this.f = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: ct5
            public final /* synthetic */ GiveAwayGoodsActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                GiveAwayGoodsActivity giveAwayGoodsActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = GiveAwayGoodsActivity.h;
                        ArrayList arrayList = new ArrayList(2);
                        GiveGoodsFriendsFragment giveGoodsFriendsFragment = new GiveGoodsFriendsFragment();
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("isWrite", false);
                        giveGoodsFriendsFragment.setArguments(bundle);
                        giveGoodsFriendsFragment.g = giveAwayGoodsActivity.g;
                        arrayList.add(giveGoodsFriendsFragment);
                        GiveGoodsAttentionFragment giveGoodsAttentionFragment = new GiveGoodsAttentionFragment();
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("isWrite", false);
                        giveGoodsAttentionFragment.setArguments(bundle2);
                        giveGoodsAttentionFragment.g = giveAwayGoodsActivity.g;
                        arrayList.add(giveGoodsAttentionFragment);
                        return arrayList;
                    default:
                        int i5 = GiveAwayGoodsActivity.h;
                        ArrayList arrayList2 = new ArrayList(2);
                        arrayList2.add(new TabInfo(1, giveAwayGoodsActivity.getString(R.string.friend)));
                        arrayList2.add(new TabInfo(2, giveAwayGoodsActivity.getString(R.string.attention)));
                        return arrayList2;
                }
            }
        });
        this.g = new dr4(this, 10);
    }

    @Override // defpackage.i56
    public final void Y4() {
        pia.S(this);
    }

    @Override // defpackage.n82
    public final void c(int i) {
        ce ceVar = this.c;
        if (ceVar != null) {
            ceVar.c.x(i, true);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ce ceVarInflate = ce.inflate(getLayoutInflater());
        ceVarInflate.getClass();
        this.c = ceVarInflate;
        setContentView(ceVarInflate.getRoot());
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.d = (mod) lff.r(extras, "DATA", mod.class);
        }
        ce ceVar = this.c;
        if (ceVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        MagicIndicator magicIndicator = ceVar.a;
        r82 r82Var = new r82(this);
        o82 o82Var = new o82((List) this.f.getValue());
        o82Var.k = Typeface.defaultFromStyle(1);
        o82Var.l = this;
        o82Var.e = R.color.mm_theme;
        o82Var.j = 18;
        r82Var.setAdapter(o82Var);
        r82Var.setAdjustMode(true);
        magicIndicator.setNavigator(r82Var);
        ce ceVar2 = this.c;
        if (ceVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RtlViewPagerFixed rtlViewPagerFixed = ceVar2.c;
        a0 supportFragmentManager = getSupportFragmentManager();
        ta7 ta7Var = this.e;
        rtlViewPagerFixed.setAdapter(new lv0(supportFragmentManager, (List) ta7Var.getValue()));
        rtlViewPagerFixed.setOffscreenPageLimit(((List) ta7Var.getValue()).size());
        ce ceVar3 = this.c;
        if (ceVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        iee.a(ceVar3.a, ceVar3.c);
        ce ceVar4 = this.c;
        if (ceVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = ceVar4.b;
        appToolBar.getClass();
        back(appToolBar);
    }

    public final void onDestroy() {
        this.g = null;
        super.onDestroy();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
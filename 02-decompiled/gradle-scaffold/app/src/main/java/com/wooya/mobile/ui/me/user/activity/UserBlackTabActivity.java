package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.FragmentExtKt;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.me.presenter.BlackPresenter;
import com.wooya.mobile.ui.me.user.fragment.BlackListFragment;
import com.wooya.mobile.ui.me.user.fragment.BlackVideoTabFragment;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.b9d;
import defpackage.g2c;
import defpackage.gs7;
import defpackage.iee;
import defpackage.n82;
import defpackage.o82;
import defpackage.s46;
import defpackage.ti;
import defpackage.yac;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(BlackPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 * Other-User / Visitor Signals: UserBlackTabActivity
 * Domain Role Signals: UserBlackTabActivity
 */
public final class UserBlackTabActivity extends BaseMvpActivity<s46, BlackPresenter> implements n82, s46 {
    public static final /* synthetic */ int f = 0;
    public ti c;
    public final ArrayList d = new ArrayList();
    public final ta7 e = kotlin.a.a(LazyThreadSafetyMode.NONE, new b9d(this, 3));

    @Override // defpackage.n82
    public final void c(int i) {
        ti tiVar = this.c;
        if (tiVar != null) {
            tiVar.d.setCurrentItem(i);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ti tiVarInflate = ti.inflate(getLayoutInflater());
        tiVarInflate.getClass();
        this.c = tiVarInflate;
        setContentView(tiVarInflate.a);
        ti tiVar = this.c;
        if (tiVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(tiVar.b, new g2c(this, 22));
        Fragment fragment = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f0");
        if (fragment == null) {
            Bundle bundleF = gs7.f(0, "type");
            Fragment blackListFragment = new BlackListFragment();
            blackListFragment.setArguments(bundleF);
            fragment = blackListFragment;
        }
        ArrayList arrayList = this.d;
        arrayList.add(fragment);
        Fragment fragment2 = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f1");
        if (fragment2 == null) {
            Bundle bundleF2 = gs7.f(1, "type");
            Fragment blackListFragment2 = new BlackListFragment();
            blackListFragment2.setArguments(bundleF2);
            fragment2 = blackListFragment2;
        }
        arrayList.add(fragment2);
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null && cacheLoginUserInfo.checkBroadcast()) {
            Object blackVideoTabFragment = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f2");
            if (blackVideoTabFragment == null) {
                blackVideoTabFragment = new BlackVideoTabFragment();
            }
            arrayList.add(blackVideoTabFragment);
        }
        o82 o82Var = new o82((List) this.e.getValue());
        o82Var.h = 6.0f;
        o82Var.g = 16.0f;
        o82Var.l = this;
        o82Var.d = R.color.color_999999;
        o82Var.c = 20.0f;
        o82Var.f = R.color.mm_theme;
        o82Var.e = R.color.color_333333;
        o82Var.j = 16;
        ti tiVar2 = this.c;
        if (tiVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        MagicIndicator magicIndicator = tiVar2.c;
        r82 r82Var = new r82(this);
        r82Var.setAdapter(o82Var);
        r82Var.setAdjustMode(true);
        magicIndicator.setNavigator(r82Var);
        ti tiVar3 = this.c;
        if (tiVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        tiVar3.d.setAdapter(new yac(this, 5));
        ti tiVar4 = this.c;
        if (tiVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        tiVar4.d.setOffscreenPageLimit(arrayList.size());
        ti tiVar5 = this.c;
        if (tiVar5 != null) {
            iee.b(tiVar5.c, tiVar5.d);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
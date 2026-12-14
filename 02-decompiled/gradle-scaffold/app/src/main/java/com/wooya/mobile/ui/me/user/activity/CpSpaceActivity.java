package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.base.BaseMvvmFragment;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.relation.UserRelationBindBean;
import com.tongdaxing.xchat_core.user.bean.relation.UserRelationGradleInfoRewardBean;
import com.tongdaxing.xchat_core.user.bean.user.MinUserInfo;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.wooya.mobile.ui.me.user.activity.CpSpaceActivity;
import com.wooya.mobile.ui.me.user.dialog.CpSpaceHelpDialog;
import com.wooya.mobile.ui.me.user.dialog.CpSpaceHelpTab;
import com.wooya.mobile.ui.me.user.dialog.UserRelationYearSetDialog;
import com.wooya.mobile.ui.me.user.fragment.CpSpaceFragment;
import com.wooya.mobile.ui.me.user.fragment.RelationSpaceFragment;
import defpackage.br2;
import defpackage.fb;
import defpackage.kea;
import defpackage.qt9;
import defpackage.te;
import defpackage.tq2;
import defpackage.vla;
import defpackage.wla;
import defpackage.xy0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.h0;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: Other User / Visitor View, VIP / Noble / CP Couple / Paid Access
 * Other-User / Visitor Signals: otherUid
 * Domain Role Signals: CpSpaceActivity, CpSpaceHelpDialog, CpSpaceHelpTab, CpSpaceFragment, cpSpaceActivity, cpSpaceFragment
 * Key Role Branches:
 *   - L615 [VIP / CP / Paid]: if (cpSpaceActivity.isDestroyed() || cpSpaceActivity.isFinishing()) {
 */

public final class CpSpaceActivity extends Hilt_CpSpaceActivity implements kea, qt9 {
    public static final /* synthetic */ int t = 0;
    public fb f;
    public tq2 g;
    public final ta7 j;
    public final ta7 k;
    public final ta7 l;
    public final ta7 m;
    public final ta7 n;
    public final ta7 o;
    public boolean p;
    public long r;
    public final ta7 s;
    public final ArrayList h = new ArrayList();
    public final ug i = registerForActivityResult(new tg(1), new xy0(this, 24));
    public int q = -1;

    public CpSpaceActivity() {
        final int i = 1;
        final int i2 = 2;
        this.j = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0(this) { // from class: yq2
            public final /* synthetic */ CpSpaceActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                CpSpaceActivity cpSpaceActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = CpSpaceActivity.t;
                        return Integer.valueOf(cpSpaceActivity.getIntent().getIntExtra("TARGET_TAB", 0));
                    case 1:
                        int i5 = CpSpaceActivity.t;
                        return Boolean.valueOf(cpSpaceActivity.d1() == fo2.c(IAuthCore.class).getCurrentAccount().getUid());
                    case 2:
                        int i6 = CpSpaceActivity.t;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new TabInfo(1, cpSpaceActivity.getString(R.string.relation_1)));
                        arrayList.add(new TabInfo(2, cpSpaceActivity.getString(R.string.relation_2)));
                        arrayList.add(new TabInfo(3, cpSpaceActivity.getString(R.string.relation_3)));
                        arrayList.add(new TabInfo(4, cpSpaceActivity.getString(R.string.relation_4)));
                        return arrayList;
                    case 3:
                        int i7 = CpSpaceActivity.t;
                        String stringExtra = cpSpaceActivity.getIntent().getStringExtra("cpId");
                        return stringExtra == null ? UiStateKt.toastDefault : stringExtra;
                    case 4:
                        int i8 = CpSpaceActivity.t;
                        return Long.valueOf(cpSpaceActivity.getIntent().getLongExtra("uid", 0L));
                    case 5:
                        int i9 = CpSpaceActivity.t;
                        return Long.valueOf(cpSpaceActivity.getIntent().getLongExtra("otherUid", 0L));
                    default:
                        int i10 = CpSpaceActivity.t;
                        return Integer.valueOf(cpSpaceActivity.getIntent().getIntExtra("ENTER_TYPE", 0));
                }
            }
        });
        final int i3 = 3;
        this.k = kotlin.a.b(new Function0(this) { // from class: yq2
            public final /* synthetic */ CpSpaceActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                CpSpaceActivity cpSpaceActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = CpSpaceActivity.t;
                        return Integer.valueOf(cpSpaceActivity.getIntent().getIntExtra("TARGET_TAB", 0));
                    case 1:
                        int i6 = CpSpaceActivity.t;
                        return Boolean.valueOf(cpSpaceActivity.d1() == fo2.c(IAuthCore.class).getCurrentAccount().getUid());
                    case 2:
                        int i7 = CpSpaceActivity.t;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new TabInfo(1, cpSpaceActivity.getString(R.string.relation_1)));
                        arrayList.add(new TabInfo(2, cpSpaceActivity.getString(R.string.relation_2)));
                        arrayList.add(new TabInfo(3, cpSpaceActivity.getString(R.string.relation_3)));
                        arrayList.add(new TabInfo(4, cpSpaceActivity.getString(R.string.relation_4)));
                        return arrayList;
                    case 3:
                        int i8 = CpSpaceActivity.t;
                        String stringExtra = cpSpaceActivity.getIntent().getStringExtra("cpId");
                        return stringExtra == null ? UiStateKt.toastDefault : stringExtra;
                    case 4:
                        int i9 = CpSpaceActivity.t;
                        return Long.valueOf(cpSpaceActivity.getIntent().getLongExtra("uid", 0L));
                    case 5:
                        int i10 = CpSpaceActivity.t;
                        return Long.valueOf(cpSpaceActivity.getIntent().getLongExtra("otherUid", 0L));
                    default:
                        int i11 = CpSpaceActivity.t;
                        return Integer.valueOf(cpSpaceActivity.getIntent().getIntExtra("ENTER_TYPE", 0));
                }
            }
        });
        final int i4 = 4;
        this.l = kotlin.a.b(new Function0(this) { // from class: yq2
            public final /* synthetic */ CpSpaceActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                CpSpaceActivity cpSpaceActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = CpSpaceActivity.t;
                        return Integer.valueOf(cpSpaceActivity.getIntent().getIntExtra("TARGET_TAB", 0));
                    case 1:
                        int i7 = CpSpaceActivity.t;
                        return Boolean.valueOf(cpSpaceActivity.d1() == fo2.c(IAuthCore.class).getCurrentAccount().getUid());
                    case 2:
                        int i8 = CpSpaceActivity.t;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new TabInfo(1, cpSpaceActivity.getString(R.string.relation_1)));
                        arrayList.add(new TabInfo(2, cpSpaceActivity.getString(R.string.relation_2)));
                        arrayList.add(new TabInfo(3, cpSpaceActivity.getString(R.string.relation_3)));
                        arrayList.add(new TabInfo(4, cpSpaceActivity.getString(R.string.relation_4)));
                        return arrayList;
                    case 3:
                        int i9 = CpSpaceActivity.t;
                        String stringExtra = cpSpaceActivity.getIntent().getStringExtra("cpId");
                        return stringExtra == null ? UiStateKt.toastDefault : stringExtra;
                    case 4:
                        int i10 = CpSpaceActivity.t;
                        return Long.valueOf(cpSpaceActivity.getIntent().getLongExtra("uid", 0L));
                    case 5:
                        int i11 = CpSpaceActivity.t;
                        return Long.valueOf(cpSpaceActivity.getIntent().getLongExtra("otherUid", 0L));
                    default:
                        int i12 = CpSpaceActivity.t;
                        return Integer.valueOf(cpSpaceActivity.getIntent().getIntExtra("ENTER_TYPE", 0));
                }
            }
        });
        final int i5 = 5;
        this.m = kotlin.a.b(new Function0(this) { // from class: yq2
            public final /* synthetic */ CpSpaceActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i6 = i5;
                CpSpaceActivity cpSpaceActivity = this.b;
                switch (i6) {
                    case 0:
                        int i7 = CpSpaceActivity.t;
                        return Integer.valueOf(cpSpaceActivity.getIntent().getIntExtra("TARGET_TAB", 0));
                    case 1:
                        int i8 = CpSpaceActivity.t;
                        return Boolean.valueOf(cpSpaceActivity.d1() == fo2.c(IAuthCore.class).getCurrentAccount().getUid());
                    case 2:
                        int i9 = CpSpaceActivity.t;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new TabInfo(1, cpSpaceActivity.getString(R.string.relation_1)));
                        arrayList.add(new TabInfo(2, cpSpaceActivity.getString(R.string.relation_2)));
                        arrayList.add(new TabInfo(3, cpSpaceActivity.getString(R.string.relation_3)));
                        arrayList.add(new TabInfo(4, cpSpaceActivity.getString(R.string.relation_4)));
                        return arrayList;
                    case 3:
                        int i10 = CpSpaceActivity.t;
                        String stringExtra = cpSpaceActivity.getIntent().getStringExtra("cpId");
                        return stringExtra == null ? UiStateKt.toastDefault : stringExtra;
                    case 4:
                        int i11 = CpSpaceActivity.t;
                        return Long.valueOf(cpSpaceActivity.getIntent().getLongExtra("uid", 0L));
                    case 5:
                        int i12 = CpSpaceActivity.t;
                        return Long.valueOf(cpSpaceActivity.getIntent().getLongExtra("otherUid", 0L));
                    default:
                        int i13 = CpSpaceActivity.t;
                        return Integer.valueOf(cpSpaceActivity.getIntent().getIntExtra("ENTER_TYPE", 0));
                }
            }
        });
        final int i6 = 6;
        this.n = kotlin.a.b(new Function0(this) { // from class: yq2
            public final /* synthetic */ CpSpaceActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i7 = i6;
                CpSpaceActivity cpSpaceActivity = this.b;
                switch (i7) {
                    case 0:
                        int i8 = CpSpaceActivity.t;
                        return Integer.valueOf(cpSpaceActivity.getIntent().getIntExtra("TARGET_TAB", 0));
                    case 1:
                        int i9 = CpSpaceActivity.t;
                        return Boolean.valueOf(cpSpaceActivity.d1() == fo2.c(IAuthCore.class).getCurrentAccount().getUid());
                    case 2:
                        int i10 = CpSpaceActivity.t;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new TabInfo(1, cpSpaceActivity.getString(R.string.relation_1)));
                        arrayList.add(new TabInfo(2, cpSpaceActivity.getString(R.string.relation_2)));
                        arrayList.add(new TabInfo(3, cpSpaceActivity.getString(R.string.relation_3)));
                        arrayList.add(new TabInfo(4, cpSpaceActivity.getString(R.string.relation_4)));
                        return arrayList;
                    case 3:
                        int i11 = CpSpaceActivity.t;
                        String stringExtra = cpSpaceActivity.getIntent().getStringExtra("cpId");
                        return stringExtra == null ? UiStateKt.toastDefault : stringExtra;
                    case 4:
                        int i12 = CpSpaceActivity.t;
                        return Long.valueOf(cpSpaceActivity.getIntent().getLongExtra("uid", 0L));
                    case 5:
                        int i13 = CpSpaceActivity.t;
                        return Long.valueOf(cpSpaceActivity.getIntent().getLongExtra("otherUid", 0L));
                    default:
                        int i14 = CpSpaceActivity.t;
                        return Integer.valueOf(cpSpaceActivity.getIntent().getIntExtra("ENTER_TYPE", 0));
                }
            }
        });
        final int i7 = 0;
        this.o = kotlin.a.b(new Function0(this) { // from class: yq2
            public final /* synthetic */ CpSpaceActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i8 = i7;
                CpSpaceActivity cpSpaceActivity = this.b;
                switch (i8) {
                    case 0:
                        int i9 = CpSpaceActivity.t;
                        return Integer.valueOf(cpSpaceActivity.getIntent().getIntExtra("TARGET_TAB", 0));
                    case 1:
                        int i10 = CpSpaceActivity.t;
                        return Boolean.valueOf(cpSpaceActivity.d1() == fo2.c(IAuthCore.class).getCurrentAccount().getUid());
                    case 2:
                        int i11 = CpSpaceActivity.t;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new TabInfo(1, cpSpaceActivity.getString(R.string.relation_1)));
                        arrayList.add(new TabInfo(2, cpSpaceActivity.getString(R.string.relation_2)));
                        arrayList.add(new TabInfo(3, cpSpaceActivity.getString(R.string.relation_3)));
                        arrayList.add(new TabInfo(4, cpSpaceActivity.getString(R.string.relation_4)));
                        return arrayList;
                    case 3:
                        int i12 = CpSpaceActivity.t;
                        String stringExtra = cpSpaceActivity.getIntent().getStringExtra("cpId");
                        return stringExtra == null ? UiStateKt.toastDefault : stringExtra;
                    case 4:
                        int i13 = CpSpaceActivity.t;
                        return Long.valueOf(cpSpaceActivity.getIntent().getLongExtra("uid", 0L));
                    case 5:
                        int i14 = CpSpaceActivity.t;
                        return Long.valueOf(cpSpaceActivity.getIntent().getLongExtra("otherUid", 0L));
                    default:
                        int i15 = CpSpaceActivity.t;
                        return Integer.valueOf(cpSpaceActivity.getIntent().getIntExtra("ENTER_TYPE", 0));
                }
            }
        });
        this.s = kotlin.a.b(new Function0(this) { // from class: yq2
            public final /* synthetic */ CpSpaceActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i8 = i;
                CpSpaceActivity cpSpaceActivity = this.b;
                switch (i8) {
                    case 0:
                        int i9 = CpSpaceActivity.t;
                        return Integer.valueOf(cpSpaceActivity.getIntent().getIntExtra("TARGET_TAB", 0));
                    case 1:
                        int i10 = CpSpaceActivity.t;
                        return Boolean.valueOf(cpSpaceActivity.d1() == fo2.c(IAuthCore.class).getCurrentAccount().getUid());
                    case 2:
                        int i11 = CpSpaceActivity.t;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new TabInfo(1, cpSpaceActivity.getString(R.string.relation_1)));
                        arrayList.add(new TabInfo(2, cpSpaceActivity.getString(R.string.relation_2)));
                        arrayList.add(new TabInfo(3, cpSpaceActivity.getString(R.string.relation_3)));
                        arrayList.add(new TabInfo(4, cpSpaceActivity.getString(R.string.relation_4)));
                        return arrayList;
                    case 3:
                        int i12 = CpSpaceActivity.t;
                        String stringExtra = cpSpaceActivity.getIntent().getStringExtra("cpId");
                        return stringExtra == null ? UiStateKt.toastDefault : stringExtra;
                    case 4:
                        int i13 = CpSpaceActivity.t;
                        return Long.valueOf(cpSpaceActivity.getIntent().getLongExtra("uid", 0L));
                    case 5:
                        int i14 = CpSpaceActivity.t;
                        return Long.valueOf(cpSpaceActivity.getIntent().getLongExtra("otherUid", 0L));
                    default:
                        int i15 = CpSpaceActivity.t;
                        return Integer.valueOf(cpSpaceActivity.getIntent().getIntExtra("ENTER_TYPE", 0));
                }
            }
        });
    }

    public final int b1() {
        return ((Number) this.o.getValue()).intValue();
    }

    @Override // defpackage.kea
    public final void c(int i) {
        s1(i);
        fb fbVar = this.f;
        if (fbVar != null) {
            fbVar.h.setCurrentItem(i);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final long d1() {
        return ((Number) this.l.getValue()).longValue();
    }

    @Override // defpackage.qt9
    public final void h1(int i) {
        s1(i);
        fb fbVar = this.f;
        if (fbVar != null) {
            fbVar.h.setCurrentItem(i);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void initiate() throws Throwable {
        boe zneVar;
        Throwable th;
        BaseMvvmFragment cpSpaceFragment;
        int i;
        int i2;
        Window window = getWindow();
        e3c e3cVar = new e3c(getWindow().getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            zneVar = new boe(window, e3cVar);
        } else if (i3 >= 30) {
            zneVar = new aoe(window, e3cVar);
        } else {
            zneVar = i3 >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
        }
        zneVar.L(true);
        this.p = getIntent().getBooleanExtra("onlyShowSelectTab", false);
        ta7 ta7Var = this.s;
        if (!((Boolean) ta7Var.getValue()).booleanValue()) {
            this.p = true;
        }
        fb fbVar = this.f;
        if (fbVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        fbVar.b.setOnClickListener(new View.OnClickListener() { // from class: xq2
            public final void onClick(View view) {
                int i4 = CpSpaceActivity.t;
                this.a.finish();
            }
        });
        fb fbVar2 = this.f;
        if (fbVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        fbVar2.d.setOnClickListener(new View.OnClickListener() { // from class: zq2
            public final void onClick(View view) {
                int i4 = CpSpaceActivity.t;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Anniversary_Settings_1810);
                new UserRelationYearSetDialog().show(this.a.getSupportFragmentManager(), "UserRelationYearSetDialog");
            }
        });
        fb fbVar3 = this.f;
        if (fbVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(fbVar3.d, ((Boolean) ta7Var.getValue()).booleanValue());
        fb fbVar4 = this.f;
        if (fbVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(fbVar4.f, !this.p);
        fb fbVar5 = this.f;
        if (fbVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(fbVar5.c, ((Boolean) ta7Var.getValue()).booleanValue());
        fb fbVar6 = this.f;
        if (fbVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        fbVar6.c.setOnClickListener(new View.OnClickListener() { // from class: ar2
            public final void onClick(View view) {
                CpSpaceActivity cpSpaceActivity = this.a;
                fb fbVar7 = cpSpaceActivity.f;
                if (fbVar7 != null) {
                    new CpSpaceHelpDialog(fbVar7.h.getCurrentItem() == 0 ? CpSpaceHelpTab.CP : CpSpaceHelpTab.OTHER, 2).show(cpSpaceActivity.getSupportFragmentManager(), "CpSpaceHelpDialog");
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        this.g = new tq2(this, (List) this.j.getValue());
        boolean z = this.p;
        ta7 ta7Var2 = this.n;
        ta7 ta7Var3 = this.k;
        ta7 ta7Var4 = this.m;
        ArrayList arrayList = this.h;
        if (z) {
            th = null;
            if (b1() == 0) {
                long jD1 = d1();
                String str = (String) ta7Var3.getValue();
                int iIntValue = ((Number) ta7Var2.getValue()).intValue();
                cpSpaceFragment = new CpSpaceFragment();
                Bundle bundle = new Bundle();
                bundle.putString("cpId", str);
                bundle.putLong("uid", jD1);
                bundle.putInt("ENTER_TYPE", iIntValue);
                cpSpaceFragment.setArguments(bundle);
            } else {
                int iB1 = b1();
                long jD2 = d1();
                long jLongValue = ((Number) ta7Var4.getValue()).longValue();
                BaseMvvmFragment relationSpaceFragment = new RelationSpaceFragment();
                Bundle bundleG = yo2.g(iB1, "relation_type", "otherUid", jLongValue);
                bundleG.putLong("uid", jD2);
                relationSpaceFragment.setArguments(bundleG);
                cpSpaceFragment = relationSpaceFragment;
            }
            arrayList.add(cpSpaceFragment);
            fb fbVar7 = this.f;
            if (fbVar7 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            AppCompatImageView appCompatImageView = fbVar7.c;
            int iB2 = b1();
            if (iB2 == 0) {
                i = R.mipmap.ic_cp_space_help0;
            } else if (iB2 != 1) {
                i = iB2 != 2 ? R.mipmap.ic_cp_space_help3 : R.mipmap.ic_cp_space_help2;
            } else {
                i = R.mipmap.ic_cp_space_help1;
            }
            appCompatImageView.setImageResource(i);
            fb fbVar8 = this.f;
            if (fbVar8 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            AppCompatImageView appCompatImageView2 = fbVar8.d;
            int iB3 = b1();
            if (iB3 == 0) {
                i2 = R.mipmap.ic_cp_space_set0;
            } else if (iB3 != 1) {
                i2 = iB3 != 2 ? R.mipmap.ic_cp_space_set3 : R.mipmap.ic_cp_space_set2;
            } else {
                i2 = R.mipmap.ic_cp_space_set1;
            }
            appCompatImageView2.setImageResource(i2);
        } else {
            long jD3 = d1();
            String str2 = (String) ta7Var3.getValue();
            int iIntValue2 = ((Number) ta7Var2.getValue()).intValue();
            CpSpaceFragment cpSpaceFragment2 = new CpSpaceFragment();
            th = null;
            Bundle bundle2 = new Bundle();
            bundle2.putString("cpId", str2);
            bundle2.putLong("uid", jD3);
            bundle2.putInt("ENTER_TYPE", iIntValue2);
            cpSpaceFragment2.setArguments(bundle2);
            arrayList.add(cpSpaceFragment2);
            arrayList.add(f0g.M(1, d1(), b1() == 1 ? ((Number) ta7Var4.getValue()).longValue() : 0L));
            arrayList.add(f0g.M(2, d1(), b1() == 2 ? ((Number) ta7Var4.getValue()).longValue() : 0L));
            arrayList.add(f0g.M(3, d1(), b1() == 3 ? ((Number) ta7Var4.getValue()).longValue() : 0L));
            fb fbVar9 = this.f;
            if (fbVar9 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            fbVar9.h.registerOnPageChangeCallback(new br2(this));
        }
        fb fbVar10 = this.f;
        if (fbVar10 == null) {
            Intrinsics.h("_binding");
            throw th;
        }
        ViewPager2 viewPager2 = fbVar10.h;
        viewPager2.setAdapter(new te((AppCompatActivity) this, 9));
        viewPager2.setOffscreenPageLimit(arrayList.size());
        r82 r82Var = new r82(this);
        tq2 tq2Var = this.g;
        if (tq2Var == null) {
            Intrinsics.h("indicatorAdapter");
            throw th;
        }
        r82Var.setAdapter(tq2Var);
        r82Var.setAdjustMode(true);
        fb fbVar11 = this.f;
        if (fbVar11 == null) {
            Intrinsics.h("_binding");
            throw th;
        }
        fbVar11.e.setNavigator(r82Var);
        if (b1() > 0 && !this.p) {
            o1(b1());
            fb fbVar12 = this.f;
            if (fbVar12 == null) {
                Intrinsics.h("_binding");
                throw th;
            }
            fbVar12.h.post(new r22(this, 9));
        }
        if (((Boolean) ta7Var.getValue()).booleanValue()) {
            return;
        }
        fo2.c(IUserCore.class).requestUserInfo(d1(), new HttpRequestCallBack<UserInfo>() { // from class: com.wooya.mobile.ui.me.user.activity.CpSpaceActivity.initiate.8
            public final void onSuccess(String str3, Object obj) {
                Object next;
                UserRelationGradleInfoRewardBean userRelationGradleInfoRewardBean;
                UserRelationGradleInfoRewardBean userRelationGradleInfoRewardBean2;
                ArrayList arrayList2;
                MinUserInfo relationUserVO;
                MinUserInfo relationUserVO2;
                String avatar;
                MinUserInfo relationUserVO3;
                String nick;
                MinUserInfo myUserVO;
                String avatar2;
                MinUserInfo myUserVO2;
                String nick2;
                List rewardList;
                List rewardList2;
                Object next2;
                List rewardList3;
                Object next3;
                UserInfo userInfo = (UserInfo) obj;
                CpSpaceActivity cpSpaceActivity = CpSpaceActivity.this;
                if (cpSpaceActivity.isDestroyed() || cpSpaceActivity.isFinishing()) { // [ROLE: VIP / CP / Paid]
                    return;
                }
                Iterator it = cpSpaceActivity.h.iterator();
                it.getClass();
                while (it.hasNext()) {
                    Object next4 = it.next();
                    next4.getClass();
                    RelationSpaceFragment relationSpaceFragment2 = (Fragment) next4;
                    if ((relationSpaceFragment2 instanceof RelationSpaceFragment) && userInfo != null) {
                        RelationSpaceFragment relationSpaceFragment3 = relationSpaceFragment2;
                        List chooseShowRelationUserInfos = userInfo.getChooseShowRelationUserInfos();
                        if (chooseShowRelationUserInfos != null) {
                            com.wooya.mobile.ui.me.user.viewmodel.c cVar = relationSpaceFragment3.a;
                            if (cVar == null) {
                                Intrinsics.h("relationViewModel");
                                throw null;
                            }
                            h0 h0Var = cVar.c;
                            Iterator it2 = chooseShowRelationUserInfos.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                                UserRelationBindBean userRelationBindBean = (UserRelationBindBean) next;
                                MinUserInfo relationUserVO4 = userRelationBindBean.getRelationUserVO();
                                if ((relationUserVO4 != null && relationUserVO4.getUid() == cVar.b) || (userRelationBindBean.getChooseShow() && userRelationBindBean.getRelationType() == cVar.a)) {
                                    break;
                                }
                            }
                            UserRelationBindBean userRelationBindBean2 = (UserRelationBindBean) next;
                            if (userRelationBindBean2 == null || (rewardList3 = userRelationBindBean2.getRewardList()) == null) {
                                userRelationGradleInfoRewardBean = null;
                            } else {
                                Iterator it3 = rewardList3.iterator();
                                do {
                                    if (!it3.hasNext()) {
                                        next3 = null;
                                        break;
                                    }
                                    next3 = it3.next();
                                } while (((UserRelationGradleInfoRewardBean) next3).getRewardType() != 3);
                                userRelationGradleInfoRewardBean = (UserRelationGradleInfoRewardBean) next3;
                            }
                            boolean z2 = true;
                            if (userRelationBindBean2 == null || (rewardList2 = userRelationBindBean2.getRewardList()) == null) {
                                userRelationGradleInfoRewardBean2 = null;
                            } else {
                                Iterator it4 = rewardList2.iterator();
                                do {
                                    if (!it4.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it4.next();
                                } while (((UserRelationGradleInfoRewardBean) next2).getRewardType() != 1);
                                userRelationGradleInfoRewardBean2 = (UserRelationGradleInfoRewardBean) next2;
                            }
                            if (userRelationBindBean2 == null || (rewardList = userRelationBindBean2.getRewardList()) == null) {
                                arrayList2 = new ArrayList();
                            } else {
                                arrayList2 = new ArrayList(z42.o(rewardList, 10));
                                Iterator it5 = rewardList.iterator();
                                while (it5.hasNext()) {
                                    arrayList2.add(com.wooya.mobile.ui.me.user.viewmodel.c.a((UserRelationGradleInfoRewardBean) it5.next(), false));
                                }
                            }
                            ArrayList arrayList3 = arrayList2;
                            while (true) {
                                Object value = h0Var.getValue();
                                if (h0Var.j(value, vla.a((vla) h0Var.getValue(), new wla(16, (userRelationBindBean2 == null || (myUserVO2 = userRelationBindBean2.getMyUserVO()) == null || (nick2 = myUserVO2.getNick()) == null) ? UiStateKt.toastDefault : nick2, (userRelationBindBean2 == null || (myUserVO = userRelationBindBean2.getMyUserVO()) == null || (avatar2 = myUserVO.getAvatar()) == null) ? UiStateKt.toastDefault : avatar2, userRelationGradleInfoRewardBean != null ? userRelationGradleInfoRewardBean.getUrl() : null, userRelationGradleInfoRewardBean != null ? userRelationGradleInfoRewardBean.getVggUrl() : null), new wla((userRelationBindBean2 == null || (relationUserVO = userRelationBindBean2.getRelationUserVO()) == null) ? 0L : relationUserVO.getUid(), (userRelationBindBean2 == null || (relationUserVO3 = userRelationBindBean2.getRelationUserVO()) == null || (nick = relationUserVO3.getNick()) == null) ? UiStateKt.toastDefault : nick, (userRelationBindBean2 == null || (relationUserVO2 = userRelationBindBean2.getRelationUserVO()) == null || (avatar = relationUserVO2.getAvatar()) == null) ? UiStateKt.toastDefault : avatar, userRelationGradleInfoRewardBean != null ? userRelationGradleInfoRewardBean.getUrl() : null, userRelationGradleInfoRewardBean != null ? userRelationGradleInfoRewardBean.getVggUrl() : null), userRelationBindBean2 != null ? z2 : false, (userRelationBindBean2 != null ? Integer.valueOf(userRelationBindBean2.getRelationBidingTime()) : null) + BasicConfig.INSTANCE.getStringFromId(R.string.tian), 0, 0, null, null, arrayList3, userRelationGradleInfoRewardBean2 != null ? com.wooya.mobile.ui.me.user.viewmodel.c.a(userRelationGradleInfoRewardBean2, false) : null, 8145))) {
                                    break;
                                } else {
                                    z2 = true;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }

            public final void onFailure(int i4, String str3) {
            }
        });
    }

    public final void o1(int i) {
        int i2;
        int i3;
        fb fbVar = this.f;
        if (fbVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = fbVar.c;
        if (i == 0) {
            i2 = R.mipmap.ic_cp_space_help0;
        } else if (i != 1) {
            i2 = i != 2 ? R.mipmap.ic_cp_space_help3 : R.mipmap.ic_cp_space_help2;
        } else {
            i2 = R.mipmap.ic_cp_space_help1;
        }
        appCompatImageView.setImageResource(i2);
        fb fbVar2 = this.f;
        if (fbVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatImageView appCompatImageView2 = fbVar2.d;
        if (i == 0) {
            i3 = R.mipmap.ic_cp_space_set0;
        } else if (i != 1) {
            i3 = i != 2 ? R.mipmap.ic_cp_space_set3 : R.mipmap.ic_cp_space_set2;
        } else {
            i3 = R.mipmap.ic_cp_space_set1;
        }
        appCompatImageView2.setImageResource(i3);
        tq2 tq2Var = this.g;
        if (tq2Var == null) {
            Intrinsics.h("indicatorAdapter");
            throw null;
        }
        tq2Var.d(i);
        fb fbVar3 = this.f;
        if (fbVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        fbVar3.e.c(i);
        if (i == 0) {
            fb fbVar4 = this.f;
            if (fbVar4 != null) {
                fbVar4.g.changeSolidColor(-419564038);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (i == 1) {
            fb fbVar5 = this.f;
            if (fbVar5 != null) {
                fbVar5.g.changeSolidColor(-420087299);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (i == 2) {
            fb fbVar6 = this.f;
            if (fbVar6 != null) {
                fbVar6.g.changeSolidColor(-419564038);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (i != 3) {
            return;
        }
        fb fbVar7 = this.f;
        if (fbVar7 != null) {
            fbVar7.g.changeSolidColor(-419562507);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void s1(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i != this.q || jCurrentTimeMillis - this.r >= 300) {
            this.q = i;
            this.r = jCurrentTimeMillis;
            if (i == 0) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Relationship_CP_Tab_1810);
                return;
            }
            if (i == 1) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Relationship_Close_Friends_Tab_1810);
            } else if (i == 2) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Relationship_Sister_Tab_1810);
            } else {
                if (i != 3) {
                    return;
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Relationship_Brother_Tab_1810);
            }
        }
    }

    public final View setContentView() {
        fb fbVarInflate = fb.inflate(getLayoutInflater());
        fbVarInflate.getClass();
        this.f = fbVarInflate;
        ConstraintLayout constraintLayout = fbVarInflate.a;
        constraintLayout.getClass();
        return constraintLayout;
    }
}
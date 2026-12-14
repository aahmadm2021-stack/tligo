package com.wooya.mobile.ui.club.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.FragmentExtKt;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.activity.BaseActivity;
import com.wooya.mobile.ui.club.activity.DynamicClubMembersActivity;
import com.wooya.mobile.ui.club.fragment.DynamicClubMembersFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.b63;
import defpackage.gs7;
import defpackage.h82;
import defpackage.iee;
import defpackage.j56;
import defpackage.te;
import defpackage.wc;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 */
public final class DynamicClubMembersActivity extends BaseActivity<j56, DynamicPresenter> implements j56, f82 {
    public static final /* synthetic */ int i = 0;
    public final ta7 d;
    public wc e;
    public h82 f;
    public final ta7 g;
    public final ArrayList h = new ArrayList();

    public DynamicClubMembersActivity() {
        final int i2 = 0;
        this.d = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0(this) { // from class: o14
            public final /* synthetic */ DynamicClubMembersActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                DynamicClubMembersActivity dynamicClubMembersActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = DynamicClubMembersActivity.i;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new TabInfo(0, dynamicClubMembersActivity.getString(R.string.club_members_tab1, new Object[]{UiStateKt.toastDefault})));
                        arrayList.add(new TabInfo(1, dynamicClubMembersActivity.getString(R.string.club_members_tab2, new Object[]{UiStateKt.toastDefault})));
                        arrayList.add(new TabInfo(2, dynamicClubMembersActivity.getString(R.string.club_members_tab3, new Object[]{UiStateKt.toastDefault})));
                        return arrayList;
                    default:
                        int i5 = DynamicClubMembersActivity.i;
                        DynamicClubBean parcelableExtra = dynamicClubMembersActivity.getIntent().getParcelableExtra("clubData");
                        if (parcelableExtra instanceof DynamicClubBean) {
                            return parcelableExtra;
                        }
                        return null;
                }
            }
        });
        final int i3 = 1;
        this.g = kotlin.a.b(new Function0(this) { // from class: o14
            public final /* synthetic */ DynamicClubMembersActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                DynamicClubMembersActivity dynamicClubMembersActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = DynamicClubMembersActivity.i;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new TabInfo(0, dynamicClubMembersActivity.getString(R.string.club_members_tab1, new Object[]{UiStateKt.toastDefault})));
                        arrayList.add(new TabInfo(1, dynamicClubMembersActivity.getString(R.string.club_members_tab2, new Object[]{UiStateKt.toastDefault})));
                        arrayList.add(new TabInfo(2, dynamicClubMembersActivity.getString(R.string.club_members_tab3, new Object[]{UiStateKt.toastDefault})));
                        return arrayList;
                    default:
                        int i6 = DynamicClubMembersActivity.i;
                        DynamicClubBean parcelableExtra = dynamicClubMembersActivity.getIntent().getParcelableExtra("clubData");
                        if (parcelableExtra instanceof DynamicClubBean) {
                            return parcelableExtra;
                        }
                        return null;
                }
            }
        });
    }

    public final void c(int i2) {
        wc wcVar = this.e;
        if (wcVar != null) {
            wcVar.e.setCurrentItem(i2);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        DynamicClubBean dynamicClubBeanS1;
        DynamicClubBean dynamicClubBeanS2;
        super.onCreate(bundle);
        wc wcVarInflate = wc.inflate(getLayoutInflater());
        wcVarInflate.getClass();
        this.e = wcVarInflate;
        setContentView(wcVarInflate.a);
        wc wcVar = this.e;
        if (wcVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wcVar.b.setOnClickListener(new View.OnClickListener() { // from class: n14
            public final void onClick(View view) {
                int i2 = DynamicClubMembersActivity.i;
                this.a.finish();
            }
        });
        h82 h82Var = new h82((ArrayList) this.d.getValue());
        h82Var.i = 6.0f;
        h82Var.h = 16.0f;
        h82Var.l = this;
        h82Var.d = R.color.mm_theme;
        this.f = h82Var;
        wc wcVar2 = this.e;
        if (wcVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wcVar2.d.setText(getString(R.string.club_members_title, new Object[]{UiStateKt.toastDefault}));
        wc wcVar3 = this.e;
        if (wcVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        MagicIndicator magicIndicator = wcVar3.c;
        DynamicClubBean dynamicClubBeanS3 = s1();
        CommonViewExtKt.visible(magicIndicator, (dynamicClubBeanS3 != null && dynamicClubBeanS3.getRoleType() == 1) || ((dynamicClubBeanS1 = s1()) != null && dynamicClubBeanS1.getRoleType() == 2));
        wc wcVar4 = this.e;
        if (wcVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        MagicIndicator magicIndicator2 = wcVar4.c;
        r82 r82Var = new r82(this);
        r82Var.setAdapter(this.f);
        r82Var.setAdjustMode(true);
        magicIndicator2.setNavigator(r82Var);
        DynamicClubMembersFragment dynamicClubMembersFragment = (DynamicClubMembersFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f0");
        if (dynamicClubMembersFragment == null) {
            DynamicClubBean dynamicClubBeanS4 = s1();
            Bundle bundleF = gs7.f(-1, "type");
            bundleF.putLong("clubId", dynamicClubBeanS4 != null ? dynamicClubBeanS4.getClubId() : 0L);
            bundleF.putParcelable("clubBean", dynamicClubBeanS4);
            dynamicClubMembersFragment = new DynamicClubMembersFragment();
            dynamicClubMembersFragment.setArguments(bundleF);
        }
        ArrayList arrayList = this.h;
        arrayList.add(dynamicClubMembersFragment);
        DynamicClubBean dynamicClubBeanS5 = s1();
        if ((dynamicClubBeanS5 != null && dynamicClubBeanS5.getRoleType() == 1) || ((dynamicClubBeanS2 = s1()) != null && dynamicClubBeanS2.getRoleType() == 2)) {
            DynamicClubMembersFragment dynamicClubMembersFragment2 = (DynamicClubMembersFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f1");
            if (dynamicClubMembersFragment2 == null) {
                DynamicClubBean dynamicClubBeanS6 = s1();
                Bundle bundleF2 = gs7.f(0, "type");
                bundleF2.putLong("clubId", dynamicClubBeanS6 != null ? dynamicClubBeanS6.getClubId() : 0L);
                bundleF2.putParcelable("clubBean", dynamicClubBeanS6);
                dynamicClubMembersFragment2 = new DynamicClubMembersFragment();
                dynamicClubMembersFragment2.setArguments(bundleF2);
            }
            arrayList.add(dynamicClubMembersFragment2);
            DynamicClubMembersFragment dynamicClubMembersFragment3 = (DynamicClubMembersFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f2");
            if (dynamicClubMembersFragment3 == null) {
                DynamicClubBean dynamicClubBeanS7 = s1();
                Bundle bundleF3 = gs7.f(1, "type");
                bundleF3.putLong("clubId", dynamicClubBeanS7 != null ? dynamicClubBeanS7.getClubId() : 0L);
                bundleF3.putParcelable("clubBean", dynamicClubBeanS7);
                dynamicClubMembersFragment3 = new DynamicClubMembersFragment();
                dynamicClubMembersFragment3.setArguments(bundleF3);
            }
            arrayList.add(dynamicClubMembersFragment3);
        }
        wc wcVar5 = this.e;
        if (wcVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wcVar5.e.setAdapter(new te((AppCompatActivity) this, 13));
        wc wcVar6 = this.e;
        if (wcVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        iee.b(wcVar6.c, wcVar6.e);
        wc wcVar7 = this.e;
        if (wcVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wcVar7.e.setOffscreenPageLimit(3);
        getSupportFragmentManager().g0("DynamicClubMembersFragment_RESULT", this, new b63(this, 5));
    }

    public final DynamicClubBean s1() {
        return (DynamicClubBean) this.g.getValue();
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
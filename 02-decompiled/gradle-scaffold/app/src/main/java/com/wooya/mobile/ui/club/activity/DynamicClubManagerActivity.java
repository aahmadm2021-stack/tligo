package com.wooya.mobile.ui.club.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.transition.Explode;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubListBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.FragmentExtKt;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.room.bean.LuckyPoundBannerInfo;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseActivity;
import com.wooya.mobile.ui.club.activity.DynamicClubCreateActivity;
import com.wooya.mobile.ui.club.activity.DynamicClubManagerActivity;
import com.wooya.mobile.ui.club.dialog.DynamicClubHelpDialog;
import com.wooya.mobile.ui.club.fragment.DynamicClubListFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.gs7;
import defpackage.h82;
import defpackage.iee;
import defpackage.j14;
import defpackage.j56;
import defpackage.mq2;
import defpackage.sq2;
import defpackage.te;
import defpackage.vc;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 */
public final class DynamicClubManagerActivity extends BaseActivity<j56, DynamicPresenter> implements j56, f82 {
    public static final /* synthetic */ int k = 0;
    public vc d;
    public final ta7 e = kotlin.a.b(new mq2(19));
    public final ug f = registerForActivityResult(new tg(1), new j14(this));
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public h82 i;
    public int j;

    @Override // defpackage.j56
    public final void J4(boolean z) {
        TabInfo tabInfo = new TabInfo(0, getString(R.string.club_manager_tab1));
        ArrayList arrayList = this.g;
        arrayList.add(tabInfo);
        DynamicClubListFragment dynamicClubListFragment = (DynamicClubListFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f0");
        if (dynamicClubListFragment == null) {
            Bundle bundleF = gs7.f(0, "type");
            DynamicClubListFragment dynamicClubListFragment2 = new DynamicClubListFragment();
            dynamicClubListFragment2.setArguments(bundleF);
            dynamicClubListFragment = dynamicClubListFragment2;
        }
        ArrayList arrayList2 = this.h;
        arrayList2.add(dynamicClubListFragment);
        if (z) {
            arrayList.add(new TabInfo(1, getString(R.string.club_manager_tab2)));
            DynamicClubListFragment dynamicClubListFragment3 = (DynamicClubListFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f1");
            if (dynamicClubListFragment3 == null) {
                Bundle bundleF2 = gs7.f(1, "type");
                DynamicClubListFragment dynamicClubListFragment4 = new DynamicClubListFragment();
                dynamicClubListFragment4.setArguments(bundleF2);
                dynamicClubListFragment3 = dynamicClubListFragment4;
            }
            arrayList2.add(dynamicClubListFragment3);
        }
        arrayList.add(new TabInfo(2, getString(R.string.club_manager_tab3)));
        DynamicClubListFragment dynamicClubListFragment5 = (DynamicClubListFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f2");
        if (dynamicClubListFragment5 == null) {
            Bundle bundleF3 = gs7.f(2, "type");
            DynamicClubListFragment dynamicClubListFragment6 = new DynamicClubListFragment();
            dynamicClubListFragment6.setArguments(bundleF3);
            dynamicClubListFragment5 = dynamicClubListFragment6;
        }
        arrayList2.add(dynamicClubListFragment5);
        h82 h82Var = new h82(arrayList);
        h82Var.i = 4.0f;
        h82Var.h = 18.0f;
        h82Var.l = this;
        h82Var.d = R.color.mm_theme;
        h82Var.g = -369806;
        this.i = h82Var;
        vc vcVar = this.d;
        if (vcVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        MagicIndicator magicIndicator = vcVar.h;
        r82 r82Var = new r82(this);
        r82Var.setAdapter(this.i);
        r82Var.setAdjustMode(true);
        magicIndicator.setNavigator(r82Var);
        vc vcVar2 = this.d;
        if (vcVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vcVar2.l.setOffscreenPageLimit(arrayList2.size());
        vc vcVar3 = this.d;
        if (vcVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView.Adapter adapter = vcVar3.l.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    public final void c(int i) {
        vc vcVar = this.d;
        if (vcVar != null) {
            vcVar.l.setCurrentItem(i, true);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        getWindow().setExitTransition(new Explode());
        super.onCreate(bundle);
        vc vcVarInflate = vc.inflate(getLayoutInflater());
        vcVarInflate.getClass();
        this.d = vcVarInflate;
        setContentView(vcVarInflate.a);
        vc vcVar = this.d;
        if (vcVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vcVar.e.setOnClickListener(new View.OnClickListener() { // from class: k14
            public final void onClick(View view) {
                int i = DynamicClubManagerActivity.k;
                this.a.finish();
            }
        });
        vc vcVar2 = this.d;
        if (vcVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vcVar2.g.setOnClickListener(new View.OnClickListener() { // from class: l14
            public final void onClick(View view) {
                DynamicClubManagerActivity dynamicClubManagerActivity = this.a;
                Bundle bundleF = gs7.f(((Number) dynamicClubManagerActivity.e.getValue()).intValue(), "color");
                DynamicClubHelpDialog dynamicClubHelpDialog = new DynamicClubHelpDialog();
                dynamicClubHelpDialog.setArguments(bundleF);
                dynamicClubHelpDialog.show(dynamicClubManagerActivity.getSupportFragmentManager(), "DynamicClubHelpDialog");
            }
        });
        vc vcVar3 = this.d;
        if (vcVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vcVar3.c.setOnClickListener(new View.OnClickListener() { // from class: m14
            public final void onClick(View view) {
                int i = DynamicClubManagerActivity.k;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_Create_Circle_Entrance_1700);
                DynamicClubManagerActivity dynamicClubManagerActivity = this.a;
                dynamicClubManagerActivity.f.a(new Intent(dynamicClubManagerActivity, DynamicClubCreateActivity.class));
            }
        });
        vc vcVar4 = this.d;
        if (vcVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(vcVar4.i, new sq2(this, 11));
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            vc vcVar5 = this.d;
            if (vcVar5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.g(vcVar5.d, cacheLoginUserInfo.avatar, false, 0, 6);
            vc vcVar6 = this.d;
            if (vcVar6 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.J(vcVar6.f, cacheLoginUserInfo.avatar);
            vc vcVar7 = this.d;
            if (vcVar7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vcVar7.j.setText(cacheLoginUserInfo.nick);
        }
        vc vcVar8 = this.d;
        if (vcVar8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vcVar8.l.setAdapter(new te((AppCompatActivity) this, 12));
        vc vcVar9 = this.d;
        if (vcVar9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        iee.b(vcVar9.h, vcVar9.l);
        getSupportFragmentManager().g0("DynamicClubListFragment_RESULT", this, new j14(this));
        final DynamicPresenter mvpPresenter = getMvpPresenter();
        g74 g74Var = mvpPresenter.a;
        HttpRequestCallBack<DynamicClubListBean> httpRequestCallBack = new HttpRequestCallBack<DynamicClubListBean>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$hasClubManager$1
            public final void onFailure(int i, String str) {
                j56 j56Var = (j56) mvpPresenter.getMvpView();
                if (j56Var != null) {
                    j56Var.J4(false);
                }
            }

            public final void onSuccess(String str, Object obj) {
                DynamicClubListBean dynamicClubListBean = (DynamicClubListBean) obj;
                j56 j56Var = (j56) mvpPresenter.getMvpView();
                if (j56Var != null) {
                    List list = dynamicClubListBean != null ? dynamicClubListBean.getList() : null;
                    j56Var.J4(!(list == null || list.isEmpty()));
                }
            }
        };
        g74Var.getClass();
        Map defaultParams = g74Var.getDefaultParams();
        defaultParams.put("pageNum", LuckyPoundBannerInfo.DEFAULT_ROCKET_GRADE);
        defaultParams.put("pageSize", LuckyPoundBannerInfo.DEFAULT_ROCKET_GRADE);
        g74Var.getRequest(UriProvider.clubGetManagerList(), defaultParams, httpRequestCallBack);
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
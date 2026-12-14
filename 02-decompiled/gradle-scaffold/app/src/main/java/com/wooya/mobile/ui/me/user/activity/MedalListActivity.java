package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.state.UiState;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.medal.MedalInfo;
import com.tongdaxing.xchat_core.user.bean.medal.MedalPit;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.activity.MedalListActivity;
import com.wooya.mobile.ui.me.user.fragment.MedalListFragment;
import defpackage.a78;
import defpackage.bw7;
import defpackage.f78;
import defpackage.g78;
import defpackage.hf;
import defpackage.hn2;
import defpackage.iee;
import defpackage.s78;
import defpackage.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
public final class MedalListActivity extends Hilt_MedalListActivity {
    public static final /* synthetic */ int j = 0;
    public hf h;
    public final ta7 f = kotlin.a.a(LazyThreadSafetyMode.NONE, new bw7(this, 6));
    public final h42 g = new h42(dka.a.b(s78.class), new g78(this, 1), new g78(this, 0), new g78(this, 2));
    public final ArrayList i = new ArrayList(2);

    public final s78 b1() {
        return (s78) this.g.getValue();
    }

    public final boolean blackStatusBar() {
        return false;
    }

    public final void initiate() {
        hf hfVar = this.h;
        if (hfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Group group = hfVar.a;
        s78 s78VarB1 = b1();
        ta7 ta7Var = this.f;
        int i = 0;
        group.setVisibility(s78VarB1.isMyself(((Number) ta7Var.getValue()).longValue()) ? 0 : 8);
        hf hfVar2 = this.h;
        if (hfVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = hfVar2.d;
        appToolBar.getClass();
        back(appToolBar);
        int i2 = 2;
        ArrayList arrayList = new ArrayList(2);
        int i3 = 1;
        arrayList.add(new TabInfo(1, getString(R.string.medal_type_1)));
        arrayList.add(new TabInfo(2, getString(R.string.medal_type_2)));
        Bundle bundleG = yo2.g(1, "TYPE", "UID", ((Number) ta7Var.getValue()).longValue());
        MedalListFragment medalListFragment = new MedalListFragment();
        medalListFragment.setArguments(bundleG);
        ArrayList arrayList2 = this.i;
        arrayList2.add(medalListFragment);
        Bundle bundleG2 = yo2.g(2, "TYPE", "UID", ((Number) ta7Var.getValue()).longValue());
        MedalListFragment medalListFragment2 = new MedalListFragment();
        medalListFragment2.setArguments(bundleG2);
        arrayList2.add(medalListFragment2);
        a78 a78Var = new a78(this, arrayList);
        a78Var.e = this;
        r82 r82Var = new r82(this);
        r82Var.setAdapter(a78Var);
        r82Var.setAdjustMode(true);
        hf hfVar3 = this.h;
        if (hfVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hfVar3.c.setNavigator(r82Var);
        hf hfVar4 = this.h;
        if (hfVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hfVar4.f.setAdapter(new hn2(getSupportFragmentManager(), arrayList2));
        hf hfVar5 = this.h;
        if (hfVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hfVar5.f.setOffscreenPageLimit(2);
        hf hfVar6 = this.h;
        if (hfVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        iee.a(hfVar6.c, hfVar6.f);
        hf hfVar7 = this.h;
        if (hfVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hfVar7.e.setOnClickListener(new View.OnClickListener() { // from class: d78
            public final void onClick(View view) {
                int i4 = MedalListActivity.j;
                final s78 s78VarB2 = this.a.b1();
                sv8 sv8Var = s78VarB2.m;
                Object objD = sv8Var.d();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.b(objD, bool)) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_wear_badge_v1480);
                    sv8Var.k(bool);
                    return;
                }
                s78VarB2.d.k(s78VarB2.a().showLoading());
                HashMap map = new HashMap();
                List list = (List) s78VarB2.h.d();
                if (list != null) {
                    ArrayList arrayList3 = new ArrayList(z42.o(list, 10));
                    int i5 = 0;
                    for (Object obj : list) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            y42.n();
                            throw null;
                        }
                        Object objD2 = s78VarB2.j.d();
                        objD2.getClass();
                        map.put(((MedalPit) ((List) objD2).get(i5)).getPitName(), Integer.valueOf(((MedalInfo) obj).getId()));
                        arrayList3.add(Unit.a);
                        i5 = i6;
                    }
                }
                fxd fxdVar = s78VarB2.a;
                HttpRequestCallBack<List<? extends MedalInfo>> httpRequestCallBack = new HttpRequestCallBack<List<? extends MedalInfo>>() { // from class: com.wooya.mobile.ui.me.viewmodels.MedalViewModel$saveWearMedals$2
                    public final void onFailure(int i7, String str) {
                        str.getClass();
                        s78 s78Var = s78VarB2;
                        s78Var.d.k(s78Var.a().dismissLoading(str));
                    }

                    public final void onSuccess(String str, Object obj2) {
                        str.getClass();
                        s78 s78Var = s78VarB2;
                        lpd lpdVar = s78Var.d;
                        UiState uiStateA = s78Var.a();
                        String stringFromId = BasicConfig.INSTANCE.getStringFromId(R.string.save_success);
                        stringFromId.getClass();
                        lpdVar.k(uiStateA.dismissLoading(stringFromId));
                        s78Var.m.k(Boolean.FALSE);
                    }
                };
                Map defaultParams = fxdVar.getDefaultParams();
                defaultParams.put("wearPosition", JsonParser.toJson(map));
                fxdVar.postRequest(UriProvider.requestMedalWear(), defaultParams, httpRequestCallBack);
            }
        });
        int i4 = 12;
        b1().i.e(this, new u(i4, new f78(this, i3)));
        b1().k.e(this, new u(i4, new f78(this, i2)));
        b1().n.e(this, new u(i4, new f78(this, 3)));
        b1().e.e(this, new u(i4, new f78(this, i)));
    }

    public final View setContentView() {
        hf hfVarInflate = hf.inflate(getLayoutInflater());
        hfVarInflate.getClass();
        this.h = hfVarInflate;
        View root = hfVarInflate.getRoot();
        root.getClass();
        return root;
    }
}
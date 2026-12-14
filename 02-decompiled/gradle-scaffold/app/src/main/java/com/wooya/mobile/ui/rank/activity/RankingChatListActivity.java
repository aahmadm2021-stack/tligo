package com.wooya.mobile.ui.rank.activity;

import com.wooya.mobile.R;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.AppGlobalVariableKt;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.rankinglist.IRankingListView;
import com.wooya.mobile.presenter.rankinglist.RankingListPresenter;
import com.wooya.mobile.ui.rank.fragment.RankingChatListFragment;
import com.wooya.mobile.ui.widget.view.GradientBgView;
import com.wooya.mobile.ui.widget.viewpager.RtlViewPagerFixed;
import defpackage.ag;
import defpackage.im5;
import defpackage.kea;
import defpackage.lea;
import defpackage.lv0;
import defpackage.qu9;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

@ev2(RankingListPresenter.class)
public final class RankingChatListActivity extends BaseMvpActivity<IRankingListView, RankingListPresenter> implements IRankingListView, kea {
    public static final /* synthetic */ int f = 0;
    public ag c;
    public final ArrayList d = y42.d(new int[][]{new int[]{-14678270, -2141311989}, new int[]{-14941664, -2133423844}});
    public final ta7 e = a.a(LazyThreadSafetyMode.NONE, new qu9(this, 7));

    public final boolean blackStatusBar() {
        return false;
    }

    @Override // defpackage.kea
    public final void c(int i) {
        ag agVar = this.c;
        if (agVar != null) {
            agVar.e.setCurrentItem(i);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ag agVarInflate = ag.inflate(getLayoutInflater());
        agVarInflate.getClass();
        this.c = agVarInflate;
        setContentView(agVarInflate.getRoot());
        ag agVar = this.c;
        if (agVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = agVar.c;
        appToolBar.getClass();
        back(appToolBar);
        ArrayList arrayList = new ArrayList();
        RankingChatListFragment rankingChatListFragment = new RankingChatListFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("bundle_type", 2);
        rankingChatListFragment.setArguments(bundle2);
        arrayList.add(rankingChatListFragment);
        RankingChatListFragment rankingChatListFragment2 = new RankingChatListFragment();
        Bundle bundle3 = new Bundle();
        int i = 1;
        bundle3.putInt("bundle_type", 1);
        rankingChatListFragment2.setArguments(bundle3);
        arrayList.add(rankingChatListFragment2);
        lea leaVar = new lea((List) this.e.getValue());
        leaVar.p = this;
        leaVar.d = R.color.white_alpha_80;
        leaVar.o = Typeface.DEFAULT_BOLD;
        leaVar.g = R.color.white;
        leaVar.e = new int[]{-13755883, -13755883};
        leaVar.c = 22.0f;
        leaVar.l = 1.0f;
        leaVar.k = 32.0f;
        leaVar.n = 14;
        r82 r82Var = new r82(this);
        r82Var.setAdapter(leaVar);
        ag agVar2 = this.c;
        if (agVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        agVar2.b.setNavigator(r82Var);
        lv0 lv0Var = new lv0(getSupportFragmentManager(), (List) arrayList);
        ag agVar3 = this.c;
        if (agVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        agVar3.e.setAdapter(lv0Var);
        ag agVar4 = this.c;
        if (agVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        agVar4.e.setOffscreenPageLimit(2);
        ag agVar5 = this.c;
        if (agVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        agVar5.e.b(new im5(this, i));
        ag agVar6 = this.c;
        if (agVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        GradientBgView gradientBgView = agVar6.d;
        ArrayList arrayList2 = this.d;
        gradientBgView.a(((int[]) arrayList2.get(0))[0], ((int[]) arrayList2.get(0))[1]);
        ag agVar7 = this.c;
        if (agVar7 != null) {
            AppGlobalVariableKt.loadResourceByOnlineId(agVar7.a, R.string.ic_room_audio_wealth_list_bg);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onDestroy() {
        ag agVar = this.c;
        if (agVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RtlViewPagerFixed rtlViewPagerFixed = agVar.e;
        ArrayList arrayList = ((ViewPager) rtlViewPagerFixed).R;
        if (arrayList != null) {
            arrayList.clear();
        }
        ((f5b) rtlViewPagerFixed).d0.clear();
        super.onDestroy();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
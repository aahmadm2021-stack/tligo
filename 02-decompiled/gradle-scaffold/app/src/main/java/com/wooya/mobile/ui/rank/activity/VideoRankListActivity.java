package com.wooya.mobile.ui.rank.activity;

import com.wooya.mobile.R;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.rank.RankPreloadModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.view.OnlineImageView;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.rankinglist.IRankingListView;
import com.wooya.mobile.presenter.rankinglist.RankingListPresenter;
import com.wooya.mobile.ui.widget.view.GradientBgView;
import com.wooya.mobile.ui.widget.viewpager.RtlViewPagerFixed;
import defpackage.b9d;
import defpackage.cj;
import defpackage.im5;
import defpackage.kea;
import defpackage.lea;
import defpackage.lv0;
import defpackage.qt9;
import defpackage.tq2;
import defpackage.uwd;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

@ev2(RankingListPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: isMine
 * Key Role Branches:
 *   - L93 [Self vs Other]: if (rankPreloadModelInit$default.isMine()) {
 *   - L126 [Self vs Other]: if (rankPreloadModel.isMine()) {
 *   - L141 [Self vs Other]: if (rankPreloadModel2.isMine()) {
 */
public final class VideoRankListActivity extends BaseMvpActivity<IRankingListView, RankingListPresenter> implements IRankingListView, kea, qt9 {
    public static final /* synthetic */ int g = 0;
    public RankPreloadModel c;
    public cj d;
    public final ArrayList e = y42.d(new int[][]{new int[]{-14678270, -2141311989}, new int[]{-14941664, -2133423844}});
    public final ta7 f = a.a(LazyThreadSafetyMode.NONE, new b9d(this, 21));

    public final boolean blackBottomBar() {
        return false;
    }

    public final boolean blackStatusBar() {
        return false;
    }

    @Override // defpackage.kea
    public final void c(int i) {
        cj cjVar = this.d;
        if (cjVar != null) {
            cjVar.f.setCurrentItem(i);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // defpackage.qt9
    public final void h1(int i) {
        cj cjVar = this.d;
        if (cjVar != null) {
            cjVar.f.setCurrentItem(i);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final boolean needMarginBottomBar() {
        return false;
    }

    public final void onCreate(Bundle bundle) {
        lea tq2Var;
        super.onCreate(bundle);
        cj cjVarInflate = cj.inflate(getLayoutInflater());
        cjVarInflate.getClass();
        this.d = cjVarInflate;
        setContentView(cjVarInflate.getRoot());
        RankPreloadModel rankPreloadModelInit$default = (RankPreloadModel) getIntent().getParcelableExtra("PRELOAD_MODEL");
        if (rankPreloadModelInit$default == null) {
            rankPreloadModelInit$default = RankPreloadModel.Companion.init$default(RankPreloadModel.Companion, 0L, 0L, false, 7, null);
        }
        this.c = rankPreloadModelInit$default;
        if (rankPreloadModelInit$default == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        if (rankPreloadModelInit$default.isMine()) { // [ROLE: Self vs Other]
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.dp_4);
            cj cjVar = this.d;
            if (cjVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            cjVar.d.setRadius(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            cj cjVar2 = this.d;
            if (cjVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            cjVar2.d.changeStrikeColor(-2188990);
            cj cjVar3 = this.d;
            if (cjVar3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            GradientBgView gradientBgView = cjVar3.e;
            gradientBgView.a = getResources().getDimension(R.dimen.dp_4);
            gradientBgView.invalidate();
            cj cjVar4 = this.d;
            if (cjVar4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            cjVar4.e.a(-14678270, -2141311989);
            RankPreloadModel rankPreloadModel = this.c;
            if (rankPreloadModel == null) {
                Intrinsics.h("_preloadModel");
                throw null;
            }
            if (rankPreloadModel.isMine()) { // [ROLE: Self vs Other]
                cj cjVar5 = this.d;
                if (cjVar5 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                cjVar5.getRoot().setBackgroundColor(-15398143);
            }
        }
        RankPreloadModel rankPreloadModel2 = this.c;
        if (rankPreloadModel2 == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        int i = 2;
        if (rankPreloadModel2.isMine()) { // [ROLE: Self vs Other]
            tq2Var = new tq2(this, y42.h(new TabInfo[]{new TabInfo(1, getString(R.string.gift_receiving)), new TabInfo(2, getString(R.string.gift_sending))}));
        } else {
            tq2Var = new lea(y42.h(new TabInfo[]{new TabInfo(1, getString(R.string.gift_receiving)), new TabInfo(2, getString(R.string.gift_sending))}));
            tq2Var.p = this;
            tq2Var.d = R.color.white_alpha_80;
            tq2Var.o = Typeface.DEFAULT_BOLD;
            tq2Var.g = R.color.white;
            tq2Var.e = new int[]{-13755883, -13755883};
            tq2Var.c = 22.0f;
            tq2Var.l = 1.0f;
            tq2Var.k = 32.0f;
            tq2Var.n = 14;
        }
        r82 r82Var = new r82(this);
        r82Var.setAdapter(tq2Var);
        cj cjVar6 = this.d;
        if (cjVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cjVar6.b.setNavigator(r82Var);
        lv0 lv0Var = new lv0(getSupportFragmentManager(), (List) this.f.getValue());
        cj cjVar7 = this.d;
        if (cjVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cjVar7.f.setAdapter(lv0Var);
        cj cjVar8 = this.d;
        if (cjVar8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cjVar8.f.setOffscreenPageLimit(2);
        cj cjVar9 = this.d;
        if (cjVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cjVar9.f.b(new im5(this, i));
        cj cjVar10 = this.d;
        if (cjVar10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        GradientBgView gradientBgView2 = cjVar10.e;
        ArrayList arrayList = this.e;
        gradientBgView2.a(((int[]) arrayList.get(0))[0], ((int[]) arrayList.get(0))[1]);
        cj cjVar11 = this.d;
        if (cjVar11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        OnlineImageView onlineImageView = cjVar11.a;
        RankPreloadModel rankPreloadModel3 = this.c;
        if (rankPreloadModel3 == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        onlineImageView.setResourceOnlineId(rankPreloadModel3.isMine() ? R.string.ic_video_room_rank_mine_bg1 : R.string.ic_video_room_rank_bg1);
        cj cjVar12 = this.d;
        if (cjVar12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = cjVar12.c;
        appToolBar.getClass();
        back(appToolBar);
        cj cjVar13 = this.d;
        if (cjVar13 != null) {
            cjVar13.c.setOnRightImgBtnClickListener(new uwd(this, 5));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onDestroy() {
        cj cjVar = this.d;
        if (cjVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RtlViewPagerFixed rtlViewPagerFixed = cjVar.f;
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
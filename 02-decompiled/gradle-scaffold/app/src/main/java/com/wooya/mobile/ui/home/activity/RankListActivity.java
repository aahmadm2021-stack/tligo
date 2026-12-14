package com.wooya.mobile.ui.home.activity;

import com.wooya.mobile.R;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.a0;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.juxiao.androidx.widget.AppToolBar;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.constant.Constants;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.rank.RankRegionInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.SpEvent;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.rank.RankListPresenter;
import com.wooya.mobile.presenter.rankinglist.IRankingListView;
import com.wooya.mobile.ui.home.activity.RankListActivity;
import com.wooya.mobile.ui.home.adpater.RankContributeAreaAdapter;
import com.wooya.mobile.ui.home.fragment.rank.rank.RankListFragment;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import defpackage.bea;
import defpackage.kea;
import defpackage.lea;
import defpackage.ov0;
import defpackage.qa2;
import defpackage.vda;
import defpackage.yf;
import defpackage.yp2;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(RankListPresenter.class)
public final class RankListActivity extends BaseMvpActivity<IRankingListView, RankListPresenter> implements IRankingListView, kea {
    public static final /* synthetic */ int o = 0;
    public yf c;
    public int d;
    public int e;
    public String f;
    public RankRegionInfo g;
    public ArrayList h;
    public final ArrayList i = y42.d(new int[][]{new int[]{-16045029, -14779586}, new int[]{-7906019, -2717412}, new int[]{-11203274, -5294996}, new int[]{-16707799, -15450233}, new int[]{-12580010, -6870121}, new int[]{-14018812, -7114725}});
    public final int[] j = {0, 1, 2, 3, 4, 5};
    public final String[] k = {"ranklist/ic_rank_contribute_reward1.svga", "ranklist/ic_rank_contribute_reward2.svga", "ranklist/ic_rank_contribute_reward3.svga", "ranklist/ic_rank_contribute_reward4.svga", "ranklist/ic_rank_contribute_reward5.svga", "ranklist/ic_rank_contribute_reward5.svga"};
    public final ta7 l;
    public final ta7 m;
    public final ta7 n;

    public RankListActivity() {
        final int i = 0;
        Function0 function0 = new Function0(this) { // from class: wda
            public final /* synthetic */ RankListActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                int i3 = 0;
                RankListActivity rankListActivity = this.b;
                int i4 = 1;
                switch (i2) {
                    case 0:
                        int i5 = RankListActivity.o;
                        tb4 tb4Var = new tb4(rankListActivity);
                        tb4Var.h(R.layout.dialog_layout_rank_contribute_area);
                        tb4Var.j = true;
                        tb4Var.c();
                        RecyclerView recyclerViewF = tb4Var.f(R.id.rv_list);
                        recyclerViewF.setLayoutManager(new LinearLayoutManager(rankListActivity));
                        DefaultItemAnimator itemAnimator = recyclerViewF.getItemAnimator();
                        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
                        if (defaultItemAnimator != null) {
                            defaultItemAnimator.setSupportsChangeAnimations(false);
                        }
                        recyclerViewF.setAdapter((RankContributeAreaAdapter) rankListActivity.m.getValue());
                        recyclerViewF.setHasFixedSize(true);
                        tb4Var.h = new a21(rankListActivity, i4);
                        return tb4Var;
                    case 1:
                        int i6 = RankListActivity.o;
                        List list = Constants.rankAreaList;
                        if (list != null) {
                            ArrayList arrayList = new ArrayList(z42.o(list, 10));
                            for (Object obj : list) {
                                int i7 = i3 + 1;
                                if (i3 < 0) {
                                    y42.n();
                                    throw null;
                                }
                                RankRegionInfo rankRegionInfo = (RankRegionInfo) obj;
                                RankRegionInfo rankRegionInfo2 = rankListActivity.g;
                                if (rankRegionInfo2 != null && rankRegionInfo.getRankRegion() == rankRegionInfo2.getRankRegion()) {
                                    rankListActivity.d = i3;
                                }
                                arrayList.add(Unit.a);
                                i3 = i7;
                            }
                        }
                        List list2 = Constants.rankAreaList;
                        list2.getClass();
                        int i8 = rankListActivity.d;
                        RankContributeAreaAdapter rankContributeAreaAdapter = new RankContributeAreaAdapter(R.layout.dialog_layout_rank_area_list_item, list2);
                        rankContributeAreaAdapter.a = i8;
                        rankContributeAreaAdapter.setOnItemClickListener(new vda(rankListActivity, i4));
                        return rankContributeAreaAdapter;
                    default:
                        int i9 = RankListActivity.o;
                        ArrayList arrayList2 = new ArrayList();
                        if (rankListActivity.getMvpPresenter().isGuildManager()) {
                            arrayList2.add(new TabInfo(0, rankListActivity.getString(R.string.agent)));
                        }
                        arrayList2.add(new TabInfo(1, rankListActivity.getString(R.string.wealth)));
                        arrayList2.add(new TabInfo(2, rankListActivity.getString(R.string.charm)));
                        arrayList2.add(new TabInfo(3, rankListActivity.getString(R.string.room)));
                        return arrayList2;
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.l = a.a(lazyThreadSafetyMode, function0);
        final int i2 = 1;
        this.m = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: wda
            public final /* synthetic */ RankListActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                int i4 = 0;
                RankListActivity rankListActivity = this.b;
                int i5 = 1;
                switch (i3) {
                    case 0:
                        int i6 = RankListActivity.o;
                        tb4 tb4Var = new tb4(rankListActivity);
                        tb4Var.h(R.layout.dialog_layout_rank_contribute_area);
                        tb4Var.j = true;
                        tb4Var.c();
                        RecyclerView recyclerViewF = tb4Var.f(R.id.rv_list);
                        recyclerViewF.setLayoutManager(new LinearLayoutManager(rankListActivity));
                        DefaultItemAnimator itemAnimator = recyclerViewF.getItemAnimator();
                        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
                        if (defaultItemAnimator != null) {
                            defaultItemAnimator.setSupportsChangeAnimations(false);
                        }
                        recyclerViewF.setAdapter((RankContributeAreaAdapter) rankListActivity.m.getValue());
                        recyclerViewF.setHasFixedSize(true);
                        tb4Var.h = new a21(rankListActivity, i5);
                        return tb4Var;
                    case 1:
                        int i7 = RankListActivity.o;
                        List list = Constants.rankAreaList;
                        if (list != null) {
                            ArrayList arrayList = new ArrayList(z42.o(list, 10));
                            for (Object obj : list) {
                                int i8 = i4 + 1;
                                if (i4 < 0) {
                                    y42.n();
                                    throw null;
                                }
                                RankRegionInfo rankRegionInfo = (RankRegionInfo) obj;
                                RankRegionInfo rankRegionInfo2 = rankListActivity.g;
                                if (rankRegionInfo2 != null && rankRegionInfo.getRankRegion() == rankRegionInfo2.getRankRegion()) {
                                    rankListActivity.d = i4;
                                }
                                arrayList.add(Unit.a);
                                i4 = i8;
                            }
                        }
                        List list2 = Constants.rankAreaList;
                        list2.getClass();
                        int i9 = rankListActivity.d;
                        RankContributeAreaAdapter rankContributeAreaAdapter = new RankContributeAreaAdapter(R.layout.dialog_layout_rank_area_list_item, list2);
                        rankContributeAreaAdapter.a = i9;
                        rankContributeAreaAdapter.setOnItemClickListener(new vda(rankListActivity, i5));
                        return rankContributeAreaAdapter;
                    default:
                        int i10 = RankListActivity.o;
                        ArrayList arrayList2 = new ArrayList();
                        if (rankListActivity.getMvpPresenter().isGuildManager()) {
                            arrayList2.add(new TabInfo(0, rankListActivity.getString(R.string.agent)));
                        }
                        arrayList2.add(new TabInfo(1, rankListActivity.getString(R.string.wealth)));
                        arrayList2.add(new TabInfo(2, rankListActivity.getString(R.string.charm)));
                        arrayList2.add(new TabInfo(3, rankListActivity.getString(R.string.room)));
                        return arrayList2;
                }
            }
        });
        final int i3 = 2;
        this.n = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: wda
            public final /* synthetic */ RankListActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                int i5 = 0;
                RankListActivity rankListActivity = this.b;
                int i6 = 1;
                switch (i4) {
                    case 0:
                        int i7 = RankListActivity.o;
                        tb4 tb4Var = new tb4(rankListActivity);
                        tb4Var.h(R.layout.dialog_layout_rank_contribute_area);
                        tb4Var.j = true;
                        tb4Var.c();
                        RecyclerView recyclerViewF = tb4Var.f(R.id.rv_list);
                        recyclerViewF.setLayoutManager(new LinearLayoutManager(rankListActivity));
                        DefaultItemAnimator itemAnimator = recyclerViewF.getItemAnimator();
                        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
                        if (defaultItemAnimator != null) {
                            defaultItemAnimator.setSupportsChangeAnimations(false);
                        }
                        recyclerViewF.setAdapter((RankContributeAreaAdapter) rankListActivity.m.getValue());
                        recyclerViewF.setHasFixedSize(true);
                        tb4Var.h = new a21(rankListActivity, i6);
                        return tb4Var;
                    case 1:
                        int i8 = RankListActivity.o;
                        List list = Constants.rankAreaList;
                        if (list != null) {
                            ArrayList arrayList = new ArrayList(z42.o(list, 10));
                            for (Object obj : list) {
                                int i9 = i5 + 1;
                                if (i5 < 0) {
                                    y42.n();
                                    throw null;
                                }
                                RankRegionInfo rankRegionInfo = (RankRegionInfo) obj;
                                RankRegionInfo rankRegionInfo2 = rankListActivity.g;
                                if (rankRegionInfo2 != null && rankRegionInfo.getRankRegion() == rankRegionInfo2.getRankRegion()) {
                                    rankListActivity.d = i5;
                                }
                                arrayList.add(Unit.a);
                                i5 = i9;
                            }
                        }
                        List list2 = Constants.rankAreaList;
                        list2.getClass();
                        int i10 = rankListActivity.d;
                        RankContributeAreaAdapter rankContributeAreaAdapter = new RankContributeAreaAdapter(R.layout.dialog_layout_rank_area_list_item, list2);
                        rankContributeAreaAdapter.a = i10;
                        rankContributeAreaAdapter.setOnItemClickListener(new vda(rankListActivity, i6));
                        return rankContributeAreaAdapter;
                    default:
                        int i11 = RankListActivity.o;
                        ArrayList arrayList2 = new ArrayList();
                        if (rankListActivity.getMvpPresenter().isGuildManager()) {
                            arrayList2.add(new TabInfo(0, rankListActivity.getString(R.string.agent)));
                        }
                        arrayList2.add(new TabInfo(1, rankListActivity.getString(R.string.wealth)));
                        arrayList2.add(new TabInfo(2, rankListActivity.getString(R.string.charm)));
                        arrayList2.add(new TabInfo(3, rankListActivity.getString(R.string.room)));
                        return arrayList2;
                }
            }
        });
    }

    public final void L0(boolean z) {
        yf yfVar = this.c;
        if (yfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(yfVar.b, "rotation", new float[]{z ? 0.0f : 180.0f, z ? 180.0f : 0.0f});
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
    }

    public final void R0() {
        List list = Constants.rankAreaList;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                s1();
                return;
            }
        }
        getDialogManager().p();
        getMvpPresenter().getRankAreaList();
    }

    public final int X0() {
        boolean zIsGuildManager = getMvpPresenter().isGuildManager();
        yf yfVar = this.c;
        if (yfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int currentItem = yfVar.h.getCurrentItem();
        if (currentItem == 0) {
            return zIsGuildManager ? 4 : 2;
        }
        if (currentItem == 1) {
            return zIsGuildManager ? 2 : 1;
        }
        if (currentItem == 2) {
            return zIsGuildManager ? 1 : 3;
        }
        if (currentItem != 3) {
            return (currentItem == 4 && zIsGuildManager) ? 5 : 6;
        }
        return zIsGuildManager ? 3 : 5;
    }

    public final List b1() {
        return (List) this.n.getValue();
    }

    public final boolean blackBottomBar() {
        return false;
    }

    public final boolean blackStatusBar() {
        return false;
    }

    @Override // defpackage.kea
    public final void c(int i) {
        yf yfVar = this.c;
        if (yfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yfVar.h.setCurrentItem(i);
        o1();
    }

    public final void d1(int i) {
        if (b1().size() < (getMvpPresenter().isGuildManager() ? 6 : 4)) {
            return;
        }
        boolean zIsGuildManager = getMvpPresenter().isGuildManager();
        String[] strArr = this.k;
        String str = zIsGuildManager ? strArr[i] : strArr[i + 1];
        yf yfVar = this.c;
        if (yfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SVGAImageView sVGAImageView = yfVar.c;
        sVGAImageView.getClass();
        a9b.e(sVGAImageView, str, SvgaLoading.SourceType.ASSET, false, 12);
    }

    public final boolean needMarginBottomBar() {
        return false;
    }

    public final void o1() {
        String str;
        switch (X0()) {
            case 1:
                str = FirebaseEventId.click_charm;
                break;
            case 2:
                str = FirebaseEventId.click_wealth;
                break;
            case 3:
                str = FirebaseEventId.click_room;
                break;
            case 4:
                str = FirebaseEventId.click_agency;
                break;
            case 5:
                str = FirebaseEventId.click_game;
                break;
            case 6:
                str = FirebaseEventId.Ranking_list_click_records_rank;
                break;
            default:
                str = UiStateKt.toastDefault;
                break;
        }
        if (str.length() == 0) {
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent(str);
    }

    public final void onCreate(Bundle bundle) {
        boe zneVar;
        super.onCreate(bundle);
        yf yfVarInflate = yf.inflate(getLayoutInflater());
        yfVarInflate.getClass();
        this.c = yfVarInflate;
        setContentView(yfVarInflate.getRoot());
        Intent intent = getIntent();
        int i = 0;
        this.e = intent != null ? intent.getIntExtra("initShowPageIndex", 0) : 0;
        Intent intent2 = getIntent();
        this.f = intent2 != null ? intent2.getStringExtra("initGameMark") : null;
        yp2.a.a();
        yf yfVar = this.c;
        if (yfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(yfVar.c);
        Window window = getWindow();
        e3c e3cVar = new e3c(getWindow().getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            zneVar = new boe(window, e3cVar);
        } else if (i2 >= 30) {
            zneVar = new aoe(window, e3cVar);
        } else {
            zneVar = i2 >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
        }
        zneVar.L(false);
        try {
            RankRegionInfo rankRegionInfo = (RankRegionInfo) JsonParser.fromJson((String) ml2.t(UiStateKt.toastDefault, SpEvent.last_click_rank_area), RankRegionInfo.class);
            this.g = rankRegionInfo;
            if (rankRegionInfo != null) {
                yf yfVar2 = this.c;
                if (yfVar2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                yfVar2.f.setText(rankRegionInfo.getName());
            }
        } catch (Exception unused) {
        }
        if (this.g == null) {
            this.g = new RankRegionInfo(-1, getString(R.string.global));
        }
        yf yfVar3 = this.c;
        if (yfVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yfVar3.f.setOnClickListener(new View.OnClickListener() { // from class: xda
            public final void onClick(View view) {
                int i3 = RankListActivity.o;
                this.a.R0();
            }
        });
        yf yfVar4 = this.c;
        if (yfVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yfVar4.b.setOnClickListener(new View.OnClickListener() { // from class: yda
            public final void onClick(View view) {
                int i3 = RankListActivity.o;
                this.a.R0();
            }
        });
        yf yfVar5 = this.c;
        if (yfVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yfVar5.c.setOnClickListener(new View.OnClickListener() { // from class: zda
            public final void onClick(View view) {
                int currentItem;
                int i3 = RankListActivity.o;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_reward);
                RankListActivity rankListActivity = this.a;
                boolean zIsGuildManager = rankListActivity.getMvpPresenter().isGuildManager();
                yf yfVar6 = rankListActivity.c;
                if (zIsGuildManager) {
                    if (yfVar6 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    currentItem = yfVar6.h.getCurrentItem();
                } else {
                    if (yfVar6 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    currentItem = yfVar6.h.getCurrentItem() + 1;
                }
                int i4 = CommonWebViewActivity.S;
                f18.H0(rankListActivity, BaseUrl.buildRankListRule(rankListActivity.getMvpPresenter().isGuildManager(), rankListActivity.j[currentItem]));
            }
        });
        yf yfVar6 = this.c;
        if (yfVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = yfVar6.e;
        appToolBar.getClass();
        back(appToolBar);
        lea leaVar = new lea(b1());
        leaVar.p = this;
        leaVar.d = R.color.white_alpha_50;
        leaVar.o = Typeface.DEFAULT_BOLD;
        leaVar.g = R.color.white;
        if (getMvpPresenter().isGuildManager()) {
            leaVar.e = new int[]{-16045798, -3438819, -11398091, -16379090, -9693073, -13887484};
        } else {
            leaVar.e = new int[]{-3438819, -11398091, -16379090, -9693073, -13887484};
        }
        leaVar.c = 22.0f;
        leaVar.l = 1.0f;
        leaVar.k = 32.0f;
        leaVar.n = 14;
        r82 r82Var = new r82(this);
        r82Var.setAdapter(leaVar);
        yf yfVar7 = this.c;
        if (yfVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yfVar7.d.setNavigator(r82Var);
        yf yfVar8 = this.c;
        if (yfVar8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ViewPager2 viewPager2 = yfVar8.h;
        viewPager2.registerOnPageChangeCallback(new bea(this));
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        ArrayList arrayList = this.h;
        int i3 = 2;
        if (arrayList == null || arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            if (getMvpPresenter().isGuildManager()) {
                RankListFragment rankListFragment = new RankListFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putInt("BUNDLE_RANK_TYPE", 4);
                rankListFragment.setArguments(bundle2);
                arrayList2.add(rankListFragment);
            }
            RankListFragment rankListFragment2 = new RankListFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putInt("BUNDLE_RANK_TYPE", 2);
            rankListFragment2.setArguments(bundle3);
            arrayList2.add(rankListFragment2);
            RankListFragment rankListFragment3 = new RankListFragment();
            Bundle bundle4 = new Bundle();
            bundle4.putInt("BUNDLE_RANK_TYPE", 1);
            rankListFragment3.setArguments(bundle4);
            arrayList2.add(rankListFragment3);
            RankListFragment rankListFragment4 = new RankListFragment();
            Bundle bundle5 = new Bundle();
            bundle5.putInt("BUNDLE_RANK_TYPE", 3);
            rankListFragment4.setArguments(bundle5);
            arrayList2.add(rankListFragment4);
            this.h = arrayList2;
        }
        ArrayList arrayList3 = this.h;
        arrayList3.getClass();
        viewPager2.setAdapter(new ov0(supportFragmentManager, arrayList3, b1(), getLifecycle()));
        viewPager2.setOffscreenPageLimit(b1().size());
        if (!getMvpPresenter().isGuildManager()) {
            int i4 = this.e - 1;
            this.e = i4;
            if (i4 < 0) {
                this.e = 0;
            }
        }
        viewPager2.setCurrentItem(this.e);
        boolean zIsGuildManager = getMvpPresenter().isGuildManager();
        int i5 = this.e;
        ArrayList arrayList4 = this.i;
        if (!zIsGuildManager) {
            int i6 = i5 + 1;
            if (i6 >= 0 && i6 < arrayList4.size()) {
                yf yfVar9 = this.c;
                if (yfVar9 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                yfVar9.g.a(((int[]) arrayList4.get(i6))[0], ((int[]) arrayList4.get(i6))[1]);
            }
        } else if (i5 >= 0 && i5 < arrayList4.size()) {
            yf yfVar10 = this.c;
            if (yfVar10 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            yfVar10.g.a(((int[]) arrayList4.get(this.e))[0], ((int[]) arrayList4.get(this.e))[1]);
        }
        d1(0);
        o1();
        hxb<Boolean> showGameEnter = getMvpPresenter().getShowGameEnter();
        showGameEnter.getClass();
        vdb vdbVar = feb.b;
        u00.w(TimeUnit.MILLISECONDS, "unit is null");
        u00.w(vdbVar, "scheduler is null");
        qa2 qa2Var = new qa2(i3, showGameEnter, vdbVar);
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new vda(new z9a(this, 5), i), io.reactivex.internal.functions.a.e);
        qa2Var.d(consumerSingleObserver);
        addDisposable(consumerSingleObserver);
    }

    public final void onDestroy() {
        yp2.a.b();
        super.onDestroy();
    }

    @Override // com.wooya.mobile.presenter.rankinglist.IRankingListView
    public final void onGetRankAreaListResult() {
        s1();
    }

    public final void s1() {
        L0(true);
        tb4 tb4Var = (tb4) this.l.getValue();
        yf yfVar = this.c;
        if (yfVar != null) {
            tb4Var.j(yfVar.f, 2, iff.Q(this) ? 3 : 4, iff.Q(this) ? -40 : 40, 20);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
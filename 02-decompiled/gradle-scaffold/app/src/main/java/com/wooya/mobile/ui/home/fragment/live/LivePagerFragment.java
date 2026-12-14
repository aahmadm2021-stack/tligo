package com.wooya.mobile.ui.home.fragment.live;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import androidx.lifecycle.Lifecycle$State;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.AccountInfo;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.VideoRoomTagInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.home.ThemeConfigBean;
import com.tongdaxing.xchat_core.home.signin.SignInAwardsResultBean;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.initial.InitCoreClient;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.user.bean.letter.OfficialLetterBean;
import com.tongdaxing.xchat_core.user.bean.relation.UserRelationAnniversaryListBean;
import com.tongdaxing.xchat_core.user.bean.relation.UserRelationBindBean;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserClient;
import com.tongdaxing.xchat_core.view.PageIndicatorView;
import com.wooya.mobile.presenter.home.HomePresenter;
import com.wooya.mobile.presenter.home.IHomeView;
import com.wooya.mobile.room.activity.RoomFrameLoopActivity;
import com.wooya.mobile.ui.MainActivity;
import com.wooya.mobile.ui.home.fragment.BaseThemeFragment;
import com.wooya.mobile.ui.home.fragment.live.LivePagerFragment;
import com.wooya.mobile.ui.home.widget.HomeRelationBannerView;
import com.wooya.mobile.ui.widget.home.HomeBannerViewPager;
import defpackage.a9b;
import defpackage.at0;
import defpackage.b16;
import defpackage.c16;
import defpackage.cf5;
import defpackage.co2;
import defpackage.e16;
import defpackage.ef6;
import defpackage.ep;
import defpackage.ev2;
import defpackage.fo2;
import defpackage.hbe;
import defpackage.hxb;
import defpackage.iff;
import defpackage.jm3;
import defpackage.jo;
import defpackage.kw3;
import defpackage.mn7;
import defpackage.n10;
import defpackage.nh7;
import defpackage.nxb;
import defpackage.pc5;
import defpackage.pn7;
import defpackage.qh7;
import defpackage.r23;
import defpackage.r82;
import defpackage.rn7;
import defpackage.sn7;
import defpackage.t20;
import defpackage.ta7;
import defpackage.w82;
import defpackage.wva;
import defpackage.y42;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.single.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@ev2(HomePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: currentUid
 * Key Role Branches:
 *   - L932 [Self vs Other]: if (currentRoomInfo.getUid() == currentUid) {
 */
public final class LivePagerFragment extends BaseThemeFragment<IHomeView, HomePresenter> implements IHomeView, c16, e16, wva {
    public UserRelationAnniversaryListBean c;
    public pc5 d;
    public r82 e;
    public int f;
    public mn7 h;
    public b16 i;
    public CountryInfo j;
    public int k;
    public List n;
    public boolean o;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean v;
    public long w;
    public final ta7 g = a.a(LazyThreadSafetyMode.NONE, new kw3(24));
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();
    public final ta7 p = a.b(new kw3(this, 25));
    public final ta7 q = a.b(new kw3(this, 26));
    public final pn7 u = new pn7(this);
    public boolean x = true;

    @Override // defpackage.wva
    public final void F3(CountryInfo countryInfo) throws IllegalStateException {
        b16 b16Var;
        this.j = countryInfo;
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putParcelable("NATION_COUNTRY", countryInfo);
        }
        if (!Z6() || (b16Var = this.i) == null) {
            return;
        }
        List list = b16Var.c;
        if (list != null && !list.isEmpty() && list.size() >= 2) {
            TabInfo tabInfo = (TabInfo) list.get(1);
            if (tabInfo.getId() == -1) {
                tabInfo.setName(countryInfo.getCountryName());
                w82 w82Var = (w82) ((SparseArray) b16Var.j.getValue()).get(tabInfo.getId());
                if (w82Var != null) {
                    w82Var.findViewById(R.id.tv_name_ind).setText(tabInfo.getName());
                }
            }
        }
        Fragment fragmentV6 = V6(-1);
        LivePagerNationStreamFragment livePagerNationStreamFragment = fragmentV6 instanceof LivePagerNationStreamFragment ? (LivePagerNationStreamFragment) fragmentV6 : null;
        if (livePagerNationStreamFragment == null || livePagerNationStreamFragment.isDetached() || livePagerNationStreamFragment.isRemoving() || !livePagerNationStreamFragment.isAdded()) {
            return;
        }
        livePagerNationStreamFragment.g = countryInfo;
        livePagerNationStreamFragment.setArguments(ep.h(new Pair("NATION_COUNTRY", countryInfo)));
        livePagerNationStreamFragment.e = 1;
        SSPullToRefreshLayout sSPullToRefreshLayout = livePagerNationStreamFragment.a;
        if (sSPullToRefreshLayout == null) {
            return;
        }
        sSPullToRefreshLayout.setRefreshing(true);
        livePagerNationStreamFragment.d7();
    }

    @Override // com.wooya.mobile.ui.home.fragment.BaseThemeFragment
    public final void R6(ThemeConfigBean themeConfigBean) {
        if (Z6()) {
            if (themeConfigBean == null) {
                pc5 pc5Var = this.d;
                if (pc5Var == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setGone(pc5Var.g);
                pc5 pc5Var2 = this.d;
                if (pc5Var2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setGone(pc5Var2.k);
                pc5 pc5Var3 = this.d;
                if (pc5Var3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                pc5Var3.l.setImageResource(R.mipmap.icon_home_search);
                pc5 pc5Var4 = this.d;
                if (pc5Var4 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                pc5Var4.h.setImageResource(R.mipmap.icon_home_rank);
                b16 b16Var = this.i;
                if (b16Var != null) {
                    b16Var.e(null);
                    return;
                }
                return;
            }
            String topBackgroundSvga = themeConfigBean.getTopBackgroundSvga();
            if (topBackgroundSvga == null || topBackgroundSvga.length() <= 0 || !themeConfigBean.getBackgroundUseSvga()) {
                String topBackground = themeConfigBean.getTopBackground();
                if (topBackground == null || topBackground.length() <= 0) {
                    pc5 pc5Var5 = this.d;
                    if (pc5Var5 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(pc5Var5.g);
                    pc5 pc5Var6 = this.d;
                    if (pc5Var6 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(pc5Var6.k);
                    pc5 pc5Var7 = this.d;
                    if (pc5Var7 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    SVGAImageView sVGAImageView = pc5Var7.k;
                    sVGAImageView.getClass();
                    a9b.e(sVGAImageView, null, null, false, 14);
                } else {
                    pc5 pc5Var8 = this.d;
                    if (pc5Var8 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    SVGAImageView sVGAImageView2 = pc5Var8.k;
                    sVGAImageView2.getClass();
                    a9b.e(sVGAImageView2, null, null, false, 14);
                    pc5 pc5Var9 = this.d;
                    if (pc5Var9 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(pc5Var9.g);
                    pc5 pc5Var10 = this.d;
                    if (pc5Var10 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    com.tongdaxing.erban.libcommon.glide.a.E(pc5Var10.g, themeConfigBean.getTopBackground(), 0);
                }
            } else {
                pc5 pc5Var11 = this.d;
                if (pc5Var11 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                SVGAImageView sVGAImageView3 = pc5Var11.k;
                sVGAImageView3.getClass();
                a9b.e(sVGAImageView3, themeConfigBean.getTopBackgroundSvga(), null, false, 14);
            }
            String topSearchIcon = themeConfigBean.getTopSearchIcon();
            if (topSearchIcon == null || topSearchIcon.length() <= 0) {
                pc5 pc5Var12 = this.d;
                if (pc5Var12 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                pc5Var12.l.setImageResource(R.mipmap.icon_home_search);
            } else {
                pc5 pc5Var13 = this.d;
                if (pc5Var13 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                com.tongdaxing.erban.libcommon.glide.a.E(pc5Var13.l, themeConfigBean.getTopSearchIcon(), R.mipmap.icon_home_search);
            }
            String topRankIcon = themeConfigBean.getTopRankIcon();
            if (topRankIcon == null || topRankIcon.length() <= 0) {
                pc5 pc5Var14 = this.d;
                if (pc5Var14 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                pc5Var14.h.setImageResource(R.mipmap.icon_home_rank);
            } else {
                pc5 pc5Var15 = this.d;
                if (pc5Var15 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                com.tongdaxing.erban.libcommon.glide.a.E(pc5Var15.h, themeConfigBean.getTopRankIcon(), R.mipmap.icon_home_rank);
            }
            b16 b16Var2 = this.i;
            if (b16Var2 != null) {
                b16Var2.e(themeConfigBean);
            }
        }
    }

    public final Fragment U6(int i) throws IllegalStateException {
        TabInfo tabInfo = (TabInfo) CollectionsKt.N(i, X6());
        if (tabInfo != null) {
            long id = tabInfo.getId();
            Fragment fragmentE = getChildFragmentManager().E("f" + id);
            if (fragmentE != null) {
                if (!fragmentE.isAdded()) {
                    fragmentE = null;
                }
                if (fragmentE != null) {
                    W6(fragmentE);
                    return fragmentE;
                }
            }
        }
        return null;
    }

    public final Fragment V6(int i) throws IllegalStateException {
        Fragment fragmentE = getChildFragmentManager().E("f" + i);
        if (fragmentE != null) {
            if (!fragmentE.isAdded()) {
                fragmentE = null;
            }
            if (fragmentE != null) {
                W6(fragmentE);
                return fragmentE;
            }
        }
        return null;
    }

    public final void W6(Fragment fragment) {
        if (fragment instanceof LivePagerMainStreamFragment) {
            LivePagerMainStreamFragment livePagerMainStreamFragment = (LivePagerMainStreamFragment) fragment;
            livePagerMainStreamFragment.g.setValue(livePagerMainStreamFragment, LivePagerMainStreamFragment.m[0], this);
            livePagerMainStreamFragment.j = new LivePagerFragment$bindLivePageCallbacks$1(this);
        } else if (fragment instanceof LivePagerGameTabFragment) {
            ((LivePagerGameTabFragment) fragment).e = new bindLivePageCallbacks.2(this);
        } else if (fragment instanceof LivePagerNationStreamFragment) {
            ((LivePagerNationStreamFragment) fragment).i = new LivePagerFragment$bindLivePageCallbacks$3(this);
        } else if (fragment instanceof LivePagerPKTabFragment) {
            ((LivePagerPKTabFragment) fragment).R6(new bindLivePageCallbacks.4(this));
        } else if (fragment instanceof LivePagerTagStreamFragment) {
            ((LivePagerTagStreamFragment) fragment).f7(new bindLivePageCallbacks.5(this));
        }
    }

    public final ArrayList X6() {
        return (ArrayList) this.g.getValue();
    }

    public final void Y6(long j, String str) throws IllegalStateException {
        Bundle bundle = new Bundle();
        int i = RoomFrameLoopActivity.H;
        oxa.a();
        oxa.e();
        bundle.putString("ACTION_OPEN_END", "ACTION_OPEN_SUD");
        oxa.c();
        bundle.putString("ACTION_OPEN_GAME_MARK", str);
        if (j == ((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid()) {
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            mxa.q(contextRequireContext, j, 3, (String) null, bundle, 56);
        } else {
            Context contextRequireContext2 = requireContext();
            contextRequireContext2.getClass();
            mxa.g(contextRequireContext2, j, 3, "", RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_USERPAGER(), bundle);
        }
    }

    public final boolean Z6() {
        nh7 nh7Var = (nh7) getViewLifecycleOwnerLiveData().d();
        return nh7Var != null && this.isCreateView && ((qh7) nh7Var.getLifecycle()).i.isAtLeast(Lifecycle$State.INITIALIZED);
    }

    public final void a7() {
        if (ef6.f == null) {
            synchronized (ef6.class) {
                try {
                    if (ef6.f == null) {
                        ef6.f = new ef6();
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ef6 ef6Var = ef6.f;
        ef6Var.getClass();
        ef6Var.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b7(List list) {
        b16 b16Var;
        Object next;
        if (Z6()) {
            ArrayList arrayListX6 = X6();
            pc5 pc5Var = this.d;
            if (pc5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            TabInfo tabInfo = (TabInfo) CollectionsKt.N(pc5Var.m.getCurrentItem(), arrayListX6);
            int id = tabInfo != null ? tabInfo.getId() : this.k;
            this.n = list;
            X6().clear();
            X6().add(new TabInfo(0, getString(R.string.hot_room)));
            CountryInfo userCountryInfo = this.j;
            if (userCountryInfo == null) {
                userCountryInfo = ((HomePresenter) getMvpPresenter()).getUserCountryInfo();
            }
            this.j = userCountryInfo;
            int i = -1;
            X6().add(new TabInfo(-1, userCountryInfo.getCountryName()));
            X6().add(new TabInfo(TabInfo.PK, "PK"));
            if (list != null) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((VideoRoomTagInfo) next).getId() != 20);
                VideoRoomTagInfo videoRoomTagInfo = (VideoRoomTagInfo) next;
                if (videoRoomTagInfo != null && this.v) {
                    X6().add(new TabInfo(20, videoRoomTagInfo.getName()));
                }
            }
            if (list == null || list.isEmpty()) {
                X6().add(new TabInfo(15, getString(R.string.chat_room)));
            } else {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    VideoRoomTagInfo videoRoomTagInfo2 = (VideoRoomTagInfo) it2.next();
                    if (videoRoomTagInfo2.getId() != 20) {
                        X6().add(new TabInfo(videoRoomTagInfo2.getId(), videoRoomTagInfo2.getName()));
                    }
                }
            }
            Context context = this.mContext;
            context.getClass();
            b16 b16Var2 = new b16(context, X6());
            b16Var2.e.setValue(b16Var2, b16.k[0], this);
            this.i = b16Var2;
            r82 r82Var = new r82(this.mContext);
            r82Var.setAdapter(this.i);
            this.e = r82Var;
            pc5 pc5Var2 = this.d;
            if (pc5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            pc5Var2.j.setNavigator(r82Var);
            this.t = true;
            try {
                mn7 mn7Var = this.h;
                if (mn7Var != null) {
                    mn7Var.notifyDataSetChanged();
                } else {
                    mn7 mn7Var2 = new mn7(this);
                    this.h = mn7Var2;
                    pc5 pc5Var3 = this.d;
                    if (pc5Var3 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    pc5Var3.m.setAdapter(mn7Var2);
                }
                if (!X6().isEmpty()) {
                    pc5 pc5Var4 = this.d;
                    if (pc5Var4 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    pc5Var4.m.setOffscreenPageLimit(1);
                }
                Iterator it3 = X6().iterator();
                int i2 = 0;
                while (it3.hasNext()) {
                    if (((TabInfo) it3.next()).getId() == id) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                if (i < 0) {
                    i = 0;
                }
                pc5 pc5Var5 = this.d;
                if (pc5Var5 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                pc5Var5.m.setCurrentItem(i, false);
                e7(i);
                this.t = false;
                ThemeConfigBean themeConfigBean = this.b;
                if (themeConfigBean != null && (b16Var = this.i) != null) {
                    b16Var.e(themeConfigBean);
                }
                pc5 pc5Var6 = this.d;
                if (pc5Var6 != null) {
                    pc5Var6.d.setOnClickListener(new View.OnClickListener() { // from class: jn7
                        public final void onClick(View view) throws IllegalStateException {
                            LivePagerFragment livePagerFragment = this.a;
                            pc5 pc5Var7 = livePagerFragment.d;
                            if (pc5Var7 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            qde qdeVarU6 = livePagerFragment.U6(pc5Var7.m.getCurrentItem());
                            u56 u56Var = qdeVarU6 instanceof u56 ? (u56) qdeVarU6 : null;
                            if (u56Var != null) {
                                u56Var.y6();
                            }
                        }
                    });
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            } catch (Throwable th) {
                this.t = false;
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a8  */
    public final void c7() {
        int i;
        String string;
        b16 b16Var;
        Object next;
        if (!Z6() || X6().isEmpty()) {
            return;
        }
        ArrayList arrayListX6 = X6();
        if (arrayListX6 == null || !arrayListX6.isEmpty()) {
            Iterator it = arrayListX6.iterator();
            while (it.hasNext()) {
                if (((TabInfo) it.next()).getId() == 20) {
                    return;
                }
            }
        }
        ArrayList arrayListX7 = X6();
        pc5 pc5Var = this.d;
        if (pc5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        TabInfo tabInfo = (TabInfo) CollectionsKt.N(pc5Var.m.getCurrentItem(), arrayListX7);
        int id = tabInfo != null ? tabInfo.getId() : this.k;
        Iterator it2 = X6().iterator();
        int i2 = 0;
        while (true) {
            i = -1;
            if (!it2.hasNext()) {
                i2 = -1;
                break;
            } else if (((TabInfo) it2.next()).getId() == 10086) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            return;
        }
        int i3 = i2 + 1;
        List list = this.n;
        if (list != null) {
            Iterator it3 = list.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (((VideoRoomTagInfo) next).getId() != 20);
            VideoRoomTagInfo videoRoomTagInfo = (VideoRoomTagInfo) next;
            if (videoRoomTagInfo == null || (string = videoRoomTagInfo.getName()) == null) {
                string = getString(R.string.game);
                string.getClass();
            }
        } else {
            string = getString(R.string.game);
            string.getClass();
        }
        X6().add(i3, new TabInfo(20, string));
        Context context = this.mContext;
        context.getClass();
        b16 b16Var2 = new b16(context, X6());
        b16Var2.e.setValue(b16Var2, b16.k[0], this);
        this.i = b16Var2;
        r82 r82Var = new r82(this.mContext);
        r82Var.setAdapter(this.i);
        this.e = r82Var;
        pc5 pc5Var2 = this.d;
        if (pc5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        pc5Var2.j.setNavigator(r82Var);
        this.t = true;
        try {
            mn7 mn7Var = this.h;
            if (mn7Var != null) {
                mn7Var.notifyDataSetChanged();
            } else {
                mn7 mn7Var2 = new mn7(this);
                this.h = mn7Var2;
                pc5 pc5Var3 = this.d;
                if (pc5Var3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                pc5Var3.m.setAdapter(mn7Var2);
            }
            if (!X6().isEmpty()) {
                pc5 pc5Var4 = this.d;
                if (pc5Var4 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                pc5Var4.m.setOffscreenPageLimit(1);
            }
            Iterator it4 = X6().iterator();
            int i4 = 0;
            while (it4.hasNext()) {
                if (((TabInfo) it4.next()).getId() == id) {
                    i = i4;
                    break;
                }
                i4++;
            }
            if (i < 0) {
                i = 0;
            }
            pc5 pc5Var5 = this.d;
            if (pc5Var5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            pc5Var5.m.setCurrentItem(i, false);
            e7(i);
            this.t = false;
            ThemeConfigBean themeConfigBean = this.b;
            if (themeConfigBean == null || (b16Var = this.i) == null) {
                return;
            }
            b16Var.e(themeConfigBean);
        } catch (Throwable th) {
            this.t = false;
            throw th;
        }
    }

    public final void d7(boolean z, boolean z2) throws IllegalStateException {
        float width;
        float width2;
        float width3;
        float width4;
        float width5;
        float width6;
        Resources resources;
        if (Z6()) {
            pc5 pc5Var = this.d;
            if (pc5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            int dimensionPixelSize = 0;
            CommonViewExtKt.visible(pc5Var.d, (z || z2) ? false : true);
            boolean z3 = !z2;
            if (this.x == z3) {
                return;
            }
            this.x = z3;
            Context context = getContext();
            if (context != null && (resources = context.getResources()) != null) {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.dp_16);
            }
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            int i = iff.Q(contextRequireContext) ? -1 : 1;
            pc5 pc5Var2 = this.d;
            if (pc5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            HomeBannerViewPager homeBannerViewPager = pc5Var2.a;
            homeBannerViewPager.getClass();
            float width7 = 0.0f;
            if (homeBannerViewPager.getVisibility() == 0) {
                pc5 pc5Var3 = this.d;
                if (pc5Var3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                ViewPropertyAnimator startDelay = pc5Var3.a.animate().setStartDelay(!z2 ? 1000L : 0L);
                if (z2) {
                    float f = i;
                    pc5 pc5Var4 = this.d;
                    if (pc5Var4 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    width6 = (pc5Var4.a.getWidth() + dimensionPixelSize) * f;
                } else {
                    width6 = 0.0f;
                }
                startDelay.translationX(width6);
            }
            pc5 pc5Var5 = this.d;
            if (pc5Var5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            HomeBannerViewPager homeBannerViewPager2 = pc5Var5.c;
            homeBannerViewPager2.getClass();
            if (homeBannerViewPager2.getVisibility() == 0) {
                pc5 pc5Var6 = this.d;
                if (pc5Var6 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                ViewPropertyAnimator startDelay2 = pc5Var6.c.animate().setStartDelay(!z2 ? 1000L : 0L);
                if (z2) {
                    float f2 = i;
                    pc5 pc5Var7 = this.d;
                    if (pc5Var7 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    width5 = (pc5Var7.c.getWidth() + dimensionPixelSize) * f2;
                } else {
                    width5 = 0.0f;
                }
                startDelay2.translationX(width5);
            }
            pc5 pc5Var8 = this.d;
            if (pc5Var8 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            PageIndicatorView pageIndicatorView = pc5Var8.b;
            pageIndicatorView.getClass();
            if (pageIndicatorView.getVisibility() == 0) {
                pc5 pc5Var9 = this.d;
                if (pc5Var9 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                ViewPropertyAnimator startDelay3 = pc5Var9.b.animate().setStartDelay(!z2 ? 1000L : 0L);
                if (z2) {
                    float f3 = i;
                    pc5 pc5Var10 = this.d;
                    if (pc5Var10 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    width4 = (pc5Var10.b.getWidth() + dimensionPixelSize) * f3;
                } else {
                    width4 = 0.0f;
                }
                startDelay3.translationX(width4);
            }
            pc5 pc5Var11 = this.d;
            if (pc5Var11 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            HomeRelationBannerView homeRelationBannerView = pc5Var11.e;
            homeRelationBannerView.getClass();
            if (homeRelationBannerView.getVisibility() == 0) {
                pc5 pc5Var12 = this.d;
                if (pc5Var12 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                ViewPropertyAnimator startDelay4 = pc5Var12.e.animate().setStartDelay(!z2 ? 1000L : 0L);
                if (z2) {
                    float f4 = i;
                    pc5 pc5Var13 = this.d;
                    if (pc5Var13 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    width3 = (pc5Var13.e.getWidth() + dimensionPixelSize) * f4;
                } else {
                    width3 = 0.0f;
                }
                startDelay4.translationX(width3);
            }
            pc5 pc5Var14 = this.d;
            if (pc5Var14 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            HomeRelationBannerView homeRelationBannerView2 = pc5Var14.f;
            homeRelationBannerView2.getClass();
            if (homeRelationBannerView2.getVisibility() == 0) {
                pc5 pc5Var15 = this.d;
                if (pc5Var15 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                ViewPropertyAnimator startDelay5 = pc5Var15.f.animate().setStartDelay(!z2 ? 1000L : 0L);
                if (z2) {
                    float f5 = i;
                    pc5 pc5Var16 = this.d;
                    if (pc5Var16 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    width2 = (pc5Var16.f.getWidth() + dimensionPixelSize) * f5;
                } else {
                    width2 = 0.0f;
                }
                startDelay5.translationX(width2);
            }
            pc5 pc5Var17 = this.d;
            if (pc5Var17 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            AppCompatImageView appCompatImageView = pc5Var17.i;
            appCompatImageView.getClass();
            if (appCompatImageView.getVisibility() == 0) {
                pc5 pc5Var18 = this.d;
                if (pc5Var18 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                ViewPropertyAnimator startDelay6 = pc5Var18.i.animate().setStartDelay(!z2 ? 1000L : 0L);
                if (z2) {
                    float f6 = i;
                    pc5 pc5Var19 = this.d;
                    if (pc5Var19 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    width = (pc5Var19.i.getWidth() + dimensionPixelSize) * f6;
                } else {
                    width = 0.0f;
                }
                startDelay6.translationX(width);
            }
            pc5 pc5Var20 = this.d;
            if (pc5Var20 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            ViewPropertyAnimator startDelay7 = pc5Var20.d.animate().setStartDelay(z2 ? 0L : 1000L);
            if (z2) {
                float f7 = i;
                pc5 pc5Var21 = this.d;
                if (pc5Var21 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                width7 = (pc5Var21.d.getWidth() + dimensionPixelSize) * f7;
            }
            startDelay7.translationX(width7);
        }
    }

    public final void e7(int i) {
        TabInfo tabInfo = (TabInfo) CollectionsKt.N(i, X6());
        if (tabInfo != null) {
            int id = tabInfo.getId();
            this.f = i;
            this.k = id;
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putInt("lastSelectTabId", id);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final nxb f7() {
        long j = this.w + 1;
        this.w = j;
        hxb<Boolean> showGameEnter = ((HomePresenter) getMvpPresenter()).getShowGameEnter();
        dr4 dr4Var = new dr4(new b(j, this), 21);
        showGameEnter.getClass();
        return new nxb(1, showGameEnter, dr4Var);
    }

    public final void g7() {
        DemoCache.savaShowRelationYearDialogToday(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid());
        ArrayList arrayList = new ArrayList();
        UserRelationAnniversaryListBean userRelationAnniversaryListBean = this.c;
        if (userRelationAnniversaryListBean != null) {
            List<UserRelationBindBean> todayList = userRelationAnniversaryListBean.getTodayList();
            if (todayList != null && !todayList.isEmpty()) {
                List<UserRelationBindBean> todayList2 = userRelationAnniversaryListBean.getTodayList();
                todayList2.getClass();
                arrayList.addAll(todayList2);
            }
            List<UserRelationBindBean> receiveList = userRelationAnniversaryListBean.getReceiveList();
            if (receiveList != null && !receiveList.isEmpty()) {
                List<UserRelationBindBean> receiveList2 = userRelationAnniversaryListBean.getReceiveList();
                receiveList2.getClass();
                arrayList.addAll(receiveList2);
            }
            List<UserRelationBindBean> yesterdayList = userRelationAnniversaryListBean.getYesterdayList();
            if (yesterdayList != null && !yesterdayList.isEmpty()) {
                List<UserRelationBindBean> yesterdayList2 = userRelationAnniversaryListBean.getYesterdayList();
                yesterdayList2.getClass();
                arrayList.addAll(yesterdayList2);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        k8g.F(arrayList).show(getChildFragmentManager(), "RelationYearMissionDialog");
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpFragment
    public final int getRootLayoutId() {
        return R.layout.fragment_home_live_pager;
    }

    public final void h7(String str) throws IllegalStateException {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        long currentUid = ((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid();
        if (currentRoomInfo == null || !currentRoomInfo.isAudioLiveRoom()) {
            Y6(currentUid, str);
            return;
        }
        if (currentRoomInfo.getUid() == currentUid) { // [ROLE: Self vs Other]
            Y6(currentUid, str);
            return;
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.m(getString(R.string.audio_minimize_open_live_preview_tips), true, new hg2(this, currentUid, str, 2));
        }
    }

    public final void i7(boolean z) throws IllegalStateException {
        if (getArguments() == null) {
            setArguments(new Bundle());
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putBoolean("showSign", z);
        }
        if (Z6()) {
            pc5 pc5Var = this.d;
            if (pc5Var != null) {
                CommonViewExtKt.visible(pc5Var.i, z);
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    @Override // com.tongdaxing.xchat_core.callback.IActivityBase
    public final void initiate() {
        BranchTrackManager.createViewItemsEvent();
    }

    public final void j7() {
        nh7 nh7Var;
        List list = this.l;
        list.clear();
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        GameConfigBean.Companion companion = GameConfigBean.Companion;
        if (appGlobalVariable.showGameMarkEnter(companion.getGAME_MARK_LUDO())) {
            list.add(companion.getGAME_MARK_LUDO());
        }
        if (appGlobalVariable.showGameMarkEnter(companion.getGAME_MARK_DOMINO())) {
            list.add(companion.getGAME_MARK_DOMINO());
        }
        pc5 pc5Var = this.d;
        if (pc5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(pc5Var.c, !list.isEmpty());
        if (!list.isEmpty() && (nh7Var = (nh7) getViewLifecycleOwnerLiveData().d()) != null && Z6() && !this.s) {
            this.s = true;
            pc5 pc5Var2 = this.d;
            if (pc5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            HomeBannerViewPager homeBannerViewPager = pc5Var2.c;
            homeBannerViewPager.r();
            homeBannerViewPager.n(872415231, -1);
            homeBannerViewPager.m(0, 0, 0);
            homeBannerViewPager.l(n10.I(homeBannerViewPager.getContext(), 4.0f));
            homeBannerViewPager.j = (nn7) this.p.getValue();
            Context context = homeBannerViewPager.getContext();
            context.getClass();
            homeBannerViewPager.q(iff.Q(context));
            homeBannerViewPager.j(true);
            homeBannerViewPager.i(true);
            homeBannerViewPager.o(5000);
            at0 at0Var = homeBannerViewPager.h.a;
            homeBannerViewPager.g.setUserInputEnabled(true);
            homeBannerViewPager.f(nh7Var.getLifecycle());
            homeBannerViewPager.a(list);
            homeBannerViewPager.p(new cq3(25, this, homeBannerViewPager));
        }
        pc5 pc5Var3 = this.d;
        if (pc5Var3 != null) {
            pc5Var3.c.u(list);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = pc5.n;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        pc5 pc5Var = (pc5) hbe.inflateInternal(layoutInflater, R.layout.fragment_home_live_pager, viewGroup, false, null);
        pc5Var.getClass();
        this.d = pc5Var;
        View root = pc5Var.getRoot();
        root.getClass();
        return root;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @co2(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) throws IllegalStateException {
        if (userInfo == null || !Z6()) {
            return;
        }
        try {
            r82 r82Var = this.e;
            if (r82Var != null) {
                r82Var.c(this.f);
            }
            pc5 pc5Var = this.d;
            if (pc5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            pc5Var.m.setCurrentItem(this.f);
            CountryInfo countryInfoComparisonCountryInfo = ((HomePresenter) getMvpPresenter()).comparisonCountryInfo(userInfo.countryInfo);
            if (countryInfoComparisonCountryInfo == null) {
                return;
            }
            F3(countryInfoComparisonCountryInfo);
        } catch (Exception unused) {
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws IllegalStateException, CompositeException, RuntimeException, IllegalArgumentException {
        this.w++;
        pc5 pc5Var = this.d;
        if (pc5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        pc5Var.m.unregisterOnPageChangeCallback(this.u);
        this.r = false;
        this.s = false;
        for (LivePagerTagStreamFragment livePagerTagStreamFragment : getChildFragmentManager().c.f()) {
            if (livePagerTagStreamFragment instanceof LivePagerMainStreamFragment) {
                ((LivePagerMainStreamFragment) livePagerTagStreamFragment).j = null;
            } else if (livePagerTagStreamFragment instanceof LivePagerGameTabFragment) {
                ((LivePagerGameTabFragment) livePagerTagStreamFragment).e = null;
            } else if (livePagerTagStreamFragment instanceof LivePagerNationStreamFragment) {
                ((LivePagerNationStreamFragment) livePagerTagStreamFragment).i = null;
            } else if (livePagerTagStreamFragment instanceof LivePagerPKTabFragment) {
                ((LivePagerPKTabFragment) livePagerTagStreamFragment).R6((Function2) null);
            } else if (livePagerTagStreamFragment instanceof LivePagerTagStreamFragment) {
                livePagerTagStreamFragment.f7((Function2) null);
            }
        }
        pc5 pc5Var2 = this.d;
        if (pc5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        pc5Var2.m.setAdapter(null);
        this.h = null;
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wooya.mobile.presenter.home.IHomeView
    public final void onGetAnniversaryReminderList(UserRelationAnniversaryListBean userRelationAnniversaryListBean) {
        List<UserRelationBindBean> yesterdayList;
        UserRelationBindBean userRelationBindBean;
        List<UserRelationBindBean> todayList;
        UserRelationBindBean userRelationBindBean2;
        this.c = userRelationAnniversaryListBean;
        if (Z6()) {
            List<UserRelationBindBean> arrayList = new ArrayList<>();
            if (userRelationAnniversaryListBean != null && (todayList = userRelationAnniversaryListBean.getTodayList()) != null && (userRelationBindBean2 = (UserRelationBindBean) CollectionsKt.N(0, todayList)) != null) {
                arrayList.add(userRelationBindBean2);
            }
            if (userRelationAnniversaryListBean != null && (yesterdayList = userRelationAnniversaryListBean.getYesterdayList()) != null && (userRelationBindBean = (UserRelationBindBean) CollectionsKt.N(0, yesterdayList)) != null) {
                arrayList.add(userRelationBindBean);
            }
            pc5 pc5Var = this.d;
            if (pc5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            pc5Var.e.setData(arrayList);
            List<UserRelationBindBean> receiveList = userRelationAnniversaryListBean != null ? userRelationAnniversaryListBean.getReceiveList() : null;
            if (receiveList == null || receiveList.isEmpty()) {
                pc5 pc5Var2 = this.d;
                if (pc5Var2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                pc5Var2.f.setData(null);
            } else {
                pc5 pc5Var3 = this.d;
                if (pc5Var3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                HomeRelationBannerView homeRelationBannerView = pc5Var3.f;
                List<UserRelationBindBean> receiveList2 = userRelationAnniversaryListBean.getReceiveList();
                receiveList2.getClass();
                homeRelationBannerView.setData(y42.d(receiveList2.get(0)));
            }
            if (this.o) {
                g7();
                this.o = false;
            }
        }
    }

    @Override // com.wooya.mobile.presenter.home.IHomeView
    public final void onGetHomeRoomTagListResult(List list) {
        if (Z6()) {
            if (X6().isEmpty()) {
                b7(list);
                return;
            }
            if (list == null || list.isEmpty()) {
                b7(null);
            } else {
                if (X6().size() - 3 == list.size()) {
                    return;
                }
                b7(list);
            }
        }
    }

    @Override // com.wooya.mobile.presenter.home.IHomeView
    public final void onGetLetterListSuccess(List list) {
        List list2 = this.m;
        list2.clear();
        if (list != null) {
            list2.addAll(list);
        }
        if (Z6()) {
            boolean zIsEmpty = list2.isEmpty();
            boolean z = !zIsEmpty;
            pc5 pc5Var = this.d;
            if (pc5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.visible(pc5Var.a, z);
            pc5 pc5Var2 = this.d;
            if (pc5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.visible(pc5Var2.b, z);
            if (zIsEmpty) {
                return;
            }
            nh7 nh7Var = (nh7) getViewLifecycleOwnerLiveData().d();
            if (nh7Var != null && Z6() && !this.r) {
                this.r = true;
                pc5 pc5Var3 = this.d;
                if (pc5Var3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                HomeBannerViewPager homeBannerViewPager = pc5Var3.a;
                homeBannerViewPager.r();
                homeBannerViewPager.n(872415231, -1);
                homeBannerViewPager.m(0, 0, 0);
                homeBannerViewPager.l(n10.I(homeBannerViewPager.getContext(), 4.0f));
                homeBannerViewPager.j = (ln7) this.q.getValue();
                Context context = homeBannerViewPager.getContext();
                context.getClass();
                homeBannerViewPager.q(iff.Q(context));
                homeBannerViewPager.j(true);
                homeBannerViewPager.i(true);
                homeBannerViewPager.o(5000);
                homeBannerViewPager.h.a.j = 8;
                homeBannerViewPager.f.setVisibility(8);
                at0 at0Var = homeBannerViewPager.h.a;
                homeBannerViewPager.g.setUserInputEnabled(true);
                homeBannerViewPager.f(nh7Var.getLifecycle());
                homeBannerViewPager.a(list2);
                homeBannerViewPager.p(new dr4(this, 22));
                homeBannerViewPager.k = new on7(this);
            }
            pc5 pc5Var4 = this.d;
            if (pc5Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            pc5Var4.b.initIndicator(list2.size());
            pc5 pc5Var5 = this.d;
            if (pc5Var5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            pc5Var5.a.e(list2);
            pc5 pc5Var6 = this.d;
            if (pc5Var6 != null) {
                pc5Var6.a.j(list2.size() > 1);
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    @Override // com.wooya.mobile.ui.home.fragment.BaseThemeFragment, com.wooya.mobile.base.fragment.BaseMvpFragment
    public final void onInitArguments(Bundle bundle) {
        super.onInitArguments(bundle);
        this.j = bundle != null ? (CountryInfo) bundle.getParcelable("NATION_COUNTRY") : null;
        this.k = bundle != null ? bundle.getInt("lastSelectTabId") : 0;
    }

    @co2(coreClientClass = InitCoreClient.class)
    public final void onInitHomeTabsResult() {
        if (this.a) {
            return;
        }
        onGetHomeRoomTagListResult(DemoCache.getHomeRoomTagList());
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpFragment
    public final void onLazyLoadData() {
        if (this.a) {
            onGetHomeRoomTagListResult(DemoCache.getHomeRoomTagList());
            return;
        }
        if (ef6.f == null) {
            synchronized (ef6.class) {
                try {
                    if (ef6.f == null) {
                        ef6.f = new ef6();
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ef6 ef6Var = ef6.f;
        ef6Var.getClass();
        if (ef6Var.b == 0) {
            onGetHomeRoomTagListResult(DemoCache.getHomeRoomTagList());
        } else {
            onGetHomeRoomTagListResult(DemoCache.getHomeRoomTagList());
        }
    }

    @co2(coreClientClass = IAuthClient.class)
    public final void onLogin(AccountInfo accountInfo) {
        if (this.v || !Z6()) {
            return;
        }
        nxb nxbVarF7 = f7();
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(io.reactivex.internal.functions.a.d, io.reactivex.internal.functions.a.e);
        nxbVarF7.d(consumerSingleObserver);
        addDisposable(consumerSingleObserver);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hule.core.mvp.base.AbstractMvpFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((HomePresenter) getMvpPresenter()).getAnniversaryReminderList();
    }

    @Override // com.wooya.mobile.presenter.home.IHomeView
    public final void onRoomExit() {
        FragmentActivity activity = getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
        if (mainActivity != null) {
            mainActivity.B1();
        }
    }

    @Override // com.tongdaxing.xchat_core.callback.IActivityBase
    public final void onSetListener() {
        if (this.a) {
            return;
        }
        pc5 pc5Var = this.d;
        if (pc5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = pc5Var.l;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new rn7(appCompatImageView, this));
        }
        pc5 pc5Var2 = this.d;
        if (pc5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatImageView appCompatImageView2 = pc5Var2.h;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setOnClickListener(new sn7(appCompatImageView2, this));
        }
    }

    @Override // com.wooya.mobile.ui.home.fragment.BaseThemeFragment, com.wooya.mobile.base.fragment.BaseMvpFragment, com.hule.core.mvp.base.AbstractMvpFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws IllegalStateException {
        view.getClass();
        super.onViewCreated(view, bundle);
        List listF = getChildFragmentManager().c.f();
        listF.getClass();
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            W6((Fragment) it.next());
        }
        pc5 pc5Var = this.d;
        if (pc5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        pc5Var.m.registerOnPageChangeCallback(this.u);
        a0 childFragmentManager = getChildFragmentManager();
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        final char c = 1 == true ? 1 : 0;
        childFragmentManager.g0("LetterDetailDialog_RESULT", viewLifecycleOwner, new cf5(this) { // from class: in7
            public final /* synthetic */ LivePagerFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.cf5
            public final void h(Bundle bundle2, String str) {
                int i = c;
                LivePagerFragment livePagerFragment = this.b;
                switch (i) {
                    case 0:
                        ((HomePresenter) livePagerFragment.getMvpPresenter()).getAnniversaryReminderList();
                        return;
                    default:
                        OfficialLetterBean officialLetterBean = (OfficialLetterBean) bundle2.getParcelable("data");
                        if (officialLetterBean != null) {
                            List list = livePagerFragment.m;
                            Iterator it2 = list.iterator();
                            it2.getClass();
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                next.getClass();
                                OfficialLetterBean officialLetterBean2 = (OfficialLetterBean) next;
                                if (officialLetterBean.getYear() == officialLetterBean2.getYear() && officialLetterBean.getType() == officialLetterBean2.getType()) {
                                    it2.remove();
                                }
                            }
                            pc5 pc5Var2 = livePagerFragment.d;
                            if (pc5Var2 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            CommonViewExtKt.visible(pc5Var2.a, !list.isEmpty());
                            pc5 pc5Var3 = livePagerFragment.d;
                            if (pc5Var3 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            CommonViewExtKt.visible(pc5Var3.b, !list.isEmpty());
                            pc5 pc5Var4 = livePagerFragment.d;
                            if (pc5Var4 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            pc5Var4.b.initIndicator(list.size());
                            pc5 pc5Var5 = livePagerFragment.d;
                            if (pc5Var5 != null) {
                                pc5Var5.a.e(list);
                                return;
                            } else {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        pc5 pc5Var2 = this.d;
        if (pc5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        pc5Var2.i.setOnClickListener(new View.OnClickListener() { // from class: kn7
            /* JADX WARN: Multi-variable type inference failed */
            public final void onClick(View view2) {
                LivePagerFragment livePagerFragment = this.a;
                jm3 dialogManager = livePagerFragment.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                ((HomePresenter) livePagerFragment.getMvpPresenter()).signIn();
            }
        });
        pc5 pc5Var3 = this.d;
        if (pc5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = pc5Var3.i;
        Bundle arguments = getArguments();
        final int i = 0;
        CommonViewExtKt.visible(appCompatImageView, arguments != null && arguments.getBoolean("showSign"));
        j7();
        c cVar = new c(f7(), new t20(new jo(this, 16), 29), i);
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(io.reactivex.internal.functions.a.d, io.reactivex.internal.functions.a.e);
        cVar.d(consumerSingleObserver);
        addDisposable(consumerSingleObserver);
        pc5 pc5Var4 = this.d;
        if (pc5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        pc5Var4.e.setOnClickListener(new View.OnClickListener() { // from class: gn7
            public final void onClick(View view2) {
                ArrayList arrayList = new ArrayList();
                LivePagerFragment livePagerFragment = this.a;
                UserRelationAnniversaryListBean userRelationAnniversaryListBean = livePagerFragment.c;
                if (userRelationAnniversaryListBean != null) {
                    List<UserRelationBindBean> todayList = userRelationAnniversaryListBean.getTodayList();
                    if (todayList != null && !todayList.isEmpty()) {
                        List<UserRelationBindBean> todayList2 = userRelationAnniversaryListBean.getTodayList();
                        todayList2.getClass();
                        arrayList.addAll(todayList2);
                    }
                    List<UserRelationBindBean> receiveList = userRelationAnniversaryListBean.getReceiveList();
                    if (receiveList != null && !receiveList.isEmpty()) {
                        List<UserRelationBindBean> receiveList2 = userRelationAnniversaryListBean.getReceiveList();
                        receiveList2.getClass();
                        arrayList.addAll(receiveList2);
                    }
                    List<UserRelationBindBean> yesterdayList = userRelationAnniversaryListBean.getYesterdayList();
                    if (yesterdayList != null && !yesterdayList.isEmpty()) {
                        List<UserRelationBindBean> yesterdayList2 = userRelationAnniversaryListBean.getYesterdayList();
                        yesterdayList2.getClass();
                        arrayList.addAll(yesterdayList2);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                k8g.F(arrayList).show(livePagerFragment.getChildFragmentManager(), "RelationYearMissionDialog");
            }
        });
        pc5 pc5Var5 = this.d;
        if (pc5Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        pc5Var5.f.setOnClickListener(new View.OnClickListener() { // from class: hn7
            public final void onClick(View view2) {
                ArrayList arrayList = new ArrayList();
                LivePagerFragment livePagerFragment = this.a;
                UserRelationAnniversaryListBean userRelationAnniversaryListBean = livePagerFragment.c;
                if (userRelationAnniversaryListBean != null) {
                    List<UserRelationBindBean> receiveList = userRelationAnniversaryListBean.getReceiveList();
                    if (receiveList != null && !receiveList.isEmpty()) {
                        List<UserRelationBindBean> receiveList2 = userRelationAnniversaryListBean.getReceiveList();
                        receiveList2.getClass();
                        arrayList.addAll(receiveList2);
                    }
                    List<UserRelationBindBean> todayList = userRelationAnniversaryListBean.getTodayList();
                    if (todayList != null && !todayList.isEmpty()) {
                        List<UserRelationBindBean> todayList2 = userRelationAnniversaryListBean.getTodayList();
                        todayList2.getClass();
                        arrayList.addAll(todayList2);
                    }
                    List<UserRelationBindBean> yesterdayList = userRelationAnniversaryListBean.getYesterdayList();
                    if (yesterdayList != null && !yesterdayList.isEmpty()) {
                        List<UserRelationBindBean> yesterdayList2 = userRelationAnniversaryListBean.getYesterdayList();
                        yesterdayList2.getClass();
                        arrayList.addAll(yesterdayList2);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                k8g.F(arrayList).show(livePagerFragment.getChildFragmentManager(), "RelationYearMissionDialog");
            }
        });
        getChildFragmentManager().g0("RelationYearMissionDialog_RESULT", getViewLifecycleOwner(), new cf5(this) { // from class: in7
            public final /* synthetic */ LivePagerFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.cf5
            public final void h(Bundle bundle2, String str) {
                int i2 = i;
                LivePagerFragment livePagerFragment = this.b;
                switch (i2) {
                    case 0:
                        ((HomePresenter) livePagerFragment.getMvpPresenter()).getAnniversaryReminderList();
                        return;
                    default:
                        OfficialLetterBean officialLetterBean = (OfficialLetterBean) bundle2.getParcelable("data");
                        if (officialLetterBean != null) {
                            List list = livePagerFragment.m;
                            Iterator it2 = list.iterator();
                            it2.getClass();
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                next.getClass();
                                OfficialLetterBean officialLetterBean2 = (OfficialLetterBean) next;
                                if (officialLetterBean.getYear() == officialLetterBean2.getYear() && officialLetterBean.getType() == officialLetterBean2.getType()) {
                                    it2.remove();
                                }
                            }
                            pc5 pc5Var6 = livePagerFragment.d;
                            if (pc5Var6 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            CommonViewExtKt.visible(pc5Var6.a, !list.isEmpty());
                            pc5 pc5Var7 = livePagerFragment.d;
                            if (pc5Var7 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            CommonViewExtKt.visible(pc5Var7.b, !list.isEmpty());
                            pc5 pc5Var8 = livePagerFragment.d;
                            if (pc5Var8 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            pc5Var8.b.initIndicator(list.size());
                            pc5 pc5Var9 = livePagerFragment.d;
                            if (pc5Var9 != null) {
                                pc5Var9.a.e(list);
                                return;
                            } else {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
    }

    @Override // com.wooya.mobile.presenter.home.IHomeView
    public final void signInSuccess(SignInAwardsResultBean signInAwardsResultBean) {
        FragmentActivity activity = getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
        if (mainActivity != null) {
            mainActivity.signInSuccess(signInAwardsResultBean);
        }
    }
}
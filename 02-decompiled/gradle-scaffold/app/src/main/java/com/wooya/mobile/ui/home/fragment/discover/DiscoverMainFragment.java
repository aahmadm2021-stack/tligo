package com.wooya.mobile.ui.home.fragment.discover;

import com.wooya.mobile.R;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.ext.ViewExtKt;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.home.ThemeConfigBean;
import com.tongdaxing.xchat_core.home.ThemeConfigJsonBean;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.ui.dynamic.activity.DynamicNotifyActivity;
import com.wooya.mobile.ui.dynamic.fragment.DynamicHotTopicFragment;
import com.wooya.mobile.ui.dynamic.fragment.DynamicListFragment;
import com.wooya.mobile.ui.dynamic.fragment.DynamicSquareFragment;
import com.wooya.mobile.ui.dynamic.fragment.DynamicVideoLoopFragment;
import com.wooya.mobile.ui.home.dialog.RoomContinentsListDialog;
import com.wooya.mobile.ui.home.fragment.BaseThemeFragment;
import com.wooya.mobile.ui.home.fragment.discover.DiscoverFragment;
import com.wooya.mobile.ui.home.fragment.discover.DiscoverMainFragment;
import com.wooya.mobile.ui.home.fragment.discover.presenter.DiscoverMainPresenter;
import defpackage.d56;
import defpackage.dr3;
import defpackage.qc0;
import defpackage.te;
import defpackage.wb5;
import defpackage.yq3;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ev2(DiscoverMainPresenter.class)
public final class DiscoverMainFragment extends BaseThemeFragment<d56, DiscoverMainPresenter> implements d56, wva {
    public CountryInfo c;
    public wb5 d;
    public int h;
    public int i;
    public final int e = -109986;
    public int f = -109986;
    public final ArrayList g = new ArrayList();
    public final dr3 j = new dr3(this);

    public final void F3(CountryInfo countryInfo) {
        W6(countryInfo);
        DemoCache.saveDynamicSelectCountry(countryInfo);
        Fragment fragmentT6 = T6(2);
        if (!(fragmentT6 instanceof DynamicSquareFragment)) {
            fragmentT6 = null;
        }
        DynamicSquareFragment dynamicSquareFragment = (DynamicSquareFragment) fragmentT6;
        if (dynamicSquareFragment != null) {
            String countryShort = countryInfo.getCountryShort();
            ArrayList arrayList = dynamicSquareFragment.b;
            if (dynamicSquareFragment.isAdded()) {
                Object objN = CollectionsKt.N(0, arrayList);
                DynamicHotTopicFragment dynamicHotTopicFragment = objN instanceof DynamicHotTopicFragment ? (DynamicHotTopicFragment) objN : null;
                if (dynamicHotTopicFragment != null && dynamicHotTopicFragment.isAdded() && dynamicHotTopicFragment.e) {
                    dynamicHotTopicFragment.a = countryShort;
                    for (DynamicListFragment dynamicListFragment : dynamicHotTopicFragment.d) {
                        if (dynamicListFragment.isAdded() && !dynamicListFragment.x && dynamicListFragment.m) {
                            dynamicListFragment.y = countryShort;
                            dynamicListFragment.C = countryShort;
                            dynamicListFragment.R1();
                        }
                    }
                }
                Object objN2 = CollectionsKt.N(1, arrayList);
                DynamicListFragment dynamicListFragment2 = objN2 instanceof DynamicListFragment ? (DynamicListFragment) objN2 : null;
                if (dynamicListFragment2 == null || !dynamicListFragment2.isAdded() || dynamicListFragment2.x || !dynamicListFragment2.m) {
                    return;
                }
                dynamicListFragment2.y = countryShort;
                dynamicListFragment2.C = countryShort;
                dynamicListFragment2.R1();
            }
        }
    }

    public final void N4() {
        if (isAdded() && ((BaseMvpFragment) this).isCreateView) {
            wb5 wb5Var = this.d;
            if (wb5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            int currentItem = wb5Var.o.getCurrentItem();
            if (currentItem == 0) {
                Fragment fragmentT6 = T6(0);
                DiscoverFragment discoverFragment = (DiscoverFragment) (fragmentT6 instanceof DiscoverFragment ? fragmentT6 : null);
                if (discoverFragment != null) {
                    discoverFragment.N4();
                    return;
                }
                return;
            }
            if (currentItem == 2) {
                Fragment fragmentT7 = T6(2);
                DynamicSquareFragment dynamicSquareFragment = (DynamicSquareFragment) (fragmentT7 instanceof DynamicSquareFragment ? fragmentT7 : null);
                if (dynamicSquareFragment != null) {
                    dynamicSquareFragment.N4();
                    return;
                }
                return;
            }
            if (currentItem != 3) {
                return;
            }
            Fragment fragmentT8 = T6(3);
            DynamicVideoLoopFragment dynamicVideoLoopFragment = (DynamicVideoLoopFragment) (fragmentT8 instanceof DynamicVideoLoopFragment ? fragmentT8 : null);
            if (dynamicVideoLoopFragment != null) {
                dynamicVideoLoopFragment.a7(false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    public final void R6(ThemeConfigBean themeConfigBean) {
        int iIntValue;
        ThemeConfigJsonBean colorBean;
        String followColor;
        Integer numValueOf;
        if (themeConfigBean != null) {
            String topBackgroundSvga = themeConfigBean.getTopBackgroundSvga();
            if (topBackgroundSvga == null || topBackgroundSvga.length() <= 0 || !themeConfigBean.getBackgroundUseSvga()) {
                String topBackground = themeConfigBean.getTopBackground();
                if (topBackground == null || topBackground.length() <= 0) {
                    wb5 wb5Var = this.d;
                    if (wb5Var == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(wb5Var.b);
                    wb5 wb5Var2 = this.d;
                    if (wb5Var2 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(wb5Var2.i);
                } else {
                    wb5 wb5Var3 = this.d;
                    if (wb5Var3 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(wb5Var3.b);
                    wb5 wb5Var4 = this.d;
                    if (wb5Var4 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    com.tongdaxing.erban.libcommon.glide.a.E(wb5Var4.b, themeConfigBean.getTopBackground(), 0);
                }
            } else {
                wb5 wb5Var5 = this.d;
                if (wb5Var5 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                SVGAImageView sVGAImageView = wb5Var5.i;
                sVGAImageView.getClass();
                a9b.e(sVGAImageView, themeConfigBean.getTopBackgroundSvga(), (SvgaLoading.SourceType) null, false, 14);
            }
        } else {
            wb5 wb5Var6 = this.d;
            if (wb5Var6 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(wb5Var6.b);
            wb5 wb5Var7 = this.d;
            if (wb5Var7 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(wb5Var7.i);
        }
        if (themeConfigBean == null || (colorBean = themeConfigBean.getColorBean()) == null || (followColor = colorBean.getFollowColor()) == null) {
            iIntValue = this.e;
        } else {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(followColor));
            } catch (Exception unused) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = this.e;
            }
        }
        this.f = iIntValue;
        wb5 wb5Var8 = this.d;
        if (wb5Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int currentItem = wb5Var8.o.getCurrentItem();
        if (currentItem == 0) {
            wb5 wb5Var9 = this.d;
            if (wb5Var9 != null) {
                wb5Var9.l.setTextColor(iIntValue);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (currentItem == 1) {
            wb5 wb5Var10 = this.d;
            if (wb5Var10 != null) {
                wb5Var10.j.setTextColor(iIntValue);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (currentItem == 2) {
            wb5 wb5Var11 = this.d;
            if (wb5Var11 != null) {
                wb5Var11.k.setTextColor(iIntValue);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (currentItem != 3) {
            return;
        }
        wb5 wb5Var12 = this.d;
        if (wb5Var12 != null) {
            wb5Var12.m.setTextColor(iIntValue);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final Fragment T6(int i) {
        Long l = (Long) CollectionsKt.N(i, this.g);
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        Fragment fragmentE = getChildFragmentManager().E("f" + jLongValue);
        if (fragmentE == null || !fragmentE.isAdded()) {
            return null;
        }
        return fragmentE;
    }

    public final void U6() {
        if (isAdded() && ((BaseMvpFragment) this).isCreateView) {
            wb5 wb5Var = this.d;
            if (wb5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            if (wb5Var.o.getCurrentItem() == 3) {
                DynamicVideoLoopFragment dynamicVideoLoopFragmentT6 = T6(3);
                DynamicVideoLoopFragment dynamicVideoLoopFragment = dynamicVideoLoopFragmentT6 instanceof DynamicVideoLoopFragment ? dynamicVideoLoopFragmentT6 : null;
                if (dynamicVideoLoopFragment != null) {
                    dynamicVideoLoopFragment.a7(false);
                }
            }
        }
    }

    public final void V6(int i) {
        if (i < 0) {
            return;
        }
        this.h = i;
        if (isAdded() && ((BaseMvpFragment) this).isCreateView && i < this.g.size()) {
            wb5 wb5Var = this.d;
            if (wb5Var != null) {
                wb5Var.o.setCurrentItem(i);
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    public final void W6(CountryInfo countryInfo) {
        this.c = countryInfo;
        if (countryInfo.getCountryId() == -1) {
            wb5 wb5Var = this.d;
            if (wb5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(wb5Var.c);
            wb5 wb5Var2 = this.d;
            if (wb5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.s(wb5Var2.c, R.mipmap.ic_dynamic_gloab);
            wb5 wb5Var3 = this.d;
            if (wb5Var3 != null) {
                wb5Var3.k.setText(R.string.dynamic_square);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        String countryIcon = countryInfo.getCountryIcon();
        wb5 wb5Var4 = this.d;
        if (countryIcon == null) {
            if (wb5Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            wb5Var4.k.setText(countryInfo.getCountryName());
            wb5 wb5Var5 = this.d;
            if (wb5Var5 != null) {
                CommonViewExtKt.setGone(wb5Var5.c);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (wb5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ImgExtKt.loadNationalFlag(wb5Var4.c, countryInfo.getCountryIcon());
        wb5 wb5Var6 = this.d;
        if (wb5Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(wb5Var6.c);
        wb5 wb5Var7 = this.d;
        if (wb5Var7 != null) {
            wb5Var7.k.setText(R.string.dynamic_square);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void X6(int i, boolean z) {
        AppCompatTextView appCompatTextView;
        if (i == 0) {
            wb5 wb5Var = this.d;
            if (wb5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            appCompatTextView = wb5Var.l;
            appCompatTextView.getClass();
        } else if (i == 1) {
            wb5 wb5Var2 = this.d;
            if (wb5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            appCompatTextView = wb5Var2.j;
            appCompatTextView.getClass();
        } else if (i == 2) {
            wb5 wb5Var3 = this.d;
            if (wb5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            appCompatTextView = wb5Var3.k;
            appCompatTextView.getClass();
        } else {
            if (i != 3) {
                return;
            }
            wb5 wb5Var4 = this.d;
            if (wb5Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            appCompatTextView = wb5Var4.m;
            appCompatTextView.getClass();
        }
        int i2 = i == 3 ? this.e : this.f;
        if (!z) {
            i2 = -3355444;
        }
        appCompatTextView.setTextColor(i2);
        appCompatTextView.setTextSize(2, z ? 20.0f : 16.0f);
        ViewExtKt.setFontWight(appCompatTextView, z ? 900 : 500);
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = wb5.p;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        wb5 wb5Var = (wb5) hbe.inflateInternal(layoutInflater, R.layout.fragment_discover_main, viewGroup, false, (Object) null);
        wb5Var.getClass();
        this.d = wb5Var;
        View root = wb5Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.h = arguments != null ? arguments.getInt("initIndex", 0) : 0;
    }

    public final void onDestroyView() {
        wb5 wb5Var = this.d;
        if (wb5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wb5Var.o.unregisterOnPageChangeCallback(this.j);
        wb5 wb5Var2 = this.d;
        if (wb5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wb5Var2.o.setAdapter((RecyclerView.Adapter) null);
        this.g.clear();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onDestroyView();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        vm7 dotList;
        view.getClass();
        super.onViewCreated(view, bundle);
        this.c = DemoCache.getDynamicSelectCountry();
        final int i = 0;
        this.i = 0;
        getChildFragmentManager().g0("DiscoverFragment_RESULT", getViewLifecycleOwner(), new cf5(this) { // from class: xq3
            public final /* synthetic */ DiscoverMainFragment b;

            {
                this.b = this;
            }

            public final void h(Bundle bundle2, String str) {
                int i2 = i;
                DiscoverMainFragment discoverMainFragment = this.b;
                switch (i2) {
                    case 0:
                        wb5 wb5Var = discoverMainFragment.d;
                        if (wb5Var == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        wb5Var.o.setCurrentItem(2);
                        DynamicSquareFragment dynamicSquareFragmentT6 = discoverMainFragment.T6(2);
                        DynamicSquareFragment dynamicSquareFragment = dynamicSquareFragmentT6 instanceof DynamicSquareFragment ? dynamicSquareFragmentT6 : null;
                        if (dynamicSquareFragment != null) {
                            dynamicSquareFragment.N4();
                            return;
                        }
                        return;
                    default:
                        int i3 = bundle2.getInt("count", 0);
                        wb5 wb5Var2 = discoverMainFragment.d;
                        if (wb5Var2 != null) {
                            CommonViewExtKt.visible(wb5Var2.e, i3 > 0);
                            return;
                        } else {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                }
            }
        });
        final int i2 = 1;
        getChildFragmentManager().g0("DynamicSquareFragment_RESULT", getViewLifecycleOwner(), new cf5(this) { // from class: xq3
            public final /* synthetic */ DiscoverMainFragment b;

            {
                this.b = this;
            }

            public final void h(Bundle bundle2, String str) {
                int i3 = i2;
                DiscoverMainFragment discoverMainFragment = this.b;
                switch (i3) {
                    case 0:
                        wb5 wb5Var = discoverMainFragment.d;
                        if (wb5Var == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        wb5Var.o.setCurrentItem(2);
                        DynamicSquareFragment dynamicSquareFragmentT6 = discoverMainFragment.T6(2);
                        DynamicSquareFragment dynamicSquareFragment = dynamicSquareFragmentT6 instanceof DynamicSquareFragment ? dynamicSquareFragmentT6 : null;
                        if (dynamicSquareFragment != null) {
                            dynamicSquareFragment.N4();
                            return;
                        }
                        return;
                    default:
                        int i4 = bundle2.getInt("count", 0);
                        wb5 wb5Var2 = discoverMainFragment.d;
                        if (wb5Var2 != null) {
                            CommonViewExtKt.visible(wb5Var2.e, i4 > 0);
                            return;
                        } else {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                }
            }
        });
        AppViewModel viewModel = BaseApplication.INSTANCE.getViewModel(AppViewModel.class);
        if (viewModel != null && (dotList = viewModel.getDotList()) != null) {
            dotList.e(getViewLifecycleOwner(), new qc0(8, new yq3(this, i)));
        }
        ArrayList arrayList = this.g;
        arrayList.clear();
        arrayList.add(0L);
        arrayList.add(1L);
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        if (appGlobalVariable.showDynamic()) {
            CountryInfo countryInfo = this.c;
            if (countryInfo != null) {
                W6(countryInfo);
            }
            arrayList.add(2L);
            arrayList.add(3L);
        }
        wb5 wb5Var = this.d;
        if (wb5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wb5Var.o.setAdapter(new te(this, getChildFragmentManager(), getViewLifecycleOwner().getLifecycle(), 11));
        wb5 wb5Var2 = this.d;
        if (wb5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wb5Var2.o.registerOnPageChangeCallback(this.j);
        wb5 wb5Var3 = this.d;
        if (wb5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wb5Var3.o.setOffscreenPageLimit(1);
        wb5 wb5Var4 = this.d;
        if (wb5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(wb5Var4.k, appGlobalVariable.showDynamic());
        wb5 wb5Var5 = this.d;
        if (wb5Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(wb5Var5.m, appGlobalVariable.showDynamic());
        wb5 wb5Var6 = this.d;
        if (wb5Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(wb5Var6.g, appGlobalVariable.showDynamic());
        wb5 wb5Var7 = this.d;
        if (wb5Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(wb5Var7.f, appGlobalVariable.showDynamic());
        wb5 wb5Var8 = this.d;
        if (wb5Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wb5Var8.l.setOnClickListener(new View.OnClickListener() { // from class: zq3
            public final void onClick(View view2) {
                DiscoverMainFragment discoverMainFragment = this.a;
                wb5 wb5Var9 = discoverMainFragment.d;
                if (wb5Var9 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                wb5Var9.o.setCurrentItem(0);
                DiscoverFragment discoverFragmentT6 = discoverMainFragment.T6(0);
                DiscoverFragment discoverFragment = discoverFragmentT6 instanceof DiscoverFragment ? discoverFragmentT6 : null;
                if (discoverFragment != null) {
                    discoverFragment.N4();
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Discover_page_click_explore_tab);
            }
        });
        wb5 wb5Var9 = this.d;
        if (wb5Var9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wb5Var9.f.setOnClickListener(new View.OnClickListener() { // from class: ar3
            public final void onClick(View view2) {
                DiscoverMainFragment discoverMainFragment = this.a;
                Fragment fragmentT6 = discoverMainFragment.T6(2);
                if (!(fragmentT6 instanceof DynamicSquareFragment)) {
                    fragmentT6 = null;
                }
                DynamicSquareFragment dynamicSquareFragment = (DynamicSquareFragment) fragmentT6;
                if (dynamicSquareFragment != null && dynamicSquareFragment.isAdded()) {
                    kc5 kc5Var = dynamicSquareFragment.a;
                    if (kc5Var == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(kc5Var.f);
                    dynamicSquareFragment.c = 0;
                    dynamicSquareFragment.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("count", 0)}), "DynamicSquareFragment_RESULT");
                }
                discoverMainFragment.startActivity(new Intent(discoverMainFragment.requireContext(), DynamicNotifyActivity.class));
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_Square_click_notification_bar_v1_6_0_0);
            }
        });
        wb5 wb5Var10 = this.d;
        if (wb5Var10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wb5Var10.j.setOnClickListener(new View.OnClickListener() { // from class: br3
            public final void onClick(View view2) {
                wb5 wb5Var11 = this.a.d;
                if (wb5Var11 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                wb5Var11.o.setCurrentItem(1);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Explore_Tab_Click_Activity_Zone);
            }
        });
        wb5 wb5Var11 = this.d;
        if (wb5Var11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Iterator it = y42.h(new Object[]{wb5Var11.k, wb5Var11.c, wb5Var11.d}).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setOnClickListener(new View.OnClickListener() { // from class: cr3
                public final void onClick(View view2) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamics_switch_regions_V1640);
                    DiscoverMainFragment discoverMainFragment = this.a;
                    wb5 wb5Var12 = discoverMainFragment.d;
                    if (wb5Var12 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    if (wb5Var12.o.getCurrentItem() == 2) {
                        RoomContinentsListDialog roomContinentsListDialogO = r6a.o(RoomContinentsListDialog.g, 2);
                        roomContinentsListDialogO.U6(discoverMainFragment);
                        discoverMainFragment.showDialogFragment(roomContinentsListDialogO);
                    } else {
                        wb5 wb5Var13 = discoverMainFragment.d;
                        if (wb5Var13 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        wb5Var13.o.setCurrentItem(2);
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_dynamic_square_entrance_v1_6_0_0);
                    }
                }
            });
        }
        wb5 wb5Var12 = this.d;
        if (wb5Var12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Iterator it2 = y42.h(new Object[]{wb5Var12.g, wb5Var12.m}).iterator();
        while (it2.hasNext()) {
            CommonViewExtKt.setOneClickListener((View) it2.next(), new yq3(this, i2));
        }
        int size = arrayList.size();
        int i3 = this.h;
        if (1 > i3 || i3 >= size) {
            return;
        }
        wb5 wb5Var13 = this.d;
        if (wb5Var13 != null) {
            wb5Var13.o.setCurrentItem(i3, false);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}
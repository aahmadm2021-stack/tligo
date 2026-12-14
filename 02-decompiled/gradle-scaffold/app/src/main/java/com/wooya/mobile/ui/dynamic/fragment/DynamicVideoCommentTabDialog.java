package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.wooya.mobile.base.fragment.BaseTransparentBottomSheetDialogFragment;
import com.wooya.mobile.ui.dynamic.fragment.DynamicVideoCommentTabDialog;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.iee;
import defpackage.mv0;
import defpackage.n82;
import defpackage.o82;
import defpackage.qc0;
import defpackage.sq2;
import defpackage.tk3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class DynamicVideoCommentTabDialog extends BaseTransparentBottomSheetDialogFragment implements n82 {
    public tk3 c;
    public final ta7 d;
    public final ta7 e;
    public final ta7 f;
    public int g;
    public int h;
    public int i;

    public DynamicVideoCommentTabDialog() {
        final int i = 0;
        this.d = kotlin.a.b(new Function0(this) { // from class: ga4
            public final /* synthetic */ DynamicVideoCommentTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                DynamicVideoCommentTabDialog dynamicVideoCommentTabDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = dynamicVideoCommentTabDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("id") : 0L);
                    case 1:
                        Bundle arguments2 = dynamicVideoCommentTabDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("uid") : 0L);
                    default:
                        Bundle arguments3 = dynamicVideoCommentTabDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("tabIndex") : 0);
                }
            }
        });
        final int i2 = 1;
        this.e = kotlin.a.b(new Function0(this) { // from class: ga4
            public final /* synthetic */ DynamicVideoCommentTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                DynamicVideoCommentTabDialog dynamicVideoCommentTabDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = dynamicVideoCommentTabDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("id") : 0L);
                    case 1:
                        Bundle arguments2 = dynamicVideoCommentTabDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("uid") : 0L);
                    default:
                        Bundle arguments3 = dynamicVideoCommentTabDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("tabIndex") : 0);
                }
            }
        });
        final int i3 = 2;
        this.f = kotlin.a.b(new Function0(this) { // from class: ga4
            public final /* synthetic */ DynamicVideoCommentTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                DynamicVideoCommentTabDialog dynamicVideoCommentTabDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = dynamicVideoCommentTabDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("id") : 0L);
                    case 1:
                        Bundle arguments2 = dynamicVideoCommentTabDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("uid") : 0L);
                    default:
                        Bundle arguments3 = dynamicVideoCommentTabDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("tabIndex") : 0);
                }
            }
        });
    }

    public final long U6() {
        return ((Number) this.d.getValue()).longValue();
    }

    @Override // defpackage.n82
    public final void c(int i) {
        tk3 tk3Var = this.c;
        if (tk3Var != null) {
            tk3Var.c.setCurrentItem(i);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.dialog_dynamic_video_comment_tab, viewGroup, false);
        tk3 tk3VarBind = tk3.bind(viewInflate);
        tk3VarBind.getClass();
        this.c = tk3VarBind;
        return viewInflate;
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        final int i = 0;
        this.h = arguments != null ? arguments.getInt("commentCount") : 0;
        Bundle arguments2 = getArguments();
        this.g = arguments2 != null ? arguments2.getInt("likeCount") : 0;
        Bundle arguments3 = getArguments();
        this.i = arguments3 != null ? arguments3.getInt("giftCount") : 0;
        getChildFragmentManager().g0("DynamicCommentListFragment_RESULT", this, new cf5(this) { // from class: ha4
            public final /* synthetic */ DynamicVideoCommentTabDialog b;

            {
                this.b = this;
            }

            public final void h(Bundle bundle2, String str) {
                TextView textView;
                LinearLayout linearLayout;
                LinearLayout linearLayout2;
                int i2 = i;
                DynamicVideoCommentTabDialog dynamicVideoCommentTabDialog = this.b;
                switch (i2) {
                    case 0:
                        dynamicVideoCommentTabDialog.h = bundle2.getInt("DynamicCommentListFragment_COUNT");
                        tk3 tk3Var = dynamicVideoCommentTabDialog.c;
                        if (tk3Var == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        r82 navigator = tk3Var.b.getNavigator();
                        r82 r82Var = navigator instanceof r82 ? navigator : null;
                        z56 z56Var = (r82Var == null || (linearLayout = r82Var.b) == null) ? null : (z56) linearLayout.getChildAt(1);
                        textView = z56Var instanceof TextView ? (TextView) z56Var : null;
                        if (textView != null) {
                            textView.setText(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_comment_size, new Object[]{String.valueOf(dynamicVideoCommentTabDialog.h)}));
                            return;
                        }
                        return;
                    case 1:
                        dynamicVideoCommentTabDialog.g = bundle2.getInt("DynamicLikeListFragment_COUNT");
                        tk3 tk3Var2 = dynamicVideoCommentTabDialog.c;
                        if (tk3Var2 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        r82 navigator2 = tk3Var2.b.getNavigator();
                        r82 r82Var2 = navigator2 instanceof r82 ? navigator2 : null;
                        z56 z56Var2 = (r82Var2 == null || (linearLayout2 = r82Var2.b) == null) ? null : (z56) linearLayout2.getChildAt(0);
                        textView = z56Var2 instanceof TextView ? (TextView) z56Var2 : null;
                        if (textView != null) {
                            textView.setText(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_like_size, new Object[]{String.valueOf(dynamicVideoCommentTabDialog.g)}));
                            return;
                        }
                        return;
                    default:
                        dynamicVideoCommentTabDialog.i = bundle2.getInt("DynamicGiftVideoListFragment_COUNT");
                        return;
                }
            }
        });
        final int i2 = 1;
        getChildFragmentManager().g0("DynamicLikeListFragment_RESULT", this, new cf5(this) { // from class: ha4
            public final /* synthetic */ DynamicVideoCommentTabDialog b;

            {
                this.b = this;
            }

            public final void h(Bundle bundle2, String str) {
                TextView textView;
                LinearLayout linearLayout;
                LinearLayout linearLayout2;
                int i3 = i2;
                DynamicVideoCommentTabDialog dynamicVideoCommentTabDialog = this.b;
                switch (i3) {
                    case 0:
                        dynamicVideoCommentTabDialog.h = bundle2.getInt("DynamicCommentListFragment_COUNT");
                        tk3 tk3Var = dynamicVideoCommentTabDialog.c;
                        if (tk3Var == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        r82 navigator = tk3Var.b.getNavigator();
                        r82 r82Var = navigator instanceof r82 ? navigator : null;
                        z56 z56Var = (r82Var == null || (linearLayout = r82Var.b) == null) ? null : (z56) linearLayout.getChildAt(1);
                        textView = z56Var instanceof TextView ? (TextView) z56Var : null;
                        if (textView != null) {
                            textView.setText(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_comment_size, new Object[]{String.valueOf(dynamicVideoCommentTabDialog.h)}));
                            return;
                        }
                        return;
                    case 1:
                        dynamicVideoCommentTabDialog.g = bundle2.getInt("DynamicLikeListFragment_COUNT");
                        tk3 tk3Var2 = dynamicVideoCommentTabDialog.c;
                        if (tk3Var2 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        r82 navigator2 = tk3Var2.b.getNavigator();
                        r82 r82Var2 = navigator2 instanceof r82 ? navigator2 : null;
                        z56 z56Var2 = (r82Var2 == null || (linearLayout2 = r82Var2.b) == null) ? null : (z56) linearLayout2.getChildAt(0);
                        textView = z56Var2 instanceof TextView ? (TextView) z56Var2 : null;
                        if (textView != null) {
                            textView.setText(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_like_size, new Object[]{String.valueOf(dynamicVideoCommentTabDialog.g)}));
                            return;
                        }
                        return;
                    default:
                        dynamicVideoCommentTabDialog.i = bundle2.getInt("DynamicGiftVideoListFragment_COUNT");
                        return;
                }
            }
        });
        final int i3 = 2;
        getChildFragmentManager().g0("DynamicGiftVideoListFragment_RESULT", this, new cf5(this) { // from class: ha4
            public final /* synthetic */ DynamicVideoCommentTabDialog b;

            {
                this.b = this;
            }

            public final void h(Bundle bundle2, String str) {
                TextView textView;
                LinearLayout linearLayout;
                LinearLayout linearLayout2;
                int i4 = i3;
                DynamicVideoCommentTabDialog dynamicVideoCommentTabDialog = this.b;
                switch (i4) {
                    case 0:
                        dynamicVideoCommentTabDialog.h = bundle2.getInt("DynamicCommentListFragment_COUNT");
                        tk3 tk3Var = dynamicVideoCommentTabDialog.c;
                        if (tk3Var == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        r82 navigator = tk3Var.b.getNavigator();
                        r82 r82Var = navigator instanceof r82 ? navigator : null;
                        z56 z56Var = (r82Var == null || (linearLayout = r82Var.b) == null) ? null : (z56) linearLayout.getChildAt(1);
                        textView = z56Var instanceof TextView ? (TextView) z56Var : null;
                        if (textView != null) {
                            textView.setText(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_comment_size, new Object[]{String.valueOf(dynamicVideoCommentTabDialog.h)}));
                            return;
                        }
                        return;
                    case 1:
                        dynamicVideoCommentTabDialog.g = bundle2.getInt("DynamicLikeListFragment_COUNT");
                        tk3 tk3Var2 = dynamicVideoCommentTabDialog.c;
                        if (tk3Var2 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        r82 navigator2 = tk3Var2.b.getNavigator();
                        r82 r82Var2 = navigator2 instanceof r82 ? navigator2 : null;
                        z56 z56Var2 = (r82Var2 == null || (linearLayout2 = r82Var2.b) == null) ? null : (z56) linearLayout2.getChildAt(0);
                        textView = z56Var2 instanceof TextView ? (TextView) z56Var2 : null;
                        if (textView != null) {
                            textView.setText(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_like_size, new Object[]{String.valueOf(dynamicVideoCommentTabDialog.g)}));
                            return;
                        }
                        return;
                    default:
                        dynamicVideoCommentTabDialog.i = bundle2.getInt("DynamicGiftVideoListFragment_COUNT");
                        return;
                }
            }
        });
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new TabInfo(0, getString(R.string.dynamic_like_size, new Object[]{String.valueOf(this.g)})));
        arrayList.add(new TabInfo(1, getString(R.string.dynamic_comment_size, new Object[]{String.valueOf(this.h)})));
        arrayList.add(new TabInfo(2, getString(R.string.dynamic_gift_size, new Object[]{String.valueOf(this.i)})));
        ArrayList arrayList2 = new ArrayList(2);
        Fragment fragmentE = getChildFragmentManager().E("f0");
        if (fragmentE == null) {
            Bundle bundleH = ep.h(new Pair[]{new Pair("id", Long.valueOf(U6()))});
            Fragment dynamicLikeListFragment = new DynamicLikeListFragment();
            dynamicLikeListFragment.setArguments(bundleH);
            fragmentE = dynamicLikeListFragment;
        }
        arrayList2.add(fragmentE);
        Fragment fragmentE2 = getChildFragmentManager().E("f1");
        if (fragmentE2 == null) {
            Bundle bundleH2 = ep.h(new Pair[]{new Pair("id", Long.valueOf(U6())), new Pair("uid", Long.valueOf(((Number) this.e.getValue()).longValue())), new Pair("showInput", Boolean.TRUE)});
            Fragment dynamicCommentListFragment = new DynamicCommentListFragment();
            dynamicCommentListFragment.setArguments(bundleH2);
            fragmentE2 = dynamicCommentListFragment;
        }
        arrayList2.add(fragmentE2);
        Fragment fragmentE3 = getChildFragmentManager().E("f2");
        if (fragmentE3 == null) {
            Bundle bundleD = pze.d(U6(), "id");
            Fragment dynamicGiftVideoListFragment = new DynamicGiftVideoListFragment();
            dynamicGiftVideoListFragment.setArguments(bundleD);
            fragmentE3 = dynamicGiftVideoListFragment;
        }
        arrayList2.add(fragmentE3);
        tk3 tk3Var = this.c;
        if (tk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        MagicIndicator magicIndicator = tk3Var.b;
        r82 r82Var = new r82(requireContext());
        o82 o82Var = new o82((List) arrayList);
        o82Var.l = this;
        o82Var.d = R.color.color_999999;
        o82Var.f = R.color.color_333333;
        o82Var.e = R.color.color_333333;
        o82Var.k = Typeface.DEFAULT_BOLD;
        r82Var.setAdjustMode(false);
        o82Var.c = 12.0f;
        o82Var.g = 13.0f;
        o82Var.j = 14;
        r82Var.setAdapter(o82Var);
        magicIndicator.setNavigator(r82Var);
        tk3 tk3Var2 = this.c;
        if (tk3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ViewPager2 viewPager2 = tk3Var2.c;
        viewPager2.setAdapter(new mv0(getChildFragmentManager(), arrayList2, getLifecycle()));
        viewPager2.setOffscreenPageLimit(arrayList2.size());
        tk3 tk3Var3 = this.c;
        if (tk3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        iee.b(tk3Var3.b, tk3Var3.c);
        tk3 tk3Var4 = this.c;
        if (tk3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        tk3Var4.c.setCurrentItem(((Number) this.f.getValue()).intValue(), false);
        AppViewModel.Companion.get().getCommentUpdate().e(this, new qc0(12, new sq2(this, 18)));
    }
}
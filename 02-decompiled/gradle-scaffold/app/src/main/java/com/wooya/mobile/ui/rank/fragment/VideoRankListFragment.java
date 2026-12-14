package com.wooya.mobile.ui.rank.fragment;

import com.wooya.mobile.R;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.viewpager2.widget.ViewPager2;
import com.tongdaxing.xchat_core.rank.RankTypePreloadModel;
import com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.b9d;
import defpackage.gh5;
import defpackage.iee;
import defpackage.n82;
import defpackage.o82;
import defpackage.p5e;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: isMine
 * Key Role Branches:
 *   - L52 [Self vs Other]: if (rankTypePreloadModel.isMine()) {
 */

public final class VideoRankListFragment extends BaseLazyFragment implements n82 {
    public RankTypePreloadModel c;
    public gh5 d;
    public final ta7 e = a.a(LazyThreadSafetyMode.NONE, new b9d(this, 22));

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final View W6(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = gh5.d;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        gh5 gh5Var = (gh5) hbe.inflateInternal(layoutInflater, R.layout.fragment_video_rank_list, viewGroup, false, (Object) null);
        gh5Var.getClass();
        this.d = gh5Var;
        View root = gh5Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final void X6() {
        RankTypePreloadModel rankTypePreloadModel = this.c;
        if (rankTypePreloadModel == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        if (rankTypePreloadModel.isMine()) { // [ROLE: Self vs Other]
            RankTypePreloadModel rankTypePreloadModel2 = this.c;
            if (rankTypePreloadModel2 == null) {
                Intrinsics.h("_preloadModel");
                throw null;
            }
            int rankType = rankTypePreloadModel2.getRankType();
            if (rankType == 1) {
                gh5 gh5Var = this.d;
                if (gh5Var == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                gh5Var.a.setImageResource(R.mipmap.ic_mine_rank_tab_bg1);
            } else if (rankType == 2) {
                gh5 gh5Var2 = this.d;
                if (gh5Var2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                gh5Var2.a.setImageResource(R.mipmap.ic_mine_rank_tab_bg2);
            }
            gh5 gh5Var3 = this.d;
            if (gh5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            kj2 layoutParams = gh5Var3.b.getLayoutParams();
            kj2 kj2Var = layoutParams instanceof kj2 ? layoutParams : null;
            if (kj2Var != null) {
                ((ViewGroup.MarginLayoutParams) kj2Var).height = getResources().getDimensionPixelOffset(R.dimen.dp_32);
            }
            if (kj2Var != null) {
                ((ViewGroup.MarginLayoutParams) kj2Var).topMargin = getResources().getDimensionPixelOffset(R.dimen.dp_12);
            }
            gh5 gh5Var4 = this.d;
            if (gh5Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            gh5Var4.b.setLayoutParams(kj2Var);
        }
        gh5 gh5Var5 = this.d;
        if (gh5Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        MagicIndicator magicIndicator = gh5Var5.b;
        r82 r82Var = new r82(requireContext());
        o82 o82Var = new o82((List) this.e.getValue());
        o82Var.l = this;
        o82Var.d = R.color.white_alpha_60;
        RankTypePreloadModel rankTypePreloadModel3 = this.c;
        if (rankTypePreloadModel3 == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        o82Var.f = rankTypePreloadModel3.isMine() ? R.color.transparent : R.color.white;
        o82Var.e = R.color.white;
        o82Var.k = Typeface.DEFAULT_BOLD;
        r82Var.setAdjustMode(true);
        RankTypePreloadModel rankTypePreloadModel4 = this.c;
        if (rankTypePreloadModel4 == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        o82Var.c = rankTypePreloadModel4.isMine() ? 10.0f : 0.0f;
        RankTypePreloadModel rankTypePreloadModel5 = this.c;
        if (rankTypePreloadModel5 == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        o82Var.g = rankTypePreloadModel5.isMine() ? 0.0f : 13.0f;
        o82Var.j = 14;
        r82Var.setAdapter(o82Var);
        magicIndicator.setNavigator(r82Var);
        gh5 gh5Var6 = this.d;
        if (gh5Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ViewPager2 viewPager2 = gh5Var6.c;
        RankTypePreloadModel rankTypePreloadModel6 = this.c;
        if (rankTypePreloadModel6 == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        viewPager2.setAdapter(new p5e(this, rankTypePreloadModel6));
        viewPager2.setOffscreenPageLimit(4);
        gh5 gh5Var7 = this.d;
        if (gh5Var7 != null) {
            iee.b(gh5Var7.b, gh5Var7.c);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // defpackage.n82
    public final void c(int i) {
        gh5 gh5Var = this.d;
        if (gh5Var != null) {
            gh5Var.c.setCurrentItem(i);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        RankTypePreloadModel rankTypePreloadModelInit;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (rankTypePreloadModelInit = (RankTypePreloadModel) arguments.getParcelable("BUNDLE_KEY")) == null) {
            rankTypePreloadModelInit = RankTypePreloadModel.Companion.init();
        }
        this.c = rankTypePreloadModelInit;
    }
}
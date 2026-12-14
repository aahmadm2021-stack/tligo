package com.wooya.mobile.room.youtube;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.ViewExtKt;
import com.tongdaxing.xchat_core.youtube.MovieFavoriteBean;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.partymode.presenter.PartyModePresenter;
import com.wooya.mobile.ui.widget.view.GradientTextView;
import defpackage.bw7;
import defpackage.fo8;
import defpackage.hh8;
import defpackage.n66;
import defpackage.om3;
import defpackage.qc0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@ev2(PartyModePresenter.class)
public final class MovieFavoriteRankDialog extends BaseMvpDialogFragment<n66, PartyModePresenter> implements n66 {
    public om3 i;
    public final MovieFavoriteRankAdapter j = new MovieFavoriteRankAdapter(new MovieFavoriteRankDialog$rankAdapter$1(this));
    public final HashSet k = new HashSet();
    public final ta7 l = a.b(new bw7(this, 15));
    public boolean m;
    public long n;
    public boolean o;

    public static final int U6(MovieFavoriteRankDialog movieFavoriteRankDialog, int i) {
        return (int) (i * movieFavoriteRankDialog.getResources().getDisplayMetrics().density);
    }

    @Override // defpackage.n66
    public final void G4(String str, boolean z) {
        str.getClass();
        this.k.remove(str);
        MovieFavoriteRankAdapter movieFavoriteRankAdapter = this.j;
        movieFavoriteRankAdapter.f(str, z);
        movieFavoriteRankAdapter.e(str, false);
        ((fo8) this.l.getValue()).a(str, z);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int S6() {
        return hx.E(this) ? 8388613 : 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final boolean T6() {
        return !hx.E(this);
    }

    public final void V6() {
        if (this.o) {
            return;
        }
        this.o = true;
        this.n = ((fo8) this.l.getValue()).d;
        final PartyModePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            com.wooya.mobile.room.model.a aVar = mvpPresenter.a;
            HttpRequestCallBack<List<? extends MovieFavoriteBean>> httpRequestCallBack = new HttpRequestCallBack<List<? extends MovieFavoriteBean>>() { // from class: com.wooya.mobile.room.partymode.presenter.PartyModePresenter$getMovieFavoriteRank$1
                public final void onFailure(int i, String str) {
                    PartyModePresenter partyModePresenter = mvpPresenter;
                    n66 n66Var = (n66) partyModePresenter.getMvpView();
                    if (n66Var != null) {
                        n66Var.toast(str);
                    }
                    n66 n66Var2 = (n66) partyModePresenter.getMvpView();
                    if (n66Var2 != null) {
                        n66Var2.Z0(null);
                    }
                }

                public final void onSuccess(String str, Object obj) {
                    EmptyList emptyList = (List) obj;
                    n66 n66Var = (n66) mvpPresenter.getMvpView();
                    if (n66Var != null) {
                        if (emptyList == null) {
                            emptyList = EmptyList.INSTANCE;
                        }
                        n66Var.Z0(emptyList);
                    }
                }
            };
            Map defaultParams = aVar.getDefaultParams();
            defaultParams.put("page", String.valueOf(1));
            defaultParams.put("pageSize", String.valueOf(10));
            aVar.getRequest(UriProvider.roomMovieFavoriteRank(), defaultParams, httpRequestCallBack);
        }
    }

    @Override // defpackage.n66
    public final void Z0(List list) {
        this.o = false;
        if (getView() == null) {
            return;
        }
        if (this.m || this.n != ((fo8) this.l.getValue()).d) {
            this.m = false;
            V6();
        } else {
            if (list == null) {
                return;
            }
            this.j.setNewData(new ArrayList(list));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = om3.g;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        om3 om3Var = (om3) hbe.inflateInternal(layoutInflater, R.layout.dialog_movie_favorite_rank, viewGroup, false, (Object) null);
        om3Var.getClass();
        this.i = om3Var;
        View root = om3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onDestroyView() {
        om3 om3Var = this.i;
        if (om3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        om3Var.e.setAdapter((RecyclerView.Adapter) null);
        super.onDestroyView();
    }

    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.5f);
            window.addFlags(2);
            window.setLayout(-1, -1);
        }
        if (hx.E(this)) {
            Dialog dialog2 = getDialog();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            fragmentActivityRequireActivity.getClass();
            hx.c(dialog2, fragmentActivityRequireActivity);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        if (hx.E(this)) {
            om3 om3Var = this.i;
            if (om3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ConstraintLayout constraintLayout = om3Var.d;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.height = -1;
            constraintLayout.setLayoutParams(layoutParams);
            om3 om3Var2 = this.i;
            if (om3Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ImageView imageView = om3Var2.b;
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            layoutParams2.height = U6(this, 144);
            imageView.setLayoutParams(layoutParams2);
            om3 om3Var3 = this.i;
            if (om3Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            om3Var3.f.setTextSize(22.0f);
            om3 om3Var4 = this.i;
            if (om3Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            GradientTextView gradientTextView = om3Var4.f;
            kj2 layoutParams3 = gradientTextView.getLayoutParams();
            layoutParams3.getClass();
            kj2 kj2Var = layoutParams3;
            ((ViewGroup.MarginLayoutParams) kj2Var).height = U6(this, 36);
            ((ViewGroup.MarginLayoutParams) kj2Var).topMargin = U6(this, 76);
            gradientTextView.setLayoutParams(kj2Var);
            om3 om3Var5 = this.i;
            if (om3Var5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ImageView imageView2 = om3Var5.c;
            kj2 layoutParams4 = imageView2.getLayoutParams();
            layoutParams4.getClass();
            kj2 kj2Var2 = layoutParams4;
            ((ViewGroup.MarginLayoutParams) kj2Var2).height = 0;
            om3 om3Var6 = this.i;
            if (om3Var6 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            kj2Var2.j = om3Var6.f.getId();
            ((ViewGroup.MarginLayoutParams) kj2Var2).topMargin = U6(this, 12);
            imageView2.setLayoutParams(kj2Var2);
            View viewFindViewById = view.findViewById(R.id.movie_rank_panel);
            viewFindViewById.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            viewFindViewById.setBackgroundColor(-1);
            Dialog dialog = getDialog();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            fragmentActivityRequireActivity.getClass();
            hx.c(dialog, fragmentActivityRequireActivity);
        }
        om3 om3Var7 = this.i;
        if (om3Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        GradientTextView gradientTextView2 = om3Var7.f;
        gradientTextView2.getClass();
        ViewExtKt.setFontWight(gradientTextView2, 700);
        om3 om3Var8 = this.i;
        if (om3Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        om3Var8.a.setOnClickListener(new View.OnClickListener() { // from class: do8
            public final void onClick(View view2) {
                this.a.dismissAllowingStateLoss();
            }
        });
        om3 om3Var9 = this.i;
        if (om3Var9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView recyclerView = om3Var9.e;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        MovieFavoriteRankAdapter movieFavoriteRankAdapter = this.j;
        recyclerView.setAdapter(movieFavoriteRankAdapter);
        movieFavoriteRankAdapter.setOnItemClickListener(new hh8(this, 6));
        this.o = false;
        this.m = false;
        Ref.LongRef longRef = new Ref.LongRef();
        ta7 ta7Var = this.l;
        longRef.element = ((fo8) ta7Var.getValue()).d;
        ((fo8) ta7Var.getValue()).b.e(getViewLifecycleOwner(), new qc0(18, new ie6(11, longRef, this)));
        V6();
    }

    @Override // defpackage.n66
    public final void w5(String str) {
        str.getClass();
        this.k.remove(str);
        this.j.e(str, false);
    }
}
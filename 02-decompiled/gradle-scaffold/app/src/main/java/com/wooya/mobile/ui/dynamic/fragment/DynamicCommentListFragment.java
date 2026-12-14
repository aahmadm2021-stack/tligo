package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.dynamic.DynamicCommentBean;
import com.tongdaxing.xchat_core.dynamic.DynamicCommentListResponseBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.dynamic.adapter.CommentListAdapter;
import com.wooya.mobile.ui.dynamic.fragment.DynamicCommentListFragment;
import com.wooya.mobile.ui.dynamic.fragment.DynamicInputFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.a34;
import defpackage.ac5;
import defpackage.j56;
import defpackage.q24;
import defpackage.r24;
import defpackage.u;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
public final class DynamicCommentListFragment extends BaseMvpListFragment<CommentListAdapter, j56, DynamicPresenter> implements j56, bg4 {
    public final ta7 f;
    public final ta7 g;
    public final ta7 h;
    public a34 i;
    public CommonSelectPopupDialog j;
    public CommonSelectPopupDialog k;
    public CommonSelectPopupDialog l;
    public CommonSelectPopupDialog m;
    public boolean n;
    public long o;
    public int p = 1;
    public ac5 q;
    public int r;

    public DynamicCommentListFragment() {
        final int i = 1;
        this.f = kotlin.a.b(new Function0(this) { // from class: m24
            public final /* synthetic */ DynamicCommentListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                DynamicCommentListFragment dynamicCommentListFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = dynamicCommentListFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("showInput") : false);
                    case 1:
                        Bundle arguments2 = dynamicCommentListFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("id") : 0L);
                    default:
                        Bundle arguments3 = dynamicCommentListFragment.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("uid") : 0L);
                }
            }
        });
        final int i2 = 2;
        this.g = kotlin.a.b(new Function0(this) { // from class: m24
            public final /* synthetic */ DynamicCommentListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                DynamicCommentListFragment dynamicCommentListFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = dynamicCommentListFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("showInput") : false);
                    case 1:
                        Bundle arguments2 = dynamicCommentListFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("id") : 0L);
                    default:
                        Bundle arguments3 = dynamicCommentListFragment.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("uid") : 0L);
                }
            }
        });
        final int i3 = 0;
        this.h = kotlin.a.b(new Function0(this) { // from class: m24
            public final /* synthetic */ DynamicCommentListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                DynamicCommentListFragment dynamicCommentListFragment = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = dynamicCommentListFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("showInput") : false);
                    case 1:
                        Bundle arguments2 = dynamicCommentListFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("id") : 0L);
                    default:
                        Bundle arguments3 = dynamicCommentListFragment.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("uid") : 0L);
                }
            }
        });
    }

    @Override // defpackage.j56
    public final void E() {
        T6(new ArrayList());
    }

    public final void R1() {
        this.o = 0L;
        super.R1();
    }

    @Override // defpackage.j56
    public final void V5() {
        CommonSelectPopupDialog commonSelectPopupDialog = this.m;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
    }

    public final BaseQuickAdapter W6() {
        CommentListAdapter commentListAdapter = new CommentListAdapter(false);
        commentListAdapter.setOnItemClickListener(new q24(commentListAdapter, this));
        commentListAdapter.setOnItemChildClickListener(new q24(commentListAdapter, this));
        return commentListAdapter;
    }

    @Override // defpackage.j56
    public final void e1() {
        CommonSelectPopupDialog commonSelectPopupDialog = this.l;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
        CommonSelectPopupDialog commonSelectPopupDialog2 = this.k;
        if (commonSelectPopupDialog2 != null) {
            commonSelectPopupDialog2.dismiss();
        }
    }

    public final void e7(boolean z) {
        super.e7(z);
        if (z) {
            this.o = 0L;
        }
        getMvpPresenter().j(1, ((BaseMvpListFragment) this).e, this.o, f7(), this.p);
    }

    public final long f7() {
        return ((Number) this.f.getValue()).longValue();
    }

    @Override // defpackage.j56
    public final void g4(DynamicCommentListResponseBean dynamicCommentListResponseBean) {
        List list;
        DynamicCommentBean dynamicCommentBean;
        this.o = (dynamicCommentListResponseBean == null || (list = dynamicCommentListResponseBean.getList()) == null || (dynamicCommentBean = (DynamicCommentBean) CollectionsKt.U(list)) == null) ? 0L : dynamicCommentBean.getId();
        if (((BaseMvpListFragment) this).e == 1 && dynamicCommentListResponseBean != null) {
            getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("DynamicCommentListFragment_COUNT", Integer.valueOf(dynamicCommentListResponseBean.getTotalCount()))}), "DynamicCommentListFragment_RESULT");
        }
        if (dynamicCommentListResponseBean != null) {
            this.r = dynamicCommentListResponseBean.getTotalCount();
            ac5 ac5Var = this.q;
            if (ac5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ac5Var.e.setText(getString(R.string.dynamic_comment_size, new Object[]{String.valueOf(dynamicCommentListResponseBean.getTotalCount())}));
        } else {
            ac5 ac5Var2 = this.q;
            if (ac5Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ac5Var2.e.setText(getString(R.string.dynamic_comment_size, new Object[]{"0"}));
        }
        T6(dynamicCommentListResponseBean != null ? dynamicCommentListResponseBean.getList() : null);
    }

    @Override // defpackage.j56
    public final void g6() {
        CommonSelectPopupDialog commonSelectPopupDialog = this.j;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        ac5 ac5VarBind = ac5.bind(layoutInflater.inflate(R.layout.fragment_dynamic_comment_list, viewGroup, false));
        ac5VarBind.getClass();
        this.q = ac5VarBind;
        ConstraintLayout constraintLayout = ac5VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.n) {
            return;
        }
        this.n = true;
        getMvpPresenter().j(1, ((BaseMvpListFragment) this).e, this.o, f7(), this.p);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        ac5 ac5Var = this.q;
        if (ac5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ac5Var.g.setOnClickListener(new View.OnClickListener() { // from class: l24
            public final void onClick(View view2) {
                DynamicCommentListFragment dynamicCommentListFragment = this.a;
                if (dynamicCommentListFragment.p != 1) {
                    ac5 ac5Var2 = dynamicCommentListFragment.q;
                    if (ac5Var2 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ac5Var2.g.setTextColor(dynamicCommentListFragment.getResources().getColor(R.color.color_007AFF));
                    ac5 ac5Var3 = dynamicCommentListFragment.q;
                    if (ac5Var3 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ac5Var3.f.setTextColor(dynamicCommentListFragment.getResources().getColor(R.color.color_CCCCCC));
                    dynamicCommentListFragment.p = 1;
                    ((BaseMvpListFragment) dynamicCommentListFragment).a.setRefreshing(true);
                    dynamicCommentListFragment.e7(true);
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_details_click_latest_comments_sort_v1_6_0_0);
                }
            }
        });
        ac5 ac5Var2 = this.q;
        if (ac5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ac5Var2.f.setOnClickListener(new View.OnClickListener() { // from class: n24
            public final void onClick(View view2) {
                DynamicCommentListFragment dynamicCommentListFragment = this.a;
                if (dynamicCommentListFragment.p != 2) {
                    ac5 ac5Var3 = dynamicCommentListFragment.q;
                    if (ac5Var3 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ac5Var3.g.setTextColor(dynamicCommentListFragment.getResources().getColor(R.color.color_CCCCCC));
                    ac5 ac5Var4 = dynamicCommentListFragment.q;
                    if (ac5Var4 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ac5Var4.f.setTextColor(dynamicCommentListFragment.getResources().getColor(R.color.color_007AFF));
                    dynamicCommentListFragment.p = 2;
                    ((BaseMvpListFragment) dynamicCommentListFragment).a.setRefreshing(true);
                    dynamicCommentListFragment.e7(true);
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_details_click_popular_comments_sort_v1_6_0_0);
                }
            }
        });
        ((BaseMvpListFragment) this).b.addItemDecoration(new r24(this));
        final int i = 0;
        final int i2 = 1;
        if (((Boolean) this.h.getValue()).booleanValue()) {
            ac5 ac5Var3 = this.q;
            if (ac5Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(ac5Var3.c);
            ac5 ac5Var4 = this.q;
            if (ac5Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            AppCompatImageView appCompatImageView = ac5Var4.d;
            UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
            com.tongdaxing.erban.libcommon.glide.a.g(appCompatImageView, cacheLoginUserInfo != null ? cacheLoginUserInfo.avatar : null, true, 0, 4);
            ac5 ac5Var5 = this.q;
            if (ac5Var5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ac5Var5.b.setOnClickListener(new View.OnClickListener() { // from class: o24
                public final void onClick(View view2) {
                    DynamicCommentListFragment dynamicCommentListFragment = this.a;
                    long jF7 = dynamicCommentListFragment.f7();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("replayNick", UiStateKt.toastDefault);
                    bundle2.putLong("replayUid", 0L);
                    bundle2.putLong("RESULT_DYNAMIC_ID", jF7);
                    bundle2.putLong("commentId", 0L);
                    bundle2.putBoolean("isQuick", true);
                    bundle2.putBoolean("isComment", false);
                    DynamicInputFragment dynamicInputFragment = new DynamicInputFragment();
                    dynamicInputFragment.setArguments(bundle2);
                    dynamicCommentListFragment.showDialogFragment(dynamicInputFragment);
                }
            });
        }
        AppViewModel.Companion companion = AppViewModel.Companion;
        int i3 = 7;
        companion.get().getCommentUpdate().e(getViewLifecycleOwner(), new u(i3, new Function1(this) { // from class: p24
            public final /* synthetic */ DynamicCommentListFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x005e  */
            /* JADX WARN: Code duplicated, block: B:82:0x018a  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
                  (r3v7 java.lang.Object) from 0x0185: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:78:0x0184, B:130:0x0185] A[DONT_GENERATE, DONT_INLINE]
                  (r3v7 java.lang.Object) from 0x0175: CHECK_CAST (com.tongdaxing.xchat_core.dynamic.DynamicCommentBean) (r3v7 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
                	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
                	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
                */
            public final java.lang.Object invoke(java.lang.Object r13) {
                /*
                    Method dump skipped, instruction units count: 634
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.p24.invoke(java.lang.Object):java.lang.Object");
            }
        }));
        companion.get().getDynamicUserUpdate().e(getViewLifecycleOwner(), new u(i3, new Function1(this) { // from class: p24
            public final /* synthetic */ DynamicCommentListFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x005e  */
            /* JADX WARN: Code duplicated, block: B:82:0x018a  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
                  (r3v7 java.lang.Object) from 0x0185: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:78:0x0184, B:130:0x0185] A[DONT_GENERATE, DONT_INLINE]
                  (r3v7 java.lang.Object) from 0x0175: CHECK_CAST (com.tongdaxing.xchat_core.dynamic.DynamicCommentBean) (r3v7 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
                	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
                */
            public final java.lang.Object invoke(java.lang.Object r13) {
                /*
                    Method dump skipped, instruction units count: 634
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.p24.invoke(java.lang.Object):java.lang.Object");
            }
        }));
        final int i4 = 2;
        companion.get().getDynamicCommentUpdate().e(getViewLifecycleOwner(), new u(i3, new Function1(this) { // from class: p24
            public final /* synthetic */ DynamicCommentListFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x005e  */
            /* JADX WARN: Code duplicated, block: B:82:0x018a  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
                  (r3v7 java.lang.Object) from 0x0185: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:78:0x0184, B:130:0x0185] A[DONT_GENERATE, DONT_INLINE]
                  (r3v7 java.lang.Object) from 0x0175: CHECK_CAST (com.tongdaxing.xchat_core.dynamic.DynamicCommentBean) (r3v7 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
                */
            public final java.lang.Object invoke(java.lang.Object r13) {
                /*
                    Method dump skipped, instruction units count: 634
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.p24.invoke(java.lang.Object):java.lang.Object");
            }
        }));
    }
}
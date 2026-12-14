package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.dynamic.DynamicRecentTopicBean;
import com.tongdaxing.xchat_core.dynamic.DynamicRecentTopicListBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubListBean;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.FragmentExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.dynamic.view.DynamicHotTopicHeadView;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.b63;
import defpackage.cc5;
import defpackage.iee;
import defpackage.j56;
import defpackage.rc1;
import defpackage.sq2;
import defpackage.t54;
import defpackage.te;
import defpackage.u54;
import defpackage.v54;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 * Other-User / Visitor Signals: targetUid
 */
public final class DynamicHotTopicFragment extends BaseMvpFragment<j56, DynamicPresenter> implements j56 {
    public String a;
    public cc5 c;
    public boolean e;
    public boolean f;
    public long g;
    public final ta7 b = kotlin.a.a(LazyThreadSafetyMode.NONE, new u54(this, 4));
    public final ArrayList d = new ArrayList();

        @m43(c = "com.wooya.mobile.ui.dynamic.fragment.DynamicHotTopicFragment$onViewCreated$9", f = "DynamicHotTopicFragment.kt", l = {183}, m = "invokeSuspend", v = 2)
    final class AnonymousClass9 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        int label;

        public AnonymousClass9(in2<? super AnonymousClass9> in2Var) {
            super(2, in2Var);
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            return DynamicHotTopicFragment.this.new AnonymousClass9(in2Var);
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0022 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:12:0x0023). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L14
                if (r1 != r2) goto Ld
                kotlin.b.b(r6)
                goto L23
            Ld:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                l10.k(r5)
                r5 = 0
                return r5
            L14:
                kotlin.b.b(r6)
            L17:
                r5.label = r2
                r3 = 60000(0xea60, double:2.9644E-319)
                java.lang.Object r6 = kotlinx.coroutines.a.c(r3, r5)
                if (r6 != r0) goto L23
                return r0
            L23:
                com.wooya.mobile.ui.dynamic.fragment.DynamicHotTopicFragment r6 = com.wooya.mobile.ui.dynamic.fragment.DynamicHotTopicFragment.this
                r6.S6()
                com.wooya.mobile.ui.dynamic.fragment.DynamicHotTopicFragment r6 = com.wooya.mobile.ui.dynamic.fragment.DynamicHotTopicFragment.this
                r6.R6()
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.dynamic.fragment.DynamicHotTopicFragment.AnonymousClass9.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // defpackage.j56
    public final void B(DynamicRecentTopicListBean dynamicRecentTopicListBean) {
        this.g = dynamicRecentTopicListBean.getLastId();
        List topicInfoDTOList = dynamicRecentTopicListBean.getTopicInfoDTOList();
        if ((topicInfoDTOList != null ? topicInfoDTOList.size() : 0) < 3) {
            this.g = 0L;
        }
        cc5 cc5Var = this.c;
        if (cc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        DynamicHotTopicHeadView dynamicHotTopicHeadView = cc5Var.b;
        List topicInfoDTOList2 = dynamicRecentTopicListBean.getTopicInfoDTOList();
        hm9 hm9Var = dynamicHotTopicHeadView.a;
        hm9Var.setValue(v54.a((v54) hm9Var.getValue(), null, topicInfoDTOList2, null, 5));
    }

    @Override // defpackage.j56
    public final void C6(List list) {
        Object next;
        DynamicRecentTopicBean dynamicRecentTopicBean;
        Object next2;
        DynamicRecentTopicBean dynamicRecentTopicBean2;
        cc5 cc5Var = this.c;
        if (cc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        hm9 hm9Var = cc5Var.b.a;
        List<DynamicRecentTopicBean> list2 = ((v54) hm9Var.getValue()).a;
        if (list2 != null) {
            for (DynamicRecentTopicBean dynamicRecentTopicBean3 : list2) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    } else {
                        next2 = it.next();
                        dynamicRecentTopicBean2 = (DynamicRecentTopicBean) next2;
                    }
                } while (dynamicRecentTopicBean2.getId() != dynamicRecentTopicBean2.getId());
                DynamicRecentTopicBean dynamicRecentTopicBean4 = (DynamicRecentTopicBean) next2;
                if (dynamicRecentTopicBean4 != null) {
                    dynamicRecentTopicBean3.setDynamicCount(dynamicRecentTopicBean4.getDynamicCount());
                }
            }
        }
        List<DynamicRecentTopicBean> list3 = ((v54) hm9Var.getValue()).b;
        if (list3 != null) {
            for (DynamicRecentTopicBean dynamicRecentTopicBean5 : list3) {
                Iterator it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                        dynamicRecentTopicBean = (DynamicRecentTopicBean) next;
                    }
                } while (dynamicRecentTopicBean.getId() != dynamicRecentTopicBean.getId());
                DynamicRecentTopicBean dynamicRecentTopicBean6 = (DynamicRecentTopicBean) next;
                if (dynamicRecentTopicBean6 != null) {
                    dynamicRecentTopicBean5.setDynamicCount(dynamicRecentTopicBean6.getDynamicCount());
                }
            }
        }
    }

    @Override // defpackage.j56
    public final void P5(DynamicRecentTopicListBean dynamicRecentTopicListBean) {
        cc5 cc5Var = this.c;
        if (cc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        DynamicHotTopicHeadView dynamicHotTopicHeadView = cc5Var.b;
        List topicInfoDTOList = dynamicRecentTopicListBean.getTopicInfoDTOList();
        hm9 hm9Var = dynamicHotTopicHeadView.a;
        hm9Var.setValue(v54.a((v54) hm9Var.getValue(), topicInfoDTOList, null, null, 6));
    }

    public final void R6() {
        if (isAdded() && this.f) {
            final DynamicPresenter mvpPresenter = getMvpPresenter();
            g74 g74Var = mvpPresenter.a;
            HttpRequestCallBack<DynamicClubListBean> httpRequestCallBack = new HttpRequestCallBack<DynamicClubListBean>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getClubHotTop$1
                public final void onFailure(int i, String str) {
                    j56 j56Var = (j56) mvpPresenter.getMvpView();
                    if (j56Var != null) {
                        j56Var.i1(null);
                    }
                }

                public final void onSuccess(String str, Object obj) {
                    DynamicClubListBean dynamicClubListBean = (DynamicClubListBean) obj;
                    j56 j56Var = (j56) mvpPresenter.getMvpView();
                    if (j56Var != null) {
                        j56Var.i1(dynamicClubListBean != null ? dynamicClubListBean.getList() : null);
                    }
                }
            };
            g74Var.getClass();
            g74Var.getRequest(UriProvider.clubGetTopList(), g74Var.getDefaultParams(), httpRequestCallBack);
        }
    }

    public final void S6() {
        if (isAdded() && this.f) {
            cc5 cc5Var = this.c;
            if (cc5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            List<Long> topicIds = cc5Var.b.getTopicIds();
            if (topicIds.isEmpty()) {
                return;
            }
            final DynamicPresenter mvpPresenter = getMvpPresenter();
            mvpPresenter.getClass();
            g74 g74Var = mvpPresenter.a;
            HttpRequestCallBack<List<? extends DynamicRecentTopicBean>> httpRequestCallBack = new HttpRequestCallBack<List<? extends DynamicRecentTopicBean>>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getDynamicListTopicRecentlyCount$1
                public final void onSuccess(String str, Object obj) {
                    j56 j56Var;
                    List list = (List) obj;
                    if (list == null || (j56Var = (j56) mvpPresenter.getMvpView()) == null) {
                        return;
                    }
                    j56Var.C6(list);
                }

                public final void onFailure(int i, String str) {
                }
            };
            g74Var.getClass();
            Map defaultParams = g74Var.getDefaultParams();
            defaultParams.put("targetTopicIds", JsonParser.toJson(topicIds));
            g74Var.postRequest(UriProvider.dynamicListTopicRecentlySize(), defaultParams, httpRequestCallBack);
        }
    }

    public final int getRootLayoutId() {
        return 0;
    }

    @Override // defpackage.j56
    public final void i1(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        cc5 cc5Var = this.c;
        if (cc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        hm9 hm9Var = cc5Var.b.a;
        hm9Var.setValue(v54.a((v54) hm9Var.getValue(), null, null, list, 3));
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        cc5 cc5VarBind = cc5.bind(layoutInflater.inflate(R.layout.fragment_dynamic_hot_topic, viewGroup, false));
        cc5VarBind.getClass();
        this.c = cc5VarBind;
        CoordinatorLayout coordinatorLayout = cc5VarBind.a;
        coordinatorLayout.getClass();
        return coordinatorLayout;
    }

    public final void onDestroyView() {
        cc5 cc5Var = this.c;
        if (cc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        DynamicHotTopicHeadView dynamicHotTopicHeadView = cc5Var.b;
        dynamicHotTopicHeadView.b = null;
        dynamicHotTopicHeadView.c = null;
        dynamicHotTopicHeadView.d = null;
        dynamicHotTopicHeadView.e = null;
        dynamicHotTopicHeadView.f = null;
        super.onDestroyView();
    }

    public final void onPause() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onPause();
        this.f = false;
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        this.f = true;
        if (this.e) {
            return;
        }
        this.e = true;
        final DynamicPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.a.g(this.g, 1, new HttpRequestCallBack<DynamicRecentTopicListBean>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getDynamicListTopicRecently$1
            public final void onSuccess(String str, Object obj) {
                j56 j56Var;
                DynamicRecentTopicListBean dynamicRecentTopicListBean = (DynamicRecentTopicListBean) obj;
                if (dynamicRecentTopicListBean == null || (j56Var = (j56) mvpPresenter.getMvpView()) == null) {
                    return;
                }
                j56Var.B(dynamicRecentTopicListBean);
            }

            public final void onFailure(int i, String str) {
            }
        });
        final DynamicPresenter mvpPresenter2 = getMvpPresenter();
        mvpPresenter2.a.g(this.g, 2, new HttpRequestCallBack<DynamicRecentTopicListBean>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getDynamicListTopicRecentlyLastWeek$1
            public final void onSuccess(String str, Object obj) {
                j56 j56Var;
                DynamicRecentTopicListBean dynamicRecentTopicListBean = (DynamicRecentTopicListBean) obj;
                if (dynamicRecentTopicListBean == null || (j56Var = (j56) mvpPresenter2.getMvpView()) == null) {
                    return;
                }
                j56Var.P5(dynamicRecentTopicListBean);
            }

            public final void onFailure(int i, String str) {
            }
        });
        R6();
        S6();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        this.a = arguments != null ? arguments.getString("country") : null;
        DynamicListFragment dynamicListFragment = (DynamicListFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f0");
        int i = 0;
        if (dynamicListFragment == null) {
            String str = this.a;
            DynamicListFragment dynamicListFragment2 = new DynamicListFragment();
            Bundle bundleG = yo2.g(8, "type", "targetUid", 0L);
            bundleG.putBoolean("showCreate", false);
            bundleG.putString("country", str);
            dynamicListFragment2.setArguments(bundleG);
            dynamicListFragment = dynamicListFragment2;
        }
        ArrayList arrayList = this.d;
        arrayList.add(dynamicListFragment);
        DynamicListFragment dynamicListFragment3 = (DynamicListFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f1");
        if (dynamicListFragment3 == null) {
            String str2 = this.a;
            DynamicListFragment dynamicListFragment4 = new DynamicListFragment();
            Bundle bundleG2 = yo2.g(9, "type", "targetUid", 0L);
            bundleG2.putBoolean("showCreate", false);
            bundleG2.putString("country", str2);
            dynamicListFragment4.setArguments(bundleG2);
            dynamicListFragment4.f = new t54(dynamicListFragment4, i);
            dynamicListFragment3 = dynamicListFragment4;
        }
        arrayList.add(dynamicListFragment3);
        cc5 cc5Var = this.c;
        if (cc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        MagicIndicator magicIndicator = cc5Var.c;
        r82 r82Var = new r82(requireContext());
        rc1 rc1Var = new rc1(requireContext(), (ArrayList) this.b.getValue());
        rc1Var.k = 0.0f;
        rc1Var.j = 0.0f;
        rc1Var.n = this;
        rc1Var.e = R.color.color_CCCCCC;
        rc1Var.f = R.color.color_FFFF5E54;
        rc1Var.g = -855310;
        rc1Var.h = 452943444;
        rc1Var.d = 8.0f;
        rc1Var.i = R.color.color_FFFF5E54;
        int i2 = 14;
        rc1Var.m = 14;
        r82Var.setAdapter(rc1Var);
        r82Var.setAdjustMode(false);
        magicIndicator.setNavigator(r82Var);
        cc5 cc5Var2 = this.c;
        if (cc5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int i3 = 2;
        cc5Var2.d.setOffscreenPageLimit(2);
        cc5 cc5Var3 = this.c;
        if (cc5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cc5Var3.d.setAdapter(new te((Fragment) this, i2));
        cc5 cc5Var4 = this.c;
        if (cc5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cc5Var4.b.setClubHotClick(new u54(this, i));
        cc5 cc5Var5 = this.c;
        if (cc5Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        iee.b(cc5Var5.c, cc5Var5.d);
        cc5 cc5Var6 = this.c;
        if (cc5Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cc5Var6.b.setTopicRuleClick(new u54(this, 1));
        cc5 cc5Var7 = this.c;
        if (cc5Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cc5Var7.b.setTopicHotClick(new u54(this, i3));
        cc5 cc5Var8 = this.c;
        if (cc5Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cc5Var8.b.setTopicCreateClick(new u54(this, 3));
        cc5 cc5Var9 = this.c;
        if (cc5Var9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cc5Var9.b.setTopicItemClick(new sq2(this, 15));
        getChildFragmentManager().g0("DynamicListFragment_RESULT_REFRESH", this, new b63(this, 12));
        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new AnonymousClass9(null), 1, (Object) null);
    }
}
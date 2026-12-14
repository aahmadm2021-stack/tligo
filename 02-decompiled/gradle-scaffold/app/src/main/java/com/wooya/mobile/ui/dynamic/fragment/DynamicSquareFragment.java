package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.dynamic.DynamicConfig;
import com.tongdaxing.xchat_core.dynamic.DynamicH5ShareData;
import com.tongdaxing.xchat_core.dynamic.DynamicNotifyCountBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.FragmentExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicNotifyActivity;
import com.wooya.mobile.ui.dynamic.fragment.DynamicListFragment;
import com.wooya.mobile.ui.dynamic.fragment.DynamicSquareFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.e94;
import defpackage.j56;
import defpackage.kc5;
import defpackage.te;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 * Other-User / Visitor Signals: targetUid
 */
public final class DynamicSquareFragment extends BaseMvpFragment<j56, DynamicPresenter> implements j56 {
    public kc5 a;
    public int c;
    public boolean d;
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    @Override // defpackage.j56
    public final void J2(DynamicNotifyCountBean dynamicNotifyCountBean) {
        if (dynamicNotifyCountBean.getNoticeCount() > 0) {
            int noticeCount = dynamicNotifyCountBean.getNoticeCount();
            this.c = noticeCount;
            getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("count", Integer.valueOf(noticeCount))}), "DynamicSquareFragment_RESULT");
            kc5 kc5Var = this.a;
            if (kc5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(kc5Var.f);
            kc5 kc5Var2 = this.a;
            if (kc5Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.g(kc5Var2.h, dynamicNotifyCountBean.getAvatar(), false, 0, 6);
            kc5 kc5Var3 = this.a;
            if (kc5Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            MarqueeAutoTextView marqueeAutoTextView = kc5Var3.i;
            int i = this.c;
            marqueeAutoTextView.setText(getString(R.string.dynamic_notify_tip_count, new Object[]{i > 99 ? "99+" : String.valueOf(i)}));
        }
    }

    public final void N4() {
        if (isAdded() && ((BaseMvpFragment) this).isCreateView) {
            kc5 kc5Var = this.a;
            if (kc5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            if (kc5Var.j.getCurrentItem() != 0) {
                kc5 kc5Var2 = this.a;
                if (kc5Var2 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                Object objN = CollectionsKt.N(kc5Var2.j.getCurrentItem(), this.b);
                DynamicListFragment dynamicListFragment = objN instanceof DynamicListFragment ? (DynamicListFragment) objN : null;
                if (dynamicListFragment != null) {
                    dynamicListFragment.N4();
                }
            }
        }
    }

    public final void R6(boolean z) {
        float width;
        Resources resources;
        if (this.e == z) {
            return;
        }
        this.e = z;
        Context context = getContext();
        int dimensionPixelSize = (context == null || (resources = context.getResources()) == null) ? 0 : resources.getDimensionPixelSize(R.dimen.dp_16);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        int i = iff.Q(contextRequireContext) ? -1 : 1;
        kc5 kc5Var = this.a;
        if (kc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        float width2 = 0.0f;
        if (kc5Var.g.getVisibility() == 0) {
            kc5 kc5Var2 = this.a;
            if (kc5Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ViewPropertyAnimator startDelay = kc5Var2.g.animate().setStartDelay(z ? 1000L : 0L);
            if (z) {
                width = 0.0f;
            } else {
                float f = i;
                kc5 kc5Var3 = this.a;
                if (kc5Var3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                width = (kc5Var3.g.getWidth() + dimensionPixelSize) * f;
            }
            startDelay.translationX(width);
        }
        kc5 kc5Var4 = this.a;
        if (kc5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        if (kc5Var4.e.getVisibility() == 0) {
            kc5 kc5Var5 = this.a;
            if (kc5Var5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ViewPropertyAnimator startDelay2 = kc5Var5.e.animate().setStartDelay(z ? 1000L : 0L);
            if (!z) {
                float f2 = i;
                kc5 kc5Var6 = this.a;
                if (kc5Var6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                width2 = (kc5Var6.e.getWidth() + dimensionPixelSize) * f2;
            }
            startDelay2.translationX(width2);
        }
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        kc5 kc5VarBind = kc5.bind(layoutInflater.inflate(R.layout.fragment_dynamic_square, viewGroup, false));
        kc5VarBind.getClass();
        this.a = kc5VarBind;
        ConstraintLayout constraintLayout = kc5VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    public final void onDestroyView() {
        kc5 kc5Var = this.a;
        if (kc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        kc5Var.j.setAdapter((RecyclerView.Adapter) null);
        this.d = false;
        super.onDestroyView();
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.d) {
            return;
        }
        final int i = 1;
        this.d = true;
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("country") : null;
        ArrayList arrayList = this.b;
        arrayList.clear();
        Fragment fragment = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f0");
        if (fragment == null) {
            Bundle bundleC = z6d.c("country", string);
            Fragment dynamicHotTopicFragment = new DynamicHotTopicFragment();
            dynamicHotTopicFragment.setArguments(bundleC);
            fragment = dynamicHotTopicFragment;
        }
        arrayList.add(fragment);
        final DynamicListFragment dynamicListFragment = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f1");
        final int i2 = 0;
        if (dynamicListFragment == null) {
            dynamicListFragment = new DynamicListFragment();
            Bundle bundleG = yo2.g(1, "type", "targetUid", 0L);
            bundleG.putBoolean("showCreate", false);
            bundleG.putString("country", string);
            dynamicListFragment.setArguments(bundleG);
            dynamicListFragment.f = new Function2() { // from class: x84
                public final Object invoke(Object obj, Object obj2) {
                    int i3 = i2;
                    DynamicSquareFragment dynamicSquareFragment = this;
                    DynamicListFragment dynamicListFragment2 = dynamicListFragment;
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                    switch (i3) {
                        case 0:
                            if (dynamicListFragment2.isAdded()) {
                                kc5 kc5Var = dynamicSquareFragment.a;
                                if (kc5Var == null) {
                                    Intrinsics.h("binding");
                                    throw null;
                                }
                                CommonViewExtKt.visible(kc5Var.e, !zBooleanValue);
                                dynamicSquareFragment.R6(!zBooleanValue2);
                            }
                            return Unit.a;
                        default:
                            if (dynamicListFragment2.isAdded()) {
                                kc5 kc5Var2 = dynamicSquareFragment.a;
                                if (kc5Var2 == null) {
                                    Intrinsics.h("binding");
                                    throw null;
                                }
                                CommonViewExtKt.visible(kc5Var2.e, !zBooleanValue);
                                dynamicSquareFragment.R6(!zBooleanValue2);
                            }
                            return Unit.a;
                    }
                }
            };
        }
        arrayList.add(dynamicListFragment);
        final DynamicListFragment dynamicListFragment2 = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f2");
        if (dynamicListFragment2 == null) {
            dynamicListFragment2 = new DynamicListFragment();
            Bundle bundleG2 = yo2.g(2, "type", "targetUid", 0L);
            bundleG2.putBoolean("showCreate", false);
            bundleG2.putString("country", (String) null);
            dynamicListFragment2.setArguments(bundleG2);
            dynamicListFragment2.f = new Function2() { // from class: x84
                public final Object invoke(Object obj, Object obj2) {
                    int i3 = i;
                    DynamicSquareFragment dynamicSquareFragment = this;
                    DynamicListFragment dynamicListFragment3 = dynamicListFragment2;
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                    switch (i3) {
                        case 0:
                            if (dynamicListFragment3.isAdded()) {
                                kc5 kc5Var = dynamicSquareFragment.a;
                                if (kc5Var == null) {
                                    Intrinsics.h("binding");
                                    throw null;
                                }
                                CommonViewExtKt.visible(kc5Var.e, !zBooleanValue);
                                dynamicSquareFragment.R6(!zBooleanValue2);
                            }
                            return Unit.a;
                        default:
                            if (dynamicListFragment3.isAdded()) {
                                kc5 kc5Var2 = dynamicSquareFragment.a;
                                if (kc5Var2 == null) {
                                    Intrinsics.h("binding");
                                    throw null;
                                }
                                CommonViewExtKt.visible(kc5Var2.e, !zBooleanValue);
                                dynamicSquareFragment.R6(!zBooleanValue2);
                            }
                            return Unit.a;
                    }
                }
            };
        }
        arrayList.add(dynamicListFragment2);
        kc5 kc5Var = this.a;
        if (kc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = kc5Var.g;
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        CommonViewExtKt.visible(appCompatImageView, appGlobalVariable.canDynamicPost());
        kc5 kc5Var2 = this.a;
        if (kc5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        kc5Var2.j.setOffscreenPageLimit(3);
        kc5 kc5Var3 = this.a;
        if (kc5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        kc5Var3.j.setAdapter(new te((Fragment) this, 16));
        if (appGlobalVariable.showDynamic()) {
            final DynamicPresenter mvpPresenter = getMvpPresenter();
            g74 g74Var = mvpPresenter.a;
            HttpRequestCallBack<DynamicNotifyCountBean> httpRequestCallBack = new HttpRequestCallBack<DynamicNotifyCountBean>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getNotify$1
                public final void onSuccess(String str, Object obj) {
                    j56 j56Var;
                    DynamicNotifyCountBean dynamicNotifyCountBean = (DynamicNotifyCountBean) obj;
                    if (dynamicNotifyCountBean == null || (j56Var = (j56) mvpPresenter.getMvpView()) == null) {
                        return;
                    }
                    j56Var.J2(dynamicNotifyCountBean);
                }

                public final void onFailure(int i3, String str) {
                }
            };
            g74Var.getClass();
            g74Var.postRequest(UriProvider.getNotify(), g74Var.getDefaultParams(), httpRequestCallBack);
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        kc5 kc5Var = this.a;
        if (kc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        kc5Var.g.setOnClickListener(new View.OnClickListener() { // from class: y84
            public final void onClick(View view2) {
                AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
                if (!appGlobalVariable.canDynamicPost()) {
                    DynamicConfig dynamicConfig = appGlobalVariable.getDynamicConfig();
                    int canPublishLevel = dynamicConfig != null ? dynamicConfig.getCanPublishLevel() : 10;
                    SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_cant_post_tip, new Object[]{String.valueOf(canPublishLevel), String.valueOf(canPublishLevel)}));
                } else {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_Square_click_publish_button_v1_6_0_0);
                    int i = DynamicCreateActivity.J;
                    Context contextRequireContext = this.a.requireContext();
                    contextRequireContext.getClass();
                    x34.e(contextRequireContext, new DynamicH5ShareData());
                }
            }
        });
        kc5 kc5Var2 = this.a;
        if (kc5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        kc5Var2.j.registerOnPageChangeCallback(new e94(this));
        kc5 kc5Var3 = this.a;
        if (kc5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        kc5Var3.d.setOnClickListener(new View.OnClickListener() { // from class: z84
            public final void onClick(View view2) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_the_popular_tab_1660);
                kc5 kc5Var4 = this.a.a;
                if (kc5Var4 != null) {
                    kc5Var4.j.setCurrentItem(0);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        kc5 kc5Var4 = this.a;
        if (kc5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        kc5Var4.b.setOnClickListener(new View.OnClickListener() { // from class: a94
            public final void onClick(View view2) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Discover_activity_square_all_tab);
                kc5 kc5Var5 = this.a.a;
                if (kc5Var5 != null) {
                    kc5Var5.j.setCurrentItem(1);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        kc5 kc5Var5 = this.a;
        if (kc5Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        kc5Var5.c.setOnClickListener(new View.OnClickListener() { // from class: b94
            public final void onClick(View view2) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Discover_activity_square_follow_tab);
                kc5 kc5Var6 = this.a.a;
                if (kc5Var6 != null) {
                    kc5Var6.j.setCurrentItem(2);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        kc5 kc5Var6 = this.a;
        if (kc5Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        kc5Var6.f.setOnClickListener(new View.OnClickListener() { // from class: c94
            public final void onClick(View view2) {
                DynamicSquareFragment dynamicSquareFragment = this.a;
                dynamicSquareFragment.startActivity(new Intent(dynamicSquareFragment.requireContext(), DynamicNotifyActivity.class));
                kc5 kc5Var7 = dynamicSquareFragment.a;
                if (kc5Var7 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setGone(kc5Var7.f);
                dynamicSquareFragment.c = 0;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_Square_click_notification_icon_v1_6_0_0);
                dynamicSquareFragment.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("count", Integer.valueOf(dynamicSquareFragment.c))}), "DynamicSquareFragment_RESULT");
            }
        });
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ih7 ih7VarA = androidx.lifecycle.c.a(viewLifecycleOwner);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new DynamicSquareFragment$onViewCreated$$inlined$observeRoomEvent$1(-2L, null, this), 1, (Object) null);
        kc5 kc5Var7 = this.a;
        if (kc5Var7 != null) {
            kc5Var7.e.setOnClickListener(new View.OnClickListener() { // from class: d94
                public final void onClick(View view2) {
                    DynamicSquareFragment dynamicSquareFragment = this.a;
                    ArrayList arrayList = dynamicSquareFragment.b;
                    kc5 kc5Var8 = dynamicSquareFragment.a;
                    if (kc5Var8 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    Object obj = arrayList.get(kc5Var8.j.getCurrentItem());
                    obj.getClass();
                    ((u56) obj).y6();
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}
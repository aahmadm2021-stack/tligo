package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.dynamic.DynamicConfig;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import com.wooya.mobile.ui.dynamic.fragment.DynamicListFragment;
import com.wooya.mobile.ui.dynamic.fragment.DynamicMyPostFragment;
import defpackage.b63;
import defpackage.gc5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor)
 * Self / Owner View Signals: currentUid
 * Other-User / Visitor Signals: targetUid
 */

public final class DynamicMyPostFragment extends Fragment {
    public gc5 a;
    public DynamicListFragment b;
    public final ta7 c;
    public final ta7 d;
    public boolean e;

    public DynamicMyPostFragment() {
        final int i = 0;
        this.c = kotlin.a.b(new Function0(this) { // from class: s74
            public final /* synthetic */ DynamicMyPostFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                DynamicMyPostFragment dynamicMyPostFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = dynamicMyPostFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("targetUid") : 0L);
                    default:
                        Bundle arguments2 = dynamicMyPostFragment.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("showEmptyTip") : true);
                }
            }
        });
        final int i2 = 1;
        this.d = kotlin.a.b(new Function0(this) { // from class: s74
            public final /* synthetic */ DynamicMyPostFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                DynamicMyPostFragment dynamicMyPostFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = dynamicMyPostFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("targetUid") : 0L);
                    default:
                        Bundle arguments2 = dynamicMyPostFragment.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("showEmptyTip") : true);
                }
            }
        });
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getChildFragmentManager().g0("DynamicListFragment_RESULT", this, new b63(this, 16));
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = gc5.k;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        gc5 gc5Var = (gc5) hbe.inflateInternal(layoutInflater, R.layout.fragment_dynamic_my_post, viewGroup, false, (Object) null);
        gc5Var.getClass();
        this.a = gc5Var;
        if (gc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        View root = gc5Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        view.getClass();
        super.onViewCreated(view, bundle);
        long currentUid = fo2.c(IAuthCore.class).getCurrentUid();
        ta7 ta7Var = this.c;
        this.e = currentUid == ((Number) ta7Var.getValue()).longValue();
        DynamicListFragment dynamicListFragmentE = getChildFragmentManager().E("DynamicListFragment");
        if (dynamicListFragmentE == null) {
            long jLongValue = ((Number) ta7Var.getValue()).longValue();
            dynamicListFragmentE = new DynamicListFragment();
            Bundle bundleG = yo2.g(14, "type", "targetUid", jLongValue);
            bundleG.putBoolean("showCreate", false);
            bundleG.putString("country", (String) null);
            dynamicListFragmentE.setArguments(bundleG);
        }
        this.b = dynamicListFragmentE;
        a0 childFragmentManager = getChildFragmentManager();
        androidx.fragment.app.a aVarF = zk3.f(childFragmentManager, childFragmentManager);
        gc5 gc5Var = this.a;
        if (gc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int id = gc5Var.c.getId();
        DynamicListFragment dynamicListFragment = this.b;
        dynamicListFragment.getClass();
        aVarF.e(id, dynamicListFragment, "DynamicListFragment");
        aVarF.i(true, true);
        gc5 gc5Var2 = this.a;
        if (gc5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        gc5Var2.g.setOnClickListener(new View.OnClickListener() { // from class: t74
            public final void onClick(View view2) {
                DynamicMyPostFragment dynamicMyPostFragment = this.a;
                gc5 gc5Var3 = dynamicMyPostFragment.a;
                if (gc5Var3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                gc5Var3.g.setTextColor(-16745729);
                gc5 gc5Var4 = dynamicMyPostFragment.a;
                if (gc5Var4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                gc5Var4.h.setTextColor(-3355444);
                DynamicListFragment dynamicListFragment2 = dynamicMyPostFragment.b;
                if (dynamicListFragment2 != null && dynamicListFragment2.u != 2) {
                    dynamicListFragment2.u = 2;
                    dynamicListFragment2.e7(true);
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Personal_homepage_click_dynamic_popular_sort_v1_6_0_0);
            }
        });
        gc5 gc5Var3 = this.a;
        if (gc5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        gc5Var3.h.setOnClickListener(new View.OnClickListener() { // from class: u74
            public final void onClick(View view2) {
                DynamicMyPostFragment dynamicMyPostFragment = this.a;
                gc5 gc5Var4 = dynamicMyPostFragment.a;
                if (gc5Var4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                gc5Var4.g.setTextColor(-3355444);
                gc5 gc5Var5 = dynamicMyPostFragment.a;
                if (gc5Var5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                gc5Var5.h.setTextColor(-16745729);
                DynamicListFragment dynamicListFragment2 = dynamicMyPostFragment.b;
                if (dynamicListFragment2 != null && dynamicListFragment2.u != 1) {
                    dynamicListFragment2.u = 1;
                    dynamicListFragment2.e7(true);
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Personal_homepage_click_dynamic_latest_sort_v1_6_0_0);
            }
        });
        gc5 gc5Var4 = this.a;
        if (gc5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(gc5Var4.a, AppGlobalVariable.INSTANCE.canDynamicPost());
        gc5 gc5Var5 = this.a;
        if (gc5Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        gc5Var5.a.setOnClickListener(new View.OnClickListener() { // from class: v74
            public final void onClick(View view2) {
                AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
                if (appGlobalVariable.canDynamicPost()) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_dynamic_page_click_publish_buttont_v1_6_0_0);
                    DynamicMyPostFragment dynamicMyPostFragment = this.a;
                    dynamicMyPostFragment.startActivity(new Intent(dynamicMyPostFragment.requireContext(), DynamicCreateActivity.class));
                } else {
                    DynamicConfig dynamicConfig = appGlobalVariable.getDynamicConfig();
                    int canPublishLevel = dynamicConfig != null ? dynamicConfig.getCanPublishLevel() : 10;
                    SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_cant_post_tip, new Object[]{String.valueOf(canPublishLevel), String.valueOf(canPublishLevel)}));
                }
            }
        });
        gc5 gc5Var6 = this.a;
        if (gc5Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        gc5Var6.b.setOnClickListener(new View.OnClickListener() { // from class: w74
            public final void onClick(View view2) {
                AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
                if (appGlobalVariable.canDynamicPost()) {
                    DynamicMyPostFragment dynamicMyPostFragment = this.a;
                    dynamicMyPostFragment.startActivity(new Intent(dynamicMyPostFragment.requireContext(), DynamicCreateActivity.class));
                } else {
                    DynamicConfig dynamicConfig = appGlobalVariable.getDynamicConfig();
                    int canPublishLevel = dynamicConfig != null ? dynamicConfig.getCanPublishLevel() : 10;
                    SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_cant_post_tip, new Object[]{String.valueOf(canPublishLevel), String.valueOf(canPublishLevel)}));
                }
            }
        });
        gc5 gc5Var7 = this.a;
        if (gc5Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        TextView textView = gc5Var7.f;
        Resources resources = getResources();
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo == null || (str = cacheLoginUserInfo.nick) == null) {
            str = UiStateKt.toastDefault;
        }
        textView.setText(resources.getString(R.string.dynamic_my_post_empty_tip1, new Object[]{str}));
        gc5 gc5Var8 = this.a;
        if (gc5Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        gc5Var8.e.setOnClickListener(new View.OnClickListener() { // from class: x74
            public final void onClick(View view2) {
                AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
                if (appGlobalVariable.canDynamicPost()) {
                    DynamicMyPostFragment dynamicMyPostFragment = this.a;
                    dynamicMyPostFragment.startActivity(new Intent(dynamicMyPostFragment.requireContext(), DynamicCreateActivity.class));
                } else {
                    DynamicConfig dynamicConfig = appGlobalVariable.getDynamicConfig();
                    int canPublishLevel = dynamicConfig != null ? dynamicConfig.getCanPublishLevel() : 10;
                    SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_cant_post_tip, new Object[]{String.valueOf(canPublishLevel), String.valueOf(canPublishLevel)}));
                }
            }
        });
        gc5 gc5Var9 = this.a;
        if (gc5Var9 != null) {
            CommonViewExtKt.visible(gc5Var9.e, this.e && ((Boolean) this.d.getValue()).booleanValue());
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}
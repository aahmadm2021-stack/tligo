package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.MainActivity;
import com.wooya.mobile.ui.dynamic.fragment.DynamicMyRelatedFragment;
import defpackage.b63;
import defpackage.d24;
import defpackage.ic5;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 * Other-User / Visitor Signals: targetUid
 */

public final class DynamicMyRelatedFragment extends Fragment {
    public boolean a;
    public ic5 b;
    public DynamicListFragment c;
    public final ta7 d = kotlin.a.b(new d24(this, 10));

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getChildFragmentManager().g0("DynamicListFragment_RESULT", this, new b63(this, 17));
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = ic5.f;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        ic5 ic5Var = (ic5) hbe.inflateInternal(layoutInflater, R.layout.fragment_dynamic_my_related, viewGroup, false, (Object) null);
        ic5Var.getClass();
        this.b = ic5Var;
        if (ic5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        View root = ic5Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onResume() {
        DynamicListFragment dynamicListFragment;
        super.onResume();
        if (this.a && (dynamicListFragment = this.c) != null && ((BaseMvpListFragment) dynamicListFragment).c.getData().size() == 0) {
            dynamicListFragment.e7(true);
        }
        this.a = true;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        view.getClass();
        super.onViewCreated(view, bundle);
        DynamicListFragment dynamicListFragmentE = getChildFragmentManager().E("DynamicListFragment");
        if (dynamicListFragmentE == null) {
            long jLongValue = ((Number) this.d.getValue()).longValue();
            dynamicListFragmentE = new DynamicListFragment();
            Bundle bundleG = yo2.g(5, "type", "targetUid", jLongValue);
            bundleG.putBoolean("showCreate", false);
            bundleG.putString("country", (String) null);
            dynamicListFragmentE.setArguments(bundleG);
        }
        this.c = dynamicListFragmentE;
        a0 childFragmentManager = getChildFragmentManager();
        androidx.fragment.app.a aVarF = zk3.f(childFragmentManager, childFragmentManager);
        ic5 ic5Var = this.b;
        if (ic5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int id = ic5Var.c.getId();
        DynamicListFragment dynamicListFragment = this.c;
        dynamicListFragment.getClass();
        aVarF.e(id, dynamicListFragment, "DynamicListFragment");
        aVarF.i(true, true);
        ic5 ic5Var2 = this.b;
        if (ic5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ic5Var2.a.setOnClickListener(new View.OnClickListener() { // from class: y74
            public final void onClick(View view2) {
                Set set = MainActivity.q;
                DynamicMyRelatedFragment dynamicMyRelatedFragment = this.a;
                Context contextRequireContext = dynamicMyRelatedFragment.requireContext();
                contextRequireContext.getClass();
                iff.Z(1, contextRequireContext, 2);
                FragmentActivity activity = dynamicMyRelatedFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        });
        ic5 ic5Var3 = this.b;
        if (ic5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ic5Var3.b.setOnClickListener(new View.OnClickListener() { // from class: z74
            public final void onClick(View view2) {
                Set set = MainActivity.q;
                DynamicMyRelatedFragment dynamicMyRelatedFragment = this.a;
                Context contextRequireContext = dynamicMyRelatedFragment.requireContext();
                contextRequireContext.getClass();
                iff.Z(1, contextRequireContext, 2);
                FragmentActivity activity = dynamicMyRelatedFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        });
        ic5 ic5Var4 = this.b;
        if (ic5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        TextView textView = ic5Var4.e;
        Resources resources = getResources();
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo == null || (str = cacheLoginUserInfo.nick) == null) {
            str = UiStateKt.toastDefault;
        }
        textView.setText(resources.getString(R.string.dynamic_my_related_empty_tip1, new Object[]{str}));
    }
}
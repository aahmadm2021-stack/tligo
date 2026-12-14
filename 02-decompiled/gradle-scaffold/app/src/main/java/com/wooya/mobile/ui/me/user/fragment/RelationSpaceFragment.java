package com.wooya.mobile.ui.me.user.fragment;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.j;
import androidx.compose.ui.platform.ComposeView;
import com.tongdaxing.xchat_core.base.BaseMvvmFragment;
import com.wooya.mobile.ui.me.user.fragment.RelationSpaceFragment;
import defpackage.lla;
import defpackage.nla;
import defpackage.sla;
import defpackage.vda;
import defpackage.vla;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 * Other-User / Visitor Signals: otherUid
 */

public final class RelationSpaceFragment extends BaseMvvmFragment {
    public com.wooya.mobile.ui.me.user.viewmodel.c a;
    public final ta7 b;
    public final ta7 c;

    public RelationSpaceFragment() {
        final int i = 0;
        this.b = kotlin.a.b(new Function0() { // from class: mla
            public final Object invoke() {
                int i2 = i;
                RelationSpaceFragment relationSpaceFragment = this;
                switch (i2) {
                    case 0:
                        Bundle arguments = relationSpaceFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("otherUid") : 0L);
                    default:
                        Bundle arguments2 = relationSpaceFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("uid") : 0L);
                }
            }
        });
        final int i2 = 1;
        this.c = kotlin.a.b(new Function0() { // from class: mla
            public final Object invoke() {
                int i3 = i2;
                RelationSpaceFragment relationSpaceFragment = this;
                switch (i3) {
                    case 0:
                        Bundle arguments = relationSpaceFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("otherUid") : 0L);
                    default:
                        Bundle arguments2 = relationSpaceFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("uid") : 0L);
                }
            }
        });
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        super.onCreateView(layoutInflater, viewGroup, bundle);
        Bundle arguments = getArguments();
        final int i = arguments != null ? arguments.getInt("relation_type") : 1;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        final ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        composeView.setViewCompositionStrategy(new e3c(viewLifecycleOwner.getLifecycle()));
        composeView.setContent(new androidx.compose.runtime.internal.a(194939853, true, new Function2() { // from class: com.wooya.mobile.ui.me.user.fragment.a
            public final Object invoke(Object obj, Object obj2) {
                um5 um5Var = (kd2) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i2 = 0;
                int i3 = 1;
                int i4 = 2;
                um5 um5Var2 = um5Var;
                if (um5Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    jz1 jz1VarF = tbc.f(um5Var2, -1641358653);
                    int i5 = i;
                    boolean zD = um5Var2.d(i5);
                    RelationSpaceFragment relationSpaceFragment = this.a;
                    boolean zH = zD | um5Var2.h(relationSpaceFragment);
                    Object objO = um5Var2.O();
                    Object obj3 = id2.a;
                    if (zH || objO == obj3) {
                        objO = new lla(i5, i3, relationSpaceFragment);
                        um5Var2.k0(objO);
                    }
                    hka hkaVar = dka.a;
                    mt4 mt4VarG = tbc.g(hkaVar, com.wooya.mobile.ui.me.user.viewmodel.c.class, jz1VarF, (Function1) objO);
                    um5Var2.p(false);
                    qde qdeVarA = or7.a(um5Var2);
                    if (qdeVarA == null) {
                        l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return null;
                    }
                    com.wooya.mobile.ui.me.user.viewmodel.c cVar = (com.wooya.mobile.ui.me.user.viewmodel.c) dl6.W(hkaVar.b(com.wooya.mobile.ui.me.user.viewmodel.c.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var2);
                    relationSpaceFragment.a = cVar;
                    vla vlaVar = (vla) j.a(cVar.d, um5Var2).getValue();
                    com.wooya.mobile.ui.me.user.viewmodel.c cVar2 = relationSpaceFragment.a;
                    if (cVar2 == null) {
                        Intrinsics.h("relationViewModel");
                        throw null;
                    }
                    boolean zH2 = um5Var2.h(cVar2);
                    Object objO2 = um5Var2.O();
                    if (zH2 || objO2 == obj3) {
                        objO2 = new RelationSpaceFragment$onCreateView$1$1$2$1(cVar2);
                        um5Var2.k0(objO2);
                    }
                    Function0 function0 = (kw6) objO2;
                    com.wooya.mobile.ui.me.user.viewmodel.c cVar3 = relationSpaceFragment.a;
                    if (cVar3 == null) {
                        Intrinsics.h("relationViewModel");
                        throw null;
                    }
                    boolean zH3 = um5Var2.h(cVar3);
                    Object objO3 = um5Var2.O();
                    if (zH3 || objO3 == obj3) {
                        objO3 = new RelationSpaceFragment$onCreateView$1$1$3$1(cVar3);
                        um5Var2.k0(objO3);
                    }
                    Function0 function1 = function0;
                    Function0 function2 = (kw6) objO3;
                    boolean zD2 = um5Var2.d(i5) | um5Var2.h(relationSpaceFragment);
                    Object objO4 = um5Var2.O();
                    if (zD2 || objO4 == obj3) {
                        objO4 = new nla(i5, relationSpaceFragment);
                        um5Var2.k0(objO4);
                    }
                    Function0 function3 = (Function0) objO4;
                    boolean zH4 = um5Var2.h(relationSpaceFragment) | um5Var2.d(i5);
                    Object objO5 = um5Var2.O();
                    if (zH4 || objO5 == obj3) {
                        objO5 = new nla(i5, i3, relationSpaceFragment);
                        um5Var2.k0(objO5);
                    }
                    Function0 function4 = (Function0) objO5;
                    boolean zH5 = um5Var2.h(relationSpaceFragment) | um5Var2.d(i5);
                    Object objO6 = um5Var2.O();
                    if (zH5 || objO6 == obj3) {
                        objO6 = new nla(i5, i4, relationSpaceFragment);
                        um5Var2.k0(objO6);
                    }
                    Function0 function5 = (Function0) objO6;
                    ComposeView composeView2 = composeView;
                    boolean zH6 = um5Var2.h(composeView2) | um5Var2.h(relationSpaceFragment);
                    Object objO7 = um5Var2.O();
                    if (zH6 || objO7 == obj3) {
                        objO7 = new nka(3, composeView2, relationSpaceFragment);
                        um5Var2.k0(objO7);
                    }
                    Function0 function6 = (Function0) objO7;
                    boolean zH7 = um5Var2.h(relationSpaceFragment) | um5Var2.d(i5);
                    Object objO8 = um5Var2.O();
                    if (zH7 || objO8 == obj3) {
                        objO8 = new lla(i5, relationSpaceFragment);
                        um5Var2.k0(objO8);
                    }
                    Function1 function7 = (Function1) objO8;
                    boolean zD3 = um5Var2.d(i5) | um5Var2.h(relationSpaceFragment);
                    Object objO9 = um5Var2.O();
                    if (zD3 || objO9 == obj3) {
                        objO9 = new lla(i5, i2, relationSpaceFragment);
                        um5Var2.k0(objO9);
                    }
                    sla.n(vlaVar, function1, function2, function3, function4, function5, function6, function7, (Function1) objO9, um5Var2, 8);
                } else {
                    um5Var2.U();
                }
                return Unit.a;
            }
        }));
        return composeView;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        getChildFragmentManager().g0("UserRelationListDialog_RESULT", this, new vda(this, 5));
    }
}
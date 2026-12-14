package com.wooya.mobile.ui.family.fragment;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.state.UiStateKt;
import defpackage.bl;
import defpackage.d24;
import kotlin.Metadata;
import kotlin.a;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 * Domain Role Signals: FamilyHomeProclamationFragment
 */

public final class FamilyHomeProclamationFragment extends Fragment {
    public final ta7 a = a.b(new d24(this, 22));
    public final hm9 b = qi2.E(UiStateKt.toastDefault);

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        String str = (String) this.a.getValue();
        if (str == null) {
            str = UiStateKt.toastDefault;
        }
        this.b.setValue(str);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        composeView.setContent(new androidx.compose.runtime.internal.a(530657432, true, new bl(this, 5)));
        return composeView;
    }
}
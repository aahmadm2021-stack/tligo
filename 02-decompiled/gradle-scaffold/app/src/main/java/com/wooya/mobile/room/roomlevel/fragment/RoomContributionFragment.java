package com.wooya.mobile.room.roomlevel.fragment;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import com.wooya.mobile.room.roomlevel.viewmodel.a;
import defpackage.dz7;
import defpackage.fwa;
import kotlin.Metadata;

public final class RoomContributionFragment extends Fragment {
    public a a;
    public boolean b;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getInt("type");
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        composeView.setViewCompositionStrategy(new e3c(viewLifecycleOwner.getLifecycle()));
        composeView.setContent(new androidx.compose.runtime.internal.a(555238974, true, new dz7(this, 17)));
        return composeView;
    }

    public final void onResume() {
        super.onResume();
        if (this.b) {
            return;
        }
        this.b = true;
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(((fwa) aVar.e.a.getValue()).c);
        }
    }
}
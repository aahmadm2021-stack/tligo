package com.wooya.mobile.room.audio.fragment;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.a;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import defpackage.bl;
import kotlin.Metadata;

public final class MusicPlayerListEmptyFragment extends Fragment {
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        composeView.setContent(new a(874139019, true, new bl(this, 6)));
        return composeView;
    }
}
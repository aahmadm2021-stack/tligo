package com.wooya.mobile.room.bomb;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.presenter.egg.IPlantBeanView;
import com.wooya.mobile.presenter.egg.PlantBeanPresenter;
import defpackage.i43;
import kotlin.Metadata;

public final class CrystalRankListViewDialog extends BaseMvpDialogFragment<IPlantBeanView, PlantBeanPresenter> implements IPlantBeanView {
    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        composeView.setViewCompositionStrategy(new e3c(viewLifecycleOwner.getLifecycle()));
        composeView.setContent(new androidx.compose.runtime.internal.a(-1379868612, true, new i43(23, this, composeView)));
        return composeView;
    }
}
package com.wooya.mobile.base.fragment;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.platform.ComposeView;
import com.jph.takephoto.app.TakePhotoFragmentDialog;
import com.jph.takephoto.model.TResult;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.view.IEdgeToEdge;
import defpackage.bl;
import defpackage.ha;
import java.io.File;
import kotlin.Metadata;
import kotlin.a;

@ev2(BaseMvpPresenter.class)
public abstract class BaseComposePhotoDialogFragment extends TakePhotoFragmentDialog<h66, BaseMvpPresenter<h66>> implements h66, IEdgeToEdge {
    public static final /* synthetic */ int a = 0;

    public BaseComposePhotoDialogFragment() {
        a.b(new ha(this, 20));
    }

    public abstract void U6(kd2 kd2Var, int i);

    public final void initView(View view, Bundle bundle) {
        view.getClass();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 6);
        composeView.setBackgroundColor(0);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        composeView.setViewCompositionStrategy(new e3c(viewLifecycleOwner.getLifecycle()));
        composeView.setContent(new androidx.compose.runtime.internal.a(-1752256167, true, new bl(this, 18)));
        return composeView;
    }

    public final void onDestroyView() {
        fo2.e(this);
        super.onDestroyView();
    }

    public final void onStart() {
        super/*com.hule.core.mvp.base.AbstractMvpDialogFragment*/.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(17);
        }
        fo2.b(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2) {
        if (isAdded()) {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.b();
            }
            if (str != null) {
                V6(str);
            } else {
                toast(getString(R.string.upload_failed));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        toast(getString(R.string.upload_failed));
    }

    public final int setContentLayout() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void takeSuccess(TResult tResult) {
        if (tResult != null) {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.p();
            }
            fo2.c(IFileCore.class).upload(new File(tResult.getImage().getCompressPath()));
        }
    }

    public void V6(String str) {
    }
}
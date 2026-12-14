package com.wooya.mobile.ui.home.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.DialogFragment;
import com.tencent.qgame.animplayer.util.ScaleType;
import com.tongdaxing.xchat_core.home.BannerInfo;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.ui.home.dialog.ActivityBannerVapDialog;
import com.wooya.mobile.ui.widget.view.VapAnimView;
import defpackage.ha;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

public final class ActivityBannerVapDialog extends DialogFragment {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public int c;
    public VapAnimView d;

    public final void S6() {
        BannerInfo bannerInfo = (BannerInfo) CollectionsKt.N(this.c, this.b);
        if (bannerInfo == null) {
            dismissAllowingStateLoss();
            return;
        }
        String vapUrl = bannerInfo.getVapUrl();
        if (vapUrl == null || vapUrl.length() == 0) {
            dismissAllowingStateLoss();
            return;
        }
        VapAnimView vapAnimView = this.d;
        if (vapAnimView != null) {
            vapAnimView.f();
        }
        VapAnimView vapAnimView2 = this.d;
        if (vapAnimView2 != null) {
            int i = VapAnimView.m;
            vapAnimView2.a(vapUrl, null);
        }
    }

    public final void onCreate(Bundle bundle) {
        ArrayList arrayListS;
        String vapUrl;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (arrayListS = lff.s(arguments, "list", BannerInfo.class)) == null) {
            return;
        }
        this.a.addAll(arrayListS);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListS) {
            BannerInfo bannerInfo = (BannerInfo) obj;
            bannerInfo.getClass();
            if (bannerInfo.getPopupShow() == 2 && bannerInfo.getPopupType() == 2 && (vapUrl = bannerInfo.getVapUrl()) != null && vapUrl.length() != 0) {
                arrayList.add(obj);
            }
        }
        this.b.addAll(arrayList);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.setBackgroundColor(0);
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: ga
            public final void onClick(View view) {
                ActivityBannerVapDialog activityBannerVapDialog = this.a;
                BannerInfo bannerInfo = (BannerInfo) CollectionsKt.N(activityBannerVapDialog.c, activityBannerVapDialog.b);
                if (bannerInfo != null) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_Any_Activity_Dynamic_Popup_1820);
                    Context contextRequireContext = activityBannerVapDialog.requireContext();
                    contextRequireContext.getClass();
                    v00.Q(bannerInfo, contextRequireContext);
                }
            }
        });
        Context context = frameLayout.getContext();
        context.getClass();
        VapAnimView vapAnimView = new VapAnimView(context, null);
        vapAnimView.setOnceToGone(false);
        vapAnimView.setScaleType(ScaleType.CENTER_CROP);
        vapAnimView.setPlayFailedCallBack(new ha(this, 0));
        this.d = vapAnimView;
        frameLayout.addView(vapAnimView, new FrameLayout.LayoutParams(-1, -1));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dp_60);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.dp_64);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.dp_10);
        AppCompatImageView appCompatImageView = new AppCompatImageView(requireContext());
        appCompatImageView.setImageResource(R.mipmap.ic_dialog_close_bt);
        appCompatImageView.setPadding(dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3);
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: ia
            public final void onClick(View view) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Any_Activity_Dynamic_Popup_Close_1820);
                ActivityBannerVapDialog activityBannerVapDialog = this.a;
                int i = activityBannerVapDialog.c + 1;
                activityBannerVapDialog.c = i;
                if (i >= activityBannerVapDialog.b.size()) {
                    activityBannerVapDialog.dismissAllowingStateLoss();
                } else {
                    activityBannerVapDialog.S6();
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        layoutParams.gravity = 81;
        layoutParams.setMargins(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
        frameLayout.addView(appCompatImageView, layoutParams);
        return frameLayout;
    }

    public final void onDestroyView() {
        VapAnimView vapAnimView = this.d;
        if (vapAnimView != null) {
            vapAnimView.setPlayEndCallBack(null);
        }
        VapAnimView vapAnimView2 = this.d;
        if (vapAnimView2 != null) {
            vapAnimView2.setPlayFailedCallBack(null);
        }
        VapAnimView vapAnimView3 = this.d;
        if (vapAnimView3 != null) {
            vapAnimView3.f();
        }
        this.d = null;
        super.onDestroyView();
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        getParentFragmentManager().f0(ep.g(), "ActivityBannerVapDialog_RESULT");
        super.onDismiss(dialogInterface);
    }

    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setGravity(17);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        S6();
    }
}
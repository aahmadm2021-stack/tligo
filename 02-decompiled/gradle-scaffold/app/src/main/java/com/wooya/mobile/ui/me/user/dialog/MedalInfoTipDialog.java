package com.wooya.mobile.ui.me.user.dialog;

import com.wooya.mobile.R;

import android.animation.AnimatorSet;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.medal.MedalWallInfoBean;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.dialog.MedalInfoTipDialog;
import com.wooya.mobile.ui.widget.view.CustomSvgaView;
import defpackage.bw7;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
public final class MedalInfoTipDialog extends BaseMvpStatusDialogFragment<c66, MinePresenter> implements c66 {
    public CustomSvgaView a;
    public TextView b;
    public TextView c;
    public DrawableTextView d;
    public View e;
    public View f;
    public final ta7 g = kotlin.a.a(LazyThreadSafetyMode.NONE, new bw7(this, 5));

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
        CustomSvgaView customSvgaViewFindViewById = view.findViewById(R.id.iv_medal);
        customSvgaViewFindViewById.getClass();
        this.a = customSvgaViewFindViewById;
        TextView textViewFindViewById = view.findViewById(R.id.tv_name);
        textViewFindViewById.getClass();
        this.b = textViewFindViewById;
        TextView textViewFindViewById2 = view.findViewById(R.id.tv_time);
        textViewFindViewById2.getClass();
        this.c = textViewFindViewById2;
        DrawableTextView drawableTextViewFindViewById = view.findViewById(R.id.tv_des);
        drawableTextViewFindViewById.getClass();
        this.d = drawableTextViewFindViewById;
        View viewFindViewById = view.findViewById(R.id.root_layout);
        viewFindViewById.getClass();
        this.e = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.bt_ok);
        viewFindViewById2.getClass();
        this.f = viewFindViewById2;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onDestroyView() {
        getParentFragmentManager().f0(new Bundle(), "MedalInfoTipDialog_RESULT");
        super.onDestroyView();
        CustomSvgaView customSvgaView = this.a;
        if (customSvgaView != null) {
            a9b.e(customSvgaView, (String) null, (SvgaLoading.SourceType) null, false, 14);
        } else {
            Intrinsics.h("ivMedal");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        MedalWallInfoBean medalWallInfoBean;
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (medalWallInfoBean = (MedalWallInfoBean) lff.r(arguments, "data", MedalWallInfoBean.class)) != null) {
            TextView textView = this.b;
            if (textView == null) {
                Intrinsics.h("tvName");
                throw null;
            }
            String medalName = medalWallInfoBean.getMedalName();
            if (medalName == null) {
                medalName = UiStateKt.toastDefault;
            }
            textView.setText(getString(R.string.medal_get_title, new Object[]{medalName}));
            DrawableTextView drawableTextView = this.d;
            if (drawableTextView == null) {
                Intrinsics.h("dtDesc");
                throw null;
            }
            drawableTextView.setText(medalWallInfoBean.getDesc());
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.h("tvTime");
                throw null;
            }
            textView2.setVisibility(0);
            String string = requireContext().getString(R.string.medal_out_time, new Object[]{TimeUtils.getDateTimeString(medalWallInfoBean.getExpirationTime(), "yyyy-MM-dd")});
            string.getClass();
            TextView textView3 = this.c;
            if (textView3 == null) {
                Intrinsics.h("tvTime");
                throw null;
            }
            textView3.setText(string);
            boolean zIsEmpty = TextUtils.isEmpty(medalWallInfoBean.getVggUrl());
            CustomSvgaView customSvgaView = this.a;
            if (zIsEmpty) {
                if (customSvgaView == null) {
                    Intrinsics.h("ivMedal");
                    throw null;
                }
                a9b.e(customSvgaView, (String) null, (SvgaLoading.SourceType) null, false, 14);
                CustomSvgaView customSvgaView2 = this.a;
                if (customSvgaView2 == null) {
                    Intrinsics.h("ivMedal");
                    throw null;
                }
                CommonViewExtKt.setVisible(customSvgaView2);
                CustomSvgaView customSvgaView3 = this.a;
                if (customSvgaView3 == null) {
                    Intrinsics.h("ivMedal");
                    throw null;
                }
                com.tongdaxing.erban.libcommon.glide.a.L(customSvgaView3, medalWallInfoBean.getUrl());
            } else {
                if (customSvgaView == null) {
                    Intrinsics.h("ivMedal");
                    throw null;
                }
                customSvgaView.u(medalWallInfoBean.getVggUrl(), null);
            }
        }
        ((AnimatorSet) this.g.getValue()).start();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_medal_get_tip;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setOnClickListener() {
        View view = this.f;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: c78
                public final void onClick(View view2) {
                    AppViewModel.Companion.get().reduceMedalDot();
                    MedalInfoTipDialog medalInfoTipDialog = this.a;
                    MinePresenter mvpPresenter = medalInfoTipDialog.getMvpPresenter();
                    if (mvpPresenter != null) {
                        fxd fxdVar = mvpPresenter.a;
                        HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$medalAchievementShutDown$1
                            public final void onFailure(int i, String str) {
                            }

                            public final void onSuccess(String str, Object obj) {
                            }
                        };
                        fxdVar.postRequest(UriProvider.medalAchievementShutDown(), fxdVar.getDefaultParams(), httpRequestCallBack);
                    }
                    medalInfoTipDialog.dismiss();
                }
            });
        } else {
            Intrinsics.h("btOk");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setWindowAnimations() {
        return 0;
    }
}
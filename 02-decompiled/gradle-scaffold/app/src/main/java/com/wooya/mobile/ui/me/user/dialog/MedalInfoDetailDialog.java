package com.wooya.mobile.ui.me.user.dialog;

import com.wooya.mobile.R;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.user.bean.medal.MedalDetailInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.widget.view.CustomSvgaView;
import defpackage.fxd;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
public final class MedalInfoDetailDialog extends BaseMvpStatusDialogFragment<c66, MinePresenter> implements c66 {
    public CustomSvgaView a;
    public TextView b;
    public TextView c;
    public DrawableTextView d;
    public View e;
    public long f;

    public final void R3(MedalDetailInfo medalDetailInfo) {
        MinePresenter mvpPresenter;
        TextView textView = this.b;
        if (textView == null) {
            Intrinsics.h("tvName");
            throw null;
        }
        textView.setText(medalDetailInfo.getName());
        DrawableTextView drawableTextView = this.d;
        if (drawableTextView == null) {
            Intrinsics.h("dtDesc");
            throw null;
        }
        drawableTextView.setText(medalDetailInfo.getDetail());
        if (medalDetailInfo.getType() == 1 || medalDetailInfo.getTime() <= 0 || !((mvpPresenter = getMvpPresenter()) == null || mvpPresenter.isMyself(this.f))) {
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.h("tvTime");
                throw null;
            }
            textView2.setVisibility(4);
        } else {
            TextView textView3 = this.c;
            if (textView3 == null) {
                Intrinsics.h("tvTime");
                throw null;
            }
            textView3.setVisibility(0);
            String string = requireContext().getString(R.string.medal_out_time, new Object[]{TimeUtils.getDateTimeString(medalDetailInfo.getTime(), "yyyy-MM-dd")});
            string.getClass();
            TextView textView4 = this.c;
            if (textView4 == null) {
                Intrinsics.h("tvTime");
                throw null;
            }
            textView4.setText(string);
        }
        if (!medalDetailInfo.isHave()) {
            CustomSvgaView customSvgaView = this.a;
            if (customSvgaView == null) {
                Intrinsics.h("ivMedal");
                throw null;
            }
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            customSvgaView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            CustomSvgaView customSvgaView2 = this.a;
            if (customSvgaView2 != null) {
                com.tongdaxing.erban.libcommon.glide.a.L(customSvgaView2, medalDetailInfo.getUrl());
                return;
            } else {
                Intrinsics.h("ivMedal");
                throw null;
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(medalDetailInfo.getVggUrl());
        CustomSvgaView customSvgaView3 = this.a;
        if (!zIsEmpty) {
            if (customSvgaView3 == null) {
                Intrinsics.h("ivMedal");
                throw null;
            }
            customSvgaView3.u(medalDetailInfo.getVggUrl(), medalDetailInfo.getCustomize());
            Unit unit = Unit.a;
            return;
        }
        if (customSvgaView3 == null) {
            Intrinsics.h("ivMedal");
            throw null;
        }
        a9b.e(customSvgaView3, (String) null, (SvgaLoading.SourceType) null, false, 14);
        CustomSvgaView customSvgaView4 = this.a;
        if (customSvgaView4 == null) {
            Intrinsics.h("ivMedal");
            throw null;
        }
        CommonViewExtKt.setVisible(customSvgaView4);
        CustomSvgaView customSvgaView5 = this.a;
        if (customSvgaView5 != null) {
            com.tongdaxing.erban.libcommon.glide.a.L(customSvgaView5, medalDetailInfo.getUrl());
        } else {
            Intrinsics.h("ivMedal");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initArguments(Bundle bundle) {
        bundle.getClass();
        this.f = bundle.getLong("UID");
    }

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
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onDestroyView() {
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
    public final void onLoadData() {
        final MinePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            Bundle arguments = getArguments();
            int i = arguments != null ? arguments.getInt("medalId") : 0;
            Bundle arguments2 = getArguments();
            int i2 = arguments2 != null ? arguments2.getInt("grade") : 0;
            fxd fxdVar = mvpPresenter.a;
            HttpRequestCallBack<MedalDetailInfo> httpRequestCallBack = new HttpRequestCallBack<MedalDetailInfo>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$getMedalDetail$1
                public final void onFailure(int i3, String str) {
                    MinePresenter minePresenter = mvpPresenter;
                    if (minePresenter.getMvpView() != null) {
                        c66 mvpView = minePresenter.getMvpView();
                        mvpView.getClass();
                        mvpView.toast(str);
                    }
                }

                public final void onSuccess(String str, Object obj) {
                    MedalDetailInfo medalDetailInfo = (MedalDetailInfo) obj;
                    MinePresenter minePresenter = mvpPresenter;
                    if (minePresenter.getMvpView() != null) {
                        if (medalDetailInfo == null) {
                            c66 mvpView = minePresenter.getMvpView();
                            mvpView.getClass();
                            mvpView.toast(str);
                        } else {
                            c66 mvpView2 = minePresenter.getMvpView();
                            mvpView2.getClass();
                            mvpView2.R3(medalDetailInfo);
                        }
                    }
                }
            };
            Map defaultParams = fxdVar.getDefaultParams();
            defaultParams.put("medalId", String.valueOf(i));
            defaultParams.put("grade", String.valueOf(i2));
            fxdVar.getRequest(UriProvider.getMedalDetail(), defaultParams, httpRequestCallBack);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_medal_info;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setOnClickListener() {
        View view = this.e;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: b78
                public final void onClick(View view2) {
                    this.a.dismiss();
                }
            });
        } else {
            Intrinsics.h("rootView");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setWindowAnimations() {
        return 0;
    }
}
package com.wooya.mobile.ui.me.user.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.StringExtKt;
import com.tongdaxing.xchat_core.user.bean.dress.UserHomeDressUpInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.widget.view.CustomSvgaView;
import defpackage.fz5;
import defpackage.iu9;
import defpackage.lp5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Domain Role Signals: HeadWearDetailDialog
 */
public final class HeadWearDetailDialog extends BaseMvpStatusDialogFragment<c66, MinePresenter> implements c66 {
    public CustomSvgaView a;
    public TextView b;
    public TextView c;
    public DrawableTextView d;
    public View e;
    public SVGAImageView f;
    public UserHomeDressUpInfo g;
    public long h;
    public boolean i;

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initArguments(Bundle bundle) {
        bundle.getClass();
        this.g = (UserHomeDressUpInfo) bundle.getParcelable("MEDAL_INFO");
        this.h = bundle.getLong("UID");
        this.i = bundle.getBoolean("isCar");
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
        SVGAImageView sVGAImageViewFindViewById = view.findViewById(R.id.svga_bg);
        sVGAImageViewFindViewById.getClass();
        this.f = sVGAImageViewFindViewById;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onDestroyView() {
        SVGAImageView sVGAImageView = this.f;
        if (sVGAImageView == null) {
            Intrinsics.h("svgaBg");
            throw null;
        }
        sVGAImageView.setCallback((n8b) null);
        CustomSvgaView customSvgaView = this.a;
        if (customSvgaView == null) {
            Intrinsics.h("ivMedal");
            throw null;
        }
        a9b.e(customSvgaView, (String) null, (SvgaLoading.SourceType) null, false, 14);
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onLoadData() {
        String decrypt;
        UserHomeDressUpInfo userHomeDressUpInfo = this.g;
        if (userHomeDressUpInfo == null) {
            dismiss();
            return;
        }
        TextView textView = this.b;
        if (textView == null) {
            Intrinsics.h("tvName");
            throw null;
        }
        textView.setText(this.i ? userHomeDressUpInfo.getCarName() : userHomeDressUpInfo.getHeadwearName());
        DrawableTextView drawableTextView = this.d;
        if (drawableTextView == null) {
            Intrinsics.h("dtDesc");
            throw null;
        }
        drawableTextView.setText(this.i ? userHomeDressUpInfo.getCarName() : userHomeDressUpInfo.getHeadwearName());
        MinePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter == null || mvpPresenter.isMyself(this.h)) {
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.h("tvTime");
                throw null;
            }
            textView2.setVisibility(0);
            String string = requireContext().getString(R.string.medal_out_time, new Object[]{TimeUtils.getDateTimeString(userHomeDressUpInfo.getEffectiveTime(), "yyyy-MM-dd")});
            string.getClass();
            TextView textView3 = this.c;
            if (textView3 == null) {
                Intrinsics.h("tvTime");
                throw null;
            }
            textView3.setText(string);
        } else {
            TextView textView4 = this.c;
            if (textView4 == null) {
                Intrinsics.h("tvTime");
                throw null;
            }
            textView4.setVisibility(4);
        }
        if (TextUtils.isEmpty(userHomeDressUpInfo.getVggUrl()) || this.i) {
            CustomSvgaView customSvgaView = this.a;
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
            com.tongdaxing.erban.libcommon.glide.a.L(customSvgaView3, userHomeDressUpInfo.getPicUrl());
        } else {
            CustomSvgaView customSvgaView4 = this.a;
            if (customSvgaView4 == null) {
                Intrinsics.h("ivMedal");
                throw null;
            }
            customSvgaView4.u(StringExtKt.toDecrypt(userHomeDressUpInfo.getVggUrl()), null);
        }
        if (!this.i || (decrypt = StringExtKt.toDecrypt(userHomeDressUpInfo.getVggUrl())) == null) {
            return;
        }
        SVGAImageView sVGAImageView = this.f;
        if (sVGAImageView != null) {
            a9b.h(sVGAImageView, StringExtKt.toDecrypt(decrypt), (SvgaLoading.SourceType) null, 0, 0, (iu9) null, new lp5(this, 13), 62);
        } else {
            Intrinsics.h("svgaBg");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        SVGAImageView sVGAImageView = this.f;
        if (sVGAImageView != null) {
            sVGAImageView.setCallback(new fz5(this));
        } else {
            Intrinsics.h("svgaBg");
            throw null;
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
            view.setOnClickListener(new View.OnClickListener() { // from class: ez5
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
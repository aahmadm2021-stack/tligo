package com.wooya.mobile.room.avroom.dialog.naming;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tongdaxing.erban.libcommon.glide.a;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.gift.IGiftCore;
import com.tongdaxing.xchat_core.user.bean.naming.NamingGiftUIModel;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import defpackage.vd9;
import defpackage.wd9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class OnceNamingGiftDialog extends BaseCustomDialogFragment {
    public NamingGiftUIModel d;
    public final WeakReferenceDelegate e = new WeakReferenceDelegate();
    public static final /* synthetic */ kx6[] g = {new MutablePropertyReference1Impl(OnceNamingGiftDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/naming/OnceNamingGiftDialogDelegate;", 0)};
    public static final c42 f = new c42(28);

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        IGiftCore iGiftCoreC = fo2.c(IGiftCore.class);
        NamingGiftUIModel namingGiftUIModel = this.d;
        if (namingGiftUIModel == null) {
            Intrinsics.h("_uiModel");
            throw null;
        }
        GiftInfo giftInfoFindGiftInfoById = iGiftCoreC.findGiftInfoById(namingGiftUIModel.getGiftId());
        int i = 0;
        boolean zIsPackageGift = giftInfoFindGiftInfoById != null ? giftInfoFindGiftInfoById.isPackageGift() : false;
        CommonViewExtKt.setThrottleClickListener(view.findViewById(R.id.btn_cancel), new vd9(this, i));
        CommonViewExtKt.setThrottleClickListener(view.findViewById(R.id.btn_ok), new wd9(this, zIsPackageGift, i));
        ImageView imageViewFindViewById = view.findViewById(R.id.once_naming_gift_image_view);
        NamingGiftUIModel namingGiftUIModel2 = this.d;
        if (namingGiftUIModel2 == null) {
            Intrinsics.h("_uiModel");
            throw null;
        }
        a.o(imageViewFindViewById, namingGiftUIModel2.getGiftUrl());
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(R.id.once_naming_gift_number_text_view);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(requireContext().getColor(R.color.color_fffed803));
        int length = spannableStringBuilder.length();
        NamingGiftUIModel namingGiftUIModel3 = this.d;
        if (namingGiftUIModel3 == null) {
            Intrinsics.h("_uiModel");
            throw null;
        }
        spannableStringBuilder.append("x " + namingGiftUIModel3.getGiftCount());
        spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
        if (!zIsPackageGift) {
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(requireContext().getColor(R.color.color_CCCCCC));
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append("  (");
            spannableStringBuilder.append("gift_placeholder");
            spannableStringBuilder.setSpan(new ImageSpan(requireContext(), R.mipmap.ic_once_naming_gift_gold, 1), spannableStringBuilder.length() - 16, spannableStringBuilder.length(), 17);
            NamingGiftUIModel namingGiftUIModel4 = this.d;
            if (namingGiftUIModel4 == null) {
                Intrinsics.h("_uiModel");
                throw null;
            }
            long giftCount = namingGiftUIModel4.getGiftCount();
            NamingGiftUIModel namingGiftUIModel5 = this.d;
            if (namingGiftUIModel5 == null) {
                Intrinsics.h("_uiModel");
                throw null;
            }
            spannableStringBuilder.append(" " + (namingGiftUIModel5.getGiftGoldPrice() * giftCount) + ")");
            spannableStringBuilder.setSpan(foregroundColorSpan2, length2, spannableStringBuilder.length(), 17);
        }
        appCompatTextViewFindViewById.setText(new SpannedString(spannableStringBuilder));
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initArguments(Bundle bundle) {
        bundle.getClass();
        Parcelable parcelable = bundle.getParcelable("GIFT_UI_MODEL");
        parcelable.getClass();
        this.d = (NamingGiftUIModel) parcelable;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_once_naming_gift;
    }
}
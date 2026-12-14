package com.wooya.mobile.room.avroom.dialog.naming;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.user.bean.naming.NamingGiftCurrentUIModel;
import com.tongdaxing.xchat_core.user.bean.naming.NamingGiftItemUIModel;
import com.tongdaxing.xchat_core.user.bean.naming.NamingGiftUIModel;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.avroom.adapter.naming.NamingGiftRankItemAdapter;
import com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment;
import com.wooya.mobile.room.avroom.widget.naming.NamingGiftRankView;
import com.wooya.mobile.room.presenter.naming.NamingGiftPresenter;
import defpackage.bw7;
import defpackage.ey8;
import defpackage.fy8;
import defpackage.gy8;
import defpackage.i66;
import defpackage.yx8;
import defpackage.zx8;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(NamingGiftPresenter.class)
public final class NamingGiftWallUserRankDialog extends BaseMvpListStatusDialogFragment<NamingGiftRankItemAdapter, i66, NamingGiftPresenter> implements i66, zx8 {
    public NamingGiftUIModel f;
    public NamingGiftRankView h;
    public static final /* synthetic */ kx6[] k = {new MutablePropertyReference1Impl(NamingGiftWallUserRankDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/naming/NamingGiftWallUserRankDialogDelegate;", 0)};
    public static final fy8 j = new fy8();
    public final WeakReferenceDelegate g = new WeakReferenceDelegate();
    public final ta7 i = a.a(LazyThreadSafetyMode.NONE, new bw7(this, 21));

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final boolean U6() {
        return false;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        return new NamingGiftRankItemAdapter();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        NamingGiftPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            NamingGiftUIModel namingGiftUIModel = this.f;
            if (namingGiftUIModel != null) {
                mvpPresenter.a(namingGiftUIModel);
            } else {
                Intrinsics.h("_uiModel");
                throw null;
            }
        }
    }

    @Override // defpackage.i66
    public final void Z2(NamingGiftCurrentUIModel namingGiftCurrentUIModel, ArrayList arrayList) {
        namingGiftCurrentUIModel.getClass();
        T6(arrayList);
        NamingGiftRankView namingGiftRankView = this.h;
        if (namingGiftRankView == null) {
            Intrinsics.h("_currentNamingGiftRankView");
            throw null;
        }
        NamingGiftUIModel namingGiftUIModel = this.f;
        if (namingGiftUIModel == null) {
            Intrinsics.h("_uiModel");
            throw null;
        }
        y57 y57Var = namingGiftRankView.c;
        if (!namingGiftRankView.a) {
            namingGiftRankView.d = namingGiftCurrentUIModel;
            if (namingGiftUIModel.getGiftValid()) {
                AppCompatTextView appCompatTextView = y57Var.h;
                DrawableTextView drawableTextView = y57Var.f;
                CommonViewExtKt.setVisible(appCompatTextView);
                CommonViewExtKt.setVisible(drawableTextView);
                if (namingGiftCurrentUIModel.isNaming()) {
                    drawableTextView.setText(namingGiftRankView.getContext().getString(R.string.gift_send_text));
                    appCompatTextView.setText(namingGiftRankView.getContext().getString(R.string.named_gift_difference_text));
                } else {
                    appCompatTextView.setText(StringUtils.INSTANCE.toRichText(R.string.naming_gift_difference_text, namingGiftCurrentUIModel.getDistance().toString(), -336982));
                    drawableTextView.setText(namingGiftRankView.getContext().getString(R.string.name_the_gift));
                }
            } else {
                CommonViewExtKt.setGone(y57Var.h);
                CommonViewExtKt.setGone(y57Var.f);
                com.tongdaxing.erban.libcommon.glide.a.o(y57Var.e, namingGiftUIModel.getGiftUrl());
                y57Var.d.setText(String.valueOf(namingGiftCurrentUIModel.getTotalNum()));
            }
            y57Var.j.setText(namingGiftCurrentUIModel.getSeqNumber());
        }
        NamingGiftUIModel namingGiftUIModel2 = this.f;
        if (namingGiftUIModel2 != null) {
            namingGiftUIModel2.setGiftCount(namingGiftCurrentUIModel.getDistanceCount());
        } else {
            Intrinsics.h("_uiModel");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void Z6() {
        ((NamingGiftRankItemAdapter) this.c).setOnItemClickListener(this);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0077  */
    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void a7(View view) {
        boolean z;
        view.findViewById(R.id.naming_gift_background_text_view).setAnimation((Animation) this.i.getValue());
        int i = 0;
        CommonViewExtKt.setThrottleClickListener(view.findViewById(R.id.naming_gift_wall_exit), new ey8(this, i));
        CommonViewExtKt.setThrottleClickListener(view.findViewById(R.id.naming_gift_wall_rule), new ey8(this, 1));
        ImageView imageViewFindViewById = view.findViewById(R.id.naming_gift_image_view);
        NamingGiftUIModel namingGiftUIModel = this.f;
        if (namingGiftUIModel == null) {
            Intrinsics.h("_uiModel");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.o(imageViewFindViewById, namingGiftUIModel.getGiftUrl());
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(R.id.naming_gift_name_text_View);
        NamingGiftUIModel namingGiftUIModel2 = this.f;
        if (namingGiftUIModel2 == null) {
            Intrinsics.h("_uiModel");
            throw null;
        }
        appCompatTextViewFindViewById.setText(namingGiftUIModel2.getGiftName());
        NamingGiftPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter == null) {
            z = false;
        } else {
            NamingGiftUIModel namingGiftUIModel3 = this.f;
            if (namingGiftUIModel3 == null) {
                Intrinsics.h("_uiModel");
                throw null;
            }
            if (mvpPresenter.isMyself(namingGiftUIModel3.getUid())) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            CommonViewExtKt.visible(view.findViewById(R.id.send_gift_group), false);
        } else {
            View viewFindViewById = view.findViewById(R.id.send_gift_group);
            NamingGiftUIModel namingGiftUIModel4 = this.f;
            if (namingGiftUIModel4 == null) {
                Intrinsics.h("_uiModel");
                throw null;
            }
            CommonViewExtKt.visible(viewFindViewById, namingGiftUIModel4.getGiftValid());
        }
        View viewFindViewById2 = view.findViewById(R.id.naming_gift_offline_text_view);
        NamingGiftUIModel namingGiftUIModel5 = this.f;
        if (namingGiftUIModel5 == null) {
            Intrinsics.h("_uiModel");
            throw null;
        }
        CommonViewExtKt.visible(viewFindViewById2, !namingGiftUIModel5.getGiftValid());
        AppCompatTextView appCompatTextViewFindViewById2 = view.findViewById(R.id.send_naming_gift_info_text_view);
        NamingGiftUIModel namingGiftUIModel6 = this.f;
        if (namingGiftUIModel6 == null) {
            Intrinsics.h("_uiModel");
            throw null;
        }
        appCompatTextViewFindViewById2.setText(String.valueOf(namingGiftUIModel6.getGiftGoldPrice()));
        NamingGiftRankView namingGiftRankViewFindViewById = view.findViewById(R.id.naming_gift_rank_view);
        NamingGiftRankView namingGiftRankView = namingGiftRankViewFindViewById;
        namingGiftRankView.I(this);
        NamingGiftUIModel namingGiftUIModel7 = this.f;
        if (namingGiftUIModel7 == null) {
            Intrinsics.h("_uiModel");
            throw null;
        }
        y57 y57Var = namingGiftRankView.c;
        namingGiftRankView.a = z;
        CommonViewExtKt.visible(namingGiftRankView, !z);
        if (!z) {
            AppCompatTextView appCompatTextView = y57Var.i;
            DrawableTextView drawableTextView = y57Var.f;
            AppCompatTextView appCompatTextView2 = y57Var.h;
            appCompatTextView.setText(namingGiftUIModel7.getNick());
            appCompatTextView2.setText(StringUtils.INSTANCE.toRichText(R.string.naming_gift_difference_text, "—", -336982));
            CommonViewExtKt.setThrottleClickListener(drawableTextView, new yx8(namingGiftRankView, namingGiftUIModel7, i));
            CommonViewExtKt.visible(appCompatTextView2, namingGiftUIModel7.getGiftValid());
            CommonViewExtKt.visible(drawableTextView, namingGiftUIModel7.getGiftValid());
            com.tongdaxing.erban.libcommon.glide.a.g(y57Var.c, namingGiftUIModel7.getAvatar(), false, 0, 6);
            CommonViewExtKt.visible(y57Var.b, !namingGiftUIModel7.getGiftValid());
        }
        namingGiftRankViewFindViewById.getClass();
        this.h = namingGiftRankView;
        CommonViewExtKt.setThrottleClickListener(view.findViewById(R.id.send_naming_gift_text_view), new ey8(this, 2));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        NamingGiftPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            NamingGiftUIModel namingGiftUIModel = this.f;
            if (namingGiftUIModel != null) {
                mvpPresenter.a(namingGiftUIModel);
            } else {
                Intrinsics.h("_uiModel");
                throw null;
            }
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        NamingGiftPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            NamingGiftUIModel namingGiftUIModel = this.f;
            if (namingGiftUIModel != null) {
                mvpPresenter.a(namingGiftUIModel);
            } else {
                Intrinsics.h("_uiModel");
                throw null;
            }
        }
    }

    public final gy8 e7() {
        return (gy8) this.g.getValue(this, k[0]);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initArguments(Bundle bundle) {
        bundle.getClass();
        Parcelable parcelable = bundle.getParcelable("GIFT_UI_MODEL");
        parcelable.getClass();
        this.f = (NamingGiftUIModel) parcelable;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        NamingGiftItemUIModel namingGiftItemUIModel;
        List data = ((NamingGiftRankItemAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (namingGiftItemUIModel = (NamingGiftItemUIModel) data.get(i)) == null) {
            return;
        }
        if (namingGiftItemUIModel.getUid() <= 0) {
            namingGiftItemUIModel = null;
        }
        if (namingGiftItemUIModel != null) {
            gy8 gy8VarE7 = e7();
            if (gy8VarE7 != null) {
                ((BaseRoomDetailsFragment) gy8VarE7).D8(namingGiftItemUIModel.getUid());
            }
            NamingGiftWallDialog namingGiftWallDialogE = getParentFragmentManager().E("NamingGiftWallDialog");
            NamingGiftWallDialog namingGiftWallDialog = namingGiftWallDialogE instanceof NamingGiftWallDialog ? namingGiftWallDialogE : null;
            if (namingGiftWallDialog != null) {
                namingGiftWallDialog.dismiss();
            }
            dismiss();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_naming_gift_wall_rank;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.0f;
            }
            window.setLayout(-1, -2);
        }
    }
}
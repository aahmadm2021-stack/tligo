package com.wooya.mobile.room.messagegift.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tongdaxing.xchat_core.messagegift.MessageGiftBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseTransparentDialogFragment;
import com.wooya.mobile.room.messagegift.dialog.MessageGiftDetailDialog;
import com.wooya.mobile.room.messagegift.view.MessageGiftNotifyView;
import defpackage.km3;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class MessageGiftDetailDialog extends BaseTransparentDialogFragment {
    public final ta7 c;
    public final ta7 d;
    public km3 e;

        public static final class MessageGiftViewHolder extends BaseViewHolder {
        public final MessageGiftNotifyView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MessageGiftViewHolder(MessageGiftNotifyView messageGiftNotifyView) {
            super(messageGiftNotifyView);
            messageGiftNotifyView.getClass();
            this.a = messageGiftNotifyView;
        }
    }

    public MessageGiftDetailDialog() {
        final int i = 0;
        this.c = a.b(new Function0(this) { // from class: ee8
            public final /* synthetic */ MessageGiftDetailDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String string;
                int i2 = i;
                MessageGiftDetailDialog messageGiftDetailDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = messageGiftDetailDialog.getArguments();
                        ArrayList parcelableArrayList = arguments != null ? arguments.getParcelableArrayList("datas") : null;
                        if (parcelableArrayList != null) {
                            return parcelableArrayList;
                        }
                        return null;
                    default:
                        Bundle arguments2 = messageGiftDetailDialog.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("id")) == null) ? UiStateKt.toastDefault : string;
                }
            }
        });
        final int i2 = 1;
        this.d = a.b(new Function0(this) { // from class: ee8
            public final /* synthetic */ MessageGiftDetailDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String string;
                int i3 = i2;
                MessageGiftDetailDialog messageGiftDetailDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = messageGiftDetailDialog.getArguments();
                        ArrayList parcelableArrayList = arguments != null ? arguments.getParcelableArrayList("datas") : null;
                        if (parcelableArrayList != null) {
                            return parcelableArrayList;
                        }
                        return null;
                    default:
                        Bundle arguments2 = messageGiftDetailDialog.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("id")) == null) ? UiStateKt.toastDefault : string;
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.fragment.BaseTransparentDialogFragment
    public final int S6() {
        return 0;
    }

    public final boolean isCancelable() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseTransparentDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        km3 km3VarBind = km3.bind(layoutInflater.inflate(R.layout.dialog_message_gift_detail, viewGroup, false));
        km3VarBind.getClass();
        this.e = km3VarBind;
        ConstraintLayout constraintLayout = km3VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseTransparentDialogFragment
    public final void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setLayout(-1, -1);
        }
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (window != null) {
            window.setWindowAnimations(0);
        }
        if (window != null) {
            window.setGravity(48);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        view.getClass();
        super.onViewCreated(view, bundle);
        km3 km3Var = this.e;
        if (km3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ViewPager2 viewPager2 = km3Var.c;
        ta7 ta7Var = this.c;
        viewPager2.setAdapter(new BaseQuickAdapter<MessageGiftBean, MessageGiftViewHolder>((ArrayList) ta7Var.getValue()) { // from class: com.wooya.mobile.room.messagegift.dialog.MessageGiftDetailDialog.onViewCreated.1
            public final void convert(BaseViewHolder baseViewHolder, Object obj) {
                MessageGiftViewHolder messageGiftViewHolder = (MessageGiftViewHolder) baseViewHolder;
                MessageGiftBean messageGiftBean = (MessageGiftBean) obj;
                messageGiftViewHolder.getClass();
                if (messageGiftBean == null) {
                    return;
                }
                messageGiftViewHolder.a.b(messageGiftBean);
            }

            public final MessageGiftViewHolder e(ViewGroup viewGroup) {
                viewGroup.getClass();
                MessageGiftDetailDialog messageGiftDetailDialog = MessageGiftDetailDialog.this;
                Context contextRequireContext = messageGiftDetailDialog.requireContext();
                contextRequireContext.getClass();
                MessageGiftNotifyView messageGiftNotifyView = new MessageGiftNotifyView(contextRequireContext, null);
                messageGiftNotifyView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                messageGiftNotifyView.setNotify(false);
                messageGiftNotifyView.setOpenGiftClick(new be8(messageGiftDetailDialog, 1));
                return new MessageGiftViewHolder(messageGiftNotifyView);
            }

            public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
                return e(viewGroup);
            }

            public final /* bridge */ /* synthetic */ BaseViewHolder m١٨١onCreateViewHolder(ViewGroup viewGroup, int i2) {
                return e(viewGroup);
            }
        });
        ArrayList arrayList = (ArrayList) ta7Var.getValue();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.b(((MessageGiftBean) it.next()).getId(), (String) this.d.getValue())) {
                    break;
                } else {
                    i++;
                }
            }
        } else {
            i = 0;
        }
        km3 km3Var2 = this.e;
        if (km3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        km3Var2.c.setCurrentItem(i, false);
        km3 km3Var3 = this.e;
        if (km3Var3 != null) {
            km3Var3.b.setOnClickListener(new View.OnClickListener() { // from class: fe8
                public final void onClick(View view2) {
                    this.a.dismiss();
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}
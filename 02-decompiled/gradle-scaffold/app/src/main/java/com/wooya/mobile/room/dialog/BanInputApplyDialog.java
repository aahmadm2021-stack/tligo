package com.wooya.mobile.room.dialog;

import com.wooya.mobile.R;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.dialog.BanInputApplyDialog;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import defpackage.tf0;
import defpackage.xj3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(MinePresenter.class)
public final class BanInputApplyDialog extends BaseMvpDialogFragment<c66, MinePresenter> implements c66 {
    public xj3 i;
    public final ta7 j;
    public final ta7 k;
    public boolean l = true;

    public BanInputApplyDialog() {
        final int i = 0;
        this.j = kotlin.a.b(new Function0(this) { // from class: qs0
            public final /* synthetic */ BanInputApplyDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String string;
                int i2 = i;
                BanInputApplyDialog banInputApplyDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = banInputApplyDialog.getArguments();
                        return (arguments == null || (string = arguments.getString("uidToken")) == null) ? UiStateKt.toastDefault : string;
                    default:
                        String banApplyInput = DemoCache.getBanApplyInput((String) banInputApplyDialog.j.getValue());
                        return banApplyInput == null ? UiStateKt.toastDefault : banApplyInput;
                }
            }
        });
        final int i2 = 1;
        this.k = kotlin.a.b(new Function0(this) { // from class: qs0
            public final /* synthetic */ BanInputApplyDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String string;
                int i3 = i2;
                BanInputApplyDialog banInputApplyDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = banInputApplyDialog.getArguments();
                        return (arguments == null || (string = arguments.getString("uidToken")) == null) ? UiStateKt.toastDefault : string;
                    default:
                        String banApplyInput = DemoCache.getBanApplyInput((String) banInputApplyDialog.j.getValue());
                        return banApplyInput == null ? UiStateKt.toastDefault : banApplyInput;
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    public final void k5() {
        this.l = false;
        dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        xj3 xj3VarBind = xj3.bind(layoutInflater.inflate(R.layout.dialog_ban_input, viewGroup, false));
        xj3VarBind.getClass();
        this.i = xj3VarBind;
        return xj3VarBind.a;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        if (this.l) {
            String str = (String) this.j.getValue();
            xj3 xj3Var = this.i;
            if (xj3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DemoCache.saveBanApplyInput(str, xj3Var.c.getText().toString());
        }
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        xj3 xj3Var = this.i;
        if (xj3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xj3Var.c.addTextChangedListener(new tf0(this, 1 == true ? 1 : 0));
        xj3 xj3Var2 = this.i;
        if (xj3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        EditText editText = xj3Var2.c;
        ta7 ta7Var = this.k;
        editText.setText((String) ta7Var.getValue());
        xj3 xj3Var3 = this.i;
        if (xj3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xj3Var3.e.setText(((String) ta7Var.getValue()).length() + "/200");
        boolean z = StringsKt.b0((String) ta7Var.getValue()).toString().length() > 0;
        xj3 xj3Var4 = this.i;
        if (xj3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xj3Var4.b.setEnabled(z);
        xj3 xj3Var5 = this.i;
        if (xj3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xj3Var5.b.setAlpha(z ? 1.0f : 0.5f);
        xj3 xj3Var6 = this.i;
        if (xj3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xj3Var6.b.setOnClickListener(new View.OnClickListener() { // from class: rs0
            public final void onClick(View view2) {
                BanInputApplyDialog banInputApplyDialog = this.a;
                jm3 dialogManager = banInputApplyDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                final MinePresenter mvpPresenter = banInputApplyDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    String str = (String) banInputApplyDialog.j.getValue();
                    xj3 xj3Var7 = banInputApplyDialog.i;
                    if (xj3Var7 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    String string = xj3Var7.c.getText().toString();
                    str.getClass();
                    fxd fxdVar = mvpPresenter.a;
                    HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$applyBanInput$1
                        public final void onFailure(int i, String str2) {
                            SingleToastUtil.showToast(str2);
                        }

                        public final void onFinish() {
                            c66 mvpView = mvpPresenter.getMvpView();
                            if (mvpView != null) {
                                mvpView.dismissDialog();
                            }
                        }

                        public final void onSuccess(String str2, Object obj) {
                            SingleToastUtil.showToast(R.string.apply_ban_input_success);
                            c66 mvpView = mvpPresenter.getMvpView();
                            if (mvpView != null) {
                                mvpView.k5();
                            }
                        }
                    };
                    fxdVar.getClass();
                    ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
                    defaultParam.put("uidToken", str);
                    defaultParam.put("reason", string);
                    fxdVar.postRequest(UriProvider.acceptAppealUnBlock(), defaultParam, httpRequestCallBack);
                }
            }
        });
        xj3 xj3Var7 = this.i;
        if (xj3Var7 != null) {
            xj3Var7.d.setOnClickListener(new View.OnClickListener() { // from class: ss0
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
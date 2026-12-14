package com.wooya.mobile.room.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.wooya.mobile.room.activity.RoomFrameActivity;
import com.wooya.mobile.room.avroom.fragment.base.RoomBgFragment;
import defpackage.mxa;
import kotlin.jvm.internal.Intrinsics;

public class InputPwdDialogFragment extends DialogFragment implements View.OnClickListener {
    public AppCompatTextView a;
    public AppCompatEditText b;
    public AppCompatTextView c;
    public AppCompatTextView d;
    public AppCompatTextView e;
    public String f;
    public String g;
    public String h;
    public cu8 i;

    public static InputPwdDialogFragment S6(String str, String str2, String str3) {
        InputPwdDialogFragment inputPwdDialogFragment = new InputPwdDialogFragment();
        Bundle bundleE = zk3.e("title", str, "okLabel", str2);
        bundleE.putString("cancelLabel", str3);
        inputPwdDialogFragment.setArguments(bundleE);
        return inputPwdDialogFragment;
    }

    public final void T6() {
        this.c.setVisibility(8);
    }

    public final void U6(cu8 cu8Var) {
        this.i = cu8Var;
    }

    public final void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.btn_confirm) {
            if (id == R.id.btn_cancel) {
                cu8 cu8Var = this.i;
                if (cu8Var != null) {
                    switch (cu8Var.a) {
                        case 18:
                            ((RoomBgFragment) cu8Var.b).finish();
                            break;
                        default:
                            RoomFrameActivity roomFrameActivity = (RoomFrameActivity) cu8Var.b;
                            InputPwdDialogFragment inputPwdDialogFragment = roomFrameActivity.u;
                            if (inputPwdDialogFragment != null) {
                                inputPwdDialogFragment.dismiss();
                            }
                            roomFrameActivity.finish();
                            break;
                    }
                    ((InputMethodManager) BasicConfig.INSTANCE.getAppContext().getSystemService("input_method")).hideSoftInputFromWindow(this.b.getWindowToken(), 0);
                }
                dismiss();
                return;
            }
            return;
        }
        cu8 cu8Var2 = this.i;
        if (cu8Var2 != null) {
            String string = this.b.getText() == null ? UiStateKt.toastDefault : this.b.getText().toString();
            int i = cu8Var2.a;
            string.getClass();
            switch (i) {
                case 18:
                    ((RoomBgFragment) cu8Var2.b).a7(string);
                    break;
                default:
                    RoomFrameActivity roomFrameActivity2 = (RoomFrameActivity) cu8Var2.b;
                    RoomInfoPreloadModel roomInfoPreloadModel = roomFrameActivity2.p;
                    if (roomInfoPreloadModel == null) {
                        Intrinsics.h("_preloadModel");
                        throw null;
                    }
                    long roomUid = roomInfoPreloadModel.getRoomUid();
                    RoomInfoPreloadModel roomInfoPreloadModel2 = roomFrameActivity2.p;
                    if (roomInfoPreloadModel2 == null) {
                        Intrinsics.h("_preloadModel");
                        throw null;
                    }
                    mxa.d(roomFrameActivity2, roomUid, roomInfoPreloadModel2.getRoomType(), string, false, null, null, false, 0, 0, 0, null, null, false, null, 65520);
                    break;
                    break;
            }
            ((InputMethodManager) BasicConfig.INSTANCE.getAppContext().getSystemService("input_method")).hideSoftInputFromWindow(this.b.getWindowToken(), 0);
        }
        dismiss();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f = arguments.getString("title");
            this.g = arguments.getString("okLabel");
            this.h = arguments.getString("cancelLabel");
        }
        setCancelable(false);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_pic_login_dialog, viewGroup);
        this.a = viewInflate.findViewById(R.id.pic_login_title);
        this.b = viewInflate.findViewById(R.id.pic_login_input);
        this.c = viewInflate.findViewById(R.id.pic_login_fail_msg);
        this.d = viewInflate.findViewById(R.id.btn_confirm);
        this.e = viewInflate.findViewById(R.id.btn_cancel);
        return viewInflate;
    }

    public final void onDestroyView() {
        this.i = null;
        super.onDestroyView();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.b.requestFocus();
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        this.a.setText(this.f);
        this.e.setText(this.h);
        this.d.setText(this.g);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
    }

    public final int show(kg5 kg5Var, String str) {
        kg5Var.f = 4097;
        kg5Var.d(0, this, str, 1);
        kg5Var.c();
        return ((androidx.fragment.app.a) kg5Var).i(true, true);
    }

    public final void show(a0 a0Var, String str) {
        try {
            a0Var.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(a0Var);
            aVar.d(0, this, str, 1);
            aVar.i(true, true);
        } catch (Exception unused) {
        }
    }
}
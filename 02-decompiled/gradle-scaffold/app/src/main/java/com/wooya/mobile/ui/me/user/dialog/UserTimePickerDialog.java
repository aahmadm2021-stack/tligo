package com.wooya.mobile.ui.me.user.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.jzxiang.pickerview.wheel.WheelView;
import defpackage.ko0;
import defpackage.kt9;
import java.util.Calendar;
import kotlin.Metadata;

public final class UserTimePickerDialog extends DialogFragment implements View.OnClickListener {
    public kt9 a;
    public ko0 b;
    public long c;

    public void onClick(View view) {
        view.getClass();
        int id = view.getId();
        if (id == R.id.tv_cancel) {
            dismiss();
            return;
        }
        if (id == R.id.tv_sure) {
            Calendar calendar = Calendar.getInstance();
            calendar.clear();
            ko0 ko0Var = this.b;
            ko0Var.getClass();
            calendar.set(1, ko0Var.g());
            ko0 ko0Var2 = this.b;
            ko0Var2.getClass();
            calendar.set(2, ko0Var2.f() - 1);
            ko0 ko0Var3 = this.b;
            ko0Var3.getClass();
            calendar.set(5, ko0Var3.d());
            ko0 ko0Var4 = this.b;
            ko0Var4.getClass();
            calendar.set(11, ko0Var4.e());
            ko0 ko0Var5 = this.b;
            ko0Var5.getClass();
            int iG = ko0Var5.g();
            int iF = ko0Var5.f();
            int iD = ko0Var5.d();
            int iE = ko0Var5.e();
            calendar.set(12, ((lv5) ko0Var5.i).f(iG, iF, iD, iE) + ((WheelView) ko0Var5.g).getCurrentItem());
            this.c = calendar.getTimeInMillis();
            kt9 kt9Var = this.a;
            kt9Var.getClass();
            if (kt9Var.p != null) {
                kt9 kt9Var2 = this.a;
                kt9Var2.getClass();
                kt9Var2.p.q4(this.c);
            }
            dismiss();
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        fragmentActivityRequireActivity.getWindow().setSoftInputMode(3);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), R.style.Dialog.NoTitle);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.my_timepicker_layout, (ViewGroup) null);
        viewInflate.getClass();
        TextView textViewFindViewById = viewInflate.findViewById(R.id.tv_cancel);
        textViewFindViewById.getClass();
        TextView textView = textViewFindViewById;
        textView.setOnClickListener(this);
        TextView textViewFindViewById2 = viewInflate.findViewById(R.id.tv_sure);
        textViewFindViewById2.getClass();
        TextView textView2 = textViewFindViewById2;
        textView2.setOnClickListener(this);
        TextView textViewFindViewById3 = viewInflate.findViewById(R.id.tv_title);
        textViewFindViewById3.getClass();
        View viewFindViewById = viewInflate.findViewById(R.id.toolbar);
        kt9 kt9Var = this.a;
        kt9Var.getClass();
        textViewFindViewById3.setText(kt9Var.e);
        kt9 kt9Var2 = this.a;
        kt9Var2.getClass();
        textView.setText(kt9Var2.c);
        kt9 kt9Var3 = this.a;
        kt9Var3.getClass();
        textView2.setText(kt9Var3.d);
        kt9 kt9Var4 = this.a;
        kt9Var4.getClass();
        viewFindViewById.setBackgroundColor(kt9Var4.b);
        this.b = new ko0(viewInflate, this.a);
        dialog.setContentView(viewInflate);
        return dialog;
    }

    public final void onResume() {
        Window window;
        super/*androidx.fragment.app.Fragment*/.onResume();
        int I = n10.I(getContext(), 348.0f);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, I);
        window.setGravity(80);
    }
}
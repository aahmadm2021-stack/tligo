package com.wooya.mobile.room.avroom.fragment.error;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import defpackage.kf5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class RoomOtherErrorFragment extends Fragment {
    public kf5 a;

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = kf5.b;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        kf5 kf5Var = (kf5) hbe.inflateInternal(layoutInflater, R.layout.fragment_room_error_other, viewGroup, false, (Object) null);
        kf5Var.getClass();
        this.a = kf5Var;
        if (kf5Var != null) {
            return kf5Var.getRoot();
        }
        Intrinsics.h("binding");
        throw null;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        view.getClass();
        super.onViewCreated(view, bundle);
        kf5 kf5Var = this.a;
        if (kf5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        TextView textView = kf5Var.a;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("errorMsg")) == null) {
            string = "-1";
        }
        textView.setText(string);
    }
}
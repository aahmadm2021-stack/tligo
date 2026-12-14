package com.wooya.mobile.room.avroom.fragment.error;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import com.wooya.mobile.room.avroom.fragment.base.RoomBgFragment;
import com.wooya.mobile.room.avroom.fragment.error.RoomPasswordFragment;
import defpackage.mf5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class RoomPasswordFragment extends Fragment {
    public mf5 a;

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = mf5.c;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        mf5 mf5Var = (mf5) hbe.inflateInternal(layoutInflater, R.layout.fragment_room_error_password, viewGroup, false, (Object) null);
        mf5Var.getClass();
        this.a = mf5Var;
        if (mf5Var != null) {
            return mf5Var.getRoot();
        }
        Intrinsics.h("binding");
        throw null;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        mf5 mf5Var = this.a;
        if (mf5Var != null) {
            mf5Var.a.setOnClickListener(new View.OnClickListener() { // from class: i1b
                public final void onClick(View view2) {
                    RoomPasswordFragment roomPasswordFragment = this.a;
                    mf5 mf5Var2 = roomPasswordFragment.a;
                    if (mf5Var2 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    String string = mf5Var2.b.getText().toString();
                    if (string == null || string.length() == 0) {
                        return;
                    }
                    Fragment parentFragment = roomPasswordFragment.getParentFragment();
                    RoomBgFragment roomBgFragment = parentFragment instanceof RoomBgFragment ? (RoomBgFragment) parentFragment : null;
                    if (roomBgFragment != null) {
                        roomBgFragment.a7(string);
                    }
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}
package com.wooya.mobile.room.avroom.fragment.error;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import defpackage.ef5;
import kotlin.Metadata;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 * Domain Role Signals: RoomBlackFragment
 */

public final class RoomBlackFragment extends Fragment {
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = ef5.a;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        ef5 ef5Var = (ef5) hbe.inflateInternal(layoutInflater, R.layout.fragment_room_error_black, viewGroup, false, (Object) null);
        ef5Var.getClass();
        return ef5Var.getRoot();
    }
}
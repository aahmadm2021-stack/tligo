package com.wooya.mobile.room.avroom.widget.dialog;

import com.wooya.mobile.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import defpackage.tn3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class RoomTopicDetailDialog extends BaseCustomDialogFragment {
    public tn3 d;

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        String title;
        String string;
        String string2;
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        tn3 tn3Var = this.d;
        if (tn3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = tn3Var.b;
        if (roomInfo == null || (title = roomInfo.getTitle()) == null) {
            title = UiStateKt.toastDefault;
        }
        appCompatTextView.setText(title);
        tn3 tn3Var2 = this.d;
        if (tn3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView2 = tn3Var2.c;
        if (roomInfo == null || (string = roomInfo.getRoomNotice()) == null) {
            string = getString(R.string.has_no_room_content);
            string.getClass();
        }
        appCompatTextView2.setText(string);
        tn3 tn3Var3 = this.d;
        if (tn3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView3 = tn3Var3.d;
        if (roomInfo == null || (string2 = roomInfo.getRoomDesc()) == null) {
            string2 = getString(R.string.has_no_room_topic);
            string2.getClass();
        }
        appCompatTextView3.setText(string2);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        tn3 tn3VarBind = tn3.bind(layoutInflater.inflate(R.layout.dialog_room_topic, viewGroup, false));
        tn3VarBind.getClass();
        this.d = tn3VarBind;
        FrameLayout frameLayout = tn3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_room_topic;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 17;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-2, -2);
    }
}
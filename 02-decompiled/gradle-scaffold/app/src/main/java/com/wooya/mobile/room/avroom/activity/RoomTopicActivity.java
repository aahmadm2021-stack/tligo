package com.wooya.mobile.room.avroom.activity;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomSettingView;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import defpackage.d3b;
import defpackage.e3b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(RoomSettingsPresenter.class)
public final class RoomTopicActivity extends BaseMvpActivity<IRoomSettingView, RoomSettingsPresenter> implements IRoomSettingView {
    public static final /* synthetic */ int h = 0;
    public e3b c;
    public RoomInfo d;
    public String e;
    public String f;
    public String g;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e3b e3bVarInflate = e3b.inflate(getLayoutInflater());
        e3bVarInflate.getClass();
        this.c = e3bVarInflate;
        setContentView(e3bVarInflate.getRoot());
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        this.d = currentRoomInfo;
        this.e = currentRoomInfo != null ? currentRoomInfo.getTitle() : null;
        RoomInfo roomInfo = this.d;
        this.f = roomInfo != null ? roomInfo.getRoomDesc() : null;
        RoomInfo roomInfo2 = this.d;
        String roomNotice = roomInfo2 != null ? roomInfo2.getRoomNotice() : null;
        this.g = roomNotice;
        e3b e3bVar = this.c;
        if (e3bVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = e3bVar.a;
        CharSequence charSequence = UiStateKt.toastDefault;
        if (roomNotice == null) {
            roomNotice = UiStateKt.toastDefault;
        }
        appCompatEditText.setText(roomNotice);
        e3b e3bVar2 = this.c;
        if (e3bVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = e3bVar2.c;
        CharSequence charSequence2 = this.f;
        if (charSequence2 == null) {
            charSequence2 = UiStateKt.toastDefault;
        }
        appCompatEditText2.setText(charSequence2);
        e3b e3bVar3 = this.c;
        if (e3bVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText3 = e3bVar3.b;
        CharSequence charSequence3 = this.e;
        if (charSequence3 != null) {
            charSequence = charSequence3;
        }
        appCompatEditText3.setText(charSequence);
        e3b e3bVar4 = this.c;
        if (e3bVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        e3bVar4.d.setOnLeftImgBtnClickListener(new d3b(this));
        e3b e3bVar5 = this.c;
        if (e3bVar5 != null) {
            e3bVar5.d.setOnRightTitleClickListener(new d3b(this));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
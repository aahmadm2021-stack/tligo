package com.wooya.mobile.room.avroom.activity;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomSettingView;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import defpackage.qh;
import defpackage.vda;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(RoomSettingsPresenter.class)
public final class RoomPlayTipActivity extends BaseMvpActivity<IRoomSettingView, RoomSettingsPresenter> implements IRoomSettingView {
    public qh c;
    public RoomInfo d;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        qh qhVarInflate = qh.inflate(getLayoutInflater());
        qhVarInflate.getClass();
        this.c = qhVarInflate;
        setContentView(qhVarInflate.getRoot());
        this.d = AvRoomDataManager.get().getCurrentRoomInfo();
        qh qhVar = this.c;
        if (qhVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        qhVar.b.setOnRightTitleClickListener(new vda(this, 14));
        qh qhVar2 = this.c;
        if (qhVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = qhVar2.a;
        String roomRule = AvRoomDataManager.get().getRoomRule();
        if (roomRule == null) {
            roomRule = UiStateKt.toastDefault;
        }
        appCompatEditText.setText(roomRule);
        qh qhVar3 = this.c;
        if (qhVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = qhVar3.b;
        appToolBar.getClass();
        back(appToolBar);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
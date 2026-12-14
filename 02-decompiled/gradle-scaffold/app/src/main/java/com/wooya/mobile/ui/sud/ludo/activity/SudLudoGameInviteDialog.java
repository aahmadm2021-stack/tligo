package com.wooya.mobile.ui.sud.ludo.activity;

import android.os.Bundle;
import android.view.View;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.sud.bean.SudGameLudoInviteBean;
import com.wooya.mobile.base.activity.BasePActivity;
import defpackage.i43;
import defpackage.ngc;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;

public final class SudLudoGameInviteDialog extends BasePActivity {
    public static final /* synthetic */ int f = 0;
    public final ta7 d = kotlin.a.b(new ngc(this, 0));
    public com.wooya.mobile.ui.sud.ludo.viewmodel.a e;

    public final void onCreate(Bundle bundle) {
        RoomInfo currentRoomInfo;
        super.onCreate(bundle);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (AvRoomDataManager.get().getCurrentRoomInfo() != null && ((currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo()) == null || currentRoomInfo.getRoomId() != s1().getRoomId())) {
            booleanRef.element = true;
        }
        kb2.a(this, new androidx.compose.runtime.internal.a(-2101635617, true, new i43(2, this, booleanRef)));
    }

    public final SudGameLudoInviteBean s1() {
        return (SudGameLudoInviteBean) this.d.getValue();
    }

    @Override // com.wooya.mobile.base.activity.BasePActivity, com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
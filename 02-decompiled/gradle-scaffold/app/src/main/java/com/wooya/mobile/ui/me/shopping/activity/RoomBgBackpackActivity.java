package com.wooya.mobile.ui.me.shopping.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.ui.me.shopping.activity.RoomBgBackpackActivity;
import com.wooya.mobile.ui.me.shopping.fragment.RoomBgStoreFragment;
import defpackage.hua;
import defpackage.i56;
import defpackage.mod;
import defpackage.ni;
import defpackage.sbc;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(DressUpPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 * Other-User / Visitor Signals: targetUid
 */
public final class RoomBgBackpackActivity extends BaseMvpActivity<i56, DressUpPresenter> implements i56 {
    public static final /* synthetic */ int f = 0;
    public ni c;
    public final h42 d = new h42(dka.a.b(sbc.class), new hua(this, 1), new hua(this, 0), new hua(this, 2));
    public String e;

    public final void L0() {
        Integer intOrNull;
        mod modVar = (mod) ((sbc) this.d.getValue()).d.d();
        if (modVar != null) {
            int id = modVar.getId();
            String str = this.e;
            if (id == ((str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) ? -1 : intOrNull.intValue())) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("SELECT_INDEX", String.valueOf(modVar.getId()));
            intent.putExtra("SELECT_URL", modVar.getImageUrl());
            Unit unit = Unit.a;
            setResult(-1, intent);
        }
    }

    public final boolean blackStatusBar() {
        return false;
    }

    public final boolean handleBack() {
        L0();
        return super.handleBack();
    }

    public final void onCreate(Bundle bundle) {
        Integer intOrNull;
        super.onCreate(bundle);
        ni niVarInflate = ni.inflate(getLayoutInflater());
        niVarInflate.getClass();
        this.c = niVarInflate;
        setContentView(niVarInflate.getRoot());
        this.e = getIntent().getStringExtra("selectBgId");
        sbc sbcVar = (sbc) this.d.getValue();
        String str = this.e;
        sbcVar.e.k(Integer.valueOf((str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) ? -1 : intOrNull.intValue()));
        ni niVar = this.c;
        if (niVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        niVar.b.setText(getString(R.string.my_room_bg));
        ni niVar2 = this.c;
        if (niVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        niVar2.a.setOnClickListener(new View.OnClickListener() { // from class: gua
            public final void onClick(View view) {
                int i = RoomBgBackpackActivity.f;
                RoomBgBackpackActivity roomBgBackpackActivity = this.a;
                roomBgBackpackActivity.L0();
                roomBgBackpackActivity.finish();
            }
        });
        RoomBgStoreFragment roomBgStoreFragmentE = getSupportFragmentManager().E("RoomBgStoreFragment");
        if (roomBgStoreFragmentE == null) {
            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
            long uid = currentRoomInfo != null ? currentRoomInfo.getUid() : -1L;
            roomBgStoreFragmentE = new RoomBgStoreFragment();
            roomBgStoreFragmentE.setArguments(yo2.g(4, "type", "targetUid", uid));
        }
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        a aVar = new a(supportFragmentManager);
        aVar.e(R.id.fl, roomBgStoreFragmentE, "RoomBgStoreFragment");
        aVar.i(true, true);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
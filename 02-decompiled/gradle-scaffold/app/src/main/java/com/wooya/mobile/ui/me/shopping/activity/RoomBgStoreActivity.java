package com.wooya.mobile.ui.me.shopping.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.room.avroom.fragment.setting.CustomRoomBackgroundFragment;
import com.wooya.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity;
import com.wooya.mobile.ui.me.shopping.activity.RoomBgBackpackActivity;
import com.wooya.mobile.ui.me.shopping.activity.RoomBgStoreActivity;
import com.wooya.mobile.ui.me.shopping.fragment.RoomBgStoreFragment;
import com.wooya.mobile.ui.me.shopping.view.StoreBuyBehavior;
import defpackage.hh;
import defpackage.i56;
import defpackage.mod;
import defpackage.sbc;
import defpackage.te;
import defpackage.u;
import defpackage.uua;
import defpackage.vda;
import defpackage.vua;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(DressUpPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 * Other-User / Visitor Signals: targetUid
 */
public final class RoomBgStoreActivity extends BaseMvpActivity<i56, DressUpPresenter> implements i56 {
    public static final /* synthetic */ int j = 0;
    public ug c;
    public hh d;
    public final ArrayList e = new ArrayList();
    public final h42 f = new h42(dka.a.b(sbc.class), new vua(this, 1), new vua(this, 0), new vua(this, 2));
    public String g;
    public String h;
    public String i;

    public final sbc L0() {
        return (sbc) this.f.getValue();
    }

    public final void R0() {
        if (Intrinsics.b(this.g, this.h)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("SELECT_INDEX", this.h);
        intent.putExtra("SELECT_URL", this.i);
        Unit unit = Unit.a;
        setResult(-1, intent);
    }

    @Override // defpackage.i56
    public final void Y4() {
        pia.S(this);
    }

    @Override // defpackage.i56
    public final void Z1(mod modVar) {
        AppViewModel viewModel;
        if (modVar == null || (viewModel = BaseApplication.INSTANCE.getViewModel(AppViewModel.class)) == null) {
            return;
        }
        viewModel.updateAppTheme(modVar.getTheme());
    }

    public final boolean handleBack() {
        R0();
        return super.handleBack();
    }

    public final void onCreate(Bundle bundle) {
        Integer intOrNull;
        super.onCreate(bundle);
        hh hhVarInflate = hh.inflate(getLayoutInflater());
        hhVarInflate.getClass();
        this.d = hhVarInflate;
        setContentView(hhVarInflate.getRoot());
        final int i = 1;
        this.c = registerForActivityResult(new tg(1), new vda(this, 6));
        String stringExtra = getIntent().getStringExtra("selectBgId");
        this.g = stringExtra;
        this.h = stringExtra;
        sbc sbcVarL0 = L0();
        String str = this.g;
        sbcVarL0.e.k(Integer.valueOf((str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) ? -1 : intOrNull.intValue()));
        final int i2 = 0;
        int i3 = 16;
        L0().b.e(this, new u(i3, new Function1(this) { // from class: mua
            public final /* synthetic */ RoomBgStoreActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i4 = i2;
                RoomBgStoreActivity roomBgStoreActivity = this.b;
                mod modVar = (mod) obj;
                switch (i4) {
                    case 0:
                        hh hhVar = roomBgStoreActivity.d;
                        if (hhVar == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        bo2 layoutParams = hhVar.c.getLayoutParams();
                        layoutParams.getClass();
                        bo2 bo2Var = layoutParams;
                        if (modVar == null || modVar.isActivity() || modVar.isFree()) {
                            StoreBuyBehavior storeBuyBehavior = bo2Var.a;
                            StoreBuyBehavior storeBuyBehavior2 = storeBuyBehavior instanceof StoreBuyBehavior ? storeBuyBehavior : null;
                            if (storeBuyBehavior2 != null) {
                                hh hhVar2 = roomBgStoreActivity.d;
                                if (hhVar2 == null) {
                                    Intrinsics.h("_binding");
                                    throw null;
                                }
                                FrameLayout frameLayout = hhVar2.c;
                                frameLayout.getClass();
                                storeBuyBehavior2.w(frameLayout);
                            }
                            return Unit.a;
                        }
                        hh hhVar3 = roomBgStoreActivity.d;
                        if (hhVar3 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.setVisible(hhVar3.c);
                        StoreBuyBehavior storeBuyBehavior3 = bo2Var.a;
                        StoreBuyBehavior storeBuyBehavior4 = storeBuyBehavior3 instanceof StoreBuyBehavior ? storeBuyBehavior3 : null;
                        if (storeBuyBehavior4 != null) {
                            hh hhVar4 = roomBgStoreActivity.d;
                            if (hhVar4 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            FrameLayout frameLayout2 = hhVar4.c;
                            frameLayout2.getClass();
                            storeBuyBehavior4.x(frameLayout2);
                        }
                        hh hhVar5 = roomBgStoreActivity.d;
                        if (hhVar5 != null) {
                            hhVar5.g.setText(roomBgStoreActivity.getResources().getString(R.string.store_product_price, new Object[]{String.valueOf(modVar.getGoldPrice()), modVar.getEffectiveTime()}));
                            return Unit.a;
                        }
                        Intrinsics.h("_binding");
                        throw null;
                    default:
                        int i5 = RoomBgStoreActivity.j;
                        if (modVar != null) {
                            if (modVar.getId() == -1) {
                                roomBgStoreActivity.h = null;
                            } else {
                                roomBgStoreActivity.h = String.valueOf(modVar.getId());
                            }
                            roomBgStoreActivity.i = modVar.getImageUrl();
                        }
                        return Unit.a;
                }
            }
        }));
        L0().d.e(this, new u(i3, new Function1(this) { // from class: mua
            public final /* synthetic */ RoomBgStoreActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i4 = i;
                RoomBgStoreActivity roomBgStoreActivity = this.b;
                mod modVar = (mod) obj;
                switch (i4) {
                    case 0:
                        hh hhVar = roomBgStoreActivity.d;
                        if (hhVar == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        bo2 layoutParams = hhVar.c.getLayoutParams();
                        layoutParams.getClass();
                        bo2 bo2Var = layoutParams;
                        if (modVar == null || modVar.isActivity() || modVar.isFree()) {
                            StoreBuyBehavior storeBuyBehavior = bo2Var.a;
                            StoreBuyBehavior storeBuyBehavior2 = storeBuyBehavior instanceof StoreBuyBehavior ? storeBuyBehavior : null;
                            if (storeBuyBehavior2 != null) {
                                hh hhVar2 = roomBgStoreActivity.d;
                                if (hhVar2 == null) {
                                    Intrinsics.h("_binding");
                                    throw null;
                                }
                                FrameLayout frameLayout = hhVar2.c;
                                frameLayout.getClass();
                                storeBuyBehavior2.w(frameLayout);
                            }
                            return Unit.a;
                        }
                        hh hhVar3 = roomBgStoreActivity.d;
                        if (hhVar3 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.setVisible(hhVar3.c);
                        StoreBuyBehavior storeBuyBehavior3 = bo2Var.a;
                        StoreBuyBehavior storeBuyBehavior4 = storeBuyBehavior3 instanceof StoreBuyBehavior ? storeBuyBehavior3 : null;
                        if (storeBuyBehavior4 != null) {
                            hh hhVar4 = roomBgStoreActivity.d;
                            if (hhVar4 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            FrameLayout frameLayout2 = hhVar4.c;
                            frameLayout2.getClass();
                            storeBuyBehavior4.x(frameLayout2);
                        }
                        hh hhVar5 = roomBgStoreActivity.d;
                        if (hhVar5 != null) {
                            hhVar5.g.setText(roomBgStoreActivity.getResources().getString(R.string.store_product_price, new Object[]{String.valueOf(modVar.getGoldPrice()), modVar.getEffectiveTime()}));
                            return Unit.a;
                        }
                        Intrinsics.h("_binding");
                        throw null;
                    default:
                        int i5 = RoomBgStoreActivity.j;
                        if (modVar != null) {
                            if (modVar.getId() == -1) {
                                roomBgStoreActivity.h = null;
                            } else {
                                roomBgStoreActivity.h = String.valueOf(modVar.getId());
                            }
                            roomBgStoreActivity.i = modVar.getImageUrl();
                        }
                        return Unit.a;
                }
            }
        }));
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        long uid = currentRoomInfo != null ? currentRoomInfo.getUid() : -1L;
        RoomBgStoreFragment roomBgStoreFragment = new RoomBgStoreFragment();
        roomBgStoreFragment.setArguments(yo2.g(1, "type", "targetUid", uid));
        ArrayList arrayList = this.e;
        arrayList.add(roomBgStoreFragment);
        RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
        long uid2 = currentRoomInfo2 != null ? currentRoomInfo2.getUid() : -1L;
        RoomBgStoreFragment roomBgStoreFragment2 = new RoomBgStoreFragment();
        roomBgStoreFragment2.setArguments(yo2.g(2, "type", "targetUid", uid2));
        arrayList.add(roomBgStoreFragment2);
        int i4 = CustomRoomBackgroundFragment.g;
        RoomInfo currentRoomInfo3 = AvRoomDataManager.get().getCurrentRoomInfo();
        Bundle bundleD = pze.d(currentRoomInfo3 != null ? currentRoomInfo3.getRoomId() : 0L, "roomId");
        CustomRoomBackgroundFragment customRoomBackgroundFragment = new CustomRoomBackgroundFragment();
        customRoomBackgroundFragment.setArguments(bundleD);
        arrayList.add(customRoomBackgroundFragment);
        hh hhVar = this.d;
        if (hhVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hhVar.d.setOnClickListener(new View.OnClickListener() { // from class: nua
            public final void onClick(View view) {
                int i5 = RoomBgStoreActivity.j;
                RoomBgStoreActivity roomBgStoreActivity = this.a;
                roomBgStoreActivity.R0();
                roomBgStoreActivity.finish();
            }
        });
        hh hhVar2 = this.d;
        if (hhVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hhVar2.e.setOnClickListener(new View.OnClickListener() { // from class: oua
            public final void onClick(View view) {
                RoomBgStoreActivity roomBgStoreActivity = this.a;
                ug ugVar = roomBgStoreActivity.c;
                if (ugVar == null) {
                    Intrinsics.h("launcher");
                    throw null;
                }
                String str2 = roomBgStoreActivity.h;
                Intent intent = new Intent(roomBgStoreActivity, RoomBgBackpackActivity.class);
                intent.putExtra("selectBgId", str2);
                ugVar.a(intent);
            }
        });
        hh hhVar3 = this.d;
        if (hhVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hhVar3.b.setOnClickListener(new View.OnClickListener() { // from class: pua
            public final void onClick(View view) {
                int i5 = RoomBgStoreActivity.j;
                RoomBgStoreActivity roomBgStoreActivity = this.a;
                mod modVar = (mod) roomBgStoreActivity.L0().b.d();
                if (modVar != null) {
                    Intent intent = new Intent(roomBgStoreActivity, GiveAwayGoodsActivity.class);
                    intent.putExtra("DATA", modVar);
                    roomBgStoreActivity.startActivity(intent);
                }
            }
        });
        hh hhVar4 = this.d;
        if (hhVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hhVar4.a.setOnClickListener(new View.OnClickListener() { // from class: qua
            public final void onClick(View view) {
                int i5 = RoomBgStoreActivity.j;
                RoomBgStoreActivity roomBgStoreActivity = this.a;
                mod modVar = (mod) roomBgStoreActivity.L0().b.d();
                if (modVar != null) {
                    String string = roomBgStoreActivity.getString(R.string.buy_mail_item, new Object[]{String.valueOf(modVar.getGoldPrice()), modVar.getName(), modVar.getEffectiveTime()});
                    string.getClass();
                    jm3 dialogManager = roomBgStoreActivity.getDialogManager();
                    if (dialogManager != null) {
                        dialogManager.m(string, true, new sq8(11, roomBgStoreActivity, modVar));
                    }
                }
            }
        });
        final hh hhVar5 = this.d;
        if (hhVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ViewPager2 viewPager2 = hhVar5.k;
        viewPager2.setOffscreenPageLimit(arrayList.size());
        viewPager2.setAdapter(new te((AppCompatActivity) this, 26));
        viewPager2.registerOnPageChangeCallback(new uua(this, hhVar5));
        hhVar5.h.setOnClickListener(new View.OnClickListener() { // from class: rua
            public final void onClick(View view) {
                int i5 = RoomBgStoreActivity.j;
                hhVar5.k.setCurrentItem(0);
            }
        });
        hhVar5.i.setOnClickListener(new View.OnClickListener() { // from class: sua
            public final void onClick(View view) {
                int i5 = RoomBgStoreActivity.j;
                hhVar5.k.setCurrentItem(1);
            }
        });
        hhVar5.j.setOnClickListener(new View.OnClickListener() { // from class: tua
            public final void onClick(View view) {
                int i5 = RoomBgStoreActivity.j;
                hhVar5.k.setCurrentItem(2);
            }
        });
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
package com.wooya.mobile.room.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.room.avroom.fragment.base.RoomBgFragment;
import com.wooya.mobile.room.presenter.frame.RoomFrameLoopPresenter;
import defpackage.co2;
import defpackage.dp2;
import defpackage.ev2;
import defpackage.ih7;
import defpackage.in2;
import defpackage.lff;
import defpackage.np2;
import defpackage.ta7;
import defpackage.tda;
import defpackage.v66;
import defpackage.wt6;
import defpackage.y42;
import defpackage.z42;
import defpackage.zk3;
import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@ev2(RoomFrameLoopPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 */
public final class RoomFrameLoopActivity extends Hilt_RoomFrameLoopActivity<v66, RoomFrameLoopPresenter> implements v66 {
    public static final /* synthetic */ int H = 0;
    public nza C;
    public ph o;
    public int q;
    public boolean t;
    public boolean u;
    public Bundle w;
    public Bundle x;
    public ArrayList p = new ArrayList();
    public boolean r = true;
    public int s = 1;
    public String v = RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_MAIN();
    public final lt0 y = new lt0(this);
    public int z = 1073741823;
    public boolean A = true;
    public int B = 20;
    public final wd6 D = new wd6(2);
    public final ta7 E = a.a(LazyThreadSafetyMode.NONE, new cva(11));
    public final au8 F = new au8(this, 18);
    public final String G = "RoomFrameLoopActivity";

    public final void B1() {
        String string;
        if (this.t || this.u || isFinishing() || isDestroyed()) {
            return;
        }
        this.t = true;
        String str = this.v;
        RoomInfoPreloadModel.Companion companion = RoomInfoPreloadModel.Companion;
        if (Intrinsics.b(str, companion.getRESOURCES_TYPE_MAIN()) || Intrinsics.b(str, companion.getRESOURCES_TYPE_USERPAGER())) {
            ((RoomFrameLoopPresenter) getMvpPresenter()).getHomeVideoRoomList(this.s);
            return;
        }
        if (Intrinsics.b(str, companion.getRESOURCES_TYPE_COUNTRY())) {
            Bundle bundle = this.x;
            String str2 = "";
            if (bundle != null && (string = bundle.getString("country", "")) != null) {
                str2 = string;
            }
            if (this.p.size() < this.B) {
                ((RoomFrameLoopPresenter) getMvpPresenter()).getHomeVideoRoomList(this.s);
                return;
            } else {
                ((RoomFrameLoopPresenter) getMvpPresenter()).getCountryVideoRoom(this.s, str2);
                return;
            }
        }
        if (Intrinsics.b(str, companion.getRESOURCES_TYPE_TAG())) {
            RoomFrameLoopPresenter roomFrameLoopPresenter = (RoomFrameLoopPresenter) getMvpPresenter();
            Bundle bundle2 = this.x;
            roomFrameLoopPresenter.getTagVideoRoomList(bundle2 != null ? bundle2.getInt("tagId", 0) : 0, this.s);
        } else if (Intrinsics.b(str, companion.getRESOURCES_TYPE_ATTENTION())) {
            ((RoomFrameLoopPresenter) getMvpPresenter()).getRoomAttention(this.s);
        } else if (Intrinsics.b(str, companion.getRESOURCES_TYPE_RECOMMEND())) {
            ((RoomFrameLoopPresenter) getMvpPresenter()).b(this.s);
        } else {
            this.t = false;
        }
    }

    public final void G1(ArrayList arrayList) {
        if (isFinishing() || isDestroyed()) {
            this.t = false;
            return;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            this.t = false;
            this.u = true;
            return;
        }
        if (arrayList.size() < this.B) {
            this.u = true;
        }
        ph phVar = this.o;
        if (phVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int currentItem = phVar.c.getCurrentItem();
        int iS1 = s1(currentItem);
        this.s++;
        int i = n3a.i(this.p, arrayList, new haa(14));
        this.t = false;
        if (i > 0) {
            this.z = currentItem - iS1;
            List listF = getSupportFragmentManager().c.f();
            ArrayList<RoomBgFragment> arrayListX = zk3.x(listF);
            for (Object obj : listF) {
                if (obj instanceof RoomBgFragment) {
                    arrayListX.add(obj);
                }
            }
            for (RoomBgFragment roomBgFragment : arrayListX) {
                if (!roomBgFragment.X6(currentItem)) {
                    Object obj2 = this.p.get(s1(roomBgFragment.U6()));
                    obj2.getClass();
                    roomBgFragment.g7((RoomInfoPreloadModel) obj2);
                }
            }
        }
        if (this.p.size() > 1) {
            ((v2b) this.E.getValue()).c(true);
            P1(SystemClock.elapsedRealtime());
        }
    }

    public final void L1(boolean z) throws IllegalStateException, RuntimeException, IllegalArgumentException {
        int currentItem;
        RoomInfoPreloadModel roomInfoPreloadModelT6;
        int i = this.q;
        int size = this.p.size() - 1;
        boolean z2 = false;
        if (size < 0) {
            size = 0;
        }
        this.q = tda.c(i, 0, size);
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
        if (!z) {
            List listF = getSupportFragmentManager().c.f();
            ArrayList arrayListX = zk3.x(listF);
            for (Object obj : listF) {
                if (obj instanceof RoomBgFragment) {
                    arrayListX.add(obj);
                }
            }
            Iterator it = arrayListX.iterator();
            while (it.hasNext()) {
                ((RoomBgFragment) it.next()).W6(-1L);
            }
        }
        this.r = true;
        ki9 ki9Var = new ki9(9);
        RecyclerView.Adapter mzaVar = new mza(new rxa(this, ki9Var, z), ki9Var);
        ph phVar = this.o;
        if (phVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        phVar.c.setAdapter(mzaVar);
        if (z) {
            nza nzaVar = this.C;
            if (nzaVar != null) {
                currentItem = nzaVar.a();
            } else {
                ph phVar2 = this.o;
                if (phVar2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                currentItem = phVar2.c.getCurrentItem();
            }
            RoomBgFragment roomBgFragmentE = getSupportFragmentManager().E("f" + currentItem);
            RoomBgFragment roomBgFragment = roomBgFragmentE instanceof RoomBgFragment ? roomBgFragmentE : null;
            nza nzaVar2 = this.C;
            if (nzaVar2 == null) {
                nzaVar2 = (roomBgFragment == null || (roomInfoPreloadModelT6 = roomBgFragment.T6()) == null) ? null : new nza(currentItem, roomInfoPreloadModelT6);
            }
            if (nzaVar2 != null) {
                this.q = nzaVar2.c(this.p);
                this.z = nzaVar2.a() - this.q;
                ph phVar3 = this.o;
                if (phVar3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                phVar3.c.setCurrentItem(nzaVar2.a(), false);
                List listF2 = getSupportFragmentManager().c.f();
                ArrayList<RoomBgFragment> arrayListX2 = zk3.x(listF2);
                for (Object obj2 : listF2) {
                    if (obj2 instanceof RoomBgFragment) {
                        arrayListX2.add(obj2);
                    }
                }
                for (RoomBgFragment roomBgFragment2 : arrayListX2) {
                    if (roomBgFragment2 != roomBgFragment) {
                        roomBgFragment2.W6(nzaVar2.b().getRoomUid());
                        Object obj3 = this.p.get(s1(roomBgFragment2.U6()));
                        obj3.getClass();
                        roomBgFragment2.g7((RoomInfoPreloadModel) obj3);
                    }
                }
                if (roomBgFragment != null) {
                    roomBgFragment.h7(nzaVar2.a(), nzaVar2.b());
                    Bundle bundle = this.w;
                    roomBgFragment.Z6(bundle != null ? new Bundle(bundle) : null);
                    this.w = null;
                    this.r = false;
                }
            } else {
                ph phVar4 = this.o;
                if (phVar4 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                phVar4.c.setCurrentItem(this.z + this.q, false);
            }
            this.C = null;
        } else {
            ph phVar5 = this.o;
            if (phVar5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            phVar5.c.setCurrentItem(this.z + this.q, false);
        }
        RoomInfoPreloadModel roomInfoPreloadModel = (RoomInfoPreloadModel) CollectionsKt.N(this.q, this.p);
        if (roomInfoPreloadModel == null || roomInfoPreloadModel.getRoomType() != 7) {
            RoomInfoPreloadModel roomInfoPreloadModel2 = (RoomInfoPreloadModel) CollectionsKt.N(this.q, this.p);
            if (!Intrinsics.b(roomInfoPreloadModel2 != null ? roomInfoPreloadModel2.getResourcesType() : null, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_ATTENTION())) {
                z2 = true;
            }
        }
        this.A = z2;
        if (this.p.size() > 1) {
            if (this.p.size() < this.B && this.A) {
                B1();
            }
        } else if (this.A) {
            B1();
        }
        P1(SystemClock.elapsedRealtime());
    }

    public final void M1(long j, int i, String str) {
        if (i <= 0 || j <= 0) {
            SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.skip_room_error));
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null) {
            return;
        }
        boolean zIsRoomOwner = AvRoomDataManager.get().isRoomOwner();
        String str2 = this.G;
        if (zIsRoomOwner) {
            wt6.Y(str2, "skipRoom --> current user is roomOwner.", 701);
            return;
        }
        if (currentRoomInfo.getUid() == j && currentRoomInfo.getType() == i) {
            wt6.Y(str2, "skipRoom --> user already in current room.", 701);
            return;
        }
        wt6.Y(str2, "skipRoom --> skip room by roomUid : " + j + " ; roomType : " + i, 701);
        getDialogManager().m(getString(R.string.sure_to_leave_room), true, new rqb(this, j, i, str, 2));
    }

    public final void P1(long j) {
        ph phVar = this.o;
        if (phVar != null) {
            phVar.c.setUserInputEnabled(this.A && this.p.size() >= 2 && ((v2b) this.E.getValue()).a(j));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void o1() {
        if (isFinishing() || isDestroyed() || this.p.isEmpty()) {
            return;
        }
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
        ph phVar = this.o;
        if (phVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        phVar.c.endFakeDrag();
        ph phVar2 = this.o;
        if (phVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int currentItem = phVar2.c.getCurrentItem();
        if (this.p.isEmpty()) {
            return;
        }
        List listF = getSupportFragmentManager().c.f();
        ArrayList arrayListX = zk3.x(listF);
        for (Object obj : listF) {
            if (obj instanceof RoomBgFragment) {
                arrayListX.add(obj);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : arrayListX) {
            if (!((RoomBgFragment) obj2).X6(currentItem)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(z42.o(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((RoomBgFragment) it.next()).W6(((RoomInfoPreloadModel) this.p.get(s1(currentItem))).getRoomUid());
            arrayList2.add(Unit.a);
        }
        RoomBgFragment roomBgFragmentE = getSupportFragmentManager().E("f" + currentItem);
        RoomBgFragment roomBgFragment = roomBgFragmentE instanceof RoomBgFragment ? roomBgFragmentE : null;
        if (roomBgFragment != null) {
            Object obj3 = this.p.get(s1(currentItem));
            obj3.getClass();
            RoomInfoPreloadModel roomInfoPreloadModel = (RoomInfoPreloadModel) obj3;
            wt6.Y(this.G, "enterRoom --> position : " + currentItem + StringUtils.SPACE + roomInfoPreloadModel.getRoomUid(), 701);
            roomBgFragment.h7(currentItem, roomInfoPreloadModel);
            roomBgFragment.e7(this.w == null ? null : new Bundle(this.w));
            this.w = null;
        }
        if (isDestroyed()) {
            return;
        }
        isFinishing();
    }

    @Override // com.wooya.mobile.room.activity.Hilt_RoomFrameLoopActivity, com.wooya.mobile.room.activity.BaseRoomFrameActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onCreate(Bundle bundle) throws IllegalStateException, RuntimeException, IllegalArgumentException {
        Bundle extras;
        super.onCreate(bundle);
        ph phVarInflate = ph.inflate(getLayoutInflater());
        phVarInflate.getClass();
        this.o = phVarInflate;
        setContentView((View) phVarInflate.a());
        Window window = getWindow();
        if (window != null) {
            window.addFlags(RoomEvent.ROOM_EVENT_LEVEL_UP_BANNER);
        }
        Intent intent = getIntent();
        intent.getClass();
        u1(intent);
        this.C = hda.K(bundle);
        if (bundle != null) {
            this.w = bundle.getBundle("room_loop_pending_params");
            String string = bundle.getString("room_loop_source");
            if (string == null) {
                nza nzaVar = this.C;
                string = nzaVar != null ? nzaVar.b().getResourcesType() : null;
                if (string == null) {
                    string = this.v;
                }
            }
            this.v = string;
            if (bundle.containsKey("room_loop_list_params")) {
                this.x = bundle.getBundle("room_loop_list_params");
            }
            this.B = Intrinsics.b(this.v, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_RECOMMEND()) ? 4 : 20;
        }
        Intent intent2 = getIntent();
        if (intent2 != null && (extras = intent2.getExtras()) != null) {
            ArrayList arrayListS = lff.s(extras, "rooms", RoomInfoPreloadModel.class);
            if (arrayListS == null) {
                arrayListS = new ArrayList();
            }
            this.p = arrayListS;
        }
        Iterator it = this.p.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((RoomInfoPreloadModel) it.next()).getRoomUid() == getIntent().getLongExtra("initUid", 0L)) {
                break;
            } else {
                i++;
            }
        }
        this.q = i;
        ph phVar = this.o;
        if (phVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        phVar.c.registerOnPageChangeCallback(new qxa(this));
        ph phVar2 = this.o;
        if (phVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        phVar2.c.setOffscreenPageLimit(1);
        if (bundle == null) {
            L1(false);
        }
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent(AppFlowBus.BUS_EVENT_ROOM_EVENT);
        CoroutineScopeExtKt.launchIo$default((np2) ih7VarA, (dp2) null, (Function2) new RoomFrameLoopActivity$onCreate$.inlined.observeRoomEvent.1(-2L, (in2) null, this), 1, (Object) null);
        ph phVar3 = this.o;
        if (phVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        phVar3.b.setOnClickListener(new nxa());
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        appGlobalVariable.setLocation(appGlobalVariable.getLOCATION_ROOM());
        appGlobalVariable.addUserTag(appGlobalVariable.getEVENT_TAG_ENTER_ROOM());
        CoroutineScopeExtKt.launchIo$default((np2) c.a(this), (dp2) null, (Function2) new onCreate.8((in2) null), 1, (Object) null);
    }

    @Override // com.wooya.mobile.room.activity.Hilt_RoomFrameLoopActivity, com.wooya.mobile.room.activity.BaseRoomFrameActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onDestroy() throws CompositeException, RuntimeException {
        ph phVar = this.o;
        if (phVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        phVar.c.removeCallbacks(this.F);
        super.onDestroy();
    }

    @co2(coreClientClass = IAuthClient.class)
    public final void onLogout() {
        finish();
    }

    @Override // androidx.activity.ComponentActivity
    public final void onNewIntent(Intent intent) throws IllegalStateException, RuntimeException, IllegalArgumentException {
        ArrayList arrayListS;
        intent.getClass();
        super.onNewIntent(intent);
        Bundle extras = intent.getExtras();
        if (extras == null || (arrayListS = lff.s(extras, "rooms", RoomInfoPreloadModel.class)) == null) {
            return;
        }
        setIntent(intent);
        this.C = null;
        u1(intent);
        lt0 lt0Var = this.y;
        lt0Var.removeMessages(1);
        int size = arrayListS.size();
        ArrayList arrayList = this.p;
        int i = -1;
        if (size != 1) {
            n3a.i(arrayList, arrayListS, new haa(15));
            Iterator it = this.p.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (((RoomInfoPreloadModel) it.next()).getRoomUid() == intent.getLongExtra("initUid", 0L)) {
                    i = i2;
                    break;
                }
                i2++;
            }
            this.q = i;
            L1(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(z42.o(arrayList, 10));
        int i3 = 0;
        for (Object obj : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                y42.n();
                throw null;
            }
            RoomInfoPreloadModel roomInfoPreloadModel = (RoomInfoPreloadModel) obj;
            if (roomInfoPreloadModel.getRoomUid() == ((RoomInfoPreloadModel) arrayListS.get(0)).getRoomUid() && roomInfoPreloadModel.getRoomType() == ((RoomInfoPreloadModel) arrayListS.get(0)).getRoomType()) {
                i = i3;
            }
            arrayList2.add(Unit.a);
            i3 = i4;
        }
        ph phVar = this.o;
        if (i >= 0) {
            if (phVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            phVar.c.setCurrentItem(this.z + i, false);
            lt0Var.b();
            View currentFocus = getCurrentFocus();
            if (currentFocus != null) {
                currentFocus.clearFocus();
                return;
            }
            return;
        }
        if (phVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int iS1 = s1(phVar.c.getCurrentItem()) + 1;
        if (iS1 > this.p.size()) {
            iS1 = 0;
        }
        this.p.add(iS1, arrayListS.get(0));
        this.q = iS1;
        L1(false);
    }

    @Override // com.wooya.mobile.room.activity.BaseRoomFrameActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity
    public final void onPause() throws IllegalStateException, RuntimeException, IllegalArgumentException {
        super.onPause();
        if (isDestroyed() || isFinishing()) {
            this.c = false;
            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
            appGlobalVariable.setLocation(appGlobalVariable.getLOCATION_NONE());
            ph phVar = this.o;
            if (phVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            phVar.c.setAdapter(null);
            this.p.clear();
            this.y.removeCallbacksAndMessages((Object) null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final void onPostCreate(Bundle bundle) throws IllegalStateException, RuntimeException, IllegalArgumentException {
        super.onPostCreate(bundle);
        ph phVar = this.o;
        if (phVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        if (phVar.c.getAdapter() != null || isFinishing() || isDestroyed()) {
            return;
        }
        L1(true);
    }

    @Override // com.hule.core.mvp.base.AbstractMvpActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onSaveInstanceState(Bundle bundle) {
        nza nzaVar;
        bundle.getClass();
        ph phVar = this.o;
        if (phVar != null) {
            if (phVar.c.getAdapter() == null) {
                nzaVar = this.C;
            } else {
                ph phVar2 = this.o;
                if (phVar2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                int currentItem = phVar2.c.getCurrentItem();
                RoomInfoPreloadModel roomInfoPreloadModel = (RoomInfoPreloadModel) CollectionsKt.N(s1(currentItem), this.p);
                nzaVar = roomInfoPreloadModel != null ? new nza(currentItem, roomInfoPreloadModel) : null;
            }
            if (nzaVar != null) {
                nzaVar.d(bundle);
            }
            Bundle bundleV6 = this.w;
            if (bundleV6 == null) {
                a0 supportFragmentManager = getSupportFragmentManager();
                ph phVar3 = this.o;
                if (phVar3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                RoomBgFragment roomBgFragmentE = supportFragmentManager.E("f" + phVar3.c.getCurrentItem());
                RoomBgFragment roomBgFragment = roomBgFragmentE instanceof RoomBgFragment ? roomBgFragmentE : null;
                bundleV6 = roomBgFragment != null ? roomBgFragment.V6() : null;
            }
            bundle.putBundle("room_loop_pending_params", bundleV6 != null ? new Bundle(bundleV6) : null);
            bundle.putString("room_loop_source", this.v);
            Bundle bundle2 = this.x;
            bundle.putBundle("room_loop_list_params", bundle2 != null ? new Bundle(bundle2) : null);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.wooya.mobile.room.activity.BaseRoomFrameActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onStop() {
        if (this.c) {
            FirebaseStatisticManager.onFirebaseEvent("Click_close_window_1720");
            ((RoomFrameLoopPresenter) getMvpPresenter()).a("pip close");
        }
        this.y.removeCallbacksAndMessages((Object) null);
        super.onStop();
    }

    public final int s1(int i) {
        return n3a.V(i, this.p.size(), this.z);
    }

    public final void u1(Intent intent) {
        String stringExtra = intent.getStringExtra("resourcesType");
        if (stringExtra == null) {
            stringExtra = RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_MAIN();
        }
        this.v = stringExtra;
        Bundle bundleExtra = intent.getBundleExtra("params");
        this.w = bundleExtra;
        this.x = bundleExtra != null ? new Bundle(bundleExtra) : null;
        this.B = Intrinsics.b(this.v, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_RECOMMEND()) ? 4 : 20;
    }

    @Override // com.wooya.mobile.room.activity.Hilt_RoomFrameLoopActivity, com.wooya.mobile.room.activity.BaseRoomFrameActivity, com.wooya.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
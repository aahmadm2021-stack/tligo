package com.wooya.mobile.room.activity;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.transition.Explode;
import android.transition.Fade;
import android.transition.TransitionSet;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.ext.ActivityExtKt;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.im.bean.ImRoomInit;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.play.GiftVoiceManager;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.wooya.mobile.room.avroom.fragment.audio.AudioRoomDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.prepare.LivePreviewFragment;
import com.wooya.mobile.room.avroom.fragment.video.RoomGameDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomMasterDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomMasterMultiDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailsFragment;
import com.wooya.mobile.room.dialog.InputPwdDialogFragment;
import com.wooya.mobile.room.presenter.frame.RoomFramePresenter;
import defpackage.dka;
import defpackage.dp2;
import defpackage.ev2;
import defpackage.ih7;
import defpackage.in2;
import defpackage.np2;
import defpackage.ric;
import defpackage.w66;
import defpackage.wt6;
import defpackage.zk3;
import io.reactivex.exceptions.CompositeException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@ev2(RoomFramePresenter.class)
public final class RoomFrameActivity extends Hilt_RoomFrameActivity<w66, RoomFramePresenter> implements w66 {
    public static final /* synthetic */ int z = 0;
    public RoomInfoPreloadModel p;
    public jh q;
    public boolean r;
    public LivePreviewFragment s;
    public BaseRoomDetailsFragment t;
    public InputPwdDialogFragment u;
    public boolean v;
    public int y;
    public final String o = "RoomFrameActivity";
    public final hu0 w = new hu0(this, 3);
    public final int x = 4;

    public final void B1(String str) {
        RoomInfoPreloadModel roomInfoPreloadModel = this.p;
        if (roomInfoPreloadModel == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        if (mxa.e(roomInfoPreloadModel.getViewType())) {
            return;
        }
        int i = this.y + 1;
        this.y = i;
        if (i > this.x) {
            toast(str);
            finish();
        }
    }

    @Override // defpackage.w66
    public final void D5() {
        RoomInfoPreloadModel roomInfoPreloadModel = this.p;
        if (roomInfoPreloadModel == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        long roomUid = roomInfoPreloadModel.getRoomUid();
        RoomInfoPreloadModel roomInfoPreloadModel2 = this.p;
        if (roomInfoPreloadModel2 == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        gw6.Y(this, roomUid, roomInfoPreloadModel2.getRoomType());
        finish();
    }

    @Override // defpackage.w66
    public final void F() {
        ((RoomFramePresenter) getMvpPresenter()).e();
        RoomInfo roomInfoF = ((RoomFramePresenter) getMvpPresenter()).f();
        if (roomInfoF != null) {
            r10.q0(this, roomInfoF.getRoomId(), roomInfoF.getUid(), roomInfoF.getAvatar());
        } else {
            B1("100205 : room is finish -- ");
        }
    }

    public final void G1() {
        RoomInfoPreloadModel roomInfoPreloadModel = this.p;
        if (roomInfoPreloadModel == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        if (roomInfoPreloadModel.getRoomType() == 3) {
            int i = AudioRoomDetailsFragment.C1;
            RoomInfoPreloadModel roomInfoPreloadModel2 = this.p;
            if (roomInfoPreloadModel2 == null) {
                Intrinsics.h("_preloadModel");
                throw null;
            }
            this.t = and.I(roomInfoPreloadModel2, getIntent().getBundleExtra("params"));
        } else {
            RoomInfoPreloadModel roomInfoPreloadModel3 = this.p;
            if (roomInfoPreloadModel3 == null) {
                Intrinsics.h("_preloadModel");
                throw null;
            }
            if (roomInfoPreloadModel3.getRoomType() == 6) {
                RoomFramePresenter roomFramePresenter = (RoomFramePresenter) getMvpPresenter();
                RoomInfoPreloadModel roomInfoPreloadModel4 = this.p;
                if (roomInfoPreloadModel4 == null) {
                    Intrinsics.h("_preloadModel");
                    throw null;
                }
                long roomUid = roomInfoPreloadModel4.getRoomUid();
                roomFramePresenter.getClass();
                if (RoomFramePresenter.h(roomUid)) {
                    int i2 = VideoRoomMasterDetailsFragment.J1;
                    RoomInfoPreloadModel roomInfoPreloadModel5 = this.p;
                    if (roomInfoPreloadModel5 == null) {
                        Intrinsics.h("_preloadModel");
                        throw null;
                    }
                    this.t = a10.D0(roomInfoPreloadModel5);
                } else {
                    dw9 dw9Var = VideoRoomSlaveDetailsFragment.v1;
                    RoomInfoPreloadModel roomInfoPreloadModel6 = this.p;
                    if (roomInfoPreloadModel6 == null) {
                        Intrinsics.h("_preloadModel");
                        throw null;
                    }
                    this.t = dw9.n(dw9Var, roomInfoPreloadModel6);
                }
            } else {
                RoomInfoPreloadModel roomInfoPreloadModel7 = this.p;
                if (roomInfoPreloadModel7 == null) {
                    Intrinsics.h("_preloadModel");
                    throw null;
                }
                if (roomInfoPreloadModel7.getRoomType() == 7) {
                    mu9 mu9Var = RoomGameDetailsFragment.k1;
                    RoomInfoPreloadModel roomInfoPreloadModel8 = this.p;
                    if (roomInfoPreloadModel8 == null) {
                        Intrinsics.h("_preloadModel");
                        throw null;
                    }
                    mu9Var.getClass();
                    this.t = mu9.d(roomInfoPreloadModel8);
                } else {
                    RoomInfoPreloadModel roomInfoPreloadModel9 = this.p;
                    if (roomInfoPreloadModel9 == null) {
                        Intrinsics.h("_preloadModel");
                        throw null;
                    }
                    if (roomInfoPreloadModel9.getRoomType() == 8) {
                        RoomFramePresenter roomFramePresenter2 = (RoomFramePresenter) getMvpPresenter();
                        RoomInfoPreloadModel roomInfoPreloadModel10 = this.p;
                        if (roomInfoPreloadModel10 == null) {
                            Intrinsics.h("_preloadModel");
                            throw null;
                        }
                        long roomUid2 = roomInfoPreloadModel10.getRoomUid();
                        roomFramePresenter2.getClass();
                        if (RoomFramePresenter.h(roomUid2)) {
                            int i3 = VideoRoomMasterMultiDetailsFragment.v1;
                            RoomInfoPreloadModel roomInfoPreloadModel11 = this.p;
                            if (roomInfoPreloadModel11 == null) {
                                Intrinsics.h("_preloadModel");
                                throw null;
                            }
                            this.t = q50.D(roomInfoPreloadModel11);
                        } else {
                            px9 px9Var = VideoRoomSlaveMultiDetailsFragment.x1;
                            RoomInfoPreloadModel roomInfoPreloadModel12 = this.p;
                            if (roomInfoPreloadModel12 == null) {
                                Intrinsics.h("_preloadModel");
                                throw null;
                            }
                            this.t = px9.j(px9Var, roomInfoPreloadModel12);
                        }
                    }
                }
            }
        }
        if (this.s != null) {
            a0 supportFragmentManager = getSupportFragmentManager();
            a aVarF = zk3.f(supportFragmentManager, supportFragmentManager);
            LivePreviewFragment livePreviewFragment = this.s;
            livePreviewFragment.getClass();
            aVarF.n(livePreviewFragment);
            aVarF.i(true, true);
            this.s = null;
        }
        Fragment fragment = this.t;
        if (fragment == null) {
            B1("please update your app version!");
            return;
        }
        a0 supportFragmentManager2 = getSupportFragmentManager();
        a aVarF2 = zk3.f(supportFragmentManager2, supportFragmentManager2);
        jh jhVar = this.q;
        if (jhVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        aVarF2.e(jhVar.b.getId(), fragment, null);
        aVarF2.i(true, true);
    }

    public final void L1() {
        RoomInfoPreloadModel roomInfoPreloadModel = this.p;
        if (roomInfoPreloadModel == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        if (!mxa.e(roomInfoPreloadModel.getViewType())) {
            u1(false);
            int i = LivePreviewFragment.v;
            Fragment fragmentU = lzb.U();
            a0 supportFragmentManager = getSupportFragmentManager();
            a aVarF = zk3.f(supportFragmentManager, supportFragmentManager);
            jh jhVar = this.q;
            if (jhVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            aVarF.e(jhVar.b.getId(), fragmentU, null);
            aVarF.i(true, true);
            this.s = fragmentU;
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            long uid = currentRoomInfo.getUid();
            RoomInfoPreloadModel roomInfoPreloadModel2 = this.p;
            if (roomInfoPreloadModel2 == null) {
                Intrinsics.h("_preloadModel");
                throw null;
            }
            if (uid != roomInfoPreloadModel2.getRoomUid() || currentRoomInfo.getRoomType() != 3) {
                currentRoomInfo = null;
            }
            if (currentRoomInfo != null) {
                u1(false);
                G1();
                return;
            }
        }
        P mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        RoomFramePresenter roomFramePresenter = (RoomFramePresenter) mvpPresenter;
        RoomInfoPreloadModel roomInfoPreloadModel3 = this.p;
        if (roomInfoPreloadModel3 == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        RoomFramePresenter.d(roomFramePresenter, roomInfoPreloadModel3, 6);
        u1(true);
        G1();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public final boolean blackStatusBar() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, defpackage.h66
    public final void dismissDialog() {
        super.dismissDialog();
        InputPwdDialogFragment inputPwdDialogFragment = this.u;
        if (inputPwdDialogFragment != null) {
            inputPwdDialogFragment.dismiss();
        }
    }

    @Override // defpackage.w66
    public final void e0(ImRoomInit imRoomInit) {
        if (this.v) {
            return;
        }
        this.v = true;
        dismissDialog();
        RoomInfo roomInfoF = ((RoomFramePresenter) getMvpPresenter()).f();
        if (roomInfoF != null) {
            if (this.t == null) {
                G1();
            }
            u1(false);
            BaseRoomDetailsFragment baseRoomDetailsFragment = this.t;
            if (baseRoomDetailsFragment != null) {
                BaseRoomDetailsFragment.d8(roomInfoF, baseRoomDetailsFragment);
            }
        }
    }

    @Override // defpackage.w66
    public final void k6() {
        InputPwdDialogFragment inputPwdDialogFragment = this.u;
        if (inputPwdDialogFragment != null && inputPwdDialogFragment.getDialog() != null) {
            InputPwdDialogFragment inputPwdDialogFragment2 = this.u;
            inputPwdDialogFragment2.getClass();
            Dialog dialog = inputPwdDialogFragment2.getDialog();
            dialog.getClass();
            if (dialog.isShowing()) {
                InputPwdDialogFragment inputPwdDialogFragment3 = this.u;
                if (inputPwdDialogFragment3 != null) {
                    inputPwdDialogFragment3.T6();
                    return;
                }
                return;
            }
        }
        InputPwdDialogFragment inputPwdDialogFragmentS6 = InputPwdDialogFragment.S6(getString(R.string.input_pwd), getString(R.string.ok), getString(R.string.cancel));
        this.u = inputPwdDialogFragmentS6;
        try {
            inputPwdDialogFragmentS6.show(getSupportFragmentManager(), dka.a.b(InputPwdDialogFragment.class).z());
            InputPwdDialogFragment inputPwdDialogFragment4 = this.u;
            if (inputPwdDialogFragment4 != null) {
                inputPwdDialogFragment4.U6(new cu8(this, 19));
            }
        } catch (Exception e) {
            wt6.E0(this.o, String.format("密码输入框弹出异常：%s", Arrays.copyOf(new Object[]{e.getMessage()}, 1)), 200, 701);
            finish();
        }
    }

    public final void o1() {
        a0 supportFragmentManager = getSupportFragmentManager();
        a aVarF = zk3.f(supportFragmentManager, supportFragmentManager);
        BaseRoomDetailsFragment baseRoomDetailsFragment = this.t;
        if (baseRoomDetailsFragment != null) {
            aVarF.n(baseRoomDetailsFragment);
        }
        LivePreviewFragment livePreviewFragment = this.s;
        if (livePreviewFragment != null) {
            aVarF.n(livePreviewFragment);
            this.s = null;
        }
        aVarF.i(true, true);
        this.s = null;
        this.t = null;
    }

    @Override // com.wooya.mobile.room.activity.Hilt_RoomFrameActivity, com.wooya.mobile.room.activity.BaseRoomFrameActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RoomInfoPreloadModel preloadModel = AvRoomDataManager.get().getPreloadModel();
        if (preloadModel != null && preloadModel.getViewType() == 2) {
            Explode explode = new Explode();
            explode.excludeTarget(R.id.iv_video_mask, true);
            explode.excludeTarget(R.id.iv_audio_mask, true);
            explode.excludeTarget(R.id.vap_room_bg, true);
            explode.excludeTarget(R.id.fl1, true);
            explode.excludeTarget(R.id.local_video_view, true);
            Fade fade = new Fade();
            fade.addTarget(R.id.iv_video_mask);
            fade.addTarget(R.id.iv_audio_mask);
            fade.addTarget(R.id.vap_room_bg);
            fade.addTarget(R.id.fl1);
            fade.addTarget(R.id.local_video_view);
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(explode);
            transitionSet.addTransition(fade);
            getWindow().setEnterTransition(transitionSet);
            getWindow().setAllowEnterTransitionOverlap(true);
        }
        jh jhVarInflate = jh.inflate(getLayoutInflater());
        jhVarInflate.getClass();
        this.q = jhVarInflate;
        setContentView((View) jhVarInflate.a());
        Window window = getWindow();
        if (window != null) {
            window.addFlags(RoomEvent.ROOM_EVENT_LEVEL_UP_BANNER);
        }
        if (bundle != null) {
            RoomInfoPreloadModel parcelable = bundle.getParcelable("preloadModel");
            if (parcelable != null) {
                this.p = parcelable;
                AvRoomDataManager.get().bindPreLoadModel(parcelable);
            } else if (AvRoomDataManager.get().getPreloadModel() == null) {
                finish();
                return;
            } else {
                RoomInfoPreloadModel preloadModel2 = AvRoomDataManager.get().getPreloadModel();
                preloadModel2.getClass();
                this.p = preloadModel2;
            }
        } else if (AvRoomDataManager.get().getPreloadModel() == null) {
            finish();
            return;
        } else {
            RoomInfoPreloadModel preloadModel3 = AvRoomDataManager.get().getPreloadModel();
            preloadModel3.getClass();
            this.p = preloadModel3;
        }
        RoomFramePresenter roomFramePresenter = (RoomFramePresenter) getMvpPresenter();
        RoomInfoPreloadModel roomInfoPreloadModel = this.p;
        if (roomInfoPreloadModel == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        this.r = roomFramePresenter.isMyself(roomInfoPreloadModel.getRoomUid());
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent(AppFlowBus.BUS_EVENT_ROOM_EVENT);
        CoroutineScopeExtKt.launchIo$default((np2) ih7VarA, (dp2) null, (Function2) new RoomFrameActivity$onCreate$.inlined.observeRoomEvent.1(-1L, (in2) null, this), 1, (Object) null);
        ((RoomFramePresenter) getMvpPresenter()).a(c.a(this));
        L1();
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        appGlobalVariable.setLocation(appGlobalVariable.getLOCATION_ROOM());
        appGlobalVariable.addUserTag(appGlobalVariable.getEVENT_TAG_BROADCAST());
        CoroutineScopeExtKt.launchIo$default((np2) c.a(this), (dp2) null, (Function2) new onCreate.4((in2) null), 1, (Object) null);
        getSupportFragmentManager().g0("LivePreviewFragment_RESULT", this, new vda(this, 8));
    }

    @Override // com.wooya.mobile.room.activity.Hilt_RoomFrameActivity, com.wooya.mobile.room.activity.BaseRoomFrameActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onDestroy() throws CompositeException, RuntimeException, IllegalArgumentException {
        this.w.remove();
        o1();
        GiftVoiceManager.releaseAndStop();
        jh jhVar = this.q;
        if (jhVar != null) {
            jhVar.b.removeAllViews();
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            currentRoomInfo.clearRoomRocket();
        }
        super.onDestroy();
        ActivityExtKt.removeActivityFromTransitionManager(this);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    @Override // androidx.activity.ComponentActivity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        Long lValueOf = currentRoomInfo != null ? Long.valueOf(currentRoomInfo.getUid()) : null;
        RoomInfoPreloadModel preloadModel = AvRoomDataManager.get().getPreloadModel();
        if (!Intrinsics.b(lValueOf, preloadModel != null ? Long.valueOf(preloadModel.getRoomUid()) : null) || this.t == null) {
            o1();
            if (AvRoomDataManager.get().getPreloadModel() == null) {
                return;
            }
            if (this.r) {
                RoomInfoPreloadModel preloadModel2 = AvRoomDataManager.get().getPreloadModel();
                if (preloadModel2 != null) {
                    RoomInfoPreloadModel roomInfoPreloadModel = this.p;
                    if (roomInfoPreloadModel == null) {
                        Intrinsics.h("_preloadModel");
                        throw null;
                    }
                    if (roomInfoPreloadModel.getRoomUid() == preloadModel2.getRoomUid()) {
                        RoomInfoPreloadModel preloadModel3 = AvRoomDataManager.get().getPreloadModel();
                        preloadModel3.getClass();
                        this.p = preloadModel3;
                    }
                }
            } else {
                RoomInfoPreloadModel preloadModel4 = AvRoomDataManager.get().getPreloadModel();
                preloadModel4.getClass();
                this.p = preloadModel4;
            }
            L1();
        }
    }

    @Override // com.wooya.mobile.room.activity.BaseRoomFrameActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity
    public final void onPause() {
        super.onPause();
        if (isDestroyed() || isFinishing()) {
            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
            appGlobalVariable.setLocation(appGlobalVariable.getLOCATION_NONE());
        }
    }

    public final void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        bundle.getClass();
        persistableBundle.getClass();
        RoomInfoPreloadModel roomInfoPreloadModel = this.p;
        if (roomInfoPreloadModel == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        bundle.putParcelable("preloadModel", roomInfoPreloadModel);
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    public final void s1(RoomEvent roomEvent) {
        if (isDestroyed() || isFinishing() || roomEvent == null) {
            return;
        }
        if (roomEvent.getEvent() == 0) {
            roomEvent = null;
        }
        if (roomEvent != null) {
            int event = roomEvent.getEvent();
            if (event != 1) {
                if (event == 33) {
                    o1();
                    ((RoomFramePresenter) getMvpPresenter()).e();
                    finish();
                    return;
                }
                if (event != 41) {
                    String str = this.o;
                    if (event != 83) {
                        if (event == 80) {
                            RoomInfoPreloadModel roomInfoPreloadModel = this.p;
                            if (roomInfoPreloadModel == null) {
                                Intrinsics.h("_preloadModel");
                                throw null;
                            }
                            boolean zE = mxa.e(roomInfoPreloadModel.getViewType());
                            RoomInfoPreloadModel roomInfoPreloadModel2 = this.p;
                            if (!zE) {
                                if (roomInfoPreloadModel2 != null) {
                                    wt6.Y(str, ric.b(roomInfoPreloadModel2.getViewType(), "processImReconnectLoginSuccess >> Im 重连成功 viewType : "), 200, 201, 701);
                                    return;
                                } else {
                                    Intrinsics.h("_preloadModel");
                                    throw null;
                                }
                            }
                            if (roomInfoPreloadModel2 == null) {
                                Intrinsics.h("_preloadModel");
                                throw null;
                            }
                            wt6.Y(str, ric.c(roomInfoPreloadModel2.getViewType(), "processImReconnectLoginSuccess >> Im 重连成功 viewType : ", " reEnterRoom"), 200, 201, 701);
                            RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
                            if (roomInfo != null) {
                                long uid = roomInfo.getUid();
                                RoomInfoPreloadModel roomInfoPreloadModel3 = this.p;
                                if (roomInfoPreloadModel3 == null) {
                                    Intrinsics.h("_preloadModel");
                                    throw null;
                                }
                                if (uid == roomInfoPreloadModel3.getRoomUid()) {
                                    return;
                                }
                            }
                            RoomFramePresenter roomFramePresenter = (RoomFramePresenter) getMvpPresenter();
                            RoomInfoPreloadModel roomInfoPreloadModel4 = this.p;
                            if (roomInfoPreloadModel4 != null) {
                                roomFramePresenter.l(roomInfoPreloadModel4);
                                return;
                            } else {
                                Intrinsics.h("_preloadModel");
                                throw null;
                            }
                        }
                        if (event != 81) {
                            return;
                        }
                    }
                    wt6.Y(str, ric.b(roomEvent.getEvent(), "processImReconnectLoginFail >> Im 重连失败 "), 200, 201, 701);
                    B1(null);
                    return;
                }
            }
            this.y = 0;
        }
    }

    public final void u1(boolean z2) {
        jh jhVar = this.q;
        if (jhVar != null) {
            CommonViewExtKt.visible(jhVar.c, z2);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.room.activity.Hilt_RoomFrameActivity, com.wooya.mobile.room.activity.BaseRoomFrameActivity, com.wooya.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
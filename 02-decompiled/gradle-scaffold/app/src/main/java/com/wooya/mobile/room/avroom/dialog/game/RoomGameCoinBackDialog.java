package com.wooya.mobile.room.avroom.dialog.game;

import com.wooya.mobile.R;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.game.GameCoinBackBean;
import com.tongdaxing.xchat_core.game.GameCoinBackGiftBean;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.LuckyPoundBannerInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.VoicePkInfoBean;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.avroom.dialog.game.RoomGameCoinBackDialog;
import com.wooya.mobile.room.avroom.dialog.game.adapter.RoomGameCoinBackGiftAdapter;
import com.wooya.mobile.room.gift.widget.GiftRoomSendButton;
import com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter;
import defpackage.dr5;
import defpackage.el3;
import defpackage.er5;
import defpackage.u66;
import defpackage.vda;
import defpackage.zxa;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@ev2(BaseRoomDetailPresenter.class)
public final class RoomGameCoinBackDialog extends BaseMvpDialogFragment<u66, BaseRoomDetailPresenter<u66>> implements u66 {
    public long i;
    public long j;
    public el3 k;
    public long o;
    public boolean p;
    public final ta7 l = kotlin.a.b(new zxa(this, 0));
    public final RoomGameCoinBackGiftAdapter m = new RoomGameCoinBackGiftAdapter();
    public int n = 1;
    public final ta7 q = kotlin.a.b(new zxa(this, 1));
    public final ta7 r = kotlin.a.a(LazyThreadSafetyMode.NONE, new zxa(this, 2));

    public final GameCoinBackBean U6() {
        return (GameCoinBackBean) this.l.getValue();
    }

    public final boolean V6() {
        VoicePkInfoBean audioPkInfo;
        BaseRoomDetailPresenter mvpPresenter;
        List listE = er5.e();
        List listD = er5.d();
        if (listE.isEmpty() && listD.isEmpty()) {
            SingleToastUtil.showToast(getString(R.string.room_gift_send_no_member_selected));
            return false;
        }
        this.o = System.currentTimeMillis();
        RoomGameCoinBackGiftAdapter roomGameCoinBackGiftAdapter = this.m;
        int i = roomGameCoinBackGiftAdapter.a;
        GameCoinBackGiftBean gameCoinBackGiftBean = (i < 0 || i >= roomGameCoinBackGiftAdapter.getData().size()) ? null : (GameCoinBackGiftBean) roomGameCoinBackGiftAdapter.getData().get(roomGameCoinBackGiftAdapter.a);
        if (gameCoinBackGiftBean == null) {
            return true;
        }
        if (!listE.isEmpty() && (mvpPresenter = getMvpPresenter()) != null) {
            mvpPresenter.w(gameCoinBackGiftBean.getGiftId(), listE, this.n, this.o, this.i, this.j, false, null);
        }
        if (listD.isEmpty() || (audioPkInfo = AvRoomDataManager.get().getAudioPkInfo()) == null) {
            return true;
        }
        IMChatRoomMember audioPkRoomUser = AvRoomDataManager.get().getAudioPkRoomUser();
        long longAccount = audioPkRoomUser != null ? audioPkRoomUser.getLongAccount() : 0L;
        BaseRoomDetailPresenter mvpPresenter2 = getMvpPresenter();
        if (mvpPresenter2 == null) {
            return true;
        }
        BaseRoomDetailPresenter.x(mvpPresenter2, audioPkInfo.getOtherRoomId(), longAccount, gameCoinBackGiftBean.getGiftId(), listD, this.n, this.o, this.i, this.j, null);
        return true;
    }

    @Override // defpackage.u66
    public final void Z4() {
        Window window;
        if (this.j == 1) {
            getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("RESULT_SEND_GIFT", Boolean.TRUE)}), "RoomGameCoinBackDialog_RESULT");
            el3 el3Var = this.k;
            if (el3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(el3Var.e);
            el3 el3Var2 = this.k;
            if (el3Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(el3Var2.f);
            el3 el3Var3 = this.k;
            if (el3Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(el3Var3.j);
            el3 el3Var4 = this.k;
            if (el3Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            el3Var4.h.J(1);
            el3 el3Var5 = this.k;
            if (el3Var5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(el3Var5.m);
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setDimAmount(0.0f);
            }
            ((ValueAnimator) this.q.getValue()).cancel();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // defpackage.u66
    public final void i0() {
        SingleToastUtil.showToast(R.string.gold_no_enough_recharge);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        el3 el3VarBind = el3.bind(layoutInflater.inflate(R.layout.dialog_game_coin_back, viewGroup, false));
        el3VarBind.getClass();
        this.k = el3VarBind;
        ConstraintLayout constraintLayout = el3VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onDestroyView() {
        BaseRoomDetailPresenter mvpPresenter;
        ta7 ta7Var = this.q;
        ((ValueAnimator) ta7Var.getValue()).cancel();
        ((ValueAnimator) ta7Var.getValue()).removeAllListeners();
        ((ValueAnimator) ta7Var.getValue()).removeAllUpdateListeners();
        if (this.p && (mvpPresenter = getMvpPresenter()) != null) {
            com.wooya.mobile.room.model.a aVarL = mvpPresenter.l();
            HttpRequestCallBack<Boolean> httpRequestCallBack = new HttpRequestCallBack<Boolean>() { // from class: com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter$chargePopBanTodayGamePop$1
                public final void onFailure(int i, String str) {
                    str.getClass();
                }

                public final void onSuccess(String str, Object obj) {
                    str.getClass();
                }
            };
            Map defaultParams = aVarL.getDefaultParams();
            defaultParams.put("type", LuckyPoundBannerInfo.DEFAULT_ROCKET_GRADE);
            aVarL.postRequest(UriProvider.chargePopBanTodayGamePop(), defaultParams, httpRequestCallBack);
        }
        getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("RESULT_SEND_GIFT", Boolean.FALSE)}), "RoomGameCoinBackDialog_RESULT");
        el3 el3Var = this.k;
        if (el3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        GiftRoomSendButton giftRoomSendButton = el3Var.h;
        CommonViewExtKt.setGone(giftRoomSendButton);
        dr5 dr5Var = giftRoomSendButton.e;
        if (dr5Var != null) {
            dr5Var.cancel();
        }
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        SparseArray sparseArray = AvRoomDataManager.get().mMicQueueMemberMap;
        sparseArray.getClass();
        SparseArray sparseArray2 = AvRoomDataManager.get().mPkMicQueueMemberMap;
        sparseArray2.getClass();
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        er5.g(sparseArray, sparseArray2, currentRoomInfo != null ? currentRoomInfo.getRoomId() : 0L);
        el3 el3Var = this.k;
        if (el3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(el3Var.b.a.f);
        el3 el3Var2 = this.k;
        if (el3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        el3Var2.b.I();
        el3 el3Var3 = this.k;
        if (el3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        el3Var3.i.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        vda vdaVar = new vda(this, 9);
        RoomGameCoinBackGiftAdapter roomGameCoinBackGiftAdapter = this.m;
        roomGameCoinBackGiftAdapter.setOnItemClickListener(vdaVar);
        el3 el3Var4 = this.k;
        if (el3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        el3Var4.i.setAdapter(roomGameCoinBackGiftAdapter);
        roomGameCoinBackGiftAdapter.setNewData(U6().getGiftItems());
        el3 el3Var5 = this.k;
        if (el3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        el3Var5.j.setText("+" + U6().getAddPrice());
        el3 el3Var6 = this.k;
        if (el3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        el3Var6.k.setText(String.valueOf(U6().getBagPrice()));
        el3 el3Var7 = this.k;
        if (el3Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        el3Var7.d.setOnClickListener(new View.OnClickListener() { // from class: cya
            public final void onClick(View view2) {
                RoomGameCoinBackDialog roomGameCoinBackDialog = this.a;
                tb4 tb4Var = (tb4) roomGameCoinBackDialog.r.getValue();
                el3 el3Var8 = roomGameCoinBackDialog.k;
                if (el3Var8 != null) {
                    tb4Var.j(el3Var8.d, 1, 0, 50, 10);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        el3 el3Var8 = this.k;
        if (el3Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        el3Var8.c.setOnClickListener(new View.OnClickListener() { // from class: dya
            public final void onClick(View view2) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.After_getting_gold_coins_through_the_game_click_to_send_gifts_v1621);
                RoomGameCoinBackDialog roomGameCoinBackDialog = this.a;
                roomGameCoinBackDialog.i = roomGameCoinBackDialog.n;
                roomGameCoinBackDialog.j = 1L;
                roomGameCoinBackDialog.V6();
            }
        });
        el3 el3Var9 = this.k;
        if (el3Var9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        el3Var9.h.setTimeOutCallBack(new zxa(this, 3));
        el3 el3Var10 = this.k;
        if (el3Var10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        el3Var10.h.setOnClickListener(new View.OnClickListener() { // from class: eya
            public final void onClick(View view2) {
                RoomGameCoinBackDialog roomGameCoinBackDialog = this.a;
                roomGameCoinBackDialog.i += (long) roomGameCoinBackDialog.n;
                roomGameCoinBackDialog.j++;
                if (roomGameCoinBackDialog.V6()) {
                    el3 el3Var11 = roomGameCoinBackDialog.k;
                    if (el3Var11 != null) {
                        el3Var11.h.J((int) roomGameCoinBackDialog.j);
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
            }
        });
        el3 el3Var11 = this.k;
        if (el3Var11 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        el3Var11.f.setOnClickListener(new View.OnClickListener() { // from class: fya
            public final void onClick(View view2) {
                RoomGameCoinBackDialog roomGameCoinBackDialog = this.a;
                el3 el3Var12 = roomGameCoinBackDialog.k;
                if (el3Var12 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setGone(el3Var12.f);
                roomGameCoinBackDialog.p = false;
            }
        });
        el3 el3Var12 = this.k;
        if (el3Var12 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        el3Var12.g.setOnClickListener(new View.OnClickListener() { // from class: gya
            public final void onClick(View view2) {
                RoomGameCoinBackDialog roomGameCoinBackDialog = this.a;
                el3 el3Var13 = roomGameCoinBackDialog.k;
                if (el3Var13 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(el3Var13.f);
                roomGameCoinBackDialog.p = true;
            }
        });
        el3 el3Var13 = this.k;
        if (el3Var13 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        el3Var13.m.setOnClickListener(new View.OnClickListener() { // from class: aya
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        ((ValueAnimator) this.q.getValue()).start();
    }
}
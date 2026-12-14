package com.wooya.mobile.room.dialog.packet;

import com.wooya.mobile.R;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.lucky.LuckyBagInfo;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.presenter.redpackage.IRedPackageView;
import com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment;
import com.wooya.mobile.room.dialog.packet.LuckyBagReceiveDialog;
import com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter;
import defpackage.ex7;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class LuckyBagReceiveDialog extends BaseCustomDialogFragment {
    public final WeakReferenceDelegate d = new WeakReferenceDelegate();
    public AppCompatTextView e;
    public AppCompatTextView f;
    public AppCompatTextView g;
    public AppCompatImageView h;
    public AppCompatImageView i;
    public LuckyBagInfo j;
    public ObjectAnimator k;
    public static final /* synthetic */ kx6[] m = {new MutablePropertyReference1Impl(LuckyBagReceiveDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/dialog/packet/LuckyBagReceiveDialogDelegate;", 0)};
    public static final qy8 l = new qy8(25);

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        if (this.j == null) {
            dismiss();
            return;
        }
        this.e = view.findViewById(R.id.tv_nick);
        this.f = view.findViewById(R.id.tv_gold);
        this.i = view.findViewById(R.id.iv_gold);
        this.g = view.findViewById(R.id.tv_open);
        this.h = view.findViewById(R.id.iv_close);
        view.findViewById(R.id.iv_lucky_bag);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        AppCompatTextView appCompatTextView = this.g;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: cx7
                public final void onClick(View view) {
                    LuckyBagReceiveDialog luckyBagReceiveDialog = this.a;
                    AppCompatImageView appCompatImageView = luckyBagReceiveDialog.i;
                    if (appCompatImageView != null) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatImageView, "rotationY", new float[]{0.0f, 720.0f});
                        luckyBagReceiveDialog.k = objectAnimatorOfFloat;
                        if (objectAnimatorOfFloat != null) {
                            objectAnimatorOfFloat.setRepeatCount(-1);
                            objectAnimatorOfFloat.setDuration(2500L);
                            objectAnimatorOfFloat.start();
                        }
                    }
                    AppCompatTextView appCompatTextView2 = luckyBagReceiveDialog.g;
                    if (appCompatTextView2 != null) {
                        appCompatTextView2.setEnabled(false);
                    }
                    ex7 ex7Var = (ex7) luckyBagReceiveDialog.d.getValue(luckyBagReceiveDialog, LuckyBagReceiveDialog.m[0]);
                    if (ex7Var != null) {
                        LuckyBagInfo luckyBagInfo = luckyBagReceiveDialog.j;
                        luckyBagInfo.getClass();
                        final BaseRoomDetailPresenter mvpPresenter = ((BaseRoomDetailsFragment) ex7Var).getMvpPresenter();
                        RoomInfo roomInfoI = mvpPresenter.i();
                        if (roomInfoI == null) {
                            return;
                        }
                        mia miaVar = mvpPresenter.i;
                        if (miaVar == null) {
                            miaVar = new mia();
                            mvpPresenter.i = miaVar;
                        }
                        long roomId = roomInfoI.getRoomId();
                        HttpRequestCallBack<Integer> httpRequestCallBack = new HttpRequestCallBack<Integer>() { // from class: com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter$grabRoomLuckyBag$1
                            public final void onFailure(int i, String str) {
                                str.getClass();
                                BaseRoomDetailPresenter baseRoomDetailPresenter = mvpPresenter;
                                if (baseRoomDetailPresenter.getMvpView() != null) {
                                    if (i == 10119) {
                                        h66 mvpView = baseRoomDetailPresenter.getMvpView();
                                        mvpView.getClass();
                                        ((IRedPackageView) mvpView).onGrabRoomLuckyBagResult(0);
                                    } else {
                                        if (i != 10121) {
                                            h66 mvpView2 = baseRoomDetailPresenter.getMvpView();
                                            mvpView2.getClass();
                                            mvpView2.toast(str);
                                            h66 mvpView3 = baseRoomDetailPresenter.getMvpView();
                                            mvpView3.getClass();
                                            ((IRedPackageView) mvpView3).onGrabRoomLuckyBagReset();
                                            return;
                                        }
                                        h66 mvpView4 = baseRoomDetailPresenter.getMvpView();
                                        mvpView4.getClass();
                                        mvpView4.toast(str);
                                        h66 mvpView5 = baseRoomDetailPresenter.getMvpView();
                                        mvpView5.getClass();
                                        ((IRedPackageView) mvpView5).onGrabRoomLuckyBagAlreadyReceived();
                                    }
                                }
                            }

                            public final void onSuccess(String str, Object obj) {
                                int iIntValue = ((Number) obj).intValue();
                                str.getClass();
                                BaseRoomDetailPresenter baseRoomDetailPresenter = mvpPresenter;
                                if (baseRoomDetailPresenter.getMvpView() != null) {
                                    h66 mvpView = baseRoomDetailPresenter.getMvpView();
                                    mvpView.getClass();
                                    ((IRedPackageView) mvpView).onGrabRoomLuckyBagResult(iIntValue);
                                }
                            }
                        };
                        Map defaultParams = miaVar.getDefaultParams();
                        defaultParams.put("roomId", String.valueOf(roomId));
                        defaultParams.put("luckyBagsId", String.valueOf(luckyBagInfo.getLuckyBagsId()));
                        miaVar.postRequest(UriProvider.grabRoomLuckyBag(), defaultParams, httpRequestCallBack);
                    }
                }
            });
        }
        AppCompatImageView appCompatImageView = this.h;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: dx7
                public final void onClick(View view) {
                    qy8 qy8Var = LuckyBagReceiveDialog.l;
                    this.a.dismiss();
                }
            });
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void dismiss() {
        super.dismiss();
        kx6[] kx6VarArr = m;
        ex7 ex7Var = (ex7) this.d.getValue(this, kx6VarArr[0]);
        if (ex7Var != null) {
            BaseRoomDetailsFragment baseRoomDetailsFragment = (BaseRoomDetailsFragment) ex7Var;
            LuckyBagReceiveDialog luckyBagReceiveDialog = baseRoomDetailsFragment.P;
            if (luckyBagReceiveDialog != null) {
                luckyBagReceiveDialog.d.setValue(luckyBagReceiveDialog, kx6VarArr[0], (Object) null);
                luckyBagReceiveDialog.dismiss();
            }
            baseRoomDetailsFragment.P = null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initArguments(Bundle bundle) {
        if (bundle != null) {
            this.j = (LuckyBagInfo) bundle.getParcelable("LUCKY_BAG_INFO");
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        LuckyBagInfo luckyBagInfo = this.j;
        if (luckyBagInfo != null) {
            AppCompatTextView appCompatTextView = this.e;
            if (appCompatTextView != null) {
                appCompatTextView.setText(luckyBagInfo.getNick());
            }
            AppCompatTextView appCompatTextView2 = this.f;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(String.valueOf(luckyBagInfo.getTotalGold()));
            }
        }
    }

    public final void onDestroyView() {
        ObjectAnimator objectAnimator = this.k;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.k = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_lucky_bag_receive;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-1, -1);
    }
}
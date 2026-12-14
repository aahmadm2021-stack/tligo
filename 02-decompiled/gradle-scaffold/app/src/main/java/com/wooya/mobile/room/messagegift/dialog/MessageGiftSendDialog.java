package com.wooya.mobile.room.messagegift.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.pay.IPayCore;
import com.tongdaxing.xchat_core.pay.IPayCoreClient;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.VoicePkInfoBean;
import com.tongdaxing.xchat_core.room.queue.bean.MicMemberInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.core.version.VersionsCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.gift.adapter.GiftAvatarAdapter;
import com.wooya.mobile.room.gift.widget.MessageGiftAvatarView;
import com.wooya.mobile.room.messagegift.dialog.MessageGiftSendDialog;
import com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.wooya.mobile.ui.wallet.activity.WalletActivity;
import defpackage.er5;
import defpackage.je8;
import defpackage.lm3;
import defpackage.tf0;
import defpackage.u66;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

@ev2(BaseRoomDetailPresenter.class)
public final class MessageGiftSendDialog extends BaseMvpDialogFragment<u66, BaseRoomDetailPresenter<u66>> implements u66 {
    public lm3 i;
    public boolean j;
    public long m;
    public final ta7 k = a.b(new je8(this, 0));
    public int l = 1;
    public final ArrayList n = y42.d(new Integer[]{1, 7, 17, 77, 177, 777, 1777});
    public final ta7 o = a.a(LazyThreadSafetyMode.NONE, new je8(this, 1));

    public final void U6() {
        int size = er5.d().size() + er5.e().size();
        lm3 lm3Var = this.i;
        if (lm3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        TextView textView = lm3Var.p;
        GiftInfo giftInfo = (GiftInfo) this.k.getValue();
        textView.setText(String.valueOf(Math.max(1, size) * (giftInfo != null ? giftInfo.getGoldPrice() : 0) * this.l));
    }

    @Override // defpackage.u66
    public final void Z4() {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // defpackage.u66
    public final void i() {
        pia.R(this, 6);
    }

    @Override // defpackage.u66
    public final void i0() {
        pia.R(this, 6);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        lm3 lm3VarInflate = lm3.inflate(layoutInflater);
        lm3VarInflate.getClass();
        this.i = lm3VarInflate;
        if (lm3VarInflate == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ConstraintLayout constraintLayout = lm3VarInflate.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (this.j) {
            getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("MessageGiftSendDialog_RESULT_TYPE", 1)}), "MessageGiftSendDialog_RESULT");
        } else {
            getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("MessageGiftSendDialog_RESULT_TYPE", 0)}), "MessageGiftSendDialog_RESULT");
        }
    }

    @co2(coreClientClass = IPayCoreClient.class)
    public final void onGetWalletInfo(WalletInfo walletInfo) {
        if (walletInfo != null) {
            lm3 lm3Var = this.i;
            if (lm3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DrawableTextView drawableTextView = lm3Var.m;
            Locale locale = Locale.US;
            String string = requireContext().getResources().getString(R.string.gold_num_text_mantissa_0);
            string.getClass();
            drawableTextView.setText(String.format(locale, string, Arrays.copyOf(new Object[]{Double.valueOf(walletInfo.goldNum)}, 1)));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        this.l = arguments != null ? arguments.getInt("count") : 1;
        Bundle arguments2 = getArguments();
        this.m = arguments2 != null ? arguments2.getLong("selectUid") : 0L;
        ta7 ta7Var = this.k;
        GiftInfo giftInfo = (GiftInfo) ta7Var.getValue();
        if (giftInfo != null) {
            lm3 lm3Var = this.i;
            if (lm3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            lm3Var.q.setText(String.valueOf(giftInfo.getGoldPrice()));
            lm3 lm3Var2 = this.i;
            if (lm3Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            lm3Var2.n.setText(String.valueOf(this.l));
            lm3 lm3Var3 = this.i;
            if (lm3Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.o(lm3Var3.h, giftInfo.getGiftUrl());
            lm3 lm3Var4 = this.i;
            if (lm3Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            TextView textView = lm3Var4.p;
            GiftInfo giftInfo2 = (GiftInfo) ta7Var.getValue();
            textView.setText(String.valueOf((giftInfo2 != null ? giftInfo2.getGoldPrice() : 0) * this.l));
        }
        lm3 lm3Var5 = this.i;
        if (lm3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lm3Var5.g.setOnClickListener(new View.OnClickListener() { // from class: me8
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        lm3 lm3Var6 = this.i;
        if (lm3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lm3Var6.k.setOnClickListener(new View.OnClickListener() { // from class: ne8
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        lm3 lm3Var7 = this.i;
        if (lm3Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lm3Var7.i.setOnClickListener(new View.OnClickListener() { // from class: oe8
            public final void onClick(View view2) {
                MessageGiftSendDialog messageGiftSendDialog = this.a;
                lm3 lm3Var8 = messageGiftSendDialog.i;
                if (lm3Var8 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                int visibility = lm3Var8.j.getVisibility();
                lm3 lm3Var9 = messageGiftSendDialog.i;
                if (visibility == 0) {
                    if (lm3Var9 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    lm3Var9.j.setVisibility(8);
                    lm3 lm3Var10 = messageGiftSendDialog.i;
                    if (lm3Var10 != null) {
                        lm3Var10.l.setVisibility(8);
                        return;
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
                if (lm3Var9 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                lm3Var9.j.setVisibility(0);
                lm3 lm3Var11 = messageGiftSendDialog.i;
                if (lm3Var11 != null) {
                    lm3Var11.l.setVisibility(0);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        SparseArray sparseArray = AvRoomDataManager.get().mMicQueueMemberMap;
        sparseArray.getClass();
        SparseArray sparseArray2 = AvRoomDataManager.get().mPkMicQueueMemberMap;
        sparseArray2.getClass();
        er5.g(sparseArray, sparseArray2, this.m);
        lm3 lm3Var8 = this.i;
        if (lm3Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        MessageGiftAvatarView messageGiftAvatarView = lm3Var8.b;
        x87 x87Var = messageGiftAvatarView.a;
        ArrayList arrayListC = er5.c();
        int i2 = 2;
        if (arrayListC.isEmpty()) {
            messageGiftAvatarView.setVisibility(8);
        } else {
            if (arrayListC.isEmpty()) {
                i = 0;
            } else {
                Iterator it = arrayListC.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((MicMemberInfo) it.next()).isSelect() && (i = i + 1) < 0) {
                        y42.m();
                        throw null;
                    }
                }
            }
            wt6.F("MessageGiftAvatarView", ric.b(i, "setupGiftAvatarView selectCount "), new long[]{701, 1001});
            messageGiftAvatarView.setVisibility(0);
            if (i > 0) {
                x87Var.b.setSelected(i == arrayListC.size());
                GiftAvatarAdapter giftAvatarAdapter = messageGiftAvatarView.b;
                if (giftAvatarAdapter != null) {
                    giftAvatarAdapter.b = i;
                }
                if (giftAvatarAdapter != null) {
                    giftAvatarAdapter.setNewData(arrayListC);
                }
            } else {
                x87Var.b.setSelected(false);
                MicMemberInfo micMemberInfo = er5.a;
                if (micMemberInfo != null) {
                    int iIndexOf = arrayListC.indexOf(micMemberInfo);
                    if (iIndexOf >= 0) {
                        GiftAvatarAdapter giftAvatarAdapter2 = messageGiftAvatarView.b;
                        if (giftAvatarAdapter2 != null) {
                            giftAvatarAdapter2.b = 1;
                        }
                        ((MicMemberInfo) arrayListC.get(iIndexOf)).setSelect(true);
                    } else {
                        wt6.F("GiftRvSelector", "init: default mic member info not in mic member info list", new long[]{701, 1001});
                    }
                } else {
                    ((MicMemberInfo) arrayListC.get(0)).setSelect(true);
                    GiftAvatarAdapter giftAvatarAdapter3 = messageGiftAvatarView.b;
                    if (giftAvatarAdapter3 != null) {
                        giftAvatarAdapter3.b = 1;
                    }
                }
                int size = arrayListC.size();
                AppCompatImageView appCompatImageView = x87Var.b;
                if (size == 1) {
                    appCompatImageView.setVisibility(8);
                } else {
                    appCompatImageView.setVisibility(0);
                }
                GiftAvatarAdapter giftAvatarAdapter4 = messageGiftAvatarView.b;
                if (giftAvatarAdapter4 != null) {
                    giftAvatarAdapter4.setNewData(arrayListC);
                }
            }
        }
        lm3 lm3Var9 = this.i;
        if (lm3Var9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lm3Var9.n.setOnClickListener(new View.OnClickListener() { // from class: pe8
            public final void onClick(View view2) {
                MessageGiftSendDialog messageGiftSendDialog = this.a;
                tb4 tb4Var = (tb4) messageGiftSendDialog.o.getValue();
                lm3 lm3Var10 = messageGiftSendDialog.i;
                if (lm3Var10 != null) {
                    tb4Var.i(1, lm3Var10.n);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        lm3 lm3Var10 = this.i;
        if (lm3Var10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lm3Var10.r.setOnClickListener(new View.OnClickListener() { // from class: qe8
            public final void onClick(View view2) {
                int i3 = WalletActivity.u;
                Context contextRequireContext = this.a.requireContext();
                contextRequireContext.getClass();
                hda.S(contextRequireContext);
            }
        });
        lm3 lm3Var11 = this.i;
        if (lm3Var11 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lm3Var11.d.addTextChangedListener(new tf0(this, 9));
        lm3 lm3Var12 = this.i;
        if (lm3Var12 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lm3Var12.c.setOnClickListener(new View.OnClickListener() { // from class: re8
            public final void onClick(View view2) {
                BaseRoomDetailPresenter mvpPresenter;
                MessageGiftSendDialog messageGiftSendDialog = this.a;
                lm3 lm3Var13 = messageGiftSendDialog.i;
                if (lm3Var13 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                String strValueOf = String.valueOf(lm3Var13.d.getText());
                if (TextUtils.isEmpty(strValueOf)) {
                    SingleToastUtil.showToast(R.string.content_can_not_empty);
                    return;
                }
                String sensitiveWordData = fo2.c(VersionsCore.class).getSensitiveWordData();
                if (StringUtils.isNotEmpty(sensitiveWordData)) {
                    sensitiveWordData.getClass();
                    if (new Regex(sensitiveWordData).matches(strValueOf)) {
                        SingleToastUtil.showToast(R.string.sensitive_word_data);
                        return;
                    }
                }
                GiftInfo giftInfo3 = (GiftInfo) messageGiftSendDialog.k.getValue();
                if (giftInfo3 == null) {
                    return;
                }
                List listE = er5.e();
                List listD = er5.d();
                if (listE.isEmpty() && listD.isEmpty()) {
                    if (messageGiftSendDialog.m > 0) {
                        Context context = messageGiftSendDialog.getContext();
                        SingleToastUtil.showToast(context != null ? context.getString(R.string.message_gift_send_tip6) : null);
                        return;
                    } else {
                        Context context2 = messageGiftSendDialog.getContext();
                        SingleToastUtil.showToast(context2 != null ? context2.getString(R.string.room_gift_send_no_member_selected) : null);
                        return;
                    }
                }
                jm3 dialogManager = messageGiftSendDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                if (!listE.isEmpty() && (mvpPresenter = messageGiftSendDialog.getMvpPresenter()) != null) {
                    int giftId = giftInfo3.getGiftId();
                    int i3 = messageGiftSendDialog.l;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    lm3 lm3Var14 = messageGiftSendDialog.i;
                    if (lm3Var14 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    mvpPresenter.w(giftId, listE, i3, jCurrentTimeMillis, 1L, 1L, false, String.valueOf(lm3Var14.d.getText()));
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_Send_message_write_interface_V1650);
                if (listD.isEmpty()) {
                    return;
                }
                VoicePkInfoBean audioPkInfo = AvRoomDataManager.get().getAudioPkInfo();
                if (audioPkInfo == null) {
                    SingleToastUtil.showShortToast(BasicConfig.INSTANCE.getStringFromId(R.string.send_gift_error));
                    return;
                }
                IMChatRoomMember audioPkRoomUser = AvRoomDataManager.get().getAudioPkRoomUser();
                long longAccount = audioPkRoomUser != null ? audioPkRoomUser.getLongAccount() : 0L;
                BaseRoomDetailPresenter mvpPresenter2 = messageGiftSendDialog.getMvpPresenter();
                if (mvpPresenter2 != null) {
                    long otherRoomId = audioPkInfo.getOtherRoomId();
                    int giftId2 = giftInfo3.getGiftId();
                    int i4 = messageGiftSendDialog.l;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    lm3 lm3Var15 = messageGiftSendDialog.i;
                    if (lm3Var15 != null) {
                        BaseRoomDetailPresenter.x(mvpPresenter2, otherRoomId, longAccount, giftId2, listD, i4, jCurrentTimeMillis2, 1L, 1L, String.valueOf(lm3Var15.d.getText()));
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
            }
        });
        lm3 lm3Var13 = this.i;
        if (lm3Var13 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lm3Var13.e.setOnClickListener(new View.OnClickListener() { // from class: se8
            public final void onClick(View view2) {
                MessageGiftSendDialog messageGiftSendDialog = this.a;
                messageGiftSendDialog.j = true;
                messageGiftSendDialog.dismiss();
            }
        });
        lm3 lm3Var14 = this.i;
        if (lm3Var14 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lm3Var14.b.setSelectUpdateCallBack(new je8(this, i2));
        lm3 lm3Var15 = this.i;
        if (lm3Var15 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lm3Var15.f.setOnClickListener(new View.OnClickListener() { // from class: ke8
            public final void onClick(View view2) {
                Window window;
                boe zneVar;
                MessageGiftSendDialog messageGiftSendDialog = this.a;
                Dialog dialog = messageGiftSendDialog.getDialog();
                if (dialog == null || (window = dialog.getWindow()) == null) {
                    return;
                }
                View currentFocus = window.getCurrentFocus();
                lm3 lm3Var16 = messageGiftSendDialog.i;
                if (lm3Var16 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                if (Intrinsics.b(currentFocus, lm3Var16.d)) {
                    e3c e3cVar = new e3c(currentFocus);
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 35) {
                        zneVar = new boe(window, e3cVar);
                    } else if (i3 >= 30) {
                        zneVar = new aoe(window, e3cVar);
                    } else {
                        zneVar = i3 >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
                    }
                    zneVar.v(8);
                    Object systemService = messageGiftSendDialog.requireContext().getSystemService("input_method");
                    InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
                    }
                }
                lm3 lm3Var17 = messageGiftSendDialog.i;
                if (lm3Var17 != null) {
                    lm3Var17.d.clearFocus();
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        fo2.c(IPayCore.class).getWalletInfo();
    }

    @co2(coreClientClass = IPayCoreClient.class)
    public final void onWalletInfoUpdate(WalletInfo walletInfo) {
        if (walletInfo != null) {
            lm3 lm3Var = this.i;
            if (lm3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DrawableTextView drawableTextView = lm3Var.m;
            Locale locale = Locale.US;
            String string = requireContext().getResources().getString(R.string.gold_num_text_mantissa_0);
            string.getClass();
            drawableTextView.setText(String.format(locale, string, Arrays.copyOf(new Object[]{Double.valueOf(walletInfo.goldNum)}, 1)));
        }
    }
}
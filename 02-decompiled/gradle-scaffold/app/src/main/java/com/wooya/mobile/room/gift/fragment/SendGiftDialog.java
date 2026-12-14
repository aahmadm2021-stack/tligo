package com.wooya.mobile.room.gift.fragment;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a0;
import androidx.recyclerview.widget.RecyclerView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.MessageBuilder;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tongdaxing.erban.libcommon.common.widget.BottomBarView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.blindbox.BlindBoxGiftItem;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.family.FamilyMemberBean;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.gift.IGiftCore;
import com.tongdaxing.xchat_core.gift.IMSendGiftBean;
import com.tongdaxing.xchat_core.im.attachment.nim.SendGiftAttachment;
import com.tongdaxing.xchat_core.room.queue.bean.MicMemberInfo;
import com.tongdaxing.xchat_core.rxnet.OkHttpManager;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseTransparentBottomSheetDialogFragment;
import com.wooya.mobile.room.gift.adapter.GiftFamilyAvatarAdapter;
import com.wooya.mobile.room.gift.dialog.CpGiftHelpDialog;
import com.wooya.mobile.room.gift.dialog.CpRelationGiftHelpDialog;
import com.wooya.mobile.room.gift.fragment.SendGiftDialog;
import com.wooya.mobile.room.gift.widget.GiftFamilyAvatarView;
import com.wooya.mobile.ui.wallet.activity.WalletActivity;
import defpackage.ar5;
import defpackage.iv0;
import defpackage.lk3;
import defpackage.tf0;
import defpackage.un3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor), Family / Club Hierarchy (Leader vs Admin vs Member), VIP / Noble / CP Couple / Paid Access
 * Self / Owner View Signals: currentUid, wallet, WalletActivity
 * Other-User / Visitor Signals: targetUid, SendGiftAttachment, SendGiftDialog, sendGiftDialog, sendGiftV4, SendGiftDialog_DATA, SendGiftDialog_RESULT
 * Domain Role Signals: FamilyMemberBean, familyMemberBean, CpRelationGiftHelpDialog, cpRelationGiftHelpDialog
 * Key Role Branches:
 *   - L647 [Self vs Other]: if (familyMemberBean == null || currentUid == familyMemberBean.getUid()) {
 *   - L650 [Family / Club Role]: if (familyMemberBean.getUid() == j3) {
 *   - L663 [Family / Club Role]: if (familyMemberBean.getUid() == j) {
 */

public final class SendGiftDialog extends BaseTransparentBottomSheetDialogFragment implements ar5 {
    public un3 c;
    public iv0 d;
    public final ta7 e;
    public final ta7 g;
    public final ta7 h;
    public final ta7 i;
    public final ta7 j;
    public long k;
    public final ArrayList f = new ArrayList();
    public final HashMap l = new HashMap();
    public final LinkedHashMap m = new LinkedHashMap();

    public SendGiftDialog() {
        final int i = 0;
        this.e = a.b(new Function0(this) { // from class: xjb
            public final /* synthetic */ SendGiftDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                SendGiftDialog sendGiftDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = sendGiftDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getParcelable("DynamicDetailBean");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = sendGiftDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isPrefecture") : false);
                    case 2:
                        Bundle arguments3 = sendGiftDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("showType", 1) : 1);
                    case 3:
                        Bundle arguments4 = sendGiftDialog.getArguments();
                        return Integer.valueOf(arguments4 != null ? arguments4.getInt("showGift", 0) : 0);
                    default:
                        Bundle arguments5 = sendGiftDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("familyTeamId", 0L) : 0L);
                }
            }
        });
        final int i2 = 1;
        this.g = a.b(new Function0(this) { // from class: xjb
            public final /* synthetic */ SendGiftDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                SendGiftDialog sendGiftDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = sendGiftDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getParcelable("DynamicDetailBean");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = sendGiftDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isPrefecture") : false);
                    case 2:
                        Bundle arguments3 = sendGiftDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("showType", 1) : 1);
                    case 3:
                        Bundle arguments4 = sendGiftDialog.getArguments();
                        return Integer.valueOf(arguments4 != null ? arguments4.getInt("showGift", 0) : 0);
                    default:
                        Bundle arguments5 = sendGiftDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("familyTeamId", 0L) : 0L);
                }
            }
        });
        final int i3 = 2;
        this.h = a.b(new Function0(this) { // from class: xjb
            public final /* synthetic */ SendGiftDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                SendGiftDialog sendGiftDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = sendGiftDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getParcelable("DynamicDetailBean");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = sendGiftDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isPrefecture") : false);
                    case 2:
                        Bundle arguments3 = sendGiftDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("showType", 1) : 1);
                    case 3:
                        Bundle arguments4 = sendGiftDialog.getArguments();
                        return Integer.valueOf(arguments4 != null ? arguments4.getInt("showGift", 0) : 0);
                    default:
                        Bundle arguments5 = sendGiftDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("familyTeamId", 0L) : 0L);
                }
            }
        });
        final int i4 = 3;
        this.i = a.b(new Function0(this) { // from class: xjb
            public final /* synthetic */ SendGiftDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                SendGiftDialog sendGiftDialog = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = sendGiftDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getParcelable("DynamicDetailBean");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = sendGiftDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isPrefecture") : false);
                    case 2:
                        Bundle arguments3 = sendGiftDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("showType", 1) : 1);
                    case 3:
                        Bundle arguments4 = sendGiftDialog.getArguments();
                        return Integer.valueOf(arguments4 != null ? arguments4.getInt("showGift", 0) : 0);
                    default:
                        Bundle arguments5 = sendGiftDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("familyTeamId", 0L) : 0L);
                }
            }
        });
        final int i5 = 4;
        this.j = a.b(new Function0(this) { // from class: xjb
            public final /* synthetic */ SendGiftDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i6 = i5;
                SendGiftDialog sendGiftDialog = this.b;
                switch (i6) {
                    case 0:
                        Bundle arguments = sendGiftDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getParcelable("DynamicDetailBean");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = sendGiftDialog.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isPrefecture") : false);
                    case 2:
                        Bundle arguments3 = sendGiftDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("showType", 1) : 1);
                    case 3:
                        Bundle arguments4 = sendGiftDialog.getArguments();
                        return Integer.valueOf(arguments4 != null ? arguments4.getInt("showGift", 0) : 0);
                    default:
                        Bundle arguments5 = sendGiftDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("familyTeamId", 0L) : 0L);
                }
            }
        });
    }

    @Override // defpackage.ar5
    public final void B1(int i, String str) {
        if (i == 13) {
            new CpGiftHelpDialog().show(getChildFragmentManager(), "CpGiftHelpDialog");
            return;
        }
        CpRelationGiftHelpDialog cpRelationGiftHelpDialog = new CpRelationGiftHelpDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("relation_type", i);
        bundle.putString("gift_name", str);
        cpRelationGiftHelpDialog.setArguments(bundle);
        cpRelationGiftHelpDialog.show(getChildFragmentManager(), "CpRelationGiftHelpDialog");
    }

    @Override // defpackage.ar5
    public final void C5(GiftInfo giftInfo, List list, int i, long j, long j2, long j3, int i2) {
        giftInfo.getClass();
        int iU6 = U6();
        if (iU6 == 1) {
            Long l = (Long) CollectionsKt.firstOrNull(list);
            if (l != null) {
                long jLongValue = l.longValue();
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamics_click_send_gifts_V1640);
                if (((Boolean) this.g.getValue()).booleanValue()) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.video_area_Send_gift_1690);
                }
                ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
                defaultParam.getClass();
                defaultParam.put("ticket", zk3.c(fo2.c(IAuthCore.class), defaultParam, "uid", IAuthCore.class).getTicket());
                defaultParam.put("giftId", String.valueOf(giftInfo.getGiftId()));
                defaultParam.put("giftNum", String.valueOf(i));
                defaultParam.put("targetUid", String.valueOf(jLongValue));
                DynamicDetailBean dynamicDetailBean = (DynamicDetailBean) this.e.getValue();
                defaultParam.put("dynamicId", String.valueOf(dynamicDetailBean != null ? dynamicDetailBean.getId() : 0L));
                defaultParam.put("type", "6");
                OkHttpManager.Companion.getInstance().doPostRequest(UriProvider.sendGiftV4(), defaultParam, new HttpRequestCallBack<GiftReceiveInfo>() { // from class: com.wooya.mobile.room.gift.fragment.SendGiftDialog$sendDynamicGift$1
                    public final void onFailure(int i3, String str) {
                        this.a.V6(i3, str);
                    }

                    public final void onSuccess(String str, Object obj) {
                        GiftReceiveInfo giftReceiveInfo = (GiftReceiveInfo) obj;
                        SendGiftDialog sendGiftDialog = this.a;
                        ta7 ta7Var = sendGiftDialog.e;
                        if (!sendGiftDialog.isAdded() || giftReceiveInfo == null) {
                            return;
                        }
                        giftReceiveInfo.setApiRequest(true);
                        LinkedHashMap linkedHashMap = com.wooya.mobile.ui.dynamic.utils.a.a;
                        DynamicDetailBean dynamicDetailBean2 = (DynamicDetailBean) ta7Var.getValue();
                        com.wooya.mobile.ui.dynamic.utils.a.k(dynamicDetailBean2 != null ? dynamicDetailBean2.getId() : 0L);
                        sendGiftDialog.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("SendGiftDialog_DATA", giftReceiveInfo)}), "SendGiftDialog_RESULT");
                        AppViewModel appViewModel = AppViewModel.Companion.get();
                        DynamicDetailBean dynamicDetailBean3 = (DynamicDetailBean) ta7Var.getValue();
                        appViewModel.insertDynamicGift(dynamicDetailBean3 != null ? dynamicDetailBean3.getId() : 0L, giftReceiveInfo);
                        sendGiftDialog.dismissAllowingStateLoss();
                    }
                });
                return;
            }
            return;
        }
        if (iU6 == 2) {
            Long l2 = (Long) CollectionsKt.firstOrNull(list);
            if (l2 != null) {
                long jLongValue2 = l2.longValue();
                W6(j2);
                FirebaseStatisticManager.onFirebaseEvent(((Number) this.i.getValue()).intValue() > 0 ? FirebaseEventId.Click_rebate_send_gift_1740 : FirebaseEventId.private_message_send_gifts_send_1660);
                ArrayMap defaultParam2 = CommonParamUtil.getDefaultParam();
                defaultParam2.getClass();
                defaultParam2.put("ticket", zk3.c(fo2.c(IAuthCore.class), defaultParam2, "uid", IAuthCore.class).getTicket());
                defaultParam2.put("giftId", String.valueOf(giftInfo.getGiftId()));
                defaultParam2.put("giftNum", String.valueOf(i));
                defaultParam2.put("targetUid", String.valueOf(jLongValue2));
                defaultParam2.put("comboCount", String.valueOf(j2));
                defaultParam2.put("comboFrequencyCount", String.valueOf(j3));
                defaultParam2.put("comboId", String.valueOf(j));
                defaultParam2.put("type", "2");
                OkHttpManager.Companion.getInstance().doPostRequest(UriProvider.sendGiftV4(), defaultParam2, new HttpRequestCallBack<GiftReceiveInfo>() { // from class: com.wooya.mobile.room.gift.fragment.SendGiftDialog$sendP2PGift$1
                    public final void onFailure(int i3, String str) {
                        this.a.V6(i3, str);
                    }

                    public final void onSuccess(String str, Object obj) {
                        GiftReceiveInfo giftReceiveInfo = (GiftReceiveInfo) obj;
                        SendGiftDialog sendGiftDialog = this.a;
                        if (!sendGiftDialog.isAdded() || giftReceiveInfo == null) {
                            return;
                        }
                        giftReceiveInfo.setApiRequest(true);
                        sendGiftDialog.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("SendGiftDialog_DATA", giftReceiveInfo)}), "SendGiftDialog_RESULT");
                        if (!giftReceiveInfo.isBlindBoxGiftFlag()) {
                            GiftInfo giftInfo2 = giftReceiveInfo.getGiftInfo();
                            if (giftInfo2 != null) {
                                sendGiftDialog.X6(giftInfo2.getGiftId(), giftInfo2, giftReceiveInfo.getGiftNum());
                                return;
                            }
                            return;
                        }
                        List<BlindBoxGiftItem> blindBoxDrawList = giftReceiveInfo.getBlindBoxDrawList();
                        if (blindBoxDrawList != null) {
                            for (BlindBoxGiftItem blindBoxGiftItem : blindBoxDrawList) {
                                GiftInfo giftInfo3 = new GiftInfo();
                                giftInfo3.setGiftId(giftReceiveInfo.getGiftId());
                                giftInfo3.setGiftName(blindBoxGiftItem.getGiftName());
                                giftInfo3.setGiftUrl(blindBoxGiftItem.getGiftUrl());
                                giftInfo3.setGoldPrice(blindBoxGiftItem.getGoldNum());
                                giftInfo3.setGiftType(14);
                                giftInfo3.setGiftNum(blindBoxGiftItem.getGiftNum());
                                sendGiftDialog.X6(blindBoxGiftItem.getGiftId(), giftInfo3, giftInfo3.getGiftNum());
                            }
                        }
                    }
                });
                return;
            }
            return;
        }
        if (iU6 == 3 && !list.isEmpty()) {
            W6(j2);
            ArrayMap defaultParam3 = CommonParamUtil.getDefaultParam();
            defaultParam3.getClass();
            defaultParam3.put("ticket", zk3.c(fo2.c(IAuthCore.class), defaultParam3, "uid", IAuthCore.class).getTicket());
            defaultParam3.put("giftId", String.valueOf(giftInfo.getGiftId()));
            defaultParam3.put("giftNum", String.valueOf(i));
            defaultParam3.put("familyTeamId", String.valueOf(((Number) this.j.getValue()).longValue()));
            if (list.size() == 1) {
                defaultParam3.put("targetUid", String.valueOf(((Number) list.get(0)).longValue()));
            } else {
                defaultParam3.put("targetUids", CollectionsKt.R(list, ",", (String) null, (String) null, (Function1) null, 62));
            }
            defaultParam3.put("type", "7");
            defaultParam3.put("comboCount", String.valueOf(j2));
            defaultParam3.put("comboFrequencyCount", String.valueOf(j3));
            defaultParam3.put("comboId", String.valueOf(j));
            OkHttpManager.Companion.getInstance().doPostRequest(list.size() == 1 ? UriProvider.sendGiftV4() : UriProvider.sendGiftToFamily(), defaultParam3, new HttpRequestCallBack<GiftReceiveInfo>() { // from class: com.wooya.mobile.room.gift.fragment.SendGiftDialog$sendTeamGift$1
                public final void onFailure(int i3, String str) {
                    this.a.V6(i3, str);
                }

                public final void onSuccess(String str, Object obj) {
                    GiftReceiveInfo giftReceiveInfo = (GiftReceiveInfo) obj;
                    SendGiftDialog sendGiftDialog = this.a;
                    if (!sendGiftDialog.isAdded() || giftReceiveInfo == null) {
                        return;
                    }
                    giftReceiveInfo.setApiRequest(true);
                    sendGiftDialog.l.put(Long.valueOf(giftReceiveInfo.getComboId()), Long.valueOf(giftReceiveInfo.getComboCount()));
                    sendGiftDialog.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("SendGiftDialog_DATA", giftReceiveInfo)}), "SendGiftDialog_RESULT");
                }
            });
        }
    }

    public final int U6() {
        return ((Number) this.h.getValue()).intValue();
    }

    public final void V6(int i, String str) {
        if (isAdded()) {
            if (i == 2103) {
                pia.R(this, 6);
            }
            SingleToastUtil.showToast(str);
        }
    }

    public final void W6(long j) {
        Dialog dialog;
        Window window;
        un3 un3Var = this.c;
        if (un3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        un3Var.b.setComboCount((int) tda.e(j, 0L, 2147483647L));
        if (U6() == 1 || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setDimAmount(0.0f);
    }

    public final void X6(int i, GiftInfo giftInfo, int i2) {
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.m;
        IMMessage iMMessageCreateCustomMessage = (IMMessage) linkedHashMap.get(numValueOf);
        if (iMMessageCreateCustomMessage == null) {
            iMMessageCreateCustomMessage = MessageBuilder.createCustomMessage(String.valueOf(this.k), SessionTypeEnum.P2P, (MsgAttachment) null);
            linkedHashMap.put(Integer.valueOf(i), iMMessageCreateCustomMessage);
        }
        MsgAttachment attachment = iMMessageCreateCustomMessage.getAttachment();
        SendGiftAttachment sendGiftAttachment = attachment instanceof SendGiftAttachment ? (SendGiftAttachment) attachment : null;
        if (sendGiftAttachment == null) {
            sendGiftAttachment = new SendGiftAttachment(163, 1);
        }
        IMSendGiftBean chatGift = sendGiftAttachment.getChatGift();
        if (chatGift == null) {
            chatGift = new IMSendGiftBean();
        }
        chatGift.setGiftName(giftInfo.getGiftName());
        chatGift.setGiftUrl(giftInfo.getGiftUrl());
        chatGift.setGiftNum(chatGift.getGiftNum() + ((long) i2));
        chatGift.setGoldPrice(giftInfo.getGoldPrice());
        chatGift.setGiftType(giftInfo.getGiftType());
        chatGift.setGiftId(giftInfo.getGiftId());
        sendGiftAttachment.setChatGift(chatGift);
        p40 p40Var = new p40(0);
        p40Var.put("giftUrl", giftInfo.getGiftUrl());
        p40Var.put("giftNum", Long.valueOf(chatGift.getGiftNum()));
        p40Var.put("giftName", giftInfo.getGiftName());
        p40Var.put("goldPrice", Integer.valueOf(giftInfo.getGoldPrice()));
        p40Var.put("giftType", Integer.valueOf(giftInfo.getGiftType()));
        p40Var.put("giftId", Integer.valueOf(giftInfo.getGiftId()));
        iMMessageCreateCustomMessage.setDirect(MsgDirectionEnum.Out);
        iMMessageCreateCustomMessage.setAttachment(sendGiftAttachment);
        iMMessageCreateCustomMessage.setLocalExtension(p40Var);
        getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("SendGiftDialog_DATA", iMMessageCreateCustomMessage)}), "SendGiftDialog_RESULT_IM");
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = un3.n;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        un3 un3Var = (un3) hbe.inflateInternal(layoutInflater, R.layout.dialog_send_gift, viewGroup, false, (Object) null);
        un3Var.getClass();
        this.c = un3Var;
        if (un3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        View root = un3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onDestroyView() {
        un3 un3Var = this.c;
        if (un3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        un3Var.b.e();
        iv0 iv0Var = this.d;
        if (iv0Var != null) {
            iv0Var.set_delegate(null);
            iv0Var.d.E.setAdapter((RecyclerView.Adapter) null);
            iv0Var.z = null;
            iv0Var.A = null;
        }
        this.d = null;
        int iU6 = U6();
        if (iU6 == 2) {
            Iterator it = this.m.values().iterator();
            while (it.hasNext()) {
                ((MsgService) NIMClient.getService(MsgService.class)).sendMessage((IMMessage) it.next(), false);
            }
        } else if (iU6 == 3) {
            HashMap map = this.l;
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    long jLongValue = ((Number) entry.getKey()).longValue();
                    long jLongValue2 = ((Number) entry.getValue()).longValue();
                    ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
                    defaultParam.getClass();
                    defaultParam.put("ticket", zk3.c(fo2.c(IAuthCore.class), defaultParam, "uid", IAuthCore.class).getTicket());
                    defaultParam.put("comboNum", String.valueOf(jLongValue2));
                    defaultParam.put("comboId", String.valueOf(jLongValue));
                    OkHttpManager.Companion.getInstance().doPostRequest(UriProvider.familyUpdateFamilyGiftMsg(), defaultParam, new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.gift.fragment.SendGiftDialog$updateTeamGiftCount$1
                        public final void onFailure(int i, String str) {
                        }

                        public final void onSuccess(String str, Object obj) {
                        }
                    });
                }
                map.clear();
            }
        }
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        Throwable th;
        boolean z;
        long j;
        ArrayList parcelableArrayList;
        view.getClass();
        super.onViewCreated(view, bundle);
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Pull_up_the_gift_bar_1810);
        Bundle arguments = getArguments();
        ArrayList<FamilyMemberBean> arrayList = this.f;
        if (arguments != null && (parcelableArrayList = arguments.getParcelableArrayList("members")) != null) {
            arrayList.addAll(parcelableArrayList);
        }
        ta7 ta7Var = this.e;
        DynamicDetailBean dynamicDetailBean = (DynamicDetailBean) ta7Var.getValue();
        if (dynamicDetailBean != null) {
            this.k = dynamicDetailBean.getUid();
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            long j2 = arguments2.getLong("uid", 0L);
            Number numberValueOf = Long.valueOf(j2);
            if (j2 == 0 || U6() == 3) {
                numberValueOf = null;
            }
            if (numberValueOf != null) {
                this.k = numberValueOf.longValue();
            }
        }
        int iU6 = U6();
        if (iU6 == 1) {
            th = null;
            DynamicDetailBean dynamicDetailBean2 = (DynamicDetailBean) ta7Var.getValue();
            if (dynamicDetailBean2 != null) {
                un3 un3Var = this.c;
                if (un3Var == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(un3Var.c);
                un3 un3Var2 = this.c;
                if (un3Var2 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                com.tongdaxing.erban.libcommon.glide.a.g(un3Var2.g, dynamicDetailBean2.getAvatar(), true, 0, 4);
                un3 un3Var3 = this.c;
                if (un3Var3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                un3Var3.m.setText(getString(R.string.dynamic_send_gift_tip, new Object[]{dynamicDetailBean2.getNick()}));
                un3 un3Var4 = this.c;
                if (un3Var4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                un3Var4.l.setText(dynamicDetailBean2.getNick());
                un3 un3Var5 = this.c;
                if (un3Var5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                ImgExtKt.loadNationalFlag(un3Var5.h, dynamicDetailBean2.getCountry());
                un3 un3Var6 = this.c;
                if (un3Var6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                un3Var6.i.setImageResource(dynamicDetailBean2.getGender() == 1 ? R.mipmap.ic_user_info_gender_male : R.mipmap.ic_user_info_gender_female);
                un3 un3Var7 = this.c;
                if (un3Var7 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.visible(un3Var7.i, dynamicDetailBean2.getGender() != 0);
            }
        } else if (iU6 != 3) {
            th = null;
        } else {
            un3 un3Var8 = this.c;
            if (un3Var8 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(un3Var8.e);
            un3 un3Var9 = this.c;
            if (un3Var9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(un3Var9.a);
            Bundle arguments3 = getArguments();
            long j3 = arguments3 != null ? arguments3.getLong("uid", 0L) : 0L;
            un3 un3Var10 = this.c;
            if (un3Var10 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            GiftFamilyAvatarView giftFamilyAvatarView = un3Var10.a;
            j87 j87Var = giftFamilyAvatarView.a;
            ArrayList arrayList2 = giftFamilyAvatarView.e;
            if (arrayList != null) {
                long currentUid = fo2.c(IAuthCore.class).getCurrentUid();
                arrayList2.clear();
                z = false;
                for (FamilyMemberBean familyMemberBean : arrayList) {
                    if (familyMemberBean == null || currentUid == familyMemberBean.getUid()) { // [ROLE: Self vs Other]
                        j = j3;
                    } else {
                        if (familyMemberBean.getUid() == j3) { // [ROLE: Family / Club Role]
                            z = true;
                        }
                        MicMemberInfo micMemberInfo = new MicMemberInfo();
                        j = j3;
                        micMemberInfo.setUid(familyMemberBean.getUid());
                        micMemberInfo.setAvatar(familyMemberBean.getAvatar());
                        micMemberInfo.setNick(familyMemberBean.getNick());
                        micMemberInfo.setErbanNo(familyMemberBean.getErbanNo());
                        micMemberInfo.setOnLine(familyMemberBean.getOnlineStatus() == 1);
                        micMemberInfo.setSelect(familyMemberBean.getUid() == j);
                        micMemberInfo.setRoomOwner(familyMemberBean.getRoleStatus() == 1);
                        micMemberInfo.setTime(familyMemberBean.getJoinTime());
                        if (familyMemberBean.getUid() == j) { // [ROLE: Family / Club Role]
                            micMemberInfo.setSelectTime(System.currentTimeMillis());
                        }
                        arrayList2.add(micMemberInfo);
                    }
                    j3 = j;
                }
                th = null;
                giftFamilyAvatarView.K();
            } else {
                th = null;
                z = false;
            }
            giftFamilyAvatarView.setVisibility(0);
            giftFamilyAvatarView.d = false;
            AppCompatImageView appCompatImageView = j87Var.e;
            Group group = j87Var.b;
            appCompatImageView.setImageResource(R.mipmap.ic_room_gift_select_all2);
            int i = 11;
            if (arrayList2.isEmpty()) {
                group.setVisibility(8);
                CommonViewExtKt.setGone(giftFamilyAvatarView);
            } else {
                if (!z) {
                    ((MicMemberInfo) arrayList2.get(0)).setSelect(true);
                }
                giftFamilyAvatarView.K();
                GiftFamilyAvatarAdapter giftFamilyAvatarAdapter = giftFamilyAvatarView.b;
                if (giftFamilyAvatarAdapter != null) {
                    giftFamilyAvatarAdapter.b = 1;
                }
                if (arrayList2.size() == 1) {
                    group.setVisibility(8);
                } else {
                    group.setVisibility(0);
                }
                GiftFamilyAvatarAdapter giftFamilyAvatarAdapter2 = giftFamilyAvatarView.b;
                if (giftFamilyAvatarAdapter2 != null) {
                    giftFamilyAvatarAdapter2.setNewData(arrayList2);
                }
                if (giftFamilyAvatarView.g) {
                    j87Var.a.post(new bm4(giftFamilyAvatarView, 11));
                }
                CommonViewExtKt.setVisible(giftFamilyAvatarView);
            }
            giftFamilyAvatarView.g = true;
            un3 un3Var11 = this.c;
            if (un3Var11 == null) {
                Intrinsics.h("binding");
                throw th;
            }
            EditText editText = un3Var11.d;
            editText.getClass();
            editText.addTextChangedListener(new tf0(this, i));
            un3 un3Var12 = this.c;
            if (un3Var12 == null) {
                Intrinsics.h("binding");
                throw th;
            }
            un3Var12.j.setOnClickListener(new View.OnClickListener() { // from class: yjb
                public final void onClick(View view2) {
                    SendGiftDialog sendGiftDialog = this.a;
                    un3 un3Var13 = sendGiftDialog.c;
                    if (un3Var13 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    un3Var13.d.setText(UiStateKt.toastDefault);
                    un3 un3Var14 = sendGiftDialog.c;
                    if (un3Var14 != null) {
                        un3Var14.a.J(UiStateKt.toastDefault);
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
            });
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        iv0 iv0Var = new iv0(contextRequireContext, null, getChildFragmentManager(), getViewLifecycleOwner().getLifecycle(), U6(), 6);
        iv0Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        iv0Var.set_delegate(this);
        un3 un3Var13 = this.c;
        if (un3Var13 == null) {
            Intrinsics.h("binding");
            throw th;
        }
        iv0Var.setTopContentView(un3Var13.k);
        un3 un3Var14 = this.c;
        if (un3Var14 == null) {
            Intrinsics.h("binding");
            throw th;
        }
        un3Var14.f.addView(iv0Var);
        this.d = iv0Var;
        long j4 = this.k;
        int iIntValue = ((Number) this.i.getValue()).intValue();
        SendGiftDialog$setupGiftPagerSelector$1 sendGiftDialog$setupGiftPagerSelector$1 = new SendGiftDialog$setupGiftPagerSelector$1(this);
        un3 un3Var15 = this.c;
        if (un3Var15 == null) {
            Intrinsics.h("binding");
            throw th;
        }
        GiftFamilyAvatarView giftFamilyAvatarView2 = un3Var15.a;
        giftFamilyAvatarView2.getClass();
        SendGiftDialog$setupGiftPagerSelector$2 sendGiftDialog$setupGiftPagerSelector$2 = new SendGiftDialog$setupGiftPagerSelector$2(giftFamilyAvatarView2);
        iv0Var.y = j4;
        iv0Var.z = sendGiftDialog$setupGiftPagerSelector$1;
        iv0Var.A = sendGiftDialog$setupGiftPagerSelector$2;
        lk3 lk3Var = iv0Var.d;
        BottomBarView bottomBarView = lk3Var.b;
        DrawableTextView drawableTextView = lk3Var.c;
        CommonViewExtKt.setGone(bottomBarView);
        DrawableTextView drawableTextView2 = lk3Var.x;
        Throwable layoutParams = drawableTextView2.getLayoutParams();
        Throwable th2 = layoutParams instanceof kj2 ? (kj2) layoutParams : th;
        if (th2 != null) {
            ((kj2) th2).k = -1;
            ((kj2) th2).l = 0;
            drawableTextView2.setLayoutParams(th2);
        }
        Throwable layoutParams2 = drawableTextView.getLayoutParams();
        Throwable th3 = layoutParams2 instanceof kj2 ? (kj2) layoutParams2 : th;
        if (th3 != null) {
            ((kj2) th3).k = -1;
            ((kj2) th3).l = 0;
            drawableTextView.setLayoutParams(th3);
        }
        if (iIntValue > 0) {
            iv0Var.setSelectGift(iIntValue);
        }
        iv0Var.O();
        iv0Var.T();
        fo2.c(IGiftCore.class).requestPackageGiftList();
        iv0Var.J(true, false);
    }

    public final void show(a0 a0Var, String str) {
        a0Var.getClass();
        if (a0Var.Q()) {
            return;
        }
        try {
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(a0Var);
            ((kg5) aVar).p = true;
            aVar.d(0, this, str, 1);
            aVar.i(true, true);
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.ar5
    public final void w6() {
        int i = WalletActivity.u;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        hda.S(contextRequireContext);
    }
}
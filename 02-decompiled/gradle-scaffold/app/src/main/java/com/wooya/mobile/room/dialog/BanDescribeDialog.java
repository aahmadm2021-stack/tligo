package com.wooya.mobile.room.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBinderMapperImpl;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.auth.AccountBanInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.dialog.BanDescribeDialog;
import com.wooya.mobile.room.dialog.BanInputApplyDialog;
import defpackage.vj3;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;

public final class BanDescribeDialog extends BaseCustomDialogFragment {
    public AccountBanInfo d;
    public vj3 e;
    public final int[] f = {R.string.one_click_ban_all, R.string.ban_id, R.string.ban_device, R.string.ban_ip};
    public final HashMap g = b.e(new Pair[]{new Pair(0, R.string.ban_item_other), new Pair(1, R.string.report_rule_political), new Pair(2, R.string.ban_item_sexual), new Pair(3, R.string.report_rule_attack), new Pair(4, R.string.ban_item_black), new Pair(100, R.string.contact_customer_service)});
    public boolean h;

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        vj3 vj3Var = this.e;
        if (vj3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        vj3Var.g.setOnClickListener(new View.OnClickListener() { // from class: os0
            public final void onClick(View view) {
                BanDescribeDialog banDescribeDialog = this.a;
                AccountBanInfo accountBanInfo = banDescribeDialog.d;
                if (accountBanInfo == null) {
                    Intrinsics.h("accountBanInfo");
                    throw null;
                }
                if (accountBanInfo.getAppealStatus() != 0) {
                    AccountBanInfo accountBanInfo2 = banDescribeDialog.d;
                    if (accountBanInfo2 == null) {
                        Intrinsics.h("accountBanInfo");
                        throw null;
                    }
                    if (accountBanInfo2.getAppealStatus() != -1) {
                        return;
                    }
                }
                AccountBanInfo accountBanInfo3 = banDescribeDialog.d;
                if (accountBanInfo3 == null) {
                    Intrinsics.h("accountBanInfo");
                    throw null;
                }
                Bundle bundleC = z6d.c("uidToken", accountBanInfo3.getUidToken());
                BanInputApplyDialog banInputApplyDialog = new BanInputApplyDialog();
                banInputApplyDialog.setArguments(bundleC);
                banInputApplyDialog.show(banDescribeDialog.getParentFragmentManager(), "BanInputApplyDialog");
                banDescribeDialog.dismiss();
            }
        });
        vj3 vj3Var2 = this.e;
        if (vj3Var2 != null) {
            vj3Var2.a.setOnClickListener(new View.OnClickListener() { // from class: ps0
                public final void onClick(View view) {
                    this.a.dismiss();
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initArguments(Bundle bundle) {
        AccountBanInfo accountBanInfo = bundle != null ? (AccountBanInfo) bundle.getParcelable("BAN_DESCRIBE_INFO") : null;
        accountBanInfo.getClass();
        this.d = accountBanInfo;
        this.h = bundle != null ? bundle.getBoolean("hasBan") : false;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        String stringFromId;
        vj3 vj3Var = this.e;
        if (vj3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = vj3Var.c;
        DrawableTextView drawableTextView = vj3Var.g;
        if (this.h) {
            vj3Var.b.setText(R.string.user_has_ban);
            CommonViewExtKt.setGone(appCompatTextView);
        }
        int[] iArr = this.f;
        int length = iArr.length;
        AccountBanInfo accountBanInfo = this.d;
        if (accountBanInfo == null) {
            Intrinsics.h("accountBanInfo");
            throw null;
        }
        int banType = accountBanInfo.getBanType();
        String stringFromId2 = UiStateKt.toastDefault;
        if (length > banType) {
            BasicConfig basicConfig = BasicConfig.INSTANCE;
            AccountBanInfo accountBanInfo2 = this.d;
            if (accountBanInfo2 == null) {
                Intrinsics.h("accountBanInfo");
                throw null;
            }
            stringFromId = basicConfig.getStringFromId(iArr[accountBanInfo2.getBanType()]);
        } else {
            stringFromId = UiStateKt.toastDefault;
        }
        AppCompatTextView appCompatTextView2 = vj3Var.f;
        BasicConfig basicConfig2 = BasicConfig.INSTANCE;
        appCompatTextView2.setText(String.format(ric.g(basicConfig2.getStringFromId(R.string.ban_type), "：%s"), Arrays.copyOf(new Object[]{stringFromId}, 1)));
        AccountBanInfo accountBanInfo3 = this.d;
        if (accountBanInfo3 == null) {
            Intrinsics.h("accountBanInfo");
            throw null;
        }
        Integer numValueOf = Integer.valueOf(accountBanInfo3.getBanReason());
        HashMap map = this.g;
        if (map.containsKey(numValueOf)) {
            AccountBanInfo accountBanInfo4 = this.d;
            if (accountBanInfo4 == null) {
                Intrinsics.h("accountBanInfo");
                throw null;
            }
            Integer num = (Integer) map.get(Integer.valueOf(accountBanInfo4.getBanReason()));
            stringFromId2 = basicConfig2.getStringFromId(num != null ? num.intValue() : 0);
        }
        appCompatTextView.setText(String.format(ric.g(basicConfig2.getStringFromId(R.string.ban_reason), "：%s"), Arrays.copyOf(new Object[]{stringFromId2}, 1)));
        AppCompatTextView appCompatTextView3 = vj3Var.d;
        String strG = ric.g(basicConfig2.getStringFromId(R.string.ban_record_id), "：%s");
        AccountBanInfo accountBanInfo5 = this.d;
        if (accountBanInfo5 == null) {
            Intrinsics.h("accountBanInfo");
            throw null;
        }
        appCompatTextView3.setText(String.format(strG, Arrays.copyOf(new Object[]{Integer.valueOf(accountBanInfo5.getBanRecordId())}, 1)));
        AppCompatTextView appCompatTextView4 = vj3Var.e;
        String strG2 = ric.g(basicConfig2.getStringFromId(R.string.ban_time), "：%s");
        AccountBanInfo accountBanInfo6 = this.d;
        if (accountBanInfo6 == null) {
            Intrinsics.h("accountBanInfo");
            throw null;
        }
        appCompatTextView4.setText(String.format(strG2, Arrays.copyOf(new Object[]{TimeUtils.getDateTimeString(accountBanInfo6.getBanTime(), "yyyy-MM-dd HH:mm:ss")}, 1)));
        AppCompatTextView appCompatTextView5 = vj3Var.i;
        String strG3 = ric.g(basicConfig2.getStringFromId(R.string.unbanned_time), "：%s");
        AccountBanInfo accountBanInfo7 = this.d;
        if (accountBanInfo7 == null) {
            Intrinsics.h("accountBanInfo");
            throw null;
        }
        appCompatTextView5.setText(String.format(strG3, Arrays.copyOf(new Object[]{TimeUtils.getDateTimeString(accountBanInfo7.getUnbannedTime(), "yyyy-MM-dd HH:mm:ss")}, 1)));
        AppCompatTextView appCompatTextView6 = vj3Var.h;
        String strG4 = ric.g(basicConfig2.getStringFromId(R.string.ban_duration), "：%s");
        AccountBanInfo accountBanInfo8 = this.d;
        if (accountBanInfo8 == null) {
            Intrinsics.h("accountBanInfo");
            throw null;
        }
        long unbannedTime = accountBanInfo8.getUnbannedTime();
        AccountBanInfo accountBanInfo9 = this.d;
        if (accountBanInfo9 == null) {
            Intrinsics.h("accountBanInfo");
            throw null;
        }
        appCompatTextView6.setText(String.format(strG4, Arrays.copyOf(new Object[]{TimeUtils.secondToDayOrHour(unbannedTime - accountBanInfo9.getBanTime())}, 1)));
        if (this.h) {
            drawableTextView.changeGradientColor(new int[]{-527630, -527630});
            drawableTextView.setText(R.string.user_has_ban);
            return;
        }
        AccountBanInfo accountBanInfo10 = this.d;
        if (accountBanInfo10 == null) {
            Intrinsics.h("accountBanInfo");
            throw null;
        }
        int appealStatus = accountBanInfo10.getAppealStatus();
        if (appealStatus == 1) {
            drawableTextView.changeGradientColor(new int[]{-527630, -527630});
            drawableTextView.setText(R.string.user_ban_apply_state0);
        } else if (appealStatus != 2) {
            drawableTextView.setText(R.string.user_ban_apply_state3);
        } else {
            drawableTextView.changeGradientColor(new int[]{-527630, -527630});
            drawableTextView.setText(R.string.user_ban_apply_state2);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = vj3.j;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        vj3 vj3Var = (vj3) hbe.inflateInternal(layoutInflater, R.layout.dialog_ban_describe, viewGroup, false, (Object) null);
        vj3Var.getClass();
        this.e = vj3Var;
        View root = vj3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_ban_describe;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 17;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-2, -2);
    }
}
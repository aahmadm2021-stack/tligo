package com.wooya.mobile.ui.club.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.dynamic.DynamicConfig;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.ui.club.fragment.DynamicClubUserEmptyFragment;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.me.user.activity.ShareToFansActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFriendsActivity;
import com.wooya.mobile.ui.widget.dialog.d;
import defpackage.j56;
import defpackage.mb5;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
public final class DynamicClubUserEmptyFragment extends BaseMvpFragment<j56, DynamicPresenter> implements j56, arb {
    public final ta7 a;
    public mb5 b;
    public final ta7 c;

    public DynamicClubUserEmptyFragment() {
        final int i = 0;
        this.a = a.b(new Function0(this) { // from class: e24
            public final /* synthetic */ DynamicClubUserEmptyFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                DynamicClubUserEmptyFragment dynamicClubUserEmptyFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = dynamicClubUserEmptyFragment.getArguments();
                        if (arguments != null) {
                            return arguments.getParcelable("clubBean");
                        }
                        return null;
                    default:
                        Context contextRequireContext = dynamicClubUserEmptyFragment.requireContext();
                        contextRequireContext.getClass();
                        boolean z = false;
                        return new d(contextRequireContext, z, 240, z);
                }
            }
        });
        final int i2 = 1;
        this.c = a.b(new Function0(this) { // from class: e24
            public final /* synthetic */ DynamicClubUserEmptyFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                DynamicClubUserEmptyFragment dynamicClubUserEmptyFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = dynamicClubUserEmptyFragment.getArguments();
                        if (arguments != null) {
                            return arguments.getParcelable("clubBean");
                        }
                        return null;
                    default:
                        Context contextRequireContext = dynamicClubUserEmptyFragment.requireContext();
                        contextRequireContext.getClass();
                        boolean z = false;
                        return new d(contextRequireContext, z, 240, z);
                }
            }
        });
    }

    public final void E3() {
        DynamicClubBean dynamicClubBean = (DynamicClubBean) this.a.getValue();
        if (dynamicClubBean != null) {
            int i = ShareToFansActivity.l;
            Context contextRequireContext = requireContext();
            Intent intentPutExtra = t52.i(contextRequireContext, contextRequireContext, ShareToFansActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_CLUB_SHARE()).putExtra("data", dynamicClubBean).putExtra("dataJson", JsonParser.toJson(dynamicClubBean));
            intentPutExtra.getClass();
            contextRequireContext.startActivity(intentPutExtra);
        }
    }

    public final void H5() {
        DynamicClubBean dynamicClubBean = (DynamicClubBean) this.a.getValue();
        if (dynamicClubBean != null) {
            int i = ShareToFriendsActivity.l;
            Context contextRequireContext = requireContext();
            Intent intentPutExtra = t52.i(contextRequireContext, contextRequireContext, ShareToFriendsActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_CLUB_SHARE()).putExtra("data", dynamicClubBean).putExtra("dataJson", JsonParser.toJson(dynamicClubBean));
            intentPutExtra.getClass();
            contextRequireContext.startActivity(intentPutExtra);
        }
    }

    public final void W0() {
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        if (!appGlobalVariable.canDynamicPost()) {
            DynamicConfig dynamicConfig = appGlobalVariable.getDynamicConfig();
            int canPublishLevel = dynamicConfig != null ? dynamicConfig.getCanPublishLevel() : 10;
            SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_cant_post_tip, new Object[]{String.valueOf(canPublishLevel), String.valueOf(canPublishLevel)}));
            return;
        }
        DynamicClubBean dynamicClubBean = (DynamicClubBean) this.a.getValue();
        if (dynamicClubBean != null) {
            int i = DynamicCreateActivity.J;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            Intent intent = new Intent(contextRequireContext, DynamicCreateActivity.class);
            intent.putExtra("initClub", (Parcelable) null);
            intent.putExtra("shareClub", dynamicClubBean);
            contextRequireContext.startActivity(intent);
        }
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        mb5 mb5VarBind = mb5.bind(layoutInflater.inflate(R.layout.fragment_club_user_empty, viewGroup, false));
        mb5VarBind.getClass();
        this.b = mb5VarBind;
        return mb5VarBind.a;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        mb5 mb5Var = this.b;
        if (mb5Var != null) {
            mb5Var.b.setOnClickListener(new View.OnClickListener() { // from class: f24
                public final void onClick(View view2) {
                    DynamicClubUserEmptyFragment dynamicClubUserEmptyFragment = this.a;
                    ta7 ta7Var = dynamicClubUserEmptyFragment.c;
                    if (((DynamicClubBean) dynamicClubUserEmptyFragment.a.getValue()) != null) {
                        ((d) ta7Var.getValue()).dismiss();
                        ((d) ta7Var.getValue()).j(dynamicClubUserEmptyFragment);
                        ((d) ta7Var.getValue()).show();
                    }
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}
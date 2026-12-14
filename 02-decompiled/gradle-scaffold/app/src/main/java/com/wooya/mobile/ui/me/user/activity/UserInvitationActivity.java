package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.AppToolBar;
import com.netease.nim.uikit.common.util.sys.ClipboardUtil;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.invitation.InvitationInfo;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.me.presenter.InvitationPresenter;
import com.wooya.mobile.ui.me.user.activity.InvitationDivisionActivity;
import com.wooya.mobile.ui.me.user.activity.InvitationPeopleActivity;
import com.wooya.mobile.ui.me.user.activity.UserInvitationActivity;
import com.wooya.mobile.ui.widget.dialog.d;
import defpackage.bxd;
import defpackage.hg6;
import defpackage.s56;
import defpackage.t56;
import defpackage.yi;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(InvitationPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId
 */
public final class UserInvitationActivity extends BaseMvpActivity<t56, InvitationPresenter> implements t56, arb {
    public static final /* synthetic */ int f = 0;
    public hg6 c;
    public InvitationInfo d;
    public yi e;

    public final void N2() {
        InvitationInfo invitationInfo = this.d;
        if (invitationInfo != null) {
            String str = BaseUrl.INVITATION_CONTENT + "?lang=" + n0f.h + "&uid=" + getMvpPresenter().getCurrentUserId() + "&code=" + invitationInfo.getCode();
            IShareCore iShareCoreC = fo2.c(IShareCore.class);
            if (iShareCoreC != null) {
                iShareCoreC.shareInvitationH5(this, getString(R.string.invitation_share_title), str);
            }
        }
    }

    @Override // defpackage.t56
    public final void S2(InvitationInfo invitationInfo) {
        if (invitationInfo != null) {
            this.d = invitationInfo;
            yi yiVar = this.e;
            if (yiVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            yiVar.a.setText(invitationInfo.getBonusTotal());
            yi yiVar2 = this.e;
            if (yiVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            yiVar2.f.setText(invitationInfo.getCode());
            yi yiVar3 = this.e;
            if (yiVar3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            yiVar3.b.setText(String.valueOf(invitationInfo.getNumberTotal()));
            yi yiVar4 = this.e;
            if (yiVar4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            AppCompatTextView appCompatTextView = yiVar4.c;
            String string = getString(R.string.divide_today);
            string.getClass();
            appCompatTextView.setText(String.format(string, Arrays.copyOf(new Object[]{invitationInfo.getBonus()}, 1)));
            yi yiVar5 = this.e;
            if (yiVar5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            AppCompatTextView appCompatTextView2 = yiVar5.d;
            String string2 = getString(R.string.invitation_persons_today);
            string2.getClass();
            appCompatTextView2.setText(String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(invitationInfo.getNumber())}, 1)));
        }
    }

    @Override // defpackage.t56
    public final void b6(boolean z) {
        hg6 hg6Var = this.c;
        if (hg6Var != null) {
            if (z) {
                hg6Var.dismiss();
                return;
            }
            EditText editText = hg6Var.k;
            if (editText != null) {
                editText.setText(UiStateKt.toastDefault);
            }
        }
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        com.juxiao.androidx.international.share.a.e.getClass();
        h7a h7aVar = dw9.l().d;
        com.juxiao.androidx.international.share.a.f[2].getClass();
        WeakReference weakReference = h7aVar.a;
        xi1 xi1Var = (xi1) (weakReference != null ? weakReference.get() : null);
        if (xi1Var != null) {
            xi1Var.a(i, i2, intent);
        }
        super.onActivityResult(i, i2, intent);
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        yi yiVarInflate = yi.inflate(getLayoutInflater());
        yiVarInflate.getClass();
        this.e = yiVarInflate;
        setContentView(yiVarInflate.getRoot());
        yi yiVar = this.e;
        if (yiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = yiVar.e;
        appToolBar.getClass();
        back(appToolBar);
        findViewById(R.id.invitation_fr).setOnClickListener(new View.OnClickListener() { // from class: xwd
            public final void onClick(View view) {
                int i = UserInvitationActivity.f;
                FirebaseStatisticManager.onFirebaseEvent("invitation_share");
                boolean z = false;
                UserInvitationActivity userInvitationActivity = this.a;
                d dVar = new d(userInvitationActivity, z, 254, z);
                dVar.j(userInvitationActivity);
                dVar.show();
            }
        });
        findViewById(R.id.rl_invitation).setOnClickListener(new View.OnClickListener() { // from class: ywd
            public final void onClick(View view) {
                UserInvitationActivity userInvitationActivity = this.a;
                InvitationInfo invitationInfo = userInvitationActivity.d;
                if (invitationInfo != null) {
                    Intent intent = new Intent(userInvitationActivity, InvitationPeopleActivity.class);
                    intent.putExtra("INVITATION_INFO", invitationInfo);
                    userInvitationActivity.startActivity(intent);
                }
            }
        });
        findViewById(R.id.rl_bonus).setOnClickListener(new View.OnClickListener() { // from class: zwd
            public final void onClick(View view) {
                UserInvitationActivity userInvitationActivity = this.a;
                InvitationInfo invitationInfo = userInvitationActivity.d;
                if (invitationInfo != null) {
                    Intent intent = new Intent(userInvitationActivity, InvitationDivisionActivity.class);
                    intent.putExtra("INVITATION_INFO", invitationInfo);
                    userInvitationActivity.startActivity(intent);
                }
            }
        });
        findViewById(R.id.input_invitation_code).setOnClickListener(new View.OnClickListener() { // from class: axd
            public final void onClick(View view) {
                UserInvitationActivity userInvitationActivity = this.a;
                hg6 hg6Var = userInvitationActivity.c;
                if (hg6Var == null) {
                    String string = userInvitationActivity.getString(R.string.input_invitation_code_tip);
                    String string2 = userInvitationActivity.getString(R.string.ok);
                    bxd bxdVar = new bxd(userInvitationActivity);
                    hg6Var = new hg6(userInvitationActivity, R.style.mateDialogStyle);
                    hg6Var.h = bxdVar;
                    hg6Var.g = userInvitationActivity;
                    hg6Var.setContentView(R.layout.dialog_input);
                    hg6Var.getWindow().setLayout(-1, -1);
                    hg6Var.setCancelable(true);
                    hg6Var.setCanceledOnTouchOutside(true);
                    hg6Var.i = hg6Var.findViewById(R.id.tv_title);
                    hg6Var.j = hg6Var.findViewById(R.id.tv_ok);
                    hg6Var.k = hg6Var.findViewById(R.id.et_content);
                    hg6Var.findViewById(R.id.root_layout).setOnClickListener(hg6Var);
                    hg6Var.findViewById(R.id.tv_ok).setOnClickListener(hg6Var);
                    hg6Var.findViewById(R.id.ll_content).setOnClickListener(hg6Var);
                    hg6Var.i.setText(string);
                    hg6Var.j.setText(string2);
                    userInvitationActivity.c = hg6Var;
                }
                if (hg6Var.isShowing()) {
                    hg6Var = null;
                }
                if (hg6Var != null) {
                    hg6Var.show();
                }
            }
        });
        yi yiVar2 = this.e;
        if (yiVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yiVar2.e.setOnRightTitleClickListener(new bxd(this));
        yi yiVar3 = this.e;
        if (yiVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yiVar3.f.setOnClickListener(new View.OnClickListener() { // from class: cxd
            public final void onClick(View view) {
                UserInvitationActivity userInvitationActivity = this.a;
                InvitationInfo invitationInfo = userInvitationActivity.d;
                if (invitationInfo != null) {
                    ClipboardUtil.clipboardCopyText(userInvitationActivity, invitationInfo.getCode());
                    userInvitationActivity.toast(userInvitationActivity.getString(R.string.message_view_copy_success));
                }
            }
        });
        getDialogManager().p();
        final InvitationPresenter mvpPresenter = getMvpPresenter();
        s56 s56Var = (s56) mvpPresenter.a.getValue();
        HttpRequestCallBack<InvitationInfo> httpRequestCallBack = new HttpRequestCallBack<InvitationInfo>() { // from class: com.wooya.mobile.ui.me.presenter.InvitationPresenter$loadRechargeShareInfo$1
            public final void onFailure(int i, String str) {
                t56 t56Var = (t56) mvpPresenter.getMvpView();
                if (t56Var != null) {
                    t56Var.dismissDialog();
                    t56Var.toast(str);
                }
            }

            public final void onSuccess(String str, Object obj) {
                InvitationInfo invitationInfo = (InvitationInfo) obj;
                t56 t56Var = (t56) mvpPresenter.getMvpView();
                if (t56Var != null) {
                    t56Var.dismissDialog();
                    t56Var.S2(invitationInfo);
                }
            }
        };
        s56Var.getClass();
        s56Var.getRequest(UriProvider.getRechargeShareInfo(), s56Var.getDefaultParams(), httpRequestCallBack);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
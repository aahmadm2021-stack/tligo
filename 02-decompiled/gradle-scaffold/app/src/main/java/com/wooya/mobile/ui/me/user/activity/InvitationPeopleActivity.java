package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.invitation.InvitationInfo;
import com.tongdaxing.xchat_core.invitation.InvitationPeopleInfo;
import com.tongdaxing.xchat_core.invitation.InvitationPeopleResult;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.me.presenter.InvitationPresenter;
import com.wooya.mobile.ui.me.user.activity.InvitationPeopleActivity;
import com.wooya.mobile.ui.me.user.adapter.InvitationPeopleAdapter;
import com.wooya.mobile.ui.widget.dialog.d;
import defpackage.t56;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

@ev2(InvitationPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId
 */
public final class InvitationPeopleActivity extends BaseMvpListActivity<InvitationPeopleAdapter, t56, InvitationPresenter> implements t56, arb {
    public static final /* synthetic */ int m = 0;
    public InvitationInfo i;
    public TextView j;
    public TextView k;
    public DrawableTextView l;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new InvitationPeopleAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        ((InvitationPeopleAdapter) this.c).setOnItemClickListener(this);
        DrawableTextView drawableTextView = this.l;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new View.OnClickListener() { // from class: il6
                public final void onClick(View view) {
                    int i = InvitationPeopleActivity.m;
                    FirebaseStatisticManager.onFirebaseEvent("invitation_share");
                    boolean z = false;
                    InvitationPeopleActivity invitationPeopleActivity = this.a;
                    d dVar = new d(invitationPeopleActivity, z, 254, z);
                    dVar.j(invitationPeopleActivity);
                    dVar.show();
                }
            });
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void M1() {
        this.j = findViewById(R.id.invite_num);
        this.l = findViewById(R.id.invitation_fr);
        this.k = findViewById(R.id.invite_num_total);
    }

    public final void N2() {
        InvitationInfo invitationInfo = this.i;
        if (invitationInfo != null) {
            String str = BaseUrl.INVITATION_CONTENT;
            String str2 = iff.Q(this) ? "ar" : "en";
            String str3 = str + "?lang=" + str2 + "&uid=" + getMvpPresenter().getCurrentUserId() + "&code=" + invitationInfo.getCode();
            IShareCore iShareCoreC = fo2.c(IShareCore.class);
            if (iShareCoreC != null) {
                iShareCoreC.shareInvitationH5(this, getString(R.string.invitation_share_title), str3);
            }
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void Q1(Intent intent) {
        this.i = intent != null ? (InvitationInfo) intent.getParcelableExtra("INVITATION_INFO") : null;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().b(this.e);
    }

    @Override // defpackage.t56
    public final void k1(InvitationPeopleResult invitationPeopleResult) {
        if (invitationPeopleResult == null) {
            TextView textView = this.j;
            if (textView != null) {
                textView.setText("0");
            }
            TextView textView2 = this.k;
            if (textView2 != null) {
                textView2.setText("0");
            }
            b1(getString(R.string.invitation_no_data), 0, null);
            return;
        }
        b1(getString(R.string.invitation_no_data), 0, invitationPeopleResult.getRecordList());
        TextView textView3 = this.j;
        if (textView3 != null) {
            textView3.setText(String.valueOf(invitationPeopleResult.getInvitationNew()));
        }
        TextView textView4 = this.k;
        if (textView4 != null) {
            textView4.setText(String.valueOf(invitationPeopleResult.getInvitationTotal()));
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        getMvpPresenter().b(this.e);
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

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        InvitationPeopleInfo invitationPeopleInfo;
        if (X0() || (invitationPeopleInfo = (InvitationPeopleInfo) ((InvitationPeopleAdapter) this.c).getData().get(i)) == null) {
            return;
        }
        long uid = invitationPeopleInfo.getUid();
        Intent intent = new Intent(this, UserInfoActivity.class);
        intent.putExtra("USER_ID", uid);
        startActivity(intent);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.invitation_title);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_invitation_people;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
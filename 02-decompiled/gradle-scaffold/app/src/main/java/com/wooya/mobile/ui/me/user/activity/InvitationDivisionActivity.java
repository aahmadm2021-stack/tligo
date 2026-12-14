package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jzxiang.pickerview.TimePickerDialog;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.me.presenter.InvitationPresenter;
import com.wooya.mobile.ui.me.user.activity.InvitationDivisionActivity;
import com.wooya.mobile.ui.me.user.adapter.InvitationDivisionAdapter;
import defpackage.lp5;
import defpackage.t56;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(InvitationPresenter.class)
public final class InvitationDivisionActivity extends BaseMvpListActivity<InvitationDivisionAdapter, t56, InvitationPresenter> implements t56, lc9 {
    public static final /* synthetic */ int n = 0;
    public AppCompatTextView i;
    public AppCompatTextView j;
    public AppCompatImageView k;
    public String l = UiStateKt.toastDefault;
    public final ta7 m = kotlin.a.a(LazyThreadSafetyMode.NONE, new lp5(this, 17));

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new InvitationDivisionAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        this.c.setOnItemClickListener(this);
        AppCompatImageView appCompatImageView = this.k;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: hl6
                public final void onClick(View view) {
                    int i = InvitationDivisionActivity.n;
                    InvitationDivisionActivity invitationDivisionActivity = this.a;
                    Object value = invitationDivisionActivity.m.getValue();
                    value.getClass();
                    kt9 kt9Var = ((w9d) value).a;
                    TimePickerDialog timePickerDialog = new TimePickerDialog();
                    timePickerDialog.a = kt9Var;
                    timePickerDialog.show(invitationDivisionActivity.getSupportFragmentManager(), "year_month_day");
                }
            });
        } else {
            Intrinsics.h("ivTime");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void M1() {
        AppCompatImageView appCompatImageViewFindViewById = findViewById(R.id.iv_time);
        appCompatImageViewFindViewById.getClass();
        this.k = appCompatImageViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = findViewById(R.id.bonus_num);
        appCompatTextViewFindViewById.getClass();
        this.i = appCompatTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById2 = findViewById(R.id.bonus_num_total);
        appCompatTextViewFindViewById2.getClass();
        this.j = appCompatTextViewFindViewById2;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void Q1(Intent intent) {
        if (intent != null) {
            intent.getParcelableExtra("INVITATION_INFO");
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().a(this.e, this.l);
    }

    @Override // defpackage.t56
    public final List T2() {
        List data = this.c.getData();
        data.getClass();
        return data;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        getMvpPresenter().a(this.e, this.l);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onDestroy() {
        Object value = this.m.getValue();
        value.getClass();
        ((w9d) value).a.p = null;
        super.onDestroy();
    }

    public final void q4(long j) {
        this.l = ric.g(TimeUtils.getDateTimeString(j, "yyyy-MM"), "-00");
        this.e = 1;
        getMvpPresenter().a(this.e, this.l);
    }

    @Override // defpackage.t56
    public final void r1(ArrayList arrayList, String str, String str2) {
        str.getClass();
        str2.getClass();
        d1(arrayList);
        AppCompatTextView appCompatTextView = this.i;
        if (appCompatTextView == null) {
            Intrinsics.h("bonusNum");
            throw null;
        }
        appCompatTextView.setText(str);
        AppCompatTextView appCompatTextView2 = this.j;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(str2);
        } else {
            Intrinsics.h("bonusNumTotal");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.bonus_title);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_invitation_division;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
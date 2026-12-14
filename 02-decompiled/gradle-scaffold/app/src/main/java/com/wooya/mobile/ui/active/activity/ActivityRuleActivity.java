package com.wooya.mobile.ui.active.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.active.activity.ActivityRuleActivity;
import defpackage.ab;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(BaseMvpPresenter.class)
public final class ActivityRuleActivity extends BaseMvpActivity<h66, BaseMvpPresenter<h66>> implements h66 {
    public static final /* synthetic */ int d = 0;
    public ab c;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ab abVarInflate = ab.inflate(getLayoutInflater());
        abVarInflate.getClass();
        this.c = abVarInflate;
        setContentView(abVarInflate.getRoot());
        ab abVar = this.c;
        if (abVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar.b.setBackgroundColor(-5968);
        ab abVar2 = this.c;
        if (abVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar2.b.setTitle(R.string.blindbox_rule_title);
        ab abVar3 = this.c;
        if (abVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar3.b.setOnBackBtnListener(new View.OnClickListener() { // from class: ai
            public final void onClick(View view) {
                int i = ActivityRuleActivity.d;
                this.a.finish();
            }
        });
        ab abVar4 = this.c;
        if (abVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        abVar4.getRoot().setBackgroundColor(-5968);
        ab abVar5 = this.c;
        if (abVar5 != null) {
            abVar5.a.setContent(hme.a);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
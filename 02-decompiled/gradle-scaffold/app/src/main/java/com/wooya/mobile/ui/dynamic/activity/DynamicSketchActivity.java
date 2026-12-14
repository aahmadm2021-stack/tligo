package com.wooya.mobile.ui.dynamic.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicSketchActivity;
import com.wooya.mobile.ui.dynamic.adapter.DynamicSketchAdapter;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.j56;
import defpackage.u84;
import kotlin.Metadata;

@ev2(DynamicPresenter.class)
public final class DynamicSketchActivity extends BaseMvpListActivity<DynamicSketchAdapter, j56, DynamicPresenter> implements j56 {
    public static final /* synthetic */ int k = 0;
    public boolean i;
    public final ug j = registerForActivityResult(new tg(1), new kg() { // from class: com.wooya.mobile.ui.dynamic.activity.e
        public final void b(Object obj) {
            int intExtra;
            jg jgVar = (jg) obj;
            int i = DynamicSketchActivity.k;
            jgVar.getClass();
            if (jgVar.getResultCode() == -1) {
                Intent data = jgVar.getData();
                long longExtra = 1;
                if (data != null) {
                    int i2 = DynamicCreateActivity.J;
                    longExtra = data.getLongExtra("DynamicCreateActivity_RESULT_UPDATE_ID", 1L);
                }
                long j = longExtra;
                Intent data2 = jgVar.getData();
                if (data2 != null) {
                    int i3 = DynamicCreateActivity.J;
                    intExtra = data2.getIntExtra("DynamicCreateActivity_RESULT_UPDATE_STATE", 1);
                } else {
                    intExtra = 1;
                }
                DynamicSketchActivity dynamicSketchActivity = this.a;
                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(dynamicSketchActivity), (dp2) null, new DynamicSketchActivity$createActivityResultLauncher$1$1(intExtra, j, dynamicSketchActivity, null), 1, (Object) null);
            }
        }
    });

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        DynamicSketchAdapter dynamicSketchAdapter = new DynamicSketchAdapter();
        dynamicSketchAdapter.setOnItemClickListener(new u84(this));
        dynamicSketchAdapter.setOnItemChildClickListener(new u84(this));
        return dynamicSketchAdapter;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new DynamicSketchActivity$onLoadData$1(this, null), 1, (Object) null);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new DynamicSketchActivity$refreshOrLoadMore$1(this, null), 1, (Object) null);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean o1() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        findViewById(R.id.iv_delete).setOnClickListener(new View.OnClickListener() { // from class: r84
            public final void onClick(View view) {
                int i = DynamicSketchActivity.k;
                this.a.v2(true);
            }
        });
        findViewById(R.id.iv_delete2).setOnClickListener(new View.OnClickListener() { // from class: s84
            public final void onClick(View view) {
                int i = DynamicSketchActivity.k;
                this.a.v2(false);
            }
        });
        findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: t84
            public final void onClick(View view) {
                int i = DynamicSketchActivity.k;
                this.a.finish();
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_dynamic_sketch;
    }

    public final void v2(boolean z) {
        if (this.i == z) {
            return;
        }
        this.i = z;
        CommonViewExtKt.visible(findViewById(R.id.iv_delete), !this.i);
        CommonViewExtKt.visible(findViewById(R.id.iv_delete2), this.i);
        DynamicSketchAdapter dynamicSketchAdapter = (DynamicSketchAdapter) this.c;
        dynamicSketchAdapter.a = this.i;
        dynamicSketchAdapter.notifyDataSetChanged();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
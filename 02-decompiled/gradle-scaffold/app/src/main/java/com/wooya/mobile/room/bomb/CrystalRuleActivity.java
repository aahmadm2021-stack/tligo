package com.wooya.mobile.room.bomb;

import android.os.Bundle;
import android.view.View;
import com.juxiao.androidx.widget.AppToolBar;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import defpackage.vb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
public final class CrystalRuleActivity extends BaseMvpActivity<c66, MinePresenter> implements c66 {
    public vb c;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        vb vbVarInflate = vb.inflate(getLayoutInflater());
        vbVarInflate.getClass();
        this.c = vbVarInflate;
        setContentView(vbVarInflate.getRoot());
        vb vbVar = this.c;
        if (vbVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = vbVar.b;
        appToolBar.getClass();
        back(appToolBar);
        vb vbVar2 = this.c;
        if (vbVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        vbVar2.a.setViewCompositionStrategy(new e3c(getLifecycle()));
        vb vbVar3 = this.c;
        if (vbVar3 != null) {
            vbVar3.a.setContent(a10.c);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
package com.wooya.mobile.ui.dynamic.activity;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.ext.FragmentExtKt;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicLoopVideoActivity;
import com.wooya.mobile.ui.dynamic.fragment.DynamicVideoLoopFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.cd;
import defpackage.j56;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
public final class DynamicLoopVideoActivity extends BaseMvpActivity<j56, DynamicPresenter> implements j56 {
    public static final /* synthetic */ int d = 0;
    public cd c;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        cd cdVarInflate = cd.inflate(getLayoutInflater());
        cdVarInflate.getClass();
        this.c = cdVarInflate;
        setContentView(cdVarInflate.a);
        Fragment fragment = (DynamicVideoLoopFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "DynamicVideoLoopFragment");
        if (fragment == null) {
            int intExtra = getIntent().getIntExtra("enterType", 1);
            ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("initDatas");
            if (parcelableArrayListExtra == null) {
                parcelableArrayListExtra = new ArrayList();
            }
            long longExtra = getIntent().getLongExtra("showId", 0L);
            boolean booleanExtra = getIntent().getBooleanExtra("videoLoop", true);
            Bundle bundleExtra = getIntent().getBundleExtra("exitBundle");
            Fragment dynamicVideoLoopFragment = new DynamicVideoLoopFragment();
            Bundle bundleG = yo2.g(intExtra, "enterType", "showId", longExtra);
            bundleG.putBoolean("videoLoop", booleanExtra);
            bundleG.putParcelableArrayList("initDatas", parcelableArrayListExtra);
            if (bundleExtra != null) {
                bundleG.putAll(bundleExtra);
            }
            dynamicVideoLoopFragment.setArguments(bundleG);
            fragment = dynamicVideoLoopFragment;
        }
        a0 supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.a aVarF = zk3.f(supportFragmentManager, supportFragmentManager);
        cd cdVar = this.c;
        if (cdVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        aVarF.d(cdVar.b.getId(), fragment, "DynamicVideoLoopFragment", 1);
        aVarF.h();
        cd cdVar2 = this.c;
        if (cdVar2 != null) {
            cdVar2.c.setOnClickListener(new View.OnClickListener() { // from class: b74
                public final void onClick(View view) {
                    int i = DynamicLoopVideoActivity.d;
                    this.a.finish();
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
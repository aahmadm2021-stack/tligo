package com.wooya.mobile.ui.dynamic.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a0;
import androidx.media3.exoplayer.ExoPlayer;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.FragmentExtKt;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.dynamic.fragment.DynamicVideoDetailFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.ia4;
import defpackage.j56;
import defpackage.k56;
import defpackage.lc5;
import defpackage.qc0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
public final class DynamicVideoDetailActivity extends BaseMvpActivity<j56, DynamicPresenter> implements j56, k56 {
    public static final /* synthetic */ int e = 0;
    public DynamicVideoDetailFragment c;
    public am4 d;

    @Override // defpackage.k56
    public final ExoPlayer T() {
        am4 am4Var = this.d;
        if (am4Var != null) {
            return am4Var;
        }
        am4 am4VarA = com.wooya.mobile.ui.dynamic.utils.a.a(this);
        this.d = am4VarA;
        return am4VarA;
    }

    public final boolean blackStatusBar() {
        return false;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_dynamic_video_detail);
        CommonViewExtKt.setOneClickListener(findViewById(R.id.iv_back), new ia4(this, 0));
        DynamicVideoDetailFragment dynamicVideoDetailFragment = (DynamicVideoDetailFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "DynamicVideoDetailFragment");
        int i = 1;
        if (dynamicVideoDetailFragment == null) {
            long longExtra = getIntent().getLongExtra("id", 0L);
            DynamicDetailBean parcelableExtra = getIntent().getParcelableExtra("data");
            long longExtra2 = getIntent().getLongExtra("seek", 0L);
            DynamicClubBean parcelableExtra2 = getIntent().getParcelableExtra("clubBean");
            DynamicVideoDetailFragment dynamicVideoDetailFragment2 = new DynamicVideoDetailFragment();
            Bundle bundleD = pze.d(longExtra, "id");
            bundleD.putLong("seek", longExtra2);
            bundleD.putParcelable("data", parcelableExtra);
            bundleD.putParcelable("clubBean", parcelableExtra2);
            bundleD.putBoolean("showBottom", true);
            bundleD.putBoolean("loopPlay", false);
            bundleD.putBoolean("showMoreTip", false);
            dynamicVideoDetailFragment2.setArguments(bundleD);
            dynamicVideoDetailFragment = dynamicVideoDetailFragment2;
        }
        this.c = dynamicVideoDetailFragment;
        a0 supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.a aVarF = zk3.f(supportFragmentManager, supportFragmentManager);
        DynamicVideoDetailFragment dynamicVideoDetailFragment3 = this.c;
        if (dynamicVideoDetailFragment3 == null) {
            Intrinsics.h("fragment");
            throw null;
        }
        aVarF.d(R.id.nav_host_fragment, dynamicVideoDetailFragment3, "DynamicVideoDetailFragment", 1);
        aVarF.i(true, true);
        AppViewModel.Companion.get().getDynamicUpdate().e(this, new qc0(13, new ia4(this, i)));
    }

    public final void onDestroy() {
        am4 am4Var = this.d;
        if (am4Var != null) {
            am4Var.U1();
        }
        super.onDestroy();
    }

    public final void onPause() {
        super.onPause();
        if (isDestroyed() || isFinishing()) {
            Intent intent = new Intent();
            DynamicVideoDetailFragment dynamicVideoDetailFragment = this.c;
            if (dynamicVideoDetailFragment == null) {
                Intrinsics.h("fragment");
                throw null;
            }
            lc5 lc5Var = dynamicVideoDetailFragment.b;
            if (lc5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            intent.putExtra("DynamicVideoDetailActivity_RESULT_SEEK", lc5Var.z.getSeek());
            DynamicVideoDetailFragment dynamicVideoDetailFragment2 = this.c;
            if (dynamicVideoDetailFragment2 == null) {
                Intrinsics.h("fragment");
                throw null;
            }
            lc5 lc5Var2 = dynamicVideoDetailFragment2.b;
            if (lc5Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            intent.putExtra("DynamicVideoDetailActivity_RESULT_IS_PAUSE", lc5Var2.z.e());
            Unit unit = Unit.a;
            setResult(-1, intent);
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
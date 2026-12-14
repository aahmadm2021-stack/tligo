package com.wooya.mobile.ui.me.user.activity;

import android.os.Bundle;
import android.view.View;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import defpackage.i43;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import kotlin.Metadata;

@ev2(MinePresenter.class)
public final class MedalRankListRuleActivity extends BaseMvpActivity<c66, MinePresenter> implements c66 {
    public static final /* synthetic */ int c = 0;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kb2.a(this, new androidx.compose.runtime.internal.a(-1869439116, true, new i43(1, this, y42.d(new Integer[]{50, 80, 100, 150, 200, 250, Integer.valueOf(FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSELENGTH), 350, Integer.valueOf(FaceShapeAreaOptions.FACE_SHAPE_AREA_MOUTHSCALE), 500}))));
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
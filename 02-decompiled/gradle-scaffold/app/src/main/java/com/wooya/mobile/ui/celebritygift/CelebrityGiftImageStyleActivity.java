package com.wooya.mobile.ui.celebritygift;

import android.os.Bundle;
import android.view.View;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.activity.BasePActivity;
import defpackage.bl;
import defpackage.iv1;
import kotlin.Metadata;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: celebritygift, CelebrityGiftImageStyleActivity
 */

public final class CelebrityGiftImageStyleActivity extends BasePActivity {
    public static final /* synthetic */ int j = 0;
    public final ta7 d = kotlin.a.b(new iv1(this, 0));
    public final ta7 e = kotlin.a.b(new iv1(this, 1));
    public final ta7 f = kotlin.a.b(new iv1(this, 2));
    public final ta7 g = kotlin.a.b(new iv1(this, 3));
    public final ta7 h = kotlin.a.b(new iv1(this, 4));
    public final ta7 i = kotlin.a.b(new iv1(this, 5));

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kb2.a(this, new androidx.compose.runtime.internal.a(-1282821483, true, new bl(this, 1)));
    }

    @Override // com.wooya.mobile.base.activity.BasePActivity, com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
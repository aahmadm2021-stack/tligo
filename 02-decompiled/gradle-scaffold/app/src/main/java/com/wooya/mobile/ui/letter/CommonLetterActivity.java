package com.wooya.mobile.ui.letter;

import android.os.Bundle;
import android.view.View;
import com.wooya.mobile.base.activity.BasePActivity;
import defpackage.bl;
import defpackage.i82;
import kotlin.Metadata;

public final class CommonLetterActivity extends BasePActivity {
    public static final /* synthetic */ int g = 0;
    public final ta7 d = kotlin.a.b(new i82(this, 0));
    public final ta7 e = kotlin.a.b(new i82(this, 1));
    public final ta7 f = kotlin.a.b(new i82(this, 2));

    public final boolean blackBottomBar() {
        return false;
    }

    public final boolean blackStatusBar() {
        return false;
    }

    public final boolean needMarginBottomBar() {
        return false;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kb2.a(this, new androidx.compose.runtime.internal.a(-2027618830, true, new bl(this, 2)));
    }

    public final int s1() {
        return ((Number) this.e.getValue()).intValue();
    }

    @Override // com.wooya.mobile.base.activity.BasePActivity, com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
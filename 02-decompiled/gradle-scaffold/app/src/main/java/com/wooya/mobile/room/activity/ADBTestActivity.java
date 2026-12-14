package com.wooya.mobile.room.activity;

import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.c;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.room.gift.widget.GiftPagerSelector;
import defpackage.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: isLogin
 */

public final class ADBTestActivity extends BaseMvvmActivity {
    public static final /* synthetic */ int g = 0;
    public boolean c;
    public FrameLayout d;
    public GiftPagerSelector e;
    public nb2 f;

    public final void X0() {
        if (this.c || isDestroyed() || isFinishing()) {
            return;
        }
        this.c = true;
        CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new ADBTestActivity$launchBusinessWhenDependenciesReady$1(b1(), this, null), 1, (Object) null);
    }

    public final String b1() {
        if (!getIntent().hasExtra("actionType")) {
            return (getIntent().hasExtra("uid") || getIntent().hasExtra("roomType")) ? "openSpecifiedRoom" : "openMyRoom";
        }
        String stringExtra = getIntent().getStringExtra("actionType");
        return stringExtra == null ? UiStateKt.toastDefault : stringExtra;
    }

    public final void d1() {
        GiftPagerSelector giftPagerSelector = this.e;
        if (giftPagerSelector == null) {
            giftPagerSelector = new GiftPagerSelector(this, null, 6);
            this.e = giftPagerSelector;
            FrameLayout frameLayout = this.d;
            if (frameLayout == null) {
                Intrinsics.h("testRoot");
                throw null;
            }
            frameLayout.addView(giftPagerSelector, 0, new FrameLayout.LayoutParams(-1, -1));
        }
        giftPagerSelector.k0(getIntent().getIntExtra("gid", -1), getIntent().getLongExtra("uid", 0L));
        giftPagerSelector.d0();
    }

    public final void initiate() {
        if (!b1().equals("openLuckyRainFontTest")) {
            IAuthCore iAuthCoreC = fo2.c(IAuthCore.class);
            if (!iAuthCoreC.hasAccountInfo()) {
                wt6.K("ADBTestActivity", "ADB room launch failed: no logged-in account", new long[]{701, 719});
                finish();
                return;
            } else if (iAuthCoreC.isAutoLoginReady() || iAuthCoreC.isLogin()) {
                X0();
                return;
            } else {
                wt6.Y("ADBTestActivity", "ADB launch waits for auto login ready", new long[]{701, 719});
                return;
            }
        }
        this.c = true;
        FrameLayout frameLayout = this.d;
        if (frameLayout == null) {
            Intrinsics.h("testRoot");
            throw null;
        }
        frameLayout.setBackgroundColor(-12303292);
        FrameLayout frameLayout2 = this.d;
        if (frameLayout2 != null) {
            frameLayout2.post(new d(this, 0));
        } else {
            Intrinsics.h("testRoot");
            throw null;
        }
    }

    public final boolean needMarginTopBar() {
        return Intrinsics.b(getIntent().getStringExtra("actionType"), "openGiftSelector");
    }

    @co2(coreClientClass = IAuthClient.class)
    public final void onAutoLoginReady() {
        X0();
    }

    public final void onDestroy() {
        nb2 nb2Var = this.f;
        if (nb2Var != null) {
            nb2Var.dismiss();
        }
        this.f = null;
        GiftPagerSelector giftPagerSelector = this.e;
        if (giftPagerSelector != null) {
            giftPagerSelector.d.E.setAdapter((RecyclerView.Adapter) null);
            giftPagerSelector.z = null;
            giftPagerSelector.A = null;
        }
        this.e = null;
        super.onDestroy();
    }

    @co2(coreClientClass = IAuthClient.class)
    public final void onLogout() {
        if (this.c) {
            return;
        }
        wt6.K("ADBTestActivity", "ADB room launch failed: account logged out during initialization", new long[]{701, 719});
        finish();
    }

    public final View setContentView() {
        FrameLayout frameLayout = new FrameLayout(this);
        this.d = frameLayout;
        return frameLayout;
    }
}
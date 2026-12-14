package com.wooya.mobile.ui.launch.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.c;
import com.juxiao.androidx.international.utils.a;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.AccountBanInfo;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.initial.SplashComponent;
import com.tongdaxing.xchat_core.manager.sticker.StickerGiftManager;
import com.tongdaxing.xchat_core.user.core.update.IAppInfoCore;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.init.IInitView;
import com.wooya.mobile.presenter.init.InitPresenter;
import com.wooya.mobile.ui.MainActivity;
import com.wooya.mobile.ui.launch.activity.SplashActivity;
import com.wooya.mobile.ui.login.activity.LoginActivity;
import defpackage.aoe;
import defpackage.boe;
import defpackage.cia;
import defpackage.co2;
import defpackage.d60;
import defpackage.dp2;
import defpackage.e3c;
import defpackage.ev2;
import defpackage.fo2;
import defpackage.hre;
import defpackage.iff;
import defpackage.in2;
import defpackage.ls;
import defpackage.np2;
import defpackage.nt2;
import defpackage.t5c;
import defpackage.wt6;
import defpackage.z8;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.single.e;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(InitPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: currentUid
 * Key Role Branches:
 *   - L161 [Self vs Other]: if (!DemoCache.isShowNewUser() || currentUid <= 0) {
 */
public final class SplashActivity extends BaseMvpActivity<IInitView, InitPresenter> implements IInitView, View.OnClickListener {
    public static final /* synthetic */ int h = 0;
    public int c;
    public boolean d;
    public wp2 e;
    public gf f;
    public long g = StickerGiftManager.PLAY_TIMES;

    public final void L0(boolean z) {
        if (isDestroyed() || isFinishing()) {
            return;
        }
        this.d = z;
        gf gfVar = this.f;
        if (gfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(gfVar.d, z);
        if (z) {
            gf gfVar2 = this.f;
            if (gfVar2 != null) {
                gfVar2.d.setText(StringUtils.INSTANCE.toRichText(R.string.splash_skip_content, TimeUtils.getDateTimeString(this.g, TimeUtils.RULE_s), -369040));
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0() {
        if (this.c == 0) {
            this.c = 1;
            if (BasicConfig.INSTANCE.skipThirdComponentInit()) {
                X0();
                try {
                    wp2 wp2Var = this.e;
                    if (wp2Var != null) {
                        wp2Var.c();
                    }
                } catch (Exception unused) {
                }
                this.e = null;
            } else {
                ((InitPresenter) getMvpPresenter()).init();
                Intent intent = getIntent();
                Uri data = intent != null ? intent.getData() : null;
                if (data == null) {
                    wt6.F("SchemeDelegate", "data == null", 702);
                    d60.c = 0L;
                    d60.d = 0;
                } else {
                    wt6.F("SchemeDelegate", "data != null", 702);
                    for (String str : data.getQueryParameterNames()) {
                        wt6.F("SchemeDelegate", z8.m("queryParameter --> key : ", str, " ; value : ", data.getQueryParameter(str)), 702);
                    }
                    String path = data.getPath();
                    String queryParameter = (path == null || !StringsKt.D(path, "share.html", false)) ? data.getQueryParameter("roomUid") : data.getQueryParameter("uid");
                    CharSequence charSequence = IAppInfoCore.BANNED_ALL;
                    if (queryParameter == null) {
                        queryParameter = IAppInfoCore.BANNED_ALL;
                    }
                    CharSequence queryParameter2 = data.getQueryParameter("roomType");
                    if (queryParameter2 != null) {
                        charSequence = queryParameter2;
                    }
                    if (TextUtils.isDigitsOnly(queryParameter)) {
                        Long lA0 = StringsKt.a0(queryParameter);
                        d60.c = lA0 != null ? lA0.longValue() : 0L;
                    } else {
                        d60.c = 0L;
                    }
                    if (TextUtils.isDigitsOnly(charSequence)) {
                        Integer intOrNull = StringsKt.toIntOrNull(charSequence);
                        d60.d = intOrNull != null ? intOrNull.intValue() : 0;
                    } else {
                        d60.d = 0;
                    }
                }
            }
            BasicConfig.INSTANCE.skipComponentInitState(false);
            this.c = 2;
        }
    }

    public final void X0() {
        IAuthCore iAuthCore = (IAuthCore) fo2.c(IAuthCore.class);
        if (iAuthCore != null && !iAuthCore.hasAccountInfo()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
        IAuthCore iAuthCore2 = (IAuthCore) fo2.c(IAuthCore.class);
        long currentUid = iAuthCore2 != null ? iAuthCore2.getCurrentUid() : 0L;
        if (!DemoCache.isShowNewUser() || currentUid <= 0) { // [ROLE: Self vs Other]
            Set set = MainActivity.q;
            Intent intent = getIntent();
            intent.getClass();
            iff.W(this, intent);
        } else {
            e eVarB = ((IUserCore) fo2.c(IUserCore.class)).getCacheUserInfoByUid(currentUid).f(CoroutineThread.getRxJavaIo()).b(ls.a());
            ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new ptb(new l5c(this, 0), 13), new ptb(new l5c(this, 1), 14));
            eVarB.d(consumerSingleObserver);
            addDisposable(consumerSingleObserver);
        }
        finish();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public final boolean needMarginBottomBar() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public final boolean needSteepStateBar() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onCreate(Bundle bundle) {
        nt2 zneVar;
        IAuthCore iAuthCore = (IAuthCore) fo2.c(IAuthCore.class);
        boolean z = false;
        if (iAuthCore != null && iAuthCore.hasAccountInfo()) {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            if (!z) {
                setTheme(R.style.LoginRoutingSplashTheme);
            }
            try {
                hre t5cVar = i >= 31 ? new t5c(this) : new hre(this);
                t5cVar.w();
                if (!z) {
                    t5cVar.z(new cia(16));
                }
            } catch (Exception unused) {
            }
        }
        super.onCreate(bundle);
        if (!isTaskRoot()) {
            Intent intent = getIntent();
            String action = intent.getAction();
            if (intent.hasCategory("android.intent.category.LAUNCHER") && "android.intent.action.MAIN".equals(action)) {
                finish();
                return;
            }
        }
        FirebaseStatisticManager.onFirebaseEvent("start_app");
        if (bundle != null) {
            setIntent(new Intent());
        }
        a.a(this);
        if (!z) {
            R0();
            if (isFinishing()) {
                return;
            }
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
        gf gfVarInflate = gf.inflate(getLayoutInflater());
        gfVarInflate.getClass();
        this.f = gfVarInflate;
        setContentView((View) gfVarInflate.a());
        if (Build.VERSION.SDK_INT >= 29) {
            reportFullyDrawn();
        }
        gf gfVar = this.f;
        if (gfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        gfVar.b.setOnClickListener(new View.OnClickListener() { // from class: m5c
            /* JADX WARN: Multi-variable type inference failed */
            public final void onClick(View view) {
                int i2 = SplashActivity.h;
                IAuthCore iAuthCore2 = (IAuthCore) fo2.c(IAuthCore.class);
                SplashActivity splashActivity = this.a;
                if (iAuthCore2 != null && !iAuthCore2.hasAccountInfo()) {
                    splashActivity.startActivity(new Intent(splashActivity, LoginActivity.class));
                    splashActivity.finish();
                    return;
                }
                SplashComponent localSplashVo = ((InitPresenter) splashActivity.getMvpPresenter()).getLocalSplashVo();
                if (localSplashVo != null) {
                    if (StringUtils.isEmpty(localSplashVo.getLink()) || "#".equals(localSplashVo.getLink()) || localSplashVo.getType() == 0) {
                        splashActivity.X0();
                        return;
                    }
                    Set set = MainActivity.q;
                    Intent intent2 = new Intent(splashActivity, MainActivity.class);
                    intent2.addFlags(603979776);
                    intent2.putExtra(FileAttachment.KEY_URL, localSplashVo.getLink());
                    intent2.putExtra("type", localSplashVo.getType());
                    intent2.putExtra("EXTRA_CHECK_USER", true);
                    splashActivity.startActivity(intent2);
                    splashActivity.finish();
                }
            }
        });
        gf gfVar2 = this.f;
        if (gfVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        gfVar2.d.setOnClickListener(new View.OnClickListener() { // from class: n5c
            public final void onClick(View view) {
                int i2 = SplashActivity.h;
                this.a.X0();
            }
        });
        Window window = getWindow();
        e3c e3cVar = new e3c(getWindow().getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            zneVar = new boe(window, e3cVar);
        } else if (i2 >= 30) {
            zneVar = new aoe(window, e3cVar);
        } else {
            zneVar = i2 >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
        }
        zneVar.v(519);
        R0();
        IAuthCore iAuthCore2 = (IAuthCore) fo2.c(IAuthCore.class);
        if (iAuthCore2 != null && iAuthCore2.hasAccountInfo()) {
            CoroutineScopeExtKt.launchIo$default((np2) c.a(this), (dp2) null, (Function2) new onCreate.7(this, (in2) null), 1, (Object) null);
        } else {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onDestroy() throws CompositeException, RuntimeException {
        gf gfVar = this.f;
        if (gfVar != null) {
            gfVar.c.setLoadSuccessCallBack(null);
            gf gfVar2 = this.f;
            if (gfVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            gfVar2.c.setLoadFailCallBack(null);
        }
        try {
            wp2 wp2Var = this.e;
            if (wp2Var != null) {
                wp2Var.c();
            }
        } catch (Exception unused) {
        }
        this.e = null;
        super.onDestroy();
    }

    @co2(coreClientClass = IAuthClient.class)
    public final void onLoginFail(String str, AccountBanInfo accountBanInfo) {
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity
    public final void onPause() {
        gf gfVar;
        super.onPause();
        if ((isDestroyed() || isFinishing()) && (gfVar = this.f) != null) {
            BitmapDrawable drawable = gfVar.b.getDrawable();
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? drawable : null;
            if (bitmapDrawable != null) {
                try {
                    bitmapDrawable.getBitmap().recycle();
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
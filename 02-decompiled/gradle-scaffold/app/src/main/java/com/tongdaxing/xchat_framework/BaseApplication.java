package com.tongdaxing.xchat_framework;

import android.app.Application;
import android.os.Environment;
import android.text.TextUtils;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import defpackage.cyc;
import defpackage.dka;
import defpackage.hde;
import defpackage.kde;
import defpackage.l10;
import defpackage.nt2;
import defpackage.ode;
import defpackage.pde;
import defpackage.qde;
import defpackage.wv6;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class BaseApplication implements qde {
    public static final BaseApplication INSTANCE = new BaseApplication();
    public static Application app;
    private static String giftDownloadPath;
    private static pde mAppViewModelStore;
    private static kde viewModelFactory;

    private BaseApplication() {
    }

    private final kde getAppFactory() {
        kde kdeVar = viewModelFactory;
        if (kdeVar == null) {
            Application app2 = getApp();
            app2.getClass();
            kdeVar = kde.c;
            if (kdeVar == null) {
                kdeVar = new kde(app2);
                kde.c = kdeVar;
            }
            viewModelFactory = kdeVar;
        }
        return kdeVar;
    }

    public final Application getApp() {
        Application application = app;
        if (application != null) {
            return application;
        }
        Intrinsics.h("app");
        throw null;
    }

    public final ode getAppViewModelProvider() {
        return new ode(this, getAppFactory());
    }

    public final String getFaceUnityDownloadPath() {
        String path;
        File externalFilesDir = getApp().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        return (externalFilesDir == null || (path = externalFilesDir.getPath()) == null) ? "" : path;
    }

    public final String getGiftDownloadPath() {
        String path;
        if (TextUtils.isEmpty(giftDownloadPath)) {
            File externalFilesDir = getApp().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
            if (externalFilesDir == null || (path = externalFilesDir.getPath()) == null) {
                path = "";
            }
            giftDownloadPath = path;
        }
        String str = giftDownloadPath;
        return str == null ? "" : str;
    }

    public final <T extends hde> T getViewModel(Class<T> cls) throws IllegalArgumentException {
        cls.getClass();
        ode appViewModelProvider = getAppViewModelProvider();
        appViewModelProvider.getClass();
        wv6 wv6VarB = dka.a.b(cls);
        wv6VarB.getClass();
        cyc cycVar = appViewModelProvider.a;
        wv6VarB.getClass();
        String strN = nt2.n(wv6VarB);
        if (strN != null) {
            return (T) cycVar.b(wv6VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strN));
        }
        l10.n("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // defpackage.qde
    public pde getViewModelStore() {
        pde pdeVar = mAppViewModelStore;
        if (pdeVar != null) {
            return pdeVar;
        }
        Intrinsics.h("mAppViewModelStore");
        throw null;
    }

    public final String getWebViewFileCachePath() {
        String path;
        File cacheDir;
        Application app2 = getApp();
        if (app2 == null || (cacheDir = app2.getCacheDir()) == null || (path = cacheDir.getPath()) == null) {
            path = "";
        }
        return path.concat("/web");
    }

    public final void onCreate(Application application) {
        application.getClass();
        INSTANCE.setApp(application);
        mAppViewModelStore = new pde();
    }

    public final void setApp(Application application) {
        application.getClass();
        app = application;
    }
}
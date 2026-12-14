package com.wooya.mobile;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.net.http.HttpResponseCache;
import android.os.Build;
import android.webkit.WebView;
import com.google.android.gms.common.ConnectionResult;
import com.juxiao.library_utils.SystemUtil;
import com.juxiao.library_utils.storage.StorageType;
import com.juxiao.library_utils.storage.StorageUtil;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;
import com.netease.nimlib.sdk.mixpush.MixPushConfig;
import com.netease.nimlib.sdk.msg.MessageNotifierCustomization;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tencent.mmkv.MMKV;
import com.tencent.mmkv.MMKVLogLevel;
import com.tongdaxing.erban.libcommon.svga.d;
import com.tongdaxing.xchat_core.CoreRegisterCenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.constant.Env;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.image.MojitoCoilImageLoader;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.rxnet.RxNet;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_core.utils.adid.AdvIdUtils;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.im.ping.HttpsUtils;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.LigoDeviceUuidFactory;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import com.wooya.mobile.ui.launch.activity.NimMiddleProcessActivity;
import defpackage.bs3;
import defpackage.cyc;
import defpackage.dka;
import defpackage.dn2;
import defpackage.g08;
import defpackage.ge;
import defpackage.h7;
import defpackage.ha6;
import defpackage.ia6;
import defpackage.in2;
import defpackage.ku0;
import defpackage.kw3;
import defpackage.kyb;
import defpackage.l10;
import defpackage.lff;
import defpackage.lo4;
import defpackage.lsc;
import defpackage.mz5;
import defpackage.n0f;
import defpackage.n10;
import defpackage.n43;
import defpackage.oi4;
import defpackage.qid;
import defpackage.qk0;
import defpackage.qo;
import defpackage.qs2;
import defpackage.r5b;
import defpackage.rb2;
import defpackage.ric;
import defpackage.s36;
import defpackage.s5b;
import defpackage.sb2;
import defpackage.sxe;
import defpackage.t20;
import defpackage.ta7;
import defpackage.tb2;
import defpackage.tl8;
import defpackage.vj8;
import defpackage.w83;
import defpackage.w93;
import defpackage.wu;
import defpackage.xr8;
import defpackage.y00;
import defpackage.yv2;
import defpackage.zrd;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.a;
import kotlin.coroutines.e;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;

public class LigoLiveApplication extends Hilt_LigoLiveApplication implements kyb {
    public static LigoLiveApplication h;
    public static final Stack i = new Stack();
    public final dn2 c;
    public final ge d;
    public final ta7 e;
    public final LigoLiveApplication$messageNotifierCustomization$1 f;
    public final ta7 g;

    /* JADX WARN: Type inference failed for: r0v6, types: [com.wooya.mobile.LigoLiveApplication$messageNotifierCustomization$1] */
    public LigoLiveApplication() {
        lsc lscVarC = n0f.c();
        w93 w93Var = bs3.a;
        this.c = n43.a(e.d(w83.b, lscVarC));
        this.d = new ge(this, 2);
        this.e = a.b(new kw3(23));
        this.f = new MessageNotifierCustomization() { // from class: com.wooya.mobile.LigoLiveApplication$messageNotifierCustomization$1
            @Override // com.netease.nimlib.sdk.msg.MessageNotifierCustomization
            public String makeCategory(IMMessage iMMessage) {
                return "";
            }

            @Override // com.netease.nimlib.sdk.msg.MessageNotifierCustomization
            public String makeNotifyContent(String str, IMMessage iMMessage) {
                if ((iMMessage != null ? iMMessage.getMsgType() : null) == MsgTypeEnum.custom) {
                    MsgAttachment attachment = iMMessage.getAttachment();
                    CustomAttachment customAttachment = attachment instanceof CustomAttachment ? (CustomAttachment) attachment : null;
                    if (customAttachment != null && customAttachment.getFirst() == 6) {
                        String fromNick = iMMessage.getFromNick();
                        fromNick.getClass();
                        return fromNick;
                    }
                }
                String string = this.this$0.getString(R.string.receive_a_msg);
                string.getClass();
                return string;
            }

            @Override // com.netease.nimlib.sdk.msg.MessageNotifierCustomization
            public String makeRevokeMsgTip(String str, IMMessage iMMessage) {
                return "";
            }

            @Override // com.netease.nimlib.sdk.msg.MessageNotifierCustomization
            public String makeTicker(String str, IMMessage iMMessage) {
                if ((iMMessage != null ? iMMessage.getMsgType() : null) == MsgTypeEnum.custom) {
                    MsgAttachment attachment = iMMessage.getAttachment();
                    CustomAttachment customAttachment = attachment instanceof CustomAttachment ? (CustomAttachment) attachment : null;
                    if (customAttachment != null && customAttachment.getFirst() == 6) {
                        String fromNick = iMMessage.getFromNick();
                        fromNick.getClass();
                        return fromNick;
                    }
                }
                String string = this.this$0.getString(R.string.receive_a_msg);
                string.getClass();
                return string;
            }
        };
        this.g = a.b(new ku0(this, 15));
        h = this;
    }

    @Override // defpackage.kyb
    public final coil3.a a(Context context) {
        context.getClass();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.c(15L, timeUnit);
        builder.d(15L, timeUnit);
        builder.a(10L, timeUnit);
        builder.a = new Dispatcher(CoroutineThread.INSTANCE.getImageThreadPool());
        cyc cycVar = new cyc((Context) this);
        h7 h7Var = ha6.a;
        h7 h7Var2 = ia6.a;
        yv2 yv2Var = new yv2(200);
        lo4 lo4Var = (lo4) cycVar.d;
        lo4Var.a(ia6.a, yv2Var);
        h7 h7Var3 = ia6.h;
        Boolean bool = Boolean.TRUE;
        lo4Var.a(h7Var3, bool);
        lo4Var.a(ha6.c, bool);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        arrayList4.add(new sb2(0, new coil3.network.a(new ku0(new ku0(builder, 16), 19)), dka.a.b(zrd.class)));
        int i2 = 1;
        if (Build.VERSION.SDK_INT >= 28) {
            arrayList5.add(new rb2(new wu(), i2));
        } else {
            arrayList5.add(new rb2(new mp5(), i2));
        }
        cycVar.c = new tb2(y00.W(arrayList), y00.W(arrayList2), y00.W(arrayList3), y00.W(arrayList4), y00.W(arrayList5));
        return cycVar.a();
    }

    public final void attachBaseContext(Context context) throws RuntimeException {
        context.getClass();
        ta7 ta7Var = com.juxiao.androidx.international.utils.a.a;
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        SharedPreferences sharedPreferences = context.getSharedPreferences("internal_share_data", 0);
        sharedPreferences.getClass();
        String string = sharedPreferences.getString("userLanguage", "");
        configuration.setLocale(com.juxiao.androidx.international.utils.a.b(string != null ? string : ""));
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        contextCreateConfigurationContext.getClass();
        super/*android.content.ContextWrapper*/.attachBaseContext(contextCreateConfigurationContext);
        if (Build.VERSION.SDK_INT >= 28) {
            String processName = SystemUtil.getProcessName(context);
            if (!getPackageName().equals(processName)) {
                try {
                    WebView.setDataDirectorySuffix(processName);
                } catch (Exception unused) {
                }
            }
        }
        xr8.d(context);
    }

    @Override // com.wooya.mobile.Hilt_LigoLiveApplication
    public final void onCreate() throws IllegalArgumentException {
        String str;
        super.onCreate();
        qk0.a().n = true;
        sxe.I(this.c, null, null, new initAppCheck.1(this, (in2) null), 3);
        BaseApplication.INSTANCE.onCreate(this);
        com.hl.cocos.manager.a.b.getClass();
        com.hl.cocos.manager.a.g(this);
        if (SystemUtil.inMainProcess(this)) {
            qk0.a().n = false;
            qk0 qk0VarA = qk0.a();
            int i2 = getResources().getDisplayMetrics().widthPixels;
            qk0VarA.getClass();
            if (!(i2 > 0)) {
                l10.n("screenWidth must be > 0");
                return;
            }
            qk0VarA.h = i2;
            AdvIdUtils.INSTANCE.initAdvId(this);
            ta7 ta7Var = com.juxiao.androidx.international.utils.a.a;
            Locale locale = getResources().getConfiguration().locale;
            String country = locale.getCountry();
            country.getClass();
            n0f.g = country;
            String language = "zh";
            if (!locale.getLanguage().equals("zh")) {
                language = locale.getLanguage();
                language.getClass();
            } else if (!locale.getCountry().equals("CN")) {
                language = locale.getCountry().equals("TW") ? "tw" : "hk";
            }
            n0f.h = language;
            com.juxiao.androidx.international.utils.a.e("fa", new Locale("fa"));
            com.juxiao.androidx.international.utils.a.e("ru", new Locale("ru"));
            com.juxiao.androidx.international.utils.a.e("fr", new Locale("fr"));
            com.juxiao.androidx.international.utils.a.e("bn", new Locale("bn"));
            BasicConfig.INSTANCE.setAppContext(this);
            NetworkUtils.preloadOperator(this);
            String str2 = g08.a;
            MMKV.p(getApplicationContext(), ric.g(getFilesDir().getAbsolutePath(), "/mmkv"));
            MMKVLogLevel mMKVLogLevel = MMKVLogLevel.LevelNone;
            mMKVLogLevel.getClass();
            MMKV.u(mMKVLogLevel);
            g08.a = "tl_123456789";
            registerActivityLifecycleCallbacks(this.d);
            registerActivityLifecycleCallbacks((vj8) this.e.getValue());
            com.wooya.mobile.activity.rain.a.a.c(this);
            FirebaseStatisticManager.init(this);
            SDKOptions sDKOptions = new SDKOptions();
            sDKOptions.asyncInitSDK = true;
            sDKOptions.userInfoProvider = NimUIKit.getUserInfoProvider();
            sDKOptions.useXLog = true;
            sDKOptions.sessionReadAck = true;
            sDKOptions.disableAwake = true;
            MixPushConfig mixPushConfig = new MixPushConfig();
            mixPushConfig.fcmCertificateName = "gcm_wooya";
            sDKOptions.mixPushConfig = mixPushConfig;
            StatusBarNotificationConfig statusBarNotificationConfig = new StatusBarNotificationConfig();
            statusBarNotificationConfig.notificationEntrance = NimMiddleProcessActivity.class;
            statusBarNotificationConfig.ledARGB = -16711936;
            statusBarNotificationConfig.ledOnMs = 1000;
            statusBarNotificationConfig.ledOffMs = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
            statusBarNotificationConfig.notificationSound = "android.resource://com.netease.nim.demo/raw/msg";
            sDKOptions.statusBarNotificationConfig = statusBarNotificationConfig;
            sDKOptions.messageNotifierCustomization = this.f;
            sDKOptions.appKey = "11e9bee36b20ff6c4f85dea793ac7588";
            try {
                str = StorageUtil.getDirectoryByDirType(StorageType.TYPE_FILE) + "/nim";
            } catch (ArrayIndexOutOfBoundsException unused) {
                str = null;
            }
            sDKOptions.sdkStorageRootPath = str;
            sDKOptions.preloadAttach = true;
            sDKOptions.thumbnailSize = n10.O(this) >> 1;
            NIMClient.initV2(this, sDKOptions);
            lff.h = new t20(new qo(24), 28);
            LigoDeviceUuidFactory.INSTANCE.init(this);
            NimUIKit.init$default(null, null, 3, null);
            BasicConfig.INSTANCE.setChannel("google_play");
            Env.Companion.getInstance().init();
            try {
                HttpResponseCache.install(new File(getCacheDir(), "http"), 268435456L);
            } catch (Exception e) {
                e.printStackTrace();
            }
            CoreRegisterCenter.INSTANCE.registerCore();
            s36 s36Var = new s36();
            s36Var.b = new LinkedHashMap(0);
            r5b r5bVarInit = RxNet.Companion.init();
            r5bVarInit.a = UriProvider.JAVA_WEB_URL;
            r5bVarInit.b = s36Var;
            r5bVarInit.c = new s5b(r5bVarInit.a, r5bVarInit.b, HttpsUtils.getSslSocketFactory(null, null, new InputStream[0]), new oi4());
            sxe.I(this.c, null, null, new initInThread.1(this, (in2) null), 3);
            qs2 qs2Var = (qs2) qs2.b.getValue();
            qs2Var.getClass();
            Thread.setDefaultUncaughtExceptionHandler(qs2Var);
            IMNetEaseManager.init();
            if (!DemoCache.isInitTuring()) {
                qid.a(this);
            }
            MojitoCoilImageLoader mojitoCoilImageLoaderWith = MojitoCoilImageLoader.Companion.with(this);
            mz5 mz5Var = new mz5(16);
            mojitoCoilImageLoaderWith.getClass();
            tl8 tl8Var = tl8.d;
            tl8Var.a = mojitoCoilImageLoaderWith;
            tl8Var.b = mz5Var;
        }
    }

    public final void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        if (i2 >= 40) {
            d.b().a().g();
        }
    }
}
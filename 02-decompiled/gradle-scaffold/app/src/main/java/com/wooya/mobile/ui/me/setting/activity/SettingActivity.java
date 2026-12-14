package com.wooya.mobile.ui.me.setting.activity;

import com.wooya.mobile.R;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.c;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.constant.Env;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.roomdb.AppDatabase;
import com.tongdaxing.xchat_core.setting.ILanguageClient;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.update.CheckUpdataBean;
import com.tongdaxing.xchat_core.user.core.version.VersionsCore;
import com.tongdaxing.xchat_core.user.core.version.VersionsCoreClient;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.login.activity.LoginActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.setting.activity.AboutActivity;
import com.wooya.mobile.ui.me.setting.activity.BindPhoneOrResetPswActivity;
import com.wooya.mobile.ui.me.setting.activity.LanguageActivity;
import com.wooya.mobile.ui.me.setting.activity.SettingActivity;
import com.wooya.mobile.ui.me.setting.fragment.BindPhoneTipDialog;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import defpackage.bpb;
import defpackage.cj6;
import defpackage.di;
import defpackage.fxd;
import defpackage.gs7;
import defpackage.qc0;
import defpackage.vda;
import defpackage.y8b;
import io.reactivex.internal.observers.CallbackCompletableObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Self / Owner View Signals: logout
 * Domain Role Signals: BindPhoneOrResetPswActivity, BindPhoneTipDialog, bindPhoneTipCount, bindPhoneTipDialog
 * Key Role Branches:
 *   - L80 [Auth / Verified / Guest]: if (DemoCache.bindPhoneTipCount(fo2.c(IAuthCore.class).getCurrentUid(), 1) < 10) {
 */
public final class SettingActivity extends BaseMvpActivity<c66, MinePresenter> implements c66 {
    public static final /* synthetic */ int f = 0;
    public di d;
    public boolean c = true;
    public final ta7 e = kotlin.a.b(new y8b(11));

    public final void C1() {
        di diVar = this.d;
        if (diVar != null) {
            CommonViewExtKt.setGone(diVar.j);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void P0() {
        if (this.c) {
            this.c = false;
            if (DemoCache.bindPhoneTipCount(fo2.c(IAuthCore.class).getCurrentUid(), 1) < 10) { // [ROLE: Auth / Verified / Guest]
                Bundle bundleF = gs7.f(1, "type");
                BindPhoneTipDialog bindPhoneTipDialog = new BindPhoneTipDialog();
                bindPhoneTipDialog.setArguments(bundleF);
                bindPhoneTipDialog.show(getSupportFragmentManager(), "BindPhoneTipDialog");
            }
        }
        di diVar = this.d;
        if (diVar != null) {
            CommonViewExtKt.setVisible(diVar.j);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @co2(coreClientClass = ILanguageClient.class)
    public final void languageModify() {
        finish();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        di diVarInflate = di.inflate(getLayoutInflater());
        diVarInflate.getClass();
        this.d = diVarInflate;
        setContentView(diVarInflate.getRoot());
        di diVar = this.d;
        if (diVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = diVar.h;
        appToolBar.getClass();
        back(appToolBar);
        fo2.c(VersionsCore.class).checkVersion();
        di diVar2 = this.d;
        if (diVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        diVar2.m.setText("V" + BasicConfig.getLocalVersionName(this));
        di diVar3 = this.d;
        if (diVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        diVar3.i.setOnClickListener(new View.OnClickListener() { // from class: uob
            public final void onClick(View view) {
                int i = SettingActivity.f;
                SettingActivity settingActivity = this.a;
                settingActivity.startActivity(new Intent(settingActivity, LanguageActivity.class));
            }
        });
        di diVar4 = this.d;
        if (diVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        diVar4.e.setOnClickListener(new View.OnClickListener() { // from class: wob
            public final void onClick(View view) {
                int i = SettingActivity.f;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_settings_login_settings);
                SettingActivity settingActivity = this.a;
                settingActivity.startActivity(new Intent(settingActivity, BindPhoneOrResetPswActivity.class));
            }
        });
        di diVar5 = this.d;
        if (diVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        diVar5.c.setOnClickListener(new View.OnClickListener() { // from class: xob
            public final void onClick(View view) {
                int i = SettingActivity.f;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_settings_clear_cache);
                SettingActivity settingActivity = this.a;
                settingActivity.addDisposable(f69.just(settingActivity.getApplicationContext()).subscribeOn(CoroutineThread.getRxJavaIo()).subscribe(new vda(new x5b(19), 24)));
                settingActivity.getMvpPresenter().getClass();
                MinePresenter.h();
                settingActivity.toast(settingActivity.getString(R.string.setting_clears_success));
            }
        });
        di diVar6 = this.d;
        if (diVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        diVar6.c.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.wooya.mobile.ui.me.setting.activity.b
            public final boolean onLongClick(View view) {
                int i = SettingActivity.f;
                DemoCache.cleanDebug();
                io.reactivex.internal.operators.completable.b bVarD = AppDatabase.Companion.getDatabase().roomTipInfoDao().deleteAll().d(CoroutineThread.getRxJavaIo());
                CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(new vda(new x5b(20), 25), new bv2(3));
                bVarD.b(callbackCompletableObserver);
                SettingActivity settingActivity = this.a;
                settingActivity.addDisposable(callbackCompletableObserver);
                settingActivity.addDisposable(f69.just(settingActivity.getApplicationContext()).subscribeOn(CoroutineThread.getRxJavaIo()).subscribe(new vda(new x5b(21), 26)));
                CoroutineScopeExtKt.launchIo$default(c.a(settingActivity), (dp2) null, new SettingActivity$onCreate$5$4(settingActivity, null), 1, (Object) null);
                settingActivity.getMvpPresenter().getClass();
                MinePresenter.h();
                settingActivity.toast(settingActivity.getString(R.string.setting_clears_success));
                return true;
            }
        });
        di diVar7 = this.d;
        if (diVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        diVar7.a.setOnClickListener(new View.OnClickListener() { // from class: yob
            public final void onClick(View view) {
                SettingActivity settingActivity = this.a;
                di diVar8 = settingActivity.d;
                if (diVar8 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setGone(diVar8.d);
                settingActivity.startActivity(new Intent(settingActivity, AboutActivity.class));
            }
        });
        di diVar8 = this.d;
        if (diVar8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        diVar8.k.setOnClickListener(new View.OnClickListener() { // from class: zob
            public final void onClick(View view) {
                int i = SettingActivity.f;
                String str = BaseUrl.USER_AGREEMENT;
                int i2 = CommonWebViewActivity.S;
                f18.H0(this.a, str);
            }
        });
        di diVar9 = this.d;
        if (diVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        diVar9.f.setOnClickListener(new View.OnClickListener() { // from class: apb
            public final void onClick(View view) {
                int i = SettingActivity.f;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_settings_logout);
                final SettingActivity settingActivity = this.a;
                settingActivity.getDialogManager().q(settingActivity.getString(R.string.setting_logout), true);
                String access_token = fo2.c(IAuthCore.class).getCurrentAccount().getAccess_token();
                if (StringUtils.isNotEmpty(access_token)) {
                    fo2.c(IAuthCore.class).accLogout(access_token, new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.setting.activity.SettingActivity$exitAccount$1
                        public final void onFailure(int i2, String str) {
                            str.getClass();
                        }

                        public final void onFinish() {
                            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                            SettingActivity settingActivity2 = settingActivity;
                            if (currentRoomInfo != null) {
                                int i2 = SettingActivity.f;
                                ((com.wooya.mobile.room.model.a) settingActivity2.e.getValue()).g((mi1) null);
                            }
                            DemoCache.setShowNewUser(false);
                            ku5 ku5Var = ju5.b;
                            if (ku5Var != null) {
                                ku5Var.a();
                            }
                            fo2.c(IAuthCore.class).logout();
                            ReUsedSocketFactory.destroy();
                            settingActivity2.getDialogManager().b();
                            BranchTrackManager.logout();
                            int i3 = LoginActivity.k;
                            settingActivity2.startActivity(new Intent(settingActivity2, LoginActivity.class));
                            settingActivity2.finish();
                        }

                        public final void onSuccess(String str, Object obj) {
                            str.getClass();
                        }
                    });
                }
            }
        });
        di diVar10 = this.d;
        if (diVar10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        diVar10.l.setText(Env.Companion.getInstance().getCurrentContext());
        di diVar11 = this.d;
        if (diVar11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(diVar11.g, new bpb(this, 0));
        di diVar12 = this.d;
        if (diVar12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        diVar12.b.setOnClickListener(new View.OnClickListener() { // from class: cpb
            public final void onClick(View view) {
                int i = SettingActivity.f;
                int i2 = CommonWebViewActivity.S;
                f18.H0(this.a, BaseUrl.CHILD_AGREEMENT);
            }
        });
        BaseApplication.INSTANCE.getViewModel(AppViewModel.class).getDotList().e(this, new qc0(22, new bpb(this, 1)));
    }

    public final void onResume() {
        super.onResume();
        final MinePresenter mvpPresenter = getMvpPresenter();
        fxd fxdVar = mvpPresenter.a;
        HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$isPhone$1
            public final void onFailure(int i, String str) {
                MinePresenter minePresenter = mvpPresenter;
                if (minePresenter.getMvpView() != null) {
                    c66 mvpView = minePresenter.getMvpView();
                    mvpView.getClass();
                    gs7.c(mvpView, minePresenter).P0();
                }
            }

            public final void onSuccess(String str, Object obj) {
                MinePresenter minePresenter = mvpPresenter;
                if (minePresenter.getMvpView() != null) {
                    c66 mvpView = minePresenter.getMvpView();
                    mvpView.getClass();
                    mvpView.C1();
                }
            }
        };
        fxdVar.getRequest(UriProvider.isPhones(), fxdVar.getDefaultParams(), httpRequestCallBack);
    }

    @co2(coreClientClass = VersionsCoreClient.class)
    public final void onVersionUpdateDialog(final CheckUpdataBean checkUpdataBean) {
        if (checkUpdataBean == null) {
            return;
        }
        di diVar = this.d;
        if (diVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        diVar.m.setText(checkUpdataBean.getVersion());
        int i = 1;
        if (checkUpdataBean.getStatus() == 1) {
            toast(getString(R.string.setting_is_latest_version));
            return;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this, 5).setTitle(getString(R.string.app_update_remind)).setMessage(TextUtils.isEmpty(checkUpdataBean.getUpdateVersionDesc()) ? checkUpdataBean.getVersionDesc() : checkUpdataBean.getUpdateVersionDesc()).setPositiveButton(getString(R.string.app_update_btn), new DialogInterface.OnClickListener() { // from class: vob
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = SettingActivity.f;
                String downloadUrl = checkUpdataBean.getDownloadUrl();
                if (TextUtils.isEmpty(downloadUrl)) {
                    downloadUrl = "https://www.baidu.com/";
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(downloadUrl));
                this.startActivity(intent);
            }
        }).setNegativeButton(getString(R.string.cancel), new cj6(i)).create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.setCancelable(true);
        alertDialogCreate.show();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
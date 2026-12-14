package com.wooya.mobile.ui;

import com.wooya.mobile.R;

import android.animation.AnimatorSet;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a0;
import androidx.lifecycle.Lifecycle$State;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppGlobalVariableKt;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.ActivityExtKt;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.home.BannerInfo;
import com.tongdaxing.xchat_core.home.BirthDayRewardAllBean;
import com.tongdaxing.xchat_core.home.MascotInfoBean;
import com.tongdaxing.xchat_core.home.NewUserPackInfoBean;
import com.tongdaxing.xchat_core.home.NewUserPackItemBean;
import com.tongdaxing.xchat_core.home.OneYearRewardBean;
import com.tongdaxing.xchat_core.home.ThemeConfigBean;
import com.tongdaxing.xchat_core.home.ThemeConfigJsonBean;
import com.tongdaxing.xchat_core.home.UserInviteRewardBean;
import com.tongdaxing.xchat_core.home.UserMainRewardBean;
import com.tongdaxing.xchat_core.home.signin.SignInAwardsResultBean;
import com.tongdaxing.xchat_core.home.signin.SignPanelsBean;
import com.tongdaxing.xchat_core.home.view.IMainView;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginClient;
import com.tongdaxing.xchat_core.initial.ClientConfigure;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoHelper;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.face.IFaceCoreClient;
import com.tongdaxing.xchat_core.setting.ILanguageClient;
import com.tongdaxing.xchat_core.user.bean.update.CheckUpdataBean;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.user.core.version.VersionsCore;
import com.tongdaxing.xchat_core.user.core.version.VersionsCoreClient;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.wooya.mobile.presenter.home.MainPresenter;
import com.wooya.mobile.room.avroom.other.f;
import com.wooya.mobile.service.DaemonService;
import com.wooya.mobile.ui.MainActivity;
import com.wooya.mobile.ui.home.dialog.ActivityBannerDialog;
import com.wooya.mobile.ui.home.dialog.AppUpdateDetailDialog;
import com.wooya.mobile.ui.home.dialog.InviteInputCodeDialog;
import com.wooya.mobile.ui.home.dialog.NewUserPackDialog;
import com.wooya.mobile.ui.home.dialog.OneYearHappyDialog;
import com.wooya.mobile.ui.home.dialog.SignInAwardsDialog;
import com.wooya.mobile.ui.home.dialog.UserBirthdayDialog;
import com.wooya.mobile.ui.home.fragment.discover.DiscoverMainFragment;
import com.wooya.mobile.ui.home.fragment.live.LivePagerFragment;
import com.wooya.mobile.ui.login.activity.LoginActivity;
import com.wooya.mobile.ui.me.setting.fragment.BindPhoneTipDialog;
import com.wooya.mobile.ui.widget.home.MascotsChatView;
import com.wooya.mobile.ui.widget.tab.TabView;
import com.wooya.mobile.ui.widget.view.AutoPrintAnimTextView;
import defpackage.aoe;
import defpackage.boe;
import defpackage.ce9;
import defpackage.cf5;
import defpackage.co2;
import defpackage.cv3;
import defpackage.d60;
import defpackage.df;
import defpackage.df6;
import defpackage.dp2;
import defpackage.e3c;
import defpackage.ef6;
import defpackage.ev2;
import defpackage.fo2;
import defpackage.fzc;
import defpackage.ih7;
import defpackage.in2;
import defpackage.j1;
import defpackage.jo;
import defpackage.jy0;
import defpackage.k04;
import defpackage.lff;
import defpackage.lp7;
import defpackage.n50;
import defpackage.np2;
import defpackage.nq6;
import defpackage.nt2;
import defpackage.o08;
import defpackage.o20;
import defpackage.pc5;
import defpackage.q08;
import defpackage.qo;
import defpackage.ric;
import defpackage.sv8;
import defpackage.sxe;
import defpackage.ta7;
import defpackage.tg;
import defpackage.u08;
import defpackage.u56;
import defpackage.ug;
import defpackage.vm7;
import defpackage.w08;
import defpackage.wt6;
import defpackage.wxb;
import defpackage.x08;
import defpackage.y42;
import defpackage.z42;
import defpackage.zk3;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.single.c;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(MainPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View, Authenticated / Verified / Phone-Bound vs Guest
 * Self / Owner View Signals: getCurrentUserId, logout
 * Domain Role Signals: BindPhoneTipDialog, bindPhoneTipCount
 * Key Role Branches:
 *   - L182 [Auth / Verified / Guest]: if (DemoCache.bindPhoneTipCount(iAuthCore.getCurrentUid(), 0) >= 10 || iAuthCore.isAutoLogin() |
 */
public final class MainActivity extends Hilt_MainActivity<IMainView, MainPresenter> implements IMainView, fzc, o20 {
    public static final Set q = n50.V(new Integer[]{1, 2, 32, Integer.valueOf(RoomEvent.SOLO_ROOM_SWITCH_BACKGROUND_TIMEOUT), Integer.valueOf(RoomEvent.ENTER_ROOM_UNDONE), 33});
    public static boolean r;
    public ug f;
    public int g;
    public boolean h;
    public df i;
    public boolean j;
    public nq6 m;
    public boolean o;
    public final ta7 k = a.b(new o08(this, 0));
    public final ArrayDeque l = new ArrayDeque();
    public final ta7 n = a.b(new o08(this, 1));
    public final x08 p = new x08(this);

    public final void B1() {
        getMainLooper().getQueue().removeIdleHandler(this.p);
        long[] jArr = DaemonService.b;
        e90.e0(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G1() throws IllegalStateException {
        UserInfo cacheLoginUserInfo;
        String str;
        String vapUrl;
        String vapUrl2;
        ArrayDeque arrayDeque = this.l;
        List list = (List) arrayDeque.pollFirst();
        if (list == null || list.isEmpty()) {
            IAuthCore iAuthCore = (IAuthCore) fo2.c(IAuthCore.class);
            if (DemoCache.bindPhoneTipCount(iAuthCore.getCurrentUid(), 0) >= 10 || iAuthCore.isAutoLogin() || !((cacheLoginUserInfo = ((IUserCore) fo2.c(IUserCore.class)).getCacheLoginUserInfo()) == null || (str = cacheLoginUserInfo.phone) == null || !StringsKt.D(str, "-", false))) {
                X0();
                return;
            } else {
                ((MainPresenter) getMvpPresenter()).isPhone();
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            BannerInfo bannerInfo = (BannerInfo) obj;
            bannerInfo.getClass();
            if (bannerInfo.getPopupShow() == 2 && bannerInfo.getPopupType() == 2 && (vapUrl2 = bannerInfo.getVapUrl()) != null && vapUrl2.length() != 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            ActivityBannerDialog activityBannerDialog = new ActivityBannerDialog();
            Bundle bundle = new Bundle();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(list);
            Unit unit = Unit.a;
            bundle.putParcelableArrayList("list", arrayList2);
            activityBannerDialog.setArguments(bundle);
            showDialogFragment(activityBannerDialog);
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            BannerInfo bannerInfo2 = (BannerInfo) obj2;
            bannerInfo2.getClass();
            if (bannerInfo2.getPopupShow() != 2 || bannerInfo2.getPopupType() != 2 || (vapUrl = bannerInfo2.getVapUrl()) == null || vapUrl.length() == 0) {
                arrayList3.add(obj2);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayDeque.addFirst(arrayList3);
        }
        e18.F(arrayList).show(getSupportFragmentManager(), "ActivityBannerVapDialog");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L1() {
        FirebaseStatisticManager.onFirebaseEvent("Click_live_icon");
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null || !currentRoomInfo.isAudioLiveRoom()) {
            mxa.q(this, ((MainPresenter) getMvpPresenter()).getCurrentUserId(), 6, (String) null, (Bundle) null, RoomEvent.ROOM_EVENT_BEAN_BANNER);
        } else {
            getDialogManager().m(getString(R.string.audio_minimize_open_live_preview_tips), true, new p08(this));
        }
    }

    public final void R0(boolean z) {
        sv8 appTheme;
        ThemeConfigBean themeConfigBean;
        String bottomDebutIcon;
        nt2 zneVar;
        nt2 zneVar2;
        ThemeConfigJsonBean colorBean;
        nt2 zneVar3;
        nt2 zneVar4;
        nt2 zneVar5;
        nt2 zneVar6;
        if (z) {
            u1().i.setImageResource(R.mipmap.icon_main_start_room);
        } else {
            AppViewModel appViewModel = (AppViewModel) BaseApplication.INSTANCE.getViewModel(AppViewModel.class);
            if (appViewModel != null && (appTheme = appViewModel.getAppTheme()) != null && (themeConfigBean = (ThemeConfigBean) appTheme.d()) != null && (bottomDebutIcon = themeConfigBean.getBottomDebutIcon()) != null && bottomDebutIcon.length() > 0) {
                com.tongdaxing.erban.libcommon.glide.a.E(u1().i, themeConfigBean.getBottomDebutIcon(), R.mipmap.icon_main_start_room);
            }
        }
        u1().b.setBackgroundColor(z ? -16777216 : 0);
        if (z) {
            Window window = getWindow();
            e3c e3cVar = new e3c(getWindow().getDecorView());
            int i = Build.VERSION.SDK_INT;
            if (i >= 35) {
                zneVar5 = new boe(window, e3cVar);
            } else if (i >= 30) {
                zneVar5 = new aoe(window, e3cVar);
            } else {
                zneVar5 = i >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
            }
            zneVar5.M(false);
            Window window2 = getWindow();
            e3c e3cVar2 = new e3c(getWindow().getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                zneVar6 = new boe(window2, e3cVar2);
            } else if (i2 >= 30) {
                zneVar6 = new aoe(window2, e3cVar2);
            } else {
                zneVar6 = i2 >= 26 ? new zne(window2, e3cVar2) : new yne(window2, e3cVar2);
            }
            zneVar6.L(false);
            return;
        }
        ThemeConfigBean themeConfigBean2 = (ThemeConfigBean) AppViewModel.Companion.get().getAppTheme().d();
        if (themeConfigBean2 == null || (colorBean = themeConfigBean2.getColorBean()) == null) {
            Window window3 = getWindow();
            e3c e3cVar3 = new e3c(getWindow().getDecorView());
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 35) {
                zneVar = new boe(window3, e3cVar3);
            } else if (i3 >= 30) {
                zneVar = new aoe(window3, e3cVar3);
            } else {
                zneVar = i3 >= 26 ? new zne(window3, e3cVar3) : new yne(window3, e3cVar3);
            }
            zneVar.M(true);
            Window window4 = getWindow();
            e3c e3cVar4 = new e3c(getWindow().getDecorView());
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 35) {
                zneVar2 = new boe(window4, e3cVar4);
            } else if (i4 >= 30) {
                zneVar2 = new aoe(window4, e3cVar4);
            } else {
                zneVar2 = i4 >= 26 ? new zne(window4, e3cVar4) : new yne(window4, e3cVar4);
            }
            zneVar2.L(true);
            return;
        }
        Window window5 = getWindow();
        e3c e3cVar5 = new e3c(getWindow().getDecorView());
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 35) {
            zneVar3 = new boe(window5, e3cVar5);
        } else if (i5 >= 30) {
            zneVar3 = new aoe(window5, e3cVar5);
        } else {
            zneVar3 = i5 >= 26 ? new zne(window5, e3cVar5) : new yne(window5, e3cVar5);
        }
        zneVar3.M(colorBean.getStatusBar() == 1);
        Window window6 = getWindow();
        e3c e3cVar6 = new e3c(getWindow().getDecorView());
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 35) {
            zneVar4 = new boe(window6, e3cVar6);
        } else if (i6 >= 30) {
            zneVar4 = new aoe(window6, e3cVar6);
        } else {
            zneVar4 = i6 >= 26 ? new zne(window6, e3cVar6) : new yne(window6, e3cVar6);
        }
        zneVar4.L(colorBean.getBottomBar() == 1);
    }

    @Override // defpackage.o20
    public final void U(String str) throws RuntimeException {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        startActivity(intent);
        o1("appUpdateDetailDialogDelegateOnUpgradeSelected");
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    public final void X0() {
        if (DemoCache.isShowRelationYearDialogToday(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid())) {
            return;
        }
        Fragment fragmentE = getSupportFragmentManager().E("HomeLivePagerFragment");
        LivePagerFragment livePagerFragment = fragmentE instanceof LivePagerFragment ? (LivePagerFragment) fragmentE : null;
        if (livePagerFragment != null) {
            if (livePagerFragment.c == null) {
                livePagerFragment.o = true;
            } else if (livePagerFragment.Z6()) {
                livePagerFragment.g7();
            }
        }
    }

    @Override // defpackage.o20
    public final void a0() {
        d1();
    }

    public final void b1() {
        VersionsCore versionsCore = (VersionsCore) fo2.c(VersionsCore.class);
        int i = 0;
        c cVar = new c(new wxb(Boolean.TRUE), new lp7(new jo(versionsCore, 18), 2), i);
        int i2 = 5;
        c cVar2 = new c(cVar, new lp7(new cv3(i2, this, versionsCore), 3), i);
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new lp7(new qo(28), 4), new lp7(new qo(29), i2));
        cVar2.d(consumerSingleObserver);
        addDisposable(consumerSingleObserver);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d1() {
        UserInviteRewardBean userInviteRewardBean;
        ta7 ta7Var = this.k;
        List list = (List) ta7Var.getValue();
        if (list == null || list.isEmpty()) {
            ((MainPresenter) getMvpPresenter()).getNewUserInviteInputCode();
            return;
        }
        List list2 = (List) ta7Var.getValue();
        if (list2 == null || (userInviteRewardBean = (UserInviteRewardBean) CollectionsKt.N(0, list2)) == null) {
            return;
        }
        gw6.F(userInviteRewardBean).show(getSupportFragmentManager(), "InviteRewardDialog");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    @Override // defpackage.fzc
    public final void g(int i) throws IllegalStateException, IllegalArgumentException {
        boolean z;
        Fragment fragment;
        if (i < 0 || i >= 4) {
            z = true;
        } else {
            a0 supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.a aVarF = zk3.f(supportFragmentManager, supportFragmentManager);
            aVarF.p = true;
            Fragment fragmentE = supportFragmentManager.E("HomeLivePagerFragment");
            Fragment fragmentE2 = supportFragmentManager.E("DiscoverMainFragment");
            Fragment fragmentE3 = supportFragmentManager.E("MessageListFragment");
            Fragment fragmentE4 = supportFragmentManager.E("MineCenterFragment");
            if (i == 0) {
                fragment = fragmentE;
            } else if (i != 1) {
                fragment = i != 2 ? fragmentE4 : fragmentE3;
            } else {
                fragment = fragmentE2;
            }
            if (i != this.g || fragment == null || fragment.isHidden()) {
                wt6.F("MainActivityExt", ric.b(i, "MainActivity onTabItemSelected "), 703);
                ArrayList arrayListU = n50.u(new Fragment[]{fragmentE, fragmentE2, fragmentE3, fragmentE4});
                ArrayList<Fragment> arrayList = new ArrayList();
                for (Object obj : arrayListU) {
                    if (((Fragment) obj) != fragment) {
                        arrayList.add(obj);
                    }
                }
                for (Fragment fragment2 : arrayList) {
                    if (!fragment2.isHidden()) {
                        aVarF.m(fragment2);
                    }
                    aVarF.o(fragment2, Lifecycle$State.STARTED);
                }
                if (i != 0) {
                    z = true;
                    if (i == 1) {
                        Intent intent = getIntent();
                        if (!intent.hasExtra("index_sub")) {
                            intent = null;
                        }
                        int intExtra = intent != null ? intent.getIntExtra("index_sub", -1) : -1;
                        if (fragmentE2 == null) {
                            Integer numValueOf = Integer.valueOf(intExtra);
                            if (intExtra < 0 || intExtra >= 4) {
                                numValueOf = null;
                            }
                            fragmentE2 = zk6.M(numValueOf != null ? numValueOf.intValue() : 0);
                            aVarF.d(R.id.main_fragment, fragmentE2, "DiscoverMainFragment", 1);
                        } else if (intExtra >= 0 && intExtra < 4) {
                            DiscoverMainFragment discoverMainFragment = fragmentE2 instanceof DiscoverMainFragment ? (DiscoverMainFragment) fragmentE2 : null;
                            if (discoverMainFragment != null) {
                                discoverMainFragment.V6(intExtra);
                            }
                        }
                        fragmentE4 = fragmentE2;
                    } else if (i == 2) {
                        if (fragmentE3 == null) {
                            fragmentE3 = l06.G();
                            aVarF.d(R.id.main_fragment, fragmentE3, "MessageListFragment", 1);
                        }
                        fragmentE4 = fragmentE3;
                    } else if (fragmentE4 == null) {
                        fragmentE4 = uhf.z();
                        aVarF.d(R.id.main_fragment, fragmentE4, "MineCenterFragment", 1);
                    }
                    z = true;
                } else {
                    if (fragmentE == null) {
                        int intExtra2 = getIntent().getIntExtra("index_sub", 0);
                        fragmentE = new LivePagerFragment();
                        Bundle bundle = new Bundle();
                        bundle.putInt("lastSelectTabId", intExtra2);
                        fragmentE.setArguments(bundle);
                        z = true;
                        aVarF.d(R.id.main_fragment, fragmentE, "HomeLivePagerFragment", 1);
                    } else {
                        z = true;
                    }
                    fragmentE4 = fragmentE;
                }
                aVarF.q(fragmentE4);
                aVarF.o(fragmentE4, Lifecycle$State.RESUMED);
                aVarF.p(fragmentE4);
                aVarF.i(z, z);
                this.g = i;
            } else {
                z = true;
            }
        }
        R0((i == z && u1().f.getVideoMode()) ? z : false);
        if (i == z) {
            u1().f.post(new j1(this, 12));
        }
        LinkedHashMap linkedHashMap = com.wooya.mobile.ui.dynamic.utils.a.a;
        boolean z2 = i == z ? z : false;
        if (isDestroyed() || isFinishing() || ActivityExtKt.getDecorView(this) == null) {
            return;
        }
        FrameLayout decorView = ActivityExtKt.getDecorView(this);
        k04 k04VarFindViewById = decorView != null ? decorView.findViewById(R.id.dynamic_activity_gift_layout) : null;
        if (z2) {
            if (k04VarFindViewById != null) {
                k04VarFindViewById.setVisibility(0);
            }
        } else if (k04VarFindViewById != null) {
            k04VarFindViewById.setVisibility(4);
        }
    }

    @Override // com.tongdaxing.xchat_core.home.view.IMainView
    public final void getSignInTaskSuccess(SignPanelsBean signPanelsBean) throws IllegalStateException {
        if (signPanelsBean == null) {
            s1();
            return;
        }
        if (signPanelsBean.hasSignToday()) {
            s1();
            return;
        }
        Fragment fragmentE = getSupportFragmentManager().E("HomeLivePagerFragment");
        LivePagerFragment livePagerFragment = fragmentE instanceof LivePagerFragment ? (LivePagerFragment) fragmentE : null;
        if (livePagerFragment != null) {
            livePagerFragment.i7(true);
        }
        if (DemoCache.isShowSignTaskToday(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid())) {
            s1();
        } else {
            DemoCache.savaShowSignTaskToday(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid());
            showDialogFragment(hda.H(signPanelsBean));
        }
    }

    @Override // com.tongdaxing.xchat_core.home.view.IMainView
    public final void getUserRewardDataSuccess(UserMainRewardBean userMainRewardBean) throws IllegalStateException {
        if (userMainRewardBean != null && userMainRewardBean.getBirthFlag() == 1) {
            u1().d.setImageResource(R.mipmap.ic_main_birthday);
            CommonViewExtKt.setVisible(u1().d);
        }
        if ((userMainRewardBean != null ? userMainRewardBean.getAnnPrize() : null) != null) {
            OneYearRewardBean annPrize = userMainRewardBean.getAnnPrize();
            annPrize.getClass();
            BirthDayRewardAllBean birthPrize = userMainRewardBean.getBirthPrize();
            Bundle bundle = new Bundle();
            bundle.putParcelable("data", annPrize);
            bundle.putParcelable("next", birthPrize);
            OneYearHappyDialog oneYearHappyDialog = new OneYearHappyDialog();
            oneYearHappyDialog.setArguments(bundle);
            oneYearHappyDialog.show(getSupportFragmentManager(), "OneYearHappyDialog");
            return;
        }
        if ((userMainRewardBean != null ? userMainRewardBean.getBirthPrize() : null) == null) {
            b1();
            return;
        }
        BirthDayRewardAllBean birthPrize2 = userMainRewardBean.getBirthPrize();
        birthPrize2.getClass();
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("data", birthPrize2);
        UserBirthdayDialog userBirthdayDialog = new UserBirthdayDialog();
        userBirthdayDialog.setArguments(bundle2);
        userBirthdayDialog.show(getSupportFragmentManager(), "UserBirthdayDialog");
    }

    @Override // androidx.core.app.ComponentActivity, defpackage.o20
    public final void h0() {
        o1("appUpdateDetailDialogDelegateOnUpgradeDismiss");
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public final boolean handleBack() {
        nq6 nq6Var = this.m;
        if (nq6Var == null || !nq6Var.isActive()) {
            this.m = CoroutineScopeExtKt.launchIo$default((np2) d60.v(AppViewModel.Companion.get()), (dp2) null, (Function2) new handleBack.1((in2) null), 1, (Object) null);
        }
        moveTaskToBack(true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @co2(coreClientClass = ILanguageClient.class)
    public final void languageModify() {
        ((MainPresenter) getMvpPresenter()).exitRoom();
        o1(ILanguageClient.languageModify);
    }

    @Override // defpackage.fzc
    public final void n(int i) throws IllegalStateException {
        DiscoverMainFragment discoverMainFragment;
        Intent intent = getIntent();
        if (!intent.hasExtra("index_sub")) {
            intent = null;
        }
        int intExtra = intent != null ? intent.getIntExtra("index_sub", -1) : -1;
        if (i == 0) {
            Fragment fragmentE = getSupportFragmentManager().E("HomeLivePagerFragment");
            LivePagerFragment livePagerFragment = fragmentE instanceof LivePagerFragment ? (LivePagerFragment) fragmentE : null;
            if (livePagerFragment != null && !livePagerFragment.isHidden() && livePagerFragment.Z6()) {
                pc5 pc5Var = livePagerFragment.d;
                if (pc5Var == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                DiscoverMainFragment discoverMainFragmentU6 = livePagerFragment.U6(pc5Var.m.getCurrentItem());
                discoverMainFragment = discoverMainFragmentU6 instanceof u56 ? (u56) discoverMainFragmentU6 : null;
                if (discoverMainFragment != null) {
                    discoverMainFragment.N4();
                }
            }
        } else if (i == 1) {
            DiscoverMainFragment discoverMainFragmentE = getSupportFragmentManager().E("DiscoverMainFragment");
            discoverMainFragment = discoverMainFragmentE instanceof DiscoverMainFragment ? discoverMainFragmentE : null;
            if (discoverMainFragment != null && !discoverMainFragment.isHidden()) {
                if (intExtra >= 0) {
                    discoverMainFragment.V6(intExtra);
                }
                discoverMainFragment.N4();
            }
        }
        getIntent().removeExtra("index_sub");
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public final boolean needMarginBottomBar() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o1(String str) {
        wt6.Y(this.TAG, "finish:".concat(str), 703);
        MainPresenter mainPresenter = (MainPresenter) getMvpPresenter();
        if (mainPresenter != null) {
            mainPresenter.exitRoom();
        }
        finish();
    }

    @Override // com.wooya.mobile.ui.Hilt_MainActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onCreate(Bundle bundle) throws NullPointerException {
        sv8 appTheme;
        vm7 dotList;
        super.onCreate(bundle);
        df dfVarInflate = df.inflate(getLayoutInflater());
        dfVarInflate.getClass();
        this.i = dfVarInflate;
        setContentView((View) dfVarInflate.h);
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt("key_main_position")) : null;
        final int i = 0;
        int intExtra = getIntent().getIntExtra("index", 0);
        if (numValueOf != null) {
            intExtra = numValueOf.intValue();
        }
        Integer numValueOf2 = Integer.valueOf(intExtra);
        final int i2 = 4;
        if (intExtra < 0 || intExtra >= 4) {
            numValueOf2 = null;
        }
        this.g = numValueOf2 != null ? numValueOf2.intValue() : 0;
        if (bundle != null) {
            getIntent().removeExtra("index");
            getIntent().removeExtra("index_sub");
        }
        final int i3 = 2;
        this.f = registerForActivityResult(new tg(i3), new df6(9));
        BranchTrackManager.createLoginEvent();
        AppCompatImageView appCompatImageView = u1().i;
        appCompatImageView.setOnClickListener(new u08(appCompatImageView, this));
        u1().d.setOnClickListener(new View.OnClickListener() { // from class: s08
            public final void onClick(View view) {
                Set set = MainActivity.q;
                FirebaseStatisticManager.onFirebaseEvent("Click_the_cake_icon_1660");
                ta7 ta7Var = this.a.n;
                ((AnimatorSet) ta7Var.getValue()).cancel();
                ((AnimatorSet) ta7Var.getValue()).start();
            }
        });
        if (!DemoCache.isRequestMainPermissionToday() && Build.VERSION.SDK_INT < 33) {
            ArrayList arrayListD = y42.d("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
            df6 df6Var = new df6(10);
            String[] strArr = (String[]) arrayListD.toArray(new String[0]);
            checkPermission(df6Var, R.string.ask_again, (String[]) Arrays.copyOf(strArr, strArr.length));
            DemoCache.updateRequestMainPermissionToday();
        }
        TabView tabView = u1().f;
        tabView.set_delegate(this);
        tabView.J(this.g);
        if (getIntent().getBooleanExtra("EXTRA_CHECK_USER", false)) {
            IUserCore iUserCore = (IUserCore) fo2.c(IUserCore.class);
            if (iUserCore != null) {
                iUserCore.checkUserInfoValid(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentAccount(), new checkUserInfoValid.1(this));
            }
        } else {
            lff.y(this);
        }
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        ih7 ih7VarA = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent(AppFlowBus.BUS_EVENT_UP_LOG);
        final int i4 = 3;
        sxe.I(ih7VarA, null, null, new MainActivity$onCreate$$inlined$observe$1(AppFlowBus.BUS_EVENT_UP_LOG, null, this), 3);
        BaseApplication baseApplication = BaseApplication.INSTANCE;
        AppViewModel appViewModel = (AppViewModel) baseApplication.getViewModel(AppViewModel.class);
        if (appViewModel != null && (dotList = appViewModel.getDotList()) != null) {
            dotList.e(this, new jy0(i3, new q08(this, 17)));
        }
        AppViewModel appViewModel2 = (AppViewModel) baseApplication.getViewModel(AppViewModel.class);
        if (appViewModel2 != null && (appTheme = appViewModel2.getAppTheme()) != null) {
            appTheme.e(this, new jy0(i3, new q08(this, 18)));
        }
        getSupportFragmentManager().g0("NewUserPackDialog_RESULT", this, new cf5(this) { // from class: n08
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.cf5
            public final void h(Bundle bundle2, String str) throws IllegalStateException {
                Parcelable parcelable;
                int i5 = i;
                MainActivity mainActivity = this.b;
                switch (i5) {
                    case 0:
                        Set set = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getSignInTask();
                        break;
                    case 1:
                        Set set2 = MainActivity.q;
                        ArrayList parcelableArrayList = bundle2.getParcelableArrayList("SignInTaskDialog_RESULT_DATA");
                        if (parcelableArrayList != null) {
                            Parcelable parcelableE = mainActivity.getSupportFragmentManager().E("HomeLivePagerFragment");
                            parcelable = parcelableE instanceof LivePagerFragment ? (LivePagerFragment) parcelableE : null;
                            if (parcelable != null) {
                                parcelable.i7(false);
                            }
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelableArrayList("list", parcelableArrayList);
                            bundle3.putBoolean("setResult", true);
                            SignInAwardsDialog signInAwardsDialog = new SignInAwardsDialog();
                            signInAwardsDialog.setArguments(bundle3);
                            mainActivity.showDialogFragment(signInAwardsDialog);
                        } else {
                            mainActivity.s1();
                        }
                        break;
                    case 2:
                        Set set3 = MainActivity.q;
                        mainActivity.s1();
                        break;
                    case 3:
                        Set set4 = MainActivity.q;
                        Parcelable parcelable2 = bundle2.getParcelable("OneYearHappyDialog_DATA");
                        parcelable = parcelable2 instanceof BirthDayRewardAllBean ? (BirthDayRewardAllBean) parcelable2 : null;
                        if (parcelable != null) {
                            Bundle bundle4 = new Bundle();
                            bundle4.putParcelable("data", parcelable);
                            UserBirthdayDialog userBirthdayDialog = new UserBirthdayDialog();
                            userBirthdayDialog.setArguments(bundle4);
                            userBirthdayDialog.show(mainActivity.getSupportFragmentManager(), "UserBirthdayDialog");
                        } else {
                            mainActivity.b1();
                        }
                        break;
                    case 4:
                        Set set5 = MainActivity.q;
                        mainActivity.b1();
                        break;
                    case 5:
                        Set set6 = MainActivity.q;
                        if (!DemoCache.hasShowInviteTip(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid())) {
                            AppGlobalVariable.INSTANCE.setShowMineInviteTip(true);
                            mainActivity.u1().f.J(3);
                        } else {
                            ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        }
                        break;
                    case 6:
                        Set set7 = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        break;
                    case 7:
                        Set set8 = MainActivity.q;
                        mainActivity.G1();
                        break;
                    default:
                        Set set9 = MainActivity.q;
                        mainActivity.G1();
                        break;
                }
            }
        });
        final int i5 = 1;
        getSupportFragmentManager().g0("SignInTaskDialog_RESULT", this, new cf5(this) { // from class: n08
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.cf5
            public final void h(Bundle bundle2, String str) throws IllegalStateException {
                Parcelable parcelable;
                int i6 = i5;
                MainActivity mainActivity = this.b;
                switch (i6) {
                    case 0:
                        Set set = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getSignInTask();
                        break;
                    case 1:
                        Set set2 = MainActivity.q;
                        ArrayList parcelableArrayList = bundle2.getParcelableArrayList("SignInTaskDialog_RESULT_DATA");
                        if (parcelableArrayList != null) {
                            Parcelable parcelableE = mainActivity.getSupportFragmentManager().E("HomeLivePagerFragment");
                            parcelable = parcelableE instanceof LivePagerFragment ? (LivePagerFragment) parcelableE : null;
                            if (parcelable != null) {
                                parcelable.i7(false);
                            }
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelableArrayList("list", parcelableArrayList);
                            bundle3.putBoolean("setResult", true);
                            SignInAwardsDialog signInAwardsDialog = new SignInAwardsDialog();
                            signInAwardsDialog.setArguments(bundle3);
                            mainActivity.showDialogFragment(signInAwardsDialog);
                        } else {
                            mainActivity.s1();
                        }
                        break;
                    case 2:
                        Set set3 = MainActivity.q;
                        mainActivity.s1();
                        break;
                    case 3:
                        Set set4 = MainActivity.q;
                        Parcelable parcelable2 = bundle2.getParcelable("OneYearHappyDialog_DATA");
                        parcelable = parcelable2 instanceof BirthDayRewardAllBean ? (BirthDayRewardAllBean) parcelable2 : null;
                        if (parcelable != null) {
                            Bundle bundle4 = new Bundle();
                            bundle4.putParcelable("data", parcelable);
                            UserBirthdayDialog userBirthdayDialog = new UserBirthdayDialog();
                            userBirthdayDialog.setArguments(bundle4);
                            userBirthdayDialog.show(mainActivity.getSupportFragmentManager(), "UserBirthdayDialog");
                        } else {
                            mainActivity.b1();
                        }
                        break;
                    case 4:
                        Set set5 = MainActivity.q;
                        mainActivity.b1();
                        break;
                    case 5:
                        Set set6 = MainActivity.q;
                        if (!DemoCache.hasShowInviteTip(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid())) {
                            AppGlobalVariable.INSTANCE.setShowMineInviteTip(true);
                            mainActivity.u1().f.J(3);
                        } else {
                            ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        }
                        break;
                    case 6:
                        Set set7 = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        break;
                    case 7:
                        Set set8 = MainActivity.q;
                        mainActivity.G1();
                        break;
                    default:
                        Set set9 = MainActivity.q;
                        mainActivity.G1();
                        break;
                }
            }
        });
        getSupportFragmentManager().g0("SignInAwardsDialog_RESULT", this, new cf5(this) { // from class: n08
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.cf5
            public final void h(Bundle bundle2, String str) throws IllegalStateException {
                Parcelable parcelable;
                int i6 = i3;
                MainActivity mainActivity = this.b;
                switch (i6) {
                    case 0:
                        Set set = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getSignInTask();
                        break;
                    case 1:
                        Set set2 = MainActivity.q;
                        ArrayList parcelableArrayList = bundle2.getParcelableArrayList("SignInTaskDialog_RESULT_DATA");
                        if (parcelableArrayList != null) {
                            Parcelable parcelableE = mainActivity.getSupportFragmentManager().E("HomeLivePagerFragment");
                            parcelable = parcelableE instanceof LivePagerFragment ? (LivePagerFragment) parcelableE : null;
                            if (parcelable != null) {
                                parcelable.i7(false);
                            }
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelableArrayList("list", parcelableArrayList);
                            bundle3.putBoolean("setResult", true);
                            SignInAwardsDialog signInAwardsDialog = new SignInAwardsDialog();
                            signInAwardsDialog.setArguments(bundle3);
                            mainActivity.showDialogFragment(signInAwardsDialog);
                        } else {
                            mainActivity.s1();
                        }
                        break;
                    case 2:
                        Set set3 = MainActivity.q;
                        mainActivity.s1();
                        break;
                    case 3:
                        Set set4 = MainActivity.q;
                        Parcelable parcelable2 = bundle2.getParcelable("OneYearHappyDialog_DATA");
                        parcelable = parcelable2 instanceof BirthDayRewardAllBean ? (BirthDayRewardAllBean) parcelable2 : null;
                        if (parcelable != null) {
                            Bundle bundle4 = new Bundle();
                            bundle4.putParcelable("data", parcelable);
                            UserBirthdayDialog userBirthdayDialog = new UserBirthdayDialog();
                            userBirthdayDialog.setArguments(bundle4);
                            userBirthdayDialog.show(mainActivity.getSupportFragmentManager(), "UserBirthdayDialog");
                        } else {
                            mainActivity.b1();
                        }
                        break;
                    case 4:
                        Set set5 = MainActivity.q;
                        mainActivity.b1();
                        break;
                    case 5:
                        Set set6 = MainActivity.q;
                        if (!DemoCache.hasShowInviteTip(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid())) {
                            AppGlobalVariable.INSTANCE.setShowMineInviteTip(true);
                            mainActivity.u1().f.J(3);
                        } else {
                            ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        }
                        break;
                    case 6:
                        Set set7 = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        break;
                    case 7:
                        Set set8 = MainActivity.q;
                        mainActivity.G1();
                        break;
                    default:
                        Set set9 = MainActivity.q;
                        mainActivity.G1();
                        break;
                }
            }
        });
        getSupportFragmentManager().g0("OneYearHappyDialog_RESULT", this, new cf5(this) { // from class: n08
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.cf5
            public final void h(Bundle bundle2, String str) throws IllegalStateException {
                Parcelable parcelable;
                int i6 = i4;
                MainActivity mainActivity = this.b;
                switch (i6) {
                    case 0:
                        Set set = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getSignInTask();
                        break;
                    case 1:
                        Set set2 = MainActivity.q;
                        ArrayList parcelableArrayList = bundle2.getParcelableArrayList("SignInTaskDialog_RESULT_DATA");
                        if (parcelableArrayList != null) {
                            Parcelable parcelableE = mainActivity.getSupportFragmentManager().E("HomeLivePagerFragment");
                            parcelable = parcelableE instanceof LivePagerFragment ? (LivePagerFragment) parcelableE : null;
                            if (parcelable != null) {
                                parcelable.i7(false);
                            }
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelableArrayList("list", parcelableArrayList);
                            bundle3.putBoolean("setResult", true);
                            SignInAwardsDialog signInAwardsDialog = new SignInAwardsDialog();
                            signInAwardsDialog.setArguments(bundle3);
                            mainActivity.showDialogFragment(signInAwardsDialog);
                        } else {
                            mainActivity.s1();
                        }
                        break;
                    case 2:
                        Set set3 = MainActivity.q;
                        mainActivity.s1();
                        break;
                    case 3:
                        Set set4 = MainActivity.q;
                        Parcelable parcelable2 = bundle2.getParcelable("OneYearHappyDialog_DATA");
                        parcelable = parcelable2 instanceof BirthDayRewardAllBean ? (BirthDayRewardAllBean) parcelable2 : null;
                        if (parcelable != null) {
                            Bundle bundle4 = new Bundle();
                            bundle4.putParcelable("data", parcelable);
                            UserBirthdayDialog userBirthdayDialog = new UserBirthdayDialog();
                            userBirthdayDialog.setArguments(bundle4);
                            userBirthdayDialog.show(mainActivity.getSupportFragmentManager(), "UserBirthdayDialog");
                        } else {
                            mainActivity.b1();
                        }
                        break;
                    case 4:
                        Set set5 = MainActivity.q;
                        mainActivity.b1();
                        break;
                    case 5:
                        Set set6 = MainActivity.q;
                        if (!DemoCache.hasShowInviteTip(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid())) {
                            AppGlobalVariable.INSTANCE.setShowMineInviteTip(true);
                            mainActivity.u1().f.J(3);
                        } else {
                            ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        }
                        break;
                    case 6:
                        Set set7 = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        break;
                    case 7:
                        Set set8 = MainActivity.q;
                        mainActivity.G1();
                        break;
                    default:
                        Set set9 = MainActivity.q;
                        mainActivity.G1();
                        break;
                }
            }
        });
        getSupportFragmentManager().g0("UserBirthdayDialog_RESULT", this, new cf5(this) { // from class: n08
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.cf5
            public final void h(Bundle bundle2, String str) throws IllegalStateException {
                Parcelable parcelable;
                int i6 = i2;
                MainActivity mainActivity = this.b;
                switch (i6) {
                    case 0:
                        Set set = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getSignInTask();
                        break;
                    case 1:
                        Set set2 = MainActivity.q;
                        ArrayList parcelableArrayList = bundle2.getParcelableArrayList("SignInTaskDialog_RESULT_DATA");
                        if (parcelableArrayList != null) {
                            Parcelable parcelableE = mainActivity.getSupportFragmentManager().E("HomeLivePagerFragment");
                            parcelable = parcelableE instanceof LivePagerFragment ? (LivePagerFragment) parcelableE : null;
                            if (parcelable != null) {
                                parcelable.i7(false);
                            }
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelableArrayList("list", parcelableArrayList);
                            bundle3.putBoolean("setResult", true);
                            SignInAwardsDialog signInAwardsDialog = new SignInAwardsDialog();
                            signInAwardsDialog.setArguments(bundle3);
                            mainActivity.showDialogFragment(signInAwardsDialog);
                        } else {
                            mainActivity.s1();
                        }
                        break;
                    case 2:
                        Set set3 = MainActivity.q;
                        mainActivity.s1();
                        break;
                    case 3:
                        Set set4 = MainActivity.q;
                        Parcelable parcelable2 = bundle2.getParcelable("OneYearHappyDialog_DATA");
                        parcelable = parcelable2 instanceof BirthDayRewardAllBean ? (BirthDayRewardAllBean) parcelable2 : null;
                        if (parcelable != null) {
                            Bundle bundle4 = new Bundle();
                            bundle4.putParcelable("data", parcelable);
                            UserBirthdayDialog userBirthdayDialog = new UserBirthdayDialog();
                            userBirthdayDialog.setArguments(bundle4);
                            userBirthdayDialog.show(mainActivity.getSupportFragmentManager(), "UserBirthdayDialog");
                        } else {
                            mainActivity.b1();
                        }
                        break;
                    case 4:
                        Set set5 = MainActivity.q;
                        mainActivity.b1();
                        break;
                    case 5:
                        Set set6 = MainActivity.q;
                        if (!DemoCache.hasShowInviteTip(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid())) {
                            AppGlobalVariable.INSTANCE.setShowMineInviteTip(true);
                            mainActivity.u1().f.J(3);
                        } else {
                            ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        }
                        break;
                    case 6:
                        Set set7 = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        break;
                    case 7:
                        Set set8 = MainActivity.q;
                        mainActivity.G1();
                        break;
                    default:
                        Set set9 = MainActivity.q;
                        mainActivity.G1();
                        break;
                }
            }
        });
        final int i6 = 5;
        getSupportFragmentManager().g0("InviteInputCodeDialog_RESULT", this, new cf5(this) { // from class: n08
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.cf5
            public final void h(Bundle bundle2, String str) throws IllegalStateException {
                Parcelable parcelable;
                int i7 = i6;
                MainActivity mainActivity = this.b;
                switch (i7) {
                    case 0:
                        Set set = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getSignInTask();
                        break;
                    case 1:
                        Set set2 = MainActivity.q;
                        ArrayList parcelableArrayList = bundle2.getParcelableArrayList("SignInTaskDialog_RESULT_DATA");
                        if (parcelableArrayList != null) {
                            Parcelable parcelableE = mainActivity.getSupportFragmentManager().E("HomeLivePagerFragment");
                            parcelable = parcelableE instanceof LivePagerFragment ? (LivePagerFragment) parcelableE : null;
                            if (parcelable != null) {
                                parcelable.i7(false);
                            }
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelableArrayList("list", parcelableArrayList);
                            bundle3.putBoolean("setResult", true);
                            SignInAwardsDialog signInAwardsDialog = new SignInAwardsDialog();
                            signInAwardsDialog.setArguments(bundle3);
                            mainActivity.showDialogFragment(signInAwardsDialog);
                        } else {
                            mainActivity.s1();
                        }
                        break;
                    case 2:
                        Set set3 = MainActivity.q;
                        mainActivity.s1();
                        break;
                    case 3:
                        Set set4 = MainActivity.q;
                        Parcelable parcelable2 = bundle2.getParcelable("OneYearHappyDialog_DATA");
                        parcelable = parcelable2 instanceof BirthDayRewardAllBean ? (BirthDayRewardAllBean) parcelable2 : null;
                        if (parcelable != null) {
                            Bundle bundle4 = new Bundle();
                            bundle4.putParcelable("data", parcelable);
                            UserBirthdayDialog userBirthdayDialog = new UserBirthdayDialog();
                            userBirthdayDialog.setArguments(bundle4);
                            userBirthdayDialog.show(mainActivity.getSupportFragmentManager(), "UserBirthdayDialog");
                        } else {
                            mainActivity.b1();
                        }
                        break;
                    case 4:
                        Set set5 = MainActivity.q;
                        mainActivity.b1();
                        break;
                    case 5:
                        Set set6 = MainActivity.q;
                        if (!DemoCache.hasShowInviteTip(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid())) {
                            AppGlobalVariable.INSTANCE.setShowMineInviteTip(true);
                            mainActivity.u1().f.J(3);
                        } else {
                            ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        }
                        break;
                    case 6:
                        Set set7 = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        break;
                    case 7:
                        Set set8 = MainActivity.q;
                        mainActivity.G1();
                        break;
                    default:
                        Set set9 = MainActivity.q;
                        mainActivity.G1();
                        break;
                }
            }
        });
        final int i7 = 6;
        getSupportFragmentManager().g0("MineInviteTipDialog_RESULT", this, new cf5(this) { // from class: n08
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.cf5
            public final void h(Bundle bundle2, String str) throws IllegalStateException {
                Parcelable parcelable;
                int i8 = i7;
                MainActivity mainActivity = this.b;
                switch (i8) {
                    case 0:
                        Set set = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getSignInTask();
                        break;
                    case 1:
                        Set set2 = MainActivity.q;
                        ArrayList parcelableArrayList = bundle2.getParcelableArrayList("SignInTaskDialog_RESULT_DATA");
                        if (parcelableArrayList != null) {
                            Parcelable parcelableE = mainActivity.getSupportFragmentManager().E("HomeLivePagerFragment");
                            parcelable = parcelableE instanceof LivePagerFragment ? (LivePagerFragment) parcelableE : null;
                            if (parcelable != null) {
                                parcelable.i7(false);
                            }
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelableArrayList("list", parcelableArrayList);
                            bundle3.putBoolean("setResult", true);
                            SignInAwardsDialog signInAwardsDialog = new SignInAwardsDialog();
                            signInAwardsDialog.setArguments(bundle3);
                            mainActivity.showDialogFragment(signInAwardsDialog);
                        } else {
                            mainActivity.s1();
                        }
                        break;
                    case 2:
                        Set set3 = MainActivity.q;
                        mainActivity.s1();
                        break;
                    case 3:
                        Set set4 = MainActivity.q;
                        Parcelable parcelable2 = bundle2.getParcelable("OneYearHappyDialog_DATA");
                        parcelable = parcelable2 instanceof BirthDayRewardAllBean ? (BirthDayRewardAllBean) parcelable2 : null;
                        if (parcelable != null) {
                            Bundle bundle4 = new Bundle();
                            bundle4.putParcelable("data", parcelable);
                            UserBirthdayDialog userBirthdayDialog = new UserBirthdayDialog();
                            userBirthdayDialog.setArguments(bundle4);
                            userBirthdayDialog.show(mainActivity.getSupportFragmentManager(), "UserBirthdayDialog");
                        } else {
                            mainActivity.b1();
                        }
                        break;
                    case 4:
                        Set set5 = MainActivity.q;
                        mainActivity.b1();
                        break;
                    case 5:
                        Set set6 = MainActivity.q;
                        if (!DemoCache.hasShowInviteTip(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid())) {
                            AppGlobalVariable.INSTANCE.setShowMineInviteTip(true);
                            mainActivity.u1().f.J(3);
                        } else {
                            ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        }
                        break;
                    case 6:
                        Set set7 = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        break;
                    case 7:
                        Set set8 = MainActivity.q;
                        mainActivity.G1();
                        break;
                    default:
                        Set set9 = MainActivity.q;
                        mainActivity.G1();
                        break;
                }
            }
        });
        final int i8 = 7;
        getSupportFragmentManager().g0("ActivityBannerDialog_RESULT", this, new cf5(this) { // from class: n08
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.cf5
            public final void h(Bundle bundle2, String str) throws IllegalStateException {
                Parcelable parcelable;
                int i9 = i8;
                MainActivity mainActivity = this.b;
                switch (i9) {
                    case 0:
                        Set set = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getSignInTask();
                        break;
                    case 1:
                        Set set2 = MainActivity.q;
                        ArrayList parcelableArrayList = bundle2.getParcelableArrayList("SignInTaskDialog_RESULT_DATA");
                        if (parcelableArrayList != null) {
                            Parcelable parcelableE = mainActivity.getSupportFragmentManager().E("HomeLivePagerFragment");
                            parcelable = parcelableE instanceof LivePagerFragment ? (LivePagerFragment) parcelableE : null;
                            if (parcelable != null) {
                                parcelable.i7(false);
                            }
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelableArrayList("list", parcelableArrayList);
                            bundle3.putBoolean("setResult", true);
                            SignInAwardsDialog signInAwardsDialog = new SignInAwardsDialog();
                            signInAwardsDialog.setArguments(bundle3);
                            mainActivity.showDialogFragment(signInAwardsDialog);
                        } else {
                            mainActivity.s1();
                        }
                        break;
                    case 2:
                        Set set3 = MainActivity.q;
                        mainActivity.s1();
                        break;
                    case 3:
                        Set set4 = MainActivity.q;
                        Parcelable parcelable2 = bundle2.getParcelable("OneYearHappyDialog_DATA");
                        parcelable = parcelable2 instanceof BirthDayRewardAllBean ? (BirthDayRewardAllBean) parcelable2 : null;
                        if (parcelable != null) {
                            Bundle bundle4 = new Bundle();
                            bundle4.putParcelable("data", parcelable);
                            UserBirthdayDialog userBirthdayDialog = new UserBirthdayDialog();
                            userBirthdayDialog.setArguments(bundle4);
                            userBirthdayDialog.show(mainActivity.getSupportFragmentManager(), "UserBirthdayDialog");
                        } else {
                            mainActivity.b1();
                        }
                        break;
                    case 4:
                        Set set5 = MainActivity.q;
                        mainActivity.b1();
                        break;
                    case 5:
                        Set set6 = MainActivity.q;
                        if (!DemoCache.hasShowInviteTip(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid())) {
                            AppGlobalVariable.INSTANCE.setShowMineInviteTip(true);
                            mainActivity.u1().f.J(3);
                        } else {
                            ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        }
                        break;
                    case 6:
                        Set set7 = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        break;
                    case 7:
                        Set set8 = MainActivity.q;
                        mainActivity.G1();
                        break;
                    default:
                        Set set9 = MainActivity.q;
                        mainActivity.G1();
                        break;
                }
            }
        });
        final int i9 = 8;
        getSupportFragmentManager().g0("ActivityBannerVapDialog_RESULT", this, new cf5(this) { // from class: n08
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.cf5
            public final void h(Bundle bundle2, String str) throws IllegalStateException {
                Parcelable parcelable;
                int i10 = i9;
                MainActivity mainActivity = this.b;
                switch (i10) {
                    case 0:
                        Set set = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getSignInTask();
                        break;
                    case 1:
                        Set set2 = MainActivity.q;
                        ArrayList parcelableArrayList = bundle2.getParcelableArrayList("SignInTaskDialog_RESULT_DATA");
                        if (parcelableArrayList != null) {
                            Parcelable parcelableE = mainActivity.getSupportFragmentManager().E("HomeLivePagerFragment");
                            parcelable = parcelableE instanceof LivePagerFragment ? (LivePagerFragment) parcelableE : null;
                            if (parcelable != null) {
                                parcelable.i7(false);
                            }
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelableArrayList("list", parcelableArrayList);
                            bundle3.putBoolean("setResult", true);
                            SignInAwardsDialog signInAwardsDialog = new SignInAwardsDialog();
                            signInAwardsDialog.setArguments(bundle3);
                            mainActivity.showDialogFragment(signInAwardsDialog);
                        } else {
                            mainActivity.s1();
                        }
                        break;
                    case 2:
                        Set set3 = MainActivity.q;
                        mainActivity.s1();
                        break;
                    case 3:
                        Set set4 = MainActivity.q;
                        Parcelable parcelable2 = bundle2.getParcelable("OneYearHappyDialog_DATA");
                        parcelable = parcelable2 instanceof BirthDayRewardAllBean ? (BirthDayRewardAllBean) parcelable2 : null;
                        if (parcelable != null) {
                            Bundle bundle4 = new Bundle();
                            bundle4.putParcelable("data", parcelable);
                            UserBirthdayDialog userBirthdayDialog = new UserBirthdayDialog();
                            userBirthdayDialog.setArguments(bundle4);
                            userBirthdayDialog.show(mainActivity.getSupportFragmentManager(), "UserBirthdayDialog");
                        } else {
                            mainActivity.b1();
                        }
                        break;
                    case 4:
                        Set set5 = MainActivity.q;
                        mainActivity.b1();
                        break;
                    case 5:
                        Set set6 = MainActivity.q;
                        if (!DemoCache.hasShowInviteTip(((IAuthCore) fo2.c(IAuthCore.class)).getCurrentUid())) {
                            AppGlobalVariable.INSTANCE.setShowMineInviteTip(true);
                            mainActivity.u1().f.J(3);
                        } else {
                            ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        }
                        break;
                    case 6:
                        Set set7 = MainActivity.q;
                        ((MainPresenter) mainActivity.getMvpPresenter()).getNewUserPackList();
                        break;
                    case 7:
                        Set set8 = MainActivity.q;
                        mainActivity.G1();
                        break;
                    default:
                        Set set9 = MainActivity.q;
                        mainActivity.G1();
                        break;
                }
            }
        });
        getLifecycle().a(u1().f);
        ih7 ih7VarA2 = androidx.lifecycle.c.a(this);
        appFlowBus.initEvent(AppFlowBus.BUS_EVENT_ROOM_EVENT);
        CoroutineScopeExtKt.launchIo$default(ih7VarA2, (dp2) null, new MainActivity$onCreate$$inlined$observeRoomEvent$1(-1L, null, this), 1, (Object) null);
        o08 o08Var = new o08(this, i6);
        ConstraintLayout constraintLayout = u1().h;
        constraintLayout.getClass();
        ce9.a(constraintLayout, new w08(constraintLayout, i, this, o08Var));
    }

    @Override // com.wooya.mobile.ui.Hilt_MainActivity, com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onDestroy() throws IllegalStateException, CompositeException, RuntimeException {
        f fVar = f.a;
        f.c(this);
        ta7 ta7Var = this.n;
        if (ta7Var.isInitialized()) {
            ((AnimatorSet) ta7Var.getValue()).cancel();
        }
        u1().f.set_delegate(null);
        getMainLooper().getQueue().removeIdleHandler(this.p);
        UserInfoHelper.clearAllObserver();
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        Fragment fragmentE = getSupportFragmentManager().E("HomeLivePagerFragment");
        if (fragmentE != null) {
            aVar.n(fragmentE);
        }
        Fragment fragmentE2 = getSupportFragmentManager().E("DiscoverMainFragment");
        if (fragmentE2 != null) {
            aVar.n(fragmentE2);
        }
        Fragment fragmentE3 = getSupportFragmentManager().E("MessageListFragment");
        if (fragmentE3 != null) {
            aVar.n(fragmentE3);
        }
        Fragment fragmentE4 = getSupportFragmentManager().E("MineCenterFragment");
        if (fragmentE4 != null) {
            aVar.n(fragmentE4);
        }
        aVar.k();
        super.onDestroy();
    }

    @Override // com.tongdaxing.xchat_core.home.view.IMainView
    public final void onIsBindPhone(boolean z) {
        if (z) {
            X0();
        } else {
            new BindPhoneTipDialog().show(getSupportFragmentManager(), "BindPhoneTipDialog");
        }
    }

    @co2(coreClientClass = INetEaseLoginClient.class)
    public final void onKickedOut() {
        ((IAuthCore) fo2.c(IAuthCore.class)).logout();
        toast(R.string.kick_off_the_line);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @co2(coreClientClass = IAuthClient.class)
    public final void onLogout() {
        if (!this.h || isFinishing()) {
            return;
        }
        DemoCache.setShowNewUser(false);
        ((MainPresenter) getMvpPresenter()).exitRoom();
        B1();
        startActivity(new Intent(this, LoginActivity.class));
        ReUsedSocketFactory.destroy();
        this.h = false;
        o1(IAuthClient.METHOD_ON_LOGOUT);
    }

    @Override // androidx.activity.ComponentActivity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        lff.y(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity
    public final void onResume() {
        super.onResume();
        if (this.h) {
            return;
        }
        this.h = true;
    }

    @Override // com.tongdaxing.xchat_core.home.view.IMainView
    public final void onRoomExit() {
        long[] jArr = DaemonService.b;
        e90.e0(this);
    }

    @Override // com.hule.core.mvp.base.AbstractMvpActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putInt("key_main_position", this.g);
    }

    @co2(coreClientClass = VersionsCoreClient.class)
    public final void onVersionUpdateDialog(CheckUpdataBean checkUpdataBean) {
        AppUpdateDetailDialog.g.getClass();
        DialogFragment dialogFragmentP = tyd.p(checkUpdataBean);
        if (dialogFragmentP != null) {
            dialogFragmentP.V6(this);
        } else {
            dialogFragmentP = null;
        }
        if (dialogFragmentP == null) {
            d1();
            return;
        }
        this.j = true;
        AppViewModel appViewModel = (AppViewModel) BaseApplication.INSTANCE.getViewModel(AppViewModel.class);
        if (appViewModel != null) {
            appViewModel.showUpdateDot();
        }
        showDialogFragment(dialogFragmentP);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s1() {
        ClientConfigure clientConfigure = DemoCache.readClientConfigure();
        if (clientConfigure == null || !clientConfigure.isMascotSwitch()) {
            ((MainPresenter) getMvpPresenter()).showBannerActivityPopup();
        } else {
            ((MainPresenter) getMvpPresenter()).getMascotSwitch();
        }
    }

    @co2(coreClientClass = IFaceCoreClient.class)
    public final void shouldFaceReload() {
        if (ef6.f == null) {
            synchronized (ef6.class) {
                try {
                    if (ef6.f == null) {
                        ef6.f = new ef6();
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ef6 ef6Var = ef6.f;
        ef6Var.getClass();
        ef6Var.e();
    }

    @Override // com.tongdaxing.xchat_core.home.view.IMainView
    public final void showBannerActivityPopup(List list) throws IllegalStateException {
        ArrayList arrayListU;
        ArrayDeque arrayDeque = this.l;
        arrayDeque.clear();
        if (list == null || list.isEmpty()) {
            arrayListU = EmptyList.INSTANCE;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((BannerInfo) obj).getPopupShow() == 2) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (((BannerInfo) obj2).getPopupShow() != 2) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            arrayListU = n50.u(new List[]{arrayList, arrayList2});
        }
        arrayDeque.addAll(arrayListU);
        G1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tongdaxing.xchat_core.home.view.IMainView
    public final void showInputInviteCodeDialog(boolean z) {
        if (z) {
            showDialogFragment(new InviteInputCodeDialog());
        } else {
            ((MainPresenter) getMvpPresenter()).getNewUserPackList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tongdaxing.xchat_core.home.view.IMainView
    public final void showMascot(MascotInfoBean mascotInfoBean) {
        bde bdeVar;
        bde bdeVar2;
        int color;
        MotionLayout motionLayout;
        if (mascotInfoBean == null) {
            ((MainPresenter) getMvpPresenter()).showBannerActivityPopup();
            return;
        }
        if (mascotInfoBean.getPopUp() != 1) {
            ((MainPresenter) getMvpPresenter()).showBannerActivityPopup();
        }
        MascotsChatView mascotsChatView = u1().g;
        boolean z = mascotInfoBean.getPopUp() == 1;
        mascotsChatView.b = mascotInfoBean;
        mascotsChatView.c = 0;
        if (mascotsChatView.a == null) {
            bde bdeVarA = bde.a(LayoutInflater.from(mascotsChatView.getContext()), mascotsChatView, true);
            AutoPrintAnimTextView autoPrintAnimTextView = bdeVarA.g;
            SVGAImageView sVGAImageView = bdeVarA.f;
            autoPrintAnimTextView.setClickCallBack(new t38(mascotsChatView, 0));
            bdeVarA.g.setAnimEndCallBack(new t38(mascotsChatView, 1));
            sVGAImageView.setOnClickListener(new u38(mascotsChatView));
            bdeVarA.d.setOnClickListener(new v38(mascotsChatView));
            bdeVarA.e.setTransitionListener(new l90(mascotsChatView, 2));
            mascotsChatView.a = bdeVarA;
            AppGlobalVariableKt.loadSvgaByOnlineId$default(sVGAImageView, R.string.mascot, (fwc) null, (Function0) null, 6, (Object) null);
            bde bdeVar3 = mascotsChatView.a;
            if (bdeVar3 != null && (motionLayout = bdeVar3.e) != null) {
                motionLayout.setTransition(R.id.transition_mascots_min_max);
            }
        }
        List contentList = mascotInfoBean.getContentList();
        if (contentList != null && !contentList.isEmpty()) {
            CommonViewExtKt.setVisible(mascotsChatView);
            String textColor = mascotInfoBean.getTextColor();
            if (textColor != null && (bdeVar2 = mascotsChatView.a) != null) {
                AutoPrintAnimTextView autoPrintAnimTextView2 = bdeVar2.g;
                try {
                    color = Color.parseColor(textColor);
                } catch (Exception unused) {
                    color = -1;
                }
                autoPrintAnimTextView2.setTextColor(color);
            }
            bde bdeVar4 = mascotsChatView.a;
            com.tongdaxing.erban.libcommon.glide.a.E(bdeVar4 != null ? bdeVar4.c : null, mascotInfoBean.getContentBgUrl(), R.mipmap.ic_mascots_chat_bg);
            String mascotBgUrl = mascotInfoBean.getMascotBgUrl();
            if (mascotBgUrl != null && mascotBgUrl.length() != 0 && (bdeVar = mascotsChatView.a) != null) {
                bdeVar.b.setResourceOnlineId(R.string.ic_mascots_big_bg);
            }
            if (z) {
                mascotsChatView.a();
            }
        }
        u1().g.setDismissCallBack(new bw7(this, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tongdaxing.xchat_core.home.view.IMainView
    public final void showNewUserList(NewUserPackInfoBean newUserPackInfoBean) throws IllegalStateException {
        List<NewUserPackItemBean> awardList = newUserPackInfoBean != null ? newUserPackInfoBean.getAwardList() : null;
        if (awardList == null || awardList.isEmpty()) {
            ((MainPresenter) getMvpPresenter()).getSignInTask();
            return;
        }
        List<NewUserPackItemBean> awardList2 = newUserPackInfoBean.getAwardList();
        awardList2.getClass();
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList(z42.o(awardList2, 10));
        for (NewUserPackItemBean newUserPackItemBean : awardList2) {
            arrayList.add(new iod(newUserPackItemBean.getAwardUrl(), 0, 0, newUserPackItemBean.getAwardName(), newUserPackItemBean.getShowTime()));
        }
        bundle.putParcelableArrayList("list", arrayList);
        NewUserPackDialog newUserPackDialog = new NewUserPackDialog();
        newUserPackDialog.setArguments(bundle);
        showDialogFragment(newUserPackDialog);
    }

    @Override // com.tongdaxing.xchat_core.home.view.IMainView
    public final void signInSuccess(SignInAwardsResultBean signInAwardsResultBean) {
        List awards;
        Fragment fragmentE = getSupportFragmentManager().E("HomeLivePagerFragment");
        LivePagerFragment livePagerFragment = fragmentE instanceof LivePagerFragment ? (LivePagerFragment) fragmentE : null;
        if (livePagerFragment != null) {
            livePagerFragment.i7(false);
        }
        if (signInAwardsResultBean == null || (awards = signInAwardsResultBean.getAwards()) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("list", awards instanceof ArrayList ? (ArrayList) awards : null);
        bundle.putBoolean("setResult", false);
        SignInAwardsDialog signInAwardsDialog = new SignInAwardsDialog();
        signInAwardsDialog.setArguments(bundle);
        showDialogFragment(signInAwardsDialog);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public final boolean translucentBottomBar() {
        return false;
    }

    public final df u1() {
        df dfVar = this.i;
        if (dfVar != null) {
            return dfVar;
        }
        Intrinsics.h("_binding");
        throw null;
    }

    @Override // com.wooya.mobile.ui.Hilt_MainActivity, com.wooya.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
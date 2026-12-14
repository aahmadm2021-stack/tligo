package com.wooya.mobile.room.avroom.fragment.video;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.screen.ConstraintRootView;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.initial.ClientConfigure;
import com.tongdaxing.xchat_core.manager.play.GameRoomMusicPlayer;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.codec.Md5Utils;
import com.wooya.mobile.base.activity.BaseFragmentPageActivity;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.room.avroom.fragment.setting.RoomEffectSettingFragment;
import com.wooya.mobile.room.avroom.widget.anim.RightEnterLeftOutAnimLayout;
import com.wooya.mobile.room.avroom.widget.enter.ClearScreenPointView;
import com.wooya.mobile.room.avroom.widget.enter.ComingMsgView;
import com.wooya.mobile.room.avroom.widget.enter.LoadTransitionView;
import com.wooya.mobile.room.avroom.widget.enter.LoadTransitionView$bindRoom$$inlined$observeRoomEvent$1;
import com.wooya.mobile.room.avroom.widget.gift.GiftLazyView;
import com.wooya.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.wooya.mobile.room.avroom.widget.msg.MessageView;
import com.wooya.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.wooya.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.wooya.mobile.room.avroom.widget.room.ShareResultView;
import com.wooya.mobile.room.gift.widget.GiftSendComboMissionView;
import com.wooya.mobile.room.presenter.video.VideoRoomDetailPresenter;
import defpackage.b12;
import defpackage.hya;
import defpackage.nc5;
import defpackage.uke;
import defpackage.vda;
import defpackage.wke;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(VideoRoomDetailPresenter.class)
public final class RoomGameDetailsFragment extends Hilt_RoomGameDetailsFragment<nc5> implements w46 {
    public final WeakReferenceDelegate V0 = new WeakReferenceDelegate();
    public uke a1;
    public String k0;
    public static final /* synthetic */ kx6[] v1 = {new MutablePropertyReference1Impl(RoomGameDetailsFragment.class, "_clearScreenHelper", "get_clearScreenHelper()Lcom/juxiao/screen/ClearScreenHelper;", 0)};
    public static final mu9 k1 = new mu9(3);

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyBagFloatView A7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).n;
    }

    public final void B5() {
        AvRoomDataManager.get().setNotClearScreen(true);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub C7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).D;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub D7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).E;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub E7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).F;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyPoundView F7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).o;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageView I7() {
        nc5 nc5Var = (nc5) this.i;
        if (nc5Var != null) {
            return nc5Var.p;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final com.wooya.mobile.room.avroom.widget.micro.a J7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).q;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final DrawableTextView M8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).w;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final ViewStub N8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).G;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ShareResultView O7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).u;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final VideoOnlineMembersView O8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).r;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final View P7() {
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final DrawableTextView Q8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).v;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final RecycledImageView R8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).k;
    }

    public final void S3() {
        if (this.i == null) {
            return;
        }
        b12 b12VarY8 = Y8();
        ClearScreenPointView clearScreenPointView = (ClearScreenPointView) b12VarY8.a.getValue(b12VarY8, b12.b[0]);
        if (clearScreenPointView != null) {
            clearScreenPointView.I();
        }
        AvRoomDataManager.get().setNotClearScreen(false);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final ViewStub S8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).H;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment
    public final RecycledImageView T8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).l;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void X6() {
        GameRoomMusicPlayer.pauseMusic();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final boolean X7() {
        if (!isResumed()) {
            return false;
        }
        if (Q7().d()) {
            Q7().c();
            return true;
        }
        n8();
        return true;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Y6() {
        GameRoomMusicPlayer.resumeMusic();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Z6(long j) {
        super.Z6(j);
        y9e y9eVar = this.i;
        y9eVar.getClass();
        LoadTransitionView loadTransitionView = ((nc5) y9eVar).m;
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        np2 np2VarD = ep.D(loadTransitionView);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(np2VarD, (dp2) null, new LoadTransitionView$bindRoom$$inlined$observeRoomEvent$1(j, null, loadTransitionView), 1, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0153  */
    /* JADX WARN: Code duplicated, block: B:56:0x0161  */
    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void c8(RoomInfo roomInfo, boolean z) {
        String str;
        CountryInfo countryInfo;
        super.c8(roomInfo, z);
        b12 b12VarY8 = Y8();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        b12VarY8.a(((nc5) y9eVar).B);
        int i = 0;
        String countryShort = null;
        if (this.a1 == null && getContext() != null) {
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            uke ukeVar = new uke(contextRequireContext, countryShort, i);
            ukeVar.setBackgroundColor(contextRequireContext.getColor(R.color.transparent));
            com.juxiao.androidx.international.utils.a.a(contextRequireContext);
            this.a1 = ukeVar;
            y9e y9eVar2 = this.i;
            y9eVar2.getClass();
            ((nc5) y9eVar2).I.addView(this.a1, new FrameLayout.LayoutParams(-1, -1));
        }
        uke ukeVar2 = this.a1;
        if (ukeVar2 != null) {
            String currentUserIdByStr = getMvpPresenter().getCurrentUserIdByStr();
            currentUserIdByStr.getClass();
            int gameType = roomInfo.getGameType();
            String str2 = (gameType == 5 || gameType == 6 || gameType == 7) ? "androidJsObj" : "LigoLiveAndroid";
            WebSettings settings = ukeVar2.getSettings();
            if (settings != null) {
                settings.setJavaScriptEnabled(true);
                settings.setUseWideViewPort(true);
                settings.setCacheMode(-1);
                settings.setDomStorageEnabled(true);
                settings.setDatabaseEnabled(true);
                settings.setDatabasePath(ukeVar2.getContext().getApplicationContext().getFilesDir().getAbsolutePath());
                settings.setTextZoom(100);
                settings.setUserAgentString(settings.getUserAgentString() + "yumengAppAndroid");
            }
            ukeVar2.addJavascriptInterface(new wke(ukeVar2), str2);
            ukeVar2.setWebChromeClient(new WebChromeClient());
            ukeVar2.setWebViewClient(new m32(ukeVar2, 5));
            String stringMd5 = Md5Utils.getStringMd5(currentUserIdByStr + roomInfo.getRoomId());
            if (stringMd5 != null && stringMd5.length() != 0) {
                int gameType2 = roomInfo.getGameType();
                String strBuildLudoGameUrl = UiStateKt.toastDefault;
                if (gameType2 > 0 && roomInfo.getGameType() <= 9) {
                    UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                    if (cacheLoginUserInfo != null && (countryInfo = cacheLoginUserInfo.countryInfo) != null) {
                        countryShort = countryInfo.getCountryShort();
                    }
                    int gameType3 = roomInfo.getGameType();
                    if (gameType3 == 1) {
                        strBuildLudoGameUrl = BaseUrl.buildLudoGameUrl(BaseUrl.HULE_FISH_HALF, currentUserIdByStr, roomInfo.getRoomId(), stringMd5);
                        strBuildLudoGameUrl.getClass();
                    } else if (gameType3 != 3) {
                        switch (gameType3) {
                            case 5:
                                strBuildLudoGameUrl = BaseUrl.LUCK_FRUIT;
                                strBuildLudoGameUrl.getClass();
                                break;
                            case 6:
                                ClientConfigure clientConfigure = DemoCache.readClientConfigure();
                                strBuildLudoGameUrl = (clientConfigure == null || clientConfigure.getPokerType(countryShort) != 2) ? BaseUrl.SEAT : BaseUrl.COIN_SEAT;
                                strBuildLudoGameUrl.getClass();
                                break;
                            case 7:
                                ClientConfigure clientConfigure2 = DemoCache.readClientConfigure();
                                strBuildLudoGameUrl = (clientConfigure2 == null || clientConfigure2.getRouletteType(countryShort) != 2) ? BaseUrl.ROULETTE : BaseUrl.COIN_ROULETTE;
                                strBuildLudoGameUrl.getClass();
                                break;
                            case 8:
                                strBuildLudoGameUrl = BaseUrl.buildLudoGameUrl(BaseUrl.HULE_FISH_HALF, currentUserIdByStr, roomInfo.getRoomId(), stringMd5);
                                strBuildLudoGameUrl.getClass();
                                break;
                            case 9:
                                strBuildLudoGameUrl = BaseUrl.buildLudoGameUrl(BaseUrl.HULE_AIRCRAFT_HALF, currentUserIdByStr, roomInfo.getRoomId(), stringMd5);
                                strBuildLudoGameUrl.getClass();
                                break;
                        }
                    } else {
                        strBuildLudoGameUrl = BaseUrl.buildLudoGameUrl(BaseUrl.HULE_AIRCRAFT_HALF, currentUserIdByStr, roomInfo.getRoomId(), stringMd5);
                        strBuildLudoGameUrl.getClass();
                    }
                }
                if (!StringUtils.isEmpty(strBuildLudoGameUrl)) {
                    ukeVar2.loadUrl(strBuildLudoGameUrl);
                }
            }
        }
        y9e y9eVar3 = this.i;
        y9eVar3.getClass();
        LoadTransitionView loadTransitionView = ((nc5) y9eVar3).m;
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        LoadTransitionView.K(loadTransitionView, context, false, 4);
        y9e y9eVar4 = this.i;
        y9eVar4.getClass();
        ((nc5) y9eVar4).q.setupGameRoomMicroView(roomInfo.getGameRoomBgPics());
        y9e y9eVar5 = this.i;
        y9eVar5.getClass();
        ((nc5) y9eVar5).f.setupEnterTransitionView(false);
        GameRoomMusicPlayer.startProcessMusic(roomInfo.getGameRoomMusicList());
        fk2 fk2Var = new fk2();
        y9e y9eVar6 = this.i;
        y9eVar6.getClass();
        fk2Var.f(((nc5) y9eVar6).s);
        y9e y9eVar7 = this.i;
        y9eVar7.getClass();
        int id = ((nc5) y9eVar7).I.getId();
        int gameType4 = roomInfo.getGameType();
        if (gameType4 == 5) {
            str = "1:0.92";
        } else if (gameType4 != 6) {
            str = gameType4 != 7 ? "1:1" : "1:1.35";
        } else {
            str = "1:0.9";
        }
        fk2Var.i(id).e.z = str;
        y9e y9eVar8 = this.i;
        y9eVar8.getClass();
        fk2Var.b(((nc5) y9eVar8).s);
        this.g = true;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void d7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        a9b.e(((nc5) y9eVar).j, "roomGift/ic_room_gift.svga", SvgaLoading.SourceType.ASSET, false, 12);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub g7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).t;
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_game_room_detail;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub h7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).x;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void initiate() {
        super.initiate();
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        dnd dndVar = new dnd(context, ((nc5) y9eVar).s);
        ConstraintRootView constraintRootView = (ConstraintRootView) dndVar.b;
        if (constraintRootView != null) {
            constraintRootView.setClearSide(1);
        }
        View viewO7 = o7();
        View viewO8 = O8();
        View viewQ8 = Q8();
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        dndVar.c((View[]) Arrays.copyOf(new View[]{viewO7, viewO8, viewQ8, ((nc5) y9eVar2).p, M8(), T8(), F7()}, 7));
        dndVar.d = this;
        this.V0.setValue(this, v1[0], dndVar);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub k7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).y;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void k8(int i) {
        super.k8(i);
        if (i == 3) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_room_setting);
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            int i2 = BaseFragmentPageActivity.c;
            Intent intentPutExtra = new Intent(contextRequireContext, BaseFragmentPageActivity.class).putExtra("class", RoomEffectSettingFragment.class).putExtra("bundle", (Bundle) null);
            intentPutExtra.getClass();
            contextRequireContext.startActivity(intentPutExtra);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub l7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).z;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub n7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).A;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void n8() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new te1(getString(R.string.exit_the_room), new vda(this, 10)));
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.i(getString(R.string.cancel), arrayList);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final com.wooya.mobile.room.avroom.widget.bottom.a o7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).b;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        nc5 nc5VarBind = nc5.bind(layoutInflater.inflate(R.layout.fragment_game_room_detail, viewGroup, false));
        this.i = nc5VarBind;
        ConstraintRootView constraintRootView = nc5VarBind.a;
        constraintRootView.getClass();
        return constraintRootView;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onDestroyView() {
        uke ukeVar = this.a1;
        if (ukeVar != null) {
            ukeVar.stopLoading();
            ukeVar.loadDataWithBaseURL((String) null, UiStateKt.toastDefault, "text/html", "utf-8", (String) null);
            ukeVar.clearHistory();
            ukeVar.removeAllViews();
            y9e y9eVar = this.i;
            y9eVar.getClass();
            ((nc5) y9eVar).I.removeView(ukeVar);
            ukeVar.destroy();
            this.a1 = null;
        }
        GameRoomMusicPlayer.releaseAndStop();
        super.onDestroyView();
    }

    public final void onFindViews() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((nc5) y9eVar).f.setupEnterTransitionView(true);
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        LoadTransitionView loadTransitionView = ((nc5) y9eVar2).m;
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        loadTransitionView.J(context, this.k0, true);
        super/*com.tongdaxing.xchat_core.callback.IActivityBase*/.onFindViews();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onInitArguments(Bundle bundle) {
        super.onInitArguments(bundle);
        this.k0 = bundle != null ? bundle.getString("ROOM_COVER") : null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment, com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onSetListener() {
        super.onSetListener();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        CommonViewExtKt.setThrottleClickListener(((nc5) y9eVar).j, new hya(this, 0));
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ComingMsgView p7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).c;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final RightEnterLeftOutAnimLayout s7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).e;
    }

    public final boolean t4() {
        return Q7().d() || O8().c;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub t7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).g;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub w7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).h;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftSendComboMissionView x7() {
        nc5 nc5Var = (nc5) this.i;
        if (nc5Var != null) {
            return nc5Var.d;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftLazyView y7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).i;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub z7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((nc5) y9eVar).C;
    }
}
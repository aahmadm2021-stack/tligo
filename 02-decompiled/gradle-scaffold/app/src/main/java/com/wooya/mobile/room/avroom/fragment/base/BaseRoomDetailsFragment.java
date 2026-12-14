package com.wooya.mobile.room.avroom.fragment.base;

import android.animation.ObjectAnimator;
import android.app.PictureInPictureParams;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Rational;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.jph.takephoto.app.TakePhotoMvpFragment;
import com.jph.takephoto.model.TResult;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.AccountBanInfo;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.blindbox.BlindBoxGiftItem;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.debug.DebugUtils;
import com.tongdaxing.xchat_core.discover.GameNotifyBannerBean;
import com.tongdaxing.xchat_core.dynamic.DynamicShareRoomBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.RxUtilsKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.faceunity.repo.FaceBeautySource;
import com.tongdaxing.xchat_core.game.DomiModularInfo;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.gift.IGiftCoreClient;
import com.tongdaxing.xchat_core.gift.WishGiftListBean;
import com.tongdaxing.xchat_core.im.attachment.im.AudioRoomPKMsgAttachment;
import com.tongdaxing.xchat_core.initial.ClientConfigure;
import com.tongdaxing.xchat_core.manager.config.AudienceConfigManager;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomVideoTeamPkData;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.messagegift.MessageGiftBean;
import com.tongdaxing.xchat_core.mvi.api.ServerApi;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.rank.RankPreloadModel;
import com.tongdaxing.xchat_core.room.bean.LuckyPoundBannerInfo;
import com.tongdaxing.xchat_core.room.bean.LuckyPoundCrystalInfo;
import com.tongdaxing.xchat_core.room.bean.LuckyPoundGiftInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.room.bean.RoomTipInfoBean;
import com.tongdaxing.xchat_core.room.bean.RoomUserRoleBean;
import com.tongdaxing.xchat_core.room.bean.lucky.LuckyBagInfo;
import com.tongdaxing.xchat_core.room.bean.mute.MuteUserInfo;
import com.tongdaxing.xchat_core.room.bean.pk.PkReadyInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.VoicePkInfoBean;
import com.tongdaxing.xchat_core.room.im.pks.IMRoomVideoPKMemberInfoBean;
import com.tongdaxing.xchat_core.roomdb.AppDatabase;
import com.tongdaxing.xchat_core.rxnet.OkHttpManager;
import com.tongdaxing.xchat_core.rxnet.RxNet;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.share.ShareRoomCardInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.ChatUtil;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import com.wooya.mobile.base.fragment.BaseBottomFragmentPageDialog;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.room.activity.BaseRoomFrameActivity;
import com.wooya.mobile.room.activity.RoomFrameLoopActivity;
import com.wooya.mobile.room.audio.widget.MusicPlayerView;
import com.wooya.mobile.room.avroom.activity.AudioRoomBlackListActivity;
import com.wooya.mobile.room.avroom.activity.RoomManagerListActivity;
import com.wooya.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.wooya.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity;
import com.wooya.mobile.room.avroom.dialog.exit.ExitRecommendRoomDialog;
import com.wooya.mobile.room.avroom.dialog.game.GameTestInputDialog;
import com.wooya.mobile.room.avroom.dialog.more.RoomFunctionDialog;
import com.wooya.mobile.room.avroom.dialog.naming.NamingGiftWallDialog;
import com.wooya.mobile.room.avroom.fragment.audio.AudioRoomDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.setting.RoomAudioConfigSettingFragment;
import com.wooya.mobile.room.avroom.fragment.setting.RoomEffectSettingFragment;
import com.wooya.mobile.room.avroom.fragment.setting.RoomVoiceEffectSettingFragment;
import com.wooya.mobile.room.avroom.widget.anim.RightEnterLeftOutAnimLayout;
import com.wooya.mobile.room.avroom.widget.enter.ComingMsgView;
import com.wooya.mobile.room.avroom.widget.gift.GiftLazyView;
import com.wooya.mobile.room.avroom.widget.lucky.BlessingBigView;
import com.wooya.mobile.room.avroom.widget.lucky.LuckyCountDownView;
import com.wooya.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.wooya.mobile.room.avroom.widget.lucky.LuckyPoundView$bindRoom$$inlined$observeRoomEvent$1;
import com.wooya.mobile.room.avroom.widget.msg.MessageView;
import com.wooya.mobile.room.avroom.widget.msg.RoomInputMessagePresentation;
import com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView;
import com.wooya.mobile.room.avroom.widget.rank.MarqueeTextView;
import com.wooya.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.wooya.mobile.room.avroom.widget.redpackage.LuckyBagFloatView$bindRoom$$inlined$observeRoomEvent$1;
import com.wooya.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.wooya.mobile.room.avroom.widget.room.ShareResultView;
import com.wooya.mobile.room.avroom.widget.room.VideoEmojiShowLayout;
import com.wooya.mobile.room.avroom.widget.tip.RoomNotifyTipLayout;
import com.wooya.mobile.room.blindbox.FloatBlindBoxView;
import com.wooya.mobile.room.blindbox.view.BlindBoxJackpotView;
import com.wooya.mobile.room.dialog.BanDescribeDialog;
import com.wooya.mobile.room.dialog.ShareRoomTabDialog;
import com.wooya.mobile.room.dialog.UserInfoDialog;
import com.wooya.mobile.room.dialog.VideoRoomOnlineDialog;
import com.wooya.mobile.room.dialog.packet.LuckyBagReceiveDetailDialog;
import com.wooya.mobile.room.dialog.packet.LuckyBagReceiveDialog;
import com.wooya.mobile.room.dialog.packet.RoomLuckyBagDialog;
import com.wooya.mobile.room.egg.PlantBeansDialog;
import com.wooya.mobile.room.face.DynamicFaceDialog;
import com.wooya.mobile.room.gift.dialog.CpGiftHelpDialog;
import com.wooya.mobile.room.gift.dialog.CpRelationGiftHelpDialog;
import com.wooya.mobile.room.gift.dialog.LackOfCandyDialog;
import com.wooya.mobile.room.gift.widget.GiftComboMissionTipBannerLayout;
import com.wooya.mobile.room.gift.widget.GiftPagerSelector;
import com.wooya.mobile.room.gift.widget.GiftSendComboMissionView;
import com.wooya.mobile.room.honor.HonorThroneOpenDialog;
import com.wooya.mobile.room.honor.HonorThroneRuleDialog;
import com.wooya.mobile.room.messagegift.dialog.MessageGiftSendDialog;
import com.wooya.mobile.room.messagegift.view.MessageGiftNotifyView;
import com.wooya.mobile.room.messagegift.view.MessageGiftNotifyViewPager;
import com.wooya.mobile.room.model.a;
import com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter$getRecommendRoomList$1;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import com.wooya.mobile.ui.me.setting.activity.FeedbackActivity;
import com.wooya.mobile.ui.me.shopping.activity.StoreActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFansActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFriendsActivity;
import com.wooya.mobile.ui.me.user.widget.FloatingScreenView;
import com.wooya.mobile.ui.rank.activity.HourRankActivity;
import com.wooya.mobile.ui.rank.activity.RankingChatListActivity;
import com.wooya.mobile.ui.rank.activity.VideoRankListActivity;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import com.wooya.mobile.ui.widget.drag.DragView;
import com.zhpan.bannerview.BannerViewPager;
import defpackage.a3c;
import defpackage.a86;
import defpackage.ar5;
import defpackage.ava;
import defpackage.ay0;
import defpackage.aza;
import defpackage.b70;
import defpackage.c97;
import defpackage.cn7;
import defpackage.cs4;
import defpackage.cy0;
import defpackage.cy8;
import defpackage.esd;
import defpackage.ex7;
import defpackage.fua;
import defpackage.fva;
import defpackage.gs7;
import defpackage.gy8;
import defpackage.hb;
import defpackage.hu0;
import defpackage.hw7;
import defpackage.ix0;
import defpackage.ixa;
import defpackage.ju0;
import defpackage.jx0;
import defpackage.kr5;
import defpackage.ksb;
import defpackage.kx0;
import defpackage.kya;
import defpackage.l72;
import defpackage.la6;
import defpackage.lx0;
import defpackage.mg8;
import defpackage.mu8;
import defpackage.mx0;
import defpackage.nvd;
import defpackage.nx0;
import defpackage.ox0;
import defpackage.oya;
import defpackage.pac;
import defpackage.px7;
import defpackage.pya;
import defpackage.qc0;
import defpackage.qsb;
import defpackage.qx0;
import defpackage.r6e;
import defpackage.rza;
import defpackage.u66;
import defpackage.ul3;
import defpackage.uza;
import defpackage.v00;
import defpackage.v51;
import defpackage.vc9;
import defpackage.vza;
import defpackage.wc5;
import defpackage.wx0;
import defpackage.wya;
import defpackage.x34;
import defpackage.xd9;
import defpackage.xta;
import defpackage.xua;
import defpackage.xx0;
import defpackage.xza;
import defpackage.y94;
import defpackage.yta;
import defpackage.yza;
import defpackage.z2c;
import defpackage.zw7;
import defpackage.zx0;
import io.agora.rtc2.RtcEngineConfig;
import io.agora.rtc2.RtcEngineEx;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import y9e;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Self / Owner View, Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted, Store Buyer / Gifter vs Wearer (Frames & Entrances), VIP / Noble / CP Couple / Paid Access
 * Self / Owner View Signals: isOwner, getCurrentUserId
 * Domain Role Signals: isRoomOwner, onMic, RoomManagerListActivity, isManager, headwear, CpRelationGiftHelpDialog, cpRelationGiftHelpDialog
 * Key Role Branches:
 *   - L448 [Host / Master / Slave]: if (AvRoomDataManager.get().isOnMic(fo2.c(IAuthCore.class).getCurrentUid()) || AvRoomDataManager
 *   - L1259 [Self vs Other]: if (!AvRoomDataManager.get().isOwner(roomInfo2.getUid()) && (iUserCoreC = fo2.c(IUserCore.class)
 *   - L1285 [Host / Master / Slave]: if (!AvRoomDataManager.get().isRoomOwner() && (roomInfoI = baseRoomDetailsFragment.getMvpPresent
 *   - L1399 [Self vs Other]: if (!AvRoomDataManager.get().isOwner(roomInfo2.getUid()) && (iUserCoreC = fo2.c(IUserCore.class)
 *   - L1443 [Host / Master / Slave]: if (!AvRoomDataManager.get().isMiniEnter() && !AvRoomDataManager.get().isRoomOwner() && !z) {
 */

public abstract class BaseRoomDetailsFragment<VB extends y9e, V extends u66, P extends BaseRoomDetailPresenter<V>> extends TakePhotoMvpFragment<V, P> implements u66, arb, mg8, l72, ar5, ex7, nvd, px7, pya, rza, r6e, zw7, ju0, a3c, vc9, cy8, gy8, xd9, wya {
    public static final /* synthetic */ int Q = 0;
    public ava A;
    public v51 B;
    public kya C;
    public ixa D;
    public xta E;
    public final ta7 F;
    public final ta7 G;
    public aza H;
    public aza I;
    public final ta7 J;
    public CommonSelectPopupDialog K;
    public long L;
    public int M;
    public final hu0 N;
    public final px0 O;
    public LuckyBagReceiveDialog P;
    public nq6 c;
    public int e;
    public RoomInfoPreloadModel f;
    public boolean g;
    public boolean h;
    public y9e i;
    public final cy0 j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public long o;
    public boolean p;
    public final RecyclerView.RecycledViewPool q;
    public mu8 r;
    public kr5 s;
    public fua t;
    public uza u;
    public xza v;
    public fva w;
    public vza x;
    public yza y;
    public xua z;
    public final String a = "BaseRoomDetailsFragment";
    public long b = -1;
    public int d = -1;

        @m43(c = "com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment$onViewCreated$1", f = "BaseRoomDetailsFragment.kt", l = {643}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        int label;

        public AnonymousClass1(in2<? super AnonymousClass1> in2Var) {
            super(2, in2Var);
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            return new AnonymousClass1(in2Var);
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                com.tongdaxing.erban.lib_stream.a aVar = com.tongdaxing.erban.lib_stream.a.a;
                Object obj2 = com.tongdaxing.erban.lib_stream.a.b.get(com.tongdaxing.erban.lib_stream_agora.a.class);
                com.tongdaxing.erban.lib_stream_agora.a aVar2 = (com.tongdaxing.erban.lib_stream_agora.a) (obj2 instanceof q46 ? (q46) obj2 : null);
                if (aVar2 != null) {
                    this.label = 1;
                    obj = aVar2.m.u(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.a;
            }
            if (i != 1) {
                l10.k("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            RtcEngineEx rtcEngineEx = (RtcEngineEx) obj;
            if (rtcEngineEx != null) {
                FaceBeautySource.initialize(BaseApplication.INSTANCE.getApp(), rtcEngineEx);
            }
            return Unit.a;
        }
    }

    public BaseRoomDetailsFragment() {
        new Object() { // from class: com.tongdaxing.xchat_core.gift.combo.GiftComboUtils$BannerTracker
            private final List<Integer> countList;

            {
                List mission_definitions = GiftComboUtils.INSTANCE.getMISSION_DEFINITIONS();
                ArrayList arrayList = new ArrayList();
                for (Object obj : mission_definitions) {
                    if (((MissionDefinition) obj).getType() == MissionDefinition.Companion.getTYPE_BANNER()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(z42.o(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Integer.valueOf(((MissionDefinition) it.next()).getTargetCount()));
                }
                this.countList = arrayList2;
            }

            public final List<Integer> getCountList() {
                return this.countList;
            }

            public final int takeCompletedCounts(GiftReceiveInfo giftReceiveInfo) {
                giftReceiveInfo.getClass();
                Iterator it = this.countList.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (iIntValue != ((int) giftReceiveInfo.getComboFrequencyCount())) {
                        long j = iIntValue;
                        if (giftReceiveInfo.getComboFrequencyCount() <= j || giftReceiveInfo.getComboFrequencyCount() - ((long) giftReceiveInfo.getIgnoreComboCount()) >= j) {
                        }
                    }
                    return iIntValue;
                }
                return 0;
            }
        };
        this.j = new cy0(this);
        this.k = true;
        this.m = true;
        this.n = true;
        this.o = 30000L;
        RecyclerView.RecycledViewPool recycledViewPool = new RecyclerView.RecycledViewPool();
        recycledViewPool.setMaxRecycledViews(0, 12);
        recycledViewPool.setMaxRecycledViews(1, 8);
        recycledViewPool.setMaxRecycledViews(2, 4);
        recycledViewPool.setMaxRecycledViews(4, 2);
        recycledViewPool.setMaxRecycledViews(5, 2);
        recycledViewPool.setMaxRecycledViews(6, 2);
        recycledViewPool.setMaxRecycledViews(7, 2);
        recycledViewPool.setMaxRecycledViews(8, 2);
        this.q = recycledViewPool;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.F = kotlin.a.a(lazyThreadSafetyMode, new lx0(this, 14));
        this.G = kotlin.a.a(lazyThreadSafetyMode, new lx0(this, 15));
        this.J = kotlin.a.a(lazyThreadSafetyMode, new lx0(this, 0));
        this.N = new hu0(this, 1);
        this.O = new px0(this, 0);
    }

    public static /* synthetic */ void p8(BaseRoomDetailsFragment baseRoomDetailsFragment, long j, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = -1;
        }
        baseRoomDetailsFragment.o8(i, 0, j);
    }

    public static /* synthetic */ void v8(BaseRoomDetailsFragment baseRoomDetailsFragment, String str) {
        baseRoomDetailsFragment.u8(str, RoomInputMessagePresentation.DEFAULT);
    }

    public abstract LuckyBagFloatView A7();

    public final void A8() {
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.room_click_hourrank);
        int i = HourRankActivity.k;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        long j = this.b;
        Intent intentPutExtra = new Intent(contextRequireContext, HourRankActivity.class).putExtra("roomId", j).putExtra("roomType", this.M);
        intentPutExtra.getClass();
        contextRequireContext.startActivity(intentPutExtra);
    }

    public void B0() {
        if (AvRoomDataManager.get().isOnMic(fo2.c(IAuthCore.class).getCurrentUid()) || AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
            showDialogFragment(new DynamicFaceDialog());
        } else {
            toast(R.string.speak_must_on_mic_tip);
        }
    }

    @Override // defpackage.ar5
    public final void B1(int i, String str) {
        if (i == 13) {
            showDialogFragment(new CpGiftHelpDialog());
            return;
        }
        CpRelationGiftHelpDialog cpRelationGiftHelpDialog = new CpRelationGiftHelpDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("relation_type", i);
        bundle.putString("gift_name", str);
        cpRelationGiftHelpDialog.setArguments(bundle);
        showDialogFragment(cpRelationGiftHelpDialog);
    }

    public LuckyCountDownView B7() {
        return null;
    }

    public final void B8() {
        int i = this.M;
        boolean zIsOwnerOnMic = AvRoomDataManager.get().isOwnerOnMic();
        boolean zO = getMvpPresenter().o();
        Bundle bundle = new Bundle();
        bundle.putInt("roomType", i);
        bundle.putBoolean("onMic", zIsOwnerOnMic);
        bundle.putBoolean("isManager", zO);
        RoomFunctionDialog roomFunctionDialog = new RoomFunctionDialog();
        roomFunctionDialog.setArguments(bundle);
        showDialogFragment(roomFunctionDialog);
    }

    @Override // defpackage.ju0
    public final void C3() {
        if (ChatUtil.checkBanned() || AvRoomDataManager.get().getCurrentRoomInfo() == null) {
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Room_Click_enter_chat_window_1800);
        v8(this, null);
    }

    @Override // defpackage.ar5
    public final void C5(GiftInfo giftInfo, List list, int i, long j, long j2, long j3, int i2) {
        int i3;
        giftInfo.getClass();
        int giftId = giftInfo.getGiftId();
        if (giftId == 19) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_Send_interface_V1650);
        } else if (giftId == 20) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Give_an_upgrade_gift_V1650);
        }
        AvRoomVideoTeamPkData avRoomVideoTeamPkData = AvRoomVideoTeamPkData.INSTANCE;
        int i4 = 1;
        if (!avRoomVideoTeamPkData.isInPK() || TextUtils.isEmpty(avRoomVideoTeamPkData.getMatchId())) {
            getMvpPresenter().w(giftInfo.getGiftId(), list, i, j, j2, j3, false, null);
        } else {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Total_amount_gifts_given_PK_1670);
            if (list.size() == 1) {
                long roomIdByUid = avRoomVideoTeamPkData.getRoomIdByUid(((Number) list.get(0)).longValue());
                BaseRoomDetailPresenter mvpPresenter = getMvpPresenter();
                long jLongValue = ((Number) list.get(0)).longValue();
                int giftId2 = giftInfo.getGiftId();
                mvpPresenter.l().s(roomIdByUid, jLongValue, 3, giftId2, kotlin.collections.a.b(list.get(0)), i, j, j2, j3, false, UiStateKt.toastDefault, avRoomVideoTeamPkData.getMatchId(), avRoomVideoTeamPkData.getPkRecordId(), false, new ix0(mvpPresenter, giftId2, i4));
            } else {
                BaseRoomDetailPresenter mvpPresenter2 = getMvpPresenter();
                int giftId3 = giftInfo.getGiftId();
                String matchId = avRoomVideoTeamPkData.getMatchId();
                String pkRecordId = avRoomVideoTeamPkData.getPkRecordId();
                mvpPresenter2.getClass();
                RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                if (currentRoomInfo != null) {
                    mvpPresenter2.l().s(currentRoomInfo.getRoomId(), currentRoomInfo.getUid(), currentRoomInfo.getRoomType(), giftId3, list, i, j, j2, j3, false, UiStateKt.toastDefault, matchId, pkRecordId, false, new ix0(mvpPresenter2, giftId3, 2));
                }
            }
        }
        if (this.n) {
            this.n = false;
            i3 = 1;
            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new BaseRoomDetailsFragment$giftPagerSelectorDelegateSendGiftBtnClick$1(this, null), 1, (Object) null);
        } else {
            i3 = 1;
        }
        if (i2 == i3) {
            if (this.M == 3) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Voice_Hourly_Ranking_Click_to_send_a_gift_v1630);
            } else {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Video_Hourly_Ranking_Click_to_send_a_gift_v1630);
            }
        }
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        appGlobalVariable.addUserTag(appGlobalVariable.getEVENT_TAG_SEND_GIFT());
    }

    public abstract ViewStub C7();

    public final void C8() {
        this.e = 0;
        Bundle bundle = new Bundle();
        ShareRoomTabDialog shareRoomTabDialog = new ShareRoomTabDialog();
        shareRoomTabDialog.setArguments(bundle);
        showDialogFragment(shareRoomTabDialog);
    }

    public ViewStub D7() {
        return null;
    }

    public final void D8(long j) {
        z5a z5aVar = UserInfoDialog.s;
        long j2 = this.b;
        z5aVar.getClass();
        UserInfoDialog userInfoDialogD = z5a.d(j, j2, false);
        userInfoDialogD.e.setValue(userInfoDialogD, UserInfoDialog.t[0], this);
        showDialogFragment(userInfoDialogD);
    }

    @Override // defpackage.ju0
    public final void E0() {
        m8();
    }

    public final void E3() {
        if (this.e != 1) {
            if (getContext() == null) {
                return;
            }
            startActivity(new Intent(requireContext(), ShareToFansActivity.class));
            return;
        }
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI != null) {
            int i = ShareToFansActivity.l;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            long uid = roomInfoI.getUid();
            int roomType = roomInfoI.getRoomType();
            UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
            ksb.a(contextRequireContext, new ShareRoomCardInfo(uid, roomType, cacheLoginUserInfo != null ? cacheLoginUserInfo.nick : null, roomInfoI.getAvatar(), TextUtils.isEmpty(roomInfoI.getTitle()) ? roomInfoI.getNick() : roomInfoI.getTitle(), AvRoomDataManager.get().getPublicity()));
        }
    }

    public abstract ViewStub E7();

    public final void E8(final long j, final UserInfo userInfo) {
        userInfo.getClass();
        final RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI == null) {
            return;
        }
        final BaseRoomDetailPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        com.wooya.mobile.room.model.a aVarL = mvpPresenter.l();
        HttpRequestCallBack<Json> httpRequestCallBack = new HttpRequestCallBack<Json>() { // from class: com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter$checkUserBlacklist$1
            public final void onFailure(int i, String str) {
                str.getClass();
                BaseRoomDetailPresenter baseRoomDetailPresenter = mvpPresenter;
                if (baseRoomDetailPresenter.getMvpView() != null) {
                    h66 mvpView = baseRoomDetailPresenter.getMvpView();
                    mvpView.getClass();
                    mvpView.toast(i + " " + str);
                }
            }

            public final void onSuccess(String str, Object obj) {
                Json json = (Json) obj;
                str.getClass();
                json.getClass();
                final BaseRoomDetailPresenter baseRoomDetailPresenter = mvpPresenter;
                if (baseRoomDetailPresenter.getMvpView() != null) {
                    final boolean zBoo = json.boo("inBlacklist");
                    a aVarL2 = baseRoomDetailPresenter.l();
                    Long lValueOf = Long.valueOf(j);
                    final RoomInfo roomInfo = roomInfoI;
                    Long lValueOf2 = Long.valueOf(roomInfo.getRoomId());
                    final long j2 = j;
                    final UserInfo userInfo2 = userInfo;
                    aVarL2.n(lValueOf, lValueOf2, new HttpRequestCallBack<RoomUserRoleBean>() { // from class: com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter$checkUserBlacklist$1$onSuccess$1
                        public boolean a;

                        public final void onFinish() {
                            boolean zIsVideoRoom = roomInfo.isVideoRoom();
                            BaseRoomDetailPresenter baseRoomDetailPresenter2 = baseRoomDetailPresenter;
                            if (zIsVideoRoom) {
                                h66 mvpView = baseRoomDetailPresenter2.getMvpView();
                                mvpView.getClass();
                                ((u66) mvpView).l2(j2, zBoo, userInfo2, this.a);
                                return;
                            }
                            h66 mvpView2 = baseRoomDetailPresenter2.getMvpView();
                            mvpView2.getClass();
                            ((u66) mvpView2).G6(j2, zBoo, userInfo2, this.a);
                        }

                        public final void onSuccess(String str2, Object obj2) {
                            RoomUserRoleBean roomUserRoleBean = (RoomUserRoleBean) obj2;
                            this.a = roomUserRoleBean != null ? roomUserRoleBean.isRoomAdmin() : false;
                        }

                        public final void onFailure(int i, String str2) {
                        }
                    });
                }
            }
        };
        Map defaultParams = aVarL.getDefaultParams();
        defaultParams.put("tgUid", String.valueOf(j));
        OkHttpManager.getInstance().getRequest(UriProvider.getCheckBlacklist(), defaultParams, httpRequestCallBack);
    }

    public abstract LuckyPoundView F7();

    public void F8(DomiModularInfo domiModularInfo) {
        domiModularInfo.getClass();
        SingleToastUtil.showToast(R.string.sud_game_can_not_open1);
    }

    @Override // defpackage.u66
    public final void G6(long j, boolean z, UserInfo userInfo, boolean z2) {
        userInfo.getClass();
        String string = getString(z ? R.string.remove_to_personal_black_list : R.string.add_to_personal_black_list);
        string.getClass();
        ArrayList arrayList = new ArrayList();
        W6(arrayList, userInfo);
        getMvpPresenter().getClass();
        if (BaseRoomDetailPresenter.q()) {
            arrayList.add(new te1(getString(z2 ? R.string.cancel_team_admin : R.string.set_team_admin), new xx0(this, z2, j)));
            arrayList.add(new te1(getString(R.string.add_to_room_black_list), new kx0(this, j, 5)));
            arrayList.add(com.wooya.mobile.room.avroom.other.e.f(getDialogManager(), String.valueOf(userInfo.uid), userInfo.nick));
        } else if (getMvpPresenter().o()) {
            getMvpPresenter().getClass();
            if (!BaseRoomDetailPresenter.p(j) && !z2) {
                arrayList.add(com.wooya.mobile.room.avroom.other.e.f(getDialogManager(), String.valueOf(userInfo.uid), userInfo.nick));
                arrayList.add(new te1(getString(R.string.add_to_room_black_list), new kx0(this, j, 12)));
            }
            arrayList.add(new te1(string, new xx0(z, this, j, 6)));
        } else {
            arrayList.add(new te1(string, new xx0(z, this, j, 7)));
        }
        arrayList.add(new te1(getString(R.string.report_user), new kx0(this, j, 15)));
        if (getMvpPresenter().hasOfficialUserRole(3)) {
            arrayList.add(new te1(getString(R.string.user_block), new kx0(this, j, 22)));
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.g(getString(R.string.cancel), arrayList);
        }
    }

    public MessageGiftNotifyView G7() {
        return null;
    }

    public final void G8() {
        if (this.p && Build.VERSION.SDK_INT >= 26) {
            PictureInPictureParams pictureInPictureParamsL7 = L7();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.setPictureInPictureParams(pictureInPictureParamsL7);
            }
        }
    }

    @Override // defpackage.u66
    public final void H0(List list) {
        RoomBannerViewPager roomBannerViewPagerA;
        fua fuaVar = this.t;
        if (fuaVar == null) {
            Intrinsics.h("_roomBanner");
            throw null;
        }
        ViewStub viewStubG7 = g7();
        zg7 lifecycle = getLifecycle();
        lifecycle.getClass();
        viewStubG7.getClass();
        if (list == null || list.isEmpty()) {
            return;
        }
        RoomBannerViewPager roomBannerViewPagerA2 = fuaVar.a();
        if ((roomBannerViewPagerA2 != null ? roomBannerViewPagerA2.getBannerClickListener() : null) == null && (roomBannerViewPagerA = fuaVar.a()) != null) {
            roomBannerViewPagerA.setBannerClickListener(fuaVar.b);
        }
        if (fuaVar.a() == null) {
            RoomBannerViewPager roomBannerViewPagerInflate = viewStubG7.inflate();
            RoomBannerViewPager roomBannerViewPager = roomBannerViewPagerInflate instanceof RoomBannerViewPager ? roomBannerViewPagerInflate : null;
            if (roomBannerViewPager != null) {
                fuaVar.a.setValue(fuaVar, fua.c[0], roomBannerViewPager);
            }
        }
        RoomBannerViewPager roomBannerViewPagerA3 = fuaVar.a();
        if (roomBannerViewPagerA3 != null) {
            List list2 = list.isEmpty() ? null : list;
            if (list2 != null) {
                roomBannerViewPagerA3.m(0, 0, 0);
                ((BannerViewPager) roomBannerViewPagerA3).j = new cs4(1);
                Context context = roomBannerViewPagerA3.getContext();
                context.getClass();
                roomBannerViewPagerA3.q(iff.Q(context));
                roomBannerViewPagerA3.p(new sq8(10, roomBannerViewPagerA3, list));
                lifecycle.a(roomBannerViewPagerA3);
                ((BannerViewPager) roomBannerViewPagerA3).o = lifecycle;
                roomBannerViewPagerA3.setVisibility(0);
                roomBannerViewPagerA3.a(list2);
            }
        }
    }

    public void H3(int i, boolean z) {
        View viewP7 = P7();
        if (viewP7 != null) {
            ViewGroup.MarginLayoutParams layoutParams = viewP7.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? layoutParams : null;
            if (marginLayoutParams == null) {
                return;
            }
            if (z) {
                marginLayoutParams.bottomMargin = getResources().getDimensionPixelOffset(R.dimen.dp_16) + i;
            } else {
                marginLayoutParams.bottomMargin = 0;
            }
            viewP7.setLayoutParams(marginLayoutParams);
        }
    }

    public final void H5() {
        if (this.e != 1) {
            if (getContext() == null) {
                return;
            }
            startActivity(new Intent(requireContext(), ShareToFriendsActivity.class));
            return;
        }
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI != null) {
            int i = ShareToFriendsActivity.l;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            long uid = roomInfoI.getUid();
            int roomType = roomInfoI.getRoomType();
            UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
            qsb.a(contextRequireContext, new ShareRoomCardInfo(uid, roomType, cacheLoginUserInfo != null ? cacheLoginUserInfo.nick : null, roomInfoI.getAvatar(), TextUtils.isEmpty(roomInfoI.getTitle()) ? roomInfoI.getNick() : roomInfoI.getTitle(), AvRoomDataManager.get().getPublicity()));
        }
    }

    public MessageGiftNotifyViewPager H7() {
        return null;
    }

    public final void H8(RoomInfo roomInfo) {
        BaseRoomFrameActivity activity = getActivity();
        BaseRoomFrameActivity baseRoomFrameActivity = activity instanceof BaseRoomFrameActivity ? activity : null;
        if (baseRoomFrameActivity != null) {
            baseRoomFrameActivity.b1(roomInfo);
        }
    }

    public MessageView I7() {
        return null;
    }

    public final void I8() {
        TextView textViewN7 = N7();
        if (textViewN7 == null) {
            return;
        }
        if (!DemoCache.isRoomWaterMarkOpen()) {
            CommonViewExtKt.setGone(textViewN7);
            return;
        }
        fo2.c(IAuthCore.class).getCurrentUid();
        RoomInfoPreloadModel roomInfoPreloadModel = this.f;
        if (roomInfoPreloadModel != null) {
            roomInfoPreloadModel.getRoomUid();
        }
        String strL = z8.l("GMT+7 ", TimeUtils.getDateTimeUTC7String(System.currentTimeMillis(), "yyyy-MM-dd HH:mm:ss"));
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        textViewN7.setText(strL.concat(" ID:" + (cacheLoginUserInfo != null ? Long.valueOf(cacheLoginUserInfo.erbanNo) : null)));
        CommonViewExtKt.setVisible(textViewN7);
    }

    public abstract com.wooya.mobile.room.avroom.widget.micro.a J7();

    public final void J8(long j) {
        NamingGiftWallDialog.i.getClass();
        Bundle bundle = new Bundle();
        bundle.putLong("UID", j);
        bundle.putBoolean("isMySelf", AvRoomDataManager.get().isOwner(j));
        NamingGiftWallDialog namingGiftWallDialog = new NamingGiftWallDialog();
        namingGiftWallDialog.setArguments(bundle);
        namingGiftWallDialog.h.setValue(namingGiftWallDialog, NamingGiftWallDialog.j[0], this);
        showDialogFragment(namingGiftWallDialog);
    }

    @Override // defpackage.a3c
    public void K0(int i) {
        if (!isAdded() || this.i == null) {
            return;
        }
        Q7().a(w7()).R(i);
    }

    @Override // defpackage.a3c
    public void K2(int i) {
        if (!isAdded() || this.i == null) {
            return;
        }
        Q7().a(w7()).R(0);
    }

    public ViewStub K7() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    public final PictureInPictureParams L7() {
        int i = this.M;
        int i2 = 8;
        int i3 = 6;
        if (i != 6) {
            if (i != 8) {
                i2 = 9;
                i3 = 16;
            } else {
                i2 = 1;
                i3 = 1;
            }
        } else if (!AvRoomDataManager.get().hasMemberInPk() && !AvRoomVideoTeamPkData.INSTANCE.isInPK()) {
            i2 = 9;
            i3 = 16;
        }
        PictureInPictureParams pictureInPictureParamsBuild = new PictureInPictureParams.Builder().setAspectRatio(new Rational(i2, i3)).build();
        pictureInPictureParamsBuild.getClass();
        return pictureInPictureParamsBuild;
    }

    public RoomNotifyTipLayout M7() {
        return null;
    }

    public final void N2() {
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI == null) {
            return;
        }
        fo2.c(IShareCore.class).shareRoom(this, roomInfoI.getUid(), roomInfoI.getType());
    }

    public TextView N7() {
        return null;
    }

    public ShareResultView O7() {
        return null;
    }

    public abstract View P7();

    public final kr5 Q7() {
        kr5 kr5Var = this.s;
        if (kr5Var != null) {
            return kr5Var;
        }
        Intrinsics.h("_giftSelector");
        throw null;
    }

    public final void R7(String str, String str2) {
        Editable editableText;
        str.getClass();
        str2.getClass();
        xta xtaVar = this.E;
        if (xtaVar != null) {
            int i = xtaVar.e;
            String strH = ric.h("@", str2, " ");
            yta ytaVar = (yta) xtaVar.h.getValue(xtaVar, xta.i[0]);
            if (ytaVar != null) {
                xtaVar.f = true;
                wc5 wc5Var = ((aza) ytaVar).s;
                if (wc5Var != null && (editableText = wc5Var.d.getEditableText()) != null) {
                    editableText.insert(i, strH);
                }
                xtaVar.f = false;
            }
            xtaVar.a().onInsertText(i, strH);
            xtaVar.a().addRoomAitMember(str, str2, 2, i);
        }
    }

    @Override // defpackage.ar5
    public final void S1(long j) {
        D8(j);
    }

    public void T7() {
        U6("loadBlindBoxButton", new lx0(this, 2));
        U6("loadMissionView", new lx0(this, 3));
        U6("loadCrystalButton", new lx0(this, 4));
        U6("delayShowOnlineUser", new lx0(this, 5));
        U6("delayShowBottomViewAndBanners", new lx0(this, 6));
    }

    public final void U6(String str, Function0 function0) {
        if (!isAdded() || this.i == null) {
            return;
        }
        com.wooya.mobile.room.avroom.other.f fVar = com.wooya.mobile.room.avroom.other.f.a;
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        com.wooya.mobile.room.avroom.other.f.a(viewLifecycleOwner, "room_other_info", str, new mx0(this, function0, 1));
    }

    public final void U7(LuckyBagInfo luckyBagInfo) {
        luckyBagInfo.getClass();
        if (luckyBagInfo.isHadGrab()) {
            int i = RoomLuckyBagRecordActivity.n;
            Context context = ((BaseMvpFragment) this).mContext;
            context.getClass();
            pia.U(context, luckyBagInfo);
            return;
        }
        if (this.P != null) {
            return;
        }
        LuckyBagReceiveDialog.l.getClass();
        LuckyBagReceiveDialog luckyBagReceiveDialog = new LuckyBagReceiveDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable("LUCKY_BAG_INFO", luckyBagInfo);
        luckyBagReceiveDialog.setArguments(bundle);
        this.P = luckyBagReceiveDialog;
        luckyBagReceiveDialog.d.setValue(luckyBagReceiveDialog, LuckyBagReceiveDialog.m[0], this);
        showDialogFragment(this.P);
    }

    public final void V6(String str, Function0 function0) {
        if (!isAdded() || this.i == null) {
            return;
        }
        com.wooya.mobile.room.avroom.other.f fVar = com.wooya.mobile.room.avroom.other.f.a;
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        mx0 mx0Var = new mx0(this, function0, 0);
        a86 a86VarB = com.wooya.mobile.room.avroom.other.f.b(viewLifecycleOwner);
        a86VarB.b(new tp(a86VarB, "room_other_info", str, mx0Var));
    }

    public final void V7(int i) {
        switch (i) {
            case 4:
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Jump_to_the_VIP_page_through_VIP_guidance_v1_5_9_0);
                int i2 = CommonWebViewActivity.S;
                Context context = ((BaseMvpFragment) this).mContext;
                context.getClass();
                f18.H0(context, BaseUrl.VIP_PRIVILEGE);
                break;
            case 5:
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_the_public_screen_message_for_guidance_v1_5_9_0);
                v8(this, UiStateKt.toastDefault);
                break;
            case 6:
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Send_gifts_to_anchors_through_the_anchor_gift_guide_v1_5_9_0);
                r8();
                break;
            case 7:
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Through_public_screen_messages_guide_attention_to_the_anchor_v1_5_9_0);
                ServerApi serverApi = RxNet.Companion.get().getServerApi();
                ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
                defaultParam.put("ticket", zk3.c(fo2.c(IAuthCore.class), defaultParam, "uid", IAuthCore.class).getTicket());
                defaultParam.put("roomId", String.valueOf(this.b));
                Unit unit = Unit.a;
                addDisposable(RxUtilsKt.observeOnMainThread$default(serverApi.doAttentionRoom(defaultParam), (Function1) new jx0(this, 5), (Function1) new ih0(10), (Function0) null, false, 12, (Object) null));
                break;
            case 8:
                C8();
                break;
        }
    }

    public final void W0() {
        String nick;
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        int i = DynamicCreateActivity.J;
        Context contextRequireContext2 = requireContext();
        contextRequireContext2.getClass();
        long roomId = roomInfoI.getRoomId();
        String avatar = roomInfoI.getAvatar();
        String title = roomInfoI.getTitle();
        long uid = roomInfoI.getUid();
        String nick2 = roomInfoI.getNick();
        int onlineNum = roomInfoI.getOnlineNum();
        RoomQueueInfo roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(-1);
        DynamicShareRoomBean dynamicShareRoomBean = new DynamicShareRoomBean((roomQueueMemberInfoByMicPosition != null ? roomQueueMemberInfoByMicPosition.mChatRoomMember : null) != null, onlineNum, roomId, uid, nick2, avatar, title, 0, 128, (DefaultConstructorMarker) null);
        UserInfo userInfo = new UserInfo();
        IMChatRoomMember roomUser = AvRoomDataManager.get().getRoomUser();
        userInfo.uid = roomUser != null ? roomUser.getLongAccount() : 0L;
        IMChatRoomMember roomUser2 = AvRoomDataManager.get().getRoomUser();
        if (roomUser2 == null || (nick = roomUser2.getNick()) == null) {
            nick = UiStateKt.toastDefault;
        }
        userInfo.nick = nick;
        Unit unit = Unit.a;
        contextRequireContext.startActivity(x34.b(contextRequireContext2, dynamicShareRoomBean, userInfo));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001d  */
    public final void W6(ArrayList arrayList, UserInfo userInfo) {
        if (getMvpPresenter().o()) {
            BaseRoomDetailPresenter mvpPresenter = getMvpPresenter();
            long j = userInfo.uid;
            mvpPresenter.getClass();
            if (BaseRoomDetailPresenter.p(j)) {
                getMvpPresenter().getClass();
                if (!BaseRoomDetailPresenter.q() && !getMvpPresenter().isSuperRoomManger() && !getMvpPresenter().hasOfficialUserRole(10)) {
                    return;
                }
            }
        } else {
            getMvpPresenter().getClass();
            if (!BaseRoomDetailPresenter.q()) {
                return;
            }
        }
        arrayList.add(new te1(getString(R.string.room_operate_shut_up), new hb(3, this, userInfo)));
    }

    public final void W7(String str) {
        int i = CommonWebViewActivity.S;
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        f18.H0(context, str);
    }

    public void X2(boolean z) {
        this.l = z;
    }

    public void X6() {
        wt6.Y(this.a, "appOnBackground ", new long[]{701});
    }

    public abstract boolean X7();

    @Override // defpackage.ju0
    public final void Y2() {
        r8();
    }

    @Override // defpackage.ju0
    public final void Y5() {
        n8();
    }

    public void Y6() {
        wt6.Y(this.a, "appOnForeground ", new long[]{701});
    }

    public void Z6(long j) {
        nq6 nq6Var;
        if (this.b == j && (nq6Var = this.c) != null && nq6Var.isActive()) {
            return;
        }
        nq6 nq6Var2 = this.c;
        if (nq6Var2 != null) {
            nq6Var2.cancel((CancellationException) null);
        }
        this.b = j;
        if (this.i == null) {
            return;
        }
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ih7 ih7VarA = androidx.lifecycle.c.a(viewLifecycleOwner);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        this.c = CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new BaseRoomDetailsFragment$bindRoomId$$inlined$observeRoomEvent$1(j, null, this, j), 1, (Object) null);
        MessageView messageViewI7 = I7();
        if (messageViewI7 != null) {
            CommonViewExtKt.visible(messageViewI7.c.b, this.M == 3);
        }
        LuckyPoundView luckyPoundViewF7 = F7();
        luckyPoundViewF7.getClass();
        np2 np2VarD = ep.D(luckyPoundViewF7);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(np2VarD, (dp2) null, new LuckyPoundView$bindRoom$$inlined$observeRoomEvent$1(j, null, luckyPoundViewF7), 1, (Object) null);
        LuckyBagFloatView luckyBagFloatViewA7 = A7();
        luckyBagFloatViewA7.getClass();
        np2 np2VarD2 = ep.D(luckyBagFloatViewA7);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(np2VarD2, (dp2) null, new LuckyBagFloatView$bindRoom$$inlined$observeRoomEvent$1(j, null, luckyBagFloatViewA7), 1, (Object) null);
        y7().b(j);
    }

    public final void a7(long j) {
        ay0 ay0Var = new ay0(j, 0, this);
        Ref.IntRef intRef = new Ref.IntRef();
        CommonSelectPopupDialog commonSelectPopupDialogT = gw6.T(R.string.outer_block_user, R.string.outer_block_anchor_reason, CommonSelectPopupDialog.l, new y94(intRef, 3), new g92(new k1d(7, ay0Var, intRef), 0));
        this.K = commonSelectPopupDialogT;
        showDialogFragment(commonSelectPopupDialogT);
    }

    @Override // defpackage.ar5
    public final void b3(GiftInfo giftInfo, int i, String str) {
        str.getClass();
        MessageGiftSendDialog messageGiftSendDialog = new MessageGiftSendDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("giftInfo", giftInfo);
        bundle.putInt("count", i);
        bundle.putLong("selectUid", 0L);
        messageGiftSendDialog.setArguments(bundle);
        messageGiftSendDialog.show(getChildFragmentManager(), "MessageGiftSendDialog");
    }

    public boolean b7() {
        if (this.i == null) {
            return true;
        }
        return !Q7().d();
    }

    public void b8(boolean z) {
        this.p = z;
        if (isAdded()) {
            J7().d(z);
        }
    }

    public final void c7(GiftReceiveInfo giftReceiveInfo) {
        MessageGiftNotifyView messageGiftNotifyViewG7;
        GiftInfo giftInfo = giftReceiveInfo.getGiftInfo();
        if (giftInfo != null && giftInfo.getGiftType() == 19) {
            List<Long> targetUids = giftReceiveInfo.getTargetUids();
            boolean z = false;
            if (targetUids != null) {
                for (Long l : targetUids) {
                    BaseRoomDetailPresenter mvpPresenter = getMvpPresenter();
                    l.getClass();
                    if (mvpPresenter.isMyself(l.longValue())) {
                        z = true;
                    }
                }
            }
            if (!(getMvpPresenter().isMyself(giftReceiveInfo.getTargetUid()) ? true : z) || (messageGiftNotifyViewG7 = G7()) == null) {
                return;
            }
            MessageGiftBean messageGiftBean = new MessageGiftBean((String) null, 0L, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, (String) null, 0L, 2047, (DefaultConstructorMarker) null);
            messageGiftBean.setId(giftReceiveInfo.getWishId());
            messageGiftBean.setUid(giftReceiveInfo.getUid());
            messageGiftBean.setContent(giftReceiveInfo.getWishMessage());
            messageGiftBean.setGiftId(giftInfo.getGiftId());
            messageGiftBean.setGoldPrice(giftInfo.getGoldPrice());
            messageGiftBean.setGiftName(giftInfo.getGiftName());
            messageGiftBean.setNick(giftReceiveInfo.getNick());
            messageGiftBean.setGiftUrl(giftInfo.getGiftUrl());
            messageGiftBean.setGiftCount(giftReceiveInfo.getGiftNum());
            messageGiftBean.setErbanNo(giftReceiveInfo.getErbanNo());
            messageGiftNotifyViewG7.b(messageGiftBean);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c8(final RoomInfo roomInfo, final boolean z) {
        String string;
        Bundle bundle;
        FloatingScreenView floatingScreenViewA;
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        debugUtils.logTime(debugUtils.getTAG_ENTER_ROOM(), "onRoomEnter");
        if (this.g || this.i == null) {
            return;
        }
        H8(roomInfo);
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        final int i = 1;
        this.k = roomInfo.getPublicChatSwitch() == 0;
        if (this.b <= 0) {
            Z6(roomInfo.getRoomId());
        }
        AudienceConfigManager.INSTANCE.logConfig();
        long j = this.b;
        final Object[] objArr4 = objArr3 == true ? 1 : 0;
        AppFlowBus.postDebugRoomMsg(j, new Function0() { // from class: yx0
            public final Object invoke() {
                IUserCore iUserCoreC;
                hxb hxbVarRequestUserInfo;
                int i2 = objArr4;
                RoomInfo roomInfo2 = roomInfo;
                switch (i2) {
                    case 0:
                        int i3 = BaseRoomDetailsFragment.Q;
                        long roomId = roomInfo2.getRoomId();
                        long uid = roomInfo2.getUid();
                        IMChatRoomMember ownerMember = AvRoomDataManager.get().getOwnerMember();
                        String account = ownerMember != null ? ownerMember.getAccount() : null;
                        int roomMode = roomInfo2.getRoomMode();
                        int subMode = roomInfo2.getSubMode();
                        int micNum = roomInfo2.getMicNum();
                        StringBuilder sbS = ric.s(roomId, "房间ID：", " 房主UID ：");
                        ric.z(sbS, uid, " 本人UID ：", account);
                        zk3.y(roomMode, subMode, " 房间模式： ", " 子模式： ", sbS);
                        return zk3.j(micNum, " 麦位：", sbS);
                    default:
                        int i4 = BaseRoomDetailsFragment.Q;
                        if (!AvRoomDataManager.get().isOwner(roomInfo2.getUid()) && (iUserCoreC = fo2.c(IUserCore.class)) != null && (hxbVarRequestUserInfo = iUserCoreC.requestUserInfo(roomInfo2.getUid(), (HttpRequestCallBack) null)) != null) {
                            return hxbVarRequestUserInfo;
                        }
                        wxb wxbVar = new wxb(Boolean.TRUE);
                        return wxbVar;
                }
            }
        });
        j8(roomInfo);
        o7().K();
        getMvpPresenter().b();
        J7().a(this);
        h8("onRoomEnter");
        int i2 = 2;
        io.reactivex.internal.operators.single.b bVar = new io.reactivex.internal.operators.single.b(objArr2 == true ? 1 : 0, new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(new wxb(Boolean.TRUE).f(CoroutineThread.getRxJavaIo()), new nh0(new zx0(roomInfo, this), 21), 0), new nh0(new zx0(this, roomInfo), 22), 0), new nh0(new jx0(this, 14), 23), 0), new nh0(new Function1() { // from class: com.wooya.mobile.room.avroom.fragment.base.b
            public final Object invoke(Object obj) {
                RoomInfo roomInfoI;
                Boolean bool = (Boolean) obj;
                int i3 = BaseRoomDetailsFragment.Q;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                BaseRoomDetailsFragment baseRoomDetailsFragment = this.a;
                io.reactivex.subjects.b bVar2 = null;
                if (zBooleanValue) {
                    CoroutineScopeExtKt.launchMain$default(androidx.lifecycle.c.a(baseRoomDetailsFragment), (dp2) null, new BaseRoomDetailsFragment$loadRoomOtherInfo$4$1(baseRoomDetailsFragment, null), 1, (Object) null);
                }
                if (!AvRoomDataManager.get().isRoomOwner() && (roomInfoI = baseRoomDetailsFragment.getMvpPresenter().i()) != null) { // [ROLE: Host / Master / Slave]
                    final BaseRoomDetailPresenter mvpPresenter = baseRoomDetailsFragment.getMvpPresenter();
                    long roomId = roomInfoI.getRoomId();
                    mvpPresenter.getClass();
                    final io.reactivex.subjects.b bVar3 = new io.reactivex.subjects.b();
                    com.wooya.mobile.room.model.a aVarL = mvpPresenter.l();
                    HttpRequestCallBack<Boolean> httpRequestCallBack = new HttpRequestCallBack<Boolean>() { // from class: com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter$checkAttention$1
                        public final void onFailure(int i4, String str) {
                            str.getClass();
                            BaseRoomDetailPresenter baseRoomDetailPresenter = mvpPresenter;
                            if (baseRoomDetailPresenter.getMvpView() != null) {
                                if (i4 == 10095) {
                                    h66 mvpView = baseRoomDetailPresenter.getMvpView();
                                    mvpView.getClass();
                                    ((u66) mvpView).X2(true);
                                }
                                h66 mvpView2 = baseRoomDetailPresenter.getMvpView();
                                mvpView2.getClass();
                                mvpView2.toast(str);
                                bVar3.onSuccess(Boolean.FALSE);
                            }
                        }

                        public final void onSuccess(String str, Object obj2) {
                            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                            str.getClass();
                            BaseRoomDetailPresenter baseRoomDetailPresenter = mvpPresenter;
                            if (baseRoomDetailPresenter.getMvpView() != null) {
                                h66 mvpView = baseRoomDetailPresenter.getMvpView();
                                mvpView.getClass();
                                ((u66) mvpView).X2(zBooleanValue2);
                                bVar3.onSuccess(Boolean.TRUE);
                            }
                        }
                    };
                    Map defaultParams = aVarL.getDefaultParams();
                    defaultParams.put("roomId", String.valueOf(roomId));
                    aVarL.postRequest(UriProvider.checkAttention(), defaultParams, httpRequestCallBack);
                    bVar2 = bVar3;
                }
                return bVar2 != null ? bVar2 : new wxb(Boolean.TRUE);
            }
        }, 24), 0), new nh0(new Function1() { // from class: com.wooya.mobile.room.avroom.fragment.base.c
            public final Object invoke(Object obj) {
                int i3 = BaseRoomDetailsFragment.Q;
                ((Boolean) obj).getClass();
                BaseRoomDetailsFragment baseRoomDetailsFragment = this.a;
                CoroutineScopeExtKt.launchMain$default(androidx.lifecycle.c.a(baseRoomDetailsFragment), (dp2) null, new BaseRoomDetailsFragment$loadRoomOtherInfo$5$1(baseRoomDetailsFragment, null), 1, (Object) null);
                boolean z2 = z;
                RoomInfo roomInfo2 = roomInfo;
                if (!z2 || !roomInfo2.isAudioLiveRoom()) {
                    CoroutineScopeExtKt.launchMain$default(androidx.lifecycle.c.a(baseRoomDetailsFragment), (dp2) null, new BaseRoomDetailsFragment$loadRoomOtherInfo$5$2(baseRoomDetailsFragment, roomInfo2, null), 1, (Object) null);
                    return new wxb(Boolean.TRUE);
                }
                final BaseRoomDetailPresenter mvpPresenter = baseRoomDetailsFragment.getMvpPresenter();
                long j2 = baseRoomDetailsFragment.L;
                int i4 = baseRoomDetailsFragment.M;
                mvpPresenter.getClass();
                final io.reactivex.subjects.b bVar2 = new io.reactivex.subjects.b();
                com.wooya.mobile.room.model.a aVarL = mvpPresenter.l();
                HttpRequestCallBack<LuckyPoundBannerInfo> httpRequestCallBack = new HttpRequestCallBack<LuckyPoundBannerInfo>() { // from class: com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter$getRoomRocketData$1
                    public final void onFailure(int i5, String str) {
                        str.getClass();
                        bVar2.onSuccess(Boolean.FALSE);
                    }

                    public final void onSuccess(String str, Object obj2) {
                        u66 u66Var;
                        LuckyPoundBannerInfo luckyPoundBannerInfo = (LuckyPoundBannerInfo) obj2;
                        str.getClass();
                        if (luckyPoundBannerInfo != null && (u66Var = (u66) ((t3) mvpPresenter).mMvpView) != null) {
                            u66Var.w2(luckyPoundBannerInfo);
                        }
                        bVar2.onSuccess(Boolean.TRUE);
                    }
                };
                Map defaultParams = aVarL.getDefaultParams();
                defaultParams.put("roomType", gs7.j(j2, defaultParams, "roomUid", i4));
                aVarL.postRequest(UriProvider.roomRocketReEnter(), defaultParams, httpRequestCallBack);
                return bVar2;
            }
        }, 25), 0), new b70(this, i2));
        int i3 = 13;
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new nh0(new ih0(12), 19), new nh0(new jx0(this, i3), 20));
        bVar.d(consumerSingleObserver);
        addDisposable(consumerSingleObserver);
        U6("showVideoModeHelp", new lx0(this, 9));
        V6("getMyInRoomState", new lx0(this, 10));
        V6("requestPackageGiftList", new ds0(11));
        V6("initRoomLuckyBag", new lx0(this, 11));
        V6("actionDialogState", new lx0(this, 12));
        V6("giftGetWishList", new lx0(this, i3));
        V6("requestRoomUserInfo", new Function0() { // from class: yx0
            public final Object invoke() {
                IUserCore iUserCoreC;
                hxb hxbVarRequestUserInfo;
                int i4 = i;
                RoomInfo roomInfo2 = roomInfo;
                switch (i4) {
                    case 0:
                        int i5 = BaseRoomDetailsFragment.Q;
                        long roomId = roomInfo2.getRoomId();
                        long uid = roomInfo2.getUid();
                        IMChatRoomMember ownerMember = AvRoomDataManager.get().getOwnerMember();
                        String account = ownerMember != null ? ownerMember.getAccount() : null;
                        int roomMode = roomInfo2.getRoomMode();
                        int subMode = roomInfo2.getSubMode();
                        int micNum = roomInfo2.getMicNum();
                        StringBuilder sbS = ric.s(roomId, "房间ID：", " 房主UID ：");
                        ric.z(sbS, uid, " 本人UID ：", account);
                        zk3.y(roomMode, subMode, " 房间模式： ", " 子模式： ", sbS);
                        return zk3.j(micNum, " 麦位：", sbS);
                    default:
                        int i6 = BaseRoomDetailsFragment.Q;
                        if (!AvRoomDataManager.get().isOwner(roomInfo2.getUid()) && (iUserCoreC = fo2.c(IUserCore.class)) != null && (hxbVarRequestUserInfo = iUserCoreC.requestUserInfo(roomInfo2.getUid(), (HttpRequestCallBack) null)) != null) {
                            return hxbVarRequestUserInfo;
                        }
                        wxb wxbVar = new wxb(Boolean.TRUE);
                        return wxbVar;
                }
            }
        });
        V6("requestGiftInfos", new ds0(12));
        MessageView messageViewI7 = I7();
        if (messageViewI7 != null) {
            messageViewI7.d(AvRoomDataManager.get().isRoomMessageExtend());
        }
        if (DemoCache.readAudienceRoomConfig().getRoomFloatShow() && !AvRoomDataManager.get().isMiniEnter()) {
            IMChatRoomMember roomUser = AvRoomDataManager.get().getRoomUser();
            String roomDuckweed = roomUser != null ? roomUser.getRoomDuckweed() : null;
            if (roomDuckweed != null && roomDuckweed.length() != 0) {
                ixa ixaVar = this.D;
                if (ixaVar == null) {
                    Intrinsics.h("_roomFloatScreenContainer");
                    throw null;
                }
                ViewStub viewStubT7 = t7();
                int i4 = FloatingScreenView.m;
                IMChatRoomMember roomUser2 = AvRoomDataManager.get().getRoomUser();
                String roomDuckweed2 = roomUser2 != null ? roomUser2.getRoomDuckweed() : null;
                if (viewStubT7 != null) {
                    if (ixaVar.a() == null) {
                        FloatingScreenView floatingScreenViewInflate = viewStubT7.inflate();
                        FloatingScreenView floatingScreenView = floatingScreenViewInflate instanceof FloatingScreenView ? floatingScreenViewInflate : null;
                        if (floatingScreenView != null) {
                            ixaVar.a.setValue(ixaVar, ixa.b[0], floatingScreenView);
                        }
                    }
                    FloatingScreenView floatingScreenViewA2 = ixaVar.a();
                    if (floatingScreenViewA2 != null) {
                        floatingScreenViewA2.setShowTime(10000);
                    }
                    if (roomDuckweed2 != null && (floatingScreenViewA = ixaVar.a()) != null) {
                        floatingScreenViewA.b(roomDuckweed2);
                    }
                }
            }
        }
        if (!AvRoomDataManager.get().isMiniEnter() && !AvRoomDataManager.get().isRoomOwner() && !z) { // [ROLE: Host / Master / Slave]
            io.reactivex.internal.operators.single.c cVar = new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(hxb.g(10000L), new chf(new jx0(this, 15), 16), 0), new nh0(new jx0(this, 17), 29), 0), new nh0(new jx0(this, objArr == true ? 1 : 0), 14), 0), new chf(new jx0(this, i), 16), 0), new nh0(new jx0(this, i2), 15), 0), new nh0(new jx0(this, 3), 16), 0), new nh0(new jx0(this, 16), 26), 0);
            ConsumerSingleObserver consumerSingleObserver2 = new ConsumerSingleObserver(new nh0(new ih0(13), 27), new nh0(new ih0(14), 28));
            cVar.d(consumerSingleObserver2);
            addDisposable(consumerSingleObserver2);
        }
        if (!AvRoomDataManager.get().isRoomOwner() && !z) { // [ROLE: Host / Master / Slave]
            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new BaseRoomDetailsFragment$loadLocalRoomInfo$1(this, null), 1, (Object) null);
        }
        Bundle arguments = getArguments();
        if (arguments == null || (bundle = arguments.getBundle("ROOM_PARAMS")) == null) {
            string = null;
        } else {
            int i5 = RoomFrameLoopActivity.H;
            string = bundle.getString("ACTION_OPEN_END");
        }
        int i6 = RoomFrameLoopActivity.H;
        if (Intrinsics.b(string, "OPEN_END_ACTION_LEVEL_TASK")) {
            ClientConfigure clientConfigure = DemoCache.readClientConfigure();
            if (clientConfigure != null && clientConfigure.isRoomTasksSwitch() && (this instanceof AudioRoomDetailsFragment)) {
                ((AudioRoomDetailsFragment) this).Z8();
            }
        } else if (Intrinsics.b(string, "ACTION_OPEN_SHARE")) {
            C8();
        } else if (Intrinsics.b(string, "ACTION_OPEN_GIFT")) {
            r8();
        } else if (Intrinsics.b(string, "ACTION_OPEN_GAME_PANEL") && AppGlobalVariable.INSTANCE.showGame()) {
            d1();
        }
        if (AvRoomDataManager.get().getShowRoomMusicPlay() > 0) {
            mu8 mu8Var = this.r;
            if (mu8Var == null) {
                Intrinsics.h("_musicPlayerContainer");
                throw null;
            }
            ViewStub viewStubK7 = K7();
            if (viewStubK7 == null) {
                return;
            }
            if (mu8Var.a() == null) {
                View viewInflate = viewStubK7.inflate();
                mu8Var.a.setValue(mu8Var, mu8.b[0], viewInflate instanceof MusicPlayerView ? (MusicPlayerView) viewInflate : null);
            }
            wt6.F("MusicPlayerContainer", zk3.r("updateVoiceValue --> ", mu8Var.a() == null), new long[]{701, 713});
            MusicPlayerView musicPlayerViewA = mu8Var.a();
            if (musicPlayerViewA != null) {
                CommonViewExtKt.setVisible(musicPlayerViewA);
                c97 c97Var = musicPlayerViewA.b;
                c97Var.g.V(R.id.mini);
                c97Var.g.d0();
                c97Var.n.setCrossfade(1.0f);
                musicPlayerViewA.d();
                musicPlayerViewA.a();
                musicPlayerViewA.e();
            }
        }
    }

    @Override // defpackage.u66
    public final void d() {
        showDialogFragment(new LackOfCandyDialog());
    }

    @Override // defpackage.ju0
    public final void d1() {
        ta7 ta7Var = this.F;
        oya oyaVar = (oya) ta7Var.getValue();
        oyaVar.s.setValue(oyaVar, oya.w[0], this);
        oya oyaVar2 = (oya) ta7Var.getValue();
        if (oyaVar2.isShowing() || !checkActivityValid()) {
            oyaVar2 = null;
        }
        if (oyaVar2 != null) {
            oyaVar2.show();
        }
    }

    public void e8(RoomInfo roomInfo) {
        getMvpPresenter().b();
        BaseRoomDetailPresenter mvpPresenter = getMvpPresenter();
        long j = this.b;
        mvpPresenter.getClass();
        nxb nxbVar = new nxb(1, mvpPresenter.n(fo2.c(IAuthCore.class).getCurrentUid(), j), new nh0(new mp(j, 1), 13));
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new nh0(new jx0(this, 6), 18), io.reactivex.internal.functions.a.e);
        nxbVar.d(consumerSingleObserver);
        addDisposable(consumerSingleObserver);
        i8(-2, roomInfo.getRoomId());
        h8("ROOM_RECONNECT");
        G8();
    }

    @Override // defpackage.u66
    public final void f(AccountBanInfo accountBanInfo) {
        BottomSheetDialogFragment bottomSheetDialogFragment = this.K;
        if (bottomSheetDialogFragment != null) {
            if (!bottomSheetDialogFragment.isAdded()) {
                bottomSheetDialogFragment = null;
            }
            if (bottomSheetDialogFragment != null) {
                bottomSheetDialogFragment.dismissAllowingStateLoss();
            }
        }
        if (accountBanInfo == null || accountBanInfo.getBanTime() <= 0) {
            return;
        }
        BanDescribeDialog banDescribeDialog = new BanDescribeDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable("BAN_DESCRIBE_INFO", accountBanInfo);
        bundle.putBoolean("hasBan", true);
        banDescribeDialog.setArguments(bundle);
        showDialogFragment(banDescribeDialog);
    }

    public final void f7() {
        if (Build.VERSION.SDK_INT >= 26) {
            PictureInPictureParams pictureInPictureParamsL7 = L7();
            try {
                FragmentActivity activity = getActivity();
                boolean z = false;
                if (activity != null && activity.enterPictureInPictureMode(pictureInPictureParamsL7)) {
                    z = true;
                }
                b8(z);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:526:? A[RETURN, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v77 java.lang.Object, still in use, count: 2, list:
          (r3v77 java.lang.Object) from 0x01d1: PHI (r3 I:??) = (r3v74 java.lang.Object), (r3v77 java.lang.Object) binds: [B:128:0x01d0, B:512:0x01d1] A[DONT_GENERATE, DONT_INLINE]
          (r3v77 java.lang.Object) from 0x01bf: CHECK_CAST (com.tongdaxing.xchat_core.game.DomiModularInfo) (r3v77 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public void f8(com.tongdaxing.xchat_core.manager.log.RoomEvent r19) {
        /*
            Method dump skipped, instruction units count: 2268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment.f8(com.tongdaxing.xchat_core.manager.log.RoomEvent):void");
    }

    public abstract ViewStub g7();

    public final void g8() {
        getMvpPresenter().getClass();
        if (AvRoomDataManager.get().isOnMic(fo2.c(IAuthCore.class).getCurrentUid())) {
            o7().N();
        } else {
            o7().L();
        }
        h8("refreshBottomView");
        com.wooya.mobile.room.avroom.widget.bottom.a aVarO7 = o7();
        getMvpPresenter().getClass();
        aVarO7.setRemoteMuteOpen(!com.tongdaxing.erban.lib_stream.a.a.E());
    }

    public abstract ViewStub h7();

    public final void h8(String str) {
        wt6.Y(this.a, ric.h("refreshMicBtnStatus : ", str, "}"), new long[]{701});
        com.wooya.mobile.room.avroom.widget.bottom.a aVarO7 = o7();
        aVarO7.getClass();
        if (!AvRoomDataManager.get().isOwnerOnMic()) {
            aVarO7.setMicBtnEnable(false);
            aVarO7.setMicBtnOpen(false);
        } else if (com.tongdaxing.erban.lib_stream.a.a.isMute()) {
            aVarO7.setMicBtnEnable(true);
            aVarO7.setMicBtnOpen(false);
        } else {
            aVarO7.setMicBtnEnable(true);
            aVarO7.setMicBtnOpen(true);
        }
    }

    @Override // defpackage.u66
    public final void i0() {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        pia.R(this, 6);
    }

    @Override // defpackage.ar5
    public final void i5(GiftInfo giftInfo, List list, int i, long j, long j2, long j3) {
        VoicePkInfoBean audioPkInfo = AvRoomDataManager.get().getAudioPkInfo();
        if (audioPkInfo == null) {
            SingleToastUtil.showShortToast(BasicConfig.INSTANCE.getStringFromId(R.string.send_gift_error));
            return;
        }
        IMChatRoomMember audioPkRoomUser = AvRoomDataManager.get().getAudioPkRoomUser();
        long longAccount = audioPkRoomUser != null ? audioPkRoomUser.getLongAccount() : 0L;
        BaseRoomDetailPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        BaseRoomDetailPresenter.x(mvpPresenter, audioPkInfo.getOtherRoomId(), longAccount, giftInfo.getGiftId(), list, i, j, j2, j3, null);
    }

    public MessageView i7() {
        return null;
    }

    public void i8(int i, long j) {
        J7().g(i, j);
    }

    public void initiate() {
        getMvpPresenter().getClass();
        AvRoomDataManager.get().setMinimize(false);
    }

    public void j(List list) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        if (list == null || list.isEmpty()) {
            getMvpPresenter().h("Room guest exit room.");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("rooms", (ArrayList) list);
        ExitRecommendRoomDialog exitRecommendRoomDialog = new ExitRecommendRoomDialog();
        exitRecommendRoomDialog.setArguments(bundle);
        showDialogFragment(exitRecommendRoomDialog);
    }

    @Override // defpackage.rza
    public final void j6(String str) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        getMvpPresenter().f(str, UiStateKt.toastDefault, false);
    }

    public FloatBlindBoxView j7() {
        return null;
    }

    public void j8(RoomInfo roomInfo) {
        roomInfo.getClass();
        g8();
    }

    public abstract ViewStub k7();

    public void k8(int i) {
        final int i2;
        String userNick;
        String userNick2;
        final jm3 dialogManager;
        if (isAdded()) {
            if (i == 1) {
                J8(getMvpPresenter().getCurrentUserId());
                return;
            }
            if (i == 2) {
                jm3 dialogManager2 = getDialogManager();
                if (dialogManager2 != null) {
                    dialogManager2.g(getString(R.string.cancel), (List) this.J.getValue());
                    return;
                }
                return;
            }
            int i3 = 5;
            if (i == 5) {
                getMvpPresenter().h("ROOM_QUIT");
                return;
            }
            int i4 = 6;
            if (i == 6) {
                C8();
                return;
            }
            int i5 = 7;
            if (i == 7) {
                if (getContext() == null) {
                    return;
                }
                startActivity(new Intent(requireContext(), FeedbackActivity.class));
                return;
            }
            int i6 = 8;
            if (i == 8) {
                checkPermission(new qx0(this, i3), R.string.ask_again, new String[]{Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE"});
                return;
            }
            if (i == 13) {
                if (getContext() == null) {
                    return;
                }
                startActivity(new Intent(requireContext(), RoomPersonalChatDialog.class));
                return;
            }
            String str = UiStateKt.toastDefault;
            if (i == 25) {
                int i7 = this.M;
                if (i7 == 6 || i7 == 8) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_close_the_public_screen_in_the_video_room_1560);
                }
                BaseRoomDetailPresenter mvpPresenter = getMvpPresenter();
                mvpPresenter.getClass();
                RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                if (currentRoomInfo == null) {
                    return;
                }
                String title = currentRoomInfo.getTitle();
                String str2 = currentRoomInfo.roomPwd;
                String backPic = currentRoomInfo.getBackPic();
                int giftEffectSwitch = currentRoomInfo.getGiftEffectSwitch();
                int i8 = currentRoomInfo.isBlockGiftMsg() ? 1 : 2;
                int i9 = currentRoomInfo.getPublicChatSwitch() == 1 ? 0 : 1;
                i2 = currentRoomInfo.getPublicChatSwitch() == 1 ? 0 : 1;
                if (StringUtils.isEmpty(title)) {
                    UserInfo currentUserInfo = mvpPresenter.getCurrentUserInfo();
                    if (currentUserInfo != null && (userNick = currentUserInfo.getUserNick()) != null) {
                        str = userNick;
                    }
                    title = z8.l(str, mvpPresenter.getString(R.string.room_who));
                }
                mvpPresenter.d.updateRoomInfo(currentRoomInfo, title, str2, null, backPic, giftEffectSwitch, i8, i9, currentRoomInfo.getSeats(), currentRoomInfo.getRobotSwitch(), Integer.valueOf(i2), new HttpRequestCallBack<RoomInfo>() { // from class: com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter$changeRoomPublicScreen$1
                    public final void onSuccess(String str3, Object obj) {
                    }

                    public final void onFailure(int i10, String str3) {
                    }
                }, (RtcEngineConfig.AreaCode.AREA_CODE_RU & RtcEngineConfig.AreaCode.AREA_CODE_RU) != 0 ? null : null);
                return;
            }
            if (i == 30) {
                int i10 = AudioRoomBlackListActivity.k;
                Context contextRequireContext = requireContext();
                contextRequireContext.getClass();
                long j = this.b;
                Intent intent = new Intent(contextRequireContext, AudioRoomBlackListActivity.class);
                intent.putExtra("roomId", j);
                contextRequireContext.startActivity(intent);
                return;
            }
            if (i == 31) {
                int i11 = RoomManagerListActivity.i;
                Context contextRequireContext2 = requireContext();
                contextRequireContext2.getClass();
                contextRequireContext2.startActivity(new Intent(contextRequireContext2, RoomManagerListActivity.class));
                return;
            }
            switch (i) {
                case 19:
                    int i12 = StoreActivity.f;
                    pac.a(requireContext(), -1);
                    break;
                case 20:
                    showDialogFragment(a6a.o(BaseUrl.VIP_PRIVILEGE, true, this.b, 0.5f, "75:92"));
                    break;
                case 21:
                    a0 childFragmentManager = getChildFragmentManager();
                    childFragmentManager.getClass();
                    BaseBottomFragmentPageDialog baseBottomFragmentPageDialog = new BaseBottomFragmentPageDialog();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("class", RoomEffectSettingFragment.class);
                    bundle.putBundle("bundle", (Bundle) null);
                    baseBottomFragmentPageDialog.setArguments(bundle);
                    baseBottomFragmentPageDialog.show(childFragmentManager, RoomEffectSettingFragment.class.getName());
                    break;
                default:
                    int i13 = 9;
                    switch (i) {
                        case 33:
                            com.tongdaxing.erban.lib_stream.a.a.d(true);
                            break;
                        case 34:
                            RoomInfo roomInfoI = getMvpPresenter().i();
                            if (roomInfoI != null && roomInfoI.getRobotSwitch() == 0) {
                                SingleToastUtil.showToast(R.string.room_robot_set_tip);
                                break;
                            } else {
                                BaseRoomDetailPresenter mvpPresenter2 = getMvpPresenter();
                                mvpPresenter2.getClass();
                                RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
                                if (currentRoomInfo2 != null) {
                                    String title2 = currentRoomInfo2.getTitle();
                                    String str3 = currentRoomInfo2.roomPwd;
                                    String backPic2 = currentRoomInfo2.getBackPic();
                                    int giftEffectSwitch2 = currentRoomInfo2.getGiftEffectSwitch();
                                    int isBlockGiftMsg = currentRoomInfo2.getIsBlockGiftMsg();
                                    int publicChatSwitch = currentRoomInfo2.getPublicChatSwitch();
                                    int publicChatPicSwitch = currentRoomInfo2.getPublicChatPicSwitch();
                                    if (StringUtils.isEmpty(title2)) {
                                        UserInfo currentUserInfo2 = mvpPresenter2.getCurrentUserInfo();
                                        if (currentUserInfo2 != null && (userNick2 = currentUserInfo2.getUserNick()) != null) {
                                            str = userNick2;
                                        }
                                        title2 = z8.l(str, mvpPresenter2.getString(R.string.room_who));
                                    }
                                    String str4 = title2;
                                    i2 = currentRoomInfo2.getRobotSwitch() == 1 ? 2 : 1;
                                    if (currentRoomInfo2.getType() == 6) {
                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Single_video_Click_robot_switch);
                                    } else {
                                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Multi_video_Click_robot_switch);
                                    }
                                    mvpPresenter2.d.updateRoomInfo(currentRoomInfo2, str4, str3, null, backPic2, giftEffectSwitch2, isBlockGiftMsg, publicChatSwitch, currentRoomInfo2.getSeats(), i2, Integer.valueOf(publicChatPicSwitch), new HttpRequestCallBack<RoomInfo>() { // from class: com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter$changeRoomRobot$1
                                        public final void onSuccess(String str5, Object obj) {
                                            if (i2 == 2) {
                                                SingleToastUtil.showToast(R.string.room_robot_set_close_success);
                                            } else {
                                                SingleToastUtil.showToast(R.string.room_robot_set_open_success);
                                            }
                                        }

                                        public final void onFailure(int i14, String str5) {
                                        }
                                    }, (RtcEngineConfig.AreaCode.AREA_CODE_RU & RtcEngineConfig.AreaCode.AREA_CODE_RU) != 0 ? null : null);
                                    break;
                                }
                            }
                            break;
                        case 35:
                            GameTestInputDialog gameTestInputDialog = new GameTestInputDialog();
                            gameTestInputDialog.b = new wx0(this, 3);
                            gameTestInputDialog.show(getChildFragmentManager(), "GameTestInputDialog");
                            break;
                        case 36:
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new te1("切换为房主(自己改成房主uid)", new qx0(this, i4)));
                            arrayList.add(new te1("切换为房主(房主uid改成自己)", new qx0(this, i5)));
                            arrayList.add(new te1("切换为外管", new vg0(10)));
                            arrayList.add(new te1("切换为房管", new qx0(this, i6)));
                            arrayList.add(new te1("强制上1号麦", new qx0(this, i13)));
                            arrayList.add(new te1("邀请自己上1号麦", new qx0(this, 10)));
                            arrayList.add(new te1("消息压力测试", new se1() { // from class: com.wooya.mobile.room.avroom.fragment.base.a
                                public final void onClick() {
                                    int i14 = BaseRoomDetailsFragment.Q;
                                    BaseRoomDetailsFragment baseRoomDetailsFragment = this.a;
                                    CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(baseRoomDetailsFragment), (dp2) null, new BaseRoomDetailsFragment$roomFunctionDialogDelegateOnItemSelected$10$1(baseRoomDetailsFragment, null), 1, (Object) null);
                                }
                            }));
                            jm3 dialogManager3 = getDialogManager();
                            if (dialogManager3 != null) {
                                dialogManager3.g(getString(R.string.cancel), arrayList);
                            }
                            break;
                        case 37:
                            a0 childFragmentManager2 = getChildFragmentManager();
                            childFragmentManager2.getClass();
                            BaseBottomFragmentPageDialog baseBottomFragmentPageDialog2 = new BaseBottomFragmentPageDialog();
                            Bundle bundle2 = new Bundle();
                            bundle2.putSerializable("class", RoomVoiceEffectSettingFragment.class);
                            bundle2.putBundle("bundle", (Bundle) null);
                            baseBottomFragmentPageDialog2.setArguments(bundle2);
                            baseBottomFragmentPageDialog2.show(childFragmentManager2, RoomVoiceEffectSettingFragment.class.getName());
                            break;
                        default:
                            switch (i) {
                                case 40:
                                    a0 childFragmentManager3 = getChildFragmentManager();
                                    childFragmentManager3.getClass();
                                    new RoomAudioConfigSettingFragment().show(childFragmentManager3, "RoomAudioConfigSettingFragment");
                                    break;
                                case 41:
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Button_Glory_Throne_1820);
                                    if (AvRoomDataManager.get().inAudioPk()) {
                                        SingleToastUtil.showToast(R.string.room_audio_pk_is_in_pk);
                                    } else if (!DemoCache.hasShowHonorModeTip()) {
                                        HonorThroneRuleDialog honorThroneRuleDialog = new HonorThroneRuleDialog();
                                        honorThroneRuleDialog.setArguments(ep.h(new Pair[]{new Pair("showOpen", Boolean.TRUE)}));
                                        honorThroneRuleDialog.show(getChildFragmentManager(), "HonorThroneRuleDialog");
                                    } else {
                                        long j2 = this.b;
                                        HonorThroneOpenDialog honorThroneOpenDialog = new HonorThroneOpenDialog();
                                        honorThroneOpenDialog.setArguments(ep.h(new Pair[]{new Pair("roomId", Long.valueOf(j2))}));
                                        honorThroneOpenDialog.show(getChildFragmentManager(), "HonorThroneOpenDialog");
                                    }
                                    break;
                                case 42:
                                    boolean zIsRoomWaterMarkOpen = DemoCache.isRoomWaterMarkOpen();
                                    DemoCache.setRoomWaterMark(!zIsRoomWaterMarkOpen);
                                    Intrinsics.b(AppViewModel.Companion.get().getScreenRecordingState().d(), Boolean.TRUE);
                                    I8();
                                    if (zIsRoomWaterMarkOpen && (dialogManager = getDialogManager()) != null) {
                                        String string = getString(R.string.room_watermack_tip);
                                        final vg0 vg0Var = new vg0(9);
                                        if (!dialogManager.a()) {
                                            wt6.F("DialogManager", "showOkCancelDialog ActivityInvalid....", new long[]{900, 723});
                                        } else {
                                            dialogManager.d();
                                            ul ulVarCreate = dialogManager.c.create();
                                            dialogManager.a = ulVarCreate;
                                            ulVarCreate.setCancelable(true);
                                            dialogManager.a.setCanceledOnTouchOutside(true);
                                            try {
                                                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                                                layoutParams.copyFrom(dialogManager.a.getWindow().getAttributes());
                                                layoutParams.width = -1;
                                                layoutParams.height = -2;
                                                layoutParams.dimAmount = 0.5f;
                                                uwa.a(dialogManager.a);
                                                dialogManager.a.show();
                                                dialogManager.a.getWindow().setAttributes(layoutParams);
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                            Window window = dialogManager.a.getWindow();
                                            window.addFlags(2);
                                            jm3.f(window, R.layout.layout_ok_cancel_dialog);
                                            window.findViewById(R.id.tv_title).setVisibility(8);
                                            window.findViewById(R.id.ivBg).setImageResource(R.mipmap.ic_dialog_water_mac_bg);
                                            window.findViewById(R.id.message).setText(string);
                                            DrawableTextView drawableTextViewFindViewById = window.findViewById(R.id.btn_ok);
                                            drawableTextViewFindViewById.setText(BasicConfig.INSTANCE.getStringFromId(R.string.ensure));
                                            drawableTextViewFindViewById.setOnClickListener(new View.OnClickListener(dialogManager, vg0Var) { // from class: cm3
                                                public final /* synthetic */ jm3 a;

                                                public final void onClick(View view) {
                                                    this.a.c();
                                                    int i14 = BaseRoomDetailsFragment.Q;
                                                }
                                            });
                                            window.findViewById(R.id.btn_cancel).setVisibility(8);
                                            View viewFindViewById = window.findViewById(R.id.ivClose);
                                            viewFindViewById.setVisibility(8);
                                            viewFindViewById.setOnClickListener(new View.OnClickListener(dialogManager, vg0Var) { // from class: dm3
                                                public final /* synthetic */ jm3 a;

                                                public final void onClick(View view) {
                                                    this.a.c();
                                                }
                                            });
                                        }
                                        break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
    }

    @Override // defpackage.u66
    public final void l2(final long j, final boolean z, UserInfo userInfo, boolean z2) {
        BaseRoomDetailsFragment<VB, V, P> baseRoomDetailsFragment;
        RoomQueueInfo roomQueueMemberInfoByMicPosition;
        IMChatRoomMember iMChatRoomMember;
        userInfo.getClass();
        String string = getString(z ? R.string.remove_to_personal_black_list : R.string.add_to_personal_black_list);
        string.getClass();
        final ArrayList arrayList = new ArrayList();
        PkReadyInfo pkReadyInfo = AvRoomDataManager.get().getPkReadyInfo();
        int i = 1;
        boolean z3 = false;
        if (pkReadyInfo != null && pkReadyInfo.getPkRoomUid() == j) {
            z3 = true;
        }
        Iterator it = AvRoomVideoTeamPkData.INSTANCE.getOtherTeamMembers().iterator();
        while (it.hasNext()) {
            if (((IMRoomVideoPKMemberInfoBean) it.next()).uid == j) {
                z3 = true;
            }
        }
        int i2 = 6;
        if (this.M == 6 && (roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(1)) != null && (iMChatRoomMember = roomQueueMemberInfoByMicPosition.mChatRoomMember) != null && iMChatRoomMember.getLongAccount() == j) {
            z3 = true;
        }
        if (!z3) {
            W6(arrayList, userInfo);
        }
        getMvpPresenter().getClass();
        if (BaseRoomDetailPresenter.q()) {
            int i3 = this.M;
            if ((i3 == 8 || i3 == 6) && !z3) {
                baseRoomDetailsFragment = this;
                arrayList.add(new te1(getString(z2 ? R.string.cancel_team_admin : R.string.set_team_admin), new xx0(z2, baseRoomDetailsFragment, j, 1)));
            } else {
                baseRoomDetailsFragment = this;
            }
            final BaseRoomDetailPresenter mvpPresenter = baseRoomDetailsFragment.getMvpPresenter();
            mvpPresenter.getClass();
            IMNetEaseManager.get().fetchChatRoomMuteList(j, new HttpRequestCallBack<List<? extends MuteUserInfo>>() { // from class: com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter$checkChatRoomMute$1
                public final void onFailure(int i4, String str) {
                    str.getClass();
                    BaseRoomDetailPresenter baseRoomDetailPresenter = mvpPresenter;
                    if (baseRoomDetailPresenter.getMvpView() != null) {
                        h66 mvpView = baseRoomDetailPresenter.getMvpView();
                        mvpView.getClass();
                        mvpView.toast(str);
                    }
                }

                public final void onSuccess(String str, Object obj) {
                    List list = (List) obj;
                    str.getClass();
                    list.getClass();
                    BaseRoomDetailPresenter baseRoomDetailPresenter = mvpPresenter;
                    if (baseRoomDetailPresenter.getMvpView() != null) {
                        list.size();
                        h66 mvpView = baseRoomDetailPresenter.getMvpView();
                        mvpView.getClass();
                        ((u66) mvpView).s5(j, z, arrayList);
                    }
                }
            });
            return;
        }
        int i4 = 3;
        if (!getMvpPresenter().o()) {
            arrayList.add(new te1(string, new xx0(z, this, j, 3)));
            arrayList.add(new te1(getString(R.string.report_user), new kx0(this, j, 4)));
            if (getMvpPresenter().hasOfficialUserRole(3)) {
                arrayList.add(new te1(getString(R.string.user_block), new kx0(this, j, i2)));
            }
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.g(getString(R.string.cancel), arrayList);
                return;
            }
            return;
        }
        getMvpPresenter().getClass();
        if (!BaseRoomDetailPresenter.p(j)) {
            if (!z3) {
                arrayList.add(com.wooya.mobile.room.avroom.other.e.f(getDialogManager(), String.valueOf(userInfo.uid), userInfo.nick));
            }
            arrayList.add(new te1(getString(R.string.add_to_room_black_list), new kx0(this, j, i)));
        }
        arrayList.add(new te1(string, new xx0(z, this, j, 2)));
        arrayList.add(new te1(getString(R.string.report_user), new kx0(this, j, 2)));
        if (getMvpPresenter().hasOfficialUserRole(3)) {
            arrayList.add(new te1(getString(R.string.user_block), new kx0(this, j, i4)));
        }
        jm3 dialogManager2 = getDialogManager();
        if (dialogManager2 != null) {
            dialogManager2.g(getString(R.string.cancel), arrayList);
        }
    }

    public void l3(long j) {
        D8(j);
    }

    public ViewStub l7() {
        return null;
    }

    public final void l8(DomiModularInfo domiModularInfo, GameNotifyBannerBean gameNotifyBannerBean) {
        RoomInfo currentRoomInfo;
        Integer gameMark = domiModularInfo.getGameMark();
        if (gameMark != null && gameMark.intValue() == 10) {
            PlantBeansDialog plantBeansDialog = new PlantBeansDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("roomId", -1L);
            plantBeansDialog.setArguments(bundle);
            showDialogFragment(plantBeansDialog);
            return;
        }
        if (gameMark != null && gameMark.intValue() == 9) {
            RoomLuckyBagDialog.g.getClass();
            RoomLuckyBagDialog roomLuckyBagDialog = new RoomLuckyBagDialog();
            roomLuckyBagDialog.e.setValue(roomLuckyBagDialog, RoomLuckyBagDialog.h[0], this);
            showDialogFragment(roomLuckyBagDialog);
            return;
        }
        Integer showType = domiModularInfo.getShowType();
        if ((showType != null && showType.intValue() == 1) || (showType != null && showType.intValue() == 3)) {
            showDialogFragment(a6a.q(this.b, domiModularInfo.getSkipUrl(), domiModularInfo.getGameMarkStr(), 0.0f));
            return;
        }
        if (showType != null && showType.intValue() == 4) {
            if (gameNotifyBannerBean == null || gameNotifyBannerBean.getRoomUid() <= 0 || ((currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo()) != null && gameNotifyBannerBean.getRoomUid() == currentRoomInfo.getUid())) {
                F8(domiModularInfo);
                return;
            }
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.m(getString(R.string.sure_to_leave_room), true, new rx0(this, 0, gameNotifyBannerBean, domiModularInfo));
            }
        }
    }

    public BlessingBigView m7() {
        return null;
    }

    public abstract ViewStub n7();

    @Override // defpackage.u66
    public final void o0(WishGiftListBean wishGiftListBean) {
        MessageGiftNotifyViewPager messageGiftNotifyViewPagerH7 = H7();
        if (messageGiftNotifyViewPagerH7 != null) {
            messageGiftNotifyViewPagerH7.setData(wishGiftListBean);
        }
    }

    @Override // defpackage.ju0
    public final void o1() {
        checkPermission(new qx0(this, 0), R.string.ask_again, new String[]{"android.permission.RECORD_AUDIO"});
    }

    public abstract com.wooya.mobile.room.avroom.widget.bottom.a o7();

    public abstract void o8(int i, int i2, long j);

    public void onAttach(Context context) {
        cc9 onBackPressedDispatcher;
        context.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.a(this, this.N);
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraise(String str, boolean z) {
        if (AvRoomDataManager.get().isRoomOwner(str)) { // [ROLE: Host / Master / Slave]
            this.l = false;
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getChildFragmentManager().g0("RoomFunctionDialog_RESULT_TAG", this, new qx0(this, 1));
        getChildFragmentManager().g0("ShareRoomTabDialog_RESULT", this, new vg0(8));
        getChildFragmentManager().g0("MessageGiftDetailDialog_RESULT", this, new qx0(this, 2));
        getChildFragmentManager().g0("MessageGiftSendDialog_RESULT", this, new qx0(this, 3));
        getChildFragmentManager().g0("HonorThroneActionDialog_RESULT_TAG", this, new qx0(this, 4));
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        return super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public void onDestroyView() {
        View decorView;
        ViewTreeObserver viewTreeObserver;
        nq6 nq6Var = this.c;
        if (nq6Var != null) {
            nq6Var.cancel((CancellationException) null);
        }
        this.c = null;
        GiftSendComboMissionView giftSendComboMissionViewX7 = x7();
        if (giftSendComboMissionViewX7 != null) {
            if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
                giftSendComboMissionViewX7.f();
                giftSendComboMissionViewX7.setVisibility(8);
            } else {
                giftSendComboMissionViewX7.post(new j8(giftSendComboMissionViewX7, 21));
            }
        }
        com.tongdaxing.erban.lib_stream.a aVar = com.tongdaxing.erban.lib_stream.a.a;
        cy0 cy0Var = this.j;
        cy0Var.getClass();
        com.tongdaxing.erban.lib_stream.a.e.remove(cy0Var);
        com.wooya.mobile.room.avroom.other.f fVar = com.wooya.mobile.room.avroom.other.f.a;
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        com.wooya.mobile.room.avroom.other.f.c(viewLifecycleOwner);
        this.q.clear();
        mw7 mw7Var = la6.a;
        Iterator it = mw7Var.snapshot().entrySet().iterator();
        while (it.hasNext()) {
            esd esdVar = (esd) ((Map.Entry) it.next()).getValue();
            esdVar.c = null;
            esdVar.d = null;
        }
        mw7Var.evictAll();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.removeOnPictureInPictureModeChangedListener(this.O);
        }
        MessageView messageViewI7 = I7();
        if (messageViewI7 != null) {
            messageViewI7.b(null);
        }
        MessageView messageViewI8 = i7();
        if (messageViewI8 != null) {
            messageViewI8.b(null);
        }
        p7().b(null);
        o7().I(null);
        F7().d(null);
        A7().J(null);
        GiftPagerSelector giftPagerSelectorB = Q7().b();
        if (giftPagerSelectorB != null) {
            giftPagerSelectorB.set_delegate(null);
        }
        J7().a(null);
        this.g = false;
        this.h = false;
        xta xtaVar = this.E;
        if (xtaVar != null) {
            xtaVar.a().reset();
            xtaVar.f = false;
            xtaVar.e = 0;
        }
        this.E = null;
        aza azaVar = this.H;
        if (azaVar != null) {
            azaVar.v.setValue(azaVar, aza.J[1], (Object) null);
        }
        aza azaVar2 = this.H;
        if (azaVar2 != null) {
            wc5 wc5Var = azaVar2.s;
            wt6.F("RoomInputMessageFragment", "inputDialogFragment destroy", new long[]{701});
            wya wyaVarM = azaVar2.m();
            if (wyaVarM != null) {
                wyaVarM.H3(0, false);
            }
            azaVar2.C = false;
            azaVar2.o();
            Window window = azaVar2.getWindow();
            if (window != null && (decorView = window.getDecorView()) != null && (viewTreeObserver = decorView.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(azaVar2.H);
            }
            InputMethodManager inputMethodManager = (InputMethodManager) azaVar2.x.getValue();
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(wc5Var != null ? wc5Var.d.getWindowToken() : null, 2);
            }
            if (wc5Var != null) {
                wc5Var.d.removeTextChangedListener(azaVar2);
            }
            if (wc5Var != null) {
                wc5Var.d.clearFocus();
            }
            xta xtaVar2 = azaVar2.y;
            if (xtaVar2 != null) {
                xtaVar2.h.setValue(xtaVar2, xta.i[0], (Object) null);
            }
            azaVar2.y = null;
            azaVar2.u.setValue(azaVar2, aza.J[0], (Object) null);
        }
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onDestroyView();
        this.i = null;
    }

    @Override // com.wooya.mobile.presenter.redpackage.IRedPackageView
    public final void onGrabRoomLuckyBagAlreadyReceived() {
        LuckyBagReceiveDialog luckyBagReceiveDialog = this.P;
        if (luckyBagReceiveDialog != null) {
            luckyBagReceiveDialog.d.setValue(luckyBagReceiveDialog, LuckyBagReceiveDialog.m[0], (Object) null);
            luckyBagReceiveDialog.dismiss();
        }
        this.P = null;
        LuckyBagFloatView luckyBagFloatViewA7 = A7();
        LuckyBagInfo luckyBagInfo = luckyBagFloatViewA7.i;
        if (luckyBagInfo != null) {
            luckyBagInfo.setHadGrab(true);
        }
        luckyBagFloatViewA7.P(luckyBagFloatViewA7.g, true);
    }

    @Override // com.wooya.mobile.presenter.redpackage.IRedPackageView
    public final void onGrabRoomLuckyBagReset() {
        LuckyBagReceiveDialog luckyBagReceiveDialog = this.P;
        if (luckyBagReceiveDialog != null) {
            if (!luckyBagReceiveDialog.isVisible()) {
                luckyBagReceiveDialog = null;
            }
            if (luckyBagReceiveDialog != null) {
                ObjectAnimator objectAnimator = luckyBagReceiveDialog.k;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                AppCompatTextView appCompatTextView = luckyBagReceiveDialog.g;
                if (appCompatTextView != null) {
                    appCompatTextView.setEnabled(true);
                }
            }
        }
    }

    @Override // com.wooya.mobile.presenter.redpackage.IRedPackageView
    public final void onGrabRoomLuckyBagResult(int i) {
        LuckyBagReceiveDialog luckyBagReceiveDialog = this.P;
        if (luckyBagReceiveDialog != null) {
            luckyBagReceiveDialog.d.setValue(luckyBagReceiveDialog, LuckyBagReceiveDialog.m[0], (Object) null);
            luckyBagReceiveDialog.dismiss();
        }
        this.P = null;
        LuckyBagInfo luckyBagInfo = A7().getLuckyBagInfo();
        if (luckyBagInfo == null) {
            return;
        }
        LuckyBagReceiveDetailDialog luckyBagReceiveDetailDialog = new LuckyBagReceiveDetailDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable("LUCKY_BAG_INFO", luckyBagInfo);
        bundle.putInt("LUCKY_BAG_RECEIVE_GOLD", i);
        luckyBagReceiveDetailDialog.setArguments(bundle);
        showDialogFragment(luckyBagReceiveDetailDialog);
        LuckyBagFloatView luckyBagFloatViewA7 = A7();
        LuckyBagInfo luckyBagInfo2 = luckyBagFloatViewA7.i;
        if (luckyBagInfo2 != null) {
            luckyBagInfo2.setHadGrab(true);
        }
        luckyBagFloatViewA7.P(luckyBagFloatViewA7.g, true);
    }

    public void onInitArguments(Bundle bundle) {
        this.L = bundle != null ? bundle.getLong("ROOM_UID", 0L) : 0L;
        this.M = bundle != null ? bundle.getInt("ROOM_TYPE", 0) : 0;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f = (RoomInfoPreloadModel) lff.r(arguments, "ROOM_PRELOAD_MODEL", RoomInfoPreloadModel.class);
        }
    }

    @Override // com.wooya.mobile.presenter.redpackage.IRedPackageView
    public final void onInitRoomLuckyBagResult(LuckyBagInfo luckyBagInfo) {
        A7().setupLuckyBagFloatView(luckyBagInfo);
    }

    @co2(coreClientClass = IAuthClient.class)
    public final void onLogout() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public void onPause() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onPause();
        MessageView messageViewI7 = I7();
        if (messageViewI7 != null) {
            cn7 cn7Var = messageViewI7.d;
            if (cn7Var == null) {
                Intrinsics.h("liveMessageTabAdapter");
                throw null;
            }
            for (com.wooya.mobile.room.avroom.widget.msg.a aVar : cn7Var.b) {
                if (aVar != null) {
                    aVar.setShow(false);
                }
            }
        }
        J7().c();
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onPraise(String str) {
        if (AvRoomDataManager.get().isRoomOwner(str)) { // [ROLE: Host / Master / Slave]
            this.l = true;
        }
    }

    @co2(coreClientClass = IGiftCoreClient.class)
    public final void onReceiveGiftMsg(long j, GiftReceiveInfo giftReceiveInfo) {
        GiftComboMissionTipBannerLayout giftComboMissionTipBannerLayoutV7;
        if (giftReceiveInfo == null || giftReceiveInfo.getGiftInfo() == null || this.b != j) {
            return;
        }
        c7(giftReceiveInfo);
        if (giftReceiveInfo.showGiftEffect()) {
            s8(j, giftReceiveInfo);
            if (giftReceiveInfo.getUid() == fo2.c(IAuthCore.class).getCurrentUid() && (giftComboMissionTipBannerLayoutV7 = v7()) != null) {
                giftComboMissionTipBannerLayoutV7.b((int) giftReceiveInfo.getComboFrequencyCount(), giftReceiveInfo.getAvatar());
            }
            v51 v51Var = this.B;
            if (v51Var == null) {
                Intrinsics.h("_roomBlindBoxJackpotView");
                throw null;
            }
            WeakReferenceDelegate weakReferenceDelegate = v51Var.a;
            ViewStub viewStubN7 = n7();
            viewStubN7.getClass();
            if ((fo2.c(IAuthCore.class).isMySelf(giftReceiveInfo.getUid()) || fo2.c(IAuthCore.class).isMySelf(giftReceiveInfo.getTargetUid())) && giftReceiveInfo.isBlindBoxGiftFlag()) {
                kx6[] kx6VarArr = v51.b;
                if (((BlindBoxJackpotView) weakReferenceDelegate.getValue(v51Var, kx6VarArr[0])) == null) {
                    BlindBoxJackpotView blindBoxJackpotViewInflate = viewStubN7.inflate();
                    BlindBoxJackpotView blindBoxJackpotView = blindBoxJackpotViewInflate instanceof BlindBoxJackpotView ? blindBoxJackpotViewInflate : null;
                    if (blindBoxJackpotView != null) {
                        weakReferenceDelegate.setValue(v51Var, kx6VarArr[0], blindBoxJackpotView);
                    }
                }
                List<Integer> blindBoxDrawGiftIdList = giftReceiveInfo.getBlindBoxDrawGiftIdList();
                if (blindBoxDrawGiftIdList != null) {
                    ArrayList arrayList = new ArrayList(z42.o(blindBoxDrawGiftIdList, 10));
                    for (Integer num : blindBoxDrawGiftIdList) {
                        num.getClass();
                        BlindBoxGiftItem blindBoxItemById = giftReceiveInfo.getBlindBoxItemById(num.intValue());
                        if (blindBoxItemById.getGoldNum() >= giftReceiveInfo.getBlindBoxBigGiftGoldPrivate()) {
                            if (fo2.c(IAuthCore.class).isMySelf(giftReceiveInfo.getTargetUid())) {
                                blindBoxItemById.setLocalnike(giftReceiveInfo.getNick());
                                BlindBoxJackpotView blindBoxJackpotView2 = (BlindBoxJackpotView) weakReferenceDelegate.getValue(v51Var, v51.b[0]);
                                if (blindBoxJackpotView2 != null) {
                                    if (blindBoxJackpotView2.c) {
                                        blindBoxJackpotView2.b.add(blindBoxItemById);
                                    } else {
                                        blindBoxJackpotView2.I(blindBoxItemById);
                                    }
                                }
                            } else {
                                BlindBoxJackpotView blindBoxJackpotView3 = (BlindBoxJackpotView) weakReferenceDelegate.getValue(v51Var, v51.b[0]);
                                if (blindBoxJackpotView3 != null) {
                                    if (blindBoxJackpotView3.c) {
                                        blindBoxJackpotView3.b.add(blindBoxItemById);
                                    } else {
                                        blindBoxJackpotView3.I(blindBoxItemById);
                                    }
                                }
                            }
                        }
                        arrayList.add(Unit.a);
                    }
                }
            }
            if (AudienceConfigManager.interceptGiftEffect(giftReceiveInfo) || AvRoomDataManager.get().getCurrentRoomInfo() == null) {
                return;
            }
            int giftNum = giftReceiveInfo.getGiftNum() * giftReceiveInfo.getGiftInfo().getGoldPrice();
            giftReceiveInfo.setPersonCount(1);
            if (giftReceiveInfo.isBlindBoxGiftFlag()) {
                int size = giftReceiveInfo.getBlindBoxDrawList().size();
                for (int i = 0; i < size; i++) {
                    xua xuaVar = this.z;
                    if (xuaVar == null) {
                        Intrinsics.h("_roomBigGiftBanner");
                        throw null;
                    }
                    xuaVar.a(h7(), giftReceiveInfo);
                }
            } else {
                Integer num2 = (Integer) CollectionsKt.N(0, AppGlobalVariable.INSTANCE.getBigGiftRoomNotifyConfig());
                if (giftNum >= (num2 != null ? num2.intValue() : 520)) {
                    xua xuaVar2 = this.z;
                    if (xuaVar2 == null) {
                        Intrinsics.h("_roomBigGiftBanner");
                        throw null;
                    }
                    xuaVar2.a(h7(), giftReceiveInfo);
                }
            }
            Y7(giftReceiveInfo);
        }
    }

    @co2(coreClientClass = IGiftCoreClient.class)
    public final void onReceiveMultiGiftMsg(long j, GiftReceiveInfo giftReceiveInfo) {
        List<Long> targetUids;
        GiftComboMissionTipBannerLayout giftComboMissionTipBannerLayoutV7;
        if (this.p || giftReceiveInfo == null || AvRoomDataManager.get().isMinimize() || !AvRoomDataManager.get().isStartPlayFull() || (targetUids = giftReceiveInfo.getTargetUids()) == null || targetUids.isEmpty() || this.b != j) {
            return;
        }
        c7(giftReceiveInfo);
        if (giftReceiveInfo.showGiftEffect()) {
            s8(j, giftReceiveInfo);
            if (giftReceiveInfo.getUid() == fo2.c(IAuthCore.class).getCurrentUid() && (giftComboMissionTipBannerLayoutV7 = v7()) != null) {
                giftComboMissionTipBannerLayoutV7.b((int) giftReceiveInfo.getComboFrequencyCount(), giftReceiveInfo.getAvatar());
            }
            if (AudienceConfigManager.interceptGiftEffect(giftReceiveInfo) || AvRoomDataManager.get().getCurrentRoomInfo() == null || giftReceiveInfo.getGiftInfo() == null) {
                return;
            }
            int size = giftReceiveInfo.getTargetUids().size() * giftReceiveInfo.getGiftNum() * giftReceiveInfo.getGiftInfo().getGoldPrice();
            giftReceiveInfo.setPersonCount(giftReceiveInfo.getTargetUids().size());
            Integer num = (Integer) CollectionsKt.N(0, AppGlobalVariable.INSTANCE.getBigGiftRoomNotifyConfig());
            if (size >= (num != null ? num.intValue() : 520)) {
                xua xuaVar = this.z;
                if (xuaVar == null) {
                    Intrinsics.h("_roomBigGiftBanner");
                    throw null;
                }
                xuaVar.a(h7(), giftReceiveInfo);
            }
            Z7(giftReceiveInfo);
        }
    }

    public void onResume() {
        com.wooya.mobile.room.avroom.widget.msg.a aVar;
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        mu8 mu8Var = this.r;
        if (mu8Var == null) {
            Intrinsics.h("_musicPlayerContainer");
            throw null;
        }
        wt6.F("MusicPlayerContainer", zk3.r("updateVoiceValue --> ", mu8Var.a() == null), new long[]{701, 713});
        MusicPlayerView musicPlayerViewA = mu8Var.a();
        if (musicPlayerViewA != null) {
            musicPlayerViewA.b.s.setProgress(fo2.c(IPlayerCore.class).getCurrentVolume());
        }
        y7().setLiveState(0L);
        MessageView messageViewI7 = I7();
        if (messageViewI7 != null) {
            cn7 cn7Var = messageViewI7.d;
            if (cn7Var == null) {
                Intrinsics.h("liveMessageTabAdapter");
                throw null;
            }
            com.wooya.mobile.room.avroom.widget.msg.a[] aVarArr = cn7Var.b;
            int length = aVarArr.length;
            for (int i = 0; i < length; i++) {
                if (i == cn7Var.g && (aVar = aVarArr[i]) != null) {
                    aVar.setShow(true);
                }
            }
        }
        J7().e();
    }

    public void onSetListener() {
        MessageView messageViewI7 = I7();
        if (messageViewI7 != null) {
            messageViewI7.b(this);
        }
        MessageView messageViewI8 = i7();
        if (messageViewI8 != null) {
            messageViewI8.b(this);
        }
        p7().b(this);
        o7().I(this);
        F7().d(this);
        A7().J(this);
        d5a d5aVar = z2c.e;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        d5aVar.getClass();
        if (fragmentActivityRequireActivity == null || fragmentActivityRequireActivity.isFinishing() || fragmentActivityRequireActivity.isDestroyed()) {
            return;
        }
        z2c z2cVar = new z2c(fragmentActivityRequireActivity);
        z2cVar.c.setValue(z2cVar, z2c.f[0], this);
    }

    public final void onStop() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onStop();
        y7().setLiveState(1L);
    }

    @co2(coreClientClass = IGiftCoreClient.class)
    public final void onSuperGiftMsg(long j, GiftReceiveInfo giftReceiveInfo) {
        GiftComboMissionTipBannerLayout giftComboMissionTipBannerLayoutV7;
        if (this.p || giftReceiveInfo == null || !giftReceiveInfo.showGiftEffect()) {
            return;
        }
        s8(j, giftReceiveInfo);
        if (giftReceiveInfo.getUid() == fo2.c(IAuthCore.class).getCurrentUid() && (giftComboMissionTipBannerLayoutV7 = v7()) != null) {
            giftComboMissionTipBannerLayoutV7.b((int) giftReceiveInfo.getComboFrequencyCount(), giftReceiveInfo.getAvatar());
        }
        xua xuaVar = this.z;
        if (xuaVar == null) {
            Intrinsics.h("_roomBigGiftBanner");
            throw null;
        }
        xuaVar.a(h7(), giftReceiveInfo);
        a8(giftReceiveInfo);
    }

    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        long j = this.b;
        if (j > 0) {
            Z6(j);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.addOnPictureInPictureModeChangedListener(this.O);
        }
        com.tongdaxing.erban.lib_stream.a aVar = com.tongdaxing.erban.lib_stream.a.a;
        cy0 cy0Var = this.j;
        cy0Var.getClass();
        com.tongdaxing.erban.lib_stream.a.e.add(cy0Var);
        int i = this.M;
        int i2 = 1;
        if (i == 6 || i == 8) {
            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new AnonymousClass1(null), 1, (Object) null);
        }
        RoomInfoPreloadModel roomInfoPreloadModel = this.f;
        if (roomInfoPreloadModel != null) {
            roomInfoPreloadModel.getRoomId();
        }
        MessageGiftNotifyViewPager messageGiftNotifyViewPagerH7 = H7();
        if (messageGiftNotifyViewPagerH7 != null) {
            messageGiftNotifyViewPagerH7.setDetailClickCallBack(new wx0(this, i2));
        }
        MessageGiftNotifyView messageGiftNotifyViewG7 = G7();
        if (messageGiftNotifyViewG7 != null) {
            messageGiftNotifyViewG7.setShowWishClick(new jx0(this, 10));
        }
        MessageGiftNotifyView messageGiftNotifyViewG8 = G7();
        if (messageGiftNotifyViewG8 != null) {
            messageGiftNotifyViewG8.setOpenGiftClick(new jx0(this, 11));
        }
        MessageGiftNotifyView messageGiftNotifyViewG9 = G7();
        if (messageGiftNotifyViewG9 != null) {
            messageGiftNotifyViewG9.setSignWishClick(new wx0(this, 2));
        }
        AppViewModel.Companion companion = AppViewModel.Companion;
        Intrinsics.b(companion.get().getScreenRecordingState().d(), Boolean.TRUE);
        I8();
        companion.get().getScreenRecordingState().e(getViewLifecycleOwner(), new qc0(i2, new jx0(this, 12)));
    }

    @Override // defpackage.ju0
    public final void p2() {
        if (ReUsedSocketFactory.isDisConnect()) {
            toast(R.string.network_bad);
        } else {
            checkPermission(new ox0(this, uhf.w(getContext(), new String[]{"android.permission.RECORD_AUDIO"})), R.string.ask_again, new String[]{"android.permission.RECORD_AUDIO"});
        }
    }

    public abstract ComingMsgView p7();

    public DragView q7() {
        return null;
    }

    public abstract void q8(int i, long j);

    @Override // defpackage.ju0
    public final void r6() {
        B8();
    }

    public VideoEmojiShowLayout r7() {
        return null;
    }

    public final void r8() {
        if (AvRoomVideoTeamPkData.INSTANCE.isInPK()) {
            p8(this, 0L, 0, 6);
            return;
        }
        long j = getMvpPresenter().j();
        if (j > 0) {
            p8(this, j, 0, 6);
        }
    }

    @Override // defpackage.u66
    public final void s5(long j, boolean z, ArrayList arrayList) {
        PkReadyInfo pkReadyInfo = AvRoomDataManager.get().getPkReadyInfo();
        boolean z2 = false;
        if (pkReadyInfo != null && pkReadyInfo.getPkRoomUid() == j) {
            z2 = true;
        }
        Iterator it = AvRoomVideoTeamPkData.INSTANCE.getOtherTeamMembers().iterator();
        while (it.hasNext()) {
            if (((IMRoomVideoPKMemberInfoBean) it.next()).uid == j) {
                z2 = true;
            }
        }
        String string = getString(z ? R.string.remove_to_personal_black_list : R.string.add_to_personal_black_list);
        string.getClass();
        getMvpPresenter().getClass();
        if (BaseRoomDetailPresenter.q()) {
            if (!z2) {
                arrayList.add(new te1(getString(R.string.kick_out_room), new kx0(this, j, 7)));
            }
            arrayList.add(new te1(string, new xx0(z, this, j, 4)));
            arrayList.add(new te1(getString(R.string.add_to_room_black_list), new kx0(this, j, 8)));
        } else if (getMvpPresenter().o()) {
            arrayList.add(new te1(string, new xx0(z, this, j, 5)));
        }
        arrayList.add(new te1(getString(R.string.report_user), new kx0(this, j, 9)));
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.g(getString(R.string.cancel), arrayList);
        }
    }

    public RightEnterLeftOutAnimLayout s7() {
        return null;
    }

    public final void s8(long j, GiftReceiveInfo giftReceiveInfo) {
        GiftSendComboMissionView giftSendComboMissionViewX7;
        AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
        long roomId = giftReceiveInfo.getRoomId();
        Long lValueOf = Long.valueOf(roomId);
        if (roomId <= 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            j = lValueOf.longValue();
        }
        if (this.i != null && j == this.b && !this.p && !avRoomDataManager.isMinimize() && avRoomDataManager.isStartPlayFull() && giftReceiveInfo.getUid() == fo2.c(IAuthCore.class).getCurrentUid() && AudienceConfigManager.showGiftComboTip()) {
            long comboFrequencyCount = giftReceiveInfo.getComboFrequencyCount();
            if (comboFrequencyCount <= 0 || (giftSendComboMissionViewX7 = x7()) == null) {
                return;
            }
            if (comboFrequencyCount > 2147483647L) {
                comboFrequencyCount = 2147483647L;
            }
            giftSendComboMissionViewX7.g((int) comboFrequencyCount);
        }
    }

    @Override // defpackage.rza
    public final void t5(String str, String str2) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        getMvpPresenter().f(str, str2, true);
    }

    public abstract ViewStub t7();

    public final void t8() {
        RoomTipInfoBean roomTipInfoBean;
        if (this.m) {
            this.m = false;
            try {
                roomTipInfoBean = AppDatabase.Companion.getDatabase().roomTipInfoDao().getRoomTipInfoAsync(this.b);
            } catch (Exception unused) {
                roomTipInfoBean = null;
            }
            if (roomTipInfoBean == null) {
                roomTipInfoBean = new RoomTipInfoBean();
                roomTipInfoBean.setRoomId(this.b);
            }
            roomTipInfoBean.setLastGiftTipTime(TimeUtils.getDateTimeString(System.currentTimeMillis(), "yyyy-MM-dd"));
            try {
                AppDatabase.Companion.getDatabase().roomTipInfoDao().updateAsync(roomTipInfoBean);
            } catch (Exception unused2) {
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.runOnUiThread(new nx0(this, 2));
            }
        }
    }

    public final void takeSuccess(TResult tResult) {
        if (tResult != null) {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.p();
            }
            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new BaseRoomDetailsFragment$takeSuccess$1$1(tResult, this, null), 1, (Object) null);
        }
    }

    public ViewStub u7() {
        return null;
    }

    public final void u8(String str, RoomInputMessagePresentation roomInputMessagePresentation) {
        roomInputMessagePresentation.getClass();
        if (getContext() == null) {
            return;
        }
        if (this.H == null) {
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            this.H = new aza(contextRequireContext, 0);
            xta xtaVar = new xta();
            this.E = xtaVar;
            aza azaVar = this.H;
            if (azaVar != null) {
                azaVar.y = xtaVar;
                xtaVar.h.setValue(xtaVar, xta.i[0], azaVar);
                azaVar.u.setValue(azaVar, aza.J[0], xtaVar);
            }
        }
        aza azaVar2 = this.H;
        if (azaVar2 != null) {
            azaVar2.v.setValue(azaVar2, aza.J[1], this);
            RoomInputMessagePresentation roomInputMessagePresentation2 = azaVar2.D;
            RoomInputMessagePresentation roomInputMessagePresentation3 = RoomInputMessagePresentation.MOVIE_FULLSCREEN;
            if (roomInputMessagePresentation2 != roomInputMessagePresentation3 && roomInputMessagePresentation == roomInputMessagePresentation3) {
                azaVar2.E = Boolean.valueOf(azaVar2.t);
                azaVar2.t = false;
            } else if (roomInputMessagePresentation2 == roomInputMessagePresentation3 && roomInputMessagePresentation == RoomInputMessagePresentation.DEFAULT) {
                Boolean bool = azaVar2.E;
                azaVar2.t = bool != null ? bool.booleanValue() : azaVar2.t;
                azaVar2.E = null;
            }
            azaVar2.D = roomInputMessagePresentation;
            azaVar2.h();
            wc5 wc5Var = azaVar2.s;
            if (str != null) {
                if (wc5Var != null) {
                    wc5Var.d.setText(str);
                }
                if (wc5Var != null) {
                    wc5Var.d.setSelection(str.length());
                }
            }
            azaVar2.F = this.d;
            getChildFragmentManager().getClass();
            if (azaVar2.isShowing()) {
                return;
            }
            azaVar2.show();
        }
    }

    public GiftComboMissionTipBannerLayout v7() {
        return null;
    }

    @Override // defpackage.u66
    public final void w2(LuckyPoundBannerInfo luckyPoundBannerInfo) {
        if (luckyPoundBannerInfo.isShowEgg()) {
            F7().setupLuckyPoundView(luckyPoundBannerInfo);
        }
    }

    @Override // defpackage.ar5
    public final void w6() {
        i0();
    }

    public abstract ViewStub w7();

    public final void w8(IMChatRoomMember iMChatRoomMember) {
        if (iMChatRoomMember != null) {
            D8(iMChatRoomMember.getLongAccount());
            return;
        }
        VideoRoomOnlineDialog.e.getClass();
        VideoRoomOnlineDialog videoRoomOnlineDialog = new VideoRoomOnlineDialog();
        videoRoomOnlineDialog.c.setValue(videoRoomOnlineDialog, VideoRoomOnlineDialog.f[0], this);
        showDialogFragment(videoRoomOnlineDialog);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x01ac  */
    @Override // defpackage.u66
    public final void x0(LuckyPoundGiftInfo luckyPoundGiftInfo) {
        ta7 ta7Var = this.G;
        hw7 hw7Var = (hw7) ta7Var.getValue();
        ul3 ul3Var = hw7Var.g;
        if (luckyPoundGiftInfo != null) {
            switch (luckyPoundGiftInfo.getGrade()) {
                case 1:
                    ul3Var.e.setImageResource(R.mipmap.egg_gift_bg_bomb1);
                    break;
                case 2:
                    ul3Var.e.setImageResource(R.mipmap.egg_gift_bg_bomb2);
                    break;
                case 3:
                    ul3Var.e.setImageResource(R.mipmap.egg_gift_bg_bomb3);
                    break;
                case 4:
                    ul3Var.e.setImageResource(R.mipmap.egg_gift_bg_bomb4);
                    break;
                case 5:
                    ul3Var.e.setImageResource(R.mipmap.egg_gift_bg_bomb5);
                    break;
                case 6:
                    ul3Var.e.setImageResource(R.mipmap.egg_gift_bg_bomb6);
                    break;
                case 7:
                    ul3Var.e.setImageResource(R.mipmap.egg_gift_bg_bomb7);
                    break;
                case 8:
                    ul3Var.e.setImageResource(R.mipmap.egg_gift_bg_bomb8);
                    break;
                case 9:
                    ul3Var.e.setImageResource(R.mipmap.egg_gift_bg_bomb9);
                    break;
                case 10:
                    ul3Var.e.setImageResource(R.mipmap.egg_gift_bg_bomb10);
                    break;
            }
            int type = luckyPoundGiftInfo.getType();
            if (type != -1) {
                if (type == 0 || type == 1) {
                    RelativeLayout relativeLayout = ul3Var.c;
                    TextView textView = ul3Var.k;
                    TextView textView2 = ul3Var.m;
                    MarqueeTextView marqueeTextView = ul3Var.i;
                    MarqueeAutoTextView marqueeAutoTextView = ul3Var.b;
                    CommonViewExtKt.setVisible(relativeLayout);
                    CommonViewExtKt.setGone(ul3Var.h);
                    if (luckyPoundGiftInfo.getType() == 0) {
                        textView2.setText(hw7Var.getContext().getString(R.string.room_egg_lotter));
                    }
                    if (luckyPoundGiftInfo.getType() == 1) {
                        textView2.setText(hw7Var.getContext().getString(R.string.room_egg_lotter_e));
                    }
                    switch (luckyPoundGiftInfo.getRewardType()) {
                        case 1:
                            marqueeAutoTextView.setText(hw7Var.getContext().getString(R.string.marks));
                            break;
                        case 2:
                            marqueeAutoTextView.setText(hw7Var.getContext().getString(R.string.gift));
                            break;
                        case 3:
                            marqueeAutoTextView.setText(hw7Var.getContext().getString(R.string.coins));
                            break;
                        case 4:
                            marqueeAutoTextView.setText(hw7Var.getContext().getString(R.string.car));
                            break;
                        case 5:
                            marqueeAutoTextView.setText(hw7Var.getContext().getString(R.string.headwear));
                            break;
                        case 6:
                            marqueeAutoTextView.setText(hw7Var.getContext().getString(R.string.menu_medal));
                            break;
                        default:
                            marqueeAutoTextView.setText(hw7Var.getContext().getString(R.string.other));
                            break;
                    }
                    int rewardType = luckyPoundGiftInfo.getRewardType();
                    if (rewardType == 1) {
                        marqueeTextView.setText(hw7Var.getContext().getString(R.string.egg_gift, new Object[]{luckyPoundGiftInfo.getName(), luckyPoundGiftInfo.getNum()}));
                        marqueeAutoTextView.changeGradientColor(new int[]{-13458953, -10127617});
                    } else if (rewardType == 2) {
                        marqueeTextView.setText(hw7Var.getContext().getString(R.string.egg_gift, new Object[]{luckyPoundGiftInfo.getName(), luckyPoundGiftInfo.getNum().toString()}));
                        marqueeAutoTextView.changeGradientColor(new int[]{-2595329, -6147337});
                    } else if (rewardType == 3) {
                        marqueeTextView.setText(hw7Var.getContext().getString(R.string.egg_gold_gift, new Object[]{luckyPoundGiftInfo.getNum()}));
                        marqueeAutoTextView.changeGradientColor(new int[]{-6854, -38102});
                    } else if (rewardType != 5) {
                        marqueeTextView.setText(hw7Var.getContext().getString(R.string.egg_gift_car, new Object[]{luckyPoundGiftInfo.getName(), luckyPoundGiftInfo.getNum()}));
                        marqueeAutoTextView.changeGradientColor(new int[]{-10099969, -13437060});
                    } else {
                        marqueeTextView.setText(hw7Var.getContext().getString(R.string.egg_gift, new Object[]{luckyPoundGiftInfo.getName(), luckyPoundGiftInfo.getNum()}));
                        marqueeAutoTextView.changeGradientColor(new int[]{-13458953, -10127617});
                    }
                    com.tongdaxing.erban.libcommon.glide.a.o(ul3Var.f, luckyPoundGiftInfo.getUrl());
                    textView.setText(String.valueOf(luckyPoundGiftInfo.getGold()));
                    CommonViewExtKt.visible(textView, luckyPoundGiftInfo.getRewardType() == 2);
                    LuckyPoundCrystalInfo crystalInfo = luckyPoundGiftInfo.getCrystalInfo();
                    RelativeLayout relativeLayout2 = ul3Var.d;
                    if (crystalInfo == null) {
                        CommonViewExtKt.setGone(relativeLayout2);
                    } else {
                        CommonViewExtKt.setVisible(relativeLayout2);
                        String string = hw7Var.getContext().getString(R.string.crystal);
                        string.getClass();
                        MarqueeTextView marqueeTextView2 = ul3Var.j;
                        Context context = hw7Var.getContext();
                        LuckyPoundCrystalInfo crystalInfo2 = luckyPoundGiftInfo.getCrystalInfo();
                        crystalInfo2.getClass();
                        marqueeTextView2.setText(context.getString(R.string.egg_gift, new Object[]{string, String.valueOf(crystalInfo2.getCrystalNum())}));
                        RecycledImageView recycledImageView = ul3Var.g;
                        LuckyPoundCrystalInfo crystalInfo3 = luckyPoundGiftInfo.getCrystalInfo();
                        crystalInfo3.getClass();
                        com.tongdaxing.erban.libcommon.glide.a.o(recycledImageView, crystalInfo3.getPic());
                    }
                }
            } else {
                RelativeLayout relativeLayout3 = ul3Var.c;
                AppCompatImageView appCompatImageView = ul3Var.h;
                CommonViewExtKt.setGone(relativeLayout3);
                CommonViewExtKt.setGone(ul3Var.d);
                CommonViewExtKt.setVisible(appCompatImageView);
                ul3Var.m.setText(hw7Var.getContext().getString(R.string.room_egg_lotter_no_data_l));
                appCompatImageView.setImageResource(Random.Default.nextBoolean() ? R.mipmap.brokenegg_icon1 : R.mipmap.brokenegg_icon2);
            }
        }
        hw7 hw7Var2 = (hw7) ta7Var.getValue();
        if (hw7Var2.isShowing() || !checkActivityValid()) {
            hw7Var2 = null;
        }
        if (hw7Var2 != null) {
            hw7Var2.show();
        }
    }

    @Override // defpackage.ar5
    public final void x2(boolean z) {
        MessageGiftNotifyView messageGiftNotifyViewG7;
        if (z || (messageGiftNotifyViewG7 = G7()) == null) {
            return;
        }
        messageGiftNotifyViewG7.c();
    }

    public GiftSendComboMissionView x7() {
        return null;
    }

    public final boolean x8() {
        if (this.L == fo2.c(IAuthCore.class).getCurrentUid() || System.currentTimeMillis() <= DemoCache.getRecommendRoomNextTipTime(fo2.c(IAuthCore.class).getCurrentUid()) || AvRoomDataManager.get().getWatchTime() >= 180000 || AvRoomDataManager.get().getExit3MinCounts() < 3) {
            return false;
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        BaseRoomDetailPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.l().m(this.b, false, this.M == 3 ? 2 : 1, 4, new BaseRoomDetailPresenter$getRecommendRoomList$1(mvpPresenter));
        return true;
    }

    public abstract GiftLazyView y7();

    public final void y8(long j) {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new te1(getString(R.string.report_rule_political), new kx0(this, j, 16)));
        arrayList.add(new te1(getString(R.string.report_rule_vulgar), new kx0(this, j, 17)));
        arrayList.add(new te1(getString(R.string.report_rule_adv), new kx0(this, j, 18)));
        arrayList.add(new te1(getString(R.string.report_rule_attack), new kx0(this, j, 19)));
        arrayList.add(new te1(getString(R.string.ban_item_child), new kx0(this, j, 20)));
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.g(getString(R.string.cancel), arrayList);
        }
    }

    public abstract ViewStub z7();

    public final void z8() {
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.room_click_hostrank);
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI == null) {
            return;
        }
        if (roomInfoI.isAudioLiveRoom()) {
            if (getContext() == null) {
                return;
            }
            startActivity(new Intent(requireContext(), RankingChatListActivity.class));
        } else {
            int i = VideoRankListActivity.g;
            Context context = ((BaseMvpFragment) this).mContext;
            context.getClass();
            v00.a0(context, RankPreloadModel.Companion.init$default(RankPreloadModel.Companion, getMvpPresenter().getCurrentUserId(), roomInfoI.getUid(), false, 4, null));
        }
    }

    public void S7() {
    }

    public void d7() {
    }

    public void e7() {
    }

    public void m8() {
    }

    public void n8() {
    }

    public void Y7(GiftReceiveInfo giftReceiveInfo) {
    }

    public void Z7(GiftReceiveInfo giftReceiveInfo) {
    }

    public void a8(GiftReceiveInfo giftReceiveInfo) {
    }

    public void g(AudioRoomPKMsgAttachment audioRoomPKMsgAttachment) {
    }
}
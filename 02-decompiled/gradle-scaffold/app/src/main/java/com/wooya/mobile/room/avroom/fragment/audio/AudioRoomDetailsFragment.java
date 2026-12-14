package com.wooya.mobile.room.avroom.fragment.audio;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import androidx.recyclerview.widget.RecyclerView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.netease.nim.uikit.common.ui.dialog.EasyAlertDialogHelper;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.common.widget.TopCropImageView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppGlobalVariableKt;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.debug.DebugUtils;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.game.DomiModularInfo;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.im.attachment.im.AudioRoomPKMsgAttachment;
import com.tongdaxing.xchat_core.im.bean.ChatRoomMessage;
import com.tongdaxing.xchat_core.initial.ClientConfigure;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomAudioPkData;
import com.tongdaxing.xchat_core.manager.room.AvRoomAudioVideoData;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.room.bean.RoomMicStyleBean;
import com.tongdaxing.xchat_core.room.bean.cp.RoomCpListInfoBean;
import com.tongdaxing.xchat_core.room.bean.level.RoomRedPackRewardBean;
import com.tongdaxing.xchat_core.room.bean.level.RoomRedPackRewardPrizeBean;
import com.tongdaxing.xchat_core.room.bean.roompk.AudioRoomPropItemBean;
import com.tongdaxing.xchat_core.room.bean.roompk.AudioRoomPropListBean;
import com.tongdaxing.xchat_core.room.bean.roompk.AudioRoomQuizConfigBean;
import com.tongdaxing.xchat_core.room.bean.roompk.IMAudioRoomPropNotifyBean;
import com.tongdaxing.xchat_core.room.bean.roompk.IMAudioRoomQuizBean;
import com.tongdaxing.xchat_core.room.bean.roompk.IMAudioRoomQuizResultBean;
import com.tongdaxing.xchat_core.room.bean.roompk.ImAudioPkScoreBean;
import com.tongdaxing.xchat_core.room.bean.roompk.ImAudioPkSenderBean;
import com.tongdaxing.xchat_core.room.bean.roompk.ImVoiceRoomResultBean;
import com.tongdaxing.xchat_core.room.bean.roompk.InvitePkUserInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.UIAudioRoomPkMatchStateBean;
import com.tongdaxing.xchat_core.room.bean.roompk.VoicePkInfoBean;
import com.tongdaxing.xchat_core.room.im.IMRoomLevelUpBean;
import com.tongdaxing.xchat_core.room.im.ImRoomMicBgChangeBean;
import com.tongdaxing.xchat_core.room.model.RoomSettingsModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.sud.QuickStartGameViewModel;
import com.tongdaxing.xchat_core.sud.SudNetWorkDepository;
import com.tongdaxing.xchat_core.sud.bean.SudGameInfoBean;
import com.tongdaxing.xchat_core.sud.bean.SudGameLudoInviteRejectBean;
import com.tongdaxing.xchat_core.sud.bean.SudGameResultBean;
import com.tongdaxing.xchat_core.sud.bean.SudUserInfoBean;
import com.tongdaxing.xchat_core.sud.ludo.LudoGameConfigBean;
import com.tongdaxing.xchat_core.sud.ludo.LudoGameParamsBean;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.ChatUtil;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_core.youtube.IMYoutubeVideoInfoBean;
import com.tongdaxing.xchat_framework.R;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.activity.BaseFragmentPageActivity;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.room.activity.RoomFrameLoopActivity;
import com.wooya.mobile.room.avroom.activity.RoomFinishedActivity;
import com.wooya.mobile.room.avroom.activity.RoomSettingsActivity;
import com.wooya.mobile.room.avroom.dialog.check.RoomExceptionUserDialog;
import com.wooya.mobile.room.avroom.dialog.exit.ExitRecommendRoomDialog;
import com.wooya.mobile.room.avroom.dialog.room.RoomSelectBackgroundDialog;
import com.wooya.mobile.room.avroom.fragment.audio.AudioRoomDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.setting.RoomEffectSettingFragment;
import com.wooya.mobile.room.avroom.fullscreen.MovieFullscreenAction;
import com.wooya.mobile.room.avroom.fullscreen.MovieFullscreenCoordinator$showMicInvite$$inlined$observeRoomEvent$1;
import com.wooya.mobile.room.avroom.fullscreen.MovieFullscreenExitReason;
import com.wooya.mobile.room.avroom.fullscreen.MovieFullscreenMicAction;
import com.wooya.mobile.room.avroom.fullscreen.MovieFullscreenMode;
import com.wooya.mobile.room.avroom.fullscreen.MovieFullscreenOverlayView;
import com.wooya.mobile.room.avroom.fullscreen.MovieFullscreenRole;
import com.wooya.mobile.room.avroom.fullscreen.c;
import com.wooya.mobile.room.avroom.other.e;
import com.wooya.mobile.room.avroom.widget.anim.RightEnterLeftOutAnimLayout;
import com.wooya.mobile.room.avroom.widget.couple.CoupleBannerView;
import com.wooya.mobile.room.avroom.widget.enter.ComingMsgView;
import com.wooya.mobile.room.avroom.widget.gift.GiftLazyView;
import com.wooya.mobile.room.avroom.widget.gift.RoomThroneBannerViewData;
import com.wooya.mobile.room.avroom.widget.lucky.BlessingBigView;
import com.wooya.mobile.room.avroom.widget.lucky.LuckyCountDownView;
import com.wooya.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.wooya.mobile.room.avroom.widget.micro.AudioMicroView;
import com.wooya.mobile.room.avroom.widget.micro.view.AudioMicNormalLayout;
import com.wooya.mobile.room.avroom.widget.micro.view.AudioMicVpLayout;
import com.wooya.mobile.room.avroom.widget.msg.MessageView;
import com.wooya.mobile.room.avroom.widget.msg.MessageVpView;
import com.wooya.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.wooya.mobile.room.avroom.widget.room.RoomConstraintLayout;
import com.wooya.mobile.room.avroom.widget.room.ShareResultView;
import com.wooya.mobile.room.avroom.widget.room.VideoEmojiClickLayout;
import com.wooya.mobile.room.avroom.widget.room.VideoEmojiShowLayout;
import com.wooya.mobile.room.avroom.widget.tip.RoomNotifyTipLayout;
import com.wooya.mobile.room.blindbox.BlindBoxDialog;
import com.wooya.mobile.room.blindbox.FloatBlindBoxView;
import com.wooya.mobile.room.custommic.CustomMicSelectDialog;
import com.wooya.mobile.room.face.DynamicFaceDialog;
import com.wooya.mobile.room.gift.widget.GiftComboMissionTipBannerLayout;
import com.wooya.mobile.room.gift.widget.GiftPagerSelector;
import com.wooya.mobile.room.gift.widget.GiftRoomSendButton;
import com.wooya.mobile.room.gift.widget.GiftSendComboMissionView;
import com.wooya.mobile.room.honor.HonorThroneActionDialog;
import com.wooya.mobile.room.messagegift.view.MessageGiftNotifyView;
import com.wooya.mobile.room.messagegift.view.MessageGiftNotifyViewPager;
import com.wooya.mobile.room.partymode.dialog.PartyDiscoModeChangeDialog;
import com.wooya.mobile.room.partymode.dialog.PartyModeSelectDialog;
import com.wooya.mobile.room.partymode.dialog.RoomModeMusicSelectDialog;
import com.wooya.mobile.room.presenter.audio.AudioRoomDetailPresenter;
import com.wooya.mobile.room.presenter.audio.AudioRoomDetailPresenter$fetchPkQuizInfo$1;
import com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.wooya.mobile.room.roomlevel.dialog.RoomLevelUpCardDialog;
import com.wooya.mobile.room.roomlevel.dialog.RoomLevelUpResultDialog;
import com.wooya.mobile.room.roomlevel.view.RoomCardMiniView;
import com.wooya.mobile.room.roomlevel.view.RoomCardRedPackView;
import com.wooya.mobile.room.roompk.AudioRoomPkContributeDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkEndTipDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkInviteDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkKeepCountDownDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkMvpDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkOkCancelDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkOkCancelDialog2;
import com.wooya.mobile.room.roompk.AudioRoomPkOperationBaseDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkPiazzaDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkPropSelectDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkQuizResultDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkRuleDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkSenderListTabDialog;
import com.wooya.mobile.room.roompk.AudioRoomPkStartMatchDialog;
import com.wooya.mobile.room.roompk.AudioRoomQuizRankListTabDialog;
import com.wooya.mobile.room.roompk.PkQuizSelectDialog;
import com.wooya.mobile.room.roompk.view.RoomPkMatchMiniView;
import com.wooya.mobile.room.youtube.CustomPlayerUiView;
import com.wooya.mobile.room.youtube.VideoHelpDialog;
import com.wooya.mobile.room.youtube.VideoSearchWebDialog;
import com.wooya.mobile.ui.me.user.widget.FloatingScreenView;
import com.wooya.mobile.ui.sud.dialog.SudGoMyHomeDialog;
import com.wooya.mobile.ui.sud.domino.dialog.DominoStartConfigDialog;
import com.wooya.mobile.ui.sud.domino.dialog.DominoWaitConfigDialog;
import com.wooya.mobile.ui.sud.ludo.dialog.LudoPlayerLobbyDialog;
import com.wooya.mobile.ui.sud.ludo.dialog.LudoResultViewDialog;
import com.wooya.mobile.ui.sud.ludo.dialog.LudoStartConfigDialog;
import com.wooya.mobile.ui.sud.ludo.dialog.LudoWaitConfigDialog;
import com.wooya.mobile.ui.sud.ludo.view.RoomMiniLudoGameFloatView;
import com.wooya.mobile.ui.sud.ludo.view.RoomSudGameEnterBannerView;
import com.wooya.mobile.ui.widget.drag.DragView;
import com.wooya.mobile.ui.widget.view.OnlineVapAnimView;
import com.wooya.mobile.ui.widget.view.VapAnimView;
import defpackage.aza;
import defpackage.b97;
import defpackage.bw7;
import defpackage.c35;
import defpackage.cc0;
import defpackage.dr5;
import defpackage.ec0;
import defpackage.f0;
import defpackage.fc0;
import defpackage.gc0;
import defpackage.go8;
import defpackage.gq2;
import defpackage.gs7;
import defpackage.gva;
import defpackage.ha;
import defpackage.hva;
import defpackage.ic0;
import defpackage.io8;
import defpackage.iwa;
import defpackage.ixa;
import defpackage.j0b;
import defpackage.jb5;
import defpackage.jc0;
import defpackage.kc0;
import defpackage.lc0;
import defpackage.n46;
import defpackage.o1b;
import defpackage.oc0;
import defpackage.od0;
import defpackage.pc0;
import defpackage.qc0;
import defpackage.rc0;
import defpackage.ree;
import defpackage.sb0;
import defpackage.tb0;
import defpackage.u0b;
import defpackage.uee;
import defpackage.v9e;
import defpackage.vc0;
import defpackage.w0b;
import defpackage.wb0;
import defpackage.wc5;
import defpackage.wo8;
import defpackage.xb0;
import defpackage.yo8;
import defpackage.za0;
import io.agora.rtc2.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;

@ev2(AudioRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Self / Owner View, Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted, Family / Club Hierarchy (Leader vs Admin vs Member)
 * Self / Owner View Signals: currentUid, getCurrentUserId, isOwner
 * Domain Role Signals: isRoomOwner, micPosition, kickUser, isLeader
 * Key Role Branches:
 *   - L387 [Host / Master / Slave]: if (!AvRoomDataManager.get().isOnMic(fo2.c(IAuthCore.class).getCurrentUid()) && !AvRoomDataManag
 *   - L958 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner()) {
 *   - L1661 [Host / Master / Slave]: if (uIAudioRoomPkMatchStateBean != null && AvRoomDataManager.get().isRoomOwner()) {
 *   - L2052 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner()) {
 *   - L2104 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() && (invitePkUserInfo = roomEvent.getInvitePkUserInfo()
 */
public final class AudioRoomDetailsFragment extends Hilt_AudioRoomDetailsFragment<jb5, n46, AudioRoomDetailPresenter> implements n46, za0, j0b {
    public static final /* synthetic */ int C1 = 0;
    public final ta7 V0;
    public final pc0 W = new pc0();
    public final int X = 1;
    public int Y = -1;
    public int Z;
    public long[] a0;
    public gq2 a1;
    public int b0;
    public c c0;
    public ic0 d0;
    public long e0;
    public SVGAImageView f0;
    public long g0;
    public final ta7 k0;
    public iwa k1;
    public o1b v1;
    public gva x1;
    public QuickStartGameViewModel y1;

        final /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements Function1<yo8, List<? extends MovieFullscreenMicAction>> {
        public AnonymousClass12(Object obj) {
            super(1, obj, AudioRoomDetailsFragment.class, "movieFullscreenMicActions", "movieFullscreenMicActions(Lcom/wooya/mobile/room/avroom/fullscreen/MovieFullscreenMicItem;)Ljava/util/List;", 0);
        }

        public final List<MovieFullscreenMicAction> invoke(yo8 yo8Var) {
            yo8Var.getClass();
            AudioRoomDetailsFragment audioRoomDetailsFragment = (AudioRoomDetailsFragment) ((CallableReference) this).receiver;
            int i = AudioRoomDetailsFragment.C1;
            audioRoomDetailsFragment.getClass();
            boolean z = yo8Var.c == -1;
            boolean zR8 = AudioRoomDetailsFragment.R8(yo8Var);
            MovieFullscreenRole movieFullscreenRoleS8 = AudioRoomDetailsFragment.S8();
            boolean z2 = yo8Var.e;
            boolean z3 = yo8Var.g;
            boolean zIsLocalMute = AvRoomDataManager.get().isLocalMute();
            if (zR8) {
                z3 = zIsLocalMute;
            }
            boolean z4 = yo8Var.f;
            movieFullscreenRoleS8.getClass();
            if (z) {
                if (movieFullscreenRoleS8 == MovieFullscreenRole.OWNER && zR8) {
                    return a.b(z3 ? MovieFullscreenMicAction.UNMUTE : MovieFullscreenMicAction.MUTE);
                }
                return EmptyList.INSTANCE;
            }
            if (!z2) {
                if (movieFullscreenRoleS8 == MovieFullscreenRole.OWNER || movieFullscreenRoleS8 == MovieFullscreenRole.ROOM_ADMIN) {
                    return y42.h(new MovieFullscreenMicAction[]{MovieFullscreenMicAction.INVITE, z3 ? MovieFullscreenMicAction.UNMUTE : MovieFullscreenMicAction.MUTE, z4 ? MovieFullscreenMicAction.UNLOCK : MovieFullscreenMicAction.LOCK});
                }
                return a.b(MovieFullscreenMicAction.UP_SELF);
            }
            if (zR8) {
                if (movieFullscreenRoleS8 == MovieFullscreenRole.OWNER) {
                    return a.b(z3 ? MovieFullscreenMicAction.UNMUTE : MovieFullscreenMicAction.MUTE);
                }
                return y42.h(new MovieFullscreenMicAction[]{MovieFullscreenMicAction.DOWN_SELF, z3 ? MovieFullscreenMicAction.UNMUTE : MovieFullscreenMicAction.MUTE});
            }
            if (movieFullscreenRoleS8 == MovieFullscreenRole.OWNER || movieFullscreenRoleS8 == MovieFullscreenRole.ROOM_ADMIN) {
                return y42.h(new MovieFullscreenMicAction[]{MovieFullscreenMicAction.KICK_DOWN, z3 ? MovieFullscreenMicAction.UNMUTE : MovieFullscreenMicAction.MUTE});
            }
            return EmptyList.INSTANCE;
        }
    }

        final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<MovieFullscreenRole> {
        public AnonymousClass4(Object obj) {
            super(0, obj, AudioRoomDetailsFragment.class, "movieFullscreenRole", "movieFullscreenRole()Lcom/wooya/mobile/room/avroom/fullscreen/MovieFullscreenRole;", 0);
        }

        public final MovieFullscreenRole m١٣٦invoke() {
            AudioRoomDetailsFragment audioRoomDetailsFragment = (AudioRoomDetailsFragment) ((CallableReference) this).receiver;
            int i = AudioRoomDetailsFragment.C1;
            audioRoomDetailsFragment.getClass();
            return AudioRoomDetailsFragment.S8();
        }
    }

    public AudioRoomDetailsFragment() {
        f0 f0Var = new f0(20);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.k0 = kotlin.a.a(lazyThreadSafetyMode, f0Var);
        this.V0 = kotlin.a.a(lazyThreadSafetyMode, new f0(24));
    }

    public static boolean R8(yo8 yo8Var) {
        if (yo8Var.c == -1) {
            return AvRoomDataManager.get().isRoomOwner();
        }
        if (!yo8Var.e) {
            return false;
        }
        Long l = yo8Var.b;
        return l != null && l.longValue() == fo2.c(IAuthCore.class).getCurrentUid();
    }

    public static MovieFullscreenRole S8() {
        boolean zIsRoomOwner = AvRoomDataManager.get().isRoomOwner();
        boolean zIsRoomAdmin = AvRoomDataManager.get().isRoomAdmin();
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        boolean z = false;
        if (cacheLoginUserInfo != null && cacheLoginUserInfo.isOuterTube()) {
            z = true;
        }
        if (zIsRoomOwner) {
            return MovieFullscreenRole.OWNER;
        }
        if (zIsRoomAdmin) {
            return MovieFullscreenRole.ROOM_ADMIN;
        }
        return z ? MovieFullscreenRole.EXTERNAL_ADMIN : MovieFullscreenRole.AUDIENCE;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyBagFloatView A7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).w.getLuckyBag();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment, defpackage.ju0
    public final void B0() {
        if (!AvRoomDataManager.get().isOnMic(fo2.c(IAuthCore.class).getCurrentUid()) && !AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
            toast(R.string.speak_must_on_mic_tip);
            return;
        }
        int i = this.d;
        boolean z = this.M == 3;
        Bundle bundle = new Bundle();
        bundle.putInt("roomLevel", i);
        bundle.putBoolean("showRoomLevelFace", z);
        DynamicFaceDialog dynamicFaceDialog = new DynamicFaceDialog();
        dynamicFaceDialog.setArguments(bundle);
        showDialogFragment(dynamicFaceDialog);
    }

    @Override // defpackage.n46
    public final void B4(AudioRoomPropListBean audioRoomPropListBean) {
        List<AudioRoomPropItemBean> pkPropList;
        if (audioRoomPropListBean == null || (pkPropList = audioRoomPropListBean.getPkPropList()) == null) {
            return;
        }
        if (pkPropList.isEmpty()) {
            pkPropList = null;
        }
        if (pkPropList != null) {
            long j = this.b;
            int i = this.Z;
            long[] jArr = this.a0;
            if (jArr == null) {
                jArr = new long[0];
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("list", (ArrayList) pkPropList);
            bundle.putInt("lastSelectPropId", i);
            bundle.putLongArray("lastSelectUids", jArr);
            bundle.putLong("roomId", j);
            AudioRoomPkPropSelectDialog audioRoomPkPropSelectDialog = new AudioRoomPkPropSelectDialog();
            audioRoomPkPropSelectDialog.setArguments(bundle);
            showDialogFragment(audioRoomPkPropSelectDialog);
            y9e y9eVar = this.i;
            y9eVar.getClass();
            GiftRoomSendButton giftRoomSendButton = ((jb5) y9eVar).x;
            CommonViewExtKt.setGone(giftRoomSendButton);
            dr5 dr5Var = giftRoomSendButton.e;
            if (dr5Var != null) {
                dr5Var.cancel();
            }
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyCountDownView B7() {
        jb5 jb5Var = (jb5) this.i;
        if (jb5Var != null) {
            return jb5Var.o;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub C7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.u66
    public final void D(RoomInfo roomInfo) {
        ArrayList arrayList;
        int roomMode = roomInfo.getRoomMode();
        if (roomMode != 1) {
            if (roomMode != 7) {
                y9e y9eVar = this.i;
                y9eVar.getClass();
                ((jb5) y9eVar).w.getFloatLudoMini().N();
                return;
            } else {
                getMvpPresenter().A(this.b);
                y9e y9eVar2 = this.i;
                y9eVar2.getClass();
                ((jb5) y9eVar2).w.getFloatLudoMini().N();
                return;
            }
        }
        List staticEnableGameConfig = AppGlobalVariable.INSTANCE.getStaticEnableGameConfig();
        if (staticEnableGameConfig != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : staticEnableGameConfig) {
                Integer showType = ((DomiModularInfo) obj).getShowType();
                if (showType != null && showType.intValue() == 4) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(z42.o(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((DomiModularInfo) it.next()).getGameMark()));
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        final AudioRoomDetailPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.m.getSudGameInfo(this.b, arrayList, new HttpRequestCallBack<List<? extends SudGameInfoBean>>() { // from class: com.wooya.mobile.room.presenter.audio.AudioRoomDetailPresenter$getInitSudGameInfo$1
            public final void onSuccess(String str, Object obj2) {
                n46 n46Var;
                List list = (List) obj2;
                if (list == null || (n46Var = (n46) mvpPresenter.getMvpView()) == null) {
                    return;
                }
                n46Var.L3(list);
            }

            public final void onFinish() {
            }

            public final void onFailure(int i, String str) {
            }
        });
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub D7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).O;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub E7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).P;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final LuckyPoundView F7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).w.getLuckyPound();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void F8(DomiModularInfo domiModularInfo) {
        domiModularInfo.getClass();
        String gameMarkStr = domiModularInfo.getGameMarkStr();
        GameConfigBean.Companion companion = GameConfigBean.Companion;
        if (Intrinsics.b(gameMarkStr, companion.getGAME_MARK_LUDO())) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Room_Game_Click_ludo_1710);
        } else if (Intrinsics.b(gameMarkStr, companion.getGAME_MARK_DOMINO())) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Room_Game_Click_Domi_1760);
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        getMvpPresenter().B(this.b, domiModularInfo.getGameMarkStr(), domiModularInfo);
    }

    @Override // defpackage.ar5
    public final void G3(int i) {
        String title;
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null || (title = currentRoomInfo.getTitle()) == null) {
            title = UiStateKt.toastDefault;
        }
        long j = this.b;
        BlindBoxDialog blindBoxDialog = new BlindBoxDialog();
        Bundle bundleG = gs7.g(i, "roomId", "initType", j);
        bundleG.putString("name", title);
        blindBoxDialog.setArguments(bundleG);
        blindBoxDialog.k = new tb0(this, 3);
        showDialogFragment(blindBoxDialog);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageGiftNotifyView G7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).p;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment, defpackage.wya
    public final void H3(int i, boolean z) {
        kj2 kj2Var;
        MovieFullscreenMode movieFullscreenMode;
        c cVar = this.c0;
        if (cVar != null && (movieFullscreenMode = cVar.n) != MovieFullscreenMode.INACTIVE) {
            if (z && movieFullscreenMode != MovieFullscreenMode.INPUT) {
                cVar.a(MovieFullscreenAction.OPEN_INPUT);
                return;
            } else {
                if (z || movieFullscreenMode != MovieFullscreenMode.INPUT) {
                    return;
                }
                cVar.a(MovieFullscreenAction.CLOSE_INPUT);
                return;
            }
        }
        jb5 jb5Var = (jb5) this.i;
        if (jb5Var != null) {
            AudioMicroView audioMicroView = jb5Var.r;
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.dp_16) + i;
            b97 b97Var = audioMicroView.i;
            if (z) {
                v9e v9eVar = b97Var.b.d.a;
                ViewGroup.LayoutParams layoutParams = v9eVar.e.getLayoutParams();
                kj2Var = layoutParams instanceof kj2 ? (kj2) layoutParams : null;
                if (kj2Var != null) {
                    kj2Var.i = v9eVar.h.getId();
                    kj2Var.l = 0;
                    kj2Var.j = -1;
                    kj2Var.k = -1;
                    ((ViewGroup.MarginLayoutParams) kj2Var).bottomMargin = dimensionPixelOffset;
                    v9eVar.e.setLayoutParams(kj2Var);
                    return;
                }
                return;
            }
            vc0 vc0Var = b97Var.b.d;
            v9e v9eVar2 = vc0Var.a;
            ViewGroup.LayoutParams layoutParams2 = v9eVar2.e.getLayoutParams();
            kj2Var = layoutParams2 instanceof kj2 ? (kj2) layoutParams2 : null;
            if (kj2Var != null) {
                kj2Var.i = -1;
                kj2Var.l = -1;
                kj2Var.j = v9eVar2.c.getId();
                kj2Var.k = v9eVar2.g.getId();
                ((ViewGroup.MarginLayoutParams) kj2Var).bottomMargin = vc0Var.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_10);
                v9eVar2.e.setLayoutParams(kj2Var);
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at jadx.core.dex.visitors.ModVisitor.$r8$lambda$bQfgqLlPsaTl--Cf1Gj6CnjoEeg(ModVisitor.java:0)
        	at jadx.core.dex.visitors.ModVisitor$$ExternalSyntheticLambda0.accept(D8$$SyntheticClass:0)
        	at java.util.ArrayList.forEach(ArrayList.java:1621)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // defpackage.vc9
    public final void H4(long r20, int r22, com.tongdaxing.xchat_core.bean.IMChatRoomMember r23) {
        /*
            Method dump skipped, instruction units count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.room.avroom.fragment.audio.AudioRoomDetailsFragment.H4(long, int, com.tongdaxing.xchat_core.bean.IMChatRoomMember):void");
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageGiftNotifyViewPager H7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).q;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageView I7() {
        jb5 jb5Var = (jb5) this.i;
        if (jb5Var != null) {
            return jb5Var.r.getMessageView();
        }
        return null;
    }

    @Override // defpackage.vc9
    public final void J3() {
        AvRoomAudioPkData avRoomAudioPkData = AvRoomAudioPkData.INSTANCE;
        if (avRoomAudioPkData.getDurationSecond() < 5) {
            return;
        }
        if (avRoomAudioPkData.isPkEnd()) {
            String string = getString(R.string.room_audio_pk_close_interaciton);
            String string2 = getString(R.string.room_audio_pk_close_interaciton_tip);
            int i = 0;
            kc0 kc0Var = new kc0(getString(R.string.cancel), i);
            lc0 lc0Var = new lc0(this, getString(R.string.confirm), i);
            AudioRoomPkOkCancelDialog audioRoomPkOkCancelDialog = new AudioRoomPkOkCancelDialog();
            audioRoomPkOkCancelDialog.g = kc0Var;
            audioRoomPkOkCancelDialog.f = lc0Var;
            Bundle bundle = new Bundle();
            bundle.putString("title", string);
            bundle.putString("tip", string2);
            audioRoomPkOkCancelDialog.setArguments(bundle);
            a0 childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            audioRoomPkOkCancelDialog.show(childFragmentManager, "AudioRoomPkOkCancelDialog");
            return;
        }
        if (avRoomAudioPkData.getDurationSecond() < 180) {
            String string3 = getString(R.string.room_audio_pk_sure_close_pk);
            String string4 = getString(R.string.room_audio_pk_sure_close_pk_tip1);
            int i2 = 1;
            kc0 kc0Var2 = new kc0(getString(R.string.cancel), i2);
            lc0 lc0Var2 = new lc0(this, getString(R.string.confirm), i2);
            AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog2 = new AudioRoomPkOkCancelDialog2();
            audioRoomPkOkCancelDialog2.g = kc0Var2;
            audioRoomPkOkCancelDialog2.f = lc0Var2;
            Bundle bundle2 = new Bundle();
            bundle2.putString("title", string3);
            bundle2.putString("tip", string4);
            audioRoomPkOkCancelDialog2.setArguments(bundle2);
            a0 childFragmentManager2 = getChildFragmentManager();
            childFragmentManager2.getClass();
            audioRoomPkOkCancelDialog2.show(childFragmentManager2, "AudioRoomPkOkCancelDialog");
            return;
        }
        String string5 = getString(R.string.room_audio_pk_sure_close_pk);
        String string6 = getString(R.string.room_audio_pk_sure_close_pk_tip2);
        int i3 = 2;
        kc0 kc0Var3 = new kc0(getString(R.string.cancel), i3);
        lc0 lc0Var3 = new lc0(this, getString(R.string.confirm), i3);
        AudioRoomPkOkCancelDialog audioRoomPkOkCancelDialog3 = new AudioRoomPkOkCancelDialog();
        audioRoomPkOkCancelDialog3.g = kc0Var3;
        audioRoomPkOkCancelDialog3.f = lc0Var3;
        Bundle bundle3 = new Bundle();
        bundle3.putString("title", string5);
        bundle3.putString("tip", string6);
        audioRoomPkOkCancelDialog3.setArguments(bundle3);
        a0 childFragmentManager3 = getChildFragmentManager();
        childFragmentManager3.getClass();
        audioRoomPkOkCancelDialog3.show(childFragmentManager3, "AudioRoomPkOkCancelDialog");
    }

    @Override // defpackage.vc9
    public final void J5() {
        if (getChildFragmentManager().E("VideoSearchWebDialog") != null) {
            return;
        }
        long j = this.b;
        long j2 = this.L;
        c cVar = this.c0;
        boolean z = false;
        if (cVar != null && cVar.g.b) {
            z = true;
        }
        VideoSearchWebDialog videoSearchWebDialog = new VideoSearchWebDialog();
        Bundle bundleD = pze.d(j, "roomId");
        bundleD.putLong("roomUid", j2);
        bundleD.putBoolean("movie_fullscreen", z);
        videoSearchWebDialog.setArguments(bundleD);
        videoSearchWebDialog.show(getChildFragmentManager(), "VideoSearchWebDialog");
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final com.wooya.mobile.room.avroom.widget.micro.a J7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).r;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub K7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).s;
    }

    @Override // defpackage.vc9
    public final void L1() {
        if (getContext() == null) {
            return;
        }
        if (!this.k) {
            SingleToastUtil.showToast(R.string.public_screen_room_turned_off, 0);
            return;
        }
        if (ChatUtil.checkBanned()) {
            return;
        }
        if (AvRoomDataManager.get().isBanSendMsg()) {
            toast(R.string.you_have_been_muted);
            return;
        }
        aza azaVar = this.I;
        if (azaVar == null) {
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            aza.I.getClass();
            azaVar = new aza(contextRequireContext, aza.K);
            this.I = azaVar;
        }
        wc5 wc5Var = azaVar.s;
        if (wc5Var != null) {
            wc5Var.d.setText(UiStateKt.toastDefault);
        }
        if (wc5Var != null) {
            wc5Var.d.setSelection(0);
        }
        getChildFragmentManager().getClass();
        if (azaVar.isShowing()) {
            return;
        }
        azaVar.show();
    }

    @Override // defpackage.vc9
    public final void L2() {
        showDialogFragment(new PartyDiscoModeChangeDialog());
    }

    @Override // defpackage.n46
    public final void L3(List list) {
        Object obj;
        Object next;
        String string;
        Bundle bundle;
        String string2;
        Bundle bundle2;
        SudGameInfoBean sudGameInfoBean;
        Iterator it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            sudGameInfoBean = (SudGameInfoBean) next;
            if (sudGameInfoBean.getStatus() == 2) {
                break;
            }
        } while (sudGameInfoBean.getStatus() != 1);
        SudGameInfoBean sudGameInfoBean2 = (SudGameInfoBean) next;
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((jb5) y9eVar).w.getFloatLudoMini().N();
        String str = UiStateKt.toastDefault;
        if (sudGameInfoBean2 != null) {
            String gameMark = sudGameInfoBean2.getGameMark();
            if (gameMark == null) {
                gameMark = UiStateKt.toastDefault;
            }
            e9(gameMark, sudGameInfoBean2, false);
        }
        Bundle arguments = getArguments();
        if (arguments == null || (bundle2 = arguments.getBundle("ROOM_PARAMS")) == null) {
            string = null;
        } else {
            int i = RoomFrameLoopActivity.H;
            string = bundle2.getString("ACTION_OPEN_END");
        }
        int i2 = RoomFrameLoopActivity.H;
        if (Intrinsics.b(string, "ACTION_OPEN_SUD")) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null && (bundle = arguments2.getBundle("ROOM_PARAMS")) != null && (string2 = bundle.getString("ACTION_OPEN_GAME_MARK")) != null) {
                str = string2;
            }
            for (Object obj2 : list) {
                if (Intrinsics.b(((SudGameInfoBean) obj2).getGameMark(), str)) {
                    obj = obj2;
                    break;
                }
            }
            SudGameInfoBean sudGameInfoBean3 = (SudGameInfoBean) obj;
            DomiModularInfo enableGameConfigByMark = AppGlobalVariable.INSTANCE.getEnableGameConfigByMark(str);
            if (enableGameConfigByMark == null) {
                return;
            }
            if (sudGameInfoBean3 == null || sudGameInfoBean3.getStatus() != 2) {
                y4(sudGameInfoBean3, enableGameConfigByMark);
            } else {
                a9();
            }
        }
    }

    @Override // defpackage.vc9
    public final void L5() {
        jm3 dialogManager;
        if (AvRoomAudioVideoData.INSTANCE.getPlayingVideo() == null || (dialogManager = getDialogManager()) == null) {
            return;
        }
        dialogManager.m(getString(R.string.room_video_ban), true, new cc0(this, 11));
    }

    @Override // defpackage.vc9
    public final void M5(final boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        AvRoomAudioPkData avRoomAudioPkData = AvRoomAudioPkData.INSTANCE;
        if (jCurrentTimeMillis > avRoomAudioPkData.getQuizDestroyTime() || avRoomAudioPkData.getHasQuiz()) {
            VoicePkInfoBean voicePkInfoBean = avRoomAudioPkData.getVoicePkInfoBean();
            if (voicePkInfoBean != null) {
                int runningRecordId = voicePkInfoBean.getRunningRecordId();
                Bundle bundle = new Bundle();
                bundle.putInt("pkId", runningRecordId);
                bundle.putBoolean("isLeft", z);
                AudioRoomQuizRankListTabDialog audioRoomQuizRankListTabDialog = new AudioRoomQuizRankListTabDialog();
                audioRoomQuizRankListTabDialog.setArguments(bundle);
                showDialogFragment(audioRoomQuizRankListTabDialog);
                return;
            }
            return;
        }
        VoicePkInfoBean voicePkInfoBean2 = avRoomAudioPkData.getVoicePkInfoBean();
        if (voicePkInfoBean2 != null) {
            int runningRecordId2 = voicePkInfoBean2.getRunningRecordId();
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.p();
            }
            final AudioRoomDetailPresenter mvpPresenter = getMvpPresenter();
            od0 od0Var = mvpPresenter.k;
            HttpRequestCallBack<AudioRoomQuizConfigBean> httpRequestCallBack = new HttpRequestCallBack<AudioRoomQuizConfigBean>() { // from class: com.wooya.mobile.room.presenter.audio.AudioRoomDetailPresenter$fetchPkQuizConfig$1
                public final void onFailure(int i, String str) {
                    AudioRoomDetailPresenter audioRoomDetailPresenter = mvpPresenter;
                    n46 n46Var = (n46) audioRoomDetailPresenter.getMvpView();
                    if (n46Var != null) {
                        n46Var.dismissDialog();
                    }
                    n46 n46Var2 = (n46) audioRoomDetailPresenter.getMvpView();
                    if (n46Var2 != null) {
                        n46Var2.toast(str);
                    }
                }

                public final void onSuccess(String str, Object obj) {
                    AudioRoomQuizConfigBean audioRoomQuizConfigBean = (AudioRoomQuizConfigBean) obj;
                    audioRoomQuizConfigBean.getClass();
                    AudioRoomDetailPresenter audioRoomDetailPresenter = mvpPresenter;
                    n46 n46Var = (n46) audioRoomDetailPresenter.getMvpView();
                    if (n46Var != null) {
                        n46Var.dismissDialog();
                    }
                    n46 n46Var2 = (n46) audioRoomDetailPresenter.getMvpView();
                    if (n46Var2 != null) {
                        n46Var2.w0(audioRoomQuizConfigBean, z);
                    }
                }
            };
            Map defaultParams = od0Var.getDefaultParams();
            defaultParams.put("pkId", String.valueOf(runningRecordId2));
            od0Var.postRequest(UriProvider.roomPkPredictedConfig(), defaultParams, httpRequestCallBack);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final RoomNotifyTipLayout M7() {
        jb5 jb5Var = (jb5) this.i;
        if (jb5Var != null) {
            return jb5Var.t;
        }
        return null;
    }

    public final void M8() {
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 2;
        if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
            arrayList.add(new te1(getString(R.string.minimize_text), new cc0(this, i)));
            arrayList.add(new te1(getString(R.string.exit_the_room), new cc0(this, 3)));
        } else {
            int color = ((BaseMvpFragment) this).mContext.getColor(R.color.color_D8281F);
            int i2 = 6;
            if (getMvpPresenter().hasOfficialUserRole(6)) {
                arrayList.add(new te1(color, getString(R.string.warn_anchor), new ec0(this, roomInfoI, 0)));
            }
            if (getMvpPresenter().hasOfficialUserRole(5)) {
                arrayList.add(new te1(color, getString(R.string.kick_out_room), new ec0(this, roomInfoI, 1)));
            }
            int i3 = 4;
            if (getMvpPresenter().hasOfficialUserRole(4)) {
                arrayList.add(new te1(color, getString(R.string.user_block), new ec0(this, roomInfoI, i)));
            }
            arrayList.add(new te1(getString(R.string.dialog_user_info_report_text), new cc0(this, i3)));
            arrayList.add(new te1(getString(R.string.minimize_text), new cc0(this, i2)));
            arrayList.add(new te1(getString(R.string.exit_the_room), new cc0(this, 7)));
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.i(getString(R.string.cancel), arrayList);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final TextView N7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).B;
    }

    public final boolean N8() {
        String string;
        LudoGameConfigBean baseConf;
        SudGameInfoBean sudGameInfo = AvRoomDataManager.get().getSudGameInfo();
        if (!AvRoomDataManager.get().isMyInSudGame() || sudGameInfo == null) {
            return false;
        }
        int status = sudGameInfo.getStatus();
        String string2 = UiStateKt.toastDefault;
        if (status != 2 || ((baseConf = sudGameInfo.getBaseConf()) != null && baseConf.getFee() == 0)) {
            String gameMark = sudGameInfo.getGameMark();
            GameConfigBean.Companion companion = GameConfigBean.Companion;
            if (Intrinsics.b(gameMark, companion.getGAME_MARK_LUDO())) {
                string2 = getString(R.string.ludo);
            } else if (Intrinsics.b(gameMark, companion.getGAME_MARK_DOMINO())) {
                string2 = getString(R.string.sud_domino);
            }
            string = getString(R.string.sud_game_exit_room_tip2, new Object[]{string2});
        } else {
            String gameMark2 = sudGameInfo.getGameMark();
            GameConfigBean.Companion companion2 = GameConfigBean.Companion;
            if (Intrinsics.b(gameMark2, companion2.getGAME_MARK_LUDO())) {
                string2 = getString(R.string.ludo);
            } else if (Intrinsics.b(gameMark2, companion2.getGAME_MARK_DOMINO())) {
                string2 = getString(R.string.sud_domino);
            }
            string = getString(R.string.sud_game_exit_room_tip, new Object[]{string2});
        }
        string.getClass();
        s6a.c(sudGameInfo.getGameMark(), string, (String) null, new AudioRoomDetailsFragment$checkInSudGame$1(this, sudGameInfo, null), 28).show(getChildFragmentManager(), "LudoConfirmCancelViewDialog");
        return true;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ShareResultView O7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).z;
    }

    public final void O8() {
        QuickStartGameViewModel quickStartGameViewModel = this.y1;
        if (quickStartGameViewModel != null) {
            quickStartGameViewModel.destroyMG();
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((jb5) y9eVar).r.H(false);
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        ((jb5) y9eVar2).w.J(false);
        y9e y9eVar3 = this.i;
        y9eVar3.getClass();
        ((jb5) y9eVar3).w.L(true);
        y7().setShowCenterSendGet(false);
        y9e y9eVar4 = this.i;
        y9eVar4.getClass();
        CommonViewExtKt.visible(((jb5) y9eVar4).r.getMessageView().c.b, true);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final View P7() {
        return null;
    }

    public final void P8(int i, int i2, int i3, String str, String str2, boolean z) {
        SudGameInfoBean sudGameInfo = AvRoomDataManager.get().getSudGameInfo();
        boolean zIsAudioRoomLink = AvRoomDataManager.get().isAudioRoomLink();
        Integer numValueOf = sudGameInfo != null ? Integer.valueOf(sudGameInfo.getStatus()) : null;
        String gameMark = sudGameInfo != null ? sudGameInfo.getGameMark() : null;
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ic0 ic0Var = new ic0(i, i2, i3, str, str2, z, zIsAudioRoomLink, numValueOf, gameMark, ((jb5) y9eVar).r.K());
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!ic0Var.equals(this.d0) || jUptimeMillis - this.e0 >= 1000) {
            this.d0 = ic0Var;
            this.e0 = jUptimeMillis;
            if (sudGameInfo != null && sudGameInfo.getStatus() == 2) {
                y9e y9eVar2 = this.i;
                y9eVar2.getClass();
                if (((jb5) y9eVar2).r.K()) {
                    String gameMark2 = sudGameInfo.getGameMark();
                    GameConfigBean.Companion companion = GameConfigBean.Companion;
                    if (Intrinsics.b(gameMark2, companion.getGAME_MARK_LUDO())) {
                        y9e y9eVar3 = this.i;
                        y9eVar3.getClass();
                        com.tongdaxing.erban.libcommon.glide.a.v(((jb5) y9eVar3).n, R.mipmap.ic_sud_ludu_game_room_bg);
                    } else if (Intrinsics.b(gameMark2, companion.getGAME_MARK_DOMINO())) {
                        y9e y9eVar4 = this.i;
                        y9eVar4.getClass();
                        com.tongdaxing.erban.libcommon.glide.a.v(((jb5) y9eVar4).n, R.mipmap.ic_sud_domino_game_room_bg);
                    }
                    y9e y9eVar5 = this.i;
                    y9eVar5.getClass();
                    ((jb5) y9eVar5).E.g();
                    y9e y9eVar6 = this.i;
                    y9eVar6.getClass();
                    CommonViewExtKt.setGone(((jb5) y9eVar6).E);
                    y9e y9eVar7 = this.i;
                    y9eVar7.getClass();
                    a9b.e(((jb5) y9eVar7).A, (String) null, (SvgaLoading.SourceType) null, false, 14);
                    return;
                }
            }
            if ((i != 1 || i3 > 11 || z) && (i != 7 || i3 >= 18)) {
                y9e y9eVar8 = this.i;
                y9eVar8.getClass();
                CommonViewExtKt.visible(((jb5) y9eVar8).r.getMessageView().c.b, true);
            } else {
                y9e y9eVar9 = this.i;
                y9eVar9.getClass();
                ((jb5) y9eVar9).r.getMessageView().d(false);
                y9e y9eVar10 = this.i;
                y9eVar10.getClass();
                CommonViewExtKt.visible(((jb5) y9eVar10).r.getMessageView().c.b, false);
            }
            if (AvRoomDataManager.get().isAudioRoomLink()) {
                y9e y9eVar11 = this.i;
                y9eVar11.getClass();
                ((jb5) y9eVar11).E.g();
                y9e y9eVar12 = this.i;
                y9eVar12.getClass();
                CommonViewExtKt.setGone(((jb5) y9eVar12).E);
                y9e y9eVar13 = this.i;
                y9eVar13.getClass();
                a9b.e(((jb5) y9eVar13).A, (String) null, (SvgaLoading.SourceType) null, false, 14);
                y9e y9eVar14 = this.i;
                y9eVar14.getClass();
                com.tongdaxing.erban.libcommon.glide.a.v(((jb5) y9eVar14).n, R.mipmap.ic_audio_pk_room_bg);
                return;
            }
            if (i != 1) {
                List list = com.wooya.mobile.room.partymode.a.a;
                y9e y9eVar15 = this.i;
                y9eVar15.getClass();
                TopCropImageView topCropImageView = ((jb5) y9eVar15).n;
                y9e y9eVar16 = this.i;
                y9eVar16.getClass();
                SVGAImageView sVGAImageView = ((jb5) y9eVar16).A;
                y9e y9eVar17 = this.i;
                y9eVar17.getClass();
                com.wooya.mobile.room.partymode.a.f(topCropImageView, sVGAImageView, ((jb5) y9eVar17).E, i, i2);
                Unit unit = Unit.a;
            } else {
                boolean zIsEmpty = TextUtils.isEmpty(str2);
                y9e y9eVar18 = this.i;
                if (zIsEmpty) {
                    y9eVar18.getClass();
                    ((jb5) y9eVar18).E.g();
                    y9e y9eVar19 = this.i;
                    y9eVar19.getClass();
                    CommonViewExtKt.setGone(((jb5) y9eVar19).E);
                } else {
                    y9eVar18.getClass();
                    CommonViewExtKt.setVisible(((jb5) y9eVar18).E);
                    y9e y9eVar20 = this.i;
                    y9eVar20.getClass();
                    OnlineVapAnimView.c(((jb5) y9eVar20).E, str2);
                }
                y9e y9eVar21 = this.i;
                y9eVar21.getClass();
                a9b.e(((jb5) y9eVar21).A, (String) null, (SvgaLoading.SourceType) null, false, 14);
                y9e y9eVar22 = this.i;
                y9eVar22.getClass();
                CommonViewExtKt.setVisible(((jb5) y9eVar22).n);
                if (str == null || str.length() == 0) {
                    y9e y9eVar23 = this.i;
                    y9eVar23.getClass();
                    com.tongdaxing.erban.libcommon.glide.a.v(((jb5) y9eVar23).n, R.drawable.bg_room_audio_default);
                } else {
                    y9e y9eVar24 = this.i;
                    y9eVar24.getClass();
                    com.tongdaxing.erban.libcommon.glide.a.c(((jb5) y9eVar24).n, str, R.drawable.bg_room_audio_default);
                }
            }
            y9e y9eVar25 = this.i;
            y9eVar25.getClass();
            ((jb5) y9eVar25).c.O(i, i2);
        }
    }

    public final void Q8(SudGameInfoBean sudGameInfoBean, DomiModularInfo domiModularInfo) {
        sv8 gameViewLiveData;
        Long lA0;
        String skipUrl = domiModularInfo.getSkipUrl();
        long jLongValue = (skipUrl == null || (lA0 = StringsKt.a0(skipUrl)) == null) ? 1468180338417074177L : lA0.longValue();
        if (this.y1 == null) {
            this.y1 = new QuickStartGameViewModel();
            y9e y9eVar = this.i;
            y9eVar.getClass();
            ((jb5) y9eVar).r.getSudGameView().setListener(this);
            QuickStartGameViewModel quickStartGameViewModel = this.y1;
            if (quickStartGameViewModel != null && (gameViewLiveData = quickStartGameViewModel.getGameViewLiveData()) != null) {
                gameViewLiveData.e(getViewLifecycleOwner(), new qc0(0, new tb0(this, 4)));
            }
            QuickStartGameViewModel quickStartGameViewModel2 = this.y1;
            if (quickStartGameViewModel2 != null) {
                y9e y9eVar2 = this.i;
                y9eVar2.getClass();
                quickStartGameViewModel2.setGameListener(((jb5) y9eVar2).r);
            }
            y9e y9eVar3 = this.i;
            y9eVar3.getClass();
            ((jb5) y9eVar3).r.M(domiModularInfo.getGameMarkStr());
        } else {
            y9e y9eVar4 = this.i;
            y9eVar4.getClass();
            ((jb5) y9eVar4).r.M(domiModularInfo.getGameMarkStr());
        }
        QuickStartGameViewModel quickStartGameViewModel3 = this.y1;
        if (quickStartGameViewModel3 != null) {
            LudoGameConfigBean baseConf = sudGameInfoBean.getBaseConf();
            quickStartGameViewModel3.updateMode(baseConf != null ? baseConf.getGameMode() : 1);
        }
        QuickStartGameViewModel quickStartGameViewModel4 = this.y1;
        if (quickStartGameViewModel4 != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            fragmentActivityRequireActivity.getClass();
            quickStartGameViewModel4.switchGame(fragmentActivityRequireActivity, this.b, jLongValue);
        }
        QuickStartGameViewModel quickStartGameViewModel5 = this.y1;
        if (quickStartGameViewModel5 != null) {
            quickStartGameViewModel5.updateGameConfig(sudGameInfoBean.getRecordId(), domiModularInfo.getGameMarkStr());
        }
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI == null) {
            return;
        }
        P8(roomInfoI.getRoomMode(), roomInfoI.getSubMode(), roomInfoI.getMicNum(), roomInfoI.getBackPicUrl(), roomInfoI.getBackVggUrl(), AvRoomDataManager.get().isAudioRoomLink());
    }

    @Override // defpackage.vc9
    public final void R0() {
        c cVar = this.c0;
        if (cVar != null) {
            cVar.p();
        }
    }

    @Override // defpackage.vc9
    public final void R4() {
        ta7 ta7VarA = kotlin.a.a(LazyThreadSafetyMode.NONE, new sb0(this, 11));
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.g(getString(R.string.cancel), (List) ta7VarA.getValue());
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void S7() {
        ClientConfigure clientConfigure = DemoCache.readClientConfigure();
        if (clientConfigure == null || !clientConfigure.isRoomTasksSwitch()) {
            return;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        CommonViewExtKt.setVisible(((jb5) y9eVar).w.getBtRoomMission());
        boolean zIsRoomLevelUpTaskDotShow = DemoCache.isRoomLevelUpTaskDotShow();
        y9e y9eVar2 = this.i;
        if (zIsRoomLevelUpTaskDotShow) {
            y9eVar2.getClass();
            CommonViewExtKt.setGone(((jb5) y9eVar2).w.getIvRoomMissionDot());
        } else {
            y9eVar2.getClass();
            CommonViewExtKt.setVisible(((jb5) y9eVar2).w.getIvRoomMissionDot());
        }
    }

    public final void T8() {
        String string;
        SudGameInfoBean sudGameInfo = AvRoomDataManager.get().getSudGameInfo();
        if (sudGameInfo == null) {
            return;
        }
        String gameMark = sudGameInfo.getGameMark();
        GameConfigBean.Companion companion = GameConfigBean.Companion;
        if (Intrinsics.b(gameMark, companion.getGAME_MARK_DOMINO())) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.end_game_1760);
        }
        String gameMark2 = sudGameInfo.getGameMark();
        String gameMark3 = sudGameInfo.getGameMark();
        if (Intrinsics.b(gameMark3, companion.getGAME_MARK_LUDO())) {
            string = getString(R.string.ludo);
        } else {
            string = Intrinsics.b(gameMark3, companion.getGAME_MARK_DOMINO()) ? getString(R.string.sud_domino) : UiStateKt.toastDefault;
        }
        String string2 = getString(R.string.sud_game_close_tip, new Object[]{string});
        string2.getClass();
        s6a.c(gameMark2, string2, (String) null, new AudioRoomDetailsFragment$onSudGameCloseClick$1(sudGameInfo, this, null), 28).show(getChildFragmentManager(), "LudoConfirmCancelViewDialog");
    }

    @Override // defpackage.vc9
    public final void U() {
        showDialogFragment(new AudioRoomPkRuleDialog());
    }

    public final void U8(SudUserInfoBean sudUserInfoBean) {
        sudUserInfoBean.getClass();
        SudGameInfoBean sudGameInfo = AvRoomDataManager.get().getSudGameInfo();
        if (sudGameInfo == null) {
            return;
        }
        String gameMark = sudGameInfo.getGameMark();
        String string = getString(R.string.sud_ludo_user_more_kick_tip);
        string.getClass();
        s6a.c(gameMark, string, (String) null, new AudioRoomDetailsFragment$onSudGameUserToKickOut$1(this, sudGameInfo, sudUserInfoBean, null), 28).show(getChildFragmentManager(), "LudoConfirmCancelViewDialog");
    }

    @Override // defpackage.vc9
    public final void V() {
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_Throne_Mic_Seat_1820);
        getMvpPresenter().getClass();
        if (!BaseRoomDetailPresenter.q() && !getMvpPresenter().o()) {
            HonorThroneActionDialog honorThroneActionDialog = new HonorThroneActionDialog();
            honorThroneActionDialog.setArguments(ep.h(new Pair[]{new Pair("dialogType", 2)}));
            honorThroneActionDialog.show(getChildFragmentManager(), "HonorThroneActionDialog");
        } else {
            long j = this.b;
            HonorThroneActionDialog honorThroneActionDialog2 = new HonorThroneActionDialog();
            honorThroneActionDialog2.setArguments(ep.h(new Pair[]{new Pair("dialogType", 1), new Pair("roomId", Long.valueOf(j))}));
            honorThroneActionDialog2.show(getChildFragmentManager(), "HonorThroneActionDialog");
        }
    }

    public final void V8(SudUserInfoBean sudUserInfoBean) {
        sudUserInfoBean.getClass();
        SudGameInfoBean sudGameInfo = AvRoomDataManager.get().getSudGameInfo();
        if (sudGameInfo == null) {
            return;
        }
        if (sudUserInfoBean.getRobotLevel() > 0) {
            SingleToastUtil.showToast(R.string.sud_ludo_user_more_leader_error1);
            return;
        }
        if (Intrinsics.b(sudGameInfo.getGameMark(), GameConfigBean.Companion.getGAME_MARK_DOMINO())) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.transfer_captain_after_start_1760);
        }
        String gameMark = sudGameInfo.getGameMark();
        String string = getString(R.string.sud_ludo_user_more_leader_tip);
        string.getClass();
        s6a.c(gameMark, string, (String) null, new AudioRoomDetailsFragment$onSudGameUserToLeader$1(sudGameInfo, this, sudUserInfoBean, null), 28).show(getChildFragmentManager(), "LudoConfirmCancelViewDialog");
    }

    @Override // defpackage.n46
    public final void W2(int i, RoomRedPackRewardBean roomRedPackRewardBean) {
        String prizeUrl;
        String prizeName;
        int drawStatus = roomRedPackRewardBean.getDrawStatus();
        RoomRedPackRewardPrizeBean prize = roomRedPackRewardBean.getPrize();
        int daysOrCount = prize != null ? prize.getDaysOrCount() : 0;
        RoomRedPackRewardPrizeBean prize2 = roomRedPackRewardBean.getPrize();
        String str = UiStateKt.toastDefault;
        if (prize2 == null || (prizeUrl = prize2.getPrizeUrl()) == null) {
            prizeUrl = UiStateKt.toastDefault;
        }
        RoomRedPackRewardPrizeBean prize3 = roomRedPackRewardBean.getPrize();
        if (prize3 != null && (prizeName = prize3.getPrizeName()) != null) {
            str = prizeName;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("roomLevel", i);
        bundle.putInt("type", drawStatus);
        bundle.putInt("rewardNum", daysOrCount);
        bundle.putString("image", prizeUrl);
        bundle.putString("rewardName", str);
        RoomLevelUpResultDialog roomLevelUpResultDialog = new RoomLevelUpResultDialog();
        roomLevelUpResultDialog.setArguments(bundle);
        showDialogFragment(roomLevelUpResultDialog);
    }

    @Override // defpackage.n46
    public final void W3(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AvRoomDataManager.get().addRoomMicCpList(((RoomCpListInfoBean) it.next()).getCpInfo());
        }
        if (list.isEmpty()) {
            return;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((jb5) y9eVar).r.L();
    }

    @Override // defpackage.vc9
    public final void W4() {
        showDialogFragment(new AudioRoomPkContributeDialog());
    }

    public final void W8(String str) {
        if (AvRoomDataManager.get().isMyInSudGame() && this.g0 > 0 && !TextUtils.isEmpty(str)) {
            AppViewModel.Companion.get().updateRoomGamePlayTime(str, System.currentTimeMillis() - this.g0);
        }
        this.g0 = 0L;
    }

    @Override // defpackage.vc9
    public final void X0(int i) {
        getMvpPresenter().r(i, false);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment, defpackage.u66
    public final void X2(boolean z) {
        this.l = z;
        y9e y9eVar = this.i;
        if (y9eVar == null) {
            return;
        }
        b97 b97Var = ((jb5) y9eVar).r.i;
        if (z) {
            CommonViewExtKt.setGone(b97Var.g);
        } else {
            CommonViewExtKt.setVisible(b97Var.g);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030 A[RETURN] */
    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final boolean X7() {
        boolean zB;
        c cVar = this.c0;
        if (cVar != null) {
            wo8 wo8Var = cVar.j;
            if (wo8Var != null) {
                int i = wo8.s;
                wo8Var.a(true);
            } else {
                if (cVar.n == MovieFullscreenMode.INPUT) {
                    go8 go8Var = cVar.h;
                    if (go8Var != null) {
                        go8Var.l.invoke();
                    }
                    cVar.c();
                    cVar.a(MovieFullscreenAction.CLOSE_INPUT);
                } else {
                    zB = cVar.b(MovieFullscreenExitReason.BACK);
                }
                if (zB) {
                    return true;
                }
            }
            zB = true;
            if (zB) {
                return true;
            }
        }
        if (isResumed() && Q7().d()) {
            Q7().c();
            return true;
        }
        if (AvRoomDataManager.get().getCurrentRoomInfo() != null) {
            Y8();
            return true;
        }
        AvRoomDataManager.get().release();
        AvRoomDataManager.get().removeJoiningRoomId(this.b);
        finish();
        return true;
    }

    public final void X8() {
        AudioRoomPkPiazzaDialog audioRoomPkPiazzaDialogE = getChildFragmentManager().E("AudioRoomPkPiazzaDialog");
        AudioRoomPkPiazzaDialog audioRoomPkPiazzaDialog = audioRoomPkPiazzaDialogE instanceof AudioRoomPkPiazzaDialog ? audioRoomPkPiazzaDialogE : null;
        if (audioRoomPkPiazzaDialog == null || !audioRoomPkPiazzaDialog.isAdded()) {
            showDialogFragment(new AudioRoomPkPiazzaDialog());
            return;
        }
        List<DialogFragment> listF = audioRoomPkPiazzaDialog.getChildFragmentManager().c.f();
        listF.getClass();
        for (DialogFragment dialogFragment : listF) {
            if (dialogFragment instanceof DialogFragment) {
                dialogFragment.dismiss();
            }
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Y7(GiftReceiveInfo giftReceiveInfo) {
        iwa iwaVar = this.k1;
        if (iwaVar == null) {
            Intrinsics.h("_roomCpGiftBannerContainer");
            throw null;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        iwaVar.a(((jb5) y9eVar).K, giftReceiveInfo);
        o1b o1bVar = this.v1;
        if (o1bVar == null) {
            Intrinsics.h("_roomRelationGiftBannerContainer");
            throw null;
        }
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        o1bVar.a(((jb5) y9eVar2).Q, giftReceiveInfo);
        d9(giftReceiveInfo);
    }

    public final void Y8() {
        if (DemoCache.hasShowMiniBackgroundTip()) {
            AvRoomDataManager.get().setMinimize(true);
            finish();
            return;
        }
        final jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            String string = getString(R.string.minimize_text);
            String string2 = getString(R.string.background_service_tip);
            final cc0 cc0Var = new cc0(this, 8);
            if (!dialogManager.a()) {
                wt6.F("DialogManager", "showOkCancelDialog ActivityInvalid....", new long[]{900, 723});
                return;
            }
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
            AppCompatTextView appCompatTextViewFindViewById = window.findViewById(R.id.tv_title);
            appCompatTextViewFindViewById.setVisibility(StringUtils.isNotEmpty(string) ? 0 : 8);
            appCompatTextViewFindViewById.setText(string);
            window.findViewById(R.id.ivBg).setImageResource(dialogManager.e);
            window.findViewById(R.id.message).setText(string2);
            DrawableTextView drawableTextViewFindViewById = window.findViewById(R.id.btn_ok);
            drawableTextViewFindViewById.setText(R.string.ok);
            drawableTextViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: wl3
                public final void onClick(View view) {
                    dialogManager.c();
                    cc0Var.onOk();
                }
            });
            window.findViewById(R.id.btn_cancel).setVisibility(8);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void Z7(GiftReceiveInfo giftReceiveInfo) {
        iwa iwaVar = this.k1;
        if (iwaVar == null) {
            Intrinsics.h("_roomCpGiftBannerContainer");
            throw null;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        iwaVar.a(((jb5) y9eVar).K, giftReceiveInfo);
        o1b o1bVar = this.v1;
        if (o1bVar == null) {
            Intrinsics.h("_roomRelationGiftBannerContainer");
            throw null;
        }
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        o1bVar.a(((jb5) y9eVar2).Q, giftReceiveInfo);
        d9(giftReceiveInfo);
    }

    public final void Z8() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        CommonViewExtKt.setGone(((jb5) y9eVar).w.getIvRoomMissionDot());
        DemoCache.savaRoomLevelUpTaskDotShow();
        showDialogFragment(a6a.o(BaseUrl.ROOM_MISSON_URL + this.b, false, this.b, 0.5f, "2:3"));
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void a8(GiftReceiveInfo giftReceiveInfo) {
        iwa iwaVar = this.k1;
        if (iwaVar == null) {
            Intrinsics.h("_roomCpGiftBannerContainer");
            throw null;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        iwaVar.a(((jb5) y9eVar).K, giftReceiveInfo);
        o1b o1bVar = this.v1;
        if (o1bVar == null) {
            Intrinsics.h("_roomRelationGiftBannerContainer");
            throw null;
        }
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        o1bVar.a(((jb5) y9eVar2).Q, giftReceiveInfo);
    }

    public final void a9() {
        SudGameInfoBean sudGameInfo = AvRoomDataManager.get().getSudGameInfo();
        if (sudGameInfo == null) {
            return;
        }
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        String gameMark = sudGameInfo.getGameMark();
        if (gameMark == null) {
            gameMark = UiStateKt.toastDefault;
        }
        DomiModularInfo enableGameConfigByMark = appGlobalVariable.getEnableGameConfigByMark(gameMark);
        if (enableGameConfigByMark != null && sudGameInfo.getStatus() == 2) {
            b9(sudGameInfo.getRecordId(), sudGameInfo.getGameMark());
            Q8(sudGameInfo, enableGameConfigByMark);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final boolean b7() {
        c cVar = this.c0;
        return (cVar == null || !cVar.g.b) && super.b7();
    }

    public final void b9(long j, String str) {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((jb5) y9eVar).r.H(true);
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        ((jb5) y9eVar2).w.J(true);
        y9e y9eVar3 = this.i;
        y9eVar3.getClass();
        ((jb5) y9eVar3).w.L(false);
        y7().setShowCenterSendGet(true);
        y9e y9eVar4 = this.i;
        y9eVar4.getClass();
        RoomSudGameEnterBannerView floatLudoMini = ((jb5) y9eVar4).w.getFloatLudoMini();
        uee ueeVar = floatLudoMini.a;
        RoomMiniLudoGameFloatView roomMiniLudoGameFloatView = ueeVar.b;
        roomMiniLudoGameFloatView.animate().cancel();
        roomMiniLudoGameFloatView.J();
        CommonViewExtKt.setGone(roomMiniLudoGameFloatView);
        CommonViewExtKt.setGone(ueeVar.e);
        CommonViewExtKt.setGone(ueeVar.d);
        CommonViewExtKt.setGone(floatLudoMini);
        floatLudoMini.K();
        d3(false);
        y9e y9eVar5 = this.i;
        y9eVar5.getClass();
        CommonViewExtKt.visible(((jb5) y9eVar5).r.getMessageView().c.b, false);
        AudioRoomDetailPresenter mvpPresenter = getMvpPresenter();
        ((SudNetWorkDepository) mvpPresenter.e.getValue()).watch(this.b, str, j, new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter$upLoadSudGameWatch$1
            public final void onFailure(int i, String str2) {
            }

            public final void onSuccess(String str2, Object obj) {
            }
        });
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void c8(RoomInfo roomInfo, boolean z) {
        super.c8(roomInfo, z);
        if (this.g) {
            return;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        RoomPkMatchMiniView roomPkMatchMiniView = ((jb5) y9eVar).y;
        roomPkMatchMiniView.i = true;
        AppViewModel.Companion companion = AppViewModel.Companion;
        UIAudioRoomPkMatchStateBean uIAudioRoomPkMatchStateBean = (UIAudioRoomPkMatchStateBean) companion.get().getAudioRoomPkMatchState().d();
        if (uIAudioRoomPkMatchStateBean != null && AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
            roomPkMatchMiniView.I(uIAudioRoomPkMatchStateBean);
        }
        J7().f(roomInfo, AvRoomDataManager.get().getAudioPkInfo());
        this.g = true;
        fo2.c(IPlayerCore.class).setPlayMode(roomInfo.getRoomMode(), roomInfo.getSubMode());
        final AudioRoomDetailPresenter mvpPresenter = getMvpPresenter();
        long j = this.b;
        RoomInfo roomInfoI = mvpPresenter.i();
        if (roomInfoI != null && roomInfoI.getRoomMode() == 5) {
            com.wooya.mobile.room.model.a aVarL = mvpPresenter.l();
            HttpRequestCallBack<List<? extends RoomCpListInfoBean>> httpRequestCallBack = new HttpRequestCallBack<List<? extends RoomCpListInfoBean>>() { // from class: com.wooya.mobile.room.presenter.audio.AudioRoomDetailPresenter$getCpMicListInfo$1
                public final void onSuccess(String str, Object obj) {
                    n46 n46Var;
                    List list = (List) obj;
                    if (list == null || (n46Var = (n46) mvpPresenter.getMvpView()) == null) {
                        return;
                    }
                    n46Var.W3(list);
                }

                public final void onFailure(int i, String str) {
                }
            };
            Map defaultParams = aVarL.getDefaultParams();
            defaultParams.put("roomId", String.valueOf(j));
            aVarL.postRequest(UriProvider.roomModeCPMicQueue(), defaultParams, httpRequestCallBack);
        }
        VoicePkInfoBean audioPkInfo = AvRoomDataManager.get().getAudioPkInfo();
        if (audioPkInfo != null && audioPkInfo.getPkResult() == -1 && !z) {
            IMChatRoomMember roomUser = AvRoomDataManager.get().getRoomUser();
            IMChatRoomMember audioPkRoomUser = AvRoomDataManager.get().getAudioPkRoomUser();
            y9e y9eVar2 = this.i;
            y9eVar2.getClass();
            ((jb5) y9eVar2).u.h(false, roomUser, audioPkRoomUser);
            companion.get().cancelAudioRoomPkMatchState();
        }
        if (AvRoomAudioPkData.INSTANCE.isPk()) {
            AudioRoomDetailPresenter mvpPresenter2 = getMvpPresenter();
            long j2 = this.b;
            od0 od0Var = mvpPresenter2.k;
            AudioRoomDetailPresenter$fetchPkQuizInfo$1 audioRoomDetailPresenter$fetchPkQuizInfo$1 = new AudioRoomDetailPresenter$fetchPkQuizInfo$1(mvpPresenter2);
            Map defaultParams2 = od0Var.getDefaultParams();
            defaultParams2.put("roomId", String.valueOf(j2));
            od0Var.postRequest(UriProvider.roomPkPredictedInfo(), defaultParams2, audioRoomDetailPresenter$fetchPkQuizInfo$1);
        }
        DebugUtils debugUtils = DebugUtils.INSTANCE;
        debugUtils.endRecordTime(debugUtils.getTAG_ENTER_ROOM());
    }

    public final void c9(IMRoomLevelUpBean iMRoomLevelUpBean) {
        com.wooya.mobile.room.avroom.widget.msg.a aVar;
        int i = iMRoomLevelUpBean.roomLv;
        this.d = i;
        this.Y = iMRoomLevelUpBean.currentTriggerLv;
        jb5 jb5Var = (jb5) this.i;
        if (jb5Var != null) {
            jb5Var.r.R(i);
        }
        c cVar = this.c0;
        if (cVar != null) {
            int i2 = this.d;
            MovieFullscreenOverlayView movieFullscreenOverlayView = cVar.i;
            if (movieFullscreenOverlayView != null && (aVar = movieFullscreenOverlayView.j) != null) {
                aVar.f0(i2);
            }
        }
        if (iMRoomLevelUpBean.prizeMs > 0) {
            y9e y9eVar = this.i;
            y9eVar.getClass();
            AudioMicroView audioMicroView = ((jb5) y9eVar).r;
            long j = ((long) iMRoomLevelUpBean.prizeMs) / 1000;
            RoomCardMiniView roomCardMiniView = audioMicroView.i.m;
            ree reeVar = roomCardMiniView.d;
            a9b.e(reeVar.c, "roomLevel/room_level_redpack.svga", SvgaLoading.SourceType.ASSET, false, 12);
            CommonViewExtKt.setVisible(reeVar.c);
            CommonViewExtKt.setGone(reeVar.b);
            roomCardMiniView.a = System.currentTimeMillis();
            roomCardMiniView.b = j;
            DrawableTextView drawableTextView = reeVar.d;
            String string = roomCardMiniView.getResources().getString(R.string.count_down_second, new Object[]{String.valueOf(j)});
            string.getClass();
            drawableTextView.setText(d.p(string, " ", UiStateKt.toastDefault));
            CommonViewExtKt.setVisible(drawableTextView);
            p19 p19Var = roomCardMiniView.c;
            roomCardMiniView.removeCallbacks(p19Var);
            roomCardMiniView.postDelayed(p19Var, 1000L);
            gva gvaVar = this.x1;
            if (gvaVar == null) {
                Intrinsics.h("_roomRedPackContainer");
                throw null;
            }
            WeakReferenceDelegate weakReferenceDelegate = gvaVar.a;
            y9e y9eVar2 = this.i;
            y9eVar2.getClass();
            ViewStub viewStub = ((jb5) y9eVar2).v;
            int i3 = iMRoomLevelUpBean.prizeMs / 1000;
            kx6[] kx6VarArr = gva.c;
            if (((RoomCardRedPackView) weakReferenceDelegate.getValue(gvaVar, kx6VarArr[0])) == null) {
                View viewInflate = viewStub.inflate();
                RoomCardRedPackView roomCardRedPackView = viewInflate instanceof RoomCardRedPackView ? (RoomCardRedPackView) viewInflate : null;
                if (roomCardRedPackView != null) {
                    weakReferenceDelegate.setValue(gvaVar, kx6VarArr[0], roomCardRedPackView);
                    roomCardRedPackView.setClickCallback(gvaVar.b);
                }
            }
            RoomCardRedPackView roomCardRedPackView2 = (RoomCardRedPackView) weakReferenceDelegate.getValue(gvaVar, kx6VarArr[0]);
            if (roomCardRedPackView2 != null) {
                hva hvaVar = roomCardRedPackView2.k;
                if (i3 > 0) {
                    CommonViewExtKt.setVisible(roomCardRedPackView2);
                    roomCardRedPackView2.g = System.currentTimeMillis();
                    roomCardRedPackView2.f = i3;
                    roomCardRedPackView2.removeCallbacks(hvaVar);
                    roomCardRedPackView2.postDelayed(hvaVar, 10000 / ((long) RoomCardRedPackView.l));
                }
            }
        }
        p7().b = this.d;
        p7().c();
    }

    @Override // defpackage.mg8
    public final void d3(boolean z) {
        int I;
        int I2;
        y9e y9eVar = this.i;
        y9eVar.getClass();
        vc0 vc0Var = ((jb5) y9eVar).r.i.b.d;
        v9e v9eVar = vc0Var.a;
        if (!z) {
            ConstraintLayout constraintLayout = v9eVar.c;
            constraintLayout.measure(View.MeasureSpec.makeMeasureSpec(constraintLayout.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            CommonViewExtKt.animHeight(constraintLayout, constraintLayout.getMeasuredHeight(), new ha(vc0Var, 10));
            return;
        }
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        int micNum = roomInfo != null ? roomInfo.getMicNum() : 0;
        RoomInfo roomInfo2 = AvRoomDataManager.get().getRoomInfo();
        int roomMode = roomInfo2 != null ? roomInfo2.getRoomMode() : 0;
        int I3 = roomMode == 7 ? n10.I(vc0Var.getContext(), 303.0f) : n10.I(vc0Var.getContext(), 94.0f);
        if (roomMode != 7) {
            if (micNum > 21) {
                I2 = n10.I(vc0Var.getContext(), 87.0f) * 3;
            } else {
                I = n10.I(vc0Var.getContext(), 104.0f);
            }
            CommonViewExtKt.animHeight$default(v9eVar.c, I3 + I2, (Function0) null, 2, (Object) null);
        }
        I = n10.I(vc0Var.getContext(), 87.0f);
        I2 = I * 2;
        CommonViewExtKt.animHeight$default(v9eVar.c, I3 + I2, (Function0) null, 2, (Object) null);
    }

    @Override // defpackage.vc9
    public final void d6() {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.m(getString(R.string.room_video_ban_room), true, new cc0(this, 10));
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void d7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        a9b.e(((jb5) y9eVar).c.f.e, "roomGift/ic_room_gift.svga", SvgaLoading.SourceType.ASSET, false, 12);
    }

    public final void d9(GiftReceiveInfo giftReceiveInfo) {
        GiftInfo giftInfo = giftReceiveInfo.getGiftInfo();
        if (giftInfo == null || giftInfo.getGiftType() != 18) {
            return;
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        View viewX = ((jb5) y9eVar).r.x(giftReceiveInfo.getUid());
        List<Long> targetUids = giftReceiveInfo.getTargetUids();
        if (targetUids == null || targetUids.isEmpty()) {
            y9e y9eVar2 = this.i;
            y9eVar2.getClass();
            View viewX2 = ((jb5) y9eVar2).r.x(giftReceiveInfo.getTargetUid());
            if (viewX2 != null) {
                y9e y9eVar3 = this.i;
                y9eVar3.getClass();
                ((jb5) y9eVar3).b.b(giftReceiveInfo.getGiftInfo(), viewX, viewX2);
                return;
            }
            return;
        }
        List<Long> targetUids2 = giftReceiveInfo.getTargetUids();
        if (targetUids2 != null) {
            for (Long l : targetUids2) {
                y9e y9eVar4 = this.i;
                y9eVar4.getClass();
                AudioMicroView audioMicroView = ((jb5) y9eVar4).r;
                l.getClass();
                View viewX3 = audioMicroView.x(l.longValue());
                if (viewX3 != null) {
                    y9e y9eVar5 = this.i;
                    y9eVar5.getClass();
                    ((jb5) y9eVar5).b.b(giftReceiveInfo.getGiftInfo(), viewX, viewX3);
                }
            }
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void e7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        AudioMicroView audioMicroView = ((jb5) y9eVar).r;
        audioMicroView.d = true;
        audioMicroView.A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void e8(RoomInfo roomInfo) {
        VoicePkInfoBean voicePkInfoBean;
        super.e8(roomInfo);
        AvRoomAudioPkData avRoomAudioPkData = AvRoomAudioPkData.INSTANCE;
        if (avRoomAudioPkData.isPk()) {
            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
            if (currentRoomInfo != null && (voicePkInfoBean = avRoomAudioPkData.getVoicePkInfoBean()) != null) {
                y9e y9eVar = this.i;
                y9eVar.getClass();
                ((jb5) y9eVar).r.I(currentRoomInfo, voicePkInfoBean, false);
            }
        } else {
            y9e y9eVar2 = this.i;
            y9eVar2.getClass();
            ((jb5) y9eVar2).r.w();
        }
        RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo2 != null) {
            j8(currentRoomInfo2);
        }
        SudGameInfoBean sudGameInfo = AvRoomDataManager.get().getSudGameInfo();
        if (sudGameInfo != null && (sudGameInfo.getStatus() == 2 || sudGameInfo.getStatus() == 1)) {
            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
            String gameMark = sudGameInfo.getGameMark();
            if (gameMark == null) {
                gameMark = UiStateKt.toastDefault;
            }
            final DomiModularInfo enableGameConfigByMark = appGlobalVariable.getEnableGameConfigByMark(gameMark);
            if (enableGameConfigByMark != null) {
                final AudioRoomDetailPresenter mvpPresenter = getMvpPresenter();
                long j = this.b;
                final String gameMark2 = sudGameInfo.getGameMark();
                mvpPresenter.getClass();
                mvpPresenter.m.getSudGameInfo(j, y42.d(new String[]{gameMark2}), new HttpRequestCallBack<List<? extends SudGameInfoBean>>() { // from class: com.wooya.mobile.room.presenter.audio.AudioRoomDetailPresenter$getUpdateSudGameInfo$1
                    public final void onFailure(int i, String str) {
                        n46 n46Var = (n46) mvpPresenter.getMvpView();
                        if (n46Var != null) {
                            n46Var.toast(str);
                        }
                    }

                    public final void onFinish() {
                        n46 n46Var = (n46) mvpPresenter.getMvpView();
                        if (n46Var != null) {
                            n46Var.dismissDialog();
                        }
                    }

                    public final void onSuccess(String str, Object obj) {
                        List list = (List) obj;
                        SudGameInfoBean sudGameInfoBean = null;
                        Object obj2 = null;
                        if (list != null) {
                            for (Object obj3 : list) {
                                if (Intrinsics.b(((SudGameInfoBean) obj3).getGameMark(), gameMark2)) {
                                    obj2 = obj3;
                                    break;
                                }
                            }
                            sudGameInfoBean = (SudGameInfoBean) obj2;
                        }
                        AvRoomDataManager.get().setSudGameInfo(sudGameInfoBean);
                        n46 n46Var = (n46) mvpPresenter.getMvpView();
                        if (n46Var != null) {
                            n46Var.z2(sudGameInfoBean, enableGameConfigByMark);
                        }
                    }
                });
            }
        }
        RoomInfo roomInfoI = getMvpPresenter().i();
        Integer numValueOf = roomInfoI != null ? Integer.valueOf(roomInfoI.getRoomMode()) : null;
        if (numValueOf != null && numValueOf.intValue() == 7) {
            getMvpPresenter().A(this.b);
        }
    }

    public final void e9(String str, SudGameInfoBean sudGameInfoBean, boolean z) {
        AvRoomDataManager.get().setSudGameInfo(sudGameInfoBean);
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((jb5) y9eVar).w.getFloatLudoMini().M(sudGameInfoBean);
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        ((jb5) y9eVar2).r.T(sudGameInfoBean);
        if (z) {
            b9(sudGameInfoBean.getRecordId(), sudGameInfoBean.getGameMark());
        } else {
            y9e y9eVar3 = this.i;
            y9eVar3.getClass();
            if (!((jb5) y9eVar3).r.K()) {
                y9e y9eVar4 = this.i;
                y9eVar4.getClass();
                ((jb5) y9eVar4).w.getFloatLudoMini().J(sudGameInfoBean.getRecordId());
            }
        }
        if (sudGameInfoBean.getStatus() != 2) {
            W8(str);
            this.g0 = 0L;
            O8();
            return;
        }
        y9e y9eVar5 = this.i;
        y9eVar5.getClass();
        if (((jb5) y9eVar5).r.K()) {
            this.g0 = System.currentTimeMillis();
            DomiModularInfo enableGameConfigByMark = AppGlobalVariable.INSTANCE.getEnableGameConfigByMark(str);
            if (enableGameConfigByMark == null) {
                return;
            }
            Q8(sudGameInfoBean, enableGameConfigByMark);
        }
    }

    /* JADX WARN: Code duplicated, block: B:295:0x0783  */
    /* JADX WARN: Code duplicated, block: B:297:0x078b  */
    /* JADX WARN: Code duplicated, block: B:298:0x078d  */
    /* JADX WARN: Code duplicated, block: B:335:0x085b  */
    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void f8(RoomEvent roomEvent) {
        VoicePkInfoBean voicePkInfoBean;
        InvitePkUserInfo invitePkUserInfo;
        Long lA0;
        UserInfo cacheLoginUserInfo;
        RoomMicStyleBean micStyle;
        RoomMicStyleBean micStyle2;
        SudUserInfoBean sudUserInfoBean;
        List<SudUserInfoBean> userList;
        Object next;
        SudUserInfoBean sudUserInfoBean2;
        boolean z;
        Object next2;
        int i;
        boolean z2;
        List<SudUserInfoBean> userList2;
        Object next3;
        String string;
        List<SudUserInfoBean> userList3;
        Object next4;
        SudUserInfoBean sudUserInfoBean3;
        Object next5;
        SudUserInfoBean sudUserInfoBean4;
        Object next6;
        boolean z3;
        ImAudioPkSenderBean imAudioPkSenderBean;
        ImAudioPkSenderBean imAudioPkSenderBean2;
        IMChatRoomMember audioPkRoomUser;
        String nick;
        VoicePkInfoBean audioPkInfo;
        InvitePkUserInfo invitePkUserInfo2;
        InvitePkUserInfo invitePkUserInfo3;
        DomiModularInfo enableGameConfigByMark;
        SudGameInfoBean sudGameInfo;
        SudUserInfoBean sudUserInfoBean5;
        Object obj;
        super.f8(roomEvent);
        if (roomEvent == null || getMvpPresenter() == null) {
            return;
        }
        int event = roomEvent.getEvent();
        if (event == 2) {
            if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
                getMvpPresenter().h("KICK_OUT_ROOM");
                toast(roomEvent.getReason_no() + ":" + roomEvent.getReason_msg());
                return;
            }
            if (roomEvent.getReason_no() == 5) {
                int i2 = RoomFinishedActivity.c;
                Context context = ((BaseMvpFragment) this).mContext;
                context.getClass();
                gw6.Y(context, this.L, this.M);
            }
            if (!TextUtils.isEmpty(roomEvent.getReason_msg())) {
                toast(roomEvent.getReason_no() + ":" + roomEvent.getReason_msg());
            }
            finish();
            return;
        }
        if (event != 6) {
            if (event == 136) {
                AppViewModel.Companion.get().cancelAudioRoomPkMatchState();
                IMChatRoomMember roomUser = AvRoomDataManager.get().getRoomUser();
                IMChatRoomMember audioPkRoomUser2 = AvRoomDataManager.get().getAudioPkRoomUser();
                y9e y9eVar = this.i;
                y9eVar.getClass();
                ((jb5) y9eVar).u.h(true, roomUser, audioPkRoomUser2);
                RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                if (currentRoomInfo != null && (voicePkInfoBean = AvRoomAudioPkData.INSTANCE.getVoicePkInfoBean()) != null) {
                    y9e y9eVar2 = this.i;
                    y9eVar2.getClass();
                    ((jb5) y9eVar2).r.I(currentRoomInfo, voicePkInfoBean, true);
                    AudioRoomDetailPresenter mvpPresenter = getMvpPresenter();
                    long j = this.b;
                    od0 od0Var = mvpPresenter.k;
                    AudioRoomDetailPresenter$fetchPkQuizInfo$1 audioRoomDetailPresenter$fetchPkQuizInfo$1 = new AudioRoomDetailPresenter$fetchPkQuizInfo$1(mvpPresenter);
                    Map defaultParams = od0Var.getDefaultParams();
                    defaultParams.put("roomId", String.valueOf(j));
                    od0Var.postRequest(UriProvider.roomPkPredictedInfo(), defaultParams, audioRoomDetailPresenter$fetchPkQuizInfo$1);
                }
                RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
                if (currentRoomInfo2 != null) {
                    j8(currentRoomInfo2);
                    Unit unit = Unit.a;
                    return;
                }
                return;
            }
            if (event == 137) {
                RoomInfo currentRoomInfo3 = AvRoomDataManager.get().getCurrentRoomInfo();
                if (currentRoomInfo3 != null) {
                    j8(currentRoomInfo3);
                    Unit unit2 = Unit.a;
                }
                if (AvRoomDataManager.get().isRoomOwner() && (invitePkUserInfo = roomEvent.getInvitePkUserInfo()) != null) { // [ROLE: Host / Master / Slave]
                    UserInfo cacheLoginUserInfo2 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                    if (cacheLoginUserInfo2 == null || cacheLoginUserInfo2.uid != invitePkUserInfo.getUid()) {
                        String string2 = getString(R.string.room_audio_pk_user_close, new Object[]{invitePkUserInfo.getNick()});
                        AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog2 = new AudioRoomPkOkCancelDialog2();
                        audioRoomPkOkCancelDialog2.g = null;
                        audioRoomPkOkCancelDialog2.f = null;
                        Bundle bundle = new Bundle();
                        bundle.putString("title", string2);
                        bundle.putString("tip", (String) null);
                        audioRoomPkOkCancelDialog2.setArguments(bundle);
                        showDialogFragment(audioRoomPkOkCancelDialog2);
                    }
                    Unit unit3 = Unit.a;
                    return;
                }
                return;
            }
            if (event != 6) {
                if (event == 9) {
                    AudioRoomDetailPresenter mvpPresenter2 = getMvpPresenter();
                    String account = roomEvent.getAccount();
                    account.getClass();
                    mvpPresenter2.z(account, roomEvent.getSwitchMicroPosState());
                    AudioRoomDetailPresenter mvpPresenter3 = getMvpPresenter();
                    String account2 = roomEvent.getAccount();
                    account2.getClass();
                    long j2 = this.b;
                    mvpPresenter3.getClass();
                    RoomInfo roomInfoI = mvpPresenter3.i();
                    if (roomInfoI != null && mvpPresenter3.isMyself(account2) && roomInfoI.getRoomMode() == 5 && (lA0 = StringsKt.a0(account2)) != null) {
                        int micPosition = AvRoomDataManager.get().getMicPosition(lA0.longValue());
                        com.wooya.mobile.room.model.a aVarL = mvpPresenter3.l();
                        HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.presenter.audio.AudioRoomDetailPresenter$cpRoomModeNotify$1
                            public final void onFailure(int i3, String str) {
                            }

                            public final void onSuccess(String str, Object obj2) {
                            }
                        };
                        Map defaultParams2 = aVarL.getDefaultParams();
                        defaultParams2.put("position", gs7.j(j2, defaultParams2, "roomId", micPosition));
                        aVarL.postRequest(UriProvider.roomModeCpUpMic(), defaultParams2, httpRequestCallBack);
                        return;
                    }
                    return;
                }
                if (event == 64) {
                    EasyAlertDialogHelper.showOneButtonDiolag(((BaseMvpFragment) this).mContext, (CharSequence) null, roomEvent.getReason_msg(), getString(R.string.confirm), false, new View.OnClickListener() { // from class: dc0
                        public final void onClick(View view) {
                            int i3 = AudioRoomDetailsFragment.C1;
                            this.a.getMvpPresenter().h("CODE_BROADCASTER_BAN");
                        }
                    });
                    return;
                }
                if (event == 73) {
                    J7();
                    roomEvent.getPublicChatSwitch();
                    return;
                }
                if (event == 112) {
                    gq2 gq2Var = this.a1;
                    if (gq2Var == null) {
                        Intrinsics.h("_coupleContainer");
                        throw null;
                    }
                    y9e y9eVar3 = this.i;
                    y9eVar3.getClass();
                    ViewStub viewStub = ((jb5) y9eVar3).J;
                    WeakReferenceDelegate weakReferenceDelegate = gq2Var.a;
                    if (AvRoomDataManager.get().isStartPlayFull()) {
                        kx6[] kx6VarArr = gq2.b;
                        if (((CoupleBannerView) weakReferenceDelegate.getValue(gq2Var, kx6VarArr[0])) == null) {
                            CoupleBannerView coupleBannerViewInflate = viewStub.inflate();
                            CoupleBannerView coupleBannerView = coupleBannerViewInflate instanceof CoupleBannerView ? coupleBannerViewInflate : null;
                            if (coupleBannerView != null) {
                                weakReferenceDelegate.setValue(gq2Var, kx6VarArr[0], coupleBannerView);
                            }
                        }
                        CoupleBannerView coupleBannerView2 = (CoupleBannerView) weakReferenceDelegate.getValue(gq2Var, kx6VarArr[0]);
                        if (coupleBannerView2 != null) {
                            coupleBannerView2.I(roomEvent);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (event == 127) {
                    IMRoomLevelUpBean imRoomLevelUpBean = roomEvent.getImRoomLevelUpBean();
                    if (imRoomLevelUpBean != null) {
                        if (getResources().getConfiguration().orientation != 2) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("currentTriggerLv", imRoomLevelUpBean.currentTriggerLv);
                            bundle2.putParcelable("roomOwner", imRoomLevelUpBean.roomOwner);
                            ArrayList arrayList = imRoomLevelUpBean.sendList;
                            bundle2.putParcelableArrayList("sendList", arrayList instanceof ArrayList ? arrayList : null);
                            ArrayList arrayList2 = imRoomLevelUpBean.receiveList;
                            bundle2.putParcelableArrayList("receiveList", arrayList2 instanceof ArrayList ? arrayList2 : null);
                            RoomLevelUpCardDialog roomLevelUpCardDialog = new RoomLevelUpCardDialog();
                            roomLevelUpCardDialog.setArguments(bundle2);
                            showDialogFragment(roomLevelUpCardDialog);
                        }
                        c9(imRoomLevelUpBean);
                        List<Long> list = imRoomLevelUpBean.getBadgeUids;
                        if (list != null) {
                            IUserCore iUserCoreC = fo2.c(IUserCore.class);
                            if (list.contains(Long.valueOf((iUserCoreC == null || (cacheLoginUserInfo = iUserCoreC.getCacheLoginUserInfo()) == null) ? 0L : cacheLoginUserInfo.uid))) {
                                getMvpPresenter().m(this.b, true);
                            }
                        }
                        Unit unit4 = Unit.a;
                        return;
                    }
                    return;
                }
                if (event == 129) {
                    ImRoomMicBgChangeBean imRoomMicBgChangeBean = roomEvent.getImRoomMicBgChangeBean();
                    if (imRoomMicBgChangeBean != null && !imRoomMicBgChangeBean.getCancleUsing()) {
                        ImRoomMicBgChangeBean imRoomMicBgChangeBean2 = roomEvent.getImRoomMicBgChangeBean();
                        if ((imRoomMicBgChangeBean2 != null ? imRoomMicBgChangeBean2.getMicStyle() : null) != null) {
                            com.wooya.mobile.room.avroom.widget.micro.a aVarJ7 = J7();
                            ImRoomMicBgChangeBean imRoomMicBgChangeBean3 = roomEvent.getImRoomMicBgChangeBean();
                            String pic = (imRoomMicBgChangeBean3 == null || (micStyle2 = imRoomMicBgChangeBean3.getMicStyle()) == null) ? null : micStyle2.getPic();
                            ImRoomMicBgChangeBean imRoomMicBgChangeBean4 = roomEvent.getImRoomMicBgChangeBean();
                            aVarJ7.i(pic, (imRoomMicBgChangeBean4 == null || (micStyle = imRoomMicBgChangeBean4.getMicStyle()) == null) ? null : micStyle.getLockPic());
                            return;
                        }
                    }
                    J7().i(null, null);
                    return;
                }
                if (event == 149) {
                    String string3 = getString(R.string.room_audio_pk_down_mic);
                    AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog3 = new AudioRoomPkOkCancelDialog2();
                    audioRoomPkOkCancelDialog3.g = null;
                    audioRoomPkOkCancelDialog3.f = null;
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("title", string3);
                    bundle3.putString("tip", (String) null);
                    audioRoomPkOkCancelDialog3.setArguments(bundle3);
                    a0 childFragmentManager = getChildFragmentManager();
                    childFragmentManager.getClass();
                    audioRoomPkOkCancelDialog3.show(childFragmentManager, "AudioRoomPkOkCancelDialog");
                    return;
                }
                String str = UiStateKt.toastDefault;
                if (event == 178) {
                    Object extData = roomEvent.getExtData();
                    SudGameInfoBean sudGameInfoBean = extData instanceof SudGameInfoBean ? (SudGameInfoBean) extData : null;
                    if (sudGameInfoBean == null || AppGlobalVariable.INSTANCE.getEnableGameConfigByMark(sudGameInfoBean.getGameMark()) == null) {
                        return;
                    }
                    int status = sudGameInfoBean.getStatus();
                    if (status == 3) {
                        long currentUid = fo2.c(IAuthCore.class).getCurrentUid();
                        SudGameResultBean result = sudGameInfoBean.getResult();
                        if (result != null) {
                            List<SudUserInfoBean> userList4 = result.getUserList();
                            if (userList4 != null) {
                                Iterator it = userList4.iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it.next();
                                } while (((SudUserInfoBean) next2).getUid() != currentUid);
                                sudUserInfoBean2 = (SudUserInfoBean) next2;
                            } else {
                                sudUserInfoBean2 = null;
                            }
                            if (sudUserInfoBean2 == null) {
                                y9e y9eVar4 = this.i;
                                y9eVar4.getClass();
                                if (((jb5) y9eVar4).r.K()) {
                                    if (currentUid == sudGameInfoBean.getLeaderUid()) { // [ROLE: Self vs Other]
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    long j3 = this.b;
                                    String gameMark = sudGameInfoBean.getGameMark();
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putParcelable("result", result);
                                    bundle4.putParcelable("gameInfo", sudGameInfoBean);
                                    bundle4.putBoolean("isLeader", z);
                                    bundle4.putBoolean("onlyShowResult", false);
                                    bundle4.putString("gameMark", gameMark);
                                    bundle4.putLong("roomId", j3);
                                    LudoResultViewDialog ludoResultViewDialog = new LudoResultViewDialog();
                                    ludoResultViewDialog.setArguments(bundle4);
                                    ludoResultViewDialog.show(getChildFragmentManager(), "LudoResultViewDialog");
                                }
                            } else {
                                if (currentUid == sudGameInfoBean.getLeaderUid()) { // [ROLE: Self vs Other]
                                    z = true;
                                } else {
                                    z = false;
                                }
                                long j4 = this.b;
                                String gameMark2 = sudGameInfoBean.getGameMark();
                                Bundle bundle5 = new Bundle();
                                bundle5.putParcelable("result", result);
                                bundle5.putParcelable("gameInfo", sudGameInfoBean);
                                bundle5.putBoolean("isLeader", z);
                                bundle5.putBoolean("onlyShowResult", false);
                                bundle5.putString("gameMark", gameMark2);
                                bundle5.putLong("roomId", j4);
                                LudoResultViewDialog ludoResultViewDialog2 = new LudoResultViewDialog();
                                ludoResultViewDialog2.setArguments(bundle5);
                                ludoResultViewDialog2.show(getChildFragmentManager(), "LudoResultViewDialog");
                            }
                            Unit unit5 = Unit.a;
                        }
                        SudGameResultBean result2 = sudGameInfoBean.getResult();
                        if (result2 == null || (userList = result2.getUserList()) == null) {
                            sudUserInfoBean = null;
                        } else {
                            Iterator it2 = userList.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (((SudUserInfoBean) next).getUid() != currentUid);
                            sudUserInfoBean = (SudUserInfoBean) next;
                        }
                        if (sudUserInfoBean != null && this.g0 > 0) {
                            AppViewModel.Companion.get().updateRoomGamePlayTime(String.valueOf(sudGameInfoBean.getGameMark()), System.currentTimeMillis() - this.g0);
                            this.g0 = 0L;
                        }
                    } else if (status == 4 || status == 5) {
                        List<SudUserInfoBean> userList5 = sudGameInfoBean.getUserList();
                        if (userList5 != null) {
                            Iterator it3 = userList5.iterator();
                            do {
                                if (!it3.hasNext()) {
                                    next6 = null;
                                    break;
                                }
                                next6 = it3.next();
                            } while (((SudUserInfoBean) next6).getUid() != getMvpPresenter().getCurrentUserId());
                            sudUserInfoBean4 = (SudUserInfoBean) next6;
                        } else {
                            sudUserInfoBean4 = null;
                        }
                        if (sudUserInfoBean4 != null) {
                            int command = sudGameInfoBean.getCommand();
                            if (command == 2) {
                                String gameMark3 = sudGameInfoBean.getGameMark();
                                String string4 = getString(R.string.sud_game_close_outtime);
                                string4.getClass();
                                jkf.i(gameMark3, string4).show(getChildFragmentManager(), "LudoConfirmTipViewDialog");
                            } else if (command == 3) {
                                String gameMark4 = sudGameInfoBean.getGameMark();
                                String string5 = getString(R.string.sud_game_close_ban);
                                string5.getClass();
                                jkf.i(gameMark4, string5).show(getChildFragmentManager(), "LudoConfirmTipViewDialog");
                            }
                            if (this.g0 > 0) {
                                AppViewModel.Companion.get().updateRoomGamePlayTime(String.valueOf(sudGameInfoBean.getGameMark()), System.currentTimeMillis() - this.g0);
                                this.g0 = 0L;
                            }
                        }
                    }
                    if (sudGameInfoBean.getStatus() != 2) {
                        i = 1;
                    } else {
                        List<SudUserInfoBean> userList6 = sudGameInfoBean.getUserList();
                        if (userList6 != null) {
                            Iterator it4 = userList6.iterator();
                            do {
                                if (!it4.hasNext()) {
                                    next5 = null;
                                    break;
                                }
                                next5 = it4.next();
                            } while (((SudUserInfoBean) next5).getUid() != fo2.c(IAuthCore.class).getCurrentUid());
                            sudUserInfoBean3 = (SudUserInfoBean) next5;
                        } else {
                            sudUserInfoBean3 = null;
                        }
                        if (sudUserInfoBean3 != null) {
                            i = 1;
                            z2 = sudGameInfoBean.getCommand() == 1;
                        } else {
                            i = 1;
                        }
                    }
                    if (sudGameInfoBean.getStatus() == 2 && sudGameInfoBean.getCommand() == i && (userList3 = sudGameInfoBean.getUserList()) != null) {
                        Iterator it5 = userList3.iterator();
                        do {
                            if (!it5.hasNext()) {
                                next4 = null;
                                break;
                            }
                            next4 = it5.next();
                        } while (((SudUserInfoBean) next4).getUid() != getMvpPresenter().getCurrentUserId());
                        if (((SudUserInfoBean) next4) != null) {
                            SVGAImageView sVGAImageView = this.f0;
                            if (sVGAImageView == null) {
                                Context contextRequireContext = requireContext();
                                contextRequireContext.getClass();
                                sVGAImageView = new SVGAImageView(contextRequireContext, (AttributeSet) null, 6, 0);
                                sVGAImageView.setLoops(1);
                                sVGAImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                sVGAImageView.setCallback(new rc0(this));
                                y9e y9eVar5 = this.i;
                                y9eVar5.getClass();
                                ((jb5) y9eVar5).a.addView(sVGAImageView, -1, -1);
                                this.f0 = sVGAImageView;
                            }
                            SVGAImageView sVGAImageView2 = sVGAImageView;
                            int size = userList3.size();
                            AppGlobalVariableKt.loadBindingsByOnlineId$default(sVGAImageView2, size != 2 ? size != 3 ? R.string.sud_game_start_player4 : R.string.sud_game_start_player3 : R.string.sud_game_start_player2, (Function0) null, new AudioRoomDetailsFragment$showSudLudoStartAnim$3(userList3, this, null), 2, (Object) null);
                        }
                    }
                    String gameMark5 = sudGameInfoBean.getGameMark();
                    if (gameMark5 == null) {
                        gameMark5 = UiStateKt.toastDefault;
                    }
                    e9(gameMark5, sudGameInfoBean, z2);
                    SudUserInfoBean kickUser = sudGameInfoBean.getKickUser();
                    if (kickUser != null && kickUser.getUid() == getMvpPresenter().getCurrentUserId() && (userList2 = sudGameInfoBean.getUserList()) != null) { // [ROLE: Self vs Other]
                        Iterator it6 = userList2.iterator();
                        do {
                            if (!it6.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it6.next();
                        } while (((SudUserInfoBean) next3).getUid() != sudGameInfoBean.getLeaderUid());
                        SudUserInfoBean sudUserInfoBean6 = (SudUserInfoBean) next3;
                        if (sudUserInfoBean6 != null) {
                            LudoGameConfigBean baseConf = sudGameInfoBean.getBaseConf();
                            if (baseConf == null || baseConf.getFee() != 0) {
                                String nick2 = sudUserInfoBean6.getNick();
                                String strValueOf = String.valueOf(sudUserInfoBean6.getErbanNo());
                                LudoGameConfigBean baseConf2 = sudGameInfoBean.getBaseConf();
                                string = getString(R.string.sud_game_t_tip1, new Object[]{nick2, strValueOf, String.valueOf(baseConf2 != null ? Integer.valueOf(baseConf2.getFee()) : null)});
                            } else {
                                string = getString(R.string.sud_game_t_tip2, new Object[]{sudUserInfoBean6.getNick(), String.valueOf(sudUserInfoBean6.getErbanNo())});
                            }
                            string.getClass();
                            jkf.i(sudGameInfoBean.getGameMark(), string).show(getChildFragmentManager(), "LudoConfirmTipViewDialog");
                            try {
                                LudoPlayerLobbyDialog ludoPlayerLobbyDialogE = getChildFragmentManager().E("LudoPlayerLobbyDialog");
                                LudoPlayerLobbyDialog ludoPlayerLobbyDialog = ludoPlayerLobbyDialogE instanceof LudoPlayerLobbyDialog ? ludoPlayerLobbyDialogE : null;
                                if (ludoPlayerLobbyDialog != null) {
                                    ludoPlayerLobbyDialog.dismiss();
                                    Unit unit6 = Unit.a;
                                }
                            } catch (Exception unused) {
                                Unit unit7 = Unit.a;
                            }
                        }
                    }
                    Unit unit8 = Unit.a;
                    return;
                }
                if (event == 189) {
                    Object extData2 = roomEvent.getExtData();
                    IMChatRoomMember iMChatRoomMember = extData2 instanceof IMChatRoomMember ? (IMChatRoomMember) extData2 : null;
                    if (iMChatRoomMember != null) {
                        jb5 jb5Var = (jb5) this.i;
                        if (jb5Var != null) {
                            VapAnimView vapAnimView = jb5Var.D;
                            z3 = true;
                            vapAnimView.setOnceToGone(true);
                            HashMap map = new HashMap();
                            String resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.room_throne_glory_seat);
                            int i3 = vapAnimView.e + 1;
                            vapAnimView.e = i3;
                            vapAnimView.g(false, true);
                            vapAnimView.b(resourceOnlinePathById, null, map, i3, true);
                        } else {
                            z3 = true;
                        }
                        RightEnterLeftOutAnimLayout rightEnterLeftOutAnimLayoutS7 = s7();
                        if (rightEnterLeftOutAnimLayoutS7 != null) {
                            RoomThroneBannerViewData roomThroneBannerViewData = new RoomThroneBannerViewData(z3);
                            roomThroneBannerViewData.setNick(iMChatRoomMember.getNick());
                            roomThroneBannerViewData.setAvatar(iMChatRoomMember.getAvatar());
                            roomThroneBannerViewData.setId(iMChatRoomMember.getErbanNo());
                            rightEnterLeftOutAnimLayoutS7.e(roomThroneBannerViewData);
                            Unit unit9 = Unit.a;
                            return;
                        }
                        return;
                    }
                    return;
                }
                switch (event) {
                    case 139:
                        Long roomId = roomEvent.getRoomId();
                        roomId.getClass();
                        i8(-2, roomId.longValue());
                        return;
                    case 140:
                        ArrayList arrayList3 = new ArrayList();
                        ImVoiceRoomResultBean imVoiceRoomResultBean = roomEvent.getImVoiceRoomResultBean();
                        if (imVoiceRoomResultBean != null) {
                            VoicePkInfoBean audioPkInfo2 = AvRoomDataManager.get().getAudioPkInfo();
                            imVoiceRoomResultBean.setBattleMinutes(audioPkInfo2 != null ? audioPkInfo2.getBattleMinutes() : 10);
                            if (imVoiceRoomResultBean.isShowResult()) {
                                arrayList3.add(br.H(this.b, imVoiceRoomResultBean));
                                AvRoomAudioPkData avRoomAudioPkData = AvRoomAudioPkData.INSTANCE;
                                HashMap<Long, ImAudioPkScoreBean> micPkScoreList = avRoomAudioPkData.getMicPkScoreList();
                                List<ImAudioPkSenderBean> micTopList = imVoiceRoomResultBean.getMicTopList();
                                ImAudioPkScoreBean imAudioPkScoreBean = (ImAudioPkScoreBean) micPkScoreList.get(Long.valueOf((micTopList == null || (imAudioPkSenderBean2 = (ImAudioPkSenderBean) CollectionsKt.N(0, micTopList)) == null) ? 0L : imAudioPkSenderBean2.uid));
                                HashMap<Long, ImAudioPkScoreBean> otherMicPkScoreList = avRoomAudioPkData.getOtherMicPkScoreList();
                                List<ImAudioPkSenderBean> otherMicTopList = imVoiceRoomResultBean.getOtherMicTopList();
                                ImAudioPkScoreBean imAudioPkScoreBean2 = (ImAudioPkScoreBean) otherMicPkScoreList.get(Long.valueOf((otherMicTopList == null || (imAudioPkSenderBean = (ImAudioPkSenderBean) CollectionsKt.N(0, otherMicTopList)) == null) ? 0L : imAudioPkSenderBean.uid));
                                if (imAudioPkScoreBean != null) {
                                    AudioRoomPkMvpDialog audioRoomPkMvpDialog = new AudioRoomPkMvpDialog();
                                    Bundle bundle6 = new Bundle();
                                    bundle6.putSerializable("data", imVoiceRoomResultBean);
                                    bundle6.putParcelable("leftUser", imAudioPkScoreBean);
                                    bundle6.putParcelable("rightUser", imAudioPkScoreBean2);
                                    audioRoomPkMvpDialog.setArguments(bundle6);
                                    arrayList3.add(audioRoomPkMvpDialog);
                                } else {
                                    Unit unit10 = Unit.a;
                                }
                                IMAudioRoomQuizResultBean pkPredictedResult = avRoomAudioPkData.getPkPredictedResult(imVoiceRoomResultBean.getRunningRecordId());
                                if (pkPredictedResult != null) {
                                    long j5 = this.b;
                                    AudioRoomPkQuizResultDialog audioRoomPkQuizResultDialog = new AudioRoomPkQuizResultDialog();
                                    Bundle bundle7 = new Bundle();
                                    bundle7.putInt("inputPrice", pkPredictedResult.getInputPrice());
                                    bundle7.putInt("outputPrice", pkPredictedResult.getOutputPrice());
                                    bundle7.putInt("type", pkPredictedResult.getType());
                                    bundle7.putLong("price", pkPredictedResult.getPrice());
                                    bundle7.putLong("roomId", j5);
                                    audioRoomPkQuizResultDialog.setArguments(bundle7);
                                    arrayList3.add(audioRoomPkQuizResultDialog);
                                }
                                if (avRoomAudioPkData.isPkEnd() && AvRoomDataManager.get().isRoomOwner() && imVoiceRoomResultBean.getResult() == 0 && imVoiceRoomResultBean.getAdmitDefeatRoomId() == 0) { // [ROLE: Host / Master / Slave]
                                    RoomInfo currentRoomInfo4 = AvRoomDataManager.get().getCurrentRoomInfo();
                                    long roomId2 = currentRoomInfo4 != null ? currentRoomInfo4.getRoomId() : 0L;
                                    long pkToDestroyTime = avRoomAudioPkData.getPkToDestroyTime();
                                    boolean z4 = imVoiceRoomResultBean.getResult() != 0;
                                    long otherRoomId = imVoiceRoomResultBean.getOtherRoomId();
                                    AudioRoomPkEndTipDialog audioRoomPkEndTipDialog = new AudioRoomPkEndTipDialog();
                                    Bundle bundle8 = new Bundle();
                                    bundle8.putLong("endTime", pkToDestroyTime);
                                    bundle8.putBoolean("isPunish", z4);
                                    bundle8.putLong("roomId", roomId2);
                                    bundle8.putLong("otherRoomId", otherRoomId);
                                    audioRoomPkEndTipDialog.setArguments(bundle8);
                                    a0 childFragmentManager2 = getChildFragmentManager();
                                    childFragmentManager2.getClass();
                                    audioRoomPkEndTipDialog.show(childFragmentManager2, "AudioRoomPkEndTipDialog");
                                }
                            } else if (imVoiceRoomResultBean.getAdmitDefeatRoomId() == 0) {
                                if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
                                    RoomInfo currentRoomInfo5 = AvRoomDataManager.get().getCurrentRoomInfo();
                                    long roomId3 = currentRoomInfo5 != null ? currentRoomInfo5.getRoomId() : 0L;
                                    long pkToDestroyTime2 = AvRoomAudioPkData.INSTANCE.getPkToDestroyTime();
                                    boolean z5 = imVoiceRoomResultBean.getResult() != 0;
                                    long otherRoomId2 = imVoiceRoomResultBean.getOtherRoomId();
                                    AudioRoomPkEndTipDialog audioRoomPkEndTipDialog2 = new AudioRoomPkEndTipDialog();
                                    Bundle bundle9 = new Bundle();
                                    bundle9.putLong("endTime", pkToDestroyTime2);
                                    bundle9.putBoolean("isPunish", z5);
                                    bundle9.putLong("roomId", roomId3);
                                    bundle9.putLong("otherRoomId", otherRoomId2);
                                    audioRoomPkEndTipDialog2.setArguments(bundle9);
                                    arrayList3.add(audioRoomPkEndTipDialog2);
                                } else {
                                    String string6 = getString(R.string.room_audio_pk_end_tip_title2);
                                    String string7 = getString(R.string.room_audio_pk_end_no_score2);
                                    AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog4 = new AudioRoomPkOkCancelDialog2();
                                    audioRoomPkOkCancelDialog4.g = null;
                                    audioRoomPkOkCancelDialog4.f = null;
                                    Bundle bundle10 = new Bundle();
                                    bundle10.putString("title", string6);
                                    bundle10.putString("tip", string7);
                                    audioRoomPkOkCancelDialog4.setArguments(bundle10);
                                    arrayList3.add(audioRoomPkOkCancelDialog4);
                                }
                            }
                            Unit unit11 = Unit.a;
                        }
                        ImVoiceRoomResultBean imVoiceRoomResultBean2 = roomEvent.getImVoiceRoomResultBean();
                        int runningRecordId = imVoiceRoomResultBean2 != null ? imVoiceRoomResultBean2.getRunningRecordId() : 0;
                        if (arrayList3.isEmpty()) {
                            return;
                        }
                        int size2 = arrayList3.size() - 1;
                        for (int i4 = 0; i4 < size2; i4++) {
                            ((AudioRoomPkOperationBaseDialog) arrayList3.get(i4)).b = new fc0(this, arrayList3, i4, 0);
                        }
                        ((AudioRoomPkOperationBaseDialog) CollectionsKt.T(arrayList3)).b = new gc0(runningRecordId, this, 0);
                        showDialogFragment((DialogFragment) arrayList3.get(0));
                        return;
                    case 141:
                        if (AvRoomDataManager.get().isRoomOwner() && (audioPkRoomUser = AvRoomDataManager.get().getAudioPkRoomUser()) != null) { // [ROLE: Host / Master / Slave]
                            long j6 = this.b;
                            InvitePkUserInfo invitePkUserInfo4 = new InvitePkUserInfo();
                            invitePkUserInfo4.setAvatar(audioPkRoomUser.getAvatar());
                            invitePkUserInfo4.setUid(audioPkRoomUser.getLongAccount());
                            invitePkUserInfo4.setNick(audioPkRoomUser.getNick());
                            Unit unit12 = Unit.a;
                            long pkToDestroyTime3 = AvRoomAudioPkData.INSTANCE.getPkToDestroyTime() - System.currentTimeMillis();
                            AudioRoomPkKeepCountDownDialog audioRoomPkKeepCountDownDialog = new AudioRoomPkKeepCountDownDialog();
                            Bundle bundle11 = new Bundle();
                            bundle11.putParcelable("user", invitePkUserInfo4);
                            bundle11.putLong("roomId", j6);
                            bundle11.putLong("countDown", pkToDestroyTime3);
                            audioRoomPkKeepCountDownDialog.setArguments(bundle11);
                            showDialogFragment(audioRoomPkKeepCountDownDialog);
                            return;
                        }
                        return;
                    case 142:
                        AvRoomDataManager.get().isRoomOwner();
                        return;
                    case 143:
                        if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
                            IMChatRoomMember audioPkRoomUser3 = AvRoomDataManager.get().getAudioPkRoomUser();
                            if (audioPkRoomUser3 != null && (nick = audioPkRoomUser3.getNick()) != null) {
                                str = nick;
                            }
                            String string8 = getString(R.string.room_audio_pk_keep_tip3, new Object[]{str});
                            int i5 = 6;
                            kc0 kc0Var = new kc0(getString(R.string.ok), i5);
                            lc0 lc0Var = new lc0(this, getString(R.string.room_audio_pk_go_home), i5);
                            AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog5 = new AudioRoomPkOkCancelDialog2();
                            audioRoomPkOkCancelDialog5.g = kc0Var;
                            audioRoomPkOkCancelDialog5.f = lc0Var;
                            Bundle bundle12 = new Bundle();
                            bundle12.putString("title", string8);
                            bundle12.putString("tip", (String) null);
                            audioRoomPkOkCancelDialog5.setArguments(bundle12);
                            a0 childFragmentManager3 = getChildFragmentManager();
                            childFragmentManager3.getClass();
                            audioRoomPkOkCancelDialog5.show(childFragmentManager3, "AudioRoomPkOkCancelDialog");
                            return;
                        }
                        return;
                    case 144:
                        if (AvRoomDataManager.get().isRoomOwner() && (audioPkInfo = AvRoomDataManager.get().getAudioPkInfo()) != null) { // [ROLE: Host / Master / Slave]
                            long j7 = this.b;
                            long jCurrentTimeMillis = System.currentTimeMillis() + ((long) (audioPkInfo.getAskSecond() * 1000));
                            long otherRoomId3 = audioPkInfo.getOtherRoomId();
                            AudioRoomPkEndTipDialog audioRoomPkEndTipDialog3 = new AudioRoomPkEndTipDialog();
                            Bundle bundle13 = new Bundle();
                            bundle13.putLong("endTime", jCurrentTimeMillis);
                            bundle13.putBoolean("isPunish", true);
                            bundle13.putLong("roomId", j7);
                            bundle13.putLong("otherRoomId", otherRoomId3);
                            audioRoomPkEndTipDialog3.setArguments(bundle13);
                            showDialogFragment(audioRoomPkEndTipDialog3);
                            Unit unit13 = Unit.a;
                            return;
                        }
                        return;
                    case 145:
                        if (AvRoomDataManager.get().isRoomOwner() && (invitePkUserInfo2 = roomEvent.getInvitePkUserInfo()) != null) { // [ROLE: Host / Master / Slave]
                            long jCurrentTimeMillis2 = System.currentTimeMillis() + 60000;
                            IMChatRoomMember audioPkRoomUser4 = AvRoomDataManager.get().getAudioPkRoomUser();
                            if (audioPkRoomUser4 != null && invitePkUserInfo2.getUid() == audioPkRoomUser4.getLongAccount()) {
                                jCurrentTimeMillis2 = AvRoomAudioPkData.INSTANCE.getPkToDestroyTime();
                            }
                            long j8 = this.b;
                            AudioRoomPkInviteDialog audioRoomPkInviteDialog = new AudioRoomPkInviteDialog();
                            Bundle bundle14 = new Bundle();
                            bundle14.putParcelable("user", invitePkUserInfo2);
                            bundle14.putLong("roomId", j8);
                            bundle14.putLong("endTime", jCurrentTimeMillis2);
                            audioRoomPkInviteDialog.setArguments(bundle14);
                            a0 childFragmentManager4 = getChildFragmentManager();
                            childFragmentManager4.getClass();
                            audioRoomPkInviteDialog.show(childFragmentManager4, "AudioRoomPkInviteDialog" + invitePkUserInfo2.getUid());
                            Unit unit14 = Unit.a;
                            return;
                        }
                        return;
                    case 146:
                        AppViewModel.Companion.get().cancelAudioRoomPkMatchState();
                        if (AvRoomDataManager.get().isRoomOwner() && (invitePkUserInfo3 = roomEvent.getInvitePkUserInfo()) != null) { // [ROLE: Host / Master / Slave]
                            String string9 = getString(R.string.room_audio_pk_user_rejected, new Object[]{invitePkUserInfo3.getNick()});
                            int i6 = 7;
                            kc0 kc0Var2 = new kc0(getString(R.string.ok), i6);
                            lc0 lc0Var2 = new lc0(this, getString(R.string.room_audio_pk_go_home), i6);
                            AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog6 = new AudioRoomPkOkCancelDialog2();
                            audioRoomPkOkCancelDialog6.g = kc0Var2;
                            audioRoomPkOkCancelDialog6.f = lc0Var2;
                            Bundle bundle15 = new Bundle();
                            bundle15.putString("title", (String) null);
                            bundle15.putString("tip", string9);
                            audioRoomPkOkCancelDialog6.setArguments(bundle15);
                            a0 childFragmentManager5 = getChildFragmentManager();
                            childFragmentManager5.getClass();
                            audioRoomPkOkCancelDialog6.show(childFragmentManager5, "AudioRoomPkOkCancelDialog");
                            Unit unit15 = Unit.a;
                            return;
                        }
                        return;
                    default:
                        switch (event) {
                            case 154:
                                y9e y9eVar6 = this.i;
                                y9eVar6.getClass();
                                ((jb5) y9eVar6).r.P(AvRoomAudioPkData.INSTANCE.getQuizAllPrices());
                                return;
                            case 155:
                                IMAudioRoomQuizResultBean imAudioRoomQuizResultBean = roomEvent.getImAudioRoomQuizResultBean();
                                if (imAudioRoomQuizResultBean != null) {
                                    long j9 = this.b;
                                    AudioRoomPkQuizResultDialog audioRoomPkQuizResultDialog2 = new AudioRoomPkQuizResultDialog();
                                    Bundle bundle16 = new Bundle();
                                    bundle16.putInt("inputPrice", imAudioRoomQuizResultBean.getInputPrice());
                                    bundle16.putInt("outputPrice", imAudioRoomQuizResultBean.getOutputPrice());
                                    bundle16.putInt("type", imAudioRoomQuizResultBean.getType());
                                    bundle16.putLong("price", imAudioRoomQuizResultBean.getPrice());
                                    bundle16.putLong("roomId", j9);
                                    audioRoomPkQuizResultDialog2.setArguments(bundle16);
                                    showDialogFragment(audioRoomPkQuizResultDialog2);
                                    Unit unit16 = Unit.a;
                                    return;
                                }
                                return;
                            case 156:
                                IMAudioRoomPropNotifyBean imAudioRoomPropNotifyBean = roomEvent.getImAudioRoomPropNotifyBean();
                                if (imAudioRoomPropNotifyBean != null) {
                                    y9e y9eVar7 = this.i;
                                    y9eVar7.getClass();
                                    ((jb5) y9eVar7).r.Q(imAudioRoomPropNotifyBean);
                                    Unit unit17 = Unit.a;
                                    return;
                                }
                                return;
                            default:
                                switch (event) {
                                    case Constants.VIDEO_ORIENTATION_180 /* 180 */:
                                        Object extData3 = roomEvent.getExtData();
                                        SudGameLudoInviteRejectBean sudGameLudoInviteRejectBean = extData3 instanceof SudGameLudoInviteRejectBean ? (SudGameLudoInviteRejectBean) extData3 : null;
                                        if (sudGameLudoInviteRejectBean != null) {
                                            String gameMark6 = sudGameLudoInviteRejectBean.getGameMark();
                                            String string10 = getString(R.string.sud_ludo_invite_reject_tip, new Object[]{sudGameLudoInviteRejectBean.getNick(), String.valueOf(sudGameLudoInviteRejectBean.getErbano())});
                                            string10.getClass();
                                            s6a.c(gameMark6, string10, getString(R.string.invite_others), new AudioRoomDetailsFragment$receiveRoomEvent$16$1(this, null), 8).show(getChildFragmentManager(), "LudoConfirmCancelViewDialog");
                                            Unit unit18 = Unit.a;
                                            return;
                                        }
                                        return;
                                    case 181:
                                        Object extData4 = roomEvent.getExtData();
                                        String str2 = extData4 instanceof String ? (String) extData4 : null;
                                        if (str2 != null) {
                                            Fragment fragmentE = getChildFragmentManager().E("LudoPlayerLobbyDialog");
                                            if ((fragmentE == null || !fragmentE.isAdded()) && (enableGameConfigByMark = AppGlobalVariable.INSTANCE.getEnableGameConfigByMark(str2)) != null) {
                                                getMvpPresenter().B(this.b, str2, enableGameConfigByMark);
                                            }
                                            Unit unit19 = Unit.a;
                                            return;
                                        }
                                        return;
                                    case 182:
                                        Object extData5 = roomEvent.getExtData();
                                        SudUserInfoBean sudUserInfoBean7 = extData5 instanceof SudUserInfoBean ? (SudUserInfoBean) extData5 : null;
                                        if (sudUserInfoBean7 == null || (sudGameInfo = AvRoomDataManager.get().getSudGameInfo()) == null) {
                                            return;
                                        }
                                        List<SudUserInfoBean> userList7 = sudGameInfo.getUserList();
                                        if (userList7 != null) {
                                            Iterator it7 = userList7.iterator();
                                            while (true) {
                                                if (it7.hasNext()) {
                                                    Object next7 = it7.next();
                                                    if (((SudUserInfoBean) next7).getUid() == getMvpPresenter().getCurrentUserId()) {
                                                        obj = next7;
                                                    }
                                                } else {
                                                    obj = null;
                                                }
                                            }
                                            sudUserInfoBean5 = (SudUserInfoBean) obj;
                                        } else {
                                            sudUserInfoBean5 = null;
                                        }
                                        boolean z6 = sudUserInfoBean5 != null;
                                        if (z6) {
                                            SingleToastUtil.showToast(getString(R.string.sud_game_ludo_leader_change, new Object[]{sudUserInfoBean7.getNick()}));
                                        }
                                        y9e y9eVar8 = this.i;
                                        y9eVar8.getClass();
                                        if (((jb5) y9eVar8).r.K() || z6) {
                                            ChatRoomMessage chatRoomMessage = new ChatRoomMessage(String.valueOf(this.b), getString(R.string.sud_game_ludo_leader_change, new Object[]{sudUserInfoBean7.getNick()}));
                                            chatRoomMessage.setRoute("localNormalText");
                                            jb5 jb5Var2 = (jb5) this.i;
                                            if (jb5Var2 != null) {
                                                AudioMicroView audioMicroView = jb5Var2.r;
                                                b97 b97Var = audioMicroView.i;
                                                b97Var.b.getMessageView().a(chatRoomMessage);
                                                AudioMicVpLayout audioMicVpLayout = b97Var.b;
                                                if (audioMicVpLayout.b.S(1)) {
                                                    audioMicVpLayout.e.a(chatRoomMessage);
                                                } else {
                                                    audioMicVpLayout.l.add(chatRoomMessage);
                                                }
                                                Function1 function1 = audioMicroView.p;
                                                if (function1 != null) {
                                                    function1.invoke(chatRoomMessage);
                                                }
                                                Unit unit20 = Unit.a;
                                            }
                                        }
                                        Unit unit21 = Unit.a;
                                        return;
                                    default:
                                        return;
                                }
                        }
                }
            }
        }
        if (!AvRoomDataManager.get().isMyPlayRoomMusic() || AvRoomDataManager.get().isOwnerOnMic()) {
            return;
        }
        AvRoomDataManager.get().removeRoomMusicPlayer(this.b, fo2.c(IAuthCore.class).getCurrentUid());
        AudioRoomDetailPresenter mvpPresenter4 = getMvpPresenter();
        long j10 = this.b;
        com.wooya.mobile.room.model.a aVarL2 = mvpPresenter4.l();
        HttpRequestCallBack<Object> httpRequestCallBack2 = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.presenter.audio.AudioRoomDetailPresenter$roomModePlayMusic$1
            public final void onFailure(int i7, String str3) {
            }

            public final void onSuccess(String str3, Object obj2) {
            }
        };
        Map defaultParams3 = aVarL2.getDefaultParams();
        defaultParams3.put("type", gs7.j(j10, defaultParams3, "roomId", 2));
        aVarL2.postRequest(UriProvider.roomModePlayMusic(), defaultParams3, httpRequestCallBack2);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment, defpackage.mg8
    public final void g(AudioRoomPKMsgAttachment audioRoomPKMsgAttachment) {
        int i;
        if (AvRoomDataManager.get().isRoomOwner()) {
            if (AvRoomDataManager.get().isAudioRoomLink()) {
                SingleToastUtil.showToast(R.string.room_audio_pk_is_in_pk);
                return;
            }
            ClientConfigure clientConfigure = DemoCache.readClientConfigure();
            if (clientConfigure != null && clientConfigure.isVoicePkSwitch() && ((i = fo2.c(IUserCore.class).getCacheLoginUserInfo().anchorStatus) == 2 || i == 4)) {
                X8();
            }
        } else if (getActivity() instanceof RoomFrameLoopActivity) {
            RoomFrameLoopActivity activity = getActivity();
            RoomFrameLoopActivity roomFrameLoopActivity = activity instanceof RoomFrameLoopActivity ? activity : null;
            if (roomFrameLoopActivity != null) {
                roomFrameLoopActivity.M1(audioRoomPKMsgAttachment.getRoomUid(), 3, UiStateKt.toastDefault);
            }
        }
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_public_screen_message_v1570);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub g7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).w.getRoomBannerViewStub();
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_audio_room_detail;
    }

    @Override // defpackage.n46
    public final void h(boolean z) {
        if (z) {
            AppViewModel.updateAudioRoomPkMatchState$default(AppViewModel.Companion.get(), true, 300L, 0L, (String) null, 0L, (String) null, 60, (Object) null);
        }
        new AudioRoomPkStartMatchDialog().show(getChildFragmentManager(), "AudioRoomPkStartMatchDialog");
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub h7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).F;
    }

    @Override // defpackage.n46
    public final void i4(IMYoutubeVideoInfoBean iMYoutubeVideoInfoBean) {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        AudioMicNormalLayout normalMicLayout = ((jb5) y9eVar).r.i.b.getNormalMicLayout();
        normalMicLayout.getClass();
        if (!iMYoutubeVideoInfoBean.getFinishedPlay()) {
            normalMicLayout.y(AudioMicNormalLayout.R1);
        }
        w0b w0bVar = normalMicLayout.x;
        if (w0bVar != null) {
            tee teeVar = w0bVar.a;
            wt6.F("RoomModeVideoLayout", "initData: " + iMYoutubeVideoInfoBean.getVideoId() + " " + iMYoutubeVideoInfoBean.isPlaying() + " " + w0bVar.h, new long[]{701, 1002, 1004, 713});
            if (w0bVar.h) {
                if (iMYoutubeVideoInfoBean.getFinishedPlay()) {
                    if (w0bVar.d == 0) {
                        return;
                    }
                    w0bVar.N(true, false);
                    return;
                }
                w0bVar.g = iMYoutubeVideoInfoBean.isPlaying();
                boolean zIsPlaying = iMYoutubeVideoInfoBean.isPlaying();
                String str = UiStateKt.toastDefault;
                if (zIsPlaying) {
                    w0bVar.T(iMYoutubeVideoInfoBean.getVideoRecordId(), iMYoutubeVideoInfoBean.getTotalPlayTime(), iMYoutubeVideoInfoBean.getVideoId(), iMYoutubeVideoInfoBean.getThumbnail());
                } else {
                    AppCompatImageView appCompatImageView = teeVar.d;
                    CustomPlayerUiView customPlayerUiView = teeVar.b;
                    CommonViewExtKt.setVisible(appCompatImageView);
                    com.tongdaxing.erban.libcommon.glide.a.q(teeVar.d, iMYoutubeVideoInfoBean.getThumbnail());
                    w0bVar.e = false;
                    customPlayerUiView.setPlaying(false);
                    customPlayerUiView.v = null;
                    customPlayerUiView.k(customPlayerUiView.h);
                    customPlayerUiView.c();
                    nhe nheVar = customPlayerUiView.a;
                    CommonViewExtKt.visible(nheVar.p, false);
                    CommonViewExtKt.visible(nheVar.y, false);
                    customPlayerUiView.m(false);
                    w0bVar.d = iMYoutubeVideoInfoBean.getVideoRecordId();
                    long totalPlayTime = iMYoutubeVideoInfoBean.getTotalPlayTime();
                    if (totalPlayTime < 0) {
                        totalPlayTime = 0;
                    }
                    w0bVar.i = totalPlayTime;
                    long duration = iMYoutubeVideoInfoBean.getDuration();
                    float f = duration >= 0 ? duration : 0L;
                    w0bVar.j = f;
                    customPlayerUiView.setDuration(f);
                    customPlayerUiView.setCurrentTime(w0bVar.i);
                    customPlayerUiView.e();
                    customPlayerUiView.h(false);
                    w0bVar.Q(false);
                    w0bVar.P();
                    String videoId = iMYoutubeVideoInfoBean.getVideoId();
                    if (videoId == null) {
                        videoId = UiStateKt.toastDefault;
                    }
                    w0bVar.k = new u0b(videoId, w0bVar.i, false);
                    w0bVar.I();
                }
                CustomPlayerUiView customPlayerUiView2 = teeVar.b;
                String title = iMYoutubeVideoInfoBean.getTitle();
                if (title != null) {
                    str = title;
                }
                customPlayerUiView2.setTitle(str);
            }
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final MessageView i7() {
        jb5 jb5Var = (jb5) this.i;
        if (jb5Var != null) {
            return jb5Var.r.getBigMessageView();
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment, defpackage.u66
    public final void j(List list) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        if (list == null || list.isEmpty()) {
            if (N8()) {
                return;
            }
            getMvpPresenter().h("Room exit_the_room");
        } else {
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("rooms", (ArrayList) list);
            ExitRecommendRoomDialog exitRecommendRoomDialog = new ExitRecommendRoomDialog();
            exitRecommendRoomDialog.setArguments(bundle);
            showDialogFragment(exitRecommendRoomDialog);
        }
    }

    @Override // defpackage.vc9
    public final void j0() {
        if ((!AvRoomDataManager.get().isRoomOwner() && !AvRoomDataManager.get().isRoomAdmin()) || !AvRoomDataManager.get().isOwnerOnMic()) {
            SingleToastUtil.showToast(R.string.room_mode_play_music_tip);
            return;
        }
        long j = this.b;
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        Bundle bundleG = yo2.g(currentRoomInfo != null ? currentRoomInfo.getRoomMode() : 1, "roomMode", "roomId", j);
        RoomModeMusicSelectDialog roomModeMusicSelectDialog = new RoomModeMusicSelectDialog();
        roomModeMusicSelectDialog.setArguments(bundleG);
        showDialogFragment(roomModeMusicSelectDialog);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final FloatBlindBoxView j7() {
        jb5 jb5Var = (jb5) this.i;
        if (jb5Var != null) {
            return jb5Var.w.getBtBlindBox();
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void j8(RoomInfo roomInfo) {
        roomInfo.getClass();
        g8();
        P8(roomInfo.getRoomMode(), roomInfo.getSubMode(), roomInfo.getMicNum(), roomInfo.getBackPicUrl(), roomInfo.getBackVggUrl(), AvRoomDataManager.get().isAudioRoomLink());
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub k7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).G;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void k8(int i) {
        SudGameInfoBean sudGameInfo;
        String string;
        super.k8(i);
        if (i == 3) {
            if (!AvRoomDataManager.get().isRoomOwner() && !AvRoomDataManager.get().isRoomAdmin()) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_room_setting);
                Context contextRequireContext = requireContext();
                contextRequireContext.getClass();
                int i2 = BaseFragmentPageActivity.c;
                Intent intentPutExtra = new Intent(contextRequireContext, BaseFragmentPageActivity.class).putExtra("class", RoomEffectSettingFragment.class).putExtra("bundle", (Bundle) null);
                intentPutExtra.getClass();
                contextRequireContext.startActivity(intentPutExtra);
                return;
            }
            Context context = getContext();
            if (context != null) {
                int i3 = RoomSettingsActivity.n;
                int i4 = this.d;
                Intent intent = new Intent(context, RoomSettingsActivity.class);
                intent.putExtra("roomLevel", i4);
                context.startActivity(intent);
                return;
            }
            return;
        }
        if (i == 4) {
            Y8();
            return;
        }
        int micNum = 1;
        if (i == 18) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_the_room_mode_icon_1540);
            if (!AvRoomDataManager.get().isCanChangeRoomMode()) {
                SingleToastUtil.showToast(R.string.room_audio_pk_cant_change_mode);
                return;
            }
            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
            long roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : -1L;
            int roomMode = currentRoomInfo != null ? currentRoomInfo.getRoomMode() : 1;
            micNum = currentRoomInfo != null ? currentRoomInfo.getMicNum() : 1;
            PartyModeSelectDialog partyModeSelectDialog = new PartyModeSelectDialog();
            Bundle bundleG = gs7.g(roomMode, "roomId", "roomModeId", roomId);
            bundleG.putInt("roomSeat", micNum);
            partyModeSelectDialog.setArguments(bundleG);
            showDialogFragment(partyModeSelectDialog);
            return;
        }
        if (i != 26) {
            if (i == 39) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Voice_room_clean_charm_value_1740);
                jm3 dialogManager = getDialogManager();
                if (dialogManager != null) {
                    dialogManager.k(UiStateKt.toastDefault, getString(R.string.room_mic_charm_tip1), getString(R.string.ensure), getString(R.string.cancel), getString(R.string.room_mic_charm_tip2), true, new cc0(this, micNum));
                    return;
                }
                return;
            }
            switch (i) {
                case 22:
                    Bundle bundleD = pze.d(this.b, "roomId");
                    CustomMicSelectDialog customMicSelectDialog = new CustomMicSelectDialog();
                    customMicSelectDialog.setArguments(bundleD);
                    showDialogFragment(customMicSelectDialog);
                    break;
                case 23:
                    jm3 dialogManager2 = getDialogManager();
                    if (dialogManager2 != null) {
                        dialogManager2.p();
                    }
                    final AudioRoomDetailPresenter mvpPresenter = getMvpPresenter();
                    ((RoomSettingsModel) mvpPresenter.j.getValue()).queryIllegal(this.b, new HttpRequestCallBack<List<? extends UserInfo>>() { // from class: com.wooya.mobile.room.presenter.audio.AudioRoomDetailPresenter$queryIllegal$1
                        public final void onFailure(int i5, String str) {
                            n46 n46Var = (n46) mvpPresenter.getMvpView();
                            if (n46Var != null) {
                                n46Var.dismissDialog();
                                n46Var.toast(str);
                            }
                        }

                        public final void onSuccess(String str, Object obj) {
                            List list = (List) obj;
                            n46 n46Var = (n46) mvpPresenter.getMvpView();
                            if (n46Var != null) {
                                n46Var.dismissDialog();
                                n46Var.queryIllegalSuccess(list);
                            }
                        }
                    });
                    break;
                case 24:
                    RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
                    if (currentRoomInfo2 != null) {
                        switch (currentRoomInfo2.getRoomMode()) {
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                                SingleToastUtil.showToast(R.string.room_mode_cannot_change_bg_tip);
                                break;
                            default:
                                long roomId2 = currentRoomInfo2.getRoomId();
                                String backPic = currentRoomInfo2.getBackPic();
                                Bundle bundle = new Bundle();
                                bundle.putLong("roomId", roomId2);
                                bundle.putString("backPic", backPic);
                                RoomSelectBackgroundDialog roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
                                roomSelectBackgroundDialog.setArguments(bundle);
                                a0 childFragmentManager = getChildFragmentManager();
                                childFragmentManager.getClass();
                                roomSelectBackgroundDialog.show(childFragmentManager, "RoomSelectBackgroundDialog");
                                break;
                        }
                    }
                    break;
            }
            return;
        }
        RoomInfo currentRoomInfo3 = AvRoomDataManager.get().getCurrentRoomInfo();
        int i5 = 8;
        if (currentRoomInfo3 != null && currentRoomInfo3.getRoomMode() == 8) {
            SingleToastUtil.showToast(getString(R.string.room_honor_throne_opentip1));
            return;
        }
        SudGameInfoBean sudGameInfo2 = AvRoomDataManager.get().getSudGameInfo();
        if ((sudGameInfo2 != null && sudGameInfo2.getStatus() == 1) || ((sudGameInfo = AvRoomDataManager.get().getSudGameInfo()) != null && sudGameInfo.getStatus() == 2)) {
            SudGameInfoBean sudGameInfo3 = AvRoomDataManager.get().getSudGameInfo();
            String gameMark = sudGameInfo3 != null ? sudGameInfo3.getGameMark() : null;
            GameConfigBean.Companion companion = GameConfigBean.Companion;
            if (Intrinsics.b(gameMark, companion.getGAME_MARK_LUDO())) {
                string = getString(R.string.ludo);
            } else {
                string = Intrinsics.b(gameMark, companion.getGAME_MARK_DOMINO()) ? getString(R.string.sud_domino) : UiStateKt.toastDefault;
            }
            SingleToastUtil.showToast(getString(R.string.sud_room_pk_open_error, new Object[]{string}));
            return;
        }
        RoomInfo currentRoomInfo4 = AvRoomDataManager.get().getCurrentRoomInfo();
        if (!TextUtils.isEmpty(currentRoomInfo4 != null ? currentRoomInfo4.roomPwd : null)) {
            SingleToastUtil.showToast(R.string.room_audio_pk_cant_set_psw2);
            return;
        }
        if (AvRoomDataManager.get().isAudioRoomLink()) {
            SingleToastUtil.showToast(R.string.room_audio_pk_is_in_pk);
            return;
        }
        RoomInfo currentRoomInfo5 = AvRoomDataManager.get().getCurrentRoomInfo();
        if (RoomInfo.isDefaultMode(currentRoomInfo5 != null ? currentRoomInfo5.getRoomMode() : 0)) {
            showDialogFragment(new AudioRoomPkPiazzaDialog());
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_PK_entrance_v1570);
            return;
        }
        String string2 = getString(R.string.room_audio_pk_cant_change_mode2);
        kc0 kc0Var = new kc0(getString(R.string.cancel), i5);
        lc0 lc0Var = new lc0(this, getString(R.string.opens), i5);
        AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog2 = new AudioRoomPkOkCancelDialog2();
        audioRoomPkOkCancelDialog2.g = kc0Var;
        audioRoomPkOkCancelDialog2.f = lc0Var;
        Bundle bundle2 = new Bundle();
        bundle2.putString("title", (String) null);
        bundle2.putString("tip", string2);
        audioRoomPkOkCancelDialog2.setArguments(bundle2);
        showDialogFragment(audioRoomPkOkCancelDialog2);
    }

    @Override // defpackage.vc9
    public final void l6(final int i) {
        final RoomMicInfo roomMicInfo;
        getMvpPresenter().getClass();
        RoomQueueInfo roomQueueInfoK = BaseRoomDetailPresenter.k(i);
        if (roomQueueInfoK == null || (roomMicInfo = roomQueueInfoK.mRoomMicInfo) == null) {
            return;
        }
        getMvpPresenter().getClass();
        final int i2 = 1;
        if (BaseRoomDetailPresenter.q() || getMvpPresenter().o()) {
            ArrayList arrayList = new ArrayList(4);
            final int i3 = 0;
            arrayList.add(new te1(getString(R.string.invite_text), new xb0(this, i, i3)));
            arrayList.add(new te1(getString(roomMicInfo.isMicMute() ? R.string.no_forbid_mic : R.string.forbid_mic), new se1(this) { // from class: yb0
                public final /* synthetic */ AudioRoomDetailsFragment b;

                {
                    this.b = this;
                }

                public final void onClick() {
                    int i4 = i3;
                    RoomMicInfo roomMicInfo2 = roomMicInfo;
                    int i5 = i;
                    AudioRoomDetailsFragment audioRoomDetailsFragment = this.b;
                    switch (i4) {
                        case 0:
                            int i6 = AudioRoomDetailsFragment.C1;
                            BaseRoomDetailPresenter mvpPresenter = audioRoomDetailsFragment.getMvpPresenter();
                            mvpPresenter.getClass();
                            mvpPresenter.s(i5, roomMicInfo2.isMicMute(), null);
                            break;
                        default:
                            int i7 = AudioRoomDetailsFragment.C1;
                            audioRoomDetailsFragment.getMvpPresenter().r(i5, !roomMicInfo2.isMicLock());
                            break;
                    }
                }
            }));
            arrayList.add(new te1(getString(roomMicInfo.isMicLock() ? R.string.unlock_mic : R.string.lock_mic), new se1(this) { // from class: yb0
                public final /* synthetic */ AudioRoomDetailsFragment b;

                {
                    this.b = this;
                }

                public final void onClick() {
                    int i4 = i2;
                    RoomMicInfo roomMicInfo2 = roomMicInfo;
                    int i5 = i;
                    AudioRoomDetailsFragment audioRoomDetailsFragment = this.b;
                    switch (i4) {
                        case 0:
                            int i6 = AudioRoomDetailsFragment.C1;
                            BaseRoomDetailPresenter mvpPresenter = audioRoomDetailsFragment.getMvpPresenter();
                            mvpPresenter.getClass();
                            mvpPresenter.s(i5, roomMicInfo2.isMicMute(), null);
                            break;
                        default:
                            int i7 = AudioRoomDetailsFragment.C1;
                            audioRoomDetailsFragment.getMvpPresenter().r(i5, !roomMicInfo2.isMicLock());
                            break;
                    }
                }
            }));
            if (getMvpPresenter().o()) {
                arrayList.add(new te1(getString(R.string.move_to_mic), new xb0(this, i, i2)));
            }
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.g(getString(R.string.cancel), arrayList);
                return;
            }
            return;
        }
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            int i4 = 2;
            if (cacheLoginUserInfo.hasOfficialRole(2) && roomMicInfo.isMicLock()) {
                ArrayList arrayList2 = new ArrayList(1);
                arrayList2.add(new te1(getString(AvRoomDataManager.get().isOwnerOnMic() ? R.string.move_to_mic : R.string.up_mic), new xb0(this, i, i4)));
                jm3 dialogManager2 = getDialogManager();
                if (dialogManager2 != null) {
                    dialogManager2.g(getString(R.string.cancel), arrayList2);
                    return;
                }
                return;
            }
        }
        checkPermission(new xb0(this, i, 3), R.string.ask_again, new String[]{"android.permission.RECORD_AUDIO"});
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub l7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).H;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final BlessingBigView m7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).C;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub n7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).I;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final com.wooya.mobile.room.avroom.widget.bottom.a o7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).c;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void o8(int i, int i2, long j) {
        if (this.i == null) {
            return;
        }
        GiftPagerSelector giftPagerSelectorA = Q7().a(w7());
        giftPagerSelectorA.setRoomLevel(this.d);
        getMvpPresenter().getClass();
        if (BaseRoomDetailPresenter.p(j)) {
            SparseArray sparseArray = AvRoomDataManager.get().mMicQueueMemberMap;
            sparseArray.getClass();
            SparseArray sparseArray2 = AvRoomDataManager.get().mPkMicQueueMemberMap;
            sparseArray2.getClass();
            giftPagerSelectorA.l0(sparseArray, sparseArray2, j, i);
        } else {
            getMvpPresenter().getClass();
            if (AvRoomDataManager.get().isOnMic(j)) {
                SparseArray sparseArray3 = AvRoomDataManager.get().mMicQueueMemberMap;
                sparseArray3.getClass();
                SparseArray sparseArray4 = AvRoomDataManager.get().mPkMicQueueMemberMap;
                sparseArray4.getClass();
                giftPagerSelectorA.l0(sparseArray3, sparseArray4, j, i);
            } else {
                giftPagerSelectorA.k0(i, j);
            }
        }
        giftPagerSelectorA.l = i2;
        giftPagerSelectorA.set_delegate(this);
        giftPagerSelectorA.d0();
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        jb5 jb5VarBind = jb5.bind(layoutInflater.inflate(R.layout.fragment_audio_room_detail, viewGroup, false));
        this.i = jb5VarBind;
        RoomConstraintLayout roomConstraintLayout = jb5VarBind.a;
        roomConstraintLayout.getClass();
        return roomConstraintLayout;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WeakHashMap weakHashMap = uwa.a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        WeakHashMap weakHashMap2 = uwa.a;
        Integer num = (Integer) weakHashMap2.get(fragmentActivityRequireActivity);
        int i = 0;
        weakHashMap2.put(fragmentActivityRequireActivity, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        requireActivity().getSupportFragmentManager().X(this.W, true);
        getChildFragmentManager().g0("AudioRoomPkPropSelectDialog_RESULT", this, new cc0(this, i));
        getChildFragmentManager().g0("PkQuizSelectDialog_RESULT", this, new cc0(this, 5));
        getChildFragmentManager().g0("LudoWaitConfigDialog_RESULT", this, new cc0(this, 9));
        getChildFragmentManager().g0("DominoWaitConfigDialog_RESULT", this, new cc0(this, 15));
        getChildFragmentManager().g0("VideoSearchWebDialog_RESULT", this, new cc0(this, 17));
    }

    public final void onDestroy() {
        requireActivity().getSupportFragmentManager().n0(this.W);
        WeakHashMap weakHashMap = uwa.a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        fragmentActivityRequireActivity.getClass();
        WeakHashMap weakHashMap2 = uwa.a;
        Integer num = (Integer) weakHashMap2.get(fragmentActivityRequireActivity);
        int iIntValue = (num != null ? num.intValue() : 1) - 1;
        if (iIntValue == 0) {
            weakHashMap2.remove(fragmentActivityRequireActivity);
        } else {
            weakHashMap2.put(fragmentActivityRequireActivity, Integer.valueOf(iIntValue));
        }
        super.onDestroy();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onDestroyView() {
        MessageVpView messageVpView;
        String gameMark;
        this.d0 = null;
        this.e0 = 0L;
        c cVar = this.c0;
        if (cVar != null) {
            cVar.b(MovieFullscreenExitReason.DESTROYED);
            cVar.B = true;
            cVar.h = null;
            MovieFullscreenOverlayView movieFullscreenOverlayView = cVar.i;
            if (movieFullscreenOverlayView != null) {
                movieFullscreenOverlayView.setDelegate(null);
            }
            cVar.i = null;
        }
        this.c0 = null;
        SudGameInfoBean sudGameInfo = AvRoomDataManager.get().getSudGameInfo();
        if (sudGameInfo != null && (gameMark = sudGameInfo.getGameMark()) != null) {
            W8(gameMark);
        }
        jb5 jb5Var = (jb5) this.i;
        if (jb5Var != null && (messageVpView = jb5Var.r.getMessageVpView()) != null) {
            messageVpView.setOnScrollAlphaCallBack(null);
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((jb5) y9eVar).f.a = null;
        SVGAImageView sVGAImageView = this.f0;
        if (sVGAImageView != null) {
            sVGAImageView.setCallback((n8b) null);
        }
        SVGAImageView sVGAImageView2 = this.f0;
        if (sVGAImageView2 != null) {
            a9b.e(sVGAImageView2, (String) null, (SvgaLoading.SourceType) null, false, 14);
        }
        this.f0 = null;
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        ((jb5) y9eVar2).r.setSudGameHideEndCallBack(null);
        y9e y9eVar3 = this.i;
        y9eVar3.getClass();
        ((jb5) y9eVar3).r.getSudGameView().setListener(null);
        QuickStartGameViewModel quickStartGameViewModel = this.y1;
        if (quickStartGameViewModel != null) {
            quickStartGameViewModel.destroy();
        }
        this.y1 = null;
        gva gvaVar = this.x1;
        if (gvaVar == null) {
            Intrinsics.h("_roomRedPackContainer");
            throw null;
        }
        gvaVar.b = null;
        y9e y9eVar4 = this.i;
        y9eVar4.getClass();
        ((jb5) y9eVar4).y.setTimeEndCallBack(null);
        y9e y9eVar5 = this.i;
        y9eVar5.getClass();
        ((jb5) y9eVar5).y.setCancelCallBack(null);
        y9e y9eVar6 = this.i;
        y9eVar6.getClass();
        ((jb5) y9eVar6).y.setClickCallBack(null);
        y9e y9eVar7 = this.i;
        y9eVar7.getClass();
        ((jb5) y9eVar7).w.K();
        gva gvaVar2 = this.x1;
        if (gvaVar2 == null) {
            Intrinsics.h("_roomRedPackContainer");
            throw null;
        }
        gvaVar2.b = null;
        RoomCardRedPackView roomCardRedPackView = (RoomCardRedPackView) gvaVar2.a.getValue(gvaVar2, gva.c[0]);
        if (roomCardRedPackView != null) {
            roomCardRedPackView.setClickCallback(null);
        }
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onPause() {
        c cVar = this.c0;
        if (cVar != null) {
            cVar.b(MovieFullscreenExitReason.BACKGROUND);
        }
        super.onPause();
        QuickStartGameViewModel quickStartGameViewModel = this.y1;
        if (quickStartGameViewModel != null) {
            quickStartGameViewModel.onPause();
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onResume() {
        SudGameInfoBean sudGameInfo;
        super.onResume();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        if (((jb5) y9eVar).r.K() && ((sudGameInfo = AvRoomDataManager.get().getSudGameInfo()) == null || sudGameInfo.getStatus() != 2)) {
            O8();
        }
        QuickStartGameViewModel quickStartGameViewModel = this.y1;
        if (quickStartGameViewModel != null) {
            quickStartGameViewModel.onResume();
        }
        RoomInfo roomInfoI = getMvpPresenter().i();
        Integer numValueOf = roomInfoI != null ? Integer.valueOf(roomInfoI.getRoomMode()) : null;
        if (numValueOf == null || numValueOf.intValue() != 7 || AvRoomAudioVideoData.INSTANCE.getPlayingVideo() == null) {
            return;
        }
        getMvpPresenter().A(this.b);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onSetListener() {
        super.onSetListener();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((jb5) y9eVar).r.s(this);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onViewCreated(View view, Bundle bundle) {
        MessageVpView messageVpView;
        view.getClass();
        super.onViewCreated(view, bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        RoomConstraintLayout roomConstraintLayout = ((jb5) y9eVar).a;
        roomConstraintLayout.getClass();
        y9e y9eVar2 = this.i;
        y9eVar2.getClass();
        AudioMicroView audioMicroView = ((jb5) y9eVar2).r;
        ViewStub viewStubFindViewById = view.findViewById(R.id.movie_fullscreen_stub);
        viewStubFindViewById.getClass();
        sb0 sb0Var = new sb0(this, 0);
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        final int i = 0;
        int i2 = 2;
        this.c0 = new c(fragmentActivityRequireActivity, roomConstraintLayout, audioMicroView, viewStubFindViewById, new go8(sb0Var, androidx.lifecycle.c.a(viewLifecycleOwner), this.q, new oc0(), new sb0(this, 5), new AnonymousClass4(this), new f0(21), new sb0(this, 6), new f0(22), new f0(23), new tb0(this, 2), new sb0(this, 7), new sb0(this, 8), new AnonymousClass12(this), new AnonymousClass13(this), new sb0(this, 9), new AnonymousClass15(this)));
        com.wooya.mobile.room.partymode.a.d();
        RoomInfoPreloadModel roomInfoPreloadModel = this.f;
        boolean zIsEmpty = TextUtils.isEmpty(roomInfoPreloadModel != null ? roomInfoPreloadModel.getRoomBgUrl() : null);
        RoomInfoPreloadModel roomInfoPreloadModel2 = this.f;
        final int i3 = 1;
        if (zIsEmpty) {
            if (roomInfoPreloadModel2 == null || !roomInfoPreloadModel2.isLoop()) {
                y9e y9eVar3 = this.i;
                y9eVar3.getClass();
                ((jb5) y9eVar3).n.setImageResource(R.drawable.bg_room_audio_default);
            }
        } else if (roomInfoPreloadModel2 != null) {
            P8(roomInfoPreloadModel2.getRoomMode(), roomInfoPreloadModel2.getSubMode(), roomInfoPreloadModel2.getSeatCount(), roomInfoPreloadModel2.getRoomBgUrl(), null, roomInfoPreloadModel2.isPk());
        }
        if (AvRoomDataManager.get().checkMicInfo(this.L).booleanValue()) {
            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
            if (currentRoomInfo != null) {
                c8(currentRoomInfo, true);
                jb5 jb5Var = (jb5) this.i;
                if (jb5Var != null) {
                    jb5Var.r.R(AvRoomDataManager.get().getRoomLevel(Long.valueOf(currentRoomInfo.getRoomId())));
                }
            }
        } else {
            y9e y9eVar4 = this.i;
            y9eVar4.getClass();
            AudioMicroView audioMicroView2 = ((jb5) y9eVar4).r;
            RoomInfoPreloadModel roomInfoPreloadModel3 = this.f;
            int roomMode = roomInfoPreloadModel3 != null ? roomInfoPreloadModel3.getRoomMode() : 1;
            RoomInfoPreloadModel roomInfoPreloadModel4 = this.f;
            int subMode = roomInfoPreloadModel4 != null ? roomInfoPreloadModel4.getSubMode() : 1;
            RoomInfoPreloadModel roomInfoPreloadModel5 = this.f;
            audioMicroView2.C(roomMode, subMode, roomInfoPreloadModel5 != null ? roomInfoPreloadModel5.getSeatCount() : 11);
        }
        y9e y9eVar5 = this.i;
        y9eVar5.getClass();
        ((jb5) y9eVar5).w.getBtRoomMission().setClickCallBack(new sb0(this, i3));
        gva gvaVar = this.x1;
        if (gvaVar == null) {
            Intrinsics.h("_roomRedPackContainer");
            throw null;
        }
        gvaVar.b = new sb0(this, i2);
        p7().c = true;
        jb5 jb5Var2 = (jb5) this.i;
        if (jb5Var2 != null && (messageVpView = jb5Var2.r.getMessageVpView()) != null) {
            messageVpView.setOnScrollAlphaCallBack(new tb0(this, i));
        }
        y9e y9eVar6 = this.i;
        y9eVar6.getClass();
        ((jb5) y9eVar6).y.setTimeEndCallBack(new Function2(this) { // from class: ub0
            public final /* synthetic */ AudioRoomDetailsFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj, Object obj2) {
                int i4 = i;
                int i5 = 5;
                int i6 = 4;
                AudioRoomDetailsFragment audioRoomDetailsFragment = this.b;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                switch (i4) {
                    case 0:
                        String str = (String) obj2;
                        int i7 = AudioRoomDetailsFragment.C1;
                        if (audioRoomDetailsFragment.isAdded()) {
                            int i8 = 3;
                            if (zBooleanValue) {
                                String string = audioRoomDetailsFragment.getString(R.string.room_audio_pk_match_fail);
                                String string2 = audioRoomDetailsFragment.getString(R.string.room_audio_pk_match_fail_tip);
                                lc0 lc0Var = new lc0(audioRoomDetailsFragment, audioRoomDetailsFragment.getString(R.string.room_audio_pk_go_home), i8);
                                lc0 lc0Var2 = new lc0(audioRoomDetailsFragment, audioRoomDetailsFragment.getString(R.string.room_audio_pk_rematch), i6);
                                AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog2 = new AudioRoomPkOkCancelDialog2();
                                audioRoomPkOkCancelDialog2.g = lc0Var;
                                audioRoomPkOkCancelDialog2.f = lc0Var2;
                                Bundle bundle2 = new Bundle();
                                bundle2.putString("title", string);
                                bundle2.putString("tip", string2);
                                audioRoomPkOkCancelDialog2.setArguments(bundle2);
                                a0 childFragmentManager = audioRoomDetailsFragment.getChildFragmentManager();
                                childFragmentManager.getClass();
                                audioRoomPkOkCancelDialog2.show(childFragmentManager, "AudioRoomPkOkCancelDialog");
                            } else {
                                String string3 = audioRoomDetailsFragment.getString(R.string.room_audio_pk_user_rejected, new Object[]{str});
                                kc0 kc0Var = new kc0(audioRoomDetailsFragment.getString(R.string.ok), i8);
                                lc0 lc0Var3 = new lc0(audioRoomDetailsFragment, audioRoomDetailsFragment.getString(R.string.room_audio_pk_go_home), i5);
                                AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog3 = new AudioRoomPkOkCancelDialog2();
                                audioRoomPkOkCancelDialog3.g = kc0Var;
                                audioRoomPkOkCancelDialog3.f = lc0Var3;
                                Bundle bundle3 = new Bundle();
                                bundle3.putString("title", string3);
                                bundle3.putString("tip", (String) null);
                                audioRoomPkOkCancelDialog3.setArguments(bundle3);
                                a0 childFragmentManager2 = audioRoomDetailsFragment.getChildFragmentManager();
                                childFragmentManager2.getClass();
                                audioRoomPkOkCancelDialog3.show(childFragmentManager2, "AudioRoomPkOkCancelDialog");
                            }
                        }
                        break;
                    default:
                        long jLongValue = ((Long) obj2).longValue();
                        int i9 = AudioRoomDetailsFragment.C1;
                        if (audioRoomDetailsFragment.isAdded()) {
                            if (zBooleanValue) {
                                String string4 = audioRoomDetailsFragment.getString(R.string.room_audio_pk_match_cancel);
                                kc0 kc0Var2 = new kc0(audioRoomDetailsFragment.getString(R.string.cancel), i6);
                                mc0 mc0Var = new mc0(audioRoomDetailsFragment, audioRoomDetailsFragment.getString(R.string.confirm));
                                AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog4 = new AudioRoomPkOkCancelDialog2();
                                audioRoomPkOkCancelDialog4.g = kc0Var2;
                                audioRoomPkOkCancelDialog4.f = mc0Var;
                                Bundle bundle4 = new Bundle();
                                bundle4.putString("title", string4);
                                bundle4.putString("tip", (String) null);
                                audioRoomPkOkCancelDialog4.setArguments(bundle4);
                                a0 childFragmentManager3 = audioRoomDetailsFragment.getChildFragmentManager();
                                childFragmentManager3.getClass();
                                audioRoomPkOkCancelDialog4.show(childFragmentManager3, "AudioRoomPkOkCancelDialog");
                            } else {
                                String string5 = audioRoomDetailsFragment.getString(R.string.room_audio_pk_match_cancel2);
                                kc0 kc0Var3 = new kc0(audioRoomDetailsFragment.getString(R.string.cancel), i5);
                                nc0 nc0Var = new nc0(audioRoomDetailsFragment, jLongValue, audioRoomDetailsFragment.getString(R.string.confirm));
                                AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog5 = new AudioRoomPkOkCancelDialog2();
                                audioRoomPkOkCancelDialog5.g = kc0Var3;
                                audioRoomPkOkCancelDialog5.f = nc0Var;
                                Bundle bundle5 = new Bundle();
                                bundle5.putString("title", string5);
                                bundle5.putString("tip", (String) null);
                                audioRoomPkOkCancelDialog5.setArguments(bundle5);
                                a0 childFragmentManager4 = audioRoomDetailsFragment.getChildFragmentManager();
                                childFragmentManager4.getClass();
                                audioRoomPkOkCancelDialog5.show(childFragmentManager4, "AudioRoomPkOkCancelDialog");
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        });
        y9e y9eVar7 = this.i;
        y9eVar7.getClass();
        ((jb5) y9eVar7).y.setCancelCallBack(new Function2(this) { // from class: ub0
            public final /* synthetic */ AudioRoomDetailsFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj, Object obj2) {
                int i4 = i3;
                int i5 = 5;
                int i6 = 4;
                AudioRoomDetailsFragment audioRoomDetailsFragment = this.b;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                switch (i4) {
                    case 0:
                        String str = (String) obj2;
                        int i7 = AudioRoomDetailsFragment.C1;
                        if (audioRoomDetailsFragment.isAdded()) {
                            int i8 = 3;
                            if (zBooleanValue) {
                                String string = audioRoomDetailsFragment.getString(R.string.room_audio_pk_match_fail);
                                String string2 = audioRoomDetailsFragment.getString(R.string.room_audio_pk_match_fail_tip);
                                lc0 lc0Var = new lc0(audioRoomDetailsFragment, audioRoomDetailsFragment.getString(R.string.room_audio_pk_go_home), i8);
                                lc0 lc0Var2 = new lc0(audioRoomDetailsFragment, audioRoomDetailsFragment.getString(R.string.room_audio_pk_rematch), i6);
                                AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog2 = new AudioRoomPkOkCancelDialog2();
                                audioRoomPkOkCancelDialog2.g = lc0Var;
                                audioRoomPkOkCancelDialog2.f = lc0Var2;
                                Bundle bundle2 = new Bundle();
                                bundle2.putString("title", string);
                                bundle2.putString("tip", string2);
                                audioRoomPkOkCancelDialog2.setArguments(bundle2);
                                a0 childFragmentManager = audioRoomDetailsFragment.getChildFragmentManager();
                                childFragmentManager.getClass();
                                audioRoomPkOkCancelDialog2.show(childFragmentManager, "AudioRoomPkOkCancelDialog");
                            } else {
                                String string3 = audioRoomDetailsFragment.getString(R.string.room_audio_pk_user_rejected, new Object[]{str});
                                kc0 kc0Var = new kc0(audioRoomDetailsFragment.getString(R.string.ok), i8);
                                lc0 lc0Var3 = new lc0(audioRoomDetailsFragment, audioRoomDetailsFragment.getString(R.string.room_audio_pk_go_home), i5);
                                AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog3 = new AudioRoomPkOkCancelDialog2();
                                audioRoomPkOkCancelDialog3.g = kc0Var;
                                audioRoomPkOkCancelDialog3.f = lc0Var3;
                                Bundle bundle3 = new Bundle();
                                bundle3.putString("title", string3);
                                bundle3.putString("tip", (String) null);
                                audioRoomPkOkCancelDialog3.setArguments(bundle3);
                                a0 childFragmentManager2 = audioRoomDetailsFragment.getChildFragmentManager();
                                childFragmentManager2.getClass();
                                audioRoomPkOkCancelDialog3.show(childFragmentManager2, "AudioRoomPkOkCancelDialog");
                            }
                        }
                        break;
                    default:
                        long jLongValue = ((Long) obj2).longValue();
                        int i9 = AudioRoomDetailsFragment.C1;
                        if (audioRoomDetailsFragment.isAdded()) {
                            if (zBooleanValue) {
                                String string4 = audioRoomDetailsFragment.getString(R.string.room_audio_pk_match_cancel);
                                kc0 kc0Var2 = new kc0(audioRoomDetailsFragment.getString(R.string.cancel), i6);
                                mc0 mc0Var = new mc0(audioRoomDetailsFragment, audioRoomDetailsFragment.getString(R.string.confirm));
                                AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog4 = new AudioRoomPkOkCancelDialog2();
                                audioRoomPkOkCancelDialog4.g = kc0Var2;
                                audioRoomPkOkCancelDialog4.f = mc0Var;
                                Bundle bundle4 = new Bundle();
                                bundle4.putString("title", string4);
                                bundle4.putString("tip", (String) null);
                                audioRoomPkOkCancelDialog4.setArguments(bundle4);
                                a0 childFragmentManager3 = audioRoomDetailsFragment.getChildFragmentManager();
                                childFragmentManager3.getClass();
                                audioRoomPkOkCancelDialog4.show(childFragmentManager3, "AudioRoomPkOkCancelDialog");
                            } else {
                                String string5 = audioRoomDetailsFragment.getString(R.string.room_audio_pk_match_cancel2);
                                kc0 kc0Var3 = new kc0(audioRoomDetailsFragment.getString(R.string.cancel), i5);
                                nc0 nc0Var = new nc0(audioRoomDetailsFragment, jLongValue, audioRoomDetailsFragment.getString(R.string.confirm));
                                AudioRoomPkOkCancelDialog2 audioRoomPkOkCancelDialog5 = new AudioRoomPkOkCancelDialog2();
                                audioRoomPkOkCancelDialog5.g = kc0Var3;
                                audioRoomPkOkCancelDialog5.f = nc0Var;
                                Bundle bundle5 = new Bundle();
                                bundle5.putString("title", string5);
                                bundle5.putString("tip", (String) null);
                                audioRoomPkOkCancelDialog5.setArguments(bundle5);
                                a0 childFragmentManager4 = audioRoomDetailsFragment.getChildFragmentManager();
                                childFragmentManager4.getClass();
                                audioRoomPkOkCancelDialog5.show(childFragmentManager4, "AudioRoomPkOkCancelDialog");
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        });
        y9e y9eVar8 = this.i;
        y9eVar8.getClass();
        ((jb5) y9eVar8).y.setClickCallBack(new sb0(this, 3));
        y9e y9eVar9 = this.i;
        y9eVar9.getClass();
        ((jb5) y9eVar9).x.setOnClickListener(new View.OnClickListener() { // from class: vb0
            public final void onClick(View view2) {
                int i4 = AudioRoomDetailsFragment.C1;
                AudioRoomDetailsFragment audioRoomDetailsFragment = this.a;
                y9e y9eVar10 = audioRoomDetailsFragment.i;
                y9eVar10.getClass();
                ((jb5) y9eVar10).x.J(1);
                if (audioRoomDetailsFragment.b0 != audioRoomDetailsFragment.X || audioRoomDetailsFragment.Z <= 0 || audioRoomDetailsFragment.a0 == null) {
                    return;
                }
                AudioRoomDetailPresenter mvpPresenter = audioRoomDetailsFragment.getMvpPresenter();
                int i5 = audioRoomDetailsFragment.Z;
                long[] jArr = audioRoomDetailsFragment.a0;
                jArr.getClass();
                mvpPresenter.getClass();
                od0 od0Var = mvpPresenter.k;
                RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
                long roomId = currentRoomInfo2 != null ? currentRoomInfo2.getRoomId() : 0L;
                AvRoomAudioPkData avRoomAudioPkData = AvRoomAudioPkData.INSTANCE;
                long roomId2 = avRoomAudioPkData.getRoomId();
                VoicePkInfoBean voicePkInfoBean = avRoomAudioPkData.getVoicePkInfoBean();
                od0Var.c(roomId, roomId2, voicePkInfoBean != null ? voicePkInfoBean.getRunningRecordId() : 0, i5, jArr, new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.presenter.audio.AudioRoomDetailPresenter$sendPkProp$1
                    public final void onFailure(int i6, String str) {
                    }

                    public final void onSuccess(String str, Object obj) {
                    }
                });
            }
        });
        y9e y9eVar10 = this.i;
        y9eVar10.getClass();
        VideoEmojiClickLayout videoEmojiClickLayout = ((jb5) y9eVar10).f;
        y9e y9eVar11 = this.i;
        y9eVar11.getClass();
        videoEmojiClickLayout.a = ((jb5) y9eVar11).g;
        y9e y9eVar12 = this.i;
        y9eVar12.getClass();
        ((jb5) y9eVar12).w.getFloatLudoMini().setClickCallBack(new tb0(this, i3));
        y9e y9eVar13 = this.i;
        y9eVar13.getClass();
        ((jb5) y9eVar13).r.setSudGameHideEndCallBack(new sb0(this, 4));
        AudioMicroView audioMicroView3 = (AudioMicroView) J7();
        RecyclerView.RecycledViewPool recycledViewPool = this.q;
        recycledViewPool.getClass();
        b97 b97Var = audioMicroView3.i;
        b97Var.b.getMessageView().e(recycledViewPool);
        AudioMicVpLayout audioMicVpLayout = b97Var.b;
        audioMicVpLayout.g = recycledViewPool;
        if (audioMicVpLayout.b.S(1)) {
            audioMicVpLayout.a();
        }
    }

    @Override // defpackage.vc9
    public final void p0(boolean z) {
        long j = this.b;
        Long pKRoomId = AvRoomDataManager.get().getPKRoomId();
        pKRoomId.getClass();
        long jLongValue = pKRoomId.longValue();
        boolean zIsInPkLeft = AvRoomDataManager.get().isInPkLeft();
        Bundle bundleD = pze.d(j, "roomId");
        bundleD.putLong("otherRoomId", jLongValue);
        bundleD.putBoolean("isInPkLeft", zIsInPkLeft);
        bundleD.putBoolean("isLeft", z);
        AudioRoomPkSenderListTabDialog audioRoomPkSenderListTabDialog = new AudioRoomPkSenderListTabDialog();
        audioRoomPkSenderListTabDialog.setArguments(bundleD);
        showDialogFragment(audioRoomPkSenderListTabDialog);
    }

    @Override // defpackage.vc9
    public final void p4() {
        new VideoHelpDialog().show(getChildFragmentManager(), "VideoHelpDialog");
    }

    @Override // defpackage.n46
    public final void p5(IMAudioRoomQuizBean iMAudioRoomQuizBean) {
        AvRoomAudioPkData avRoomAudioPkData = AvRoomAudioPkData.INSTANCE;
        avRoomAudioPkData.setHasQuiz(iMAudioRoomQuizBean.getJoin());
        if (iMAudioRoomQuizBean.getEnable()) {
            avRoomAudioPkData.updateQuizTime(iMAudioRoomQuizBean.getTime());
            avRoomAudioPkData.updatePredictedDoing(iMAudioRoomQuizBean);
        }
        y9e y9eVar = this.i;
        y9eVar.getClass();
        ((jb5) y9eVar).r.J(iMAudioRoomQuizBean, iMAudioRoomQuizBean.getEnable());
        if (iMAudioRoomQuizBean.getEnable()) {
            int time = iMAudioRoomQuizBean.getTime();
            y9e y9eVar2 = this.i;
            y9eVar2.getClass();
            ((jb5) y9eVar2).j.setQuizTip(time);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ComingMsgView p7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).d;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final DragView q7() {
        jb5 jb5Var = (jb5) this.i;
        if (jb5Var != null) {
            return jb5Var.w.getBtSj();
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void q8(int i, long j) {
        if (this.i == null) {
            return;
        }
        GiftPagerSelector giftPagerSelectorA = Q7().a(w7());
        giftPagerSelectorA.setRoomLevel(this.d);
        giftPagerSelectorA.n0(i, j);
        giftPagerSelectorA.set_delegate(this);
        giftPagerSelectorA.d0();
    }

    @Override // defpackage.n46
    public final void queryIllegalSuccess(List list) {
        if (list == null || list.isEmpty()) {
            toast(R.string.room_anomaly_no_exception);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        long j = this.b;
        RoomExceptionUserDialog roomExceptionUserDialog = new RoomExceptionUserDialog();
        Bundle bundle = new Bundle();
        bundle.putLong("bundle_room_id", j);
        bundle.putParcelableArrayList("bundle_users", arrayList);
        roomExceptionUserDialog.setArguments(bundle);
        showDialogFragment(roomExceptionUserDialog);
    }

    @Override // defpackage.vc9
    public final void r0(int i) {
        IMChatRoomMember iMChatRoomMember;
        if (ChatUtil.checkBanned() || getMvpPresenter() == null) {
            return;
        }
        getMvpPresenter().getClass();
        RoomQueueInfo roomQueueInfoK = BaseRoomDetailPresenter.k(i);
        if (roomQueueInfoK == null || (iMChatRoomMember = roomQueueInfoK.mChatRoomMember) == null) {
            return;
        }
        BaseRoomDetailsFragment.v8(this, UiStateKt.toastDefault);
        String account = iMChatRoomMember.getAccount();
        account.getClass();
        String nick = iMChatRoomMember.getNick();
        nick.getClass();
        R7(account, nick);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final VideoEmojiShowLayout r7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).g;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final RightEnterLeftOutAnimLayout s7() {
        jb5 jb5Var = (jb5) this.i;
        if (jb5Var != null) {
            return jb5Var.h;
        }
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub t7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).i;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub u7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).L;
    }

    @Override // defpackage.u66
    public final void updateRoomLevelInfo(IMRoomLevelUpBean iMRoomLevelUpBean) {
        RoomMicStyleBean roomMicStyleBean = iMRoomLevelUpBean.usingMicStyle;
        if (roomMicStyleBean != null && !TextUtils.isEmpty(roomMicStyleBean.getPic())) {
            com.wooya.mobile.room.avroom.widget.micro.a aVarJ7 = J7();
            RoomMicStyleBean roomMicStyleBean2 = iMRoomLevelUpBean.usingMicStyle;
            String pic = roomMicStyleBean2 != null ? roomMicStyleBean2.getPic() : null;
            RoomMicStyleBean roomMicStyleBean3 = iMRoomLevelUpBean.usingMicStyle;
            aVarJ7.i(pic, roomMicStyleBean3 != null ? roomMicStyleBean3.getLockPic() : null);
        }
        if (iMRoomLevelUpBean.roomLv >= 7 && DemoCache.readAudienceRoomConfig().getRoomFloatShow() && !AvRoomDataManager.get().isMiniEnter()) {
            IMChatRoomMember roomUser = AvRoomDataManager.get().getRoomUser();
            String roomDuckweed = roomUser != null ? roomUser.getRoomDuckweed() : null;
            if (roomDuckweed == null || roomDuckweed.length() == 0) {
                ixa ixaVar = this.D;
                if (ixaVar == null) {
                    Intrinsics.h("_roomFloatScreenContainer");
                    throw null;
                }
                ViewStub viewStubT7 = t7();
                int i = FloatingScreenView.m;
                int i2 = fb9.N(iMRoomLevelUpBean.roomLv).d;
                if (ixaVar.a() == null) {
                    View viewInflate = viewStubT7.inflate();
                    FloatingScreenView floatingScreenView = viewInflate instanceof FloatingScreenView ? (FloatingScreenView) viewInflate : null;
                    if (floatingScreenView != null) {
                        ixaVar.a.setValue(ixaVar, ixa.b[0], floatingScreenView);
                    }
                }
                FloatingScreenView floatingScreenViewA = ixaVar.a();
                if (floatingScreenViewA != null) {
                    floatingScreenViewA.setShowTime(10000);
                }
                FloatingScreenView floatingScreenViewA2 = ixaVar.a();
                if (floatingScreenViewA2 != null) {
                    floatingScreenViewA2.setVisibility(0);
                    floatingScreenViewA2.i = System.currentTimeMillis();
                    floatingScreenViewA2.j = new int[]{i2};
                    c35 c35Var = floatingScreenViewA2.l;
                    floatingScreenViewA2.removeCallbacks(c35Var);
                    floatingScreenViewA2.postDelayed(c35Var, 666L);
                }
            }
        }
        c9(iMRoomLevelUpBean);
        if (Q7().d()) {
            GiftPagerSelector giftPagerSelectorA = Q7().a(w7());
            if (giftPagerSelectorA.Q()) {
                giftPagerSelectorA.setRoomLevel(this.d);
            }
        }
    }

    @Override // defpackage.vc9
    public final void v2() {
        IMChatRoomMember audioPkRoomUser = AvRoomDataManager.get().getAudioPkRoomUser();
        if (audioPkRoomUser == null || !(getActivity() instanceof RoomFrameLoopActivity)) {
            return;
        }
        RoomFrameLoopActivity activity = getActivity();
        RoomFrameLoopActivity roomFrameLoopActivity = activity instanceof RoomFrameLoopActivity ? activity : null;
        if (roomFrameLoopActivity != null) {
            roomFrameLoopActivity.M1(audioPkRoomUser.getLongAccount(), 3, audioPkRoomUser.getAvatar());
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftComboMissionTipBannerLayout v7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).k;
    }

    @Override // defpackage.n46
    public final void w0(AudioRoomQuizConfigBean audioRoomQuizConfigBean, boolean z) {
        PkQuizSelectDialog pkQuizSelectDialog = new PkQuizSelectDialog();
        Bundle bundle = new Bundle();
        bundle.putBoolean("left", z);
        bundle.putParcelable("response", audioRoomQuizConfigBean);
        pkQuizSelectDialog.setArguments(bundle);
        showDialogFragment(pkQuizSelectDialog);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub w7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).l;
    }

    @Override // defpackage.vc9
    public final void x3() {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        final AudioRoomDetailPresenter mvpPresenter = getMvpPresenter();
        od0 od0Var = mvpPresenter.k;
        HttpRequestCallBack<AudioRoomPropListBean> httpRequestCallBack = new HttpRequestCallBack<AudioRoomPropListBean>() { // from class: com.wooya.mobile.room.presenter.audio.AudioRoomDetailPresenter$fetchPkQuizConfig$2
            public final void onFailure(int i, String str) {
                AudioRoomDetailPresenter audioRoomDetailPresenter = mvpPresenter;
                n46 n46Var = (n46) audioRoomDetailPresenter.getMvpView();
                if (n46Var != null) {
                    n46Var.dismissDialog();
                }
                n46 n46Var2 = (n46) audioRoomDetailPresenter.getMvpView();
                if (n46Var2 != null) {
                    n46Var2.toast(str);
                }
            }

            public final void onSuccess(String str, Object obj) {
                AudioRoomPropListBean audioRoomPropListBean = (AudioRoomPropListBean) obj;
                AudioRoomDetailPresenter audioRoomDetailPresenter = mvpPresenter;
                n46 n46Var = (n46) audioRoomDetailPresenter.getMvpView();
                if (n46Var != null) {
                    n46Var.dismissDialog();
                }
                n46 n46Var2 = (n46) audioRoomDetailPresenter.getMvpView();
                if (n46Var2 != null) {
                    n46Var2.B4(audioRoomPropListBean);
                }
            }
        };
        od0Var.getRequest(UriProvider.roomPkPropGet(), od0Var.getDefaultParams(), httpRequestCallBack);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftSendComboMissionView x7() {
        jb5 jb5Var = (jb5) this.i;
        if (jb5Var != null) {
            return jb5Var.e;
        }
        return null;
    }

    @Override // defpackage.n46
    public final void y4(SudGameInfoBean sudGameInfoBean, DomiModularInfo domiModularInfo) {
        domiModularInfo.getClass();
        if (sudGameInfoBean == null) {
            return;
        }
        int status = sudGameInfoBean.getStatus();
        if (status != 0) {
            if (status == 1) {
                if (sudGameInfoBean.getCreateUid() != fo2.c(IAuthCore.class).getCurrentUid()) {
                    List<SudUserInfoBean> userList = sudGameInfoBean.getUserList();
                    if (userList != null && !userList.isEmpty()) {
                        Iterator it = userList.iterator();
                        while (it.hasNext()) {
                            if (((SudUserInfoBean) it.next()).getUid() == fo2.c(IAuthCore.class).getCurrentUid()) {
                            }
                        }
                    }
                    String gameMark = sudGameInfoBean.getGameMark();
                    GameConfigBean.Companion companion = GameConfigBean.Companion;
                    if (Intrinsics.b(gameMark, companion.getGAME_MARK_LUDO())) {
                        long j = this.b;
                        String gameMarkStr = domiModularInfo.getGameMarkStr();
                        String skipUrl = domiModularInfo.getSkipUrl();
                        gameMarkStr.getClass();
                        Bundle bundleH = ep.h(new Pair[]{new Pair("roomId", Long.valueOf(j)), new Pair("gameMark", gameMarkStr), new Pair("ludoGameId", skipUrl), new Pair("gameInfo", sudGameInfoBean)});
                        LudoWaitConfigDialog ludoWaitConfigDialog = new LudoWaitConfigDialog();
                        ludoWaitConfigDialog.setArguments(bundleH);
                        showDialogFragment(ludoWaitConfigDialog);
                        return;
                    }
                    if (Intrinsics.b(gameMark, companion.getGAME_MARK_DOMINO())) {
                        long j2 = this.b;
                        String gameMarkStr2 = domiModularInfo.getGameMarkStr();
                        String skipUrl2 = domiModularInfo.getSkipUrl();
                        gameMarkStr2.getClass();
                        Bundle bundleH2 = ep.h(new Pair[]{new Pair("roomId", Long.valueOf(j2)), new Pair("gameMark", gameMarkStr2), new Pair("ludoGameId", skipUrl2), new Pair("gameInfo", sudGameInfoBean)});
                        DominoWaitConfigDialog dominoWaitConfigDialog = new DominoWaitConfigDialog();
                        dominoWaitConfigDialog.setArguments(bundleH2);
                        showDialogFragment(dominoWaitConfigDialog);
                        return;
                    }
                    return;
                }
                long j3 = this.b;
                String gameMarkStr3 = domiModularInfo.getGameMarkStr();
                gameMarkStr3.getClass();
                Bundle bundleH3 = ep.h(new Pair[]{new Pair("roomId", Long.valueOf(j3)), new Pair("gameMark", gameMarkStr3), new Pair("gameInfo", sudGameInfoBean)});
                LudoPlayerLobbyDialog ludoPlayerLobbyDialog = new LudoPlayerLobbyDialog();
                ludoPlayerLobbyDialog.setArguments(bundleH3);
                ludoPlayerLobbyDialog.show(getChildFragmentManager(), "LudoPlayerLobbyDialog");
                return;
            }
            if (status == 2) {
                String gameMark2 = sudGameInfoBean.getGameMark();
                GameConfigBean.Companion companion2 = GameConfigBean.Companion;
                if (Intrinsics.b(gameMark2, companion2.getGAME_MARK_LUDO())) {
                    long j4 = this.b;
                    String gameMarkStr4 = domiModularInfo.getGameMarkStr();
                    String skipUrl3 = domiModularInfo.getSkipUrl();
                    gameMarkStr4.getClass();
                    Bundle bundleH4 = ep.h(new Pair[]{new Pair("roomId", Long.valueOf(j4)), new Pair("gameMark", gameMarkStr4), new Pair("ludoGameId", skipUrl3), new Pair("gameInfo", sudGameInfoBean)});
                    LudoWaitConfigDialog ludoWaitConfigDialog2 = new LudoWaitConfigDialog();
                    ludoWaitConfigDialog2.setArguments(bundleH4);
                    showDialogFragment(ludoWaitConfigDialog2);
                    return;
                }
                if (Intrinsics.b(gameMark2, companion2.getGAME_MARK_DOMINO())) {
                    long j5 = this.b;
                    String gameMarkStr5 = domiModularInfo.getGameMarkStr();
                    String skipUrl4 = domiModularInfo.getSkipUrl();
                    gameMarkStr5.getClass();
                    Bundle bundleH5 = ep.h(new Pair[]{new Pair("roomId", Long.valueOf(j5)), new Pair("gameMark", gameMarkStr5), new Pair("ludoGameId", skipUrl4), new Pair("gameInfo", sudGameInfoBean)});
                    DominoWaitConfigDialog dominoWaitConfigDialog2 = new DominoWaitConfigDialog();
                    dominoWaitConfigDialog2.setArguments(bundleH5);
                    showDialogFragment(dominoWaitConfigDialog2);
                    return;
                }
                return;
            }
            if (status != 3 && status != 4 && status != 5) {
                return;
            }
        }
        getMvpPresenter().getClass();
        if (!BaseRoomDetailPresenter.q() && !getMvpPresenter().o()) {
            String gameMarkStr6 = domiModularInfo.getGameMarkStr();
            gameMarkStr6.getClass();
            SudGoMyHomeDialog sudGoMyHomeDialog = new SudGoMyHomeDialog();
            Bundle bundle = new Bundle();
            bundle.putString("gameMark", gameMarkStr6);
            sudGoMyHomeDialog.setArguments(bundle);
            showDialogFragment(sudGoMyHomeDialog);
            return;
        }
        String gameMark3 = sudGameInfoBean.getGameMark();
        GameConfigBean.Companion companion3 = GameConfigBean.Companion;
        if (Intrinsics.b(gameMark3, companion3.getGAME_MARK_LUDO())) {
            long j6 = this.b;
            String gameMarkStr7 = domiModularInfo.getGameMarkStr();
            String skipUrl5 = domiModularInfo.getSkipUrl();
            LudoGameParamsBean canConf = sudGameInfoBean.getCanConf();
            if (canConf == null) {
                canConf = new LudoGameParamsBean(null, null, null, null, null, null, 0, 127, null);
            }
            LudoGameConfigBean baseConf = sudGameInfoBean.getBaseConf();
            gameMarkStr7.getClass();
            Bundle bundleH6 = ep.h(new Pair[]{new Pair("roomId", Long.valueOf(j6)), new Pair("gameMark", gameMarkStr7), new Pair("ludoGameId", skipUrl5), new Pair("configParams", canConf), new Pair("initConfig", baseConf)});
            LudoStartConfigDialog ludoStartConfigDialog = new LudoStartConfigDialog();
            ludoStartConfigDialog.setArguments(bundleH6);
            showDialogFragment(ludoStartConfigDialog);
            return;
        }
        if (Intrinsics.b(gameMark3, companion3.getGAME_MARK_DOMINO())) {
            long j7 = this.b;
            String gameMarkStr8 = domiModularInfo.getGameMarkStr();
            String skipUrl6 = domiModularInfo.getSkipUrl();
            LudoGameParamsBean canConf2 = sudGameInfoBean.getCanConf();
            if (canConf2 == null) {
                canConf2 = new LudoGameParamsBean(null, null, null, null, null, null, 0, 127, null);
            }
            LudoGameConfigBean baseConf2 = sudGameInfoBean.getBaseConf();
            gameMarkStr8.getClass();
            Bundle bundleH7 = ep.h(new Pair[]{new Pair("roomId", Long.valueOf(j7)), new Pair("gameMark", gameMarkStr8), new Pair("ludoGameId", skipUrl6), new Pair("configParams", canConf2), new Pair("initConfig", baseConf2)});
            DominoStartConfigDialog dominoStartConfigDialog = new DominoStartConfigDialog();
            dominoStartConfigDialog.setArguments(bundleH7);
            showDialogFragment(dominoStartConfigDialog);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final GiftLazyView y7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).m;
    }

    @Override // defpackage.n46
    public final void z2(SudGameInfoBean sudGameInfoBean, DomiModularInfo domiModularInfo) {
        if (sudGameInfoBean == null) {
            return;
        }
        String gameMark = sudGameInfoBean.getGameMark();
        if (gameMark == null) {
            gameMark = UiStateKt.toastDefault;
        }
        e9(gameMark, sudGameInfoBean, false);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final ViewStub z7() {
        y9e y9eVar = this.i;
        y9eVar.getClass();
        return ((jb5) y9eVar).M;
    }

        final /* synthetic */ class AnonymousClass15 extends FunctionReferenceImpl implements Function2<IMChatRoomMember, Integer, Unit> {
        public AnonymousClass15(Object obj) {
            super(2, obj, AudioRoomDetailsFragment.class, "onMovieFullscreenInviteMember", "onMovieFullscreenInviteMember(Lcom/tongdaxing/xchat_core/bean/IMChatRoomMember;I)V", 0);
        }

        public final void invoke(IMChatRoomMember iMChatRoomMember, int i) {
            iMChatRoomMember.getClass();
            AudioRoomDetailsFragment audioRoomDetailsFragment = (AudioRoomDetailsFragment) ((CallableReference) this).receiver;
            int i2 = AudioRoomDetailsFragment.C1;
            audioRoomDetailsFragment.getClass();
            AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
            RoomInfo currentRoomInfo = avRoomDataManager.getCurrentRoomInfo();
            if (currentRoomInfo == null || currentRoomInfo.getRoomId() != audioRoomDetailsFragment.b) {
                return;
            }
            if (avRoomDataManager.isRoomOwner() || avRoomDataManager.isRoomAdmin()) {
                if (avRoomDataManager.isOwner(iMChatRoomMember.getAccount())) {
                    audioRoomDetailsFragment.checkPermission(new xb0(audioRoomDetailsFragment, i, 14), R.string.ask_again, new String[]{"android.permission.RECORD_AUDIO"});
                    return;
                }
                String account = iMChatRoomMember.getAccount();
                account.getClass();
                Long lA0 = StringsKt.a0(account);
                if (lA0 != null) {
                    IMNetEaseManager.get().inviteMicroPhoneBySdk(lA0.longValue(), i, audioRoomDetailsFragment.b);
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((IMChatRoomMember) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

        final /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements Function2<yo8, MovieFullscreenMicAction, Unit> {
        public AnonymousClass13(Object obj) {
            super(2, obj, AudioRoomDetailsFragment.class, "onMovieFullscreenMicAction", "onMovieFullscreenMicAction(Lcom/wooya/mobile/room/avroom/fullscreen/MovieFullscreenMicItem;Lcom/wooya/mobile/room/avroom/fullscreen/MovieFullscreenMicAction;)V", 0);
        }

        public final void invoke(yo8 yo8Var, MovieFullscreenMicAction movieFullscreenMicAction) {
            go8 go8Var;
            yo8Var.getClass();
            movieFullscreenMicAction.getClass();
            AudioRoomDetailsFragment audioRoomDetailsFragment = (AudioRoomDetailsFragment) ((CallableReference) this).receiver;
            int i = AudioRoomDetailsFragment.C1;
            audioRoomDetailsFragment.getClass();
            AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
            int i2 = yo8Var.c;
            RoomQueueInfo roomQueueMemberInfoByMicPosition = avRoomDataManager.getRoomQueueMemberInfoByMicPosition(i2);
            IMChatRoomMember chatRoomMember = roomQueueMemberInfoByMicPosition != null ? roomQueueMemberInfoByMicPosition.getChatRoomMember() : null;
            int i3 = 0;
            switch (jc0.a[movieFullscreenMicAction.ordinal()]) {
                case 1:
                    audioRoomDetailsFragment.checkPermission(new wb0(audioRoomDetailsFragment, yo8Var), R.string.ask_again, new String[]{"android.permission.RECORD_AUDIO"});
                    break;
                case 2:
                    e.c().b.onClick();
                    break;
                case 3:
                    if (chatRoomMember != null) {
                        e.e(chatRoomMember.getLongAccount()).b.onClick();
                    }
                    break;
                case 4:
                    if (!AudioRoomDetailsFragment.R8(yo8Var)) {
                        BaseRoomDetailPresenter mvpPresenter = audioRoomDetailsFragment.getMvpPresenter();
                        mvpPresenter.getClass();
                        mvpPresenter.s(i2, false, null);
                    } else {
                        if (!AvRoomDataManager.get().isLocalMute()) {
                            audioRoomDetailsFragment.getMvpPresenter().getClass();
                            BaseRoomDetailPresenter.y();
                        }
                        audioRoomDetailsFragment.h8("movieFullscreenMute");
                    }
                    break;
                case 5:
                    if (!AudioRoomDetailsFragment.R8(yo8Var)) {
                        BaseRoomDetailPresenter mvpPresenter2 = audioRoomDetailsFragment.getMvpPresenter();
                        mvpPresenter2.getClass();
                        mvpPresenter2.s(i2, true, null);
                    } else {
                        audioRoomDetailsFragment.checkPermission(new wb0(yo8Var, audioRoomDetailsFragment), R.string.ask_again, new String[]{"android.permission.RECORD_AUDIO"});
                    }
                    break;
                case 6:
                    audioRoomDetailsFragment.getMvpPresenter().r(i2, true);
                    break;
                case 7:
                    audioRoomDetailsFragment.getMvpPresenter().r(i2, false);
                    break;
                case 8:
                    c cVar = audioRoomDetailsFragment.c0;
                    if (cVar != null && (go8Var = cVar.h) != null && cVar.g.b && cVar.j == null && ((List) go8Var.n.invoke(yo8Var)).contains(MovieFullscreenMicAction.INVITE)) {
                        long jLongValue = ((Number) go8Var.a.invoke()).longValue();
                        wo8 wo8Var = new wo8(cVar.a, jLongValue, yo8Var.c, new io8(jLongValue, i3, cVar), new ie6(12, cVar, yo8Var), new bw7(cVar, 16));
                        cVar.j = wo8Var;
                        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
                        ih7 ih7Var = go8Var.b;
                        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
                        cVar.k = CoroutineScopeExtKt.launchIo$default(ih7Var, (dp2) null, new MovieFullscreenCoordinator$showMicInvite$$inlined$observeRoomEvent$1(jLongValue, null, wo8Var), 1, (Object) null);
                        cVar.e.removeCallbacks(cVar.C);
                        cVar.b.addView(wo8Var, new kj2(-1, -1));
                        wo8Var.setElevation(3.0f);
                        LinearLayout linearLayout = wo8Var.f.d;
                        if (!linearLayout.isLaidOut() || linearLayout.isLayoutRequested()) {
                            linearLayout.addOnLayoutChangeListener(new se(wo8Var, 3));
                        } else if (!wo8Var.k) {
                            linearLayout.setTranslationX(linearLayout.getWidth());
                            linearLayout.animate().translationX(0.0f).setDuration(220L).start();
                        }
                        wo8Var.d(true);
                        break;
                    }
                    break;
                default:
                    bl2.c();
                    break;
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((yo8) obj, (MovieFullscreenMicAction) obj2);
            return Unit.a;
        }
    }
}
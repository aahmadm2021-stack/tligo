package com.wooya.mobile.room.avroom.fragment.video;

import com.wooya.mobile.R;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import com.juxiao.androidx.widget.DrawableTextView;
import com.netease.nimlib.sdk.auth.ClientType;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.AppGlobalVariableKt;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.gift.IGiftCore;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomVideoTeamPkData;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.bean.HourCharmRankInfo;
import com.tongdaxing.xchat_core.room.bean.LuckyPoundBannerInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.room.bean.mission.VideoMissionIconBean;
import com.tongdaxing.xchat_core.room.bean.pk.PkValueInfo;
import com.tongdaxing.xchat_core.room.bean.sticker.IMVideoStickerBean;
import com.tongdaxing.xchat_core.room.bean.sticker.VideoStickerBean;
import com.tongdaxing.xchat_core.room.bean.sticker.VideoStickerChangeBean;
import com.tongdaxing.xchat_core.room.bean.wishgift.WishGiftListConfigBean;
import com.tongdaxing.xchat_core.room.bean.wishgift.WishGiftTargetConfigBean;
import com.tongdaxing.xchat_core.room.im.pks.IMRoomVideoPKDetailInfoBean;
import com.tongdaxing.xchat_core.room.im.pks.IMRoomVideoPKMemberInfoBean;
import com.tongdaxing.xchat_core.room.im.pks.IMRoomVideoPKOverBean;
import com.tongdaxing.xchat_core.room.im.pks.IMRoomVideoPKReadyInfoBean;
import com.tongdaxing.xchat_core.room.im.pks.IMRoomVideoPKResultBean;
import com.tongdaxing.xchat_core.room.im.pks.IMRoomVideoPKScoreChangeBean;
import com.tongdaxing.xchat_core.room.im.pks.IMRoomVideoPKStartTipBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.vip.VipDetailInfo;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_core.view.VipNameView;
import com.tongdaxing.xchat_framework.util.config.SpEvent;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.room.avroom.activity.RoomFinishedActivity;
import com.wooya.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity;
import com.wooya.mobile.room.avroom.dialog.check.LiveCheckWarnDialog;
import com.wooya.mobile.room.avroom.dialog.contribute.RoomContributeListDialog;
import com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment;
import com.wooya.mobile.room.avroom.fragment.video.VideoRoomDetailsFragment;
import com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog;
import com.wooya.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.wooya.mobile.room.avroom.widget.micro.NewVideoMicroView;
import com.wooya.mobile.room.avroom.widget.micro.TeamPkDetailView;
import com.wooya.mobile.room.avroom.widget.micro.d;
import com.wooya.mobile.room.avroom.widget.msg.MessageView;
import com.wooya.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.wooya.mobile.room.avroom.widget.online.VideoOnlineMembersView$bindRoom$$inlined$observeRoomEvent$1;
import com.wooya.mobile.room.avroom.widget.pk.PkPageDetailView;
import com.wooya.mobile.room.avroom.widget.room.RoomMissionUpdateView;
import com.wooya.mobile.room.avroom.widget.wishgift.WishGiftListRoomView;
import com.wooya.mobile.room.avroom.widget.wishgift.WishGiftTargetRoomView;
import com.wooya.mobile.room.gift.widget.GiftPagerSelector;
import com.wooya.mobile.room.pks.dialog.VideoTeamPKResultDialog;
import com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog;
import com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.wooya.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.wooya.mobile.room.sticker.view.VideoStickerLayout;
import com.wooya.mobile.room.wishgift.WishGiftGiftMainDialog;
import com.wooya.mobile.room.wishgift.WishGiftGiftMainUserDialog;
import com.wooya.mobile.room.wishgift.WishGiftTargetEditDialog;
import com.wooya.mobile.ui.widget.view.CircleImageView;
import com.wooya.mobile.ui.widget.view.CustomSvgaView;
import com.wooya.mobile.ui.widget.view.VipIdView;
import defpackage.b12;
import defpackage.b5e;
import defpackage.b6e;
import defpackage.e6e;
import defpackage.h76;
import defpackage.jq2;
import defpackage.ju9;
import defpackage.li8;
import defpackage.ni8;
import defpackage.o0b;
import defpackage.pyc;
import defpackage.q4e;
import defpackage.rm7;
import defpackage.s1d;
import defpackage.s8e;
import defpackage.t2e;
import defpackage.uwd;
import defpackage.w2b;
import defpackage.x25;
import defpackage.y25;
import defpackage.y4e;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import y9e;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Self / Owner View, Video Live Room (Camera / Stream), Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted, PK Team Leader vs Challenger, VIP / Noble / CP Couple / Paid Access
 * Self / Owner View Signals: getCurrentUserId
 * Domain Role Signals: micPosition, isRoomOwner, LiveCheckWarnDialog, liveCheckWarnDialog, TeamPkDetailView, teamPkDetailViewU8, teamPkDetailViewU9, teamPkDetailViewU10
 * Key Role Branches:
 *   - L440 [VIP / CP / Paid]: if ((vipGrade <= 5 || vipGrade > 10) && ((idFrame = iMChatRoomMember.getIdFrame()) == null || id
 *   - L700 [PK Role]: if (teamPkDetailViewU11 != null) {
 *   - L743 [Host / Master / Slave]: if (Integer.MIN_VALUE != micPosition && ((micPosition == -1 || micPosition == 1) && i4 == 2 && i
 *   - L773 [PK Role]: if (iMRoomVideoPKStartTipBean != null && (teamPkDetailViewU8 = U8()) != null) {
 *   - L780 [PK Role]: if (iMRoomVideoPKStartTipBean != null && (teamPkDetailViewU9 = U8()) != null) {
 */

public abstract class VideoRoomDetailsFragment<VB extends y9e> extends BaseRoomDetailsFragment<VB, h76, VideoRoomDetailPresenter> implements h76, ni8, t2e, b5e, rm7, ju9, q4e {
    public static final /* synthetic */ int b0 = 0;
    public x25 S;
    public o0b T;
    public b12 U;
    public li8 V;
    public w2b W;
    public nq6 X;
    public long Y;
    public LiveCheckWarnDialog a0;
    public final String R = "VideoRoomDetailsFragment";
    public final e6e Z = new e6e(this);

    @Override // defpackage.h76
    public final void A3(WishGiftTargetConfigBean wishGiftTargetConfigBean) {
        WishGiftTargetRoomView wishGiftTargetRoomViewX8 = X8();
        if (wishGiftTargetRoomViewX8 != null) {
            wishGiftTargetRoomViewX8.setData(wishGiftTargetConfigBean);
        }
    }

    @Override // defpackage.vc9
    public void H4(long j, int i, IMChatRoomMember iMChatRoomMember) {
        if (iMChatRoomMember == null) {
            return;
        }
        String account = iMChatRoomMember.getAccount();
        account.getClass();
        D8(Integer.parseInt(account));
    }

    @Override // defpackage.h76
    public final void I6() {
        long j = this.Y;
        if (j > 3) {
            AvRoomVideoTeamPkData.INSTANCE.close(this.b);
            return;
        }
        this.Y = j + 1;
        nq6 nq6Var = this.X;
        if (nq6Var != null) {
            nq6Var.cancel((CancellationException) null);
        }
        if (TextUtils.isEmpty(AvRoomVideoTeamPkData.INSTANCE.getMatchId())) {
            return;
        }
        this.X = CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new VideoRoomDetailsFragment$updateTeamPKInfoFail$1(this, null), 1, (Object) null);
    }

    public final void K8() {
        String avatar;
        long j;
        long j2;
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI != null) {
            long roomId = roomInfoI.getRoomId();
            long uid = roomInfoI.getUid();
            avatar = roomInfoI.getAvatar();
            j2 = uid;
            j = roomId;
        } else {
            avatar = UiStateKt.toastDefault;
            j = 0;
            j2 = 0;
        }
        String str = avatar;
        getMvpPresenter().g();
        if (j <= 0 || j2 <= 0) {
            finish();
            return;
        }
        int i = VideoRoomMasterFinishedActivity.d;
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        r10.q0(context, j, j2, str);
        finish();
    }

    public ViewGroup L8() {
        return null;
    }

    public abstract DrawableTextView M8();

    @Override // defpackage.h76
    public final void N1(WishGiftListConfigBean wishGiftListConfigBean) {
        WishGiftListRoomView wishGiftListRoomViewW8 = W8();
        if (wishGiftListRoomViewW8 != null) {
            wishGiftListRoomViewW8.setData(wishGiftListConfigBean);
        }
    }

    public abstract ViewStub N8();

    @Override // defpackage.h76
    public final void O5(VideoStickerChangeBean videoStickerChangeBean) {
        Float fG;
        Float fG2;
        VideoStickerLayout videoStickerLayoutV8 = V8();
        if (videoStickerLayoutV8 != null) {
            q2c q2cVar = videoStickerLayoutV8.e;
            List<VideoStickerBean> configs = videoStickerChangeBean != null ? videoStickerChangeBean.getConfigs() : null;
            if (configs == null || configs.isEmpty()) {
                return;
            }
            videoStickerLayoutV8.a();
            System.currentTimeMillis();
            q2cVar.clear();
            videoStickerChangeBean.getClass();
            for (VideoStickerBean videoStickerBean : videoStickerChangeBean.getConfigs()) {
                int id = videoStickerBean.getId();
                int type = videoStickerBean.getType();
                String text = videoStickerBean.getText();
                String pasterUrl = videoStickerBean.getPasterUrl();
                String xindex = videoStickerBean.getXindex();
                float fFloatValue = 0.0f;
                int iFloatValue = (int) (((xindex == null || (fG2 = kotlin.text.c.g(xindex)) == null) ? 0.0f : fG2.floatValue()) * videoStickerLayoutV8.getWidth());
                String yindex = videoStickerBean.getYindex();
                if (yindex != null && (fG = kotlin.text.c.g(yindex)) != null) {
                    fFloatValue = fG.floatValue();
                }
                q2cVar.add(new s8e(id, type, iFloatValue, (int) (fFloatValue * videoStickerLayoutV8.getHeight()), pasterUrl, text, videoStickerBean.getLeft(), videoStickerBean.getRight(), videoStickerBean.getTop(), videoStickerBean.getBottom()));
            }
            videoStickerLayoutV8.c();
        }
    }

    public abstract VideoOnlineMembersView O8();

    public ViewStub P8() {
        return null;
    }

    public abstract DrawableTextView Q8();

    public RecycledImageView R8() {
        return null;
    }

    public abstract ViewStub S8();

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void T7() {
        super.T7();
        if (AvRoomDataManager.get().isVideoLiveRoom()) {
            int i = 6;
            int i2 = 7;
            int i3 = 8;
            io.reactivex.internal.operators.single.c cVar = new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(new wxb(Boolean.TRUE).f(CoroutineThread.getRxJavaIo()), new uwd(new b6e(this, i), i2), 0), new uwd(new b6e(this, i3), i3), 0);
            int i4 = 9;
            io.reactivex.internal.operators.single.c cVar2 = new io.reactivex.internal.operators.single.c(cVar, new uwd(new b6e(this, i4), i4), 0);
            int i5 = 10;
            io.reactivex.internal.operators.single.c cVar3 = new io.reactivex.internal.operators.single.c(cVar2, new uwd(new b6e(this, i5), i5), 0);
            ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new uwd(new y4e(1), 11), new uwd(new b6e(this, i2), i));
            cVar3.d(consumerSingleObserver);
            addDisposable(consumerSingleObserver);
        }
    }

    public abstract RecycledImageView T8();

    public TeamPkDetailView U8() {
        return null;
    }

    public VideoStickerLayout V8() {
        return null;
    }

    public WishGiftListRoomView W8() {
        return null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment, defpackage.u66
    public final void X2(boolean z) {
        this.l = z;
        MicroUserInfoView microUserInfoViewA = Z8().a();
        if (microUserInfoViewA != null) {
            microUserInfoViewA.setAttention(z);
        }
    }

    public WishGiftTargetRoomView X8() {
        return null;
    }

    @Override // defpackage.h76
    public final void Y1(VideoMissionIconBean videoMissionIconBean) {
        e9(videoMissionIconBean);
    }

    public final b12 Y8() {
        b12 b12Var = this.U;
        if (b12Var != null) {
            return b12Var;
        }
        Intrinsics.h("_clearSreenPoint");
        throw null;
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public void Z6(long j) {
        super.Z6(j);
        VideoOnlineMembersView videoOnlineMembersViewO8 = O8();
        videoOnlineMembersViewO8.getClass();
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        np2 np2VarD = ep.D(videoOnlineMembersViewO8);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(np2VarD, (dp2) null, new VideoOnlineMembersView$bindRoom$$inlined$observeRoomEvent$1(j, null, videoOnlineMembersViewO8), 1, (Object) null);
        MessageView messageViewI7 = I7();
        if (messageViewI7 != null) {
            messageViewI7.c(j);
        }
    }

    public final li8 Z8() {
        li8 li8Var = this.V;
        if (li8Var != null) {
            return li8Var;
        }
        Intrinsics.h("_microInfo");
        throw null;
    }

    public final w2b a9() {
        w2b w2bVar = this.W;
        if (w2bVar != null) {
            return w2bVar;
        }
        Intrinsics.h("_pkPageDetailView");
        throw null;
    }

    public final void b9() {
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI == null) {
            return;
        }
        D8(roomInfoI.getUid());
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public void c8(RoomInfo roomInfo, boolean z) {
        String idFrame;
        String str;
        super.c8(roomInfo, z);
        if (this.g || this.i == null) {
            return;
        }
        String initTeamPkMatchId = AvRoomDataManager.get().getInitTeamPkMatchId();
        nq6 nq6Var = this.X;
        if (nq6Var != null) {
            nq6Var.cancel((CancellationException) null);
        }
        if (!TextUtils.isEmpty(initTeamPkMatchId)) {
            getMvpPresenter().o0(initTeamPkMatchId);
        }
        li8 li8VarZ8 = Z8();
        ViewStub viewStubN8 = N8();
        viewStubN8.getClass();
        if (li8VarZ8.a() == null) {
            MicroUserInfoView microUserInfoViewInflate = viewStubN8.inflate();
            MicroUserInfoView microUserInfoView = microUserInfoViewInflate instanceof MicroUserInfoView ? microUserInfoViewInflate : null;
            if (microUserInfoView != null) {
                li8VarZ8.a.setValue(li8VarZ8, li8.b[0], microUserInfoView);
            }
        }
        MicroUserInfoView microUserInfoViewA = li8VarZ8.a();
        if (microUserInfoViewA != null) {
            microUserInfoViewA.I(this);
            m57 m57Var = microUserInfoViewA.b;
            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
            if (currentRoomInfo != null) {
                if (currentRoomInfo.isGameRoom()) {
                    m57Var.k.setText(StringUtils.isNotEmpty(currentRoomInfo.getTitle()) ? currentRoomInfo.getTitle() : currentRoomInfo.getNick());
                    com.tongdaxing.erban.libcommon.glide.a.g(m57Var.a, currentRoomInfo.getAvatar(), false, 0, 6);
                    m57Var.i.setText("ID:" + currentRoomInfo.getErbanNo());
                } else {
                    RoomQueueInfo roomQueueMemberInfoByAccount = AvRoomDataManager.get().getRoomQueueMemberInfoByAccount(String.valueOf(currentRoomInfo.getUid()));
                    IMChatRoomMember iMChatRoomMember = roomQueueMemberInfoByAccount != null ? roomQueueMemberInfoByAccount.mChatRoomMember : null;
                    if (iMChatRoomMember == null) {
                        m57Var.k.setVip(0);
                    } else {
                        CircleImageView circleImageView = m57Var.a;
                        VipIdView vipIdView = m57Var.j;
                        VipNameView vipNameView = m57Var.k;
                        RecycledImageView recycledImageView = m57Var.e;
                        AppCompatTextView appCompatTextView = m57Var.i;
                        CustomSvgaView customSvgaView = m57Var.h;
                        com.tongdaxing.erban.libcommon.glide.a.g(circleImageView, iMChatRoomMember.getAvatar(), false, 0, 6);
                        if (currentRoomInfo.isVideoRoom()) {
                            vipNameView.setText(currentRoomInfo.getNick());
                        } else {
                            vipNameView.setText(StringUtils.isNotEmpty(currentRoomInfo.getTitle()) ? currentRoomInfo.getTitle() : currentRoomInfo.getNick());
                        }
                        VipDetailInfo vip = iMChatRoomMember.getVip();
                        int vipGrade = vip != null ? vip.getVipGrade() : 0;
                        vipNameView.setVip(vipGrade);
                        appCompatTextView.setText("ID:" + currentRoomInfo.getErbanNo());
                        if ((vipGrade <= 5 || vipGrade > 10) && ((idFrame = iMChatRoomMember.getIdFrame()) == null || idFrame.length() == 0)) { // [ROLE: VIP / CP / Paid]
                            CommonViewExtKt.setVisible(appCompatTextView);
                            CommonViewExtKt.setGone(vipIdView);
                        } else {
                            CommonViewExtKt.setInvisible(appCompatTextView);
                            CommonViewExtKt.setVisible(vipIdView);
                            m57Var.j.I(currentRoomInfo.getErbanNo(), R.dimen.dp_9, vipGrade, iMChatRoomMember.getIdFrame());
                        }
                        if (StringUtils.isNotEmpty(iMChatRoomMember.getHeadwearVggUrl())) {
                            if (((SVGAImageView) customSvgaView).b && Intrinsics.b(customSvgaView.getTag(), iMChatRoomMember.getHeadwearVggUrl())) {
                                wt6.F("MicroUserInfoView", "同一个，不再进行渲染。", new long[]{701, 1002});
                            } else {
                                customSvgaView.setTag(iMChatRoomMember.getHeadwearVggUrl());
                                ImgExtKt.loadByListValue(recycledImageView, iMChatRoomMember.getHeadwearUrl(), false);
                                customSvgaView.v(DESUtils.DESAndBase64DecryptByCar(iMChatRoomMember.getHeadwearVggUrl()), iMChatRoomMember.getCustomizeHeadwear());
                            }
                            str = null;
                        } else {
                            ImgExtKt.loadByListValue(recycledImageView, iMChatRoomMember.getHeadwearUrl(), true);
                            customSvgaView.getClass();
                            str = null;
                            a9b.d(customSvgaView, (String) null);
                        }
                        RecycledImageView recycledImageView2 = m57Var.f;
                        VipDetailInfo vip2 = iMChatRoomMember.getVip();
                        ImgExtKt.loadNobleIcon(recycledImageView2, vip2 != null ? vip2.getVipPic() : str);
                    }
                }
            }
        }
        f9(roomInfo);
        VideoOnlineMembersView videoOnlineMembersViewO8 = O8();
        videoOnlineMembersViewO8.getClass();
        videoOnlineMembersViewO8.a.b.setText(String.valueOf(roomInfo.getOnlineNum()));
        videoOnlineMembersViewO8.c();
        Q8().setText(String.valueOf(roomInfo.getReceiveSum()));
        i8(-2, -1L);
        if (this.M == 6) {
            SparseArray sparseArray = new SparseArray(1);
            sparseArray.put(-1, new Point(n10.I(getContext(), 30.0f), n10.I(getContext(), 30.0f)));
            AvRoomDataManager.get().setMicPoint(sparseArray);
        }
        PkValueInfo pkInfo = AvRoomDataManager.get().getPkInfo();
        if (pkInfo == null || AvRoomDataManager.get().hasNoMemberInPk()) {
            return;
        }
        PkPageDetailView pkPageDetailViewA = a9().a(P8());
        if (pkPageDetailViewA != null) {
            pkPageDetailViewA.M(this);
        }
        PkPageDetailView pkPageDetailViewA2 = a9().a(P8());
        if (pkPageDetailViewA2 != null) {
            pkPageDetailViewA2.Q(pkInfo);
        }
    }

    public final void c9(int i) {
        wt6.Y(this.R, zk3.l(getMvpPresenter().getCurrentUserId(), "OnMicroItemClickListener onDownMicBtnClick --> CURRENT : ", "."), new long[]{701, 400});
        getMvpPresenter().getClass();
        IMNetEaseManager.get().downMicroPhoneBySdk(i, (mi1) null);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void e7() {
        VideoOnlineMembersView videoOnlineMembersViewO8 = O8();
        if (videoOnlineMembersViewO8 != null) {
            videoOnlineMembersViewO8.f = true;
            videoOnlineMembersViewO8.c();
        }
    }

    public final void e9(VideoMissionIconBean videoMissionIconBean) {
        if (this.M == 7) {
            T8().setImageDrawable((Drawable) null);
            CommonViewExtKt.setGone(T8());
            return;
        }
        com.tongdaxing.erban.libcommon.glide.a.q(T8(), videoMissionIconBean.getStarIcon());
        CommonViewExtKt.setVisible(T8());
        li8 li8VarZ8 = Z8();
        ViewStub viewStubN8 = N8();
        viewStubN8.getClass();
        if (li8VarZ8.a() == null) {
            View viewInflate = viewStubN8.inflate();
            MicroUserInfoView microUserInfoView = viewInflate instanceof MicroUserInfoView ? (MicroUserInfoView) viewInflate : null;
            if (microUserInfoView != null) {
                li8VarZ8.a.setValue(li8VarZ8, li8.b[0], microUserInfoView);
            }
        }
        MicroUserInfoView microUserInfoViewA = li8VarZ8.a();
        if (microUserInfoViewA != null) {
            boolean zIsEmpty = TextUtils.isEmpty(videoMissionIconBean.getRoomOuterIcon());
            m57 m57Var = microUserInfoViewA.b;
            if (zIsEmpty) {
                CommonViewExtKt.setVisible(m57Var.b);
                CommonViewExtKt.setGone(m57Var.c);
                return;
            }
            View view = m57Var.b;
            AppCompatImageView appCompatImageView = m57Var.c;
            CommonViewExtKt.setGone(view);
            CommonViewExtKt.setVisible(appCompatImageView);
            com.tongdaxing.erban.libcommon.glide.a.q(appCompatImageView, videoMissionIconBean.getRoomOuterIcon());
        }
    }

    /* JADX WARN: Code duplicated, block: B:201:0x031e  */
    /* JADX WARN: Code duplicated, block: B:329:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:330:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:332:0x05f7  */
    /* JADX WARN: Instruction removed from duplicated block: B:332:0x05f7, please report this as an issue */
    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public void f8(RoomEvent roomEvent) {
        String account;
        Long lA0;
        PkPageDetailView pkPageDetailViewA;
        Float fG;
        Float fG2;
        RoomInfoPreloadModel roomInfoPreloadModel;
        RoomInfo roomInfoI;
        IMRoomVideoPKStartTipBean iMRoomVideoPKStartTipBean;
        x25 x25Var;
        com.wooya.mobile.room.avroom.widget.micro.c cVarC;
        d dVar;
        TeamPkDetailView teamPkDetailViewU8;
        TeamPkDetailView teamPkDetailViewU9;
        TeamPkDetailView teamPkDetailViewU10;
        super.f8(roomEvent);
        if (roomEvent == null || getMvpPresenter() == null) {
            return;
        }
        int event = roomEvent.getEvent();
        long jLongValue = 0;
        if (event == 2) {
            if (!TextUtils.isEmpty(roomEvent.getReason_msg())) {
                toast(roomEvent.getReason_no() + ":" + roomEvent.getReason_msg());
            }
            Long roomId = roomEvent.getRoomId();
            roomId.getClass();
            long jLongValue2 = roomId.longValue();
            account = roomEvent.getAccount();
            if (account != null && (lA0 = StringsKt.a0(account)) != null) {
                jLongValue = lA0.longValue();
            }
            int i = VideoRoomMasterFinishedActivity.d;
            Context context = ((BaseMvpFragment) this).mContext;
            context.getClass();
            r10.q0(context, jLongValue2, jLongValue, UiStateKt.toastDefault);
            finish();
        } else if (event == 4 || event == 6) {
            getMvpPresenter().getClass();
            X1();
        } else if (event == 150) {
            WishGiftListRoomView wishGiftListRoomViewW8 = W8();
            if (wishGiftListRoomViewW8 != null) {
                wishGiftListRoomViewW8.setData(AvRoomDataManager.get().getWishGiftListConfigBean());
            }
            WishGiftTargetRoomView wishGiftTargetRoomViewX8 = X8();
            if (wishGiftTargetRoomViewX8 != null) {
                wishGiftTargetRoomViewX8.setData(AvRoomDataManager.get().getWishGiftTargetConfigBean());
            }
        } else if (event == 151) {
            VideoStickerLayout videoStickerLayoutV8 = V8();
            if (videoStickerLayoutV8 != null) {
                List<IMVideoStickerBean> videoStickerBeans = roomEvent.getVideoStickerBeans();
                videoStickerBeans.getClass();
                q2c q2cVar = videoStickerLayoutV8.e;
                if (!videoStickerLayoutV8.h) {
                    videoStickerLayoutV8.a();
                    System.currentTimeMillis();
                    q2cVar.clear();
                    for (IMVideoStickerBean iMVideoStickerBean : videoStickerBeans) {
                        int id = iMVideoStickerBean.getId();
                        int type = iMVideoStickerBean.getType();
                        String text = iMVideoStickerBean.getText();
                        String pasterUrl = iMVideoStickerBean.getPasterUrl();
                        String xindex = iMVideoStickerBean.getXindex();
                        float fFloatValue = 0.0f;
                        int iFloatValue = (int) (((xindex == null || (fG2 = kotlin.text.c.g(xindex)) == null) ? 0.0f : fG2.floatValue()) * videoStickerLayoutV8.getWidth());
                        String yindex = iMVideoStickerBean.getYindex();
                        if (yindex != null && (fG = kotlin.text.c.g(yindex)) != null) {
                            fFloatValue = fG.floatValue();
                        }
                        q2cVar.add(new s8e(id, type, iFloatValue, (int) (fFloatValue * videoStickerLayoutV8.getHeight()), pasterUrl, text, iMVideoStickerBean.getLeft(), iMVideoStickerBean.getRight(), iMVideoStickerBean.getTop(), iMVideoStickerBean.getBottom()));
                    }
                }
            }
        } else if (event == 6) {
            getMvpPresenter().getClass();
            X1();
        } else if (event == 35) {
            IMChatRoomMember imChatRoomMember = roomEvent.getChatRoomMessage().getImChatRoomMember();
            if (imChatRoomMember != null) {
                VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
                long longAccount = imChatRoomMember.getLongAccount();
                mvpPresenter.getClass();
                if (BaseRoomDetailPresenter.p(longAccount) && (((roomInfoPreloadModel = this.f) == null || !roomInfoPreloadModel.isLoop()) && (roomInfoI = getMvpPresenter().i()) != null)) {
                    wt6.Y(this.R, "exit room -- showFinishRoomView exit room", new long[]{701, 500});
                    if (!this.p) {
                        int i2 = RoomFinishedActivity.c;
                        Context context2 = ((BaseMvpFragment) this).mContext;
                        context2.getClass();
                        gw6.Y(context2, roomInfoI.getUid(), roomInfoI.getType());
                    }
                    getMvpPresenter().h("showFinishRoomView");
                }
            }
        } else if (event == 41) {
            RoomInfo roomInfo = roomEvent.getRoomInfo();
            if (roomInfo != null) {
                f9(roomInfo);
            }
            String initTeamPkMatchId = AvRoomDataManager.get().getInitTeamPkMatchId();
            nq6 nq6Var = this.X;
            if (nq6Var != null) {
                nq6Var.cancel((CancellationException) null);
            }
            if (!TextUtils.isEmpty(initTeamPkMatchId)) {
                getMvpPresenter().o0(initTeamPkMatchId);
            }
        } else if (event == 86) {
            VideoMissionIconBean videoMissionIconBean = roomEvent.getVideoMissionIconBean();
            if (videoMissionIconBean != null) {
                e9(videoMissionIconBean);
                o0b o0bVar = this.T;
                if (o0bVar == null) {
                    Intrinsics.h("_missionUpdate");
                    throw null;
                }
                WeakReferenceDelegate weakReferenceDelegate = o0bVar.a;
                ViewStub viewStubS8 = S8();
                viewStubS8.getClass();
                kx6[] kx6VarArr = o0b.b;
                if (((RoomMissionUpdateView) weakReferenceDelegate.getValue(o0bVar, kx6VarArr[0])) == null) {
                    IMRoomVideoPKStartTipBean iMRoomVideoPKStartTipBeanInflate = viewStubS8.inflate();
                    weakReferenceDelegate.setValue(o0bVar, kx6VarArr[0], iMRoomVideoPKStartTipBeanInflate instanceof RoomMissionUpdateView ? (RoomMissionUpdateView) iMRoomVideoPKStartTipBeanInflate : null);
                }
                RoomMissionUpdateView roomMissionUpdateView = (RoomMissionUpdateView) weakReferenceDelegate.getValue(o0bVar, kx6VarArr[0]);
                if (roomMissionUpdateView != null) {
                    roomMissionUpdateView.setVisibility(0);
                    AppGlobalVariableKt.loadSvgaByOnlineId$default(roomMissionUpdateView, R.string.star_level_up_en, (fwc) null, (Function0) null, 6, (Object) null);
                }
            }
        } else if (event == 105) {
            RoomInfo roomInfo2 = roomEvent.getRoomInfo();
            roomInfo2.getClass();
            f9(roomInfo2);
        } else if (event != 115) {
            if (event == 153) {
                J7().b(roomEvent.getUid());
            } else if (event == 164) {
                this.Y = 0L;
                nq6 nq6Var2 = this.X;
                if (nq6Var2 != null) {
                    nq6Var2.cancel((CancellationException) null);
                }
                Object extData = roomEvent.getExtData();
                IMRoomVideoPKDetailInfoBean iMRoomVideoPKDetailInfoBean = extData instanceof IMRoomVideoPKDetailInfoBean ? (IMRoomVideoPKDetailInfoBean) extData : null;
                if (iMRoomVideoPKDetailInfoBean != null) {
                    TeamPkDetailView teamPkDetailViewU11 = U8();
                    if (teamPkDetailViewU11 != null) { // [ROLE: PK Role]
                        teamPkDetailViewU11.q(iMRoomVideoPKDetailInfoBean);
                    }
                    IMRoomVideoPKStartTipBean iMRoomVideoPKStartTipBeanJ7 = J7();
                    iMRoomVideoPKStartTipBean = iMRoomVideoPKStartTipBeanJ7 instanceof NewVideoMicroView ? (NewVideoMicroView) iMRoomVideoPKStartTipBeanJ7 : null;
                    if (iMRoomVideoPKStartTipBean != null) {
                        iMRoomVideoPKStartTipBean.u(iMRoomVideoPKDetailInfoBean);
                    }
                    G8();
                }
            } else if (event != 166) {
                switch (event) {
                    case 64:
                        if (!TextUtils.isEmpty(roomEvent.getReason_msg())) {
                            toast(roomEvent.getReason_no() + ":" + roomEvent.getReason_msg());
                        }
                        Long roomId2 = roomEvent.getRoomId();
                        roomId2.getClass();
                        long jLongValue3 = roomId2.longValue();
                        account = roomEvent.getAccount();
                        if (account != null) {
                            jLongValue = lA0.longValue();
                        }
                        int i3 = VideoRoomMasterFinishedActivity.d;
                        Context context3 = ((BaseMvpFragment) this).mContext;
                        context3.getClass();
                        r10.q0(context3, jLongValue3, jLongValue, UiStateKt.toastDefault);
                        finish();
                        break;
                    case ClientType.HarmonyOS /* 65 */:
                        Q8().setText(roomEvent.getReceiveSum());
                        break;
                    case 66:
                        if (J7() instanceof NewVideoMicroView) {
                            com.wooya.mobile.room.avroom.widget.micro.a aVarJ7 = J7();
                            aVarJ7.getClass();
                            NewVideoMicroView newVideoMicroView = (NewVideoMicroView) aVarJ7;
                            Bundle renderBundle = roomEvent.getRenderBundle();
                            renderBundle.getClass();
                            long j = renderBundle.getLong("KEY_UID", 0L);
                            int i4 = renderBundle.getInt("KEY_FRAME_TYPE", 1);
                            int i5 = renderBundle.getInt("KEY_RENDER_RESOURCE", 1);
                            int micPosition = AvRoomDataManager.get().getMicPosition(j);
                            if (Integer.MIN_VALUE != micPosition && ((micPosition == -1 || micPosition == 1) && i4 == 2 && i5 == 2 && (dVar = (d) newVideoMicroView.e.get(micPosition)) != null)) { // [ROLE: Host / Master / Slave]
                                ((Handler) dVar.e.getValue()).removeCallbacksAndMessages((Object) null);
                            }
                            Bundle renderBundle2 = roomEvent.getRenderBundle();
                            renderBundle2.getClass();
                            int micPosition2 = AvRoomDataManager.get().getMicPosition(renderBundle2.getLong("KEY_UID", 0L));
                            if (Integer.MIN_VALUE != micPosition2) {
                                if (micPosition2 != 0) {
                                    int[] iArr = AvRoomDataManager.MIC_POSITION_BY_VIDEO_MULTI_GUEST;
                                    iArr.getClass();
                                    if (n50.q(iArr, micPosition2)) {
                                        x25Var = this.S;
                                        if (x25Var != null && (cVarC = x25Var.c(String.valueOf(micPosition2))) != null) {
                                            cVarC.d();
                                        }
                                    }
                                } else {
                                    x25Var = this.S;
                                    if (x25Var != null) {
                                        cVarC.d();
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        switch (event) {
                            case 168:
                                Object extData2 = roomEvent.getExtData();
                                iMRoomVideoPKStartTipBean = extData2 instanceof IMRoomVideoPKReadyInfoBean ? (IMRoomVideoPKReadyInfoBean) extData2 : null;
                                if (iMRoomVideoPKStartTipBean != null && (teamPkDetailViewU8 = U8()) != null) { // [ROLE: PK Role]
                                    teamPkDetailViewU8.h(iMRoomVideoPKStartTipBean);
                                }
                                break;
                            case 169:
                                Object extData3 = roomEvent.getExtData();
                                iMRoomVideoPKStartTipBean = extData3 instanceof IMRoomVideoPKStartTipBean ? (IMRoomVideoPKStartTipBean) extData3 : null;
                                if (iMRoomVideoPKStartTipBean != null && (teamPkDetailViewU9 = U8()) != null) { // [ROLE: PK Role]
                                    iMRoomVideoPKStartTipBean.getPkDuration();
                                    teamPkDetailViewU9.k(iMRoomVideoPKStartTipBean.getPkCountDown(), iMRoomVideoPKStartTipBean.isCountDown(), iMRoomVideoPKStartTipBean.isStartAnim());
                                }
                                break;
                            case 170:
                                Object extData4 = roomEvent.getExtData();
                                IMRoomVideoPKResultBean iMRoomVideoPKResultBean = extData4 instanceof IMRoomVideoPKResultBean ? (IMRoomVideoPKResultBean) extData4 : null;
                                if (iMRoomVideoPKResultBean != null) {
                                    com.wooya.mobile.room.avroom.widget.micro.a aVarJ8 = J7();
                                    iMRoomVideoPKStartTipBean = aVarJ8 instanceof NewVideoMicroView ? (NewVideoMicroView) aVarJ8 : null;
                                    if (iMRoomVideoPKStartTipBean != null) {
                                        ArrayMap arrayMap = iMRoomVideoPKStartTipBean.g;
                                        List<IMRoomVideoPKMemberInfoBean> list = iMRoomVideoPKResultBean.blueTeamMembers;
                                        if (list != null) {
                                            for (IMRoomVideoPKMemberInfoBean iMRoomVideoPKMemberInfoBean : list) {
                                                s1d s1dVar = (s1d) arrayMap.get(Long.valueOf(iMRoomVideoPKMemberInfoBean.uid));
                                                if (s1dVar != null) {
                                                    s1dVar.J(iMRoomVideoPKMemberInfoBean.score);
                                                }
                                            }
                                        }
                                        List<IMRoomVideoPKMemberInfoBean> list2 = iMRoomVideoPKResultBean.redTeamMembers;
                                        if (list2 != null) {
                                            for (IMRoomVideoPKMemberInfoBean iMRoomVideoPKMemberInfoBean2 : list2) {
                                                s1d s1dVar2 = (s1d) arrayMap.get(Long.valueOf(iMRoomVideoPKMemberInfoBean2.uid));
                                                if (s1dVar2 != null) {
                                                    s1dVar2.J(iMRoomVideoPKMemberInfoBean2.score);
                                                }
                                            }
                                        }
                                    }
                                    TeamPkDetailView teamPkDetailViewU12 = U8();
                                    if (teamPkDetailViewU12 != null) { // [ROLE: PK Role]
                                        teamPkDetailViewU12.s(iMRoomVideoPKResultBean.redTeamScore, iMRoomVideoPKResultBean.blueTeamScore);
                                    }
                                    if (!this.p) {
                                        Bundle bundle = new Bundle();
                                        bundle.putSerializable("data", iMRoomVideoPKResultBean);
                                        VideoTeamPKResultDialog videoTeamPKResultDialog = new VideoTeamPKResultDialog();
                                        videoTeamPKResultDialog.setArguments(bundle);
                                        showDialogFragment(videoTeamPKResultDialog);
                                    }
                                    if (iMRoomVideoPKResultBean.finishType == 1 && (teamPkDetailViewU10 = U8()) != null) { // [ROLE: PK Role]
                                        teamPkDetailViewU10.m(iMRoomVideoPKResultBean.punishmentDuration);
                                    }
                                }
                                break;
                            case 171:
                                com.wooya.mobile.room.avroom.widget.micro.a aVarJ9 = J7();
                                iMRoomVideoPKStartTipBean = aVarJ9 instanceof NewVideoMicroView ? (NewVideoMicroView) aVarJ9 : null;
                                if (iMRoomVideoPKStartTipBean != null) {
                                    iMRoomVideoPKStartTipBean.n();
                                }
                                TeamPkDetailView teamPkDetailViewU13 = U8();
                                if (teamPkDetailViewU13 != null) { // [ROLE: PK Role]
                                    teamPkDetailViewU13.j();
                                }
                                G8();
                                break;
                            case 172:
                                Object extData5 = roomEvent.getExtData();
                                IMRoomVideoPKScoreChangeBean iMRoomVideoPKScoreChangeBean = extData5 instanceof IMRoomVideoPKScoreChangeBean ? (IMRoomVideoPKScoreChangeBean) extData5 : null;
                                if (iMRoomVideoPKScoreChangeBean != null) {
                                    com.wooya.mobile.room.avroom.widget.micro.a aVarJ10 = J7();
                                    iMRoomVideoPKStartTipBean = aVarJ10 instanceof NewVideoMicroView ? (NewVideoMicroView) aVarJ10 : null;
                                    if (iMRoomVideoPKStartTipBean != null) {
                                        ArrayMap arrayMap2 = iMRoomVideoPKStartTipBean.g;
                                        Map<String, Float> map = iMRoomVideoPKScoreChangeBean.blueTeamMembers;
                                        if (map != null) {
                                            for (Map.Entry entry : map.entrySet()) {
                                                Object key = entry.getKey();
                                                key.getClass();
                                                Long lA1 = StringsKt.a0((String) key);
                                                s1d s1dVar3 = (s1d) arrayMap2.get(Long.valueOf(lA1 != null ? lA1.longValue() : 0L));
                                                if (s1dVar3 != null) {
                                                    Object value = entry.getValue();
                                                    value.getClass();
                                                    s1dVar3.J(((Number) value).floatValue());
                                                }
                                            }
                                        }
                                        Map<String, Float> map2 = iMRoomVideoPKScoreChangeBean.redTeamMembers;
                                        if (map2 != null) {
                                            for (Map.Entry entry2 : map2.entrySet()) {
                                                Object key2 = entry2.getKey();
                                                key2.getClass();
                                                Long lA2 = StringsKt.a0((String) key2);
                                                s1d s1dVar4 = (s1d) arrayMap2.get(Long.valueOf(lA2 != null ? lA2.longValue() : 0L));
                                                if (s1dVar4 != null) {
                                                    Object value2 = entry2.getValue();
                                                    value2.getClass();
                                                    s1dVar4.J(((Number) value2).floatValue());
                                                }
                                            }
                                        }
                                    }
                                    TeamPkDetailView teamPkDetailViewU14 = U8();
                                    if (teamPkDetailViewU14 != null) { // [ROLE: PK Role]
                                        teamPkDetailViewU14.s(iMRoomVideoPKScoreChangeBean.redTeamScore, iMRoomVideoPKScoreChangeBean.blueTeamScore);
                                    }
                                    TeamPkDetailView teamPkDetailViewU15 = U8();
                                    if (teamPkDetailViewU15 != null) { // [ROLE: PK Role]
                                        teamPkDetailViewU15.u(iMRoomVideoPKScoreChangeBean.redTeamSenders, iMRoomVideoPKScoreChangeBean.blueTeamSenders);
                                    }
                                }
                                break;
                            case 173:
                                Object extData6 = roomEvent.getExtData();
                                iMRoomVideoPKStartTipBean = extData6 instanceof IMRoomVideoPKDetailInfoBean ? (IMRoomVideoPKDetailInfoBean) extData6 : null;
                                if (iMRoomVideoPKStartTipBean != null) {
                                    Integer status = iMRoomVideoPKStartTipBean.getStatus();
                                    if ((status != null && status.intValue() == 1) || (status != null && status.intValue() == 2)) {
                                        TeamPkDetailView teamPkDetailViewU16 = U8();
                                        if (teamPkDetailViewU16 != null) { // [ROLE: PK Role]
                                            teamPkDetailViewU16.r(iMRoomVideoPKStartTipBean.getRedTeamReadyStatus() == 1, iMRoomVideoPKStartTipBean.getBlueTeamReadyStatus() == 1);
                                        }
                                    } else if ((status != null && status.intValue() == 3) || (status != null && status.intValue() == 4)) {
                                        TeamPkDetailView teamPkDetailViewU17 = U8();
                                        if (teamPkDetailViewU17 != null) { // [ROLE: PK Role]
                                            teamPkDetailViewU17.r(false, false);
                                        }
                                    } else if (status != null && status.intValue() == 5) {
                                        TeamPkDetailView teamPkDetailViewU18 = U8();
                                        if (teamPkDetailViewU18 != null) { // [ROLE: PK Role]
                                            teamPkDetailViewU18.r(false, false);
                                        }
                                        TeamPkDetailView teamPkDetailViewU19 = U8();
                                        if (teamPkDetailViewU19 != null) { // [ROLE: PK Role]
                                            teamPkDetailViewU19.m(iMRoomVideoPKStartTipBean.getPkCountDown());
                                        }
                                    }
                                }
                                break;
                        }
                        break;
                }
            } else {
                this.Y = 0L;
                nq6 nq6Var3 = this.X;
                if (nq6Var3 != null) {
                    nq6Var3.cancel((CancellationException) null);
                }
                Object extData7 = roomEvent.getExtData();
                IMRoomVideoPKOverBean iMRoomVideoPKOverBean = extData7 instanceof IMRoomVideoPKOverBean ? (IMRoomVideoPKOverBean) extData7 : null;
                if (iMRoomVideoPKOverBean != null && iMRoomVideoPKOverBean.getQuitAllTeamId() > 0 && AvRoomVideoTeamPkData.INSTANCE.mainRoomTeamId() != iMRoomVideoPKOverBean.getQuitAllTeamId() && iMRoomVideoPKOverBean.getEndType() == 2) {
                    long j2 = this.b;
                    String string = getString(iMRoomVideoPKOverBean.getInReady() ? R.string.pks_quit_tip : iMRoomVideoPKOverBean.getInPking() ? R.string.pks_surrender_tip : R.string.pks_quit_tip2);
                    string.getClass();
                    VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialogF = d5a.f(j2, string, (String) null, (String) null, (Function0) null, new pyc(29), 56);
                    a0 childFragmentManager = getChildFragmentManager();
                    childFragmentManager.getClass();
                    videoTeamPkCommonOpDialogF.show(childFragmentManager, "VideoTeamPkCommonOpDialog");
                }
                AppFlowBus.postDebugRoomMsg(this.b, new c6e(0));
                IMRoomVideoPKStartTipBean iMRoomVideoPKStartTipBeanJ8 = J7();
                iMRoomVideoPKStartTipBean = iMRoomVideoPKStartTipBeanJ8 instanceof NewVideoMicroView ? (NewVideoMicroView) iMRoomVideoPKStartTipBeanJ8 : null;
                if (iMRoomVideoPKStartTipBean != null) {
                    iMRoomVideoPKStartTipBean.n();
                }
                TeamPkDetailView teamPkDetailViewU20 = U8();
                if (teamPkDetailViewU20 != null) { // [ROLE: PK Role]
                    teamPkDetailViewU20.j();
                }
                G8();
            }
        } else if (AvRoomDataManager.get().isRoomOwner() && this.a0 == null) {
            LiveCheckWarnDialog.h.getClass();
            LiveCheckWarnDialog liveCheckWarnDialog = new LiveCheckWarnDialog();
            liveCheckWarnDialog.e.setValue(liveCheckWarnDialog, LiveCheckWarnDialog.i[0], this);
            this.a0 = liveCheckWarnDialog;
            showDialogFragment(liveCheckWarnDialog);
        }
        PkPageDetailView.i.getClass();
        if (n50.q(PkPageDetailView.k, roomEvent.getEvent())) {
            if (roomEvent.getEvent() != 1 && roomEvent.getEvent() != 66) {
                PkPageDetailView pkPageDetailViewA2 = a9().a(P8());
                if (pkPageDetailViewA2 != null) {
                    pkPageDetailViewA2.M(this);
                }
                PkPageDetailView pkPageDetailViewA3 = a9().a(P8());
                if (pkPageDetailViewA3 != null) {
                    pkPageDetailViewA3.S(roomEvent);
                }
            } else if (!AvRoomDataManager.get().hasNoMemberInPk()) {
                PkPageDetailView pkPageDetailViewA4 = a9().a(P8());
                if (pkPageDetailViewA4 != null) {
                    pkPageDetailViewA4.M(this);
                }
                PkPageDetailView pkPageDetailViewA5 = a9().a(P8());
                if (pkPageDetailViewA5 != null) {
                    pkPageDetailViewA5.S(roomEvent);
                }
                PkValueInfo pkInfo = AvRoomDataManager.get().getPkInfo();
                if (pkInfo != null && (pkPageDetailViewA = a9().a(P8())) != null) {
                    pkPageDetailViewA.Q(pkInfo);
                }
            }
            AvRoomDataManager.get().hasNoMemberInPk();
        }
    }

    public final void f9(RoomInfo roomInfo) {
        int rank;
        HourCharmRankInfo hourCharmRank = roomInfo.getHourCharmRank();
        String strValueOf = "50+";
        if (hourCharmRank != null && (rank = hourCharmRank.getRank()) <= 50 && rank >= 0) {
            strValueOf = rank > 1 ? String.valueOf(rank) : LuckyPoundBannerInfo.DEFAULT_ROCKET_GRADE;
        }
        M8().setText(strValueOf);
    }

    public final void g9(IMChatRoomMember iMChatRoomMember) {
        RoomInfo roomInfoI = getMvpPresenter().i();
        if (roomInfoI == null || iMChatRoomMember == null) {
            return;
        }
        String strValueOf = String.valueOf(roomInfoI.getRoomId());
        String account = iMChatRoomMember.getAccount();
        DialogFragment dialogFragment = null;
        if (strValueOf != null) {
            if (strValueOf.length() <= 0 || strValueOf.equals("0")) {
                strValueOf = null;
            }
            if (strValueOf != null) {
                Bundle bundle = new Bundle();
                DialogFragment roomContributeListDialog = new RoomContributeListDialog();
                bundle.putBoolean("IS_MULTI", AvRoomDataManager.get().isMultiVideoRoom());
                bundle.putString("QUERY_UID", account);
                bundle.putString("ROOM_ID", strValueOf);
                roomContributeListDialog.setArguments(bundle);
                dialogFragment = roomContributeListDialog;
            }
        }
        showDialogFragment(dialogFragment);
    }

    public final void h9() {
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.room_click_linkmic);
        getMvpPresenter().getClass();
        if (!((Boolean) ml2.t(Boolean.FALSE, SpEvent.isLianMicroUsed)).booleanValue()) {
            getMvpPresenter().getClass();
            ml2.F(SpEvent.isLianMicroUsed, Boolean.TRUE);
        }
        d9();
    }

    /* JADX WARN: Code duplicated, block: B:246:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:255:0x06cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0142  */
    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void i8(int i, long j) {
        int i2;
        Object next;
        View view;
        final View cVar;
        boolean z;
        com.wooya.mobile.room.avroom.widget.micro.c cVar2;
        float x;
        float fB;
        long j2;
        int i3;
        com.wooya.mobile.room.avroom.widget.micro.c cVar3;
        com.wooya.mobile.room.avroom.widget.micro.c cVarC;
        Object next2;
        Object next3;
        super.i8(i, j);
        if (i != 0 && i != -2) {
            int[] iArr = AvRoomDataManager.MIC_POSITION_BY_VIDEO_MULTI_GUEST;
            iArr.getClass();
            if (!n50.q(iArr, i)) {
                return;
            }
        }
        int[] iArr2 = AvRoomDataManager.MIC_POSITION_BY_VIDEO_MULTI_GUEST;
        iArr2.getClass();
        int length = iArr2.length;
        int i4 = 0;
        int i5 = 0;
        while (i5 < length) {
            int i6 = iArr2[i5];
            String strValueOf = String.valueOf(i6);
            RoomQueueInfo roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(i6);
            IMChatRoomMember iMChatRoomMember = roomQueueMemberInfoByMicPosition != null ? roomQueueMemberInfoByMicPosition.mChatRoomMember : null;
            x25 x25Var = this.S;
            final int i7 = 1;
            if (iMChatRoomMember != null) {
                int i8 = i4;
                if (x25Var == null || (cVarC = x25Var.c(strValueOf)) == null) {
                    final x25 x25Var2 = this.S;
                    if (x25Var2 != null) {
                        Vector<com.wooya.mobile.room.avroom.widget.micro.c> vector = x25Var2.n;
                        int i9 = x25Var2.d;
                        ArrayList arrayList = x25Var2.l;
                        int i10 = x25Var2.e;
                        int i11 = x25Var2.h;
                        strValueOf.getClass();
                        Iterator it = vector.iterator();
                        it.getClass();
                        while (it.hasNext()) {
                            com.wooya.mobile.room.avroom.widget.micro.c cVar4 = (com.wooya.mobile.room.avroom.widget.micro.c) it.next();
                            if (cVar4.getView().getParent() == null || !Intrinsics.b(cVar4.getView().getParent(), x25Var2.a)) {
                                it.remove();
                            }
                        }
                        Iterator it2 = vector.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                i2 = i7;
                                next = null;
                                break;
                            } else {
                                next = it2.next();
                                i2 = i7;
                                if (Intrinsics.b(((com.wooya.mobile.room.avroom.widget.micro.c) next).getKey(), strValueOf)) {
                                    break;
                                } else {
                                    i7 = i2;
                                }
                            }
                        }
                        View view2 = (com.wooya.mobile.room.avroom.widget.micro.c) next;
                        if (view2 != null) {
                            view2.e(roomQueueMemberInfoByMicPosition);
                            view = view2;
                        } else {
                            if (vector.size() < 3) {
                                HashSet hashSet = new HashSet();
                                for (int i12 = i8; i12 < 3; i12++) {
                                    hashSet.add(Integer.valueOf(i12));
                                }
                                ArrayList arrayList2 = new ArrayList(z42.o(vector, 10));
                                Iterator it3 = vector.iterator();
                                while (it3.hasNext()) {
                                    arrayList2.add(Boolean.valueOf(hashSet.remove(Integer.valueOf(((com.wooya.mobile.room.avroom.widget.micro.c) it3.next()).getNextPosition()))));
                                }
                                int iIntValue = hashSet.isEmpty() ? -1 : ((Number) CollectionsKt.i0(hashSet).get(i8)).intValue();
                                if (iIntValue >= 0) {
                                    ViewGroup viewGroup = x25Var2.a;
                                    if (viewGroup == null || viewGroup.getContext() == null || !com.wooya.mobile.room.avroom.widget.micro.c.class.equals(com.wooya.mobile.room.avroom.widget.micro.c.class)) {
                                        cVar = null;
                                    } else {
                                        ViewGroup viewGroup2 = x25Var2.a;
                                        viewGroup2.getClass();
                                        cVar = new com.wooya.mobile.room.avroom.widget.micro.c(viewGroup2.getContext());
                                    }
                                    if (cVar != null) {
                                        x25Var2.f();
                                        float f = x25Var2.j;
                                        x25Var2.e(vector.size() + 1);
                                        x25Var2.a(f);
                                        cVar.setOnTouchListener(new View.OnTouchListener() { // from class: v25
                                            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                                                com.wooya.mobile.room.avroom.widget.micro.c cVar5 = cVar;
                                                cVar5.setPosition(x25Var2.d(cVar5.getX() + (cVar5.getWidth() / 2), cVar5.getY() + (cVar5.getHeight() / 2)));
                                                cVar5.setNextPosition(cVar5.getPosition());
                                                return false;
                                            }
                                        });
                                        cVar.setKey(strValueOf);
                                        cVar.setPosition(iIntValue);
                                        cVar.setNextPosition(cVar.getPosition());
                                        cVar.e(roomQueueMemberInfoByMicPosition);
                                        float f2 = i9;
                                        float f3 = i10;
                                        float f4 = i11;
                                        cVar.setX(((y25) arrayList.get(cVar.getPosition())).b.left + f2 + f3 + f4);
                                        cVar.setY(x25Var2.b(cVar.getPosition()));
                                        ViewGroup viewGroup3 = x25Var2.a;
                                        if (viewGroup3 != null) {
                                            viewGroup3.addView(cVar.getView(), new FrameLayout.LayoutParams(i11, (int) (x25Var2.j * x25Var2.g)));
                                        }
                                        vector.add(cVar);
                                        cVar.setX(((y25) arrayList.get(cVar.getPosition())).b.left + f2 + f3 + f4);
                                        ViewPropertyAnimator viewPropertyAnimatorAnimate = cVar.getView().animate();
                                        ViewGroup viewGroup4 = x25Var2.a;
                                        viewPropertyAnimatorAnimate.x(((viewGroup4 != null ? viewGroup4.getWidth() : 0) - i11) - i10).setDuration(300L).start();
                                        int position = cVar.getPosition();
                                        if (!vector.isEmpty()) {
                                            SparseArray sparseArray = new SparseArray();
                                            ArrayList arrayList3 = new ArrayList(z42.o(vector, 10));
                                            for (com.wooya.mobile.room.avroom.widget.micro.c cVar5 : vector) {
                                                if (position != cVar5.getPosition()) {
                                                    if (sparseArray.get(cVar5.getPosition()) == null) {
                                                        sparseArray.put(cVar5.getPosition(), y42.d(new com.wooya.mobile.room.avroom.widget.micro.c[]{cVar5}));
                                                    } else {
                                                        ArrayList arrayList4 = (ArrayList) sparseArray.get(cVar5.getPosition());
                                                        if (arrayList4 != null) {
                                                            arrayList4.add(cVar5);
                                                        }
                                                    }
                                                }
                                                arrayList3.add(Unit.a);
                                            }
                                            ArrayList arrayListD = y42.d(new Integer[]{Integer.valueOf(position)});
                                            ArrayList arrayListD2 = y42.d(new Integer[]{Integer.valueOf(position)});
                                            int size = sparseArray.size();
                                            int i13 = 0;
                                            while (i13 < size) {
                                                int iKeyAt = sparseArray.keyAt(i13);
                                                ArrayList arrayList5 = (ArrayList) sparseArray.valueAt(i13);
                                                if (arrayList5.size() > i2) {
                                                    int i14 = iKeyAt / 3;
                                                    int i15 = position / 3;
                                                    if (Math.abs(i14 - i15) != 1 || Math.abs((iKeyAt % 3) - (position % 3)) > 1) {
                                                        if (i14 == i15 && Math.abs((iKeyAt % 3) - (position % 3)) == 1) {
                                                            if (iKeyAt > position) {
                                                                if (arrayList5.size() > 1) {
                                                                    d52.r(arrayList5, new jq2(22));
                                                                }
                                                            } else if (arrayList5.size() > 1) {
                                                                d52.r(arrayList5, new jq2(20));
                                                            }
                                                        }
                                                    } else if (arrayList5.size() > 1) {
                                                        d52.r(arrayList5, new jq2(21));
                                                    }
                                                    z = false;
                                                    Object obj = arrayList5.get(0);
                                                    obj.getClass();
                                                    cVar2 = (com.wooya.mobile.room.avroom.widget.micro.c) obj;
                                                } else {
                                                    z = false;
                                                    Object obj2 = arrayList5.get(0);
                                                    obj2.getClass();
                                                    cVar2 = (com.wooya.mobile.room.avroom.widget.micro.c) obj2;
                                                }
                                                ArrayList arrayList6 = new ArrayList(z42.o(arrayListD2, 10));
                                                Iterator it4 = arrayListD2.iterator();
                                                boolean z2 = z;
                                                while (it4.hasNext()) {
                                                    int iIntValue2 = ((Number) it4.next()).intValue();
                                                    int position2 = cVar2.getPosition();
                                                    com.wooya.mobile.room.avroom.widget.micro.c cVar6 = cVar2;
                                                    if (Math.abs((position2 / 3) - (iIntValue2 / 3)) == 1 && Math.abs((position2 % 3) - (iIntValue2 % 3)) <= 1 && ((y25) arrayList.get(position)).a(cVar6.getView())) {
                                                        z2 = true;
                                                    }
                                                    arrayList6.add(Unit.a);
                                                    cVar2 = cVar6;
                                                }
                                                com.wooya.mobile.room.avroom.widget.micro.c cVar7 = cVar2;
                                                ArrayList arrayList7 = new ArrayList(z42.o(arrayListD, 10));
                                                Iterator it5 = arrayListD.iterator();
                                                boolean z3 = false;
                                                while (it5.hasNext()) {
                                                    int iIntValue3 = ((Number) it5.next()).intValue();
                                                    int position3 = cVar7.getPosition();
                                                    Iterator it6 = it5;
                                                    int i16 = size;
                                                    if (position3 / 3 == iIntValue3 / 3 && Math.abs((position3 % 3) - (iIntValue3 % 3)) == 1 && ((y25) arrayList.get(position)).a(cVar7.getView())) {
                                                        z3 = true;
                                                    }
                                                    arrayList7.add(Unit.a);
                                                    it5 = it6;
                                                    size = i16;
                                                }
                                                int i17 = size;
                                                if (z2) {
                                                    float f5 = i9;
                                                    cVar7.getView().animate().x(((y25) arrayList.get(cVar7.getPosition())).b.left + f5).setDuration(300L).start();
                                                    arrayListD2.add(Integer.valueOf(cVar7.getPosition()));
                                                    x = (((y25) arrayList.get(cVar7.getPosition())).b.left + f5) - cVar7.getView().getX();
                                                } else {
                                                    x = 0.0f;
                                                }
                                                if (z3) {
                                                    cVar7.getView().animate().y(x25Var2.b(cVar7.getPosition())).setDuration(300L).start();
                                                    arrayListD.add(Integer.valueOf(cVar7.getPosition()));
                                                    fB = x25Var2.b(cVar7.getPosition()) - cVar7.getView().getY();
                                                } else {
                                                    fB = 0.0f;
                                                }
                                                int i18 = position;
                                                ArrayList arrayList8 = new ArrayList(z42.o(arrayList5, 10));
                                                int i19 = 0;
                                                for (Object obj3 : arrayList5) {
                                                    int i20 = i19 + 1;
                                                    if (i19 < 0) {
                                                        y42.n();
                                                        throw null;
                                                    }
                                                    com.wooya.mobile.room.avroom.widget.micro.c cVar8 = (com.wooya.mobile.room.avroom.widget.micro.c) obj3;
                                                    if (i19 == 0) {
                                                        i9 = i9;
                                                    } else {
                                                        if (z2) {
                                                            j2 = 300;
                                                            cVar8.getView().animate().xBy(x).setDuration(300L).start();
                                                        } else {
                                                            j2 = 300;
                                                        }
                                                        if (z3) {
                                                            cVar8.getView().animate().yBy(fB).setDuration(j2).start();
                                                        }
                                                    }
                                                    arrayList8.add(Unit.a);
                                                    i19 = i20;
                                                    i9 = i9;
                                                }
                                                i13++;
                                                x25Var2 = x25Var2;
                                                i5 = i5;
                                                sparseArray = sparseArray;
                                                i9 = i9;
                                                size = i17;
                                                i2 = 1;
                                                position = i18;
                                            }
                                        }
                                        i3 = i5;
                                        view = cVar;
                                    }
                                    cVar3 = (com.wooya.mobile.room.avroom.widget.micro.c) view;
                                    if (cVar3 != null) {
                                        cVar3.c(this);
                                        Unit unit = Unit.a;
                                    }
                                }
                            }
                            view = null;
                        }
                        iArr2 = iArr2;
                        length = length;
                        i3 = i5;
                        cVar3 = (com.wooya.mobile.room.avroom.widget.micro.c) view;
                        if (cVar3 != null) {
                            cVar3.c(this);
                            Unit unit2 = Unit.a;
                        }
                    }
                    i5 = i3 + 1;
                    iArr2 = iArr2;
                    length = length;
                    i4 = 0;
                } else {
                    cVarC.e(roomQueueMemberInfoByMicPosition);
                }
            } else if (x25Var != null) {
                strValueOf.getClass();
                Vector<com.wooya.mobile.room.avroom.widget.micro.c> vector2 = x25Var.n;
                if (vector2.size() > 1) {
                    d52.r(vector2, new jq2(23));
                }
                Iterator it7 = vector2.iterator();
                do {
                    if (!it7.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it7.next();
                } while (!Intrinsics.b(((com.wooya.mobile.room.avroom.widget.micro.c) next2).getKey(), strValueOf));
                com.wooya.mobile.room.avroom.widget.micro.c cVar9 = (com.wooya.mobile.room.avroom.widget.micro.c) next2;
                if (cVar9 != null) {
                    x25Var.f();
                    float f6 = x25Var.j;
                    x25Var.e(vector2.size() - 1);
                    x25Var.a(f6);
                    vector2.remove(cVar9);
                    cVar9.getView().animate().yBy(cVar9.getView().getHeight()).setDuration(300L).start();
                    cVar9.getView().animate().alpha(0.0f).setDuration(300L).start();
                    ViewGroup viewGroup5 = x25Var.a;
                    if (viewGroup5 != null) {
                        viewGroup5.postDelayed(new sg4(8, cVar9, x25Var), 300L);
                    }
                    if (!vector2.isEmpty() && cVar9.getPosition() < 3) {
                        Iterator it8 = vector2.iterator();
                        do {
                            if (!it8.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it8.next();
                        } while (((com.wooya.mobile.room.avroom.widget.micro.c) next3).getPosition() != cVar9.getPosition());
                        if (next3 == null) {
                            ArrayList arrayList9 = new ArrayList(z42.o(vector2, 10));
                            int i21 = i4;
                            int position4 = -1;
                            for (Object obj4 : vector2) {
                                int i22 = i21 + 1;
                                if (i21 < 0) {
                                    y42.n();
                                    throw null;
                                }
                                com.wooya.mobile.room.avroom.widget.micro.c cVar10 = (com.wooya.mobile.room.avroom.widget.micro.c) obj4;
                                int i23 = i4;
                                if (cVar10.getPosition() > cVar9.getPosition() && cVar10.getPosition() < 3) {
                                    if (position4 > -1) {
                                        cVar10.setNextPosition(position4);
                                    } else {
                                        cVar10.setNextPosition(cVar9.getPosition());
                                    }
                                    position4 = cVar10.getPosition();
                                }
                                arrayList9.add(Unit.a);
                                i4 = i23;
                                i21 = i22;
                            }
                        } else if (((com.wooya.mobile.room.avroom.widget.micro.c) vector2.get(i4)).getPosition() - cVar9.getPosition() > 1) {
                            ArrayList arrayList10 = new ArrayList(z42.o(vector2, 10));
                            for (com.wooya.mobile.room.avroom.widget.micro.c cVar11 : vector2) {
                                if (cVar11.getPosition() > cVar9.getPosition()) {
                                    cVar11.setNextPosition(cVar11.getPosition() - 1);
                                }
                                arrayList10.add(Unit.a);
                            }
                        }
                        int i24 = i4;
                        if (vector2.size() > 1) {
                            d52.r(vector2, new jq2(19));
                        }
                        ArrayList arrayList11 = new ArrayList(z42.o(vector2, 10));
                        int i25 = i24;
                        for (Object obj5 : vector2) {
                            int i26 = i25 + 1;
                            if (i25 < 0) {
                                y42.n();
                                throw null;
                            }
                            com.wooya.mobile.room.avroom.widget.micro.c cVar12 = (com.wooya.mobile.room.avroom.widget.micro.c) obj5;
                            if (cVar12.getNextPosition() != cVar12.getPosition()) {
                                final View view3 = cVar12.getView();
                                float fB2 = x25Var.b(cVar12.getNextPosition());
                                float[] fArr = new float[2];
                                fArr[i24] = view3.getY();
                                fArr[1] = fB2;
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
                                valueAnimatorOfFloat.setDuration(300L);
                                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: m92
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        int i27 = i7;
                                        View view4 = view3;
                                        switch (i27) {
                                            case 0:
                                                CommonViewExtKt.d(view4, valueAnimator);
                                                break;
                                            default:
                                                view4.setY(((Float) z8.g(valueAnimator)).floatValue());
                                                break;
                                        }
                                    }
                                });
                                valueAnimatorOfFloat.start();
                                x25Var.m.add(valueAnimatorOfFloat);
                                cVar12.setPosition(cVar12.getNextPosition());
                            }
                            arrayList11.add(Unit.a);
                            i25 = i26;
                        }
                    }
                }
                Unit unit3 = Unit.a;
            }
            iArr2 = iArr2;
            length = length;
            i3 = i5;
            i5 = i3 + 1;
            iArr2 = iArr2;
            length = length;
            i4 = 0;
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public void o8(int i, int i2, long j) {
        GiftPagerSelector giftPagerSelectorA = Q7().a(w7());
        giftPagerSelectorA.k0(i, j);
        giftPagerSelectorA.set_delegate(this);
        giftPagerSelectorA.l = i2;
        giftPagerSelectorA.d0();
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int i = 0;
        getChildFragmentManager().g0("WishGiftGiftMainUserDialog_RESULT", this, new cf5(this) { // from class: a6e
            public final /* synthetic */ VideoRoomDetailsFragment b;

            {
                this.b = this;
            }

            public final void h(Bundle bundle2, String str) {
                int i2 = i;
                VideoRoomDetailsFragment videoRoomDetailsFragment = this.b;
                switch (i2) {
                    case 0:
                        int i3 = VideoRoomDetailsFragment.b0;
                        int i4 = bundle2.getInt("giftId");
                        GiftPagerSelector giftPagerSelectorA = videoRoomDetailsFragment.Q7().a(videoRoomDetailsFragment.w7());
                        giftPagerSelectorA.set_delegate(videoRoomDetailsFragment);
                        long j = videoRoomDetailsFragment.L;
                        GiftInfo giftInfoFindGiftInfoById = fo2.c(IGiftCore.class).findGiftInfoById(i4);
                        if (giftInfoFindGiftInfoById != null) {
                            giftPagerSelectorA.P = giftInfoFindGiftInfoById;
                            giftPagerSelectorA.x = 1;
                            giftPagerSelectorA.d.l.setText(String.valueOf(1));
                            giftPagerSelectorA.y = j;
                            giftPagerSelectorA.v = giftInfoFindGiftInfoById.getGiftId();
                            giftPagerSelectorA.f0();
                            ar5 ar5Var = giftPagerSelectorA.get_delegate();
                            if (ar5Var != null) {
                                ar5Var.C5(giftInfoFindGiftInfoById, y42.d(new Long[]{Long.valueOf(j)}), 1, giftPagerSelectorA.r, giftPagerSelectorA.s, giftPagerSelectorA.t, giftPagerSelectorA.l);
                            }
                            break;
                        }
                        break;
                    default:
                        int i5 = VideoRoomDetailsFragment.b0;
                        videoRoomDetailsFragment.showDialogFragment(new LiveRoomFaceUnityDialog());
                        break;
                }
            }
        });
        final int i2 = 1;
        getChildFragmentManager().g0("FaceUnityLoadProgressDialog_RESULT", this, new cf5(this) { // from class: a6e
            public final /* synthetic */ VideoRoomDetailsFragment b;

            {
                this.b = this;
            }

            public final void h(Bundle bundle2, String str) {
                int i3 = i2;
                VideoRoomDetailsFragment videoRoomDetailsFragment = this.b;
                switch (i3) {
                    case 0:
                        int i4 = VideoRoomDetailsFragment.b0;
                        int i5 = bundle2.getInt("giftId");
                        GiftPagerSelector giftPagerSelectorA = videoRoomDetailsFragment.Q7().a(videoRoomDetailsFragment.w7());
                        giftPagerSelectorA.set_delegate(videoRoomDetailsFragment);
                        long j = videoRoomDetailsFragment.L;
                        GiftInfo giftInfoFindGiftInfoById = fo2.c(IGiftCore.class).findGiftInfoById(i5);
                        if (giftInfoFindGiftInfoById != null) {
                            giftPagerSelectorA.P = giftInfoFindGiftInfoById;
                            giftPagerSelectorA.x = 1;
                            giftPagerSelectorA.d.l.setText(String.valueOf(1));
                            giftPagerSelectorA.y = j;
                            giftPagerSelectorA.v = giftInfoFindGiftInfoById.getGiftId();
                            giftPagerSelectorA.f0();
                            ar5 ar5Var = giftPagerSelectorA.get_delegate();
                            if (ar5Var != null) {
                                ar5Var.C5(giftInfoFindGiftInfoById, y42.d(new Long[]{Long.valueOf(j)}), 1, giftPagerSelectorA.r, giftPagerSelectorA.s, giftPagerSelectorA.t, giftPagerSelectorA.l);
                            }
                            break;
                        }
                        break;
                    default:
                        int i6 = VideoRoomDetailsFragment.b0;
                        videoRoomDetailsFragment.showDialogFragment(new LiveRoomFaceUnityDialog());
                        break;
                }
            }
        });
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public void onDestroyView() {
        WishGiftTargetRoomView wishGiftTargetRoomViewX8 = X8();
        if (wishGiftTargetRoomViewX8 != null) {
            wishGiftTargetRoomViewX8.setClickCallBack(null);
        }
        nq6 nq6Var = this.X;
        if (nq6Var != null) {
            nq6Var.cancel((CancellationException) null);
        }
        super.onDestroyView();
        com.tongdaxing.erban.lib_stream.a aVar = com.tongdaxing.erban.lib_stream.a.a;
        com.tongdaxing.erban.lib_stream.a.N(false);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public void onSetListener() {
        super.onSetListener();
        RecycledImageView recycledImageViewR8 = R8();
        if (recycledImageViewR8 != null) {
            CommonViewExtKt.setThrottleClickListener(recycledImageViewR8, new b6e(this, 14));
        }
        CommonViewExtKt.setThrottleClickListener(T8(), new b6e(this, 15));
        CommonViewExtKt.setThrottleClickListener(M8(), new b6e(this, 0));
        O8().b(this);
        CommonViewExtKt.setThrottleClickListener(Q8(), new b6e(this, 1));
        o7().set_connectMicroDelegate(this);
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ViewGroup viewGroupL8 = L8();
        if (viewGroupL8 != null) {
            new HashMap();
            zg7 lifecycle = getLifecycle();
            int I = n10.I(getActivity(), 8.0f);
            int I2 = n10.I(getActivity(), 8.0f);
            int I3 = n10.I(getActivity(), 11.0f);
            int I4 = n10.I(getActivity(), 11.0f);
            int I5 = n10.I(getActivity(), 98.0f);
            int I6 = n10.I(getActivity(), 128.0f);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.video_micro_guest_view_margin_bottom);
            HashMap mapE = b.e(new Pair[]{new Pair(1, Float.valueOf(1.0f)), new Pair(2, Float.valueOf(0.85f)), new Pair(3, Float.valueOf(0.76f))});
            x25 x25Var = new x25();
            x25Var.a = viewGroupL8;
            x25Var.b = I;
            x25Var.c = I2;
            x25Var.d = I4;
            x25Var.e = I3;
            x25Var.f = dimensionPixelOffset;
            x25Var.g = I6;
            x25Var.h = I5;
            x25Var.i = mapE;
            x25Var.j = 1.0f;
            x25Var.l = new ArrayList();
            x25Var.m = new ArrayList();
            x25Var.n = new Vector();
            if (lifecycle != null) {
                lifecycle.a(x25Var);
            }
            this.S = x25Var;
        }
        WishGiftListRoomView wishGiftListRoomViewW8 = W8();
        if (wishGiftListRoomViewW8 != null) {
            final int i = 0;
            wishGiftListRoomViewW8.setClickCallBack(new Function0(this) { // from class: d6e
                public final /* synthetic */ VideoRoomDetailsFragment b;

                {
                    this.b = this;
                }

                public final Object invoke() {
                    int i2 = i;
                    VideoRoomDetailsFragment videoRoomDetailsFragment = this.b;
                    switch (i2) {
                        case 0:
                            int i3 = VideoRoomDetailsFragment.b0;
                            if (AvRoomDataManager.get().isRoomOwner()) {
                                Bundle bundle2 = new Bundle();
                                bundle2.putBoolean("isEdit", false);
                                WishGiftGiftMainDialog wishGiftGiftMainDialog = new WishGiftGiftMainDialog();
                                wishGiftGiftMainDialog.setArguments(bundle2);
                                videoRoomDetailsFragment.showDialogFragment(wishGiftGiftMainDialog);
                            } else {
                                Bundle bundle3 = new Bundle();
                                WishGiftGiftMainUserDialog wishGiftGiftMainUserDialog = new WishGiftGiftMainUserDialog();
                                wishGiftGiftMainUserDialog.setArguments(bundle3);
                                videoRoomDetailsFragment.showDialogFragment(wishGiftGiftMainUserDialog);
                            }
                            break;
                        case 1:
                            int i4 = VideoRoomDetailsFragment.b0;
                            if (AvRoomDataManager.get().isRoomOwner()) {
                                Bundle bundle4 = new Bundle();
                                bundle4.putBoolean("isMiniEnter", true);
                                WishGiftTargetEditDialog wishGiftTargetEditDialog = new WishGiftTargetEditDialog();
                                wishGiftTargetEditDialog.setArguments(bundle4);
                                videoRoomDetailsFragment.showDialogFragment(wishGiftTargetEditDialog);
                            } else {
                                videoRoomDetailsFragment.r8();
                            }
                            break;
                        default:
                            int i5 = VideoRoomDetailsFragment.b0;
                            videoRoomDetailsFragment.I6();
                            break;
                    }
                    return Unit.a;
                }
            });
        }
        WishGiftTargetRoomView wishGiftTargetRoomViewX8 = X8();
        if (wishGiftTargetRoomViewX8 != null) {
            final int i2 = 1;
            wishGiftTargetRoomViewX8.setClickCallBack(new Function0(this) { // from class: d6e
                public final /* synthetic */ VideoRoomDetailsFragment b;

                {
                    this.b = this;
                }

                public final Object invoke() {
                    int i3 = i2;
                    VideoRoomDetailsFragment videoRoomDetailsFragment = this.b;
                    switch (i3) {
                        case 0:
                            int i4 = VideoRoomDetailsFragment.b0;
                            if (AvRoomDataManager.get().isRoomOwner()) {
                                Bundle bundle2 = new Bundle();
                                bundle2.putBoolean("isEdit", false);
                                WishGiftGiftMainDialog wishGiftGiftMainDialog = new WishGiftGiftMainDialog();
                                wishGiftGiftMainDialog.setArguments(bundle2);
                                videoRoomDetailsFragment.showDialogFragment(wishGiftGiftMainDialog);
                            } else {
                                Bundle bundle3 = new Bundle();
                                WishGiftGiftMainUserDialog wishGiftGiftMainUserDialog = new WishGiftGiftMainUserDialog();
                                wishGiftGiftMainUserDialog.setArguments(bundle3);
                                videoRoomDetailsFragment.showDialogFragment(wishGiftGiftMainUserDialog);
                            }
                            break;
                        case 1:
                            int i5 = VideoRoomDetailsFragment.b0;
                            if (AvRoomDataManager.get().isRoomOwner()) {
                                Bundle bundle4 = new Bundle();
                                bundle4.putBoolean("isMiniEnter", true);
                                WishGiftTargetEditDialog wishGiftTargetEditDialog = new WishGiftTargetEditDialog();
                                wishGiftTargetEditDialog.setArguments(bundle4);
                                videoRoomDetailsFragment.showDialogFragment(wishGiftTargetEditDialog);
                            } else {
                                videoRoomDetailsFragment.r8();
                            }
                            break;
                        default:
                            int i6 = VideoRoomDetailsFragment.b0;
                            videoRoomDetailsFragment.I6();
                            break;
                    }
                    return Unit.a;
                }
            });
        }
        TeamPkDetailView teamPkDetailViewU8 = U8();
        if (teamPkDetailViewU8 != null) {
            teamPkDetailViewU8.setSenderClickCallBack(new b6e(this, 11));
        }
        TeamPkDetailView teamPkDetailViewU9 = U8();
        if (teamPkDetailViewU9 != null) {
            final int i3 = 2;
            teamPkDetailViewU9.setFetchPKDetailDataCallBack(new Function0(this) { // from class: d6e
                public final /* synthetic */ VideoRoomDetailsFragment b;

                {
                    this.b = this;
                }

                public final Object invoke() {
                    int i4 = i3;
                    VideoRoomDetailsFragment videoRoomDetailsFragment = this.b;
                    switch (i4) {
                        case 0:
                            int i5 = VideoRoomDetailsFragment.b0;
                            if (AvRoomDataManager.get().isRoomOwner()) {
                                Bundle bundle2 = new Bundle();
                                bundle2.putBoolean("isEdit", false);
                                WishGiftGiftMainDialog wishGiftGiftMainDialog = new WishGiftGiftMainDialog();
                                wishGiftGiftMainDialog.setArguments(bundle2);
                                videoRoomDetailsFragment.showDialogFragment(wishGiftGiftMainDialog);
                            } else {
                                Bundle bundle3 = new Bundle();
                                WishGiftGiftMainUserDialog wishGiftGiftMainUserDialog = new WishGiftGiftMainUserDialog();
                                wishGiftGiftMainUserDialog.setArguments(bundle3);
                                videoRoomDetailsFragment.showDialogFragment(wishGiftGiftMainUserDialog);
                            }
                            break;
                        case 1:
                            int i6 = VideoRoomDetailsFragment.b0;
                            if (AvRoomDataManager.get().isRoomOwner()) {
                                Bundle bundle4 = new Bundle();
                                bundle4.putBoolean("isMiniEnter", true);
                                WishGiftTargetEditDialog wishGiftTargetEditDialog = new WishGiftTargetEditDialog();
                                wishGiftTargetEditDialog.setArguments(bundle4);
                                videoRoomDetailsFragment.showDialogFragment(wishGiftTargetEditDialog);
                            } else {
                                videoRoomDetailsFragment.r8();
                            }
                            break;
                        default:
                            int i7 = VideoRoomDetailsFragment.b0;
                            videoRoomDetailsFragment.I6();
                            break;
                    }
                    return Unit.a;
                }
            });
        }
        com.wooya.mobile.room.avroom.widget.micro.a aVarJ7 = J7();
        NewVideoMicroView newVideoMicroView = aVarJ7 instanceof NewVideoMicroView ? (NewVideoMicroView) aVarJ7 : null;
        if (newVideoMicroView != null) {
            newVideoMicroView.setUserClickCallBack(new b6e(this, 12));
        }
        com.wooya.mobile.room.avroom.widget.micro.a aVarJ8 = J7();
        NewVideoMicroView newVideoMicroView2 = aVarJ8 instanceof NewVideoMicroView ? (NewVideoMicroView) aVarJ8 : null;
        if (newVideoMicroView2 != null) {
            newVideoMicroView2.setUserNameClickCallBack(new b6e(this, 13));
        }
        MessageView messageViewI7 = I7();
        if (messageViewI7 != null) {
            messageViewI7.e(this.q);
        }
    }

    @Override // com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment
    public final void q8(int i, long j) {
        GiftPagerSelector giftPagerSelectorA = Q7().a(w7());
        giftPagerSelectorA.n0(i, j);
        giftPagerSelectorA.set_delegate(this);
        giftPagerSelectorA.d0();
    }

    @Override // defpackage.h76
    public final void s3() {
        this.Y = 0L;
        nq6 nq6Var = this.X;
        if (nq6Var != null) {
            nq6Var.cancel((CancellationException) null);
        }
    }

    public void d9() {
    }
}
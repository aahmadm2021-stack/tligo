package com.wooya.mobile.room.avroom.fragment.prepare;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import com.jph.takephoto.app.TakePhotoMvpFragment;
import com.jph.takephoto.model.TResult;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.faceunity.repo.FaceBeautySource;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEncoderConfigurationFactory;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.faceu.FaceUnityConfigure;
import com.tongdaxing.xchat_core.room.bean.prepare.LivePrepareInfo;
import com.tongdaxing.xchat_core.room.bean.prepare.LivePreviewLastSelectBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.sud.SudNetWorkDepository;
import com.tongdaxing.xchat_core.sud.bean.SudGameInfoBean;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.room.avroom.dialog.multi.MultiGuestRuleDialog;
import com.wooya.mobile.room.avroom.dialog.room.RoomSelectBackgroundDialog;
import com.wooya.mobile.room.avroom.fragment.prepare.LivePreviewFragment;
import com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog;
import com.wooya.mobile.room.partymode.dialog.PartyModeSelectDialog;
import com.wooya.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import com.wooya.mobile.ui.widget.view.OnlineVapAnimView;
import defpackage.cd5;
import defpackage.fxd;
import defpackage.h76;
import defpackage.lp5;
import defpackage.po7;
import defpackage.tf0;
import defpackage.u66;
import defpackage.yo7;
import io.reactivex.subjects.b;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

@ev2(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Self / Owner View, Host / Room Owner vs Audience
 * Self / Owner View Signals: currentUid
 * Domain Role Signals: isRoomOwner, setupLocalVideo
 * Key Role Branches:
 *   - L238 [Host / Master / Slave]: if (!AvRoomDataManager.get().isRoomOwner() || currentRoomInfo.getType() != i) {
 */
public final class LivePreviewFragment extends TakePhotoMvpFragment<h76, VideoRoomDetailPresenter> implements h76 {
    public static final /* synthetic */ int v = 0;
    public cd5 a;
    public int e;
    public List g;
    public int h;
    public String i;
    public String j;
    public String k;
    public boolean n;
    public String o;
    public String p;
    public String q;
    public boolean r;
    public boolean s;
    public tf0 t;
    public String b = UiStateKt.toastDefault;
    public String c = UiStateKt.toastDefault;
    public boolean d = true;
    public int f = 6;
    public int l = 1;
    public int m = 11;
    public final ta7 u = a.a(LazyThreadSafetyMode.NONE, new lp5(this, 28));

    public static final void a7(LivePreviewFragment livePreviewFragment) {
        int i = CommonWebViewActivity.S;
        Context context = ((BaseMvpFragment) livePreviewFragment).mContext;
        context.getClass();
        f18.H0(context, BaseUrl.ANCHOR_AUTHENTICATION);
        FragmentActivity activity = livePreviewFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void b7(LivePreviewFragment livePreviewFragment) {
        int i = CommonWebViewActivity.S;
        Context context = ((BaseMvpFragment) livePreviewFragment).mContext;
        context.getClass();
        f18.H0(context, BaseUrl.USER_AGREEMENT);
    }

    @Override // defpackage.u66
    public final void F6(SudGameInfoBean sudGameInfoBean, long j) {
        String string;
        if (sudGameInfoBean == null || sudGameInfoBean.getRoomId() != j || (sudGameInfoBean.getStatus() != 2 && sudGameInfoBean.getStatus() != 1)) {
            U4(j);
            return;
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            String gameMark = sudGameInfoBean.getGameMark();
            GameConfigBean.Companion companion = GameConfigBean.Companion;
            if (Intrinsics.b(gameMark, companion.getGAME_MARK_LUDO())) {
                string = getString(R.string.ludo);
            } else {
                string = Intrinsics.b(gameMark, companion.getGAME_MARK_DOMINO()) ? getString(R.string.sud_domino) : UiStateKt.toastDefault;
            }
            dialogManager.m(getString(R.string.sud_already_live_should_close_check_result3, new Object[]{string}), true, new hg2(this, sudGameInfoBean, j, 3));
        }
    }

    @Override // defpackage.h76
    public final void I1(Long l) {
        final long jLongValue = l.longValue();
        final VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        ((SudNetWorkDepository) mvpPresenter.e.getValue()).getMyLudoInfoCallBack(GameConfigBean.Companion.getGAME_MARK_LUDO(), new HttpRequestCallBack<SudGameInfoBean>() { // from class: com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter$getSudGameInfo$1
            public final void onFailure(int i, String str) {
                u66 u66Var = (u66) mvpPresenter.getMvpView();
                if (u66Var != null) {
                    u66Var.U4(jLongValue);
                }
            }

            public final void onSuccess(String str, Object obj) {
                SudGameInfoBean sudGameInfoBean = (SudGameInfoBean) obj;
                u66 u66Var = (u66) mvpPresenter.getMvpView();
                if (u66Var != null) {
                    u66Var.F6(sudGameInfoBean, jLongValue);
                }
            }
        });
    }

    @Override // defpackage.u66
    public final void U4(long j) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.m(getString(R.string.already_live_should_close_check_result), true, new it4(j, 1, this));
        }
    }

    public final void V6() {
        cd5 cd5Var = this.a;
        if (cd5Var != null) {
            CommonViewExtKt.visible(cd5Var.v, this.s && this.f == 6);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void W6() {
        cd5 cd5Var = this.a;
        if (cd5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(cd5Var.w, this.f == 8);
        int i = this.f;
        if (i == 3) {
            cd5 cd5Var2 = this.a;
            if (cd5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            if (cd5Var2.e.getDrawable() == null) {
                cd5 cd5Var3 = this.a;
                if (cd5Var3 != null) {
                    com.tongdaxing.erban.libcommon.glide.a.w(cd5Var3.e, R.mipmap.ic_live_start_audio_bg);
                    return;
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
            return;
        }
        if (i != 8) {
            return;
        }
        cd5 cd5Var4 = this.a;
        if (cd5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        if (cd5Var4.q.getDrawable() == null) {
            cd5 cd5Var5 = this.a;
            if (cd5Var5 != null) {
                cd5Var5.q.setImageResource(R.mipmap.ic_live_start_video_bg);
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    @Override // defpackage.h76
    public final void X5(Long l) {
        long jLongValue = l.longValue();
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.k(getString(R.string.close_pk), getString(R.string.already_live_should_close_check_result2), getString(R.string.reback_pk), getString(R.string.close), (String) null, true, new l23(this, jLongValue));
        }
    }

    public final void X6(int i) {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            if (!AvRoomDataManager.get().isRoomOwner() || currentRoomInfo.getType() != i) { // [ROLE: Host / Master / Slave]
                currentRoomInfo = null;
            }
            if (currentRoomInfo != null) {
                toast(getString(R.string.already_live_current_room));
                return;
            }
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        getMvpPresenter().g0(i, StringUtils.isNotEmpty(this.c) ? this.c : this.b);
    }

    @Override // defpackage.u66
    public final void Y3() {
        X6(this.f);
    }

    public final void Y6(int i) {
        List list;
        LivePrepareInfo livePrepareInfoZ6;
        if (i == 0) {
            this.e = 0;
            this.f = 6;
        } else if (i == 1) {
            this.e = 1;
            this.f = 8;
        } else if (i == 2) {
            this.e = 2;
            this.f = 3;
        }
        V6();
        String str = this.c;
        if ((str == null || str.length() == 0) && (list = this.g) != null) {
            if (list.isEmpty() || i < 0 || i >= list.size()) {
                list = null;
            }
            if (list != null && ((LivePrepareInfo) list.get(i)) != null && (livePrepareInfoZ6 = Z6(this.f)) != null) {
                cd5 cd5Var = this.a;
                if (cd5Var == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                com.tongdaxing.erban.libcommon.glide.a.g(cd5Var.j, livePrepareInfoZ6.getAvatar(), false, 0, 4);
                String avatar = livePrepareInfoZ6.getAvatar();
                avatar.getClass();
                this.b = avatar;
            }
        }
        wt6.F("LivePreviewFragment", ric.o(z8.r("LivePreviewFragment doSelectItemChanged ", this.f, " 1 ", this.o, " 2 "), this.p, " 3 ", this.q, " "), new long[]{701, 704});
        int i2 = this.f;
        if (i2 == 3) {
            cd5 cd5Var2 = this.a;
            if (cd5Var2 != null) {
                cd5Var2.a.setText(this.o);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (i2 == 6) {
            cd5 cd5Var3 = this.a;
            if (cd5Var3 != null) {
                cd5Var3.a.setText(this.p);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (i2 != 8) {
            return;
        }
        cd5 cd5Var4 = this.a;
        if (cd5Var4 != null) {
            cd5Var4.a.setText(this.q);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final LivePrepareInfo Z6(int i) {
        if (!sxe.F(this.g)) {
            return null;
        }
        List<LivePrepareInfo> list = this.g;
        list.getClass();
        for (LivePrepareInfo livePrepareInfo : list) {
            if (livePrepareInfo.getRoomType() == i) {
                return livePrepareInfo;
            }
        }
        return null;
    }

    @Override // defpackage.h76
    public final void a2(List list) {
        Object next;
        if (list == null || list.isEmpty()) {
            toast(getString(R.string.return_data_error));
            finish();
            return;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((LivePrepareInfo) next).getRoomType() != 6);
        LivePrepareInfo livePrepareInfo = (LivePrepareInfo) next;
        boolean z = true;
        if (livePrepareInfo != null) {
            this.s = livePrepareInfo.getWidth() > 360;
            V6();
            RtcEncoderConfigurationFactory.INSTANCE.updateNewSoloSize(livePrepareInfo.getWidth(), livePrepareInfo.getHeight());
        }
        this.g = list;
        wt6.Y("LivePrepareFragment", "setupPrepare -- soloVideoLiveChannel : " + list, new long[]{701});
        LivePrepareInfo livePrepareInfoZ6 = Z6(this.f);
        if (livePrepareInfoZ6 != null) {
            String avatar = livePrepareInfoZ6.getAvatar();
            avatar.getClass();
            this.b = avatar;
            com.tongdaxing.erban.lib_stream.a aVar = com.tongdaxing.erban.lib_stream.a.a;
            com.tongdaxing.erban.lib_stream.a.f = livePrepareInfoZ6.getVideoChannel();
            if (livePrepareInfoZ6.getRoomType() != 6 && livePrepareInfoZ6.getRoomType() != 8) {
                z = false;
            }
            aVar.m(z);
            cd5 cd5Var = this.a;
            if (cd5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.g(cd5Var.j, livePrepareInfoZ6.getAvatar(), false, 0, 4);
        }
        boolean z2 = this.d;
        cd5 cd5Var2 = this.a;
        if (z2) {
            if (cd5Var2 != null) {
                cd5Var2.l.setImageResource(R.mipmap.ic_live_start_mic);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (cd5Var2 != null) {
            cd5Var2.l.setImageResource(R.mipmap.ic_live_start_mic_disable);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void c7() {
        if (this.n || this.e == 2) {
            return;
        }
        this.n = true;
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        CoroutineScopeExtKt.launchIo$default(c.a(viewLifecycleOwner), (dp2) null, new LivePreviewFragment$startPreviewVideo$1(this, null), 1, (Object) null);
    }

    public final void d7() {
        int i = this.l;
        if (i != 1) {
            List list = com.wooya.mobile.room.partymode.a.a;
            cd5 cd5Var = this.a;
            if (cd5Var != null) {
                com.wooya.mobile.room.partymode.a.f(cd5Var.e, (SVGAImageView) null, cd5Var.A, i, 2);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        String str = this.k;
        if (str != null && str.length() != 0) {
            cd5 cd5Var2 = this.a;
            if (cd5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(cd5Var2.A);
            cd5 cd5Var3 = this.a;
            if (cd5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            OnlineVapAnimView onlineVapAnimView = cd5Var3.A;
            onlineVapAnimView.getClass();
            OnlineVapAnimView.c(onlineVapAnimView, this.k);
            return;
        }
        String str2 = this.j;
        if (str2 == null || str2.length() == 0) {
            cd5 cd5Var4 = this.a;
            if (cd5Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            cd5Var4.A.g();
            cd5 cd5Var5 = this.a;
            if (cd5Var5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(cd5Var5.A);
            cd5 cd5Var6 = this.a;
            if (cd5Var6 != null) {
                com.tongdaxing.erban.libcommon.glide.a.w(cd5Var6.e, R.mipmap.ic_live_start_audio_bg);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        cd5 cd5Var7 = this.a;
        if (cd5Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.c(cd5Var7.e, this.j, R.mipmap.ic_live_start_audio_bg);
        cd5 cd5Var8 = this.a;
        if (cd5Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var8.A.g();
        cd5 cd5Var9 = this.a;
        if (cd5Var9 != null) {
            CommonViewExtKt.setGone(cd5Var9.A);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_live_preview;
    }

    public final void initiate() {
        int i = this.f;
        if (i == 3) {
            this.e = 2;
            cd5 cd5Var = this.a;
            if (cd5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            cd5Var.t.V(R.id.transition_live_start_audio);
        } else if (i == 6) {
            cd5 cd5Var2 = this.a;
            if (cd5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            cd5Var2.t.V(R.id.transition_live_start_video1);
            this.e = 0;
            c7();
        } else if (i != 8) {
            this.e = 2;
            cd5 cd5Var3 = this.a;
            if (cd5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            cd5Var3.t.V(R.id.transition_live_start_video1);
            c7();
        } else {
            this.e = 1;
            int i2 = this.h;
            if (i2 == 6) {
                this.h = 6;
                cd5 cd5Var4 = this.a;
                if (cd5Var4 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                cd5Var4.t.V(R.id.transition_live_start_video6);
            } else if (i2 != 9) {
                this.h = 4;
                cd5 cd5Var5 = this.a;
                if (cd5Var5 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                cd5Var5.t.V(R.id.transition_live_start_video4);
            } else {
                this.h = 9;
                cd5 cd5Var6 = this.a;
                if (cd5Var6 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                cd5Var6.t.V(R.id.transition_live_start_video9);
            }
            c7();
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.q(getString(R.string.waiting_text), false);
        }
        getMvpPresenter().W();
        String string = getString(R.string.live_agreement);
        string.getClass();
        String string2 = getString(R.string.live_agreement_name);
        string2.getClass();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ric.h(string, " ", string2));
        spannableStringBuilder.setSpan(new StyleSpan(2), string.length(), spannableStringBuilder.length(), 33);
        cd5 cd5Var7 = this.a;
        if (cd5Var7 != null) {
            cd5Var7.u.setText(spannableStringBuilder);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // defpackage.h76
    public final void k2() {
        String string;
        cd5 cd5Var = this.a;
        if (cd5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        Editable text = cd5Var.a.getText();
        String str = UiStateKt.toastDefault;
        if (text == null || (string = text.toString()) == null) {
            string = UiStateKt.toastDefault;
        }
        long currentUid = fo2.c(IAuthCore.class).getCurrentUid();
        LivePreviewLastSelectBean livePreviewLastSelectBean = new LivePreviewLastSelectBean();
        livePreviewLastSelectBean.setTitle(string);
        livePreviewLastSelectBean.setVideoTitle(this.p);
        livePreviewLastSelectBean.setVideoTitle2(this.q);
        livePreviewLastSelectBean.setAudioCustomBgId(this.i);
        livePreviewLastSelectBean.setAudioCustomBgUrl(this.j);
        livePreviewLastSelectBean.setAudioCustomBgVggUrl(this.k);
        livePreviewLastSelectBean.setRoomType(this.f);
        livePreviewLastSelectBean.setVideoSeats(this.h);
        livePreviewLastSelectBean.setAudioSeats(this.m);
        livePreviewLastSelectBean.setAudioMode(this.l);
        Unit unit = Unit.a;
        DemoCache.saveLastLivePreviewBean(currentUid, livePreviewLastSelectBean);
        com.tongdaxing.erban.lib_stream.a aVar = com.tongdaxing.erban.lib_stream.a.a;
        LivePrepareInfo livePrepareInfoZ6 = Z6(this.f);
        com.tongdaxing.erban.lib_stream.a.f = livePrepareInfoZ6 != null ? livePrepareInfoZ6.getVideoChannel() : 6;
        if (this.l == 7) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_Room_Mode_Video_Start_1770);
        }
        Pair pair = new Pair("coverUrl", StringUtils.isNotEmpty(this.c) ? this.c : this.b);
        Pair pair2 = new Pair("title", string);
        Pair pair3 = new Pair("roomType", Integer.valueOf(this.f));
        Pair pair4 = new Pair("isCanConnectMic", Boolean.valueOf(this.e == 0 ? this.d : false));
        Pair pair5 = new Pair("seatCount", Integer.valueOf(this.e == 2 ? this.m : this.h));
        Pair pair6 = new Pair("roomMode", Integer.valueOf(this.l));
        if (RoomInfo.canModeChangeBg(this.l)) {
            str = this.i;
        }
        getParentFragmentManager().f0(ep.h(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, new Pair("audioCustomBgId", str)}), "LivePreviewFragment_RESULT");
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = cd5.B;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        cd5 cd5Var = (cd5) hbe.inflateInternal(layoutInflater, R.layout.fragment_live_preview, viewGroup, false, (Object) null);
        cd5Var.getClass();
        this.a = cd5Var;
        View root = cd5Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getChildFragmentManager().g0("PartyModeSelectDialog_RESULT_SAVE", this, new po7(this, 0));
        getChildFragmentManager().g0("RoomSelectBackgroundDialog_RESULT", this, new po7(this, 1));
        getChildFragmentManager().g0("FaceUnityLoadProgressDialog_RESULT", this, new po7(this, 2));
        LivePreviewLastSelectBean lastLivePreviewBean = DemoCache.getLastLivePreviewBean(fo2.c(IAuthCore.class).getCurrentUid());
        if (lastLivePreviewBean != null) {
            this.f = lastLivePreviewBean.getRoomType();
            this.h = lastLivePreviewBean.getVideoSeats();
            this.m = lastLivePreviewBean.getAudioSeats();
            this.l = lastLivePreviewBean.getAudioMode();
            this.j = lastLivePreviewBean.getAudioCustomBgUrl();
            this.k = lastLivePreviewBean.getAudioCustomBgVggUrl();
            this.i = lastLivePreviewBean.getAudioCustomBgId();
            this.o = lastLivePreviewBean.getTitle();
            this.p = lastLivePreviewBean.getVideoTitle();
            this.q = lastLivePreviewBean.getVideoTitle2();
        }
    }

    public final void onDestroyView() {
        FaceBeautySource.INSTANCE.setupLocalVideo((View) null);
        tf0 tf0Var = this.t;
        if (tf0Var != null) {
            cd5 cd5Var = this.a;
            if (cd5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            cd5Var.a.removeTextChangedListener(tf0Var);
        }
        cd5 cd5Var2 = this.a;
        if (cd5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var2.b.removeView(cd5Var2.s);
        cd5 cd5Var3 = this.a;
        if (cd5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var3.a.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var4 = this.a;
        if (cd5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var4.i.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var5 = this.a;
        if (cd5Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var5.h.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var6 = this.a;
        if (cd5Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var6.j.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var7 = this.a;
        if (cd5Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var7.u.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var8 = this.a;
        if (cd5Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var8.z.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var9 = this.a;
        if (cd5Var9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var9.g.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var10 = this.a;
        if (cd5Var10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var10.l.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var11 = this.a;
        if (cd5Var11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var11.y.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var12 = this.a;
        if (cd5Var12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var12.m.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var13 = this.a;
        if (cd5Var13 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var13.n.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var14 = this.a;
        if (cd5Var14 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var14.o.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var15 = this.a;
        if (cd5Var15 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var15.p.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var16 = this.a;
        if (cd5Var16 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var16.r.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var17 = this.a;
        if (cd5Var17 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var17.c.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var18 = this.a;
        if (cd5Var18 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var18.d.setOnClickListener((View.OnClickListener) null);
        cd5 cd5Var19 = this.a;
        if (cd5Var19 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var19.f.setOnClickListener((View.OnClickListener) null);
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onDestroyView();
    }

    public final void onPause() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onPause();
        this.r = true;
        this.n = false;
        com.tongdaxing.erban.lib_stream.a aVar = com.tongdaxing.erban.lib_stream.a.a;
        com.tongdaxing.erban.lib_stream.a.N(false);
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        this.r = false;
        c7();
    }

    public final void onSetListener() {
        tf0 tf0Var = new tf0(this, 8);
        this.t = tf0Var;
        cd5 cd5Var = this.a;
        if (cd5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var.a.addTextChangedListener(tf0Var);
        cd5 cd5Var2 = this.a;
        if (cd5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var2.i.setOnClickListener(new View.OnClickListener() { // from class: qo7
            public final void onClick(View view) {
                int i = LivePreviewFragment.v;
                this.a.finish();
            }
        });
        cd5 cd5Var3 = this.a;
        if (cd5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var3.h.setOnClickListener(new yo7());
        cd5 cd5Var4 = this.a;
        if (cd5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var4.j.setOnClickListener(new View.OnClickListener() { // from class: zo7
            public final void onClick(View view) {
                int i = LivePreviewFragment.v;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_change_the_broadcast_cover_1550);
                LivePreviewFragment livePreviewFragment = this.a;
                jm3 dialogManager = livePreviewFragment.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.i(livePreviewFragment.getString(R.string.cancel), (List) livePreviewFragment.u.getValue());
                }
            }
        });
        cd5 cd5Var5 = this.a;
        if (cd5Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var5.u.setOnClickListener(new View.OnClickListener() { // from class: io7
            public final void onClick(View view) {
                LivePreviewFragment.b7(this.a);
            }
        });
        cd5 cd5Var6 = this.a;
        if (cd5Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var6.z.setOnClickListener(new View.OnClickListener() { // from class: jo7
            public final void onClick(View view) {
                int i = LivePreviewFragment.v;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_start_live_broadcast_1550);
                LivePreviewFragment livePreviewFragment = this.a;
                livePreviewFragment.X6(livePreviewFragment.f);
            }
        });
        cd5 cd5Var7 = this.a;
        if (cd5Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var7.g.setOnClickListener(new View.OnClickListener() { // from class: ko7
            public final void onClick(View view) {
                int i = LivePreviewFragment.v;
                this.a.showDialogFragment(new LiveRoomFaceUnityDialog());
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_beautify_1550);
            }
        });
        cd5 cd5Var8 = this.a;
        if (cd5Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var8.l.setOnClickListener(new View.OnClickListener() { // from class: lo7
            public final void onClick(View view) {
                LivePreviewFragment livePreviewFragment = this.a;
                boolean z = livePreviewFragment.d;
                livePreviewFragment.d = !z;
                cd5 cd5Var9 = livePreviewFragment.a;
                if (z) {
                    if (cd5Var9 != null) {
                        cd5Var9.l.setImageResource(R.mipmap.ic_live_start_mic_disable);
                        return;
                    } else {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                }
                if (cd5Var9 != null) {
                    cd5Var9.l.setImageResource(R.mipmap.ic_live_start_mic);
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        cd5 cd5Var9 = this.a;
        if (cd5Var9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var9.y.setOnClickListener(new View.OnClickListener() { // from class: mo7
            public final void onClick(View view) {
                int i = LivePreviewFragment.v;
                this.a.showDialogFragment(new MultiGuestRuleDialog());
            }
        });
        cd5 cd5Var10 = this.a;
        if (cd5Var10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var10.m.setOnClickListener(new View.OnClickListener() { // from class: no7
            public final void onClick(View view) {
                int i = LivePreviewFragment.v;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_switch_the_wheat_position_1550);
                LivePreviewFragment livePreviewFragment = this.a;
                livePreviewFragment.h = 4;
                cd5 cd5Var11 = livePreviewFragment.a;
                if (cd5Var11 != null) {
                    cd5Var11.t.f0(R.id.transition_live_start_video4);
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        cd5 cd5Var11 = this.a;
        if (cd5Var11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var11.n.setOnClickListener(new View.OnClickListener() { // from class: oo7
            public final void onClick(View view) {
                int i = LivePreviewFragment.v;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_switch_the_wheat_position_1550);
                LivePreviewFragment livePreviewFragment = this.a;
                livePreviewFragment.h = 6;
                cd5 cd5Var12 = livePreviewFragment.a;
                if (cd5Var12 != null) {
                    cd5Var12.t.f0(R.id.transition_live_start_video6);
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        cd5 cd5Var12 = this.a;
        if (cd5Var12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var12.o.setOnClickListener(new View.OnClickListener() { // from class: so7
            public final void onClick(View view) {
                int i = LivePreviewFragment.v;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_switch_the_wheat_position_1550);
                LivePreviewFragment livePreviewFragment = this.a;
                livePreviewFragment.h = 9;
                cd5 cd5Var13 = livePreviewFragment.a;
                if (cd5Var13 != null) {
                    cd5Var13.t.f0(R.id.transition_live_start_video9);
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        cd5 cd5Var13 = this.a;
        if (cd5Var13 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var13.p.setOnClickListener(new View.OnClickListener() { // from class: to7
            public final void onClick(View view) {
                int i = LivePreviewFragment.v;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_the_video_room_tab_1550);
                LivePreviewFragment livePreviewFragment = this.a;
                livePreviewFragment.Y6(0);
                livePreviewFragment.W6();
                cd5 cd5Var14 = livePreviewFragment.a;
                if (cd5Var14 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                cd5Var14.t.f0(R.id.transition_live_start_video1);
                livePreviewFragment.c7();
            }
        });
        cd5 cd5Var14 = this.a;
        if (cd5Var14 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var14.r.setOnClickListener(new View.OnClickListener() { // from class: uo7
            public final void onClick(View view) {
                int i = LivePreviewFragment.v;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_the_multi_person_video_room_tab_1550);
                LivePreviewFragment livePreviewFragment = this.a;
                livePreviewFragment.Y6(1);
                livePreviewFragment.W6();
                int i2 = livePreviewFragment.h;
                cd5 cd5Var15 = livePreviewFragment.a;
                if (i2 != 6) {
                    if (i2 != 9) {
                        if (cd5Var15 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        cd5Var15.t.f0(R.id.transition_live_start_video4);
                    } else {
                        if (cd5Var15 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        cd5Var15.t.f0(R.id.transition_live_start_video9);
                    }
                } else {
                    if (cd5Var15 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    cd5Var15.t.f0(R.id.transition_live_start_video6);
                }
                livePreviewFragment.c7();
            }
        });
        cd5 cd5Var15 = this.a;
        if (cd5Var15 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var15.c.setOnClickListener(new View.OnClickListener() { // from class: vo7
            public final void onClick(View view) {
                int i = LivePreviewFragment.v;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_the_voice_room_tab_1550);
                LivePreviewFragment livePreviewFragment = this.a;
                livePreviewFragment.Y6(2);
                livePreviewFragment.W6();
                cd5 cd5Var16 = livePreviewFragment.a;
                if (cd5Var16 != null) {
                    cd5Var16.t.f0(R.id.transition_live_start_audio);
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        cd5 cd5Var16 = this.a;
        if (cd5Var16 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var16.d.setOnClickListener(new View.OnClickListener() { // from class: wo7
            public final void onClick(View view) {
                int i = LivePreviewFragment.v;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_room_background_1550);
                LivePreviewFragment livePreviewFragment = this.a;
                if (!RoomInfo.canModeChangeBg(livePreviewFragment.l)) {
                    SingleToastUtil.showToast(R.string.room_mode_cannot_change_bg_tip);
                    return;
                }
                String str = livePreviewFragment.i;
                Bundle bundle = new Bundle();
                bundle.putLong("roomId", -1L);
                bundle.putString("backPic", str);
                RoomSelectBackgroundDialog roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
                roomSelectBackgroundDialog.setArguments(bundle);
                a0 childFragmentManager = livePreviewFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                roomSelectBackgroundDialog.show(childFragmentManager, "RoomSelectBackgroundDialog");
            }
        });
        cd5 cd5Var17 = this.a;
        if (cd5Var17 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var17.f.setOnClickListener(new View.OnClickListener() { // from class: xo7
            public final void onClick(View view) {
                int i = LivePreviewFragment.v;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_room_theme_1550);
                LivePreviewFragment livePreviewFragment = this.a;
                int i2 = livePreviewFragment.l;
                int i3 = livePreviewFragment.m;
                PartyModeSelectDialog partyModeSelectDialog = new PartyModeSelectDialog();
                Bundle bundleG = gs7.g(i2, "roomId", "roomModeId", -1L);
                bundleG.putInt("roomSeat", i3);
                partyModeSelectDialog.setArguments(bundleG);
                partyModeSelectDialog.show(livePreviewFragment.getChildFragmentManager(), "PartyModeSelectDialog");
            }
        });
        W6();
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2) {
        if (this.r) {
            return;
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        if (str == null) {
            str = UiStateKt.toastDefault;
        }
        this.c = str;
        cd5 cd5Var = this.a;
        if (cd5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        cd5Var.k.setVisibility(8);
        cd5 cd5Var2 = this.a;
        if (cd5Var2 != null) {
            com.tongdaxing.erban.libcommon.glide.a.g(cd5Var2.j, this.c, false, 0, 4);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        toast(getString(R.string.upload_failed));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        d7();
        int i = this.f;
        if (i == 3) {
            String str2 = this.o;
            if (str2 != null) {
                cd5 cd5Var = this.a;
                if (cd5Var == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                cd5Var.a.setText(str2);
            }
        } else if (i == 6) {
            String str3 = this.p;
            if (str3 != null) {
                cd5 cd5Var2 = this.a;
                if (cd5Var2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                cd5Var2.a.setText(str3);
            }
        } else if (i == 8 && (str = this.q) != null) {
            cd5 cd5Var3 = this.a;
            if (cd5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            cd5Var3.a.setText(str);
        }
        if (Build.VERSION.SDK_INT > 31) {
            checkPermission(new i67(1), R.string.ask_again, new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_ADVERTISE"});
        }
        int i2 = this.l;
        if (i2 > 1) {
            getMvpPresenter().J(i2);
        }
        VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        final b bVar = new b();
        fxd fxdVar = mvpPresenter.c;
        fxdVar.getRequest(UriProvider.getFaceConfig(), fxdVar.getDefaultParams(), new HttpRequestCallBack<String>() { // from class: com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter$getFaceConfig$1
            public final void onFailure(int i3, String str4) {
                bVar.onSuccess(Boolean.FALSE);
            }

            public final void onSuccess(String str4, Object obj) {
                bVar.onSuccess(Boolean.TRUE);
                FaceUnityConfigure faceUnityConfigure = (FaceUnityConfigure) JsonParser.fromJson((String) obj, FaceUnityConfigure.class);
                if (faceUnityConfigure != null) {
                    FaceBeautySource.INSTANCE.updateConfig(faceUnityConfigure);
                }
            }
        });
    }

    @Override // defpackage.u66
    public final void q() {
        this.l = 1;
        this.m = 11;
        this.k = null;
        this.j = null;
        d7();
    }

    @Override // defpackage.h76
    public final void t(String str) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.l(str, getString(R.string.confirm_to_verify), getString(R.string.cancel), false, new po7(this, 3));
        }
    }

    public final void takeFail(TResult tResult, String str) {
        toast(str);
    }

    public final void takeSuccess(TResult tResult) {
        if (tResult != null) {
            if (tResult.getImage() != null && !TextUtils.isEmpty(tResult.getImage().getCompressPath())) {
                String compressPath = tResult.getImage().getCompressPath();
                compressPath.getClass();
                if (d.k(compressPath, "gif", false)) {
                    AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
                    if (!appGlobalVariable.enableUploadGif()) {
                        SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.upload_avatar_gif_level_tip, new Object[]{String.valueOf(appGlobalVariable.enableUpLoadLevel())}));
                        return;
                    } else if (tResult.getImage().getSize() > 2097152) {
                        SingleToastUtil.showToast(R.string.upload_avatar_gif_big_tip);
                        return;
                    }
                }
            }
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.p();
            }
            fo2.c(IFileCore.class).upload(new File(tResult.getImage().getOriginalPath()));
        }
    }

    @Override // defpackage.h76
    public final void u0() {
        cd5 cd5Var = this.a;
        if (cd5Var != null) {
            CommonViewExtKt.setVisible(cd5Var.k);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}
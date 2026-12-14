package com.wooya.mobile.room.partymode.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.os.Bundle;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.roommode.RoomModeDetailInfoBean;
import com.tongdaxing.xchat_core.room.bean.roommode.RoomModeMicInfoBean;
import com.tongdaxing.xchat_core.room.bean.roommode.RoomModePriceBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.sud.bean.SudGameInfoBean;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_core.view.OnlineImageView;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.avroom.widget.rank.MarqueeTextView;
import com.wooya.mobile.room.partymode.adapter.PartyModePricesAdapter;
import com.wooya.mobile.room.partymode.adapter.PartyModeSeatAdapter;
import com.wooya.mobile.room.partymode.dialog.PartyModeDetailDialog;
import com.wooya.mobile.room.partymode.dialog.PartyModeRenewDialog;
import com.wooya.mobile.room.partymode.presenter.PartyModePresenter;
import com.wooya.mobile.room.partymode.presenter.PartyModePresenter$getModeDetail$1;
import com.wooya.mobile.room.partymode.presenter.PartyModePresenter$saveBasePartyMode$1;
import defpackage.an9;
import defpackage.cod;
import defpackage.eod;
import defpackage.fod;
import defpackage.kc9;
import defpackage.n66;
import defpackage.rm3;
import defpackage.yp2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@ev2(PartyModePresenter.class)
public final class PartyModeDetailDialog extends BaseMvpDialogFragment<n66, PartyModePresenter> implements n66, kc9 {
    public int i;
    public final ta7 j;
    public final ta7 k;
    public final ta7 l;
    public int m;
    public int n;
    public final PartyModeSeatAdapter o;
    public final PartyModePricesAdapter p;
    public cod q;
    public rm3 r;
    public int s;

    public PartyModeDetailDialog() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i = 0;
        this.j = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: cn9
            public final /* synthetic */ PartyModeDetailDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                PartyModeDetailDialog partyModeDetailDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = partyModeDetailDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("initSeatCount") : 0);
                    case 1:
                        Bundle arguments2 = partyModeDetailDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("modeId") : 0);
                    default:
                        Bundle arguments3 = partyModeDetailDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("roomId") : 0L);
                }
            }
        });
        final int i2 = 1;
        this.k = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: cn9
            public final /* synthetic */ PartyModeDetailDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                PartyModeDetailDialog partyModeDetailDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = partyModeDetailDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("initSeatCount") : 0);
                    case 1:
                        Bundle arguments2 = partyModeDetailDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("modeId") : 0);
                    default:
                        Bundle arguments3 = partyModeDetailDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("roomId") : 0L);
                }
            }
        });
        final int i3 = 2;
        this.l = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: cn9
            public final /* synthetic */ PartyModeDetailDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                PartyModeDetailDialog partyModeDetailDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = partyModeDetailDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("initSeatCount") : 0);
                    case 1:
                        Bundle arguments2 = partyModeDetailDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("modeId") : 0);
                    default:
                        Bundle arguments3 = partyModeDetailDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("roomId") : 0L);
                }
            }
        });
        this.o = new PartyModeSeatAdapter(false);
        this.p = new PartyModePricesAdapter(false);
    }

    public final int U6() {
        return ((Number) this.j.getValue()).intValue();
    }

    public final int V6() {
        return ((Number) this.k.getValue()).intValue();
    }

    public final void W6() {
        SudGameInfoBean sudGameInfo;
        List<eod> micInfos;
        SudGameInfoBean sudGameInfo2 = AvRoomDataManager.get().getSudGameInfo();
        Object gameMark = null;
        if (((sudGameInfo2 != null && sudGameInfo2.getStatus() == 1) || ((sudGameInfo = AvRoomDataManager.get().getSudGameInfo()) != null && sudGameInfo.getStatus() == 2)) && V6() != 1) {
            SudGameInfoBean sudGameInfo3 = AvRoomDataManager.get().getSudGameInfo();
            gameMark = sudGameInfo3 != null ? sudGameInfo3.getGameMark() : null;
            GameConfigBean.Companion companion = GameConfigBean.Companion;
            SingleToastUtil.showToast(getString(R.string.sud_room_mode_open_error, new Object[]{Intrinsics.b(gameMark, companion.getGAME_MARK_LUDO()) ? getString(R.string.ludo) : Intrinsics.b(gameMark, companion.getGAME_MARK_DOMINO()) ? getString(R.string.sud_domino) : UiStateKt.toastDefault}));
            return;
        }
        if (this.n == 0) {
            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
            int roomMode = currentRoomInfo != null ? currentRoomInfo.getRoomMode() : 0;
            RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
            int micNum = currentRoomInfo2 != null ? currentRoomInfo2.getMicNum() : 0;
            final PartyModePresenter mvpPresenter = getMvpPresenter();
            if (mvpPresenter != null) {
                com.wooya.mobile.room.model.a aVar = mvpPresenter.a;
                HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.partymode.presenter.PartyModePresenter$cancelPartyMode$1
                    public final void onFailure(int i, String str) {
                        PartyModePresenter partyModePresenter = mvpPresenter;
                        n66 n66Var = (n66) partyModePresenter.getMvpView();
                        if (n66Var != null) {
                            n66Var.dismissDialog();
                        }
                        n66 n66Var2 = (n66) partyModePresenter.getMvpView();
                        if (n66Var2 != null) {
                            n66Var2.toast(str);
                        }
                    }

                    public final void onSuccess(String str, Object obj) {
                        PartyModePresenter partyModePresenter = mvpPresenter;
                        n66 n66Var = (n66) partyModePresenter.getMvpView();
                        if (n66Var != null) {
                            n66Var.dismissDialog();
                        }
                        n66 n66Var2 = (n66) partyModePresenter.getMvpView();
                        if (n66Var2 != null) {
                            n66Var2.toast(R.string.save_success);
                        }
                        n66 n66Var3 = (n66) partyModePresenter.getMvpView();
                        if (n66Var3 != null) {
                            n66Var3.m1();
                        }
                    }
                };
                Map defaultParams = aVar.getDefaultParams();
                defaultParams.put("micNum", String.valueOf(micNum));
                defaultParams.put("roomMode", String.valueOf(roomMode));
                aVar.postRequest(UriProvider.sendRoomSuspend(), defaultParams, httpRequestCallBack);
            }
        } else {
            cod codVar = this.q;
            if (codVar == null || (micInfos = codVar.getMicInfos()) == null) {
                return;
            }
            for (Object obj : micInfos) {
                if (((eod) obj).getMicNum() == this.n) {
                    gameMark = obj;
                    break;
                }
            }
            eod eodVar = (eod) gameMark;
            if (eodVar == null) {
                return;
            }
            int i = V6() != 3 ? -1 : 2;
            PartyModePresenter mvpPresenter2 = getMvpPresenter();
            if (mvpPresenter2 != null) {
                ((Number) this.l.getValue()).longValue();
                int iV6 = V6();
                int micNum2 = eodVar.getMicNum() + 1;
                mvpPresenter2.a.r(iV6, i, micNum2, new PartyModePresenter$saveBasePartyMode$1(iV6, mvpPresenter2, micNum2));
            }
            FirebaseStatisticManager.onFirebaseEvent("RoomMode_" + V6() + "_seats_" + eodVar.getMicNum() + "_Save_1770");
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
    }

    public final boolean X6() {
        int iU6 = U6();
        int i = this.n;
        if (iU6 == i || i == -1) {
            return false;
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager == null) {
            return true;
        }
        dialogManager.l(getString(R.string.room_card_save_tip), getString(R.string.save), getString(R.string.cancel), true, new cu8(this, 6));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
    
        r2 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y6(int i) {
        eod eodVar;
        Object next;
        cod codVar = this.q;
        if (codVar != null) {
            int mlLevel = codVar.getMlLevel();
            UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
            int i2 = cacheLoginUserInfo != null ? cacheLoginUserInfo.videoRoomExperLevel : 0;
            List<eod> micInfos = codVar.getMicInfos();
            Throwable th = null;
            if (micInfos != null) {
                Iterator it = micInfos.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((eod) next).getMicNum() != i);
                eodVar = (eod) next;
            } else {
                eodVar = null;
            }
            if (eodVar == null) {
                rm3 rm3Var = this.r;
                if (rm3Var == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rm3Var.e.setText(R.string.txt_use);
                rm3 rm3Var2 = this.r;
                if (rm3Var2 != null) {
                    rm3Var2.e.changeGradientColor(new int[]{-36270, -109986});
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
            boolean z = V6() != 7 ? false : false;
            String imgUrl = eodVar.getImgUrl();
            if (imgUrl == null || imgUrl.length() == 0) {
                rm3 rm3Var3 = this.r;
                if (rm3Var3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                rm3Var3.f.setResourceOnlineId(eodVar.getImgId());
            } else {
                rm3 rm3Var4 = this.r;
                if (rm3Var4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                com.tongdaxing.erban.libcommon.glide.a.q(rm3Var4.f, eodVar.getImgUrl());
            }
            if (!eodVar.getCanUse() || ((codVar.getPurchaseDuration() <= 0 || !codVar.getCanBuy()) && ((!codVar.getShowCountdown() || codVar.getFreeDuration() <= 0) && !codVar.getAlwaysFree()))) {
                ArrayList arrayList = new ArrayList();
                if (eodVar.getCharmLevel() > 0) {
                    arrayList.add(getString(R.string.room_mode_detail_ml_tips, new Object[]{String.valueOf(eodVar.getCharmLevel())}));
                }
                if (eodVar.getRoomLevel() > 0) {
                    arrayList.add(getString(R.string.room_mode_detail_roomlevel_tips, new Object[]{String.valueOf(eodVar.getRoomLevel())}));
                }
                if (eodVar.getWealthLevel() > 0) {
                    arrayList.add(getString(R.string.room_mode_detail_cf_tips, new Object[]{String.valueOf(eodVar.getWealthLevel())}));
                }
                if (arrayList.isEmpty()) {
                    boolean canBuy = codVar.getCanBuy();
                    rm3 rm3Var5 = this.r;
                    if (canBuy) {
                        if (z) {
                            if (rm3Var5 == null) {
                                Intrinsics.h("binding");
                                throw th;
                            }
                            rm3Var5.k.setText(getString(R.string.room_mode_detail_ml_tips, new Object[]{String.valueOf(Math.max(2, eodVar.getCharmLevel()))}));
                        } else {
                            if (rm3Var5 == null) {
                                Intrinsics.h("binding");
                                throw th;
                            }
                            rm3Var5.k.setText(UiStateKt.toastDefault);
                        }
                    } else {
                        if (rm3Var5 == null) {
                            Intrinsics.h("binding");
                            throw th;
                        }
                        rm3Var5.k.setText(UiStateKt.toastDefault);
                    }
                } else {
                    rm3 rm3Var6 = this.r;
                    if (rm3Var6 == null) {
                        Intrinsics.h("binding");
                        throw th;
                    }
                    MarqueeTextView marqueeTextView = rm3Var6.k;
                    String string = getString(R.string.room_mode_detail_append_tip_or);
                    string.getClass();
                    marqueeTextView.setText(CollectionsKt.R(arrayList, string, (String) null, (String) null, (Function1) null, 62));
                }
            } else {
                if (codVar.getAlwaysFree()) {
                    boolean canBuy2 = codVar.getCanBuy();
                    rm3 rm3Var7 = this.r;
                    if (canBuy2) {
                        if (rm3Var7 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        rm3Var7.k.setText(getString(R.string.room_mode_detail_always_free));
                    } else {
                        if (rm3Var7 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        rm3Var7.k.setText(UiStateKt.toastDefault);
                    }
                } else {
                    boolean showCountdown = codVar.getShowCountdown();
                    rm3 rm3Var8 = this.r;
                    if (showCountdown) {
                        if (rm3Var8 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        rm3Var8.k.setText(getString(R.string.room_mode_countdown, new Object[]{TimeUtils.secondToTime(((long) (codVar.getPurchaseDuration() + codVar.getFreeDuration())) * 1000)}));
                    } else {
                        if (rm3Var8 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        rm3Var8.k.setText(UiStateKt.toastDefault);
                    }
                }
                th = null;
            }
            if (!z && codVar.getCanBuy() && !codVar.getAlwaysFree() && !eodVar.getCanUse() && codVar.getPurchaseDuration() <= 0 && codVar.getFreeDuration() <= 0) {
                rm3 rm3Var9 = this.r;
                if (rm3Var9 == null) {
                    Intrinsics.h("binding");
                    throw th;
                }
                CommonViewExtKt.setVisible(rm3Var9.i);
                rm3 rm3Var10 = this.r;
                if (rm3Var10 == null) {
                    Intrinsics.h("binding");
                    throw th;
                }
                CommonViewExtKt.setGone(rm3Var10.c);
                rm3 rm3Var11 = this.r;
                if (rm3Var11 == null) {
                    Intrinsics.h("binding");
                    throw th;
                }
                CommonViewExtKt.setGone(rm3Var11.b);
                rm3 rm3Var12 = this.r;
                if (rm3Var12 != null) {
                    CommonViewExtKt.setGone(rm3Var12.e);
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw th;
                }
            }
            rm3 rm3Var13 = this.r;
            if (rm3Var13 == null) {
                Intrinsics.h("binding");
                throw th;
            }
            CommonViewExtKt.setGone(rm3Var13.i);
            if ((!codVar.getCanBuy() && !eodVar.getCanUse()) || (codVar.getCanBuy() && z)) {
                rm3 rm3Var14 = this.r;
                if (rm3Var14 == null) {
                    Intrinsics.h("binding");
                    throw th;
                }
                CommonViewExtKt.setGone(rm3Var14.c);
                rm3 rm3Var15 = this.r;
                if (rm3Var15 == null) {
                    Intrinsics.h("binding");
                    throw th;
                }
                CommonViewExtKt.setGone(rm3Var15.b);
                rm3 rm3Var16 = this.r;
                if (rm3Var16 == null) {
                    Intrinsics.h("binding");
                    throw th;
                }
                CommonViewExtKt.setVisible(rm3Var16.e);
                rm3 rm3Var17 = this.r;
                if (rm3Var17 == null) {
                    Intrinsics.h("binding");
                    throw th;
                }
                rm3Var17.e.setEnabled(false);
                rm3 rm3Var18 = this.r;
                if (rm3Var18 == null) {
                    Intrinsics.h("binding");
                    throw th;
                }
                rm3Var18.e.setText(R.string.room_mode_detail_unlock);
                rm3 rm3Var19 = this.r;
                if (rm3Var19 != null) {
                    rm3Var19.e.changeGradientColor(new int[]{-2130706433, -2130706433});
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw th;
                }
            }
            if (!codVar.getCanBuy() || codVar.getAlwaysFree() || codVar.getPurchaseDuration() <= 0) {
                rm3 rm3Var20 = this.r;
                if (rm3Var20 == null) {
                    Intrinsics.h("binding");
                    throw th;
                }
                CommonViewExtKt.setGone(rm3Var20.c);
            } else {
                rm3 rm3Var21 = this.r;
                if (rm3Var21 == null) {
                    Intrinsics.h("binding");
                    throw th;
                }
                CommonViewExtKt.setVisible(rm3Var21.c);
            }
            rm3 rm3Var22 = this.r;
            if (rm3Var22 == null) {
                Intrinsics.h("binding");
                throw th;
            }
            rm3Var22.e.setEnabled(true);
            if (this.i != V6() || eodVar.getMicNum() != this.n) {
                rm3 rm3Var23 = this.r;
                if (rm3Var23 == null) {
                    Intrinsics.h("binding");
                    throw th;
                }
                CommonViewExtKt.setVisible(rm3Var23.e);
                rm3 rm3Var24 = this.r;
                if (rm3Var24 == null) {
                    Intrinsics.h("binding");
                    throw th;
                }
                rm3Var24.e.setText(R.string.txt_use);
                rm3 rm3Var25 = this.r;
                if (rm3Var25 == null) {
                    Intrinsics.h("binding");
                    throw th;
                }
                rm3Var25.e.changeGradientColor(new int[]{-36270, -109986});
                rm3 rm3Var26 = this.r;
                if (rm3Var26 != null) {
                    CommonViewExtKt.setGone(rm3Var26.b);
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw th;
                }
            }
            rm3 rm3Var27 = this.r;
            if (rm3Var27 == null) {
                Intrinsics.h("binding");
                throw th;
            }
            CommonViewExtKt.setVisible(rm3Var27.e);
            rm3 rm3Var28 = this.r;
            if (rm3Var28 == null) {
                Intrinsics.h("binding");
                throw th;
            }
            rm3Var28.e.setText(R.string.theme_store_using);
            rm3 rm3Var29 = this.r;
            if (rm3Var29 == null) {
                Intrinsics.h("binding");
                throw th;
            }
            rm3Var29.e.changeGradientColor(new int[]{-13377101, -16738413});
            int iV6 = V6();
            rm3 rm3Var30 = this.r;
            if (iV6 == 1) {
                if (rm3Var30 != null) {
                    CommonViewExtKt.setGone(rm3Var30.b);
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw th;
                }
            }
            if (rm3Var30 != null) {
                CommonViewExtKt.setVisible(rm3Var30.b);
            } else {
                Intrinsics.h("binding");
                throw th;
            }
        }
    }

    @Override // defpackage.n66
    public final void b() {
        pia.R(this, 6);
    }

    @Override // defpackage.n66
    public final void e2() {
        PartyModePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.a.q(V6(), new PartyModePresenter$getModeDetail$1(mvpPresenter));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // defpackage.n66
    public final void k(RoomModeDetailInfoBean roomModeDetailInfoBean) {
        eod eodVar;
        List<eod> micInfos;
        eod eodVar2;
        List<eod> micInfos2;
        Object next;
        List<eod> micInfos3;
        eod eodVar3;
        god godVar;
        SparseArray sparseArray;
        SparseIntArray sparseIntArray;
        cod.Companion.getClass();
        ArrayList arrayList = new ArrayList();
        List list = com.wooya.mobile.room.partymode.a.a;
        SparseArray sparseArrayB = com.wooya.mobile.room.partymode.a.b(roomModeDetailInfoBean.getMode(), 1);
        god godVar2 = sparseArrayB != null ? (god) sparseArrayB.get(13) : null;
        List<RoomModeMicInfoBean> micInfos4 = roomModeDetailInfoBean.getMicInfos();
        if (micInfos4 != null) {
            int i = 0;
            for (Object obj : micInfos4) {
                int i2 = i + 1;
                if (i < 0) {
                    y42.n();
                    throw null;
                }
                RoomModeMicInfoBean roomModeMicInfoBean = (RoomModeMicInfoBean) obj;
                arrayList.add(new eod(roomModeMicInfoBean.getMicNum(), roomModeMicInfoBean.getCharmLevel(), roomModeMicInfoBean.getWealthLevel(), roomModeMicInfoBean.getRoomLevel(), (godVar2 == null || (sparseIntArray = godVar2.g) == null) ? 0 : sparseIntArray.get(i), (godVar2 == null || (sparseArray = godVar2.h) == null) ? null : (String) sparseArray.get(i), roomModeMicInfoBean.getBeUsed() == 1));
                i = i2;
            }
        }
        this.q = new cod(roomModeDetailInfoBean.getAlwaysFree(), roomModeDetailInfoBean.getFreeDuration(), roomModeDetailInfoBean.getShowCountdown() == 1, roomModeDetailInfoBean.getPurchaseDuration(), roomModeDetailInfoBean.getBeBuy() == 1, arrayList, null, roomModeDetailInfoBean.getUserCharmLevel(), 64, null);
        rm3 rm3Var = this.r;
        if (rm3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        OnlineImageView onlineImageView = rm3Var.h;
        List list2 = com.wooya.mobile.room.partymode.a.a;
        SparseArray sparseArrayB2 = com.wooya.mobile.room.partymode.a.b(V6(), 1);
        onlineImageView.setResourceOnlineId((sparseArrayB2 == null || (godVar = (god) sparseArrayB2.get(15)) == null) ? 0 : godVar.a);
        ArrayList arrayList2 = new ArrayList();
        List<RoomModePriceBean> sellPrices = roomModeDetailInfoBean.getSellPrices();
        if (sellPrices != null) {
            for (RoomModePriceBean roomModePriceBean : sellPrices) {
                arrayList2.add(new fod(roomModePriceBean.getGold(), roomModePriceBean.getType(), null, 4, null));
            }
        }
        if (U6() <= 0) {
            cod codVar = this.q;
            this.m = (codVar == null || (micInfos3 = codVar.getMicInfos()) == null || (eodVar3 = (eod) CollectionsKt.N(0, micInfos3)) == null) ? 0 : eodVar3.getMicNum();
        } else {
            this.m = U6();
        }
        this.p.setNewData(arrayList2);
        int iU6 = U6();
        cod codVar2 = this.q;
        if (codVar2 == null || (micInfos2 = codVar2.getMicInfos()) == null) {
            eodVar = null;
        } else {
            Iterator it = micInfos2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((eod) next).getMicNum() != iU6);
            eodVar = (eod) next;
        }
        if (eodVar == null) {
            cod codVar3 = this.q;
            iU6 = (codVar3 == null || (micInfos = codVar3.getMicInfos()) == null || (eodVar2 = (eod) CollectionsKt.N(0, micInfos)) == null) ? 0 : eodVar2.getMicNum();
        }
        cod codVar4 = this.q;
        this.o.e(iU6, codVar4 != null ? codVar4.getMicInfos() : null);
        Y6(iU6);
        this.s = 0;
        if (roomModeDetailInfoBean.getShowCountdown() != 1 || roomModeDetailInfoBean.getAlwaysFree()) {
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if ((currentRoomInfo == null || V6() != currentRoomInfo.getRoomMode()) && roomModeDetailInfoBean.getPurchaseDuration() <= 0) {
            return;
        }
        yp2.a.a();
    }

    @Override // defpackage.n66
    public final void m1() {
        if (((Number) this.l.getValue()).longValue() > 0) {
            getParentFragmentManager().f0(new Bundle(), "PartyModeDetailDialog_RESULT_SAVE");
            return;
        }
        if (this.n == 0) {
            Bundle bundle = new Bundle();
            bundle.putInt("PartyModeDetailDialog_RESULT_MODE_ID", 1);
            bundle.putInt("PartyModeDetailDialog_RESULT_MODE_SEAT", 11);
            Unit unit = Unit.a;
            getParentFragmentManager().f0(bundle, "PartyModeDetailDialog_RESULT_SAVE");
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("PartyModeDetailDialog_RESULT_MODE_ID", V6());
            bundle2.putInt("PartyModeDetailDialog_RESULT_MODE_SEAT", this.n + 1);
            Unit unit2 = Unit.a;
            getParentFragmentManager().f0(bundle2, "PartyModeDetailDialog_RESULT_SAVE");
        }
        dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        rm3 rm3VarBind = rm3.bind(layoutInflater.inflate(R.layout.dialog_party_mode_detail, viewGroup, false));
        rm3VarBind.getClass();
        this.r = rm3VarBind;
        FrameLayout frameLayout = rm3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getChildFragmentManager().g0("UPDATE", this, new an9(this));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        yp2 yp2Var = yp2.a;
        yp2.b.remove(this);
        yp2Var.b();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        yp2.b.add(this);
        uhf.g(requireActivity().getOnBackPressedDispatcher(), getViewLifecycleOwner(), new be8(this, 21));
        rm3 rm3Var = this.r;
        if (rm3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rm3Var.j.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        rm3 rm3Var2 = this.r;
        if (rm3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView recyclerView = rm3Var2.j;
        PartyModeSeatAdapter partyModeSeatAdapter = this.o;
        recyclerView.setAdapter(partyModeSeatAdapter);
        partyModeSeatAdapter.setOnItemClickListener(new an9(this));
        rm3 rm3Var3 = this.r;
        if (rm3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rm3Var3.e.setOnClickListener(new View.OnClickListener() { // from class: dn9
            public final void onClick(View view2) {
                PartyModeDetailDialog partyModeDetailDialog = this.a;
                partyModeDetailDialog.n = partyModeDetailDialog.m;
                partyModeDetailDialog.i = partyModeDetailDialog.V6();
                partyModeDetailDialog.Y6(partyModeDetailDialog.n);
                rm3 rm3Var4 = partyModeDetailDialog.r;
                if (rm3Var4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(rm3Var4.d);
                Dialog dialog = partyModeDetailDialog.getDialog();
                if (dialog != null) {
                    dialog.setCanceledOnTouchOutside(false);
                }
                Dialog dialog2 = partyModeDetailDialog.getDialog();
                if (dialog2 != null) {
                    dialog2.setCancelable(false);
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_use_1540);
            }
        });
        rm3 rm3Var4 = this.r;
        if (rm3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rm3Var4.c.setOnClickListener(new View.OnClickListener() { // from class: en9
            public final void onClick(View view2) {
                PartyModeDetailDialog partyModeDetailDialog = this.a;
                int iV6 = partyModeDetailDialog.V6();
                int i = partyModeDetailDialog.n;
                List data = partyModeDetailDialog.p.getData();
                data.getClass();
                PartyModeRenewDialog partyModeRenewDialog = new PartyModeRenewDialog();
                Bundle bundle2 = new Bundle();
                bundle2.putInt("modeId", iV6);
                bundle2.putInt("micNum", i);
                bundle2.putParcelableArrayList("list", new ArrayList(data));
                partyModeRenewDialog.setArguments(bundle2);
                partyModeRenewDialog.show(partyModeDetailDialog.getChildFragmentManager(), "PartyModeRenewDialog");
            }
        });
        rm3 rm3Var5 = this.r;
        if (rm3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rm3Var5.g.setOnClickListener(new View.OnClickListener() { // from class: fn9
            public final void onClick(View view2) {
                PartyModeDetailDialog partyModeDetailDialog = this.a;
                if (partyModeDetailDialog.X6()) {
                    return;
                }
                partyModeDetailDialog.dismiss();
            }
        });
        rm3 rm3Var6 = this.r;
        if (rm3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rm3Var6.d.setOnClickListener(new View.OnClickListener() { // from class: gn9
            public final void onClick(View view2) {
                this.a.W6();
            }
        });
        rm3 rm3Var7 = this.r;
        if (rm3Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rm3Var7.i.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        rm3 rm3Var8 = this.r;
        if (rm3Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView recyclerView2 = rm3Var8.i;
        PartyModePricesAdapter partyModePricesAdapter = this.p;
        partyModePricesAdapter.setOnItemClickListener(new sq8(2, partyModePricesAdapter, this));
        recyclerView2.setAdapter(partyModePricesAdapter);
        rm3 rm3Var9 = this.r;
        if (rm3Var9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        rm3Var9.b.setOnClickListener(new View.OnClickListener() { // from class: bn9
            public final void onClick(View view2) {
                List<eod> micInfos;
                eod eodVar;
                PartyModeDetailDialog partyModeDetailDialog = this.a;
                rm3 rm3Var10 = partyModeDetailDialog.r;
                if (rm3Var10 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setGone(rm3Var10.b);
                int micNum = 0;
                partyModeDetailDialog.n = 0;
                cod codVar = partyModeDetailDialog.q;
                if (codVar != null && (micInfos = codVar.getMicInfos()) != null && (eodVar = (eod) CollectionsKt.N(0, micInfos)) != null) {
                    micNum = eodVar.getMicNum();
                }
                partyModeDetailDialog.m = micNum;
                partyModeDetailDialog.Y6(partyModeDetailDialog.n);
                rm3 rm3Var11 = partyModeDetailDialog.r;
                if (rm3Var11 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(rm3Var11.d);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_cancel_use_1540);
            }
        });
        this.n = U6();
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        int roomMode = currentRoomInfo != null ? currentRoomInfo.getRoomMode() : -1;
        this.i = roomMode;
        if (roomMode == V6() && V6() != 1) {
            rm3 rm3Var10 = this.r;
            if (rm3Var10 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(rm3Var10.b);
        }
        PartyModePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.a.q(V6(), new PartyModePresenter$getModeDetail$1(mvpPresenter));
        }
        List list = com.wooya.mobile.room.partymode.a.a;
        rm3 rm3Var11 = this.r;
        if (rm3Var11 != null) {
            com.wooya.mobile.room.partymode.a.i(rm3Var11.l, V6(), -1);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.kc9
    public final void r2(long j) {
        cod codVar = this.q;
        if (codVar == null) {
            return;
        }
        long purchaseDuration = (((long) (codVar.getPurchaseDuration() + codVar.getFreeDuration())) * 1000) - ((long) this.s);
        if (purchaseDuration < 0) {
            PartyModePresenter mvpPresenter = getMvpPresenter();
            if (mvpPresenter != null) {
                mvpPresenter.a.q(V6(), new PartyModePresenter$getModeDetail$1(mvpPresenter));
            }
            yp2.a.b();
            purchaseDuration = 0;
        }
        this.s += 1000;
        rm3 rm3Var = this.r;
        if (rm3Var != null) {
            rm3Var.k.setText(getString(R.string.room_mode_countdown, new Object[]{TimeUtils.secondToTime(purchaseDuration)}));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.kc9
    public final void onCancel() {
    }

    @Override // defpackage.kc9
    public final void v() {
    }
}
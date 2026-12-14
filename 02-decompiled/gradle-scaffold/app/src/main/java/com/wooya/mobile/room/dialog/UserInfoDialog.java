package com.wooya.mobile.room.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBinderMapperImpl;
import com.google.android.material.imageview.ShapeableImageView;
import com.hule.core.mvp.base.AbstractMvpDialogFragment;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.dynamic.DynamicMediaBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.StringExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.nim.cache.NimUserInfoCache;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.room.bean.RoomUserRoleBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.cp.CpUser;
import com.tongdaxing.xchat_core.user.bean.cp.CpUserInfo;
import com.tongdaxing.xchat_core.user.bean.cp.UserCpInfoMain;
import com.tongdaxing.xchat_core.user.bean.labor.LaborInfo;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.utils.ChatUtil;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.wooya.mobile.room.avroom.fragment.base.BaseRoomDetailsFragment;
import com.wooya.mobile.room.dialog.UserInfoDialog;
import com.wooya.mobile.ui.dynamic.activity.DynamicMyActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicUserActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.me.user.widget.UserBadgeView2;
import com.wooya.mobile.ui.me.user.widget.UserInfoCardFamilyView;
import com.wooya.mobile.ui.me.user.widget.UserInfoCardGiftSendView;
import com.wooya.mobile.ui.me.user.widget.UserInfoGuildView;
import com.wooya.mobile.ui.me.user.widget.WearBadgeView2;
import defpackage.avd;
import defpackage.bvd;
import defpackage.iu9;
import defpackage.mod;
import defpackage.nvd;
import defpackage.oo3;
import defpackage.tnb;
import defpackage.wv9;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.single.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 */
public final class UserInfoDialog extends BaseMvpStatusDialogFragment<c66, MinePresenter> implements c66 {
    public ConsumerSingleObserver a;
    public final ta7 b;
    public final ta7 c;
    public oo3 d;
    public final WeakReferenceDelegate e;
    public UserInfo f;
    public long g;
    public boolean h;
    public boolean i;
    public long j;
    public long k;
    public boolean l;
    public mod m;
    public UserInfoCardGiftSendView n;
    public UserInfoCardFamilyView o;
    public UserInfoGuildView p;
    public WearBadgeView2 q;
    public UserBadgeView2 r;
    public static final /* synthetic */ kx6[] t = {new MutablePropertyReference1Impl(UserInfoDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/dialog/UserInfoDialogDelegate;", 0)};
    public static final z5a s = new z5a(8);

    public UserInfoDialog() {
        final int i = 0;
        Function0 function0 = new Function0(this) { // from class: evd
            public final /* synthetic */ UserInfoDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                UserInfoDialog userInfoDialog = this.b;
                switch (i2) {
                    case 0:
                        z5a z5aVar = UserInfoDialog.s;
                        return userInfoDialog.requireContext().getDrawable(R.mipmap.ic_user_info_add_attention);
                    default:
                        z5a z5aVar2 = UserInfoDialog.s;
                        return userInfoDialog.requireContext().getDrawable(R.mipmap.ic_user_info_attentioned);
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = kotlin.a.a(lazyThreadSafetyMode, function0);
        final int i2 = 1;
        this.c = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: evd
            public final /* synthetic */ UserInfoDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                UserInfoDialog userInfoDialog = this.b;
                switch (i3) {
                    case 0:
                        z5a z5aVar = UserInfoDialog.s;
                        return userInfoDialog.requireContext().getDrawable(R.mipmap.ic_user_info_add_attention);
                    default:
                        z5a z5aVar2 = UserInfoDialog.s;
                        return userInfoDialog.requireContext().getDrawable(R.mipmap.ic_user_info_attentioned);
                }
            }
        });
        this.e = new WeakReferenceDelegate();
    }

    public static final void U6(UserInfoDialog userInfoDialog) {
        wt6.F(((AbstractMvpDialogFragment) userInfoDialog).TAG, "setOnShowListener", new long[]{701, 711});
    }

    public final void C(ArrayList arrayList) {
        boolean zIsEmpty = arrayList.isEmpty();
        WearBadgeView2 wearBadgeView2 = this.q;
        if (zIsEmpty) {
            if (wearBadgeView2 != null) {
                CommonViewExtKt.setGone(wearBadgeView2);
                return;
            }
            return;
        }
        if (wearBadgeView2 == null) {
            oo3 oo3Var = this.d;
            if (oo3Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            View viewInflate = oo3Var.getRoot().findViewById(R.id.user_medals_view).inflate();
            viewInflate.getClass();
            wearBadgeView2 = (WearBadgeView2) viewInflate;
            this.q = wearBadgeView2;
        }
        wearBadgeView2.setupGiftBadgeView(arrayList);
    }

    public final void C4(long j) {
        avd avdVar = new avd(this, j);
        if (NimUserInfoCache.getInstance().getUserInfo(j + UiStateKt.toastDefault) != null) {
            avdVar.invoke(Boolean.TRUE);
            return;
        }
        NimUserInfoCache.getInstance().getUserInfoFromRemote(j + UiStateKt.toastDefault, new tnb(avdVar));
    }

    public final nvd S6() {
        return (nvd) this.e.getValue(this, t[0]);
    }

    public final void T6(Runnable runnable, String str) {
        oo3 oo3Var = this.d;
        if (oo3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SVGAImageView sVGAImageView = oo3Var.N;
        sVGAImageView.getClass();
        a9b.h(sVGAImageView, StringExtKt.toDecrypt(str), (SvgaLoading.SourceType) null, 0, 0, (iu9) null, new nka(22, this, runnable), 46);
    }

    public final void X(LaborInfo laborInfo) {
        UserInfoGuildView userInfoGuildView = this.p;
        if (laborInfo == null) {
            if (userInfoGuildView != null) {
                CommonViewExtKt.setGone(userInfoGuildView);
                return;
            }
            return;
        }
        if (userInfoGuildView == null) {
            oo3 oo3Var = this.d;
            if (oo3Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            View viewInflate = oo3Var.getRoot().findViewById(R.id.view_guild).inflate();
            viewInflate.getClass();
            userInfoGuildView = (UserInfoGuildView) viewInflate;
            this.p = userInfoGuildView;
        }
        UserInfoGuildView.I(userInfoGuildView, laborInfo, false);
    }

    public final void f6(RoomUserRoleBean roomUserRoleBean) {
        if (roomUserRoleBean == null || !roomUserRoleBean.isRoomAdmin()) {
            oo3 oo3Var = this.d;
            if (oo3Var != null) {
                CommonViewExtKt.setGone(oo3Var.s);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        oo3 oo3Var2 = this.d;
        if (oo3Var2 != null) {
            CommonViewExtKt.setVisible(oo3Var2.s);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void g5(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oo3 oo3Var = this.d;
        if (oo3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(oo3Var.n);
        oo3 oo3Var2 = this.d;
        if (oo3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(oo3Var2.o);
        oo3 oo3Var3 = this.d;
        if (oo3Var3 != null) {
            com.tongdaxing.erban.libcommon.glide.a.g(oo3Var3.n, ((DynamicMediaBean) list.get(0)).getMediaUrl(), false, 0, 4);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initArguments(Bundle bundle) {
        bundle.getClass();
        this.k = bundle.getLong("roomId", 0L);
        this.g = bundle.getLong("USER_ID", 0L);
        this.h = bundle.getBoolean("FORCE_HIDE_GIFT", false);
        this.l = bundle.getBoolean("PREVIEW", false);
        this.m = Build.VERSION.SDK_INT >= 33 ? (mod) bundle.getParcelable("STORE_DATA", mod.class) : (mod) bundle.getParcelable("STORE_DATA");
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
        MinePresenter mvpPresenter = getMvpPresenter();
        boolean z = mvpPresenter != null && mvpPresenter.isMyself(this.g);
        oo3 oo3Var = this.d;
        if (oo3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(oo3Var.x, !z);
        oo3 oo3Var2 = this.d;
        if (oo3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(oo3Var2.h, z || AvRoomDataManager.get().isRoomOwner(this.g)); // [ROLE-UI: Host/Master/Slave UI]
        oo3 oo3Var3 = this.d;
        if (oo3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(oo3Var3.g, !z);
        if (this.h) {
            oo3 oo3Var4 = this.d;
            if (oo3Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(oo3Var4.b0);
            oo3 oo3Var5 = this.d;
            if (oo3Var5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(oo3Var5.F);
            oo3 oo3Var6 = this.d;
            if (oo3Var6 != null) {
                CommonViewExtKt.setGone(oo3Var6.t);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        boolean z2 = !z && AvRoomDataManager.get().isOnMic(this.g);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo != null) {
            z2 = (z2 && roomInfo.getType() == 6 && !AvRoomDataManager.get().isRoomOwner(this.g)) ? false : z2;
        }
        oo3 oo3Var7 = this.d;
        if (oo3Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(oo3Var7.b0, z2);
        oo3 oo3Var8 = this.d;
        if (oo3Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(oo3Var8.F, z2);
        oo3 oo3Var9 = this.d;
        if (oo3Var9 != null) {
            CommonViewExtKt.visible(oo3Var9.t, z2);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = oo3.a1;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        oo3 oo3Var = (oo3) hbe.inflateInternal(layoutInflater, R.layout.dialog_user_info, viewGroup, false, (Object) null);
        oo3Var.getClass();
        this.d = oo3Var;
        View root = oo3Var.getRoot();
        root.getClass();
        return root;
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraise(String str, boolean z) {
        str.getClass();
        this.i = false;
        oo3 oo3Var = this.d;
        if (oo3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = oo3Var.S;
        appCompatTextView.getClass();
        CommonViewExtKt.setDrawableTop(appCompatTextView, (Drawable) this.c.getValue());
        long j = this.j;
        if (j > 0) {
            j--;
            this.j = j;
        }
        oo3 oo3Var2 = this.d;
        if (oo3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oo3Var2.T.setText(String.valueOf(j));
        toast(getResources().getString(R.string.cancel_attention_success));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        ConsumerSingleObserver consumerSingleObserver = this.a;
        if (consumerSingleObserver != null) {
            consumerSingleObserver.dispose();
        }
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
        ConsumerSingleObserver consumerSingleObserver = this.a;
        if (consumerSingleObserver != null) {
            consumerSingleObserver.dispose();
        }
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onIsLiked(boolean z, String str) {
        str.getClass();
        this.i = z;
        oo3 oo3Var = this.d;
        if (oo3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = oo3Var.S;
        appCompatTextView.getClass();
        CommonViewExtKt.setDrawableTop(appCompatTextView, z ? (Drawable) this.b.getValue() : (Drawable) this.c.getValue());
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onLoadData() {
        c cVar = new c(new c(new c(new c(new c(new c(new wxb(Boolean.TRUE).f(CoroutineThread.getRxJavaIo()).b(ls.a()), new m0d(new bvd(this, 1), 21), 0), new m0d(new bvd(this, 3), 22), 0), new m0d(new bvd(this, 4), 23), 0), new m0d(new bvd(this, 5), 24), 0), new m0d(new bvd(this, 6), 25), 0), new m0d(new bvd(this, 2), 18), 0);
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new m0d(new l4d(22), 19), new m0d(new l4d(23), 20));
        cVar.d(consumerSingleObserver);
        this.a = consumerSingleObserver;
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onPraise(String str) {
        str.getClass();
        this.i = true;
        oo3 oo3Var = this.d;
        if (oo3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = oo3Var.S;
        appCompatTextView.getClass();
        CommonViewExtKt.setDrawableTop(appCompatTextView, (Drawable) this.b.getValue());
        long j = this.j + 1;
        this.j = j;
        oo3 oo3Var2 = this.d;
        if (oo3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oo3Var2.T.setText(String.valueOf(j));
        toast(getResources().getString(R.string.attention_success_tip));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_user_info;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setOnClickListener() {
        oo3 oo3Var = this.d;
        if (oo3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oo3Var.x.setOnClickListener(new View.OnClickListener() { // from class: fvd
            public final void onClick(View view) {
                nvd nvdVarS6;
                UserInfoDialog userInfoDialog = this.a;
                UserInfo userInfo = userInfoDialog.f;
                if (userInfo != null && (nvdVarS6 = userInfoDialog.S6()) != null) {
                    ((BaseRoomDetailsFragment) nvdVarS6).E8(userInfoDialog.g, userInfo);
                }
                userInfoDialog.dismiss();
            }
        });
        MinePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter == null || !mvpPresenter.isMyself(this.g)) {
            oo3 oo3Var2 = this.d;
            if (oo3Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            AppCompatTextView appCompatTextView = oo3Var2.d0;
            appCompatTextView.getClass();
            CommonViewExtKt.setDrawableTop(appCompatTextView, requireContext().getDrawable(R.mipmap.ic_user_info_message));
        } else {
            oo3 oo3Var3 = this.d;
            if (oo3Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            AppCompatTextView appCompatTextView2 = oo3Var3.d0;
            appCompatTextView2.getClass();
            CommonViewExtKt.setDrawableTop(appCompatTextView2, requireContext().getDrawable(R.mipmap.ic_user_info_home));
        }
        oo3 oo3Var4 = this.d;
        if (oo3Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oo3Var4.d0.setOnClickListener(new View.OnClickListener() { // from class: hvd
            public final void onClick(View view) {
                UserInfoDialog userInfoDialog = this.a;
                if (userInfoDialog.l) {
                    return;
                }
                MinePresenter mvpPresenter2 = userInfoDialog.getMvpPresenter();
                if (mvpPresenter2 != null && mvpPresenter2.isMyself(userInfoDialog.g)) {
                    int i = UserInfoActivity.x;
                    Context contextRequireContext = userInfoDialog.requireContext();
                    contextRequireContext.getClass();
                    rv1.K(contextRequireContext, userInfoDialog.g);
                    userInfoDialog.dismiss();
                    return;
                }
                MinePresenter mvpPresenter3 = userInfoDialog.getMvpPresenter();
                if (mvpPresenter3 != null) {
                    Context context = userInfoDialog.getContext();
                    boolean z = false;
                    if (userInfoDialog.getMvpPresenter() != null && MinePresenter.r(userInfoDialog.g)) {
                        z = true;
                    }
                    mvpPresenter3.q(context, z, userInfoDialog.g, true, 0);
                }
            }
        });
        oo3 oo3Var5 = this.d;
        if (oo3Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oo3Var5.R.setOnClickListener(new View.OnClickListener() { // from class: ivd
            public final void onClick(View view) {
                nvd nvdVarS6;
                UserInfoDialog userInfoDialog = this.a;
                UserInfo userInfo = userInfoDialog.f;
                if (userInfo != null && (nvdVarS6 = userInfoDialog.S6()) != null) {
                    BaseRoomDetailsFragment baseRoomDetailsFragment = (BaseRoomDetailsFragment) nvdVarS6;
                    if (AvRoomDataManager.get().isBanSendMsg()) {
                        baseRoomDetailsFragment.toast(R.string.you_have_been_muted);
                    } else if (!ChatUtil.checkBanned()) {
                        BaseRoomDetailsFragment.v8(baseRoomDetailsFragment, UiStateKt.toastDefault);
                        String strValueOf = String.valueOf(userInfo.uid);
                        String str = userInfo.nick;
                        str.getClass();
                        baseRoomDetailsFragment.R7(strValueOf, str);
                    }
                }
                userInfoDialog.dismiss();
            }
        });
        oo3 oo3Var6 = this.d;
        if (oo3Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oo3Var6.S.setOnClickListener(new View.OnClickListener() { // from class: jvd
            public final void onClick(View view) {
                IPraiseCore iPraiseCoreC;
                UserInfoDialog userInfoDialog = this.a;
                UserInfo userInfo = userInfoDialog.f;
                if (userInfo == null || (iPraiseCoreC = fo2.c(IPraiseCore.class)) == null) {
                    return;
                }
                boolean z = userInfoDialog.i;
                long j = userInfo.uid;
                if (z) {
                    iPraiseCoreC.cancelPraise(String.valueOf(j), true);
                } else {
                    iPraiseCoreC.praise(String.valueOf(j));
                }
            }
        });
        oo3 oo3Var7 = this.d;
        if (oo3Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oo3Var7.b0.setOnClickListener(new View.OnClickListener() { // from class: kvd
            public final void onClick(View view) {
                z5a z5aVar = UserInfoDialog.s;
                UserInfoDialog userInfoDialog = this.a;
                nvd nvdVarS6 = userInfoDialog.S6();
                if (nvdVarS6 != null) {
                    BaseRoomDetailsFragment.p8((BaseRoomDetailsFragment) nvdVarS6, userInfoDialog.g, 0, 6);
                }
                userInfoDialog.dismiss();
            }
        });
        oo3 oo3Var8 = this.d;
        if (oo3Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oo3Var8.f0.setOnClickListener(new View.OnClickListener() { // from class: lvd
            public final void onClick(View view) {
                z5a z5aVar = UserInfoDialog.s;
                this.a.dismiss();
            }
        });
        oo3 oo3Var9 = this.d;
        if (oo3Var9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int i = 0;
        ArrayList arrayListD = y42.d(new AppCompatImageView[]{oo3Var9.i, oo3Var9.O, oo3Var9.q});
        ArrayList arrayList = new ArrayList(z42.o(arrayListD, 10));
        Iterator it = arrayListD.iterator();
        while (it.hasNext()) {
            ((AppCompatImageView) it.next()).setOnClickListener(new View.OnClickListener() { // from class: mvd
                public final void onClick(View view) {
                    UserInfoDialog userInfoDialog = this.a;
                    if (userInfoDialog.l) {
                        return;
                    }
                    int i2 = UserInfoActivity.x;
                    Context contextRequireContext = userInfoDialog.requireContext();
                    contextRequireContext.getClass();
                    rv1.K(contextRequireContext, userInfoDialog.g);
                    userInfoDialog.dismiss();
                }
            });
            arrayList.add(Unit.a);
        }
        oo3 oo3Var10 = this.d;
        if (oo3Var10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setThrottleClickListener(oo3Var10.F, new bvd(this, i));
        oo3 oo3Var11 = this.d;
        if (oo3Var11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oo3Var11.j.setOnClickListener(new View.OnClickListener() { // from class: cvd
            public final void onClick(View view) {
                UserCpInfoMain userCpInfoVO;
                CpUserInfo cpUserVO;
                CpUser userVO;
                UserInfoDialog userInfoDialog = this.a;
                UserInfo userInfo = userInfoDialog.f;
                if (userInfo != null && (userCpInfoVO = userInfo.getUserCpInfoVO()) != null && (cpUserVO = userCpInfoVO.getCpUserVO()) != null && (userVO = cpUserVO.getUserVO()) != null) {
                    long uid = userVO.getUid();
                    int i2 = UserInfoActivity.x;
                    Context contextRequireContext = userInfoDialog.requireContext();
                    contextRequireContext.getClass();
                    rv1.K(contextRequireContext, uid);
                }
                userInfoDialog.dismiss();
            }
        });
        oo3 oo3Var12 = this.d;
        if (oo3Var12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oo3Var12.n.setOnClickListener(new View.OnClickListener() { // from class: dvd
            public final void onClick(View view) {
                z5a z5aVar = UserInfoDialog.s;
                UserInfoDialog userInfoDialog = this.a;
                MinePresenter mvpPresenter2 = userInfoDialog.getMvpPresenter();
                if (mvpPresenter2 == null || !mvpPresenter2.isMyself(userInfoDialog.g)) {
                    int i2 = DynamicUserActivity.e;
                    Context contextRequireContext = userInfoDialog.requireContext();
                    contextRequireContext.getClass();
                    Intent intentPutExtra = new Intent(contextRequireContext, DynamicUserActivity.class).putExtra("uid", userInfoDialog.g);
                    intentPutExtra.getClass();
                    contextRequireContext.startActivity(intentPutExtra);
                } else if (userInfoDialog.getContext() != null) {
                    userInfoDialog.startActivity(new Intent(userInfoDialog.requireContext(), DynamicMyActivity.class));
                }
                FirebaseStatisticManager.onFirebaseEvent("User_card_dynamic_wall_entrance_v1600");
            }
        });
        oo3 oo3Var13 = this.d;
        if (oo3Var13 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ShapeableImageView shapeableImageView = oo3Var13.n;
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        CommonViewExtKt.visible(shapeableImageView, appGlobalVariable.showDynamic());
        oo3 oo3Var14 = this.d;
        if (oo3Var14 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(oo3Var14.o, appGlobalVariable.showDynamic());
        oo3 oo3Var15 = this.d;
        if (oo3Var15 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        oo3Var15.b.setOnClickListener(new View.OnClickListener() { // from class: gvd
            public final void onClick(View view) {
                z5a z5aVar = UserInfoDialog.s;
                UserInfoDialog userInfoDialog = this.a;
                UserInfo userInfo = userInfoDialog.f;
                if (userInfo != null) {
                    Context contextRequireContext = userInfoDialog.requireContext();
                    contextRequireContext.getClass();
                    long j = userInfo.uid;
                    int livingRoomType = userInfo.getLivingRoomType();
                    String str = userInfo.avatar;
                    str.getClass();
                    mxa.f(contextRequireContext, j, livingRoomType, str, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_USERPAGER());
                }
            }
        });
        oo3 oo3Var16 = this.d;
        if (oo3Var16 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(oo3Var16.a, new bvd(this, 9));
        if (appGlobalVariable.isShowUserCardFamilyEnter()) {
            oo3 oo3Var17 = this.d;
            if (oo3Var17 != null) {
                CommonViewExtKt.setVisible(oo3Var17.a);
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.getAttributes().dimAmount = 0.0f;
            window.setLayout(-1, -2);
        }
        requireDialog().setOnShowListener(new wv9(this, 3));
    }
}
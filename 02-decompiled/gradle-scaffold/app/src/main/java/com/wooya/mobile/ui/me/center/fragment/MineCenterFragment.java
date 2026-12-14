package com.wooya.mobile.ui.me.center.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.animation.f;
import androidx.compose.animation.l;
import androidx.compose.runtime.j;
import androidx.lifecycle.c;
import com.netease.nim.uikit.common.util.sys.ClipboardUtil;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.dot.AppDot;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.home.ThemeConfigBean;
import com.tongdaxing.xchat_core.home.ThemeConfigJsonBean;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.rank.RankPreloadModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.labor.LaborUnionInfo;
import com.tongdaxing.xchat_core.user.bean.user.MeInfo;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.bean.vip.VipDetailInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserClient;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.ui.MainActivity;
import com.wooya.mobile.ui.celebritygift.CelebrityGiftActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicMyActivity;
import com.wooya.mobile.ui.family.FamilyActivity;
import com.wooya.mobile.ui.family.FamilyHomePageActivity;
import com.wooya.mobile.ui.family.FamilyManageActivity;
import com.wooya.mobile.ui.home.activity.QuickGameActivity;
import com.wooya.mobile.ui.home.fragment.BaseThemeFragment;
import com.wooya.mobile.ui.me.center.dialog.MineInviteTipDialog;
import com.wooya.mobile.ui.me.center.fragment.MineCenterFragment;
import com.wooya.mobile.ui.me.center.viewmodel.a;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.setting.activity.AboutActivity;
import com.wooya.mobile.ui.me.setting.activity.FeedbackActivity;
import com.wooya.mobile.ui.me.setting.activity.SettingActivity;
import com.wooya.mobile.ui.me.shopping.activity.StoreActivity;
import com.wooya.mobile.ui.me.shopping.activity.ThemeStoreActivity;
import com.wooya.mobile.ui.me.user.activity.CpSpaceActivity;
import com.wooya.mobile.ui.me.user.activity.MedalWallActivity;
import com.wooya.mobile.ui.me.user.activity.UserBlackTabActivity;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.me.user.activity.WatchLiveListActivity;
import com.wooya.mobile.ui.message.activity.AttentionListActivity;
import com.wooya.mobile.ui.rank.activity.VideoRankListActivity;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import defpackage.bj8;
import defpackage.dz7;
import defpackage.fxd;
import defpackage.gs7;
import defpackage.hh8;
import defpackage.js5;
import defpackage.lzb;
import defpackage.mxa;
import defpackage.pac;
import defpackage.ph8;
import defpackage.qc0;
import defpackage.sd5;
import defpackage.u16;
import defpackage.v00;
import defpackage.xc0;
import defpackage.xi8;
import defpackage.xy7;
import defpackage.yi8;
import io.agora.rtc2.internal.AudioRoutingController;
import io.agora.rtc2.internal.Marshallable;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.flow.h0;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor), Room Moderator / Banned / Blacklisted, Family / Club Hierarchy (Leader vs Admin vs Member), Agency / Agent / Celebrity / Official, Store Buyer / Gifter vs Wearer (Frames & Entrances), VIP / Noble / CP Couple / Paid Access
 * Self / Owner View Signals: getCurrentUserId
 * Other-User / Visitor Signals: UserBlackTabActivity, followNum
 * Domain Role Signals: UserBlackTabActivity, FamilyHomePageActivity, celebritygift, CelebrityGiftActivity, headwearVggUrl, headwearUrl, CpSpaceActivity, vipGrade
 * Key Role Branches:
 *   - L1175 [Store / Equip / Wear]: if (StringUtils.isNotEmpty(userInfo.headwearVggUrl)) {
 *   - L1767 [Store / Equip / Wear]: if (StringUtils.isNotEmpty(userInfo.headwearVggUrl)) {
 *   - L2813 [VIP / CP / Paid]: switch (vipGrade) {
 *   - L2868 [VIP / CP / Paid]: if (vipGrade == 0) {
 *   - L2911 [VIP / CP / Paid]: if (vipGrade == 0) {
 */
public final class MineCenterFragment extends BaseThemeFragment<c66, MinePresenter> implements c66 {
    public sd5 c;
    public a d;
    public boolean e;
    public boolean f;

    public static final Unit U6(MineCenterFragment mineCenterFragment) {
        int i = CommonWebViewActivity.S;
        Context context = ((BaseMvpFragment) mineCenterFragment).mContext;
        context.getClass();
        f18.H0(context, BaseUrl.SIGN_MORE);
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_My_Task_V1620);
        return Unit.a;
    }

    public static final Unit V6(MineCenterFragment mineCenterFragment) {
        int i = StoreActivity.f;
        pac.a(((BaseMvpFragment) mineCenterFragment).mContext, -1);
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_dress_up_mall);
        return Unit.a;
    }

    public static final Unit X6(MineCenterFragment mineCenterFragment, UserInfo userInfo) {
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_personal_homepage);
        Context context = ((BaseMvpFragment) mineCenterFragment).mContext;
        long j = userInfo.uid;
        int i = UserInfoActivity.x;
        rv1.K(context, j);
        return Unit.a;
    }

    public static final Unit Y6(MineCenterFragment mineCenterFragment, UserInfo userInfo) {
        ClipboardUtil.clipboardCopyText(((BaseMvpFragment) mineCenterFragment).mContext, String.valueOf(userInfo.erbanNo));
        mineCenterFragment.toast(R.string.message_view_copy_success);
        return Unit.a;
    }

    public static final Unit Z6(MineCenterFragment mineCenterFragment) {
        Context context = ((BaseMvpFragment) mineCenterFragment).mContext;
        int i = AttentionListActivity.i;
        context.startActivity(new Intent(context, AttentionListActivity.class));
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_follow_list);
        return Unit.a;
    }

    public static final Unit a7(MineCenterFragment mineCenterFragment, UserInfo userInfo) {
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_personal_homepage);
        Context context = ((BaseMvpFragment) mineCenterFragment).mContext;
        long j = userInfo.uid;
        int i = UserInfoActivity.x;
        rv1.K(context, j);
        return Unit.a;
    }

    public static final Unit g7(MineCenterFragment mineCenterFragment) {
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_VIP_center_v1480);
        int i = CommonWebViewActivity.S;
        Context context = ((BaseMvpFragment) mineCenterFragment).mContext;
        context.getClass();
        f18.H0(context, BaseUrl.VIP_PRIVILEGE);
        return Unit.a;
    }

    public static final void j7(MineCenterFragment mineCenterFragment) {
        Context context = ((BaseMvpFragment) mineCenterFragment).mContext;
        context.getClass();
        mxa.d(context, mineCenterFragment.getMvpPresenter().getCurrentUserId(), 3, UiStateKt.toastDefault, false, UiStateKt.toastDefault, UiStateKt.toastDefault, false, 0, 0, 0, null, null, false, null, 32256);
    }

    public final void R6(ThemeConfigBean themeConfigBean) {
        if (((BaseThemeFragment) this).a) {
            return;
        }
        a aVar = this.d;
        if (aVar != null) {
            aVar.h(themeConfigBean);
        } else {
            Intrinsics.h("viewModel");
            throw null;
        }
    }

    public final void S6(a aVar, kd2 kd2Var, int i) {
        Function2 function2;
        q62 q62Var;
        Function2 function3;
        Function0 function0;
        boolean z;
        final MineCenterFragment mineCenterFragment = this;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(722363477);
        int i2 = i | (um5Var.h(aVar) ? 4 : 2) | (um5Var.h(mineCenterFragment) ? 32 : 16);
        if (um5Var.R(i2 & 1, (i2 & 19) != 18)) {
            um5Var.W();
            if ((i & 1) != 0 && !um5Var.A()) {
                um5Var.U();
            }
            um5Var.q();
            final mw8 mw8VarA = j.a(aVar.b, um5Var);
            ux4 ux4Var = bzb.c;
            el8 el8VarS = n10.s(ux4Var, n10.d(4294309365L), n43.h);
            o11 o11Var = kd6.c;
            p68 p68VarC = ka1.c(o11Var, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarS);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z2 = um5Var.S;
            Function0 function1 = d67.T;
            if (z2) {
                um5Var.k(function1);
            } else {
                um5Var.n0();
            }
            Function2 function4 = e08.i;
            ep.P(um5Var, p68VarC, function4);
            q62 q62Var2 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf, q62Var3);
            ep.N(um5Var);
            Function2 function5 = e08.g;
            ep.P(um5Var, el8VarA, function5);
            UserInfo userInfo = ((bj8) mw8VarA.getValue()).a;
            if (TextUtils.isEmpty(userInfo != null ? userInfo.getMyBg() : null)) {
                function2 = function5;
                q62Var = q62Var3;
                function3 = function4;
                function0 = function1;
                um5Var.a0(1162611251);
                um5Var.p(false);
            } else {
                um5Var.a0(1162340776);
                UserInfo userInfo2 = ((bj8) mw8VarA.getValue()).a;
                function0 = function1;
                function2 = function5;
                q62Var = q62Var3;
                String myBg = userInfo2 != null ? userInfo2.getMyBg() : null;
                function3 = function4;
                and.b(myBg, (String) null, ux4Var, km2.a, (r52) null, um5Var, 1573296, 1976);
                um5Var.p(false);
            }
            el8 el8VarT0 = a10.T0(ux4Var, a10.O0(um5Var), true);
            p68 p68VarC2 = ka1.c(o11Var, false);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarT0);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function0);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC2, function3);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var, um5Var);
            ep.P(um5Var, el8VarA2, function2);
            Function0 function6 = function0;
            Function2 function7 = function3;
            Function2 function8 = function2;
            W6(((bj8) mw8VarA.getValue()).a, ((bj8) mw8VarA.getValue()).c, ((bj8) mw8VarA.getValue()).d, ((bj8) mw8VarA.getValue()).e, um5Var, (i2 << 9) & 57344);
            bl8 bl8Var = bl8.a;
            el8 el8VarE = bzb.e(bl8Var, 1.0f);
            s30 s30Var = y00.c;
            m11 m11Var = kd6.o;
            k62 k62VarA = i62.a(s30Var, m11Var, um5Var, 0);
            int iHashCode3 = Long.hashCode(um5Var.T);
            oq9 oq9VarL3 = um5Var.l();
            el8 el8VarA3 = rja.A(um5Var, el8VarE);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function6);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, function7);
            ep.P(um5Var, oq9VarL3, q62Var2);
            z8.v(iHashCode3, um5Var, q62Var, um5Var);
            ep.P(um5Var, el8VarA3, function8);
            lzb.h(um5Var, 0);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 149) / 375.0f;
            d84 d84Var2 = te2.h;
            ka1.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0(f)), um5Var, 0);
            if (((bj8) mw8VarA.getValue()).j) {
                um5Var.a0(140071118);
                ka1.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 78) / 375.0f)), um5Var, 0);
                ka1.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f)), um5Var, 0);
                um5Var.p(false);
            } else {
                um5Var.a0(140203395);
                ka1.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f)), um5Var, 0);
                um5Var.p(false);
            }
            mineCenterFragment = this;
            mineCenterFragment.T6(((bj8) mw8VarA.getValue()).j, ((bj8) mw8VarA.getValue()).l, ((bj8) mw8VarA.getValue()).k, um5Var, (i2 << 6) & 7168);
            ka1.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f)), um5Var, 0);
            boolean z3 = ((bj8) mw8VarA.getValue()).h;
            wh4 wh4VarG = l.g(wr0.V(FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSELENGTH, 0, (lb4) null, 6), 2);
            rid ridVarV = wr0.V(FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSELENGTH, 0, (lb4) null, 6);
            Object objO = um5Var.O();
            rs7 rs7Var = id2.a;
            if (objO == rs7Var) {
                objO = new n4(3);
                um5Var.k0(objO);
            }
            wh4 wh4VarA = wh4VarG.a(l.q(ridVarV, (Function1) objO));
            final int i3 = 0;
            androidx.compose.runtime.internal.a aVarA = t23.A(148005179, new nj5(mineCenterFragment) { // from class: aj8
                public final /* synthetic */ MineCenterFragment b;

                {
                    this.b = mineCenterFragment;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int i4 = i3;
                    mw8 mw8Var = mw8VarA;
                    f fVar = (f) obj;
                    kd2 kd2Var2 = (kd2) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    switch (i4) {
                        case 0:
                            fVar.getClass();
                            kd2 kd2Var3 = (um5) kd2Var2;
                            if (!kd2Var3.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                kd2Var3.U();
                            } else if (((bj8) mw8Var.getValue()).h) {
                                kd2Var3.a0(-1709057263);
                                this.b.b7(((bj8) mw8Var.getValue()).f, ((bj8) mw8Var.getValue()).l, ((bj8) mw8Var.getValue()).k, kd2Var3, 0);
                                kd2Var3.p(false);
                            } else {
                                kd2Var3.a0(-1708790105);
                                kd2Var3.p(false);
                            }
                            break;
                        case 1:
                            fVar.getClass();
                            kd2 kd2Var4 = (um5) kd2Var2;
                            if (!kd2Var4.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                kd2Var4.U();
                            } else if (((bj8) mw8Var.getValue()).i) {
                                kd2Var4.a0(-842152854);
                                this.b.d7(((bj8) mw8Var.getValue()).g, ((bj8) mw8Var.getValue()).l, ((bj8) mw8Var.getValue()).k, kd2Var4, 0);
                                kd2Var4.p(false);
                            } else {
                                kd2Var4.a0(-841887618);
                                kd2Var4.p(false);
                            }
                            break;
                        default:
                            fVar.getClass();
                            kd2 kd2Var5 = (um5) kd2Var2;
                            if (kd2Var5.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                this.b.f7(((bj8) mw8Var.getValue()).b, kd2Var5, 0);
                            } else {
                                kd2Var5.U();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }, um5Var);
            m62 m62Var = m62.a;
            q62 q62Var4 = q62Var;
            androidx.compose.animation.a.f(m62Var, z3, (el8) null, wh4VarA, (el4) null, (String) null, aVarA, um5Var, 1575942, 26);
            ka1.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f)), um5Var, 0);
            boolean z4 = ((bj8) mw8VarA.getValue()).i;
            wh4 wh4VarG2 = l.g(wr0.V(FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSELENGTH, 0, (lb4) null, 6), 2);
            rid ridVarV2 = wr0.V(FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSELENGTH, 0, (lb4) null, 6);
            Object objO2 = um5Var.O();
            if (objO2 == rs7Var) {
                objO2 = new n4(3);
                um5Var.k0(objO2);
            }
            wh4 wh4VarA2 = wh4VarG2.a(l.q(ridVarV2, (Function1) objO2));
            final int i4 = 1;
            androidx.compose.animation.a.f(m62Var, z4, (el8) null, wh4VarA2, (el4) null, (String) null, t23.A(-1920516316, new nj5(mineCenterFragment) { // from class: aj8
                public final /* synthetic */ MineCenterFragment b;

                {
                    this.b = mineCenterFragment;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int i5 = i4;
                    mw8 mw8Var = mw8VarA;
                    f fVar = (f) obj;
                    kd2 kd2Var2 = (kd2) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    switch (i5) {
                        case 0:
                            fVar.getClass();
                            kd2 kd2Var3 = (um5) kd2Var2;
                            if (!kd2Var3.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                kd2Var3.U();
                            } else if (((bj8) mw8Var.getValue()).h) {
                                kd2Var3.a0(-1709057263);
                                this.b.b7(((bj8) mw8Var.getValue()).f, ((bj8) mw8Var.getValue()).l, ((bj8) mw8Var.getValue()).k, kd2Var3, 0);
                                kd2Var3.p(false);
                            } else {
                                kd2Var3.a0(-1708790105);
                                kd2Var3.p(false);
                            }
                            break;
                        case 1:
                            fVar.getClass();
                            kd2 kd2Var4 = (um5) kd2Var2;
                            if (!kd2Var4.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                kd2Var4.U();
                            } else if (((bj8) mw8Var.getValue()).i) {
                                kd2Var4.a0(-842152854);
                                this.b.d7(((bj8) mw8Var.getValue()).g, ((bj8) mw8Var.getValue()).l, ((bj8) mw8Var.getValue()).k, kd2Var4, 0);
                                kd2Var4.p(false);
                            } else {
                                kd2Var4.a0(-841887618);
                                kd2Var4.p(false);
                            }
                            break;
                        default:
                            fVar.getClass();
                            kd2 kd2Var5 = (um5) kd2Var2;
                            if (kd2Var5.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                this.b.f7(((bj8) mw8Var.getValue()).b, kd2Var5, 0);
                            } else {
                                kd2Var5.U();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }, um5Var), um5Var, 1575942, 26);
            um5Var = um5Var;
            ka1.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 36) / 375.0f)), um5Var, 0);
            um5Var.p(true);
            if (((bj8) mw8VarA.getValue()).j) {
                um5Var.a0(1793921587);
                el8 el8VarE2 = bzb.e(bl8Var, 1.0f);
                k62 k62VarA2 = i62.a(s30Var, m11Var, um5Var, 0);
                int iHashCode4 = Long.hashCode(um5Var.T);
                oq9 oq9VarL4 = um5Var.l();
                el8 el8VarA4 = rja.A(um5Var, el8VarE2);
                um5Var.e0();
                if (um5Var.S) {
                    um5Var.k(function6);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, k62VarA2, function7);
                ep.P(um5Var, oq9VarL4, q62Var2);
                z8.v(iHashCode4, um5Var, q62Var4, um5Var);
                ep.P(um5Var, el8VarA4, function8);
                lzb.h(um5Var, 0);
                ka1.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 149) / 375.0f)), um5Var, 0);
                ka1.a(bzb.g(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f)), um5Var, 0);
                boolean z5 = ((bj8) mw8VarA.getValue()).j;
                wh4 wh4VarG3 = l.g(wr0.V(500, 0, (lb4) null, 6), 2);
                rid ridVarV3 = wr0.V(500, 0, (lb4) null, 6);
                Object objO3 = um5Var.O();
                if (objO3 == rs7Var) {
                    objO3 = new n4(3);
                    um5Var.k0(objO3);
                }
                wh4 wh4VarA3 = wh4VarG3.a(l.q(ridVarV3, (Function1) objO3));
                final int i5 = 2;
                androidx.compose.runtime.internal.a aVarA2 = t23.A(1209676416, new nj5(mineCenterFragment) { // from class: aj8
                    public final /* synthetic */ MineCenterFragment b;

                    {
                        this.b = mineCenterFragment;
                    }

                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        int i6 = i5;
                        mw8 mw8Var = mw8VarA;
                        f fVar = (f) obj;
                        kd2 kd2Var2 = (kd2) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        switch (i6) {
                            case 0:
                                fVar.getClass();
                                kd2 kd2Var3 = (um5) kd2Var2;
                                if (!kd2Var3.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    kd2Var3.U();
                                } else if (((bj8) mw8Var.getValue()).h) {
                                    kd2Var3.a0(-1709057263);
                                    this.b.b7(((bj8) mw8Var.getValue()).f, ((bj8) mw8Var.getValue()).l, ((bj8) mw8Var.getValue()).k, kd2Var3, 0);
                                    kd2Var3.p(false);
                                } else {
                                    kd2Var3.a0(-1708790105);
                                    kd2Var3.p(false);
                                }
                                break;
                            case 1:
                                fVar.getClass();
                                kd2 kd2Var4 = (um5) kd2Var2;
                                if (!kd2Var4.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    kd2Var4.U();
                                } else if (((bj8) mw8Var.getValue()).i) {
                                    kd2Var4.a0(-842152854);
                                    this.b.d7(((bj8) mw8Var.getValue()).g, ((bj8) mw8Var.getValue()).l, ((bj8) mw8Var.getValue()).k, kd2Var4, 0);
                                    kd2Var4.p(false);
                                } else {
                                    kd2Var4.a0(-841887618);
                                    kd2Var4.p(false);
                                }
                                break;
                            default:
                                fVar.getClass();
                                kd2 kd2Var5 = (um5) kd2Var2;
                                if (kd2Var5.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    this.b.f7(((bj8) mw8Var.getValue()).b, kd2Var5, 0);
                                } else {
                                    kd2Var5.U();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }, um5Var);
                z = true;
                androidx.compose.animation.a.f(m62Var, z5, (el8) null, wh4VarA3, (el4) null, (String) null, aVarA2, um5Var, 1575942, 26);
                um5Var = um5Var;
                um5Var.p(true);
                um5Var.p(false);
            } else {
                z = true;
                um5Var.a0(1794634649);
                um5Var.p(false);
            }
            um5Var.p(z);
            um5Var.p(z);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new js5(mineCenterFragment, aVar, i, 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:64:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x04df  */
    /* JADX WARN: Code duplicated, block: B:71:0x0510  */
    /* JADX WARN: Code duplicated, block: B:73:0x0518  */
    /* JADX WARN: Code duplicated, block: B:77:0x061e  */
    /* JADX WARN: Code duplicated, block: B:80:0x064f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0657  */
    public final void T6(boolean z, p40 p40Var, float f, kd2 kd2Var, int i) {
        int i2;
        float fN0;
        h4b h4bVarA;
        Object obj;
        Function0 function0;
        Function0 function1;
        boolean zH;
        Object objO;
        Function0 function2;
        Function0 function3;
        boolean zH2;
        Object objO2;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(630852988);
        if ((i & 6) == 0) {
            i2 = (um5Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= um5Var.c(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= um5Var.h(this) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL;
        }
        if (um5Var.R(i2 & 1, (i2 & 1155) != 1154)) {
            d84 d84Var = fp.b;
            float f2 = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f;
            d84 d84Var2 = te2.h;
            float fN1 = ((ee3) um5Var.j(d84Var2)).n0(f2);
            float fN2 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f);
            if (z) {
                um5Var.a0(659339039);
                int i3 = ((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels;
                fN0 = ((ee3) um5Var.j(d84Var2)).n0(0.0f);
            } else {
                um5Var.a0(659339423);
                fN0 = ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f);
            }
            um5Var.p(false);
            float f3 = fN0;
            bl8 bl8Var = bl8.a;
            el8 el8VarP = bzb.p(bzb.e(n10.d0(bl8Var, fN1, f3, fN2, 0.0f, 8), 1.0f), 3);
            long jC = k52.c(f, k52.c);
            if (z) {
                um5Var.a0(-1035107068);
                h4bVarA = i4b.b(0.0f, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f), 3);
                um5Var.p(false);
            } else {
                um5Var.a0(659350358);
                h4bVarA = i4b.a(((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f));
                um5Var.p(false);
            }
            el8 el8VarD0 = n10.d0(n10.s(el8VarP, jC, h4bVarA), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 5);
            o4b o4bVarA = n4b.a(y00.f, kd6.l, um5Var, 6);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarD0);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z2 = um5Var.S;
            Function0 function4 = d67.T;
            if (z2) {
                um5Var.k(function4);
            } else {
                um5Var.n0();
            }
            q62 q62Var = e08.i;
            ep.P(um5Var, o4bVarA, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf, q62Var3);
            ep.N(um5Var);
            q62 q62Var4 = e08.g;
            ep.P(um5Var, el8VarA, q62Var4);
            el8 el8VarN = bzb.n(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 83) / 375.0f));
            boolean zH3 = um5Var.h(this);
            Object objO3 = um5Var.O();
            Object obj2 = id2.a;
            if (zH3 || objO3 == obj2) {
                objO3 = new xi8(this, 3);
                um5Var.k0(objO3);
            }
            el8 el8VarM = ml2.m(el8VarN, false, (String) null, (Function0) objO3, 15);
            m11 m11Var = kd6.p;
            s30 s30Var = y00.c;
            k62 k62VarA = i62.a(s30Var, m11Var, um5Var, 48);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, el8VarM);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function4);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, q62Var4);
            n10.f(n10.e0(R.mipmap.ic_me_invitation, um5Var, 0), (String) null, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 59) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
            el8 el8VarG = wt6.g(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 2));
            String strH = rja.H(um5Var, R.string.menu_my_recharge_share);
            long jB = n43.B(um5Var, 12);
            long jD = n10.d(4281545523L);
            g95 g95Var = g95.e;
            c6d.a(strH, el8VarG, jD, (rk0) null, jB, (c95) null, g95Var, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261032);
            um5Var.p(true);
            el8 el8VarN2 = bzb.n(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 83) / 375.0f));
            boolean zH4 = um5Var.h(this);
            Object objO4 = um5Var.O();
            if (zH4) {
                obj = obj2;
            } else {
                obj = obj2;
                if (objO4 == obj) {
                }
                el8 el8VarM2 = ml2.m(el8VarN2, false, (String) null, (Function0) objO4, 15);
                k62 k62VarA2 = i62.a(s30Var, m11Var, um5Var, 48);
                int iHashCode3 = Long.hashCode(um5Var.T);
                oq9 oq9VarL3 = um5Var.l();
                el8 el8VarA3 = rja.A(um5Var, el8VarM2);
                um5Var.e0();
                if (um5Var.S) {
                    function0 = function4;
                    um5Var.k(function0);
                } else {
                    function0 = function4;
                    um5Var.n0();
                }
                ep.P(um5Var, k62VarA2, q62Var);
                ep.P(um5Var, oq9VarL3, q62Var2);
                z8.v(iHashCode3, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA3, q62Var4);
                Object obj3 = obj;
                function1 = function0;
                n10.f(n10.e0(R.mipmap.ic_me_wallet, um5Var, 0), (String) null, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 59) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
                c6d.a(rja.H(um5Var, R.string.menu_my_wallet), wt6.g(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 2)), n10.d(4281545523L), (rk0) null, n43.B(um5Var, 12), (c95) null, g95Var, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261032);
                um5Var.p(true);
                el8 el8VarN3 = bzb.n(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 83) / 375.0f));
                zH = um5Var.h(this);
                objO = um5Var.O();
                if (zH || objO == obj3) {
                    objO = new xi8(this, 5);
                    um5Var.k0(objO);
                }
                el8 el8VarM3 = ml2.m(el8VarN3, false, (String) null, (Function0) objO, 15);
                k62 k62VarA3 = i62.a(s30Var, m11Var, um5Var, 48);
                int iHashCode4 = Long.hashCode(um5Var.T);
                oq9 oq9VarL4 = um5Var.l();
                el8 el8VarA4 = rja.A(um5Var, el8VarM3);
                um5Var.e0();
                if (um5Var.S) {
                    function2 = function1;
                    um5Var.k(function2);
                } else {
                    function2 = function1;
                    um5Var.n0();
                }
                ep.P(um5Var, k62VarA3, q62Var);
                ep.P(um5Var, oq9VarL4, q62Var2);
                z8.v(iHashCode4, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA4, q62Var4);
                function3 = function2;
                n10.f(n10.e0(R.mipmap.ic_me_mission, um5Var, 0), (String) null, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 59) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
                c6d.a(rja.H(um5Var, R.string.menu_my_task), wt6.g(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 2)), n10.d(4281545523L), (rk0) null, n43.B(um5Var, 12), (c95) null, g95Var, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261032);
                um5Var.p(true);
                el8 el8VarN4 = bzb.n(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 83) / 375.0f));
                zH2 = um5Var.h(this);
                objO2 = um5Var.O();
                if (zH2 || objO2 == obj3) {
                    objO2 = new xi8(this, 6);
                    um5Var.k0(objO2);
                }
                el8 el8VarM4 = ml2.m(el8VarN4, false, (String) null, (Function0) objO2, 15);
                k62 k62VarA4 = i62.a(s30Var, m11Var, um5Var, 48);
                int iHashCode5 = Long.hashCode(um5Var.T);
                oq9 oq9VarL5 = um5Var.l();
                el8 el8VarA5 = rja.A(um5Var, el8VarM4);
                um5Var.e0();
                if (um5Var.S) {
                    um5Var.k(function3);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, k62VarA4, q62Var);
                ep.P(um5Var, oq9VarL5, q62Var2);
                z8.v(iHashCode5, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA5, q62Var4);
                n10.f(n10.e0(R.mipmap.ic_me_shop, um5Var, 0), (String) null, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 59) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
                c6d.a(rja.H(um5Var, R.string.dress_up_mall), wt6.g(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 2)), n10.d(4281545523L), (rk0) null, n43.B(um5Var, 12), (c95) null, g95Var, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261032);
                um5Var = um5Var;
                um5Var.p(true);
                um5Var.p(true);
            }
            objO4 = new xi8(this, 4);
            um5Var.k0(objO4);
            el8 el8VarM5 = ml2.m(el8VarN2, false, (String) null, (Function0) objO4, 15);
            k62 k62VarA5 = i62.a(s30Var, m11Var, um5Var, 48);
            int iHashCode6 = Long.hashCode(um5Var.T);
            oq9 oq9VarL6 = um5Var.l();
            el8 el8VarA6 = rja.A(um5Var, el8VarM5);
            um5Var.e0();
            if (um5Var.S) {
                function0 = function4;
                um5Var.k(function0);
            } else {
                function0 = function4;
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA5, q62Var);
            ep.P(um5Var, oq9VarL6, q62Var2);
            z8.v(iHashCode6, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA6, q62Var4);
            Object obj4 = obj;
            function1 = function0;
            n10.f(n10.e0(R.mipmap.ic_me_wallet, um5Var, 0), (String) null, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 59) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
            c6d.a(rja.H(um5Var, R.string.menu_my_wallet), wt6.g(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 2)), n10.d(4281545523L), (rk0) null, n43.B(um5Var, 12), (c95) null, g95Var, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261032);
            um5Var.p(true);
            el8 el8VarN5 = bzb.n(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 83) / 375.0f));
            zH = um5Var.h(this);
            objO = um5Var.O();
            if (zH) {
                objO = new xi8(this, 5);
                um5Var.k0(objO);
            } else {
                objO = new xi8(this, 5);
                um5Var.k0(objO);
            }
            el8 el8VarM6 = ml2.m(el8VarN5, false, (String) null, (Function0) objO, 15);
            k62 k62VarA6 = i62.a(s30Var, m11Var, um5Var, 48);
            int iHashCode7 = Long.hashCode(um5Var.T);
            oq9 oq9VarL7 = um5Var.l();
            el8 el8VarA7 = rja.A(um5Var, el8VarM6);
            um5Var.e0();
            if (um5Var.S) {
                function2 = function1;
                um5Var.k(function2);
            } else {
                function2 = function1;
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA6, q62Var);
            ep.P(um5Var, oq9VarL7, q62Var2);
            z8.v(iHashCode7, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA7, q62Var4);
            function3 = function2;
            n10.f(n10.e0(R.mipmap.ic_me_mission, um5Var, 0), (String) null, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 59) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
            c6d.a(rja.H(um5Var, R.string.menu_my_task), wt6.g(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 2)), n10.d(4281545523L), (rk0) null, n43.B(um5Var, 12), (c95) null, g95Var, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261032);
            um5Var.p(true);
            el8 el8VarN6 = bzb.n(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 83) / 375.0f));
            zH2 = um5Var.h(this);
            objO2 = um5Var.O();
            if (zH2) {
                objO2 = new xi8(this, 6);
                um5Var.k0(objO2);
            } else {
                objO2 = new xi8(this, 6);
                um5Var.k0(objO2);
            }
            el8 el8VarM7 = ml2.m(el8VarN6, false, (String) null, (Function0) objO2, 15);
            k62 k62VarA7 = i62.a(s30Var, m11Var, um5Var, 48);
            int iHashCode8 = Long.hashCode(um5Var.T);
            oq9 oq9VarL8 = um5Var.l();
            el8 el8VarA8 = rja.A(um5Var, el8VarM7);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(function3);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA7, q62Var);
            ep.P(um5Var, oq9VarL8, q62Var2);
            z8.v(iHashCode8, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA8, q62Var4);
            n10.f(n10.e0(R.mipmap.ic_me_shop, um5Var, 0), (String) null, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 59) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
            c6d.a(rja.H(um5Var, R.string.dress_up_mall), wt6.g(n10.b0(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 2)), n10.d(4281545523L), (rk0) null, n43.B(um5Var, 12), (c95) null, g95Var, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261032);
            um5Var = um5Var;
            um5Var.p(true);
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new xc0(this, z, p40Var, f, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:103:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:106:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:110:0x0521  */
    /* JADX WARN: Code duplicated, block: B:113:0x0587  */
    /* JADX WARN: Code duplicated, block: B:114:0x058b  */
    /* JADX WARN: Code duplicated, block: B:117:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:119:0x05af  */
    /* JADX WARN: Code duplicated, block: B:120:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:127:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:129:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:132:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:134:0x0605  */
    /* JADX WARN: Code duplicated, block: B:138:0x061d  */
    /* JADX WARN: Code duplicated, block: B:142:0x066b  */
    /* JADX WARN: Code duplicated, block: B:148:0x067d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0748  */
    /* JADX WARN: Code duplicated, block: B:156:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:157:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:163:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:166:0x0826  */
    /* JADX WARN: Code duplicated, block: B:167:0x082a  */
    /* JADX WARN: Code duplicated, block: B:177:0x088a  */
    /* JADX WARN: Code duplicated, block: B:187:0x093a  */
    /* JADX WARN: Code duplicated, block: B:191:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:194:0x09d3  */
    /* JADX WARN: Code duplicated, block: B:195:0x09d7  */
    /* JADX WARN: Code duplicated, block: B:205:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:215:0x0af5  */
    /* JADX WARN: Code duplicated, block: B:218:0x0bcc  */
    /* JADX WARN: Code duplicated, block: B:219:0x0bd0  */
    /* JADX WARN: Code duplicated, block: B:222:0x0be9  */
    /* JADX WARN: Code duplicated, block: B:223:0x0c28  */
    /* JADX WARN: Code duplicated, block: B:226:0x0c3a  */
    /* JADX WARN: Code duplicated, block: B:227:0x0c78  */
    /* JADX WARN: Code duplicated, block: B:230:0x0c89  */
    /* JADX WARN: Code duplicated, block: B:231:0x0cc7  */
    /* JADX WARN: Code duplicated, block: B:234:0x0cda  */
    /* JADX WARN: Code duplicated, block: B:235:0x0d1a  */
    /* JADX WARN: Code duplicated, block: B:240:0x0d89  */
    /* JADX WARN: Code duplicated, block: B:69:0x01db  */
    /* JADX WARN: Code duplicated, block: B:70:0x01df  */
    /* JADX WARN: Code duplicated, block: B:73:0x0215  */
    /* JADX WARN: Code duplicated, block: B:74:0x0219  */
    /* JADX WARN: Code duplicated, block: B:77:0x027a  */
    /* JADX WARN: Code duplicated, block: B:78:0x027e  */
    /* JADX WARN: Code duplicated, block: B:84:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x032c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0330  */
    /* JADX WARN: Code duplicated, block: B:91:0x039c  */
    /* JADX WARN: Code duplicated, block: B:92:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:94:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:95:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:98:0x045d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0461  */
    public final void W6(final UserInfo userInfo, final ThemeConfigJsonBean themeConfigJsonBean, final String str, final String str2, kd2 kd2Var, final int i) {
        int i2;
        String str3;
        String str4;
        final MineCenterFragment mineCenterFragment;
        final UserInfo userInfo2;
        el8 el8Var;
        wa1 wa1Var;
        wl wlVar;
        int i3;
        el8 el8Var2;
        boolean zH;
        rs7 rs7Var;
        boolean z;
        Object obj;
        kd2 kd2Var2;
        Object objO;
        Object obj2;
        boolean zH2;
        Object obj3;
        String idFrame;
        Integer numValueOf;
        String idColor;
        boolean zH3;
        Object obj4;
        kd2 kd2Var3;
        boolean zH4;
        boolean z2;
        Object obj5;
        int iIntValue;
        int iIntValue2;
        boolean zH5;
        Object obj6;
        int iIntValue3;
        int iIntValue4;
        kd2 kd2Var4;
        d84 d84Var;
        d84 d84Var2;
        boolean zIsEmpty;
        wy4 wy4Var;
        boolean zH6;
        Object objO2;
        Object obj7;
        String friendsColor;
        Integer numValueOf2;
        String fansColor;
        Integer numValueOf3;
        String friendsColor2;
        Integer numValueOf4;
        String friendsColor3;
        Integer numValueOf5;
        Object objO3;
        Object obj8;
        boolean zH7;
        Object obj9;
        VipDetailInfo vip;
        Integer numValueOf6;
        int iIntValue5;
        q62 q62Var = e08.g;
        q62 q62Var2 = e08.j;
        q62 q62Var3 = e08.h;
        q62 q62Var4 = e08.i;
        n11 n11Var = kd6.n;
        n11 n11Var2 = kd6.l;
        t30 t30Var = y00.a;
        kd2 kd2Var5 = (um5) kd2Var;
        kd2Var5.c0(108166245);
        if ((i & 6) == 0) {
            i2 = (kd2Var5.h(userInfo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= kd2Var5.h(themeConfigJsonBean) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            str3 = str;
            i2 |= kd2Var5.f(str3) ? 256 : 128;
        } else {
            str3 = str;
        }
        if ((i & 3072) == 0) {
            str4 = str2;
            i2 |= kd2Var5.f(str4) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL;
        } else {
            str4 = str2;
        }
        if ((i & 24576) == 0) {
            i2 |= kd2Var5.h(this) ? AudioRoutingController.DEVICE_OUT_USB_DEVICE : Marshallable.PROTO_PACKET_SIZE;
        }
        if (!kd2Var5.R(i2 & 1, (i2 & 9363) != 9362)) {
            mineCenterFragment = this;
            userInfo2 = userInfo;
            kd2Var5.U();
        } else {
            if (userInfo == null) {
                wga wgaVarT = kd2Var5.t();
                if (wgaVarT != null) {
                    final int i4 = 1;
                    final String str5 = str4;
                    final String str6 = str3;
                    wgaVarT.e(new Function2(this) { // from class: ui8
                        public final /* synthetic */ MineCenterFragment b;

                        {
                            this.b = this;
                        }

                        public final Object invoke(Object obj10, Object obj11) {
                            int i5 = i4;
                            int i6 = i;
                            switch (i5) {
                                case 0:
                                    ((Integer) obj11).getClass();
                                    this.b.W6(userInfo, themeConfigJsonBean, str6, str5, (kd2) obj10, hda.X(i6 | 1));
                                    break;
                                default:
                                    ((Integer) obj11).getClass();
                                    this.b.W6(userInfo, themeConfigJsonBean, str6, str5, (kd2) obj10, hda.X(i6 | 1));
                                    break;
                            }
                            return Unit.a;
                        }
                    });
                    return;
                }
                return;
            }
            el8 el8Var3 = bl8.a;
            el8 el8VarP = bzb.p(bzb.f(el8Var3), 3);
            wl wlVar2 = kd6.c;
            int i5 = i2;
            p68 p68VarC = ka1.c(wlVar2, false);
            int iHashCode = Long.hashCode(t23.p(kd2Var5));
            oq9 oq9VarY = kd2Var5.y();
            el8 el8VarA = rja.A(kd2Var5, el8VarP);
            boolean zB = gs7.B(uc2.r0, kd2Var5);
            kw3 kw3Var = d67.T;
            if (zB) {
                kd2Var5.k(kw3Var);
            } else {
                kd2Var5.n0();
            }
            ep.P(kd2Var5, p68VarC, q62Var4);
            ep.P(kd2Var5, oq9VarY, q62Var3);
            z8.v(iHashCode, kd2Var5, q62Var2, kd2Var5);
            ep.P(kd2Var5, el8VarA, q62Var);
            boolean zIsEmpty2 = TextUtils.isEmpty(str2);
            wa1 wa1Var2 = wa1.a;
            if (zIsEmpty2) {
                el8Var = el8Var3;
                wa1Var = wa1Var2;
                wlVar = wlVar2;
                if (TextUtils.isEmpty(str)) {
                    kd2Var5.a0(1666529304);
                    el8 el8VarB = wa1Var.b(el8Var);
                    el8Var = el8Var;
                    i3 = 0;
                    ka1.a(n10.r(and.p(el8VarB, !TextUtils.isEmpty(userInfo.getMyBg()) ? 0.0f : 1.0f), rs7.l(y42.h(new k52[]{k52.a(n10.d(4294966509L)), k52.a(n10.d(4294309365L))})), (h4b) null, 6), kd2Var5, 0);
                    kd2Var5.s();
                } else {
                    kd2Var5.a0(1666241438);
                    and.b(str, (String) null, bzb.f(el8Var), km2.d, (r52) null, kd2Var5, ((i5 >> 6) & 14) | 1573296, 1976);
                    kd2Var5 = kd2Var5;
                    kd2Var5.s();
                }
                el8 el8VarF = bzb.f(el8Var);
                s30 s30Var = y00.c;
                m11 m11Var = kd6.o;
                wa1 wa1Var3 = wa1Var;
                k62 k62VarA = i62.a(s30Var, m11Var, kd2Var5, i3);
                int iHashCode2 = Long.hashCode(t23.p(kd2Var5));
                oq9 oq9VarY2 = kd2Var5.y();
                el8 el8VarA2 = rja.A(kd2Var5, el8VarF);
                kd2Var5.e0();
                if (kd2Var5.C()) {
                    kd2Var5.k(kw3Var);
                } else {
                    kd2Var5.n0();
                }
                ep.P(kd2Var5, k62VarA, q62Var4);
                ep.P(kd2Var5, oq9VarY2, q62Var3);
                z8.v(iHashCode2, kd2Var5, q62Var2, kd2Var5);
                ep.P(kd2Var5, el8VarA2, q62Var);
                lzb.h(kd2Var5, 0);
                el8 el8VarF2 = bzb.f(el8Var);
                p68 p68VarC2 = ka1.c(wlVar, false);
                int iHashCode3 = Long.hashCode(t23.p(kd2Var5));
                oq9 oq9VarY3 = kd2Var5.y();
                el8 el8VarA3 = rja.A(kd2Var5, el8VarF2);
                kd2Var5.e0();
                if (kd2Var5.C()) {
                    kd2Var5.k(kw3Var);
                } else {
                    kd2Var5.n0();
                }
                ep.P(kd2Var5, p68VarC2, q62Var4);
                ep.P(kd2Var5, oq9VarY3, q62Var3);
                z8.v(iHashCode3, kd2Var5, q62Var2, kd2Var5);
                ep.P(kd2Var5, el8VarA3, q62Var);
                el8 el8VarF3 = bzb.f(el8Var);
                d84 d84Var3 = fp.b;
                float f = (((Context) kd2Var5.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 171) / 375.0f;
                d84 d84Var4 = te2.h;
                el8 el8VarG = bzb.g(el8VarF3, ((ee3) kd2Var5.j(d84Var4)).n0(f));
                o4b o4bVarA = n4b.a(t30Var, n11Var2, kd2Var5, 0);
                int iHashCode4 = Long.hashCode(t23.p(kd2Var5));
                oq9 oq9VarY4 = kd2Var5.y();
                el8 el8VarA4 = rja.A(kd2Var5, el8VarG);
                kd2Var5.e0();
                if (kd2Var5.C()) {
                    kd2Var5.k(kw3Var);
                } else {
                    kd2Var5.n0();
                }
                ep.P(kd2Var5, o4bVarA, q62Var4);
                ep.P(kd2Var5, oq9VarY4, q62Var3);
                z8.v(iHashCode4, kd2Var5, q62Var2, kd2Var5);
                ep.P(kd2Var5, el8VarA4, q62Var);
                el8Var2 = el8Var;
                el8 el8VarL = bzb.l(n10.d0(el8Var, 0.0f, ((ee3) kd2Var5.j(d84Var4)).n0((((Context) kd2Var5.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 34) / 375.0f), 0.0f, 0.0f, 13), ((ee3) kd2Var5.j(d84Var4)).n0((((Context) kd2Var5.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 106) / 375.0f));
                zH = kd2Var5.h(this) | kd2Var5.h(userInfo);
                Object objO4 = kd2Var5.O();
                rs7Var = id2.a;
                if (!zH || objO4 == rs7Var) {
                    z = false;
                    final boolean z3 = false ? 1 : 0;
                    Function0 function0 = new Function0(this) { // from class: vi8
                        public final /* synthetic */ MineCenterFragment b;

                        {
                            this.b = this;
                        }

                        public final Object invoke() {
                            int i6 = z3;
                            UserInfo userInfo3 = userInfo;
                            MineCenterFragment mineCenterFragment2 = this.b;
                            switch (i6) {
                                case 0:
                                    return MineCenterFragment.X6(mineCenterFragment2, userInfo3);
                                case 1:
                                    return MineCenterFragment.Y6(mineCenterFragment2, userInfo3);
                                default:
                                    return MineCenterFragment.a7(mineCenterFragment2, userInfo3);
                            }
                        }
                    };
                    kd2Var5.k0(function0);
                    obj = function0;
                } else {
                    z = false;
                    obj = objO4;
                }
                el8 el8VarM = ml2.m(el8VarL, z, (String) null, (Function0) obj, 15);
                p68 p68VarC3 = ka1.c(kd6.g, z);
                int iHashCode5 = Long.hashCode(t23.p(kd2Var5));
                oq9 oq9VarY5 = kd2Var5.y();
                el8 el8VarA5 = rja.A(kd2Var5, el8VarM);
                kd2Var5.e0();
                if (kd2Var5.C()) {
                    kd2Var5.k(kw3Var);
                } else {
                    kd2Var5.n0();
                }
                ep.P(kd2Var5, p68VarC3, q62Var4);
                ep.P(kd2Var5, oq9VarY5, q62Var3);
                z8.v(iHashCode5, kd2Var5, q62Var2, kd2Var5);
                ep.P(kd2Var5, el8VarA5, q62Var);
                kd2 kd2Var6 = kd2Var5;
                and.b(com.tongdaxing.erban.libcommon.glide.a.U(userInfo.avatar), (String) null, n0f.f(bzb.l(el8Var2, ((ee3) kd2Var5.j(d84Var4)).n0((((Context) kd2Var5.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 78) / 375.0f)), i4b.a), km2.a, (r52) null, kd2Var6, 1572912, 1976);
                kd2Var2 = kd2Var6;
                if (StringUtils.isNotEmpty(userInfo.headwearVggUrl)) { // [ROLE: Store / Equip / Wear]
                    kd2Var2.a0(-1896962853);
                    lzb.k(bzb.d(el8Var2), userInfo.headwearVggUrl, userInfo.getCustomizeHeadwear(), null, kd2Var2, 6);
                    kd2Var2 = kd2Var2;
                    kd2Var2.s();
                } else if (StringUtils.isNotEmpty(userInfo.headwearUrl)) {
                    kd2Var2.a0(-1896542648);
                    and.b(userInfo.headwearUrl, (String) null, bzb.d(el8Var2), km2.g, (r52) null, kd2Var2, 1573296, 1976);
                    kd2Var2 = kd2Var2;
                    kd2Var2.s();
                } else {
                    kd2Var2.a0(-1896204407);
                    kd2Var2.s();
                }
                kd2Var2.r();
                el8 el8VarF4 = bzb.f(n10.d0(el8Var2, ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 10));
                k62 k62VarA2 = i62.a(s30Var, m11Var, kd2Var2, 0);
                int iHashCode6 = Long.hashCode(t23.p(kd2Var2));
                oq9 oq9VarY6 = kd2Var2.y();
                el8 el8VarA6 = rja.A(kd2Var2, el8VarF4);
                kd2Var2.e0();
                if (kd2Var2.C()) {
                    kd2Var2.k(kw3Var);
                } else {
                    kd2Var2.n0();
                }
                ep.P(kd2Var2, k62VarA2, q62Var4);
                ep.P(kd2Var2, oq9VarY6, q62Var3);
                z8.v(iHashCode6, kd2Var2, q62Var2, kd2Var2);
                ep.P(kd2Var2, el8VarA6, q62Var);
                el8 el8VarG2 = bzb.g(bzb.f(n10.d0(el8Var2, 0.0f, 0.0f, ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, 11)), ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 72) / 375.0f));
                p68 p68VarC4 = ka1.c(kd6.i, false);
                int iHashCode7 = Long.hashCode(t23.p(kd2Var2));
                oq9 oq9VarY7 = kd2Var2.y();
                el8 el8VarA7 = rja.A(kd2Var2, el8VarG2);
                kd2Var2.e0();
                if (kd2Var2.C()) {
                    kd2Var2.k(kw3Var);
                } else {
                    kd2Var2.n0();
                }
                ep.P(kd2Var2, p68VarC4, q62Var4);
                ep.P(kd2Var2, oq9VarY7, q62Var3);
                z8.v(iHashCode7, kd2Var2, q62Var2, kd2Var2);
                ep.P(kd2Var2, el8VarA7, q62Var);
                el8 el8VarG3 = wt6.g(el8Var2);
                objO = kd2Var2.O();
                obj2 = objO;
                if (objO == rs7Var) {
                    hp7 hp7Var = new hp7(29);
                    kd2Var2.k0(hp7Var);
                    obj2 = hp7Var;
                }
                Function1 function1 = (Function1) obj2;
                zH2 = kd2Var2.h(userInfo) | kd2Var2.h(themeConfigJsonBean);
                Object objO5 = kd2Var2.O();
                obj3 = objO5;
                if (zH2 || objO5 == rs7Var) {
                    ie6 ie6Var = new ie6(10, userInfo, themeConfigJsonBean);
                    kd2Var2.k0(ie6Var);
                    obj3 = ie6Var;
                }
                cj3.a(function1, el8VarG3, (Function1) obj3, kd2Var2, 6, 0);
                kd2Var2.r();
                el8 el8VarD0 = n10.d0(el8Var2, 0.0f, ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13);
                o4b o4bVarA2 = n4b.a(t30Var, kd6.m, kd2Var2, 48);
                int iHashCode8 = Long.hashCode(t23.p(kd2Var2));
                oq9 oq9VarY8 = kd2Var2.y();
                el8 el8VarA8 = rja.A(kd2Var2, el8VarD0);
                kd2Var2.e0();
                if (kd2Var2.C()) {
                    kd2Var2.k(kw3Var);
                } else {
                    kd2Var2.n0();
                }
                ep.P(kd2Var2, o4bVarA2, q62Var4);
                ep.P(kd2Var2, oq9VarY8, q62Var3);
                z8.v(iHashCode8, kd2Var2, q62Var2, kd2Var2);
                ep.P(kd2Var2, el8VarA8, q62Var);
                if (userInfo.getVip() != null) {
                    IntRange intRange = new IntRange(6, 10, 1);
                    vip = userInfo.getVip();
                    if (vip != null) {
                        numValueOf6 = Integer.valueOf(vip.getVipGrade());
                    } else {
                        numValueOf6 = null;
                    }
                    if (numValueOf6 != null || 6 > (iIntValue5 = numValueOf6.intValue()) || iIntValue5 > ((kotlin.ranges.a) intRange).b) {
                        idFrame = userInfo.getIdFrame();
                        if (idFrame != null || idFrame.length() == 0) {
                            kd2Var2.a0(-1897376560);
                            Locale locale = Locale.US;
                            String string = ((BaseMvpFragment) this).mContext.getString(R.string.me_user_id);
                            string.getClass();
                            String str7 = String.format(locale, string, Arrays.copyOf(new Object[]{Long.valueOf(userInfo.erbanNo)}, 1));
                            if (themeConfigJsonBean != null || (idColor = themeConfigJsonBean.getIdColor()) == null) {
                                numValueOf = 4289310904L;
                            } else {
                                try {
                                    numValueOf = Integer.valueOf(Color.parseColor(idColor));
                                } catch (Exception unused) {
                                    numValueOf = null;
                                }
                                if (numValueOf == null) {
                                    numValueOf = 4289310904L;
                                }
                            }
                            kd2 kd2Var7 = kd2Var2;
                            mineCenterFragment = this;
                            c6d.a(str7, (el8) null, n10.b(numValueOf.intValue()), (rk0) null, n43.B(kd2Var2, 16), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927), kd2Var7, 0, 0, 131050);
                            kd2Var2 = kd2Var7;
                            kd2Var2.s();
                        } else {
                            kd2Var2.a0(-1898216226);
                            el8 el8VarG4 = bzb.g(el8Var2, ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f));
                            objO3 = kd2Var2.O();
                            obj8 = objO3;
                            if (objO3 == rs7Var) {
                                wi8 wi8Var = new wi8(0);
                                kd2Var2.k0(wi8Var);
                                obj8 = wi8Var;
                            }
                            Function1 function2 = (Function1) obj8;
                            zH7 = kd2Var2.h(userInfo);
                            Object objO6 = kd2Var2.O();
                            obj9 = objO6;
                            if (zH7 || objO6 == rs7Var) {
                                be8 be8Var = new be8(userInfo, 5);
                                kd2Var2.k0(be8Var);
                                obj9 = be8Var;
                            }
                            cj3.a(function2, el8VarG4, (Function1) obj9, kd2Var2, 6, 0);
                            kd2Var2.s();
                            mineCenterFragment = this;
                        }
                    } else {
                        kd2Var2.a0(-1898216226);
                        el8 el8VarG5 = bzb.g(el8Var2, ((ee3) kd2Var2.j(d84Var4)).n0((((Context) kd2Var2.j(d84Var3)).getResources().getDisplayMetrics().widthPixels * 28) / 375.0f));
                        objO3 = kd2Var2.O();
                        obj8 = objO3;
                        if (objO3 == rs7Var) {
                            wi8 wi8Var2 = new wi8(0);
                            kd2Var2.k0(wi8Var2);
                            obj8 = wi8Var2;
                        }
                        Function1 function3 = (Function1) obj8;
                        zH7 = kd2Var2.h(userInfo);
                        Object objO7 = kd2Var2.O();
                        obj9 = objO7;
                        if (zH7) {
                            be8 be8Var2 = new be8(userInfo, 5);
                            kd2Var2.k0(be8Var2);
                            obj9 = be8Var2;
                        } else {
                            be8 be8Var3 = new be8(userInfo, 5);
                            kd2Var2.k0(be8Var3);
                            obj9 = be8Var3;
                        }
                        cj3.a(function3, el8VarG5, (Function1) obj9, kd2Var2, 6, 0);
                        kd2Var2.s();
                        mineCenterFragment = this;
                    }
                } else {
                    idFrame = userInfo.getIdFrame();
                    if (idFrame != null) {
                    }
                    kd2Var2.a0(-1897376560);
                    Locale locale2 = Locale.US;
                    String string2 = ((BaseMvpFragment) this).mContext.getString(R.string.me_user_id);
                    string2.getClass();
                    String str8 = String.format(locale2, string2, Arrays.copyOf(new Object[]{Long.valueOf(userInfo.erbanNo)}, 1));
                    if (themeConfigJsonBean != null) {
                        numValueOf = 4289310904L;
                    } else {
                        numValueOf = 4289310904L;
                    }
                    kd2 kd2Var8 = kd2Var2;
                    mineCenterFragment = this;
                    c6d.a(str8, (el8) null, n10.b(numValueOf.intValue()), (rk0) null, n43.B(kd2Var2, 16), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927), kd2Var8, 0, 0, 131050);
                    kd2Var2 = kd2Var8;
                    kd2Var2.s();
                }
                d84 d84Var5 = fp.b;
                float f2 = (((Context) kd2Var2.j(d84Var5)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f;
                d84 d84Var6 = te2.h;
                el8 el8VarL2 = bzb.l(n10.d0(el8Var2, ((ee3) kd2Var2.j(d84Var6)).n0(f2), 0.0f, 0.0f, 0.0f, 14), ((ee3) kd2Var2.j(d84Var6)).n0((((Context) kd2Var2.j(d84Var5)).getResources().getDisplayMetrics().widthPixels * 19) / 375.0f));
                zH3 = kd2Var2.h(mineCenterFragment) | kd2Var2.h(userInfo);
                Object objO8 = kd2Var2.O();
                obj4 = objO8;
                if (zH3 || objO8 == rs7Var) {
                    final int i6 = 1;
                    Function0 function4 = new Function0(mineCenterFragment) { // from class: vi8
                        public final /* synthetic */ MineCenterFragment b;

                        {
                            this.b = mineCenterFragment;
                        }

                        public final Object invoke() {
                            int i7 = i6;
                            UserInfo userInfo3 = userInfo;
                            MineCenterFragment mineCenterFragment2 = this.b;
                            switch (i7) {
                                case 0:
                                    return MineCenterFragment.X6(mineCenterFragment2, userInfo3);
                                case 1:
                                    return MineCenterFragment.Y6(mineCenterFragment2, userInfo3);
                                default:
                                    return MineCenterFragment.a7(mineCenterFragment2, userInfo3);
                            }
                        }
                    };
                    kd2Var2.k0(function4);
                    obj4 = function4;
                }
                kd2Var3 = kd2Var2;
                n10.f(n10.e0(R.mipmap.ic_id_copy, kd2Var2, 0), (String) null, ml2.m(el8VarL2, false, (String) null, (Function0) obj4, 15), (wl) null, (lm2) null, 0.0f, (m52) null, kd2Var3, 56, 120);
                kd2Var3.r();
                el8 el8VarD1 = n10.d0(el8Var2, 0.0f, ((ee3) kd2Var3.j(d84Var6)).n0((((Context) kd2Var3.j(d84Var5)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13);
                o4b o4bVarA3 = n4b.a(t30Var, n11Var, kd2Var3, 48);
                int iHashCode9 = Long.hashCode(t23.p(kd2Var3));
                oq9 oq9VarY9 = kd2Var3.y();
                el8 el8VarA9 = rja.A(kd2Var3, el8VarD1);
                if (gs7.B(uc2.r0, kd2Var3)) {
                    kd2Var3.k(kw3Var);
                } else {
                    kd2Var3.n0();
                }
                ep.P(kd2Var3, o4bVarA3, q62Var4);
                ep.P(kd2Var3, oq9VarY9, q62Var3);
                z8.v(iHashCode9, kd2Var3, q62Var2, kd2Var3);
                ep.P(kd2Var3, el8VarA9, q62Var);
                zH4 = kd2Var3.h(mineCenterFragment);
                Object objO9 = kd2Var3.O();
                if (!zH4 || objO9 == rs7Var) {
                    z2 = false;
                    xi8 xi8Var = new xi8(mineCenterFragment, false ? 1 : 0);
                    kd2Var3.k0(xi8Var);
                    obj5 = xi8Var;
                } else {
                    z2 = false;
                    obj5 = objO9;
                }
                el8 el8VarM2 = ml2.m(el8Var2, z2, (String) null, (Function0) obj5, 15);
                o4b o4bVarA4 = n4b.a(t30Var, n11Var, kd2Var3, 48);
                int iHashCode10 = Long.hashCode(t23.p(kd2Var3));
                oq9 oq9VarY10 = kd2Var3.y();
                el8 el8VarA10 = rja.A(kd2Var3, el8VarM2);
                kd2Var3.e0();
                if (kd2Var3.C()) {
                    kd2Var3.k(kw3Var);
                } else {
                    kd2Var3.n0();
                }
                ep.P(kd2Var3, o4bVarA4, q62Var4);
                ep.P(kd2Var3, oq9VarY10, q62Var3);
                z8.v(iHashCode10, kd2Var3, q62Var2, kd2Var3);
                ep.P(kd2Var3, el8VarA10, q62Var);
                el8 el8VarD2 = n10.d0(el8Var2, 0.0f, 0.0f, 0.0f, ((ee3) kd2Var3.j(d84Var6)).n0(((Context) kd2Var3.j(d84Var5)).getResources().getDisplayMetrics().widthPixels / 375.0f), 7);
                String strH = rja.H(kd2Var3, R.string.attention);
                if (themeConfigJsonBean != null || (friendsColor3 = themeConfigJsonBean.getFriendsColor()) == null) {
                    iIntValue = -5656392;
                } else {
                    try {
                        numValueOf5 = Integer.valueOf(Color.parseColor(friendsColor3));
                    } catch (Exception unused2) {
                        numValueOf5 = null;
                    }
                    if (numValueOf5 != null) {
                        iIntValue = numValueOf5.intValue();
                    } else {
                        iIntValue = -5656392;
                    }
                }
                c6d.a(strH, el8VarD2, n10.b(iIntValue), (rk0) null, n43.B(kd2Var3, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927), kd2Var3, 0, 24576, 114664);
                el8 el8VarD3 = n10.d0(el8Var2, ((ee3) kd2Var3.j(te2.h)).n0((((Context) kd2Var3.j(fp.b)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                userInfo2 = userInfo;
                String strValueOf = String.valueOf(userInfo2.followNum);
                if (themeConfigJsonBean != null || (friendsColor2 = themeConfigJsonBean.getFriendsColor()) == null) {
                    iIntValue2 = -16777216;
                } else {
                    try {
                        numValueOf4 = Integer.valueOf(Color.parseColor(friendsColor2));
                    } catch (Exception unused3) {
                        numValueOf4 = null;
                    }
                    if (numValueOf4 != null) {
                        iIntValue2 = numValueOf4.intValue();
                    } else {
                        iIntValue2 = -16777216;
                    }
                }
                c6d.a(strValueOf, el8VarD3, n10.b(iIntValue2), (rk0) null, n43.B(kd2Var3, 16), (c95) null, g95.g, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927), kd2Var3, 1572864, 24576, 114600);
                kd2Var3.r();
                zH5 = kd2Var3.h(mineCenterFragment);
                Object objO10 = kd2Var3.O();
                obj6 = objO10;
                if (zH5 || objO10 == rs7Var) {
                    xi8 xi8Var2 = new xi8(mineCenterFragment, 1);
                    kd2Var3.k0(xi8Var2);
                    obj6 = xi8Var2;
                }
                el8 el8VarM3 = ml2.m(el8Var2, false, (String) null, (Function0) obj6, 15);
                o4b o4bVarA5 = n4b.a(t30Var, n11Var, kd2Var3, 48);
                int iHashCode11 = Long.hashCode(t23.p(kd2Var3));
                oq9 oq9VarY11 = kd2Var3.y();
                el8 el8VarA11 = rja.A(kd2Var3, el8VarM3);
                if (gs7.B(uc2.r0, kd2Var3)) {
                    kd2Var3.k(kw3Var);
                } else {
                    kd2Var3.n0();
                }
                ep.P(kd2Var3, o4bVarA5, q62Var4);
                ep.P(kd2Var3, oq9VarY11, q62Var3);
                z8.v(iHashCode11, kd2Var3, q62Var2, kd2Var3);
                ep.P(kd2Var3, el8VarA11, q62Var);
                d84 d84Var7 = fp.b;
                float f3 = (((Context) kd2Var3.j(d84Var7)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f;
                d84 d84Var8 = te2.h;
                el8 el8VarD4 = n10.d0(el8Var2, ((ee3) kd2Var3.j(d84Var8)).n0(f3), 0.0f, 0.0f, ((ee3) kd2Var3.j(d84Var8)).n0(((Context) kd2Var3.j(d84Var7)).getResources().getDisplayMetrics().widthPixels / 375.0f), 6);
                String strH2 = rja.H(kd2Var3, R.string.fan);
                if (themeConfigJsonBean != null || (fansColor = themeConfigJsonBean.getFansColor()) == null) {
                    iIntValue3 = -5656392;
                } else {
                    try {
                        numValueOf3 = Integer.valueOf(Color.parseColor(fansColor));
                    } catch (Exception unused4) {
                        numValueOf3 = null;
                    }
                    if (numValueOf3 != null) {
                        iIntValue3 = numValueOf3.intValue();
                    } else {
                        iIntValue3 = -5656392;
                    }
                }
                c6d.a(strH2, el8VarD4, n10.b(iIntValue3), (rk0) null, n43.B(kd2Var3, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927), kd2Var3, 0, 24576, 114664);
                el8 el8VarD5 = n10.d0(el8Var2, ((ee3) kd2Var3.j(te2.h)).n0((((Context) kd2Var3.j(fp.b)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                String strValueOf2 = String.valueOf(userInfo2.fansNum);
                if (themeConfigJsonBean != null || (friendsColor = themeConfigJsonBean.getFriendsColor()) == null) {
                    iIntValue4 = -16777216;
                } else {
                    try {
                        numValueOf2 = Integer.valueOf(Color.parseColor(friendsColor));
                    } catch (Exception unused5) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        iIntValue4 = numValueOf2.intValue();
                    } else {
                        iIntValue4 = -16777216;
                    }
                }
                c6d.a(strValueOf2, el8VarD5, n10.b(iIntValue4), (rk0) null, n43.B(kd2Var3, 16), (c95) null, g95.g, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927), kd2Var3, 1572864, 24576, 114600);
                kd2Var4 = kd2Var3;
                kd2Var4.r();
                kd2Var4.r();
                d84Var = fp.b;
                float f4 = (((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f;
                d84Var2 = te2.h;
                el8 el8VarD6 = n10.d0(el8Var2, 0.0f, ((ee3) kd2Var4.j(d84Var2)).n0(f4), 0.0f, 0.0f, 13);
                o4b o4bVarA6 = n4b.a(new v30(((ee3) kd2Var4.j(d84Var2)).n0((((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), new kn(25)), n11Var2, kd2Var4, 0);
                int iHashCode12 = Long.hashCode(t23.p(kd2Var4));
                oq9 oq9VarY12 = kd2Var4.y();
                el8 el8VarA12 = rja.A(kd2Var4, el8VarD6);
                if (gs7.B(uc2.r0, kd2Var4)) {
                    kd2Var4.k(kw3Var);
                } else {
                    kd2Var4.n0();
                }
                ep.P(kd2Var4, o4bVarA6, q62Var4);
                ep.P(kd2Var4, oq9VarY12, q62Var3);
                z8.v(iHashCode12, kd2Var4, q62Var2, kd2Var4);
                ep.P(kd2Var4, el8VarA12, q62Var);
                zIsEmpty = TextUtils.isEmpty(userInfo2.videoRoomExperLevelPic);
                wy4Var = km2.c;
                if (zIsEmpty) {
                    kd2Var4.a0(1095999925);
                    kd2Var4.s();
                } else {
                    kd2Var4.a0(1095626964);
                    and.b(userInfo2.videoRoomExperLevelPic, (String) null, bzb.g(el8Var2, ((ee3) kd2Var4.j(d84Var2)).n0((((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f)), wy4Var, (r52) null, kd2Var4, 1572912, 1976);
                    kd2Var4 = kd2Var4;
                    kd2Var4.s();
                }
                if (TextUtils.isEmpty(userInfo2.experLevelPic)) {
                    kd2Var4.a0(1096492949);
                    kd2Var4.s();
                } else {
                    kd2Var4.a0(1096128637);
                    kd2 kd2Var9 = kd2Var4;
                    and.b(userInfo2.experLevelPic, (String) null, bzb.g(el8Var2, ((ee3) kd2Var4.j(d84Var2)).n0((((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f)), wy4Var, (r52) null, kd2Var9, 1572912, 1976);
                    kd2Var4 = kd2Var9;
                    kd2Var4.s();
                }
                if (TextUtils.isEmpty(userInfo2.charmLevelPic)) {
                    kd2Var4.a0(1096985973);
                    kd2Var4.s();
                } else {
                    kd2Var4.a0(1096621661);
                    kd2 kd2Var10 = kd2Var4;
                    and.b(userInfo2.charmLevelPic, (String) null, bzb.g(el8Var2, ((ee3) kd2Var4.j(d84Var2)).n0((((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f)), wy4Var, (r52) null, kd2Var10, 1572912, 1976);
                    kd2Var4 = kd2Var10;
                    kd2Var4.s();
                }
                if (TextUtils.isEmpty(userInfo2.getGrowthLevelPic())) {
                    kd2Var4.a0(1097480981);
                    kd2Var4.s();
                } else {
                    kd2Var4.a0(1097115708);
                    kd2 kd2Var11 = kd2Var4;
                    and.b(userInfo2.getGrowthLevelPic(), (String) null, bzb.g(el8Var2, ((ee3) kd2Var4.j(d84Var2)).n0((((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f)), wy4Var, (r52) null, kd2Var11, 1572912, 1976);
                    kd2Var4 = kd2Var11;
                    kd2Var4.s();
                }
                kd2Var4.r();
                kd2Var4.r();
                kd2Var4.r();
                el8 el8VarF5 = yo2.f((ee3) kd2Var4.j(d84Var2), (((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f, bzb.l(wa1Var3.a(el8Var2, kd6.h), ((ee3) kd2Var4.j(d84Var2)).n0((((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 57) / 375.0f)), kd2Var4);
                zH6 = kd2Var4.h(mineCenterFragment) | kd2Var4.h(userInfo2);
                objO2 = kd2Var4.O();
                if (zH6 || objO2 == rs7Var) {
                    obj7 = objO2;
                    final int i7 = 2;
                    Function0 function5 = new Function0(mineCenterFragment) { // from class: vi8
                        public final /* synthetic */ MineCenterFragment b;

                        {
                            this.b = mineCenterFragment;
                        }

                        public final Object invoke() {
                            int i8 = i7;
                            UserInfo userInfo3 = userInfo2;
                            MineCenterFragment mineCenterFragment2 = this.b;
                            switch (i8) {
                                case 0:
                                    return MineCenterFragment.X6(mineCenterFragment2, userInfo3);
                                case 1:
                                    return MineCenterFragment.Y6(mineCenterFragment2, userInfo3);
                                default:
                                    return MineCenterFragment.a7(mineCenterFragment2, userInfo3);
                            }
                        }
                    };
                    kd2Var4.k0(function5);
                    obj7 = function5;
                }
                obj7 = objO2;
                kd2 kd2Var12 = kd2Var4;
                n10.f(n10.e0(R.mipmap.ic_user_home_arrow_right, kd2Var4, 0), (String) null, ml2.m(el8VarF5, false, (String) null, (Function0) obj7, 15), (wl) null, (lm2) null, 0.0f, (m52) null, kd2Var12, 56, 120);
                kd2Var5 = kd2Var12;
                kd2Var5.r();
                kd2Var5.r();
                kd2Var5.r();
            } else {
                kd2Var5.a0(1665916093);
                wa1Var = wa1Var2;
                wlVar = wlVar2;
                el8Var = el8Var3;
                lzb.j(wa1Var2.b(el8Var3), str2, ImageView.ScaleType.CENTER_CROP, kd2Var5, ((i5 >> 6) & 112) | 384, 0);
                kd2Var5.s();
            }
            i3 = 0;
            el8 el8VarF6 = bzb.f(el8Var);
            s30 s30Var2 = y00.c;
            m11 m11Var2 = kd6.o;
            wa1 wa1Var4 = wa1Var;
            k62 k62VarA3 = i62.a(s30Var2, m11Var2, kd2Var5, i3);
            int iHashCode13 = Long.hashCode(t23.p(kd2Var5));
            oq9 oq9VarY13 = kd2Var5.y();
            el8 el8VarA13 = rja.A(kd2Var5, el8VarF6);
            kd2Var5.e0();
            if (kd2Var5.C()) {
                kd2Var5.k(kw3Var);
            } else {
                kd2Var5.n0();
            }
            ep.P(kd2Var5, k62VarA3, q62Var4);
            ep.P(kd2Var5, oq9VarY13, q62Var3);
            z8.v(iHashCode13, kd2Var5, q62Var2, kd2Var5);
            ep.P(kd2Var5, el8VarA13, q62Var);
            lzb.h(kd2Var5, 0);
            el8 el8VarF7 = bzb.f(el8Var);
            p68 p68VarC5 = ka1.c(wlVar, false);
            int iHashCode14 = Long.hashCode(t23.p(kd2Var5));
            oq9 oq9VarY14 = kd2Var5.y();
            el8 el8VarA14 = rja.A(kd2Var5, el8VarF7);
            kd2Var5.e0();
            if (kd2Var5.C()) {
                kd2Var5.k(kw3Var);
            } else {
                kd2Var5.n0();
            }
            ep.P(kd2Var5, p68VarC5, q62Var4);
            ep.P(kd2Var5, oq9VarY14, q62Var3);
            z8.v(iHashCode14, kd2Var5, q62Var2, kd2Var5);
            ep.P(kd2Var5, el8VarA14, q62Var);
            el8 el8VarF8 = bzb.f(el8Var);
            d84 d84Var9 = fp.b;
            float f5 = (((Context) kd2Var5.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 171) / 375.0f;
            d84 d84Var10 = te2.h;
            el8 el8VarG6 = bzb.g(el8VarF8, ((ee3) kd2Var5.j(d84Var10)).n0(f5));
            o4b o4bVarA7 = n4b.a(t30Var, n11Var2, kd2Var5, 0);
            int iHashCode15 = Long.hashCode(t23.p(kd2Var5));
            oq9 oq9VarY15 = kd2Var5.y();
            el8 el8VarA15 = rja.A(kd2Var5, el8VarG6);
            kd2Var5.e0();
            if (kd2Var5.C()) {
                kd2Var5.k(kw3Var);
            } else {
                kd2Var5.n0();
            }
            ep.P(kd2Var5, o4bVarA7, q62Var4);
            ep.P(kd2Var5, oq9VarY15, q62Var3);
            z8.v(iHashCode15, kd2Var5, q62Var2, kd2Var5);
            ep.P(kd2Var5, el8VarA15, q62Var);
            el8Var2 = el8Var;
            el8 el8VarL3 = bzb.l(n10.d0(el8Var, 0.0f, ((ee3) kd2Var5.j(d84Var10)).n0((((Context) kd2Var5.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 34) / 375.0f), 0.0f, 0.0f, 13), ((ee3) kd2Var5.j(d84Var10)).n0((((Context) kd2Var5.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 106) / 375.0f));
            zH = kd2Var5.h(this) | kd2Var5.h(userInfo);
            Object objO11 = kd2Var5.O();
            rs7Var = id2.a;
            if (zH) {
                z = false;
                final int z4 = false ? 1 : 0;
                Function0 function6 = new Function0(this) { // from class: vi8
                    public final /* synthetic */ MineCenterFragment b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i8 = z4;
                        UserInfo userInfo3 = userInfo;
                        MineCenterFragment mineCenterFragment2 = this.b;
                        switch (i8) {
                            case 0:
                                return MineCenterFragment.X6(mineCenterFragment2, userInfo3);
                            case 1:
                                return MineCenterFragment.Y6(mineCenterFragment2, userInfo3);
                            default:
                                return MineCenterFragment.a7(mineCenterFragment2, userInfo3);
                        }
                    }
                };
                kd2Var5.k0(function6);
                obj = function6;
            } else {
                z = false;
                final int z5 = false ? 1 : 0;
                Function0 function7 = new Function0(this) { // from class: vi8
                    public final /* synthetic */ MineCenterFragment b;

                    {
                        this.b = this;
                    }

                    public final Object invoke() {
                        int i8 = z5;
                        UserInfo userInfo3 = userInfo;
                        MineCenterFragment mineCenterFragment2 = this.b;
                        switch (i8) {
                            case 0:
                                return MineCenterFragment.X6(mineCenterFragment2, userInfo3);
                            case 1:
                                return MineCenterFragment.Y6(mineCenterFragment2, userInfo3);
                            default:
                                return MineCenterFragment.a7(mineCenterFragment2, userInfo3);
                        }
                    }
                };
                kd2Var5.k0(function7);
                obj = function7;
            }
            el8 el8VarM4 = ml2.m(el8VarL3, z, (String) null, (Function0) obj, 15);
            p68 p68VarC6 = ka1.c(kd6.g, z);
            int iHashCode16 = Long.hashCode(t23.p(kd2Var5));
            oq9 oq9VarY16 = kd2Var5.y();
            el8 el8VarA16 = rja.A(kd2Var5, el8VarM4);
            kd2Var5.e0();
            if (kd2Var5.C()) {
                kd2Var5.k(kw3Var);
            } else {
                kd2Var5.n0();
            }
            ep.P(kd2Var5, p68VarC6, q62Var4);
            ep.P(kd2Var5, oq9VarY16, q62Var3);
            z8.v(iHashCode16, kd2Var5, q62Var2, kd2Var5);
            ep.P(kd2Var5, el8VarA16, q62Var);
            kd2 kd2Var13 = kd2Var5;
            and.b(com.tongdaxing.erban.libcommon.glide.a.U(userInfo.avatar), (String) null, n0f.f(bzb.l(el8Var2, ((ee3) kd2Var5.j(d84Var10)).n0((((Context) kd2Var5.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 78) / 375.0f)), i4b.a), km2.a, (r52) null, kd2Var13, 1572912, 1976);
            kd2Var2 = kd2Var13;
            if (StringUtils.isNotEmpty(userInfo.headwearVggUrl)) { // [ROLE: Store / Equip / Wear]
                kd2Var2.a0(-1896962853);
                lzb.k(bzb.d(el8Var2), userInfo.headwearVggUrl, userInfo.getCustomizeHeadwear(), null, kd2Var2, 6);
                kd2Var2 = kd2Var2;
                kd2Var2.s();
            } else if (StringUtils.isNotEmpty(userInfo.headwearUrl)) {
                kd2Var2.a0(-1896542648);
                and.b(userInfo.headwearUrl, (String) null, bzb.d(el8Var2), km2.g, (r52) null, kd2Var2, 1573296, 1976);
                kd2Var2 = kd2Var2;
                kd2Var2.s();
            } else {
                kd2Var2.a0(-1896204407);
                kd2Var2.s();
            }
            kd2Var2.r();
            el8 el8VarF9 = bzb.f(n10.d0(el8Var2, ((ee3) kd2Var2.j(d84Var10)).n0((((Context) kd2Var2.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, ((ee3) kd2Var2.j(d84Var10)).n0((((Context) kd2Var2.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 10));
            k62 k62VarA4 = i62.a(s30Var2, m11Var2, kd2Var2, 0);
            int iHashCode17 = Long.hashCode(t23.p(kd2Var2));
            oq9 oq9VarY17 = kd2Var2.y();
            el8 el8VarA17 = rja.A(kd2Var2, el8VarF9);
            kd2Var2.e0();
            if (kd2Var2.C()) {
                kd2Var2.k(kw3Var);
            } else {
                kd2Var2.n0();
            }
            ep.P(kd2Var2, k62VarA4, q62Var4);
            ep.P(kd2Var2, oq9VarY17, q62Var3);
            z8.v(iHashCode17, kd2Var2, q62Var2, kd2Var2);
            ep.P(kd2Var2, el8VarA17, q62Var);
            el8 el8VarG7 = bzb.g(bzb.f(n10.d0(el8Var2, 0.0f, 0.0f, ((ee3) kd2Var2.j(d84Var10)).n0((((Context) kd2Var2.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, 11)), ((ee3) kd2Var2.j(d84Var10)).n0((((Context) kd2Var2.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 72) / 375.0f));
            p68 p68VarC7 = ka1.c(kd6.i, false);
            int iHashCode18 = Long.hashCode(t23.p(kd2Var2));
            oq9 oq9VarY18 = kd2Var2.y();
            el8 el8VarA18 = rja.A(kd2Var2, el8VarG7);
            kd2Var2.e0();
            if (kd2Var2.C()) {
                kd2Var2.k(kw3Var);
            } else {
                kd2Var2.n0();
            }
            ep.P(kd2Var2, p68VarC7, q62Var4);
            ep.P(kd2Var2, oq9VarY18, q62Var3);
            z8.v(iHashCode18, kd2Var2, q62Var2, kd2Var2);
            ep.P(kd2Var2, el8VarA18, q62Var);
            el8 el8VarG8 = wt6.g(el8Var2);
            objO = kd2Var2.O();
            obj2 = objO;
            if (objO == rs7Var) {
                hp7 hp7Var2 = new hp7(29);
                kd2Var2.k0(hp7Var2);
                obj2 = hp7Var2;
            }
            Function1 function8 = (Function1) obj2;
            zH2 = kd2Var2.h(userInfo) | kd2Var2.h(themeConfigJsonBean);
            Object objO12 = kd2Var2.O();
            obj3 = objO12;
            if (zH2) {
                ie6 ie6Var2 = new ie6(10, userInfo, themeConfigJsonBean);
                kd2Var2.k0(ie6Var2);
                obj3 = ie6Var2;
            } else {
                ie6 ie6Var3 = new ie6(10, userInfo, themeConfigJsonBean);
                kd2Var2.k0(ie6Var3);
                obj3 = ie6Var3;
            }
            cj3.a(function8, el8VarG8, (Function1) obj3, kd2Var2, 6, 0);
            kd2Var2.r();
            el8 el8VarD7 = n10.d0(el8Var2, 0.0f, ((ee3) kd2Var2.j(d84Var10)).n0((((Context) kd2Var2.j(d84Var9)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13);
            o4b o4bVarA8 = n4b.a(t30Var, kd6.m, kd2Var2, 48);
            int iHashCode19 = Long.hashCode(t23.p(kd2Var2));
            oq9 oq9VarY19 = kd2Var2.y();
            el8 el8VarA19 = rja.A(kd2Var2, el8VarD7);
            kd2Var2.e0();
            if (kd2Var2.C()) {
                kd2Var2.k(kw3Var);
            } else {
                kd2Var2.n0();
            }
            ep.P(kd2Var2, o4bVarA8, q62Var4);
            ep.P(kd2Var2, oq9VarY19, q62Var3);
            z8.v(iHashCode19, kd2Var2, q62Var2, kd2Var2);
            ep.P(kd2Var2, el8VarA19, q62Var);
            if (userInfo.getVip() != null) {
                IntRange intRange2 = new IntRange(6, 10, 1);
                vip = userInfo.getVip();
                if (vip != null) {
                    numValueOf6 = Integer.valueOf(vip.getVipGrade());
                } else {
                    numValueOf6 = null;
                }
                if (numValueOf6 != null) {
                    idFrame = userInfo.getIdFrame();
                    if (idFrame != null) {
                    }
                    kd2Var2.a0(-1897376560);
                    Locale locale3 = Locale.US;
                    String string3 = ((BaseMvpFragment) this).mContext.getString(R.string.me_user_id);
                    string3.getClass();
                    String str9 = String.format(locale3, string3, Arrays.copyOf(new Object[]{Long.valueOf(userInfo.erbanNo)}, 1));
                    if (themeConfigJsonBean != null) {
                        numValueOf = 4289310904L;
                    } else {
                        numValueOf = 4289310904L;
                    }
                    kd2 kd2Var14 = kd2Var2;
                    mineCenterFragment = this;
                    c6d.a(str9, (el8) null, n10.b(numValueOf.intValue()), (rk0) null, n43.B(kd2Var2, 16), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927), kd2Var14, 0, 0, 131050);
                    kd2Var2 = kd2Var14;
                    kd2Var2.s();
                } else {
                    idFrame = userInfo.getIdFrame();
                    if (idFrame != null) {
                    }
                    kd2Var2.a0(-1897376560);
                    Locale locale4 = Locale.US;
                    String string4 = ((BaseMvpFragment) this).mContext.getString(R.string.me_user_id);
                    string4.getClass();
                    String str10 = String.format(locale4, string4, Arrays.copyOf(new Object[]{Long.valueOf(userInfo.erbanNo)}, 1));
                    if (themeConfigJsonBean != null) {
                        numValueOf = 4289310904L;
                    } else {
                        numValueOf = 4289310904L;
                    }
                    kd2 kd2Var15 = kd2Var2;
                    mineCenterFragment = this;
                    c6d.a(str10, (el8) null, n10.b(numValueOf.intValue()), (rk0) null, n43.B(kd2Var2, 16), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927), kd2Var15, 0, 0, 131050);
                    kd2Var2 = kd2Var15;
                    kd2Var2.s();
                }
            } else {
                idFrame = userInfo.getIdFrame();
                if (idFrame != null) {
                }
                kd2Var2.a0(-1897376560);
                Locale locale5 = Locale.US;
                String string5 = ((BaseMvpFragment) this).mContext.getString(R.string.me_user_id);
                string5.getClass();
                String str11 = String.format(locale5, string5, Arrays.copyOf(new Object[]{Long.valueOf(userInfo.erbanNo)}, 1));
                if (themeConfigJsonBean != null) {
                    numValueOf = 4289310904L;
                } else {
                    numValueOf = 4289310904L;
                }
                kd2 kd2Var16 = kd2Var2;
                mineCenterFragment = this;
                c6d.a(str11, (el8) null, n10.b(numValueOf.intValue()), (rk0) null, n43.B(kd2Var2, 16), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927), kd2Var16, 0, 0, 131050);
                kd2Var2 = kd2Var16;
                kd2Var2.s();
            }
            d84 d84Var11 = fp.b;
            float f6 = (((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 7) / 375.0f;
            d84 d84Var12 = te2.h;
            el8 el8VarL4 = bzb.l(n10.d0(el8Var2, ((ee3) kd2Var2.j(d84Var12)).n0(f6), 0.0f, 0.0f, 0.0f, 14), ((ee3) kd2Var2.j(d84Var12)).n0((((Context) kd2Var2.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 19) / 375.0f));
            zH3 = kd2Var2.h(mineCenterFragment) | kd2Var2.h(userInfo);
            Object objO13 = kd2Var2.O();
            obj4 = objO13;
            if (zH3) {
                final int i8 = 1;
                Function0 function9 = new Function0(mineCenterFragment) { // from class: vi8
                    public final /* synthetic */ MineCenterFragment b;

                    {
                        this.b = mineCenterFragment;
                    }

                    public final Object invoke() {
                        int i9 = i8;
                        UserInfo userInfo3 = userInfo;
                        MineCenterFragment mineCenterFragment2 = this.b;
                        switch (i9) {
                            case 0:
                                return MineCenterFragment.X6(mineCenterFragment2, userInfo3);
                            case 1:
                                return MineCenterFragment.Y6(mineCenterFragment2, userInfo3);
                            default:
                                return MineCenterFragment.a7(mineCenterFragment2, userInfo3);
                        }
                    }
                };
                kd2Var2.k0(function9);
                obj4 = function9;
            } else {
                final int i9 = 1;
                Function0 function10 = new Function0(mineCenterFragment) { // from class: vi8
                    public final /* synthetic */ MineCenterFragment b;

                    {
                        this.b = mineCenterFragment;
                    }

                    public final Object invoke() {
                        int i10 = i9;
                        UserInfo userInfo3 = userInfo;
                        MineCenterFragment mineCenterFragment2 = this.b;
                        switch (i10) {
                            case 0:
                                return MineCenterFragment.X6(mineCenterFragment2, userInfo3);
                            case 1:
                                return MineCenterFragment.Y6(mineCenterFragment2, userInfo3);
                            default:
                                return MineCenterFragment.a7(mineCenterFragment2, userInfo3);
                        }
                    }
                };
                kd2Var2.k0(function10);
                obj4 = function10;
            }
            kd2Var3 = kd2Var2;
            n10.f(n10.e0(R.mipmap.ic_id_copy, kd2Var2, 0), (String) null, ml2.m(el8VarL4, false, (String) null, (Function0) obj4, 15), (wl) null, (lm2) null, 0.0f, (m52) null, kd2Var3, 56, 120);
            kd2Var3.r();
            el8 el8VarD8 = n10.d0(el8Var2, 0.0f, ((ee3) kd2Var3.j(d84Var12)).n0((((Context) kd2Var3.j(d84Var11)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 13);
            o4b o4bVarA9 = n4b.a(t30Var, n11Var, kd2Var3, 48);
            int iHashCode20 = Long.hashCode(t23.p(kd2Var3));
            oq9 oq9VarY20 = kd2Var3.y();
            el8 el8VarA20 = rja.A(kd2Var3, el8VarD8);
            if (gs7.B(uc2.r0, kd2Var3)) {
                kd2Var3.k(kw3Var);
            } else {
                kd2Var3.n0();
            }
            ep.P(kd2Var3, o4bVarA9, q62Var4);
            ep.P(kd2Var3, oq9VarY20, q62Var3);
            z8.v(iHashCode20, kd2Var3, q62Var2, kd2Var3);
            ep.P(kd2Var3, el8VarA20, q62Var);
            zH4 = kd2Var3.h(mineCenterFragment);
            Object objO14 = kd2Var3.O();
            if (zH4) {
                z2 = false;
                xi8 xi8Var3 = new xi8(mineCenterFragment, false ? 1 : 0);
                kd2Var3.k0(xi8Var3);
                obj5 = xi8Var3;
            } else {
                z2 = false;
                xi8 xi8Var4 = new xi8(mineCenterFragment, false ? 1 : 0);
                kd2Var3.k0(xi8Var4);
                obj5 = xi8Var4;
            }
            el8 el8VarM5 = ml2.m(el8Var2, z2, (String) null, (Function0) obj5, 15);
            o4b o4bVarA10 = n4b.a(t30Var, n11Var, kd2Var3, 48);
            int iHashCode110 = Long.hashCode(t23.p(kd2Var3));
            oq9 oq9VarY110 = kd2Var3.y();
            el8 el8VarA110 = rja.A(kd2Var3, el8VarM5);
            kd2Var3.e0();
            if (kd2Var3.C()) {
                kd2Var3.k(kw3Var);
            } else {
                kd2Var3.n0();
            }
            ep.P(kd2Var3, o4bVarA10, q62Var4);
            ep.P(kd2Var3, oq9VarY110, q62Var3);
            z8.v(iHashCode110, kd2Var3, q62Var2, kd2Var3);
            ep.P(kd2Var3, el8VarA110, q62Var);
            el8 el8VarD9 = n10.d0(el8Var2, 0.0f, 0.0f, 0.0f, ((ee3) kd2Var3.j(d84Var12)).n0(((Context) kd2Var3.j(d84Var11)).getResources().getDisplayMetrics().widthPixels / 375.0f), 7);
            String strH3 = rja.H(kd2Var3, R.string.attention);
            if (themeConfigJsonBean != null) {
                iIntValue = -5656392;
            } else {
                iIntValue = -5656392;
            }
            c6d.a(strH3, el8VarD9, n10.b(iIntValue), (rk0) null, n43.B(kd2Var3, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927), kd2Var3, 0, 24576, 114664);
            el8 el8VarD10 = n10.d0(el8Var2, ((ee3) kd2Var3.j(te2.h)).n0((((Context) kd2Var3.j(fp.b)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
            userInfo2 = userInfo;
            String strValueOf3 = String.valueOf(userInfo2.followNum);
            if (themeConfigJsonBean != null) {
                iIntValue2 = -16777216;
            } else {
                iIntValue2 = -16777216;
            }
            c6d.a(strValueOf3, el8VarD10, n10.b(iIntValue2), (rk0) null, n43.B(kd2Var3, 16), (c95) null, g95.g, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927), kd2Var3, 1572864, 24576, 114600);
            kd2Var3.r();
            zH5 = kd2Var3.h(mineCenterFragment);
            Object objO15 = kd2Var3.O();
            obj6 = objO15;
            if (zH5) {
                xi8 xi8Var5 = new xi8(mineCenterFragment, 1);
                kd2Var3.k0(xi8Var5);
                obj6 = xi8Var5;
            } else {
                xi8 xi8Var6 = new xi8(mineCenterFragment, 1);
                kd2Var3.k0(xi8Var6);
                obj6 = xi8Var6;
            }
            el8 el8VarM6 = ml2.m(el8Var2, false, (String) null, (Function0) obj6, 15);
            o4b o4bVarA11 = n4b.a(t30Var, n11Var, kd2Var3, 48);
            int iHashCode111 = Long.hashCode(t23.p(kd2Var3));
            oq9 oq9VarY111 = kd2Var3.y();
            el8 el8VarA111 = rja.A(kd2Var3, el8VarM6);
            if (gs7.B(uc2.r0, kd2Var3)) {
                kd2Var3.k(kw3Var);
            } else {
                kd2Var3.n0();
            }
            ep.P(kd2Var3, o4bVarA11, q62Var4);
            ep.P(kd2Var3, oq9VarY111, q62Var3);
            z8.v(iHashCode111, kd2Var3, q62Var2, kd2Var3);
            ep.P(kd2Var3, el8VarA111, q62Var);
            d84 d84Var13 = fp.b;
            float f7 = (((Context) kd2Var3.j(d84Var13)).getResources().getDisplayMetrics().widthPixels * 24) / 375.0f;
            d84 d84Var14 = te2.h;
            el8 el8VarD11 = n10.d0(el8Var2, ((ee3) kd2Var3.j(d84Var14)).n0(f7), 0.0f, 0.0f, ((ee3) kd2Var3.j(d84Var14)).n0(((Context) kd2Var3.j(d84Var13)).getResources().getDisplayMetrics().widthPixels / 375.0f), 6);
            String strH4 = rja.H(kd2Var3, R.string.fan);
            if (themeConfigJsonBean != null) {
                iIntValue3 = -5656392;
            } else {
                iIntValue3 = -5656392;
            }
            c6d.a(strH4, el8VarD11, n10.b(iIntValue3), (rk0) null, n43.B(kd2Var3, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927), kd2Var3, 0, 24576, 114664);
            el8 el8VarD12 = n10.d0(el8Var2, ((ee3) kd2Var3.j(te2.h)).n0((((Context) kd2Var3.j(fp.b)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
            String strValueOf4 = String.valueOf(userInfo2.fansNum);
            if (themeConfigJsonBean != null) {
                iIntValue4 = -16777216;
            } else {
                iIntValue4 = -16777216;
            }
            c6d.a(strValueOf4, el8VarD12, n10.b(iIntValue4), (rk0) null, n43.B(kd2Var3, 16), (c95) null, g95.g, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, new c7d(0L, 0L, (g95) null, 0L, 0L, (lpb) null, 0, 0L, new mx9(false), (ri7) null, 16252927), kd2Var3, 1572864, 24576, 114600);
            kd2Var4 = kd2Var3;
            kd2Var4.r();
            kd2Var4.r();
            d84Var = fp.b;
            float f8 = (((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f;
            d84Var2 = te2.h;
            el8 el8VarD13 = n10.d0(el8Var2, 0.0f, ((ee3) kd2Var4.j(d84Var2)).n0(f8), 0.0f, 0.0f, 13);
            o4b o4bVarA12 = n4b.a(new v30(((ee3) kd2Var4.j(d84Var2)).n0((((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), new kn(25)), n11Var2, kd2Var4, 0);
            int iHashCode112 = Long.hashCode(t23.p(kd2Var4));
            oq9 oq9VarY112 = kd2Var4.y();
            el8 el8VarA112 = rja.A(kd2Var4, el8VarD13);
            if (gs7.B(uc2.r0, kd2Var4)) {
                kd2Var4.k(kw3Var);
            } else {
                kd2Var4.n0();
            }
            ep.P(kd2Var4, o4bVarA12, q62Var4);
            ep.P(kd2Var4, oq9VarY112, q62Var3);
            z8.v(iHashCode112, kd2Var4, q62Var2, kd2Var4);
            ep.P(kd2Var4, el8VarA112, q62Var);
            zIsEmpty = TextUtils.isEmpty(userInfo2.videoRoomExperLevelPic);
            wy4Var = km2.c;
            if (zIsEmpty) {
                kd2Var4.a0(1095626964);
                and.b(userInfo2.videoRoomExperLevelPic, (String) null, bzb.g(el8Var2, ((ee3) kd2Var4.j(d84Var2)).n0((((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f)), wy4Var, (r52) null, kd2Var4, 1572912, 1976);
                kd2Var4 = kd2Var4;
                kd2Var4.s();
            } else {
                kd2Var4.a0(1095999925);
                kd2Var4.s();
            }
            if (TextUtils.isEmpty(userInfo2.experLevelPic)) {
                kd2Var4.a0(1096128637);
                kd2 kd2Var17 = kd2Var4;
                and.b(userInfo2.experLevelPic, (String) null, bzb.g(el8Var2, ((ee3) kd2Var4.j(d84Var2)).n0((((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f)), wy4Var, (r52) null, kd2Var17, 1572912, 1976);
                kd2Var4 = kd2Var17;
                kd2Var4.s();
            } else {
                kd2Var4.a0(1096492949);
                kd2Var4.s();
            }
            if (TextUtils.isEmpty(userInfo2.charmLevelPic)) {
                kd2Var4.a0(1096621661);
                kd2 kd2Var18 = kd2Var4;
                and.b(userInfo2.charmLevelPic, (String) null, bzb.g(el8Var2, ((ee3) kd2Var4.j(d84Var2)).n0((((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f)), wy4Var, (r52) null, kd2Var18, 1572912, 1976);
                kd2Var4 = kd2Var18;
                kd2Var4.s();
            } else {
                kd2Var4.a0(1096985973);
                kd2Var4.s();
            }
            if (TextUtils.isEmpty(userInfo2.getGrowthLevelPic())) {
                kd2Var4.a0(1097115708);
                kd2 kd2Var19 = kd2Var4;
                and.b(userInfo2.getGrowthLevelPic(), (String) null, bzb.g(el8Var2, ((ee3) kd2Var4.j(d84Var2)).n0((((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 18) / 375.0f)), wy4Var, (r52) null, kd2Var19, 1572912, 1976);
                kd2Var4 = kd2Var19;
                kd2Var4.s();
            } else {
                kd2Var4.a0(1097480981);
                kd2Var4.s();
            }
            kd2Var4.r();
            kd2Var4.r();
            kd2Var4.r();
            el8 el8VarF10 = yo2.f((ee3) kd2Var4.j(d84Var2), (((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 22) / 375.0f, bzb.l(wa1Var4.a(el8Var2, kd6.h), ((ee3) kd2Var4.j(d84Var2)).n0((((Context) kd2Var4.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 57) / 375.0f)), kd2Var4);
            zH6 = kd2Var4.h(mineCenterFragment) | kd2Var4.h(userInfo2);
            objO2 = kd2Var4.O();
            if (zH6) {
                obj7 = objO2;
                final int i10 = 2;
                Function0 function11 = new Function0(mineCenterFragment) { // from class: vi8
                    public final /* synthetic */ MineCenterFragment b;

                    {
                        this.b = mineCenterFragment;
                    }

                    public final Object invoke() {
                        int i11 = i10;
                        UserInfo userInfo3 = userInfo2;
                        MineCenterFragment mineCenterFragment2 = this.b;
                        switch (i11) {
                            case 0:
                                return MineCenterFragment.X6(mineCenterFragment2, userInfo3);
                            case 1:
                                return MineCenterFragment.Y6(mineCenterFragment2, userInfo3);
                            default:
                                return MineCenterFragment.a7(mineCenterFragment2, userInfo3);
                        }
                    }
                };
                kd2Var4.k0(function11);
                obj7 = function11;
            } else {
                obj7 = objO2;
                final int i11 = 2;
                Function0 function12 = new Function0(mineCenterFragment) { // from class: vi8
                    public final /* synthetic */ MineCenterFragment b;

                    {
                        this.b = mineCenterFragment;
                    }

                    public final Object invoke() {
                        int i12 = i11;
                        UserInfo userInfo3 = userInfo2;
                        MineCenterFragment mineCenterFragment2 = this.b;
                        switch (i12) {
                            case 0:
                                return MineCenterFragment.X6(mineCenterFragment2, userInfo3);
                            case 1:
                                return MineCenterFragment.Y6(mineCenterFragment2, userInfo3);
                            default:
                                return MineCenterFragment.a7(mineCenterFragment2, userInfo3);
                        }
                    }
                };
                kd2Var4.k0(function12);
                obj7 = function12;
            }
            obj7 = objO2;
            kd2 kd2Var110 = kd2Var4;
            n10.f(n10.e0(R.mipmap.ic_user_home_arrow_right, kd2Var4, 0), (String) null, ml2.m(el8VarF10, false, (String) null, (Function0) obj7, 15), (wl) null, (lm2) null, 0.0f, (m52) null, kd2Var110, 56, 120);
            kd2Var5 = kd2Var110;
            kd2Var5.r();
            kd2Var5.r();
            kd2Var5.r();
        }
        wga wgaVarT2 = kd2Var5.t();
        if (wgaVarT2 != null) {
            final int i12 = 0;
            final UserInfo userInfo3 = userInfo2;
            wgaVarT2.e(new Function2(mineCenterFragment) { // from class: ui8
                public final /* synthetic */ MineCenterFragment b;

                {
                    this.b = mineCenterFragment;
                }

                public final Object invoke(Object obj10, Object obj11) {
                    int i13 = i12;
                    int i14 = i;
                    switch (i13) {
                        case 0:
                            ((Integer) obj11).getClass();
                            this.b.W6(userInfo3, themeConfigJsonBean, str, str2, (kd2) obj10, hda.X(i14 | 1));
                            break;
                        default:
                            ((Integer) obj11).getClass();
                            this.b.W6(userInfo3, themeConfigJsonBean, str, str2, (kd2) obj10, hda.X(i14 | 1));
                            break;
                    }
                    return Unit.a;
                }
            });
        }
    }

    public final void b7(List list, p40 p40Var, float f, kd2 kd2Var, int i) {
        el8 el8Var;
        int i2;
        char c;
        MineCenterFragment mineCenterFragment = this;
        q62 q62Var = e08.g;
        q62 q62Var2 = e08.j;
        q62 q62Var3 = e08.h;
        q62 q62Var4 = e08.i;
        o11 o11Var = kd6.g;
        list.getClass();
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1685635856);
        int i3 = i | (um5Var.f(list) ? 4 : 2) | (um5Var.h(p40Var) ? 32 : 16) | (um5Var.c(f) ? 256 : 128) | (um5Var.h(mineCenterFragment) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL);
        int i4 = 4;
        if (um5Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            d84 d84Var = fp.b;
            float f2 = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f;
            d84 d84Var2 = te2.h;
            float fN0 = ((ee3) um5Var.j(d84Var2)).n0(f2);
            el8 el8Var2 = bl8.a;
            el8 el8VarD0 = n10.d0(t52.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.p(bzb.e(n10.b0(el8Var2, fN0, 0.0f, 2), 1.0f), 3), k52.c(f, k52.c)), 0.0f, 0.0f, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 5) / 375.0f), 7);
            k62 k62VarA = i62.a(y00.c, kd6.o, um5Var, 0);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarD0);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z = um5Var.S;
            kw3 kw3Var = d67.T;
            if (z) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, q62Var4);
            ep.P(um5Var, oq9VarL, q62Var3);
            z8.v(iHashCode, um5Var, q62Var2, um5Var);
            ep.P(um5Var, el8VarA, q62Var);
            um5Var.a0(2099957826);
            int size = (list.size() / 4) + (list.size() % 4 > 0 ? 1 : 0);
            int i5 = 0;
            while (i5 < size) {
                el8 el8VarE = bzb.e(el8Var2, 1.0f);
                o4b o4bVarA = n4b.a(y00.a, kd6.l, um5Var, 0);
                int i6 = size;
                int iHashCode2 = Long.hashCode(um5Var.T);
                oq9 oq9VarL2 = um5Var.l();
                el8 el8VarA2 = rja.A(um5Var, el8VarE);
                uc2.r0.getClass();
                um5Var.e0();
                if (um5Var.S) {
                    um5Var.k(kw3Var);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, o4bVarA, q62Var4);
                ep.P(um5Var, oq9VarL2, q62Var3);
                z8.v(iHashCode2, um5Var, q62Var2, um5Var);
                ep.P(um5Var, el8VarA2, q62Var);
                um5Var.a0(724024782);
                int i7 = i4;
                int i8 = 0;
                while (i8 < i7) {
                    int i9 = (i5 * 4) + i8;
                    if (i9 < list.size()) {
                        um5Var.a0(-1366993627);
                        el8 el8VarA3 = p4b.a(el8Var2, 1.0f);
                        p68 p68VarC = ka1.c(o11Var, false);
                        int iHashCode3 = Long.hashCode(um5Var.T);
                        oq9 oq9VarL3 = um5Var.l();
                        el8 el8VarA4 = rja.A(um5Var, el8VarA3);
                        uc2.r0.getClass();
                        um5Var.e0();
                        el8 el8Var3 = el8Var2;
                        if (um5Var.S) {
                            um5Var.k(kw3Var);
                        } else {
                            um5Var.n0();
                        }
                        ep.P(um5Var, p68VarC, q62Var4);
                        ep.P(um5Var, oq9VarL3, q62Var3);
                        z8.v(iHashCode3, um5Var, q62Var2, um5Var);
                        ep.P(um5Var, el8VarA4, q62Var);
                        int resDrawable = ((MeInfo) list.get(i9)).getResDrawable();
                        int titleId = ((MeInfo) list.get(i9)).getTitleId();
                        Integer num = (Integer) p40Var.get(Integer.valueOf(((MeInfo) list.get(i9)).getItemType()));
                        int iIntValue = num != null ? num.intValue() : 0;
                        boolean zH = um5Var.h(mineCenterFragment) | ((i3 & 14) == 4) | um5Var.d(i9);
                        Object objO = um5Var.O();
                        if (zH || objO == id2.a) {
                            c = 2;
                            objO = new ah4(mineCenterFragment, list, i9, 2);
                            um5Var.k0(objO);
                        } else {
                            c = 2;
                        }
                        el8Var = el8Var3;
                        i2 = 4;
                        mineCenterFragment.c7(resDrawable, titleId, iIntValue, (Function0) objO, um5Var, (i3 << 3) & 57344);
                        um5Var.p(true);
                        um5Var.p(false);
                    } else {
                        el8Var = el8Var2;
                        i2 = 4;
                        um5Var.a0(-1366243613);
                        el8 el8VarA5 = p4b.a(el8Var, 1.0f);
                        p68 p68VarC2 = ka1.c(o11Var, false);
                        int iHashCode4 = Long.hashCode(um5Var.T);
                        oq9 oq9VarL4 = um5Var.l();
                        el8 el8VarA6 = rja.A(um5Var, el8VarA5);
                        uc2.r0.getClass();
                        um5Var.e0();
                        if (um5Var.S) {
                            um5Var.k(kw3Var);
                        } else {
                            um5Var.n0();
                        }
                        ep.P(um5Var, p68VarC2, q62Var4);
                        ep.P(um5Var, oq9VarL4, q62Var3);
                        z8.v(iHashCode4, um5Var, q62Var2, um5Var);
                        ep.P(um5Var, el8VarA6, q62Var);
                        um5Var.p(true);
                        um5Var.p(false);
                    }
                    i8++;
                    el8Var2 = el8Var;
                    i7 = i2;
                    i5 = i5;
                    mineCenterFragment = this;
                }
                um5Var.p(false);
                um5Var.p(true);
                i5++;
                size = i6;
                i4 = i7;
                mineCenterFragment = this;
            }
            um5Var.p(false);
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new yi8(this, list, p40Var, f, i, 1);
        }
    }

    public final void c7(final int i, final int i2, final int i3, final Function0 function0, kd2 kd2Var, final int i4) {
        int i5;
        function0.getClass();
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1831579651);
        if ((i4 & 6) == 0) {
            i5 = (um5Var.d(i) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= um5Var.d(i2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= um5Var.d(i3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= um5Var.h(function0) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL;
        }
        if (um5Var.R(i5 & 1, (i5 & 1171) != 1170)) {
            bl8 bl8Var = bl8.a;
            el8 el8VarP = bzb.p(bl8Var, 3);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 14) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarD0 = n10.d0(el8VarP, 0.0f, ((ee3) um5Var.j(d84Var2)).n0(f), 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 9) / 375.0f), 5);
            boolean z = (i5 & 7168) == 2048;
            Object objO = um5Var.O();
            int i6 = 12;
            if (z || objO == id2.a) {
                objO = new xy7(i6, function0);
                um5Var.k0(objO);
            }
            el8 el8VarM = ml2.m(el8VarD0, false, (String) null, (Function0) objO, 15);
            k62 k62VarA = i62.a(y00.c, kd6.p, um5Var, 48);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarM);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z2 = um5Var.S;
            kw3 kw3Var = d67.T;
            if (z2) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            q62 q62Var = e08.i;
            ep.P(um5Var, k62VarA, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf, q62Var3);
            ep.N(um5Var);
            q62 q62Var4 = e08.g;
            ep.P(um5Var, el8VarA, q62Var4);
            int i7 = i5;
            p68 p68VarC = ka1.c(kd6.c, false);
            int iHashCode2 = Long.hashCode(um5Var.T);
            oq9 oq9VarL2 = um5Var.l();
            el8 el8VarA2 = rja.A(um5Var, bl8Var);
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC, q62Var);
            ep.P(um5Var, oq9VarL2, q62Var2);
            z8.v(iHashCode2, um5Var, q62Var3, um5Var);
            ep.P(um5Var, el8VarA2, q62Var4);
            if (i3 > 0) {
                um5Var.a0(335277465);
                ka1.a(n10.s(wa1.a.a(bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f)), kd6.e), n10.d(4294597490L), i4b.a), um5Var, 0);
                um5Var.p(false);
            } else {
                um5Var.a0(335648411);
                um5Var.p(false);
            }
            n10.f(n10.e0(i, um5Var, i7 & 14), (String) null, bzb.l(bl8Var, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 36) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
            um5Var.p(true);
            c6d.a(rja.H(um5Var, i2), wt6.g(n10.b0(n10.d0(bl8Var, 0.0f, ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 10) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var.j(d84Var2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, 2)), n10.d(4281545523L), (rk0) null, n43.B(um5Var, 12), (c95) null, g95.e, 0L, (n3d) null, new h2d(3), 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 261032);
            um5Var = um5Var;
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new Function2() { // from class: zi8
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.a.c7(i, i2, i3, function0, (kd2) obj, hda.X(i4 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public final void d7(List list, p40 p40Var, float f, kd2 kd2Var, int i) {
        list.getClass();
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-166689999);
        int i2 = i | (um5Var.f(list) ? 4 : 2) | (um5Var.h(p40Var) ? 32 : 16) | (um5Var.c(f) ? 256 : 128) | (um5Var.h(this) ? 2048 : AudioRoutingController.DEVICE_OUT_AUX_DIGITAL);
        if (um5Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            d84 d84Var = fp.b;
            float f2 = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f;
            d84 d84Var2 = te2.h;
            el8 el8VarD = t52.d((ee3) um5Var.j(d84Var2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 12) / 375.0f, bzb.e(n10.b0(bl8.a, ((ee3) um5Var.j(d84Var2)).n0(f2), 0.0f, 2), 1.0f), k52.c(f, k52.c));
            k62 k62VarA = i62.a(y00.c, kd6.o, um5Var, 0);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarD);
            uc2.r0.getClass();
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(d67.T);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, k62VarA, e08.i);
            ep.P(um5Var, oq9VarL, e08.h);
            ep.P(um5Var, Integer.valueOf(iHashCode), e08.j);
            ep.N(um5Var);
            ep.P(um5Var, el8VarA, e08.g);
            um5Var.a0(527035456);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MeInfo meInfo = (MeInfo) it.next();
                Integer num = (Integer) p40Var.get(Integer.valueOf(meInfo.getItemType()));
                int iIntValue = num != null ? num.intValue() : 0;
                boolean zH = um5Var.h(this) | um5Var.h(meInfo);
                Object objO = um5Var.O();
                if (zH || objO == id2.a) {
                    objO = new u16(25, this, meInfo);
                    um5Var.k0(objO);
                }
                e7(meInfo, iIntValue, (Function0) objO, um5Var, i2 & 7168);
            }
            um5Var.p(false);
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new yi8(this, list, p40Var, f, i, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x051a  */
    /* JADX WARN: Code duplicated, block: B:70:0x051c  */
    public final void e7(MeInfo meInfo, int i, Function0 function0, kd2 kd2Var, int i2) {
        int i3;
        boolean z;
        int i4;
        q9a q9aVar;
        String strL;
        int i5 = i;
        o11 o11Var = kd6.g;
        function0.getClass();
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(-1350617104);
        int i6 = i2 | (um5Var.h(meInfo) ? 4 : 2) | (um5Var.d(i5) ? 32 : 16) | (um5Var.h(function0) ? 256 : 128);
        if (um5Var.R(i6 & 1, (i6 & 147) != 146)) {
            el8 el8Var = bl8.a;
            el8 el8VarE = bzb.e(el8Var, 1.0f);
            d84 d84Var = fp.b;
            float f = (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 60) / 375.0f;
            q9a q9aVar2 = te2.h;
            el8 el8VarG = bzb.g(el8VarE, ((ee3) um5Var.j(q9aVar2)).n0(f));
            boolean z2 = (i6 & 896) == 256;
            Object objO = um5Var.O();
            int i7 = 13;
            if (z2 || objO == id2.a) {
                objO = new xy7(i7, function0);
                um5Var.k0(objO);
            }
            el8 el8VarM = ml2.m(el8VarG, false, (String) null, (Function0) objO, 15);
            o4b o4bVarA = n4b.a(y00.a, kd6.m, um5Var, 48);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarM);
            uc2.r0.getClass();
            um5Var.e0();
            boolean z3 = um5Var.S;
            kw3 kw3Var = d67.T;
            if (z3) {
                um5Var.k(kw3Var);
            } else {
                um5Var.n0();
            }
            q62 q62Var = e08.i;
            ep.P(um5Var, o4bVarA, q62Var);
            q62 q62Var2 = e08.h;
            ep.P(um5Var, oq9VarL, q62Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            q62 q62Var3 = e08.j;
            ep.P(um5Var, numValueOf, q62Var3);
            ep.N(um5Var);
            q62 q62Var4 = e08.g;
            ep.P(um5Var, el8VarA, q62Var4);
            n10.f(n10.e0(meInfo.getResDrawable(), um5Var, 0), (String) null, bzb.l(n10.d0(el8Var, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 11) / 375.0f), 0.0f, 0.0f, 0.0f, 14), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 34) / 375.0f)), (wl) null, (lm2) null, 0.0f, (m52) null, um5Var, 56, 120);
            el8 el8Var2 = el8Var;
            c6d.a(rja.H(um5Var, meInfo.getTitleId()), z8.d(1.0f, true, n10.d0(el8Var, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 13) / 375.0f), 0.0f, 0.0f, 0.0f, 14)), n10.d(4282006074L), (rk0) null, n43.B(um5Var, 14), (c95) null, g95.e, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 1573248, 0, 262056);
            um5Var = um5Var;
            boolean z4 = meInfo.isNew;
            wa1 wa1Var = wa1.a;
            if (z4) {
                um5Var.a0(-1259808676);
                el8 el8VarB0 = n10.b0(t52.d((ee3) um5Var.j(q9aVar2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 9) / 375.0f, bzb.o(bzb.g(n10.d0(el8Var2, 0.0f, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 11), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f)), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 2), n10.d(4294926948L)), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 2);
                p68 p68VarC = ka1.c(o11Var, false);
                int iHashCode2 = Long.hashCode(um5Var.T);
                oq9 oq9VarL2 = um5Var.l();
                el8 el8VarA2 = rja.A(um5Var, el8VarB0);
                um5Var.e0();
                if (um5Var.S) {
                    um5Var.k(kw3Var);
                } else {
                    um5Var.n0();
                }
                ep.P(um5Var, p68VarC, q62Var);
                ep.P(um5Var, oq9VarL2, q62Var2);
                z8.v(iHashCode2, um5Var, q62Var3, um5Var);
                ep.P(um5Var, el8VarA2, q62Var4);
                el8 el8VarA3 = wa1Var.a(el8Var2, o11Var);
                i4 = 12;
                el8Var2 = el8Var2;
                i3 = 4;
                c6d.a(rja.H(um5Var, R.string.tip_new), el8VarA3, k52.c, (rk0) null, n43.B(um5Var, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
                um5Var = um5Var;
                um5Var.p(true);
                um5Var.p(false);
                z = false;
                i5 = i;
            } else {
                i3 = 4;
                if (i > 0) {
                    um5Var.a0(-1259097195);
                    el8 el8VarB1 = n10.b0(t52.d((ee3) um5Var.j(q9aVar2), (((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 9) / 375.0f, bzb.o(bzb.g(n10.d0(el8Var2, 0.0f, 0.0f, ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 2) / 375.0f), 0.0f, 11), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f)), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 16) / 375.0f), 0.0f, 2), n10.d(4294926948L)), ((ee3) um5Var.j(q9aVar2)).n0((((Context) um5Var.j(d84Var)).getResources().getDisplayMetrics().widthPixels * 4) / 375.0f), 0.0f, 2);
                    p68 p68VarC2 = ka1.c(o11Var, false);
                    int iHashCode3 = Long.hashCode(um5Var.T);
                    oq9 oq9VarL3 = um5Var.l();
                    el8 el8VarA4 = rja.A(um5Var, el8VarB1);
                    um5Var.e0();
                    if (um5Var.S) {
                        um5Var.k(kw3Var);
                    } else {
                        um5Var.n0();
                    }
                    ep.P(um5Var, p68VarC2, q62Var);
                    ep.P(um5Var, oq9VarL3, q62Var2);
                    z8.v(iHashCode3, um5Var, q62Var3, um5Var);
                    ep.P(um5Var, el8VarA4, q62Var4);
                    el8 el8VarA5 = wa1Var.a(el8Var2, o11Var);
                    i5 = i;
                    i4 = 12;
                    el8Var2 = el8Var2;
                    c6d.a(i5 > 99 ? "99+" : String.valueOf(i5), el8VarA5, k52.c, (rk0) null, n43.B(um5Var, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 0, 0, (c7d) null, um5Var, 384, 0, 262120);
                    um5Var = um5Var;
                    um5Var.p(true);
                    z = false;
                    um5Var.p(false);
                } else {
                    z = false;
                    i4 = 12;
                    i5 = i;
                    um5Var.a0(-1258419690);
                    um5Var.p(false);
                }
            }
            if (meInfo.getItemType() == 3) {
                um5Var.a0(-456231301);
                UserInfo userInfo = meInfo.getUserInfo();
                if (userInfo == null) {
                    um5Var.a0(-1258268442);
                    um5Var.p(z);
                    q9aVar = q9aVar2;
                } else {
                    um5Var.a0(-1258268441);
                    el8 el8VarD0 = n10.d0(el8Var2, 0.0f, 0.0f, ((ee3) um5Var.j(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x04f6: INVOKE (r5v32 'el8VarD0' el8) = 
                          (r40v2 'el8Var2' el8)
                          (0.0f float)
                          (0.0f float)
                          (wrap float:0x04e8: INVOKE 
                          (wrap ee3:0x04e6: CHECK_CAST (ee3) (wrap java.lang.Object:0x04e2: INVOKE (r12v7 'um5Var' um5), (r3v5 q9a) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:1251)))
                          (wrap float:0x04de: ARITH (wrap int:0x04db: ARITH (wrap int:0x04d7: IGET 
                          (wrap android.util.DisplayMetrics:0x04d3: INVOKE 
                          (wrap android.content.res.Resources:0x04cf: INVOKE 
                          (wrap android.content.Context:0x04cd: CHECK_CAST (android.content.Context) (wrap java.lang.Object:0x04c9: INVOKE (r12v7 'um5Var' um5), (r13v0 'd84Var' d84) VIRTUAL call: um5.j(q9a):java.lang.Object A[WRAPPED] (LINE:1226)))
                         VIRTUAL call: android.content.Context.getResources():android.content.res.Resources A[WRAPPED] (LINE:1232))
                         VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[WRAPPED] (LINE:1236))
                         A[WRAPPED] (LINE:1240) android.util.DisplayMetrics.widthPixels int) * (2 int) A[WRAPPED] (LINE:1244)) / (375.0f float) A[WRAPPED] (LINE:1247))
                         INTERFACE call: ee3.n0(float):float A[WRAPPED] (LINE:1257))
                          (0.0f float)
                          (11 int)
                         STATIC call: n10.d0(el8, float, float, float, float, int):el8 A[DECLARE_VAR] (LINE:1271) in method: com.wooya.mobile.ui.me.center.fragment.MineCenterFragment.e7(com.tongdaxing.xchat_core.user.bean.user.MeInfo, int, kotlin.jvm.functions.Function0, kd2, int):void, file: /data/user/0/ahmad.com.Professor/cache/decompile_work/1797266792150/_staging/jadx_dex_extract_0/classes5.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3$jadx-core-codegen-ClassGen(ClassGen.java:299)
                        	at jadx.core.codegen.ClassGen$$ExternalSyntheticLambda2.accept(D8$$SyntheticClass:0)
                        	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                        	at java.util.stream.SortedOps$RefSortingSink$$ExternalSyntheticLambda0.accept(D8$$SyntheticClass:0)
                        	at java.util.ArrayList.forEach(ArrayList.java:1621)
                        	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.util.stream.Sink$ChainedReference.end(Sink.java:263)
                        	at java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:301)
                        	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:575)
                        	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:564)
                        	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                        	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:135)
                        	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:267)
                        	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:657)
                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                        	at jadx.core.codegen.CodeGen$$ExternalSyntheticLambda1.call(D8$$SyntheticClass:0)
                        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v5 q9a
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 1564
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.me.center.fragment.MineCenterFragment.e7(com.tongdaxing.xchat_core.user.bean.user.MeInfo, int, kotlin.jvm.functions.Function0, kd2, int):void");
                }

                public final void f7(VipDetailInfo vipDetailInfo, kd2 kd2Var, int i) {
                    String resourceOnlinePathById;
                    Function2 function2;
                    q62 q62Var;
                    Function2 function3;
                    q62 q62Var2;
                    Function0 function0;
                    Function2 function4;
                    q9a q9aVar;
                    lm2 lm2Var;
                    int i2;
                    boolean z;
                    String strG;
                    um5 um5Var = (um5) kd2Var;
                    um5Var.c0(-1222605606);
                    int i3 = 2;
                    int i4 = i | (um5Var.h(vipDetailInfo) ? 4 : 2) | (um5Var.h(this) ? 32 : 16);
                    if (um5Var.R(i4 & 1, (i4 & 19) != 18)) {
                        int vipGrade = vipDetailInfo != null ? vipDetailInfo.getVipGrade() : 0;
                        q9a q9aVar2 = fp.b;
                        float f = (((Context) um5Var.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 87) / 375.0f;
                        d84 d84Var = te2.h;
                        float fN0 = ((ee3) um5Var.j(d84Var)).n0(f);
                        el8 el8Var = bl8.a;
                        el8 el8VarE = bzb.e(bzb.g(el8Var, fN0), 1.0f);
                        boolean zH = um5Var.h(this);
                        Object objO = um5Var.O();
                        if (zH || objO == id2.a) {
                            objO = new xi8(this, i3);
                            um5Var.k0(objO);
                        }
                        el8 el8VarM = ml2.m(el8VarE, false, (String) null, (Function0) objO, 15);
                        p68 p68VarC = ka1.c(kd6.c, false);
                        int iHashCode = Long.hashCode(um5Var.T);
                        oq9 oq9VarL = um5Var.l();
                        el8 el8VarA = rja.A(um5Var, el8VarM);
                        uc2.r0.getClass();
                        um5Var.e0();
                        boolean z2 = um5Var.S;
                        Function0 function1 = d67.T;
                        if (z2) {
                            um5Var.k(function1);
                        } else {
                            um5Var.n0();
                        }
                        Function2 function5 = e08.i;
                        ep.P(um5Var, p68VarC, function5);
                        q62 q62Var3 = e08.h;
                        ep.P(um5Var, oq9VarL, q62Var3);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        q62 q62Var4 = e08.j;
                        ep.P(um5Var, numValueOf, q62Var4);
                        ep.N(um5Var);
                        Function2 function6 = e08.g;
                        ep.P(um5Var, el8VarA, function6);
                        el8 el8VarF = wt6.f(um5Var, bzb.g(bzb.e(wa1.a.a(el8Var, kd6.i), 1.0f), ((ee3) um5Var.j(d84Var)).n0((((Context) um5Var.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 87) / 375.0f)));
                        switch (vipGrade) { // [ROLE: VIP / CP / Paid]
                            case 0:
                                resourceOnlinePathById = R.mipmap.ic_user_home_vip_bg0;
                                break;
                            case 1:
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_user_center_vip_bg1);
                                break;
                            case 2:
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_user_center_vip_bg2);
                                break;
                            case 3:
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_user_center_vip_bg3);
                                break;
                            case 4:
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_user_center_vip_bg4);
                                break;
                            case 5:
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_user_center_vip_bg5);
                                break;
                            case 6:
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_user_center_vip_bg6);
                                break;
                            case 7:
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_user_center_vip_bg7);
                                break;
                            case 8:
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_user_center_vip_bg8);
                                break;
                            case 9:
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_user_center_vip_bg9);
                                break;
                            default:
                                resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_user_center_vip_bg10);
                                break;
                        }
                        androidx.compose.ui.graphics.painter.a aVarE0 = n10.e0(R.mipmap.ic_user_home_vip_bg0, um5Var, 0);
                        lm2 lm2Var2 = km2.g;
                        and.c(resourceOnlinePathById, (String) null, el8VarF, aVarE0, (androidx.compose.ui.graphics.painter.a) null, lm2Var2, um5Var, 4144, 6, 31728);
                        um5 um5Var2 = um5Var;
                        el8 el8VarD0 = n10.d0(el8Var, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 30) / 375.0f), 0.0f, 0.0f, 0.0f, 14);
                        o4b o4bVarA = n4b.a(y00.a, kd6.l, um5Var2, 0);
                        int iHashCode2 = Long.hashCode(um5Var2.T);
                        oq9 oq9VarL2 = um5Var2.l();
                        el8 el8VarA2 = rja.A(um5Var2, el8VarD0);
                        um5Var2.e0();
                        if (um5Var2.S) {
                            um5Var2.k(function1);
                        } else {
                            um5Var2.n0();
                        }
                        ep.P(um5Var2, o4bVarA, function5);
                        ep.P(um5Var2, oq9VarL2, q62Var3);
                        z8.v(iHashCode2, um5Var2, q62Var4, um5Var2);
                        ep.P(um5Var2, el8VarA2, function6);
                        mz5 mz5Var = km2.d;
                        if (vipGrade == 0) { // [ROLE: VIP / CP / Paid]
                            um5Var2.a0(122351558);
                            function2 = function6;
                            q62Var = q62Var4;
                            and.b(R.mipmap.ic_user_home_vip_medal0, (String) null, bzb.l(el8Var, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 78) / 375.0f)), mz5Var, (r52) null, um5Var2, 1572912, 1976);
                            um5Var2.p(false);
                        } else {
                            function2 = function6;
                            q62Var = q62Var4;
                            um5Var2.a0(122685552);
                            if (TextUtils.isEmpty(vipDetailInfo != null ? vipDetailInfo.getVggUrl() : null)) {
                                if (TextUtils.isEmpty(vipDetailInfo != null ? vipDetailInfo.getVipPic() : null)) {
                                    um5Var2.a0(123346162);
                                    um5Var2.p(false);
                                } else {
                                    um5Var2.a0(123033155);
                                    and.b(vipDetailInfo != null ? vipDetailInfo.getVipPic() : null, (String) null, bzb.l(el8Var, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 78) / 375.0f)), mz5Var, (r52) null, um5Var2, 1572912, 1976);
                                    um5Var2.p(false);
                                }
                            } else {
                                um5Var2.a0(122729479);
                                lzb.l(bzb.l(el8Var, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 78) / 375.0f)), vipDetailInfo != null ? vipDetailInfo.getVggUrl() : null, null, um5Var2, 0);
                                um5Var2.p(false);
                            }
                            um5Var2.p(false);
                        }
                        el8 el8Var2 = el8Var;
                        el8 el8VarD = z8.d(1.0f, true, n10.d0(el8Var2, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 6) / 375.0f), 0.0f, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 8) / 375.0f), 0.0f, 10));
                        k62 k62VarA = i62.a(y00.c, kd6.o, um5Var2, 0);
                        int iHashCode3 = Long.hashCode(um5Var2.T);
                        oq9 oq9VarL3 = um5Var2.l();
                        el8 el8VarA3 = rja.A(um5Var2, el8VarD);
                        um5Var2.e0();
                        if (um5Var2.S) {
                            um5Var2.k(function1);
                        } else {
                            um5Var2.n0();
                        }
                        ep.P(um5Var2, k62VarA, function5);
                        ep.P(um5Var2, oq9VarL3, q62Var3);
                        z8.v(iHashCode3, um5Var2, q62Var, um5Var2);
                        Function2 function7 = function2;
                        ep.P(um5Var2, el8VarA3, function7);
                        if (vipGrade == 0) { // [ROLE: VIP / CP / Paid]
                            um5Var2.a0(-532168553);
                            q62 q62Var5 = q62Var;
                            function3 = function7;
                            and.b(R.mipmap.ic_user_home_vip_text0, (String) null, bzb.m(n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 32) / 375.0f), 0.0f, 0.0f, 13), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 50) / 375.0f), ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 20) / 375.0f)), lm2Var2, (r52) null, um5Var2, 1572912, 1976);
                            lm2Var = lm2Var2;
                            el8 el8VarG = wt6.g(n10.d0(el8Var2, 0.0f, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 3) / 375.0f), 0.0f, ((ee3) um5Var2.j(d84Var)).n0((((Context) um5Var2.j(q9aVar2)).getResources().getDisplayMetrics().widthPixels * 6) / 375.0f), 5));
                            if (vipGrade == 0) { // [ROLE: VIP / CP / Paid]
                                strG = gs7.l(um5Var2, -1541167159, R.string.vip_user_home_open_tip, um5Var2, false);
                            } else {
                                um5Var2.a0(-1541165347);
                                strG = rja.G(R.string.vip_user_home_level_tip, new Object[]{String.valueOf(vipGrade)}, um5Var2);
                                um5Var2.p(false);
                            }
                            q62Var2 = q62Var5;
                            function0 = function1;
                            function4 = function5;
                            q9aVar = q9aVar2;
                            c6d.a(strG, el8VarG, n10.d(4294942259L), (rk0) null, n43.B(um5Var2, 12), (c95) null, (g95) null, 0L, (n3d) null, (h2d) null, 0L, 0, false, 1, 0, (c7d) null, um5Var2, 384, 24576, 245736);
                            um5Var2 = um5Var2;
                            um5Var2.p(false);
                            el8Var2 = el8Var2;
                        } else {
                            function3 = function7;
                            q62Var2 = q62Var;
                            function0 = function1;
                            function4 = function5;
                            q9aVar = q9aVar2;
                            lm2Var = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0503: MOVE (r30v1 'lm2Var' lm2) = (r11v7 lm2) (LINE:1284) in method: com.wooya.mobile.ui.me.center.fragment.MineCenterFragment.f7(com.tongdaxing.xchat_core.user.bean.vip.VipDetailInfo, kd2, int):void, file: /data/user/0/ahmad.com.Professor/cache/decompile_work/1797266792150/_staging/jadx_dex_extract_0/classes5.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3$jadx-core-codegen-ClassGen(ClassGen.java:299)
                                	at jadx.core.codegen.ClassGen$$ExternalSyntheticLambda2.accept(D8$$SyntheticClass:0)
                                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                	at java.util.stream.SortedOps$RefSortingSink$$ExternalSyntheticLambda0.accept(D8$$SyntheticClass:0)
                                	at java.util.ArrayList.forEach(ArrayList.java:1621)
                                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.util.stream.Sink$ChainedReference.end(Sink.java:263)
                                	at java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:301)
                                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:575)
                                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:564)
                                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:135)
                                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:267)
                                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:657)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                                	at jadx.core.codegen.CodeGen$$ExternalSyntheticLambda1.call(D8$$SyntheticClass:0)
                                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v7 lm2
                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                */
                            /*
                                Method dump skipped, instruction units count: 2118
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.me.center.fragment.MineCenterFragment.f7(com.tongdaxing.xchat_core.user.bean.vip.VipDetailInfo, kd2, int):void");
                        }

                        public final int getRootLayoutId() {
                            return 0;
                        }

                        public final boolean h7(View view) {
                            return view != null && view == getView() && isAdded() && isVisible() && isResumed() && !getParentFragmentManager().Q();
                        }

                        public final void i7(MeInfo meInfo) {
                            int i = 2;
                            switch (meInfo.getItemType()) {
                                case 1:
                                    int i2 = VideoRankListActivity.g;
                                    Context context = ((BaseMvpFragment) this).mContext;
                                    context.getClass();
                                    v00.a0(context, RankPreloadModel.Companion.init(getMvpPresenter().getCurrentUserId(), getMvpPresenter().getCurrentUserId(), true));
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_contribution_rank);
                                    return;
                                case 2:
                                    int i3 = CommonWebViewActivity.S;
                                    Context context2 = ((BaseMvpFragment) this).mContext;
                                    context2.getClass();
                                    f18.H0(context2, BaseUrl.REAL_NAME);
                                    Unit unit = Unit.a;
                                    return;
                                case 3:
                                    int i4 = CommonWebViewActivity.S;
                                    Context context3 = ((BaseMvpFragment) this).mContext;
                                    context3.getClass();
                                    f18.H0(context3, BaseUrl.ANCHOR_AUTHENTICATION);
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_streamer_verification);
                                    return;
                                case 4:
                                    int i5 = FeedbackActivity.h;
                                    Context context4 = ((BaseMvpFragment) this).mContext;
                                    context4.getClass();
                                    context4.startActivity(new Intent(context4, FeedbackActivity.class));
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_feedback);
                                    return;
                                case 5:
                                case 10:
                                case 11:
                                case 13:
                                default:
                                    Unit unit2 = Unit.a;
                                    return;
                                case 6:
                                    int i6 = CommonWebViewActivity.S;
                                    Context context5 = ((BaseMvpFragment) this).mContext;
                                    context5.getClass();
                                    f18.H0(context5, BaseUrl.ANCHOR_RECORD);
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_streamer_records);
                                    return;
                                case 7:
                                    int i7 = AboutActivity.e;
                                    Context context6 = ((BaseMvpFragment) this).mContext;
                                    context6.getClass();
                                    context6.startActivity(new Intent(context6, AboutActivity.class));
                                    Unit unit3 = Unit.a;
                                    return;
                                case 8:
                                    int i8 = CommonWebViewActivity.S;
                                    Context context7 = ((BaseMvpFragment) this).mContext;
                                    context7.getClass();
                                    f18.H0(context7, BaseUrl.AGENCY_CENTER);
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_my_guild);
                                    return;
                                case 9:
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_my_badge_1560);
                                    int i9 = MedalWallActivity.i;
                                    Context context8 = ((BaseMvpFragment) this).mContext;
                                    fo2.c(IAuthCore.class).getCurrentUid();
                                    if (context8 != null) {
                                        context8.startActivity(new Intent(context8, MedalWallActivity.class));
                                    }
                                    Unit unit4 = Unit.a;
                                    return;
                                case 12:
                                    int i10 = CommonWebViewActivity.S;
                                    Context context9 = ((BaseMvpFragment) this).mContext;
                                    context9.getClass();
                                    String str = BaseUrl.MY_LEVEL;
                                    Intent intent = new Intent(context9, CommonWebViewActivity.class);
                                    intent.putExtra("url", str);
                                    intent.putExtra("titleType", 2);
                                    context9.startActivity(intent);
                                    AppViewModel.Companion.get().cleanLevelDot();
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_level);
                                    return;
                                case 14:
                                    int i11 = WatchLiveListActivity.i;
                                    Context context10 = ((BaseMvpFragment) this).mContext;
                                    context10.getClass();
                                    context10.startActivity(new Intent(context10, WatchLiveListActivity.class));
                                    Unit unit5 = Unit.a;
                                    return;
                                case 15:
                                    checkPermission(new hh8(this, i), R.string.ask_again, new String[]{"android.permission.RECORD_AUDIO"});
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_my_room);
                                    return;
                                case 16:
                                    Context context11 = ((BaseMvpFragment) this).mContext;
                                    context11.startActivity(new Intent(context11, SettingActivity.class));
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_settings);
                                    return;
                                case 17:
                                    int i12 = UserBlackTabActivity.f;
                                    Context context12 = ((BaseMvpFragment) this).mContext;
                                    context12.getClass();
                                    context12.startActivity(new Intent(context12, UserBlackTabActivity.class));
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_blacklist);
                                    return;
                                case 18:
                                    int i13 = QuickGameActivity.c;
                                    Context context13 = ((BaseMvpFragment) this).mContext;
                                    if (context13 != null) {
                                        context13.startActivity(new Intent(context13, QuickGameActivity.class));
                                    }
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click__My__Game_Enter_game_1490);
                                    return;
                                case 19:
                                    if (getContext() != null) {
                                        startActivity(new Intent(requireContext(), ThemeStoreActivity.class));
                                    }
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_theme_skin);
                                    return;
                                case 20:
                                    if (getContext() != null) {
                                        startActivity(new Intent(requireContext(), DynamicMyActivity.class));
                                    }
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_activity);
                                    return;
                                case 21:
                                    int i14 = CommonWebViewActivity.S;
                                    Context contextRequireContext = requireContext();
                                    contextRequireContext.getClass();
                                    f18.H0(contextRequireContext, BaseUrl.SHOP_SHARDS);
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_my_Fragment_Mall_V1620);
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Shop_go_to_Fragment_Shop_1810);
                                    return;
                                case 22:
                                    if (meInfo.isNew) {
                                        DemoCache.saveShowFamilyNew(getMvpPresenter().getCurrentUserId());
                                        meInfo.isNew = false;
                                        a aVar = this.d;
                                        if (aVar == null) {
                                            Intrinsics.h("viewModel");
                                            throw null;
                                        }
                                        aVar.f(meInfo);
                                    }
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_my_family_1680);
                                    UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                                    if (cacheLoginUserInfo != null) {
                                        if (cacheLoginUserInfo.getFamilyTeamId() > 0) {
                                            int i15 = FamilyHomePageActivity.u;
                                            Context contextRequireContext2 = requireContext();
                                            contextRequireContext2.getClass();
                                            alb.u(contextRequireContext2, cacheLoginUserInfo.getFamilyTeamId(), false);
                                        } else {
                                            startActivity(new Intent(requireContext(), FamilyActivity.class));
                                        }
                                        Unit unit6 = Unit.a;
                                        return;
                                    }
                                    return;
                                case 23:
                                    startActivity(new Intent(requireContext(), FamilyManageActivity.class));
                                    if (meInfo.isNew) {
                                        DemoCache.saveShowFamilyManageNew(getMvpPresenter().getCurrentUserId());
                                        meInfo.isNew = false;
                                        a aVar2 = this.d;
                                        if (aVar2 == null) {
                                            Intrinsics.h("viewModel");
                                            throw null;
                                        }
                                        aVar2.f(meInfo);
                                    }
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_quick_management);
                                    return;
                                case 24:
                                    int i16 = CommonWebViewActivity.S;
                                    Context context14 = ((BaseMvpFragment) this).mContext;
                                    context14.getClass();
                                    f18.H0(context14, BaseUrl.OUTTOBE_PERMISSIONS);
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_click_enter_advanced_permissions);
                                    return;
                                case 25:
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_Celebrity_Gift_1780);
                                    int i17 = CelebrityGiftActivity.g;
                                    Context contextRequireContext3 = requireContext();
                                    contextRequireContext3.getClass();
                                    l3f.a0(contextRequireContext3, 0);
                                    Unit unit7 = Unit.a;
                                    return;
                                case 26:
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_Celebrity_Gift_1780);
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_My_Relationship_Entry_1810);
                                    UserInfo cacheLoginUserInfo2 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                                    long j = cacheLoginUserInfo2 != null ? cacheLoginUserInfo2.uid : 0L;
                                    int i18 = CpSpaceActivity.t;
                                    Context contextRequireContext4 = requireContext();
                                    contextRequireContext4.getClass();
                                    ph8.W0(contextRequireContext4, j, null, (16 & 8) != 0 ? 0 : null, (16 & 16) != 0 ? 0 : 0);
                                    Unit unit8 = Unit.a;
                                    return;
                            }
                        }

                        public final void k7() {
                            if (!DemoCache.hasShowInviteTip(fo2.c(IAuthCore.class).getCurrentUid())) {
                                AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
                                if (appGlobalVariable.getShowMineInviteTip()) {
                                    a aVar = this.d;
                                    if (aVar == null) {
                                        Intrinsics.h("viewModel");
                                        throw null;
                                    }
                                    boolean z = ((bj8) aVar.b.a.getValue()).j;
                                    Bundle bundle = new Bundle();
                                    MineInviteTipDialog mineInviteTipDialog = new MineInviteTipDialog();
                                    mineInviteTipDialog.setArguments(bundle);
                                    bundle.putBoolean("showVip", z);
                                    mineInviteTipDialog.show(getParentFragmentManager(), "MineInviteTipDialog");
                                    appGlobalVariable.setShowMineInviteTip(false);
                                    return;
                                }
                            }
                            nh7 viewLifecycleOwner = getViewLifecycleOwner();
                            viewLifecycleOwner.getClass();
                            CoroutineScopeExtKt.launchIo$default(c.a(viewLifecycleOwner), (dp2) null, new MineCenterFragment$showInviteTipDialog$1(this, null), 1, (Object) null);
                        }

                        public final void m5(LaborUnionInfo laborUnionInfo) {
                            int auditCount = laborUnionInfo != null ? laborUnionInfo.getAuditCount() : 0;
                            if (auditCount > 0) {
                                a aVar = this.d;
                                if (aVar == null) {
                                    Intrinsics.h("viewModel");
                                    throw null;
                                }
                                h0 h0Var = aVar.a;
                                bj8 bj8Var = (bj8) h0Var.getValue();
                                p40 p40Var = ((bj8) h0Var.getValue()).l;
                                p40Var.put(8, Integer.valueOf(auditCount));
                                Unit unit = Unit.a;
                                h0Var.l((Object) null, bj8.a(bj8Var, null, null, null, null, null, null, null, false, 0.0f, p40Var, 2047));
                            }
                        }

                        public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                            layoutInflater.getClass();
                            sd5 sd5VarBind = sd5.bind(layoutInflater.inflate(R.layout.fragment_mine_center, viewGroup, false));
                            sd5VarBind.getClass();
                            this.c = sd5VarBind;
                            return sd5VarBind.a;
                        }

                        @co2(coreClientClass = IPraiseClient.class)
                        public final void onCanceledPraise(String str, boolean z) {
                            if (isVisible()) {
                                a aVar = this.d;
                                if (aVar != null) {
                                    aVar.e();
                                } else {
                                    Intrinsics.h("viewModel");
                                    throw null;
                                }
                            }
                        }

                        public final void onCreate(Bundle bundle) {
                            ThemeConfigBean themeConfigBean;
                            super.onCreate(bundle);
                            BaseApplication baseApplication = BaseApplication.INSTANCE;
                            baseApplication.getViewModel(AppViewModel.class).getDotList().e(this, new qc0(17, new be8(this, 6)));
                            sv8 appTheme = baseApplication.getViewModel(AppViewModel.class).getAppTheme();
                            ThemeConfigBean themeConfigBean2 = appTheme != null ? (ThemeConfigBean) appTheme.d() : null;
                            if (getArguments() != null && (themeConfigBean = (ThemeConfigBean) lff.r(requireArguments(), "preTheme", ThemeConfigBean.class)) != null) {
                                themeConfigBean2 = themeConfigBean;
                            }
                            this.d = new a(themeConfigBean2);
                        }

                        @co2(coreClientClass = IUserClient.class)
                        public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
                            a aVar = this.d;
                            if (aVar == null) {
                                Intrinsics.h("viewModel");
                                throw null;
                            }
                            aVar.i(userInfo);
                            if (userInfo != null) {
                                AppViewModel.Companion.get().updateUserLetterDot(userInfo.getOfficialLetterRedRemind() > 0);
                            }
                        }

                        public final void onDestroyView() {
                            this.f = false;
                            this.e = false;
                            super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onDestroyView();
                        }

                        @co2(coreClientClass = IPraiseClient.class)
                        public final void onPraise(String str) {
                            if (isVisible()) {
                                a aVar = this.d;
                                if (aVar != null) {
                                    aVar.e();
                                } else {
                                    Intrinsics.h("viewModel");
                                    throw null;
                                }
                            }
                        }

                        @co2(coreClientClass = IUserClient.class)
                        public final void onRequestUserInfo(UserInfo userInfo) {
                            if (getMvpPresenter().isMyself(userInfo != null ? userInfo.uid : 0L)) {
                                a aVar = this.d;
                                if (aVar == null) {
                                    Intrinsics.h("viewModel");
                                    throw null;
                                }
                                aVar.i(userInfo);
                                if (userInfo != null) {
                                    AppViewModel.Companion.get().updateUserLetterDot(userInfo.getOfficialLetterRedRemind() > 0);
                                }
                            }
                        }

                        public final void onResume() {
                            vm7 dotList;
                            Map map;
                            AppDot appDot;
                            View view;
                            super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
                            int i = 3;
                            if (getContext() != null && getActivity() != null && isAdded() && !this.f) {
                                this.f = true;
                                sd5 sd5Var = this.c;
                                if (sd5Var == null) {
                                    Intrinsics.h("binding");
                                    throw null;
                                }
                                sd5Var.b.setContent(new androidx.compose.runtime.internal.a(-179385338, true, new dz7(this, i)));
                                a aVar = this.d;
                                if (aVar == null) {
                                    Intrinsics.h("viewModel");
                                    throw null;
                                }
                                aVar.d();
                            }
                            a aVar2 = this.d;
                            if (aVar2 == null) {
                                Intrinsics.h("viewModel");
                                throw null;
                            }
                            aVar2.e();
                            int count = 0;
                            if (this.e && (view = getView()) != null) {
                                this.e = false;
                                view.post(new ih8(3, this, view));
                            }
                            AppViewModel viewModel = BaseApplication.INSTANCE.getViewModel(AppViewModel.class);
                            if (viewModel != null && (dotList = viewModel.getDotList()) != null && (map = (Map) dotList.d()) != null && (appDot = (AppDot) map.get("DOT_OUTTOBE_APPLY")) != null) {
                                count = appDot.getCount();
                            }
                            if (count > 0) {
                                MainActivity activity = getActivity();
                                MainActivity mainActivity = activity instanceof MainActivity ? activity : null;
                                if (mainActivity != null) {
                                    mainActivity.getMvpPresenter().redRemindGetAllRedRemind();
                                }
                            }
                            UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
                            if (currentUserInfo == null || !currentUserInfo.isGuildManager()) {
                                return;
                            }
                            final MinePresenter mvpPresenter = getMvpPresenter();
                            fxd fxdVar = mvpPresenter.a;
                            HttpRequestCallBack<LaborUnionInfo> httpRequestCallBack = new HttpRequestCallBack<LaborUnionInfo>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$getLaborUnionCount$1
                                public final void onFailure(int i2, String str) {
                                    MinePresenter minePresenter = mvpPresenter;
                                    if (minePresenter.getMvpView() != null) {
                                        c66 mvpView = minePresenter.getMvpView();
                                        mvpView.getClass();
                                        mvpView.m5((LaborUnionInfo) null);
                                    }
                                }

                                public final void onSuccess(String str, Object obj) {
                                    LaborUnionInfo laborUnionInfo = (LaborUnionInfo) obj;
                                    MinePresenter minePresenter = mvpPresenter;
                                    if (minePresenter.getMvpView() != null) {
                                        c66 mvpView = minePresenter.getMvpView();
                                        mvpView.getClass();
                                        mvpView.m5(laborUnionInfo);
                                    }
                                }
                            };
                            fxdVar.getClass();
                            fxdVar.getRequest(UriProvider.getLaborUnionCount(), fxdVar.getDefaultParams(), httpRequestCallBack);
                        }

                        public final void onViewCreated(View view, Bundle bundle) {
                            view.getClass();
                            super.onViewCreated(view, bundle);
                            ce9.a(view, new jz0(view, 7, view, this));
                        }
                    }
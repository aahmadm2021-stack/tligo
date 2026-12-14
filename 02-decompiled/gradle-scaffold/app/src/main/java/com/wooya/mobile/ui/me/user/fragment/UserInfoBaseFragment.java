package com.wooya.mobile.ui.me.user.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.a0;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppGlobalVariableKt;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.labor.LaborInfo;
import com.tongdaxing.xchat_core.user.bean.user.HomeThemeConfigBean;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserClient;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.dialog.CpUserPagerTipDialog;
import com.wooya.mobile.ui.me.user.widget.UserInfoGuildView;
import com.wooya.mobile.ui.widget.user.UserBaseInfoNestedScrollView;
import defpackage.b9d;
import defpackage.sfc;
import defpackage.yg5;
import defpackage.zud;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Other User / Visitor View, Host / Room Owner vs Audience, Agency / Agent / Celebrity / Official
 * Domain Role Signals: isAnchor, isAgent
 * Key Role Branches:
 *   - L136 [Agency / Official]: if (userInfo.isAgent()) {
 *   - L154 [Host / Master / Slave]: if (userInfo.isAnchor()) {
 */
public final class UserInfoBaseFragment extends BaseMvpFragment<c66, MinePresenter> implements c66 {
    public yg5 a;
    public final ta7 b = kotlin.a.b(new b9d(this, 4));
    public UserInfo c;
    public LaborInfo d;
    public List e;
    public boolean f;
    public boolean g;

    public final void A5(List list) {
        this.e = list;
        yg5 yg5Var = this.a;
        if (yg5Var != null) {
            yg5Var.c.setupGiftContributeView(list);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void R6(int i, LinearLayout linearLayout, int i2) {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        SVGAImageView sVGAImageView = new SVGAImageView(contextRequireContext, (AttributeSet) null, 6, 0);
        sVGAImageView.setLayoutDirection(0);
        sVGAImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        sVGAImageView.setAdjustViewBounds(true);
        AppGlobalVariableKt.loadSvgaByOnlineId$default(sVGAImageView, i2, new fid(4, this, sVGAImageView), (Function0) null, 4, (Object) null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(getResources().getDimensionPixelOffset(R.dimen.dp_30), getResources().getDimensionPixelOffset(R.dimen.dp_30));
        if (i == 0) {
            layoutParams.setMarginStart(getResources().getDimensionPixelOffset(R.dimen.dp_16));
        } else {
            layoutParams.setMarginStart(getResources().getDimensionPixelOffset(R.dimen.dp_8));
        }
        linearLayout.addView(sVGAImageView, layoutParams);
    }

    public final long S6() {
        return ((Number) this.b.getValue()).longValue();
    }

    public final void T6() {
        if (isAdded()) {
            getMvpPresenter().t(S6(), true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    public final void U6(UserInfo userInfo) {
        int i;
        if (userInfo == null) {
            return;
        }
        this.c = userInfo;
        yg5 yg5Var = this.a;
        if (yg5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yg5Var.d.removeAllViews();
        if (userInfo.getOfficialSignStatus() != 1) {
            i = 0;
        } else {
            if (userInfo.isSuperRoomManger()) {
                yg5 yg5Var2 = this.a;
                if (yg5Var2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                R6(0, yg5Var2.d, R.string.svga_user_info_super_admin);
            } else if (userInfo.isOfficialUser()) {
                yg5 yg5Var3 = this.a;
                if (yg5Var3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                R6(0, yg5Var3.d, R.string.svga_user_info_official);
            } else if (userInfo.isOuterTube()) {
                yg5 yg5Var4 = this.a;
                if (yg5Var4 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                R6(0, yg5Var4.d, R.string.svga_user_info_admin);
            } else {
                i = 0;
            }
            i = 1;
        }
        if (userInfo.isAgent()) { // [ROLE: Agency / Official]
            yg5 yg5Var5 = this.a;
            if (yg5Var5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            R6(i, yg5Var5.d, R.string.svga_user_info_reseller);
            i++;
        }
        if (userInfo.isGuildManager()) {
            yg5 yg5Var6 = this.a;
            if (yg5Var6 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            R6(i, yg5Var6.d, R.string.svga_user_info_agent);
            i++;
        }
        if (userInfo.isAnchor()) { // [ROLE: Host / Master / Slave]
            yg5 yg5Var7 = this.a;
            if (yg5Var7 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            R6(i, yg5Var7.d, R.string.svga_user_info_host);
            i++;
        }
        if (AppGlobalVariable.INSTANCE.isShowUserCenterFamilyEnter()) {
            yg5 yg5Var8 = this.a;
            if (yg5Var8 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            yg5Var8.b.setData(userInfo);
        }
        yg5 yg5Var9 = this.a;
        if (yg5Var9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(yg5Var9.h, i > 0);
        yg5 yg5Var10 = this.a;
        if (yg5Var10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(yg5Var10.e, i > 0);
        yg5 yg5Var11 = this.a;
        if (yg5Var11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yg5Var11.c.setupLevelLabelsView(userInfo);
        UserInfo userInfo2 = this.c;
        HomeThemeConfigBean homeThemeConfigBean = (HomeThemeConfigBean) JsonParser.fromJson(userInfo2 != null ? userInfo2.getColorJson() : null, HomeThemeConfigBean.class);
        if (homeThemeConfigBean == null || TextUtils.isEmpty(homeThemeConfigBean.getMainColor())) {
            return;
        }
        yg5 yg5Var12 = this.a;
        if (yg5Var12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yg5Var12.h.setTextColor(Color.parseColor(homeThemeConfigBean.getMainColor()));
        yg5 yg5Var13 = this.a;
        if (yg5Var13 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yg5Var13.g.setTextColor(Color.parseColor(homeThemeConfigBean.getMainColor()));
        yg5 yg5Var14 = this.a;
        if (yg5Var14 != null) {
            yg5Var14.f.setTextColor(Color.parseColor(homeThemeConfigBean.getMainColor()));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void X(LaborInfo laborInfo) {
        this.d = laborInfo;
        yg5 yg5Var = this.a;
        if (yg5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(yg5Var.f, laborInfo != null);
        yg5 yg5Var2 = this.a;
        if (yg5Var2 != null) {
            UserInfoGuildView.I(yg5Var2.i, laborInfo, getMvpPresenter().isMyself(S6()));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        UserInfo cacheLoginUserInfo;
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 43242) {
            IUserCore iUserCoreC = fo2.c(IUserCore.class);
            List cpList = (iUserCoreC == null || (cacheLoginUserInfo = iUserCoreC.getCacheLoginUserInfo()) == null) ? null : cacheLoginUserInfo.getCpList();
            if (cpList == null || cpList.isEmpty()) {
                int intExtra = intent != null ? intent.getIntExtra("ENTER_TYPE", 0) : 0;
                if (DemoCache.isDisableShowCpUserPaperTip(fo2.c(IAuthCore.class).getCurrentUid(), intExtra)) {
                    return;
                }
                if (intExtra == 1) {
                    CpUserPagerTipDialog cpUserPagerTipDialog = new CpUserPagerTipDialog();
                    cpUserPagerTipDialog.setArguments(ep.h(new Pair[]{new Pair("type", 1)}));
                    a0 parentFragmentManager = getParentFragmentManager();
                    parentFragmentManager.getClass();
                    cpUserPagerTipDialog.show(parentFragmentManager, "CpUserPagerTipDialog");
                    return;
                }
                if (intExtra == 2) {
                    CpUserPagerTipDialog cpUserPagerTipDialog2 = new CpUserPagerTipDialog();
                    cpUserPagerTipDialog2.setArguments(ep.h(new Pair[]{new Pair("type", 2)}));
                    a0 parentFragmentManager2 = getParentFragmentManager();
                    parentFragmentManager2.getClass();
                    cpUserPagerTipDialog2.show(parentFragmentManager2, "CpUserPagerTipDialog");
                }
            }
        }
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        yg5 yg5VarBind = yg5.bind(layoutInflater.inflate(R.layout.fragment_user_base_info, viewGroup, false));
        yg5VarBind.getClass();
        this.a = yg5VarBind;
        UserBaseInfoNestedScrollView userBaseInfoNestedScrollView = yg5VarBind.a;
        userBaseInfoNestedScrollView.getClass();
        return userBaseInfoNestedScrollView;
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.uid != S6()) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.c = userInfo;
                U6(userInfo);
            }
        }
    }

    public final void onDestroyView() {
        yg5 yg5Var = this.a;
        if (yg5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yg5Var.c.setGiftContributeClick(null);
        super.onDestroyView();
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.uid != S6()) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.c = userInfo;
                U6(userInfo);
            }
        }
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.f) {
            return;
        }
        this.f = true;
        io.reactivex.internal.operators.single.c cVar = new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(new wxb(Boolean.TRUE), new m0d(new zud(this, 2), 16), 0), new m0d(new zud(this, 3), 17), 0);
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new sqb(new l4d(20), 29), new sqb(new l4d(21), 28));
        cVar.d(consumerSingleObserver);
        addDisposable(consumerSingleObserver);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        this.g = getMvpPresenter().isMyself(S6());
        yg5 yg5Var = this.a;
        if (yg5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        yg5Var.c.setGiftContributeClick(new sfc(this, 16));
        yg5 yg5Var2 = this.a;
        if (yg5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setThrottleClickListener(yg5Var2.i, new zud(this, 0));
        yg5 yg5Var3 = this.a;
        if (yg5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(yg5Var3.b, new zud(this, 1));
        UserInfo cacheUserInfoByUidMemory = this.c;
        if (cacheUserInfoByUidMemory == null) {
            cacheUserInfoByUidMemory = fo2.c(IUserCore.class).getCacheUserInfoByUidMemory(S6());
        }
        U6(cacheUserInfoByUidMemory);
        LaborInfo laborInfo = this.d;
        if (laborInfo != null) {
            X(laborInfo);
        }
        List list = this.e;
        if (list != null) {
            A5(list);
        }
    }
}
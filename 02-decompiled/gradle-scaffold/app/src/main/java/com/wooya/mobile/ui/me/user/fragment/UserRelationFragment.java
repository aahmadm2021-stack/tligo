package com.wooya.mobile.ui.me.user.fragment;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.hule.core.mvp.base.AbstractMvpFragment;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.cp.UserCpInfoMain;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserClient;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.activity.CpSpaceActivity;
import com.wooya.mobile.ui.me.user.widget.UserRelationListView;
import com.wooya.mobile.ui.widget.user.UserBaseInfoNestedScrollView;
import defpackage.b9d;
import defpackage.g2c;
import defpackage.sfc;
import defpackage.zg5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: Other User / Visitor View, VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: CpSpaceActivity
 */
public final class UserRelationFragment extends BaseMvpFragment<c66, MinePresenter> implements c66 {
    public boolean a;
    public zg5 b;
    public final ta7 c = kotlin.a.b(new b9d(this, 11));
    public UserInfo d;

    public static final void S6(UserRelationFragment userRelationFragment) {
        UserCpInfoMain userCpInfoVO;
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_homepage_CP_space);
        if (userRelationFragment.d == null) {
            wt6.F(((AbstractMvpFragment) userRelationFragment).TAG, "onCoupleClickListener -- userInfo is null.", new long[]{711});
            return;
        }
        int i = CpSpaceActivity.t;
        long jR6 = userRelationFragment.R6();
        UserInfo userInfo = userRelationFragment.d;
        String cpId = (userInfo == null || (userCpInfoVO = userInfo.getUserCpInfoVO()) == null) ? null : userCpInfoVO.getCpId();
        Intent intent = new Intent();
        intent.putExtra("cpId", cpId);
        intent.putExtra("uid", jR6);
        intent.putExtra("onlyShowSelectTab", true);
        intent.putExtra("ENTER_TYPE", 1);
        intent.putExtra("TARGET_TAB", 0);
        intent.setClass(userRelationFragment.requireContext(), CpSpaceActivity.class);
        userRelationFragment.startActivityForResult(intent, 43242);
    }

    public final long R6() {
        return ((Number) this.c.getValue()).longValue();
    }

    public final void T6(UserInfo userInfo) {
        if (userInfo == null) {
            return;
        }
        this.d = userInfo;
        if (isAdded()) {
            zg5 zg5Var = this.b;
            if (zg5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            zg5Var.b.setupCoupleDetailView(userInfo);
            zg5 zg5Var2 = this.b;
            if (zg5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            UserRelationListView userRelationListView = zg5Var2.c;
            long jR6 = R6();
            UserCpInfoMain userCpInfoVO = userInfo.getUserCpInfoVO();
            userRelationListView.b(jR6, userCpInfoVO != null ? userCpInfoVO.getCpId() : null);
            zg5 zg5Var3 = this.b;
            if (zg5Var3 != null) {
                zg5Var3.c.setData(userInfo.getChooseShowRelationUserInfos());
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        zg5 zg5VarBind = zg5.bind(layoutInflater.inflate(R.layout.fragment_user_relation, viewGroup, false));
        zg5VarBind.getClass();
        this.b = zg5VarBind;
        UserBaseInfoNestedScrollView userBaseInfoNestedScrollView = zg5VarBind.a;
        userBaseInfoNestedScrollView.getClass();
        return userBaseInfoNestedScrollView;
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.uid != R6()) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.d = userInfo;
                T6(userInfo);
            }
        }
    }

    public final void onDestroy() {
        zg5 zg5Var = this.b;
        if (zg5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        zg5Var.b.setJumpClick(null);
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onDestroy();
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.uid != R6()) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.d = userInfo;
                T6(userInfo);
            }
        }
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.a) {
            return;
        }
        this.a = true;
        T6(this.d);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        UserCpInfoMain userCpInfoVO;
        view.getClass();
        super.onViewCreated(view, bundle);
        zg5 zg5Var = this.b;
        if (zg5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        UserRelationListView userRelationListView = zg5Var.c;
        long jR6 = R6();
        UserInfo userInfo = this.d;
        userRelationListView.b(jR6, (userInfo == null || (userCpInfoVO = userInfo.getUserCpInfoVO()) == null) ? null : userCpInfoVO.getCpId());
        zg5 zg5Var2 = this.b;
        if (zg5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setThrottleClickListener(zg5Var2.b, new g2c(this, 27));
        zg5 zg5Var3 = this.b;
        if (zg5Var3 != null) {
            zg5Var3.b.setJumpClick(new sfc(this, 20));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}
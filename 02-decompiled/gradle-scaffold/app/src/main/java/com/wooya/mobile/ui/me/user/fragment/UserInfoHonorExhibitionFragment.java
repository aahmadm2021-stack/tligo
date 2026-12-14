package com.wooya.mobile.ui.me.user.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.user.UserHomeWearGalleryBean;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserClient;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import defpackage.ah5;
import defpackage.pvd;
import defpackage.rvd;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 */
public final class UserInfoHonorExhibitionFragment extends BaseMvpFragment<c66, MinePresenter> implements c66 {
    public List a;
    public ah5 b;
    public boolean c;
    public final ta7 d = kotlin.a.b(new pvd(this, 0));

    public final long R6() {
        return ((Number) this.d.getValue()).longValue();
    }

    public final void S6() {
        if (isAdded()) {
            ah5 ah5Var = this.b;
            if (ah5Var != null) {
                ah5Var.b.setUpData(this.a);
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    public final void a1(UserHomeWearGalleryBean userHomeWearGalleryBean) {
        ah5 ah5Var = this.b;
        if (ah5Var != null) {
            ah5Var.c.setData(userHomeWearGalleryBean);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        ah5 ah5VarBind = ah5.bind(layoutInflater.inflate(R.layout.fragment_userpage_honor_exhibition, viewGroup, false));
        ah5VarBind.getClass();
        this.b = ah5VarBind;
        return ah5VarBind.a;
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.uid != R6()) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.a = userInfo.getUserBadges();
                S6();
            }
        }
    }

    public final void onDestroyView() {
        ah5 ah5Var = this.b;
        if (ah5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ah5Var.c.setMedalClick(null);
        ah5 ah5Var2 = this.b;
        if (ah5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ah5Var2.c.setCarClick(null);
        ah5 ah5Var3 = this.b;
        if (ah5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ah5Var3.c.setHeadwearClick(null);
        ah5 ah5Var4 = this.b;
        if (ah5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ah5Var4.c.setDetailClick(null);
        super.onDestroyView();
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.uid != R6()) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.a = userInfo.getUserBadges();
                S6();
            }
        }
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.c) {
            return;
        }
        this.c = true;
        io.reactivex.internal.operators.single.c cVar = new io.reactivex.internal.operators.single.c(new wxb(Boolean.TRUE), new m0d(new rvd(this, 3), 26), 0);
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new qvd(1, new l4d(24)), new qvd(0, new l4d(25)));
        cVar.d(consumerSingleObserver);
        addDisposable(consumerSingleObserver);
        S6();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        this.a = arguments != null ? arguments.getStringArrayList("userBadges") : null;
        getMvpPresenter().isMyself(R6());
        ah5 ah5Var = this.b;
        if (ah5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ah5Var.c.setMedalClick(new rvd(this, 0));
        ah5 ah5Var2 = this.b;
        if (ah5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int i = 1;
        ah5Var2.c.setCarClick(new rvd(this, i));
        ah5 ah5Var3 = this.b;
        if (ah5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ah5Var3.c.setHeadwearClick(new rvd(this, 2));
        ah5 ah5Var4 = this.b;
        if (ah5Var4 != null) {
            ah5Var4.c.setDetailClick(new pvd(this, i));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}
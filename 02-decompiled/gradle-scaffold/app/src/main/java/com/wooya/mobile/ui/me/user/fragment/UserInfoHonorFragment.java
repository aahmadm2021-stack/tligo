package com.wooya.mobile.ui.me.user.fragment;

import com.wooya.mobile.R;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.ext.RxUtilsKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.letter.OfficialLetterBean;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.fragment.UserInfoHonorFragment;
import defpackage.b9d;
import defpackage.bwd;
import defpackage.cwd;
import defpackage.dh5;
import defpackage.qc0;
import defpackage.svd;
import defpackage.wvd;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.h0;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 */
public final class UserInfoHonorFragment extends BaseMvpFragment<c66, MinePresenter> implements c66 {
    public dh5 a;
    public List b;
    public final ArrayList c = new ArrayList();
    public final ta7 d = kotlin.a.b(new b9d(this, 5));
    public UserInfo e;
    public boolean f;

    public final long R6() {
        return ((Number) this.d.getValue()).longValue();
    }

    public final void S6(int i) {
        if (i == 0) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_Honor_tab_Exhibition_tab_1780);
        } else if (i == 1) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_Honor_tab_Gift_tab_1780);
        } else if (i == 2) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_Honor_tab_Letter_tab_1780);
        }
        if (i >= this.c.size()) {
            return;
        }
        dh5 dh5Var = this.a;
        if (dh5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        if (dh5Var.f.getCurrentItem() == i) {
            U6(i);
            return;
        }
        dh5 dh5Var2 = this.a;
        if (dh5Var2 != null) {
            dh5Var2.f.setCurrentItem(i, true);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void T6(List list) {
        this.b = list;
        Object objN = CollectionsKt.N(0, this.c);
        UserInfoHonorExhibitionFragment userInfoHonorExhibitionFragment = objN instanceof UserInfoHonorExhibitionFragment ? (UserInfoHonorExhibitionFragment) objN : null;
        if (userInfoHonorExhibitionFragment != null) {
            userInfoHonorExhibitionFragment.a = list;
            wt6.F("UserInfoHonorExhibitionFragment", "updateBadges fragment", new long[]{711});
            userInfoHonorExhibitionFragment.S6();
        }
    }

    public final void U6(int i) {
        int color = Color.parseColor("#FF5E54");
        int color2 = Color.parseColor("#B3B3B3");
        int color3 = Color.parseColor("#1AFF5E54");
        int color4 = Color.parseColor("#F2F2F2");
        dh5 dh5Var = this.a;
        if (dh5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        DrawableTextView drawableTextView = dh5Var.b;
        drawableTextView.setTextColor(i == 0 ? color : color2);
        drawableTextView.changeStrikeColor(i == 0 ? color : color4);
        drawableTextView.changeSolidColor(i == 0 ? color3 : color4);
        dh5 dh5Var2 = this.a;
        if (dh5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        DrawableTextView drawableTextView2 = dh5Var2.c;
        drawableTextView2.setTextColor(i == 1 ? color : color2);
        drawableTextView2.changeStrikeColor(i == 1 ? color : color4);
        drawableTextView2.changeSolidColor(i == 1 ? color3 : color4);
        int i2 = this.c.size() != 2 ? 2 : 1;
        dh5 dh5Var3 = this.a;
        if (dh5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        DrawableTextView drawableTextView3 = dh5Var3.d;
        if (i == i2) {
            color2 = color;
        }
        drawableTextView3.setTextColor(color2);
        if (i != i2) {
            color = color4;
        }
        drawableTextView3.changeStrikeColor(color);
        if (i != i2) {
            color3 = color4;
        }
        drawableTextView3.changeSolidColor(color3);
    }

    public final void V6(UserInfo userInfo) {
        this.e = userInfo;
        Object objU = CollectionsKt.U(this.c);
        UserInfoHonorLettersFragment userInfoHonorLettersFragment = objU instanceof UserInfoHonorLettersFragment ? (UserInfoHonorLettersFragment) objU : null;
        if (userInfoHonorLettersFragment != null) {
            userInfoHonorLettersFragment.f = userInfo;
            cwd cwdVar = userInfoHonorLettersFragment.g;
            if (cwdVar != null) {
                h0 h0Var = cwdVar.d;
                h0Var.l((Object) null, bwd.a((bwd) h0Var.getValue(), null, 0, userInfo, 7));
            }
        }
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        dh5 dh5VarBind = dh5.bind(layoutInflater.inflate(R.layout.fragment_userpage_honor_tab, viewGroup, false));
        dh5VarBind.getClass();
        this.a = dh5VarBind;
        return dh5VarBind.a;
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.f) {
            return;
        }
        int i = 1;
        this.f = true;
        gyb gybVarT = getMvpPresenter().t(R6(), getMvpPresenter().isMyself(R6()));
        final MinePresenter mvpPresenter = getMvpPresenter();
        long jR6 = R6();
        boolean zIsMyself = getMvpPresenter().isMyself(R6());
        mvpPresenter.getClass();
        final gyb bVar = new io.reactivex.subjects.b();
        mvpPresenter.a.d(jR6, zIsMyself, new HttpRequestCallBack<List<? extends OfficialLetterBean>>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$getOfficialLetterAllAchievement$1
            public final void onFailure(int i2, String str) {
                MinePresenter minePresenter = mvpPresenter;
                if (minePresenter.getMvpView() != null) {
                    minePresenter.getMvpView().getClass();
                    bVar.onSuccess(new ArrayList());
                }
            }

            public final void onSuccess(String str, Object obj) {
                ArrayList arrayList = (List) obj;
                MinePresenter minePresenter = mvpPresenter;
                if (minePresenter.getMvpView() != null) {
                    minePresenter.getMvpView().getClass();
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    bVar.onSuccess(arrayList);
                }
            }
        });
        addDisposable(RxUtilsKt.observeOnMainThread$default((hxb) new io.reactivex.internal.operators.single.b(i, new gyb[]{gybVarT, bVar}, io.reactivex.internal.functions.a.c(new m0d(new tcb((byte) 0, 12), 27))).f(CoroutineThread.getRxJavaIo()), (Function1) new svd(this, i), (Function1) null, (Function0) null, false, 14, (Object) null));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        vm7 dotList;
        view.getClass();
        super.onViewCreated(view, bundle);
        if (getMvpPresenter().isMyself(R6()) && (dotList = BaseApplication.INSTANCE.getViewModel(AppViewModel.class).getDotList()) != null) {
            dotList.e(getViewLifecycleOwner(), new qc0(27, new svd(this, 0)));
        }
        dh5 dh5Var = this.a;
        if (dh5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dh5Var.b.setOnClickListener(new View.OnClickListener() { // from class: tvd
            public final void onClick(View view2) {
                this.a.S6(0);
            }
        });
        dh5 dh5Var2 = this.a;
        if (dh5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dh5Var2.c.setOnClickListener(new View.OnClickListener() { // from class: uvd
            public final void onClick(View view2) {
                this.a.S6(1);
            }
        });
        dh5 dh5Var3 = this.a;
        if (dh5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dh5Var3.d.setOnClickListener(new View.OnClickListener() { // from class: vvd
            public final void onClick(View view2) {
                UserInfoHonorFragment userInfoHonorFragment = this.a;
                userInfoHonorFragment.S6(userInfoHonorFragment.c.size() == 2 ? 1 : 2);
            }
        });
        dh5 dh5Var4 = this.a;
        if (dh5Var4 != null) {
            dh5Var4.f.registerOnPageChangeCallback(new wvd(this));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}
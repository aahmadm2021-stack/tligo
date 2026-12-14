package com.wooya.mobile.ui.me.user.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.widget.user.UserHomeGiftGallery;
import defpackage.b9d;
import defpackage.bh5;
import defpackage.sfc;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 */
public final class UserInfoHonorGiftsFragment extends BaseMvpFragment<c66, MinePresenter> implements c66 {
    public bh5 a;
    public List b;
    public boolean c;
    public boolean d;
    public final ta7 e = kotlin.a.b(new b9d(this, 6));

    public final int getRootLayoutId() {
        return 0;
    }

    public final void l(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        bh5 bh5Var = this.a;
        if (bh5Var != null) {
            bh5Var.b.setData(list);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        bh5 bh5VarBind = bh5.bind(layoutInflater.inflate(R.layout.fragment_userpage_honor_gifts, viewGroup, false));
        bh5VarBind.getClass();
        this.a = bh5VarBind;
        return bh5VarBind.a;
    }

    public final void onDestroyView() {
        bh5 bh5Var = this.a;
        if (bh5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bh5Var.b.setJumpClick(null);
        super.onDestroyView();
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.d) {
            return;
        }
        this.d = true;
        List list = this.b;
        this.b = null;
        if (list == null || list.isEmpty()) {
            getMvpPresenter().t(((Number) this.e.getValue()).longValue(), this.c);
        } else {
            l(new ArrayList(CollectionsKt.J(list)));
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        this.c = getMvpPresenter().isMyself(((Number) this.e.getValue()).longValue());
        bh5 bh5Var = this.a;
        if (bh5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bh5Var.b.setJumpClick(new sfc(this, 18));
        bh5 bh5Var2 = this.a;
        if (bh5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        UserHomeGiftGallery userHomeGiftGallery = bh5Var2.b;
        CommonViewExtKt.visible(userHomeGiftGallery.c.a, this.c);
    }
}
package com.wooya.mobile.ui.family.fragment;

import com.wooya.mobile.R;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.family.adapter.FamilyHomeMembersAdapter;
import com.wooya.mobile.ui.family.presenter.FamilyPresenter;
import defpackage.d24;
import defpackage.l56;
import defpackage.ur4;
import defpackage.vr4;
import java.util.List;
import kotlin.Metadata;
import kotlin.a;
import kotlin.text.StringsKt;

@ev2(FamilyPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 * Domain Role Signals: FamilyHomeMembersAdapter, FamilyHomeMembersFragment, familyHomeMembersAdapter
 */
public final class FamilyHomeMembersFragment extends BaseMvpListFragment<FamilyHomeMembersAdapter, l56, FamilyPresenter> implements l56 {
    public final ta7 f = a.b(new d24(this, 21));
    public boolean g;

    public final BaseQuickAdapter W6() {
        FamilyHomeMembersAdapter familyHomeMembersAdapter = new FamilyHomeMembersAdapter();
        familyHomeMembersAdapter.setOnItemClickListener(new ur4(this));
        familyHomeMembersAdapter.setOnItemChildClickListener(new vr4(this));
        return familyHomeMembersAdapter;
    }

    public final void c7() {
        getMvpPresenter().j(((BaseMvpListFragment) this).e, ((Number) this.f.getValue()).longValue());
    }

    public final void e7(boolean z) {
        getMvpPresenter().j(((BaseMvpListFragment) this).e, ((Number) this.f.getValue()).longValue());
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraise(String str, boolean z) {
        str.getClass();
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        if (z) {
            toast(getString(R.string.cancel_attention_success));
        }
        FamilyHomeMembersAdapter familyHomeMembersAdapter = (FamilyHomeMembersAdapter) ((BaseMvpListFragment) this).c;
        Long lA0 = StringsKt.a0(str);
        familyHomeMembersAdapter.e(lA0 != null ? lA0.longValue() : 0L, false);
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraiseFaith(String str, String str2) {
        str2.getClass();
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        toast(str);
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onPraise(String str) {
        str.getClass();
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        toast(getString(R.string.attention_success_tip));
        FamilyHomeMembersAdapter familyHomeMembersAdapter = (FamilyHomeMembersAdapter) ((BaseMvpListFragment) this).c;
        Long lA0 = StringsKt.a0(str);
        familyHomeMembersAdapter.e(lA0 != null ? lA0.longValue() : 0L, true);
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onPraiseFaith(String str, String str2) {
        str2.getClass();
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        toast(str);
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.g) {
            return;
        }
        this.g = true;
        onReloadData();
    }

    @Override // defpackage.l56
    public final void q6(List list) {
        T6(list);
    }

    @Override // defpackage.l56
    public final void w3(long j) {
        dl6.S(getContext(), j);
    }

    public final void Y6() {
    }
}
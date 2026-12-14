package com.wooya.mobile.ui.club.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubMemberBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubMemberListBean;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.club.adapter.DynamicClubMembersAdapter;
import com.wooya.mobile.ui.club.fragment.DynamicClubMembersFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.j56;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 */
public final class DynamicClubMembersFragment extends BaseMvpListFragment<DynamicClubMembersAdapter, j56, DynamicPresenter> implements j56, bg4, arb, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public boolean f;
    public long g;
    public final ta7 h;
    public final ta7 i;
    public final ta7 j;

    public DynamicClubMembersFragment() {
        final int i = 0;
        this.h = a.b(new Function0(this) { // from class: p14
            public final /* synthetic */ DynamicClubMembersFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                DynamicClubMembersFragment dynamicClubMembersFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = dynamicClubMembersFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("type") : -1);
                    case 1:
                        Bundle arguments2 = dynamicClubMembersFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("clubId") : 0L);
                    default:
                        Bundle arguments3 = dynamicClubMembersFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelable("clubBean");
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.i = a.b(new Function0(this) { // from class: p14
            public final /* synthetic */ DynamicClubMembersFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                DynamicClubMembersFragment dynamicClubMembersFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = dynamicClubMembersFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("type") : -1);
                    case 1:
                        Bundle arguments2 = dynamicClubMembersFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("clubId") : 0L);
                    default:
                        Bundle arguments3 = dynamicClubMembersFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelable("clubBean");
                        }
                        return null;
                }
            }
        });
        final int i3 = 2;
        this.j = a.b(new Function0(this) { // from class: p14
            public final /* synthetic */ DynamicClubMembersFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                DynamicClubMembersFragment dynamicClubMembersFragment = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = dynamicClubMembersFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("type") : -1);
                    case 1:
                        Bundle arguments2 = dynamicClubMembersFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("clubId") : 0L);
                    default:
                        Bundle arguments3 = dynamicClubMembersFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelable("clubBean");
                        }
                        return null;
                }
            }
        });
    }

    public final BaseQuickAdapter W6() {
        DynamicClubMembersAdapter dynamicClubMembersAdapter = new DynamicClubMembersAdapter(g7());
        dynamicClubMembersAdapter.setOnItemClickListener(this);
        return dynamicClubMembersAdapter;
    }

    public final void c7() {
        this.g = 0L;
        int iG7 = g7();
        if (iG7 == -1) {
            getMvpPresenter().s(f7(), this.g);
            return;
        }
        if (iG7 == 0) {
            getMvpPresenter().m(0, ((BaseMvpListFragment) this).e, f7());
        } else if (iG7 == 1) {
            getMvpPresenter().m(1, ((BaseMvpListFragment) this).e, f7());
        }
    }

    public final void e7(boolean z) {
        if (z) {
            this.g = 0L;
        }
        int iG7 = g7();
        if (iG7 == -1) {
            getMvpPresenter().s(f7(), this.g);
            return;
        }
        if (iG7 == 0) {
            getMvpPresenter().m(0, ((BaseMvpListFragment) this).e, f7());
        } else if (iG7 == 1) {
            getMvpPresenter().m(1, ((BaseMvpListFragment) this).e, f7());
        }
    }

    public final long f7() {
        return ((Number) this.i.getValue()).longValue();
    }

    public final int g7() {
        return ((Number) this.h.getValue()).intValue();
    }

    public final Fragment getCustomNoDataFragment() {
        if (g7() != 0) {
            return super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.getCustomNoDataFragment();
        }
        DynamicClubBean dynamicClubBean = (DynamicClubBean) this.j.getValue();
        DynamicClubUserEmptyFragment dynamicClubUserEmptyFragment = new DynamicClubUserEmptyFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("clubBean", dynamicClubBean);
        dynamicClubUserEmptyFragment.setArguments(bundle);
        return dynamicClubUserEmptyFragment;
    }

    @Override // defpackage.j56
    public final void n2(DynamicClubMemberListBean dynamicClubMemberListBean) {
        this.g = dynamicClubMemberListBean != null ? dynamicClubMemberListBean.getLastId() : this.g;
        if (((BaseMvpListFragment) this).e == 1) {
            Bundle bundle = new Bundle();
            bundle.putInt("DynamicClubMembersFragment_RESULT_TYPE", g7());
            int iG7 = g7();
            if (iG7 == -1) {
                bundle.putInt("DynamicClubMembersFragment_RESULT_RESULT_COUNT", dynamicClubMemberListBean != null ? dynamicClubMemberListBean.getMemberCount() : 0);
            } else if (iG7 == 0) {
                bundle.putInt("DynamicClubMembersFragment_RESULT_RESULT_COUNT", dynamicClubMemberListBean != null ? dynamicClubMemberListBean.getNewCount() : 0);
            } else if (iG7 == 1) {
                bundle.putInt("DynamicClubMembersFragment_RESULT_RESULT_COUNT", dynamicClubMemberListBean != null ? dynamicClubMemberListBean.getExitCount() : 0);
            }
            Unit unit = Unit.a;
            getParentFragmentManager().f0(bundle, "DynamicClubMembersFragment_RESULT");
        }
        T6(dynamicClubMemberListBean != null ? dynamicClubMemberListBean.getList() : null);
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data;
        DynamicClubMemberBean dynamicClubMemberBean;
        DynamicClubMembersAdapter dynamicClubMembersAdapter = (DynamicClubMembersAdapter) ((BaseMvpListFragment) this).c;
        if (dynamicClubMembersAdapter == null || (data = dynamicClubMembersAdapter.getData()) == null || (dynamicClubMemberBean = (DynamicClubMemberBean) CollectionsKt.N(i, data)) == null) {
            return;
        }
        int i2 = UserInfoActivity.x;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        rv1.K(contextRequireContext, dynamicClubMemberBean.getUid());
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        if (this.f) {
            return;
        }
        this.f = true;
        onReloadData();
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }
}
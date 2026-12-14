package com.wooya.mobile.ui.family.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.text.TextUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.family.FamilyInvateMemberBean;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.family.adapter.FamilyInvateMembersAdapter;
import com.wooya.mobile.ui.family.fragment.FamilyInvateMemberListFragment;
import com.wooya.mobile.ui.family.presenter.FamilyPresenter;
import defpackage.js4;
import defpackage.ks4;
import defpackage.l56;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;

@ev2(FamilyPresenter.class)
public final class FamilyInvateMemberListFragment extends BaseMvpListFragment<FamilyInvateMembersAdapter, l56, FamilyPresenter> implements l56 {
    public final ta7 f;
    public final ta7 g;
    public boolean h;
    public String i;

    public FamilyInvateMemberListFragment() {
        final int i = 0;
        this.f = a.b(new Function0(this) { // from class: is4
            public final /* synthetic */ FamilyInvateMemberListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                FamilyInvateMemberListFragment familyInvateMemberListFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = familyInvateMemberListFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("fId") : 0L);
                    default:
                        Bundle arguments2 = familyInvateMemberListFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("type") : 0);
                }
            }
        });
        final int i2 = 1;
        this.g = a.b(new Function0(this) { // from class: is4
            public final /* synthetic */ FamilyInvateMemberListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                FamilyInvateMemberListFragment familyInvateMemberListFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = familyInvateMemberListFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("fId") : 0L);
                    default:
                        Bundle arguments2 = familyInvateMemberListFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("type") : 0);
                }
            }
        });
    }

    @Override // defpackage.l56
    public final void I4(List list) {
        T6(list);
    }

    public final BaseQuickAdapter W6() {
        ((Number) this.f.getValue()).longValue();
        FamilyInvateMembersAdapter familyInvateMembersAdapter = new FamilyInvateMembersAdapter(R.layout.item_family_invate_member);
        familyInvateMembersAdapter.setOnItemClickListener(new js4(this));
        familyInvateMembersAdapter.setOnItemChildClickListener(new ks4(this));
        return familyInvateMembersAdapter;
    }

    public final void c7() {
        getMvpPresenter().i(((Number) this.f.getValue()).longValue(), ((Number) this.g.getValue()).intValue(), ((BaseMvpListFragment) this).e, this.i);
    }

    public final void d7() {
        getMvpPresenter().i(((Number) this.f.getValue()).longValue(), ((Number) this.g.getValue()).intValue(), ((BaseMvpListFragment) this).e, this.i);
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.h) {
            return;
        }
        this.h = true;
        if (((Number) this.g.getValue()).intValue() == 4 && TextUtils.isEmpty(this.i)) {
            return;
        }
        R1();
    }

    @Override // defpackage.l56
    public final void r5(long j) {
        FamilyInvateMembersAdapter familyInvateMembersAdapter = (FamilyInvateMembersAdapter) ((BaseMvpListFragment) this).c;
        List data = familyInvateMembersAdapter.getData();
        data.getClass();
        Iterator it = data.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((FamilyInvateMemberBean) it.next()).getUid() == j) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            ((FamilyInvateMemberBean) familyInvateMembersAdapter.getData().get(i)).setStatus(2);
            familyInvateMembersAdapter.notifyItemChanged(i);
        }
    }
}
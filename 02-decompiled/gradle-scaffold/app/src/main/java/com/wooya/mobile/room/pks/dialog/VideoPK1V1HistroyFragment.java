package com.wooya.mobile.room.pks.dialog;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.pks.adapter.VideoPK1v1HistoryAdapter;
import com.wooya.mobile.room.presenter.video.PkViewPresenter;
import defpackage.b9d;
import defpackage.o66;
import java.util.ArrayList;
import kotlin.Metadata;

@ev2(PkViewPresenter.class)
public final class VideoPK1V1HistroyFragment extends BaseMvpListFragment<VideoPK1v1HistoryAdapter, o66, PkViewPresenter> implements o66 {
    public boolean f;
    public final ta7 g = kotlin.a.b(new b9d(this, 19));

    @Override // defpackage.o66
    public final void V4(ArrayList arrayList) {
        T6(arrayList);
    }

    public final BaseQuickAdapter W6() {
        return new VideoPK1v1HistoryAdapter();
    }

    public final void c7() {
        getMvpPresenter().g(((BaseMvpListFragment) this).e, ((Number) this.g.getValue()).longValue());
    }

    public final void d7() {
        getMvpPresenter().g(((BaseMvpListFragment) this).e, ((Number) this.g.getValue()).longValue());
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.f) {
            return;
        }
        this.f = true;
        getMvpPresenter().g(((BaseMvpListFragment) this).e, ((Number) this.g.getValue()).longValue());
    }
}
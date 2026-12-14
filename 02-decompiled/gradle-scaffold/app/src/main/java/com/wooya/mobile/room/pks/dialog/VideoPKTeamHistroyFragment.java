package com.wooya.mobile.room.pks.dialog;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.room.im.pks.RoomVideoTeamPkListBean;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.pks.adapter.VideoPKTeamHistoryAdapter;
import com.wooya.mobile.room.presenter.video.PkViewPresenter;
import defpackage.b9d;
import defpackage.o66;
import kotlin.Metadata;

@ev2(PkViewPresenter.class)
public final class VideoPKTeamHistroyFragment extends BaseMvpListFragment<VideoPKTeamHistoryAdapter, o66, PkViewPresenter> implements o66 {
    public long f;
    public boolean g;

    public VideoPKTeamHistroyFragment() {
        kotlin.a.b(new b9d(this, 20));
    }

    public final BaseQuickAdapter W6() {
        return new VideoPKTeamHistoryAdapter();
    }

    public final void c7() {
        this.f = 0L;
        getMvpPresenter().h(this.f);
    }

    @Override // defpackage.o66
    public final void e5(RoomVideoTeamPkListBean roomVideoTeamPkListBean) {
        T6(roomVideoTeamPkListBean != null ? roomVideoTeamPkListBean.getRecordVOS() : null);
        if (roomVideoTeamPkListBean != null) {
            this.f = roomVideoTeamPkListBean.getLastId();
        }
    }

    public final void e7(boolean z) {
        super.e7(z);
        if (z) {
            this.f = 0L;
        }
        getMvpPresenter().h(this.f);
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.g) {
            return;
        }
        this.g = true;
        getMvpPresenter().h(this.f);
    }
}
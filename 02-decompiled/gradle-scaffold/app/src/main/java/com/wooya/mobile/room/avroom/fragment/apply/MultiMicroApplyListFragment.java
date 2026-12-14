package com.wooya.mobile.room.avroom.fragment.apply;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.MicroApplyInfo;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.avroom.adapter.multi.MultiMicroApplyAdapter;
import com.wooya.mobile.room.presenter.video.VideoRoomDetailPresenter;
import defpackage.h76;
import java.util.List;
import kotlin.Metadata;

@ev2(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience
 * Domain Role Signals: MultiMicroApplyAdapter, MultiMicroApplyListFragment, multiMicroApplyAdapter
 */
public final class MultiMicroApplyListFragment extends BaseMvpListFragment<MultiMicroApplyAdapter, h76, VideoRoomDetailPresenter> implements h76, BaseQuickAdapter.OnItemChildClickListener {
    @Override // defpackage.h76
    public final void H6(List list) {
        S6(getString(R.string.no_people_apply_connect), R.mipmap.ic_multi_video_no_people_apply, list);
    }

    public final BaseQuickAdapter W6() {
        return new MultiMicroApplyAdapter(2);
    }

    public final void X6() {
        ((MultiMicroApplyAdapter) ((BaseMvpListFragment) this).c).setOnItemChildClickListener(this);
    }

    public final void Y6() {
        getMvpPresenter().O(((BaseMvpListFragment) this).e);
    }

    public final void a7() {
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        Bundle arguments = getArguments();
        long j = arguments != null ? arguments.getLong("roomId") : 0L;
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new MultiMicroApplyListFragment$initMyView$$inlined$observeRoomEvent$1(j, null, this), 1, (Object) null);
    }

    public final void c7() {
        getMvpPresenter().O(((BaseMvpListFragment) this).e);
    }

    public final void d7() {
        getMvpPresenter().O(((BaseMvpListFragment) this).e);
    }

    @Override // defpackage.h76
    public final void g1(int i) {
        MicroApplyInfo microApplyInfo;
        MultiMicroApplyAdapter multiMicroApplyAdapter = (MultiMicroApplyAdapter) ((BaseMvpListFragment) this).c;
        List data = multiMicroApplyAdapter.getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (microApplyInfo = (MicroApplyInfo) data.get(i)) == null) {
            return;
        }
        microApplyInfo.setHasOperator(true);
        multiMicroApplyAdapter.setData(i, microApplyInfo);
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MicroApplyInfo microApplyInfo;
        if (b7()) {
            return;
        }
        List data = ((MultiMicroApplyAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (microApplyInfo = (MicroApplyInfo) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_connect) {
            if (AvRoomDataManager.get().isHaveEmptyMicroOnMultiVideoRoom()) {
                getMvpPresenter().b0(microApplyInfo, i, true);
                return;
            } else {
                toast(getString(R.string.no_empty_mic));
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_reject) {
            getMvpPresenter().b0(microApplyInfo, i, false);
        }
    }
}
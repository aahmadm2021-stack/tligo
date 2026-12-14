package com.wooya.mobile.ui.widget.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.c;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.bean.MicroApplyInfo;
import com.tongdaxing.xchat_core.room.bean.RoomMicroApplyInfo;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.avroom.adapter.video.MicroApplyListAdapter;
import com.wooya.mobile.room.presenter.video.MicroApplyListPresenter;
import defpackage.b66;
import defpackage.iy7;
import defpackage.mm3;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(MicroApplyListPresenter.class)
public final class MicroApplyListDialog extends BaseMvpDialogFragment<b66, MicroApplyListPresenter> implements b66, BaseQuickAdapter.OnItemChildClickListener {
    public final ta7 i = kotlin.a.a(LazyThreadSafetyMode.NONE, new iy7(28));
    public mm3 j;
    public AppCompatTextView k;

    public final MicroApplyListAdapter U6() {
        return (MicroApplyListAdapter) this.i.getValue();
    }

    public final void V6(RoomMicroApplyInfo roomMicroApplyInfo) {
        Bundle arguments = getArguments();
        RoomEvent roomMicroApplyInfo2 = new RoomEvent(arguments != null ? arguments.getLong("roomId") : 0L).setEvent(57).setRoomMicroApplyInfo(roomMicroApplyInfo);
        roomMicroApplyInfo2.getClass();
        AppFlowBus.postRoomEvent(roomMicroApplyInfo2);
        if (roomMicroApplyInfo == null) {
            return;
        }
        String string = getString(R.string.link_to_micro_member_count, new Object[]{Integer.valueOf(roomMicroApplyInfo.getTotal())});
        string.getClass();
        mm3 mm3Var = this.j;
        if (mm3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        mm3Var.c.setText(string);
        U6().setNewData(roomMicroApplyInfo.getApplyList());
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return R.layout.dialog_micro_apply_list;
    }

    public final void initiate() {
        mm3 mm3Var = this.j;
        if (mm3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = mm3Var.a;
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this.a));
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(U6());
        MicroApplyListAdapter microApplyListAdapterU6 = U6();
        mm3 mm3Var2 = this.j;
        if (mm3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        microApplyListAdapterU6.setEmptyView(R.layout.layout_empty_micro_apply_list, mm3Var2.a);
        this.k = U6().getEmptyView().findViewById(R.id.tv_micro_apply_default);
        boolean isCanConnectMic = AvRoomDataManager.get().getIsCanConnectMic();
        mm3 mm3Var3 = this.j;
        if (mm3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        mm3Var3.b.setChecked(isCanConnectMic);
        AppCompatTextView appCompatTextView = this.k;
        if (appCompatTextView != null) {
            appCompatTextView.setText(getString(isCanConnectMic ? R.string.has_no_people_start_link_to_micro : R.string.can_not_link_to_micro));
        }
        MicroApplyListPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.b();
        }
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        Bundle arguments = getArguments();
        long j = arguments != null ? arguments.getLong("roomId") : 0L;
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new MicroApplyListDialog$initiate$$inlined$observeRoomEvent$1(j, null, this), 1, (Object) null);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = mm3.d;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        mm3 mm3Var = (mm3) hbe.inflateInternal(layoutInflater, R.layout.dialog_micro_apply_list, viewGroup, false, (Object) null);
        mm3Var.getClass();
        this.j = mm3Var;
        View root = mm3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onDestroyView() {
        U6().setOnItemChildClickListener((BaseQuickAdapter.OnItemChildClickListener) null);
        super.onDestroyView();
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MicroApplyInfo microApplyInfo;
        MicroApplyListPresenter mvpPresenter;
        baseQuickAdapter.getClass();
        view.getClass();
        List data = U6().getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (microApplyInfo = (MicroApplyInfo) data.get(i)) == null) {
            return;
        }
        int itemType = microApplyInfo.getItemType();
        if (itemType != 0) {
            if (itemType == 1 && R.id.iv_shut_down == view.getId() && getMvpPresenter() != null) {
                IMNetEaseManager.get().downMicroPhoneByUid(microApplyInfo.getUid(), (mi1) null);
                return;
            }
            return;
        }
        int id = view.getId();
        if (id == R.id.iv_accept) {
            MicroApplyListPresenter mvpPresenter2 = getMvpPresenter();
            if (mvpPresenter2 != null) {
                mvpPresenter2.a(microApplyInfo);
                return;
            }
            return;
        }
        if (id != R.id.iv_reject || (mvpPresenter = getMvpPresenter()) == null) {
            return;
        }
        mvpPresenter.c(microApplyInfo);
    }

    public final void onSetListener() {
        U6().setOnItemChildClickListener(this);
        mm3 mm3Var = this.j;
        if (mm3Var != null) {
            mm3Var.b.setOnCheckedChangeListener(new bz1(this, 1));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}
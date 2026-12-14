package com.wooya.mobile.room.egg.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.presenter.egg.IPlantRankListView;
import com.wooya.mobile.presenter.egg.PlantRankListPresenter;
import com.wooya.mobile.room.egg.adapter.PlantRankListAdapter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.t47;
import defpackage.yv9;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

@ev2(PlantRankListPresenter.class)
public final class PlantRankListFragment extends BaseMvpFragment<IPlantRankListView, PlantRankListPresenter> implements IPlantRankListView, RadioGroup.OnCheckedChangeListener, BaseQuickAdapter.OnItemClickListener {
    public long a;
    public t47 c;
    public int b = 1;
    public final ta7 d = a.a(LazyThreadSafetyMode.NONE, new yv9(0));

    public final int getRootLayoutId() {
        return R.layout.layout_egg_rank_list;
    }

    public final void initiate() {
        t47 t47Var = this.c;
        if (t47Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = t47Var.b;
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(((BaseMvpFragment) this).mContext));
        ta7 ta7Var = this.d;
        recyclerView.setAdapter((PlantRankListAdapter) ta7Var.getValue());
        recyclerView.setHasFixedSize(true);
        PlantRankListAdapter plantRankListAdapter = (PlantRankListAdapter) ta7Var.getValue();
        t47 t47Var2 = this.c;
        if (t47Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        plantRankListAdapter.setEmptyView(R.layout.layout_empty_view, t47Var2.b);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        this.a = roomInfo != null ? roomInfo.getRoomId() : 0L;
        getMvpPresenter().getRankList(this.a, this.b);
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = t47.c;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        t47 t47Var = (t47) hbe.inflateInternal(layoutInflater, R.layout.layout_egg_rank_list, viewGroup, false, (Object) null);
        t47Var.getClass();
        this.c = t47Var;
        View root = t47Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onCheckedChanged(RadioGroup radioGroup, int i) {
        radioGroup.getClass();
        if (i == R.id.rb_tab_day) {
            if (1 != this.b) {
                this.b = 1;
            }
        } else if (i == R.id.rb_tab_week) {
            if (2 != this.b) {
                this.b = 2;
            }
        } else if (i == R.id.rb_tab_all && 3 != this.b) {
            this.b = 3;
        }
        getMvpPresenter().getRankList(this.a, this.b);
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        UserInfo userInfo;
        List data = ((PlantRankListAdapter) this.d.getValue()).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (userInfo = (UserInfo) data.get(i)) == null) {
            return;
        }
        int i2 = UserInfoActivity.x;
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        rv1.K(context, userInfo.uid);
    }

    public final void onSetListener() {
        t47 t47Var = this.c;
        if (t47Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        t47Var.a.setOnCheckedChangeListener(this);
        ((PlantRankListAdapter) this.d.getValue()).setOnItemClickListener(this);
    }

    @Override // com.wooya.mobile.presenter.egg.IPlantRankListView
    public final void showRankList(List list) {
        ((PlantRankListAdapter) this.d.getValue()).setNewData(list);
    }
}
package com.wooya.mobile.room.egg.fragment;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.egg.IPlantRewardListView;
import com.wooya.mobile.presenter.egg.PlantRewardListPresenter;
import com.wooya.mobile.room.egg.adapter.PlantRewordListAdapter;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import java.util.List;
import kotlin.Metadata;

@ev2(PlantRewardListPresenter.class)
public final class MyPlantRewordFragment extends BaseMvpListFragment<PlantRewordListAdapter, IPlantRewardListView, PlantRewardListPresenter> implements IPlantRewardListView {
    public final boolean U6() {
        return false;
    }

    public final BaseQuickAdapter W6() {
        return new PlantRewordListAdapter();
    }

    public final void Y6() {
        getMvpPresenter().getPoundEggRewordRecord(((BaseMvpListFragment) this).e);
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugLinearLayoutManager(context, 1);
    }

    public final void c7() {
        getMvpPresenter().getPoundEggRewordRecord(((BaseMvpListFragment) this).e);
    }

    @Override // com.wooya.mobile.presenter.egg.IPlantRewardListView
    public final void onGetPoundEggRewordRecordSuccess(List list) {
        T6(list);
    }
}
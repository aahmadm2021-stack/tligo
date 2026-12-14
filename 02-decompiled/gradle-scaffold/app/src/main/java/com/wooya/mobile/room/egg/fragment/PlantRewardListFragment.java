package com.wooya.mobile.room.egg.fragment;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.egg.IPlantRewardListView;
import com.wooya.mobile.presenter.egg.PlantRewardListPresenter;
import com.wooya.mobile.room.egg.adapter.PlantRewardListAdapter;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import java.util.List;
import kotlin.Metadata;

@ev2(PlantRewardListPresenter.class)
public final class PlantRewardListFragment extends BaseMvpListFragment<PlantRewardListAdapter, IPlantRewardListView, PlantRewardListPresenter> implements IPlantRewardListView {
    public final boolean U6() {
        return false;
    }

    public final boolean V6() {
        return false;
    }

    public final BaseQuickAdapter W6() {
        return new PlantRewardListAdapter();
    }

    public final void Y6() {
        getMvpPresenter().getPoundEggGifts();
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugGridLayoutManager(context, 3);
    }

    @Override // com.wooya.mobile.presenter.egg.IPlantRewardListView
    public final void showPoundEggGifts(List list) {
        T6(list);
    }
}
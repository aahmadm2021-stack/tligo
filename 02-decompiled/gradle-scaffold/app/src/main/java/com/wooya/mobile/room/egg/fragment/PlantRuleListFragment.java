package com.wooya.mobile.room.egg.fragment;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.egg.IPlantBeanRuleListView;
import com.wooya.mobile.presenter.egg.PlantBeanRuleListPresenter;
import com.wooya.mobile.room.egg.adapter.PlantRuleListAdapter;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import kotlin.Metadata;

@ev2(PlantBeanRuleListPresenter.class)
public final class PlantRuleListFragment extends BaseMvpListFragment<PlantRuleListAdapter, IPlantBeanRuleListView, PlantBeanRuleListPresenter> implements IPlantBeanRuleListView {
    public final boolean U6() {
        return false;
    }

    public final boolean V6() {
        return false;
    }

    public final BaseQuickAdapter W6() {
        return new PlantRuleListAdapter();
    }

    public final void Y6() {
        getMvpPresenter().getRuleList();
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugLinearLayoutManager(context, 1);
    }

    public final void c7() {
        getMvpPresenter().getRuleList();
    }
}
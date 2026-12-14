package com.wooya.mobile.ui.me.user.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.medal.MedalInfo;
import com.tongdaxing.xchat_core.user.bean.medal.MedalWallInfoBean;
import com.tongdaxing.xchat_core.user.bean.medal.MedalWallListBean;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.adapter.MedalWallAdapter;
import com.wooya.mobile.ui.me.user.dialog.MedalInfoDetailDialog;
import com.wooya.mobile.ui.me.user.dialog.MedalWallInfoDetailDialog;
import defpackage.aod;
import defpackage.gs7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@ev2(MinePresenter.class)
public final class MedalWallListFragment extends BaseMvpListFragment<MedalWallAdapter, c66, MinePresenter> implements c66, BaseQuickAdapter.OnItemClickListener {
    public TextView f;
    public boolean g;
    public long h;
    public int i;

    public final boolean U6() {
        return false;
    }

    public final BaseQuickAdapter W6() {
        MedalWallAdapter medalWallAdapter = new MedalWallAdapter();
        if (this.i != 1) {
            TextView textViewInflate = View.inflate(getContext(), R.layout.fragment_medal_wall_head_empty, (ViewGroup) null);
            textViewInflate.getClass();
            medalWallAdapter.addHeaderView(textViewInflate);
            return medalWallAdapter;
        }
        TextView textViewInflate2 = View.inflate(getContext(), R.layout.fragment_medal_wall_head, (ViewGroup) null);
        textViewInflate2.getClass();
        TextView textView = textViewInflate2;
        this.f = textView;
        medalWallAdapter.addHeaderView(textView);
        return medalWallAdapter;
    }

    public final void X6() {
        ((MedalWallAdapter) ((BaseMvpListFragment) this).c).setOnItemClickListener(this);
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugGridLayoutManager(context, 2);
    }

    public final void c7() {
        if (this.i != 1) {
            getMvpPresenter().k(2, this.h);
            return;
        }
        getMvpPresenter().l(((BaseMvpListFragment) this).e, this.h);
    }

    public final void d7() {
        if (this.i != 1) {
            getMvpPresenter().k(2, this.h);
            return;
        }
        getMvpPresenter().l(((BaseMvpListFragment) this).e, this.h);
    }

    public final void f3(List list) {
        ArrayList arrayList;
        if (list != null) {
            arrayList = new ArrayList(z42.o(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MedalInfo medalInfo = (MedalInfo) it.next();
                medalInfo.getClass();
                aod aodVar = new aod();
                aodVar.e = medalInfo.getUrl();
                aodVar.f = medalInfo.getVggUrl();
                aodVar.j = medalInfo.isHave();
                aodVar.k = medalInfo.getName();
                aodVar.a = medalInfo.getId();
                aodVar.d = medalInfo.getGrade();
                arrayList.add(aodVar);
            }
        } else {
            arrayList = null;
        }
        S6(getString(R.string.medal_no_data), 0, arrayList);
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_medal_wall_list;
    }

    public final void onInitArguments(Bundle bundle) {
        this.h = bundle != null ? bundle.getLong("UID", 0L) : 0L;
        this.i = bundle != null ? bundle.getInt("TYPE", 0) : 0;
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        String str;
        List data = ((MedalWallAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        aod aodVar = (aod) CollectionsKt.N(i, data);
        if (aodVar == null) {
            return;
        }
        if (this.i == 1 && (str = aodVar.c) != null && str.length() != 0) {
            String str2 = aodVar.b;
            if (str2 == null) {
                str2 = UiStateKt.toastDefault;
            }
            Bundle bundleC = z6d.c("taskId", str2);
            MedalWallInfoDetailDialog medalWallInfoDetailDialog = new MedalWallInfoDetailDialog();
            medalWallInfoDetailDialog.setArguments(bundleC);
            showDialogFragment(medalWallInfoDetailDialog);
            return;
        }
        long j = this.h;
        int i2 = aodVar.a;
        int i3 = aodVar.d;
        Bundle bundleG = gs7.g(i2, "UID", "medalId", j);
        bundleG.putInt("grade", i3);
        MedalInfoDetailDialog medalInfoDetailDialog = new MedalInfoDetailDialog();
        medalInfoDetailDialog.setArguments(bundleG);
        showDialogFragment(medalInfoDetailDialog);
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.g) {
            return;
        }
        if (this.i == 1) {
            getMvpPresenter().l(((BaseMvpListFragment) this).e, this.h);
        } else {
            getMvpPresenter().k(2, this.h);
        }
        this.g = true;
    }

    public final void z5(MedalWallListBean medalWallListBean) {
        ArrayList arrayList;
        if (medalWallListBean != null) {
            List<MedalWallInfoBean> medalList = medalWallListBean.getMedalList();
            if (medalList != null) {
                arrayList = new ArrayList(z42.o(medalList, 10));
                for (MedalWallInfoBean medalWallInfoBean : medalList) {
                    medalWallInfoBean.getClass();
                    aod aodVar = new aod();
                    aodVar.a = medalWallInfoBean.getMedalId();
                    aodVar.b = medalWallInfoBean.getConfigTaskId();
                    aodVar.k = medalWallInfoBean.getMedalName();
                    aodVar.e = medalWallInfoBean.getUrl();
                    aodVar.f = medalWallInfoBean.getVggUrl();
                    aodVar.j = medalWallInfoBean.getStatus();
                    aodVar.i = medalWallInfoBean.getHave();
                    aodVar.h = medalWallInfoBean.getCurrentNum();
                    aodVar.g = medalWallInfoBean.getCompleteNum();
                    aodVar.c = medalWallInfoBean.getConfigTaskId();
                    arrayList.add(aodVar);
                }
            } else {
                arrayList = null;
            }
            S6(getString(R.string.medal_no_data), 0, arrayList);
            TextView textView = this.f;
            if (textView != null) {
                textView.setText(getString(R.string.medal_wall_list_total, new Object[]{Integer.valueOf(medalWallListBean.getNum()), Integer.valueOf(medalWallListBean.getTotalNum())}));
            }
        }
    }
}
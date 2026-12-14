package com.wooya.mobile.ui.home.fragment.live;

import com.wooya.mobile.R;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout;
import com.tongdaxing.xchat_core.constant.Constants;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.home.HomeRoom;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.presenter.home.HomePresenter;
import com.wooya.mobile.presenter.home.IHomeView;
import com.wooya.mobile.ui.home.adpater.LivePagerAttentionAdapter;
import com.wooya.mobile.ui.message.activity.AttentionListActivity;
import defpackage.en7;
import defpackage.fn7;
import defpackage.lp5;
import defpackage.mxa;
import defpackage.ym6;
import defpackage.zc5;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@ev2(HomePresenter.class)
public final class LivePagerAttentionStreamsFragment extends BaseMvpFragment<IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener {
    public zc5 a;
    public LivePagerAttentionAdapter b;
    public LivePagerAttentionAdapter c;
    public int d = 1;
    public final ta7 e = kotlin.a.a(LazyThreadSafetyMode.NONE, new lp5(this, 25));

    public static final Unit R6(LivePagerAttentionStreamsFragment livePagerAttentionStreamsFragment) {
        Context context = ((BaseMvpFragment) livePagerAttentionStreamsFragment).mContext;
        int i = AttentionListActivity.i;
        context.startActivity(new Intent(context, AttentionListActivity.class));
        return Unit.a;
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_live_pager_attention_streams;
    }

    public final void initiate() {
        zc5 zc5Var = this.a;
        if (zc5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = zc5Var.c;
        int i = 2;
        recyclerView.setLayoutManager(new LivePagerAttentionStreamsFragment$initiate$1$1(requireContext(), 2));
        LivePagerAttentionAdapter livePagerAttentionAdapter = new LivePagerAttentionAdapter();
        livePagerAttentionAdapter.setOnItemClickListener(this);
        this.b = livePagerAttentionAdapter;
        recyclerView.setAdapter(livePagerAttentionAdapter);
        int i2 = 1;
        recyclerView.setHasFixedSize(true);
        zc5 zc5Var2 = this.a;
        if (zc5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView2 = zc5Var2.d;
        LivePagerAttentionAdapter livePagerAttentionAdapter2 = new LivePagerAttentionAdapter();
        livePagerAttentionAdapter2.setOnItemClickListener(this);
        this.c = livePagerAttentionAdapter2;
        recyclerView2.setAdapter(livePagerAttentionAdapter2);
        recyclerView2.setLayoutManager(new LivePagerAttentionStreamsFragment$initiate$2$3(requireContext(), 2));
        recyclerView2.setHasFixedSize(true);
        zc5 zc5Var3 = this.a;
        if (zc5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SSPullToRefreshLayout sSPullToRefreshLayout = zc5Var3.e;
        sSPullToRefreshLayout.setRefreshing(true);
        HomePresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.getClass();
        int i3 = 0;
        HomePresenter.getRoomAttention$default(mvpPresenter, 0, 1, (Object) null);
        sSPullToRefreshLayout.setOnRefreshListener(new ym6(this, i));
        zc5 zc5Var4 = this.a;
        if (zc5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setThrottleClickListener(zc5Var4.b, new en7(this, i3));
        zc5 zc5Var5 = this.a;
        if (zc5Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setThrottleClickListener(zc5Var5.a.b, new en7(this, i2));
        zc5 zc5Var6 = this.a;
        if (zc5Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = zc5Var6.a.c;
        CommonViewExtKt.setThrottleClickListener(appCompatImageView, new fn7(this, appCompatImageView, i3));
        if (ef6.f == null) {
            synchronized (ef6.class) {
                try {
                    if (ef6.f == null) {
                        ef6.f = new ef6();
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ef6.f.getClass();
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = zc5.f;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        zc5 zc5Var = (zc5) hbe.inflateInternal(layoutInflater, R.layout.fragment_live_pager_attention_streams, viewGroup, false, (Object) null);
        zc5Var.getClass();
        this.a = zc5Var;
        View root = zc5Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onGetHomeAttentionRecommendListResult(List list) {
        if (Constants.SHOW_RECOMMEND_ROOM.booleanValue() && list != null && !list.isEmpty()) {
            LivePagerAttentionAdapter livePagerAttentionAdapter = this.c;
            if (livePagerAttentionAdapter == null) {
                Intrinsics.h("_recommendAdapter");
                throw null;
            }
            livePagerAttentionAdapter.setNewData(list);
        }
        zc5 zc5Var = this.a;
        if (zc5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = zc5Var.a.c;
        ((ObjectAnimator) this.e.getValue()).end();
        appCompatImageView.setEnabled(true);
    }

    public final void onHomeAttentionListSuccess(List list, List list2) {
        list.getClass();
        zc5 zc5Var = this.a;
        if (zc5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        zc5Var.e.setRefreshing(false);
        LivePagerAttentionAdapter livePagerAttentionAdapter = this.b;
        if (livePagerAttentionAdapter == null) {
            Intrinsics.h("_attentionAdapter");
            throw null;
        }
        livePagerAttentionAdapter.setNewData(list);
        if (list2 == null || list2.isEmpty()) {
            zc5 zc5Var2 = this.a;
            if (zc5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(zc5Var2.a.a);
            zc5 zc5Var3 = this.a;
            if (zc5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(zc5Var3.d);
        } else {
            zc5 zc5Var4 = this.a;
            if (zc5Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(zc5Var4.a.a);
            zc5 zc5Var5 = this.a;
            if (zc5Var5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(zc5Var5.d);
        }
        LivePagerAttentionAdapter livePagerAttentionAdapter2 = this.c;
        if (livePagerAttentionAdapter2 != null) {
            livePagerAttentionAdapter2.setNewData(list2);
        } else {
            Intrinsics.h("_recommendAdapter");
            throw null;
        }
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        baseQuickAdapter.getClass();
        List data = baseQuickAdapter.getData();
        data.getClass();
        if (i < 0 || i >= data.size()) {
            data = null;
        }
        if (data != null) {
            Object obj = data.get(i);
            if (((HomeRoom) obj).itemType != 0) {
                obj = null;
            }
            HomeRoom homeRoom = (HomeRoom) obj;
            if (homeRoom != null) {
                LivePagerAttentionAdapter livePagerAttentionAdapter = this.b;
                if (livePagerAttentionAdapter == null) {
                    Intrinsics.h("_attentionAdapter");
                    throw null;
                }
                boolean zEquals = baseQuickAdapter.equals(livePagerAttentionAdapter);
                Context context = ((BaseMvpFragment) this).mContext;
                if (zEquals) {
                    context.getClass();
                    List data2 = baseQuickAdapter.getData();
                    data2.getClass();
                    long uid = homeRoom.getUid();
                    context.getClass();
                    mxa.h(context, data2, uid, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_ATTENTION(), null);
                    return;
                }
                context.getClass();
                List data3 = baseQuickAdapter.getData();
                data3.getClass();
                long uid2 = homeRoom.getUid();
                context.getClass();
                mxa.h(context, data3, uid2, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_RECOMMEND(), null);
            }
        }
    }
}
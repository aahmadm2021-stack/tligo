package com.wooya.mobile.ui.rank.activity;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.rank.HourRankBean;
import com.tongdaxing.xchat_core.rank.HourRankListBean;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.avroom.adapter.func.RoomHourRankListAdapter;
import com.wooya.mobile.room.presenter.video.PkViewPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.rank.activity.HourRankFragment;
import defpackage.lt0;
import defpackage.mxa;
import defpackage.o66;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;

@ev2(PkViewPresenter.class)
public final class HourRankFragment extends BaseMvpListFragment<RoomHourRankListAdapter, o66, PkViewPresenter> implements o66, BaseQuickAdapter.OnItemClickListener {
    public boolean f;
    public final ta7 g;
    public final ta7 h;
    public final ta7 i;
    public final ta7 j;
    public TextView k;
    public View l;
    public long m;
    public HourRankBean n;
    public HourRankBean o;
    public HourRankBean p;
    public boolean q;
    public final lt0 r;

    public HourRankFragment() {
        final int i = 0;
        this.g = a.b(new Function0(this) { // from class: v26
            public final /* synthetic */ HourRankFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                HourRankFragment hourRankFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = hourRankFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    case 1:
                        Bundle arguments2 = hourRankFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("roomType") : 0);
                    case 2:
                        Bundle arguments3 = hourRankFragment.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isNow") : false);
                    default:
                        Bundle arguments4 = hourRankFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("isUser") : false);
                }
            }
        });
        final int i2 = 1;
        this.h = a.b(new Function0(this) { // from class: v26
            public final /* synthetic */ HourRankFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                HourRankFragment hourRankFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = hourRankFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    case 1:
                        Bundle arguments2 = hourRankFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("roomType") : 0);
                    case 2:
                        Bundle arguments3 = hourRankFragment.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isNow") : false);
                    default:
                        Bundle arguments4 = hourRankFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("isUser") : false);
                }
            }
        });
        final int i3 = 2;
        this.i = a.b(new Function0(this) { // from class: v26
            public final /* synthetic */ HourRankFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                HourRankFragment hourRankFragment = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = hourRankFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    case 1:
                        Bundle arguments2 = hourRankFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("roomType") : 0);
                    case 2:
                        Bundle arguments3 = hourRankFragment.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isNow") : false);
                    default:
                        Bundle arguments4 = hourRankFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("isUser") : false);
                }
            }
        });
        final int i4 = 3;
        this.j = a.b(new Function0(this) { // from class: v26
            public final /* synthetic */ HourRankFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                HourRankFragment hourRankFragment = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = hourRankFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    case 1:
                        Bundle arguments2 = hourRankFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("roomType") : 0);
                    case 2:
                        Bundle arguments3 = hourRankFragment.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isNow") : false);
                    default:
                        Bundle arguments4 = hourRankFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("isUser") : false);
                }
            }
        });
        lt0 lt0Var = new lt0(Looper.getMainLooper(), i3);
        lt0Var.b = new WeakReference(this);
        this.r = lt0Var;
    }

    @Override // defpackage.o66
    public final void M3(HourRankListBean hourRankListBean) {
        T6(hourRankListBean != null ? hourRankListBean.getRanks() : null);
        this.n = hourRankListBean != null ? hourRankListBean.getLeftTop() : null;
        this.o = hourRankListBean != null ? hourRankListBean.getRightTop() : null;
        this.p = hourRankListBean != null ? hourRankListBean.getMyself() : null;
        HourRankActivity activity = getActivity();
        HourRankActivity hourRankActivity = activity instanceof HourRankActivity ? activity : null;
        if (hourRankActivity != null) {
            hourRankActivity.X0(this.n, this.o);
        }
        FragmentActivity activity2 = getActivity();
        HourRankActivity hourRankActivity2 = activity2 instanceof HourRankActivity ? (HourRankActivity) activity2 : null;
        if (hourRankActivity2 != null) {
            hourRankActivity2.R0(this.p);
        }
        if (hourRankListBean != null) {
            if (hourRankListBean.getCountDown() <= 0 || !((Boolean) this.i.getValue()).booleanValue()) {
                this.m = 0L;
                g7(false);
            } else {
                this.m = ((long) hourRankListBean.getCountDown()) * 1000;
                g7(true);
            }
        }
        this.q = false;
    }

    public final boolean U6() {
        return false;
    }

    public final BaseQuickAdapter W6() {
        RoomHourRankListAdapter roomHourRankListAdapter = new RoomHourRankListAdapter(f7() == 3);
        roomHourRankListAdapter.setOnItemClickListener(this);
        return roomHourRankListAdapter;
    }

    public final void c7() {
        int i;
        if (this.q) {
            return;
        }
        PkViewPresenter mvpPresenter = getMvpPresenter();
        boolean z = !((Boolean) this.i.getValue()).booleanValue();
        int i2 = 3;
        boolean z2 = f7() != 3;
        if (((Boolean) this.j.getValue()).booleanValue()) {
            i = i2;
        } else if (f7() == 3) {
            i2 = 2;
            i = i2;
        } else {
            i = 1;
        }
        mvpPresenter.b(((Number) this.g.getValue()).longValue(), i, z, z2);
        this.q = true;
    }

    public final void d7() {
        int i;
        if (this.q) {
            return;
        }
        PkViewPresenter mvpPresenter = getMvpPresenter();
        boolean z = !((Boolean) this.i.getValue()).booleanValue();
        int i2 = 3;
        boolean z2 = f7() != 3;
        if (((Boolean) this.j.getValue()).booleanValue()) {
            i = i2;
        } else if (f7() == 3) {
            i2 = 2;
            i = i2;
        } else {
            i = 1;
        }
        mvpPresenter.b(((Number) this.g.getValue()).longValue(), i, z, z2);
        this.q = true;
    }

    public final void e7(boolean z) {
        d7();
    }

    public final int f7() {
        return ((Number) this.h.getValue()).intValue();
    }

    public final void g7(boolean z) {
        lt0 lt0Var = this.r;
        lt0Var.removeCallbacksAndMessages((Object) null);
        TextView textView = this.k;
        if (!z) {
            if (textView != null) {
                textView.setText(BasicConfig.INSTANCE.getAppContext().getResources().getString(R.string.rank_list_item_countdown, new Object[]{"0"}));
            }
            View view = this.l;
            if (view != null) {
                CommonViewExtKt.setGone(view);
            }
            lt0Var.removeCallbacksAndMessages((Object) null);
            return;
        }
        if (textView != null) {
            textView.setText(BasicConfig.INSTANCE.getAppContext().getResources().getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToMS(this.m)}));
        }
        lt0Var.sendMessageDelayed(Message.obtain(lt0Var), 1000L);
        View view2 = this.l;
        if (view2 != null) {
            CommonViewExtKt.setVisible(view2);
        }
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_hour_rank;
    }

    public final void onDestroyView() {
        this.r.removeCallbacksAndMessages((Object) null);
        super.onDestroyView();
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HourRankBean hourRankBean;
        List data = ((RoomHourRankListAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (hourRankBean = (HourRankBean) data.get(i)) == null) {
            return;
        }
        if (hourRankBean.getInRoom()) {
            Context context = ((BaseMvpFragment) this).mContext;
            context.getClass();
            mxa.o(context, hourRankBean.getUid(), hourRankBean.getRoomType(), hourRankBean.getUserHead(), 0, 112);
        } else {
            int i2 = UserInfoActivity.x;
            Context context2 = ((BaseMvpFragment) this).mContext;
            context2.getClass();
            rv1.K(context2, hourRankBean.getUid());
        }
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.f) {
            return;
        }
        this.f = true;
        c7();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        this.k = view.findViewById(R.id.tv_countdown);
        this.l = view.findViewById(R.id.llDown);
    }
}
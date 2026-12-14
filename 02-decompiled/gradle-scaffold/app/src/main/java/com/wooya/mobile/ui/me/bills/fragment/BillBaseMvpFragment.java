package com.wooya.mobile.ui.me.bills.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jzxiang.pickerview.TimePickerDialog;
import com.netease.nim.uikit.common.util.sys.ScreenUtil;
import com.tongdaxing.xchat_core.bills.BaseBillInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.me.bills.adapter.BillBaseAdapter;
import com.wooya.mobile.ui.me.bills.adapter.BillFilterPopupItemAdapter;
import com.wooya.mobile.ui.me.bills.fragment.BillBaseMvpFragment;
import com.wooya.mobile.ui.me.wallet.presenter.ChargePresenter;
import defpackage.a21;
import defpackage.b21;
import defpackage.b2a;
import defpackage.ha;
import defpackage.wq0;
import defpackage.xy0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Ref;

public abstract class BillBaseMvpFragment<V extends BaseBillInfo, T extends BillBaseAdapter<V>> extends BaseMvpListFragment<T, v46, ChargePresenter> implements lc9, v46 {
    public boolean f;
    public AppCompatImageView g;
    public AppCompatImageView h;
    public long i = System.currentTimeMillis();
    public final ta7 j = a.a(LazyThreadSafetyMode.NONE, new ha(this, 24));
    public final HashMap k = new HashMap();
    public final BillFilterPopupItemAdapter l = new BillFilterPopupItemAdapter();
    public tb4 m;

    public final void R6() {
        RecyclerView recyclerView = ((BaseMvpListFragment) this).b;
        b2a b2aVar = new b2a(new chf(this, 19));
        b2aVar.b = n10.I(((BaseMvpFragment) this).mContext, 45.0f);
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        b2aVar.c = !iff.Q(context);
        int color = ((BaseMvpFragment) this).mContext.getColor(R.color.colorPrimaryDark);
        b2aVar.a = color;
        b2aVar.e.setColor(color);
        recyclerView.addItemDecoration(b2aVar);
    }

    public final void X6() {
        ((BaseMvpListFragment) this).b.addOnScrollListener(new b21(this));
    }

    public final void a7() {
        AppCompatImageView appCompatImageViewFindViewById = ((BaseMvpFragment) this).mView.findViewById(R.id.iv_go_today);
        appCompatImageViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: w11
            public final void onClick(View view) {
                BillBaseMvpFragment billBaseMvpFragment = this.a;
                ((BaseMvpListFragment) billBaseMvpFragment).e = 1;
                billBaseMvpFragment.i = System.currentTimeMillis();
                ((BaseMvpListFragment) billBaseMvpFragment).b.smoothScrollToPosition(0);
                ((BaseMvpListFragment) billBaseMvpFragment).a.setRefreshing(true);
                billBaseMvpFragment.onLazyLoadData();
            }
        });
        this.g = appCompatImageViewFindViewById;
        ((BaseMvpFragment) this).mView.findViewById(R.id.tv_date).setOnClickListener(new View.OnClickListener() { // from class: x11
            public final void onClick(View view) {
                BillBaseMvpFragment billBaseMvpFragment = this.a;
                Object value = billBaseMvpFragment.j.getValue();
                value.getClass();
                kt9 kt9Var = ((w9d) value).a;
                TimePickerDialog timePickerDialog = new TimePickerDialog();
                timePickerDialog.a = kt9Var;
                timePickerDialog.show(billBaseMvpFragment.getChildFragmentManager(), "year_month_day");
            }
        });
        this.h = ((BaseMvpFragment) this).mView.findViewById(R.id.iv_filter);
        if (f7() == null) {
            CommonViewExtKt.setGone(this.h);
        }
        AppCompatImageView appCompatImageView = this.h;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: y11
                public final void onClick(View view) {
                    this.a.i7();
                }
            });
        }
    }

    public List f7() {
        return null;
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_bill_base;
    }

    public final void h7(Map map) {
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add((Long) this.k.put(entry.getKey(), entry.getValue()));
            }
        }
    }

    public final void i7() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List listF7 = f7();
        if (listF7 == null) {
            return;
        }
        objectRef.element = listF7;
        tb4 tb4Var = this.m;
        if (tb4Var == null) {
            int height = ((BaseMvpFragment) this).mView.findViewById(R.id.sp).getHeight();
            int width = ((BaseMvpFragment) this).mView.findViewById(R.id.sp).getWidth() - requireContext().getResources().getDimensionPixelOffset(R.dimen.dp_28);
            Context context = getContext();
            tb4 tb4Var2 = new tb4(context);
            tb4Var2.g = R.anim.anim_none;
            int i = ScreenUtil.screenWidth;
            tb4Var2.c = null;
            tb4Var2.d = R.layout.dialog_popup_bill_filter;
            tb4Var2.e = i;
            tb4Var2.f = height;
            tb4Var2.j = true;
            tb4Var2.c();
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            RecyclerView recyclerViewF = tb4Var2.f(R.id.rv);
            objectRef2.element = recyclerViewF;
            recyclerViewF.setLayoutManager(new GridLayoutManager(context, 3));
            RecyclerView recyclerView = (RecyclerView) objectRef2.element;
            BillFilterPopupItemAdapter billFilterPopupItemAdapter = this.l;
            recyclerView.setAdapter(billFilterPopupItemAdapter);
            ((RecyclerView) objectRef2.element).addItemDecoration(new wq0(width, context.getResources().getDimension(R.dimen.dp_107), context.getResources().getDimension(R.dimen.dp_24)));
            billFilterPopupItemAdapter.setNewData((List) objectRef.element);
            billFilterPopupItemAdapter.setOnItemClickListener(new rx0(this, 1, objectRef, objectRef2));
            tb4Var2.f(R.id.v_back).setOnClickListener(new View.OnClickListener() { // from class: z11
                public final void onClick(View view) {
                    tb4 tb4Var3 = this.a.m;
                    if (tb4Var3 != null) {
                        tb4Var3.d();
                    }
                }
            });
            tb4Var2.q = new xy0(tb4Var2, 10);
            tb4Var2.h = new a21(tb4Var2, 0);
            this.m = tb4Var2;
            tb4Var = tb4Var2;
        }
        tb4Var.i(2, ((BaseMvpFragment) this).mView.findViewById(R.id.iv_filter));
    }

    public final void onDestroyView() {
        Object value = this.j.getValue();
        value.getClass();
        ((w9d) value).a.p = null;
        RecyclerView recyclerView = ((BaseMvpListFragment) this).b;
        if (recyclerView != null) {
            recyclerView.clearOnScrollListeners();
        }
        this.k.clear();
        super.onDestroyView();
    }

    public final void q4(long j) {
        ((BaseMvpListFragment) this).e = 1;
        Calendar calendar = Calendar.getInstance();
        if (j > calendar.getTimeInMillis()) {
            this.i = calendar.getTimeInMillis();
        } else {
            this.i = j;
        }
        ((BaseMvpListFragment) this).a.setRefreshing(true);
        onLazyLoadData();
    }

    public void g7(int i) {
    }
}
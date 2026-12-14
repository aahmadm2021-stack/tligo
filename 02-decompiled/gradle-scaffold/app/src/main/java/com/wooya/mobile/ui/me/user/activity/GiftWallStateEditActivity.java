package com.wooya.mobile.ui.me.user.activity;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.user.bean.naming.GiftWallInfo;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.activity.GiftWallStateEditActivity;
import com.wooya.mobile.ui.me.user.adapter.GiftWallAdapter;
import defpackage.ae;
import defpackage.at5;
import defpackage.dr4;
import defpackage.lp5;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId
 */
public final class GiftWallStateEditActivity extends BaseMvpActivity<c66, MinePresenter> implements c66, BaseQuickAdapter.OnItemClickListener {
    public static final /* synthetic */ int e = 0;
    public ae c;
    public final ta7 d = kotlin.a.a(LazyThreadSafetyMode.NONE, new lp5(this, 10));

    public final GiftWallAdapter L0() {
        return (GiftWallAdapter) this.d.getValue();
    }

    public final void i2() {
        setResult(-1);
        finish();
    }

    public final void l(List list) {
        ae aeVar = this.c;
        if (aeVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        aeVar.c.setRefreshing(false);
        L0().setNewData(list);
        ae aeVar2 = this.c;
        if (aeVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatCheckBox appCompatCheckBox = aeVar2.a;
        GiftWallAdapter giftWallAdapterL0 = L0();
        appCompatCheckBox.setChecked(giftWallAdapterL0.b == giftWallAdapterL0.getItemCount());
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ae aeVarInflate = ae.inflate(getLayoutInflater());
        aeVarInflate.getClass();
        this.c = aeVarInflate;
        setContentView(aeVarInflate.getRoot());
        ae aeVar = this.c;
        if (aeVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = aeVar.d;
        appToolBar.getClass();
        back(appToolBar);
        ae aeVar2 = this.c;
        if (aeVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        aeVar2.c.setEnabled(false);
        ae aeVar3 = this.c;
        if (aeVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        aeVar3.c.setRefreshing(true);
        ae aeVar4 = this.c;
        if (aeVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = aeVar4.b;
        recyclerView.setLayoutManager(new NoBugGridLayoutManager(this, 4));
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.setAdapter(L0());
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new at5(recyclerView));
        getMvpPresenter().t(getMvpPresenter().getCurrentUserId(), true);
        ae aeVar5 = this.c;
        if (aeVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        aeVar5.d.setOnRightTitleClickListener(new dr4(this, 9));
        ae aeVar6 = this.c;
        if (aeVar6 != null) {
            aeVar6.a.setOnClickListener(new View.OnClickListener() { // from class: zs5
                public final void onClick(View view) {
                    int i = GiftWallStateEditActivity.e;
                    GiftWallStateEditActivity giftWallStateEditActivity = this.a;
                    GiftWallAdapter giftWallAdapterL0 = giftWallStateEditActivity.L0();
                    ae aeVar7 = giftWallStateEditActivity.c;
                    if (aeVar7 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    boolean zIsChecked = aeVar7.a.isChecked();
                    if (giftWallAdapterL0.getData().isEmpty()) {
                        return;
                    }
                    Iterator it = giftWallAdapterL0.getData().iterator();
                    while (it.hasNext()) {
                        ((GiftWallInfo) it.next()).hiddenGiftStateChanged(zIsChecked);
                    }
                    giftWallAdapterL0.b = zIsChecked ? giftWallAdapterL0.getItemCount() : 0;
                    giftWallAdapterL0.notifyItemRangeChanged(0, giftWallAdapterL0.getItemCount(), "ITEM_CHANGED");
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        GiftWallInfo giftWallInfo;
        GiftWallAdapter giftWallAdapterL0 = L0();
        List data = giftWallAdapterL0.getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data != null && (giftWallInfo = (GiftWallInfo) data.get(i)) != null) {
            giftWallInfo.hiddenGiftStateChanged();
            giftWallAdapterL0.notifyItemChanged(i, "ITEM_CHANGED");
            boolean zIsHiddenGift = giftWallInfo.isHiddenGift();
            int i2 = giftWallAdapterL0.b;
            if (zIsHiddenGift) {
                giftWallAdapterL0.b = i2 + 1;
            } else {
                giftWallAdapterL0.b = i2 - 1;
            }
        }
        ae aeVar = this.c;
        if (aeVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatCheckBox appCompatCheckBox = aeVar.a;
        GiftWallAdapter giftWallAdapterL1 = L0();
        appCompatCheckBox.setChecked(giftWallAdapterL1.b == giftWallAdapterL1.getItemCount());
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
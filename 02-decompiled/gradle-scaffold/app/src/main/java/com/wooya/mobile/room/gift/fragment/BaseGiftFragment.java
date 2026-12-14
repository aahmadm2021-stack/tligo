package com.wooya.mobile.room.gift.fragment;

import android.util.SparseArray;
import cc.taylorzhang.fragmentvisibility.VisibilityFragment;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.user.bean.user.GiftPagerSelectorInfo;
import defpackage.zq5;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public abstract class BaseGiftFragment extends VisibilityFragment {
    public static final /* synthetic */ kx6[] d = {new MutablePropertyReference1Impl(BaseGiftFragment.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/gift/adapter/GiftPagerListItemAdapterDelegate;", 0)};
    public final WeakReferenceDelegate c;

    public BaseGiftFragment() {
        super(0);
        this.c = new WeakReferenceDelegate();
    }

    public abstract GiftInfo W6();

    public final zq5 X6() {
        return (zq5) this.c.getValue(this, d[0]);
    }

    public final void b7(zq5 zq5Var) {
        this.c.setValue(this, d[0], zq5Var);
    }

    public void onDestroyView() {
        b7(null);
        super.onDestroyView();
    }

    public void Z6(boolean z) {
    }

    public void a7(String str) {
    }

    public void d7(GiftPagerSelectorInfo giftPagerSelectorInfo) {
    }

    public void e7(SparseArray sparseArray) {
    }

    public void Y6(boolean z, boolean z2) {
    }

    public void c7(int i, int i2, int i3) {
    }
}
package com.wooya.mobile.ui.me.shopping.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.ext.StringExtKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.dress.DressDisCountBean;
import com.tongdaxing.xchat_core.user.bean.dress.DressTabBean;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.ui.me.shopping.dialog.StoreBuyConfirmDialog;
import com.wooya.mobile.ui.me.shopping.dialog.StoreGiveSelectDialog;
import com.wooya.mobile.ui.me.shopping.dialog.StoreGradleSelectDialog;
import com.wooya.mobile.ui.me.shopping.dialog.StoreProductDetailDialog;
import com.wooya.mobile.ui.me.shopping.view.StoreDisCountView;
import defpackage.i56;
import defpackage.lo3;
import defpackage.mod;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(DressUpPresenter.class)
public final class StoreGradleSelectDialog extends BaseMvpDialogFragment<i56, DressUpPresenter> implements i56 {
    public lo3 i;
    public mod j;
    public boolean k = true;

    @Override // defpackage.i56
    public final void Y4() {
        pia.R(this, 6);
    }

    @Override // defpackage.i56
    public final void Z1(mod modVar) {
        getParentFragmentManager().f0(new Bundle(), "TYPE_BUY_SUCCESS");
        dismiss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        lo3 lo3VarBind = lo3.bind(layoutInflater.inflate(R.layout.dialog_stroe_gradle_select, viewGroup, false));
        lo3VarBind.getClass();
        this.i = lo3VarBind;
        FrameLayout frameLayout = lo3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getChildFragmentManager().g0("TYPE_BUY_SUCCESS", this, new ptb(this, 22));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Code duplicated, block: B:28:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:68:0x0143  */
    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        int imageResId;
        lo3 lo3Var;
        Integer intOrNull;
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.j = (mod) lff.r(arguments, "data", mod.class);
        }
        final mod modVar = this.j;
        if (modVar != null) {
            if (TextUtils.isEmpty(modVar.getSvgaUrl())) {
                imageResId = modVar.getImageResId();
                lo3Var = this.i;
                if (imageResId != 0) {
                    if (lo3Var != null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    com.tongdaxing.erban.libcommon.glide.a.s(lo3Var.f, Integer.valueOf(modVar.getImageResId()));
                } else {
                    if (lo3Var != null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    com.tongdaxing.erban.libcommon.glide.a.q(lo3Var.f, modVar.getImageUrl());
                }
            } else {
                int storeType = modVar.getStoreType();
                DressTabBean.Companion companion = DressTabBean.Companion;
                if (storeType == companion.getTAB_TYPE_HEADWEAR() || modVar.getStoreType() == companion.getTAB_ROOM_MIC_WAVE() || modVar.getStoreType() == companion.getTAB_ROOM_ENTER() || modVar.getStoreType() == companion.getTAB_ROOM_CARD()) {
                    lo3 lo3Var2 = this.i;
                    if (lo3Var2 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    a9b.d(lo3Var2.h, StringExtKt.toDecrypt(modVar.getSvgaUrl()));
                    Unit unit = Unit.a;
                } else {
                    imageResId = modVar.getImageResId();
                    lo3Var = this.i;
                    if (imageResId != 0) {
                        if (lo3Var != null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        com.tongdaxing.erban.libcommon.glide.a.s(lo3Var.f, Integer.valueOf(modVar.getImageResId()));
                    } else {
                        if (lo3Var != null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        com.tongdaxing.erban.libcommon.glide.a.q(lo3Var.f, modVar.getImageUrl());
                    }
                }
            }
            lo3 lo3Var3 = this.i;
            if (lo3Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            lo3Var3.e.setOnClickListener(new View.OnClickListener() { // from class: zac
                public final void onClick(View view2) {
                    mod modVar2 = modVar;
                    modVar2.getClass();
                    StoreProductDetailDialog storeProductDetailDialog = new StoreProductDetailDialog();
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelable("data", modVar2);
                    storeProductDetailDialog.setArguments(bundle2);
                    a0 childFragmentManager = this.getChildFragmentManager();
                    childFragmentManager.getClass();
                    storeProductDetailDialog.show(childFragmentManager, "StoreProductDetailDialog");
                }
            });
            lo3 lo3Var4 = this.i;
            if (lo3Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            lo3Var4.g.setOnClickListener(new View.OnClickListener() { // from class: abc
                public final void onClick(View view2) {
                    boolean z;
                    StoreGradleSelectDialog storeGradleSelectDialog = this.a;
                    boolean z2 = storeGradleSelectDialog.k;
                    lo3 lo3Var5 = storeGradleSelectDialog.i;
                    if (z2) {
                        if (lo3Var5 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        lo3Var5.d.setImageResource(R.mipmap.ic_store_dialog_gradle_select_normal);
                        z = false;
                    } else {
                        if (lo3Var5 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        lo3Var5.d.setImageResource(R.mipmap.ic_store_dialog_gradle_select_check);
                        z = true;
                    }
                    storeGradleSelectDialog.k = z;
                }
            });
            lo3 lo3Var5 = this.i;
            if (lo3Var5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            lo3Var5.c.setOnClickListener(new View.OnClickListener() { // from class: bbc
                public final void onClick(View view2) {
                    mod modVar2 = modVar;
                    modVar2.getClass();
                    StoreGiveSelectDialog storeGiveSelectDialog = new StoreGiveSelectDialog();
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelable("data", modVar2);
                    storeGiveSelectDialog.setArguments(bundle2);
                    storeGiveSelectDialog.show(this.getChildFragmentManager(), "StoreGiveSelectDialog");
                }
            });
            lo3 lo3Var6 = this.i;
            if (lo3Var6 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            lo3Var6.b.setOnClickListener(new View.OnClickListener() { // from class: cbc
                public final void onClick(View view2) {
                    int i;
                    StoreGradleSelectDialog storeGradleSelectDialog = this;
                    lo3 lo3Var7 = storeGradleSelectDialog.i;
                    if (lo3Var7 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    DressDisCountBean selectData = lo3Var7.i.getSelectData();
                    if (selectData != null) {
                        String strValueOf = String.valueOf(selectData.getGoldPrice());
                        String strValueOf2 = String.valueOf(selectData.getTimes());
                        int timeType = selectData.getTimeType();
                        if (timeType != 2) {
                            i = timeType != 3 ? R.string.day : R.string.year;
                        } else {
                            i = R.string.month;
                        }
                        String string = storeGradleSelectDialog.getString(i);
                        mod modVar2 = modVar;
                        String string2 = storeGradleSelectDialog.getString(R.string.store_dialog_buy_tip, new Object[]{strValueOf, strValueOf2, string, modVar2.getName()});
                        string2.getClass();
                        new StoreBuyConfirmDialog(string2, new kr0(storeGradleSelectDialog, 20, modVar2, selectData)).show(storeGradleSelectDialog.getChildFragmentManager(), "StoreBuyConfirmDialog");
                    }
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_mall_buy_1500);
                }
            });
            List<DressDisCountBean> discountList = modVar.getDiscountList();
            if (discountList != null && !discountList.isEmpty()) {
                lo3 lo3Var7 = this.i;
                if (lo3Var7 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                StoreDisCountView storeDisCountView = lo3Var7.i;
                List<DressDisCountBean> discountList2 = modVar.getDiscountList();
                discountList2.getClass();
                storeDisCountView.setData(discountList2);
                return;
            }
            lo3 lo3Var8 = this.i;
            if (lo3Var8 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            StoreDisCountView storeDisCountView2 = lo3Var8.i;
            DressDisCountBean dressDisCountBean = new DressDisCountBean(0.0f, 0, 0, 0, 15, null);
            dressDisCountBean.setDiscount(1.0f);
            dressDisCountBean.setGoldPrice(modVar.getGoldPrice());
            int iIntValue = 1;
            dressDisCountBean.setTimeType(1);
            String effectiveTime = modVar.getEffectiveTime();
            if (effectiveTime != null && (intOrNull = StringsKt.toIntOrNull(effectiveTime)) != null) {
                iIntValue = intOrNull.intValue();
            }
            dressDisCountBean.setTimes(iIntValue);
            Unit unit2 = Unit.a;
            storeDisCountView2.setData(y42.d(new DressDisCountBean[]{dressDisCountBean}));
        }
    }
}
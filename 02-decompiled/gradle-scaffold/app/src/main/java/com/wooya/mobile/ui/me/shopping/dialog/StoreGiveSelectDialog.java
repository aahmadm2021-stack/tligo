package com.wooya.mobile.ui.me.shopping.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a0;
import androidx.viewpager2.widget.ViewPager2;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.user.bean.dress.DressDisCountBean;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity;
import com.wooya.mobile.ui.me.shopping.dialog.StoreGiveSelectDialog;
import com.wooya.mobile.ui.me.shopping.fragment.BaseGiveGoodsFragment;
import com.wooya.mobile.ui.me.shopping.view.StoreDisCountView;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.i56;
import defpackage.iee;
import defpackage.iy1;
import defpackage.ko3;
import defpackage.mod;
import defpackage.n82;
import defpackage.o82;
import defpackage.y8b;
import defpackage.yac;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(DressUpPresenter.class)
public final class StoreGiveSelectDialog extends BaseMvpDialogFragment<i56, DressUpPresenter> implements i56, n82 {
    public ko3 i;
    public mod j;
    public final ta7 k;
    public final ta7 l;

    public StoreGiveSelectDialog() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.k = kotlin.a.a(lazyThreadSafetyMode, new h3b(this, 16));
        this.l = kotlin.a.a(lazyThreadSafetyMode, new y8b(17));
    }

    public final void U6(String str) {
        List<BaseGiveGoodsFragment> list = (List) this.l.getValue();
        ArrayList arrayList = new ArrayList(z42.o(list, 10));
        for (BaseGiveGoodsFragment baseGiveGoodsFragment : list) {
            baseGiveGoodsFragment.f = str;
            baseGiveGoodsFragment.R1();
            arrayList.add(Unit.a);
        }
    }

    @Override // defpackage.i56
    public final void Y4() {
        pia.R(this, 6);
    }

    @Override // defpackage.i56
    public final void Z1(mod modVar) {
        getParentFragmentManager().f0(new Bundle(), "TYPE_BUY_SUCCESS");
        dismiss();
    }

    @Override // defpackage.n82
    public final void c(int i) {
        ko3 ko3Var = this.i;
        if (ko3Var != null) {
            ko3Var.i.setCurrentItem(i);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        ko3 ko3VarBind = ko3.bind(layoutInflater.inflate(R.layout.dialog_stroe_give_select, viewGroup, false));
        ko3VarBind.getClass();
        this.i = ko3VarBind;
        FrameLayout frameLayout = ko3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a0 childFragmentManager = getChildFragmentManager();
        int i = GiveAwayGoodsActivity.h;
        childFragmentManager.g0("USER_RESULT", this, new ptb(this, 21));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        Integer intOrNull;
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.j = (mod) lff.r(arguments, "data", mod.class);
        }
        mod modVar = this.j;
        if (modVar != null) {
            List<DressDisCountBean> discountList = modVar.getDiscountList();
            if (discountList == null || discountList.isEmpty()) {
                ko3 ko3Var = this.i;
                if (ko3Var == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                StoreDisCountView storeDisCountView = ko3Var.h;
                DressDisCountBean dressDisCountBean = new DressDisCountBean(0.0f, 0, 0, 0, 15, null);
                dressDisCountBean.setDiscount(1.0f);
                dressDisCountBean.setGoldPrice(modVar.getGoldPrice());
                dressDisCountBean.setTimeType(1);
                String effectiveTime = modVar.getEffectiveTime();
                dressDisCountBean.setTimes((effectiveTime == null || (intOrNull = StringsKt.toIntOrNull(effectiveTime)) == null) ? 1 : intOrNull.intValue());
                Unit unit = Unit.a;
                storeDisCountView.setData(y42.d(new DressDisCountBean[]{dressDisCountBean}));
            } else {
                ko3 ko3Var2 = this.i;
                if (ko3Var2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                StoreDisCountView storeDisCountView2 = ko3Var2.h;
                List<DressDisCountBean> discountList2 = modVar.getDiscountList();
                discountList2.getClass();
                storeDisCountView2.setData(discountList2);
            }
            ko3 ko3Var3 = this.i;
            if (ko3Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            MagicIndicator magicIndicator = ko3Var3.d;
            r82 r82Var = new r82(requireContext());
            o82 o82Var = new o82((List) this.k.getValue());
            o82Var.k = Typeface.defaultFromStyle(1);
            o82Var.l = this;
            o82Var.g = n10.I(requireContext(), 4.0f);
            o82Var.f = R.color.color_FFFAA800;
            o82Var.e = R.color.color_FFFAA800;
            o82Var.d = R.color.color_FF69A4A9;
            o82Var.j = 16;
            r82Var.setAdapter(o82Var);
            r82Var.setAdjustMode(true);
            magicIndicator.setNavigator(r82Var);
            ko3 ko3Var4 = this.i;
            if (ko3Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            ViewPager2 viewPager2 = ko3Var4.i;
            viewPager2.setAdapter(new yac((Fragment) this, 0));
            viewPager2.setOffscreenPageLimit(2);
            ko3 ko3Var5 = this.i;
            if (ko3Var5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            iee.b(ko3Var5.d, ko3Var5.i);
            ko3 ko3Var6 = this.i;
            if (ko3Var6 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            ko3Var6.e.setOnClickListener(new View.OnClickListener() { // from class: wac
                public final void onClick(View view2) {
                    Window window;
                    boe zneVar;
                    StoreGiveSelectDialog storeGiveSelectDialog = this.a;
                    ko3 ko3Var7 = storeGiveSelectDialog.i;
                    if (ko3Var7 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(ko3Var7.e);
                    ko3 ko3Var8 = storeGiveSelectDialog.i;
                    if (ko3Var8 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setInvisible(ko3Var8.g);
                    ko3 ko3Var9 = storeGiveSelectDialog.i;
                    if (ko3Var9 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(ko3Var9.c);
                    ko3 ko3Var10 = storeGiveSelectDialog.i;
                    if (ko3Var10 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    ko3Var10.c.requestFocus();
                    Dialog dialog = storeGiveSelectDialog.getDialog();
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        ko3 ko3Var11 = storeGiveSelectDialog.i;
                        if (ko3Var11 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        e3c e3cVar = new e3c(ko3Var11.c);
                        int i = Build.VERSION.SDK_INT;
                        if (i >= 35) {
                            zneVar = new boe(window, e3cVar);
                        } else if (i >= 30) {
                            zneVar = new aoe(window, e3cVar);
                        } else {
                            zneVar = i >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
                        }
                        zneVar.O(8);
                    }
                    ko3 ko3Var12 = storeGiveSelectDialog.i;
                    if (ko3Var12 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    ko3Var12.c.requestFocus();
                    ko3 ko3Var13 = storeGiveSelectDialog.i;
                    if (ko3Var13 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(ko3Var13.f);
                    ko3 ko3Var14 = storeGiveSelectDialog.i;
                    if (ko3Var14 != null) {
                        CommonViewExtKt.setVisible(ko3Var14.b);
                    } else {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                }
            });
            ko3 ko3Var7 = this.i;
            if (ko3Var7 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            ko3Var7.f.setOnClickListener(new View.OnClickListener() { // from class: xac
                public final void onClick(View view2) {
                    StoreGiveSelectDialog storeGiveSelectDialog = this.a;
                    ko3 ko3Var8 = storeGiveSelectDialog.i;
                    if (ko3Var8 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    Editable text = ko3Var8.c.getText();
                    storeGiveSelectDialog.U6(text != null ? text.toString() : null);
                }
            });
            ko3 ko3Var8 = this.i;
            if (ko3Var8 != null) {
                ko3Var8.c.setOnEditorActionListener(new iy1(this, 10));
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }
}
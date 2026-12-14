package com.wooya.mobile.room.egg;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import com.hule.core.mvp.base.AbstractMvpDialogFragment;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.coil3.g;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.gift.EggGiftInfo;
import com.tongdaxing.xchat_core.pay.IPayCore;
import com.tongdaxing.xchat_core.pay.IPayCoreClient;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_core.room.bean.DrawCfg;
import com.tongdaxing.xchat_core.room.bean.DrawConfList;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.presenter.egg.IPlantBeanView;
import com.wooya.mobile.presenter.egg.PlantBeanPresenter;
import com.wooya.mobile.room.avroom.widget.rank.MarqueeTextView;
import com.wooya.mobile.room.egg.PlantBeansDialog;
import com.wooya.mobile.room.egg.adapter.PlantRewardRecordAdapter;
import com.wooya.mobile.room.egg.dialog.PlantCommonListDialog;
import com.wooya.mobile.room.egg.dialog.PlantResultDialog;
import com.wooya.mobile.ui.wallet.activity.WalletActivity;
import defpackage.hn3;
import defpackage.hv9;
import defpackage.ibc;
import defpackage.qu9;
import defpackage.uv9;
import defpackage.vv9;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(PlantBeanPresenter.class)
public final class PlantBeansDialog extends BaseMvpDialogFragment<IPlantBeanView, PlantBeanPresenter> implements IPlantBeanView {
    public double i;
    public int l;
    public boolean m;
    public PlantResultDialog n;
    public boolean o;
    public hn3 q;
    public hv9 s;
    public int j = -1;
    public long k = -1;
    public boolean p = true;
    public final long r = System.currentTimeMillis();

    public final void U6() {
        this.m = false;
        Log.d(((AbstractMvpDialogFragment) this).TAG, "onLotterySuccess: finishLottery");
    }

    public final hv9 V6() {
        if (getContext() == null || getActivity() == null) {
            return null;
        }
        if (this.s == null) {
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            this.s = new hv9(contextRequireContext);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            layoutParams.format = -3;
            layoutParams.gravity = 48;
            layoutParams.type = 2;
            layoutParams.flags = 56;
            WindowManager windowManager = (WindowManager) requireContext().getSystemService(WindowManager.class);
            if (windowManager != null) {
                windowManager.addView(this.s, layoutParams);
            }
        }
        return this.s;
    }

    public final void W6() {
        hn3 hn3Var = this.q;
        if (hn3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SVGAImageView sVGAImageView = hn3Var.q;
        if (sVGAImageView == null) {
            return;
        }
        sVGAImageView.n(true);
        hn3 hn3Var2 = this.q;
        if (hn3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var2.m.setImageResource(R.drawable.bg_plant_bean_seed);
        U6();
    }

    public final void X6(int i) {
        PlantCommonListDialog plantCommonListDialog = new PlantCommonListDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("KEY_TYPE", i);
        plantCommonListDialog.setArguments(bundle);
        a0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        plantCommonListDialog.show(childFragmentManager, null);
    }

    public final void Y6(List list) {
        U6();
        if (list == null) {
            return;
        }
        PlantResultDialog plantResultDialog = this.n;
        if (plantResultDialog == null) {
            int i = this.l;
            PlantResultDialog plantResultDialog2 = new PlantResultDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("KEY_LIST", (Serializable) list);
            bundle.putInt("KEY_TYPE", i);
            plantResultDialog2.setArguments(bundle);
            plantResultDialog2.e = new cu8(this, 9);
            this.n = plantResultDialog2;
            a0 childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            plantResultDialog2.show(childFragmentManager, null);
        } else {
            ((PlantRewardRecordAdapter) plantResultDialog.f.getValue()).setNewData(list);
        }
        if (this.j <= 0 || !this.p) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EggGiftInfo eggGiftInfo = (EggGiftInfo) it.next();
            if (eggGiftInfo.getGoldPrice() >= this.j) {
                int giftNum = eggGiftInfo.getGiftNum();
                for (int i2 = 0; i2 < giftNum; i2++) {
                    arrayList.add(eggGiftInfo);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new PlantBeansDialog$showResultDialog$2(this, arrayList, null), 1, (Object) null);
    }

    public final void Z6(EggGiftInfo eggGiftInfo) {
        hv9 hv9VarV6;
        if (eggGiftInfo != null && eggGiftInfo.getGiftId() == 0) {
            U6();
            return;
        }
        int i = 1;
        if (this.j > 0 && this.p && eggGiftInfo != null && eggGiftInfo.getGoldPrice() >= this.j && (hv9VarV6 = V6()) != null) {
            if (hv9VarV6.c) {
                hv9VarV6.b.add(eggGiftInfo);
                hv9VarV6.d = true;
            } else {
                hv9VarV6.d = false;
                hv9VarV6.L(eggGiftInfo);
            }
        }
        hn3 hn3Var = this.q;
        if (hn3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SVGAImageView sVGAImageView = hn3Var.p;
        sVGAImageView.getClass();
        k8g.C(sVGAImageView, "roomPlant/plantbeanreward.svga", SvgaLoading.SourceType.ASSET, 0, 0, false, new qu9(this, i), (Function0) null, (ibc) null, new PlantBeansDialog$startGiftAnim$3(eggGiftInfo, null), 876);
    }

    public final void a7(int i) {
        if (this.m) {
            SingleToastUtil.showToast(R.string.waiting, 0);
            return;
        }
        this.l = i;
        this.m = true;
        if (i == 3) {
            PlantBeanPresenter mvpPresenter = getMvpPresenter();
            if (mvpPresenter != null) {
                mvpPresenter.poundEggFree(this.o);
                return;
            }
            return;
        }
        PlantBeanPresenter mvpPresenter2 = getMvpPresenter();
        if (mvpPresenter2 != null) {
            mvpPresenter2.getPoundEggFreeReward(i, this.k, this.o);
        }
    }

    public final void b7() {
        if (this.s == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.gravity = 48;
        layoutParams.type = 2;
        layoutParams.flags = 56;
        WindowManager windowManager = (WindowManager) requireContext().getSystemService(WindowManager.class);
        if (windowManager != null) {
            windowManager.removeView(this.s);
        }
        if (windowManager != null) {
            windowManager.addView(this.s, layoutParams);
        }
    }

    public final void c7(WalletInfo walletInfo) {
        this.i = walletInfo != null ? walletInfo.getGoldNum() : 0.0d;
        hn3 hn3Var = this.q;
        if (hn3Var != null) {
            hn3Var.s.setText(BasicConfig.INSTANCE.getAppContext().getResources().getString(R.string.gold_num_text_mantissa_0, new Object[]{Double.valueOf(this.i)}));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return R.layout.dialog_plant_bean;
    }

    public final void initiate() {
        fo2.c(IPayCore.class).getWalletInfo();
        WalletInfo currentWalletInfo = fo2.c(IPayCore.class).getCurrentWalletInfo();
        double goldNum = currentWalletInfo != null ? currentWalletInfo.getGoldNum() : 0.0d;
        this.i = goldNum;
        hn3 hn3Var = this.q;
        if (hn3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var.s.setText(getString(R.string.gold_num_text_mantissa_0, new Object[]{Double.valueOf(goldNum)}));
        Boolean bool = Boolean.TRUE;
        this.o = ((Boolean) ml2.t(bool, "KEY_PLANT_BEAN_ANIM")).booleanValue();
        this.p = ((Boolean) ml2.t(bool, "KEY_PLANT_JECKPOT_MSG")).booleanValue();
        hn3 hn3Var2 = this.q;
        if (hn3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var2.r.setSelected(!this.o);
        hn3 hn3Var3 = this.q;
        if (hn3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var3.t.setSelected(!this.p);
        PlantBeanPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.getPoundCfg();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = hn3.u;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        hn3 hn3Var = (hn3) hbe.inflateInternal(layoutInflater, R.layout.dialog_plant_bean, viewGroup, false, (Object) null);
        hn3Var.getClass();
        this.q = hn3Var;
        View root = hn3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onDestroyView() {
        long j = this.r;
        if (j > 0) {
            AppViewModel.Companion.get().updateRoomGamePlayTime("10", System.currentTimeMillis() - j);
        }
        Context context = getContext();
        if (context != null) {
            WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
            hv9 hv9Var = this.s;
            if (hv9Var != null && windowManager != null) {
                windowManager.removeView(hv9Var);
            }
        }
        ml2.F("KEY_PLANT_BEAN_ANIM", Boolean.valueOf(this.o));
        ml2.F("KEY_PLANT_JECKPOT_MSG", Boolean.valueOf(this.p));
        hn3 hn3Var = this.q;
        if (hn3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SVGAImageView sVGAImageView = hn3Var.q;
        if (sVGAImageView != null) {
            sVGAImageView.clearAnimation();
            hn3 hn3Var2 = this.q;
            if (hn3Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            hn3Var2.q.setCallback((n8b) null);
            hn3 hn3Var3 = this.q;
            if (hn3Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            SVGAImageView sVGAImageView2 = hn3Var3.q;
            sVGAImageView2.getClass();
            g.a(sVGAImageView2);
        }
        hn3 hn3Var4 = this.q;
        if (hn3Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SVGAImageView sVGAImageView3 = hn3Var4.p;
        if (sVGAImageView3 != null) {
            sVGAImageView3.clearAnimation();
            hn3 hn3Var5 = this.q;
            if (hn3Var5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            hn3Var5.p.setCallback((n8b) null);
            hn3 hn3Var6 = this.q;
            if (hn3Var6 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            SVGAImageView sVGAImageView4 = hn3Var6.p;
            sVGAImageView4.getClass();
            g.a(sVGAImageView4);
        }
        super.onDestroyView();
    }

    @co2(coreClientClass = IPayCoreClient.class)
    public final void onGetWalletInfo(WalletInfo walletInfo) {
        c7(walletInfo);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onInitArguments(Bundle bundle) {
        this.k = bundle != null ? bundle.getLong("roomId") : -1L;
    }

    public final void onResume() {
        super.onResume();
        fo2.c(IPayCore.class).getWalletInfo();
    }

    public final void onSetListener() {
        hn3 hn3Var = this.q;
        if (hn3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var.p.setCallback(new uv9(this));
        hn3 hn3Var2 = this.q;
        if (hn3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var2.i.setOnClickListener(new View.OnClickListener() { // from class: iv9
            public final void onClick(View view) {
                int i = WalletActivity.u;
                PlantBeansDialog plantBeansDialog = this.a;
                Context contextRequireContext = plantBeansDialog.requireContext();
                contextRequireContext.getClass();
                hda.S(contextRequireContext);
                plantBeansDialog.U6();
            }
        });
        hn3 hn3Var3 = this.q;
        if (hn3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var3.g.setOnClickListener(new View.OnClickListener() { // from class: nv9
            public final void onClick(View view) {
                this.a.a7(1);
            }
        });
        hn3 hn3Var4 = this.q;
        if (hn3Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var4.e.setOnClickListener(new View.OnClickListener() { // from class: ov9
            public final void onClick(View view) {
                this.a.a7(2);
            }
        });
        hn3 hn3Var5 = this.q;
        if (hn3Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var5.f.setOnClickListener(new View.OnClickListener() { // from class: pv9
            public final void onClick(View view) {
                this.a.a7(4);
            }
        });
        hn3 hn3Var6 = this.q;
        if (hn3Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var6.d.setOnClickListener(new View.OnClickListener() { // from class: qv9
            public final void onClick(View view) {
                this.a.a7(5);
            }
        });
        hn3 hn3Var7 = this.q;
        if (hn3Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var7.l.setOnClickListener(new View.OnClickListener() { // from class: rv9
            public final void onClick(View view) {
                this.a.X6(3);
            }
        });
        hn3 hn3Var8 = this.q;
        if (hn3Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var8.j.setOnClickListener(new View.OnClickListener() { // from class: sv9
            public final void onClick(View view) {
                this.a.X6(2);
            }
        });
        hn3 hn3Var9 = this.q;
        if (hn3Var9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var9.h.setOnClickListener(new View.OnClickListener() { // from class: tv9
            public final void onClick(View view) {
                this.a.X6(1);
            }
        });
        hn3 hn3Var10 = this.q;
        if (hn3Var10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var10.k.setOnClickListener(new View.OnClickListener() { // from class: jv9
            public final void onClick(View view) {
                this.a.X6(0);
            }
        });
        hn3 hn3Var11 = this.q;
        if (hn3Var11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var11.c.setOnClickListener(new View.OnClickListener() { // from class: kv9
            public final void onClick(View view) {
                this.a.dismiss();
            }
        });
        hn3 hn3Var12 = this.q;
        if (hn3Var12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var12.r.setOnClickListener(new View.OnClickListener() { // from class: lv9
            public final void onClick(View view) {
                PlantBeansDialog plantBeansDialog = this.a;
                hn3 hn3Var13 = plantBeansDialog.q;
                if (hn3Var13 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                MarqueeTextView marqueeTextView = hn3Var13.r;
                marqueeTextView.setSelected(!marqueeTextView.isSelected());
                hn3 hn3Var14 = plantBeansDialog.q;
                if (hn3Var14 != null) {
                    plantBeansDialog.o = !hn3Var14.r.isSelected();
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        hn3 hn3Var13 = this.q;
        if (hn3Var13 != null) {
            hn3Var13.t.setOnClickListener(new View.OnClickListener() { // from class: mv9
                public final void onClick(View view) {
                    hv9 hv9Var;
                    PlantBeansDialog plantBeansDialog = this.a;
                    hn3 hn3Var14 = plantBeansDialog.q;
                    if (hn3Var14 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    MarqueeTextView marqueeTextView = hn3Var14.t;
                    marqueeTextView.setSelected(!marqueeTextView.isSelected());
                    hn3 hn3Var15 = plantBeansDialog.q;
                    if (hn3Var15 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    boolean zIsSelected = hn3Var15.t.isSelected();
                    plantBeansDialog.p = !zIsSelected;
                    if (!zIsSelected || (hv9Var = plantBeansDialog.s) == null) {
                        return;
                    }
                    hv9Var.I();
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @co2(coreClientClass = IPayCoreClient.class)
    public final void onWalletInfoUpdate(WalletInfo walletInfo) {
        c7(walletInfo);
    }

    @Override // com.wooya.mobile.presenter.egg.IPlantBeanView
    public final void refreshCfg(DrawCfg drawCfg) {
        if (drawCfg == null) {
            return;
        }
        drawCfg.getFreeDrawTimes();
        List<DrawConfList> drawConfList = drawCfg.getDrawConfList();
        if (sxe.F(drawConfList)) {
            for (DrawConfList drawConfList2 : drawConfList) {
                if (drawConfList2 == null) {
                    return;
                }
                int drawType = drawConfList2.getDrawType();
                if (drawType == 1) {
                    hn3 hn3Var = this.q;
                    if (hn3Var == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    hn3Var.g.setVisibility(0);
                } else if (drawType == 2) {
                    hn3 hn3Var2 = this.q;
                    if (hn3Var2 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    hn3Var2.e.setVisibility(0);
                } else if (drawType == 4) {
                    hn3 hn3Var3 = this.q;
                    if (hn3Var3 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    hn3Var3.b.setVisibility(0);
                } else if (drawType == 5) {
                    hn3 hn3Var4 = this.q;
                    if (hn3Var4 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    hn3Var4.a.setVisibility(0);
                } else {
                    continue;
                }
            }
        }
        this.j = drawCfg.getPopupGiftGold();
    }

    @Override // com.wooya.mobile.presenter.egg.IPlantBeanView
    public final void refreshGold() {
        double d;
        int i = this.l;
        if (i == 1) {
            d = 20.0d;
        } else if (i == 2) {
            d = 200.0d;
        } else if (i != 4) {
            d = i != 5 ? 0.0d : 2000.0d;
        } else {
            d = 1000.0d;
        }
        this.i -= d;
        fo2.c(IPayCore.class).minusGold(d);
        hn3 hn3Var = this.q;
        if (hn3Var != null) {
            hn3Var.s.setText(BasicConfig.INSTANCE.getAppContext().getResources().getString(R.string.gold_num_text_mantissa_0, new Object[]{Double.valueOf(this.i)}));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.presenter.egg.IPlantBeanView
    public final void showPoundEggErrorAndToast(String str) {
        SingleToastUtil.showToast(str, 0);
        U6();
    }

    @Override // com.wooya.mobile.presenter.egg.IPlantBeanView
    public final void showPoundEggReward(List list, boolean z) {
        if (getContext() == null) {
            return;
        }
        if (sxe.E(list)) {
            U6();
            return;
        }
        if (!z) {
            int i = this.l;
            if (i == 3 || i == 1) {
                Z6(list != null ? (EggGiftInfo) list.get(0) : null);
                return;
            } else {
                Y6(list);
                return;
            }
        }
        this.m = true;
        hn3 hn3Var = this.q;
        if (hn3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hn3Var.q.setCallback(new vv9(this, list));
        hn3 hn3Var2 = this.q;
        if (hn3Var2 != null) {
            hn3Var2.q.i();
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.presenter.egg.IPlantBeanView
    public final void showPoundEggFreeBtn(boolean z) {
    }

    @Override // com.wooya.mobile.presenter.egg.IPlantBeanView
    public final void showPoundEggFreeTimes(int i) {
    }
}
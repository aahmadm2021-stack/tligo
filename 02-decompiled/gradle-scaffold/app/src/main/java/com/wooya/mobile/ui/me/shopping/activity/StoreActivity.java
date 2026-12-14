package com.wooya.mobile.ui.me.shopping.activity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.viewpager2.widget.ViewPager2;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.dress.DressTabBean;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.ui.me.shopping.activity.StoreActivity;
import com.wooya.mobile.ui.me.shopping.activity.StoreBackpackActivity;
import com.wooya.mobile.ui.me.shopping.dialog.StoreGiveSelectDialog;
import com.wooya.mobile.ui.me.shopping.dialog.StoreGradleSelectDialog;
import com.wooya.mobile.ui.me.shopping.dialog.UseRulesDialog;
import com.wooya.mobile.ui.me.shopping.fragment.StoreTabFragment;
import com.wooya.mobile.ui.me.shopping.view.StoreHeadView;
import com.wooya.mobile.ui.me.shopping.view.StoreTabView;
import defpackage.gs7;
import defpackage.i56;
import defpackage.iac;
import defpackage.ife;
import defpackage.jac;
import defpackage.ji;
import defpackage.mod;
import defpackage.mv0;
import defpackage.qac;
import defpackage.qc0;
import defpackage.rbc;
import defpackage.sbc;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

@ev2(DressUpPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Self / Owner View, Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Self / Owner View Signals: getCurrentUserId, WalletInfo, walletInfo
 * Domain Role Signals: headwearUrl, headwearVggUrl
 */
public final class StoreActivity extends BaseMvpActivity<i56, DressUpPresenter> implements i56 {
    public static final /* synthetic */ int f = 0;
    public final h42 c;
    public ji d;
    public final ta7 e;

    public StoreActivity() {
        int i = 1;
        this.c = new h42(dka.a.b(sbc.class), new qac(this, i), new qac(this, 0), new qac(this, 2));
        this.e = a.b(new iac(this, i));
    }

    public final void L0(UserInfo userInfo) {
        ji jiVar = this.d;
        if (jiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jiVar.h.setAvatar(userInfo.avatar);
        ji jiVar2 = this.d;
        if (jiVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        StoreHeadView storeHeadView = jiVar2.h;
        String str = userInfo.headwearUrl;
        String str2 = userInfo.headwearVggUrl;
        storeHeadView.c = str;
        storeHeadView.d = str2;
        ife ifeVar = storeHeadView.a;
        ifeVar.b.I(storeHeadView.b, str, str2, null);
        ifeVar.c.I(storeHeadView.b, storeHeadView.c, storeHeadView.d, null);
    }

    @Override // defpackage.i56
    public final void Y4() {
        pia.S(this);
    }

    @Override // defpackage.i56
    public final void Z1(mod modVar) {
        getMvpPresenter().refreshWalletInfo();
    }

    public final boolean blackStatusBar() {
        return false;
    }

    @Override // defpackage.i56
    public final void c2(WalletInfo walletInfo) {
        ji jiVar = this.d;
        if (jiVar != null) {
            jiVar.h.setCoin(walletInfo.goldNum);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // defpackage.i56
    public final void h5(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ji jiVar = this.d;
        if (jiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jiVar.g.setNewData(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            DressTabBean dressTabBean = (DressTabBean) it.next();
            if (dressTabBean.getType() != DressTabBean.Companion.getTAB_TYPE_FRAGMENT()) {
                Bundle bundleF = gs7.f(dressTabBean.getType(), "type");
                StoreTabFragment storeTabFragment = new StoreTabFragment();
                storeTabFragment.setArguments(bundleF);
                arrayList2.add(storeTabFragment);
            }
        }
        ji jiVar2 = this.d;
        if (jiVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jiVar2.j.setOffscreenPageLimit(arrayList2.size());
        ji jiVar3 = this.d;
        if (jiVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jiVar3.j.setAdapter(new mv0(this, arrayList2, 1));
        ji jiVar4 = this.d;
        if (jiVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jiVar4.j.setUserInputEnabled(false);
        ta7 ta7Var = this.e;
        if (((Number) ta7Var.getValue()).intValue() != -1) {
            Iterator it2 = arrayList.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                } else if (((DressTabBean) it2.next()).getType() == ((Number) ta7Var.getValue()).intValue()) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                ji jiVar5 = this.d;
                if (jiVar5 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                jiVar5.g.smoothScrollToPosition(i);
                ji jiVar6 = this.d;
                if (jiVar6 != null) {
                    jiVar6.j.setCurrentItem(i, false);
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        }
    }

    public final boolean needMarginBottomBar() {
        return false;
    }

    public final void onCreate(Bundle bundle) {
        boe zneVar;
        super.onCreate(bundle);
        ji jiVarInflate = ji.inflate(getLayoutInflater());
        jiVarInflate.getClass();
        this.d = jiVarInflate;
        setContentView(jiVarInflate.getRoot());
        Window window = getWindow();
        e3c e3cVar = new e3c(getWindow().getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            zneVar = new boe(window, e3cVar);
        } else if (i >= 30) {
            zneVar = new aoe(window, e3cVar);
        } else {
            zneVar = i >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
        }
        int i2 = 0;
        zneVar.L(false);
        ji jiVar = this.d;
        if (jiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jiVar.h.setRechargeClick(new iac(this, i2));
        ji jiVar2 = this.d;
        if (jiVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        StoreTabView storeTabView = jiVar2.g;
        ViewPager2 viewPager2 = jiVar2.j;
        viewPager2.getClass();
        storeTabView.getClass();
        viewPager2.registerOnPageChangeCallback(new rbc(storeTabView));
        ji jiVar3 = this.d;
        if (jiVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jiVar3.g.setOnSelectClick(new jac(this, i2));
        ji jiVar4 = this.d;
        if (jiVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jiVar4.b.setOnClickListener(new View.OnClickListener() { // from class: kac
            public final void onClick(View view) {
                int i3 = StoreActivity.f;
                StoreActivity storeActivity = this.a;
                mod modVar = (mod) ((sbc) storeActivity.c.getValue()).b.d();
                if (modVar != null) {
                    StoreGiveSelectDialog storeGiveSelectDialog = new StoreGiveSelectDialog();
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelable("data", modVar);
                    storeGiveSelectDialog.setArguments(bundle2);
                    storeActivity.showDialogFragment(storeGiveSelectDialog);
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click__mall_send_1500);
            }
        });
        ji jiVar5 = this.d;
        if (jiVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jiVar5.a.setOnClickListener(new View.OnClickListener() { // from class: lac
            public final void onClick(View view) {
                int i3 = StoreActivity.f;
                StoreActivity storeActivity = this.a;
                mod modVar = (mod) ((sbc) storeActivity.c.getValue()).b.d();
                if (modVar != null) {
                    StoreGradleSelectDialog storeGradleSelectDialog = new StoreGradleSelectDialog();
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelable("data", modVar);
                    storeGradleSelectDialog.setArguments(bundle2);
                    storeActivity.showDialogFragment(storeGradleSelectDialog);
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_mall_buy_1500);
            }
        });
        ji jiVar6 = this.d;
        if (jiVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jiVar6.d.setOnClickListener(new View.OnClickListener() { // from class: mac
            public final void onClick(View view) {
                int i3 = StoreActivity.f;
                this.a.finish();
            }
        });
        ji jiVar7 = this.d;
        if (jiVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jiVar7.f.setOnClickListener(new View.OnClickListener() { // from class: nac
            public final void onClick(View view) {
                int i3 = StoreActivity.f;
                this.a.showDialogFragment(new UseRulesDialog());
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_mall_rules_1500);
            }
        });
        ji jiVar8 = this.d;
        if (jiVar8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        jiVar8.e.setOnClickListener(new View.OnClickListener() { // from class: oac
            public final void onClick(View view) {
                int i3 = StoreActivity.f;
                StoreActivity storeActivity = this.a;
                storeActivity.startActivity(new Intent(storeActivity, StoreBackpackActivity.class));
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_mall_backpack_1500);
            }
        });
        getSupportFragmentManager().g0("TYPE_BUY_SUCCESS", this, new ptb(this, 18));
        getMvpPresenter().getUserDressDressTabConfig();
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            L0(cacheLoginUserInfo);
        }
        ((sbc) this.c.getValue()).b.e(this, new qc0(23, new jac(this, 1)));
    }

    public final void onResume() {
        super.onResume();
        getMvpPresenter().refreshWalletInfo();
        fo2.c(IUserCore.class).requestUserInfo(getMvpPresenter().getCurrentUserId(), new HttpRequestCallBack<UserInfo>() { // from class: com.wooya.mobile.ui.me.shopping.activity.StoreActivity$refreshStoreHeadView$1
            public final void onSuccess(String str, Object obj) {
                UserInfo userInfo = (UserInfo) obj;
                StoreActivity storeActivity = this.a;
                if (storeActivity.isFinishing() || storeActivity.isDestroyed() || userInfo == null) {
                    return;
                }
                storeActivity.L0(userInfo);
            }

            public final void onFailure(int i, String str) {
            }
        });
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
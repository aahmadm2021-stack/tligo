package com.wooya.mobile.ui.me.shopping.activity;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.viewpager2.widget.ViewPager2;
import com.tongdaxing.xchat_core.user.bean.dress.DressTabBean;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.shopping.DressUpPresenter;
import com.wooya.mobile.ui.me.shopping.activity.StoreBackpackActivity;
import com.wooya.mobile.ui.me.shopping.fragment.StoreFragment;
import com.wooya.mobile.ui.me.shopping.fragment.ThemeStoreFragment;
import com.wooya.mobile.ui.me.shopping.view.StoreTabView;
import defpackage.g2c;
import defpackage.hi;
import defpackage.i56;
import defpackage.mv0;
import defpackage.rbc;
import defpackage.sbc;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(DressUpPresenter.class)
public final class StoreBackpackActivity extends BaseMvpActivity<i56, DressUpPresenter> implements i56 {
    public static final /* synthetic */ int d = 0;
    public hi c;

    public StoreBackpackActivity() {
        dka.a.b(sbc.class);
    }

    public final boolean blackStatusBar() {
        return false;
    }

    @Override // defpackage.i56
    public final void h5(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        hi hiVar = this.c;
        if (hiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hiVar.b.setNewData(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            DressTabBean dressTabBean = (DressTabBean) it.next();
            int type = dressTabBean.getType();
            DressTabBean.Companion companion = DressTabBean.Companion;
            if (type != companion.getTAB_TYPE_FRAGMENT()) {
                if (type == companion.getTAB_TYPE_THEME()) {
                    ThemeStoreFragment themeStoreFragment = new ThemeStoreFragment();
                    Bundle bundle = new Bundle();
                    bundle.putInt("type", 0);
                    themeStoreFragment.setArguments(bundle);
                    arrayList2.add(themeStoreFragment);
                } else {
                    int type2 = dressTabBean.getType();
                    StoreFragment storeFragment = new StoreFragment();
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("type", type2);
                    bundle2.putInt("tabType", 0);
                    storeFragment.setArguments(bundle2);
                    arrayList2.add(storeFragment);
                }
            }
        }
        hi hiVar2 = this.c;
        if (hiVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hiVar2.c.setOffscreenPageLimit(arrayList2.size());
        hi hiVar3 = this.c;
        if (hiVar3 != null) {
            hiVar3.c.setAdapter(new mv0(this, arrayList2, 2));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final boolean needMarginBottomBar() {
        return false;
    }

    public final void onCreate(Bundle bundle) {
        boe zneVar;
        super.onCreate(bundle);
        hi hiVarInflate = hi.inflate(getLayoutInflater());
        hiVarInflate.getClass();
        this.c = hiVarInflate;
        setContentView(hiVarInflate.getRoot());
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
        zneVar.L(false);
        hi hiVar = this.c;
        if (hiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        StoreTabView storeTabView = hiVar.b;
        ViewPager2 viewPager2 = hiVar.c;
        viewPager2.getClass();
        storeTabView.getClass();
        viewPager2.registerOnPageChangeCallback(new rbc(storeTabView));
        hi hiVar2 = this.c;
        if (hiVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hiVar2.b.setOnSelectClick(new g2c(this, 2));
        hi hiVar3 = this.c;
        if (hiVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hiVar3.a.setOnClickListener(new View.OnClickListener() { // from class: rac
            public final void onClick(View view) {
                int i2 = StoreBackpackActivity.d;
                this.a.finish();
            }
        });
        getMvpPresenter().getUserDressDressTabConfig();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
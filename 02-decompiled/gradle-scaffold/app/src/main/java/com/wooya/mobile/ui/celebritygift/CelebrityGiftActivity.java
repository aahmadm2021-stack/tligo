package com.wooya.mobile.ui.celebritygift;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.celebritygift.CelebrityGiftDetailBean;
import com.tongdaxing.xchat_core.celebritygift.CelebrityGiftInfoBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.celebritygift.CelebrityGiftActivity;
import com.wooya.mobile.ui.celebritygift.dialog.CelebrityGiftApplyStateDialog;
import com.wooya.mobile.ui.celebritygift.dialog.CelebrityGiftHelpdialog;
import com.wooya.mobile.ui.celebritygift.fragment.CelebrityGiftDetailFragment;
import com.wooya.mobile.ui.celebritygift.presenter.CelebrityPresenter;
import com.wooya.mobile.ui.celebritygift.presenter.CelebrityPresenter$getUserCustomGift$1;
import defpackage.bf;
import defpackage.iu1;
import defpackage.nu1;
import defpackage.qa;
import defpackage.te;
import defpackage.u46;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(CelebrityPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: celebritygift, CelebrityGiftDetailBean, CelebrityGiftInfoBean, CelebrityGiftActivity, CelebrityGiftApplyStateDialog, CelebrityGiftHelpdialog
 * Key Role Branches:
 *   - L45 [Agency / Official]: if (celebrityGiftInfoBean != null) {
 *   - L55 [Agency / Official]: if ((low2 == null || low2.getStatus() != 3) && ((low = celebrityGiftInfoBean.getLow()) == null |
 *   - L67 [Agency / Official]: if ((high2 == null || high2.getStatus() != 3) && ((high = celebrityGiftInfoBean.getHigh()) == nu
 *   - L234 [Agency / Official]: if (celebrityGiftInfoBean != null) {
 *   - L242 [Agency / Official]: if (celebrityGiftInfoBean2 != null) {
 */
public final class CelebrityGiftActivity extends BaseMvpActivity<u46, CelebrityPresenter> implements u46 {
    public static final /* synthetic */ int g = 0;
    public qa c;
    public CelebrityGiftInfoBean d;
    public final ta7 e = kotlin.a.b(new p81(this, 9));
    public final ArrayList f = new ArrayList();

    public final void L0(int i) {
        CelebrityGiftDetailBean high;
        CelebrityGiftDetailBean low;
        CelebrityGiftInfoBean celebrityGiftInfoBean = this.d;
        if (celebrityGiftInfoBean != null) { // [ROLE: Agency / Official]
            qa qaVar = this.c;
            boolean z = true;
            if (i == 0) {
                if (qaVar == null) {
                    Intrinsics.h("mBinding");
                    throw null;
                }
                AppCompatImageView appCompatImageView = qaVar.d;
                CelebrityGiftDetailBean low2 = celebrityGiftInfoBean.getLow();
                if ((low2 == null || low2.getStatus() != 3) && ((low = celebrityGiftInfoBean.getLow()) == null || low.getStatus() != 4)) { // [ROLE: Agency / Official]
                    z = false;
                }
                CommonViewExtKt.visible(appCompatImageView, z);
                return;
            }
            if (qaVar == null) {
                Intrinsics.h("mBinding");
                throw null;
            }
            AppCompatImageView appCompatImageView2 = qaVar.d;
            CelebrityGiftDetailBean high2 = celebrityGiftInfoBean.getHigh();
            if ((high2 == null || high2.getStatus() != 3) && ((high = celebrityGiftInfoBean.getHigh()) == null || high.getStatus() != 4)) { // [ROLE: Agency / Official]
                z = false;
            }
            CommonViewExtKt.visible(appCompatImageView2, z);
        }
    }

    @Override // defpackage.u46
    public final void N(CelebrityGiftInfoBean celebrityGiftInfoBean) {
        this.d = celebrityGiftInfoBean;
        Iterator it = this.f.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            CelebrityGiftDetailFragment celebrityGiftDetailFragment = (CelebrityGiftDetailFragment) next;
            nu1 nu1Var = celebrityGiftDetailFragment.b;
            if (nu1Var != null) {
                nu1Var.a(celebrityGiftInfoBean);
            }
            celebrityGiftDetailFragment.a = celebrityGiftInfoBean;
        }
        qa qaVar = this.c;
        if (qaVar != null) {
            L0(qaVar.l.getCurrentItem());
        } else {
            Intrinsics.h("mBinding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        qa qaVarInflate = qa.inflate(getLayoutInflater());
        setContentView(qaVarInflate.a);
        this.c = qaVarInflate;
        qaVarInflate.e.setOnClickListener(new View.OnClickListener() { // from class: du1
            public final void onClick(View view) {
                int i = CelebrityGiftActivity.g;
                this.a.finish();
            }
        });
        qa qaVar = this.c;
        if (qaVar == null) {
            Intrinsics.h("mBinding");
            throw null;
        }
        qaVar.h.setOnClickListener(new View.OnClickListener() { // from class: eu1
            public final void onClick(View view) {
                CelebrityGiftActivity celebrityGiftActivity = this.a;
                qa qaVar2 = celebrityGiftActivity.c;
                if (qaVar2 == null) {
                    Intrinsics.h("mBinding");
                    throw null;
                }
                boolean z = qaVar2.l.getCurrentItem() == 1;
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("isHigh", z);
                CelebrityGiftHelpdialog celebrityGiftHelpdialog = new CelebrityGiftHelpdialog();
                celebrityGiftHelpdialog.setArguments(bundle2);
                celebrityGiftHelpdialog.show(celebrityGiftActivity.getSupportFragmentManager(), "CelebrityGiftHelpdialog");
                qa qaVar3 = celebrityGiftActivity.c;
                if (qaVar3 == null) {
                    Intrinsics.h("mBinding");
                    throw null;
                }
                if (qaVar3.l.getCurrentItem() == 0) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Regular_Click_Rules_1780);
                } else {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Adv_Click_Rules_1780);
                }
            }
        });
        qa qaVar2 = this.c;
        if (qaVar2 == null) {
            Intrinsics.h("mBinding");
            throw null;
        }
        qaVar2.b.setOnClickListener(new View.OnClickListener() { // from class: fu1
            public final void onClick(View view) {
                qa qaVar3 = this.a.c;
                if (qaVar3 == null) {
                    Intrinsics.h("mBinding");
                    throw null;
                }
                qaVar3.l.setCurrentItem(0);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Click_Regular_Gift_1780);
            }
        });
        qa qaVar3 = this.c;
        if (qaVar3 == null) {
            Intrinsics.h("mBinding");
            throw null;
        }
        qaVar3.c.setOnClickListener(new View.OnClickListener() { // from class: gu1
            public final void onClick(View view) {
                qa qaVar4 = this.a.c;
                if (qaVar4 == null) {
                    Intrinsics.h("mBinding");
                    throw null;
                }
                qaVar4.l.setCurrentItem(1);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Celebrity_Gift_Click_Adv_Gift_1780);
            }
        });
        qa qaVar4 = this.c;
        if (qaVar4 == null) {
            Intrinsics.h("mBinding");
            throw null;
        }
        qaVar4.l.registerOnPageChangeCallback(new iu1(this));
        Bundle bundle2 = new Bundle();
        bundle2.putInt("type", 2);
        CelebrityGiftDetailFragment celebrityGiftDetailFragment = new CelebrityGiftDetailFragment();
        celebrityGiftDetailFragment.setArguments(bundle2);
        ArrayList arrayList = this.f;
        arrayList.add(celebrityGiftDetailFragment);
        Bundle bundle3 = new Bundle();
        bundle3.putInt("type", 3);
        CelebrityGiftDetailFragment celebrityGiftDetailFragment2 = new CelebrityGiftDetailFragment();
        celebrityGiftDetailFragment2.setArguments(bundle3);
        arrayList.add(celebrityGiftDetailFragment2);
        qa qaVar5 = this.c;
        if (qaVar5 == null) {
            Intrinsics.h("mBinding");
            throw null;
        }
        qaVar5.j.setText(getString(R.string.cb_gift_unlock_level, new Object[]{"45"}));
        qa qaVar6 = this.c;
        if (qaVar6 == null) {
            Intrinsics.h("mBinding");
            throw null;
        }
        qaVar6.k.setText(getString(R.string.cb_gift_unlock_level, new Object[]{"65"}));
        qa qaVar7 = this.c;
        if (qaVar7 == null) {
            Intrinsics.h("mBinding");
            throw null;
        }
        qaVar7.l.setAdapter(new te((AppCompatActivity) this, 8));
        ta7 ta7Var = this.e;
        if (((Number) ta7Var.getValue()).intValue() > 0) {
            qa qaVar8 = this.c;
            if (qaVar8 == null) {
                Intrinsics.h("mBinding");
                throw null;
            }
            qaVar8.l.setCurrentItem(((Number) ta7Var.getValue()).intValue());
        }
        qa qaVar9 = this.c;
        if (qaVar9 == null) {
            Intrinsics.h("mBinding");
            throw null;
        }
        qaVar9.d.setOnClickListener(new View.OnClickListener() { // from class: hu1
            /* JADX WARN: Code duplicated, block: B:9:0x001f  */
            public final void onClick(View view) {
                CelebrityGiftDetailBean high;
                CelebrityGiftActivity celebrityGiftActivity = this.a;
                qa qaVar10 = celebrityGiftActivity.c;
                if (qaVar10 == null) {
                    Intrinsics.h("mBinding");
                    throw null;
                }
                if (qaVar10.l.getCurrentItem() == 0) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Regular_Click_Review_Icon_1780);
                    CelebrityGiftInfoBean celebrityGiftInfoBean = celebrityGiftActivity.d;
                    if (celebrityGiftInfoBean != null) { // [ROLE: Agency / Official]
                        high = celebrityGiftInfoBean.getLow();
                    } else {
                        high = null;
                    }
                } else {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Adv_Click_Review_Icon_1780);
                    CelebrityGiftInfoBean celebrityGiftInfoBean2 = celebrityGiftActivity.d;
                    if (celebrityGiftInfoBean2 != null) { // [ROLE: Agency / Official]
                        high = celebrityGiftInfoBean2.getHigh();
                    } else {
                        high = null;
                    }
                }
                if (high != null) {
                    qa qaVar11 = celebrityGiftActivity.c;
                    if (qaVar11 == null) {
                        Intrinsics.h("mBinding");
                        throw null;
                    }
                    int i = qaVar11.l.getCurrentItem() == 0 ? 2 : 3;
                    String originalCoverUrl = high.getOriginalCoverUrl();
                    String originalGiftName = high.getOriginalGiftName();
                    boolean z = high.getStatus() == 4;
                    Bundle bundle4 = new Bundle();
                    bundle4.putInt("type", i);
                    bundle4.putString("cover", originalCoverUrl);
                    bundle4.putString("name", originalGiftName);
                    bundle4.putBoolean("reject", z);
                    CelebrityGiftApplyStateDialog celebrityGiftApplyStateDialog = new CelebrityGiftApplyStateDialog();
                    celebrityGiftApplyStateDialog.setArguments(bundle4);
                    celebrityGiftApplyStateDialog.show(celebrityGiftActivity.getSupportFragmentManager(), "CelebrityGiftApplyStateDialog");
                }
            }
        });
        CelebrityPresenter mvpPresenter = getMvpPresenter();
        bf bfVar = mvpPresenter.a;
        CelebrityPresenter$getUserCustomGift$1 celebrityPresenter$getUserCustomGift$1 = new CelebrityPresenter$getUserCustomGift$1(mvpPresenter);
        bfVar.getClass();
        bfVar.getRequest(UriProvider.userCustomGift(), bfVar.getDefaultParams(), celebrityPresenter$getUserCustomGift$1);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.a0;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.dot.AppDot;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.medal.MedalWallInfoBean;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.activity.MedalListActivity;
import com.wooya.mobile.ui.me.user.activity.MedalRankListActivity;
import com.wooya.mobile.ui.me.user.activity.MedalRecordListActivity;
import com.wooya.mobile.ui.me.user.activity.MedalWallActivity;
import com.wooya.mobile.ui.me.user.dialog.MedalInfoTipDialog;
import com.wooya.mobile.ui.me.user.fragment.MedalWallListFragment;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import defpackage.a88;
import defpackage.b88;
import defpackage.c88;
import defpackage.dr4;
import defpackage.fxd;
import defpackage.gs7;
import defpackage.kf;
import defpackage.s78;
import defpackage.te;
import defpackage.u;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: currentUid
 */
public final class MedalWallActivity extends Hilt_MedalWallActivity {
    public static final /* synthetic */ int i = 0;
    public kf f;
    public final h42 g = new h42(dka.a.b(s78.class), new c88(this, 1), new c88(this, 0), new c88(this, 2));
    public final ArrayList h = new ArrayList();

    public final void b1(int i2) {
        kf kfVar = this.f;
        if (kfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kfVar.b.setBackgroundResource(i2 == 0 ? R.mipmap.ic_medal_wall_tab_select : R.mipmap.ic_medal_wall_tab_normal);
        kf kfVar2 = this.f;
        if (kfVar2 != null) {
            kfVar2.c.setBackgroundResource(i2 == 1 ? R.mipmap.ic_medal_wall_tab_select : R.mipmap.ic_medal_wall_tab_normal);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final boolean blackStatusBar() {
        return false;
    }

    public final void d1() {
        ArrayList arrayList = ((s78) this.g.getValue()).b;
        MedalWallInfoBean medalWallInfoBean = arrayList.isEmpty() ? null : (MedalWallInfoBean) arrayList.remove(0);
        if (medalWallInfoBean != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("data", medalWallInfoBean);
            MedalInfoTipDialog medalInfoTipDialog = new MedalInfoTipDialog();
            medalInfoTipDialog.setArguments(bundle);
            a0 supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            medalInfoTipDialog.show(supportFragmentManager, "MedalInfoTipDialog");
        }
    }

    public final void initiate() {
        long currentUid = fo2.c(IAuthCore.class).getCurrentUid();
        Bundle bundleG = gs7.g(1, "UID", "TYPE", currentUid);
        MedalWallListFragment medalWallListFragment = new MedalWallListFragment();
        medalWallListFragment.setArguments(bundleG);
        ArrayList arrayList = this.h;
        arrayList.add(medalWallListFragment);
        Bundle bundle = new Bundle();
        bundle.putLong("UID", currentUid);
        bundle.putInt("TYPE", 2);
        MedalWallListFragment medalWallListFragment2 = new MedalWallListFragment();
        medalWallListFragment2.setArguments(bundle);
        arrayList.add(medalWallListFragment2);
        kf kfVar = this.f;
        if (kfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kfVar.a.setOnClickListener(new View.OnClickListener() { // from class: w78
            public final void onClick(View view) {
                int i2 = MedalWallActivity.i;
                MedalWallActivity medalWallActivity = this.a;
                medalWallActivity.startActivity(new Intent(medalWallActivity, MedalRecordListActivity.class));
            }
        });
        kf kfVar2 = this.f;
        if (kfVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kfVar2.d.setOnClickListener(new View.OnClickListener() { // from class: x78
            public final void onClick(View view) {
                int i2 = MedalWallActivity.i;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_wear_badge_1560);
                long currentUid2 = fo2.c(IAuthCore.class).getCurrentUid();
                MedalWallActivity medalWallActivity = this.a;
                Intent intent = new Intent(medalWallActivity, MedalListActivity.class);
                intent.putExtra("UID", currentUid2);
                medalWallActivity.startActivity(intent);
            }
        });
        kf kfVar3 = this.f;
        if (kfVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kfVar3.k.setAdapter(new te((AppCompatActivity) this, 24));
        kf kfVar4 = this.f;
        if (kfVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kfVar4.k.registerOnPageChangeCallback(new a88(this));
        kf kfVar5 = this.f;
        if (kfVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kfVar5.b.setOnClickListener(new View.OnClickListener() { // from class: y78
            public final void onClick(View view) {
                int i2 = MedalWallActivity.i;
                MedalWallActivity medalWallActivity = this.a;
                medalWallActivity.b1(0);
                kf kfVar6 = medalWallActivity.f;
                if (kfVar6 != null) {
                    kfVar6.k.setCurrentItem(0);
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        kf kfVar6 = this.f;
        if (kfVar6 != null) {
            kfVar6.c.setOnClickListener(new View.OnClickListener() { // from class: z78
                public final void onClick(View view) {
                    int i2 = MedalWallActivity.i;
                    MedalWallActivity medalWallActivity = this.a;
                    medalWallActivity.b1(1);
                    kf kfVar7 = medalWallActivity.f;
                    if (kfVar7 != null) {
                        kfVar7.k.setCurrentItem(1);
                    } else {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.ui.me.user.activity.Hilt_MedalWallActivity
    public final void onCreate(Bundle bundle) {
        AppDot appDot;
        super.onCreate(bundle);
        getSupportFragmentManager().g0("MedalInfoTipDialog_RESULT", this, new dr4(this, 28));
        h42 h42Var = this.g;
        int count = 0;
        int i2 = 14;
        ((s78) h42Var.getValue()).i.e(this, new u(i2, new b88(this, count)));
        ((s78) h42Var.getValue()).g.e(this, new u(i2, new b88(this, 1)));
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            kf kfVar = this.f;
            if (kfVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.g(kfVar.f, cacheLoginUserInfo.avatar, true, 0, 4);
            kf kfVar2 = this.f;
            if (kfVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            kfVar2.j.setText(cacheLoginUserInfo.nick);
        }
        Map map = (Map) AppViewModel.Companion.get().getDotList().d();
        if (map != null && (appDot = (AppDot) map.get("DOT_MEDAL_GET")) != null) {
            count = appDot.getCount();
        }
        if (count > 0) {
            final s78 s78Var = (s78) h42Var.getValue();
            fxd fxdVar = s78Var.a;
            fxdVar.getRequest(UriProvider.medalAchievementPopUp(), fxdVar.getDefaultParams(), new HttpRequestCallBack<List<? extends MedalWallInfoBean>>() { // from class: com.wooya.mobile.ui.me.viewmodels.MedalViewModel$getPopUp$1
                public final void onSuccess(String str, Object obj) {
                    List list = (List) obj;
                    if (list != null) {
                        s78 s78Var2 = s78Var;
                        s78Var2.b.addAll(list);
                        s78Var2.f.k(Boolean.TRUE);
                    }
                }

                public final void onFailure(int i3, String str) {
                }
            });
        }
        kf kfVar3 = this.f;
        if (kfVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kfVar3.e.setOnClickListener(new View.OnClickListener() { // from class: t78
            public final void onClick(View view) {
                int i3 = MedalWallActivity.i;
                this.a.finish();
            }
        });
        kf kfVar4 = this.f;
        if (kfVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kfVar4.h.setOnClickListener(new View.OnClickListener() { // from class: u78
            public final void onClick(View view) {
                int i3 = MedalWallActivity.i;
                MedalWallActivity medalWallActivity = this.a;
                medalWallActivity.startActivity(new Intent(medalWallActivity, MedalRankListActivity.class));
            }
        });
        kf kfVar5 = this.f;
        if (kfVar5 != null) {
            kfVar5.g.setOnClickListener(new View.OnClickListener() { // from class: v78
                public final void onClick(View view) {
                    int i3 = MedalWallActivity.i;
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_badge_rule_1560);
                    int i4 = CommonWebViewActivity.S;
                    f18.H0(this.a, BaseUrl.BADGE_RULE);
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final View setContentView() {
        kf kfVarInflate = kf.inflate(getLayoutInflater());
        kfVarInflate.getClass();
        this.f = kfVarInflate;
        View root = kfVarInflate.getRoot();
        root.getClass();
        return root;
    }
}
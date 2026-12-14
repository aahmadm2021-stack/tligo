package com.wooya.mobile.ui.dynamic.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicDeleteActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicMyActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicSketchActivity;
import com.wooya.mobile.ui.dynamic.fragment.DynamicMyPostFragment;
import com.wooya.mobile.ui.dynamic.fragment.DynamicMyRelatedFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.dd;
import defpackage.j56;
import defpackage.r74;
import defpackage.te;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor)
 * Self / Owner View Signals: currentUid
 * Other-User / Visitor Signals: targetUid
 */
public final class DynamicMyActivity extends BaseMvpActivity<j56, DynamicPresenter> implements j56 {
    public static final /* synthetic */ int e = 0;
    public dd c;
    public final ArrayList d = new ArrayList();

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dd ddVarInflate = dd.inflate(getLayoutInflater());
        ddVarInflate.getClass();
        this.c = ddVarInflate;
        setContentView(ddVarInflate.getRoot());
        long currentUid = fo2.c(IAuthCore.class).getCurrentUid();
        Fragment fragmentE = getSupportFragmentManager().E("f0");
        DynamicMyPostFragment dynamicMyPostFragment = fragmentE instanceof DynamicMyPostFragment ? (DynamicMyPostFragment) fragmentE : null;
        if (dynamicMyPostFragment == null) {
            dynamicMyPostFragment = new DynamicMyPostFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putLong("targetUid", currentUid);
            bundle2.putBoolean("showEmptyTip", true);
            dynamicMyPostFragment.setArguments(bundle2);
        }
        ArrayList arrayList = this.d;
        arrayList.add(dynamicMyPostFragment);
        Fragment fragmentE2 = getSupportFragmentManager().E("f1");
        DynamicMyRelatedFragment dynamicMyRelatedFragment = fragmentE2 instanceof DynamicMyRelatedFragment ? (DynamicMyRelatedFragment) fragmentE2 : null;
        if (dynamicMyRelatedFragment == null) {
            dynamicMyRelatedFragment = new DynamicMyRelatedFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putLong("targetUid", currentUid);
            dynamicMyRelatedFragment.setArguments(bundle3);
        }
        arrayList.add(dynamicMyRelatedFragment);
        dd ddVar = this.c;
        if (ddVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ddVar.f.setAdapter(new te((AppCompatActivity) this, 15));
        dd ddVar2 = this.c;
        if (ddVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ddVar2.f.registerOnPageChangeCallback(new r74(this));
        dd ddVar3 = this.c;
        if (ddVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ddVar3.d.setOnClickListener(new View.OnClickListener() { // from class: m74
            public final void onClick(View view) {
                dd ddVar4 = this.a.c;
                if (ddVar4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                ddVar4.f.setCurrentItem(0);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_dynamic_page_click_mine_publisht_v1_6_0_0);
            }
        });
        dd ddVar4 = this.c;
        if (ddVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ddVar4.e.setOnClickListener(new View.OnClickListener() { // from class: n74
            public final void onClick(View view) {
                dd ddVar5 = this.a.c;
                if (ddVar5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                ddVar5.f.setCurrentItem(1);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_dynamic_page_click_button_related_v1_6_0_0);
            }
        });
        dd ddVar5 = this.c;
        if (ddVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ddVar5.a.setOnClickListener(new View.OnClickListener() { // from class: o74
            public final void onClick(View view) {
                int i = DynamicMyActivity.e;
                this.a.finish();
            }
        });
        dd ddVar6 = this.c;
        if (ddVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ddVar6.b.setOnClickListener(new View.OnClickListener() { // from class: p74
            public final void onClick(View view) {
                int i = DynamicMyActivity.e;
                DynamicMyActivity dynamicMyActivity = this.a;
                dynamicMyActivity.startActivity(new Intent(dynamicMyActivity, DynamicDeleteActivity.class));
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_dynamic_page_click_trash_v1_6_0_0);
            }
        });
        dd ddVar7 = this.c;
        if (ddVar7 != null) {
            ddVar7.c.setOnClickListener(new View.OnClickListener() { // from class: q74
                public final void onClick(View view) {
                    int i = DynamicMyActivity.e;
                    DynamicMyActivity dynamicMyActivity = this.a;
                    dynamicMyActivity.startActivity(new Intent(dynamicMyActivity, DynamicSketchActivity.class));
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.My_dynamic_page_click_draft_box_v1_6_0_0);
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
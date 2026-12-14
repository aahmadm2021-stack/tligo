package com.wooya.mobile.ui.dynamic.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.dynamic.DynamicRecentTopicBean;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicTopicActivity;
import com.wooya.mobile.ui.dynamic.dialog.DynamicTopicHelpDialog;
import com.wooya.mobile.ui.dynamic.fragment.DynamicListFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getDynamicTopicInfo$1;
import com.wooya.mobile.ui.me.user.activity.ShareToFansActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFriendsActivity;
import com.wooya.mobile.ui.widget.dialog.d;
import defpackage.d74;
import defpackage.j56;
import defpackage.l94;
import defpackage.nd;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
public final class DynamicTopicActivity extends BaseMvpActivity<j56, DynamicPresenter> implements j56, arb {
    public static final /* synthetic */ int k = 0;
    public nd c;
    public final ta7 d;
    public final ta7 f;
    public final ta7 g;
    public DynamicRecentTopicBean h;
    public final ug j;
    public final ta7 e = kotlin.a.b(new d74(11));
    public boolean i = true;

    public DynamicTopicActivity() {
        final int i = 1;
        this.d = kotlin.a.b(new Function0(this) { // from class: k94
            public final /* synthetic */ DynamicTopicActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                DynamicTopicActivity dynamicTopicActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = DynamicTopicActivity.k;
                        boolean z = false;
                        return new d(dynamicTopicActivity, z, 240, z);
                    case 1:
                        int i4 = DynamicTopicActivity.k;
                        return Long.valueOf(dynamicTopicActivity.getIntent().getLongExtra("id", 0L));
                    default:
                        int i5 = DynamicTopicActivity.k;
                        return dynamicTopicActivity.getIntent().getStringExtra("topic");
                }
            }
        });
        final int i2 = 2;
        this.f = kotlin.a.b(new Function0(this) { // from class: k94
            public final /* synthetic */ DynamicTopicActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                DynamicTopicActivity dynamicTopicActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = DynamicTopicActivity.k;
                        boolean z = false;
                        return new d(dynamicTopicActivity, z, 240, z);
                    case 1:
                        int i5 = DynamicTopicActivity.k;
                        return Long.valueOf(dynamicTopicActivity.getIntent().getLongExtra("id", 0L));
                    default:
                        int i6 = DynamicTopicActivity.k;
                        return dynamicTopicActivity.getIntent().getStringExtra("topic");
                }
            }
        });
        final int i3 = 0;
        this.g = kotlin.a.b(new Function0(this) { // from class: k94
            public final /* synthetic */ DynamicTopicActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                DynamicTopicActivity dynamicTopicActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = DynamicTopicActivity.k;
                        boolean z = false;
                        return new d(dynamicTopicActivity, z, 240, z);
                    case 1:
                        int i6 = DynamicTopicActivity.k;
                        return Long.valueOf(dynamicTopicActivity.getIntent().getLongExtra("id", 0L));
                    default:
                        int i7 = DynamicTopicActivity.k;
                        return dynamicTopicActivity.getIntent().getStringExtra("topic");
                }
            }
        });
        this.j = registerForActivityResult(new tg(1), new l94(this, i3));
    }

    public final void E3() {
        DynamicRecentTopicBean dynamicRecentTopicBean = this.h;
        if (dynamicRecentTopicBean != null) {
            Intent intentPutExtra = new Intent(this, ShareToFansActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_DYNAMIC_TOPIC()).putExtra("dataJson", JsonParser.toJson(dynamicRecentTopicBean));
            intentPutExtra.getClass();
            startActivity(intentPutExtra);
        }
    }

    public final void H5() {
        DynamicRecentTopicBean dynamicRecentTopicBean = this.h;
        if (dynamicRecentTopicBean != null) {
            Intent intentPutExtra = new Intent(this, ShareToFriendsActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_DYNAMIC_TOPIC()).putExtra("dataJson", JsonParser.toJson(dynamicRecentTopicBean));
            intentPutExtra.getClass();
            startActivity(intentPutExtra);
        }
    }

    @Override // defpackage.j56
    public final void O4(DynamicRecentTopicBean dynamicRecentTopicBean) {
        nd ndVar = this.c;
        if (ndVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ndVar.o.setText(dynamicRecentTopicBean.getName());
        nd ndVar2 = this.c;
        if (ndVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ndVar2.p.setText("#" + dynamicRecentTopicBean.getName() + "#");
        nd ndVar3 = this.c;
        if (ndVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ndVar3.l.setText(String.valueOf(dynamicRecentTopicBean.getDiscussCount()));
        nd ndVar4 = this.c;
        if (ndVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ndVar4.n.setText(dynamicRecentTopicBean.getNick());
        nd ndVar5 = this.c;
        if (ndVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.g(ndVar5.g, dynamicRecentTopicBean.getAvatar(), false, 0, 6);
        this.h = dynamicRecentTopicBean;
    }

    public final void W0() {
        DynamicRecentTopicBean dynamicRecentTopicBean = this.h;
        if (dynamicRecentTopicBean != null) {
            int i = DynamicCreateActivity.J;
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_topic_page_card_1660);
            Intent intent = new Intent(this, DynamicCreateActivity.class);
            intent.putExtra("shareTopic", dynamicRecentTopicBean).putExtra("isSketch", false);
            startActivity(intent);
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        nd ndVarInflate = nd.inflate(getLayoutInflater());
        ndVarInflate.getClass();
        this.c = ndVarInflate;
        setContentView(ndVarInflate.a);
        DynamicListFragment dynamicListFragmentE = getSupportFragmentManager().E("DynamicListFragment");
        DynamicListFragment dynamicListFragment = dynamicListFragmentE instanceof DynamicListFragment ? dynamicListFragmentE : null;
        ta7 ta7Var = this.d;
        if (dynamicListFragment == null) {
            long jLongValue = ((Number) ta7Var.getValue()).longValue();
            dynamicListFragment = new DynamicListFragment();
            dynamicListFragment.setArguments(yo2.g(10, "type", "topicId", jLongValue));
        }
        nd ndVar = this.c;
        if (ndVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ndVar.h.setOnClickListener(new View.OnClickListener() { // from class: j94
            public final void onClick(View view) {
                int i = DynamicTopicActivity.k;
                this.a.finish();
            }
        });
        nd ndVar2 = this.c;
        if (ndVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ndVar2.c.changeGradientColor(new int[]{((Number) this.e.getValue()).intValue(), 16777215});
        nd ndVar3 = this.c;
        if (ndVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ndVar3.j.setOnClickListener(new View.OnClickListener() { // from class: m94
            public final void onClick(View view) {
                DynamicTopicActivity dynamicTopicActivity = this.a;
                if (dynamicTopicActivity.i) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.check_topic_establishment_standards_1660);
                }
                int iIntValue = ((Number) dynamicTopicActivity.e.getValue()).intValue();
                Bundle bundle2 = new Bundle();
                bundle2.putInt("color", iIntValue);
                bundle2.putBoolean("showCreate", false);
                DynamicTopicHelpDialog dynamicTopicHelpDialog = new DynamicTopicHelpDialog();
                dynamicTopicHelpDialog.setArguments(bundle2);
                dynamicTopicHelpDialog.show(dynamicTopicActivity.getSupportFragmentManager(), "DynamicTopicHelpDialog");
            }
        });
        nd ndVar4 = this.c;
        if (ndVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ndVar4.b.setOnClickListener(new View.OnClickListener() { // from class: n94
            public final void onClick(View view) {
                DynamicTopicActivity dynamicTopicActivity = this.a;
                ug ugVar = dynamicTopicActivity.j;
                int i = DynamicCreateActivity.J;
                ugVar.a(x34.d(dynamicTopicActivity, (String) dynamicTopicActivity.f.getValue()));
            }
        });
        nd ndVar5 = this.c;
        if (ndVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ndVar5.m.setText(getResources().getString(R.string.dynamic_topic_create, new Object[]{UiStateKt.toastDefault}));
        nd ndVar6 = this.c;
        if (ndVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ndVar6.k.setOnClickListener(new View.OnClickListener() { // from class: o94
            public final void onClick(View view) {
                int i = DynamicTopicActivity.k;
                DynamicTopicActivity dynamicTopicActivity = this.a;
                ta7 ta7Var2 = dynamicTopicActivity.g;
                ((d) ta7Var2.getValue()).dismiss();
                ((d) ta7Var2.getValue()).j(dynamicTopicActivity);
                ((d) ta7Var2.getValue()).show();
            }
        });
        getSupportFragmentManager().g0("DynamicListFragment_RESULT", this, new l94(this, 1));
        getSupportFragmentManager().g0("DynamicListFragment_RESULT_REFRESH", this, new l94(this, 2));
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        nd ndVar7 = this.c;
        if (ndVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        aVar.e(ndVar7.d.getId(), dynamicListFragment, "DynamicListFragment");
        aVar.i(true, true);
        nd ndVar8 = this.c;
        if (ndVar8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ndVar8.i.setOnClickListener(new View.OnClickListener() { // from class: p94
            public final void onClick(View view) {
                int i = DynamicTopicActivity.k;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Create_dynamics_topic_page_1660);
                DynamicTopicActivity dynamicTopicActivity = this.a;
                ug ugVar = dynamicTopicActivity.j;
                int i2 = DynamicCreateActivity.J;
                ugVar.a(x34.d(dynamicTopicActivity, (String) dynamicTopicActivity.f.getValue()));
            }
        });
        DynamicPresenter mvpPresenter = getMvpPresenter();
        long jLongValue2 = ((Number) ta7Var.getValue()).longValue();
        g74 g74Var = mvpPresenter.a;
        DynamicPresenter$getDynamicTopicInfo$1 dynamicPresenter$getDynamicTopicInfo$1 = new DynamicPresenter$getDynamicTopicInfo$1(mvpPresenter);
        g74Var.getClass();
        Map defaultParams = g74Var.getDefaultParams();
        defaultParams.put("topicId", String.valueOf(jLongValue2));
        g74Var.postRequest(UriProvider.dynamicTopicInfo(), defaultParams, dynamicPresenter$getDynamicTopicInfo$1);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
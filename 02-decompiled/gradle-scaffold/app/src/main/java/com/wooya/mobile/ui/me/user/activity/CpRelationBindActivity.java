package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.StringExtKt;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.MinUserInfo;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.activity.CpRelationBindActivity;
import com.wooya.mobile.ui.me.user.adapter.CpRelationBindAdapter;
import com.wooya.mobile.ui.me.user.dialog.BindNewRelationDialog;
import com.wooya.mobile.ui.me.user.dialog.BindRelationDialogContent;
import com.wooya.mobile.ui.me.user.dialog.BindRelationType;
import com.wooya.mobile.ui.me.user.dialog.CpSpaceHelpDialog;
import com.wooya.mobile.ui.me.user.dialog.CpSpaceHelpTab;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.fxd;
import defpackage.kea;
import defpackage.o03;
import defpackage.sq2;
import defpackage.tq2;
import defpackage.uq2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: CpRelationBindActivity, CpRelationBindAdapter, CpSpaceHelpDialog, CpSpaceHelpTab, cpRelationBindActivity, cpRelationBindAdapter
 */
public final class CpRelationBindActivity extends BaseMvpListActivity<CpRelationBindAdapter, c66, MinePresenter> implements c66, kea, o03 {
    public static final /* synthetic */ int u = 0;
    public String i;
    public BindNewRelationDialog j;
    public final h42 k;
    public long l;
    public tq2 m;
    public final ta7 n;
    public final ta7 o;
    public AppToolBar p;
    public DrawableTextView q;
    public MagicIndicator r;
    public EditText s;
    public long t;

    public CpRelationBindActivity() {
        final int i = 0;
        final int i2 = 1;
        this.k = new h42(dka.a.b(com.wooya.mobile.ui.me.user.viewmodel.a.class), new uq2(this, i2), new uq2(this, i), new uq2(this, 2));
        this.n = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0(this) { // from class: rq2
            public final /* synthetic */ CpRelationBindActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i;
                CpRelationBindActivity cpRelationBindActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = CpRelationBindActivity.u;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new TabInfo(2, cpRelationBindActivity.getString(R.string.relation_2)));
                        arrayList.add(new TabInfo(3, cpRelationBindActivity.getString(R.string.relation_3)));
                        arrayList.add(new TabInfo(4, cpRelationBindActivity.getString(R.string.relation_4)));
                        return arrayList;
                    default:
                        int i5 = CpRelationBindActivity.u;
                        Intent intent = cpRelationBindActivity.getIntent();
                        return Integer.valueOf(intent != null ? intent.getIntExtra("type", 0) : 0);
                }
            }
        });
        this.o = kotlin.a.b(new Function0(this) { // from class: rq2
            public final /* synthetic */ CpRelationBindActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                CpRelationBindActivity cpRelationBindActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = CpRelationBindActivity.u;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new TabInfo(2, cpRelationBindActivity.getString(R.string.relation_2)));
                        arrayList.add(new TabInfo(3, cpRelationBindActivity.getString(R.string.relation_3)));
                        arrayList.add(new TabInfo(4, cpRelationBindActivity.getString(R.string.relation_4)));
                        return arrayList;
                    default:
                        int i5 = CpRelationBindActivity.u;
                        Intent intent = cpRelationBindActivity.getIntent();
                        return Integer.valueOf(intent != null ? intent.getIntExtra("type", 0) : 0);
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        CpRelationBindAdapter cpRelationBindAdapter = new CpRelationBindAdapter();
        cpRelationBindAdapter.setOnItemChildClickListener(this);
        cpRelationBindAdapter.setOnItemClickListener(this);
        return cpRelationBindAdapter;
    }

    public final void O(List list) {
        d1(list);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0042  */
    public final void P4(GiftInfo giftInfo, MinUserInfo minUserInfo) {
        BindRelationType bindRelationType;
        String string;
        jm3 mDialogManager = getMDialogManager();
        if (mDialogManager != null) {
            mDialogManager.b();
        }
        if (giftInfo == null) {
            return;
        }
        int i = ((CpRelationBindAdapter) this.c).a;
        if (i != 1) {
            bindRelationType = i != 2 ? BindRelationType.BROTHER : BindRelationType.BESTIE;
        } else {
            bindRelationType = BindRelationType.CLOSE_FRIEND;
        }
        BindRelationType bindRelationType2 = bindRelationType;
        String nick = minUserInfo.getNick();
        if (nick == null) {
            nick = UiStateKt.toastDefault;
        }
        String str = nick;
        String avatar = minUserInfo.getAvatar();
        String giftUrl = giftInfo.getGiftUrl();
        if (giftUrl == null) {
            giftUrl = giftInfo.getPicUrl();
        } else {
            if (StringsKt.K(giftUrl)) {
                giftUrl = null;
            }
            if (giftUrl == null) {
                giftUrl = giftInfo.getPicUrl();
            }
        }
        String str2 = giftUrl;
        String strValueOf = String.valueOf(giftInfo.getGoldPrice());
        String giftName = giftInfo.getGiftName();
        String maxLeng = StringExtKt.toMaxLeng(minUserInfo.getNick(), 6);
        int i2 = ((CpRelationBindAdapter) this.c).a;
        if (i2 != 1) {
            string = i2 != 2 ? getString(R.string.relation_4) : getString(R.string.relation_3);
        } else {
            string = getString(R.string.relation_2);
        }
        String string2 = getString(R.string.bind_relation_gift_send_tip1, new Object[]{strValueOf, giftName, maxLeng, string});
        string2.getClass();
        String string3 = getString(R.string.bind_relation_gift_send_tip2);
        string3.getClass();
        String string4 = getString(R.string.cancel);
        string4.getClass();
        String string5 = getString(R.string.confirm);
        string5.getClass();
        BindRelationDialogContent bindRelationDialogContent = new BindRelationDialogContent(bindRelationType2, str, avatar, str2, string2, string4, string5, string3);
        BindNewRelationDialog bindNewRelationDialog = new BindNewRelationDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("BindNewRelationDialog_CONTENT", bindRelationDialogContent);
        bindNewRelationDialog.setArguments(bundle);
        bindNewRelationDialog.b = new sq2(this, 0);
        bindNewRelationDialog.c = new yt(this, 7, giftInfo, minUserInfo);
        this.j = bindNewRelationDialog;
        bindNewRelationDialog.show(getSupportFragmentManager(), "BindNewRelationDialog");
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().v(this.e, this.i);
    }

    @Override // defpackage.kea
    public final void c(int i) {
        v2(i);
        MagicIndicator magicIndicator = this.r;
        if (magicIndicator == null) {
            Intrinsics.h("magicIndicator");
            throw null;
        }
        magicIndicator.c(i);
        MagicIndicator magicIndicator2 = this.r;
        if (magicIndicator2 != null) {
            magicIndicator2.b(i, 0.0f, 0);
        } else {
            Intrinsics.h("magicIndicator");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        getMvpPresenter().v(this.e, this.i);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.d = 0;
        this.e = 0;
        AppToolBar appToolBarFindViewById = findViewById(R.id.toolbar);
        appToolBarFindViewById.getClass();
        this.p = appToolBarFindViewById;
        DrawableTextView drawableTextViewFindViewById = findViewById(R.id.tv_indicator_gradient);
        drawableTextViewFindViewById.getClass();
        this.q = drawableTextViewFindViewById;
        MagicIndicator magicIndicatorFindViewById = findViewById(R.id.magic_indicator);
        magicIndicatorFindViewById.getClass();
        this.r = magicIndicatorFindViewById;
        AppToolBar appToolBar = this.p;
        if (appToolBar == null) {
            Intrinsics.h("toolbar");
            throw null;
        }
        appToolBar.setOnRightBtnClickListener(new View.OnClickListener() { // from class: oq2
            public final void onClick(View view) {
                int i = CpRelationBindActivity.u;
                new CpSpaceHelpDialog(CpSpaceHelpTab.OTHER, false).show(this.a.getSupportFragmentManager(), "CpSpaceHelpDialog");
            }
        });
        AppToolBar appToolBar2 = this.p;
        if (appToolBar2 == null) {
            Intrinsics.h("toolbar");
            throw null;
        }
        appToolBar2.setOnBackBtnListener(new View.OnClickListener() { // from class: pq2
            public final void onClick(View view) {
                int i = CpRelationBindActivity.u;
                this.a.finish();
            }
        });
        sxe.I(androidx.lifecycle.c.a(this), (CoroutineContext) null, (CoroutineStart) null, new CpRelationBindActivity$observeBindGiftSendState$1(this, null), 3);
        EditText editTextFindViewById = findViewById(R.id.et_search_input);
        editTextFindViewById.getClass();
        this.s = editTextFindViewById;
        findViewById(R.id.tv_search).setOnClickListener(new View.OnClickListener() { // from class: qq2
            public final void onClick(View view) {
                CpRelationBindActivity cpRelationBindActivity = this.a;
                EditText editText = cpRelationBindActivity.s;
                if (editText == null) {
                    Intrinsics.h("etView");
                    throw null;
                }
                cpRelationBindActivity.i = editText.getText().toString();
                cpRelationBindActivity.e = 0;
                cpRelationBindActivity.getMvpPresenter().v(cpRelationBindActivity.e, cpRelationBindActivity.i);
            }
        });
        this.m = new tq2(this, (List) this.n.getValue());
        r82 r82Var = new r82(this);
        tq2 tq2Var = this.m;
        if (tq2Var == null) {
            Intrinsics.h("indicatorAdapter");
            throw null;
        }
        r82Var.setAdapter(tq2Var);
        r82Var.setAdjustMode(true);
        MagicIndicator magicIndicator = this.r;
        if (magicIndicator == null) {
            Intrinsics.h("magicIndicator");
            throw null;
        }
        magicIndicator.setNavigator(r82Var);
        ta7 ta7Var = this.o;
        if (((Number) ta7Var.getValue()).intValue() > 1) {
            v2(((Number) ta7Var.getValue()).intValue() - 1);
            MagicIndicator magicIndicator2 = this.r;
            if (magicIndicator2 == null) {
                Intrinsics.h("magicIndicator");
                throw null;
            }
            magicIndicator2.c(((Number) ta7Var.getValue()).intValue() - 1);
            MagicIndicator magicIndicator3 = this.r;
            if (magicIndicator3 == null) {
                Intrinsics.h("magicIndicator");
                throw null;
            }
            magicIndicator3.b(((Number) ta7Var.getValue()).intValue() - 1, 0.0f, 0);
        }
        S1();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        final MinUserInfo minUserInfo;
        if (System.currentTimeMillis() - this.t < 500) {
            return;
        }
        this.t = System.currentTimeMillis();
        List data = ((CpRelationBindAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (minUserInfo = (MinUserInfo) data.get(i)) == null || minUserInfo.getRelationType() >= 0) {
            return;
        }
        this.l = minUserInfo.getUid();
        int i2 = ((CpRelationBindAdapter) this.c).a;
        if (i2 == 1) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Friends_List_bind_close_friend_1810);
        } else if (i2 == 2) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Friends_List_bind_sister_1810);
        } else if (i2 == 3) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Friends_List_bind_brother_1810);
        }
        jm3 mDialogManager = getMDialogManager();
        if (mDialogManager != null) {
            mDialogManager.p();
        }
        final MinePresenter mvpPresenter = getMvpPresenter();
        int i3 = ((CpRelationBindAdapter) this.c).a;
        mvpPresenter.getClass();
        fxd fxdVar = mvpPresenter.a;
        HttpRequestCallBack<GiftInfo> httpRequestCallBack = new HttpRequestCallBack<GiftInfo>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$getRelationBindGift$1
            public final void onFailure(int i4, String str) {
                c66 c66Var = ((t3) mvpPresenter).mMvpView;
                if (c66Var != null) {
                    c66Var.P4((GiftInfo) null, minUserInfo);
                }
            }

            public final void onSuccess(String str, Object obj) {
                GiftInfo giftInfo = (GiftInfo) obj;
                c66 c66Var = ((t3) mvpPresenter).mMvpView;
                if (c66Var != null) {
                    c66Var.P4(giftInfo, minUserInfo);
                }
            }
        };
        Map defaultParams = fxdVar.getDefaultParams();
        defaultParams.put("relationType", String.valueOf(i3));
        fxdVar.getRequest(UriProvider.getRelationBindGift(), defaultParams, httpRequestCallBack);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MinUserInfo minUserInfo;
        List data = ((CpRelationBindAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (minUserInfo = (MinUserInfo) data.get(i)) == null) {
            return;
        }
        long uid = minUserInfo.getUid();
        Intent intent = new Intent(this, UserInfoActivity.class);
        intent.putExtra("USER_ID", uid);
        startActivity(intent);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        return getString(R.string.friend);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_cp_relation_bind;
    }

    public final void v2(int i) {
        CpRelationBindAdapter cpRelationBindAdapter = (CpRelationBindAdapter) this.c;
        cpRelationBindAdapter.a = i + 1;
        cpRelationBindAdapter.notifyItemRangeChanged(0, cpRelationBindAdapter.getData().size());
        tq2 tq2Var = this.m;
        if (tq2Var == null) {
            Intrinsics.h("indicatorAdapter");
            throw null;
        }
        tq2Var.d(i);
        if (i == 0) {
            DrawableTextView drawableTextView = this.q;
            if (drawableTextView != null) {
                drawableTextView.changeSolidColor(-420087299);
                return;
            } else {
                Intrinsics.h("tvIndicatorGradient");
                throw null;
            }
        }
        if (i == 1) {
            DrawableTextView drawableTextView2 = this.q;
            if (drawableTextView2 != null) {
                drawableTextView2.changeSolidColor(-419564038);
                return;
            } else {
                Intrinsics.h("tvIndicatorGradient");
                throw null;
            }
        }
        if (i != 2) {
            return;
        }
        DrawableTextView drawableTextView3 = this.q;
        if (drawableTextView3 != null) {
            drawableTextView3.changeSolidColor(-419562507);
        } else {
            Intrinsics.h("tvIndicatorGradient");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void P1() {
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
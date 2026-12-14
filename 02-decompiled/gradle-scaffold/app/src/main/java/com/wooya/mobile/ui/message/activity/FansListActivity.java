package com.wooya.mobile.ui.message.activity;

import android.content.Intent;
import android.view.View;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel;
import com.tongdaxing.xchat_core.user.bean.fans.FansInfo;
import com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.iu4;
import defpackage.ju4;
import defpackage.lu4;
import defpackage.u;
import defpackage.vd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class FansListActivity extends Hilt_FansListActivity implements ItemListViewWrapperDelegate<FansInfo> {
    public vd f;
    public final h42 g = new h42(dka.a.b(UserRelationViewModel.class), new ju4(this, 1), new ju4(this, 0), new ju4(this, 2));
    public lu4 h;

    public final UserRelationViewModel b1() {
        return (UserRelationViewModel) this.g.getValue();
    }

    public final void initiate() {
        vd vdVar = this.f;
        if (vdVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = vdVar.a;
        int i = 1;
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
        back(appToolBar);
        vd vdVar2 = this.f;
        if (vdVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        View root = vdVar2.getRoot();
        root.getClass();
        lu4 lu4Var = new lu4(this, root);
        lu4Var.set_itemListViewWrapperDelegate(this);
        lu4Var.doLoadNextPageData();
        this.h = lu4Var;
        int i2 = 11;
        b1().get_fansList().e(this, new u(i2, new iu4(this, i)));
        b1().get_uiState().e(this, new u(i2, new iu4(this, 0)));
        b1().get_fansListFriendState().e(this, new u(i2, new iu4(this, 2)));
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final void listViewControllerOnItemChildSelected(FansInfo fansInfo, int i, View view) {
        FansInfo fansInfo2 = fansInfo;
        fansInfo2.getClass();
        boolean zIsMyFriend = fansInfo2.isMyFriend();
        UserRelationViewModel userRelationViewModelB1 = b1();
        if (zIsMyFriend) {
            userRelationViewModelB1.cancelPraise(fansInfo2.getUid());
        } else {
            userRelationViewModelB1.praised(fansInfo2.getUid());
        }
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final void listViewControllerOnItemSelected(FansInfo fansInfo, int i) {
        FansInfo fansInfo2 = fansInfo;
        fansInfo2.getClass();
        long uid = fansInfo2.getUid();
        Intent intent = new Intent(this, UserInfoActivity.class);
        intent.putExtra("USER_ID", uid);
        startActivity(intent);
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final void refreshOrLoadMore(int i) {
        b1().getFansList(i);
    }

    public final View setContentView() {
        vd vdVarInflate = vd.inflate(getLayoutInflater());
        vdVarInflate.getClass();
        this.f = vdVarInflate;
        View root = vdVarInflate.getRoot();
        root.getClass();
        return root;
    }
}
package com.wooya.mobile.ui.me.user.activity;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.share.ShareMemberInfo;
import com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate;
import defpackage.fi;
import defpackage.gs7;
import defpackage.jrb;
import defpackage.rsb;
import defpackage.ssb;
import defpackage.u;
import defpackage.usb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class ShareToFriendsActivity extends Hilt_ShareToFriendsActivity implements ItemListViewWrapperDelegate<ShareMemberInfo> {
    public static final /* synthetic */ int l = 0;
    public fi j;
    public jrb k;

    public final void initiate() {
        fi fiVar = this.j;
        if (fiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = fiVar.c;
        appToolBar.getClass();
        back(appToolBar);
        fi fiVar2 = this.j;
        if (fiVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int i = 0;
        CommonViewExtKt.selected(fiVar2.e, false);
        fi fiVar3 = this.j;
        if (fiVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        View root = fiVar3.getRoot();
        root.getClass();
        jrb jrbVar = new jrb(root, this);
        jrbVar.set_itemListViewWrapperDelegate(this);
        jrbVar.doLoadNextPageData();
        this.k = jrbVar;
        int i2 = 19;
        X0().get_shareMemberList().e(this, new u(i2, new usb(this, 1)));
        X0().get_hasShareUidsList().e(this, new u(i2, new usb(this, 2)));
        X0().get_uiState().e(this, new u(i2, new usb(this, i)));
        fi fiVar4 = this.j;
        if (fiVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = fiVar4.d;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new rsb(appCompatTextView, this));
        }
        fi fiVar5 = this.j;
        if (fiVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView2 = fiVar5.e;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setOnClickListener(new ssb(appCompatTextView2, this));
        }
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final /* bridge */ void listViewControllerOnItemChildSelected(ShareMemberInfo shareMemberInfo, int i, View view) {
        super.listViewControllerOnItemChildSelected(shareMemberInfo, i, view);
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final void listViewControllerOnItemSelected(ShareMemberInfo shareMemberInfo, int i) {
        ShareMemberInfo shareMemberInfo2 = shareMemberInfo;
        shareMemberInfo2.getClass();
        jrb jrbVar = this.k;
        if (jrbVar == null) {
            Intrinsics.h("_itemListViewWrapper");
            throw null;
        }
        jrbVar.d(shareMemberInfo2, i);
        fi fiVar = this.j;
        if (fiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = fiVar.e;
        jrb jrbVar2 = this.k;
        if (jrbVar2 != null) {
            CommonViewExtKt.selected(appCompatTextView, jrbVar2.b > 0);
        } else {
            Intrinsics.h("_itemListViewWrapper");
            throw null;
        }
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final void refreshOrLoadMore(int i) {
        fi fiVar = this.j;
        if (fiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        X0().getShareFriendsList(i, gs7.m(fiVar.b));
    }

    public final View setContentView() {
        fi fiVarInflate = fi.inflate(getLayoutInflater());
        fiVarInflate.getClass();
        this.j = fiVarInflate;
        View root = fiVarInflate.getRoot();
        root.getClass();
        return root;
    }
}
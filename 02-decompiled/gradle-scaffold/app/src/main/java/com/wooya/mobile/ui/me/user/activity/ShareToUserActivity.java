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
import defpackage.u;
import defpackage.wsb;
import defpackage.xsb;
import defpackage.zsb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

public final class ShareToUserActivity extends Hilt_ShareToUserActivity implements ItemListViewWrapperDelegate<ShareMemberInfo> {
    public static final /* synthetic */ int m = 0;
    public final ta7 j = kotlin.a.b(new h3b(this, 14));
    public fi k;
    public jrb l;

    public final void initiate() {
        fi fiVar = this.k;
        if (fiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = fiVar.c;
        appToolBar.getClass();
        back(appToolBar);
        fi fiVar2 = this.k;
        if (fiVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int i = 0;
        CommonViewExtKt.selected(fiVar2.e, false);
        fi fiVar3 = this.k;
        if (fiVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        View root = fiVar3.getRoot();
        root.getClass();
        jrb jrbVar = new jrb(root, this);
        jrbVar.set_itemListViewWrapperDelegate(this);
        jrbVar.doLoadNextPageData();
        this.l = jrbVar;
        int i2 = 20;
        X0().get_shareMemberList().e(this, new u(i2, new zsb(this, 1)));
        X0().get_hasShareUidsList().e(this, new u(i2, new zsb(this, 2)));
        X0().get_uiState().e(this, new u(i2, new zsb(this, i)));
        fi fiVar4 = this.k;
        if (fiVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = fiVar4.d;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new wsb(appCompatTextView, this));
        }
        fi fiVar5 = this.k;
        if (fiVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView2 = fiVar5.e;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setOnClickListener(new xsb(appCompatTextView2, this));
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
        if (((Number) this.j.getValue()).intValue() == 0) {
            fi fiVar = this.k;
            if (fiVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            AppCompatTextView appCompatTextView = fiVar.e;
            jrb jrbVar = this.l;
            if (jrbVar == null) {
                Intrinsics.h("_itemListViewWrapper");
                throw null;
            }
            CommonViewExtKt.selected(appCompatTextView, jrbVar.b > 0);
        }
        jrb jrbVar2 = this.l;
        if (jrbVar2 != null) {
            jrbVar2.d(shareMemberInfo2, i);
        } else {
            Intrinsics.h("_itemListViewWrapper");
            throw null;
        }
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final void refreshOrLoadMore(int i) {
        fi fiVar = this.k;
        if (fiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        String strM = gs7.m(fiVar.b);
        if (((Number) this.j.getValue()).intValue() == 0) {
            X0().getChatList(i, strM);
        }
    }

    public final View setContentView() {
        fi fiVarInflate = fi.inflate(getLayoutInflater());
        fiVarInflate.getClass();
        this.k = fiVarInflate;
        View root = fiVarInflate.getRoot();
        root.getClass();
        return root;
    }
}
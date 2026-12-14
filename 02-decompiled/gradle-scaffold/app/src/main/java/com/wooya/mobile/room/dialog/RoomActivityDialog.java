package com.wooya.mobile.room.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tongdaxing.xchat_core.redpacket.bean.ActionDialogInfo;
import com.wooya.mobile.base.fragment.BaseStatusDialogFragment;
import com.wooya.mobile.room.dialog.RoomActivityDialog;
import com.wooya.mobile.ui.web.js.ActiveJSInterface;
import defpackage.iz0;
import defpackage.qn3;
import defpackage.wta;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Bomb / LuckyBox Trigger & Claim
 * Detected Roles: Bomb / LuckyBox / Red-Packet Mechanics
 * Domain Role Signals: redpacket
 */

public final class RoomActivityDialog extends BaseStatusDialogFragment {
    public int c;
    public qn3 d;

    @Override // com.wooya.mobile.base.fragment.BaseStatusDialogFragment
    public final void initiate() {
        zg7 lifecycle = getLifecycle();
        qn3 qn3Var = this.d;
        if (qn3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lifecycle.a(qn3Var.f);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("actionDialogInfoList") : null;
        ArrayList arrayList = serializable instanceof ArrayList ? (ArrayList) serializable : null;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        Bundle arguments2 = getArguments();
        int i = arguments2 != null ? arguments2.getInt("actId") : 0;
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((ActionDialogInfo) it.next()).getActId() == i) {
                break;
            } else {
                i2++;
            }
        }
        this.c = i2;
        qn3 qn3Var2 = this.d;
        if (qn3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qn3Var2.c.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        int I = n10.I(getContext(), 14.0f);
        int I2 = n10.I(getContext(), 50.0f);
        int I3 = n10.I(getContext(), 4.0f);
        qn3 qn3Var3 = this.d;
        if (qn3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qn3Var3.c.addItemDecoration(new wta(I, I3, arrayList, I2));
        qn3 qn3Var4 = this.d;
        if (qn3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView recyclerView = qn3Var4.c;
        BaseQuickAdapter<ActionDialogInfo, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<ActionDialogInfo, BaseViewHolder>(arrayList) { // from class: com.wooya.mobile.room.dialog.RoomActivityDialog.initiate.3
            public final void convert(BaseViewHolder baseViewHolder, Object obj) {
                ActionDialogInfo actionDialogInfo = (ActionDialogInfo) obj;
                baseViewHolder.getClass();
                if (actionDialogInfo == null) {
                    return;
                }
                baseViewHolder.setVisible(R.id.iv_bg, RoomActivityDialog.this.c == baseViewHolder.getAdapterPosition());
                com.tongdaxing.erban.libcommon.glide.a.E(baseViewHolder.getView(R.id.iv), actionDialogInfo.getAlertWinPic(), R.mipmap.ic_activity_banner_placeholder);
            }
        };
        baseQuickAdapter.setOnItemClickListener(new sq8(this, arrayList));
        recyclerView.setAdapter(baseQuickAdapter);
        qn3 qn3Var5 = this.d;
        if (qn3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        WebView webview = qn3Var5.f.getWebview();
        if (webview != null) {
            webview.loadUrl(((ActionDialogInfo) arrayList.get(this.c)).getSkipUrl());
        }
        qn3 qn3Var6 = this.d;
        if (qn3Var6 != null) {
            qn3Var6.b.setOnClickListener(new View.OnClickListener() { // from class: vta
                public final void onClick(View view) {
                    RoomActivityDialog roomActivityDialog = this.a;
                    int I4 = n10.I(roomActivityDialog.getContext(), n10.O(roomActivityDialog.getContext()));
                    qn3 qn3Var7 = roomActivityDialog.d;
                    if (qn3Var7 != null) {
                        qn3Var7.c.smoothScrollBy(I4, 0);
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        qn3 qn3VarBind = qn3.bind(layoutInflater.inflate(R.layout.dialog_room_activity, viewGroup, false));
        qn3VarBind.getClass();
        this.d = qn3VarBind;
        return qn3VarBind.a;
    }

    public final void onDestroyView() {
        qn3 qn3Var = this.d;
        if (qn3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qn3Var.f.a();
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseStatusDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        qn3 qn3Var = this.d;
        if (qn3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        WebView webview = qn3Var.f.getWebview();
        if (webview != null) {
            webview.getSettings().setCacheMode(-1);
            webview.getSettings().setDomStorageEnabled(true);
            webview.getSettings().setDatabaseEnabled(true);
            webview.getSettings().setJavaScriptEnabled(true);
            webview.getSettings().setUseWideViewPort(true);
            webview.getSettings().setTextZoom(100);
            ActiveJSInterface activeJSInterface = new ActiveJSInterface(new WeakReference(this));
            webview.addJavascriptInterface(activeJSInterface, "androidJsObj");
            webview.addJavascriptInterface(activeJSInterface, "LigoLiveAndroid");
            webview.setWebChromeClient(new iz0(this, 1));
            webview.setWebViewClient(new m32(this, 1));
            webview.getSettings().setUserAgentString(webview.getSettings().getUserAgentString() + "yumengAppAndroid");
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseStatusDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseStatusDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-1, -2);
    }
}
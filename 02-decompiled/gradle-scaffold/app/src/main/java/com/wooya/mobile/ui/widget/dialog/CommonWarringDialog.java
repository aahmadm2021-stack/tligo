package com.wooya.mobile.ui.widget.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jph.takephoto.app.TakePhotoFragmentDialog;
import com.jph.takephoto.model.TResult;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ViewExtKt;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.ui.widget.dialog.CommonWarringDialog;
import defpackage.nk3;
import defpackage.p92;
import defpackage.s92;
import io.agora.rtc2.internal.AudioRoutingController;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(BaseMvpPresenter.class)
public final class CommonWarringDialog extends TakePhotoFragmentDialog<h66, BaseMvpPresenter<h66>> implements h66, TextWatcher {
    public static final /* synthetic */ int o = 0;
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final String i;
    public final String j;
    public pj5 k;
    public final ArrayList l;
    public nk3 m;
    public int n;

    public CommonWarringDialog(String str, String str2, String str3, boolean z, boolean z2, String str4, int i) {
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        boolean z3 = (i & 16) == 0;
        String stringFromId = (i & 256) != 0 ? BasicConfig.INSTANCE.getStringFromId(R.string.cancel) : null;
        str4 = (i & AudioRoutingController.DEVICE_OUT_BLUETOOTH_A2DP_SPEAKER) != 0 ? BasicConfig.INSTANCE.getStringFromId(R.string.confirm) : str4;
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = z3;
        this.f = true;
        this.g = z2;
        this.h = 6;
        this.i = stringFromId;
        this.j = str4;
        this.l = new ArrayList();
        this.n = 1;
    }

    public static final void U6(View view, CommonWarringDialog commonWarringDialog, Rect rect, View view2, WindowInsets windowInsets) {
        int i;
        Window window;
        view2.getClass();
        windowInsets.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            view.setPadding(0, 0, 0, windowInsets.getInsets(WindowInsets.Type.ime()).bottom);
            return;
        }
        Rect rect2 = new Rect();
        Dialog dialog = commonWarringDialog.getDialog();
        View decorView = (dialog == null || (window = dialog.getWindow()) == null) ? null : window.getDecorView();
        if (decorView != null) {
            decorView.getWindowVisibleDisplayFrame(rect2);
        }
        int i2 = rect.bottom;
        if (i2 == 0 || (i = rect2.bottom) == 0) {
            return;
        }
        int i3 = i2 - i;
        if (decorView != null) {
            decorView.setPadding(0, 0, 0, i3);
        }
    }

    public final void V6() {
        nk3 nk3Var = this.m;
        if (nk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        if (TextUtils.isEmpty(String.valueOf(nk3Var.i.getText())) && this.f) {
            nk3 nk3Var2 = this.m;
            if (nk3Var2 != null) {
                nk3Var2.c.setAlpha(0.5f);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        if (this.l.isEmpty() && this.g) {
            nk3 nk3Var3 = this.m;
            if (nk3Var3 != null) {
                nk3Var3.c.setAlpha(0.5f);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        nk3 nk3Var4 = this.m;
        if (nk3Var4 != null) {
            nk3Var4.c.setAlpha(1.0f);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void afterTextChanged(Editable editable) {
        int length = editable != null ? editable.length() : 0;
        nk3 nk3Var = this.m;
        if (nk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        nk3Var.o.setText(StringUtils.INSTANCE.toRichText(R.string.text_input_count, y42.h(new String[]{String.valueOf(length), "200"}), kotlin.collections.a.b(-13331713)));
        V6();
    }

    public final int getTheme() {
        return R.style.ErbanBottomSheetDialog;
    }

    public final void initView(View view, Bundle bundle) {
        view.getClass();
        nk3 nk3VarBind = nk3.bind(view);
        nk3VarBind.getClass();
        this.m = nk3VarBind;
        nk3VarBind.q.setText(this.a);
        nk3 nk3Var = this.m;
        if (nk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        TextView textView = nk3Var.r;
        String str = this.b;
        textView.setText(str);
        nk3 nk3Var2 = this.m;
        if (nk3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(nk3Var2.r, !TextUtils.isEmpty(str));
        nk3 nk3Var3 = this.m;
        if (nk3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        TextView textView2 = nk3Var3.p;
        String str2 = this.c;
        textView2.setText(str2);
        nk3 nk3Var4 = this.m;
        if (nk3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(nk3Var4.p, !TextUtils.isEmpty(str2));
        nk3 nk3Var5 = this.m;
        if (nk3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(nk3Var5.l, this.d);
        nk3 nk3Var6 = this.m;
        if (nk3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(nk3Var6.m, this.e);
        nk3 nk3Var7 = this.m;
        if (nk3Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        LinearLayout linearLayout = nk3Var7.k;
        boolean z = this.f;
        CommonViewExtKt.visible(linearLayout, z);
        nk3 nk3Var8 = this.m;
        if (nk3Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(nk3Var8.i, z);
        nk3 nk3Var9 = this.m;
        if (nk3Var9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        LinearLayout linearLayout2 = nk3Var9.j;
        boolean z2 = this.g;
        CommonViewExtKt.visible(linearLayout2, z2);
        nk3 nk3Var10 = this.m;
        if (nk3Var10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(nk3Var10.n, z2);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(true);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        String str3 = this.i;
        boolean zIsEmpty = TextUtils.isEmpty(str3);
        nk3 nk3Var11 = this.m;
        if (zIsEmpty) {
            if (nk3Var11 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(nk3Var11.b);
        } else {
            if (nk3Var11 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(nk3Var11.b);
            nk3 nk3Var12 = this.m;
            if (nk3Var12 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            nk3Var12.b.setText(str3);
        }
        String str4 = this.j;
        boolean zIsEmpty2 = TextUtils.isEmpty(str4);
        nk3 nk3Var13 = this.m;
        if (zIsEmpty2) {
            if (nk3Var13 != null) {
                CommonViewExtKt.setGone(nk3Var13.c);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        if (nk3Var13 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(nk3Var13.c);
        nk3 nk3Var14 = this.m;
        if (nk3Var14 != null) {
            nk3Var14.c.setText(str4);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void onDestroy() {
        this.k = null;
        super/*com.hule.core.mvp.base.AbstractMvpDialogFragment*/.onDestroy();
    }

    public final void onDestroyView() {
        super.onDestroyView();
        nk3 nk3Var = this.m;
        if (nk3Var != null) {
            nk3Var.i.removeTextChangedListener(this);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        this.k = null;
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2) {
        if (isAdded()) {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.b();
            }
            if (str == null) {
                toast(getString(R.string.upload_failed));
                return;
            }
            this.l.add(str);
            nk3 nk3Var = this.m;
            if (nk3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            RecyclerView.Adapter adapter = nk3Var.n.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            V6();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        toast(getString(R.string.upload_failed));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        View decorView;
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment*/.onViewCreated(view, bundle);
        Rect rect = new Rect();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.getWindowVisibleDisplayFrame(rect);
        }
        view.setOnApplyWindowInsetsListener(new p92(view, this, rect));
        nk3 nk3Var = this.m;
        if (nk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i = 0;
        for (Object obj : y42.d(new TextView[]{nk3Var.d, nk3Var.e, nk3Var.f, nk3Var.g, nk3Var.h})) {
            int i2 = i + 1;
            if (i < 0) {
                y42.n();
                throw null;
            }
            ((TextView) obj).setOnClickListener(new View.OnClickListener() { // from class: q92
                public final void onClick(View view2) {
                    int i3;
                    int i4 = CommonWarringDialog.o;
                    int i5 = i;
                    if (i5 == 0) {
                        i3 = 1;
                    } else if (i5 == 1) {
                        i3 = 3;
                    } else if (i5 != 2) {
                        i3 = i5 != 3 ? -1 : 30;
                    } else {
                        i3 = 7;
                    }
                    CommonWarringDialog commonWarringDialog = this.a;
                    commonWarringDialog.n = i3;
                    nk3 nk3Var2 = commonWarringDialog.m;
                    if (nk3Var2 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ViewExtKt.setLeftDrawable(nk3Var2.d, i5 == 0 ? R.mipmap.ic_userinfo_reset_sex_select : R.mipmap.ic_userinfo_reset_sex_normal);
                    nk3 nk3Var3 = commonWarringDialog.m;
                    if (nk3Var3 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ViewExtKt.setLeftDrawable(nk3Var3.e, 1 == i5 ? R.mipmap.ic_userinfo_reset_sex_select : R.mipmap.ic_userinfo_reset_sex_normal);
                    nk3 nk3Var4 = commonWarringDialog.m;
                    if (nk3Var4 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ViewExtKt.setLeftDrawable(nk3Var4.f, 2 == i5 ? R.mipmap.ic_userinfo_reset_sex_select : R.mipmap.ic_userinfo_reset_sex_normal);
                    nk3 nk3Var5 = commonWarringDialog.m;
                    if (nk3Var5 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ViewExtKt.setLeftDrawable(nk3Var5.g, 3 == i5 ? R.mipmap.ic_userinfo_reset_sex_select : R.mipmap.ic_userinfo_reset_sex_normal);
                    nk3 nk3Var6 = commonWarringDialog.m;
                    if (nk3Var6 != null) {
                        ViewExtKt.setLeftDrawable(nk3Var6.h, 4 == i5 ? R.mipmap.ic_userinfo_reset_sex_select : R.mipmap.ic_userinfo_reset_sex_normal);
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
            });
            i = i2;
        }
        nk3 nk3Var2 = this.m;
        if (nk3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        nk3Var2.c.setOnClickListener(new View.OnClickListener() { // from class: r92
            public final void onClick(View view2) {
                CommonWarringDialog commonWarringDialog = this.a;
                nk3 nk3Var3 = commonWarringDialog.m;
                ArrayList arrayList = commonWarringDialog.l;
                if (nk3Var3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                if (TextUtils.isEmpty(String.valueOf(nk3Var3.i.getText())) && commonWarringDialog.f) {
                    return;
                }
                if (arrayList.isEmpty() && commonWarringDialog.g) {
                    SingleToastUtil.showToast(R.string.dynamic_delete_img_select_tip2);
                    return;
                }
                pj5 pj5Var = commonWarringDialog.k;
                if (pj5Var != null) {
                    Integer numValueOf = Integer.valueOf(commonWarringDialog.n);
                    nk3 nk3Var4 = commonWarringDialog.m;
                    if (nk3Var4 != null) {
                        pj5Var.invoke(commonWarringDialog, numValueOf, String.valueOf(nk3Var4.i.getText()), arrayList);
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
            }
        });
        nk3 nk3Var3 = this.m;
        if (nk3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        nk3Var3.i.addTextChangedListener(this);
        nk3 nk3Var4 = this.m;
        if (nk3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        nk3Var4.n.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        nk3 nk3Var5 = this.m;
        if (nk3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView recyclerView = nk3Var5.n;
        BaseQuickAdapter<String, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<String, BaseViewHolder>(this.l) { // from class: com.wooya.mobile.ui.widget.dialog.CommonWarringDialog.initView.3
            public final void convert(BaseViewHolder baseViewHolder, Object obj2) {
                String str = (String) obj2;
                baseViewHolder.getClass();
                if (str == null) {
                    CommonViewExtKt.setInvisible(baseViewHolder.getView(R.id.iv_delete));
                    com.tongdaxing.erban.libcommon.glide.a.s(baseViewHolder.getView(R.id.iv), R.mipmap.ic_dynamic_delete_img_add);
                } else {
                    baseViewHolder.addOnClickListener(new int[]{R.id.iv_delete});
                    CommonViewExtKt.setVisible(baseViewHolder.getView(R.id.iv_delete));
                    com.tongdaxing.erban.libcommon.glide.a.q(baseViewHolder.getView(R.id.iv), str);
                }
            }

            public final Object getItem(int i3) {
                if (i3 == getData().size()) {
                    return null;
                }
                return (String) getData().get(i3);
            }

            public final int getItemCount() {
                CommonWarringDialog commonWarringDialog = CommonWarringDialog.this;
                return Math.min(commonWarringDialog.l.size() + 1, commonWarringDialog.h);
            }

            public final int getItemViewType(int i3) {
                return 0;
            }
        };
        baseQuickAdapter.setOnItemClickListener(new s92(this));
        baseQuickAdapter.setOnItemChildClickListener(new s92(this));
        recyclerView.setAdapter(baseQuickAdapter);
    }

    public final int setContentLayout() {
        return R.layout.dialog_common_warring;
    }

    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (window != null) {
            window.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        }
        if (window != null) {
            window.setSoftInputMode(32);
        }
        if (window != null) {
            window.setGravity(80);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void takeFail(TResult tResult, String str) {
        toast(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void takeSuccess(TResult tResult) {
        if (tResult != null) {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.p();
            }
            fo2.c(IFileCore.class).upload(new File(tResult.getImage().getCompressPath()));
        }
    }

    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
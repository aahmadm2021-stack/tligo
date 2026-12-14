package com.wooya.mobile.ui.family.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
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
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.ui.family.dialog.FamilyWarringDialog;
import defpackage.gu4;
import defpackage.xk3;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(BaseMvpPresenter.class)
public final class FamilyWarringDialog extends TakePhotoFragmentDialog<h66, BaseMvpPresenter<h66>> implements h66, TextWatcher {
    public static final /* synthetic */ int e = 0;
    public pj5 a;
    public xk3 c;
    public final ArrayList b = new ArrayList();
    public int d = 1;

    public final void U6() {
        xk3 xk3Var = this.c;
        if (xk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        if (TextUtils.isEmpty(String.valueOf(xk3Var.f.getText()))) {
            xk3 xk3Var2 = this.c;
            if (xk3Var2 != null) {
                xk3Var2.e.setAlpha(0.5f);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        boolean zIsEmpty = this.b.isEmpty();
        xk3 xk3Var3 = this.c;
        if (zIsEmpty) {
            if (xk3Var3 != null) {
                xk3Var3.e.setAlpha(0.5f);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        if (xk3Var3 != null) {
            xk3Var3.e.setAlpha(1.0f);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void afterTextChanged(Editable editable) {
        int length = editable != null ? editable.length() : 0;
        xk3 xk3Var = this.c;
        if (xk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xk3Var.h.setText(StringUtils.INSTANCE.toRichText(R.string.text_input_count, y42.h(new String[]{String.valueOf(length), "200"}), kotlin.collections.a.b(-13331713)));
        U6();
    }

    public final int getTheme() {
        return R.style.ErbanBottomSheetDialog;
    }

    public final void initView(View view, Bundle bundle) {
        view.getClass();
        xk3 xk3VarBind = xk3.bind(view);
        xk3VarBind.getClass();
        this.c = xk3VarBind;
    }

    public final void onDestroy() {
        this.a = null;
        super/*com.hule.core.mvp.base.AbstractMvpDialogFragment*/.onDestroy();
    }

    public final void onDestroyView() {
        super.onDestroyView();
        xk3 xk3Var = this.c;
        if (xk3Var != null) {
            xk3Var.f.removeTextChangedListener(this);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        this.a = null;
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
            this.b.add(str);
            xk3 xk3Var = this.c;
            if (xk3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            RecyclerView.Adapter adapter = xk3Var.g.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            U6();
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
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment*/.onViewCreated(view, bundle);
        xk3 xk3Var = this.c;
        if (xk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i = 0;
        for (Object obj : y42.d(new TextView[]{xk3Var.b, xk3Var.c, xk3Var.d})) {
            int i2 = i + 1;
            if (i < 0) {
                y42.n();
                throw null;
            }
            ((TextView) obj).setOnClickListener(new View.OnClickListener() { // from class: eu4
                public final void onClick(View view2) {
                    int i3;
                    int i4 = FamilyWarringDialog.e;
                    int i5 = i;
                    if (i5 != 0) {
                        i3 = i5 != 1 ? 7 : 3;
                    } else {
                        i3 = 1;
                    }
                    FamilyWarringDialog familyWarringDialog = this.a;
                    familyWarringDialog.d = i3;
                    xk3 xk3Var2 = familyWarringDialog.c;
                    if (xk3Var2 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ViewExtKt.setLeftDrawable(xk3Var2.b, i5 == 0 ? R.mipmap.ic_userinfo_reset_sex_select : R.mipmap.ic_userinfo_reset_sex_normal);
                    xk3 xk3Var3 = familyWarringDialog.c;
                    if (xk3Var3 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ViewExtKt.setLeftDrawable(xk3Var3.c, 1 == i5 ? R.mipmap.ic_userinfo_reset_sex_select : R.mipmap.ic_userinfo_reset_sex_normal);
                    xk3 xk3Var4 = familyWarringDialog.c;
                    if (xk3Var4 != null) {
                        ViewExtKt.setLeftDrawable(xk3Var4.d, 2 == i5 ? R.mipmap.ic_userinfo_reset_sex_select : R.mipmap.ic_userinfo_reset_sex_normal);
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
            });
            i = i2;
        }
        xk3 xk3Var2 = this.c;
        if (xk3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xk3Var2.e.setOnClickListener(new View.OnClickListener() { // from class: fu4
            public final void onClick(View view2) {
                FamilyWarringDialog familyWarringDialog = this.a;
                xk3 xk3Var3 = familyWarringDialog.c;
                ArrayList arrayList = familyWarringDialog.b;
                if (xk3Var3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                if (TextUtils.isEmpty(String.valueOf(xk3Var3.f.getText()))) {
                    return;
                }
                if (arrayList.isEmpty()) {
                    SingleToastUtil.showToast(R.string.dynamic_delete_img_select_tip2);
                    return;
                }
                pj5 pj5Var = familyWarringDialog.a;
                if (pj5Var != null) {
                    Integer numValueOf = Integer.valueOf(familyWarringDialog.d);
                    xk3 xk3Var4 = familyWarringDialog.c;
                    if (xk3Var4 != null) {
                        pj5Var.invoke(familyWarringDialog, numValueOf, String.valueOf(xk3Var4.f.getText()), arrayList);
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
            }
        });
        xk3 xk3Var3 = this.c;
        if (xk3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xk3Var3.f.addTextChangedListener(this);
        xk3 xk3Var4 = this.c;
        if (xk3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        xk3Var4.g.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        xk3 xk3Var5 = this.c;
        if (xk3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView recyclerView = xk3Var5.g;
        BaseQuickAdapter<String, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<String, BaseViewHolder>(this.b) { // from class: com.wooya.mobile.ui.family.dialog.FamilyWarringDialog.initView.3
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
                return Math.min(FamilyWarringDialog.this.b.size() + 1, 3);
            }

            public final int getItemViewType(int i3) {
                return 0;
            }
        };
        baseQuickAdapter.setOnItemClickListener(new gu4(this));
        baseQuickAdapter.setOnItemChildClickListener(new gu4(this));
        recyclerView.setAdapter(baseQuickAdapter);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(true);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
    }

    public final int setContentLayout() {
        return R.layout.dialog_family_warring;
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
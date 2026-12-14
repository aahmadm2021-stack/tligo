package com.wooya.mobile.ui.family.dialog;

import com.wooya.mobile.R;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jph.takephoto.app.TakePhotoFragmentDialog;
import com.jph.takephoto.model.TResult;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.ui.family.dialog.FamilyBanDialog;
import defpackage.lr4;
import defpackage.wk3;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(BaseMvpPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 */
public final class FamilyBanDialog extends TakePhotoFragmentDialog<h66, BaseMvpPresenter<h66>> implements h66, TextWatcher {
    public static final /* synthetic */ int e = 0;
    public pj5 a;
    public wk3 c;
    public final ArrayList b = new ArrayList();
    public final int d = 1;

    public final void U6() {
        wk3 wk3Var = this.c;
        if (wk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        if (TextUtils.isEmpty(String.valueOf(wk3Var.c.getText()))) {
            wk3 wk3Var2 = this.c;
            if (wk3Var2 != null) {
                wk3Var2.b.setAlpha(0.5f);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        boolean zIsEmpty = this.b.isEmpty();
        wk3 wk3Var3 = this.c;
        if (zIsEmpty) {
            if (wk3Var3 != null) {
                wk3Var3.b.setAlpha(0.5f);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        if (wk3Var3 != null) {
            wk3Var3.b.setAlpha(1.0f);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void afterTextChanged(Editable editable) {
        int length = editable != null ? editable.length() : 0;
        wk3 wk3Var = this.c;
        if (wk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wk3Var.e.setText(StringUtils.INSTANCE.toRichText(R.string.text_input_count, y42.h(new String[]{String.valueOf(length), "200"}), kotlin.collections.a.b(-13331713)));
        U6();
    }

    public final int getTheme() {
        return R.style.ErbanBottomSheetDialog;
    }

    public final void initView(View view, Bundle bundle) {
        view.getClass();
        wk3 wk3VarBind = wk3.bind(view);
        wk3VarBind.getClass();
        this.c = wk3VarBind;
    }

    public final void onDestroyView() {
        super.onDestroyView();
        wk3 wk3Var = this.c;
        if (wk3Var != null) {
            wk3Var.c.removeTextChangedListener(this);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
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
            wk3 wk3Var = this.c;
            if (wk3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            RecyclerView.Adapter adapter = wk3Var.d.getAdapter();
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
        wk3 wk3Var = this.c;
        if (wk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wk3Var.b.setOnClickListener(new View.OnClickListener() { // from class: kr4
            public final void onClick(View view2) {
                FamilyBanDialog familyBanDialog = this.a;
                wk3 wk3Var2 = familyBanDialog.c;
                ArrayList arrayList = familyBanDialog.b;
                if (wk3Var2 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                if (TextUtils.isEmpty(String.valueOf(wk3Var2.c.getText()))) {
                    return;
                }
                if (arrayList.isEmpty()) {
                    SingleToastUtil.showToast(R.string.dynamic_delete_img_select_tip2);
                    return;
                }
                pj5 pj5Var = familyBanDialog.a;
                if (pj5Var != null) {
                    Integer numValueOf = Integer.valueOf(familyBanDialog.d);
                    wk3 wk3Var3 = familyBanDialog.c;
                    if (wk3Var3 != null) {
                        pj5Var.invoke(familyBanDialog, numValueOf, String.valueOf(wk3Var3.c.getText()), arrayList);
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
            }
        });
        wk3 wk3Var2 = this.c;
        if (wk3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wk3Var2.c.addTextChangedListener(this);
        wk3 wk3Var3 = this.c;
        if (wk3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        wk3Var3.d.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        wk3 wk3Var4 = this.c;
        if (wk3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView recyclerView = wk3Var4.d;
        BaseQuickAdapter<String, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<String, BaseViewHolder>(this.b) { // from class: com.wooya.mobile.ui.family.dialog.FamilyBanDialog.initView.2
            public final void convert(BaseViewHolder baseViewHolder, Object obj) {
                String str = (String) obj;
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

            public final Object getItem(int i) {
                if (i == getData().size()) {
                    return null;
                }
                return (String) getData().get(i);
            }

            public final int getItemCount() {
                return Math.min(FamilyBanDialog.this.b.size() + 1, 3);
            }

            public final int getItemViewType(int i) {
                return 0;
            }
        };
        baseQuickAdapter.setOnItemClickListener(new lr4(this));
        baseQuickAdapter.setOnItemChildClickListener(new lr4(this));
        recyclerView.setAdapter(baseQuickAdapter);
    }

    public final int setContentLayout() {
        return R.layout.dialog_family_ban;
    }

    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.setLayout(-1, -1);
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
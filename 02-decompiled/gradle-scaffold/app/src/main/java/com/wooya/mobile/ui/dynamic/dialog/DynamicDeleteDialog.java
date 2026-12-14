package com.wooya.mobile.ui.dynamic.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jph.takephoto.app.TakePhotoFragmentDialog;
import com.jph.takephoto.model.TResult;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.room.bean.LuckyPoundBannerInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.ui.dynamic.dialog.DynamicDeleteDialog;
import defpackage.c44;
import defpackage.e44;
import defpackage.g44;
import defpackage.ts0;
import defpackage.x94;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

@ev2(BaseMvpPresenter.class)
public final class DynamicDeleteDialog extends TakePhotoFragmentDialog<h66, BaseMvpPresenter<h66>> implements h66, TextWatcher {
    public static final /* synthetic */ int n = 0;
    public RecyclerView a;
    public DrawableTextView b;
    public DrawableTextView c;
    public TextView d;
    public TextView e;
    public DrawableTextView f;
    public AppCompatEditText g;
    public AppCompatTextView h;
    public RecyclerView i;
    public x94 k;
    public int j = -1;
    public final ArrayList l = y42.d(new ts0[]{new ts0(R.string.ban_item_politically, LuckyPoundBannerInfo.DEFAULT_ROCKET_GRADE), new ts0(R.string.ban_item_sexual, "2"), new ts0(R.string.ban_item_personal, "3"), new ts0(R.string.ban_item_other, "0")});
    public final ArrayList m = new ArrayList();

    public final void U6(x94 x94Var) {
        this.k = x94Var;
    }

    public final void afterTextChanged(Editable editable) {
        int length = editable != null ? editable.length() : 0;
        AppCompatTextView appCompatTextView = this.h;
        if (appCompatTextView != null) {
            appCompatTextView.setText(StringUtils.INSTANCE.toRichText(R.string.text_input_count, y42.h(new String[]{String.valueOf(length), "200"}), a.b(-13331713)));
        } else {
            Intrinsics.h("tvLimitDescribeBanReason");
            throw null;
        }
    }

    public final int getTheme() {
        return R.style.ErbanBottomSheetDialog;
    }

    public final void initView(View view, Bundle bundle) {
        view.getClass();
    }

    public final void onDestroyView() {
        super.onDestroyView();
        AppCompatEditText appCompatEditText = this.g;
        if (appCompatEditText != null) {
            appCompatEditText.removeTextChangedListener(this);
        } else {
            Intrinsics.h("edtDescribeBanReason");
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
            this.m.add(str);
            RecyclerView recyclerView = this.i;
            if (recyclerView == null) {
                Intrinsics.h("rvImg");
                throw null;
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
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
        Resources resources;
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment*/.onViewCreated(view, bundle);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rv_item);
        recyclerViewFindViewById.getClass();
        this.a = recyclerViewFindViewById;
        RecyclerView recyclerViewFindViewById2 = view.findViewById(R.id.rv_img);
        recyclerViewFindViewById2.getClass();
        this.i = recyclerViewFindViewById2;
        DrawableTextView drawableTextViewFindViewById = view.findViewById(R.id.bt_ok);
        drawableTextViewFindViewById.getClass();
        this.b = drawableTextViewFindViewById;
        DrawableTextView drawableTextViewFindViewById2 = view.findViewById(R.id.bt_cancel);
        drawableTextViewFindViewById2.getClass();
        this.c = drawableTextViewFindViewById2;
        TextView textViewFindViewById = view.findViewById(R.id.tv_title);
        textViewFindViewById.getClass();
        this.d = textViewFindViewById;
        TextView textViewFindViewById2 = view.findViewById(R.id.tv_message);
        textViewFindViewById2.getClass();
        this.e = textViewFindViewById2;
        DrawableTextView drawableTextViewFindViewById3 = view.findViewById(R.id.tv_other);
        drawableTextViewFindViewById3.getClass();
        this.f = drawableTextViewFindViewById3;
        AppCompatEditText appCompatEditTextFindViewById = view.findViewById(R.id.edt_describe_ban_reason);
        appCompatEditTextFindViewById.getClass();
        this.g = appCompatEditTextFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(R.id.tv_limit_describe_ban_reason);
        appCompatTextViewFindViewById.getClass();
        this.h = appCompatTextViewFindViewById;
        TextView textView = this.d;
        if (textView == null) {
            Intrinsics.h("tvTitle");
            throw null;
        }
        textView.setText(getString(R.string.dynamic_more_delete_dynamic));
        TextView textView2 = this.e;
        if (textView2 == null) {
            Intrinsics.h("tvMessage");
            throw null;
        }
        textView2.setText(getString(R.string.dynamic_more_delete_dynamic2));
        DrawableTextView drawableTextView = this.b;
        if (drawableTextView == null) {
            Intrinsics.h("btOk");
            throw null;
        }
        drawableTextView.setText(getString(R.string.confirm));
        DrawableTextView drawableTextView2 = this.c;
        if (drawableTextView2 == null) {
            Intrinsics.h("btCancel");
            throw null;
        }
        drawableTextView2.setText(getString(R.string.cancel));
        DrawableTextView drawableTextView3 = this.b;
        if (drawableTextView3 == null) {
            Intrinsics.h("btOk");
            throw null;
        }
        drawableTextView3.setOnClickListener(new View.OnClickListener() { // from class: a44
            public final void onClick(View view2) {
                DynamicDeleteDialog dynamicDeleteDialog = this.a;
                int i = dynamicDeleteDialog.j;
                ArrayList arrayList = dynamicDeleteDialog.m;
                ArrayList arrayList2 = dynamicDeleteDialog.l;
                if (i < 0) {
                    return;
                }
                if (i == arrayList2.size() - 1) {
                    AppCompatEditText appCompatEditText = dynamicDeleteDialog.g;
                    if (appCompatEditText == null) {
                        Intrinsics.h("edtDescribeBanReason");
                        throw null;
                    }
                    if (TextUtils.isEmpty(String.valueOf(appCompatEditText.getText()))) {
                        SingleToastUtil.showToast(R.string.describe_reason_for_banning_user);
                        return;
                    }
                }
                if (arrayList.isEmpty()) {
                    SingleToastUtil.showToast(R.string.dynamic_delete_img_select_tip2);
                    return;
                }
                x94 x94Var = dynamicDeleteDialog.k;
                if (x94Var != null) {
                    String str = ((ts0) arrayList2.get(dynamicDeleteDialog.j)).b;
                    AppCompatEditText appCompatEditText2 = dynamicDeleteDialog.g;
                    if (appCompatEditText2 != null) {
                        x94Var.invoke(dynamicDeleteDialog, str, String.valueOf(appCompatEditText2.getText()), arrayList);
                    } else {
                        Intrinsics.h("edtDescribeBanReason");
                        throw null;
                    }
                }
            }
        });
        DrawableTextView drawableTextView4 = this.c;
        if (drawableTextView4 == null) {
            Intrinsics.h("btCancel");
            throw null;
        }
        drawableTextView4.setOnClickListener(new View.OnClickListener() { // from class: b44
            public final void onClick(View view2) {
                int i = DynamicDeleteDialog.n;
                this.a.dismissAllowingStateLoss();
            }
        });
        AppCompatEditText appCompatEditText = this.g;
        if (appCompatEditText == null) {
            Intrinsics.h("edtDescribeBanReason");
            throw null;
        }
        appCompatEditText.addTextChangedListener(this);
        DrawableTextView drawableTextView5 = this.f;
        if (drawableTextView5 == null) {
            Intrinsics.h("tvOther");
            throw null;
        }
        drawableTextView5.setText(BasicConfig.INSTANCE.getStringFromId(R.string.ban_item_other));
        DrawableTextView drawableTextView6 = this.f;
        if (drawableTextView6 == null) {
            Intrinsics.h("tvOther");
            throw null;
        }
        drawableTextView6.setTextColor(requireContext().getColor(R.color.color_ffff4746));
        DrawableTextView drawableTextView7 = this.f;
        if (drawableTextView7 == null) {
            Intrinsics.h("tvOther");
            throw null;
        }
        drawableTextView7.setSelected(true);
        RecyclerView recyclerView = this.a;
        if (recyclerView == null) {
            Intrinsics.h("rvItem");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        Context context = getContext();
        int dimensionPixelOffset = (context == null || (resources = context.getResources()) == null) ? 0 : resources.getDimensionPixelOffset(R.dimen.dp_6);
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 == null) {
            Intrinsics.h("rvItem");
            throw null;
        }
        recyclerView2.addItemDecoration(new e44(dimensionPixelOffset));
        RecyclerView recyclerView3 = this.a;
        if (recyclerView3 == null) {
            Intrinsics.h("rvItem");
            throw null;
        }
        recyclerView3.setAdapter(new g44(this));
        RecyclerView recyclerView4 = this.i;
        if (recyclerView4 == null) {
            Intrinsics.h("rvImg");
            throw null;
        }
        recyclerView4.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        RecyclerView recyclerView5 = this.i;
        if (recyclerView5 == null) {
            Intrinsics.h("rvImg");
            throw null;
        }
        BaseQuickAdapter<String, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<String, BaseViewHolder>(this.m) { // from class: com.wooya.mobile.ui.dynamic.dialog.DynamicDeleteDialog.initView.5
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
                return Math.min(DynamicDeleteDialog.this.m.size() + 1, 3);
            }

            public final int getItemViewType(int i) {
                return 0;
            }
        };
        baseQuickAdapter.setOnItemClickListener(new c44(this));
        baseQuickAdapter.setOnItemChildClickListener(new c44(this));
        recyclerView5.setAdapter(baseQuickAdapter);
    }

    public final int setContentLayout() {
        return R.layout.dialog_dynamic_delete;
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
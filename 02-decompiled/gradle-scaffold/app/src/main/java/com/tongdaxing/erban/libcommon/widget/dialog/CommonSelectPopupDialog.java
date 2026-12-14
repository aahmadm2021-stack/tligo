package com.tongdaxing.erban.libcommon.widget.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import defpackage.da1;
import defpackage.i92;
import defpackage.k92;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class CommonSelectPopupDialog extends BottomSheetDialogFragment implements TextWatcher {
    public static final ArrayList k = y42.d(new us0[]{new us0(R.string.ban_item_politically, "1"), new us0(R.string.ban_item_sexual, ExifInterface.GPS_MEASUREMENT_2D), new us0(R.string.ban_item_personal, ExifInterface.GPS_MEASUREMENT_3D), new us0(R.string.ban_item_black, "4"), new us0(R.string.ban_item_child, "6"), new us0(R.string.ban_item_other, "0")});
    public static final ArrayList l = y42.d(new us0[]{new us0(R.string.ban_item_politically, "1"), new us0(R.string.ban_item_sexual, ExifInterface.GPS_MEASUREMENT_2D), new us0(R.string.ban_item_personal, ExifInterface.GPS_MEASUREMENT_3D), new us0(R.string.ban_item_inviter, "5"), new us0(R.string.ban_item_child, "6"), new us0(R.string.ban_item_other, "0")});
    public static final ArrayList m = y42.d(new us0[]{new us0(R.string.ban_item_politically, "1"), new us0(R.string.ban_item_sexual, ExifInterface.GPS_MEASUREMENT_2D), new us0(R.string.ban_item_personal, ExifInterface.GPS_MEASUREMENT_3D), new us0(R.string.ban_item_other, "0")});
    public ko0 a;
    public RecyclerView b;
    public DrawableTextView c;
    public DrawableTextView d;
    public TextView e;
    public TextView f;
    public DrawableTextView g;
    public AppCompatEditText h;
    public AppCompatTextView i;
    public int j = -1;

    public final void afterTextChanged(Editable editable) {
        int length = editable != null ? editable.length() : 0;
        AppCompatTextView appCompatTextView = this.i;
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

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        return layoutInflater.inflate(R.layout.layout_common_select_popup_dialog, viewGroup, false);
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        AppCompatEditText appCompatEditText = this.h;
        if (appCompatEditText != null) {
            appCompatEditText.removeTextChangedListener(this);
        } else {
            Intrinsics.h("edtDescribeBanReason");
            throw null;
        }
    }

    public final void onStart() {
        Window window;
        Context context;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        setCancelable(true);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null || (context = getContext()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        Object systemService = context.getSystemService("window");
        systemService.getClass();
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(new DisplayMetrics());
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(R.style.ErbanCommonWindowAnimationStyle);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Resources resources;
        View view2;
        Window window;
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            da1.b(window, -1, true, true);
        }
        if (this.a == null) {
            dismissAllowingStateLoss();
            return;
        }
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rv_item);
        recyclerViewFindViewById.getClass();
        this.b = recyclerViewFindViewById;
        DrawableTextView drawableTextViewFindViewById = view.findViewById(R.id.bt_ok);
        drawableTextViewFindViewById.getClass();
        this.c = drawableTextViewFindViewById;
        DrawableTextView drawableTextViewFindViewById2 = view.findViewById(R.id.bt_cancel);
        drawableTextViewFindViewById2.getClass();
        this.d = drawableTextViewFindViewById2;
        TextView textViewFindViewById = view.findViewById(R.id.tv_title);
        textViewFindViewById.getClass();
        this.e = textViewFindViewById;
        TextView textViewFindViewById2 = view.findViewById(R.id.tv_message);
        textViewFindViewById2.getClass();
        this.f = textViewFindViewById2;
        DrawableTextView drawableTextViewFindViewById3 = view.findViewById(R.id.tv_other);
        drawableTextViewFindViewById3.getClass();
        this.g = drawableTextViewFindViewById3;
        AppCompatEditText appCompatEditTextFindViewById = view.findViewById(R.id.edt_describe_ban_reason);
        appCompatEditTextFindViewById.getClass();
        this.h = appCompatEditTextFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(R.id.tv_limit_describe_ban_reason);
        appCompatTextViewFindViewById.getClass();
        this.i = appCompatTextViewFindViewById;
        ko0 ko0Var = this.a;
        int dimensionPixelOffset = 0;
        if (ko0Var != null) {
            TextView textView = this.e;
            if (textView == null) {
                Intrinsics.h("tvTitle");
                throw null;
            }
            textView.setText((String) ko0Var.a);
            TextView textView2 = this.f;
            if (textView2 == null) {
                Intrinsics.h("tvMessage");
                throw null;
            }
            textView2.setText((String) ko0Var.d);
            DrawableTextView drawableTextView = this.c;
            if (drawableTextView == null) {
                Intrinsics.h("btOk");
                throw null;
            }
            drawableTextView.setText((String) ko0Var.g);
            DrawableTextView drawableTextView2 = this.d;
            if (drawableTextView2 == null) {
                Intrinsics.h("btCancel");
                throw null;
            }
            drawableTextView2.setText((String) ko0Var.f);
            int[] iArr = (int[]) ko0Var.c;
            if (iArr != null) {
                ArrayList arrayList = new ArrayList(iArr.length);
                for (int i : iArr) {
                    arrayList.add(BasicConfig.INSTANCE.getStringFromId(i));
                }
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                strArr.getClass();
                ko0Var.b = strArr;
            }
            Function1 function1 = (Function1) ko0Var.i;
            if (function1 != null && (view2 = (View) function1.invoke(getContext())) != null) {
                view.findViewById(R.id.fl_custom).addView(view2);
            }
            if (!TextUtils.isEmpty((String) ko0Var.e)) {
                AppCompatEditText appCompatEditText = this.h;
                if (appCompatEditText == null) {
                    Intrinsics.h("edtDescribeBanReason");
                    throw null;
                }
                appCompatEditText.setHint((String) ko0Var.e);
            }
        }
        DrawableTextView drawableTextView3 = this.c;
        if (drawableTextView3 == null) {
            Intrinsics.h("btOk");
            throw null;
        }
        drawableTextView3.setOnClickListener(new View.OnClickListener() { // from class: c92
            public final void onClick(View view3) {
                String str;
                nj5 nj5Var;
                CommonSelectPopupDialog commonSelectPopupDialog = this.a;
                if (commonSelectPopupDialog.j < 0) {
                    return;
                }
                String stringFromId = BasicConfig.INSTANCE.getStringFromId(R.string.ban_item_other);
                ko0 ko0Var2 = commonSelectPopupDialog.a;
                if (ko0Var2 == null || (str = ((String[]) ko0Var2.b)[commonSelectPopupDialog.j]) == null) {
                    str = "";
                }
                if (Intrinsics.b(stringFromId, str)) {
                    AppCompatEditText appCompatEditText2 = commonSelectPopupDialog.h;
                    if (appCompatEditText2 == null) {
                        Intrinsics.h("edtDescribeBanReason");
                        throw null;
                    }
                    if (TextUtils.isEmpty(String.valueOf(appCompatEditText2.getText()))) {
                        SingleToastUtil.showToast(R.string.describe_reason_for_banning_user);
                        return;
                    }
                }
                ko0 ko0Var3 = commonSelectPopupDialog.a;
                if (ko0Var3 == null || (nj5Var = (nj5) ko0Var3.h) == null) {
                    return;
                }
                Integer numValueOf = Integer.valueOf(commonSelectPopupDialog.j);
                AppCompatEditText appCompatEditText3 = commonSelectPopupDialog.h;
                if (appCompatEditText3 != null) {
                    nj5Var.invoke(commonSelectPopupDialog, numValueOf, String.valueOf(appCompatEditText3.getText()));
                } else {
                    Intrinsics.h("edtDescribeBanReason");
                    throw null;
                }
            }
        });
        DrawableTextView drawableTextView4 = this.d;
        if (drawableTextView4 == null) {
            Intrinsics.h("btCancel");
            throw null;
        }
        drawableTextView4.setOnClickListener(new View.OnClickListener() { // from class: d92
            public final void onClick(View view3) {
                ArrayList arrayList2 = CommonSelectPopupDialog.k;
                this.a.dismissAllowingStateLoss();
            }
        });
        AppCompatEditText appCompatEditText2 = this.h;
        if (appCompatEditText2 == null) {
            Intrinsics.h("edtDescribeBanReason");
            throw null;
        }
        appCompatEditText2.addTextChangedListener(this);
        DrawableTextView drawableTextView5 = this.g;
        if (drawableTextView5 == null) {
            Intrinsics.h("tvOther");
            throw null;
        }
        drawableTextView5.setText(BasicConfig.INSTANCE.getStringFromId(R.string.ban_item_other));
        DrawableTextView drawableTextView6 = this.g;
        if (drawableTextView6 == null) {
            Intrinsics.h("tvOther");
            throw null;
        }
        drawableTextView6.setTextColor(requireContext().getColor(R.color.color_ffff4746));
        DrawableTextView drawableTextView7 = this.g;
        if (drawableTextView7 == null) {
            Intrinsics.h("tvOther");
            throw null;
        }
        drawableTextView7.setSelected(true);
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            Intrinsics.h("rvItem");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.dp_6);
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 == null) {
            Intrinsics.h("rvItem");
            throw null;
        }
        recyclerView2.addItemDecoration(new i92(dimensionPixelOffset));
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 == null) {
            Intrinsics.h("rvItem");
            throw null;
        }
        recyclerView3.setAdapter(new k92(this));
    }

    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
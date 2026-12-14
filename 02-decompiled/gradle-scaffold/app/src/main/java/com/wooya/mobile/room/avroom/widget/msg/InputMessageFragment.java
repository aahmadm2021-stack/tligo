package com.wooya.mobile.room.avroom.widget.msg;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.core.version.VersionsCore;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.room.avroom.widget.msg.InputMessageFragment;
import defpackage.gy1;
import defpackage.iy1;
import defpackage.m06;
import defpackage.mn;
import defpackage.tf0;
import defpackage.uc5;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

public final class InputMessageFragment extends BottomSheetDialogFragment {
    public uc5 a;
    public final ta7 b;
    public final ta7 c;
    public final ta7 d;
    public final ta7 e;
    public final ta7 f;
    public final ta7 g;
    public int h;
    public final mn i;

    public InputMessageFragment() {
        final int i = 0;
        this.b = kotlin.a.b(new Function0(this) { // from class: lg6
            public final /* synthetic */ InputMessageFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                Bundle bundle;
                String string;
                Context applicationContext;
                int i2 = i;
                InputMessageFragment inputMessageFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = inputMessageFragment.getArguments();
                        return (arguments == null || (bundle = arguments.getBundle("data")) == null) ? new Bundle() : bundle;
                    case 1:
                        Bundle arguments2 = inputMessageFragment.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("text")) == null) ? UiStateKt.toastDefault : string;
                    case 2:
                        Bundle arguments3 = inputMessageFragment.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("maxLength") : 0);
                    case 3:
                        Bundle arguments4 = inputMessageFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("showConfirm") : false);
                    default:
                        Context context = inputMessageFragment.getContext();
                        return (InputMethodManager) ((context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService("input_method"));
                }
            }
        });
        final int i2 = 1;
        this.c = kotlin.a.b(new Function0(this) { // from class: lg6
            public final /* synthetic */ InputMessageFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                Bundle bundle;
                String string;
                Context applicationContext;
                int i3 = i2;
                InputMessageFragment inputMessageFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = inputMessageFragment.getArguments();
                        return (arguments == null || (bundle = arguments.getBundle("data")) == null) ? new Bundle() : bundle;
                    case 1:
                        Bundle arguments2 = inputMessageFragment.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("text")) == null) ? UiStateKt.toastDefault : string;
                    case 2:
                        Bundle arguments3 = inputMessageFragment.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("maxLength") : 0);
                    case 3:
                        Bundle arguments4 = inputMessageFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("showConfirm") : false);
                    default:
                        Context context = inputMessageFragment.getContext();
                        return (InputMethodManager) ((context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService("input_method"));
                }
            }
        });
        final int i3 = 2;
        this.d = kotlin.a.b(new Function0(this) { // from class: lg6
            public final /* synthetic */ InputMessageFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                Bundle bundle;
                String string;
                Context applicationContext;
                int i4 = i3;
                InputMessageFragment inputMessageFragment = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = inputMessageFragment.getArguments();
                        return (arguments == null || (bundle = arguments.getBundle("data")) == null) ? new Bundle() : bundle;
                    case 1:
                        Bundle arguments2 = inputMessageFragment.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("text")) == null) ? UiStateKt.toastDefault : string;
                    case 2:
                        Bundle arguments3 = inputMessageFragment.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("maxLength") : 0);
                    case 3:
                        Bundle arguments4 = inputMessageFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("showConfirm") : false);
                    default:
                        Context context = inputMessageFragment.getContext();
                        return (InputMethodManager) ((context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService("input_method"));
                }
            }
        });
        final int i4 = 3;
        this.e = kotlin.a.b(new Function0(this) { // from class: lg6
            public final /* synthetic */ InputMessageFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                Bundle bundle;
                String string;
                Context applicationContext;
                int i5 = i4;
                InputMessageFragment inputMessageFragment = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = inputMessageFragment.getArguments();
                        return (arguments == null || (bundle = arguments.getBundle("data")) == null) ? new Bundle() : bundle;
                    case 1:
                        Bundle arguments2 = inputMessageFragment.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("text")) == null) ? UiStateKt.toastDefault : string;
                    case 2:
                        Bundle arguments3 = inputMessageFragment.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("maxLength") : 0);
                    case 3:
                        Bundle arguments4 = inputMessageFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("showConfirm") : false);
                    default:
                        Context context = inputMessageFragment.getContext();
                        return (InputMethodManager) ((context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService("input_method"));
                }
            }
        });
        final int i5 = 4;
        Function0 function0 = new Function0(this) { // from class: lg6
            public final /* synthetic */ InputMessageFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                Bundle bundle;
                String string;
                Context applicationContext;
                int i6 = i5;
                InputMessageFragment inputMessageFragment = this.b;
                switch (i6) {
                    case 0:
                        Bundle arguments = inputMessageFragment.getArguments();
                        return (arguments == null || (bundle = arguments.getBundle("data")) == null) ? new Bundle() : bundle;
                    case 1:
                        Bundle arguments2 = inputMessageFragment.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("text")) == null) ? UiStateKt.toastDefault : string;
                    case 2:
                        Bundle arguments3 = inputMessageFragment.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("maxLength") : 0);
                    case 3:
                        Bundle arguments4 = inputMessageFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("showConfirm") : false);
                    default:
                        Context context = inputMessageFragment.getContext();
                        return (InputMethodManager) ((context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService("input_method"));
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f = kotlin.a.a(lazyThreadSafetyMode, function0);
        this.g = kotlin.a.a(lazyThreadSafetyMode, new hq5(22));
        this.i = new mn(this, i3);
    }

    public final int S6() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final void T6() {
        Window window;
        boe zneVar;
        Window window2;
        FragmentActivity activity = getActivity();
        View currentFocus = (activity == null || (window2 = activity.getWindow()) == null) ? null : window2.getCurrentFocus();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            uc5 uc5Var = this.a;
            if (uc5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            e3c e3cVar = new e3c(uc5Var.a);
            int i = Build.VERSION.SDK_INT;
            if (i >= 35) {
                zneVar = new boe(window, e3cVar);
            } else if (i >= 30) {
                zneVar = new aoe(window, e3cVar);
            } else {
                zneVar = i >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
            }
            zneVar.v(8);
        }
        ta7 ta7Var = this.f;
        InputMethodManager inputMethodManager = (InputMethodManager) ta7Var.getValue();
        if (inputMethodManager != null) {
            uc5 uc5Var2 = this.a;
            if (uc5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            inputMethodManager.hideSoftInputFromWindow(uc5Var2.a.getWindowToken(), 2);
        }
        InputMethodManager inputMethodManager2 = (InputMethodManager) ta7Var.getValue();
        if (inputMethodManager2 != null) {
            inputMethodManager2.hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : null, 2);
        }
        uc5 uc5Var3 = this.a;
        if (uc5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        KeyBoardEditText keyBoardEditText = uc5Var3.a;
        if (keyBoardEditText != null) {
            keyBoardEditText.clearFocus();
        }
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        return new m06(contextRequireContext);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        View viewFindViewById;
        Window window2;
        Window window3;
        View decorView;
        ViewTreeObserver viewTreeObserver;
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        if (dialog != null && (window3 = dialog.getWindow()) != null && (decorView = window3.getDecorView()) != null && (viewTreeObserver = decorView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this.i);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setSoftInputMode(20);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null && (viewFindViewById = window.findViewById(R.id.design_bottom_sheet)) != null) {
            viewFindViewById.setBackgroundColor(0);
        }
        int i = uc5.e;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        uc5 uc5Var = (uc5) hbe.inflateInternal(layoutInflater, R.layout.fragment_input, viewGroup, false, (Object) null);
        uc5Var.getClass();
        this.a = uc5Var;
        return uc5Var.getRoot();
    }

    public final void onDestroyView() {
        T6();
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public final void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        dismiss();
    }

    public final void onStart() {
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnDismissListener(new gy1(this, 1));
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        boe zneVar;
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        uc5 uc5Var = this.a;
        if (uc5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        KeyBoardEditText keyBoardEditText = uc5Var.a;
        Context context = getContext();
        keyBoardEditText.setHint(context != null ? context.getString(R.string.input_send_msg_content) : null);
        uc5 uc5Var2 = this.a;
        if (uc5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        KeyBoardEditText keyBoardEditText2 = uc5Var2.a;
        ta7 ta7Var = this.c;
        keyBoardEditText2.setText((String) ta7Var.getValue());
        int iS6 = S6();
        uc5 uc5Var3 = this.a;
        if (iS6 > 0) {
            if (uc5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            uc5Var3.a.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(S6())});
            uc5 uc5Var4 = this.a;
            if (uc5Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            TextView textView = uc5Var4.d;
            String str = (String) ta7Var.getValue();
            Integer numValueOf = str != null ? Integer.valueOf(str.length()) : null;
            textView.setText(numValueOf + "/" + S6());
            uc5 uc5Var5 = this.a;
            if (uc5Var5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(uc5Var5.d);
        } else {
            if (uc5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(uc5Var3.d);
        }
        uc5 uc5Var6 = this.a;
        if (uc5Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        KeyBoardEditText keyBoardEditText3 = uc5Var6.a;
        keyBoardEditText3.getClass();
        keyBoardEditText3.addTextChangedListener(new tf0(this, 7));
        uc5 uc5Var7 = this.a;
        if (uc5Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uc5Var7.a.setImeOptions(6);
        uc5 uc5Var8 = this.a;
        if (uc5Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uc5Var8.a.setOnEditorActionListener(new iy1(this, 5));
        uc5 uc5Var9 = this.a;
        if (uc5Var9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(uc5Var9.c, ((Boolean) this.e.getValue()).booleanValue());
        uc5 uc5Var10 = this.a;
        if (uc5Var10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uc5Var10.c.setOnClickListener(new View.OnClickListener() { // from class: kg6
            public final void onClick(View view2) {
                InputMessageFragment inputMessageFragment = this.a;
                uc5 uc5Var11 = inputMessageFragment.a;
                if (uc5Var11 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                String strValueOf = String.valueOf(uc5Var11.a.getText());
                String sensitiveWordData = fo2.c(VersionsCore.class).getSensitiveWordData();
                if (StringUtils.isNotEmpty(sensitiveWordData)) {
                    String string = strValueOf.toString();
                    sensitiveWordData.getClass();
                    if (new Regex(sensitiveWordData).matches(string)) {
                        SingleToastUtil.showToastShort(R.string.text_input_error);
                        return;
                    }
                }
                inputMessageFragment.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("text", strValueOf), new Pair("data", (Bundle) inputMessageFragment.b.getValue())}), "InputMessageFragment_RESULT");
                inputMessageFragment.dismiss();
            }
        });
        uc5 uc5Var11 = this.a;
        if (uc5Var11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uc5Var11.a.requestFocus();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        uc5 uc5Var12 = this.a;
        if (uc5Var12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        e3c e3cVar = new e3c(uc5Var12.a);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            zneVar = new boe(window, e3cVar);
        } else if (i >= 30) {
            zneVar = new aoe(window, e3cVar);
        } else {
            zneVar = i >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
        }
        zneVar.O(8);
    }
}
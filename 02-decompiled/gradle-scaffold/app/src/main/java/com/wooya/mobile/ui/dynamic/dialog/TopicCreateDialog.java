package com.wooya.mobile.ui.dynamic.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.room.avroom.widget.msg.KeyBoardEditText;
import com.wooya.mobile.ui.dynamic.dialog.TopicCreateDialog;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.gy1;
import defpackage.iy1;
import defpackage.m06;
import defpackage.mn;
import defpackage.pyc;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

@ev2(DynamicPresenter.class)
public final class TopicCreateDialog extends BottomSheetDialogFragment {
    public hg5 a;
    public final ta7 b;
    public final ta7 c;
    public final ta7 d;
    public int e;
    public final mn f;

    public TopicCreateDialog() {
        final int i = 0;
        this.b = a.b(new Function0(this) { // from class: ncd
            public final /* synthetic */ TopicCreateDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String string;
                Context applicationContext;
                int i2 = i;
                TopicCreateDialog topicCreateDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = topicCreateDialog.getArguments();
                        return (arguments == null || (string = arguments.getString("text")) == null) ? UiStateKt.toastDefault : string;
                    default:
                        Context context = topicCreateDialog.getContext();
                        return (InputMethodManager) ((context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService("input_method"));
                }
            }
        });
        final int i2 = 1;
        Function0 function0 = new Function0(this) { // from class: ncd
            public final /* synthetic */ TopicCreateDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String string;
                Context applicationContext;
                int i3 = i2;
                TopicCreateDialog topicCreateDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = topicCreateDialog.getArguments();
                        return (arguments == null || (string = arguments.getString("text")) == null) ? UiStateKt.toastDefault : string;
                    default:
                        Context context = topicCreateDialog.getContext();
                        return (InputMethodManager) ((context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService("input_method"));
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = a.a(lazyThreadSafetyMode, function0);
        this.d = a.a(lazyThreadSafetyMode, new pyc(10));
        this.f = new mn(this, 6);
    }

    public final void S6() {
        Window window;
        boe zneVar;
        Window window2;
        FragmentActivity activity = getActivity();
        View currentFocus = (activity == null || (window2 = activity.getWindow()) == null) ? null : window2.getCurrentFocus();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            hg5 hg5Var = this.a;
            if (hg5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            e3c e3cVar = new e3c(hg5Var.a);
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
        ta7 ta7Var = this.c;
        InputMethodManager inputMethodManager = (InputMethodManager) ta7Var.getValue();
        if (inputMethodManager != null) {
            hg5 hg5Var2 = this.a;
            if (hg5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            inputMethodManager.hideSoftInputFromWindow(hg5Var2.a.getWindowToken(), 2);
        }
        InputMethodManager inputMethodManager2 = (InputMethodManager) ta7Var.getValue();
        if (inputMethodManager2 != null) {
            inputMethodManager2.hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : null, 2);
        }
        hg5 hg5Var3 = this.a;
        if (hg5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        KeyBoardEditText keyBoardEditText = hg5Var3.a;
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
            viewTreeObserver.addOnGlobalLayoutListener(this.f);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setSoftInputMode(20);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null && (viewFindViewById = window.findViewById(R.id.design_bottom_sheet)) != null) {
            viewFindViewById.setBackgroundColor(0);
        }
        int i = hg5.d;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        hg5 hg5VarInflateInternal = hbe.inflateInternal(layoutInflater, R.layout.fragment_topic_create, viewGroup, false, (Object) null);
        hg5VarInflateInternal.getClass();
        this.a = hg5VarInflateInternal;
        return hg5VarInflateInternal.getRoot();
    }

    public final void onDestroyView() {
        S6();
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
            dialog.setOnDismissListener(new gy1(this, 5));
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        boe zneVar;
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        hg5 hg5Var = this.a;
        if (hg5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        KeyBoardEditText keyBoardEditText = hg5Var.a;
        Context context = getContext();
        keyBoardEditText.setHint(context != null ? context.getString(R.string.input_send_msg_content) : null);
        hg5 hg5Var2 = this.a;
        if (hg5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        KeyBoardEditText keyBoardEditText2 = hg5Var2.a;
        String strSubstring = (String) this.b.getValue();
        strSubstring.getClass();
        if (strSubstring.length() > 2 && d.r(strSubstring, "#", false) && d.k(strSubstring, "#", false)) {
            strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
            Log.e("xxxx", "removeHashIfPresent: sText");
        }
        keyBoardEditText2.setText(strSubstring);
        hg5 hg5Var3 = this.a;
        if (hg5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hg5Var3.a.setImeOptions(6);
        hg5 hg5Var4 = this.a;
        if (hg5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hg5Var4.a.setOnEditorActionListener(new iy1(this, 11));
        hg5 hg5Var5 = this.a;
        if (hg5Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hg5Var5.b.setOnClickListener(new View.OnClickListener() { // from class: ocd
            public final void onClick(View view2) {
                TopicCreateDialog topicCreateDialog = this.a;
                hg5 hg5Var6 = topicCreateDialog.a;
                if (hg5Var6 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                String strValueOf = String.valueOf(hg5Var6.a.getText());
                if (TextUtils.isEmpty(strValueOf)) {
                    return;
                }
                topicCreateDialog.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("text", strValueOf)}), "TopicCreateDialog_RESULT");
                topicCreateDialog.dismiss();
            }
        });
        hg5 hg5Var6 = this.a;
        if (hg5Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        hg5Var6.a.requestFocus();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        hg5 hg5Var7 = this.a;
        if (hg5Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        e3c e3cVar = new e3c(hg5Var7.a);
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
package com.wooya.mobile.ui.message.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.core.version.VersionsCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.room.avroom.widget.msg.KeyBoardEditText;
import com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView;
import com.wooya.mobile.ui.message.dialog.ChatThanksMessageFragment;
import defpackage.gy1;
import defpackage.iy1;
import defpackage.lb5;
import defpackage.m06;
import defpackage.mn;
import defpackage.tf0;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

public final class ChatThanksMessageFragment extends BottomSheetDialogFragment {
    public lb5 a;
    public final ta7 b;
    public final ta7 c;
    public final ta7 d;
    public final ta7 e;
    public final ta7 f;
    public final ta7 g;
    public int h;
    public final mn i;

    public ChatThanksMessageFragment() {
        final int i = 1;
        this.b = a.b(new Function0(this) { // from class: hy1
            public final /* synthetic */ ChatThanksMessageFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                Context applicationContext;
                Bundle bundle;
                String string;
                ArrayList stringArrayList;
                int i2 = i;
                ChatThanksMessageFragment chatThanksMessageFragment = this.b;
                switch (i2) {
                    case 0:
                        Context context = chatThanksMessageFragment.getContext();
                        return (InputMethodManager) ((context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService("input_method"));
                    case 1:
                        Bundle arguments = chatThanksMessageFragment.getArguments();
                        return (arguments == null || (bundle = arguments.getBundle("data")) == null) ? new Bundle() : bundle;
                    case 2:
                        Bundle arguments2 = chatThanksMessageFragment.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("text")) == null) ? UiStateKt.toastDefault : string;
                    case 3:
                        Bundle arguments3 = chatThanksMessageFragment.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("maxLength") : 0);
                    case 4:
                        Bundle arguments4 = chatThanksMessageFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("showConfirm") : true);
                    default:
                        Bundle arguments5 = chatThanksMessageFragment.getArguments();
                        return (arguments5 == null || (stringArrayList = arguments5.getStringArrayList("quickTextList")) == null) ? EmptyList.INSTANCE : stringArrayList;
                }
            }
        });
        final int i2 = 2;
        this.c = a.b(new Function0(this) { // from class: hy1
            public final /* synthetic */ ChatThanksMessageFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                Context applicationContext;
                Bundle bundle;
                String string;
                ArrayList stringArrayList;
                int i3 = i2;
                ChatThanksMessageFragment chatThanksMessageFragment = this.b;
                switch (i3) {
                    case 0:
                        Context context = chatThanksMessageFragment.getContext();
                        return (InputMethodManager) ((context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService("input_method"));
                    case 1:
                        Bundle arguments = chatThanksMessageFragment.getArguments();
                        return (arguments == null || (bundle = arguments.getBundle("data")) == null) ? new Bundle() : bundle;
                    case 2:
                        Bundle arguments2 = chatThanksMessageFragment.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("text")) == null) ? UiStateKt.toastDefault : string;
                    case 3:
                        Bundle arguments3 = chatThanksMessageFragment.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("maxLength") : 0);
                    case 4:
                        Bundle arguments4 = chatThanksMessageFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("showConfirm") : true);
                    default:
                        Bundle arguments5 = chatThanksMessageFragment.getArguments();
                        return (arguments5 == null || (stringArrayList = arguments5.getStringArrayList("quickTextList")) == null) ? EmptyList.INSTANCE : stringArrayList;
                }
            }
        });
        final int i3 = 3;
        this.d = a.b(new Function0(this) { // from class: hy1
            public final /* synthetic */ ChatThanksMessageFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                Context applicationContext;
                Bundle bundle;
                String string;
                ArrayList stringArrayList;
                int i4 = i3;
                ChatThanksMessageFragment chatThanksMessageFragment = this.b;
                switch (i4) {
                    case 0:
                        Context context = chatThanksMessageFragment.getContext();
                        return (InputMethodManager) ((context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService("input_method"));
                    case 1:
                        Bundle arguments = chatThanksMessageFragment.getArguments();
                        return (arguments == null || (bundle = arguments.getBundle("data")) == null) ? new Bundle() : bundle;
                    case 2:
                        Bundle arguments2 = chatThanksMessageFragment.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("text")) == null) ? UiStateKt.toastDefault : string;
                    case 3:
                        Bundle arguments3 = chatThanksMessageFragment.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("maxLength") : 0);
                    case 4:
                        Bundle arguments4 = chatThanksMessageFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("showConfirm") : true);
                    default:
                        Bundle arguments5 = chatThanksMessageFragment.getArguments();
                        return (arguments5 == null || (stringArrayList = arguments5.getStringArrayList("quickTextList")) == null) ? EmptyList.INSTANCE : stringArrayList;
                }
            }
        });
        final int i4 = 4;
        a.b(new Function0(this) { // from class: hy1
            public final /* synthetic */ ChatThanksMessageFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                Context applicationContext;
                Bundle bundle;
                String string;
                ArrayList stringArrayList;
                int i5 = i4;
                ChatThanksMessageFragment chatThanksMessageFragment = this.b;
                switch (i5) {
                    case 0:
                        Context context = chatThanksMessageFragment.getContext();
                        return (InputMethodManager) ((context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService("input_method"));
                    case 1:
                        Bundle arguments = chatThanksMessageFragment.getArguments();
                        return (arguments == null || (bundle = arguments.getBundle("data")) == null) ? new Bundle() : bundle;
                    case 2:
                        Bundle arguments2 = chatThanksMessageFragment.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("text")) == null) ? UiStateKt.toastDefault : string;
                    case 3:
                        Bundle arguments3 = chatThanksMessageFragment.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("maxLength") : 0);
                    case 4:
                        Bundle arguments4 = chatThanksMessageFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("showConfirm") : true);
                    default:
                        Bundle arguments5 = chatThanksMessageFragment.getArguments();
                        return (arguments5 == null || (stringArrayList = arguments5.getStringArrayList("quickTextList")) == null) ? EmptyList.INSTANCE : stringArrayList;
                }
            }
        });
        final int i5 = 5;
        this.e = a.b(new Function0(this) { // from class: hy1
            public final /* synthetic */ ChatThanksMessageFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                Context applicationContext;
                Bundle bundle;
                String string;
                ArrayList stringArrayList;
                int i6 = i5;
                ChatThanksMessageFragment chatThanksMessageFragment = this.b;
                switch (i6) {
                    case 0:
                        Context context = chatThanksMessageFragment.getContext();
                        return (InputMethodManager) ((context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService("input_method"));
                    case 1:
                        Bundle arguments = chatThanksMessageFragment.getArguments();
                        return (arguments == null || (bundle = arguments.getBundle("data")) == null) ? new Bundle() : bundle;
                    case 2:
                        Bundle arguments2 = chatThanksMessageFragment.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("text")) == null) ? UiStateKt.toastDefault : string;
                    case 3:
                        Bundle arguments3 = chatThanksMessageFragment.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("maxLength") : 0);
                    case 4:
                        Bundle arguments4 = chatThanksMessageFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("showConfirm") : true);
                    default:
                        Bundle arguments5 = chatThanksMessageFragment.getArguments();
                        return (arguments5 == null || (stringArrayList = arguments5.getStringArrayList("quickTextList")) == null) ? EmptyList.INSTANCE : stringArrayList;
                }
            }
        });
        final int i6 = 0;
        Function0 function0 = new Function0(this) { // from class: hy1
            public final /* synthetic */ ChatThanksMessageFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                Context applicationContext;
                Bundle bundle;
                String string;
                ArrayList stringArrayList;
                int i7 = i6;
                ChatThanksMessageFragment chatThanksMessageFragment = this.b;
                switch (i7) {
                    case 0:
                        Context context = chatThanksMessageFragment.getContext();
                        return (InputMethodManager) ((context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService("input_method"));
                    case 1:
                        Bundle arguments = chatThanksMessageFragment.getArguments();
                        return (arguments == null || (bundle = arguments.getBundle("data")) == null) ? new Bundle() : bundle;
                    case 2:
                        Bundle arguments2 = chatThanksMessageFragment.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("text")) == null) ? UiStateKt.toastDefault : string;
                    case 3:
                        Bundle arguments3 = chatThanksMessageFragment.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("maxLength") : 0);
                    case 4:
                        Bundle arguments4 = chatThanksMessageFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("showConfirm") : true);
                    default:
                        Bundle arguments5 = chatThanksMessageFragment.getArguments();
                        return (arguments5 == null || (stringArrayList = arguments5.getStringArrayList("quickTextList")) == null) ? EmptyList.INSTANCE : stringArrayList;
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f = a.a(lazyThreadSafetyMode, function0);
        this.g = a.a(lazyThreadSafetyMode, new ds0(18));
        this.i = new mn(this, i);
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
            lb5 lb5Var = this.a;
            if (lb5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            e3c e3cVar = new e3c(lb5Var.b);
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
            lb5 lb5Var2 = this.a;
            if (lb5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            inputMethodManager.hideSoftInputFromWindow(lb5Var2.b.getWindowToken(), 2);
        }
        InputMethodManager inputMethodManager2 = (InputMethodManager) ta7Var.getValue();
        if (inputMethodManager2 != null) {
            inputMethodManager2.hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : null, 2);
        }
        lb5 lb5Var3 = this.a;
        if (lb5Var3 != null) {
            lb5Var3.b.clearFocus();
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        return new m06(contextRequireContext);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Window window2;
        View decorView;
        ViewTreeObserver viewTreeObserver;
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null && (decorView = window2.getDecorView()) != null && (viewTreeObserver = decorView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this.i);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setSoftInputMode(20);
        }
        lb5 lb5VarBind = lb5.bind(layoutInflater.inflate(R.layout.fragment_chat_thanks_input, viewGroup, false));
        lb5VarBind.getClass();
        this.a = lb5VarBind;
        return lb5VarBind.a;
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
            dialog.setOnDismissListener(new gy1(this, 0));
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        boe zneVar;
        Window window2;
        View viewFindViewById;
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        int i = 0;
        if (dialog != null && (window2 = dialog.getWindow()) != null && (viewFindViewById = window2.findViewById(R.id.design_bottom_sheet)) != null) {
            viewFindViewById.setBackgroundColor(0);
        }
        lb5 lb5Var = this.a;
        if (lb5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        KeyBoardEditText keyBoardEditText = lb5Var.b;
        Context context = getContext();
        keyBoardEditText.setHint(context != null ? context.getString(R.string.input_send_msg_content) : null);
        lb5 lb5Var2 = this.a;
        if (lb5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        KeyBoardEditText keyBoardEditText2 = lb5Var2.b;
        ta7 ta7Var = this.c;
        keyBoardEditText2.setText((String) ta7Var.getValue());
        int iS6 = S6();
        lb5 lb5Var3 = this.a;
        if (iS6 > 0) {
            if (lb5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            lb5Var3.b.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(S6())});
            lb5 lb5Var4 = this.a;
            if (lb5Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            TextView textView = lb5Var4.e;
            String str = (String) ta7Var.getValue();
            Integer numValueOf = str != null ? Integer.valueOf(str.length()) : null;
            textView.setText(numValueOf + "/" + S6());
            lb5 lb5Var5 = this.a;
            if (lb5Var5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(lb5Var5.e);
        } else {
            if (lb5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(lb5Var3.e);
        }
        lb5 lb5Var6 = this.a;
        if (lb5Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        lb5Var6.b.addTextChangedListener(new tf0(this, 3));
        lb5 lb5Var7 = this.a;
        if (lb5Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        lb5Var7.b.setImeOptions(6);
        lb5 lb5Var8 = this.a;
        if (lb5Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        lb5Var8.b.setOnEditorActionListener(new iy1(this, i));
        lb5 lb5Var9 = this.a;
        if (lb5Var9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        lb5Var9.d.setOnClickListener(new View.OnClickListener() { // from class: jy1
            public final void onClick(View view2) {
                ChatThanksMessageFragment chatThanksMessageFragment = this.a;
                lb5 lb5Var10 = chatThanksMessageFragment.a;
                if (lb5Var10 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                String strValueOf = String.valueOf(lb5Var10.b.getText());
                if (TextUtils.isEmpty(strValueOf)) {
                    return;
                }
                String sensitiveWordData = fo2.c(VersionsCore.class).getSensitiveWordData();
                if (StringUtils.isNotEmpty(sensitiveWordData)) {
                    String string = strValueOf.toString();
                    sensitiveWordData.getClass();
                    if (new Regex(sensitiveWordData).matches(string)) {
                        SingleToastUtil.showToastShort(R.string.text_input_error);
                        return;
                    }
                }
                Pair pair = new Pair("text", strValueOf);
                Bundle arguments = chatThanksMessageFragment.getArguments();
                chatThanksMessageFragment.getParentFragmentManager().f0(ep.h(new Pair[]{pair, new Pair("messageId", arguments != null ? arguments.getString("messageId") : null), new Pair("ChatThanksMessageFragment_TYPE", "ChatThanksMessageFragment_TYPE_TEXT")}), "ChatThanksMessageFragment_RESULT");
                chatThanksMessageFragment.dismiss();
            }
        });
        lb5 lb5Var10 = this.a;
        if (lb5Var10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ArrayList arrayListD = y42.d(new MarqueeAutoTextView[]{lb5Var10.f, lb5Var10.g, lb5Var10.h});
        int size = arrayListD.size();
        while (i < size) {
            final String str2 = (String) CollectionsKt.N(i, (List) this.e.getValue());
            ((MarqueeAutoTextView) arrayListD.get(i)).setText(str2);
            CommonViewExtKt.visible((View) arrayListD.get(i), !TextUtils.isEmpty(str2 != null ? StringsKt.b0(str2).toString() : null));
            ((MarqueeAutoTextView) arrayListD.get(i)).setOnClickListener(new View.OnClickListener() { // from class: ky1
                public final void onClick(View view2) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.quick_thank_message_1740);
                    Pair pair = new Pair("text", str2);
                    ChatThanksMessageFragment chatThanksMessageFragment = this.a;
                    Bundle arguments = chatThanksMessageFragment.getArguments();
                    chatThanksMessageFragment.getParentFragmentManager().f0(ep.h(new Pair[]{pair, new Pair("messageId", arguments != null ? arguments.getString("messageId") : null), new Pair("ChatThanksMessageFragment_TYPE", "ChatThanksMessageFragment_TYPE_TEXT")}), "ChatThanksMessageFragment_RESULT");
                    chatThanksMessageFragment.dismiss();
                }
            });
            i++;
        }
        lb5 lb5Var11 = this.a;
        if (lb5Var11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        lb5Var11.c.setOnClickListener(new View.OnClickListener() { // from class: ly1
            public final void onClick(View view2) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_settings_entrance_1740);
                ChatThanksMessageFragment chatThanksMessageFragment = this.a;
                chatThanksMessageFragment.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("data", (Bundle) chatThanksMessageFragment.b.getValue()), new Pair("ChatThanksMessageFragment_TYPE", "ChatThanksMessageFragment_TYPE_SET")}), "ChatThanksMessageFragment_RESULT");
                chatThanksMessageFragment.dismiss();
            }
        });
        lb5 lb5Var12 = this.a;
        if (lb5Var12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        lb5Var12.b.requestFocus();
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        lb5 lb5Var13 = this.a;
        if (lb5Var13 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        e3c e3cVar = new e3c(lb5Var13.b);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            zneVar = new boe(window, e3cVar);
        } else if (i2 >= 30) {
            zneVar = new aoe(window, e3cVar);
        } else {
            zneVar = i2 >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
        }
        zneVar.O(8);
    }
}
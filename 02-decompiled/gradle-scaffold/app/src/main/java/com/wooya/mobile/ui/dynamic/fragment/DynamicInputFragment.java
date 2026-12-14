package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import com.netease.nim.uikit.session.emoji.MoonUtil;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.dynamic.DynamicCommentBean;
import com.tongdaxing.xchat_core.dynamic.DynamicCreateData;
import com.tongdaxing.xchat_core.dynamic.DynamicLocalImageData;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.core.version.VersionsCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment;
import com.wooya.mobile.ui.dynamic.activity.DynamicAtListActivity;
import com.wooya.mobile.ui.dynamic.fragment.DynamicInputFragment;
import com.wooya.mobile.ui.dynamic.view.DynamicEditView;
import defpackage.b63;
import defpackage.dc5;
import defpackage.n64;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.d;

public final class DynamicInputFragment extends BaseBottomSheetDialogFragment {
    public dc5 c;
    public ug e;
    public boolean g;
    public final ta7 j;
    public final ta7 k;
    public final ta7 l;
    public final ta7 m;
    public final ta7 n;
    public final ug o;
    public final g74 d = new g74();
    public String f = UiStateKt.toastDefault;
    public final HashMap h = new HashMap();
    public final ArrayList i = y42.d(new String[]{"[HeartEyes]", "[BlowKiss]", "[Hush]", "[Drooling]", "[Think]", "[FloorLaugh]", "[SweatGrin]", "[MonocleFace]"});

    public DynamicInputFragment() {
        final int i = 0;
        this.j = kotlin.a.b(new Function0(this) { // from class: g64
            public final /* synthetic */ DynamicInputFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                DynamicInputFragment dynamicInputFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = dynamicInputFragment.getArguments();
                        if (arguments != null) {
                            return arguments.getString("replayNick");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("replayUid") : 0L);
                    case 2:
                        Bundle arguments3 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("RESULT_DYNAMIC_ID") : 0L);
                    case 3:
                        Bundle arguments4 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("commentId") : 0L);
                    case 4:
                        Bundle arguments5 = dynamicInputFragment.getArguments();
                        return Boolean.valueOf(arguments5 != null ? arguments5.getBoolean("isQuick") : false);
                    default:
                        Bundle arguments6 = dynamicInputFragment.getArguments();
                        return Boolean.valueOf(arguments6 != null ? arguments6.getBoolean("isComment") : false);
                }
            }
        });
        final int i2 = 1;
        kotlin.a.b(new Function0(this) { // from class: g64
            public final /* synthetic */ DynamicInputFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                DynamicInputFragment dynamicInputFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = dynamicInputFragment.getArguments();
                        if (arguments != null) {
                            return arguments.getString("replayNick");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("replayUid") : 0L);
                    case 2:
                        Bundle arguments3 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("RESULT_DYNAMIC_ID") : 0L);
                    case 3:
                        Bundle arguments4 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("commentId") : 0L);
                    case 4:
                        Bundle arguments5 = dynamicInputFragment.getArguments();
                        return Boolean.valueOf(arguments5 != null ? arguments5.getBoolean("isQuick") : false);
                    default:
                        Bundle arguments6 = dynamicInputFragment.getArguments();
                        return Boolean.valueOf(arguments6 != null ? arguments6.getBoolean("isComment") : false);
                }
            }
        });
        final int i3 = 2;
        this.k = kotlin.a.b(new Function0(this) { // from class: g64
            public final /* synthetic */ DynamicInputFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                DynamicInputFragment dynamicInputFragment = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = dynamicInputFragment.getArguments();
                        if (arguments != null) {
                            return arguments.getString("replayNick");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("replayUid") : 0L);
                    case 2:
                        Bundle arguments3 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("RESULT_DYNAMIC_ID") : 0L);
                    case 3:
                        Bundle arguments4 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("commentId") : 0L);
                    case 4:
                        Bundle arguments5 = dynamicInputFragment.getArguments();
                        return Boolean.valueOf(arguments5 != null ? arguments5.getBoolean("isQuick") : false);
                    default:
                        Bundle arguments6 = dynamicInputFragment.getArguments();
                        return Boolean.valueOf(arguments6 != null ? arguments6.getBoolean("isComment") : false);
                }
            }
        });
        final int i4 = 3;
        this.l = kotlin.a.b(new Function0(this) { // from class: g64
            public final /* synthetic */ DynamicInputFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                DynamicInputFragment dynamicInputFragment = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = dynamicInputFragment.getArguments();
                        if (arguments != null) {
                            return arguments.getString("replayNick");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("replayUid") : 0L);
                    case 2:
                        Bundle arguments3 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("RESULT_DYNAMIC_ID") : 0L);
                    case 3:
                        Bundle arguments4 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("commentId") : 0L);
                    case 4:
                        Bundle arguments5 = dynamicInputFragment.getArguments();
                        return Boolean.valueOf(arguments5 != null ? arguments5.getBoolean("isQuick") : false);
                    default:
                        Bundle arguments6 = dynamicInputFragment.getArguments();
                        return Boolean.valueOf(arguments6 != null ? arguments6.getBoolean("isComment") : false);
                }
            }
        });
        final int i5 = 4;
        this.m = kotlin.a.b(new Function0(this) { // from class: g64
            public final /* synthetic */ DynamicInputFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i6 = i5;
                DynamicInputFragment dynamicInputFragment = this.b;
                switch (i6) {
                    case 0:
                        Bundle arguments = dynamicInputFragment.getArguments();
                        if (arguments != null) {
                            return arguments.getString("replayNick");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("replayUid") : 0L);
                    case 2:
                        Bundle arguments3 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("RESULT_DYNAMIC_ID") : 0L);
                    case 3:
                        Bundle arguments4 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("commentId") : 0L);
                    case 4:
                        Bundle arguments5 = dynamicInputFragment.getArguments();
                        return Boolean.valueOf(arguments5 != null ? arguments5.getBoolean("isQuick") : false);
                    default:
                        Bundle arguments6 = dynamicInputFragment.getArguments();
                        return Boolean.valueOf(arguments6 != null ? arguments6.getBoolean("isComment") : false);
                }
            }
        });
        final int i6 = 5;
        this.n = kotlin.a.b(new Function0(this) { // from class: g64
            public final /* synthetic */ DynamicInputFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i7 = i6;
                DynamicInputFragment dynamicInputFragment = this.b;
                switch (i7) {
                    case 0:
                        Bundle arguments = dynamicInputFragment.getArguments();
                        if (arguments != null) {
                            return arguments.getString("replayNick");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("replayUid") : 0L);
                    case 2:
                        Bundle arguments3 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("RESULT_DYNAMIC_ID") : 0L);
                    case 3:
                        Bundle arguments4 = dynamicInputFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("commentId") : 0L);
                    case 4:
                        Bundle arguments5 = dynamicInputFragment.getArguments();
                        return Boolean.valueOf(arguments5 != null ? arguments5.getBoolean("isQuick") : false);
                    default:
                        Bundle arguments6 = dynamicInputFragment.getArguments();
                        return Boolean.valueOf(arguments6 != null ? arguments6.getBoolean("isComment") : false);
                }
            }
        });
        ug ugVarRegisterForActivityResult = registerForActivityResult(new tg(1), new b63(this, 14));
        ugVarRegisterForActivityResult.getClass();
        this.o = ugVarRegisterForActivityResult;
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final boolean S6() {
        return true;
    }

    public final long U6() {
        return ((Number) this.k.getValue()).longValue();
    }

    public final int getTheme() {
        return R.style.TransparentBottomSheetDialogTheme;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        View viewFindViewById;
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewFindViewById = window.findViewById(R.id.design_bottom_sheet)) != null) {
            viewFindViewById.setBackgroundColor(0);
        }
        int i = dc5.m;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        dc5 dc5Var = (dc5) hbe.inflateInternal(layoutInflater, R.layout.fragment_dynamic_input, viewGroup, false, (Object) null);
        dc5Var.getClass();
        this.c = dc5Var;
        return dc5Var.getRoot();
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        this.e = registerForActivityResult(new sg(false), new kg() { // from class: com.wooya.mobile.ui.dynamic.fragment.c
            public final void b(Object obj) {
                ArrayList arrayListD = y42.d(new Uri[]{(Uri) obj});
                if (arrayListD.isEmpty()) {
                    return;
                }
                DynamicInputFragment dynamicInputFragment = this.a;
                CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(dynamicInputFragment), (dp2) null, new DynamicInputFragment$addImages$1(dynamicInputFragment, true, arrayListD, null), 1, (Object) null);
            }
        });
        dc5 dc5Var = this.c;
        if (dc5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        DynamicEditView dynamicEditView = dc5Var.b;
        ta7 ta7Var = this.j;
        String str = (String) ta7Var.getValue();
        dynamicEditView.setHint((str == null || str.length() == 0) ? getResources().getString(R.string.dynamic_comment_tip) : BasicConfig.INSTANCE.getStringFromId(R.string.comment_user_nick, new Object[]{(String) ta7Var.getValue()}));
        ((Boolean) this.m.getValue()).getClass();
        for (String str2 : this.i) {
            final TextView textView = new TextView(requireContext());
            textView.setText(MoonUtil.identifyFaceExpression(getContext(), str2, 0.25f));
            textView.setTextColor(-16777216);
            textView.setTextSize(2, 22.0f);
            textView.setPadding(getResources().getDimensionPixelSize(R.dimen.dp_11), getResources().getDimensionPixelSize(R.dimen.dp_6), getResources().getDimensionPixelSize(R.dimen.dp_11), getResources().getDimensionPixelSize(R.dimen.dp_6));
            dc5 dc5Var2 = this.c;
            if (dc5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            dc5Var2.j.addView(textView);
            textView.setOnClickListener(new View.OnClickListener() { // from class: l64
                public final void onClick(View view2) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Comment_click_shortcut_emoticon_bar_v1_6_0_0);
                    dc5 dc5Var3 = this.a.c;
                    if (dc5Var3 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    DynamicEditView dynamicEditView2 = dc5Var3.b;
                    String string = textView.getText().toString();
                    dynamicEditView2.getClass();
                    string.getClass();
                    int iMax = Math.max(dynamicEditView2.getSelectionStart(), 0);
                    Editable text = dynamicEditView2.getText();
                    if (text != null) {
                        text.insert(iMax, string);
                    }
                    dynamicEditView2.setSelection(string.length() + iMax);
                }
            });
        }
        dc5 dc5Var3 = this.c;
        if (dc5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        dc5Var3.h.setOnClickListener(new View.OnClickListener() { // from class: m64
            /* JADX WARN: Type inference failed for: r10v0, types: [com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack, com.wooya.mobile.ui.dynamic.fragment.DynamicInputFragment$sendCommont$callback$1] */
            /* JADX WARN: Type inference failed for: r1v1, types: [com.wooya.mobile.ui.dynamic.fragment.b] */
            public final void onClick(View view2) {
                List listT;
                String str3;
                final DynamicInputFragment dynamicInputFragment = this.a;
                ta7 ta7Var2 = dynamicInputFragment.l;
                dc5 dc5Var4 = dynamicInputFragment.c;
                if (dc5Var4 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                if (TextUtils.isEmpty(d.p(d.p(String.valueOf(dc5Var4.b.getText()), " ", UiStateKt.toastDefault), "\n", UiStateKt.toastDefault)) && ((str3 = dynamicInputFragment.f) == null || str3.length() == 0)) {
                    return;
                }
                String sensitiveWordData = fo2.c(VersionsCore.class).getSensitiveWordData();
                if (StringUtils.isNotEmpty(sensitiveWordData)) {
                    dc5 dc5Var5 = dynamicInputFragment.c;
                    if (dc5Var5 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    String strValueOf = String.valueOf(dc5Var5.b.getText());
                    sensitiveWordData.getClass();
                    if (new Regex(sensitiveWordData).matches(strValueOf)) {
                        SingleToastUtil.showToast(R.string.sensitive_word_data);
                        return;
                    }
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Comment_click_send_comment_v1_6_0_0);
                final boolean zBooleanValue = ((Boolean) dynamicInputFragment.n.getValue()).booleanValue();
                DynamicCreateData dynamicCreateData = new DynamicCreateData();
                dc5 dc5Var6 = dynamicInputFragment.c;
                if (dc5Var6 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                dynamicCreateData.setText(String.valueOf(dc5Var6.b.getText()));
                ArrayList imgs = dynamicCreateData.getImgs();
                DynamicLocalImageData dynamicLocalImageData = new DynamicLocalImageData();
                String str4 = dynamicInputFragment.f;
                dynamicLocalImageData.setMediaType((str4 == null || (listT = StringsKt.T(str4, new String[]{"."}, 0, 6)) == null) ? null : (String) CollectionsKt.T(listT));
                dynamicLocalImageData.setLocalUri(dynamicInputFragment.f);
                imgs.add(dynamicLocalImageData);
                dynamicCreateData.setAtusers(dynamicInputFragment.h);
                dynamicCreateData.setDynamicID(dynamicInputFragment.U6());
                dynamicCreateData.setLocalId(System.currentTimeMillis());
                dynamicCreateData.setCommentId(((Number) ta7Var2.getValue()).longValue());
                dynamicInputFragment.getDialogManager().p();
                ?? r10 = new HttpRequestCallBack<DynamicCommentBean>() { // from class: com.wooya.mobile.ui.dynamic.fragment.DynamicInputFragment$sendCommont$callback$1
                    public final void onFailure(int i, String str5) {
                        if (dynamicInputFragment.isAdded()) {
                            SingleToastUtil.showToast(str5);
                        }
                    }

                    public final void onFinish() {
                        DynamicInputFragment dynamicInputFragment2 = dynamicInputFragment;
                        if (dynamicInputFragment2.isAdded()) {
                            dynamicInputFragment2.getDialogManager().b();
                        }
                    }

                    public final void onSuccess(String str5, Object obj) {
                        DynamicCommentBean dynamicCommentBean = (DynamicCommentBean) obj;
                        DynamicInputFragment dynamicInputFragment2 = dynamicInputFragment;
                        if (dynamicInputFragment2.isAdded()) {
                            if (dynamicCommentBean != null) {
                                if (zBooleanValue) {
                                    AppViewModel.Companion.get().addCommentCommentData(dynamicCommentBean);
                                } else {
                                    AppViewModel.Companion.get().addCommentData(dynamicCommentBean);
                                    LinkedHashMap linkedHashMap = com.wooya.mobile.ui.dynamic.utils.a.a;
                                    com.wooya.mobile.ui.dynamic.utils.a.k(dynamicInputFragment2.U6());
                                }
                            }
                            SingleToastUtil.showToast(dynamicInputFragment2.getString(R.string.dynamic_comment_success));
                            dynamicInputFragment2.dismiss();
                        }
                    }
                };
                String str5 = dynamicInputFragment.f;
                if (str5 != null && str5.length() != 0) {
                    p40 p40Var = com.wooya.mobile.ui.dynamic.d.a;
                    zg7 lifecycle = dynamicInputFragment.getLifecycle();
                    lifecycle.getClass();
                    com.wooya.mobile.ui.dynamic.d.e(lifecycle, dynamicCreateData, zBooleanValue, r10, new Function0() { // from class: com.wooya.mobile.ui.dynamic.fragment.b
                        public final Object invoke() {
                            DynamicInputFragment dynamicInputFragment2 = dynamicInputFragment;
                            CoroutineScopeExtKt.launchMain$default(androidx.lifecycle.c.a(dynamicInputFragment2), (dp2) null, new DynamicInputFragment$sendCommont$1$1(dynamicInputFragment2, null), 1, (Object) null);
                            return Unit.a;
                        }
                    });
                    return;
                }
                g74 g74Var = dynamicInputFragment.d;
                if (!zBooleanValue) {
                    long jU6 = dynamicInputFragment.U6();
                    dc5 dc5Var7 = dynamicInputFragment.c;
                    if (dc5Var7 != null) {
                        g74Var.e(jU6, String.valueOf(dc5Var7.b.getText()), dynamicCreateData.getPostMediaString(), (HttpRequestCallBack) r10);
                        return;
                    } else {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                }
                long jU7 = dynamicInputFragment.U6();
                long jLongValue = ((Number) ta7Var2.getValue()).longValue();
                dc5 dc5Var8 = dynamicInputFragment.c;
                if (dc5Var8 != null) {
                    g74Var.d(jU7, jLongValue, String.valueOf(dc5Var8.b.getText()), dynamicCreateData.getPostMediaString(), (HttpRequestCallBack) r10);
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        dc5 dc5Var4 = this.c;
        if (dc5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        dc5Var4.c.setOnClickListener(new View.OnClickListener() { // from class: h64
            public final void onClick(View view2) {
                DynamicInputFragment dynamicInputFragment = this.a;
                dynamicInputFragment.o.a(new Intent(dynamicInputFragment.getActivity(), DynamicAtListActivity.class));
            }
        });
        dc5 dc5Var5 = this.c;
        if (dc5Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        dc5Var5.g.setOnClickListener(new View.OnClickListener() { // from class: i64
            public final void onClick(View view2) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Comment_click_upload_image_v1_6_0_0);
                ug ugVar = this.a.e;
                if (ugVar != null) {
                    ugVar.a(pia.i(pg.a));
                }
            }
        });
        dc5 dc5Var6 = this.c;
        if (dc5Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        dc5Var6.e.setOnClickListener(new View.OnClickListener() { // from class: j64
            public final void onClick(View view2) {
                DynamicInputFragment dynamicInputFragment = this.a;
                dc5 dc5Var7 = dynamicInputFragment.c;
                if (dc5Var7 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setGone(dc5Var7.e);
                dc5 dc5Var8 = dynamicInputFragment.c;
                if (dc5Var8 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setGone(dc5Var8.d);
                dc5 dc5Var9 = dynamicInputFragment.c;
                if (dc5Var9 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                dc5Var9.d.setImageBitmap((Bitmap) null);
                dynamicInputFragment.f = UiStateKt.toastDefault;
            }
        });
        dc5 dc5Var7 = this.c;
        if (dc5Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(dc5Var7.g, AppGlobalVariable.INSTANCE.canDynamicImageComment());
        dc5 dc5Var8 = this.c;
        if (dc5Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        dc5Var8.f.setOnClickListener(new View.OnClickListener() { // from class: k64
            public final void onClick(View view2) {
                Window window;
                Window window2;
                boe zneVar;
                DynamicInputFragment dynamicInputFragment = this.a;
                ta7 ta7Var2 = dynamicInputFragment.b;
                boolean z = dynamicInputFragment.g;
                dc5 dc5Var9 = dynamicInputFragment.c;
                if (z) {
                    if (dc5Var9 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    DynamicEditView dynamicEditView2 = dc5Var9.b;
                    dynamicEditView2.getClass();
                    dynamicInputFragment.T6(dynamicEditView2);
                    dc5 dc5Var10 = dynamicInputFragment.c;
                    if (dc5Var10 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(dc5Var10.a);
                    dynamicInputFragment.g = false;
                    return;
                }
                if (dc5Var9 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                DynamicEditView dynamicEditView3 = dc5Var9.b;
                dynamicEditView3.getClass();
                Dialog dialog = dynamicInputFragment.getDialog();
                if (dialog != null && (window2 = dialog.getWindow()) != null) {
                    e3c e3cVar = new e3c(dynamicEditView3);
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 35) {
                        zneVar = new boe(window2, e3cVar);
                    } else if (i >= 30) {
                        zneVar = new aoe(window2, e3cVar);
                    } else {
                        zneVar = i >= 26 ? new zne(window2, e3cVar) : new yne(window2, e3cVar);
                    }
                    zneVar.v(8);
                }
                InputMethodManager inputMethodManager = (InputMethodManager) ta7Var2.getValue();
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(dynamicEditView3.getWindowToken(), 2);
                }
                FragmentActivity activity = dynamicInputFragment.getActivity();
                View currentFocus = (activity == null || (window = activity.getWindow()) == null) ? null : window.getCurrentFocus();
                InputMethodManager inputMethodManager2 = (InputMethodManager) ta7Var2.getValue();
                if (inputMethodManager2 != null) {
                    inputMethodManager2.hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : null, 2);
                }
                dynamicEditView3.clearFocus();
                dc5 dc5Var11 = dynamicInputFragment.c;
                if (dc5Var11 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(dc5Var11.a);
                dynamicInputFragment.g = true;
            }
        });
        dc5 dc5Var9 = this.c;
        if (dc5Var9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        DynamicEditView dynamicEditView2 = dc5Var9.b;
        dynamicEditView2.getClass();
        dynamicEditView2.addTextChangedListener(new n64());
        a0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
        ExpressionFragment expressionFragment = new ExpressionFragment();
        expressionFragment.c = this;
        aVar.d(R.id.fl_expression, expressionFragment, (String) null, 1);
        aVar.h();
        dc5 dc5Var10 = this.c;
        if (dc5Var10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        DynamicEditView dynamicEditView3 = dc5Var10.b;
        dynamicEditView3.getClass();
        T6(dynamicEditView3);
    }
}
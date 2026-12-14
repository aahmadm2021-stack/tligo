package com.wooya.mobile.room.youtube;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.juxiao.androidx.international.widget.tags.RtlTagFlowLayout;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomAudioVideoData;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_core.youtube.MovieFavoriteBean;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.config.SpEvent;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.partymode.presenter.PartyModePresenter;
import com.wooya.mobile.room.youtube.MovieFavoriteRankDialog;
import com.wooya.mobile.room.youtube.VideoSearchWebDialog;
import com.wooya.mobile.ui.widget.view.DynamicWebview;
import defpackage.a8e;
import defpackage.cgb;
import defpackage.fo8;
import defpackage.gs7;
import defpackage.iy1;
import defpackage.n3e;
import defpackage.n66;
import defpackage.p92;
import defpackage.sfc;
import defpackage.w7e;
import defpackage.y7e;
import defpackage.z7e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

@ev2(PartyModePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L929 [Host / Master / Slave]: if (!AvRoomDataManager.get().isRoomOwner()) {
 */
public final class VideoSearchWebDialog extends BaseMvpDialogFragment<n66, PartyModePresenter> implements n66 {
    public String A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public final ta7 H;
    public boolean I;
    public long J;
    public long K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final HashMap O;
    public final ta7 i;
    public final ta7 j;
    public final ta7 k;
    public final ta7 l;
    public String m;
    public AppCompatEditText n;
    public Group o;
    public Group p;
    public DynamicWebview q;
    public View r;
    public View s;
    public AppCompatImageView t;
    public AppCompatImageView u;
    public RecyclerView v;
    public View w;
    public View x;
    public RtlTagFlowLayout y;
    public MovieFavoriteAdapter z;

    public VideoSearchWebDialog() {
        final int i = 0;
        Function0 function0 = new Function0(this) { // from class: o7e
            public final /* synthetic */ VideoSearchWebDialog b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0069  */
            /* JADX WARN: Code duplicated, block: B:18:0x0073  */
            public final Object invoke() {
                RoomInfo currentRoomInfo;
                int i2 = i;
                long uid = 0;
                VideoSearchWebDialog videoSearchWebDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = videoSearchWebDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    case 1:
                        Bundle arguments2 = videoSearchWebDialog.getArguments();
                        if (arguments2 != null) {
                            long j = arguments2.getLong("roomUid");
                            Long lValueOf = j > 0 ? Long.valueOf(j) : null;
                            if (lValueOf != null) {
                                uid = lValueOf.longValue();
                            } else {
                                currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                                if (currentRoomInfo != null) {
                                    uid = currentRoomInfo.getUid();
                                }
                            }
                        } else {
                            currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                            if (currentRoomInfo != null) {
                                uid = currentRoomInfo.getUid();
                            }
                        }
                        return Long.valueOf(uid);
                    default:
                        FragmentActivity fragmentActivityRequireActivity = videoSearchWebDialog.requireActivity();
                        fragmentActivityRequireActivity.getClass();
                        pde viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
                        lde defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
                        mv2 mv2VarU = lff.u(fragmentActivityRequireActivity);
                        viewModelStore.getClass();
                        defaultViewModelProviderFactory.getClass();
                        mv2VarU.getClass();
                        cyc cycVar = new cyc(viewModelStore, defaultViewModelProviderFactory, mv2VarU);
                        wv6 wv6VarB = dka.a.b(fo8.class);
                        String strN = nt2.n(wv6VarB);
                        if (strN != null) {
                            return (fo8) cycVar.b(wv6VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strN));
                        }
                        l10.n("Local and anonymous classes can not be ViewModels");
                        return null;
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.i = a.a(lazyThreadSafetyMode, function0);
        final int i2 = 1;
        this.j = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: o7e
            public final /* synthetic */ VideoSearchWebDialog b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0069  */
            /* JADX WARN: Code duplicated, block: B:18:0x0073  */
            public final Object invoke() {
                RoomInfo currentRoomInfo;
                int i3 = i2;
                long uid = 0;
                VideoSearchWebDialog videoSearchWebDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = videoSearchWebDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    case 1:
                        Bundle arguments2 = videoSearchWebDialog.getArguments();
                        if (arguments2 != null) {
                            long j = arguments2.getLong("roomUid");
                            Long lValueOf = j > 0 ? Long.valueOf(j) : null;
                            if (lValueOf != null) {
                                uid = lValueOf.longValue();
                            } else {
                                currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                                if (currentRoomInfo != null) {
                                    uid = currentRoomInfo.getUid();
                                }
                            }
                        } else {
                            currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                            if (currentRoomInfo != null) {
                                uid = currentRoomInfo.getUid();
                            }
                        }
                        return Long.valueOf(uid);
                    default:
                        FragmentActivity fragmentActivityRequireActivity = videoSearchWebDialog.requireActivity();
                        fragmentActivityRequireActivity.getClass();
                        pde viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
                        lde defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
                        mv2 mv2VarU = lff.u(fragmentActivityRequireActivity);
                        viewModelStore.getClass();
                        defaultViewModelProviderFactory.getClass();
                        mv2VarU.getClass();
                        cyc cycVar = new cyc(viewModelStore, defaultViewModelProviderFactory, mv2VarU);
                        wv6 wv6VarB = dka.a.b(fo8.class);
                        String strN = nt2.n(wv6VarB);
                        if (strN != null) {
                            return (fo8) cycVar.b(wv6VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strN));
                        }
                        l10.n("Local and anonymous classes can not be ViewModels");
                        return null;
                }
            }
        });
        this.k = a.a(lazyThreadSafetyMode, new c6e(5));
        this.l = a.a(lazyThreadSafetyMode, new c6e(6));
        this.G = 1;
        final int i3 = 2;
        this.H = a.b(new Function0(this) { // from class: o7e
            public final /* synthetic */ VideoSearchWebDialog b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0069  */
            /* JADX WARN: Code duplicated, block: B:18:0x0073  */
            public final Object invoke() {
                RoomInfo currentRoomInfo;
                int i4 = i3;
                long uid = 0;
                VideoSearchWebDialog videoSearchWebDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = videoSearchWebDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    case 1:
                        Bundle arguments2 = videoSearchWebDialog.getArguments();
                        if (arguments2 != null) {
                            long j = arguments2.getLong("roomUid");
                            Long lValueOf = j > 0 ? Long.valueOf(j) : null;
                            if (lValueOf != null) {
                                uid = lValueOf.longValue();
                            } else {
                                currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                                if (currentRoomInfo != null) {
                                    uid = currentRoomInfo.getUid();
                                }
                            }
                        } else {
                            currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                            if (currentRoomInfo != null) {
                                uid = currentRoomInfo.getUid();
                            }
                        }
                        return Long.valueOf(uid);
                    default:
                        FragmentActivity fragmentActivityRequireActivity = videoSearchWebDialog.requireActivity();
                        fragmentActivityRequireActivity.getClass();
                        pde viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
                        lde defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
                        mv2 mv2VarU = lff.u(fragmentActivityRequireActivity);
                        viewModelStore.getClass();
                        defaultViewModelProviderFactory.getClass();
                        mv2VarU.getClass();
                        cyc cycVar = new cyc(viewModelStore, defaultViewModelProviderFactory, mv2VarU);
                        wv6 wv6VarB = dka.a.b(fo8.class);
                        String strN = nt2.n(wv6VarB);
                        if (strN != null) {
                            return (fo8) cycVar.b(wv6VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strN));
                        }
                        l10.n("Local and anonymous classes can not be ViewModels");
                        return null;
                }
            }
        });
        this.O = new HashMap();
    }

    public static boolean V6() {
        return AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin();
    }

    public static final void Z6(VideoSearchWebDialog videoSearchWebDialog, Rect rect, View view, View view2, WindowInsets windowInsets) {
        int i;
        int i2;
        Window window;
        view2.getClass();
        windowInsets.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            i = windowInsets.getInsets(WindowInsets.Type.ime()).bottom;
        } else {
            Rect rect2 = new Rect();
            Dialog dialog = videoSearchWebDialog.getDialog();
            View decorView = (dialog == null || (window = dialog.getWindow()) == null) ? null : window.getDecorView();
            if (decorView != null) {
                decorView.getWindowVisibleDisplayFrame(rect2);
            }
            int i3 = rect.bottom;
            i = (i3 == 0 || (i2 = rect2.bottom) == 0) ? 0 : i3 - i2;
        }
        if (hx.E(videoSearchWebDialog)) {
            i = xne.h(windowInsets, view).a.i(8).d;
            view.setPadding(0, 0, 0, i);
        }
        videoSearchWebDialog.D = i > 200;
    }

    @Override // defpackage.n66
    public final void G4(String str, boolean z) {
        str.getClass();
        this.O.remove(str);
        W6().a(str, z);
        if (getView() != null && Intrinsics.b(this.A, str)) {
            this.N = z;
            AppCompatImageView appCompatImageView = this.t;
            if (appCompatImageView == null) {
                Intrinsics.h("ivFavorite");
                throw null;
            }
            appCompatImageView.setEnabled(true);
            c7();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int S6() {
        Window window;
        if (hx.E(this)) {
            return 8388613;
        }
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return 80;
        }
        window.setLayout(-1, -1);
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final boolean T6() {
        return !hx.E(this);
    }

    @Override // defpackage.n66
    public final void U0(String str, boolean z) {
        str.getClass();
        if (getView() == null || !Intrinsics.b(this.A, str)) {
            return;
        }
        this.N = W6().b(this.K, str, z);
        AppCompatImageView appCompatImageView = this.t;
        if (appCompatImageView == null) {
            Intrinsics.h("ivFavorite");
            throw null;
        }
        appCompatImageView.setEnabled(!this.O.containsKey(str));
        c7();
    }

    public final void U6() {
        if (this.y == null || this.u == null) {
            return;
        }
        int i = (int) (66.0f * getResources().getDisplayMetrics().density);
        boolean z = this.F > i;
        AppCompatImageView appCompatImageView = this.u;
        if (appCompatImageView == null) {
            Intrinsics.h("historyToggle");
            throw null;
        }
        appCompatImageView.setVisibility(z ? 0 : 8);
        if (!z) {
            this.E = false;
        }
        RtlTagFlowLayout rtlTagFlowLayout = this.y;
        if (rtlTagFlowLayout == null) {
            Intrinsics.h("flowSearch");
            throw null;
        }
        if (rtlTagFlowLayout == null) {
            Intrinsics.h("flowSearch");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = rtlTagFlowLayout.getLayoutParams();
        if (!z) {
            i = -2;
        } else if (this.E) {
            i = this.F;
        }
        layoutParams.height = i;
        rtlTagFlowLayout.setLayoutParams(layoutParams);
        AppCompatImageView appCompatImageView2 = this.u;
        if (appCompatImageView2 == null) {
            Intrinsics.h("historyToggle");
            throw null;
        }
        appCompatImageView2.setRotation(this.E ? 180.0f : 0.0f);
        AppCompatImageView appCompatImageView3 = this.u;
        if (appCompatImageView3 != null) {
            appCompatImageView3.setContentDescription(getString(this.E ? R.string.movie_history_collapse : R.string.movie_history_expand));
        } else {
            Intrinsics.h("historyToggle");
            throw null;
        }
    }

    @Override // defpackage.n66
    public final void W1(long j, String str) {
        this.C = true;
        DynamicWebview dynamicWebview = this.q;
        if (dynamicWebview == null) {
            Intrinsics.h("webview");
            throw null;
        }
        dynamicWebview.a();
        getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("VideoSearchWebDialog_RESULT_TYPE", "VideoSearchWebDialog_RESULT_TYPE_UPLOAD"), new Pair("VideoSearchWebDialog_RESULT_RESULT_DATA_VIDEO_ID", this.A), new Pair("VideoSearchWebDialog_RESULT_RESULT_DATA_RECORD_ID", Long.valueOf(j)), new Pair("VideoSearchWebDialog_RESULT_RESULT_DATA_VIDEO_THUMBNAIL", str)}), "VideoSearchWebDialog_RESULT");
        f7();
    }

    public final fo8 W6() {
        return (fo8) this.H.getValue();
    }

    public final List X6() {
        return (List) this.l.getValue();
    }

    public final Json Y6() {
        return (Json) this.k.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002a  */
    public final void a7(String str, String str2) {
        Group group = this.o;
        if (group == null) {
            Intrinsics.h("groupSearchHistory");
            throw null;
        }
        group.setVisibility(8);
        DynamicWebview dynamicWebview = this.q;
        if (dynamicWebview == null) {
            Intrinsics.h("webview");
            throw null;
        }
        CommonViewExtKt.visible(dynamicWebview, true);
        DynamicWebview dynamicWebview2 = this.q;
        if (dynamicWebview2 == null) {
            Intrinsics.h("webview");
            throw null;
        }
        WebView webview = dynamicWebview2.getWebview();
        if (webview != null) {
            if (str2 == null) {
                str2 = "https://www.youtube.com/watch?v=".concat(str);
            } else {
                if (StringsKt.K(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "https://www.youtube.com/watch?v=".concat(str);
                }
            }
            webview.loadUrl(str2);
        }
    }

    public final void b7() {
        if (!V6()) {
            Group group = this.o;
            if (group != null) {
                group.setVisibility(8);
                return;
            } else {
                Intrinsics.h("groupSearchHistory");
                throw null;
            }
        }
        X6().clear();
        String[] strArrKey_names = Y6().key_names();
        ArrayList arrayList = new ArrayList(strArrKey_names.length);
        for (String str : strArrKey_names) {
            if (str != null && str.length() != 0) {
                X6().add(str);
            }
            arrayList.add(Unit.a);
        }
        if (X6().size() <= 0) {
            Group group2 = this.o;
            if (group2 != null) {
                group2.setVisibility(8);
                return;
            } else {
                Intrinsics.h("groupSearchHistory");
                throw null;
            }
        }
        List listX6 = X6();
        listX6.getClass();
        Collections.reverse(listX6);
        Group group3 = this.o;
        if (group3 == null) {
            Intrinsics.h("groupSearchHistory");
            throw null;
        }
        group3.setVisibility(0);
        cgb cgbVar = new cgb(X6(), 2, this);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        if (iff.Q(contextRequireContext)) {
            RtlTagFlowLayout rtlTagFlowLayout = this.y;
            if (rtlTagFlowLayout == null) {
                Intrinsics.h("flowSearch");
                throw null;
            }
            rtlTagFlowLayout.setGravity(1);
        }
        RtlTagFlowLayout rtlTagFlowLayout2 = this.y;
        if (rtlTagFlowLayout2 == null) {
            Intrinsics.h("flowSearch");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = rtlTagFlowLayout2.getLayoutParams();
        layoutParams.height = -2;
        rtlTagFlowLayout2.setLayoutParams(layoutParams);
        RtlTagFlowLayout rtlTagFlowLayout3 = this.y;
        if (rtlTagFlowLayout3 == null) {
            Intrinsics.h("flowSearch");
            throw null;
        }
        rtlTagFlowLayout3.setAdapter(cgbVar);
        RtlTagFlowLayout rtlTagFlowLayout4 = this.y;
        if (rtlTagFlowLayout4 == null) {
            Intrinsics.h("flowSearch");
            throw null;
        }
        rtlTagFlowLayout4.setOnTagClickListener(new rkc(this, 22));
        RtlTagFlowLayout rtlTagFlowLayout5 = this.y;
        if (rtlTagFlowLayout5 == null) {
            Intrinsics.h("flowSearch");
            throw null;
        }
        rtlTagFlowLayout5.post(new sfc(this, 28));
    }

    public final void c7() {
        AppCompatImageView appCompatImageView = this.t;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(this.N ? R.mipmap.ic_movie_favorite_button_filled : R.mipmap.ic_movie_favorite_button_outline);
        } else {
            Intrinsics.h("ivFavorite");
            throw null;
        }
    }

    public final void d7(final int i) {
        if (this.L) {
            return;
        }
        ta7 ta7Var = this.j;
        if (((Number) ta7Var.getValue()).longValue() <= 0) {
            return;
        }
        this.L = true;
        this.J = W6().d;
        final PartyModePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            long jLongValue = ((Number) ta7Var.getValue()).longValue();
            com.wooya.mobile.room.model.a aVar = mvpPresenter.a;
            HttpRequestCallBack<List<? extends MovieFavoriteBean>> httpRequestCallBack = new HttpRequestCallBack<List<? extends MovieFavoriteBean>>() { // from class: com.wooya.mobile.room.partymode.presenter.PartyModePresenter$getMovieFavoriteList$1
                public final void onFailure(int i2, String str) {
                    PartyModePresenter partyModePresenter = mvpPresenter;
                    n66 n66Var = (n66) partyModePresenter.getMvpView();
                    if (n66Var != null) {
                        n66Var.toast(str);
                    }
                    n66 n66Var2 = (n66) partyModePresenter.getMvpView();
                    if (n66Var2 != null) {
                        n66Var2.n6(i, null);
                    }
                }

                public final void onSuccess(String str, Object obj) {
                    EmptyList emptyList = (List) obj;
                    n66 n66Var = (n66) mvpPresenter.getMvpView();
                    if (n66Var != null) {
                        if (emptyList == null) {
                            emptyList = EmptyList.INSTANCE;
                        }
                        n66Var.n6(i, emptyList);
                    }
                }
            };
            Map defaultParams = aVar.getDefaultParams();
            defaultParams.put("page", gs7.j(jLongValue, defaultParams, "roomUid", i));
            defaultParams.put("pageSize", String.valueOf(20));
            aVar.getRequest(UriProvider.roomMovieFavoriteList(), defaultParams, httpRequestCallBack);
        }
    }

    public final void e7() {
        AppCompatEditText appCompatEditText = this.n;
        if (appCompatEditText == null) {
            Intrinsics.h("searchEdit");
            throw null;
        }
        String strM = gs7.m(appCompatEditText);
        if (strM.length() == 0) {
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Search_Click_Search_1770);
        Context context = getContext();
        InputMethodManager inputMethodManager = context != null ? (InputMethodManager) context.getSystemService(InputMethodManager.class) : null;
        if (inputMethodManager != null) {
            AppCompatEditText appCompatEditText2 = this.n;
            if (appCompatEditText2 == null) {
                Intrinsics.h("searchEdit");
                throw null;
            }
            inputMethodManager.hideSoftInputFromWindow(appCompatEditText2.getWindowToken(), 0);
        }
        AppCompatEditText appCompatEditText3 = this.n;
        if (appCompatEditText3 == null) {
            Intrinsics.h("searchEdit");
            throw null;
        }
        String strValueOf = String.valueOf(appCompatEditText3.getText());
        int length = strValueOf.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = strValueOf.charAt(!z ? i : length) <= ' ';
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String string = strValueOf.subSequence(i, length + 1).toString();
        if (!TextUtils.isEmpty(string)) {
            String[] strArrKey_names = Y6().key_names();
            if (strArrKey_names.length > 9) {
                Y6().remove(strArrKey_names[0]);
            }
            Y6().set(string, UiStateKt.toastDefault);
            ml2.F(SpEvent.search_youtube_history, Y6().toString());
            b7();
        }
        showLoading(0, 0);
        this.m = strM;
        if (!TextUtils.isEmpty(strM)) {
            Group group = this.o;
            if (group == null) {
                Intrinsics.h("groupSearchHistory");
                throw null;
            }
            CommonViewExtKt.visible(group, false);
        }
        DynamicWebview dynamicWebview = this.q;
        if (dynamicWebview == null) {
            Intrinsics.h("webview");
            throw null;
        }
        CommonViewExtKt.visible(dynamicWebview, true);
        DynamicWebview dynamicWebview2 = this.q;
        if (dynamicWebview2 == null) {
            Intrinsics.h("webview");
            throw null;
        }
        WebView webview = dynamicWebview2.getWebview();
        if (webview != null) {
            webview.loadUrl("https://www.youtube.com/results?search_query=" + this.m);
        }
    }

    public final void f7() {
        Context context = getContext();
        InputMethodManager inputMethodManager = context != null ? (InputMethodManager) context.getSystemService(InputMethodManager.class) : null;
        if (inputMethodManager != null) {
            AppCompatEditText appCompatEditText = this.n;
            if (appCompatEditText == null) {
                Intrinsics.h("searchEdit");
                throw null;
            }
            inputMethodManager.hideSoftInputFromWindow(appCompatEditText.getWindowToken(), 0);
        }
        AppCompatEditText appCompatEditText2 = this.n;
        if (appCompatEditText2 == null) {
            Intrinsics.h("searchEdit");
            throw null;
        }
        appCompatEditText2.clearFocus();
        try {
            dismiss();
        } catch (Exception unused) {
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return R.layout.dialog_youtube_video_search_web;
    }

    @Override // defpackage.n66
    public final void n6(int i, List list) {
        this.L = false;
        if (getView() == null) {
            return;
        }
        if (this.I || this.J != W6().d) {
            this.I = false;
            d7(1);
            return;
        }
        if (list == null) {
            return;
        }
        this.G = i;
        this.M = list.size() < 20;
        MovieFavoriteAdapter movieFavoriteAdapter = this.z;
        if (i == 1) {
            if (movieFavoriteAdapter == null) {
                Intrinsics.h("favoriteAdapter");
                throw null;
            }
            movieFavoriteAdapter.setNewData(new ArrayList(list));
        } else {
            if (movieFavoriteAdapter == null) {
                Intrinsics.h("favoriteAdapter");
                throw null;
            }
            movieFavoriteAdapter.addData(list);
        }
        View view = this.w;
        if (view == null) {
            Intrinsics.h("favoriteEmpty");
            throw null;
        }
        MovieFavoriteAdapter movieFavoriteAdapter2 = this.z;
        if (movieFavoriteAdapter2 == null) {
            Intrinsics.h("favoriteAdapter");
            throw null;
        }
        view.setVisibility(movieFavoriteAdapter2.getData().isEmpty() ? 0 : 8);
        View view2 = this.x;
        if (view2 == null) {
            Intrinsics.h("favoriteEmpty2");
            throw null;
        }
        MovieFavoriteAdapter movieFavoriteAdapter3 = this.z;
        if (movieFavoriteAdapter3 != null) {
            view2.setVisibility(movieFavoriteAdapter3.getData().isEmpty() ? 0 : 8);
        } else {
            Intrinsics.h("favoriteAdapter");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        getChildFragmentManager().g0("VideoDetailWebFragment_RESULT", this, new w7e(this, 1));
        getChildFragmentManager().g0("MovieFavoriteRankDialog_RESULT", this, new w7e(this, 2));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onDestroyView() {
        AppCompatEditText appCompatEditText = this.n;
        if (appCompatEditText == null) {
            Intrinsics.h("searchEdit");
            throw null;
        }
        appCompatEditText.clearFocus();
        Context context = getContext();
        InputMethodManager inputMethodManager = context != null ? (InputMethodManager) context.getSystemService(InputMethodManager.class) : null;
        if (inputMethodManager != null) {
            AppCompatEditText appCompatEditText2 = this.n;
            if (appCompatEditText2 == null) {
                Intrinsics.h("searchEdit");
                throw null;
            }
            inputMethodManager.hideSoftInputFromWindow(appCompatEditText2.getWindowToken(), 0);
        }
        if (this.B && !this.C) {
            getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("VideoSearchWebDialog_RESULT_TYPE", "VideoSearchWebDialog_RESULT_TYPE_REFRESH")}), "VideoSearchWebDialog_RESULT");
        }
        super.onDestroyView();
    }

    public final void onStart() {
        super.onStart();
        if (hx.E(this)) {
            Dialog dialog = getDialog();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            fragmentActivityRequireActivity.getClass();
            hx.c(dialog, fragmentActivityRequireActivity);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        int i = 0;
        if (hx.E(this)) {
            view.findViewById(R.id.vHide).setVisibility(8);
            View viewFindViewById = view.findViewById(R.id.movie_search_panel);
            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
            viewFindViewById.setBackgroundColor(-1);
            Dialog dialog = getDialog();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            fragmentActivityRequireActivity.getClass();
            hx.c(dialog, fragmentActivityRequireActivity);
        }
        uhf.g(requireActivity().getOnBackPressedDispatcher(), getViewLifecycleOwner(), new n3e(this, 4));
        view.setOnApplyWindowInsetsListener(new p92(this, new Rect(), view));
        view.findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: p7e
            public final void onClick(View view2) {
                VideoSearchWebDialog videoSearchWebDialog = this.a;
                DynamicWebview dynamicWebview = videoSearchWebDialog.q;
                if (dynamicWebview == null) {
                    Intrinsics.h("webview");
                    throw null;
                }
                WebView webview = dynamicWebview.getWebview();
                if (webview == null || !webview.canGoBack()) {
                    videoSearchWebDialog.f7();
                    return;
                }
                DynamicWebview dynamicWebview2 = videoSearchWebDialog.q;
                if (dynamicWebview2 == null) {
                    Intrinsics.h("webview");
                    throw null;
                }
                WebView webview2 = dynamicWebview2.getWebview();
                if (webview2 != null) {
                    webview2.goBack();
                }
            }
        });
        view.findViewById(R.id.iv_search_clear_history).setOnClickListener(new View.OnClickListener() { // from class: q7e
            public final void onClick(View view2) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Search_Click_Search_Delete_History_1770);
                ml2.F(SpEvent.search_youtube_history, UiStateKt.toastDefault);
                VideoSearchWebDialog videoSearchWebDialog = this.a;
                videoSearchWebDialog.Y6().clear();
                videoSearchWebDialog.b7();
            }
        });
        view.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: r7e
            public final void onClick(View view2) {
                this.a.e7();
            }
        });
        AppCompatEditText appCompatEditTextFindViewById = view.findViewById(R.id.search_edit);
        appCompatEditTextFindViewById.getClass();
        this.n = appCompatEditTextFindViewById;
        if (hx.E(this)) {
            AppCompatEditText appCompatEditText = this.n;
            if (appCompatEditText == null) {
                Intrinsics.h("searchEdit");
                throw null;
            }
            appCompatEditText.setImeOptions(33554435);
        }
        Group groupFindViewById = view.findViewById(R.id.group_owner_controls);
        groupFindViewById.getClass();
        this.p = groupFindViewById;
        DynamicWebview dynamicWebviewFindViewById = view.findViewById(R.id.flWebView);
        dynamicWebviewFindViewById.getClass();
        this.q = dynamicWebviewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.ivPlay);
        viewFindViewById2.getClass();
        this.r = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.ivPlayBg);
        viewFindViewById3.getClass();
        this.s = viewFindViewById3;
        AppCompatImageView appCompatImageViewFindViewById = view.findViewById(R.id.ivFavorite);
        appCompatImageViewFindViewById.getClass();
        this.t = appCompatImageViewFindViewById;
        AppCompatImageView appCompatImageViewFindViewById2 = view.findViewById(R.id.iv_history_toggle);
        appCompatImageViewFindViewById2.getClass();
        this.u = appCompatImageViewFindViewById2;
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rv_collection);
        recyclerViewFindViewById.getClass();
        this.v = recyclerViewFindViewById;
        View viewFindViewById4 = view.findViewById(R.id.tv_collection_empty);
        viewFindViewById4.getClass();
        this.w = viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.iv_collection_empty);
        viewFindViewById5.getClass();
        this.x = viewFindViewById5;
        TextView textViewFindViewById = view.findViewById(R.id.tv_collection_title);
        if (!AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
            textViewFindViewById.setText(getString(R.string.movie_collection_list2));
        }
        view.findViewById(R.id.vHide).setOnClickListener(new View.OnClickListener() { // from class: s7e
            public final void onClick(View view2) {
                VideoSearchWebDialog videoSearchWebDialog = this.a;
                if (!videoSearchWebDialog.D) {
                    videoSearchWebDialog.f7();
                    return;
                }
                Context context = videoSearchWebDialog.getContext();
                InputMethodManager inputMethodManager = context != null ? (InputMethodManager) context.getSystemService(InputMethodManager.class) : null;
                if (inputMethodManager != null) {
                    AppCompatEditText appCompatEditText2 = videoSearchWebDialog.n;
                    if (appCompatEditText2 == null) {
                        Intrinsics.h("searchEdit");
                        throw null;
                    }
                    inputMethodManager.hideSoftInputFromWindow(appCompatEditText2.getWindowToken(), 0);
                }
                AppCompatEditText appCompatEditText3 = videoSearchWebDialog.n;
                if (appCompatEditText3 != null) {
                    appCompatEditText3.clearFocus();
                } else {
                    Intrinsics.h("searchEdit");
                    throw null;
                }
            }
        });
        AppCompatEditText appCompatEditText2 = this.n;
        if (appCompatEditText2 == null) {
            Intrinsics.h("searchEdit");
            throw null;
        }
        appCompatEditText2.setOnEditorActionListener(new iy1(this, 13));
        Group groupFindViewById2 = view.findViewById(R.id.group_search_history);
        groupFindViewById2.getClass();
        this.o = groupFindViewById2;
        RtlTagFlowLayout rtlTagFlowLayoutFindViewById = view.findViewById(R.id.flow_search);
        rtlTagFlowLayoutFindViewById.getClass();
        this.y = rtlTagFlowLayoutFindViewById;
        Group group = this.p;
        if (group == null) {
            Intrinsics.h("groupOwnerControls");
            throw null;
        }
        group.setVisibility(V6() ? 0 : 8);
        AppCompatImageView appCompatImageView = this.u;
        if (appCompatImageView == null) {
            Intrinsics.h("historyToggle");
            throw null;
        }
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: t7e
            public final void onClick(View view2) {
                VideoSearchWebDialog videoSearchWebDialog = this.a;
                videoSearchWebDialog.E = !videoSearchWebDialog.E;
                videoSearchWebDialog.U6();
            }
        });
        this.z = new MovieFavoriteAdapter(V6() ? new AnonymousClass11(this) : null, new AnonymousClass10(this));
        RecyclerView recyclerView = this.v;
        if (recyclerView == null) {
            Intrinsics.h("favoriteList");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView2 = this.v;
        if (recyclerView2 == null) {
            Intrinsics.h("favoriteList");
            throw null;
        }
        MovieFavoriteAdapter movieFavoriteAdapter = this.z;
        if (movieFavoriteAdapter == null) {
            Intrinsics.h("favoriteAdapter");
            throw null;
        }
        recyclerView2.setAdapter(movieFavoriteAdapter);
        RecyclerView recyclerView3 = this.v;
        if (recyclerView3 == null) {
            Intrinsics.h("favoriteList");
            throw null;
        }
        recyclerView3.setItemAnimator((RecyclerView.ItemAnimator) null);
        RecyclerView recyclerView4 = this.v;
        if (recyclerView4 == null) {
            Intrinsics.h("favoriteList");
            throw null;
        }
        recyclerView4.addOnScrollListener(new z7e(this));
        view.findViewById(R.id.iv_collection_rank).setOnClickListener(new View.OnClickListener() { // from class: u7e
            public final void onClick(View view2) {
                VideoSearchWebDialog videoSearchWebDialog = this.a;
                boolean zE = hx.E(videoSearchWebDialog);
                MovieFavoriteRankDialog movieFavoriteRankDialog = new MovieFavoriteRankDialog();
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("movie_fullscreen", zE);
                movieFavoriteRankDialog.setArguments(bundle2);
                movieFavoriteRankDialog.show(videoSearchWebDialog.getChildFragmentManager(), "MovieFavoriteRankDialog");
            }
        });
        AppCompatImageView appCompatImageView2 = this.t;
        if (appCompatImageView2 == null) {
            Intrinsics.h("ivFavorite");
            throw null;
        }
        appCompatImageView2.setOnClickListener(new View.OnClickListener() { // from class: v7e
            public final void onClick(View view2) {
                VideoSearchWebDialog videoSearchWebDialog = this.a;
                String str = videoSearchWebDialog.A;
                HashMap map = videoSearchWebDialog.O;
                if (str == null || map.containsKey(str)) {
                    return;
                }
                map.put(str, Boolean.valueOf(videoSearchWebDialog.N));
                AppCompatImageView appCompatImageView3 = videoSearchWebDialog.t;
                if (appCompatImageView3 == null) {
                    Intrinsics.h("ivFavorite");
                    throw null;
                }
                appCompatImageView3.setEnabled(false);
                PartyModePresenter mvpPresenter = videoSearchWebDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    mvpPresenter.c(str, !videoSearchWebDialog.N);
                }
            }
        });
        View view2 = this.r;
        if (view2 == null) {
            Intrinsics.h("ivPlay");
            throw null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: x7e
            public final void onClick(View view3) {
                VideoSearchWebDialog videoSearchWebDialog = this.a;
                if (TextUtils.isEmpty(videoSearchWebDialog.A)) {
                    return;
                }
                if (AvRoomAudioVideoData.INSTANCE.getPlayingVideo() == null) {
                    jm3 dialogManager = videoSearchWebDialog.getDialogManager();
                    if (dialogManager != null) {
                        dialogManager.p();
                    }
                    PartyModePresenter mvpPresenter = videoSearchWebDialog.getMvpPresenter();
                    if (mvpPresenter != null) {
                        mvpPresenter.d(((Number) videoSearchWebDialog.i.getValue()).longValue(), videoSearchWebDialog.A);
                        return;
                    }
                    return;
                }
                final jm3 dialogManager2 = videoSearchWebDialog.getDialogManager();
                if (dialogManager2 != null) {
                    String string = videoSearchWebDialog.getString(R.string.room_video_switch_video);
                    final w7e w7eVar = new w7e(videoSearchWebDialog, 0);
                    if (!dialogManager2.a()) {
                        wt6.F("DialogManager", "showOkCancelDialog ActivityInvalid....", new long[]{900, 723});
                        return;
                    }
                    dialogManager2.d();
                    ul ulVarCreate = dialogManager2.c.create();
                    dialogManager2.a = ulVarCreate;
                    ulVarCreate.setCancelable(true);
                    dialogManager2.a.setCanceledOnTouchOutside(true);
                    try {
                        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                        layoutParams.copyFrom(dialogManager2.a.getWindow().getAttributes());
                        layoutParams.width = -1;
                        layoutParams.height = -2;
                        layoutParams.dimAmount = 0.5f;
                        uwa.a(dialogManager2.a);
                        dialogManager2.a.show();
                        dialogManager2.a.getWindow().setAttributes(layoutParams);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    Window window = dialogManager2.a.getWindow();
                    window.addFlags(2);
                    jm3.f(window, R.layout.layout_ok_cancel_dialog);
                    AppCompatTextView appCompatTextViewFindViewById = window.findViewById(R.id.tv_title);
                    appCompatTextViewFindViewById.setVisibility(StringUtils.isNotEmpty((CharSequence) null) ? 0 : 8);
                    appCompatTextViewFindViewById.setText((CharSequence) null);
                    window.findViewById(R.id.ivBg).setImageResource(R.mipmap.ic_dialog_bg_switch_movie);
                    AppCompatTextView appCompatTextViewFindViewById2 = window.findViewById(R.id.message);
                    appCompatTextViewFindViewById2.setText(string);
                    if (TextUtils.isEmpty((CharSequence) null)) {
                        appCompatTextViewFindViewById2.setTextColor(dialogManager2.b.getColor(R.color.color_333333));
                        appCompatTextViewFindViewById2.setTextSize(2, 16.0f);
                    }
                    AppCompatTextView appCompatTextViewFindViewById3 = window.findViewById(R.id.tvMiniTip);
                    if (TextUtils.isEmpty((CharSequence) null)) {
                        appCompatTextViewFindViewById3.setVisibility(8);
                    } else {
                        appCompatTextViewFindViewById3.setVisibility(0);
                        appCompatTextViewFindViewById3.setText((CharSequence) null);
                    }
                    DrawableTextView drawableTextViewFindViewById = window.findViewById(R.id.btn_ok);
                    BasicConfig basicConfig = BasicConfig.INSTANCE;
                    drawableTextViewFindViewById.setText(basicConfig.getStringFromId(R.string.ensure));
                    drawableTextViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: em3
                        public final void onClick(View view4) {
                            dialogManager2.c();
                            w7eVar.onOk();
                        }
                    });
                    DrawableTextView drawableTextViewFindViewById2 = window.findViewById(R.id.btn_cancel);
                    drawableTextViewFindViewById2.setText(basicConfig.getStringFromId(R.string.cancel));
                    drawableTextViewFindViewById2.setOnClickListener(new View.OnClickListener(dialogManager2, w7eVar) { // from class: fm3
                        public final /* synthetic */ jm3 a;

                        public final void onClick(View view4) {
                            this.a.c();
                        }
                    });
                }
            }
        });
        b7();
        this.L = false;
        this.I = false;
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = W6().d;
        W6().b.e(getViewLifecycleOwner(), new a8e(i, new muc(22, longRef, this)));
        d7(1);
        DynamicWebview dynamicWebview = this.q;
        if (dynamicWebview == null) {
            Intrinsics.h("webview");
            throw null;
        }
        WebView webview = dynamicWebview.getWebview();
        if (webview != null) {
            webview.getSettings().setCacheMode(-1);
            webview.getSettings().setDomStorageEnabled(true);
            webview.getSettings().setDatabaseEnabled(true);
            webview.getSettings().setJavaScriptEnabled(true);
            webview.getSettings().setUseWideViewPort(true);
            webview.getSettings().setTextZoom(100);
            webview.setWebChromeClient(new y7e());
            webview.setWebViewClient(new m32(this, 3));
            webview.getSettings().setUserAgentString(webview.getSettings().getUserAgentString() + "yumengAppAndroid");
        }
    }

    @Override // defpackage.n66
    public final void w5(String str) {
        str.getClass();
        this.O.remove(str);
        if (getView() == null) {
            return;
        }
        MovieFavoriteAdapter movieFavoriteAdapter = this.z;
        if (movieFavoriteAdapter == null) {
            Intrinsics.h("favoriteAdapter");
            throw null;
        }
        movieFavoriteAdapter.e(str, false);
        if (Intrinsics.b(this.A, str)) {
            AppCompatImageView appCompatImageView = this.t;
            if (appCompatImageView != null) {
                appCompatImageView.setEnabled(true);
            } else {
                Intrinsics.h("ivFavorite");
                throw null;
            }
        }
    }

    @Override // defpackage.n66
    public final void y2(String str) {
        str.getClass();
        if (getView() == null || !Intrinsics.b(this.A, str)) {
            return;
        }
        AppCompatImageView appCompatImageView = this.t;
        if (appCompatImageView != null) {
            appCompatImageView.setEnabled(!this.O.containsKey(str));
        } else {
            Intrinsics.h("ivFavorite");
            throw null;
        }
    }

        final /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements Function1<MovieFavoriteBean, Unit> {
        public AnonymousClass11(Object obj) {
            super(1, obj, VideoSearchWebDialog.class, "openFavoriteVideo", "openFavoriteVideo(Lcom/tongdaxing/xchat_core/youtube/MovieFavoriteBean;)V", 0);
        }

        public final void invoke(MovieFavoriteBean movieFavoriteBean) {
            movieFavoriteBean.getClass();
            VideoSearchWebDialog videoSearchWebDialog = (VideoSearchWebDialog) ((CallableReference) this).receiver;
            videoSearchWebDialog.getClass();
            String videoId = movieFavoriteBean.getVideoId();
            if (videoId == null) {
                return;
            }
            videoSearchWebDialog.a7(videoId, movieFavoriteBean.getLink());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((MovieFavoriteBean) obj);
            return Unit.a;
        }
    }

        final /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements Function2<MovieFavoriteBean, Integer, Unit> {
        public AnonymousClass10(Object obj) {
            super(2, obj, VideoSearchWebDialog.class, "toggleFavoriteFromList", "toggleFavoriteFromList(Lcom/tongdaxing/xchat_core/youtube/MovieFavoriteBean;I)V", 0);
        }

        public final void invoke(MovieFavoriteBean movieFavoriteBean, int i) {
            movieFavoriteBean.getClass();
            VideoSearchWebDialog videoSearchWebDialog = (VideoSearchWebDialog) ((CallableReference) this).receiver;
            HashMap map = videoSearchWebDialog.O;
            String videoId = movieFavoriteBean.getVideoId();
            if (videoId == null || map.containsKey(videoId)) {
                return;
            }
            map.put(videoId, Boolean.valueOf(movieFavoriteBean.getLiked()));
            MovieFavoriteAdapter movieFavoriteAdapter = videoSearchWebDialog.z;
            if (movieFavoriteAdapter == null) {
                Intrinsics.h("favoriteAdapter");
                throw null;
            }
            movieFavoriteAdapter.e(videoId, true);
            PartyModePresenter mvpPresenter = videoSearchWebDialog.getMvpPresenter();
            if (mvpPresenter != null) {
                mvpPresenter.c(videoId, !movieFavoriteBean.getLiked());
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((MovieFavoriteBean) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }
}
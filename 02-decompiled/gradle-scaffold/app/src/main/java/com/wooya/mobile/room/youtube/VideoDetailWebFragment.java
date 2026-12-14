package com.wooya.mobile.room.youtube;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.FragmentActivity;
import com.tongdaxing.xchat_core.youtube.YoutubeVideoDetailBean;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView;
import com.wooya.mobile.room.partymode.presenter.PartyModePresenter;
import com.wooya.mobile.room.youtube.VideoDetailWebFragment;
import com.wooya.mobile.ui.widget.view.DynamicWebview;
import defpackage.a8e;
import defpackage.fo8;
import defpackage.lh5;
import defpackage.n66;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@ev2(PartyModePresenter.class)
public final class VideoDetailWebFragment extends BaseMvpFragment<n66, PartyModePresenter> implements n66 {
    public lh5 a;
    public final ta7 b;
    public final ta7 c;
    public final ta7 d;
    public final ta7 e;
    public long f;
    public boolean g;
    public boolean h = true;

    public VideoDetailWebFragment() {
        final int i = 0;
        this.b = a.b(new Function0(this) { // from class: k3e
            public final /* synthetic */ VideoDetailWebFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                VideoDetailWebFragment videoDetailWebFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = videoDetailWebFragment.getArguments();
                        if (arguments != null) {
                            return (YoutubeVideoDetailBean) arguments.getParcelable("detail");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = videoDetailWebFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    case 2:
                        Bundle arguments3 = videoDetailWebFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("id");
                        }
                        return null;
                    default:
                        FragmentActivity fragmentActivityRequireActivity = videoDetailWebFragment.requireActivity();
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
        final int i2 = 1;
        this.c = a.b(new Function0(this) { // from class: k3e
            public final /* synthetic */ VideoDetailWebFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                VideoDetailWebFragment videoDetailWebFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = videoDetailWebFragment.getArguments();
                        if (arguments != null) {
                            return (YoutubeVideoDetailBean) arguments.getParcelable("detail");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = videoDetailWebFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    case 2:
                        Bundle arguments3 = videoDetailWebFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("id");
                        }
                        return null;
                    default:
                        FragmentActivity fragmentActivityRequireActivity = videoDetailWebFragment.requireActivity();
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
        final int i3 = 2;
        this.d = a.b(new Function0(this) { // from class: k3e
            public final /* synthetic */ VideoDetailWebFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                VideoDetailWebFragment videoDetailWebFragment = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = videoDetailWebFragment.getArguments();
                        if (arguments != null) {
                            return (YoutubeVideoDetailBean) arguments.getParcelable("detail");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = videoDetailWebFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    case 2:
                        Bundle arguments3 = videoDetailWebFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("id");
                        }
                        return null;
                    default:
                        FragmentActivity fragmentActivityRequireActivity = videoDetailWebFragment.requireActivity();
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
        final int i4 = 3;
        this.e = a.b(new Function0(this) { // from class: k3e
            public final /* synthetic */ VideoDetailWebFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                VideoDetailWebFragment videoDetailWebFragment = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = videoDetailWebFragment.getArguments();
                        if (arguments != null) {
                            return (YoutubeVideoDetailBean) arguments.getParcelable("detail");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = videoDetailWebFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    case 2:
                        Bundle arguments3 = videoDetailWebFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("id");
                        }
                        return null;
                    default:
                        FragmentActivity fragmentActivityRequireActivity = videoDetailWebFragment.requireActivity();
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
    }

    public static final void T6(VideoDetailWebFragment videoDetailWebFragment) {
        jm3 jm3Var = ((BaseMvpFragment) videoDetailWebFragment).mDialogManager;
        if (jm3Var != null) {
            jm3Var.p();
        }
        PartyModePresenter mvpPresenter = videoDetailWebFragment.getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.e(((Number) videoDetailWebFragment.c.getValue()).longValue(), videoDetailWebFragment.S6(), (YoutubeVideoDetailBean) videoDetailWebFragment.b.getValue());
        }
    }

    @Override // defpackage.n66
    public final void G4(String str, boolean z) {
        str.getClass();
        R6().a(str, z);
        if (getView() == null || !Intrinsics.b(S6(), str)) {
            return;
        }
        this.h = false;
        lh5 lh5Var = this.a;
        if (lh5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lh5Var.b.setEnabled(true);
        this.g = z;
        U6();
    }

    public final fo8 R6() {
        return (fo8) this.e.getValue();
    }

    public final String S6() {
        return (String) this.d.getValue();
    }

    @Override // defpackage.n66
    public final void U0(String str, boolean z) {
        str.getClass();
        if (getView() == null || !Intrinsics.b(S6(), str)) {
            return;
        }
        this.h = false;
        lh5 lh5Var = this.a;
        if (lh5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lh5Var.b.setEnabled(true);
        this.g = R6().b(this.f, str, z);
        U6();
    }

    public final void U6() {
        lh5 lh5Var = this.a;
        if (lh5Var != null) {
            lh5Var.b.setImageResource(this.g ? R.mipmap.ic_movie_favorite_button_filled : R.mipmap.ic_movie_favorite_button_outline);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.n66
    public final void W1(long j, String str) {
        lh5 lh5Var = this.a;
        if (lh5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lh5Var.e.a();
        Bundle bundle = new Bundle();
        bundle.putString("VideoDetailWebFragment_RESULT_TYPE", "VideoDetailWebFragment_RESULT_USE");
        bundle.putLong("VideoDetailWebFragment_RESULT_ID", j);
        getParentFragmentManager().f0(bundle, "VideoDetailWebFragment_RESULT");
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = lh5.f;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        lh5 lh5Var = (lh5) hbe.inflateInternal(layoutInflater, R.layout.fragment_youtube_detail_web, viewGroup, false, (Object) null);
        lh5Var.getClass();
        this.a = lh5Var;
        if (hx.E(this)) {
            View root = lh5Var.getRoot();
            ViewGroup.LayoutParams layoutParams = lh5Var.getRoot().getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            }
            layoutParams.height = -1;
            root.setLayoutParams(layoutParams);
            lh5Var.getRoot().setBackgroundColor(-1);
        }
        return lh5Var.getRoot();
    }

    public final Animation onCreateAnimation(int i, boolean z, int i2) {
        if (hx.E(this)) {
            return AnimationUtils.loadAnimation(requireContext(), z ? R.anim.anim_end_in : R.anim.anim_end_out);
        }
        return super/*androidx.fragment.app.Fragment*/.onCreateAnimation(i, z, i2);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        PartyModePresenter mvpPresenter;
        YoutubeVideoDetailBean.YoutubeVideoDetailSnippetBean snippet;
        view.getClass();
        super.onViewCreated(view, bundle);
        zg7 lifecycle = getLifecycle();
        lh5 lh5Var = this.a;
        if (lh5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        DynamicWebview dynamicWebview = lh5Var.e;
        dynamicWebview.getClass();
        lifecycle.a(dynamicWebview);
        lh5 lh5Var2 = this.a;
        if (lh5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        MarqueeAutoTextView marqueeAutoTextView = lh5Var2.d;
        YoutubeVideoDetailBean youtubeVideoDetailBean = (YoutubeVideoDetailBean) this.b.getValue();
        marqueeAutoTextView.setText((youtubeVideoDetailBean == null || (snippet = youtubeVideoDetailBean.getSnippet()) == null) ? null : snippet.getTitle());
        lh5 lh5Var3 = this.a;
        if (lh5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lh5Var3.a.setOnClickListener(new View.OnClickListener() { // from class: h3e
            public final void onClick(View view2) {
                this.a.getParentFragmentManager().f0(z6d.c("VideoDetailWebFragment_RESULT_TYPE", "VideoDetailWebFragment_RESULT_BACK"), "VideoDetailWebFragment_RESULT");
            }
        });
        lh5 lh5Var4 = this.a;
        if (lh5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lh5Var4.c.setOnClickListener(new View.OnClickListener() { // from class: i3e
            public final void onClick(View view2) {
                VideoDetailWebFragment.T6(this.a);
            }
        });
        lh5 lh5Var5 = this.a;
        if (lh5Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lh5Var5.b.setOnClickListener(new View.OnClickListener() { // from class: j3e
            public final void onClick(View view2) {
                VideoDetailWebFragment videoDetailWebFragment = this.a;
                String strS6 = videoDetailWebFragment.S6();
                if (strS6 == null || videoDetailWebFragment.h) {
                    return;
                }
                videoDetailWebFragment.h = true;
                lh5 lh5Var6 = videoDetailWebFragment.a;
                if (lh5Var6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                lh5Var6.b.setEnabled(false);
                PartyModePresenter mvpPresenter2 = videoDetailWebFragment.getMvpPresenter();
                if (mvpPresenter2 != null) {
                    mvpPresenter2.c(strS6, !videoDetailWebFragment.g);
                }
            }
        });
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = R6().d;
        R6().b.e(getViewLifecycleOwner(), new a8e(1, new muc(21, longRef, this)));
        this.h = true;
        this.f = R6().d;
        lh5 lh5Var6 = this.a;
        if (lh5Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lh5Var6.b.setEnabled(false);
        String strS6 = S6();
        if (strS6 != null && (mvpPresenter = getMvpPresenter()) != null) {
            mvpPresenter.a(strS6);
        }
        lh5 lh5Var7 = this.a;
        if (lh5Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        WebView webview = lh5Var7.e.getWebview();
        if (webview != null) {
            webview.getSettings().setCacheMode(-1);
            webview.getSettings().setDomStorageEnabled(true);
            webview.getSettings().setDatabaseEnabled(true);
            webview.getSettings().setJavaScriptEnabled(true);
            webview.getSettings().setUseWideViewPort(true);
            webview.getSettings().setTextZoom(100);
            webview.setWebChromeClient(new WebChromeClient());
            webview.setWebViewClient(new m32(this, 2));
            webview.getSettings().setUserAgentString(webview.getSettings().getUserAgentString() + "yumengAppAndroid");
        }
        lh5 lh5Var8 = this.a;
        if (lh5Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        WebView webview2 = lh5Var8.e.getWebview();
        if (webview2 != null) {
            webview2.loadUrl("https://www.youtube.com/watch?v=" + S6());
        }
    }

    @Override // defpackage.n66
    public final void w5(String str) {
        str.getClass();
        if (getView() == null || !Intrinsics.b(S6(), str)) {
            return;
        }
        this.h = false;
        lh5 lh5Var = this.a;
        if (lh5Var != null) {
            lh5Var.b.setEnabled(true);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.n66
    public final void y2(String str) {
        str.getClass();
        if (getView() == null || !Intrinsics.b(S6(), str)) {
            return;
        }
        this.h = false;
        lh5 lh5Var = this.a;
        if (lh5Var != null) {
            lh5Var.b.setEnabled(true);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}
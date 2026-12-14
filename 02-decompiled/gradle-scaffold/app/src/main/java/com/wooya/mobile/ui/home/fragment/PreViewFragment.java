package com.wooya.mobile.ui.home.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.home.ThemeConfigBean;
import com.wooya.mobile.ui.home.fragment.discover.DiscoverMainFragment;
import com.wooya.mobile.ui.home.fragment.live.LivePagerFragment;
import com.wooya.mobile.ui.me.center.fragment.MineCenterFragment;
import com.wooya.mobile.ui.message.fragment.MessageListFragment;
import defpackage.jua;
import kotlin.Metadata;

public final class PreViewFragment extends Fragment {
    public boolean a;
    public wd5 b;

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = wd5.b;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        wd5 wd5VarInflateInternal = hbe.inflateInternal(layoutInflater, R.layout.fragment_preview, viewGroup, false, (Object) null);
        this.b = wd5VarInflateInternal;
        return wd5VarInflateInternal.getRoot();
    }

    public final void onResume() {
        ThemeConfigBean parcelable;
        FrameLayout frameLayout;
        super.onResume();
        if (this.a) {
            return;
        }
        this.a = true;
        wd5 wd5Var = this.b;
        if (wd5Var != null && (frameLayout = wd5Var.a) != null) {
            frameLayout.setOnClickListener(new jua());
        }
        LivePagerFragment livePagerFragmentE = getChildFragmentManager().E("PreViewFragment");
        if (livePagerFragmentE == null) {
            Bundle arguments = getArguments();
            int i = arguments != null ? arguments.getInt("position") : 0;
            if (i == 0) {
                Bundle arguments2 = getArguments();
                parcelable = arguments2 != null ? arguments2.getParcelable("theme") : null;
                livePagerFragmentE = new LivePagerFragment();
                Bundle bundle = new Bundle();
                bundle.putParcelable("preTheme", parcelable);
                bundle.putBoolean("preview", true);
                livePagerFragmentE.setArguments(bundle);
            } else if (i == 1) {
                Bundle arguments3 = getArguments();
                parcelable = arguments3 != null ? arguments3.getParcelable("theme") : null;
                livePagerFragmentE = new DiscoverMainFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("preTheme", parcelable);
                bundle2.putBoolean("preview", true);
                livePagerFragmentE.setArguments(bundle2);
            } else if (i != 2) {
                Bundle arguments4 = getArguments();
                parcelable = arguments4 != null ? arguments4.getParcelable("theme") : null;
                livePagerFragmentE = new MineCenterFragment();
                Bundle bundle3 = new Bundle();
                bundle3.putParcelable("preTheme", parcelable);
                bundle3.putBoolean("preview", true);
                livePagerFragmentE.setArguments(bundle3);
            } else {
                Bundle arguments5 = getArguments();
                parcelable = arguments5 != null ? arguments5.getParcelable("theme") : null;
                livePagerFragmentE = new MessageListFragment();
                Bundle bundle4 = new Bundle();
                bundle4.putParcelable("preTheme", parcelable);
                bundle4.putBoolean("preview", true);
                livePagerFragmentE.setArguments(bundle4);
            }
        }
        a0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        a aVar = new a(childFragmentManager);
        aVar.e(R.id.fl_body, livePagerFragmentE, "PreViewFragment");
        aVar.h();
    }
}
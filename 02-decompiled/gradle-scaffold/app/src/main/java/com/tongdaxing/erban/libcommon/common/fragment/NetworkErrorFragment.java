package com.tongdaxing.erban.libcommon.common.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tongdaxing.erban.libcommon.common.fragment.NetworkErrorFragment;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import defpackage.t09;

public class NetworkErrorFragment extends AbsStatusFragment {
    public final t09 b = new View.OnClickListener() { // from class: t09
        public final void onClick(View view) {
            NetworkErrorFragment networkErrorFragment = this.a;
            if (!NetworkUtils.isNetworkStrictlyAvailable(networkErrorFragment.getActivity())) {
                SingleToastUtil.showToast(R.string.str_network_not_capable);
                return;
            }
            View.OnClickListener onClickListener = networkErrorFragment.a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    };

    public static NetworkErrorFragment S6(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isClickReload", z);
        NetworkErrorFragment networkErrorFragment = new NetworkErrorFragment();
        networkErrorFragment.setArguments(bundle);
        return networkErrorFragment;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.fragment_network_error, viewGroup, false);
        boolean z = true;
        if (bundle != null) {
            z = bundle.getBoolean("isClickReload", true);
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                z = arguments.getBoolean("isClickReload", true);
            }
        }
        if (z) {
            viewInflate.setOnClickListener(this.b);
        }
        return viewInflate;
    }
}
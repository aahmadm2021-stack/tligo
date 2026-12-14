package com.tongdaxing.erban.libcommon.common.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

public class LoadingFragment extends AbsStatusFragment {
    public int b;
    public int c;
    public int d;

    public static LoadingFragment S6(int i, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("TIP_PARAM", i2);
        bundle.putInt("DRAWABLE_PARAM", i);
        LoadingFragment loadingFragment = new LoadingFragment();
        loadingFragment.setArguments(bundle);
        return loadingFragment;
    }

    public static LoadingFragment T6(int i, int i2, int i3) {
        Bundle bundle = new Bundle();
        bundle.putInt("TIP_PARAM", i2);
        bundle.putInt("DRAWABLE_PARAM", i);
        bundle.putInt("BACKGROUND_COLOR_PARAM", i3);
        LoadingFragment loadingFragment = new LoadingFragment();
        loadingFragment.setArguments(bundle);
        return loadingFragment;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.fragment_loading, viewGroup, false);
        if (bundle != null) {
            this.b = bundle.getInt("TIP_PARAM", R.string.loading);
            this.c = bundle.getInt("DRAWABLE_PARAM", R.drawable.loading_animated_drawable);
            this.d = bundle.getInt("BACKGROUND_COLOR_PARAM", getResources().getColor(R.color.common_color_2));
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.b = arguments.getInt("TIP_PARAM", R.string.loading);
                this.c = arguments.getInt("DRAWABLE_PARAM", R.drawable.loading_animated_drawable);
                this.d = arguments.getInt("BACKGROUND_COLOR_PARAM", getResources().getColor(R.color.common_color_2));
            } else {
                this.b = R.string.loading;
            }
        }
        if (this.b > 0) {
            TextView textViewFindViewById = viewInflate.findViewById(R.id.loading_text);
            textViewFindViewById.setText(getString(this.b));
            textViewFindViewById.setVisibility(0);
        }
        if (this.c > 0) {
            ImageView imageViewFindViewById = viewInflate.findViewById(R.id.loadingIv);
            imageViewFindViewById.setImageResource(this.c);
            imageViewFindViewById.setVisibility(0);
        }
        int i = this.d;
        if (i > 0) {
            viewInflate.setBackgroundColor(i);
        }
        return viewInflate;
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onSaveInstanceState(bundle);
        bundle.putInt("TIP_PARAM", this.b);
        bundle.putInt("DRAWABLE_PARAM", this.c);
        bundle.putInt("BACKGROUND_COLOR_PARAM", this.d);
    }
}
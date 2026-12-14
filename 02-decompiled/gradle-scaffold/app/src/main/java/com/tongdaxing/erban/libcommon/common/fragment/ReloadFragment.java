package com.tongdaxing.erban.libcommon.common.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import defpackage.tma;

public class ReloadFragment extends AbsStatusFragment {
    public int b;
    public int c;
    public final tma d = new tma(this);

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.fragment_reload, viewGroup, false);
        if (bundle != null) {
            this.b = bundle.getInt("TIP_PARAM", R.string.click_screen_reload);
            i = bundle.getInt("DRAWABLE_PARAM", R.drawable.icon_error);
            this.c = i;
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.b = arguments.getInt("TIP_PARAM", R.string.click_screen_reload);
                i = arguments.getInt("DRAWABLE_PARAM", R.drawable.icon_error);
                this.c = i;
            } else {
                this.b = R.string.click_screen_reload;
                this.c = R.drawable.icon_error;
                i = R.drawable.icon_error;
            }
        }
        if (this.b <= 0) {
            this.b = R.string.click_screen_reload;
        }
        if (i <= 0) {
            this.c = R.drawable.icon_error;
        }
        ImageView imageViewFindViewById = viewInflate.findViewById(R.id.reload_icon);
        imageViewFindViewById.setImageDrawable(imageViewFindViewById.getContext().getDrawable(this.c));
        viewInflate.findViewById(R.id.error_text).setText(getString(this.b));
        viewInflate.setOnClickListener(this.d);
        return viewInflate;
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("TIP_PARAM", this.b);
        bundle.putInt("DRAWABLE_PARAM", this.c);
    }
}
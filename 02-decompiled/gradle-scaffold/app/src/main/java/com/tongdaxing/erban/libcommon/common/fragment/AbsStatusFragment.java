package com.tongdaxing.erban.libcommon.common.fragment;

import android.view.View;
import androidx.fragment.app.Fragment;

public abstract class AbsStatusFragment extends Fragment {
    public View.OnClickListener a;

    public final void R6(View.OnClickListener onClickListener) {
        this.a = onClickListener;
    }
}
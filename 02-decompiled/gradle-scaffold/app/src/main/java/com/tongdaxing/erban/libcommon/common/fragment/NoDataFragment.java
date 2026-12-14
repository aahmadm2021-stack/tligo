package com.tongdaxing.erban.libcommon.common.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import defpackage.y29;

public class NoDataFragment extends AbsStatusFragment {
    public CharSequence b;
    public int c;
    public final y29 d = new View.OnClickListener() { // from class: y29
        public final void onClick(View view) {
            View.OnClickListener onClickListener = this.a.a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    };

    public static NoDataFragment S6(int i, CharSequence charSequence) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("TIP_PARAM", charSequence);
        bundle.putInt("DRAWABLE_PARAM", i);
        NoDataFragment noDataFragment = new NoDataFragment();
        noDataFragment.setArguments(bundle);
        return noDataFragment;
    }

    public static NoDataFragment T6(int i, CharSequence charSequence, boolean z, int i2) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("TIP_PARAM", charSequence);
        bundle.putInt("DRAWABLE_PARAM", i);
        bundle.putInt("layoutId", i2);
        bundle.putBoolean("isClickReload", z);
        NoDataFragment noDataFragment = new NoDataFragment();
        noDataFragment.setArguments(bundle);
        return noDataFragment;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(getArguments().getInt("layoutId", R.layout.fragment_no_data), viewGroup, false);
        boolean z = true;
        if (bundle != null) {
            this.b = bundle.getCharSequence("TIP_PARAM");
            this.c = bundle.getInt("DRAWABLE_PARAM", R.mipmap.icon_yu_chat_list_empty);
            z = bundle.getBoolean("isClickReload", true);
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.b = arguments.getCharSequence("TIP_PARAM");
                this.c = arguments.getInt("DRAWABLE_PARAM", R.mipmap.icon_yu_chat_list_empty);
                z = arguments.getBoolean("isClickReload", true);
            } else {
                this.b = getString(R.string.no_list_data);
                this.c = R.drawable.content_empty;
            }
        }
        if (z) {
            viewInflate.setOnClickListener(this.d);
        }
        CharSequence charSequence = this.b;
        if (charSequence == null || charSequence.length() <= 0) {
            this.b = getString(R.string.no_list_data);
        }
        if (this.c == 0) {
            this.c = R.mipmap.ic_state_empty;
        }
        AppCompatImageView appCompatImageViewFindViewById = viewInflate.findViewById(R.id.no_data_icon);
        if (appCompatImageViewFindViewById != null) {
            appCompatImageViewFindViewById.setImageDrawable(appCompatImageViewFindViewById.getContext().getDrawable(this.c));
        }
        TextView textViewFindViewById = viewInflate.findViewById(R.id.no_data_text);
        if (textViewFindViewById != null) {
            textViewFindViewById.setText(this.b);
        }
        return viewInflate;
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("TIP_PARAM", this.b);
        bundle.putInt("DRAWABLE_PARAM", this.c);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        super.onViewCreated(view, bundle);
        AppCompatImageView appCompatImageViewFindViewById = view.findViewById(R.id.no_data_icon);
        if (appCompatImageViewFindViewById == null || this.c != R.mipmap.icon_yu_chat_list_empty || (layoutParams = appCompatImageViewFindViewById.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = n10.I(requireContext(), 90.0f);
        layoutParams.height = n10.I(requireContext(), 90.0f);
        appCompatImageViewFindViewById.setLayoutParams(layoutParams);
    }
}
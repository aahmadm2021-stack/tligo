package com.wooya.mobile.room.dialog;

import android.R;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import com.wooya.mobile.base.fragment.BaseDialogFragment;

public class LianMicroCloseDialog extends BaseDialogFragment {
    public String c;

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.c = arguments.getString("MESSAGE");
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window = getDialog().getWindow();
        View viewInflate = layoutInflater.inflate(R.layout.dialog_lian_micro_close, window.findViewById(R.id.content), false);
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        window.setGravity(80);
        setCancelable(true);
        return viewInflate;
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(R.id.tv_content);
        if (TextUtils.isEmpty(this.c)) {
            return;
        }
        appCompatTextViewFindViewById.setText(this.c);
    }
}
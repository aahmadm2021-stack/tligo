package com.tongdaxing.erban.libcommon.permission;

import com.wooya.mobile.R;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class PermissionActivity extends AppCompatActivity implements rb4 {
    public final void onPermissionsDenied(int i, List list) {
        uhf.k(this, getString(R.string.perm_tip), R.string.setting, R.string.cancel, (DialogInterface.OnClickListener) null, list);
    }

    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i, strArr, iArr);
        uhf.A(i, strArr, iArr, this);
    }

    public final void onPermissionsAllGranted() {
    }

    public final void onPermissionsGranted(int i, List list) {
    }
}
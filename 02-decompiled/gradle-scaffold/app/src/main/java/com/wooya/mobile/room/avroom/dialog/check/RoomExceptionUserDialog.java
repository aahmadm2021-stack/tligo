package com.wooya.mobile.room.avroom.dialog.check;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.rxnet.OkHttpManager;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.avroom.dialog.check.RoomExceptionUserDialog;
import defpackage.axa;
import defpackage.et3;
import java.util.ArrayList;
import kotlin.Metadata;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 */

public final class RoomExceptionUserDialog extends BaseCustomDialogFragment {
    public ArrayList d;
    public long e;
    public axa f;

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        Resources resources;
        Resources resources2;
        ArrayList arrayList = this.d;
        if (arrayList == null || arrayList.isEmpty()) {
            dismissAllowingStateLoss();
        }
        view.findViewById(R.id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: ywa
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        view.findViewById(R.id.bt_confirm).setOnClickListener(new View.OnClickListener() { // from class: zwa
            public final void onClick(View view2) {
                ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
                defaultParam.getClass();
                StringBuilder sb = new StringBuilder();
                final RoomExceptionUserDialog roomExceptionUserDialog = this.a;
                ArrayList<UserInfo> arrayList2 = roomExceptionUserDialog.d;
                if (arrayList2 != null) {
                    ArrayList arrayList3 = new ArrayList(z42.o(arrayList2, 10));
                    for (UserInfo userInfo : arrayList2) {
                        if (sb.length() > 0) {
                            sb.append(",");
                            sb.append(userInfo.uid);
                        } else {
                            sb.append(userInfo.uid);
                        }
                        arrayList3.add(sb);
                    }
                }
                defaultParam.put("roomId", String.valueOf(roomExceptionUserDialog.e));
                defaultParam.put("kuids", sb.toString());
                defaultParam.put("ticket", zk3.c(fo2.c(IAuthCore.class), defaultParam, "uid", IAuthCore.class).getTicket());
                OkHttpManager.Companion.getInstance().doPostRequest(UriProvider.upLoadExceptionUser(), defaultParam, new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.avroom.dialog.check.RoomExceptionUserDialog$kickAll$2
                    public final void onFailure(int i, String str) {
                        SingleToastUtil.showShortToast(str);
                    }

                    public final void onSuccess(String str, Object obj) {
                        SingleToastUtil.showToast(R.string.room_anomaly_kicked_out, 0);
                        roomExceptionUserDialog.dismiss();
                    }
                });
            }
        });
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rv_user);
        Context context = getContext();
        Context context2 = getContext();
        int dimensionPixelSize = 0;
        et3 et3Var = new et3(context, 1, (context2 == null || (resources2 = context2.getResources()) == null) ? 0 : resources2.getDimensionPixelSize(R.dimen.dp_1), R.color.color_F6F6F6);
        Context context3 = getContext();
        if (context3 != null && (resources = context3.getResources()) != null) {
            dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.dp_64);
        }
        et3Var.d = dimensionPixelSize;
        recyclerViewFindViewById.addItemDecoration(et3Var);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        axa axaVar = new axa(R.layout.item_room_exception_user);
        this.f = axaVar;
        recyclerViewFindViewById.setAdapter(axaVar);
        axa axaVar2 = this.f;
        if (axaVar2 != null) {
            axaVar2.setNewData(this.d);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initArguments(Bundle bundle) {
        if (bundle != null) {
            this.d = bundle.getParcelableArrayList("bundle_users");
            this.e = bundle.getLong("bundle_room_id");
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.layout_dialog_room_exception_user;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 17;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }
}
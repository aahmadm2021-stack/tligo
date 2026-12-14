package com.wooya.mobile.room.custommic;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.dress.DressDisCountBean;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.room.custommic.RoomCustomMicRenewDialog;
import com.wooya.mobile.room.custommic.adapter.RoomCustomMicPricesAdapter;
import defpackage.jy3;
import defpackage.mod;
import defpackage.qu9;
import defpackage.sm3;
import defpackage.vda;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class RoomCustomMicRenewDialog extends AppCompatDialogFragment {
    public sm3 a;
    public int c;
    public final RoomCustomMicPricesAdapter b = new RoomCustomMicPricesAdapter(true);
    public final jy3 d = new jy3();
    public final ta7 e = a.a(LazyThreadSafetyMode.NONE, new qu9(this, 19));

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = sm3.e;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        sm3 sm3Var = (sm3) hbe.inflateInternal(layoutInflater, R.layout.dialog_party_mode_renew, viewGroup, false, (Object) null);
        sm3Var.getClass();
        this.a = sm3Var;
        View root = sm3Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        String name;
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        sm3 sm3Var = this.a;
        if (sm3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        TextView textView = sm3Var.d;
        ta7 ta7Var = this.e;
        mod modVar = (mod) ta7Var.getValue();
        if (modVar == null || (name = modVar.getName()) == null) {
            name = UiStateKt.toastDefault;
        }
        textView.setText(getString(R.string.room_mode_renew_title, new Object[]{name}));
        sm3 sm3Var2 = this.a;
        if (sm3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        sm3Var2.c.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        sm3 sm3Var3 = this.a;
        if (sm3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = sm3Var3.c;
        mod modVar2 = (mod) ta7Var.getValue();
        RoomCustomMicPricesAdapter roomCustomMicPricesAdapter = this.b;
        roomCustomMicPricesAdapter.e(modVar2);
        roomCustomMicPricesAdapter.setOnItemClickListener(new vda(this, 7));
        recyclerView.setAdapter(roomCustomMicPricesAdapter);
        sm3 sm3Var4 = this.a;
        if (sm3Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        sm3Var4.a.setOnClickListener(new View.OnClickListener() { // from class: mwa
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        sm3 sm3Var5 = this.a;
        if (sm3Var5 != null) {
            sm3Var5.b.setOnClickListener(new View.OnClickListener() { // from class: nwa
                public final void onClick(View view2) {
                    final RoomCustomMicRenewDialog roomCustomMicRenewDialog = this.a;
                    mod modVar3 = (mod) roomCustomMicRenewDialog.e.getValue();
                    if (modVar3 != null) {
                        jy3 jy3Var = roomCustomMicRenewDialog.d;
                        int id = modVar3.getId();
                        List<DressDisCountBean> discountList = modVar3.getDiscountList();
                        jy3Var.a(id, discountList != null ? (DressDisCountBean) CollectionsKt.N(roomCustomMicRenewDialog.c, discountList) : null, new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.custommic.RoomCustomMicRenewDialog$onViewCreated$3$1$1
                            public final void onFailure(int i, String str) {
                                SingleToastUtil.showToast(str);
                            }

                            public final void onSuccess(String str, Object obj) {
                                RoomCustomMicRenewDialog roomCustomMicRenewDialog2 = roomCustomMicRenewDialog;
                                if (roomCustomMicRenewDialog2.isAdded()) {
                                    roomCustomMicRenewDialog2.dismiss();
                                    roomCustomMicRenewDialog2.getParentFragmentManager().f0(new Bundle(), "RoomCustomMicRenewDialog_UPDATE");
                                }
                                SingleToastUtil.showToast(R.string.buy_success);
                            }
                        });
                    }
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}
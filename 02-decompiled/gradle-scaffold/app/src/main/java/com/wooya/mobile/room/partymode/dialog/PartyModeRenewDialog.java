package com.wooya.mobile.room.partymode.dialog;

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
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.room.partymode.adapter.PartyModePricesAdapter;
import com.wooya.mobile.room.partymode.dialog.PartyModeRenewDialog;
import defpackage.hh8;
import defpackage.sm3;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class PartyModeRenewDialog extends AppCompatDialogFragment {
    public sm3 a;
    public int c;
    public final ta7 e;
    public final ta7 f;
    public final ta7 g;
    public final PartyModePricesAdapter b = new PartyModePricesAdapter(true);
    public final com.wooya.mobile.room.model.a d = new com.wooya.mobile.room.model.a();

    public PartyModeRenewDialog() {
        final int i = 1;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i2 = 0;
        this.e = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: hn9
            public final /* synthetic */ PartyModeRenewDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                ArrayList parcelableArrayList;
                int i3 = i2;
                PartyModeRenewDialog partyModeRenewDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = partyModeRenewDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("modeId") : 0);
                    case 1:
                        Bundle arguments2 = partyModeRenewDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("micNum") : 0);
                    default:
                        Bundle arguments3 = partyModeRenewDialog.getArguments();
                        return (arguments3 == null || (parcelableArrayList = arguments3.getParcelableArrayList("list")) == null) ? new ArrayList() : parcelableArrayList;
                }
            }
        });
        this.f = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: hn9
            public final /* synthetic */ PartyModeRenewDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                ArrayList parcelableArrayList;
                int i3 = i;
                PartyModeRenewDialog partyModeRenewDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = partyModeRenewDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("modeId") : 0);
                    case 1:
                        Bundle arguments2 = partyModeRenewDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("micNum") : 0);
                    default:
                        Bundle arguments3 = partyModeRenewDialog.getArguments();
                        return (arguments3 == null || (parcelableArrayList = arguments3.getParcelableArrayList("list")) == null) ? new ArrayList() : parcelableArrayList;
                }
            }
        });
        final int i3 = 2;
        this.g = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: hn9
            public final /* synthetic */ PartyModeRenewDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                ArrayList parcelableArrayList;
                int i4 = i3;
                PartyModeRenewDialog partyModeRenewDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = partyModeRenewDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("modeId") : 0);
                    case 1:
                        Bundle arguments2 = partyModeRenewDialog.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("micNum") : 0);
                    default:
                        Bundle arguments3 = partyModeRenewDialog.getArguments();
                        return (arguments3 == null || (parcelableArrayList = arguments3.getParcelableArrayList("list")) == null) ? new ArrayList() : parcelableArrayList;
                }
            }
        });
    }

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
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        sm3 sm3Var = this.a;
        if (sm3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        TextView textView = sm3Var.d;
        List list = com.wooya.mobile.room.partymode.a.a;
        textView.setText(getString(R.string.room_mode_renew_title, new Object[]{com.wooya.mobile.room.partymode.a.c(((Number) this.e.getValue()).intValue(), 1)}));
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
        ArrayList arrayList = (ArrayList) this.g.getValue();
        PartyModePricesAdapter partyModePricesAdapter = this.b;
        partyModePricesAdapter.setNewData(arrayList);
        partyModePricesAdapter.setOnItemClickListener(new hh8(this, 13));
        recyclerView.setAdapter(partyModePricesAdapter);
        sm3 sm3Var4 = this.a;
        if (sm3Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        sm3Var4.a.setOnClickListener(new View.OnClickListener() { // from class: in9
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        sm3 sm3Var5 = this.a;
        if (sm3Var5 != null) {
            sm3Var5.b.setOnClickListener(new View.OnClickListener() { // from class: jn9
                public final void onClick(View view2) {
                    final PartyModeRenewDialog partyModeRenewDialog = this.a;
                    partyModeRenewDialog.d.c(((Number) partyModeRenewDialog.f.getValue()).intValue(), ((Number) partyModeRenewDialog.e.getValue()).intValue(), ((fod) ((ArrayList) partyModeRenewDialog.g.getValue()).get(partyModeRenewDialog.c)).getType(), new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.partymode.dialog.PartyModeRenewDialog$onViewCreated$3$1
                        public final void onFailure(int i, String str) {
                            PartyModeRenewDialog partyModeRenewDialog2 = partyModeRenewDialog;
                            if (partyModeRenewDialog2.isAdded()) {
                                if (i == 2013) {
                                    pia.R(partyModeRenewDialog2, 6);
                                } else {
                                    SingleToastUtil.showToast(str);
                                }
                            }
                        }

                        public final void onSuccess(String str, Object obj) {
                            PartyModeRenewDialog partyModeRenewDialog2 = partyModeRenewDialog;
                            if (partyModeRenewDialog2.isAdded()) {
                                partyModeRenewDialog2.dismiss();
                                partyModeRenewDialog2.getParentFragmentManager().f0(new Bundle(), "UPDATE");
                            }
                            SingleToastUtil.showToast(R.string.buy_success);
                        }
                    });
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}
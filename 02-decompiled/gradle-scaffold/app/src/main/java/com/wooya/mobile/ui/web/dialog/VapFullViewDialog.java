package com.wooya.mobile.ui.web.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.DialogFragment;
import com.tencent.qgame.animplayer.util.ScaleType;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.StringExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.wooya.mobile.ui.web.dialog.VapFullViewDialog;
import defpackage.ro3;
import defpackage.v71;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class VapFullViewDialog extends DialogFragment implements m56 {
    public ro3 a;
    public final ta7 b;
    public final ta7 c;
    public final ta7 d;
    public final ta7 e;
    public MediaPlayer f;

    public VapFullViewDialog() {
        final int i = 0;
        this.b = kotlin.a.b(new Function0(this) { // from class: yzd
            public final /* synthetic */ VapFullViewDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                VapFullViewDialog vapFullViewDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = vapFullViewDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getString("vapUrl");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = vapFullViewDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("voice");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = vapFullViewDialog.getArguments();
                        return (HashMap) (arguments3 != null ? arguments3.getSerializable("images") : null);
                    default:
                        Bundle arguments4 = vapFullViewDialog.getArguments();
                        return (HashMap) (arguments4 != null ? arguments4.getSerializable("texts") : null);
                }
            }
        });
        final int i2 = 1;
        this.c = kotlin.a.b(new Function0(this) { // from class: yzd
            public final /* synthetic */ VapFullViewDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                VapFullViewDialog vapFullViewDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = vapFullViewDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getString("vapUrl");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = vapFullViewDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("voice");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = vapFullViewDialog.getArguments();
                        return (HashMap) (arguments3 != null ? arguments3.getSerializable("images") : null);
                    default:
                        Bundle arguments4 = vapFullViewDialog.getArguments();
                        return (HashMap) (arguments4 != null ? arguments4.getSerializable("texts") : null);
                }
            }
        });
        final int i3 = 2;
        this.d = kotlin.a.b(new Function0(this) { // from class: yzd
            public final /* synthetic */ VapFullViewDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                VapFullViewDialog vapFullViewDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = vapFullViewDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getString("vapUrl");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = vapFullViewDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("voice");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = vapFullViewDialog.getArguments();
                        return (HashMap) (arguments3 != null ? arguments3.getSerializable("images") : null);
                    default:
                        Bundle arguments4 = vapFullViewDialog.getArguments();
                        return (HashMap) (arguments4 != null ? arguments4.getSerializable("texts") : null);
                }
            }
        });
        final int i4 = 3;
        this.e = kotlin.a.b(new Function0(this) { // from class: yzd
            public final /* synthetic */ VapFullViewDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                VapFullViewDialog vapFullViewDialog = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = vapFullViewDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getString("vapUrl");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = vapFullViewDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("voice");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = vapFullViewDialog.getArguments();
                        return (HashMap) (arguments3 != null ? arguments3.getSerializable("images") : null);
                    default:
                        Bundle arguments4 = vapFullViewDialog.getArguments();
                        return (HashMap) (arguments4 != null ? arguments4.getSerializable("texts") : null);
                }
            }
        });
    }

    public final void A2(yqa yqaVar, Function1 function1) {
        HashMap map = (HashMap) this.e.getValue();
        String str = map != null ? (String) map.get(yqaVar.a) : null;
        if (str == null || str.length() <= 0) {
            function1.invoke((Object) null);
        } else {
            function1.invoke(str);
        }
    }

    public final void P1(yqa yqaVar, Function1 function1) {
        HashMap map = (HashMap) this.d.getValue();
        String str = map != null ? (String) map.get(yqaVar.a) : null;
        if (str == null || str.length() <= 0) {
            function1.invoke((Object) null);
            return;
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        String strU = com.tongdaxing.erban.libcommon.glide.a.U(str);
        if (strU == null) {
            strU = UiStateKt.toastDefault;
        }
        v71 v71Var = new v71(18, function1);
        ba6 ba6Var = new ba6(contextRequireContext);
        ba6Var.c = strU;
        ba6Var.d = new ex5(5, v71Var, v71Var);
        lyb.a(contextRequireContext).a(ba6Var.a());
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = ro3.c;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        ro3 ro3Var = (ro3) hbe.inflateInternal(layoutInflater, R.layout.dialog_vap_full, viewGroup, false, (Object) null);
        ro3Var.getClass();
        this.a = ro3Var;
        View root = ro3Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onDestroyView() {
        ro3 ro3Var = this.a;
        if (ro3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ro3Var.b.setFetchResource((m56) null);
        ro3 ro3Var2 = this.a;
        if (ro3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ro3Var2.b.setAnimListener((k46) null);
        MediaPlayer mediaPlayer = this.f;
        if (mediaPlayer != null) {
            mediaPlayer.setOnCompletionListener((MediaPlayer.OnCompletionListener) null);
            mediaPlayer.setOnPreparedListener((MediaPlayer.OnPreparedListener) null);
            mediaPlayer.stop();
            mediaPlayer.reset();
        }
        super.onDestroyView();
    }

    public final void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(17);
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        String decrypt;
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        ro3 ro3Var = this.a;
        if (ro3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ro3Var.b.setScaleType(ScaleType.CENTER_CROP);
        ro3 ro3Var2 = this.a;
        if (ro3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ro3Var2.b.setFetchResource(this);
        ro3 ro3Var3 = this.a;
        if (ro3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ro3Var3.b.setAnimListener(new rkc(this, 17));
        String str = (String) this.b.getValue();
        if (str != null && (decrypt = StringExtKt.toDecrypt(str)) != null) {
            com.tongdaxing.download.core.a aVar = com.tongdaxing.download.core.a.a;
            com.tongdaxing.download.core.a.c(androidx.lifecycle.c.a(this), 1, decrypt, BaseApplication.INSTANCE.getGiftDownloadPath(), new a(this));
        }
        ro3 ro3Var4 = this.a;
        if (ro3Var4 != null) {
            ro3Var4.a.setOnClickListener(new View.OnClickListener() { // from class: zzd
                public final void onClick(View view2) {
                    VapFullViewDialog vapFullViewDialog = this.a;
                    ro3 ro3Var5 = vapFullViewDialog.a;
                    if (ro3Var5 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ro3Var5.b.e();
                    ro3 ro3Var6 = vapFullViewDialog.a;
                    if (ro3Var6 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(ro3Var6.b);
                    vapFullViewDialog.dismiss();
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void W(ArrayList arrayList) {
    }
}
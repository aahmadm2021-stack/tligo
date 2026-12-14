package com.wooya.mobile.ui.sud.dialog;

import com.wooya.mobile.R;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.ui.sud.dialog.SudGameInviteUserTabDialog;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.fo3;
import defpackage.iee;
import defpackage.n82;
import defpackage.o82;
import defpackage.yac;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(BaseMvpPresenter.class)
public final class SudGameInviteUserTabDialog extends BaseMvpDialogFragment<h66, BaseMvpPresenter<h66>> implements n82 {
    public fo3 i;
    public final ta7 j;
    public final ta7 k;
    public final ta7 l;
    public final ArrayList m;

    public SudGameInviteUserTabDialog() {
        final int i = 0;
        Function0 function0 = new Function0(this) { // from class: wfc
            public final /* synthetic */ SudGameInviteUserTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                SudGameInviteUserTabDialog sudGameInviteUserTabDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = sudGameInviteUserTabDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    case 1:
                        Bundle arguments2 = sudGameInviteUserTabDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("gameMark");
                        }
                        return null;
                    default:
                        ArrayList arrayList = new ArrayList(4);
                        arrayList.add(new TabInfo(0, sudGameInviteUserTabDialog.getString(R.string.user_in_room)));
                        arrayList.add(new TabInfo(3, sudGameInviteUserTabDialog.getString(R.string.latest_contact)));
                        arrayList.add(new TabInfo(1, sudGameInviteUserTabDialog.getString(R.string.friend)));
                        arrayList.add(new TabInfo(2, sudGameInviteUserTabDialog.getString(R.string.fan)));
                        return arrayList;
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = a.a(lazyThreadSafetyMode, function0);
        final int i2 = 1;
        this.k = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: wfc
            public final /* synthetic */ SudGameInviteUserTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                SudGameInviteUserTabDialog sudGameInviteUserTabDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = sudGameInviteUserTabDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    case 1:
                        Bundle arguments2 = sudGameInviteUserTabDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("gameMark");
                        }
                        return null;
                    default:
                        ArrayList arrayList = new ArrayList(4);
                        arrayList.add(new TabInfo(0, sudGameInviteUserTabDialog.getString(R.string.user_in_room)));
                        arrayList.add(new TabInfo(3, sudGameInviteUserTabDialog.getString(R.string.latest_contact)));
                        arrayList.add(new TabInfo(1, sudGameInviteUserTabDialog.getString(R.string.friend)));
                        arrayList.add(new TabInfo(2, sudGameInviteUserTabDialog.getString(R.string.fan)));
                        return arrayList;
                }
            }
        });
        final int i3 = 2;
        this.l = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: wfc
            public final /* synthetic */ SudGameInviteUserTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                SudGameInviteUserTabDialog sudGameInviteUserTabDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = sudGameInviteUserTabDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("roomId") : 0L);
                    case 1:
                        Bundle arguments2 = sudGameInviteUserTabDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("gameMark");
                        }
                        return null;
                    default:
                        ArrayList arrayList = new ArrayList(4);
                        arrayList.add(new TabInfo(0, sudGameInviteUserTabDialog.getString(R.string.user_in_room)));
                        arrayList.add(new TabInfo(3, sudGameInviteUserTabDialog.getString(R.string.latest_contact)));
                        arrayList.add(new TabInfo(1, sudGameInviteUserTabDialog.getString(R.string.friend)));
                        arrayList.add(new TabInfo(2, sudGameInviteUserTabDialog.getString(R.string.fan)));
                        return arrayList;
                }
            }
        });
        this.m = new ArrayList();
    }

    @Override // defpackage.n82
    public final void c(int i) {
        fo3 fo3Var = this.i;
        if (fo3Var != null) {
            fo3Var.e.setCurrentItem(i);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        fo3 fo3VarBind = fo3.bind(layoutInflater.inflate(R.layout.dialog_share_user_tab, viewGroup, false));
        fo3VarBind.getClass();
        this.i = fo3VarBind;
        FrameLayout frameLayout = fo3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        fo3 fo3Var = this.i;
        if (fo3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        fo3Var.d.setText(R.string.sud_game_invite_level_tip);
        ta7 ta7Var = this.j;
        long jLongValue = ((Number) ta7Var.getValue()).longValue();
        ta7 ta7Var2 = this.k;
        SudGameUserFragment sudGameUserFragmentP0 = f18.p0(3, (String) ta7Var2.getValue(), jLongValue);
        ArrayList arrayList = this.m;
        arrayList.add(sudGameUserFragmentP0);
        arrayList.add(f18.p0(5, (String) ta7Var2.getValue(), ((Number) ta7Var.getValue()).longValue()));
        arrayList.add(f18.p0(1, (String) ta7Var2.getValue(), ((Number) ta7Var.getValue()).longValue()));
        int i = 2;
        arrayList.add(f18.p0(2, (String) ta7Var2.getValue(), ((Number) ta7Var.getValue()).longValue()));
        fo3 fo3Var2 = this.i;
        if (fo3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        MagicIndicator magicIndicator = fo3Var2.c;
        r82 r82Var = new r82(requireContext());
        o82 o82Var = new o82((List) this.l.getValue());
        o82Var.l = this;
        o82Var.d = R.color.color_999999;
        o82Var.f = R.color.color_333333;
        o82Var.e = R.color.color_333333;
        o82Var.k = Typeface.DEFAULT_BOLD;
        r82Var.setAdjustMode(false);
        o82Var.c = 12.0f;
        o82Var.g = 10.0f;
        o82Var.h = 4.0f;
        o82Var.j = 16;
        r82Var.setAdapter(o82Var);
        magicIndicator.setNavigator(r82Var);
        fo3 fo3Var3 = this.i;
        if (fo3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        fo3Var3.e.setAdapter(new yac((Fragment) this, i));
        fo3 fo3Var4 = this.i;
        if (fo3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        fo3Var4.e.setOffscreenPageLimit(arrayList.size());
        fo3 fo3Var5 = this.i;
        if (fo3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        fo3Var5.b.setOnClickListener(new View.OnClickListener() { // from class: vfc
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        fo3 fo3Var6 = this.i;
        if (fo3Var6 != null) {
            iee.b(fo3Var6.c, fo3Var6.e);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}
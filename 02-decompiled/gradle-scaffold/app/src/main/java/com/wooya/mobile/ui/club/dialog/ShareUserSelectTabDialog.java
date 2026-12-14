package com.wooya.mobile.ui.club.dialog;

import com.wooya.mobile.R;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.ui.club.dialog.ShareUserSelectTabDialog;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.fo3;
import defpackage.iee;
import defpackage.n82;
import defpackage.o82;
import defpackage.te;
import defpackage.vda;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@ev2(BaseMvpPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 * Domain Role Signals: clubMembers
 */
public final class ShareUserSelectTabDialog extends BaseMvpDialogFragment<h66, BaseMvpPresenter<h66>> implements n82 {
    public fo3 i;
    public final ta7 j;
    public final ta7 k;
    public final ta7 l;
    public final ta7 m;
    public final ArrayList n;

    public ShareUserSelectTabDialog() {
        final int i = 0;
        Function0 function0 = new Function0(this) { // from class: htb
            public final /* synthetic */ ShareUserSelectTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                ArrayList parcelableArrayList;
                DynamicClubBean parcelable;
                int i2 = i;
                ShareUserSelectTabDialog shareUserSelectTabDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = shareUserSelectTabDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("shareType") : 0);
                    case 1:
                        Bundle arguments2 = shareUserSelectTabDialog.getArguments();
                        return (arguments2 == null || (parcelableArrayList = arguments2.getParcelableArrayList("clubMembers")) == null) ? new ArrayList() : parcelableArrayList;
                    case 2:
                        Bundle arguments3 = shareUserSelectTabDialog.getArguments();
                        return (arguments3 == null || (parcelable = arguments3.getParcelable("clubBean")) == null) ? new DynamicClubBean(0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, (String) null, (String) null, (String) null, (String) null, 65535, (DefaultConstructorMarker) null) : parcelable;
                    default:
                        ArrayList arrayList = new ArrayList(4);
                        arrayList.add(new TabInfo(0, shareUserSelectTabDialog.getString(R.string.attention)));
                        arrayList.add(new TabInfo(1, shareUserSelectTabDialog.getString(R.string.friend)));
                        arrayList.add(new TabInfo(2, shareUserSelectTabDialog.getString(R.string.fan)));
                        arrayList.add(new TabInfo(3, shareUserSelectTabDialog.getString(R.string.more)));
                        return arrayList;
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = kotlin.a.a(lazyThreadSafetyMode, function0);
        final int i2 = 1;
        this.k = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: htb
            public final /* synthetic */ ShareUserSelectTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                ArrayList parcelableArrayList;
                DynamicClubBean parcelable;
                int i3 = i2;
                ShareUserSelectTabDialog shareUserSelectTabDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = shareUserSelectTabDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("shareType") : 0);
                    case 1:
                        Bundle arguments2 = shareUserSelectTabDialog.getArguments();
                        return (arguments2 == null || (parcelableArrayList = arguments2.getParcelableArrayList("clubMembers")) == null) ? new ArrayList() : parcelableArrayList;
                    case 2:
                        Bundle arguments3 = shareUserSelectTabDialog.getArguments();
                        return (arguments3 == null || (parcelable = arguments3.getParcelable("clubBean")) == null) ? new DynamicClubBean(0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, (String) null, (String) null, (String) null, (String) null, 65535, (DefaultConstructorMarker) null) : parcelable;
                    default:
                        ArrayList arrayList = new ArrayList(4);
                        arrayList.add(new TabInfo(0, shareUserSelectTabDialog.getString(R.string.attention)));
                        arrayList.add(new TabInfo(1, shareUserSelectTabDialog.getString(R.string.friend)));
                        arrayList.add(new TabInfo(2, shareUserSelectTabDialog.getString(R.string.fan)));
                        arrayList.add(new TabInfo(3, shareUserSelectTabDialog.getString(R.string.more)));
                        return arrayList;
                }
            }
        });
        final int i3 = 2;
        this.l = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: htb
            public final /* synthetic */ ShareUserSelectTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                ArrayList parcelableArrayList;
                DynamicClubBean parcelable;
                int i4 = i3;
                ShareUserSelectTabDialog shareUserSelectTabDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = shareUserSelectTabDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("shareType") : 0);
                    case 1:
                        Bundle arguments2 = shareUserSelectTabDialog.getArguments();
                        return (arguments2 == null || (parcelableArrayList = arguments2.getParcelableArrayList("clubMembers")) == null) ? new ArrayList() : parcelableArrayList;
                    case 2:
                        Bundle arguments3 = shareUserSelectTabDialog.getArguments();
                        return (arguments3 == null || (parcelable = arguments3.getParcelable("clubBean")) == null) ? new DynamicClubBean(0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, (String) null, (String) null, (String) null, (String) null, 65535, (DefaultConstructorMarker) null) : parcelable;
                    default:
                        ArrayList arrayList = new ArrayList(4);
                        arrayList.add(new TabInfo(0, shareUserSelectTabDialog.getString(R.string.attention)));
                        arrayList.add(new TabInfo(1, shareUserSelectTabDialog.getString(R.string.friend)));
                        arrayList.add(new TabInfo(2, shareUserSelectTabDialog.getString(R.string.fan)));
                        arrayList.add(new TabInfo(3, shareUserSelectTabDialog.getString(R.string.more)));
                        return arrayList;
                }
            }
        });
        final int i4 = 3;
        this.m = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: htb
            public final /* synthetic */ ShareUserSelectTabDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                ArrayList parcelableArrayList;
                DynamicClubBean parcelable;
                int i5 = i4;
                ShareUserSelectTabDialog shareUserSelectTabDialog = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = shareUserSelectTabDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("shareType") : 0);
                    case 1:
                        Bundle arguments2 = shareUserSelectTabDialog.getArguments();
                        return (arguments2 == null || (parcelableArrayList = arguments2.getParcelableArrayList("clubMembers")) == null) ? new ArrayList() : parcelableArrayList;
                    case 2:
                        Bundle arguments3 = shareUserSelectTabDialog.getArguments();
                        return (arguments3 == null || (parcelable = arguments3.getParcelable("clubBean")) == null) ? new DynamicClubBean(0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, (String) null, (String) null, (String) null, (String) null, 65535, (DefaultConstructorMarker) null) : parcelable;
                    default:
                        ArrayList arrayList = new ArrayList(4);
                        arrayList.add(new TabInfo(0, shareUserSelectTabDialog.getString(R.string.attention)));
                        arrayList.add(new TabInfo(1, shareUserSelectTabDialog.getString(R.string.friend)));
                        arrayList.add(new TabInfo(2, shareUserSelectTabDialog.getString(R.string.fan)));
                        arrayList.add(new TabInfo(3, shareUserSelectTabDialog.getString(R.string.more)));
                        return arrayList;
                }
            }
        });
        this.n = new ArrayList();
    }

    public final int U6() {
        return ((Number) this.j.getValue()).intValue();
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
        int iU6 = U6();
        ShareViewModel.Companion companion = ShareViewModel.Companion;
        if (iU6 == companion.getTYPE_CLUB_MANAGER() || iU6 == companion.getTYPE_CLUB_OWNER()) {
            fo3 fo3Var = this.i;
            if (fo3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            fo3Var.d.setText(R.string.club_managers_invite_tip);
        }
        int iU7 = U6();
        ta7 ta7Var = this.l;
        DynamicClubBean dynamicClubBean = (DynamicClubBean) ta7Var.getValue();
        ta7 ta7Var2 = this.k;
        ShareUserFragment shareUserFragmentL = cg9.L(iU7, 0, dynamicClubBean, (ArrayList) ta7Var2.getValue());
        ArrayList arrayList = this.n;
        arrayList.add(shareUserFragmentL);
        arrayList.add(cg9.L(U6(), 1, (DynamicClubBean) ta7Var.getValue(), (ArrayList) ta7Var2.getValue()));
        arrayList.add(cg9.L(U6(), 2, (DynamicClubBean) ta7Var.getValue(), (ArrayList) ta7Var2.getValue()));
        arrayList.add(cg9.L(U6(), 3, (DynamicClubBean) ta7Var.getValue(), (ArrayList) ta7Var2.getValue()));
        int i = 29;
        getChildFragmentManager().g0("ShareUserFragment_RESULT", this, new vda(this, i));
        fo3 fo3Var2 = this.i;
        if (fo3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        MagicIndicator magicIndicator = fo3Var2.c;
        r82 r82Var = new r82(requireContext());
        o82 o82Var = new o82((List) this.m.getValue());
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
        fo3Var3.e.setAdapter(new te((Fragment) this, i));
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
        fo3Var5.b.setOnClickListener(new View.OnClickListener() { // from class: gtb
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
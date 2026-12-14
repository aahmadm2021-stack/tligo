package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import defpackage.nf;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor)
 */
public final class ModifyUserInfoActivity extends BaseMvpActivity<c66, MinePresenter> implements c66, TextWatcher {
    public static final /* synthetic */ int i = 0;
    public nf d;
    public final Pattern c = Pattern.compile("|\t|\r|\n");
    public int e = 3;
    public final int f = 30;
    public final int g = 60;
    public int h = 30;

    public final void onCreate(Bundle bundle) {
        int length;
        super.onCreate(bundle);
        nf nfVarInflate = nf.inflate(getLayoutInflater());
        nfVarInflate.getClass();
        this.d = nfVarInflate;
        setContentView(nfVarInflate.getRoot());
        this.e = getIntent().getIntExtra("type", 3);
        nf nfVar = this.d;
        if (nfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = nfVar.d;
        appToolBar.getClass();
        back(appToolBar);
        nf nfVar2 = this.d;
        if (nfVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        nfVar2.d.setOnRightBtnClickListener(new jl8(this));
        UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
        int i2 = this.e;
        if (i2 != 3) {
            if (i2 != 4) {
                return;
            }
            nf nfVar3 = this.d;
            if (nfVar3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            nfVar3.d.setTitle(R.string.signature);
            nf nfVar4 = this.d;
            if (nfVar4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            AppCompatEditText appCompatEditText = nfVar4.a;
            int i3 = this.g;
            appCompatEditText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(i3)});
            this.h = i3;
            String str = currentUserInfo != null ? currentUserInfo.userDesc : null;
            nf nfVar5 = this.d;
            if (nfVar5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            nfVar5.a.addTextChangedListener(this);
            nf nfVar6 = this.d;
            if (nfVar6 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            TextView textView = nfVar6.e;
            length = str != null ? str.length() : 0;
            textView.setText(length + "/" + this.h);
            if (str == null || str.length() == 0) {
                return;
            }
            nf nfVar7 = this.d;
            if (nfVar7 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            nfVar7.a.setText(str);
            try {
                ura uraVar = Result.Companion;
                nf nfVar8 = this.d;
                if (nfVar8 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                nfVar8.a.setSelection(str.length());
                Result.constructor-impl(Unit.a);
                return;
            } catch (Throwable th) {
                ura uraVar2 = Result.Companion;
                Result.constructor-impl(new Result.Failure(th));
                return;
            }
        }
        nf nfVar9 = this.d;
        if (nfVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        nfVar9.d.setTitle(R.string.nick);
        nf nfVar10 = this.d;
        if (nfVar10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(nfVar10.a);
        nf nfVar11 = this.d;
        if (nfVar11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(nfVar11.b);
        nf nfVar12 = this.d;
        if (nfVar12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = nfVar12.b;
        int i4 = this.f;
        appCompatEditText2.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(i4)});
        this.h = i4;
        String str2 = currentUserInfo != null ? currentUserInfo.nick : null;
        nf nfVar13 = this.d;
        if (nfVar13 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        nfVar13.b.addTextChangedListener(this);
        nf nfVar14 = this.d;
        if (nfVar14 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        TextView textView2 = nfVar14.e;
        length = str2 != null ? str2.length() : 0;
        textView2.setText(length + "/" + this.h);
        if (str2 == null || str2.length() == 0) {
            return;
        }
        nf nfVar15 = this.d;
        if (nfVar15 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        nfVar15.b.setText(str2);
        try {
            ura uraVar3 = Result.Companion;
            nf nfVar16 = this.d;
            if (nfVar16 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            nfVar16.b.setSelection(str2.length());
            Result.constructor-impl(Unit.a);
        } catch (Throwable th2) {
            ura uraVar4 = Result.Companion;
            Result.constructor-impl(new Result.Failure(th2));
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        nf nfVar = this.d;
        if (nfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        nfVar.b.removeTextChangedListener(this);
        nf nfVar2 = this.d;
        if (nfVar2 != null) {
            nfVar2.a.removeTextChangedListener(this);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        nf nfVar = this.d;
        if (nfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        TextView textView = nfVar.e;
        Integer numValueOf = charSequence != null ? Integer.valueOf(charSequence.length()) : null;
        textView.setText(numValueOf + "/" + this.h);
    }

    public final void afterTextChanged(Editable editable) {
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }

    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
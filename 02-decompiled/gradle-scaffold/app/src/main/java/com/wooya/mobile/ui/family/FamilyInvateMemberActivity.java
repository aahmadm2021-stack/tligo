package com.wooya.mobile.ui.family;

import com.wooya.mobile.R;

import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.FragmentExtKt;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.wooya.mobile.base.activity.BaseActivity;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.family.FamilyInvateMemberActivity;
import com.wooya.mobile.ui.family.fragment.FamilyInvateMemberListFragment;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import defpackage.gs7;
import defpackage.iee;
import defpackage.iy1;
import defpackage.n82;
import defpackage.o82;
import defpackage.sq2;
import defpackage.te;
import defpackage.ud;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(BaseMvpPresenter.class)
public final class FamilyInvateMemberActivity extends BaseActivity<h66, BaseMvpPresenter<h66>> implements h66, n82, TextWatcher {
    public static final /* synthetic */ int i = 0;
    public ud d;
    public final ta7 e;
    public final ta7 f;
    public final ArrayList g;
    public FamilyInvateMemberListFragment h;

    public FamilyInvateMemberActivity() {
        final int i2 = 0;
        Function0 function0 = new Function0(this) { // from class: hs4
            public final /* synthetic */ FamilyInvateMemberActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                FamilyInvateMemberActivity familyInvateMemberActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = FamilyInvateMemberActivity.i;
                        return Long.valueOf(familyInvateMemberActivity.getIntent().getLongExtra("fId", 0L));
                    default:
                        int i5 = FamilyInvateMemberActivity.i;
                        ArrayList arrayList = new ArrayList(4);
                        arrayList.add(new TabInfo(0, familyInvateMemberActivity.getString(R.string.latest_contact)));
                        arrayList.add(new TabInfo(1, familyInvateMemberActivity.getString(R.string.friend)));
                        arrayList.add(new TabInfo(2, familyInvateMemberActivity.getString(R.string.fan)));
                        return arrayList;
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.e = kotlin.a.a(lazyThreadSafetyMode, function0);
        final int i3 = 1;
        this.f = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: hs4
            public final /* synthetic */ FamilyInvateMemberActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                FamilyInvateMemberActivity familyInvateMemberActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = FamilyInvateMemberActivity.i;
                        return Long.valueOf(familyInvateMemberActivity.getIntent().getLongExtra("fId", 0L));
                    default:
                        int i6 = FamilyInvateMemberActivity.i;
                        ArrayList arrayList = new ArrayList(4);
                        arrayList.add(new TabInfo(0, familyInvateMemberActivity.getString(R.string.latest_contact)));
                        arrayList.add(new TabInfo(1, familyInvateMemberActivity.getString(R.string.friend)));
                        arrayList.add(new TabInfo(2, familyInvateMemberActivity.getString(R.string.fan)));
                        return arrayList;
                }
            }
        });
        this.g = new ArrayList();
    }

    @Override // defpackage.n82
    public final void c(int i2) {
        ud udVar = this.d;
        if (udVar != null) {
            udVar.g.setCurrentItem(i2, true);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ud udVarInflate = ud.inflate(getLayoutInflater());
        udVarInflate.getClass();
        this.d = udVarInflate;
        setContentView(udVarInflate.a);
        FamilyInvateMemberListFragment familyInvateMemberListFragment = (FamilyInvateMemberListFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f0");
        ta7 ta7Var = this.e;
        if (familyInvateMemberListFragment == null) {
            long jLongValue = ((Number) ta7Var.getValue()).longValue();
            familyInvateMemberListFragment = new FamilyInvateMemberListFragment();
            familyInvateMemberListFragment.setArguments(gs7.g(1, "fId", "type", jLongValue));
        }
        ArrayList arrayList = this.g;
        arrayList.add(familyInvateMemberListFragment);
        FamilyInvateMemberListFragment familyInvateMemberListFragment2 = (FamilyInvateMemberListFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f1");
        int i2 = 2;
        if (familyInvateMemberListFragment2 == null) {
            long jLongValue2 = ((Number) ta7Var.getValue()).longValue();
            familyInvateMemberListFragment2 = new FamilyInvateMemberListFragment();
            familyInvateMemberListFragment2.setArguments(gs7.g(2, "fId", "type", jLongValue2));
        }
        arrayList.add(familyInvateMemberListFragment2);
        FamilyInvateMemberListFragment familyInvateMemberListFragment3 = (FamilyInvateMemberListFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f2");
        if (familyInvateMemberListFragment3 == null) {
            long jLongValue3 = ((Number) ta7Var.getValue()).longValue();
            familyInvateMemberListFragment3 = new FamilyInvateMemberListFragment();
            familyInvateMemberListFragment3.setArguments(gs7.g(3, "fId", "type", jLongValue3));
        }
        arrayList.add(familyInvateMemberListFragment3);
        ud udVar = this.d;
        if (udVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        MagicIndicator magicIndicator = udVar.f;
        r82 r82Var = new r82(this);
        o82 o82Var = new o82((List) this.f.getValue());
        o82Var.l = this;
        o82Var.d = R.color.color_999999;
        o82Var.f = R.color.mm_theme;
        o82Var.e = R.color.color_333333;
        o82Var.k = Typeface.DEFAULT_BOLD;
        r82Var.setAdjustMode(false);
        o82Var.c = 12.0f;
        o82Var.g = 10.0f;
        o82Var.h = 4.0f;
        o82Var.j = 16;
        r82Var.setAdapter(o82Var);
        magicIndicator.setNavigator(r82Var);
        ud udVar2 = this.d;
        if (udVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        udVar2.g.setAdapter(new te((AppCompatActivity) this, 18));
        ud udVar3 = this.d;
        if (udVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        iee.b(udVar3.f, udVar3.g);
        ud udVar4 = this.d;
        if (udVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        udVar4.g.setOffscreenPageLimit(arrayList.size());
        ud udVar5 = this.d;
        if (udVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        udVar5.e.setOnClickListener(new View.OnClickListener() { // from class: gs4
            public final void onClick(View view) {
                int i3 = FamilyInvateMemberActivity.i;
                this.a.finish();
            }
        });
        ud udVar6 = this.d;
        if (udVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        udVar6.d.setOnEditorActionListener(new iy1(this, i2));
        ud udVar7 = this.d;
        if (udVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(udVar7.b, new sq2(this, 23));
        ud udVar8 = this.d;
        if (udVar8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        udVar8.d.addTextChangedListener(this);
        FamilyInvateMemberListFragment familyInvateMemberListFragment4 = (FamilyInvateMemberListFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "FamilyInvateMemberListFragment");
        if (familyInvateMemberListFragment4 == null) {
            long jLongValue4 = ((Number) ta7Var.getValue()).longValue();
            FamilyInvateMemberListFragment familyInvateMemberListFragment5 = new FamilyInvateMemberListFragment();
            familyInvateMemberListFragment5.setArguments(gs7.g(4, "fId", "type", jLongValue4));
            familyInvateMemberListFragment4 = familyInvateMemberListFragment5;
        }
        this.h = familyInvateMemberListFragment4;
        a0 supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.a aVarF = zk3.f(supportFragmentManager, supportFragmentManager);
        FamilyInvateMemberListFragment familyInvateMemberListFragment6 = this.h;
        familyInvateMemberListFragment6.getClass();
        aVarF.d(R.id.flSearch, familyInvateMemberListFragment6, "FamilyInvateMemberListFragment", 1);
        aVarF.i(true, true);
    }

    public final void onDestroy() {
        ud udVar = this.d;
        if (udVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        EditText editText = udVar.d;
        Object systemService = getSystemService("input_method");
        systemService.getClass();
        ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        ud udVar2 = this.d;
        if (udVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        udVar2.d.removeTextChangedListener(this);
        super.onDestroy();
    }

    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        if (TextUtils.isEmpty(charSequence)) {
            ud udVar = this.d;
            if (udVar != null) {
                CommonViewExtKt.setGone(udVar.c);
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
    }

    public final void s1() {
        ud udVar = this.d;
        if (udVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        EditText editText = udVar.d;
        Object systemService = getSystemService("input_method");
        systemService.getClass();
        ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        ud udVar2 = this.d;
        if (udVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        String string = udVar2.d.getText().toString();
        boolean zIsEmpty = TextUtils.isEmpty(string);
        ud udVar3 = this.d;
        if (zIsEmpty) {
            if (udVar3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(udVar3.c);
            FamilyInvateMemberListFragment familyInvateMemberListFragment = this.h;
            if (familyInvateMemberListFragment != null) {
                familyInvateMemberListFragment.i = string;
                if (!TextUtils.isEmpty(string)) {
                    familyInvateMemberListFragment.R1();
                    return;
                } else {
                    ((BaseMvpListFragment) familyInvateMemberListFragment).e = 1;
                    familyInvateMemberListFragment.T6(new ArrayList());
                    return;
                }
            }
            return;
        }
        if (udVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(udVar3.c);
        FamilyInvateMemberListFragment familyInvateMemberListFragment2 = this.h;
        if (familyInvateMemberListFragment2 != null) {
            familyInvateMemberListFragment2.i = string;
            if (!TextUtils.isEmpty(string)) {
                familyInvateMemberListFragment2.R1();
            } else {
                ((BaseMvpListFragment) familyInvateMemberListFragment2).e = 1;
                familyInvateMemberListFragment2.T6(new ArrayList());
            }
        }
    }

    public final void afterTextChanged(Editable editable) {
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }

    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
package com.wooya.mobile.ui.login.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.presenter.login.ILoginMvpView;
import com.wooya.mobile.presenter.login.LoginPresenter;
import com.wooya.mobile.ui.login.activity.SelectCountryActivity;
import com.wooya.mobile.ui.login.adapter.SelectCountryAdapter;
import defpackage.iy1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(LoginPresenter.class)
public final class SelectCountryActivity extends BaseMvpListActivity<SelectCountryAdapter, ILoginMvpView, LoginPresenter> implements ILoginMvpView {
    public static final /* synthetic */ int k = 0;
    public List i;
    public EditText j;

    public static boolean v2(String str, String str2) {
        if (str == null) {
            return false;
        }
        return StringsKt.D(str, str2, true);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new SelectCountryAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        ((SelectCountryAdapter) this.c).setOnItemClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void M1() {
        EditText editTextFindViewById = findViewById(R.id.et_search);
        editTextFindViewById.getClass();
        EditText editText = editTextFindViewById;
        this.j = editText;
        editText.setOnEditorActionListener(new iy1(this, 9));
        findViewById(R.id.bt_search).setOnClickListener(new View.OnClickListener() { // from class: fib
            public final void onClick(View view) {
                SelectCountryActivity selectCountryActivity = this.a;
                EditText editText2 = selectCountryActivity.j;
                if (editText2 == null) {
                    Intrinsics.h("etSearch");
                    throw null;
                }
                Editable text = editText2.getText();
                selectCountryActivity.x2(text != null ? text.toString() : null);
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void P1() {
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.access_countrypage);
        CoroutineScopeExtKt.launchIo$default(d60.v(AppViewModel.Companion.get()), (dp2) null, new SelectCountryActivity$getCountryInfoList$1(this, null), 1, (Object) null);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        CoroutineScopeExtKt.launchIo$default(d60.v(AppViewModel.Companion.get()), (dp2) null, new SelectCountryActivity$getCountryInfoList$1(this, null), 1, (Object) null);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean o1() {
        return false;
    }

    public final void onGetCountryListResult(List list) {
        this.i = list;
        d1(list);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CountryInfo countryInfo;
        List data = ((SelectCountryAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (countryInfo = (CountryInfo) data.get(i)) == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("selectedCountry", countryInfo);
        setResult(-1, intent);
        finish();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onReloadData() {
        getMvpPresenter().getCountryList();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.please_select_country);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_layout_select_country;
    }

    public final void x2(String str) {
        ArrayList arrayList;
        if (str == null || str.length() == 0) {
            d1(this.i);
            return;
        }
        List list = this.i;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                CountryInfo countryInfo = (CountryInfo) obj;
                if (v2(countryInfo.getCountryName(), str) || v2(countryInfo.getCountryNameAr(), str) || v2(countryInfo.getCountryNameCn(), str) || v2(countryInfo.getCountryNameVi(), str) || v2(countryInfo.getCountryNameIn(), str) || v2(countryInfo.getCountryNameEs(), str) || v2(countryInfo.getCountryNameTw(), str) || v2(countryInfo.getCountryNamePt(), str) || v2(countryInfo.getCountryNameTh(), str) || v2(countryInfo.getCountryCode(), str)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        d1(arrayList);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
package com.wooya.mobile.ui.family;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.family.FamilyMemberBean;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.family.FamilyLeaderChangeActivity;
import com.wooya.mobile.ui.family.adapter.FamilyMembersOpAdapter;
import com.wooya.mobile.ui.family.presenter.FamilyPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.cq3;
import defpackage.d24;
import defpackage.iy1;
import defpackage.l56;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@ev2(FamilyPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 * Domain Role Signals: FamilyMemberBean, FamilyLeaderChangeActivity, FamilyMembersOpAdapter, familyMembersOpAdapter, familyLeaderChangeActivity, familyMemberBean
 * Key Role Branches:
 *   - L149 [Family / Club Role]: if (familyMemberBean == null) {
 *   - L166 [Family / Club Role]: if (familyMemberBean == null) {
 */
public final class FamilyLeaderChangeActivity extends BaseMvpListActivity<FamilyMembersOpAdapter, l56, FamilyPresenter> implements l56 {
    public static final /* synthetic */ int m = 0;
    public final ta7 i = kotlin.a.b(new d24(this, 23));
    public String j;
    public EditText k;
    public TextView l;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        FamilyMembersOpAdapter familyMembersOpAdapter = new FamilyMembersOpAdapter(1, 1);
        familyMembersOpAdapter.setOnItemClickListener(this);
        familyMembersOpAdapter.setOnItemChildClickListener(this);
        return familyMembersOpAdapter;
    }

    @Override // defpackage.l56
    public final void L6() {
        AppViewModel.Companion.get().updateFamily(3);
        finish();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().c(this.e, this.j, v2());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        showLoading(0, 0);
        getMvpPresenter().c(this.e, this.j, v2());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EditText editTextFindViewById = findViewById(R.id.input_edit);
        editTextFindViewById.getClass();
        this.k = editTextFindViewById;
        TextView textViewFindViewById = findViewById(R.id.btSearch);
        textViewFindViewById.getClass();
        this.l = textViewFindViewById;
        EditText editText = this.k;
        if (editText == null) {
            Intrinsics.h("inputEdit");
            throw null;
        }
        editText.setOnEditorActionListener(new iy1(this, 3));
        TextView textView = this.l;
        if (textView == null) {
            Intrinsics.h("btSearch");
            throw null;
        }
        final int i = 0;
        CommonViewExtKt.setOneClickListener(textView, new Function1(this) { // from class: ls4
            public final /* synthetic */ FamilyLeaderChangeActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i2 = i;
                FamilyLeaderChangeActivity familyLeaderChangeActivity = this.b;
                View view = (View) obj;
                switch (i2) {
                    case 0:
                        int i3 = FamilyLeaderChangeActivity.m;
                        view.getClass();
                        familyLeaderChangeActivity.x2();
                        break;
                    default:
                        int i4 = FamilyLeaderChangeActivity.m;
                        view.getClass();
                        familyLeaderChangeActivity.finish();
                        break;
                }
                return Unit.a;
            }
        });
        final int i2 = 1;
        CommonViewExtKt.setOneClickListener(findViewById(R.id.iv_back), new Function1(this) { // from class: ls4
            public final /* synthetic */ FamilyLeaderChangeActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i3 = i2;
                FamilyLeaderChangeActivity familyLeaderChangeActivity = this.b;
                View view = (View) obj;
                switch (i3) {
                    case 0:
                        int i4 = FamilyLeaderChangeActivity.m;
                        view.getClass();
                        familyLeaderChangeActivity.x2();
                        break;
                    default:
                        int i5 = FamilyLeaderChangeActivity.m;
                        view.getClass();
                        familyLeaderChangeActivity.finish();
                        break;
                }
                return Unit.a;
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        jm3 dialogManager;
        baseQuickAdapter.getClass();
        List data = baseQuickAdapter.getData();
        data.getClass();
        Object objN = CollectionsKt.N(i, data);
        FamilyMemberBean familyMemberBean = objN instanceof FamilyMemberBean ? (FamilyMemberBean) objN : null;
        if (familyMemberBean == null) { // [ROLE: Family / Club Role]
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.btLeaderChange || (dialogManager = getDialogManager()) == null) {
            return;
        }
        dialogManager.m(getString(familyMemberBean.getRoleStatus() == 2 ? R.string.family_leader_change_tip2 : R.string.family_leader_change_tip), true, new cq3(12, this, familyMemberBean));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        baseQuickAdapter.getClass();
        List data = baseQuickAdapter.getData();
        data.getClass();
        Object objN = CollectionsKt.N(i, data);
        FamilyMemberBean familyMemberBean = objN instanceof FamilyMemberBean ? (FamilyMemberBean) objN : null;
        if (familyMemberBean == null) { // [ROLE: Family / Club Role]
            return;
        }
        long uid = familyMemberBean.getUid();
        Intent intent = new Intent(this, UserInfoActivity.class);
        intent.putExtra("USER_ID", uid);
        startActivity(intent);
    }

    @Override // defpackage.l56
    public final void q6(List list) {
        d1(list);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_family_set_leader;
    }

    public final long v2() {
        return ((Number) this.i.getValue()).longValue();
    }

    public final void x2() {
        EditText editText = this.k;
        if (editText == null) {
            Intrinsics.h("inputEdit");
            throw null;
        }
        Object systemService = getSystemService("input_method");
        systemService.getClass();
        ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        EditText editText2 = this.k;
        if (editText2 == null) {
            Intrinsics.h("inputEdit");
            throw null;
        }
        String string = editText2.getText().toString();
        this.e = 1;
        this.j = string;
        if (TextUtils.isEmpty(string)) {
            getMvpPresenter().c(this.e, null, v2());
        } else {
            getMvpPresenter().c(this.e, this.j, v2());
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
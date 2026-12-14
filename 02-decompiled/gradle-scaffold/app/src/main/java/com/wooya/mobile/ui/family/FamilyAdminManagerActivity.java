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
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.family.FamilyMemberBean;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.family.FamilyAdminManagerActivity;
import com.wooya.mobile.ui.family.adapter.FamilyMembersOpAdapter;
import com.wooya.mobile.ui.family.presenter.FamilyPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.iy1;
import defpackage.l56;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@ev2(FamilyPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 * Domain Role Signals: FamilyMemberBean, FamilyAdminManagerActivity, FamilyMembersOpAdapter, familyAdminManagerActivity, familyMembersOpAdapter, familyMemberBean
 * Key Role Branches:
 *   - L194 [Family / Club Role]: if (familyMemberBean == null) {
 *   - L337 [Family / Club Role]: if (familyMemberBean == null) {
 *   - L384 [Family / Club Role]: if (familyMemberBean == null) {
 */
public final class FamilyAdminManagerActivity extends BaseMvpListActivity<FamilyMembersOpAdapter, l56, FamilyPresenter> implements l56 {
    public static final /* synthetic */ int n = 0;
    public final ta7 i;
    public final ta7 j;
    public EditText k;
    public TextView l;
    public String m;

    public FamilyAdminManagerActivity() {
        final int i = 0;
        this.i = kotlin.a.b(new Function0(this) { // from class: hr4
            public final /* synthetic */ FamilyAdminManagerActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                FamilyAdminManagerActivity familyAdminManagerActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = FamilyAdminManagerActivity.n;
                        return Long.valueOf(familyAdminManagerActivity.getIntent().getLongExtra("fId", 0L));
                    default:
                        int i4 = FamilyAdminManagerActivity.n;
                        return Integer.valueOf(familyAdminManagerActivity.getIntent().getIntExtra("myRole", 0));
                }
            }
        });
        final int i2 = 1;
        this.j = kotlin.a.b(new Function0(this) { // from class: hr4
            public final /* synthetic */ FamilyAdminManagerActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                FamilyAdminManagerActivity familyAdminManagerActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = FamilyAdminManagerActivity.n;
                        return Long.valueOf(familyAdminManagerActivity.getIntent().getLongExtra("fId", 0L));
                    default:
                        int i5 = FamilyAdminManagerActivity.n;
                        return Integer.valueOf(familyAdminManagerActivity.getIntent().getIntExtra("myRole", 0));
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        FamilyMembersOpAdapter familyMembersOpAdapter = new FamilyMembersOpAdapter(2, ((Number) this.j.getValue()).intValue());
        familyMembersOpAdapter.setOnItemClickListener(this);
        familyMembersOpAdapter.setOnItemChildClickListener(this);
        return familyMembersOpAdapter;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().b(this.e, this.m, v2());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        showLoading(0, 0);
        getMvpPresenter().b(this.e, this.m, v2());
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
        final int i = 1;
        editText.setOnEditorActionListener(new iy1(this, i));
        TextView textView = this.l;
        if (textView == null) {
            Intrinsics.h("btSearch");
            throw null;
        }
        final int i2 = 0;
        CommonViewExtKt.setOneClickListener(textView, new Function1(this) { // from class: ir4
            public final /* synthetic */ FamilyAdminManagerActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i3 = i2;
                FamilyAdminManagerActivity familyAdminManagerActivity = this.b;
                View view = (View) obj;
                switch (i3) {
                    case 0:
                        int i4 = FamilyAdminManagerActivity.n;
                        view.getClass();
                        familyAdminManagerActivity.x2();
                        break;
                    default:
                        int i5 = FamilyAdminManagerActivity.n;
                        view.getClass();
                        familyAdminManagerActivity.finish();
                        break;
                }
                return Unit.a;
            }
        });
        CommonViewExtKt.setOneClickListener(findViewById(R.id.iv_back), new Function1(this) { // from class: ir4
            public final /* synthetic */ FamilyAdminManagerActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i3 = i;
                FamilyAdminManagerActivity familyAdminManagerActivity = this.b;
                View view = (View) obj;
                switch (i3) {
                    case 0:
                        int i4 = FamilyAdminManagerActivity.n;
                        view.getClass();
                        familyAdminManagerActivity.x2();
                        break;
                    default:
                        int i5 = FamilyAdminManagerActivity.n;
                        view.getClass();
                        familyAdminManagerActivity.finish();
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
        final FamilyMemberBean familyMemberBean = objN instanceof FamilyMemberBean ? (FamilyMemberBean) objN : null;
        if (familyMemberBean == null) { // [ROLE: Family / Club Role]
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        final int i2 = 1;
        if (numValueOf != null && numValueOf.intValue() == R.id.btManagerRemove) {
            jm3 dialogManager2 = getDialogManager();
            if (dialogManager2 != null) {
                final int i3 = 0;
                dialogManager2.m(getString(R.string.family_manager_change_tip), true, new hm3(this) { // from class: jr4
                    public final /* synthetic */ FamilyAdminManagerActivity b;

                    {
                        this.b = this;
                    }

                    public final void onOk() {
                        int i4 = i3;
                        FamilyMemberBean familyMemberBean2 = familyMemberBean;
                        FamilyAdminManagerActivity familyAdminManagerActivity = this.b;
                        switch (i4) {
                            case 0:
                                int i5 = FamilyAdminManagerActivity.n;
                                jm3 dialogManager3 = familyAdminManagerActivity.getDialogManager();
                                if (dialogManager3 != null) {
                                    dialogManager3.p();
                                }
                                familyAdminManagerActivity.getMvpPresenter().m(familyAdminManagerActivity.v2(), familyMemberBean2.getUid());
                                break;
                            default:
                                int i6 = FamilyAdminManagerActivity.n;
                                jm3 dialogManager4 = familyAdminManagerActivity.getDialogManager();
                                if (dialogManager4 != null) {
                                    dialogManager4.p();
                                }
                                final FamilyPresenter mvpPresenter = familyAdminManagerActivity.getMvpPresenter();
                                long jV2 = familyAdminManagerActivity.v2();
                                final long uid = familyMemberBean2.getUid();
                                rt4 rt4VarK = mvpPresenter.k();
                                HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.family.presenter.FamilyPresenter$appointmentDeputyPatriarch$1
                                    public final void onFailure(int i7, String str) {
                                        SingleToastUtil.showToast(str);
                                    }

                                    public final void onFinish() {
                                        l56 l56Var = (l56) mvpPresenter.getMvpView();
                                        if (l56Var != null) {
                                            l56Var.dismissDialog();
                                        }
                                    }

                                    public final void onSuccess(String str, Object obj) {
                                        l56 l56Var = (l56) mvpPresenter.getMvpView();
                                        if (l56Var != null) {
                                            l56Var.s(uid);
                                        }
                                        SingleToastUtil.showToast(R.string.op_success);
                                    }
                                };
                                rt4VarK.getClass();
                                Map defaultParams = rt4VarK.getDefaultParams();
                                defaultParams.put("familyTeamId", String.valueOf(jV2));
                                defaultParams.put("beAppointmentUid", String.valueOf(uid));
                                rt4VarK.postRequest(UriProvider.appointmentDeputyPatriarch(), defaultParams, httpRequestCallBack);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.btLeaderChange || (dialogManager = getDialogManager()) == null) {
            return;
        }
        dialogManager.m(getString(R.string.family_manager_set_tip), true, new hm3(this) { // from class: jr4
            public final /* synthetic */ FamilyAdminManagerActivity b;

            {
                this.b = this;
            }

            public final void onOk() {
                int i4 = i2;
                FamilyMemberBean familyMemberBean2 = familyMemberBean;
                FamilyAdminManagerActivity familyAdminManagerActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = FamilyAdminManagerActivity.n;
                        jm3 dialogManager3 = familyAdminManagerActivity.getDialogManager();
                        if (dialogManager3 != null) {
                            dialogManager3.p();
                        }
                        familyAdminManagerActivity.getMvpPresenter().m(familyAdminManagerActivity.v2(), familyMemberBean2.getUid());
                        break;
                    default:
                        int i6 = FamilyAdminManagerActivity.n;
                        jm3 dialogManager4 = familyAdminManagerActivity.getDialogManager();
                        if (dialogManager4 != null) {
                            dialogManager4.p();
                        }
                        final FamilyPresenter mvpPresenter = familyAdminManagerActivity.getMvpPresenter();
                        long jV2 = familyAdminManagerActivity.v2();
                        final long uid = familyMemberBean2.getUid();
                        rt4 rt4VarK = mvpPresenter.k();
                        HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.family.presenter.FamilyPresenter$appointmentDeputyPatriarch$1
                            public final void onFailure(int i7, String str) {
                                SingleToastUtil.showToast(str);
                            }

                            public final void onFinish() {
                                l56 l56Var = (l56) mvpPresenter.getMvpView();
                                if (l56Var != null) {
                                    l56Var.dismissDialog();
                                }
                            }

                            public final void onSuccess(String str, Object obj) {
                                l56 l56Var = (l56) mvpPresenter.getMvpView();
                                if (l56Var != null) {
                                    l56Var.s(uid);
                                }
                                SingleToastUtil.showToast(R.string.op_success);
                            }
                        };
                        rt4VarK.getClass();
                        Map defaultParams = rt4VarK.getDefaultParams();
                        defaultParams.put("familyTeamId", String.valueOf(jV2));
                        defaultParams.put("beAppointmentUid", String.valueOf(uid));
                        rt4VarK.postRequest(UriProvider.appointmentDeputyPatriarch(), defaultParams, httpRequestCallBack);
                        break;
                }
            }
        });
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

    @Override // defpackage.l56
    public final void r(long j) {
        if (fo2.c(IAuthCore.class).getCurrentUid() != j) {
            ((FamilyMembersOpAdapter) this.c).f(j);
        } else {
            AppViewModel.Companion.get().updateFamily(3);
            finish();
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.family_manager_add_again);
        string.getClass();
        return string;
    }

    @Override // defpackage.l56
    public final void s(long j) {
        Object next;
        AppViewModel.Companion.get().updateFamily(((Number) this.j.getValue()).intValue());
        FamilyMembersOpAdapter familyMembersOpAdapter = (FamilyMembersOpAdapter) this.c;
        List data = familyMembersOpAdapter.getData();
        data.getClass();
        Iterator it = data.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((FamilyMemberBean) next).getUid() != j);
        FamilyMemberBean familyMemberBean = (FamilyMemberBean) next;
        if (familyMemberBean == null) { // [ROLE: Family / Club Role]
            return;
        }
        familyMemberBean.setRoleStatus(2);
        List data2 = familyMembersOpAdapter.getData();
        data2.getClass();
        Iterator it2 = data2.iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            } else if (((FamilyMemberBean) it2.next()).getUid() == j) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            familyMembersOpAdapter.notifyItemChanged(i);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_family_set_admin;
    }

    public final long v2() {
        return ((Number) this.i.getValue()).longValue();
    }

    @Override // defpackage.l56
    public final void x(long j) {
        ((FamilyMembersOpAdapter) this.c).e(j);
        AppViewModel.Companion.get().updateFamily(((Number) this.j.getValue()).intValue());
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
        this.m = string;
        if (TextUtils.isEmpty(string)) {
            getMvpPresenter().b(this.e, null, v2());
        } else {
            getMvpPresenter().b(this.e, string, v2());
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
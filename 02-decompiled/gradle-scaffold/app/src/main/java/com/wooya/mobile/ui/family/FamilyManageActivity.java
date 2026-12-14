package com.wooya.mobile.ui.family;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jph.takephoto.app.TakePhotoFragmentDialog;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.team.TeamService;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.family.FamilyInfoBean;
import com.tongdaxing.xchat_core.family.FamilyManageBean;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.room.avroom.activity.TeamChatActivity;
import com.wooya.mobile.ui.family.FamilyManageActivity;
import com.wooya.mobile.ui.family.adapter.FamilyMangerAdapter;
import com.wooya.mobile.ui.family.dialog.FamilyBanDialog;
import com.wooya.mobile.ui.family.dialog.FamilyWarringDialog;
import com.wooya.mobile.ui.family.presenter.FamilyPresenter;
import com.wooya.mobile.ui.home.dialog.RoomCountryListDialog;
import defpackage.a34;
import defpackage.du4;
import defpackage.hf8;
import defpackage.iy1;
import defpackage.l56;
import defpackage.ns4;
import defpackage.os4;
import defpackage.qt4;
import defpackage.rt4;
import java.util.ArrayList;
import java.util.List;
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
 * Domain Role Signals: FamilyHomePageActivity
 */
public final class FamilyManageActivity extends BaseMvpListActivity<FamilyMangerAdapter, l56, FamilyPresenter> implements l56, wva, qt4 {
    public static final /* synthetic */ int B = 0;
    public final ta7 A;
    public EditText i;
    public TextView j;
    public TextView k;
    public TextView l;
    public ImageView m;
    public View n;
    public View o;
    public View p;
    public String q;
    public String r;
    public int s;
    public int t = 1;
    public CommonSelectPopupDialog u;
    public FamilyWarringDialog v;
    public FamilyBanDialog w;
    public ArrayList x;
    public a34 y;
    public final ta7 z;

    public FamilyManageActivity() {
        final int i = 1;
        final int i2 = 0;
        this.z = kotlin.a.b(new Function0(this) { // from class: qs4
            public final /* synthetic */ FamilyManageActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                FamilyManageActivity familyManageActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = FamilyManageActivity.B;
                        return new vs4(familyManageActivity);
                    default:
                        int i5 = FamilyManageActivity.B;
                        return new ts4(familyManageActivity);
                }
            }
        });
        this.A = kotlin.a.b(new Function0(this) { // from class: qs4
            public final /* synthetic */ FamilyManageActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i;
                FamilyManageActivity familyManageActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = FamilyManageActivity.B;
                        return new vs4(familyManageActivity);
                    default:
                        int i5 = FamilyManageActivity.B;
                        return new ts4(familyManageActivity);
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        FamilyMangerAdapter familyMangerAdapter = new FamilyMangerAdapter();
        familyMangerAdapter.setOnItemClickListener(this);
        familyMangerAdapter.setOnItemChildClickListener(this);
        return familyMangerAdapter;
    }

    public final void F3(CountryInfo countryInfo) {
        int countryId = countryInfo.getCountryId();
        ImageView imageView = this.m;
        if (countryId == -1) {
            if (imageView == null) {
                Intrinsics.h("ivCountry");
                throw null;
            }
            imageView.setImageResource(R.mipmap.ic_country_gloab13);
            this.r = null;
        } else {
            if (imageView == null) {
                Intrinsics.h("ivCountry");
                throw null;
            }
            ImgExtKt.loadNobleIcon(imageView, countryInfo.getCountryIcon());
            this.r = countryInfo.getCountryShort();
        }
        v2();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        ArrayList arrayList = this.x;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        getMvpPresenter().f(this.e, this.s, this.t, this.r, this.q);
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment, com.wooya.mobile.ui.family.dialog.FamilyBanDialog] */
    @Override // defpackage.qt4
    public final void V(long j, boolean z) {
        a34 a34Var = this.y;
        if (a34Var != null) {
            a34Var.d();
        }
        if (!z) {
            getMvpPresenter().familyOperator(0, null, null, j, du4.h);
            return;
        }
        TakePhotoFragmentDialog takePhotoFragmentDialog = this.w;
        if (takePhotoFragmentDialog != null) {
            takePhotoFragmentDialog.dismiss();
        }
        ?? familyBanDialog = new FamilyBanDialog();
        familyBanDialog.a = new ns4(this, j, 0);
        this.w = familyBanDialog;
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        familyBanDialog.show(supportFragmentManager, "FamilyBanDialog");
    }

    @Override // defpackage.qt4
    public final void W(long j) {
        a34 a34Var = this.y;
        if (a34Var != null) {
            a34Var.d();
        }
        CommonSelectPopupDialog commonSelectPopupDialog = this.u;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
        CommonSelectPopupDialog commonSelectPopupDialogA = du4.a(du4.e, null, new os4(this, j, 0));
        this.u = commonSelectPopupDialogA;
        commonSelectPopupDialogA.show(getSupportFragmentManager(), "showResetDialog");
    }

    @Override // defpackage.l56
    public final void familyOperatorFail() {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
    }

    @Override // defpackage.l56
    public final void familyOperatorSuccess(long j, int i) {
        if (i == 4 || i == 5 || i == 6) {
            getMvpPresenter().getFamilyInfo(j);
        } else if (i == du4.f) {
            ((FamilyMangerAdapter) this.c).e(j, true);
            TakePhotoFragmentDialog takePhotoFragmentDialog = this.w;
            if (takePhotoFragmentDialog != null) {
                takePhotoFragmentDialog.dismiss();
            }
        } else {
            int i2 = 0;
            if (i == du4.h) {
                ((FamilyMangerAdapter) this.c).e(j, false);
                TakePhotoFragmentDialog takePhotoFragmentDialog2 = this.w;
                if (takePhotoFragmentDialog2 != null) {
                    takePhotoFragmentDialog2.dismiss();
                }
            } else if (i == du4.g) {
                FamilyMangerAdapter familyMangerAdapter = (FamilyMangerAdapter) this.c;
                List data = familyMangerAdapter.getData();
                data.getClass();
                for (Object obj : data) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        y42.n();
                        throw null;
                    }
                    FamilyManageBean familyManageBean = (FamilyManageBean) obj;
                    if (familyManageBean.getId() == j) {
                        familyManageBean.setWarningTimes(familyManageBean.getWarningTimes() + 1);
                        familyManageBean.setStatus(2);
                        familyMangerAdapter.notifyItemChanged(i2);
                    }
                    i2 = i3;
                }
                TakePhotoFragmentDialog takePhotoFragmentDialog3 = this.v;
                if (takePhotoFragmentDialog3 != null) {
                    takePhotoFragmentDialog3.dismiss();
                }
            }
        }
        CommonSelectPopupDialog commonSelectPopupDialog = this.u;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
    }

    @Override // defpackage.l56
    public final void getFamilyInfoSuccess(FamilyInfoBean familyInfoBean) {
        if (familyInfoBean == null) {
            return;
        }
        FamilyMangerAdapter familyMangerAdapter = (FamilyMangerAdapter) this.c;
        familyMangerAdapter.getClass();
        List data = familyMangerAdapter.getData();
        data.getClass();
        int i = 0;
        for (Object obj : data) {
            int i2 = i + 1;
            if (i < 0) {
                y42.n();
                throw null;
            }
            FamilyManageBean familyManageBean = (FamilyManageBean) obj;
            if (familyManageBean.getId() == familyInfoBean.getFamilyTeamId()) {
                familyManageBean.setFamilyLogo(familyInfoBean.getFamilyLogo());
                familyManageBean.setFamilyName(familyInfoBean.getFamilyName());
                familyMangerAdapter.notifyItemChanged(i);
            }
            i = i2;
        }
    }

    @Override // defpackage.qt4
    public final void j0(long j) {
        a34 a34Var = this.y;
        if (a34Var != null) {
            a34Var.d();
        }
        CommonSelectPopupDialog commonSelectPopupDialog = this.u;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
        CommonSelectPopupDialog commonSelectPopupDialogA = du4.a(du4.c, null, new os4(this, j, 2));
        this.u = commonSelectPopupDialogA;
        commonSelectPopupDialogA.show(getSupportFragmentManager(), "showResetDialog");
    }

    @Override // defpackage.l56
    public final void k3(List list) {
        d1(list);
    }

    @Override // defpackage.qt4
    public final void m0(long j) {
        a34 a34Var = this.y;
        if (a34Var != null) {
            a34Var.d();
        }
        CommonSelectPopupDialog commonSelectPopupDialog = this.u;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new FamilyManageActivity$onResetPhoto$1(this, j, null), 1, (Object) null);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        ArrayList arrayList = this.x;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        showLoading(0, 0);
        getMvpPresenter().f(this.e, this.s, this.t, this.r, this.q);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.btCountry);
        viewFindViewById.getClass();
        this.n = viewFindViewById;
        TextView textViewFindViewById = findViewById(R.id.tvCount);
        textViewFindViewById.getClass();
        this.k = textViewFindViewById;
        TextView textViewFindViewById2 = findViewById(R.id.tvState);
        textViewFindViewById2.getClass();
        this.l = textViewFindViewById2;
        ImageView imageViewFindViewById = findViewById(R.id.ivCountry);
        imageViewFindViewById.getClass();
        this.m = imageViewFindViewById;
        View viewFindViewById2 = findViewById(R.id.btState);
        viewFindViewById2.getClass();
        this.o = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.btCount);
        viewFindViewById3.getClass();
        this.p = viewFindViewById3;
        EditText editTextFindViewById = findViewById(R.id.input_edit);
        editTextFindViewById.getClass();
        this.i = editTextFindViewById;
        TextView textViewFindViewById3 = findViewById(R.id.btSearch);
        textViewFindViewById3.getClass();
        this.j = textViewFindViewById3;
        EditText editText = this.i;
        if (editText == null) {
            Intrinsics.h("inputEdit");
            throw null;
        }
        final int i = 4;
        editText.setOnEditorActionListener(new iy1(this, i));
        TextView textView = this.j;
        if (textView == null) {
            Intrinsics.h("btSearch");
            throw null;
        }
        final int i2 = 0;
        CommonViewExtKt.setOneClickListener(textView, new Function1(this) { // from class: ps4
            public final /* synthetic */ FamilyManageActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i3 = i2;
                FamilyManageActivity familyManageActivity = this.b;
                View view = (View) obj;
                switch (i3) {
                    case 0:
                        int i4 = FamilyManageActivity.B;
                        view.getClass();
                        familyManageActivity.v2();
                        return Unit.a;
                    case 1:
                        int i5 = FamilyManageActivity.B;
                        view.getClass();
                        familyManageActivity.finish();
                        return Unit.a;
                    case 2:
                        int i6 = FamilyManageActivity.B;
                        view.getClass();
                        vs4 vs4Var = (vs4) familyManageActivity.z.getValue();
                        FamilyManageActivity familyManageActivity2 = vs4Var.t;
                        View view2 = familyManageActivity2.o;
                        if (view2 == null) {
                            Intrinsics.h("btState");
                            throw null;
                        }
                        CommonViewExtKt.setInvisible(view2);
                        View view3 = familyManageActivity2.o;
                        if (view3 != null) {
                            vs4Var.j(view3, 3, 3, 0, 0);
                            return Unit.a;
                        }
                        Intrinsics.h("btState");
                        throw null;
                    case 3:
                        int i7 = FamilyManageActivity.B;
                        view.getClass();
                        ts4 ts4Var = (ts4) familyManageActivity.A.getValue();
                        FamilyManageActivity familyManageActivity3 = ts4Var.t;
                        View view4 = familyManageActivity3.p;
                        if (view4 == null) {
                            Intrinsics.h("btCount");
                            throw null;
                        }
                        CommonViewExtKt.setInvisible(view4);
                        View view5 = familyManageActivity3.p;
                        if (view5 != null) {
                            ts4Var.j(view5, 3, 3, 0, 0);
                            return Unit.a;
                        }
                        Intrinsics.h("btCount");
                        throw null;
                    default:
                        int i8 = FamilyManageActivity.B;
                        view.getClass();
                        s6a s6aVar = RoomCountryListDialog.b;
                        ArrayList arrayList = familyManageActivity.x;
                        s6aVar.getClass();
                        RoomCountryListDialog roomCountryListDialog = new RoomCountryListDialog();
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelableArrayList("data", arrayList != null ? arrayList : null);
                        roomCountryListDialog.setArguments(bundle2);
                        roomCountryListDialog.a.setValue(roomCountryListDialog, RoomCountryListDialog.c[0], familyManageActivity);
                        familyManageActivity.showDialogFragment(roomCountryListDialog);
                        return Unit.a;
                }
            }
        });
        final int i3 = 1;
        CommonViewExtKt.setOneClickListener(findViewById(R.id.iv_back), new Function1(this) { // from class: ps4
            public final /* synthetic */ FamilyManageActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i4 = i3;
                FamilyManageActivity familyManageActivity = this.b;
                View view = (View) obj;
                switch (i4) {
                    case 0:
                        int i5 = FamilyManageActivity.B;
                        view.getClass();
                        familyManageActivity.v2();
                        return Unit.a;
                    case 1:
                        int i6 = FamilyManageActivity.B;
                        view.getClass();
                        familyManageActivity.finish();
                        return Unit.a;
                    case 2:
                        int i7 = FamilyManageActivity.B;
                        view.getClass();
                        vs4 vs4Var = (vs4) familyManageActivity.z.getValue();
                        FamilyManageActivity familyManageActivity2 = vs4Var.t;
                        View view2 = familyManageActivity2.o;
                        if (view2 == null) {
                            Intrinsics.h("btState");
                            throw null;
                        }
                        CommonViewExtKt.setInvisible(view2);
                        View view3 = familyManageActivity2.o;
                        if (view3 != null) {
                            vs4Var.j(view3, 3, 3, 0, 0);
                            return Unit.a;
                        }
                        Intrinsics.h("btState");
                        throw null;
                    case 3:
                        int i8 = FamilyManageActivity.B;
                        view.getClass();
                        ts4 ts4Var = (ts4) familyManageActivity.A.getValue();
                        FamilyManageActivity familyManageActivity3 = ts4Var.t;
                        View view4 = familyManageActivity3.p;
                        if (view4 == null) {
                            Intrinsics.h("btCount");
                            throw null;
                        }
                        CommonViewExtKt.setInvisible(view4);
                        View view5 = familyManageActivity3.p;
                        if (view5 != null) {
                            ts4Var.j(view5, 3, 3, 0, 0);
                            return Unit.a;
                        }
                        Intrinsics.h("btCount");
                        throw null;
                    default:
                        int i9 = FamilyManageActivity.B;
                        view.getClass();
                        s6a s6aVar = RoomCountryListDialog.b;
                        ArrayList arrayList = familyManageActivity.x;
                        s6aVar.getClass();
                        RoomCountryListDialog roomCountryListDialog = new RoomCountryListDialog();
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelableArrayList("data", arrayList != null ? arrayList : null);
                        roomCountryListDialog.setArguments(bundle2);
                        roomCountryListDialog.a.setValue(roomCountryListDialog, RoomCountryListDialog.c[0], familyManageActivity);
                        familyManageActivity.showDialogFragment(roomCountryListDialog);
                        return Unit.a;
                }
            }
        });
        View view = this.o;
        if (view == null) {
            Intrinsics.h("btState");
            throw null;
        }
        final int i4 = 2;
        CommonViewExtKt.setOneClickListener(view, new Function1(this) { // from class: ps4
            public final /* synthetic */ FamilyManageActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i5 = i4;
                FamilyManageActivity familyManageActivity = this.b;
                View view2 = (View) obj;
                switch (i5) {
                    case 0:
                        int i6 = FamilyManageActivity.B;
                        view2.getClass();
                        familyManageActivity.v2();
                        return Unit.a;
                    case 1:
                        int i7 = FamilyManageActivity.B;
                        view2.getClass();
                        familyManageActivity.finish();
                        return Unit.a;
                    case 2:
                        int i8 = FamilyManageActivity.B;
                        view2.getClass();
                        vs4 vs4Var = (vs4) familyManageActivity.z.getValue();
                        FamilyManageActivity familyManageActivity2 = vs4Var.t;
                        View view3 = familyManageActivity2.o;
                        if (view3 == null) {
                            Intrinsics.h("btState");
                            throw null;
                        }
                        CommonViewExtKt.setInvisible(view3);
                        View view4 = familyManageActivity2.o;
                        if (view4 != null) {
                            vs4Var.j(view4, 3, 3, 0, 0);
                            return Unit.a;
                        }
                        Intrinsics.h("btState");
                        throw null;
                    case 3:
                        int i9 = FamilyManageActivity.B;
                        view2.getClass();
                        ts4 ts4Var = (ts4) familyManageActivity.A.getValue();
                        FamilyManageActivity familyManageActivity3 = ts4Var.t;
                        View view5 = familyManageActivity3.p;
                        if (view5 == null) {
                            Intrinsics.h("btCount");
                            throw null;
                        }
                        CommonViewExtKt.setInvisible(view5);
                        View view6 = familyManageActivity3.p;
                        if (view6 != null) {
                            ts4Var.j(view6, 3, 3, 0, 0);
                            return Unit.a;
                        }
                        Intrinsics.h("btCount");
                        throw null;
                    default:
                        int i10 = FamilyManageActivity.B;
                        view2.getClass();
                        s6a s6aVar = RoomCountryListDialog.b;
                        ArrayList arrayList = familyManageActivity.x;
                        s6aVar.getClass();
                        RoomCountryListDialog roomCountryListDialog = new RoomCountryListDialog();
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelableArrayList("data", arrayList != null ? arrayList : null);
                        roomCountryListDialog.setArguments(bundle2);
                        roomCountryListDialog.a.setValue(roomCountryListDialog, RoomCountryListDialog.c[0], familyManageActivity);
                        familyManageActivity.showDialogFragment(roomCountryListDialog);
                        return Unit.a;
                }
            }
        });
        View view2 = this.p;
        if (view2 == null) {
            Intrinsics.h("btCount");
            throw null;
        }
        final int i5 = 3;
        CommonViewExtKt.setOneClickListener(view2, new Function1(this) { // from class: ps4
            public final /* synthetic */ FamilyManageActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i6 = i5;
                FamilyManageActivity familyManageActivity = this.b;
                View view3 = (View) obj;
                switch (i6) {
                    case 0:
                        int i7 = FamilyManageActivity.B;
                        view3.getClass();
                        familyManageActivity.v2();
                        return Unit.a;
                    case 1:
                        int i8 = FamilyManageActivity.B;
                        view3.getClass();
                        familyManageActivity.finish();
                        return Unit.a;
                    case 2:
                        int i9 = FamilyManageActivity.B;
                        view3.getClass();
                        vs4 vs4Var = (vs4) familyManageActivity.z.getValue();
                        FamilyManageActivity familyManageActivity2 = vs4Var.t;
                        View view4 = familyManageActivity2.o;
                        if (view4 == null) {
                            Intrinsics.h("btState");
                            throw null;
                        }
                        CommonViewExtKt.setInvisible(view4);
                        View view5 = familyManageActivity2.o;
                        if (view5 != null) {
                            vs4Var.j(view5, 3, 3, 0, 0);
                            return Unit.a;
                        }
                        Intrinsics.h("btState");
                        throw null;
                    case 3:
                        int i10 = FamilyManageActivity.B;
                        view3.getClass();
                        ts4 ts4Var = (ts4) familyManageActivity.A.getValue();
                        FamilyManageActivity familyManageActivity3 = ts4Var.t;
                        View view6 = familyManageActivity3.p;
                        if (view6 == null) {
                            Intrinsics.h("btCount");
                            throw null;
                        }
                        CommonViewExtKt.setInvisible(view6);
                        View view7 = familyManageActivity3.p;
                        if (view7 != null) {
                            ts4Var.j(view7, 3, 3, 0, 0);
                            return Unit.a;
                        }
                        Intrinsics.h("btCount");
                        throw null;
                    default:
                        int i11 = FamilyManageActivity.B;
                        view3.getClass();
                        s6a s6aVar = RoomCountryListDialog.b;
                        ArrayList arrayList = familyManageActivity.x;
                        s6aVar.getClass();
                        RoomCountryListDialog roomCountryListDialog = new RoomCountryListDialog();
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelableArrayList("data", arrayList != null ? arrayList : null);
                        roomCountryListDialog.setArguments(bundle2);
                        roomCountryListDialog.a.setValue(roomCountryListDialog, RoomCountryListDialog.c[0], familyManageActivity);
                        familyManageActivity.showDialogFragment(roomCountryListDialog);
                        return Unit.a;
                }
            }
        });
        View view3 = this.n;
        if (view3 == null) {
            Intrinsics.h("btCountry");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(view3, new Function1(this) { // from class: ps4
            public final /* synthetic */ FamilyManageActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i6 = i;
                FamilyManageActivity familyManageActivity = this.b;
                View view4 = (View) obj;
                switch (i6) {
                    case 0:
                        int i7 = FamilyManageActivity.B;
                        view4.getClass();
                        familyManageActivity.v2();
                        return Unit.a;
                    case 1:
                        int i8 = FamilyManageActivity.B;
                        view4.getClass();
                        familyManageActivity.finish();
                        return Unit.a;
                    case 2:
                        int i9 = FamilyManageActivity.B;
                        view4.getClass();
                        vs4 vs4Var = (vs4) familyManageActivity.z.getValue();
                        FamilyManageActivity familyManageActivity2 = vs4Var.t;
                        View view5 = familyManageActivity2.o;
                        if (view5 == null) {
                            Intrinsics.h("btState");
                            throw null;
                        }
                        CommonViewExtKt.setInvisible(view5);
                        View view6 = familyManageActivity2.o;
                        if (view6 != null) {
                            vs4Var.j(view6, 3, 3, 0, 0);
                            return Unit.a;
                        }
                        Intrinsics.h("btState");
                        throw null;
                    case 3:
                        int i10 = FamilyManageActivity.B;
                        view4.getClass();
                        ts4 ts4Var = (ts4) familyManageActivity.A.getValue();
                        FamilyManageActivity familyManageActivity3 = ts4Var.t;
                        View view7 = familyManageActivity3.p;
                        if (view7 == null) {
                            Intrinsics.h("btCount");
                            throw null;
                        }
                        CommonViewExtKt.setInvisible(view7);
                        View view8 = familyManageActivity3.p;
                        if (view8 != null) {
                            ts4Var.j(view8, 3, 3, 0, 0);
                            return Unit.a;
                        }
                        Intrinsics.h("btCount");
                        throw null;
                    default:
                        int i11 = FamilyManageActivity.B;
                        view4.getClass();
                        s6a s6aVar = RoomCountryListDialog.b;
                        ArrayList arrayList = familyManageActivity.x;
                        s6aVar.getClass();
                        RoomCountryListDialog roomCountryListDialog = new RoomCountryListDialog();
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelableArrayList("data", arrayList != null ? arrayList : null);
                        roomCountryListDialog.setArguments(bundle2);
                        roomCountryListDialog.a.setValue(roomCountryListDialog, RoomCountryListDialog.c[0], familyManageActivity);
                        familyManageActivity.showDialogFragment(roomCountryListDialog);
                        return Unit.a;
                }
            }
        });
        TextView textView2 = this.k;
        if (textView2 == null) {
            Intrinsics.h("tvCount");
            throw null;
        }
        textView2.setText(getString(R.string.dynamic_all));
        final FamilyPresenter mvpPresenter = getMvpPresenter();
        rt4 rt4VarK = mvpPresenter.k();
        HttpRequestCallBack<List<? extends CountryInfo>> httpRequestCallBack = new HttpRequestCallBack<List<? extends CountryInfo>>() { // from class: com.wooya.mobile.ui.family.presenter.FamilyPresenter$familyOfficialCountry$1
            public final void onFailure(int i6, String str) {
                l56 l56Var = (l56) mvpPresenter.getMvpView();
                if (l56Var != null) {
                    l56Var.v4(null);
                }
                SingleToastUtil.showToast(str);
            }

            public final void onFinish() {
                l56 l56Var = (l56) mvpPresenter.getMvpView();
                if (l56Var != null) {
                    l56Var.dismissDialog();
                }
            }

            public final void onSuccess(String str, Object obj) {
                List list = (List) obj;
                l56 l56Var = (l56) mvpPresenter.getMvpView();
                if (l56Var != null) {
                    l56Var.v4(list);
                }
            }
        };
        rt4VarK.getClass();
        rt4VarK.getRequest(UriProvider.familyOfficialCountry(), rt4VarK.getDefaultParams(), httpRequestCallBack);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data = ((FamilyMangerAdapter) this.c).getData();
        data.getClass();
        FamilyManageBean familyManageBean = (FamilyManageBean) CollectionsKt.N(i, data);
        if (familyManageBean == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.ivChat) {
            String nimTeamId = familyManageBean.getNimTeamId();
            long id = familyManageBean.getId();
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.p();
            }
            ((TeamService) NIMClient.getService(TeamService.class)).searchTeam(nimTeamId).setCallback(new hf8(2, id, this, nimTeamId));
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.ivHome) {
            int i2 = FamilyHomePageActivity.u;
            alb.u(this, familyManageBean.getId(), true);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.ivMore) {
            a34 a34Var = this.y;
            if (a34Var != null) {
                a34Var.d();
            }
            a34 a34Var2 = this.y;
            if (a34Var2 != null) {
                a34Var2.u = null;
            }
            a34 a34Var3 = new a34((Context) this, familyManageBean, true);
            this.y = a34Var3;
            a34Var3.u = this;
            int iN = n10.N(this);
            int[] iArr = {0, 0};
            view.getLocationOnScreen(iArr);
            int i3 = iN / 2;
            int i4 = iArr[1];
            a34 a34Var4 = this.y;
            if (i3 < i4) {
                if (a34Var4 != null) {
                    a34Var4.j(view, 1, 4, 0, 0);
                }
            } else if (a34Var4 != null) {
                a34Var4.j(view, 2, 4, 0, 0);
            }
        }
    }

    @Override // defpackage.qt4
    public final void p(long j) {
        a34 a34Var = this.y;
        if (a34Var != null) {
            a34Var.d();
        }
        CommonSelectPopupDialog commonSelectPopupDialog = this.u;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
        CommonSelectPopupDialog commonSelectPopupDialogA = du4.a(du4.d, null, new os4(this, j, 1));
        this.u = commonSelectPopupDialogA;
        commonSelectPopupDialogA.show(getSupportFragmentManager(), "showResetDialog");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment, com.wooya.mobile.ui.family.dialog.FamilyWarringDialog] */
    @Override // defpackage.qt4
    public final void p0(long j) {
        a34 a34Var = this.y;
        if (a34Var != null) {
            a34Var.d();
        }
        TakePhotoFragmentDialog takePhotoFragmentDialog = this.v;
        if (takePhotoFragmentDialog != null) {
            takePhotoFragmentDialog.dismiss();
        }
        ?? familyWarringDialog = new FamilyWarringDialog();
        familyWarringDialog.a = new ns4(this, j, 1);
        this.v = familyWarringDialog;
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        familyWarringDialog.show(supportFragmentManager, "FamilyWarringDialog");
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_family_manage;
    }

    public final void v2() {
        EditText editText = this.i;
        if (editText == null) {
            Intrinsics.h("inputEdit");
            throw null;
        }
        Object systemService = getSystemService("input_method");
        systemService.getClass();
        ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        EditText editText2 = this.i;
        if (editText2 == null) {
            Intrinsics.h("inputEdit");
            throw null;
        }
        String string = editText2.getText().toString();
        this.e = 1;
        this.q = string;
        getMvpPresenter().f(this.e, this.s, this.t, this.r, this.q);
        boolean zIsEmpty = TextUtils.isEmpty(this.q);
        View view = this.n;
        if (zIsEmpty) {
            if (view == null) {
                Intrinsics.h("btCountry");
                throw null;
            }
            CommonViewExtKt.setVisible(view);
            View view2 = this.o;
            if (view2 == null) {
                Intrinsics.h("btState");
                throw null;
            }
            CommonViewExtKt.setVisible(view2);
            View view3 = this.p;
            if (view3 != null) {
                CommonViewExtKt.setVisible(view3);
                return;
            } else {
                Intrinsics.h("btCount");
                throw null;
            }
        }
        if (view == null) {
            Intrinsics.h("btCountry");
            throw null;
        }
        CommonViewExtKt.setGone(view);
        View view4 = this.o;
        if (view4 == null) {
            Intrinsics.h("btState");
            throw null;
        }
        CommonViewExtKt.setGone(view4);
        View view5 = this.p;
        if (view5 != null) {
            CommonViewExtKt.setGone(view5);
        } else {
            Intrinsics.h("btCount");
            throw null;
        }
    }

    @Override // defpackage.l56
    public final void v4(List list) {
        if (list == null || list.isEmpty()) {
            d1(new ArrayList());
            return;
        }
        List listJ = CollectionsKt.J(list);
        this.x = listJ;
        if (!skd.g(listJ)) {
            listJ = null;
        }
        if (listJ != null) {
            CountryInfo countryInfo = new CountryInfo();
            countryInfo.setCountryId(-1);
            countryInfo.setCountryName(getString(R.string.dynamic_all));
            Unit unit = Unit.a;
            listJ.add(0, countryInfo);
        }
        m2();
    }

    @Override // defpackage.l56
    public final void z6(String str) {
        int i = TeamChatActivity.p;
        r1a.f(this, str, NimUIKit.INSTANCE.get_commonP2PSessionCustomization(), true, false);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }
}
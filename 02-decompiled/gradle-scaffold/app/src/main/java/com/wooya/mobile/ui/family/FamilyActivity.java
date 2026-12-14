package com.wooya.mobile.ui.family;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.family.FamilyInfoBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.activity.BaseActivity;
import com.wooya.mobile.ui.family.FamilyActivity;
import com.wooya.mobile.ui.family.FamilyCreateActivity;
import com.wooya.mobile.ui.family.FamilyHelpActivity;
import com.wooya.mobile.ui.family.FamilyHomePageActivity;
import com.wooya.mobile.ui.family.adapter.FamilyRecommendAdapter;
import com.wooya.mobile.ui.family.presenter.FamilyPresenter;
import com.wooya.mobile.ui.family.presenter.FamilyPresenter$disbandFamily$1;
import com.wooya.mobile.ui.family.presenter.FamilyPresenter$exitFamily$1;
import defpackage.cu4;
import defpackage.d24;
import defpackage.dr4;
import defpackage.l56;
import defpackage.sd;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@ev2(FamilyPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 * Domain Role Signals: FamilyHomePageActivity
 */
public final class FamilyActivity extends BaseActivity<l56, FamilyPresenter> implements l56 {
    public static final /* synthetic */ int j = 0;
    public sd d;
    public final boolean e;
    public final ta7 f;
    public FamilyInfoBean g;
    public int h;
    public final ug i;

    public FamilyActivity() {
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        int i = 0;
        this.e = cacheLoginUserInfo != null ? cacheLoginUserInfo.isOuterTube() : false;
        this.f = kotlin.a.b(new d24(this, 16));
        this.h = 1;
        this.i = registerForActivityResult(new tg(1), new dr4(this, i));
    }

    @Override // defpackage.l56
    public final void S0(FamilyInfoBean familyInfoBean) {
        int i;
        this.g = familyInfoBean;
        if (familyInfoBean == null || familyInfoBean.getFamilyId() == 0) {
            sd sdVar = this.d;
            if (sdVar == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sdVar.e);
            sd sdVar2 = this.d;
            if (sdVar2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(sdVar2.d);
            sd sdVar3 = this.d;
            if (sdVar3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sdVar3.r);
            sd sdVar4 = this.d;
            if (sdVar4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sdVar4.b);
            UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
            int i2 = cacheLoginUserInfo != null ? cacheLoginUserInfo.charmLevel : 0;
            UserInfo cacheLoginUserInfo2 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
            int i3 = cacheLoginUserInfo2 != null ? cacheLoginUserInfo2.videoRoomExperLevel : 0;
            if (i2 >= 15 || i3 >= 15) {
                sd sdVar5 = this.d;
                if (sdVar5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                sdVar5.b.setResourceOnlineId(R.string.ic_family_bt_free);
                sd sdVar6 = this.d;
                if (sdVar6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                sdVar6.r.setText(getString(R.string.family_create_by_free));
            } else {
                sd sdVar7 = this.d;
                if (sdVar7 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                sdVar7.b.setResourceOnlineId(R.string.ic_family_bt_coin);
                sd sdVar8 = this.d;
                if (sdVar8 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                sdVar8.r.setText(StringUtils.INSTANCE.toRichText(R.string.family_create_by_coin, y42.d(new String[]{"999"}), y42.d(new Integer[]{-203})));
            }
            getMvpPresenter().e(this.h);
            return;
        }
        int status = familyInfoBean.getStatus();
        sd sdVar9 = this.d;
        if (status == 3) {
            if (sdVar9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGray(sdVar9.c, true);
            sd sdVar10 = this.d;
            if (sdVar10 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sdVar10.h);
            sd sdVar11 = this.d;
            if (sdVar11 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sdVar11.j);
            sd sdVar12 = this.d;
            if (sdVar12 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(sdVar12.l);
            sd sdVar13 = this.d;
            if (sdVar13 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sdVar13.j);
            int roleStatus = familyInfoBean.getRoleStatus();
            sd sdVar14 = this.d;
            if (roleStatus == 1) {
                if (sdVar14 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                sdVar14.j.setText(R.string.family_disband);
            } else {
                if (sdVar14 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                sdVar14.j.setText(R.string.family_exit);
            }
        } else {
            if (sdVar9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(sdVar9.h);
            sd sdVar15 = this.d;
            if (sdVar15 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(sdVar15.j);
            sd sdVar16 = this.d;
            if (sdVar16 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sdVar16.l);
            sd sdVar17 = this.d;
            if (sdVar17 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGray(sdVar17.c, false);
        }
        sd sdVar18 = this.d;
        if (sdVar18 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(sdVar18.r);
        sd sdVar19 = this.d;
        if (sdVar19 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(sdVar19.b);
        sd sdVar20 = this.d;
        if (sdVar20 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(sdVar20.e);
        sd sdVar21 = this.d;
        if (sdVar21 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(sdVar21.d);
        sd sdVar22 = this.d;
        if (sdVar22 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sdVar22.k.setImageUrl(familyInfoBean.getFamilyLogo());
        sd sdVar23 = this.d;
        if (sdVar23 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = sdVar23.m;
        int roleStatus2 = familyInfoBean.getRoleStatus();
        if (roleStatus2 != 1) {
            i = roleStatus2 != 2 ? R.mipmap.ic_family_role_normal : R.mipmap.ic_family_role_manager;
        } else {
            i = R.mipmap.ic_family_role_main;
        }
        appCompatImageView.setImageResource(i);
        sd sdVar24 = this.d;
        if (sdVar24 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ImgExtKt.loadNationalFlag(sdVar24.i, familyInfoBean.getCountryIcon());
        sd sdVar25 = this.d;
        if (sdVar25 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sdVar25.t.setText(getString(R.string.family_id, new Object[]{String.valueOf(familyInfoBean.getFamilyId())}));
        sd sdVar26 = this.d;
        if (sdVar26 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sdVar26.q.setText(getString(R.string.family_members, new Object[]{String.valueOf(familyInfoBean.getCurrentMemberNum()), String.valueOf(familyInfoBean.getCompleteMemberNum())}));
        sd sdVar27 = this.d;
        if (sdVar27 != null) {
            sdVar27.s.setText(familyInfoBean.getFamilyName());
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.l56
    public final void Y0() {
        getMvpPresenter().l();
    }

    @Override // defpackage.l56
    public final void g2(List list) {
        if (list == null || list.isEmpty()) {
            if (this.h != 1) {
                this.h = 1;
                getMvpPresenter().e(this.h);
                return;
            }
            return;
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        int size = list.size();
        ta7 ta7Var = this.f;
        if (size > 3) {
            ((FamilyRecommendAdapter) ta7Var.getValue()).setNewData(list.subList(0, 3));
        } else {
            ((FamilyRecommendAdapter) ta7Var.getValue()).setNewData(list);
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        sd sdVarInflate = sd.inflate(getLayoutInflater());
        sdVarInflate.getClass();
        this.d = sdVarInflate;
        setContentView(sdVarInflate.a);
        final int i = 0;
        getLifecycle().a(new cu4(new Function1(this) { // from class: er4
            public final /* synthetic */ FamilyActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                FamilyInfoBean familyInfoBean;
                int i2 = i;
                final int i3 = 1;
                final FamilyActivity familyActivity = this.b;
                switch (i2) {
                    case 0:
                        ((Integer) obj).getClass();
                        if (!familyActivity.e) {
                            familyActivity.getMvpPresenter().l();
                        }
                        break;
                    case 1:
                        int i4 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.finish();
                        break;
                    case 2:
                        int i5 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.startActivity(new Intent(familyActivity, FamilyHelpActivity.class));
                        break;
                    case 3:
                        int i6 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.h++;
                        familyActivity.getMvpPresenter().e(familyActivity.h);
                        jm3 dialogManager = familyActivity.getDialogManager();
                        if (dialogManager != null) {
                            dialogManager.p();
                        }
                        break;
                    case 4:
                        int i7 = FamilyActivity.j;
                        ((View) obj).getClass();
                        if (!familyActivity.e) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_on_creation_1680);
                            familyActivity.i.a(new Intent(familyActivity, FamilyCreateActivity.class));
                        }
                        break;
                    case 5:
                        int i8 = FamilyActivity.j;
                        ((View) obj).getClass();
                        FamilyInfoBean familyInfoBean2 = familyActivity.g;
                        if ((familyInfoBean2 == null || familyInfoBean2.getFamilyTeamId() != 0) && ((familyInfoBean = familyActivity.g) == null || familyInfoBean.getStatus() != 3)) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Free_family_creation_successful_1680);
                            ug ugVar = familyActivity.i;
                            FamilyInfoBean familyInfoBean3 = familyActivity.g;
                            familyInfoBean3.getClass();
                            Intent intentPutExtra = new Intent(familyActivity, FamilyHomePageActivity.class).putExtra("fId", familyInfoBean3.getFamilyTeamId());
                            intentPutExtra.getClass();
                            ugVar.a(intentPutExtra);
                        }
                        break;
                    default:
                        int i9 = FamilyActivity.j;
                        ((View) obj).getClass();
                        final FamilyInfoBean familyInfoBean4 = familyActivity.g;
                        if (familyInfoBean4 != null) {
                            jm3 dialogManager2 = familyActivity.getDialogManager();
                            if (dialogManager2 != null) {
                                dialogManager2.p();
                            }
                            if (familyInfoBean4.getRoleStatus() == 1) {
                                jm3 dialogManager3 = familyActivity.getDialogManager();
                                if (dialogManager3 != null) {
                                    FamilyInfoBean familyInfoBean5 = familyActivity.g;
                                    dialogManager3.m(familyActivity.getString(R.string.family_disband_title, new Object[]{familyInfoBean5 != null ? familyInfoBean5.getFamilyName() : null}), true, new hm3() { // from class: cr4
                                        public final void onOk() {
                                            int i10 = i3;
                                            FamilyInfoBean familyInfoBean6 = familyInfoBean4;
                                            FamilyActivity familyActivity2 = familyActivity;
                                            switch (i10) {
                                                case 0:
                                                    int i11 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter = familyActivity2.getMvpPresenter();
                                                    long familyTeamId = familyInfoBean6.getFamilyTeamId();
                                                    rt4 rt4VarK = mvpPresenter.k();
                                                    FamilyPresenter$exitFamily$1 familyPresenter$exitFamily$1 = new FamilyPresenter$exitFamily$1(mvpPresenter);
                                                    Map defaultParams = rt4VarK.getDefaultParams();
                                                    defaultParams.put("familyTeamId", String.valueOf(familyTeamId));
                                                    rt4VarK.postRequest(UriProvider.familyExit(), defaultParams, familyPresenter$exitFamily$1);
                                                    break;
                                                default:
                                                    int i12 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter2 = familyActivity2.getMvpPresenter();
                                                    long familyTeamId2 = familyInfoBean6.getFamilyTeamId();
                                                    rt4 rt4VarK2 = mvpPresenter2.k();
                                                    FamilyPresenter$disbandFamily$1 familyPresenter$disbandFamily$1 = new FamilyPresenter$disbandFamily$1(mvpPresenter2);
                                                    Map defaultParams2 = rt4VarK2.getDefaultParams();
                                                    defaultParams2.put("familyTeamId", String.valueOf(familyTeamId2));
                                                    rt4VarK2.postRequest(UriProvider.familyDisband(), defaultParams2, familyPresenter$disbandFamily$1);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            } else {
                                jm3 dialogManager4 = familyActivity.getDialogManager();
                                if (dialogManager4 != null) {
                                    FamilyInfoBean familyInfoBean6 = familyActivity.g;
                                    final int i10 = 0;
                                    dialogManager4.m(familyActivity.getString(R.string.family_member_exit_tip, new Object[]{familyInfoBean6 != null ? familyInfoBean6.getFamilyName() : null}), true, new hm3() { // from class: cr4
                                        public final void onOk() {
                                            int i11 = i10;
                                            FamilyInfoBean familyInfoBean7 = familyInfoBean4;
                                            FamilyActivity familyActivity2 = familyActivity;
                                            switch (i11) {
                                                case 0:
                                                    int i12 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter = familyActivity2.getMvpPresenter();
                                                    long familyTeamId = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK = mvpPresenter.k();
                                                    FamilyPresenter$exitFamily$1 familyPresenter$exitFamily$1 = new FamilyPresenter$exitFamily$1(mvpPresenter);
                                                    Map defaultParams = rt4VarK.getDefaultParams();
                                                    defaultParams.put("familyTeamId", String.valueOf(familyTeamId));
                                                    rt4VarK.postRequest(UriProvider.familyExit(), defaultParams, familyPresenter$exitFamily$1);
                                                    break;
                                                default:
                                                    int i13 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter2 = familyActivity2.getMvpPresenter();
                                                    long familyTeamId2 = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK2 = mvpPresenter2.k();
                                                    FamilyPresenter$disbandFamily$1 familyPresenter$disbandFamily$1 = new FamilyPresenter$disbandFamily$1(mvpPresenter2);
                                                    Map defaultParams2 = rt4VarK2.getDefaultParams();
                                                    defaultParams2.put("familyTeamId", String.valueOf(familyTeamId2));
                                                    rt4VarK2.postRequest(UriProvider.familyDisband(), defaultParams2, familyPresenter$disbandFamily$1);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        sd sdVar = this.d;
        if (sdVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i2 = 1;
        CommonViewExtKt.setOneClickListener(sdVar.g, new Function1(this) { // from class: er4
            public final /* synthetic */ FamilyActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                FamilyInfoBean familyInfoBean;
                int i3 = i2;
                final int i4 = 1;
                final FamilyActivity familyActivity = this.b;
                switch (i3) {
                    case 0:
                        ((Integer) obj).getClass();
                        if (!familyActivity.e) {
                            familyActivity.getMvpPresenter().l();
                        }
                        break;
                    case 1:
                        int i5 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.finish();
                        break;
                    case 2:
                        int i6 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.startActivity(new Intent(familyActivity, FamilyHelpActivity.class));
                        break;
                    case 3:
                        int i7 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.h++;
                        familyActivity.getMvpPresenter().e(familyActivity.h);
                        jm3 dialogManager = familyActivity.getDialogManager();
                        if (dialogManager != null) {
                            dialogManager.p();
                        }
                        break;
                    case 4:
                        int i8 = FamilyActivity.j;
                        ((View) obj).getClass();
                        if (!familyActivity.e) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_on_creation_1680);
                            familyActivity.i.a(new Intent(familyActivity, FamilyCreateActivity.class));
                        }
                        break;
                    case 5:
                        int i9 = FamilyActivity.j;
                        ((View) obj).getClass();
                        FamilyInfoBean familyInfoBean2 = familyActivity.g;
                        if ((familyInfoBean2 == null || familyInfoBean2.getFamilyTeamId() != 0) && ((familyInfoBean = familyActivity.g) == null || familyInfoBean.getStatus() != 3)) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Free_family_creation_successful_1680);
                            ug ugVar = familyActivity.i;
                            FamilyInfoBean familyInfoBean3 = familyActivity.g;
                            familyInfoBean3.getClass();
                            Intent intentPutExtra = new Intent(familyActivity, FamilyHomePageActivity.class).putExtra("fId", familyInfoBean3.getFamilyTeamId());
                            intentPutExtra.getClass();
                            ugVar.a(intentPutExtra);
                        }
                        break;
                    default:
                        int i10 = FamilyActivity.j;
                        ((View) obj).getClass();
                        final FamilyInfoBean familyInfoBean4 = familyActivity.g;
                        if (familyInfoBean4 != null) {
                            jm3 dialogManager2 = familyActivity.getDialogManager();
                            if (dialogManager2 != null) {
                                dialogManager2.p();
                            }
                            if (familyInfoBean4.getRoleStatus() == 1) {
                                jm3 dialogManager3 = familyActivity.getDialogManager();
                                if (dialogManager3 != null) {
                                    FamilyInfoBean familyInfoBean5 = familyActivity.g;
                                    dialogManager3.m(familyActivity.getString(R.string.family_disband_title, new Object[]{familyInfoBean5 != null ? familyInfoBean5.getFamilyName() : null}), true, new hm3() { // from class: cr4
                                        public final void onOk() {
                                            int i11 = i4;
                                            FamilyInfoBean familyInfoBean7 = familyInfoBean4;
                                            FamilyActivity familyActivity2 = familyActivity;
                                            switch (i11) {
                                                case 0:
                                                    int i12 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter = familyActivity2.getMvpPresenter();
                                                    long familyTeamId = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK = mvpPresenter.k();
                                                    FamilyPresenter$exitFamily$1 familyPresenter$exitFamily$1 = new FamilyPresenter$exitFamily$1(mvpPresenter);
                                                    Map defaultParams = rt4VarK.getDefaultParams();
                                                    defaultParams.put("familyTeamId", String.valueOf(familyTeamId));
                                                    rt4VarK.postRequest(UriProvider.familyExit(), defaultParams, familyPresenter$exitFamily$1);
                                                    break;
                                                default:
                                                    int i13 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter2 = familyActivity2.getMvpPresenter();
                                                    long familyTeamId2 = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK2 = mvpPresenter2.k();
                                                    FamilyPresenter$disbandFamily$1 familyPresenter$disbandFamily$1 = new FamilyPresenter$disbandFamily$1(mvpPresenter2);
                                                    Map defaultParams2 = rt4VarK2.getDefaultParams();
                                                    defaultParams2.put("familyTeamId", String.valueOf(familyTeamId2));
                                                    rt4VarK2.postRequest(UriProvider.familyDisband(), defaultParams2, familyPresenter$disbandFamily$1);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            } else {
                                jm3 dialogManager4 = familyActivity.getDialogManager();
                                if (dialogManager4 != null) {
                                    FamilyInfoBean familyInfoBean6 = familyActivity.g;
                                    final int i11 = 0;
                                    dialogManager4.m(familyActivity.getString(R.string.family_member_exit_tip, new Object[]{familyInfoBean6 != null ? familyInfoBean6.getFamilyName() : null}), true, new hm3() { // from class: cr4
                                        public final void onOk() {
                                            int i12 = i11;
                                            FamilyInfoBean familyInfoBean7 = familyInfoBean4;
                                            FamilyActivity familyActivity2 = familyActivity;
                                            switch (i12) {
                                                case 0:
                                                    int i13 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter = familyActivity2.getMvpPresenter();
                                                    long familyTeamId = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK = mvpPresenter.k();
                                                    FamilyPresenter$exitFamily$1 familyPresenter$exitFamily$1 = new FamilyPresenter$exitFamily$1(mvpPresenter);
                                                    Map defaultParams = rt4VarK.getDefaultParams();
                                                    defaultParams.put("familyTeamId", String.valueOf(familyTeamId));
                                                    rt4VarK.postRequest(UriProvider.familyExit(), defaultParams, familyPresenter$exitFamily$1);
                                                    break;
                                                default:
                                                    int i14 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter2 = familyActivity2.getMvpPresenter();
                                                    long familyTeamId2 = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK2 = mvpPresenter2.k();
                                                    FamilyPresenter$disbandFamily$1 familyPresenter$disbandFamily$1 = new FamilyPresenter$disbandFamily$1(mvpPresenter2);
                                                    Map defaultParams2 = rt4VarK2.getDefaultParams();
                                                    defaultParams2.put("familyTeamId", String.valueOf(familyTeamId2));
                                                    rt4VarK2.postRequest(UriProvider.familyDisband(), defaultParams2, familyPresenter$disbandFamily$1);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        });
        sd sdVar2 = this.d;
        if (sdVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i3 = 2;
        CommonViewExtKt.setOneClickListener(sdVar2.o, new Function1(this) { // from class: er4
            public final /* synthetic */ FamilyActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                FamilyInfoBean familyInfoBean;
                int i4 = i3;
                final int i5 = 1;
                final FamilyActivity familyActivity = this.b;
                switch (i4) {
                    case 0:
                        ((Integer) obj).getClass();
                        if (!familyActivity.e) {
                            familyActivity.getMvpPresenter().l();
                        }
                        break;
                    case 1:
                        int i6 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.finish();
                        break;
                    case 2:
                        int i7 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.startActivity(new Intent(familyActivity, FamilyHelpActivity.class));
                        break;
                    case 3:
                        int i8 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.h++;
                        familyActivity.getMvpPresenter().e(familyActivity.h);
                        jm3 dialogManager = familyActivity.getDialogManager();
                        if (dialogManager != null) {
                            dialogManager.p();
                        }
                        break;
                    case 4:
                        int i9 = FamilyActivity.j;
                        ((View) obj).getClass();
                        if (!familyActivity.e) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_on_creation_1680);
                            familyActivity.i.a(new Intent(familyActivity, FamilyCreateActivity.class));
                        }
                        break;
                    case 5:
                        int i10 = FamilyActivity.j;
                        ((View) obj).getClass();
                        FamilyInfoBean familyInfoBean2 = familyActivity.g;
                        if ((familyInfoBean2 == null || familyInfoBean2.getFamilyTeamId() != 0) && ((familyInfoBean = familyActivity.g) == null || familyInfoBean.getStatus() != 3)) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Free_family_creation_successful_1680);
                            ug ugVar = familyActivity.i;
                            FamilyInfoBean familyInfoBean3 = familyActivity.g;
                            familyInfoBean3.getClass();
                            Intent intentPutExtra = new Intent(familyActivity, FamilyHomePageActivity.class).putExtra("fId", familyInfoBean3.getFamilyTeamId());
                            intentPutExtra.getClass();
                            ugVar.a(intentPutExtra);
                        }
                        break;
                    default:
                        int i11 = FamilyActivity.j;
                        ((View) obj).getClass();
                        final FamilyInfoBean familyInfoBean4 = familyActivity.g;
                        if (familyInfoBean4 != null) {
                            jm3 dialogManager2 = familyActivity.getDialogManager();
                            if (dialogManager2 != null) {
                                dialogManager2.p();
                            }
                            if (familyInfoBean4.getRoleStatus() == 1) {
                                jm3 dialogManager3 = familyActivity.getDialogManager();
                                if (dialogManager3 != null) {
                                    FamilyInfoBean familyInfoBean5 = familyActivity.g;
                                    dialogManager3.m(familyActivity.getString(R.string.family_disband_title, new Object[]{familyInfoBean5 != null ? familyInfoBean5.getFamilyName() : null}), true, new hm3() { // from class: cr4
                                        public final void onOk() {
                                            int i12 = i5;
                                            FamilyInfoBean familyInfoBean7 = familyInfoBean4;
                                            FamilyActivity familyActivity2 = familyActivity;
                                            switch (i12) {
                                                case 0:
                                                    int i13 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter = familyActivity2.getMvpPresenter();
                                                    long familyTeamId = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK = mvpPresenter.k();
                                                    FamilyPresenter$exitFamily$1 familyPresenter$exitFamily$1 = new FamilyPresenter$exitFamily$1(mvpPresenter);
                                                    Map defaultParams = rt4VarK.getDefaultParams();
                                                    defaultParams.put("familyTeamId", String.valueOf(familyTeamId));
                                                    rt4VarK.postRequest(UriProvider.familyExit(), defaultParams, familyPresenter$exitFamily$1);
                                                    break;
                                                default:
                                                    int i14 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter2 = familyActivity2.getMvpPresenter();
                                                    long familyTeamId2 = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK2 = mvpPresenter2.k();
                                                    FamilyPresenter$disbandFamily$1 familyPresenter$disbandFamily$1 = new FamilyPresenter$disbandFamily$1(mvpPresenter2);
                                                    Map defaultParams2 = rt4VarK2.getDefaultParams();
                                                    defaultParams2.put("familyTeamId", String.valueOf(familyTeamId2));
                                                    rt4VarK2.postRequest(UriProvider.familyDisband(), defaultParams2, familyPresenter$disbandFamily$1);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            } else {
                                jm3 dialogManager4 = familyActivity.getDialogManager();
                                if (dialogManager4 != null) {
                                    FamilyInfoBean familyInfoBean6 = familyActivity.g;
                                    final int i12 = 0;
                                    dialogManager4.m(familyActivity.getString(R.string.family_member_exit_tip, new Object[]{familyInfoBean6 != null ? familyInfoBean6.getFamilyName() : null}), true, new hm3() { // from class: cr4
                                        public final void onOk() {
                                            int i13 = i12;
                                            FamilyInfoBean familyInfoBean7 = familyInfoBean4;
                                            FamilyActivity familyActivity2 = familyActivity;
                                            switch (i13) {
                                                case 0:
                                                    int i14 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter = familyActivity2.getMvpPresenter();
                                                    long familyTeamId = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK = mvpPresenter.k();
                                                    FamilyPresenter$exitFamily$1 familyPresenter$exitFamily$1 = new FamilyPresenter$exitFamily$1(mvpPresenter);
                                                    Map defaultParams = rt4VarK.getDefaultParams();
                                                    defaultParams.put("familyTeamId", String.valueOf(familyTeamId));
                                                    rt4VarK.postRequest(UriProvider.familyExit(), defaultParams, familyPresenter$exitFamily$1);
                                                    break;
                                                default:
                                                    int i15 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter2 = familyActivity2.getMvpPresenter();
                                                    long familyTeamId2 = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK2 = mvpPresenter2.k();
                                                    FamilyPresenter$disbandFamily$1 familyPresenter$disbandFamily$1 = new FamilyPresenter$disbandFamily$1(mvpPresenter2);
                                                    Map defaultParams2 = rt4VarK2.getDefaultParams();
                                                    defaultParams2.put("familyTeamId", String.valueOf(familyTeamId2));
                                                    rt4VarK2.postRequest(UriProvider.familyDisband(), defaultParams2, familyPresenter$disbandFamily$1);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        });
        sd sdVar3 = this.d;
        if (sdVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sdVar3.p.setLayoutManager(new LinearLayoutManager(this));
        sd sdVar4 = this.d;
        if (sdVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sdVar4.p.setAdapter((FamilyRecommendAdapter) this.f.getValue());
        sd sdVar5 = this.d;
        if (sdVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i4 = 3;
        CommonViewExtKt.setOneClickListener(sdVar5.n, new Function1(this) { // from class: er4
            public final /* synthetic */ FamilyActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                FamilyInfoBean familyInfoBean;
                int i5 = i4;
                final int i6 = 1;
                final FamilyActivity familyActivity = this.b;
                switch (i5) {
                    case 0:
                        ((Integer) obj).getClass();
                        if (!familyActivity.e) {
                            familyActivity.getMvpPresenter().l();
                        }
                        break;
                    case 1:
                        int i7 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.finish();
                        break;
                    case 2:
                        int i8 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.startActivity(new Intent(familyActivity, FamilyHelpActivity.class));
                        break;
                    case 3:
                        int i9 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.h++;
                        familyActivity.getMvpPresenter().e(familyActivity.h);
                        jm3 dialogManager = familyActivity.getDialogManager();
                        if (dialogManager != null) {
                            dialogManager.p();
                        }
                        break;
                    case 4:
                        int i10 = FamilyActivity.j;
                        ((View) obj).getClass();
                        if (!familyActivity.e) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_on_creation_1680);
                            familyActivity.i.a(new Intent(familyActivity, FamilyCreateActivity.class));
                        }
                        break;
                    case 5:
                        int i11 = FamilyActivity.j;
                        ((View) obj).getClass();
                        FamilyInfoBean familyInfoBean2 = familyActivity.g;
                        if ((familyInfoBean2 == null || familyInfoBean2.getFamilyTeamId() != 0) && ((familyInfoBean = familyActivity.g) == null || familyInfoBean.getStatus() != 3)) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Free_family_creation_successful_1680);
                            ug ugVar = familyActivity.i;
                            FamilyInfoBean familyInfoBean3 = familyActivity.g;
                            familyInfoBean3.getClass();
                            Intent intentPutExtra = new Intent(familyActivity, FamilyHomePageActivity.class).putExtra("fId", familyInfoBean3.getFamilyTeamId());
                            intentPutExtra.getClass();
                            ugVar.a(intentPutExtra);
                        }
                        break;
                    default:
                        int i12 = FamilyActivity.j;
                        ((View) obj).getClass();
                        final FamilyInfoBean familyInfoBean4 = familyActivity.g;
                        if (familyInfoBean4 != null) {
                            jm3 dialogManager2 = familyActivity.getDialogManager();
                            if (dialogManager2 != null) {
                                dialogManager2.p();
                            }
                            if (familyInfoBean4.getRoleStatus() == 1) {
                                jm3 dialogManager3 = familyActivity.getDialogManager();
                                if (dialogManager3 != null) {
                                    FamilyInfoBean familyInfoBean5 = familyActivity.g;
                                    dialogManager3.m(familyActivity.getString(R.string.family_disband_title, new Object[]{familyInfoBean5 != null ? familyInfoBean5.getFamilyName() : null}), true, new hm3() { // from class: cr4
                                        public final void onOk() {
                                            int i13 = i6;
                                            FamilyInfoBean familyInfoBean7 = familyInfoBean4;
                                            FamilyActivity familyActivity2 = familyActivity;
                                            switch (i13) {
                                                case 0:
                                                    int i14 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter = familyActivity2.getMvpPresenter();
                                                    long familyTeamId = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK = mvpPresenter.k();
                                                    FamilyPresenter$exitFamily$1 familyPresenter$exitFamily$1 = new FamilyPresenter$exitFamily$1(mvpPresenter);
                                                    Map defaultParams = rt4VarK.getDefaultParams();
                                                    defaultParams.put("familyTeamId", String.valueOf(familyTeamId));
                                                    rt4VarK.postRequest(UriProvider.familyExit(), defaultParams, familyPresenter$exitFamily$1);
                                                    break;
                                                default:
                                                    int i15 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter2 = familyActivity2.getMvpPresenter();
                                                    long familyTeamId2 = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK2 = mvpPresenter2.k();
                                                    FamilyPresenter$disbandFamily$1 familyPresenter$disbandFamily$1 = new FamilyPresenter$disbandFamily$1(mvpPresenter2);
                                                    Map defaultParams2 = rt4VarK2.getDefaultParams();
                                                    defaultParams2.put("familyTeamId", String.valueOf(familyTeamId2));
                                                    rt4VarK2.postRequest(UriProvider.familyDisband(), defaultParams2, familyPresenter$disbandFamily$1);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            } else {
                                jm3 dialogManager4 = familyActivity.getDialogManager();
                                if (dialogManager4 != null) {
                                    FamilyInfoBean familyInfoBean6 = familyActivity.g;
                                    final int i13 = 0;
                                    dialogManager4.m(familyActivity.getString(R.string.family_member_exit_tip, new Object[]{familyInfoBean6 != null ? familyInfoBean6.getFamilyName() : null}), true, new hm3() { // from class: cr4
                                        public final void onOk() {
                                            int i14 = i13;
                                            FamilyInfoBean familyInfoBean7 = familyInfoBean4;
                                            FamilyActivity familyActivity2 = familyActivity;
                                            switch (i14) {
                                                case 0:
                                                    int i15 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter = familyActivity2.getMvpPresenter();
                                                    long familyTeamId = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK = mvpPresenter.k();
                                                    FamilyPresenter$exitFamily$1 familyPresenter$exitFamily$1 = new FamilyPresenter$exitFamily$1(mvpPresenter);
                                                    Map defaultParams = rt4VarK.getDefaultParams();
                                                    defaultParams.put("familyTeamId", String.valueOf(familyTeamId));
                                                    rt4VarK.postRequest(UriProvider.familyExit(), defaultParams, familyPresenter$exitFamily$1);
                                                    break;
                                                default:
                                                    int i16 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter2 = familyActivity2.getMvpPresenter();
                                                    long familyTeamId2 = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK2 = mvpPresenter2.k();
                                                    FamilyPresenter$disbandFamily$1 familyPresenter$disbandFamily$1 = new FamilyPresenter$disbandFamily$1(mvpPresenter2);
                                                    Map defaultParams2 = rt4VarK2.getDefaultParams();
                                                    defaultParams2.put("familyTeamId", String.valueOf(familyTeamId2));
                                                    rt4VarK2.postRequest(UriProvider.familyDisband(), defaultParams2, familyPresenter$disbandFamily$1);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        });
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        final int i5 = 6;
        if (cacheLoginUserInfo != null) {
            sd sdVar6 = this.d;
            if (sdVar6 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.g(sdVar6.f, cacheLoginUserInfo.avatar, false, 0, 6);
            sd sdVar7 = this.d;
            if (sdVar7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sdVar7.u.setText(cacheLoginUserInfo.nick);
        }
        if (this.e) {
            sd sdVar8 = this.d;
            if (sdVar8 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sdVar8.r.setText(R.string.family_outtobe_cannot_create);
            sd sdVar9 = this.d;
            if (sdVar9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sdVar9.r);
            sd sdVar10 = this.d;
            if (sdVar10 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sdVar10.b.setResourceOnlineId(R.string.ic_family_bt_disable);
            sd sdVar11 = this.d;
            if (sdVar11 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sdVar11.v.setText(UiStateKt.toastDefault);
            sd sdVar12 = this.d;
            if (sdVar12 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sdVar12.e);
            getMvpPresenter().e(this.h);
        } else {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.p();
            }
            getMvpPresenter().l();
        }
        sd sdVar13 = this.d;
        if (sdVar13 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i6 = 4;
        CommonViewExtKt.setOneClickListener(sdVar13.b, new Function1(this) { // from class: er4
            public final /* synthetic */ FamilyActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                FamilyInfoBean familyInfoBean;
                int i7 = i6;
                final int i8 = 1;
                final FamilyActivity familyActivity = this.b;
                switch (i7) {
                    case 0:
                        ((Integer) obj).getClass();
                        if (!familyActivity.e) {
                            familyActivity.getMvpPresenter().l();
                        }
                        break;
                    case 1:
                        int i9 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.finish();
                        break;
                    case 2:
                        int i10 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.startActivity(new Intent(familyActivity, FamilyHelpActivity.class));
                        break;
                    case 3:
                        int i11 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.h++;
                        familyActivity.getMvpPresenter().e(familyActivity.h);
                        jm3 dialogManager2 = familyActivity.getDialogManager();
                        if (dialogManager2 != null) {
                            dialogManager2.p();
                        }
                        break;
                    case 4:
                        int i12 = FamilyActivity.j;
                        ((View) obj).getClass();
                        if (!familyActivity.e) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_on_creation_1680);
                            familyActivity.i.a(new Intent(familyActivity, FamilyCreateActivity.class));
                        }
                        break;
                    case 5:
                        int i13 = FamilyActivity.j;
                        ((View) obj).getClass();
                        FamilyInfoBean familyInfoBean2 = familyActivity.g;
                        if ((familyInfoBean2 == null || familyInfoBean2.getFamilyTeamId() != 0) && ((familyInfoBean = familyActivity.g) == null || familyInfoBean.getStatus() != 3)) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Free_family_creation_successful_1680);
                            ug ugVar = familyActivity.i;
                            FamilyInfoBean familyInfoBean3 = familyActivity.g;
                            familyInfoBean3.getClass();
                            Intent intentPutExtra = new Intent(familyActivity, FamilyHomePageActivity.class).putExtra("fId", familyInfoBean3.getFamilyTeamId());
                            intentPutExtra.getClass();
                            ugVar.a(intentPutExtra);
                        }
                        break;
                    default:
                        int i14 = FamilyActivity.j;
                        ((View) obj).getClass();
                        final FamilyInfoBean familyInfoBean4 = familyActivity.g;
                        if (familyInfoBean4 != null) {
                            jm3 dialogManager3 = familyActivity.getDialogManager();
                            if (dialogManager3 != null) {
                                dialogManager3.p();
                            }
                            if (familyInfoBean4.getRoleStatus() == 1) {
                                jm3 dialogManager4 = familyActivity.getDialogManager();
                                if (dialogManager4 != null) {
                                    FamilyInfoBean familyInfoBean5 = familyActivity.g;
                                    dialogManager4.m(familyActivity.getString(R.string.family_disband_title, new Object[]{familyInfoBean5 != null ? familyInfoBean5.getFamilyName() : null}), true, new hm3() { // from class: cr4
                                        public final void onOk() {
                                            int i15 = i8;
                                            FamilyInfoBean familyInfoBean7 = familyInfoBean4;
                                            FamilyActivity familyActivity2 = familyActivity;
                                            switch (i15) {
                                                case 0:
                                                    int i16 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter = familyActivity2.getMvpPresenter();
                                                    long familyTeamId = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK = mvpPresenter.k();
                                                    FamilyPresenter$exitFamily$1 familyPresenter$exitFamily$1 = new FamilyPresenter$exitFamily$1(mvpPresenter);
                                                    Map defaultParams = rt4VarK.getDefaultParams();
                                                    defaultParams.put("familyTeamId", String.valueOf(familyTeamId));
                                                    rt4VarK.postRequest(UriProvider.familyExit(), defaultParams, familyPresenter$exitFamily$1);
                                                    break;
                                                default:
                                                    int i17 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter2 = familyActivity2.getMvpPresenter();
                                                    long familyTeamId2 = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK2 = mvpPresenter2.k();
                                                    FamilyPresenter$disbandFamily$1 familyPresenter$disbandFamily$1 = new FamilyPresenter$disbandFamily$1(mvpPresenter2);
                                                    Map defaultParams2 = rt4VarK2.getDefaultParams();
                                                    defaultParams2.put("familyTeamId", String.valueOf(familyTeamId2));
                                                    rt4VarK2.postRequest(UriProvider.familyDisband(), defaultParams2, familyPresenter$disbandFamily$1);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            } else {
                                jm3 dialogManager5 = familyActivity.getDialogManager();
                                if (dialogManager5 != null) {
                                    FamilyInfoBean familyInfoBean6 = familyActivity.g;
                                    final int i15 = 0;
                                    dialogManager5.m(familyActivity.getString(R.string.family_member_exit_tip, new Object[]{familyInfoBean6 != null ? familyInfoBean6.getFamilyName() : null}), true, new hm3() { // from class: cr4
                                        public final void onOk() {
                                            int i16 = i15;
                                            FamilyInfoBean familyInfoBean7 = familyInfoBean4;
                                            FamilyActivity familyActivity2 = familyActivity;
                                            switch (i16) {
                                                case 0:
                                                    int i17 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter = familyActivity2.getMvpPresenter();
                                                    long familyTeamId = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK = mvpPresenter.k();
                                                    FamilyPresenter$exitFamily$1 familyPresenter$exitFamily$1 = new FamilyPresenter$exitFamily$1(mvpPresenter);
                                                    Map defaultParams = rt4VarK.getDefaultParams();
                                                    defaultParams.put("familyTeamId", String.valueOf(familyTeamId));
                                                    rt4VarK.postRequest(UriProvider.familyExit(), defaultParams, familyPresenter$exitFamily$1);
                                                    break;
                                                default:
                                                    int i18 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter2 = familyActivity2.getMvpPresenter();
                                                    long familyTeamId2 = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK2 = mvpPresenter2.k();
                                                    FamilyPresenter$disbandFamily$1 familyPresenter$disbandFamily$1 = new FamilyPresenter$disbandFamily$1(mvpPresenter2);
                                                    Map defaultParams2 = rt4VarK2.getDefaultParams();
                                                    defaultParams2.put("familyTeamId", String.valueOf(familyTeamId2));
                                                    rt4VarK2.postRequest(UriProvider.familyDisband(), defaultParams2, familyPresenter$disbandFamily$1);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        });
        sd sdVar14 = this.d;
        if (sdVar14 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i7 = 5;
        CommonViewExtKt.setOneClickListener(sdVar14.d, new Function1(this) { // from class: er4
            public final /* synthetic */ FamilyActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                FamilyInfoBean familyInfoBean;
                int i8 = i7;
                final int i9 = 1;
                final FamilyActivity familyActivity = this.b;
                switch (i8) {
                    case 0:
                        ((Integer) obj).getClass();
                        if (!familyActivity.e) {
                            familyActivity.getMvpPresenter().l();
                        }
                        break;
                    case 1:
                        int i10 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.finish();
                        break;
                    case 2:
                        int i11 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.startActivity(new Intent(familyActivity, FamilyHelpActivity.class));
                        break;
                    case 3:
                        int i12 = FamilyActivity.j;
                        ((View) obj).getClass();
                        familyActivity.h++;
                        familyActivity.getMvpPresenter().e(familyActivity.h);
                        jm3 dialogManager2 = familyActivity.getDialogManager();
                        if (dialogManager2 != null) {
                            dialogManager2.p();
                        }
                        break;
                    case 4:
                        int i13 = FamilyActivity.j;
                        ((View) obj).getClass();
                        if (!familyActivity.e) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_on_creation_1680);
                            familyActivity.i.a(new Intent(familyActivity, FamilyCreateActivity.class));
                        }
                        break;
                    case 5:
                        int i14 = FamilyActivity.j;
                        ((View) obj).getClass();
                        FamilyInfoBean familyInfoBean2 = familyActivity.g;
                        if ((familyInfoBean2 == null || familyInfoBean2.getFamilyTeamId() != 0) && ((familyInfoBean = familyActivity.g) == null || familyInfoBean.getStatus() != 3)) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Free_family_creation_successful_1680);
                            ug ugVar = familyActivity.i;
                            FamilyInfoBean familyInfoBean3 = familyActivity.g;
                            familyInfoBean3.getClass();
                            Intent intentPutExtra = new Intent(familyActivity, FamilyHomePageActivity.class).putExtra("fId", familyInfoBean3.getFamilyTeamId());
                            intentPutExtra.getClass();
                            ugVar.a(intentPutExtra);
                        }
                        break;
                    default:
                        int i15 = FamilyActivity.j;
                        ((View) obj).getClass();
                        final FamilyInfoBean familyInfoBean4 = familyActivity.g;
                        if (familyInfoBean4 != null) {
                            jm3 dialogManager3 = familyActivity.getDialogManager();
                            if (dialogManager3 != null) {
                                dialogManager3.p();
                            }
                            if (familyInfoBean4.getRoleStatus() == 1) {
                                jm3 dialogManager4 = familyActivity.getDialogManager();
                                if (dialogManager4 != null) {
                                    FamilyInfoBean familyInfoBean5 = familyActivity.g;
                                    dialogManager4.m(familyActivity.getString(R.string.family_disband_title, new Object[]{familyInfoBean5 != null ? familyInfoBean5.getFamilyName() : null}), true, new hm3() { // from class: cr4
                                        public final void onOk() {
                                            int i16 = i9;
                                            FamilyInfoBean familyInfoBean7 = familyInfoBean4;
                                            FamilyActivity familyActivity2 = familyActivity;
                                            switch (i16) {
                                                case 0:
                                                    int i17 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter = familyActivity2.getMvpPresenter();
                                                    long familyTeamId = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK = mvpPresenter.k();
                                                    FamilyPresenter$exitFamily$1 familyPresenter$exitFamily$1 = new FamilyPresenter$exitFamily$1(mvpPresenter);
                                                    Map defaultParams = rt4VarK.getDefaultParams();
                                                    defaultParams.put("familyTeamId", String.valueOf(familyTeamId));
                                                    rt4VarK.postRequest(UriProvider.familyExit(), defaultParams, familyPresenter$exitFamily$1);
                                                    break;
                                                default:
                                                    int i18 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter2 = familyActivity2.getMvpPresenter();
                                                    long familyTeamId2 = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK2 = mvpPresenter2.k();
                                                    FamilyPresenter$disbandFamily$1 familyPresenter$disbandFamily$1 = new FamilyPresenter$disbandFamily$1(mvpPresenter2);
                                                    Map defaultParams2 = rt4VarK2.getDefaultParams();
                                                    defaultParams2.put("familyTeamId", String.valueOf(familyTeamId2));
                                                    rt4VarK2.postRequest(UriProvider.familyDisband(), defaultParams2, familyPresenter$disbandFamily$1);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            } else {
                                jm3 dialogManager5 = familyActivity.getDialogManager();
                                if (dialogManager5 != null) {
                                    FamilyInfoBean familyInfoBean6 = familyActivity.g;
                                    final int i16 = 0;
                                    dialogManager5.m(familyActivity.getString(R.string.family_member_exit_tip, new Object[]{familyInfoBean6 != null ? familyInfoBean6.getFamilyName() : null}), true, new hm3() { // from class: cr4
                                        public final void onOk() {
                                            int i17 = i16;
                                            FamilyInfoBean familyInfoBean7 = familyInfoBean4;
                                            FamilyActivity familyActivity2 = familyActivity;
                                            switch (i17) {
                                                case 0:
                                                    int i18 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter = familyActivity2.getMvpPresenter();
                                                    long familyTeamId = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK = mvpPresenter.k();
                                                    FamilyPresenter$exitFamily$1 familyPresenter$exitFamily$1 = new FamilyPresenter$exitFamily$1(mvpPresenter);
                                                    Map defaultParams = rt4VarK.getDefaultParams();
                                                    defaultParams.put("familyTeamId", String.valueOf(familyTeamId));
                                                    rt4VarK.postRequest(UriProvider.familyExit(), defaultParams, familyPresenter$exitFamily$1);
                                                    break;
                                                default:
                                                    int i19 = FamilyActivity.j;
                                                    FamilyPresenter mvpPresenter2 = familyActivity2.getMvpPresenter();
                                                    long familyTeamId2 = familyInfoBean7.getFamilyTeamId();
                                                    rt4 rt4VarK2 = mvpPresenter2.k();
                                                    FamilyPresenter$disbandFamily$1 familyPresenter$disbandFamily$1 = new FamilyPresenter$disbandFamily$1(mvpPresenter2);
                                                    Map defaultParams2 = rt4VarK2.getDefaultParams();
                                                    defaultParams2.put("familyTeamId", String.valueOf(familyTeamId2));
                                                    rt4VarK2.postRequest(UriProvider.familyDisband(), defaultParams2, familyPresenter$disbandFamily$1);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        });
        sd sdVar15 = this.d;
        if (sdVar15 != null) {
            CommonViewExtKt.setOneClickListener(sdVar15.j, new Function1(this) { // from class: er4
                public final /* synthetic */ FamilyActivity b;

                {
                    this.b = this;
                }

                public final Object invoke(Object obj) {
                    FamilyInfoBean familyInfoBean;
                    int i8 = i5;
                    final int i9 = 1;
                    final FamilyActivity familyActivity = this.b;
                    switch (i8) {
                        case 0:
                            ((Integer) obj).getClass();
                            if (!familyActivity.e) {
                                familyActivity.getMvpPresenter().l();
                            }
                            break;
                        case 1:
                            int i10 = FamilyActivity.j;
                            ((View) obj).getClass();
                            familyActivity.finish();
                            break;
                        case 2:
                            int i11 = FamilyActivity.j;
                            ((View) obj).getClass();
                            familyActivity.startActivity(new Intent(familyActivity, FamilyHelpActivity.class));
                            break;
                        case 3:
                            int i12 = FamilyActivity.j;
                            ((View) obj).getClass();
                            familyActivity.h++;
                            familyActivity.getMvpPresenter().e(familyActivity.h);
                            jm3 dialogManager2 = familyActivity.getDialogManager();
                            if (dialogManager2 != null) {
                                dialogManager2.p();
                            }
                            break;
                        case 4:
                            int i13 = FamilyActivity.j;
                            ((View) obj).getClass();
                            if (!familyActivity.e) {
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_on_creation_1680);
                                familyActivity.i.a(new Intent(familyActivity, FamilyCreateActivity.class));
                            }
                            break;
                        case 5:
                            int i14 = FamilyActivity.j;
                            ((View) obj).getClass();
                            FamilyInfoBean familyInfoBean2 = familyActivity.g;
                            if ((familyInfoBean2 == null || familyInfoBean2.getFamilyTeamId() != 0) && ((familyInfoBean = familyActivity.g) == null || familyInfoBean.getStatus() != 3)) {
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Free_family_creation_successful_1680);
                                ug ugVar = familyActivity.i;
                                FamilyInfoBean familyInfoBean3 = familyActivity.g;
                                familyInfoBean3.getClass();
                                Intent intentPutExtra = new Intent(familyActivity, FamilyHomePageActivity.class).putExtra("fId", familyInfoBean3.getFamilyTeamId());
                                intentPutExtra.getClass();
                                ugVar.a(intentPutExtra);
                            }
                            break;
                        default:
                            int i15 = FamilyActivity.j;
                            ((View) obj).getClass();
                            final FamilyInfoBean familyInfoBean4 = familyActivity.g;
                            if (familyInfoBean4 != null) {
                                jm3 dialogManager3 = familyActivity.getDialogManager();
                                if (dialogManager3 != null) {
                                    dialogManager3.p();
                                }
                                if (familyInfoBean4.getRoleStatus() == 1) {
                                    jm3 dialogManager4 = familyActivity.getDialogManager();
                                    if (dialogManager4 != null) {
                                        FamilyInfoBean familyInfoBean5 = familyActivity.g;
                                        dialogManager4.m(familyActivity.getString(R.string.family_disband_title, new Object[]{familyInfoBean5 != null ? familyInfoBean5.getFamilyName() : null}), true, new hm3() { // from class: cr4
                                            public final void onOk() {
                                                int i17 = i9;
                                                FamilyInfoBean familyInfoBean7 = familyInfoBean4;
                                                FamilyActivity familyActivity2 = familyActivity;
                                                switch (i17) {
                                                    case 0:
                                                        int i18 = FamilyActivity.j;
                                                        FamilyPresenter mvpPresenter = familyActivity2.getMvpPresenter();
                                                        long familyTeamId = familyInfoBean7.getFamilyTeamId();
                                                        rt4 rt4VarK = mvpPresenter.k();
                                                        FamilyPresenter$exitFamily$1 familyPresenter$exitFamily$1 = new FamilyPresenter$exitFamily$1(mvpPresenter);
                                                        Map defaultParams = rt4VarK.getDefaultParams();
                                                        defaultParams.put("familyTeamId", String.valueOf(familyTeamId));
                                                        rt4VarK.postRequest(UriProvider.familyExit(), defaultParams, familyPresenter$exitFamily$1);
                                                        break;
                                                    default:
                                                        int i19 = FamilyActivity.j;
                                                        FamilyPresenter mvpPresenter2 = familyActivity2.getMvpPresenter();
                                                        long familyTeamId2 = familyInfoBean7.getFamilyTeamId();
                                                        rt4 rt4VarK2 = mvpPresenter2.k();
                                                        FamilyPresenter$disbandFamily$1 familyPresenter$disbandFamily$1 = new FamilyPresenter$disbandFamily$1(mvpPresenter2);
                                                        Map defaultParams2 = rt4VarK2.getDefaultParams();
                                                        defaultParams2.put("familyTeamId", String.valueOf(familyTeamId2));
                                                        rt4VarK2.postRequest(UriProvider.familyDisband(), defaultParams2, familyPresenter$disbandFamily$1);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                } else {
                                    jm3 dialogManager5 = familyActivity.getDialogManager();
                                    if (dialogManager5 != null) {
                                        FamilyInfoBean familyInfoBean6 = familyActivity.g;
                                        final int i16 = 0;
                                        dialogManager5.m(familyActivity.getString(R.string.family_member_exit_tip, new Object[]{familyInfoBean6 != null ? familyInfoBean6.getFamilyName() : null}), true, new hm3() { // from class: cr4
                                            public final void onOk() {
                                                int i17 = i16;
                                                FamilyInfoBean familyInfoBean7 = familyInfoBean4;
                                                FamilyActivity familyActivity2 = familyActivity;
                                                switch (i17) {
                                                    case 0:
                                                        int i18 = FamilyActivity.j;
                                                        FamilyPresenter mvpPresenter = familyActivity2.getMvpPresenter();
                                                        long familyTeamId = familyInfoBean7.getFamilyTeamId();
                                                        rt4 rt4VarK = mvpPresenter.k();
                                                        FamilyPresenter$exitFamily$1 familyPresenter$exitFamily$1 = new FamilyPresenter$exitFamily$1(mvpPresenter);
                                                        Map defaultParams = rt4VarK.getDefaultParams();
                                                        defaultParams.put("familyTeamId", String.valueOf(familyTeamId));
                                                        rt4VarK.postRequest(UriProvider.familyExit(), defaultParams, familyPresenter$exitFamily$1);
                                                        break;
                                                    default:
                                                        int i19 = FamilyActivity.j;
                                                        FamilyPresenter mvpPresenter2 = familyActivity2.getMvpPresenter();
                                                        long familyTeamId2 = familyInfoBean7.getFamilyTeamId();
                                                        rt4 rt4VarK2 = mvpPresenter2.k();
                                                        FamilyPresenter$disbandFamily$1 familyPresenter$disbandFamily$1 = new FamilyPresenter$disbandFamily$1(mvpPresenter2);
                                                        Map defaultParams2 = rt4VarK2.getDefaultParams();
                                                        defaultParams2.put("familyTeamId", String.valueOf(familyTeamId2));
                                                        rt4VarK2.postRequest(UriProvider.familyDisband(), defaultParams2, familyPresenter$disbandFamily$1);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                }
                            }
                            break;
                    }
                    return Unit.a;
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.l56
    public final void w4() {
        getMvpPresenter().l();
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
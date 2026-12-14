package com.wooya.mobile.ui.family;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a0;
import androidx.recyclerview.widget.RecyclerView;
import com.jph.takephoto.app.TakePhotoFragmentDialog;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.dynamic.DynamicConfig;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.FragmentExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.family.FamilyInfoBean;
import com.tongdaxing.xchat_core.family.FamilyInfoPowerInfoBean;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.activity.BaseActivity;
import com.wooya.mobile.ui.family.FamilyHomePageActivity;
import com.wooya.mobile.ui.family.dialog.FamilyBanDialog;
import com.wooya.mobile.ui.family.dialog.FamilyWarringDialog;
import com.wooya.mobile.ui.family.fragment.FamilyHomeApplysFragment;
import com.wooya.mobile.ui.family.fragment.FamilyHomeMembersFragment;
import com.wooya.mobile.ui.family.fragment.FamilyHomeProclamationFragment;
import com.wooya.mobile.ui.family.presenter.FamilyPresenter;
import com.wooya.mobile.ui.family.view.FamilyLevelCardView;
import com.wooya.mobile.ui.me.user.activity.ShareToFansActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFriendsActivity;
import com.zhpan.bannerview.BannerViewPager;
import defpackage.a34;
import defpackage.as4;
import defpackage.cs4;
import defpackage.cu4;
import defpackage.d74;
import defpackage.ds4;
import defpackage.du4;
import defpackage.h82;
import defpackage.l56;
import defpackage.qc0;
import defpackage.qt4;
import defpackage.td;
import defpackage.wr4;
import defpackage.x34;
import defpackage.xr4;
import defpackage.yr4;
import defpackage.zr4;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ev2(FamilyPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 * Domain Role Signals: FamilyHomePageActivity, FamilyHomeApplysFragment, FamilyHomeMembersFragment, FamilyHomeProclamationFragment, familyHomeMembersFragment, familyHomeProclamationFragment
 * Key Role Branches:
 *   - L286 [Family / Club Role]: if (familyHomeMembersFragment != null && familyHomeMembersFragment.isAdded() && familyHomeMember
 *   - L321 [Family / Club Role]: if (familyHomeProclamationFragment != null) {
 *   - L450 [Family / Club Role]: if (familyHomeMembersFragment2 == null) {
 *   - L464 [Family / Club Role]: if (familyHomeApplysFragment == null) {
 */
public final class FamilyHomePageActivity extends BaseActivity<l56, FamilyPresenter> implements l56, f82, qt4, arb {
    public static final /* synthetic */ int u = 0;
    public td d;
    public final ta7 g;
    public CommonSelectPopupDialog i;
    public FamilyWarringDialog j;
    public FamilyBanDialog k;
    public a34 l;
    public FamilyInfoBean m;
    public h82 n;
    public boolean o;
    public final cs4 q;
    public com.wooya.mobile.ui.widget.dialog.d t;
    public final ArrayList e = new ArrayList();
    public final ta7 f = kotlin.a.a(LazyThreadSafetyMode.NONE, new d74(17));
    public final ta7 h = kotlin.a.b(new yr4(this, 3));
    public final ArrayList p = new ArrayList();
    public final ug r = registerForActivityResult(new tg(1), new cd4(6));
    public final ug s = registerForActivityResult(new tg(1), new cd4(7));

    public FamilyHomePageActivity() {
        int i = 0;
        this.g = kotlin.a.b(new yr4(this, i));
        this.q = new cs4(i);
    }

    @Override // defpackage.l56
    public final void A() {
        td tdVar = this.d;
        if (tdVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(tdVar.e);
        td tdVar2 = this.d;
        if (tdVar2 != null) {
            tdVar2.e.setText(getString(R.string.wait_review));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void B3() {
        FamilyInfoBean familyInfoBean = this.m;
        if (familyInfoBean != null) {
            Intent intentPutExtra = new Intent(this, ShareToFansActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_FAMILY_SHARE()).putExtra("dataJson", JsonParser.toJson(familyInfoBean)).putExtra("eventId", FirebaseEventId.Family_Click_share_recent_contacts_Send);
            intentPutExtra.getClass();
            startActivity(intentPutExtra);
        }
    }

    public final void E3() {
        FamilyInfoBean familyInfoBean = this.m;
        if (familyInfoBean != null) {
            Intent intentPutExtra = new Intent(this, ShareToFansActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_FAMILY_SHARE()).putExtra("dataJson", JsonParser.toJson(familyInfoBean)).putExtra("eventId", FirebaseEventId.Family_Click_share_followers_Send);
            intentPutExtra.getClass();
            startActivity(intentPutExtra);
        }
    }

    public final void H5() {
        FamilyInfoBean familyInfoBean = this.m;
        if (familyInfoBean != null) {
            Intent intentPutExtra = new Intent(this, ShareToFriendsActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_FAMILY_SHARE()).putExtra("dataJson", JsonParser.toJson(familyInfoBean)).putExtra("eventId", FirebaseEventId.Family_Click_share_friends_Send);
            intentPutExtra.getClass();
            startActivity(intentPutExtra);
        }
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment, com.wooya.mobile.ui.family.dialog.FamilyBanDialog] */
    @Override // defpackage.qt4
    public final void V(long j, boolean z) {
        a34 a34Var = this.l;
        if (a34Var != null) {
            a34Var.d();
        }
        if (!z) {
            getMvpPresenter().familyOperator(0, null, null, j, du4.h);
            return;
        }
        TakePhotoFragmentDialog takePhotoFragmentDialog = this.k;
        if (takePhotoFragmentDialog != null) {
            takePhotoFragmentDialog.dismiss();
        }
        ?? familyBanDialog = new FamilyBanDialog();
        familyBanDialog.a = new as4(this, j, 1);
        this.k = familyBanDialog;
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        familyBanDialog.show(supportFragmentManager, "FamilyBanDialog");
    }

    @Override // defpackage.qt4
    public final void W(long j) {
        a34 a34Var = this.l;
        if (a34Var != null) {
            a34Var.d();
        }
        CommonSelectPopupDialog commonSelectPopupDialog = this.i;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
        CommonSelectPopupDialog commonSelectPopupDialogA = du4.a(du4.e, null, new zr4(this, j, 0));
        this.i = commonSelectPopupDialogA;
        commonSelectPopupDialogA.show(getSupportFragmentManager(), "showResetDialog");
    }

    public final void W0() {
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        if (!appGlobalVariable.canDynamicPost()) {
            DynamicConfig dynamicConfig = appGlobalVariable.getDynamicConfig();
            int canPublishLevel = dynamicConfig != null ? dynamicConfig.getCanPublishLevel() : 10;
            SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_cant_post_tip, new Object[]{String.valueOf(canPublishLevel), String.valueOf(canPublishLevel)}));
        } else {
            FamilyInfoBean familyInfoBean = this.m;
            if (familyInfoBean != null) {
                x34.c(this, familyInfoBean, FirebaseEventId.Family_Click_share_status_updates_Send);
            }
        }
    }

    @Override // defpackage.l56
    public final void Y0() {
        setResult(-1);
        finish();
    }

    public final void c(int i) {
        td tdVar = this.d;
        if (tdVar != null) {
            tdVar.y.setCurrentItem(i);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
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
        getMvpPresenter().getFamilyInfo(j);
        CommonSelectPopupDialog commonSelectPopupDialog = this.i;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
        TakePhotoFragmentDialog takePhotoFragmentDialog = this.j;
        if (takePhotoFragmentDialog != null) {
            takePhotoFragmentDialog.dismiss();
        }
        TakePhotoFragmentDialog takePhotoFragmentDialog2 = this.k;
        if (takePhotoFragmentDialog2 != null) {
            takePhotoFragmentDialog2.dismiss();
        }
    }

    @Override // defpackage.l56
    public final void getFamilyInfoSuccess(FamilyInfoBean familyInfoBean) throws String {
        boolean z;
        ta7 ta7Var;
        List listD0;
        if (this.m == null && (familyInfoBean == null || familyInfoBean.getFamilyId() == 0)) {
            SingleToastUtil.showToast(getString(R.string.nim_team_not_create));
            finish();
            return;
        }
        FamilyInfoBean familyInfoBean2 = this.m;
        ta7 ta7Var2 = this.f;
        ArrayList arrayList = this.p;
        ArrayList arrayList2 = this.e;
        if (familyInfoBean2 != null) {
            if (familyInfoBean != null) {
                this.m = familyInfoBean;
                td tdVar = this.d;
                if (tdVar == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.visible(tdVar.o, familyInfoBean.isMyFamily());
                h82 h82Var = this.n;
                if (h82Var != null) {
                    h82Var.d(familyInfoBean.getFamilyApplyRedNum());
                }
                if (((familyInfoBean.getRoleStatus() != 2 && familyInfoBean.getRoleStatus() != 1) || !familyInfoBean.isMyFamily()) && arrayList2.size() == 3) {
                    td tdVar2 = this.d;
                    if (tdVar2 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    tdVar2.y.setCurrentItem(0, false);
                    arrayList2.remove(2);
                    ((ArrayList) ta7Var2.getValue()).remove(2);
                    h82 h82Var2 = this.n;
                    if (h82Var2 != null) {
                        ((s82) h82Var2).a.notifyChanged();
                    }
                    td tdVar3 = this.d;
                    if (tdVar3 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    RecyclerView.Adapter adapter = tdVar3.y.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                }
                Object objN = CollectionsKt.N(1, arrayList2);
                FamilyHomeMembersFragment familyHomeMembersFragment = objN instanceof FamilyHomeMembersFragment ? (FamilyHomeMembersFragment) objN : null;
                if (familyHomeMembersFragment != null && familyHomeMembersFragment.isAdded() && familyHomeMembersFragment.g) { // [ROLE: Family / Club Role]
                    familyHomeMembersFragment.onReloadData();
                }
                td tdVar4 = this.d;
                if (tdVar4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                tdVar4.m.setImageUrl(familyInfoBean.getFamilyLogo());
                td tdVar5 = this.d;
                if (tdVar5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                tdVar5.u.setText(familyInfoBean.getFamilyName());
                td tdVar6 = this.d;
                if (tdVar6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                ImgExtKt.loadNationalFlag(tdVar6.l, familyInfoBean.getCountryIcon());
                td tdVar7 = this.d;
                if (tdVar7 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                tdVar7.t.setText(getString(R.string.family_id, new Object[]{String.valueOf(familyInfoBean.getFamilyId())}));
                td tdVar8 = this.d;
                if (tdVar8 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                tdVar8.v.setText(String.valueOf(familyInfoBean.getCurrentMemberNum()));
                Object objN2 = CollectionsKt.N(0, arrayList2);
                FamilyHomeProclamationFragment familyHomeProclamationFragment = objN2 instanceof FamilyHomeProclamationFragment ? (FamilyHomeProclamationFragment) objN2 : null;
                if (familyHomeProclamationFragment != null) { // [ROLE: Family / Club Role]
                    String familyNotice = familyInfoBean.getFamilyNotice();
                    hm9 hm9Var = familyHomeProclamationFragment.b;
                    if (familyNotice == null) {
                        familyNotice = UiStateKt.toastDefault;
                    }
                    hm9Var.setValue(familyNotice);
                }
                td tdVar9 = this.d;
                if (tdVar9 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                u1(tdVar9.y.getCurrentItem(), familyInfoBean.getStatus() == 3);
                FamilyInfoPowerInfoBean powerInfo = familyInfoBean.getPowerInfo();
                if (powerInfo != null) {
                    td tdVar10 = this.d;
                    if (tdVar10 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    FamilyLevelCardView familyLevelCardView = tdVar10.i;
                    z = familyInfoBean.getRoleStatus() != 0;
                    familyLevelCardView.a.setValue(powerInfo);
                    familyLevelCardView.b.setValue(Boolean.valueOf(z));
                }
                td tdVar11 = this.d;
                if (tdVar11 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                AppCompatImageView appCompatImageView = tdVar11.n;
                FamilyInfoPowerInfoBean powerInfo2 = familyInfoBean.getPowerInfo();
                com.tongdaxing.erban.libcommon.glide.a.q(appCompatImageView, powerInfo2 != null ? powerInfo2.getPowerLevelHeadWear() : null);
                arrayList.clear();
                List privateBackgrounds = familyInfoBean.getPrivateBackgrounds();
                if (privateBackgrounds != null) {
                    arrayList.addAll(privateBackgrounds);
                }
                td tdVar12 = this.d;
                if (tdVar12 != null) {
                    tdVar12.b.e(arrayList);
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
            return;
        }
        if (familyInfoBean == null || familyInfoBean.getFamilyId() <= 0) {
            return;
        }
        this.m = familyInfoBean;
        td tdVar13 = this.d;
        if (tdVar13 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        tdVar13.m.setImageUrl(familyInfoBean.getFamilyLogo());
        td tdVar14 = this.d;
        if (tdVar14 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        tdVar14.u.setText(familyInfoBean.getFamilyName());
        td tdVar15 = this.d;
        if (tdVar15 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ImgExtKt.loadNationalFlag(tdVar15.l, familyInfoBean.getCountryIcon());
        td tdVar16 = this.d;
        if (tdVar16 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        tdVar16.t.setText(getString(R.string.family_id, new Object[]{String.valueOf(familyInfoBean.getFamilyId())}));
        int status = familyInfoBean.getStatus();
        td tdVar17 = this.d;
        if (status == 3) {
            if (tdVar17 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(tdVar17.k);
            td tdVar18 = this.d;
            if (tdVar18 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGray(tdVar18.h, true);
            td tdVar19 = this.d;
            if (tdVar19 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(tdVar19.o);
        } else {
            if (tdVar17 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGray(tdVar17.h, false);
            td tdVar20 = this.d;
            if (tdVar20 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(tdVar20.k);
            td tdVar21 = this.d;
            if (tdVar21 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.visible(tdVar21.o, familyInfoBean.isMyFamily());
        }
        arrayList2.clear();
        Fragment fragment = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f0");
        if (fragment == null) {
            String familyNotice2 = familyInfoBean.getFamilyNotice();
            FamilyHomeProclamationFragment familyHomeProclamationFragment2 = new FamilyHomeProclamationFragment();
            Bundle bundle = new Bundle();
            bundle.putString("text", familyNotice2);
            familyHomeProclamationFragment2.setArguments(bundle);
            fragment = familyHomeProclamationFragment2;
        }
        arrayList2.add(fragment);
        FamilyHomeMembersFragment familyHomeMembersFragment2 = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f1");
        if (familyHomeMembersFragment2 == null) { // [ROLE: Family / Club Role]
            long jS1 = s1();
            familyHomeMembersFragment2 = new FamilyHomeMembersFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putLong("fId", jS1);
            familyHomeMembersFragment2.setArguments(bundle2);
        }
        arrayList2.add(familyHomeMembersFragment2);
        ArrayList arrayList3 = (ArrayList) ta7Var2.getValue();
        BasicConfig basicConfig = BasicConfig.INSTANCE;
        arrayList3.add(new TabInfo(1, basicConfig.getStringFromId(R.string.family_members_tab)));
        if ((familyInfoBean.getRoleStatus() == 2 || familyInfoBean.getRoleStatus() == 1) && familyInfoBean.isMyFamily()) {
            FamilyHomeApplysFragment familyHomeApplysFragment = (Fragment) FragmentExtKt.findFragmentByTagNotAdd(this, "f2");
            ta7Var = ta7Var2;
            if (familyHomeApplysFragment == null) { // [ROLE: Family / Club Role]
                long jS2 = s1();
                familyHomeApplysFragment = new FamilyHomeApplysFragment();
                Bundle bundle3 = new Bundle();
                bundle3.putLong("fId", jS2);
                familyHomeApplysFragment.setArguments(bundle3);
            }
            arrayList2.add(familyHomeApplysFragment);
            ((ArrayList) ta7Var.getValue()).add(new TabInfo(2, basicConfig.getStringFromId(R.string.family_member_applys)));
        } else {
            ta7Var = ta7Var2;
        }
        h82 h82Var3 = new h82((ArrayList) ta7Var.getValue());
        h82Var3.i = 4.0f;
        h82Var3.h = 18.0f;
        h82Var3.l = this;
        h82Var3.c = getResources().getDimension(R.dimen.dp_16);
        h82Var3.d = R.color.mm_theme;
        h82Var3.j = 16.0f;
        h82Var3.k = 16.0f;
        this.n = h82Var3;
        td tdVar22 = this.d;
        if (tdVar22 == null) {
            Intrinsics.h("binding");
            throw 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0287: THROW (r4v2 java.lang.String) (LINE:648) in method: com.wooya.mobile.ui.family.FamilyHomePageActivity.getFamilyInfoSuccess(com.tongdaxing.xchat_core.family.FamilyInfoBean):void, file: /data/user/0/ahmad.com.Professor/cache/decompile_work/1797266792150/_staging/jadx_dex_extract_0/classes5.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3$jadx-core-codegen-ClassGen(ClassGen.java:299)
                	at jadx.core.codegen.ClassGen$$ExternalSyntheticLambda2.accept(D8$$SyntheticClass:0)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                	at java.util.stream.SortedOps$RefSortingSink$$ExternalSyntheticLambda0.accept(D8$$SyntheticClass:0)
                	at java.util.ArrayList.forEach(ArrayList.java:1621)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:263)
                	at java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:301)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:575)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:564)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:135)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:267)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:657)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                	at jadx.core.codegen.CodeGen$$ExternalSyntheticLambda1.call(D8$$SyntheticClass:0)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v2 java.lang.String
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 1079
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.family.FamilyHomePageActivity.getFamilyInfoSuccess(com.tongdaxing.xchat_core.family.FamilyInfoBean):void");
        }

        @Override // defpackage.qt4
        public final void j0(long j) {
            a34 a34Var = this.l;
            if (a34Var != null) {
                a34Var.d();
            }
            CommonSelectPopupDialog commonSelectPopupDialog = this.i;
            if (commonSelectPopupDialog != null) {
                commonSelectPopupDialog.dismiss();
            }
            CommonSelectPopupDialog commonSelectPopupDialogA = du4.a(du4.c, null, new zr4(this, j, 1));
            this.i = commonSelectPopupDialogA;
            commonSelectPopupDialogA.show(getSupportFragmentManager(), "showResetDialog");
        }

        @Override // defpackage.qt4
        public final void m0(long j) {
            a34 a34Var = this.l;
            if (a34Var != null) {
                a34Var.d();
            }
            CommonSelectPopupDialog commonSelectPopupDialog = this.i;
            if (commonSelectPopupDialog != null) {
                commonSelectPopupDialog.dismiss();
            }
            int i = du4.b;
            FamilyInfoBean familyInfoBean = this.m;
            CommonSelectPopupDialog commonSelectPopupDialogA = du4.a(i, familyInfoBean != null ? familyInfoBean.getPrivateBackgrounds() : null, new zr4(this, j, 3));
            this.i = commonSelectPopupDialogA;
            commonSelectPopupDialogA.show(getSupportFragmentManager(), "showResetDialog");
        }

        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            td tdVarInflate = td.inflate(getLayoutInflater());
            tdVarInflate.getClass();
            this.d = tdVarInflate;
            setContentView(tdVarInflate.a);
            UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
            int i = 0;
            int i2 = 1;
            this.o = cacheLoginUserInfo != null && cacheLoginUserInfo.isOuterTube();
            BaseApplication.INSTANCE.getViewModel(AppViewModel.class).getDotList().e(this, new qc0(15, new wr4(this, 9)));
            getLifecycle().a(new cu4(new wr4(this, i2)));
            td tdVar = this.d;
            if (tdVar == null) {
                Intrinsics.h("binding");
                throw null;
            }
            BannerViewPager bannerViewPager = tdVar.b;
            bannerViewPager.m(16, 16, n10.I(bannerViewPager.getContext(), 80.0f));
            at0 at0Var = bannerViewPager.h.a;
            int i3 = 4;
            at0Var.d = 4;
            at0Var.n.b = 4;
            Context context = bannerViewPager.getContext();
            context.getClass();
            bannerViewPager.q(iff.Q(context));
            Context context2 = bannerViewPager.getContext();
            context2.getClass();
            int i4 = 2;
            bannerViewPager.h.a.d = iff.Q(context2) ? 2 : 4;
            bannerViewPager.n(855638016, Integer.MIN_VALUE);
            bannerViewPager.h.a.n.m = false;
            bannerViewPager.l(n10.I(bannerViewPager.getContext(), 6.0f));
            int I = n10.I(bannerViewPager.getContext(), 6.0f);
            int I2 = n10.I(bannerViewPager.getContext(), 10.0f);
            je6 je6Var = bannerViewPager.h.a.n;
            je6Var.i = I;
            je6Var.j = I2;
            bannerViewPager.j = this.q;
            bannerViewPager.a(this.p);
            Context context3 = bannerViewPager.getContext();
            context3.getClass();
            bannerViewPager.q(iff.Q(context3));
            bannerViewPager.j(true);
            bannerViewPager.i(true);
            bannerViewPager.f(getLifecycle());
            td tdVar2 = this.d;
            if (tdVar2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setOneClickListener(tdVar2.e, new wr4(this, i4));
            td tdVar3 = this.d;
            if (tdVar3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setOneClickListener(tdVar3.j, new wr4(this, 3));
            td tdVar4 = this.d;
            if (tdVar4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setOneClickListener(tdVar4.f, new wr4(this, i3));
            td tdVar5 = this.d;
            if (tdVar5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            int i5 = 5;
            CommonViewExtKt.setOneClickListener(tdVar5.o, new wr4(this, i5));
            td tdVar6 = this.d;
            if (tdVar6 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            tdVar6.y.registerOnPageChangeCallback(new ds4(this));
            td tdVar7 = this.d;
            if (tdVar7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.visible(tdVar7.p, ((Boolean) this.h.getValue()).booleanValue());
            td tdVar8 = this.d;
            if (tdVar8 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            int i6 = 6;
            CommonViewExtKt.setOneClickListener(tdVar8.p, new wr4(this, i6));
            td tdVar9 = this.d;
            if (tdVar9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setOneClickListener(tdVar9.g, new wr4(this, 7));
            td tdVar10 = this.d;
            if (tdVar10 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setOneClickListener(tdVar10.d, new wr4(this, 8));
            td tdVar11 = this.d;
            if (tdVar11 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            tdVar11.i.setHelpClick(new yr4(this, i2));
            td tdVar12 = this.d;
            if (tdVar12 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            tdVar12.i.setTaskClick(new yr4(this, i3));
            td tdVar13 = this.d;
            if (tdVar13 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            tdVar13.i.setRankClick(new yr4(this, i5));
            td tdVar14 = this.d;
            if (tdVar14 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            tdVar14.i.setLevelClick(new yr4(this, i6));
            td tdVar15 = this.d;
            if (tdVar15 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            tdVar15.c.setOnClickListener(new View.OnClickListener() { // from class: bs4
                public final void onClick(View view) {
                    FamilyHomePageActivity familyHomePageActivity = this.a;
                    FamilyInfoBean familyInfoBean = familyHomePageActivity.m;
                    if (familyInfoBean != null) {
                        if (familyInfoBean.getRoleStatus() == 1) {
                            jm3 dialogManager = familyHomePageActivity.getDialogManager();
                            if (dialogManager != null) {
                                FamilyInfoBean familyInfoBean2 = familyHomePageActivity.m;
                                dialogManager.m(familyHomePageActivity.getString(R.string.family_disband_title, new Object[]{familyInfoBean2 != null ? familyInfoBean2.getFamilyName() : null}), true, new cq3(11, familyHomePageActivity, familyInfoBean));
                                return;
                            }
                            return;
                        }
                        jm3 dialogManager2 = familyHomePageActivity.getDialogManager();
                        if (dialogManager2 != null) {
                            FamilyInfoBean familyInfoBean3 = familyHomePageActivity.m;
                            dialogManager2.m(familyHomePageActivity.getString(R.string.family_member_exit_tip, new Object[]{familyInfoBean3 != null ? familyInfoBean3.getFamilyName() : null}), true, new xr4(familyHomePageActivity, 3));
                        }
                    }
                }
            });
            td tdVar16 = this.d;
            if (tdVar16 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setOneClickListener(tdVar16.q, new wr4(this, i));
            getSupportFragmentManager().g0("FamilyHomeApplysFragment_RESULT", this, new xr4(this, i));
            getSupportFragmentManager().g0("FamilyTaskDialog_RESULT", this, new xr4(this, i2));
            getMvpPresenter().getFamilyInfo(s1());
        }

        @Override // defpackage.qt4
        public final void p(long j) {
            a34 a34Var = this.l;
            if (a34Var != null) {
                a34Var.d();
            }
            CommonSelectPopupDialog commonSelectPopupDialog = this.i;
            if (commonSelectPopupDialog != null) {
                commonSelectPopupDialog.dismiss();
            }
            CommonSelectPopupDialog commonSelectPopupDialogA = du4.a(du4.d, null, new zr4(this, j, 2));
            this.i = commonSelectPopupDialogA;
            commonSelectPopupDialogA.show(getSupportFragmentManager(), "showResetDialog");
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment, com.wooya.mobile.ui.family.dialog.FamilyWarringDialog] */
        @Override // defpackage.qt4
        public final void p0(long j) {
            a34 a34Var = this.l;
            if (a34Var != null) {
                a34Var.d();
            }
            TakePhotoFragmentDialog takePhotoFragmentDialog = this.j;
            if (takePhotoFragmentDialog != null) {
                takePhotoFragmentDialog.dismiss();
            }
            ?? familyWarringDialog = new FamilyWarringDialog();
            familyWarringDialog.a = new as4(this, j, 0);
            this.j = familyWarringDialog;
            a0 supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            familyWarringDialog.show(supportFragmentManager, "FamilyWarringDialog");
        }

        @Override // defpackage.l56
        public final void r(long j) {
            getMvpPresenter().getFamilyInfo(s1());
        }

        public final long s1() {
            return ((Number) this.g.getValue()).longValue();
        }

        public final void u1(int i, boolean z) {
            FamilyInfoBean familyInfoBean = this.m;
            if (familyInfoBean == null) {
                return;
            }
            boolean z2 = false;
            if (z) {
                td tdVar = this.d;
                if (tdVar == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.visible(tdVar.e, false);
                td tdVar2 = this.d;
                if (tdVar2 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.visible(tdVar2.f, false);
                td tdVar3 = this.d;
                if (tdVar3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.visible(tdVar3.c, familyInfoBean.getRoleStatus() != 0);
                td tdVar4 = this.d;
                if (tdVar4 != null) {
                    tdVar4.c.setText(familyInfoBean.getRoleStatus() == 1 ? getString(R.string.family_disband) : getString(R.string.family_exit));
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
            if (this.o) {
                td tdVar5 = this.d;
                if (tdVar5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.visible(tdVar5.e, false);
                td tdVar6 = this.d;
                if (tdVar6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.visible(tdVar6.f, false);
                td tdVar7 = this.d;
                if (tdVar7 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                tdVar7.e.setText(getString(R.string.family_outtobe_cannot_create));
                td tdVar8 = this.d;
                if (tdVar8 != null) {
                    tdVar8.e.changeSolidColor(855638016);
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
            boolean zBooleanValue = ((Boolean) this.h.getValue()).booleanValue();
            td tdVar9 = this.d;
            if (zBooleanValue) {
                if (tdVar9 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.visible(tdVar9.e, false);
                td tdVar10 = this.d;
                if (tdVar10 != null) {
                    CommonViewExtKt.visible(tdVar10.f, false);
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
            if (tdVar9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.visible(tdVar9.e, familyInfoBean.getRoleStatus() == 0 && i != 2);
            td tdVar11 = this.d;
            if (tdVar11 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.visible(tdVar11.f, (familyInfoBean.getRoleStatus() == 1 || familyInfoBean.getRoleStatus() == 2) && i == 2 && familyInfoBean.getCompleteMemberNum() != familyInfoBean.getCurrentMemberNum() && familyInfoBean.isMyFamily());
            td tdVar12 = this.d;
            if (tdVar12 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            LinearLayout linearLayout = tdVar12.r;
            if (familyInfoBean.getRoleStatus() != 0 && (i == 0 || i == 1)) {
                z2 = true;
            }
            CommonViewExtKt.visible(linearLayout, z2);
            int buttonStatus = familyInfoBean.getButtonStatus();
            if (buttonStatus == 1) {
                td tdVar13 = this.d;
                if (tdVar13 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                tdVar13.e.setText(getString(R.string.team_apply_to_join));
                td tdVar14 = this.d;
                if (tdVar14 != null) {
                    tdVar14.e.changeSolidColor(-41388);
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
            if (buttonStatus == 2) {
                td tdVar15 = this.d;
                if (tdVar15 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                tdVar15.e.setText(getString(R.string.wait_review));
                td tdVar16 = this.d;
                if (tdVar16 != null) {
                    tdVar16.e.changeSolidColor(855638016);
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
            if (buttonStatus == 3) {
                td tdVar17 = this.d;
                if (tdVar17 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                tdVar17.e.setText(getString(R.string.family_member_over));
                td tdVar18 = this.d;
                if (tdVar18 != null) {
                    tdVar18.e.changeSolidColor(855638016);
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
            if (buttonStatus == 4) {
                td tdVar19 = this.d;
                if (tdVar19 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                tdVar19.e.setText(getString(R.string.family_over));
                td tdVar20 = this.d;
                if (tdVar20 != null) {
                    tdVar20.e.changeSolidColor(855638016);
                    return;
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
            if (buttonStatus != 5) {
                return;
            }
            td tdVar21 = this.d;
            if (tdVar21 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            tdVar21.e.setText(getString(R.string.family_exit));
            td tdVar22 = this.d;
            if (tdVar22 != null) {
                tdVar22.e.changeSolidColor(-41388);
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }

        @Override // defpackage.l56
        public final void w4() {
            getMvpPresenter().getFamilyInfo(s1());
        }

        public final void N2() {
        }

        @Override // com.wooya.mobile.base.activity.BaseActivity
        public /* bridge */ /* synthetic */ void showLoading(View view) {
        }
    }
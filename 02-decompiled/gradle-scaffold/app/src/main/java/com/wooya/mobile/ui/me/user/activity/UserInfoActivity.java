package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.juxiao.androidx.widget.DrawableTextView;
import com.netease.nim.uikit.NimUIKit;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.AccountBanInfo;
import com.tongdaxing.xchat_core.bean.RoomMemberCustomizeCar;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.ext.StringExtKt;
import com.tongdaxing.xchat_core.ext.ViewExtKt;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.im.friend.IIMFriendCore;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.user.bean.cp.CpConfig;
import com.tongdaxing.xchat_core.user.bean.cp.CpPetConfig;
import com.tongdaxing.xchat_core.user.bean.cp.CpPetInfo;
import com.tongdaxing.xchat_core.user.bean.cp.UserCpInfoMain;
import com.tongdaxing.xchat_core.user.bean.user.CustomizeSvgaBean;
import com.tongdaxing.xchat_core.user.bean.user.UnionInfoBean;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.bean.user.UserTreeInfoBean;
import com.tongdaxing.xchat_core.user.bean.vip.VipDetailInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserClient;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.dynamic.fragment.DynamicMyPostFragment;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.fragment.UserInfoBaseFragment;
import com.wooya.mobile.ui.me.user.fragment.UserInfoHonorFragment;
import com.wooya.mobile.ui.me.user.fragment.UserRelationFragment;
import com.wooya.mobile.ui.me.user.widget.FloatingScreenView;
import com.wooya.mobile.ui.me.user.widget.WearBadgeView;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import com.wooya.mobile.ui.widget.user.UserHeadView;
import com.wooya.mobile.ui.widget.view.CustomSvgaView;
import defpackage.a9b;
import defpackage.c66;
import defpackage.co2;
import defpackage.dp2;
import defpackage.ev2;
import defpackage.fo2;
import defpackage.hxb;
import defpackage.in2;
import defpackage.k82;
import defpackage.np2;
import defpackage.r82;
import defpackage.ta7;
import defpackage.tg;
import defpackage.ug;
import defpackage.vm7;
import defpackage.wt6;
import defpackage.wxb;
import defpackage.z42;
import defpackage.zg7;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.d;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Other User / Visitor View, Store Buyer / Gifter vs Wearer (Frames & Entrances), VIP / Noble / CP Couple / Paid Access
 * Other-User / Visitor Signals: beuid, followNum
 * Domain Role Signals: headwearUrl, headwearVggUrl, carUrl, vipGrade
 * Key Role Branches:
 *   - L387 [VIP / CP / Paid]: if ((6 > vipGrade || vipGrade >= 11) && ((idFrame = userInfo.getIdFrame()) == null || idFrame.le
 */
public final class UserInfoActivity extends BaseMvpActivity<c66, MinePresenter> implements c66, k82 {
    public static final /* synthetic */ int x = 0;
    public long c;
    public UserInfo d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CommonSelectPopupDialog h;
    public UserInfoBaseFragment i;
    public WearBadgeView j;
    public ui m;
    public int q;
    public boolean r;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final ArrayList k = new ArrayList();
    public final ta7 l = a.b(new pyc(16));
    public final ta7 n = a.a(LazyThreadSafetyMode.NONE, new nud(this, 0));
    public final ta7 o = a.b(new nud(this, 2));
    public final ug p = registerForActivityResult(new tg(1), new sqb(27));
    public int s = -1;

    public static final Unit L0(boolean z, UserInfoActivity userInfoActivity, boolean z2) {
        if (z2) {
            if (z) {
                int i = CommonWebViewActivity.S;
                f18.H0(userInfoActivity, BaseUrl.createLevelUrl(3));
            } else {
                int i2 = CommonWebViewActivity.S;
                f18.H0(userInfoActivity, BaseUrl.THREE_LEVEL + "?beuid=" + userInfoActivity.c);
            }
            FirebaseStatisticManager.onFirebaseEvent("Click_personal_Growth_entrance_V1650");
        } else {
            if (!((MinePresenter) userInfoActivity.getMvpPresenter()).isMyself(userInfoActivity.c)) {
                FirebaseStatisticManager.onFirebaseEvent("ClickOthersCPPet_1730");
            }
            UserInfo userInfo = userInfoActivity.d;
            if (userInfo != null) {
                long j = userInfoActivity.c;
                UserCpInfoMain userCpInfoVO = userInfo.getUserCpInfoVO();
                ph8.X0(userInfoActivity, j, userCpInfoVO != null ? userCpInfoVO.getCpId() : null);
            } else {
                wt6.F(userInfoActivity.TAG, "onCoupleClickListener -- userInfo is null.", 711);
            }
        }
        return Unit.a;
    }

    @Override // defpackage.c66
    public final void C(ArrayList arrayList) {
        boolean zIsEmpty = arrayList.isEmpty();
        WearBadgeView wearBadgeView = this.j;
        if (zIsEmpty) {
            if (wearBadgeView != null) {
                wearBadgeView.setupGiftBadgeView((List) null);
                return;
            }
            return;
        }
        if (wearBadgeView == null) {
            ui uiVar = this.m;
            if (uiVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            View viewInflate = uiVar.getRoot().findViewById(R.id.stub_wear_badges).inflate();
            viewInflate.getClass();
            wearBadgeView = (WearBadgeView) viewInflate;
            this.j = wearBadgeView;
            wearBadgeView.setOnClickListener(new vud(this));
        }
        wearBadgeView.setupGiftBadgeView(arrayList);
    }

    @Override // defpackage.c66
    public final void H(boolean z) {
        this.e = z;
    }

    public final void R0(int i) {
        int i2;
        CommonSelectPopupDialog commonSelectPopupDialogV;
        switch (i) {
            case 1:
                i2 = R.string.userinfo_operate_reset_avatar_sure;
                break;
            case 2:
                i2 = R.string.userinfo_operate_reset_nick_sure;
                break;
            case 3:
                i2 = R.string.userinfo_operate_reset_sex_sure;
                break;
            case 4:
                i2 = R.string.userinfo_operate_reset_signature_sure;
                break;
            case 5:
                i2 = R.string.userinfo_operate_reset_photo;
                break;
            case 6:
                i2 = R.string.userinfo_operate_reset_voice_sure;
                break;
            case 7:
                i2 = R.string.userinfo_operate_reset_video_sure;
                break;
            default:
                i2 = R.string.userinfo_operate_reset_tip;
                break;
        }
        if (i == 3) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            ArrayList arrayList = CommonSelectPopupDialog.k;
            commonSelectPopupDialogV = gw6.V(i2, new y94(ref$IntRef, 2), new cy(this, ref$IntRef, i, 17));
            this.h = commonSelectPopupDialogV;
        } else if (i != 5) {
            ArrayList arrayList2 = CommonSelectPopupDialog.k;
            commonSelectPopupDialogV = gw6.W(i2, new ajf(this, i, 24));
            this.h = commonSelectPopupDialogV;
        } else {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ArrayList arrayList3 = CommonSelectPopupDialog.k;
            commonSelectPopupDialogV = gw6.V(i2, new muc(17, ref$ObjectRef, this), new cy(ref$ObjectRef, this, i, 18));
            this.h = commonSelectPopupDialogV;
        }
        showDialogFragment(commonSelectPopupDialogV);
    }

    @Override // defpackage.c66
    public final void V1(UserTreeInfoBean userTreeInfoBean) {
        ui uiVar = this.m;
        if (uiVar != null) {
            uiVar.M.d(userTreeInfoBean != null ? userTreeInfoBean.getTreePic() : null);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void X0(UserInfo userInfo) {
        String idFrame;
        String petTypeChooseShow;
        Map<String, List<CpPetConfig>> petMap;
        List<CpPetConfig> list;
        ArrayList arrayList = this.k;
        Object objN = CollectionsKt.N(1, arrayList);
        UserInfoHonorFragment userInfoHonorFragment = objN instanceof UserInfoHonorFragment ? (UserInfoHonorFragment) objN : null;
        if (userInfoHonorFragment != null) {
            userInfoHonorFragment.T6(userInfo.getUserBadges());
            Unit unit = Unit.a;
        }
        Object objN2 = CollectionsKt.N(1, arrayList);
        UserInfoHonorFragment userInfoHonorFragment2 = objN2 instanceof UserInfoHonorFragment ? (UserInfoHonorFragment) objN2 : null;
        if (userInfoHonorFragment2 != null) {
            userInfoHonorFragment2.V6(userInfo);
            Unit unit2 = Unit.a;
        }
        Object objN3 = CollectionsKt.N(2, arrayList);
        UserRelationFragment userRelationFragment = objN3 instanceof UserRelationFragment ? (UserRelationFragment) objN3 : null;
        if (userRelationFragment != null) {
            userRelationFragment.T6(userInfo);
            Unit unit3 = Unit.a;
        }
        ui uiVar = this.m;
        if (uiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ConstraintLayout constraintLayout = uiVar.f;
        constraintLayout.getClass();
        CommonViewExtKt.setGray(constraintLayout, userInfo.isInBanTime());
        ui uiVar2 = this.m;
        if (uiVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(uiVar2.k, userInfo.isInBanTime());
        ui uiVar3 = this.m;
        if (uiVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar3.N.I(userInfo.avatar, userInfo.headwearUrl, userInfo.headwearVggUrl, userInfo.getCustomizeHeadwear());
        ui uiVar4 = this.m;
        if (uiVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        UserHeadView userHeadView = uiVar4.N;
        userInfo.isRoomOpenFlag();
        userHeadView.getClass();
        VipDetailInfo vip = userInfo.getVip();
        String vggUrl = vip != null ? vip.getVggUrl() : null;
        if (vggUrl == null || vggUrl.length() == 0) {
            ui uiVar5 = this.m;
            if (uiVar5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            SVGAImageView sVGAImageView = uiVar5.w;
            sVGAImageView.getClass();
            a9b.a(sVGAImageView, null);
            ui uiVar6 = this.m;
            if (uiVar6 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(uiVar6.w);
            ui uiVar7 = this.m;
            if (uiVar7 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            SVGAImageView sVGAImageView2 = uiVar7.w;
            VipDetailInfo vip2 = userInfo.getVip();
            ImgExtKt.loadNobleIcon(sVGAImageView2, vip2 != null ? vip2.getVipPic() : null);
        } else {
            ui uiVar8 = this.m;
            if (uiVar8 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            SVGAImageView sVGAImageView3 = uiVar8.w;
            sVGAImageView3.getClass();
            VipDetailInfo vip3 = userInfo.getVip();
            a9b.a(sVGAImageView3, vip3 != null ? vip3.getDecryptVggUrl() : null);
        }
        ui uiVar9 = this.m;
        if (uiVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar9.K.setText(userInfo.nick);
        int lurkStatus = userInfo.getLurkStatus();
        ui uiVar10 = this.m;
        if (lurkStatus == 0) {
            if (uiVar10 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            uiVar10.A.setDate(-99, getResources().getDimensionPixelSize(R.dimen.dp_100));
        } else {
            if (uiVar10 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            uiVar10.A.setDate(userInfo.getActiveHourDiff(), getResources().getDimensionPixelSize(R.dimen.dp_100));
        }
        ui uiVar11 = this.m;
        if (uiVar11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar11.e.setupUserLiveView(userInfo);
        ui uiVar12 = this.m;
        if (uiVar12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar12.D.setText(String.valueOf(userInfo.fansNum));
        ui uiVar13 = this.m;
        if (uiVar13 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar13.G.setText(String.valueOf(userInfo.followNum));
        ui uiVar14 = this.m;
        if (uiVar14 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar14.b.O(userInfo, getLifecycle());
        VipDetailInfo vip4 = userInfo.getVip();
        int vipGrade = vip4 != null ? vip4.getVipGrade() : 0;
        ui uiVar15 = this.m;
        if (uiVar15 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar15.x.setVip(vipGrade);
        ui uiVar16 = this.m;
        if (uiVar16 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar16.K.setVip(vipGrade);
        if ((6 > vipGrade || vipGrade >= 11) && ((idFrame = userInfo.getIdFrame()) == null || idFrame.length() == 0)) { // [ROLE: VIP / CP / Paid]
            ui uiVar17 = this.m;
            if (uiVar17 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(uiVar17.J);
            ui uiVar18 = this.m;
            if (uiVar18 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(uiVar18.I);
            ui uiVar19 = this.m;
            if (uiVar19 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            DrawableTextView drawableTextView = uiVar19.I;
            Locale locale = Locale.US;
            String string = getString(R.string.me_user_id);
            string.getClass();
            drawableTextView.setText(String.format(locale, string, Arrays.copyOf(new Object[]{Long.valueOf(userInfo.erbanNo)}, 1)));
        } else {
            ui uiVar20 = this.m;
            if (uiVar20 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(uiVar20.J);
            ui uiVar21 = this.m;
            if (uiVar21 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(uiVar21.I);
            ui uiVar22 = this.m;
            if (uiVar22 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            uiVar22.J.I(userInfo.erbanNo, R.dimen.dp_12, vipGrade, userInfo.getIdFrame());
        }
        ui uiVar23 = this.m;
        if (uiVar23 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecycledImageView recycledImageView = uiVar23.q;
        CountryInfo countryInfo = userInfo.countryInfo;
        ImgExtKt.loadNationalFlag(recycledImageView, countryInfo != null ? countryInfo.getCountryIcon() : null);
        ui uiVar24 = this.m;
        if (uiVar24 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = uiVar24.L;
        appCompatTextView.getClass();
        ViewExtKt.setLeftDrawable(appCompatTextView, R.mipmap.iv_sign_span);
        ui uiVar25 = this.m;
        if (uiVar25 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar25.L.setText(StringUtils.isNotEmpty(userInfo.userDesc) ? userInfo.userDesc : getString(R.string.other_signature_text2));
        ui uiVar26 = this.m;
        if (uiVar26 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar26.u.setImageResource(userInfo.gender == 1 ? R.mipmap.ic_user_info_gender_male : R.mipmap.ic_user_info_gender_female);
        ui uiVar27 = this.m;
        if (uiVar27 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(uiVar27.u, userInfo.gender != 0);
        UserCpInfoMain userCpInfoVO = userInfo.getUserCpInfoVO();
        if (userCpInfoVO != null) {
            CpPetInfo cpPetInfoVO = userCpInfoVO.getCpPetInfoVO();
            if (cpPetInfoVO == null || (petTypeChooseShow = cpPetInfoVO.getPetTypeChooseShow()) == null) {
                petTypeChooseShow = "-1";
            }
            Integer intOrNull = StringsKt.toIntOrNull(petTypeChooseShow);
            int petGrade = userCpInfoVO.getPetGrade(intOrNull != null ? intOrNull.intValue() : -1);
            CpConfig cpConfig = DemoCache.readCpConfig();
            if (cpConfig != null && (petMap = cpConfig.getPetMap()) != null && (list = (List) petMap.get(petTypeChooseShow)) != null) {
                ArrayList arrayList2 = new ArrayList(z42.o(list, 10));
                for (CpPetConfig cpPetConfig : list) {
                    if (cpPetConfig.getGrade() == petGrade) {
                        ui uiVar28 = this.m;
                        if (uiVar28 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        uiVar28.M.c(cpPetConfig);
                    }
                    arrayList2.add(Unit.a);
                }
            }
        }
        String personalBgPic = userInfo.getPersonalBgPic();
        if (personalBgPic == null || personalBgPic.length() == 0) {
            ui uiVar29 = this.m;
            if (uiVar29 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(uiVar29.m);
            ui uiVar30 = this.m;
            if (uiVar30 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(uiVar30.n);
            ui uiVar31 = this.m;
            if (uiVar31 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(uiVar31.o);
        } else {
            ui uiVar32 = this.m;
            if (uiVar32 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            if (!uiVar32.o.hasImage()) {
                zg7 lifecycle = getLifecycle();
                String personalBgPic2 = userInfo.getPersonalBgPic();
                personalBgPic2.getClass();
                com.tongdaxing.erban.libcommon.glide.a.b(this, lifecycle, personalBgPic2, new g(this, userInfo, vipGrade));
            }
        }
        if (TextUtils.isEmpty(userInfo.getDuckweed())) {
            VipDetailInfo vip5 = userInfo.getVip();
            if ((vip5 != null ? vip5.getVipGrade() : 0) >= 9) {
                ui uiVar33 = this.m;
                if (uiVar33 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(uiVar33.h);
                ui uiVar34 = this.m;
                if (uiVar34 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                FloatingScreenView floatingScreenView = uiVar34.h;
                VipDetailInfo vip6 = userInfo.getVip();
                floatingScreenView.a(vip6 != null ? vip6.getVipGrade() : 0);
            }
        } else {
            ui uiVar35 = this.m;
            if (uiVar35 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(uiVar35.h);
            ui uiVar36 = this.m;
            if (uiVar36 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            FloatingScreenView floatingScreenView2 = uiVar36.h;
            String duckweed = userInfo.getDuckweed();
            duckweed.getClass();
            floatingScreenView2.b(duckweed);
        }
        boolean z = this.v;
        RoomMemberCustomizeCar customizeCar = userInfo.getCustomizeCar();
        wt6.F("UserInfoActivity", "setupUserInfo " + z + StringUtils.SPACE + (customizeCar != null ? customizeCar.getVideoUrl() : null), 711);
        if (!this.v) {
            if (TextUtils.isEmpty(userInfo.getCarVideoUrl())) {
                RoomMemberCustomizeCar customizeCar2 = userInfo.getCustomizeCar();
                if (TextUtils.isEmpty(customizeCar2 != null ? customizeCar2.getVideoUrl() : null)) {
                    RoomMemberCustomizeCar customizeCar3 = userInfo.getCustomizeCar();
                    if (TextUtils.isEmpty(customizeCar3 != null ? customizeCar3.getVggUrl() : null)) {
                        boolean zIsEmpty = TextUtils.isEmpty(userInfo.carUrl);
                        ui uiVar37 = this.m;
                        if (zIsEmpty) {
                            if (uiVar37 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            CommonViewExtKt.setGone(uiVar37.Q);
                            ui uiVar38 = this.m;
                            if (uiVar38 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            CommonViewExtKt.setGone(uiVar38.C);
                            ui uiVar39 = this.m;
                            if (uiVar39 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            CommonViewExtKt.setGone(uiVar39.g);
                        } else {
                            if (uiVar37 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            CommonViewExtKt.setVisible(uiVar37.g);
                            ui uiVar40 = this.m;
                            if (uiVar40 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            uiVar40.C.setLoops(1);
                            ui uiVar41 = this.m;
                            if (uiVar41 == null) {
                                Intrinsics.h("_binding");
                                throw null;
                            }
                            CustomSvgaView customSvgaView = uiVar41.C;
                            customSvgaView.getClass();
                            a9b.g(customSvgaView, StringExtKt.toDecrypt(userInfo.carUrl));
                            this.v = true;
                        }
                    } else {
                        ui uiVar42 = this.m;
                        if (uiVar42 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.setVisible(uiVar42.g);
                        ui uiVar43 = this.m;
                        if (uiVar43 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        uiVar43.C.setLoops(1);
                        ui uiVar44 = this.m;
                        if (uiVar44 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CustomSvgaView customSvgaView2 = uiVar44.C;
                        RoomMemberCustomizeCar customizeCar4 = userInfo.getCustomizeCar();
                        String decrypt = StringExtKt.toDecrypt(customizeCar4 != null ? customizeCar4.getVggUrl() : null);
                        CustomizeSvgaBean customizeSvgaBean = new CustomizeSvgaBean();
                        RoomMemberCustomizeCar customizeCar5 = userInfo.getCustomizeCar();
                        customizeSvgaBean.setVggUrl(customizeCar5 != null ? customizeCar5.getVggUrl() : null);
                        RoomMemberCustomizeCar customizeCar6 = userInfo.getCustomizeCar();
                        customizeSvgaBean.setImages(customizeCar6 != null ? customizeCar6.getImages() : null);
                        RoomMemberCustomizeCar customizeCar7 = userInfo.getCustomizeCar();
                        customizeSvgaBean.setTexts(customizeCar7 != null ? customizeCar7.getTexts() : null);
                        Unit unit4 = Unit.a;
                        customSvgaView2.s(decrypt, customizeSvgaBean);
                        this.v = true;
                    }
                } else {
                    CoroutineScopeExtKt.launchMain$default((np2) c.a(this), (dp2) null, (Function2) new setupUserInfo.4(this, userInfo, (in2) null), 1, (Object) null);
                    this.v = true;
                }
            } else {
                CoroutineScopeExtKt.launchMain$default((np2) c.a(this), (dp2) null, (Function2) new setupUserInfo.3(this, userInfo, (in2) null), 1, (Object) null);
                this.v = true;
            }
        }
        ui uiVar45 = this.m;
        if (uiVar45 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar45.P.J(userInfo.getPrivateAudioDTO(), ((MinePresenter) getMvpPresenter()).isMyself(this.c));
        ui uiVar46 = this.m;
        if (uiVar46 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar46.O.setupUserLiveView(userInfo);
    }

    public final void b1(boolean z) {
        this.g = z;
        if (!z) {
            ui uiVar = this.m;
            if (uiVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            uiVar.F.setText(getString(R.string.attention));
            ui uiVar2 = this.m;
            if (uiVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            uiVar2.s.setImageResource(R.mipmap.ic_user_info_not_attention);
            ui uiVar3 = this.m;
            if (uiVar3 != null) {
                uiVar3.t.changeGradientColor(new int[]{-36270, -109986});
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        boolean zIsMyFriend = ((IIMFriendCore) fo2.c(IIMFriendCore.class)).isMyFriend(String.valueOf(this.c));
        ui uiVar4 = this.m;
        if (zIsMyFriend) {
            if (uiVar4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            uiVar4.F.setText(getString(R.string.both_attention));
            ui uiVar5 = this.m;
            if (uiVar5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            uiVar5.s.setImageResource(R.mipmap.ic_user_info_both_attention);
            ui uiVar6 = this.m;
            if (uiVar6 != null) {
                uiVar6.t.changeGradientColor(new int[]{-14755109, -14755109});
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (uiVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar4.F.setText(getString(R.string.has_attention));
        ui uiVar7 = this.m;
        if (uiVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar7.s.setImageResource(R.mipmap.ic_user_info_attention);
        ui uiVar8 = this.m;
        if (uiVar8 != null) {
            uiVar8.t.changeGradientColor(new int[]{-3355444, -3355444});
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public final boolean blackStatusBar() {
        return false;
    }

    @Override // defpackage.c66
    public final void c0(UnionInfoBean unionInfoBean) {
        if (unionInfoBean == null) {
            return;
        }
        showDialogFragment(f0g.L(unionInfoBean.getUnionId(), unionInfoBean.getUnionName()));
    }

    @Override // defpackage.c66
    public final void f(AccountBanInfo accountBanInfo) {
        BottomSheetDialogFragment bottomSheetDialogFragment = this.h;
        if (bottomSheetDialogFragment != null) {
            if (!bottomSheetDialogFragment.isAdded()) {
                bottomSheetDialogFragment = null;
            }
            if (bottomSheetDialogFragment != null) {
                bottomSheetDialogFragment.dismissAllowingStateLoss();
            }
        }
        if (accountBanInfo != null && accountBanInfo.getBanTime() > 0) {
            showDialogFragment(alb.q(accountBanInfo, true));
        }
        IUserCore iUserCore = (IUserCore) fo2.c(IUserCore.class);
        if (iUserCore != null) {
            iUserCore.requestUserInfo(this.c);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public final boolean needMarginBottomBar() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity
    public final void onActivityResult(int i, int i2, Intent intent) {
        UserInfoBaseFragment userInfoBaseFragment;
        if (i == 10 && i2 == -1 && (userInfoBaseFragment = this.i) != null) {
            userInfoBaseFragment.T6();
        }
        super.onActivityResult(i, i2, intent);
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraise(String str, boolean z) {
        str.getClass();
        ui uiVar = this.m;
        if (uiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar.d.setEnabled(true);
        getDialogManager().b();
        if (z) {
            toast(getString(R.string.cancel_attention_success));
        }
        if (!Intrinsics.b(str, String.valueOf(this.c))) {
            str = null;
        }
        if (str != null) {
            b1(false);
        }
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraiseFaith(String str, String str2) {
        str2.getClass();
        ui uiVar = this.m;
        if (uiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar.d.setEnabled(true);
        getDialogManager().b();
        toast(str);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onCreate(Bundle bundle) throws IllegalStateException, RuntimeException, IllegalArgumentException {
        ConsumerSingleObserver consumerSingleObserver;
        vm7 dotList;
        hxb<UserInfo> cacheUserInfoByUid;
        super.onCreate(bundle);
        ui uiVarInflate = ui.inflate(getLayoutInflater());
        uiVarInflate.getClass();
        this.m = uiVarInflate;
        setContentView(uiVarInflate.getRoot());
        long longExtra = getIntent().getLongExtra("USER_ID", 0L);
        this.c = longExtra;
        if (NimUIKit.isSystemUser(String.valueOf(longExtra))) {
            ui uiVar = this.m;
            if (uiVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(uiVar.A);
        }
        IUserCore iUserCore = (IUserCore) fo2.c(IUserCore.class);
        if (iUserCore == null || (cacheUserInfoByUid = iUserCore.getCacheUserInfoByUid(this.c, true)) == null) {
            consumerSingleObserver = null;
        } else {
            consumerSingleObserver = new ConsumerSingleObserver(new m0d(new l4d(18), 14), new m0d(new l4d(19), 15));
            cacheUserInfoByUid.d(consumerSingleObserver);
        }
        addDisposable(consumerSingleObserver);
        boolean zIsMyself = getMvpPresenter().isMyself(this.c);
        ui uiVar2 = this.m;
        if (uiVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar2.j.setOnClickListener(new mud(this));
        ui uiVar3 = this.m;
        if (uiVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar3.v.setOnClickListener(new tud(this));
        ui uiVar4 = this.m;
        if (uiVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar4.v.setImageResource(zIsMyself ? R.mipmap.ic_me_edit_wihlt : R.mipmap.ic_user_more);
        ui uiVar5 = this.m;
        if (uiVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int i = 0;
        uiVar5.i.setVisibility(zIsMyself ? 8 : 0);
        io.reactivex.internal.operators.single.c cVar = new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(new io.reactivex.internal.operators.single.c(new wxb(Boolean.TRUE), new m0d(new qud(zIsMyself, this, 1), 10), i), new m0d(new rud(this, 2), 11), i), new m0d(new rud(this, 3), 12), i), new m0d(new qud(zIsMyself, this, 2), 13), i);
        ConsumerSingleObserver consumerSingleObserver2 = new ConsumerSingleObserver(new m0d(new l4d(16), 8), new m0d(new l4d(17), 9));
        cVar.d(consumerSingleObserver2);
        addDisposable(consumerSingleObserver2);
        ui uiVar6 = this.m;
        if (uiVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar6.o.setPanEnabled(false);
        ui uiVar7 = this.m;
        if (uiVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar7.o.setMinimumScaleType(4);
        ui uiVar8 = this.m;
        if (uiVar8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar8.p.setOnClickListener(new oud(this));
        ui uiVar9 = this.m;
        if (uiVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar9.C.setCallback(new xud(this));
        ui uiVar10 = this.m;
        if (uiVar10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar10.Q.setPlayEndCallBack(new nud(this, 1));
        ui uiVar11 = this.m;
        if (uiVar11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        MagicIndicator magicIndicator = uiVar11.z;
        r82 r82Var = new r82(this);
        r82Var.setAdapter((l82) this.o.getValue());
        r82Var.setAdjustMode(false);
        magicIndicator.setNavigator(r82Var);
        ui uiVar12 = this.m;
        if (uiVar12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        iee.b(uiVar12.z, uiVar12.R);
        Fragment fragmentE = getSupportFragmentManager().E("f0");
        UserInfoBaseFragment userInfoBaseFragmentW = fragmentE instanceof UserInfoBaseFragment ? (UserInfoBaseFragment) fragmentE : null;
        if (userInfoBaseFragmentW == null) {
            userInfoBaseFragmentW = rn2.W(this.c);
        }
        this.i = userInfoBaseFragmentW;
        ArrayList arrayList = this.k;
        arrayList.add(userInfoBaseFragmentW);
        Fragment fragmentE2 = getSupportFragmentManager().E("f1");
        UserInfoHonorFragment userInfoHonorFragmentV = fragmentE2 instanceof UserInfoHonorFragment ? (UserInfoHonorFragment) fragmentE2 : null;
        if (userInfoHonorFragmentV == null) {
            userInfoHonorFragmentV = cj3.V(this.c);
        }
        arrayList.add(userInfoHonorFragmentV);
        Fragment fragmentE3 = getSupportFragmentManager().E("f2");
        UserRelationFragment userRelationFragmentO = fragmentE3 instanceof UserRelationFragment ? (UserRelationFragment) fragmentE3 : null;
        if (userRelationFragmentO == null) {
            userRelationFragmentO = od6.O(this.c);
        }
        arrayList.add(userRelationFragmentO);
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        if (appGlobalVariable.showDynamic()) {
            Fragment fragmentE4 = getSupportFragmentManager().E("f3");
            DynamicMyPostFragment dynamicMyPostFragmentJ = fragmentE4 instanceof DynamicMyPostFragment ? (DynamicMyPostFragment) fragmentE4 : null;
            if (dynamicMyPostFragmentJ == null) {
                dynamicMyPostFragmentJ = and.J(this.c);
            }
            arrayList.add(dynamicMyPostFragmentJ);
        }
        ui uiVar13 = this.m;
        if (uiVar13 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar13.R.setAdapter(new yac(this, 6));
        ui uiVar14 = this.m;
        if (uiVar14 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar14.R.registerOnPageChangeCallback(new yud(zIsMyself, this));
        ui uiVar15 = this.m;
        if (uiVar15 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(uiVar15.r, appGlobalVariable.showDynamic() && zIsMyself);
        ui uiVar16 = this.m;
        if (uiVar16 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar16.r.setOnClickListener(new pud(this));
        ui uiVar17 = this.m;
        if (uiVar17 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar17.M.setClickCallBack(new qud(zIsMyself, this, 0));
        ui uiVar18 = this.m;
        if (uiVar18 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(uiVar18.O, new rud(this, 0));
        ui uiVar19 = this.m;
        if (uiVar19 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar19.P.setOnClickListener(new sud(this));
        float dimension = getResources().getDimension(R.dimen.dp_38);
        float dimension2 = getResources().getDimension(R.dimen.dp_44);
        ui uiVar20 = this.m;
        if (uiVar20 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar20.a.a(new uud(dimension2, this, dimension));
        if (zIsMyself && (dotList = ((AppViewModel) BaseApplication.INSTANCE.getViewModel(AppViewModel.class)).getDotList()) != null) {
            dotList.e(this, new qc0(26, new rud(this, 1)));
        }
        ui uiVar21 = this.m;
        if (uiVar21 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar21.e.setOnClickListener(new kud(this));
        ui uiVar22 = this.m;
        if (uiVar22 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar22.d.setOnClickListener(new ls8(this, 8));
        ui uiVar23 = this.m;
        if (uiVar23 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar23.c.setOnClickListener(new lud(this));
        getSupportFragmentManager().g0("EditGuildNameDialog_RESULT", this, new jud(this, 0));
        getSupportFragmentManager().g0("CpUserPagerTipDialog_RESULT", this, new jud(this, 1));
        getSupportFragmentManager().g0("UserPageVideoDetailDialog_RESULT", this, new jud(this, 2));
        FirebaseStatisticManager.onFirebaseEvent("Enter_the_personal_homepage_1780");
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.uid != this.c) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.d = userInfo;
                X0(userInfo);
            }
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onDestroy() throws CompositeException, RuntimeException {
        ui uiVar = this.m;
        if (uiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar.C.setCallback(null);
        ui uiVar2 = this.m;
        if (uiVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar2.Q.setPlayEndCallBack((Function0) null);
        ui uiVar3 = this.m;
        if (uiVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar3.b.setVideoProgressCallBack((Function1) null);
        super.onDestroy();
        ui uiVar4 = this.m;
        if (uiVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar4.M.setClickCallBack((Function1) null);
        ui uiVar5 = this.m;
        if (uiVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar5.M.a();
        ui uiVar6 = this.m;
        if (uiVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SVGAImageView sVGAImageView = uiVar6.w;
        sVGAImageView.getClass();
        a9b.a(sVGAImageView, null);
        WearBadgeView wearBadgeView = this.j;
        if (wearBadgeView != null) {
            wearBadgeView.setupGiftBadgeView((List) null);
        }
        this.j = null;
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onIsLiked(boolean z, String str) {
        str.getClass();
        if (!d.l(str, String.valueOf(this.c), false)) {
            str = null;
        }
        if (str != null) {
            b1(z);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity
    public final void onPause() {
        super.onPause();
        ui uiVar = this.m;
        if (uiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar.P.I();
        ui uiVar2 = this.m;
        if (uiVar2 != null) {
            uiVar2.b.onPause();
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onPraise(String str) {
        str.getClass();
        ui uiVar = this.m;
        if (uiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar.d.setEnabled(true);
        getDialogManager().b();
        if (!str.equals(String.valueOf(this.c))) {
            str = null;
        }
        if (str != null) {
            if (this.f) {
                toast(getString(R.string.attention_success_tip));
            }
            b1(true);
        }
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onPraiseFaith(String str, String str2) {
        str2.getClass();
        ui uiVar = this.m;
        if (uiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar.d.setEnabled(true);
        getDialogManager().b();
        toast(str);
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.uid != this.c) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.d = userInfo;
                X0(userInfo);
            }
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity
    public final void onResume() {
        IUserCore iUserCore;
        super.onResume();
        this.f = true;
        ui uiVar = this.m;
        if (uiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uiVar.b.M();
        if (this.w && (iUserCore = (IUserCore) fo2.c(IUserCore.class)) != null) {
            iUserCore.requestUserInfo(this.c);
        }
        this.w = true;
    }

    @Override // com.hule.core.mvp.base.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onStop() {
        super.onStop();
        this.f = false;
    }

    @Override // defpackage.c66
    public final void q1() {
        BottomSheetDialogFragment bottomSheetDialogFragment = this.h;
        if (bottomSheetDialogFragment != null) {
            if (!bottomSheetDialogFragment.isAdded()) {
                bottomSheetDialogFragment = null;
            }
            if (bottomSheetDialogFragment != null) {
                bottomSheetDialogFragment.dismissAllowingStateLoss();
            }
        }
        IUserCore iUserCore = (IUserCore) fo2.c(IUserCore.class);
        if (iUserCore != null) {
            iUserCore.requestUserInfo(this.c);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
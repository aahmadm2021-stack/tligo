package com.wooya.mobile.ui.club.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.a0;
import com.google.android.material.appbar.AppBarLayout;
import com.jph.takephoto.app.TakePhotoFragmentDialog;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.dynamic.DynamicConfig;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.FragmentExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.activity.BaseActivity;
import com.wooya.mobile.ui.club.activity.DynamicClubDetailActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import com.wooya.mobile.ui.dynamic.fragment.DynamicListFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.dynamic.view.ExtendTextView;
import com.wooya.mobile.ui.me.user.activity.ShareToFansActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFriendsActivity;
import com.wooya.mobile.ui.widget.dialog.CommonWarringDialog;
import com.wooya.mobile.ui.widget.dialog.d;
import defpackage.a34;
import defpackage.b63;
import defpackage.j56;
import defpackage.mq2;
import defpackage.u;
import defpackage.uc;
import defpackage.x04;
import io.agora.rtc2.video.FaceShapeAreaOptions;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 * Domain Role Signals: roleType
 * Key Role Branches:
 *   - L193 [Moderator / Ban]: if (roleType == 0) {
 */
public final class DynamicClubDetailActivity extends BaseActivity<j56, DynamicPresenter> implements j56, arb {
    public static final /* synthetic */ int n = 0;
    public final ta7 d;
    public final ta7 e;
    public DynamicClubBean f;
    public final ta7 g;
    public a34 h;
    public CommonWarringDialog i;
    public CommonSelectPopupDialog j;
    public final ta7 k;
    public uc l;
    public boolean m;

    public DynamicClubDetailActivity() {
        final int i = 0;
        this.d = kotlin.a.b(new Function0() { // from class: z04
            public final Object invoke() {
                int i2 = i;
                boolean z = false;
                DynamicClubDetailActivity dynamicClubDetailActivity = this;
                switch (i2) {
                    case 0:
                        int i3 = DynamicClubDetailActivity.n;
                        return Long.valueOf(dynamicClubDetailActivity.getIntent().getLongExtra("clubId", 0L));
                    case 1:
                        int i4 = DynamicClubDetailActivity.n;
                        DynamicClubBean parcelableExtra = dynamicClubDetailActivity.getIntent().getParcelableExtra("clubBean");
                        if (parcelableExtra instanceof DynamicClubBean) {
                            return parcelableExtra;
                        }
                        return null;
                    case 2:
                        int i5 = DynamicClubDetailActivity.n;
                        return Integer.valueOf(dynamicClubDetailActivity.getIntent().getIntExtra("color", 0));
                    default:
                        int i6 = DynamicClubDetailActivity.n;
                        return new d(dynamicClubDetailActivity, z, 240, z);
                }
            }
        });
        final int i2 = 1;
        this.e = kotlin.a.b(new Function0() { // from class: z04
            public final Object invoke() {
                int i3 = i2;
                boolean z = false;
                DynamicClubDetailActivity dynamicClubDetailActivity = this;
                switch (i3) {
                    case 0:
                        int i4 = DynamicClubDetailActivity.n;
                        return Long.valueOf(dynamicClubDetailActivity.getIntent().getLongExtra("clubId", 0L));
                    case 1:
                        int i5 = DynamicClubDetailActivity.n;
                        DynamicClubBean parcelableExtra = dynamicClubDetailActivity.getIntent().getParcelableExtra("clubBean");
                        if (parcelableExtra instanceof DynamicClubBean) {
                            return parcelableExtra;
                        }
                        return null;
                    case 2:
                        int i6 = DynamicClubDetailActivity.n;
                        return Integer.valueOf(dynamicClubDetailActivity.getIntent().getIntExtra("color", 0));
                    default:
                        int i7 = DynamicClubDetailActivity.n;
                        return new d(dynamicClubDetailActivity, z, 240, z);
                }
            }
        });
        final int i3 = 2;
        kotlin.a.b(new Function0() { // from class: z04
            public final Object invoke() {
                int i4 = i3;
                boolean z = false;
                DynamicClubDetailActivity dynamicClubDetailActivity = this;
                switch (i4) {
                    case 0:
                        int i5 = DynamicClubDetailActivity.n;
                        return Long.valueOf(dynamicClubDetailActivity.getIntent().getLongExtra("clubId", 0L));
                    case 1:
                        int i6 = DynamicClubDetailActivity.n;
                        DynamicClubBean parcelableExtra = dynamicClubDetailActivity.getIntent().getParcelableExtra("clubBean");
                        if (parcelableExtra instanceof DynamicClubBean) {
                            return parcelableExtra;
                        }
                        return null;
                    case 2:
                        int i7 = DynamicClubDetailActivity.n;
                        return Integer.valueOf(dynamicClubDetailActivity.getIntent().getIntExtra("color", 0));
                    default:
                        int i8 = DynamicClubDetailActivity.n;
                        return new d(dynamicClubDetailActivity, z, 240, z);
                }
            }
        });
        this.g = kotlin.a.b(new mq2(18));
        final int i4 = 3;
        this.k = kotlin.a.b(new Function0() { // from class: z04
            public final Object invoke() {
                int i5 = i4;
                boolean z = false;
                DynamicClubDetailActivity dynamicClubDetailActivity = this;
                switch (i5) {
                    case 0:
                        int i6 = DynamicClubDetailActivity.n;
                        return Long.valueOf(dynamicClubDetailActivity.getIntent().getLongExtra("clubId", 0L));
                    case 1:
                        int i7 = DynamicClubDetailActivity.n;
                        DynamicClubBean parcelableExtra = dynamicClubDetailActivity.getIntent().getParcelableExtra("clubBean");
                        if (parcelableExtra instanceof DynamicClubBean) {
                            return parcelableExtra;
                        }
                        return null;
                    case 2:
                        int i8 = DynamicClubDetailActivity.n;
                        return Integer.valueOf(dynamicClubDetailActivity.getIntent().getIntExtra("color", 0));
                    default:
                        int i9 = DynamicClubDetailActivity.n;
                        return new d(dynamicClubDetailActivity, z, 240, z);
                }
            }
        });
    }

    public final void B1() {
        DynamicClubBean dynamicClubBean = this.f;
        if (dynamicClubBean != null) {
            uc ucVar = this.l;
            if (ucVar == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.visible(ucVar.j, dynamicClubBean.getRoleType() != 0);
            uc ucVar2 = this.l;
            if (ucVar2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.visible(ucVar2.v, dynamicClubBean.getRoleType() == 3 || dynamicClubBean.getRoleType() == 0);
            int roleType = dynamicClubBean.getRoleType();
            uc ucVar3 = this.l;
            if (roleType == 0) { // [ROLE: Moderator / Ban]
                if (ucVar3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                ucVar3.v.setText(R.string.club_more_join);
                uc ucVar4 = this.l;
                if (ucVar4 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                ucVar4.v.changeGradientColor(new int[]{-36270, -109986});
                uc ucVar5 = this.l;
                if (ucVar5 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                ucVar5.v.setTextColor(-1);
            } else {
                if (ucVar3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                ucVar3.v.setText(R.string.club_more_joined);
                uc ucVar6 = this.l;
                if (ucVar6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                ucVar6.v.changeGradientColor(new int[]{-527630, -527630});
                uc ucVar7 = this.l;
                if (ucVar7 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                ucVar7.v.setTextColor(-5197648);
            }
            uc ucVar8 = this.l;
            if (ucVar8 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            AppCompatImageView appCompatImageView = ucVar8.k;
            ta7 ta7Var = this.g;
            CommonViewExtKt.visible(appCompatImageView, ((Boolean) ta7Var.getValue()).booleanValue());
            uc ucVar9 = this.l;
            if (ucVar9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.visible(ucVar9.c, dynamicClubBean.getRoleType() == 3);
            if (((Boolean) ta7Var.getValue()).booleanValue()) {
                int status = dynamicClubBean.getStatus();
                uc ucVar10 = this.l;
                if (status == 3) {
                    if (ucVar10 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.visible(ucVar10.f, true);
                    uc ucVar11 = this.l;
                    if (ucVar11 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.visible(ucVar11.e, false);
                    uc ucVar12 = this.l;
                    if (ucVar12 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ucVar12.n.setText(R.string.club_detail_ban_tip);
                    uc ucVar13 = this.l;
                    if (ucVar13 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.visible(ucVar13.o, true);
                    uc ucVar14 = this.l;
                    if (ucVar14 != null) {
                        ucVar14.o.setText(getString(R.string.ban_time_tip, new Object[]{dynamicClubBean.getBanDays() == -1 ? getString(R.string.ban_time_forever) : getString(R.string.ban_time_day, new Object[]{String.valueOf(dynamicClubBean.getBanDays())})}));
                        return;
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
                if (ucVar10 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.visible(ucVar10.f, false);
                uc ucVar15 = this.l;
                if (ucVar15 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.visible(ucVar15.e, true);
                uc ucVar16 = this.l;
                if (ucVar16 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.visible(ucVar16.o, false);
            } else {
                int status2 = dynamicClubBean.getStatus();
                if (status2 == 0) {
                    uc ucVar17 = this.l;
                    if (ucVar17 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.visible(ucVar17.f, true);
                    uc ucVar18 = this.l;
                    if (ucVar18 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ucVar18.n.setText(R.string.club_detail_black_tip);
                    uc ucVar19 = this.l;
                    if (ucVar19 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.visible(ucVar19.o, false);
                    uc ucVar20 = this.l;
                    if (ucVar20 != null) {
                        CommonViewExtKt.visible(ucVar20.e, false);
                        return;
                    } else {
                        Intrinsics.h("binding");
                        throw null;
                    }
                }
                if (status2 != 1) {
                    if (status2 == 3) {
                        uc ucVar21 = this.l;
                        if (ucVar21 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(ucVar21.f, true);
                        uc ucVar22 = this.l;
                        if (ucVar22 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(ucVar22.e, false);
                        uc ucVar23 = this.l;
                        if (ucVar23 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        ucVar23.n.setText(R.string.club_detail_ban_tip);
                        uc ucVar24 = this.l;
                        if (ucVar24 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(ucVar24.o, true);
                        uc ucVar25 = this.l;
                        if (ucVar25 != null) {
                            ucVar25.o.setText(getString(R.string.ban_time_tip, new Object[]{dynamicClubBean.getBanDays() == -1 ? getString(R.string.ban_time_forever) : getString(R.string.ban_time_day, new Object[]{String.valueOf(dynamicClubBean.getBanDays())})}));
                            return;
                        } else {
                            Intrinsics.h("binding");
                            throw null;
                        }
                    }
                } else {
                    if (dynamicClubBean.getPrivacyType() == 0 && dynamicClubBean.getRoleType() == 0) {
                        uc ucVar26 = this.l;
                        if (ucVar26 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        ucVar26.n.setText(R.string.club_detail_close_tip);
                        uc ucVar27 = this.l;
                        if (ucVar27 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(ucVar27.f, true);
                        uc ucVar28 = this.l;
                        if (ucVar28 != null) {
                            CommonViewExtKt.visible(ucVar28.e, false);
                            return;
                        } else {
                            Intrinsics.h("binding");
                            throw null;
                        }
                    }
                    uc ucVar29 = this.l;
                    if (ucVar29 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.visible(ucVar29.f, false);
                    uc ucVar30 = this.l;
                    if (ucVar30 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.visible(ucVar30.e, true);
                    uc ucVar31 = this.l;
                    if (ucVar31 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.visible(ucVar31.o, false);
                }
            }
            if (this.m) {
                return;
            }
            this.m = true;
            DynamicListFragment dynamicListFragment = (DynamicListFragment) FragmentExtKt.findFragmentByTagNotAdd(this, "DynamicListFragment");
            if (dynamicListFragment == null) {
                dynamicListFragment = new DynamicListFragment();
                Bundle bundle = new Bundle();
                bundle.putInt("type", 12);
                bundle.putInt("headDp", 16);
                bundle.putParcelable("clubBean", dynamicClubBean);
                dynamicListFragment.setArguments(bundle);
            }
            a0 supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.a aVarF = zk3.f(supportFragmentManager, supportFragmentManager);
            uc ucVar32 = this.l;
            if (ucVar32 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            aVarF.e(ucVar32.e.getId(), dynamicListFragment, "DynamicListFragment");
            aVarF.i(true, true);
        }
    }

    public final void E3() {
        DynamicClubBean dynamicClubBean = this.f;
        if (dynamicClubBean != null) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Circle_Share_Circle_Card_Fans_1700);
            Intent intentPutExtra = new Intent(this, ShareToFansActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_CLUB_SHARE()).putExtra("data", dynamicClubBean).putExtra("dataJson", JsonParser.toJson(dynamicClubBean));
            intentPutExtra.getClass();
            startActivity(intentPutExtra);
        }
    }

    public final void H5() {
        DynamicClubBean dynamicClubBean = this.f;
        if (dynamicClubBean != null) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Circle_Share_Circle_Card_Friends_1700);
            Intent intentPutExtra = new Intent(this, ShareToFriendsActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_CLUB_SHARE()).putExtra("data", dynamicClubBean).putExtra("dataJson", JsonParser.toJson(dynamicClubBean));
            intentPutExtra.getClass();
            startActivity(intentPutExtra);
        }
    }

    @Override // defpackage.j56
    public final void J(DynamicClubBean dynamicClubBean) {
        dynamicClubBean.getClass();
        this.f = dynamicClubBean;
        uc ucVar = this.l;
        if (ucVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(ucVar.u, dynamicClubBean.getClubType() == 1);
        uc ucVar2 = this.l;
        if (ucVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.e(ucVar2.g, dynamicClubBean.getClubLogo(), false, FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSELENGTH);
        uc ucVar3 = this.l;
        if (ucVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.J(ucVar3.i, dynamicClubBean.getClubLogo());
        uc ucVar4 = this.l;
        if (ucVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ucVar4.w.setText(dynamicClubBean.getClubName());
        uc ucVar5 = this.l;
        if (ucVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ucVar5.r.setText(getString(R.string.club_id, new Object[]{String.valueOf(dynamicClubBean.getClubNo())}));
        uc ucVar6 = this.l;
        if (ucVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ucVar6.t.setText(String.valueOf(dynamicClubBean.getMemberCount()));
        uc ucVar7 = this.l;
        if (ucVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ucVar7.p.setText(String.valueOf(dynamicClubBean.getDynamicCount()));
        uc ucVar8 = this.l;
        if (ucVar8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ExtendTextView extendTextView = ucVar8.s;
        String clubIntro = dynamicClubBean.getClubIntro();
        if (clubIntro == null) {
            clubIntro = UiStateKt.toastDefault;
        }
        extendTextView.d(n10.O(this) - n10.I(this, 28.0f), clubIntro);
        u1();
        B1();
    }

    @Override // defpackage.j56
    public final void O1(long j) {
        DynamicClubBean dynamicClubBean = this.f;
        if (dynamicClubBean != null) {
            dynamicClubBean.setRoleType(0);
        }
        DynamicClubBean dynamicClubBean2 = this.f;
        if (dynamicClubBean2 != null) {
            AppViewModel.Companion.get().updateRecentClub(dynamicClubBean2, false);
        }
        B1();
    }

    @Override // defpackage.j56
    public final void S(long j) {
        TakePhotoFragmentDialog takePhotoFragmentDialog = this.i;
        if (takePhotoFragmentDialog != null) {
            takePhotoFragmentDialog.dismiss();
        }
    }

    @Override // defpackage.j56
    public final void U2() {
        CommonSelectPopupDialog commonSelectPopupDialog = this.j;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
        getMvpPresenter().n(s1());
    }

    public final void W0() {
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        if (!appGlobalVariable.canDynamicPost()) {
            DynamicConfig dynamicConfig = appGlobalVariable.getDynamicConfig();
            int canPublishLevel = dynamicConfig != null ? dynamicConfig.getCanPublishLevel() : 10;
            SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_cant_post_tip, new Object[]{String.valueOf(canPublishLevel), String.valueOf(canPublishLevel)}));
            return;
        }
        DynamicClubBean dynamicClubBean = this.f;
        if (dynamicClubBean != null) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Circle_Share_Circle_Card_Dynamic_1700);
            Intent intent = new Intent(this, DynamicCreateActivity.class);
            intent.putExtra("initClub", (Parcelable) null);
            intent.putExtra("shareClub", dynamicClubBean);
            startActivity(intent);
        }
    }

    @Override // defpackage.j56
    public final void getDynamicClubJoinSuccess(long j) {
        DynamicClubBean dynamicClubBean = this.f;
        if (dynamicClubBean != null) {
            dynamicClubBean.setRoleType(3);
        }
        DynamicClubBean dynamicClubBean2 = this.f;
        if (dynamicClubBean2 != null) {
            AppViewModel.Companion.get().updateRecentClub(dynamicClubBean2, true);
        }
        B1();
    }

    public final boolean handleBack() {
        hideIME();
        finishAfterTransition();
        return true;
    }

    @Override // defpackage.j56
    public final void o6(long j) {
        TakePhotoFragmentDialog takePhotoFragmentDialog = this.i;
        if (takePhotoFragmentDialog != null) {
            takePhotoFragmentDialog.dismiss();
        }
        getMvpPresenter().n(j);
    }

    public final void onCreate(Bundle bundle) {
        boe zneVar;
        super.onCreate(bundle);
        uc ucVarInflate = uc.inflate(getLayoutInflater());
        ucVarInflate.getClass();
        this.l = ucVarInflate;
        setContentView(ucVarInflate.a);
        uc ucVar = this.l;
        if (ucVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int i = 0;
        CommonViewExtKt.setOneClickListener(ucVar.v, new x04(i, this));
        uc ucVar2 = this.l;
        if (ucVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int i2 = 5;
        CommonViewExtKt.setOneClickListener(ucVar2.h, new x04(i2, this));
        uc ucVar3 = this.l;
        if (ucVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(ucVar3.j, new x04(6, this));
        uc ucVar4 = this.l;
        if (ucVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(ucVar4.l, new x04(7, this));
        uc ucVar5 = this.l;
        if (ucVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ucVar5.q.setOnClickListener(new View.OnClickListener() { // from class: d14
            public final void onClick(View view) {
                DynamicClubDetailActivity dynamicClubDetailActivity = this.a;
                uc ucVar6 = dynamicClubDetailActivity.l;
                if (ucVar6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                if (ucVar6.s.getHasExtend()) {
                    uc ucVar7 = dynamicClubDetailActivity.l;
                    if (ucVar7 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ExtendTextView extendTextView = ucVar7.s;
                    if (extendTextView.a) {
                        boolean z = extendTextView.b;
                        extendTextView.b = !z;
                        extendTextView.setMaxLines(!z ? 1000 : 1);
                        extendTextView.requestLayout();
                    }
                    uc ucVar8 = dynamicClubDetailActivity.l;
                    if (ucVar8 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    View view2 = ucVar8.x;
                    ViewGroup.MarginLayoutParams layoutParams = view2.getLayoutParams();
                    layoutParams.getClass();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams;
                    uc ucVar9 = dynamicClubDetailActivity.l;
                    if (ucVar9 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ExtendTextView extendTextView2 = ucVar9.s;
                    if (extendTextView2.b) {
                        marginLayoutParams.height = extendTextView2.getExtendHeight();
                    } else {
                        marginLayoutParams.height = 0;
                    }
                    view2.setLayoutParams(marginLayoutParams);
                    uc ucVar10 = dynamicClubDetailActivity.l;
                    if (ucVar10 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ucVar10.q.setText(ucVar10.s.b ? R.string.close : R.string.expand);
                    dynamicClubDetailActivity.u1();
                }
            }
        });
        uc ucVar6 = this.l;
        if (ucVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(ucVar6.t, new x04(8, this));
        uc ucVar7 = this.l;
        if (ucVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(ucVar7.n, new x04(9, this));
        uc ucVar8 = this.l;
        if (ucVar8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(ucVar8.k, new x04(1, this));
        uc ucVar9 = this.l;
        if (ucVar9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(ucVar9.c, new x04(2, this));
        final int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dp_44) + n10.R(this);
        uc ucVar10 = this.l;
        if (ucVar10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ucVar10.b.b(new ay() { // from class: y04
            public final void a(AppBarLayout appBarLayout, int i3) {
                boe zneVar2;
                boe zneVar3;
                int i4 = DynamicClubDetailActivity.n;
                if (appBarLayout.getHeight() > 0) {
                    int height = (appBarLayout.getHeight() + i3) - dimensionPixelSize;
                    DynamicClubDetailActivity dynamicClubDetailActivity = this;
                    uc ucVar11 = dynamicClubDetailActivity.l;
                    if (height <= 10) {
                        if (ucVar11 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.setGone(ucVar11.i);
                        uc ucVar12 = dynamicClubDetailActivity.l;
                        if (ucVar12 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.setGone(ucVar12.d);
                        uc ucVar13 = dynamicClubDetailActivity.l;
                        if (ucVar13 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        ucVar13.w.setTextColor(-13421773);
                        uc ucVar14 = dynamicClubDetailActivity.l;
                        if (ucVar14 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        ImgExtKt.setTintColor(ucVar14.h, -13421773);
                        uc ucVar15 = dynamicClubDetailActivity.l;
                        if (ucVar15 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        ImgExtKt.setTintColor(ucVar15.k, -13421773);
                        uc ucVar16 = dynamicClubDetailActivity.l;
                        if (ucVar16 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        ImgExtKt.setTintColor(ucVar16.l, -13421773);
                        Window window = dynamicClubDetailActivity.getWindow();
                        e3c e3cVar = new e3c(dynamicClubDetailActivity.getWindow().getDecorView());
                        int i5 = Build.VERSION.SDK_INT;
                        if (i5 >= 35) {
                            zneVar3 = new boe(window, e3cVar);
                        } else if (i5 >= 30) {
                            zneVar3 = new aoe(window, e3cVar);
                        } else {
                            zneVar3 = i5 >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
                        }
                        zneVar3.M(true);
                        return;
                    }
                    if (ucVar11 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(ucVar11.i);
                    uc ucVar17 = dynamicClubDetailActivity.l;
                    if (ucVar17 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(ucVar17.d);
                    uc ucVar18 = dynamicClubDetailActivity.l;
                    if (ucVar18 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ucVar18.w.setTextColor(-1);
                    uc ucVar19 = dynamicClubDetailActivity.l;
                    if (ucVar19 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ImgExtKt.setTintColor(ucVar19.h, -1);
                    uc ucVar20 = dynamicClubDetailActivity.l;
                    if (ucVar20 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ImgExtKt.setTintColor(ucVar20.k, -1);
                    uc ucVar21 = dynamicClubDetailActivity.l;
                    if (ucVar21 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ImgExtKt.setTintColor(ucVar21.l, -1);
                    Window window2 = dynamicClubDetailActivity.getWindow();
                    e3c e3cVar2 = new e3c(dynamicClubDetailActivity.getWindow().getDecorView());
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 35) {
                        zneVar2 = new boe(window2, e3cVar2);
                    } else if (i6 >= 30) {
                        zneVar2 = new aoe(window2, e3cVar2);
                    } else {
                        zneVar2 = i6 >= 26 ? new zne(window2, e3cVar2) : new yne(window2, e3cVar2);
                    }
                    zneVar2.M(false);
                }
            }
        });
        int i3 = 4;
        getSupportFragmentManager().g0("DynamicListFragment_RESULT_REFRESH", this, new b63(this, i3));
        AppViewModel.Companion companion = AppViewModel.Companion;
        companion.get().getDynamicClubDetailUpdate().e(this, new u(i2, new x04(i3, this)));
        companion.get().getDynamicUpdate().e(this, new u(i2, new b(this, i)));
        Window window = getWindow();
        e3c e3cVar = new e3c(getWindow().getDecorView());
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 35) {
            zneVar = new boe(window, e3cVar);
        } else if (i4 >= 30) {
            zneVar = new aoe(window, e3cVar);
        } else {
            zneVar = i4 >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
        }
        zneVar.M(true);
        DynamicClubBean dynamicClubBean = (DynamicClubBean) this.e.getValue();
        if (dynamicClubBean != null) {
            uc ucVar11 = this.l;
            if (ucVar11 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.e(ucVar11.g, dynamicClubBean.getClubLogo(), false, FaceShapeAreaOptions.FACE_SHAPE_AREA_NOSELENGTH);
            uc ucVar12 = this.l;
            if (ucVar12 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.J(ucVar12.i, dynamicClubBean.getClubLogo());
            uc ucVar13 = this.l;
            if (ucVar13 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ucVar13.w.setText(dynamicClubBean.getClubName());
            uc ucVar14 = this.l;
            if (ucVar14 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ucVar14.r.setText(getString(R.string.club_id, new Object[]{String.valueOf(dynamicClubBean.getClubNo())}));
            uc ucVar15 = this.l;
            if (ucVar15 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ucVar15.s.d(n10.O(this) - n10.I(this, 28.0f), TextUtils.isEmpty(dynamicClubBean.getClubIntro()) ? getString(R.string.club_intro_empty) : dynamicClubBean.getClubIntro());
        }
        getMvpPresenter().n(s1());
    }

    @Override // defpackage.j56
    public final void q2(long j, boolean z) {
        DynamicClubBean dynamicClubBean = this.f;
        if (z) {
            if (dynamicClubBean != null) {
                dynamicClubBean.setViewDynamic(1);
            }
        } else if (dynamicClubBean != null) {
            dynamicClubBean.setViewDynamic(0);
        }
    }

    public final long s1() {
        return ((Number) this.d.getValue()).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    public final void u1() {
        int extendHeight;
        uc ucVar = this.l;
        if (ucVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ViewGroup.MarginLayoutParams layoutParams = ucVar.m.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams;
        uc ucVar2 = this.l;
        if (ucVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        if (ucVar2.s.getHasExtend()) {
            uc ucVar3 = this.l;
            if (ucVar3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ExtendTextView extendTextView = ucVar3.s;
            if (extendTextView.b) {
                extendHeight = extendTextView.getExtendHeight();
            } else {
                extendHeight = -2;
            }
        } else {
            extendHeight = -2;
        }
        marginLayoutParams.height = extendHeight;
        uc ucVar4 = this.l;
        if (ucVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ucVar4.m.setLayoutParams(marginLayoutParams);
        uc ucVar5 = this.l;
        if (ucVar5 != null) {
            CommonViewExtKt.visible(ucVar5.q, ucVar5.s.getHasExtend());
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
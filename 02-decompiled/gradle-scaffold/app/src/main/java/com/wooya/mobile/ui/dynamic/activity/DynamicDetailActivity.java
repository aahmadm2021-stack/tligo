package com.wooya.mobile.ui.dynamic.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a0;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.imageview.ShapeableImageView;
import com.jph.takephoto.app.TakePhotoFragmentDialog;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.glide.a;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.DynamicDetailUpdate;
import com.tongdaxing.xchat_core.DynamicGiftUserUpdate;
import com.tongdaxing.xchat_core.DynamicUserUpdate;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.dynamic.DynamicAboutMeBean;
import com.tongdaxing.xchat_core.dynamic.DynamicCommentBean;
import com.tongdaxing.xchat_core.dynamic.DynamicConfig;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailBean;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailMediaBean;
import com.tongdaxing.xchat_core.dynamic.DynamicGiftUserBean;
import com.tongdaxing.xchat_core.dynamic.DynamicMediaBean;
import com.tongdaxing.xchat_core.dynamic.DynamicRecentTopicBean;
import com.tongdaxing.xchat_core.dynamic.DynamicShareRoomBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.family.FamilyShareDataBean;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_core.view.DynamicView;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.room.gift.fragment.SendGiftDialog;
import com.wooya.mobile.ui.club.activity.DynamicClubDetailActivity;
import com.wooya.mobile.ui.club.view.DynamicClubMiniTagView;
import com.wooya.mobile.ui.dynamic.activity.DynamicDetailActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicLevelHelpActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicTopicActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicVideoDetailActivity;
import com.wooya.mobile.ui.dynamic.dialog.DynamicDeleteDialog;
import com.wooya.mobile.ui.dynamic.fragment.DynamicCommentListFragment;
import com.wooya.mobile.ui.dynamic.fragment.DynamicGiftListFragment;
import com.wooya.mobile.ui.dynamic.fragment.DynamicInputFragment;
import com.wooya.mobile.ui.dynamic.fragment.DynamicLikeListFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getDynamicDetail$1;
import com.wooya.mobile.ui.dynamic.view.DynamicBannerView;
import com.wooya.mobile.ui.dynamic.view.DynamicBarrageView;
import com.wooya.mobile.ui.dynamic.view.DynamicForwardView;
import com.wooya.mobile.ui.dynamic.view.DynamicImageGridView;
import com.wooya.mobile.ui.dynamic.view.DynamicShareClubView;
import com.wooya.mobile.ui.dynamic.view.DynamicShareRoomView;
import com.wooya.mobile.ui.dynamic.view.DynamicShareTopicView;
import com.wooya.mobile.ui.family.FamilyHomePageActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFansActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFriendsActivity;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import com.wooya.mobile.ui.widget.dialog.CommonWarringDialog;
import com.wooya.mobile.ui.widget.magicindicator.MagicIndicator;
import com.wooya.mobile.ui.widget.view.VideoPlayerView;
import defpackage.a82;
import defpackage.ad;
import defpackage.i44;
import defpackage.j56;
import defpackage.k74;
import defpackage.n82;
import defpackage.u;
import defpackage.u44;
import defpackage.x34;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor), Family / Club Hierarchy (Leader vs Admin vs Member)
 * Self / Owner View Signals: getCurrentUserId
 * Other-User / Visitor Signals: SendGiftDialog, sendGiftDialog, SendGiftDialog_RESULT
 * Domain Role Signals: FamilyHomePageActivity
 */
public final class DynamicDetailActivity extends BaseMvpActivity<j56, DynamicPresenter> implements j56, arb, n82 {
    public static final /* synthetic */ int t = 0;
    public ad c;
    public DynamicDetailBean f;
    public k74 g;
    public CommonWarringDialog h;
    public CommonSelectPopupDialog i;
    public CommonSelectPopupDialog j;
    public DynamicDeleteDialog k;
    public CommonSelectPopupDialog l;
    public boolean m;
    public boolean n;
    public am4 p;
    public boolean s;
    public final ta7 d = kotlin.a.b(new u44(this, 3));
    public final ta7 e = kotlin.a.b(new u44(this, 4));
    public boolean o = true;
    public final ta7 q = kotlin.a.b(new u44(this, 5));
    public final ug r = registerForActivityResult(new tg(1), new i44(this));

    @Override // defpackage.j56
    public final void B2(boolean z) {
        k74 k74Var = this.g;
        if (k74Var != null) {
            k74Var.d();
        }
    }

    @Override // defpackage.j56
    public final void D6() {
        if (this.f != null) {
            TakePhotoFragmentDialog takePhotoFragmentDialog = this.k;
            if (takePhotoFragmentDialog != null) {
                takePhotoFragmentDialog.dismiss();
            }
            finish();
        }
    }

    public final void E3() {
        DynamicDetailBean dynamicDetailBean = this.f;
        if (dynamicDetailBean != null) {
            Intent intentPutExtra = new Intent(this, ShareToFansActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_DYNAMIC()).putExtra("dataJson", JsonParser.toJson(dynamicDetailBean));
            intentPutExtra.getClass();
            startActivity(intentPutExtra);
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_pop_up_window_click_forward_fan_list_v1_6_0_0);
        }
    }

    @Override // defpackage.j56
    public final void G() {
        finish();
    }

    public final void H5() {
        DynamicDetailBean dynamicDetailBean = this.f;
        if (dynamicDetailBean != null) {
            Intent intentPutExtra = new Intent(this, ShareToFriendsActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_DYNAMIC()).putExtra("dataJson", JsonParser.toJson(dynamicDetailBean));
            intentPutExtra.getClass();
            startActivity(intentPutExtra);
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_pop_up_window_click_forward_friend_list_v1_6_0_0);
        }
    }

    public final boolean L0() {
        DynamicClubBean dynamicClubBeanR0;
        DynamicClubBean dynamicClubBeanR1;
        if (R0() == null || (dynamicClubBeanR0 = R0()) == null || dynamicClubBeanR0.getPrivacyType() != 0 || (dynamicClubBeanR1 = R0()) == null || dynamicClubBeanR1.getRoleType() != 0 || !this.n) {
            return true;
        }
        SingleToastUtil.showToast(R.string.dynamic_outtobe_tip);
        return false;
    }

    @Override // defpackage.j56
    public final void L4(int i, String str) {
        ad adVar = this.c;
        if (adVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(adVar.v);
        if (!TextUtils.isEmpty(str)) {
            ad adVar2 = this.c;
            if (adVar2 != null) {
                adVar2.x.setText(str);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        if (i == 2000108) {
            ad adVar3 = this.c;
            if (adVar3 != null) {
                adVar3.x.setText(R.string.dynamic_cant_see_tip);
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
    }

    @Override // defpackage.j56
    public final void M4() {
        k74 k74Var = this.g;
        if (k74Var != null) {
            k74Var.d();
        }
    }

    public final DynamicClubBean R0() {
        return (DynamicClubBean) this.e.getValue();
    }

    @Override // defpackage.j56
    public final void S4(long j) {
        getDialogManager().b();
        TakePhotoFragmentDialog takePhotoFragmentDialog = this.h;
        if (takePhotoFragmentDialog != null) {
            takePhotoFragmentDialog.dismiss();
        }
    }

    public final void W0() {
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        if (!appGlobalVariable.canDynamicPost()) {
            DynamicConfig dynamicConfig = appGlobalVariable.getDynamicConfig();
            int canPublishLevel = dynamicConfig != null ? dynamicConfig.getCanPublishLevel() : 10;
            SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_cant_post_tip, new Object[]{String.valueOf(canPublishLevel), String.valueOf(canPublishLevel)}));
        } else {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_pop_up_window_click_forward_my_news_v1_6_0_0);
            DynamicDetailBean dynamicDetailBean = this.f;
            if (dynamicDetailBean != null) {
                int i = DynamicCreateActivity.J;
                startActivity(x34.a(this, dynamicDetailBean, R0()));
            }
        }
    }

    public final long X0() {
        return ((Number) this.d.getValue()).longValue();
    }

    public final com.wooya.mobile.ui.widget.dialog.d b1() {
        return (com.wooya.mobile.ui.widget.dialog.d) this.q.getValue();
    }

    @Override // defpackage.n82
    public final void c(int i) {
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_details_click_like_tab_V1640);
        ad adVar = this.c;
        if (adVar != null) {
            adVar.L.setCurrentItem(i);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.j56
    public final void d0(long j) {
        if (this.f != null) {
            TakePhotoFragmentDialog takePhotoFragmentDialog = this.k;
            if (takePhotoFragmentDialog != null) {
                takePhotoFragmentDialog.dismiss();
            }
            finish();
        }
    }

    @Override // defpackage.j56
    public final void e1() {
        CommonSelectPopupDialog commonSelectPopupDialog = this.j;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
        CommonSelectPopupDialog commonSelectPopupDialog2 = this.l;
        if (commonSelectPopupDialog2 != null) {
            commonSelectPopupDialog2.dismiss();
        }
    }

    @Override // defpackage.j56
    public final void o4() {
        CommonSelectPopupDialog commonSelectPopupDialog = this.i;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraise(String str, boolean z) {
        DynamicDetailBean transPondDetail;
        DynamicDetailBean transPondDetail2;
        DynamicDetailBean dynamicDetailBean = this.f;
        if (Intrinsics.b(str, dynamicDetailBean != null ? String.valueOf(dynamicDetailBean.getUid()) : null)) {
            DynamicDetailBean dynamicDetailBean2 = this.f;
            if (dynamicDetailBean2 != null) {
                dynamicDetailBean2.setFollow(false);
            }
            ad adVar = this.c;
            if (adVar == null) {
                Intrinsics.h("binding");
                throw null;
            }
            adVar.a.setImageResource(R.drawable.ic_message_title_attention);
            if (this.m) {
                SingleToastUtil.showToast(R.string.cancel_attention_success);
                this.m = false;
            }
        }
        DynamicDetailBean dynamicDetailBean3 = this.f;
        if (Intrinsics.b(str, (dynamicDetailBean3 == null || (transPondDetail2 = dynamicDetailBean3.getTransPondDetail()) == null) ? null : String.valueOf(transPondDetail2.getUid()))) {
            DynamicDetailBean dynamicDetailBean4 = this.f;
            if (dynamicDetailBean4 != null && (transPondDetail = dynamicDetailBean4.getTransPondDetail()) != null) {
                transPondDetail.setFollow(false);
            }
            ad adVar2 = this.c;
            if (adVar2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DynamicForwardView dynamicForwardView = adVar2.h;
            DynamicDetailBean dynamicDetailBean5 = this.f;
            dynamicForwardView.a(dynamicDetailBean5 != null ? dynamicDetailBean5.getTransPondDetail() : null, this.n);
            if (this.m) {
                SingleToastUtil.showToast(R.string.cancel_attention_success);
                this.m = false;
            }
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_dynamic_detail);
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        final int i = 0;
        this.n = cacheLoginUserInfo != null ? cacheLoginUserInfo.isOuterTube() : false;
        ad adVarBind = ad.bind(findViewById(R.id.cl_dynamic_detail));
        adVarBind.getClass();
        this.c = adVarBind;
        adVarBind.K.setClickCallBack(new Function1(this) { // from class: j44
            public final /* synthetic */ DynamicDetailActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:100:0x0297  */
            /* JADX WARN: Code duplicated, block: B:102:0x02a8  */
            /* JADX WARN: Code duplicated, block: B:104:0x02b0  */
            /* JADX WARN: Code duplicated, block: B:105:0x02b4  */
            /* JADX WARN: Code duplicated, block: B:108:0x02be  */
            /* JADX WARN: Code duplicated, block: B:110:0x02cd  */
            /* JADX WARN: Code duplicated, block: B:115:0x02df  */
            /* JADX WARN: Code duplicated, block: B:118:0x02e7  */
            /* JADX WARN: Code duplicated, block: B:123:0x02f9  */
            /* JADX WARN: Code duplicated, block: B:126:0x0301  */
            /* JADX WARN: Code duplicated, block: B:128:0x030f  */
            /* JADX WARN: Code duplicated, block: B:130:0x031d  */
            /* JADX WARN: Code duplicated, block: B:132:0x032b  */
            /* JADX WARN: Code duplicated, block: B:134:0x0343  */
            /* JADX WARN: Code duplicated, block: B:136:0x0353  */
            /* JADX WARN: Code duplicated, block: B:138:0x035b  */
            /* JADX WARN: Code duplicated, block: B:139:0x0364  */
            /* JADX WARN: Code duplicated, block: B:147:0x037d  */
            /* JADX WARN: Code duplicated, block: B:148:0x0382  */
            /* JADX WARN: Code duplicated, block: B:150:0x0388  */
            /* JADX WARN: Code duplicated, block: B:157:0x03a0  */
            /* JADX WARN: Code duplicated, block: B:158:0x03a5  */
            /* JADX WARN: Code duplicated, block: B:160:0x03ab  */
            /* JADX WARN: Code duplicated, block: B:167:0x03c3  */
            /* JADX WARN: Code duplicated, block: B:168:0x03c8  */
            /* JADX WARN: Code duplicated, block: B:170:0x03ce  */
            /* JADX WARN: Code duplicated, block: B:180:0x0404  */
            /* JADX WARN: Code duplicated, block: B:187:0x0416  */
            /* JADX WARN: Code duplicated, block: B:189:0x041f  */
            /* JADX WARN: Code duplicated, block: B:197:0x0442  */
            /* JADX WARN: Code duplicated, block: B:199:0x0446  */
            /* JADX WARN: Code duplicated, block: B:201:0x0453  */
            /* JADX WARN: Code duplicated, block: B:202:0x0459  */
            /* JADX WARN: Code duplicated, block: B:204:0x045d  */
            /* JADX WARN: Code duplicated, block: B:208:0x0465  */
            /* JADX WARN: Code duplicated, block: B:210:0x0473  */
            /* JADX WARN: Code duplicated, block: B:213:0x0482  */
            /* JADX WARN: Code duplicated, block: B:214:0x04a5  */
            /* JADX WARN: Code duplicated, block: B:216:0x04a9  */
            /* JADX WARN: Code duplicated, block: B:218:0x04ad  */
            /* JADX WARN: Code duplicated, block: B:220:0x04b1  */
            /* JADX WARN: Code duplicated, block: B:222:0x04b5  */
            /* JADX WARN: Code duplicated, block: B:225:0x0500  */
            /* JADX WARN: Code duplicated, block: B:228:0x052d  */
            /* JADX WARN: Code duplicated, block: B:231:0x0571  */
            /* JADX WARN: Code duplicated, block: B:234:0x058c  */
            /* JADX WARN: Code duplicated, block: B:236:0x05c3  */
            /* JADX WARN: Code duplicated, block: B:238:0x05e0  */
            /* JADX WARN: Code duplicated, block: B:240:0x05eb  */
            /* JADX WARN: Code duplicated, block: B:241:0x05f1  */
            /* JADX WARN: Code duplicated, block: B:243:0x05f6  */
            /* JADX WARN: Code duplicated, block: B:245:0x05fb  */
            /* JADX WARN: Code duplicated, block: B:247:0x0600  */
            /* JADX WARN: Code duplicated, block: B:251:0x0608  */
            /* JADX WARN: Code duplicated, block: B:253:0x060c  */
            /* JADX WARN: Code duplicated, block: B:255:0x0610  */
            /* JADX WARN: Code duplicated, block: B:257:0x0614  */
            /* JADX WARN: Code duplicated, block: B:259:0x0618  */
            /* JADX WARN: Code duplicated, block: B:261:0x061c  */
            /* JADX WARN: Code duplicated, block: B:263:0x0620  */
            /* JADX WARN: Code duplicated, block: B:265:0x0624  */
            /* JADX WARN: Code duplicated, block: B:267:0x0628  */
            /* JADX WARN: Code duplicated, block: B:269:0x062c  */
            /* JADX WARN: Code duplicated, block: B:271:0x0630  */
            /* JADX WARN: Code duplicated, block: B:87:0x0252  */
            /* JADX WARN: Code duplicated, block: B:88:0x0256  */
            /* JADX WARN: Code duplicated, block: B:95:0x0283  */
            /* JADX WARN: Code duplicated, block: B:98:0x028a  */
            public final Object invoke(Object obj) throws Throwable {
                DynamicDetailBean dynamicDetailBean;
                DynamicDetailBean dynamicDetailBean2;
                DynamicDetailBean dynamicDetailBean3;
                DynamicClubBean club;
                DynamicDetailBean dynamicDetailBean4;
                List picList;
                Throwable th;
                List picList2;
                List picList3;
                DynamicMediaBean dynamicMediaBean;
                int i2;
                String location;
                ad adVar;
                ad adVar2;
                ad adVar3;
                int i3;
                ad adVar4;
                ad adVar5;
                boolean z;
                ad adVar6;
                boolean z2;
                ad adVar7;
                ad adVar8;
                ad adVar9;
                ad adVar10;
                ad adVar11;
                DynamicDetailMediaBean media;
                Throwable thValueOf;
                DynamicDetailMediaBean.Companion companion;
                ad adVar12;
                ad adVar13;
                DynamicDetailMediaBean media2;
                List videoList;
                DynamicMediaBean dynamicMediaBean2;
                ad adVar14;
                ad adVar15;
                ad adVar16;
                ViewGroup.LayoutParams layoutParams;
                ad adVar17;
                DynamicDetailMediaBean media3;
                FamilyShareDataBean familyShareData;
                DynamicDetailMediaBean media4;
                Throwable shareClub;
                DynamicDetailMediaBean media5;
                Throwable shareTopic;
                ArrayList arrayList;
                ArrayList arrayList2;
                Fragment fragmentE;
                DynamicCommentListFragment dynamicCommentListFragmentE;
                DynamicGiftListFragment dynamicGiftListFragmentE;
                ad adVar18;
                ad adVar19;
                ad adVar20;
                ad adVar21;
                DynamicDetailMediaBean media6;
                Throwable shareRoom;
                DynamicClubBean club2;
                int i4 = i;
                final DynamicDetailActivity dynamicDetailActivity = this.b;
                switch (i4) {
                    case 0:
                        ((Boolean) obj).getClass();
                        DynamicDetailBean dynamicDetailBean5 = dynamicDetailActivity.f;
                        if (dynamicDetailBean5 != null) {
                            ad adVar22 = dynamicDetailActivity.c;
                            if (adVar22 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            adVar22.K.h();
                            ug ugVar = dynamicDetailActivity.r;
                            long id = dynamicDetailBean5.getId();
                            ad adVar23 = dynamicDetailActivity.c;
                            if (adVar23 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            Intent intentPutExtra = new Intent(dynamicDetailActivity, DynamicVideoDetailActivity.class).putExtra("data", dynamicDetailBean5).putExtra("id", id).putExtra("seek", adVar23.K.getSeek()).putExtra("clubBean", dynamicDetailActivity.R0());
                            intentPutExtra.getClass();
                            ugVar.a(intentPutExtra);
                        }
                        return Boolean.TRUE;
                    case 1:
                        DynamicUserUpdate dynamicUserUpdate = (DynamicUserUpdate) obj;
                        int i5 = DynamicDetailActivity.t;
                        if (dynamicUserUpdate == null) {
                            return Unit.a;
                        }
                        int op = dynamicUserUpdate.getOp();
                        if (op == 1) {
                            DynamicDetailBean dynamicDetailBean6 = dynamicDetailActivity.f;
                            if (dynamicDetailBean6 != null && dynamicUserUpdate.getUid() == dynamicDetailBean6.getUid() && (dynamicDetailBean = dynamicDetailActivity.f) != null) {
                                dynamicDetailBean.setBanComment(dynamicUserUpdate.getB());
                            }
                        } else if (op == 2) {
                            DynamicDetailBean dynamicDetailBean7 = dynamicDetailActivity.f;
                            if (dynamicDetailBean7 != null && dynamicUserUpdate.getUid() == dynamicDetailBean7.getUid() && (dynamicDetailBean2 = dynamicDetailActivity.f) != null) {
                                dynamicDetailBean2.setBanPublish(dynamicUserUpdate.getB());
                            }
                        } else if (op == 3 && (dynamicDetailBean3 = dynamicDetailActivity.f) != null && (club = dynamicDetailBean3.getClub()) != null && dynamicUserUpdate.getClubId() == club.getClubId() && (dynamicDetailBean4 = dynamicDetailActivity.f) != null) {
                            dynamicDetailBean4.setClubBlackFlag(dynamicUserUpdate.getB() ? 1 : 0);
                        }
                        return Unit.a;
                    case 2:
                        DynamicDetailUpdate dynamicDetailUpdate = (DynamicDetailUpdate) obj;
                        int i6 = DynamicDetailActivity.t;
                        if (dynamicDetailUpdate == null) {
                            return Unit.a;
                        }
                        if (dynamicDetailUpdate.getData().getId() != dynamicDetailActivity.X0()) {
                            return Unit.a;
                        }
                        final DynamicDetailBean dynamicDetailBeanCopy$default = DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null);
                        dynamicDetailActivity.f = dynamicDetailBeanCopy$default;
                        dynamicDetailBeanCopy$default.getClass();
                        ad adVar24 = dynamicDetailActivity.c;
                        if (adVar24 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        DynamicShareRoomView dynamicShareRoomView = adVar24.k;
                        AppCompatImageView appCompatImageView = adVar24.a;
                        AppCompatImageView appCompatImageView2 = adVar24.o;
                        DrawableTextView drawableTextView = adVar24.G;
                        DynamicImageGridView dynamicImageGridView = adVar24.m;
                        ShapeableImageView shapeableImageView = adVar24.s;
                        adVar24.H.setText(dynamicDetailActivity.getString(R.string.dynamic_views, new Object[]{String.valueOf(dynamicDetailBeanCopy$default.getView())}));
                        adVar24.I.setText(dynamicDetailBeanCopy$default);
                        CommonViewExtKt.visible(adVar24.B, false);
                        adVar24.E.setText(dynamicDetailBeanCopy$default.getNick());
                        CommonViewExtKt.visible(adVar24.A, dynamicDetailBeanCopy$default.getUpdateTime() > 0);
                        CommonViewExtKt.visible(adVar24.D, (TextUtils.isEmpty(dynamicDetailBeanCopy$default.getLinkUrl()) || dynamicDetailBeanCopy$default.isBannerPic()) ? false : true);
                        appCompatImageView2.setImageResource(dynamicDetailBeanCopy$default.getGender() == 1 ? R.mipmap.ic_user_info_gender_male : R.mipmap.ic_user_info_gender_female);
                        CommonViewExtKt.visible(appCompatImageView2, dynamicDetailBeanCopy$default.getGender() != 0);
                        a.g(adVar24.t, dynamicDetailBeanCopy$default.getAvatar(), false, 0, 6);
                        AppCompatImageView appCompatImageView3 = adVar24.r;
                        if (TextUtils.isEmpty(dynamicDetailBeanCopy$default.getCountry())) {
                            CommonViewExtKt.setGone(appCompatImageView3);
                        } else {
                            CommonViewExtKt.setVisible(appCompatImageView3);
                            ImgExtKt.loadNationalFlag(appCompatImageView3, dynamicDetailBeanCopy$default.getCountry());
                        }
                        Unit unit = Unit.a;
                        DynamicBannerView dynamicBannerView = adVar24.f;
                        dynamicBannerView.getClass();
                        dynamicBannerView.I(dynamicDetailBeanCopy$default);
                        if (!dynamicDetailBeanCopy$default.isBannerPic()) {
                            DynamicDetailMediaBean media7 = dynamicDetailBeanCopy$default.getMedia();
                            if (media7 == null || (picList2 = media7.getPicList()) == null || picList2.size() != 1) {
                                DynamicDetailMediaBean media8 = dynamicDetailBeanCopy$default.getMedia();
                                if (media8 != null) {
                                    picList = media8.getPicList();
                                    th = null;
                                } else {
                                    picList = null;
                                    th = null;
                                }
                                dynamicImageGridView.e(dynamicDetailBeanCopy$default.getErbanNo(), picList);
                                CommonViewExtKt.setGone(shapeableImageView);
                            } else {
                                CommonViewExtKt.setGone(dynamicImageGridView);
                                CommonViewExtKt.setVisible(shapeableImageView);
                                DynamicDetailMediaBean media9 = dynamicDetailBeanCopy$default.getMedia();
                                if (media9 != null && (picList3 = media9.getPicList()) != null && (dynamicMediaBean = (DynamicMediaBean) CollectionsKt.N(0, picList3)) != null) {
                                    a.k(shapeableImageView, dynamicMediaBean.getMediaUrl(), dynamicMediaBean.getMediaType());
                                }
                            }
                            CommonViewExtKt.visible(appCompatImageView, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                            if (dynamicDetailBeanCopy$default.getFollow()) {
                                i2 = R.drawable.ic_message_title__has_attention;
                            } else {
                                i2 = R.drawable.ic_message_title_attention;
                            }
                            appCompatImageView.setImageResource(i2);
                            TextView textView = adVar24.J;
                            LinkedHashMap linkedHashMap = com.wooya.mobile.ui.dynamic.utils.a.a;
                            textView.setText(com.wooya.mobile.ui.dynamic.utils.a.j(dynamicDetailBeanCopy$default.getCreateTime()));
                            location = dynamicDetailBeanCopy$default.getLocation();
                            if (location != null || location.length() == 0) {
                                CommonViewExtKt.setGone(drawableTextView);
                            } else {
                                drawableTextView.setText(dynamicDetailBeanCopy$default.getLocation());
                                CommonViewExtKt.setVisible(drawableTextView);
                            }
                            adVar = dynamicDetailActivity.c;
                            if (adVar != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            ImgExtKt.loadLevel(adVar.n, dynamicDetailBeanCopy$default.getDynamicLevePic());
                            adVar2 = dynamicDetailActivity.c;
                            if (adVar2 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar2.C.setText(String.valueOf(dynamicDetailBeanCopy$default.getLikeCount()));
                            adVar3 = dynamicDetailActivity.c;
                            if (adVar3 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            AppCompatImageView appCompatImageView4 = adVar3.q;
                            if (dynamicDetailBeanCopy$default.getLikeEd()) {
                                i3 = R.mipmap.ic_dynamic_like2;
                            } else {
                                i3 = R.mipmap.ic_dynamic_like;
                            }
                            appCompatImageView4.setImageResource(i3);
                            adVar4 = dynamicDetailActivity.c;
                            if (adVar4 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar4.h.a(dynamicDetailBeanCopy$default.getTransPondDetail(), dynamicDetailActivity.n);
                            adVar5 = dynamicDetailActivity.c;
                            if (adVar5 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CardView cardView = adVar5.y;
                            if (dynamicDetailBeanCopy$default.getInRoom() || dynamicDetailBeanCopy$default.getRoomId() <= 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            CommonViewExtKt.visible(cardView, z);
                            adVar6 = dynamicDetailActivity.c;
                            if (adVar6 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            DynamicView dynamicView = adVar6.e;
                            if (dynamicDetailBeanCopy$default.getInRoom() || dynamicDetailBeanCopy$default.getRoomId() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            dynamicView.setupDynamicView(z2);
                            adVar7 = dynamicDetailActivity.c;
                            if (adVar7 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CommonViewExtKt.visible(adVar7.F, !dynamicDetailBeanCopy$default.isSupport());
                            adVar8 = dynamicDetailActivity.c;
                            if (adVar8 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar8.l.setOnClickListener(new View.OnClickListener() { // from class: w44
                                public final void onClick(View view) {
                                    DynamicRecentTopicBean shareTopic2;
                                    int i7 = DynamicDetailActivity.t;
                                    DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media10 == null || (shareTopic2 = media10.getShareTopic()) == null) {
                                        return;
                                    }
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_topic_page_card_1660);
                                    long id2 = shareTopic2.getId();
                                    String name = shareTopic2.getName();
                                    DynamicDetailActivity dynamicDetailActivity2 = dynamicDetailActivity;
                                    Intent intent = new Intent(dynamicDetailActivity2, DynamicTopicActivity.class);
                                    intent.putExtra("id", id2);
                                    intent.putExtra("topic", name);
                                    dynamicDetailActivity2.startActivity(intent);
                                }
                            });
                            adVar9 = dynamicDetailActivity.c;
                            if (adVar9 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar9.i.setOnClickListener(new View.OnClickListener() { // from class: x44
                                public final void onClick(View view) {
                                    DynamicClubBean shareClub2;
                                    int i7 = DynamicDetailActivity.t;
                                    DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media10 == null || (shareClub2 = media10.getShareClub()) == null) {
                                        return;
                                    }
                                    int i8 = DynamicClubDetailActivity.n;
                                    c42.F(dynamicDetailActivity, shareClub2.getClubId());
                                }
                            });
                            adVar10 = dynamicDetailActivity.c;
                            if (adVar10 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CommonViewExtKt.visible(adVar10.p, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                            adVar11 = dynamicDetailActivity.c;
                            if (adVar11 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            DynamicClubMiniTagView dynamicClubMiniTagView = adVar11.d;
                            dynamicClubMiniTagView.getClass();
                            dynamicClubMiniTagView.I(dynamicDetailBeanCopy$default.getClub());
                            if (dynamicDetailActivity.o) {
                                dynamicDetailActivity.o = false;
                                media = dynamicDetailBeanCopy$default.getMedia();
                                if (media != null) {
                                    thValueOf = Integer.valueOf(media.getSafeMediaType());
                                } else {
                                    thValueOf = th;
                                }
                                companion = DynamicDetailMediaBean.Companion;
                                int type_room = companion.getTYPE_ROOM();
                                if (thValueOf == null && thValueOf.intValue() == type_room) {
                                    dynamicShareRoomView.getClass();
                                    media6 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media6 != null) {
                                        shareRoom = media6.getShareRoom();
                                    } else {
                                        shareRoom = th;
                                    }
                                    dynamicShareRoomView.I(shareRoom);
                                } else {
                                    int type_topic = companion.getTYPE_TOPIC();
                                    if (thValueOf == null && thValueOf.intValue() == type_topic) {
                                        DynamicShareTopicView dynamicShareTopicView = adVar24.l;
                                        dynamicShareTopicView.getClass();
                                        media5 = dynamicDetailBeanCopy$default.getMedia();
                                        if (media5 != null) {
                                            shareTopic = media5.getShareTopic();
                                        } else {
                                            shareTopic = th;
                                        }
                                        DynamicShareTopicView.I(dynamicShareTopicView, shareTopic);
                                    } else {
                                        int type_club = companion.getTYPE_CLUB();
                                        if (thValueOf == null && thValueOf.intValue() == type_club) {
                                            DynamicShareClubView dynamicShareClubView = adVar24.i;
                                            dynamicShareClubView.getClass();
                                            media4 = dynamicDetailBeanCopy$default.getMedia();
                                            if (media4 != null) {
                                                shareClub = media4.getShareClub();
                                            } else {
                                                shareClub = th;
                                            }
                                            dynamicShareClubView.I(shareClub);
                                        } else {
                                            int type_family = companion.getTYPE_FAMILY();
                                            if (thValueOf == null && thValueOf.intValue() == type_family) {
                                                media3 = dynamicDetailBeanCopy$default.getMedia();
                                                if (media3 != null && (familyShareData = media3.getFamilyShareData()) != null) {
                                                    adVar24.j.I(familyShareData.getFamilyId(), familyShareData.getFamilyLogo(), familyShareData.getFamilyName(), familyShareData.getCountryIcon(), familyShareData.getPowerLevel());
                                                }
                                            } else {
                                                int type_video = companion.getTYPE_VIDEO();
                                                if (thValueOf == null && thValueOf.intValue() == type_video) {
                                                    adVar12 = dynamicDetailActivity.c;
                                                    if (adVar12 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    CommonViewExtKt.setVisible(adVar12.K);
                                                    adVar13 = dynamicDetailActivity.c;
                                                    if (adVar13 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    adVar13.K.setAutoStart(true);
                                                    media2 = dynamicDetailBeanCopy$default.getMedia();
                                                    if (media2 != null && (videoList = media2.getVideoList()) != null && (dynamicMediaBean2 = (DynamicMediaBean) CollectionsKt.N(0, videoList)) != null) {
                                                        if (dynamicMediaBean2.getWidth() > dynamicMediaBean2.getHeight()) {
                                                            adVar16 = dynamicDetailActivity.c;
                                                            if (adVar16 != null) {
                                                                Intrinsics.h((String) r8);
                                                                throw th;
                                                            }
                                                            layoutParams = adVar16.K.getLayoutParams();
                                                            layoutParams.width = -1;
                                                            adVar17 = dynamicDetailActivity.c;
                                                            if (adVar17 != null) {
                                                                Intrinsics.h((String) r8);
                                                                throw th;
                                                            }
                                                            adVar17.K.setLayoutParams(layoutParams);
                                                        }
                                                        adVar14 = dynamicDetailActivity.c;
                                                        if (adVar14 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        adVar14.K.g.f.setResizeMode(4);
                                                        if (dynamicDetailActivity.p == null) {
                                                            dynamicDetailActivity.p = new kl4(dynamicDetailActivity).a();
                                                        }
                                                        adVar15 = dynamicDetailActivity.c;
                                                        if (adVar15 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        VideoPlayerView videoPlayerView = adVar15.K;
                                                        videoPlayerView.getClass();
                                                        am4 am4Var = dynamicDetailActivity.p;
                                                        am4Var.getClass();
                                                        dynamicMediaBean2.getExtData();
                                                        videoPlayerView.k(am4Var, dynamicMediaBean2.getMediaUrl(), dynamicMediaBean2.getWidth(), dynamicMediaBean2.getHeight(), 0L);
                                                    }
                                                } else {
                                                    dynamicShareRoomView.getClass();
                                                    dynamicShareRoomView.I(th);
                                                }
                                            }
                                        }
                                    }
                                }
                                arrayList = new ArrayList(3);
                                arrayList.add(new TabInfo(0, dynamicDetailActivity.getString(R.string.dynamic_tab_like)));
                                arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_comment)));
                                arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_gift)));
                                arrayList2 = new ArrayList(3);
                                fragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f0");
                                if (fragmentE == null) {
                                    Bundle bundleH = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0()))});
                                    Fragment dynamicLikeListFragment = new DynamicLikeListFragment();
                                    dynamicLikeListFragment.setArguments(bundleH);
                                    fragmentE = dynamicLikeListFragment;
                                }
                                arrayList2.add(fragmentE);
                                dynamicCommentListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f1");
                                if (dynamicCommentListFragmentE == null) {
                                    Bundle bundleH2 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0())), new Pair("uid", Long.valueOf(dynamicDetailBeanCopy$default.getUid())), new Pair("showInput", Boolean.FALSE)});
                                    dynamicCommentListFragmentE = new DynamicCommentListFragment();
                                    dynamicCommentListFragmentE.setArguments(bundleH2);
                                }
                                arrayList2.add(dynamicCommentListFragmentE);
                                dynamicGiftListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f2");
                                if (dynamicGiftListFragmentE == null) {
                                    long jX0 = dynamicDetailActivity.X0();
                                    dynamicGiftListFragmentE = new DynamicGiftListFragment();
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("id", jX0);
                                    dynamicGiftListFragmentE.setArguments(bundle2);
                                }
                                arrayList2.add(dynamicGiftListFragmentE);
                                adVar18 = dynamicDetailActivity.c;
                                if (adVar18 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                MagicIndicator magicIndicator = adVar18.w;
                                r82 r82Var = new r82(dynamicDetailActivity);
                                o82 o82Var = new o82((List) arrayList);
                                o82Var.l = dynamicDetailActivity;
                                o82Var.d = R.color.color_999999;
                                o82Var.f = R.color.color_FFFF5E54;
                                o82Var.e = R.color.color_FFFF5E54;
                                o82Var.k = Typeface.DEFAULT_BOLD;
                                r82Var.setAdjustMode(false);
                                o82Var.c = 12.0f;
                                o82Var.g = 13.0f;
                                o82Var.j = 14;
                                r82Var.setAdapter(o82Var);
                                magicIndicator.setNavigator(r82Var);
                                adVar19 = dynamicDetailActivity.c;
                                if (adVar19 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                ViewPager2 viewPager2 = adVar19.L;
                                viewPager2.setAdapter(new mv0(dynamicDetailActivity.getSupportFragmentManager(), arrayList2, dynamicDetailActivity.getLifecycle()));
                                viewPager2.setOffscreenPageLimit(arrayList2.size());
                                adVar20 = dynamicDetailActivity.c;
                                if (adVar20 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                iee.b(adVar20.w, adVar20.L);
                                adVar21 = dynamicDetailActivity.c;
                                if (adVar21 != null) {
                                    Intrinsics.h("binding");
                                    throw null;
                                }
                                adVar21.L.setCurrentItem(1, false);
                            }
                            return Unit.a;
                        }
                        CommonViewExtKt.setGone(dynamicImageGridView);
                        CommonViewExtKt.setGone(shapeableImageView);
                        th = null;
                        CommonViewExtKt.visible(appCompatImageView, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                        if (dynamicDetailBeanCopy$default.getFollow()) {
                            i2 = R.drawable.ic_message_title_attention;
                        } else {
                            i2 = R.drawable.ic_message_title__has_attention;
                        }
                        appCompatImageView.setImageResource(i2);
                        TextView textView2 = adVar24.J;
                        LinkedHashMap linkedHashMap2 = com.wooya.mobile.ui.dynamic.utils.a.a;
                        textView2.setText(com.wooya.mobile.ui.dynamic.utils.a.j(dynamicDetailBeanCopy$default.getCreateTime()));
                        location = dynamicDetailBeanCopy$default.getLocation();
                        if (location != null) {
                            CommonViewExtKt.setGone(drawableTextView);
                        } else {
                            CommonViewExtKt.setGone(drawableTextView);
                        }
                        adVar = dynamicDetailActivity.c;
                        if (adVar != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        ImgExtKt.loadLevel(adVar.n, dynamicDetailBeanCopy$default.getDynamicLevePic());
                        adVar2 = dynamicDetailActivity.c;
                        if (adVar2 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar2.C.setText(String.valueOf(dynamicDetailBeanCopy$default.getLikeCount()));
                        adVar3 = dynamicDetailActivity.c;
                        if (adVar3 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        AppCompatImageView appCompatImageView5 = adVar3.q;
                        if (dynamicDetailBeanCopy$default.getLikeEd()) {
                            i3 = R.mipmap.ic_dynamic_like2;
                        } else {
                            i3 = R.mipmap.ic_dynamic_like;
                        }
                        appCompatImageView5.setImageResource(i3);
                        adVar4 = dynamicDetailActivity.c;
                        if (adVar4 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar4.h.a(dynamicDetailBeanCopy$default.getTransPondDetail(), dynamicDetailActivity.n);
                        adVar5 = dynamicDetailActivity.c;
                        if (adVar5 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CardView cardView2 = adVar5.y;
                        if (dynamicDetailBeanCopy$default.getInRoom()) {
                            z = false;
                        } else {
                            z = false;
                        }
                        CommonViewExtKt.visible(cardView2, z);
                        adVar6 = dynamicDetailActivity.c;
                        if (adVar6 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        DynamicView dynamicView2 = adVar6.e;
                        if (dynamicDetailBeanCopy$default.getInRoom()) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        dynamicView2.setupDynamicView(z2);
                        adVar7 = dynamicDetailActivity.c;
                        if (adVar7 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CommonViewExtKt.visible(adVar7.F, !dynamicDetailBeanCopy$default.isSupport());
                        adVar8 = dynamicDetailActivity.c;
                        if (adVar8 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar8.l.setOnClickListener(new View.OnClickListener() { // from class: w44
                            public final void onClick(View view) {
                                DynamicRecentTopicBean shareTopic2;
                                int i7 = DynamicDetailActivity.t;
                                DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                if (media10 == null || (shareTopic2 = media10.getShareTopic()) == null) {
                                    return;
                                }
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_topic_page_card_1660);
                                long id2 = shareTopic2.getId();
                                String name = shareTopic2.getName();
                                DynamicDetailActivity dynamicDetailActivity2 = dynamicDetailActivity;
                                Intent intent = new Intent(dynamicDetailActivity2, DynamicTopicActivity.class);
                                intent.putExtra("id", id2);
                                intent.putExtra("topic", name);
                                dynamicDetailActivity2.startActivity(intent);
                            }
                        });
                        adVar9 = dynamicDetailActivity.c;
                        if (adVar9 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar9.i.setOnClickListener(new View.OnClickListener() { // from class: x44
                            public final void onClick(View view) {
                                DynamicClubBean shareClub2;
                                int i7 = DynamicDetailActivity.t;
                                DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                if (media10 == null || (shareClub2 = media10.getShareClub()) == null) {
                                    return;
                                }
                                int i8 = DynamicClubDetailActivity.n;
                                c42.F(dynamicDetailActivity, shareClub2.getClubId());
                            }
                        });
                        adVar10 = dynamicDetailActivity.c;
                        if (adVar10 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CommonViewExtKt.visible(adVar10.p, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                        adVar11 = dynamicDetailActivity.c;
                        if (adVar11 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        DynamicClubMiniTagView dynamicClubMiniTagView2 = adVar11.d;
                        dynamicClubMiniTagView2.getClass();
                        dynamicClubMiniTagView2.I(dynamicDetailBeanCopy$default.getClub());
                        if (dynamicDetailActivity.o) {
                            dynamicDetailActivity.o = false;
                            media = dynamicDetailBeanCopy$default.getMedia();
                            if (media != null) {
                                thValueOf = Integer.valueOf(media.getSafeMediaType());
                            } else {
                                thValueOf = th;
                            }
                            companion = DynamicDetailMediaBean.Companion;
                            int type_room2 = companion.getTYPE_ROOM();
                            if (thValueOf == null) {
                                int type_topic2 = companion.getTYPE_TOPIC();
                                if (thValueOf == null) {
                                    int type_club2 = companion.getTYPE_CLUB();
                                    if (thValueOf == null) {
                                        int type_family2 = companion.getTYPE_FAMILY();
                                        if (thValueOf == null) {
                                            int type_video2 = companion.getTYPE_VIDEO();
                                            if (thValueOf == null) {
                                                dynamicShareRoomView.getClass();
                                                dynamicShareRoomView.I(th);
                                            } else {
                                                adVar12 = dynamicDetailActivity.c;
                                                if (adVar12 != null) {
                                                    Intrinsics.h((String) r8);
                                                    throw th;
                                                }
                                                CommonViewExtKt.setVisible(adVar12.K);
                                                adVar13 = dynamicDetailActivity.c;
                                                if (adVar13 != null) {
                                                    Intrinsics.h((String) r8);
                                                    throw th;
                                                }
                                                adVar13.K.setAutoStart(true);
                                                media2 = dynamicDetailBeanCopy$default.getMedia();
                                                if (media2 != null) {
                                                    if (dynamicMediaBean2.getWidth() > dynamicMediaBean2.getHeight()) {
                                                        adVar16 = dynamicDetailActivity.c;
                                                        if (adVar16 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        layoutParams = adVar16.K.getLayoutParams();
                                                        layoutParams.width = -1;
                                                        adVar17 = dynamicDetailActivity.c;
                                                        if (adVar17 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        adVar17.K.setLayoutParams(layoutParams);
                                                    }
                                                    adVar14 = dynamicDetailActivity.c;
                                                    if (adVar14 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    adVar14.K.g.f.setResizeMode(4);
                                                    if (dynamicDetailActivity.p == null) {
                                                        dynamicDetailActivity.p = new kl4(dynamicDetailActivity).a();
                                                    }
                                                    adVar15 = dynamicDetailActivity.c;
                                                    if (adVar15 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    VideoPlayerView videoPlayerView2 = adVar15.K;
                                                    videoPlayerView2.getClass();
                                                    am4 am4Var2 = dynamicDetailActivity.p;
                                                    am4Var2.getClass();
                                                    dynamicMediaBean2.getExtData();
                                                    videoPlayerView2.k(am4Var2, dynamicMediaBean2.getMediaUrl(), dynamicMediaBean2.getWidth(), dynamicMediaBean2.getHeight(), 0L);
                                                }
                                            }
                                        } else {
                                            media3 = dynamicDetailBeanCopy$default.getMedia();
                                            if (media3 != null) {
                                                adVar24.j.I(familyShareData.getFamilyId(), familyShareData.getFamilyLogo(), familyShareData.getFamilyName(), familyShareData.getCountryIcon(), familyShareData.getPowerLevel());
                                            }
                                        }
                                    } else {
                                        DynamicShareClubView dynamicShareClubView2 = adVar24.i;
                                        dynamicShareClubView2.getClass();
                                        media4 = dynamicDetailBeanCopy$default.getMedia();
                                        if (media4 != null) {
                                            shareClub = media4.getShareClub();
                                        } else {
                                            shareClub = th;
                                        }
                                        dynamicShareClubView2.I(shareClub);
                                    }
                                } else {
                                    DynamicShareTopicView dynamicShareTopicView2 = adVar24.l;
                                    dynamicShareTopicView2.getClass();
                                    media5 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media5 != null) {
                                        shareTopic = media5.getShareTopic();
                                    } else {
                                        shareTopic = th;
                                    }
                                    DynamicShareTopicView.I(dynamicShareTopicView2, shareTopic);
                                }
                            } else {
                                dynamicShareRoomView.getClass();
                                media6 = dynamicDetailBeanCopy$default.getMedia();
                                if (media6 != null) {
                                    shareRoom = media6.getShareRoom();
                                } else {
                                    shareRoom = th;
                                }
                                dynamicShareRoomView.I(shareRoom);
                            }
                            arrayList = new ArrayList(3);
                            arrayList.add(new TabInfo(0, dynamicDetailActivity.getString(R.string.dynamic_tab_like)));
                            arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_comment)));
                            arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_gift)));
                            arrayList2 = new ArrayList(3);
                            fragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f0");
                            if (fragmentE == null) {
                                Bundle bundleH3 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0()))});
                                Fragment dynamicLikeListFragment2 = new DynamicLikeListFragment();
                                dynamicLikeListFragment2.setArguments(bundleH3);
                                fragmentE = dynamicLikeListFragment2;
                            }
                            arrayList2.add(fragmentE);
                            dynamicCommentListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f1");
                            if (dynamicCommentListFragmentE == null) {
                                Bundle bundleH4 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0())), new Pair("uid", Long.valueOf(dynamicDetailBeanCopy$default.getUid())), new Pair("showInput", Boolean.FALSE)});
                                dynamicCommentListFragmentE = new DynamicCommentListFragment();
                                dynamicCommentListFragmentE.setArguments(bundleH4);
                            }
                            arrayList2.add(dynamicCommentListFragmentE);
                            dynamicGiftListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f2");
                            if (dynamicGiftListFragmentE == null) {
                                long jX1 = dynamicDetailActivity.X0();
                                dynamicGiftListFragmentE = new DynamicGiftListFragment();
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("id", jX1);
                                dynamicGiftListFragmentE.setArguments(bundle3);
                            }
                            arrayList2.add(dynamicGiftListFragmentE);
                            adVar18 = dynamicDetailActivity.c;
                            if (adVar18 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            MagicIndicator magicIndicator2 = adVar18.w;
                            r82 r82Var2 = new r82(dynamicDetailActivity);
                            o82 o82Var2 = new o82((List) arrayList);
                            o82Var2.l = dynamicDetailActivity;
                            o82Var2.d = R.color.color_999999;
                            o82Var2.f = R.color.color_FFFF5E54;
                            o82Var2.e = R.color.color_FFFF5E54;
                            o82Var2.k = Typeface.DEFAULT_BOLD;
                            r82Var2.setAdjustMode(false);
                            o82Var2.c = 12.0f;
                            o82Var2.g = 13.0f;
                            o82Var2.j = 14;
                            r82Var2.setAdapter(o82Var2);
                            magicIndicator2.setNavigator(r82Var2);
                            adVar19 = dynamicDetailActivity.c;
                            if (adVar19 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            ViewPager2 viewPager3 = adVar19.L;
                            viewPager3.setAdapter(new mv0(dynamicDetailActivity.getSupportFragmentManager(), arrayList2, dynamicDetailActivity.getLifecycle()));
                            viewPager3.setOffscreenPageLimit(arrayList2.size());
                            adVar20 = dynamicDetailActivity.c;
                            if (adVar20 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            iee.b(adVar20.w, adVar20.L);
                            adVar21 = dynamicDetailActivity.c;
                            if (adVar21 != null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            adVar21.L.setCurrentItem(1, false);
                        }
                        return Unit.a;
                    case 3:
                        DynamicGiftUserUpdate dynamicGiftUserUpdate = (DynamicGiftUserUpdate) obj;
                        int i7 = DynamicDetailActivity.t;
                        if (dynamicGiftUserUpdate == null || dynamicDetailActivity.X0() != dynamicGiftUserUpdate.getId()) {
                            return Unit.a;
                        }
                        DynamicGiftUserBean data = dynamicGiftUserUpdate.getData();
                        if (data == null) {
                            return Unit.a;
                        }
                        if (DemoCache.getDynamicGiftEffect(fo2.c(IAuthCore.class).getCurrentUid())) {
                            ad adVar25 = dynamicDetailActivity.c;
                            if (adVar25 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            DynamicBarrageView dynamicBarrageView = adVar25.g;
                            dynamicBarrageView.getClass();
                            dynamicBarrageView.a(data);
                        }
                        return Unit.a;
                    case 4:
                        long jLongValue = ((Long) obj).longValue();
                        int i8 = DynamicDetailActivity.t;
                        Intent intent = new Intent(dynamicDetailActivity, UserInfoActivity.class);
                        intent.putExtra("USER_ID", jLongValue);
                        dynamicDetailActivity.startActivity(intent);
                        return Unit.a;
                    default:
                        int i9 = DynamicDetailActivity.t;
                        ((View) obj).getClass();
                        DynamicDetailBean dynamicDetailBean8 = dynamicDetailActivity.f;
                        if (dynamicDetailBean8 != null && (club2 = dynamicDetailBean8.getClub()) != null && club2.getClubId() > 0) {
                            int i10 = DynamicClubDetailActivity.n;
                            c42.F(dynamicDetailActivity, club2.getClubId());
                        }
                        return Unit.a;
                }
            }
        });
        ad adVar = this.c;
        if (adVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar.z.setOnBackBtnListener(new View.OnClickListener() { // from class: q44
            public final void onClick(View view) {
                int i2 = DynamicDetailActivity.t;
                this.a.finish();
            }
        });
        ad adVar2 = this.c;
        if (adVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar2.z.setOnRightBtnClickListener(new View.OnClickListener() { // from class: r44
            public final void onClick(View view) {
                DynamicDetailActivity dynamicDetailActivity = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicDetailActivity.f;
                if (dynamicDetailBean != null) {
                    view.getClass();
                    k74 k74Var = dynamicDetailActivity.g;
                    if (k74Var != null) {
                        k74Var.d();
                    }
                    k74 k74Var2 = new k74(dynamicDetailActivity, dynamicDetailBean, true, dynamicDetailActivity.R0());
                    k74Var2.v = new g54(dynamicDetailActivity, dynamicDetailBean, k74Var2);
                    dynamicDetailActivity.g = k74Var2;
                    k74Var2.j(view, 2, 4, 0, 0);
                }
            }
        });
        ad adVar3 = this.c;
        if (adVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i2 = 4;
        adVar3.I.setUserClick(new Function1(this) { // from class: j44
            public final /* synthetic */ DynamicDetailActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:100:0x0297  */
            /* JADX WARN: Code duplicated, block: B:102:0x02a8  */
            /* JADX WARN: Code duplicated, block: B:104:0x02b0  */
            /* JADX WARN: Code duplicated, block: B:105:0x02b4  */
            /* JADX WARN: Code duplicated, block: B:108:0x02be  */
            /* JADX WARN: Code duplicated, block: B:110:0x02cd  */
            /* JADX WARN: Code duplicated, block: B:115:0x02df  */
            /* JADX WARN: Code duplicated, block: B:118:0x02e7  */
            /* JADX WARN: Code duplicated, block: B:123:0x02f9  */
            /* JADX WARN: Code duplicated, block: B:126:0x0301  */
            /* JADX WARN: Code duplicated, block: B:128:0x030f  */
            /* JADX WARN: Code duplicated, block: B:130:0x031d  */
            /* JADX WARN: Code duplicated, block: B:132:0x032b  */
            /* JADX WARN: Code duplicated, block: B:134:0x0343  */
            /* JADX WARN: Code duplicated, block: B:136:0x0353  */
            /* JADX WARN: Code duplicated, block: B:138:0x035b  */
            /* JADX WARN: Code duplicated, block: B:139:0x0364  */
            /* JADX WARN: Code duplicated, block: B:147:0x037d  */
            /* JADX WARN: Code duplicated, block: B:148:0x0382  */
            /* JADX WARN: Code duplicated, block: B:150:0x0388  */
            /* JADX WARN: Code duplicated, block: B:157:0x03a0  */
            /* JADX WARN: Code duplicated, block: B:158:0x03a5  */
            /* JADX WARN: Code duplicated, block: B:160:0x03ab  */
            /* JADX WARN: Code duplicated, block: B:167:0x03c3  */
            /* JADX WARN: Code duplicated, block: B:168:0x03c8  */
            /* JADX WARN: Code duplicated, block: B:170:0x03ce  */
            /* JADX WARN: Code duplicated, block: B:180:0x0404  */
            /* JADX WARN: Code duplicated, block: B:187:0x0416  */
            /* JADX WARN: Code duplicated, block: B:189:0x041f  */
            /* JADX WARN: Code duplicated, block: B:197:0x0442  */
            /* JADX WARN: Code duplicated, block: B:199:0x0446  */
            /* JADX WARN: Code duplicated, block: B:201:0x0453  */
            /* JADX WARN: Code duplicated, block: B:202:0x0459  */
            /* JADX WARN: Code duplicated, block: B:204:0x045d  */
            /* JADX WARN: Code duplicated, block: B:208:0x0465  */
            /* JADX WARN: Code duplicated, block: B:210:0x0473  */
            /* JADX WARN: Code duplicated, block: B:213:0x0482  */
            /* JADX WARN: Code duplicated, block: B:214:0x04a5  */
            /* JADX WARN: Code duplicated, block: B:216:0x04a9  */
            /* JADX WARN: Code duplicated, block: B:218:0x04ad  */
            /* JADX WARN: Code duplicated, block: B:220:0x04b1  */
            /* JADX WARN: Code duplicated, block: B:222:0x04b5  */
            /* JADX WARN: Code duplicated, block: B:225:0x0500  */
            /* JADX WARN: Code duplicated, block: B:228:0x052d  */
            /* JADX WARN: Code duplicated, block: B:231:0x0571  */
            /* JADX WARN: Code duplicated, block: B:234:0x058c  */
            /* JADX WARN: Code duplicated, block: B:236:0x05c3  */
            /* JADX WARN: Code duplicated, block: B:238:0x05e0  */
            /* JADX WARN: Code duplicated, block: B:240:0x05eb  */
            /* JADX WARN: Code duplicated, block: B:241:0x05f1  */
            /* JADX WARN: Code duplicated, block: B:243:0x05f6  */
            /* JADX WARN: Code duplicated, block: B:245:0x05fb  */
            /* JADX WARN: Code duplicated, block: B:247:0x0600  */
            /* JADX WARN: Code duplicated, block: B:251:0x0608  */
            /* JADX WARN: Code duplicated, block: B:253:0x060c  */
            /* JADX WARN: Code duplicated, block: B:255:0x0610  */
            /* JADX WARN: Code duplicated, block: B:257:0x0614  */
            /* JADX WARN: Code duplicated, block: B:259:0x0618  */
            /* JADX WARN: Code duplicated, block: B:261:0x061c  */
            /* JADX WARN: Code duplicated, block: B:263:0x0620  */
            /* JADX WARN: Code duplicated, block: B:265:0x0624  */
            /* JADX WARN: Code duplicated, block: B:267:0x0628  */
            /* JADX WARN: Code duplicated, block: B:269:0x062c  */
            /* JADX WARN: Code duplicated, block: B:271:0x0630  */
            /* JADX WARN: Code duplicated, block: B:87:0x0252  */
            /* JADX WARN: Code duplicated, block: B:88:0x0256  */
            /* JADX WARN: Code duplicated, block: B:95:0x0283  */
            /* JADX WARN: Code duplicated, block: B:98:0x028a  */
            public final Object invoke(Object obj) throws Throwable {
                DynamicDetailBean dynamicDetailBean;
                DynamicDetailBean dynamicDetailBean2;
                DynamicDetailBean dynamicDetailBean3;
                DynamicClubBean club;
                DynamicDetailBean dynamicDetailBean4;
                List picList;
                Throwable th;
                List picList2;
                List picList3;
                DynamicMediaBean dynamicMediaBean;
                int i3;
                String location;
                ad adVar4;
                ad adVar5;
                ad adVar6;
                int i4;
                ad adVar7;
                ad adVar8;
                boolean z;
                ad adVar9;
                boolean z2;
                ad adVar10;
                ad adVar11;
                ad adVar12;
                ad adVar13;
                ad adVar14;
                DynamicDetailMediaBean media;
                Throwable thValueOf;
                DynamicDetailMediaBean.Companion companion;
                ad adVar15;
                ad adVar16;
                DynamicDetailMediaBean media2;
                List videoList;
                DynamicMediaBean dynamicMediaBean2;
                ad adVar17;
                ad adVar18;
                ad adVar19;
                ViewGroup.LayoutParams layoutParams;
                ad adVar110;
                DynamicDetailMediaBean media3;
                FamilyShareDataBean familyShareData;
                DynamicDetailMediaBean media4;
                Throwable shareClub;
                DynamicDetailMediaBean media5;
                Throwable shareTopic;
                ArrayList arrayList;
                ArrayList arrayList2;
                Fragment fragmentE;
                DynamicCommentListFragment dynamicCommentListFragmentE;
                DynamicGiftListFragment dynamicGiftListFragmentE;
                ad adVar111;
                ad adVar112;
                ad adVar20;
                ad adVar21;
                DynamicDetailMediaBean media6;
                Throwable shareRoom;
                DynamicClubBean club2;
                int i5 = i2;
                final DynamicDetailActivity dynamicDetailActivity = this.b;
                switch (i5) {
                    case 0:
                        ((Boolean) obj).getClass();
                        DynamicDetailBean dynamicDetailBean5 = dynamicDetailActivity.f;
                        if (dynamicDetailBean5 != null) {
                            ad adVar22 = dynamicDetailActivity.c;
                            if (adVar22 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            adVar22.K.h();
                            ug ugVar = dynamicDetailActivity.r;
                            long id = dynamicDetailBean5.getId();
                            ad adVar23 = dynamicDetailActivity.c;
                            if (adVar23 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            Intent intentPutExtra = new Intent(dynamicDetailActivity, DynamicVideoDetailActivity.class).putExtra("data", dynamicDetailBean5).putExtra("id", id).putExtra("seek", adVar23.K.getSeek()).putExtra("clubBean", dynamicDetailActivity.R0());
                            intentPutExtra.getClass();
                            ugVar.a(intentPutExtra);
                        }
                        return Boolean.TRUE;
                    case 1:
                        DynamicUserUpdate dynamicUserUpdate = (DynamicUserUpdate) obj;
                        int i6 = DynamicDetailActivity.t;
                        if (dynamicUserUpdate == null) {
                            return Unit.a;
                        }
                        int op = dynamicUserUpdate.getOp();
                        if (op == 1) {
                            DynamicDetailBean dynamicDetailBean6 = dynamicDetailActivity.f;
                            if (dynamicDetailBean6 != null && dynamicUserUpdate.getUid() == dynamicDetailBean6.getUid() && (dynamicDetailBean = dynamicDetailActivity.f) != null) {
                                dynamicDetailBean.setBanComment(dynamicUserUpdate.getB());
                            }
                        } else if (op == 2) {
                            DynamicDetailBean dynamicDetailBean7 = dynamicDetailActivity.f;
                            if (dynamicDetailBean7 != null && dynamicUserUpdate.getUid() == dynamicDetailBean7.getUid() && (dynamicDetailBean2 = dynamicDetailActivity.f) != null) {
                                dynamicDetailBean2.setBanPublish(dynamicUserUpdate.getB());
                            }
                        } else if (op == 3 && (dynamicDetailBean3 = dynamicDetailActivity.f) != null && (club = dynamicDetailBean3.getClub()) != null && dynamicUserUpdate.getClubId() == club.getClubId() && (dynamicDetailBean4 = dynamicDetailActivity.f) != null) {
                            dynamicDetailBean4.setClubBlackFlag(dynamicUserUpdate.getB() ? 1 : 0);
                        }
                        return Unit.a;
                    case 2:
                        DynamicDetailUpdate dynamicDetailUpdate = (DynamicDetailUpdate) obj;
                        int i7 = DynamicDetailActivity.t;
                        if (dynamicDetailUpdate == null) {
                            return Unit.a;
                        }
                        if (dynamicDetailUpdate.getData().getId() != dynamicDetailActivity.X0()) {
                            return Unit.a;
                        }
                        final DynamicDetailBean dynamicDetailBeanCopy$default = DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null);
                        dynamicDetailActivity.f = dynamicDetailBeanCopy$default;
                        dynamicDetailBeanCopy$default.getClass();
                        ad adVar24 = dynamicDetailActivity.c;
                        if (adVar24 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        DynamicShareRoomView dynamicShareRoomView = adVar24.k;
                        AppCompatImageView appCompatImageView = adVar24.a;
                        AppCompatImageView appCompatImageView2 = adVar24.o;
                        DrawableTextView drawableTextView = adVar24.G;
                        DynamicImageGridView dynamicImageGridView = adVar24.m;
                        ShapeableImageView shapeableImageView = adVar24.s;
                        adVar24.H.setText(dynamicDetailActivity.getString(R.string.dynamic_views, new Object[]{String.valueOf(dynamicDetailBeanCopy$default.getView())}));
                        adVar24.I.setText(dynamicDetailBeanCopy$default);
                        CommonViewExtKt.visible(adVar24.B, false);
                        adVar24.E.setText(dynamicDetailBeanCopy$default.getNick());
                        CommonViewExtKt.visible(adVar24.A, dynamicDetailBeanCopy$default.getUpdateTime() > 0);
                        CommonViewExtKt.visible(adVar24.D, (TextUtils.isEmpty(dynamicDetailBeanCopy$default.getLinkUrl()) || dynamicDetailBeanCopy$default.isBannerPic()) ? false : true);
                        appCompatImageView2.setImageResource(dynamicDetailBeanCopy$default.getGender() == 1 ? R.mipmap.ic_user_info_gender_male : R.mipmap.ic_user_info_gender_female);
                        CommonViewExtKt.visible(appCompatImageView2, dynamicDetailBeanCopy$default.getGender() != 0);
                        a.g(adVar24.t, dynamicDetailBeanCopy$default.getAvatar(), false, 0, 6);
                        AppCompatImageView appCompatImageView3 = adVar24.r;
                        if (TextUtils.isEmpty(dynamicDetailBeanCopy$default.getCountry())) {
                            CommonViewExtKt.setGone(appCompatImageView3);
                        } else {
                            CommonViewExtKt.setVisible(appCompatImageView3);
                            ImgExtKt.loadNationalFlag(appCompatImageView3, dynamicDetailBeanCopy$default.getCountry());
                        }
                        Unit unit = Unit.a;
                        DynamicBannerView dynamicBannerView = adVar24.f;
                        dynamicBannerView.getClass();
                        dynamicBannerView.I(dynamicDetailBeanCopy$default);
                        if (!dynamicDetailBeanCopy$default.isBannerPic()) {
                            DynamicDetailMediaBean media7 = dynamicDetailBeanCopy$default.getMedia();
                            if (media7 == null || (picList2 = media7.getPicList()) == null || picList2.size() != 1) {
                                DynamicDetailMediaBean media8 = dynamicDetailBeanCopy$default.getMedia();
                                if (media8 != null) {
                                    picList = media8.getPicList();
                                    th = null;
                                } else {
                                    picList = null;
                                    th = null;
                                }
                                dynamicImageGridView.e(dynamicDetailBeanCopy$default.getErbanNo(), picList);
                                CommonViewExtKt.setGone(shapeableImageView);
                            } else {
                                CommonViewExtKt.setGone(dynamicImageGridView);
                                CommonViewExtKt.setVisible(shapeableImageView);
                                DynamicDetailMediaBean media9 = dynamicDetailBeanCopy$default.getMedia();
                                if (media9 != null && (picList3 = media9.getPicList()) != null && (dynamicMediaBean = (DynamicMediaBean) CollectionsKt.N(0, picList3)) != null) {
                                    a.k(shapeableImageView, dynamicMediaBean.getMediaUrl(), dynamicMediaBean.getMediaType());
                                }
                            }
                            CommonViewExtKt.visible(appCompatImageView, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                            if (dynamicDetailBeanCopy$default.getFollow()) {
                                i3 = R.drawable.ic_message_title__has_attention;
                            } else {
                                i3 = R.drawable.ic_message_title_attention;
                            }
                            appCompatImageView.setImageResource(i3);
                            TextView textView2 = adVar24.J;
                            LinkedHashMap linkedHashMap2 = com.wooya.mobile.ui.dynamic.utils.a.a;
                            textView2.setText(com.wooya.mobile.ui.dynamic.utils.a.j(dynamicDetailBeanCopy$default.getCreateTime()));
                            location = dynamicDetailBeanCopy$default.getLocation();
                            if (location != null || location.length() == 0) {
                                CommonViewExtKt.setGone(drawableTextView);
                            } else {
                                drawableTextView.setText(dynamicDetailBeanCopy$default.getLocation());
                                CommonViewExtKt.setVisible(drawableTextView);
                            }
                            adVar4 = dynamicDetailActivity.c;
                            if (adVar4 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            ImgExtKt.loadLevel(adVar4.n, dynamicDetailBeanCopy$default.getDynamicLevePic());
                            adVar5 = dynamicDetailActivity.c;
                            if (adVar5 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar5.C.setText(String.valueOf(dynamicDetailBeanCopy$default.getLikeCount()));
                            adVar6 = dynamicDetailActivity.c;
                            if (adVar6 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            AppCompatImageView appCompatImageView5 = adVar6.q;
                            if (dynamicDetailBeanCopy$default.getLikeEd()) {
                                i4 = R.mipmap.ic_dynamic_like2;
                            } else {
                                i4 = R.mipmap.ic_dynamic_like;
                            }
                            appCompatImageView5.setImageResource(i4);
                            adVar7 = dynamicDetailActivity.c;
                            if (adVar7 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar7.h.a(dynamicDetailBeanCopy$default.getTransPondDetail(), dynamicDetailActivity.n);
                            adVar8 = dynamicDetailActivity.c;
                            if (adVar8 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CardView cardView2 = adVar8.y;
                            if (dynamicDetailBeanCopy$default.getInRoom() || dynamicDetailBeanCopy$default.getRoomId() <= 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            CommonViewExtKt.visible(cardView2, z);
                            adVar9 = dynamicDetailActivity.c;
                            if (adVar9 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            DynamicView dynamicView2 = adVar9.e;
                            if (dynamicDetailBeanCopy$default.getInRoom() || dynamicDetailBeanCopy$default.getRoomId() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            dynamicView2.setupDynamicView(z2);
                            adVar10 = dynamicDetailActivity.c;
                            if (adVar10 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CommonViewExtKt.visible(adVar10.F, !dynamicDetailBeanCopy$default.isSupport());
                            adVar11 = dynamicDetailActivity.c;
                            if (adVar11 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar11.l.setOnClickListener(new View.OnClickListener() { // from class: w44
                                public final void onClick(View view) {
                                    DynamicRecentTopicBean shareTopic2;
                                    int i8 = DynamicDetailActivity.t;
                                    DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media10 == null || (shareTopic2 = media10.getShareTopic()) == null) {
                                        return;
                                    }
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_topic_page_card_1660);
                                    long id2 = shareTopic2.getId();
                                    String name = shareTopic2.getName();
                                    DynamicDetailActivity dynamicDetailActivity2 = dynamicDetailActivity;
                                    Intent intent = new Intent(dynamicDetailActivity2, DynamicTopicActivity.class);
                                    intent.putExtra("id", id2);
                                    intent.putExtra("topic", name);
                                    dynamicDetailActivity2.startActivity(intent);
                                }
                            });
                            adVar12 = dynamicDetailActivity.c;
                            if (adVar12 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar12.i.setOnClickListener(new View.OnClickListener() { // from class: x44
                                public final void onClick(View view) {
                                    DynamicClubBean shareClub2;
                                    int i8 = DynamicDetailActivity.t;
                                    DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media10 == null || (shareClub2 = media10.getShareClub()) == null) {
                                        return;
                                    }
                                    int i9 = DynamicClubDetailActivity.n;
                                    c42.F(dynamicDetailActivity, shareClub2.getClubId());
                                }
                            });
                            adVar13 = dynamicDetailActivity.c;
                            if (adVar13 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CommonViewExtKt.visible(adVar13.p, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                            adVar14 = dynamicDetailActivity.c;
                            if (adVar14 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            DynamicClubMiniTagView dynamicClubMiniTagView2 = adVar14.d;
                            dynamicClubMiniTagView2.getClass();
                            dynamicClubMiniTagView2.I(dynamicDetailBeanCopy$default.getClub());
                            if (dynamicDetailActivity.o) {
                                dynamicDetailActivity.o = false;
                                media = dynamicDetailBeanCopy$default.getMedia();
                                if (media != null) {
                                    thValueOf = Integer.valueOf(media.getSafeMediaType());
                                } else {
                                    thValueOf = th;
                                }
                                companion = DynamicDetailMediaBean.Companion;
                                int type_room2 = companion.getTYPE_ROOM();
                                if (thValueOf == null && thValueOf.intValue() == type_room2) {
                                    dynamicShareRoomView.getClass();
                                    media6 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media6 != null) {
                                        shareRoom = media6.getShareRoom();
                                    } else {
                                        shareRoom = th;
                                    }
                                    dynamicShareRoomView.I(shareRoom);
                                } else {
                                    int type_topic2 = companion.getTYPE_TOPIC();
                                    if (thValueOf == null && thValueOf.intValue() == type_topic2) {
                                        DynamicShareTopicView dynamicShareTopicView2 = adVar24.l;
                                        dynamicShareTopicView2.getClass();
                                        media5 = dynamicDetailBeanCopy$default.getMedia();
                                        if (media5 != null) {
                                            shareTopic = media5.getShareTopic();
                                        } else {
                                            shareTopic = th;
                                        }
                                        DynamicShareTopicView.I(dynamicShareTopicView2, shareTopic);
                                    } else {
                                        int type_club2 = companion.getTYPE_CLUB();
                                        if (thValueOf == null && thValueOf.intValue() == type_club2) {
                                            DynamicShareClubView dynamicShareClubView2 = adVar24.i;
                                            dynamicShareClubView2.getClass();
                                            media4 = dynamicDetailBeanCopy$default.getMedia();
                                            if (media4 != null) {
                                                shareClub = media4.getShareClub();
                                            } else {
                                                shareClub = th;
                                            }
                                            dynamicShareClubView2.I(shareClub);
                                        } else {
                                            int type_family2 = companion.getTYPE_FAMILY();
                                            if (thValueOf == null && thValueOf.intValue() == type_family2) {
                                                media3 = dynamicDetailBeanCopy$default.getMedia();
                                                if (media3 != null && (familyShareData = media3.getFamilyShareData()) != null) {
                                                    adVar24.j.I(familyShareData.getFamilyId(), familyShareData.getFamilyLogo(), familyShareData.getFamilyName(), familyShareData.getCountryIcon(), familyShareData.getPowerLevel());
                                                }
                                            } else {
                                                int type_video2 = companion.getTYPE_VIDEO();
                                                if (thValueOf == null && thValueOf.intValue() == type_video2) {
                                                    adVar15 = dynamicDetailActivity.c;
                                                    if (adVar15 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    CommonViewExtKt.setVisible(adVar15.K);
                                                    adVar16 = dynamicDetailActivity.c;
                                                    if (adVar16 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    adVar16.K.setAutoStart(true);
                                                    media2 = dynamicDetailBeanCopy$default.getMedia();
                                                    if (media2 != null && (videoList = media2.getVideoList()) != null && (dynamicMediaBean2 = (DynamicMediaBean) CollectionsKt.N(0, videoList)) != null) {
                                                        if (dynamicMediaBean2.getWidth() > dynamicMediaBean2.getHeight()) {
                                                            adVar19 = dynamicDetailActivity.c;
                                                            if (adVar19 != null) {
                                                                Intrinsics.h((String) r8);
                                                                throw th;
                                                            }
                                                            layoutParams = adVar19.K.getLayoutParams();
                                                            layoutParams.width = -1;
                                                            adVar110 = dynamicDetailActivity.c;
                                                            if (adVar110 != null) {
                                                                Intrinsics.h((String) r8);
                                                                throw th;
                                                            }
                                                            adVar110.K.setLayoutParams(layoutParams);
                                                        }
                                                        adVar17 = dynamicDetailActivity.c;
                                                        if (adVar17 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        adVar17.K.g.f.setResizeMode(4);
                                                        if (dynamicDetailActivity.p == null) {
                                                            dynamicDetailActivity.p = new kl4(dynamicDetailActivity).a();
                                                        }
                                                        adVar18 = dynamicDetailActivity.c;
                                                        if (adVar18 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        VideoPlayerView videoPlayerView2 = adVar18.K;
                                                        videoPlayerView2.getClass();
                                                        am4 am4Var2 = dynamicDetailActivity.p;
                                                        am4Var2.getClass();
                                                        dynamicMediaBean2.getExtData();
                                                        videoPlayerView2.k(am4Var2, dynamicMediaBean2.getMediaUrl(), dynamicMediaBean2.getWidth(), dynamicMediaBean2.getHeight(), 0L);
                                                    }
                                                } else {
                                                    dynamicShareRoomView.getClass();
                                                    dynamicShareRoomView.I(th);
                                                }
                                            }
                                        }
                                    }
                                }
                                arrayList = new ArrayList(3);
                                arrayList.add(new TabInfo(0, dynamicDetailActivity.getString(R.string.dynamic_tab_like)));
                                arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_comment)));
                                arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_gift)));
                                arrayList2 = new ArrayList(3);
                                fragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f0");
                                if (fragmentE == null) {
                                    Bundle bundleH3 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0()))});
                                    Fragment dynamicLikeListFragment2 = new DynamicLikeListFragment();
                                    dynamicLikeListFragment2.setArguments(bundleH3);
                                    fragmentE = dynamicLikeListFragment2;
                                }
                                arrayList2.add(fragmentE);
                                dynamicCommentListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f1");
                                if (dynamicCommentListFragmentE == null) {
                                    Bundle bundleH4 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0())), new Pair("uid", Long.valueOf(dynamicDetailBeanCopy$default.getUid())), new Pair("showInput", Boolean.FALSE)});
                                    dynamicCommentListFragmentE = new DynamicCommentListFragment();
                                    dynamicCommentListFragmentE.setArguments(bundleH4);
                                }
                                arrayList2.add(dynamicCommentListFragmentE);
                                dynamicGiftListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f2");
                                if (dynamicGiftListFragmentE == null) {
                                    long jX1 = dynamicDetailActivity.X0();
                                    dynamicGiftListFragmentE = new DynamicGiftListFragment();
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("id", jX1);
                                    dynamicGiftListFragmentE.setArguments(bundle3);
                                }
                                arrayList2.add(dynamicGiftListFragmentE);
                                adVar111 = dynamicDetailActivity.c;
                                if (adVar111 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                MagicIndicator magicIndicator2 = adVar111.w;
                                r82 r82Var2 = new r82(dynamicDetailActivity);
                                o82 o82Var2 = new o82((List) arrayList);
                                o82Var2.l = dynamicDetailActivity;
                                o82Var2.d = R.color.color_999999;
                                o82Var2.f = R.color.color_FFFF5E54;
                                o82Var2.e = R.color.color_FFFF5E54;
                                o82Var2.k = Typeface.DEFAULT_BOLD;
                                r82Var2.setAdjustMode(false);
                                o82Var2.c = 12.0f;
                                o82Var2.g = 13.0f;
                                o82Var2.j = 14;
                                r82Var2.setAdapter(o82Var2);
                                magicIndicator2.setNavigator(r82Var2);
                                adVar112 = dynamicDetailActivity.c;
                                if (adVar112 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                ViewPager2 viewPager3 = adVar112.L;
                                viewPager3.setAdapter(new mv0(dynamicDetailActivity.getSupportFragmentManager(), arrayList2, dynamicDetailActivity.getLifecycle()));
                                viewPager3.setOffscreenPageLimit(arrayList2.size());
                                adVar20 = dynamicDetailActivity.c;
                                if (adVar20 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                iee.b(adVar20.w, adVar20.L);
                                adVar21 = dynamicDetailActivity.c;
                                if (adVar21 != null) {
                                    Intrinsics.h("binding");
                                    throw null;
                                }
                                adVar21.L.setCurrentItem(1, false);
                            }
                            return Unit.a;
                        }
                        CommonViewExtKt.setGone(dynamicImageGridView);
                        CommonViewExtKt.setGone(shapeableImageView);
                        th = null;
                        CommonViewExtKt.visible(appCompatImageView, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                        if (dynamicDetailBeanCopy$default.getFollow()) {
                            i3 = R.drawable.ic_message_title_attention;
                        } else {
                            i3 = R.drawable.ic_message_title__has_attention;
                        }
                        appCompatImageView.setImageResource(i3);
                        TextView textView3 = adVar24.J;
                        LinkedHashMap linkedHashMap3 = com.wooya.mobile.ui.dynamic.utils.a.a;
                        textView3.setText(com.wooya.mobile.ui.dynamic.utils.a.j(dynamicDetailBeanCopy$default.getCreateTime()));
                        location = dynamicDetailBeanCopy$default.getLocation();
                        if (location != null) {
                            CommonViewExtKt.setGone(drawableTextView);
                        } else {
                            CommonViewExtKt.setGone(drawableTextView);
                        }
                        adVar4 = dynamicDetailActivity.c;
                        if (adVar4 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        ImgExtKt.loadLevel(adVar4.n, dynamicDetailBeanCopy$default.getDynamicLevePic());
                        adVar5 = dynamicDetailActivity.c;
                        if (adVar5 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar5.C.setText(String.valueOf(dynamicDetailBeanCopy$default.getLikeCount()));
                        adVar6 = dynamicDetailActivity.c;
                        if (adVar6 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        AppCompatImageView appCompatImageView6 = adVar6.q;
                        if (dynamicDetailBeanCopy$default.getLikeEd()) {
                            i4 = R.mipmap.ic_dynamic_like2;
                        } else {
                            i4 = R.mipmap.ic_dynamic_like;
                        }
                        appCompatImageView6.setImageResource(i4);
                        adVar7 = dynamicDetailActivity.c;
                        if (adVar7 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar7.h.a(dynamicDetailBeanCopy$default.getTransPondDetail(), dynamicDetailActivity.n);
                        adVar8 = dynamicDetailActivity.c;
                        if (adVar8 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CardView cardView3 = adVar8.y;
                        if (dynamicDetailBeanCopy$default.getInRoom()) {
                            z = false;
                        } else {
                            z = false;
                        }
                        CommonViewExtKt.visible(cardView3, z);
                        adVar9 = dynamicDetailActivity.c;
                        if (adVar9 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        DynamicView dynamicView3 = adVar9.e;
                        if (dynamicDetailBeanCopy$default.getInRoom()) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        dynamicView3.setupDynamicView(z2);
                        adVar10 = dynamicDetailActivity.c;
                        if (adVar10 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CommonViewExtKt.visible(adVar10.F, !dynamicDetailBeanCopy$default.isSupport());
                        adVar11 = dynamicDetailActivity.c;
                        if (adVar11 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar11.l.setOnClickListener(new View.OnClickListener() { // from class: w44
                            public final void onClick(View view) {
                                DynamicRecentTopicBean shareTopic2;
                                int i8 = DynamicDetailActivity.t;
                                DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                if (media10 == null || (shareTopic2 = media10.getShareTopic()) == null) {
                                    return;
                                }
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_topic_page_card_1660);
                                long id2 = shareTopic2.getId();
                                String name = shareTopic2.getName();
                                DynamicDetailActivity dynamicDetailActivity2 = dynamicDetailActivity;
                                Intent intent = new Intent(dynamicDetailActivity2, DynamicTopicActivity.class);
                                intent.putExtra("id", id2);
                                intent.putExtra("topic", name);
                                dynamicDetailActivity2.startActivity(intent);
                            }
                        });
                        adVar12 = dynamicDetailActivity.c;
                        if (adVar12 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar12.i.setOnClickListener(new View.OnClickListener() { // from class: x44
                            public final void onClick(View view) {
                                DynamicClubBean shareClub2;
                                int i8 = DynamicDetailActivity.t;
                                DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                if (media10 == null || (shareClub2 = media10.getShareClub()) == null) {
                                    return;
                                }
                                int i9 = DynamicClubDetailActivity.n;
                                c42.F(dynamicDetailActivity, shareClub2.getClubId());
                            }
                        });
                        adVar13 = dynamicDetailActivity.c;
                        if (adVar13 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CommonViewExtKt.visible(adVar13.p, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                        adVar14 = dynamicDetailActivity.c;
                        if (adVar14 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        DynamicClubMiniTagView dynamicClubMiniTagView3 = adVar14.d;
                        dynamicClubMiniTagView3.getClass();
                        dynamicClubMiniTagView3.I(dynamicDetailBeanCopy$default.getClub());
                        if (dynamicDetailActivity.o) {
                            dynamicDetailActivity.o = false;
                            media = dynamicDetailBeanCopy$default.getMedia();
                            if (media != null) {
                                thValueOf = Integer.valueOf(media.getSafeMediaType());
                            } else {
                                thValueOf = th;
                            }
                            companion = DynamicDetailMediaBean.Companion;
                            int type_room3 = companion.getTYPE_ROOM();
                            if (thValueOf == null) {
                                int type_topic3 = companion.getTYPE_TOPIC();
                                if (thValueOf == null) {
                                    int type_club3 = companion.getTYPE_CLUB();
                                    if (thValueOf == null) {
                                        int type_family3 = companion.getTYPE_FAMILY();
                                        if (thValueOf == null) {
                                            int type_video3 = companion.getTYPE_VIDEO();
                                            if (thValueOf == null) {
                                                dynamicShareRoomView.getClass();
                                                dynamicShareRoomView.I(th);
                                            } else {
                                                adVar15 = dynamicDetailActivity.c;
                                                if (adVar15 != null) {
                                                    Intrinsics.h((String) r8);
                                                    throw th;
                                                }
                                                CommonViewExtKt.setVisible(adVar15.K);
                                                adVar16 = dynamicDetailActivity.c;
                                                if (adVar16 != null) {
                                                    Intrinsics.h((String) r8);
                                                    throw th;
                                                }
                                                adVar16.K.setAutoStart(true);
                                                media2 = dynamicDetailBeanCopy$default.getMedia();
                                                if (media2 != null) {
                                                    if (dynamicMediaBean2.getWidth() > dynamicMediaBean2.getHeight()) {
                                                        adVar19 = dynamicDetailActivity.c;
                                                        if (adVar19 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        layoutParams = adVar19.K.getLayoutParams();
                                                        layoutParams.width = -1;
                                                        adVar110 = dynamicDetailActivity.c;
                                                        if (adVar110 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        adVar110.K.setLayoutParams(layoutParams);
                                                    }
                                                    adVar17 = dynamicDetailActivity.c;
                                                    if (adVar17 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    adVar17.K.g.f.setResizeMode(4);
                                                    if (dynamicDetailActivity.p == null) {
                                                        dynamicDetailActivity.p = new kl4(dynamicDetailActivity).a();
                                                    }
                                                    adVar18 = dynamicDetailActivity.c;
                                                    if (adVar18 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    VideoPlayerView videoPlayerView3 = adVar18.K;
                                                    videoPlayerView3.getClass();
                                                    am4 am4Var3 = dynamicDetailActivity.p;
                                                    am4Var3.getClass();
                                                    dynamicMediaBean2.getExtData();
                                                    videoPlayerView3.k(am4Var3, dynamicMediaBean2.getMediaUrl(), dynamicMediaBean2.getWidth(), dynamicMediaBean2.getHeight(), 0L);
                                                }
                                            }
                                        } else {
                                            media3 = dynamicDetailBeanCopy$default.getMedia();
                                            if (media3 != null) {
                                                adVar24.j.I(familyShareData.getFamilyId(), familyShareData.getFamilyLogo(), familyShareData.getFamilyName(), familyShareData.getCountryIcon(), familyShareData.getPowerLevel());
                                            }
                                        }
                                    } else {
                                        DynamicShareClubView dynamicShareClubView3 = adVar24.i;
                                        dynamicShareClubView3.getClass();
                                        media4 = dynamicDetailBeanCopy$default.getMedia();
                                        if (media4 != null) {
                                            shareClub = media4.getShareClub();
                                        } else {
                                            shareClub = th;
                                        }
                                        dynamicShareClubView3.I(shareClub);
                                    }
                                } else {
                                    DynamicShareTopicView dynamicShareTopicView3 = adVar24.l;
                                    dynamicShareTopicView3.getClass();
                                    media5 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media5 != null) {
                                        shareTopic = media5.getShareTopic();
                                    } else {
                                        shareTopic = th;
                                    }
                                    DynamicShareTopicView.I(dynamicShareTopicView3, shareTopic);
                                }
                            } else {
                                dynamicShareRoomView.getClass();
                                media6 = dynamicDetailBeanCopy$default.getMedia();
                                if (media6 != null) {
                                    shareRoom = media6.getShareRoom();
                                } else {
                                    shareRoom = th;
                                }
                                dynamicShareRoomView.I(shareRoom);
                            }
                            arrayList = new ArrayList(3);
                            arrayList.add(new TabInfo(0, dynamicDetailActivity.getString(R.string.dynamic_tab_like)));
                            arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_comment)));
                            arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_gift)));
                            arrayList2 = new ArrayList(3);
                            fragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f0");
                            if (fragmentE == null) {
                                Bundle bundleH5 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0()))});
                                Fragment dynamicLikeListFragment3 = new DynamicLikeListFragment();
                                dynamicLikeListFragment3.setArguments(bundleH5);
                                fragmentE = dynamicLikeListFragment3;
                            }
                            arrayList2.add(fragmentE);
                            dynamicCommentListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f1");
                            if (dynamicCommentListFragmentE == null) {
                                Bundle bundleH6 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0())), new Pair("uid", Long.valueOf(dynamicDetailBeanCopy$default.getUid())), new Pair("showInput", Boolean.FALSE)});
                                dynamicCommentListFragmentE = new DynamicCommentListFragment();
                                dynamicCommentListFragmentE.setArguments(bundleH6);
                            }
                            arrayList2.add(dynamicCommentListFragmentE);
                            dynamicGiftListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f2");
                            if (dynamicGiftListFragmentE == null) {
                                long jX2 = dynamicDetailActivity.X0();
                                dynamicGiftListFragmentE = new DynamicGiftListFragment();
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("id", jX2);
                                dynamicGiftListFragmentE.setArguments(bundle4);
                            }
                            arrayList2.add(dynamicGiftListFragmentE);
                            adVar111 = dynamicDetailActivity.c;
                            if (adVar111 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            MagicIndicator magicIndicator3 = adVar111.w;
                            r82 r82Var3 = new r82(dynamicDetailActivity);
                            o82 o82Var3 = new o82((List) arrayList);
                            o82Var3.l = dynamicDetailActivity;
                            o82Var3.d = R.color.color_999999;
                            o82Var3.f = R.color.color_FFFF5E54;
                            o82Var3.e = R.color.color_FFFF5E54;
                            o82Var3.k = Typeface.DEFAULT_BOLD;
                            r82Var3.setAdjustMode(false);
                            o82Var3.c = 12.0f;
                            o82Var3.g = 13.0f;
                            o82Var3.j = 14;
                            r82Var3.setAdapter(o82Var3);
                            magicIndicator3.setNavigator(r82Var3);
                            adVar112 = dynamicDetailActivity.c;
                            if (adVar112 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            ViewPager2 viewPager4 = adVar112.L;
                            viewPager4.setAdapter(new mv0(dynamicDetailActivity.getSupportFragmentManager(), arrayList2, dynamicDetailActivity.getLifecycle()));
                            viewPager4.setOffscreenPageLimit(arrayList2.size());
                            adVar20 = dynamicDetailActivity.c;
                            if (adVar20 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            iee.b(adVar20.w, adVar20.L);
                            adVar21 = dynamicDetailActivity.c;
                            if (adVar21 != null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            adVar21.L.setCurrentItem(1, false);
                        }
                        return Unit.a;
                    case 3:
                        DynamicGiftUserUpdate dynamicGiftUserUpdate = (DynamicGiftUserUpdate) obj;
                        int i8 = DynamicDetailActivity.t;
                        if (dynamicGiftUserUpdate == null || dynamicDetailActivity.X0() != dynamicGiftUserUpdate.getId()) {
                            return Unit.a;
                        }
                        DynamicGiftUserBean data = dynamicGiftUserUpdate.getData();
                        if (data == null) {
                            return Unit.a;
                        }
                        if (DemoCache.getDynamicGiftEffect(fo2.c(IAuthCore.class).getCurrentUid())) {
                            ad adVar25 = dynamicDetailActivity.c;
                            if (adVar25 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            DynamicBarrageView dynamicBarrageView = adVar25.g;
                            dynamicBarrageView.getClass();
                            dynamicBarrageView.a(data);
                        }
                        return Unit.a;
                    case 4:
                        long jLongValue = ((Long) obj).longValue();
                        int i9 = DynamicDetailActivity.t;
                        Intent intent = new Intent(dynamicDetailActivity, UserInfoActivity.class);
                        intent.putExtra("USER_ID", jLongValue);
                        dynamicDetailActivity.startActivity(intent);
                        return Unit.a;
                    default:
                        int i10 = DynamicDetailActivity.t;
                        ((View) obj).getClass();
                        DynamicDetailBean dynamicDetailBean8 = dynamicDetailActivity.f;
                        if (dynamicDetailBean8 != null && (club2 = dynamicDetailBean8.getClub()) != null && club2.getClubId() > 0) {
                            int i11 = DynamicClubDetailActivity.n;
                            c42.F(dynamicDetailActivity, club2.getClubId());
                        }
                        return Unit.a;
                }
            }
        });
        ad adVar4 = this.c;
        if (adVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar4.I.setTopicClick(new a82(this, 21));
        ad adVar5 = this.c;
        if (adVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar5.q.setOnClickListener(new View.OnClickListener() { // from class: s44
            public final void onClick(View view) {
                DynamicDetailBean dynamicDetailBean;
                int i3 = DynamicDetailActivity.t;
                DynamicDetailActivity dynamicDetailActivity = this.a;
                if (dynamicDetailActivity.L0() && (dynamicDetailBean = dynamicDetailActivity.f) != null) {
                    dynamicDetailActivity.getMvpPresenter().C(dynamicDetailBean);
                }
            }
        });
        ad adVar6 = this.c;
        if (adVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar6.a.setOnClickListener(new View.OnClickListener() { // from class: t44
            public final void onClick(View view) {
                DynamicDetailActivity dynamicDetailActivity = this.a;
                dynamicDetailActivity.m = true;
                DynamicDetailBean dynamicDetailBean = dynamicDetailActivity.f;
                if (dynamicDetailBean != null) {
                    if (dynamicDetailBean.getFollow()) {
                        IPraiseCore iPraiseCoreC = fo2.c(IPraiseCore.class);
                        if (iPraiseCoreC != null) {
                            iPraiseCoreC.cancelPraise(String.valueOf(dynamicDetailBean.getUid()), false);
                            return;
                        }
                        return;
                    }
                    IPraiseCore iPraiseCoreC2 = fo2.c(IPraiseCore.class);
                    if (iPraiseCoreC2 != null) {
                        iPraiseCoreC2.praise(String.valueOf(dynamicDetailBean.getUid()));
                    }
                }
            }
        });
        ad adVar7 = this.c;
        if (adVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar7.h.setFollowClick(new u44(this, i));
        ad adVar8 = this.c;
        if (adVar8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i3 = 1;
        adVar8.h.setVideoClick(new u44(this, i3));
        ad adVar9 = this.c;
        if (adVar9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i4 = 2;
        adVar9.h.setLevelClick(new u44(this, i4));
        ad adVar10 = this.c;
        if (adVar10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar10.g.setDynamicId(X0());
        AppViewModel.Companion companion = AppViewModel.Companion;
        int i5 = 8;
        companion.get().getDynamicUserUpdate().e(this, new u(i5, new Function1(this) { // from class: j44
            public final /* synthetic */ DynamicDetailActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:100:0x0297  */
            /* JADX WARN: Code duplicated, block: B:102:0x02a8  */
            /* JADX WARN: Code duplicated, block: B:104:0x02b0  */
            /* JADX WARN: Code duplicated, block: B:105:0x02b4  */
            /* JADX WARN: Code duplicated, block: B:108:0x02be  */
            /* JADX WARN: Code duplicated, block: B:110:0x02cd  */
            /* JADX WARN: Code duplicated, block: B:115:0x02df  */
            /* JADX WARN: Code duplicated, block: B:118:0x02e7  */
            /* JADX WARN: Code duplicated, block: B:123:0x02f9  */
            /* JADX WARN: Code duplicated, block: B:126:0x0301  */
            /* JADX WARN: Code duplicated, block: B:128:0x030f  */
            /* JADX WARN: Code duplicated, block: B:130:0x031d  */
            /* JADX WARN: Code duplicated, block: B:132:0x032b  */
            /* JADX WARN: Code duplicated, block: B:134:0x0343  */
            /* JADX WARN: Code duplicated, block: B:136:0x0353  */
            /* JADX WARN: Code duplicated, block: B:138:0x035b  */
            /* JADX WARN: Code duplicated, block: B:139:0x0364  */
            /* JADX WARN: Code duplicated, block: B:147:0x037d  */
            /* JADX WARN: Code duplicated, block: B:148:0x0382  */
            /* JADX WARN: Code duplicated, block: B:150:0x0388  */
            /* JADX WARN: Code duplicated, block: B:157:0x03a0  */
            /* JADX WARN: Code duplicated, block: B:158:0x03a5  */
            /* JADX WARN: Code duplicated, block: B:160:0x03ab  */
            /* JADX WARN: Code duplicated, block: B:167:0x03c3  */
            /* JADX WARN: Code duplicated, block: B:168:0x03c8  */
            /* JADX WARN: Code duplicated, block: B:170:0x03ce  */
            /* JADX WARN: Code duplicated, block: B:180:0x0404  */
            /* JADX WARN: Code duplicated, block: B:187:0x0416  */
            /* JADX WARN: Code duplicated, block: B:189:0x041f  */
            /* JADX WARN: Code duplicated, block: B:197:0x0442  */
            /* JADX WARN: Code duplicated, block: B:199:0x0446  */
            /* JADX WARN: Code duplicated, block: B:201:0x0453  */
            /* JADX WARN: Code duplicated, block: B:202:0x0459  */
            /* JADX WARN: Code duplicated, block: B:204:0x045d  */
            /* JADX WARN: Code duplicated, block: B:208:0x0465  */
            /* JADX WARN: Code duplicated, block: B:210:0x0473  */
            /* JADX WARN: Code duplicated, block: B:213:0x0482  */
            /* JADX WARN: Code duplicated, block: B:214:0x04a5  */
            /* JADX WARN: Code duplicated, block: B:216:0x04a9  */
            /* JADX WARN: Code duplicated, block: B:218:0x04ad  */
            /* JADX WARN: Code duplicated, block: B:220:0x04b1  */
            /* JADX WARN: Code duplicated, block: B:222:0x04b5  */
            /* JADX WARN: Code duplicated, block: B:225:0x0500  */
            /* JADX WARN: Code duplicated, block: B:228:0x052d  */
            /* JADX WARN: Code duplicated, block: B:231:0x0571  */
            /* JADX WARN: Code duplicated, block: B:234:0x058c  */
            /* JADX WARN: Code duplicated, block: B:236:0x05c3  */
            /* JADX WARN: Code duplicated, block: B:238:0x05e0  */
            /* JADX WARN: Code duplicated, block: B:240:0x05eb  */
            /* JADX WARN: Code duplicated, block: B:241:0x05f1  */
            /* JADX WARN: Code duplicated, block: B:243:0x05f6  */
            /* JADX WARN: Code duplicated, block: B:245:0x05fb  */
            /* JADX WARN: Code duplicated, block: B:247:0x0600  */
            /* JADX WARN: Code duplicated, block: B:251:0x0608  */
            /* JADX WARN: Code duplicated, block: B:253:0x060c  */
            /* JADX WARN: Code duplicated, block: B:255:0x0610  */
            /* JADX WARN: Code duplicated, block: B:257:0x0614  */
            /* JADX WARN: Code duplicated, block: B:259:0x0618  */
            /* JADX WARN: Code duplicated, block: B:261:0x061c  */
            /* JADX WARN: Code duplicated, block: B:263:0x0620  */
            /* JADX WARN: Code duplicated, block: B:265:0x0624  */
            /* JADX WARN: Code duplicated, block: B:267:0x0628  */
            /* JADX WARN: Code duplicated, block: B:269:0x062c  */
            /* JADX WARN: Code duplicated, block: B:271:0x0630  */
            /* JADX WARN: Code duplicated, block: B:87:0x0252  */
            /* JADX WARN: Code duplicated, block: B:88:0x0256  */
            /* JADX WARN: Code duplicated, block: B:95:0x0283  */
            /* JADX WARN: Code duplicated, block: B:98:0x028a  */
            public final Object invoke(Object obj) throws Throwable {
                DynamicDetailBean dynamicDetailBean;
                DynamicDetailBean dynamicDetailBean2;
                DynamicDetailBean dynamicDetailBean3;
                DynamicClubBean club;
                DynamicDetailBean dynamicDetailBean4;
                List picList;
                Throwable th;
                List picList2;
                List picList3;
                DynamicMediaBean dynamicMediaBean;
                int i6;
                String location;
                ad adVar11;
                ad adVar12;
                ad adVar13;
                int i7;
                ad adVar14;
                ad adVar15;
                boolean z;
                ad adVar16;
                boolean z2;
                ad adVar17;
                ad adVar18;
                ad adVar19;
                ad adVar110;
                ad adVar111;
                DynamicDetailMediaBean media;
                Throwable thValueOf;
                DynamicDetailMediaBean.Companion companion2;
                ad adVar112;
                ad adVar113;
                DynamicDetailMediaBean media2;
                List videoList;
                DynamicMediaBean dynamicMediaBean2;
                ad adVar114;
                ad adVar115;
                ad adVar116;
                ViewGroup.LayoutParams layoutParams;
                ad adVar117;
                DynamicDetailMediaBean media3;
                FamilyShareDataBean familyShareData;
                DynamicDetailMediaBean media4;
                Throwable shareClub;
                DynamicDetailMediaBean media5;
                Throwable shareTopic;
                ArrayList arrayList;
                ArrayList arrayList2;
                Fragment fragmentE;
                DynamicCommentListFragment dynamicCommentListFragmentE;
                DynamicGiftListFragment dynamicGiftListFragmentE;
                ad adVar118;
                ad adVar119;
                ad adVar20;
                ad adVar21;
                DynamicDetailMediaBean media6;
                Throwable shareRoom;
                DynamicClubBean club2;
                int i8 = i3;
                final DynamicDetailActivity dynamicDetailActivity = this.b;
                switch (i8) {
                    case 0:
                        ((Boolean) obj).getClass();
                        DynamicDetailBean dynamicDetailBean5 = dynamicDetailActivity.f;
                        if (dynamicDetailBean5 != null) {
                            ad adVar22 = dynamicDetailActivity.c;
                            if (adVar22 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            adVar22.K.h();
                            ug ugVar = dynamicDetailActivity.r;
                            long id = dynamicDetailBean5.getId();
                            ad adVar23 = dynamicDetailActivity.c;
                            if (adVar23 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            Intent intentPutExtra = new Intent(dynamicDetailActivity, DynamicVideoDetailActivity.class).putExtra("data", dynamicDetailBean5).putExtra("id", id).putExtra("seek", adVar23.K.getSeek()).putExtra("clubBean", dynamicDetailActivity.R0());
                            intentPutExtra.getClass();
                            ugVar.a(intentPutExtra);
                        }
                        return Boolean.TRUE;
                    case 1:
                        DynamicUserUpdate dynamicUserUpdate = (DynamicUserUpdate) obj;
                        int i9 = DynamicDetailActivity.t;
                        if (dynamicUserUpdate == null) {
                            return Unit.a;
                        }
                        int op = dynamicUserUpdate.getOp();
                        if (op == 1) {
                            DynamicDetailBean dynamicDetailBean6 = dynamicDetailActivity.f;
                            if (dynamicDetailBean6 != null && dynamicUserUpdate.getUid() == dynamicDetailBean6.getUid() && (dynamicDetailBean = dynamicDetailActivity.f) != null) {
                                dynamicDetailBean.setBanComment(dynamicUserUpdate.getB());
                            }
                        } else if (op == 2) {
                            DynamicDetailBean dynamicDetailBean7 = dynamicDetailActivity.f;
                            if (dynamicDetailBean7 != null && dynamicUserUpdate.getUid() == dynamicDetailBean7.getUid() && (dynamicDetailBean2 = dynamicDetailActivity.f) != null) {
                                dynamicDetailBean2.setBanPublish(dynamicUserUpdate.getB());
                            }
                        } else if (op == 3 && (dynamicDetailBean3 = dynamicDetailActivity.f) != null && (club = dynamicDetailBean3.getClub()) != null && dynamicUserUpdate.getClubId() == club.getClubId() && (dynamicDetailBean4 = dynamicDetailActivity.f) != null) {
                            dynamicDetailBean4.setClubBlackFlag(dynamicUserUpdate.getB() ? 1 : 0);
                        }
                        return Unit.a;
                    case 2:
                        DynamicDetailUpdate dynamicDetailUpdate = (DynamicDetailUpdate) obj;
                        int i10 = DynamicDetailActivity.t;
                        if (dynamicDetailUpdate == null) {
                            return Unit.a;
                        }
                        if (dynamicDetailUpdate.getData().getId() != dynamicDetailActivity.X0()) {
                            return Unit.a;
                        }
                        final DynamicDetailBean dynamicDetailBeanCopy$default = DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null);
                        dynamicDetailActivity.f = dynamicDetailBeanCopy$default;
                        dynamicDetailBeanCopy$default.getClass();
                        ad adVar24 = dynamicDetailActivity.c;
                        if (adVar24 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        DynamicShareRoomView dynamicShareRoomView = adVar24.k;
                        AppCompatImageView appCompatImageView = adVar24.a;
                        AppCompatImageView appCompatImageView2 = adVar24.o;
                        DrawableTextView drawableTextView = adVar24.G;
                        DynamicImageGridView dynamicImageGridView = adVar24.m;
                        ShapeableImageView shapeableImageView = adVar24.s;
                        adVar24.H.setText(dynamicDetailActivity.getString(R.string.dynamic_views, new Object[]{String.valueOf(dynamicDetailBeanCopy$default.getView())}));
                        adVar24.I.setText(dynamicDetailBeanCopy$default);
                        CommonViewExtKt.visible(adVar24.B, false);
                        adVar24.E.setText(dynamicDetailBeanCopy$default.getNick());
                        CommonViewExtKt.visible(adVar24.A, dynamicDetailBeanCopy$default.getUpdateTime() > 0);
                        CommonViewExtKt.visible(adVar24.D, (TextUtils.isEmpty(dynamicDetailBeanCopy$default.getLinkUrl()) || dynamicDetailBeanCopy$default.isBannerPic()) ? false : true);
                        appCompatImageView2.setImageResource(dynamicDetailBeanCopy$default.getGender() == 1 ? R.mipmap.ic_user_info_gender_male : R.mipmap.ic_user_info_gender_female);
                        CommonViewExtKt.visible(appCompatImageView2, dynamicDetailBeanCopy$default.getGender() != 0);
                        a.g(adVar24.t, dynamicDetailBeanCopy$default.getAvatar(), false, 0, 6);
                        AppCompatImageView appCompatImageView3 = adVar24.r;
                        if (TextUtils.isEmpty(dynamicDetailBeanCopy$default.getCountry())) {
                            CommonViewExtKt.setGone(appCompatImageView3);
                        } else {
                            CommonViewExtKt.setVisible(appCompatImageView3);
                            ImgExtKt.loadNationalFlag(appCompatImageView3, dynamicDetailBeanCopy$default.getCountry());
                        }
                        Unit unit = Unit.a;
                        DynamicBannerView dynamicBannerView = adVar24.f;
                        dynamicBannerView.getClass();
                        dynamicBannerView.I(dynamicDetailBeanCopy$default);
                        if (!dynamicDetailBeanCopy$default.isBannerPic()) {
                            DynamicDetailMediaBean media7 = dynamicDetailBeanCopy$default.getMedia();
                            if (media7 == null || (picList2 = media7.getPicList()) == null || picList2.size() != 1) {
                                DynamicDetailMediaBean media8 = dynamicDetailBeanCopy$default.getMedia();
                                if (media8 != null) {
                                    picList = media8.getPicList();
                                    th = null;
                                } else {
                                    picList = null;
                                    th = null;
                                }
                                dynamicImageGridView.e(dynamicDetailBeanCopy$default.getErbanNo(), picList);
                                CommonViewExtKt.setGone(shapeableImageView);
                            } else {
                                CommonViewExtKt.setGone(dynamicImageGridView);
                                CommonViewExtKt.setVisible(shapeableImageView);
                                DynamicDetailMediaBean media9 = dynamicDetailBeanCopy$default.getMedia();
                                if (media9 != null && (picList3 = media9.getPicList()) != null && (dynamicMediaBean = (DynamicMediaBean) CollectionsKt.N(0, picList3)) != null) {
                                    a.k(shapeableImageView, dynamicMediaBean.getMediaUrl(), dynamicMediaBean.getMediaType());
                                }
                            }
                            CommonViewExtKt.visible(appCompatImageView, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                            if (dynamicDetailBeanCopy$default.getFollow()) {
                                i6 = R.drawable.ic_message_title__has_attention;
                            } else {
                                i6 = R.drawable.ic_message_title_attention;
                            }
                            appCompatImageView.setImageResource(i6);
                            TextView textView3 = adVar24.J;
                            LinkedHashMap linkedHashMap3 = com.wooya.mobile.ui.dynamic.utils.a.a;
                            textView3.setText(com.wooya.mobile.ui.dynamic.utils.a.j(dynamicDetailBeanCopy$default.getCreateTime()));
                            location = dynamicDetailBeanCopy$default.getLocation();
                            if (location != null || location.length() == 0) {
                                CommonViewExtKt.setGone(drawableTextView);
                            } else {
                                drawableTextView.setText(dynamicDetailBeanCopy$default.getLocation());
                                CommonViewExtKt.setVisible(drawableTextView);
                            }
                            adVar11 = dynamicDetailActivity.c;
                            if (adVar11 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            ImgExtKt.loadLevel(adVar11.n, dynamicDetailBeanCopy$default.getDynamicLevePic());
                            adVar12 = dynamicDetailActivity.c;
                            if (adVar12 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar12.C.setText(String.valueOf(dynamicDetailBeanCopy$default.getLikeCount()));
                            adVar13 = dynamicDetailActivity.c;
                            if (adVar13 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            AppCompatImageView appCompatImageView6 = adVar13.q;
                            if (dynamicDetailBeanCopy$default.getLikeEd()) {
                                i7 = R.mipmap.ic_dynamic_like2;
                            } else {
                                i7 = R.mipmap.ic_dynamic_like;
                            }
                            appCompatImageView6.setImageResource(i7);
                            adVar14 = dynamicDetailActivity.c;
                            if (adVar14 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar14.h.a(dynamicDetailBeanCopy$default.getTransPondDetail(), dynamicDetailActivity.n);
                            adVar15 = dynamicDetailActivity.c;
                            if (adVar15 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CardView cardView3 = adVar15.y;
                            if (dynamicDetailBeanCopy$default.getInRoom() || dynamicDetailBeanCopy$default.getRoomId() <= 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            CommonViewExtKt.visible(cardView3, z);
                            adVar16 = dynamicDetailActivity.c;
                            if (adVar16 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            DynamicView dynamicView3 = adVar16.e;
                            if (dynamicDetailBeanCopy$default.getInRoom() || dynamicDetailBeanCopy$default.getRoomId() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            dynamicView3.setupDynamicView(z2);
                            adVar17 = dynamicDetailActivity.c;
                            if (adVar17 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CommonViewExtKt.visible(adVar17.F, !dynamicDetailBeanCopy$default.isSupport());
                            adVar18 = dynamicDetailActivity.c;
                            if (adVar18 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar18.l.setOnClickListener(new View.OnClickListener() { // from class: w44
                                public final void onClick(View view) {
                                    DynamicRecentTopicBean shareTopic2;
                                    int i11 = DynamicDetailActivity.t;
                                    DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media10 == null || (shareTopic2 = media10.getShareTopic()) == null) {
                                        return;
                                    }
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_topic_page_card_1660);
                                    long id2 = shareTopic2.getId();
                                    String name = shareTopic2.getName();
                                    DynamicDetailActivity dynamicDetailActivity2 = dynamicDetailActivity;
                                    Intent intent = new Intent(dynamicDetailActivity2, DynamicTopicActivity.class);
                                    intent.putExtra("id", id2);
                                    intent.putExtra("topic", name);
                                    dynamicDetailActivity2.startActivity(intent);
                                }
                            });
                            adVar19 = dynamicDetailActivity.c;
                            if (adVar19 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar19.i.setOnClickListener(new View.OnClickListener() { // from class: x44
                                public final void onClick(View view) {
                                    DynamicClubBean shareClub2;
                                    int i11 = DynamicDetailActivity.t;
                                    DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media10 == null || (shareClub2 = media10.getShareClub()) == null) {
                                        return;
                                    }
                                    int i12 = DynamicClubDetailActivity.n;
                                    c42.F(dynamicDetailActivity, shareClub2.getClubId());
                                }
                            });
                            adVar110 = dynamicDetailActivity.c;
                            if (adVar110 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CommonViewExtKt.visible(adVar110.p, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                            adVar111 = dynamicDetailActivity.c;
                            if (adVar111 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            DynamicClubMiniTagView dynamicClubMiniTagView3 = adVar111.d;
                            dynamicClubMiniTagView3.getClass();
                            dynamicClubMiniTagView3.I(dynamicDetailBeanCopy$default.getClub());
                            if (dynamicDetailActivity.o) {
                                dynamicDetailActivity.o = false;
                                media = dynamicDetailBeanCopy$default.getMedia();
                                if (media != null) {
                                    thValueOf = Integer.valueOf(media.getSafeMediaType());
                                } else {
                                    thValueOf = th;
                                }
                                companion2 = DynamicDetailMediaBean.Companion;
                                int type_room3 = companion2.getTYPE_ROOM();
                                if (thValueOf == null && thValueOf.intValue() == type_room3) {
                                    dynamicShareRoomView.getClass();
                                    media6 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media6 != null) {
                                        shareRoom = media6.getShareRoom();
                                    } else {
                                        shareRoom = th;
                                    }
                                    dynamicShareRoomView.I(shareRoom);
                                } else {
                                    int type_topic3 = companion2.getTYPE_TOPIC();
                                    if (thValueOf == null && thValueOf.intValue() == type_topic3) {
                                        DynamicShareTopicView dynamicShareTopicView3 = adVar24.l;
                                        dynamicShareTopicView3.getClass();
                                        media5 = dynamicDetailBeanCopy$default.getMedia();
                                        if (media5 != null) {
                                            shareTopic = media5.getShareTopic();
                                        } else {
                                            shareTopic = th;
                                        }
                                        DynamicShareTopicView.I(dynamicShareTopicView3, shareTopic);
                                    } else {
                                        int type_club3 = companion2.getTYPE_CLUB();
                                        if (thValueOf == null && thValueOf.intValue() == type_club3) {
                                            DynamicShareClubView dynamicShareClubView3 = adVar24.i;
                                            dynamicShareClubView3.getClass();
                                            media4 = dynamicDetailBeanCopy$default.getMedia();
                                            if (media4 != null) {
                                                shareClub = media4.getShareClub();
                                            } else {
                                                shareClub = th;
                                            }
                                            dynamicShareClubView3.I(shareClub);
                                        } else {
                                            int type_family3 = companion2.getTYPE_FAMILY();
                                            if (thValueOf == null && thValueOf.intValue() == type_family3) {
                                                media3 = dynamicDetailBeanCopy$default.getMedia();
                                                if (media3 != null && (familyShareData = media3.getFamilyShareData()) != null) {
                                                    adVar24.j.I(familyShareData.getFamilyId(), familyShareData.getFamilyLogo(), familyShareData.getFamilyName(), familyShareData.getCountryIcon(), familyShareData.getPowerLevel());
                                                }
                                            } else {
                                                int type_video3 = companion2.getTYPE_VIDEO();
                                                if (thValueOf == null && thValueOf.intValue() == type_video3) {
                                                    adVar112 = dynamicDetailActivity.c;
                                                    if (adVar112 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    CommonViewExtKt.setVisible(adVar112.K);
                                                    adVar113 = dynamicDetailActivity.c;
                                                    if (adVar113 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    adVar113.K.setAutoStart(true);
                                                    media2 = dynamicDetailBeanCopy$default.getMedia();
                                                    if (media2 != null && (videoList = media2.getVideoList()) != null && (dynamicMediaBean2 = (DynamicMediaBean) CollectionsKt.N(0, videoList)) != null) {
                                                        if (dynamicMediaBean2.getWidth() > dynamicMediaBean2.getHeight()) {
                                                            adVar116 = dynamicDetailActivity.c;
                                                            if (adVar116 != null) {
                                                                Intrinsics.h((String) r8);
                                                                throw th;
                                                            }
                                                            layoutParams = adVar116.K.getLayoutParams();
                                                            layoutParams.width = -1;
                                                            adVar117 = dynamicDetailActivity.c;
                                                            if (adVar117 != null) {
                                                                Intrinsics.h((String) r8);
                                                                throw th;
                                                            }
                                                            adVar117.K.setLayoutParams(layoutParams);
                                                        }
                                                        adVar114 = dynamicDetailActivity.c;
                                                        if (adVar114 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        adVar114.K.g.f.setResizeMode(4);
                                                        if (dynamicDetailActivity.p == null) {
                                                            dynamicDetailActivity.p = new kl4(dynamicDetailActivity).a();
                                                        }
                                                        adVar115 = dynamicDetailActivity.c;
                                                        if (adVar115 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        VideoPlayerView videoPlayerView3 = adVar115.K;
                                                        videoPlayerView3.getClass();
                                                        am4 am4Var3 = dynamicDetailActivity.p;
                                                        am4Var3.getClass();
                                                        dynamicMediaBean2.getExtData();
                                                        videoPlayerView3.k(am4Var3, dynamicMediaBean2.getMediaUrl(), dynamicMediaBean2.getWidth(), dynamicMediaBean2.getHeight(), 0L);
                                                    }
                                                } else {
                                                    dynamicShareRoomView.getClass();
                                                    dynamicShareRoomView.I(th);
                                                }
                                            }
                                        }
                                    }
                                }
                                arrayList = new ArrayList(3);
                                arrayList.add(new TabInfo(0, dynamicDetailActivity.getString(R.string.dynamic_tab_like)));
                                arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_comment)));
                                arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_gift)));
                                arrayList2 = new ArrayList(3);
                                fragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f0");
                                if (fragmentE == null) {
                                    Bundle bundleH5 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0()))});
                                    Fragment dynamicLikeListFragment3 = new DynamicLikeListFragment();
                                    dynamicLikeListFragment3.setArguments(bundleH5);
                                    fragmentE = dynamicLikeListFragment3;
                                }
                                arrayList2.add(fragmentE);
                                dynamicCommentListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f1");
                                if (dynamicCommentListFragmentE == null) {
                                    Bundle bundleH6 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0())), new Pair("uid", Long.valueOf(dynamicDetailBeanCopy$default.getUid())), new Pair("showInput", Boolean.FALSE)});
                                    dynamicCommentListFragmentE = new DynamicCommentListFragment();
                                    dynamicCommentListFragmentE.setArguments(bundleH6);
                                }
                                arrayList2.add(dynamicCommentListFragmentE);
                                dynamicGiftListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f2");
                                if (dynamicGiftListFragmentE == null) {
                                    long jX2 = dynamicDetailActivity.X0();
                                    dynamicGiftListFragmentE = new DynamicGiftListFragment();
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("id", jX2);
                                    dynamicGiftListFragmentE.setArguments(bundle4);
                                }
                                arrayList2.add(dynamicGiftListFragmentE);
                                adVar118 = dynamicDetailActivity.c;
                                if (adVar118 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                MagicIndicator magicIndicator3 = adVar118.w;
                                r82 r82Var3 = new r82(dynamicDetailActivity);
                                o82 o82Var3 = new o82((List) arrayList);
                                o82Var3.l = dynamicDetailActivity;
                                o82Var3.d = R.color.color_999999;
                                o82Var3.f = R.color.color_FFFF5E54;
                                o82Var3.e = R.color.color_FFFF5E54;
                                o82Var3.k = Typeface.DEFAULT_BOLD;
                                r82Var3.setAdjustMode(false);
                                o82Var3.c = 12.0f;
                                o82Var3.g = 13.0f;
                                o82Var3.j = 14;
                                r82Var3.setAdapter(o82Var3);
                                magicIndicator3.setNavigator(r82Var3);
                                adVar119 = dynamicDetailActivity.c;
                                if (adVar119 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                ViewPager2 viewPager4 = adVar119.L;
                                viewPager4.setAdapter(new mv0(dynamicDetailActivity.getSupportFragmentManager(), arrayList2, dynamicDetailActivity.getLifecycle()));
                                viewPager4.setOffscreenPageLimit(arrayList2.size());
                                adVar20 = dynamicDetailActivity.c;
                                if (adVar20 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                iee.b(adVar20.w, adVar20.L);
                                adVar21 = dynamicDetailActivity.c;
                                if (adVar21 != null) {
                                    Intrinsics.h("binding");
                                    throw null;
                                }
                                adVar21.L.setCurrentItem(1, false);
                            }
                            return Unit.a;
                        }
                        CommonViewExtKt.setGone(dynamicImageGridView);
                        CommonViewExtKt.setGone(shapeableImageView);
                        th = null;
                        CommonViewExtKt.visible(appCompatImageView, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                        if (dynamicDetailBeanCopy$default.getFollow()) {
                            i6 = R.drawable.ic_message_title_attention;
                        } else {
                            i6 = R.drawable.ic_message_title__has_attention;
                        }
                        appCompatImageView.setImageResource(i6);
                        TextView textView4 = adVar24.J;
                        LinkedHashMap linkedHashMap4 = com.wooya.mobile.ui.dynamic.utils.a.a;
                        textView4.setText(com.wooya.mobile.ui.dynamic.utils.a.j(dynamicDetailBeanCopy$default.getCreateTime()));
                        location = dynamicDetailBeanCopy$default.getLocation();
                        if (location != null) {
                            CommonViewExtKt.setGone(drawableTextView);
                        } else {
                            CommonViewExtKt.setGone(drawableTextView);
                        }
                        adVar11 = dynamicDetailActivity.c;
                        if (adVar11 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        ImgExtKt.loadLevel(adVar11.n, dynamicDetailBeanCopy$default.getDynamicLevePic());
                        adVar12 = dynamicDetailActivity.c;
                        if (adVar12 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar12.C.setText(String.valueOf(dynamicDetailBeanCopy$default.getLikeCount()));
                        adVar13 = dynamicDetailActivity.c;
                        if (adVar13 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        AppCompatImageView appCompatImageView7 = adVar13.q;
                        if (dynamicDetailBeanCopy$default.getLikeEd()) {
                            i7 = R.mipmap.ic_dynamic_like2;
                        } else {
                            i7 = R.mipmap.ic_dynamic_like;
                        }
                        appCompatImageView7.setImageResource(i7);
                        adVar14 = dynamicDetailActivity.c;
                        if (adVar14 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar14.h.a(dynamicDetailBeanCopy$default.getTransPondDetail(), dynamicDetailActivity.n);
                        adVar15 = dynamicDetailActivity.c;
                        if (adVar15 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CardView cardView4 = adVar15.y;
                        if (dynamicDetailBeanCopy$default.getInRoom()) {
                            z = false;
                        } else {
                            z = false;
                        }
                        CommonViewExtKt.visible(cardView4, z);
                        adVar16 = dynamicDetailActivity.c;
                        if (adVar16 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        DynamicView dynamicView4 = adVar16.e;
                        if (dynamicDetailBeanCopy$default.getInRoom()) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        dynamicView4.setupDynamicView(z2);
                        adVar17 = dynamicDetailActivity.c;
                        if (adVar17 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CommonViewExtKt.visible(adVar17.F, !dynamicDetailBeanCopy$default.isSupport());
                        adVar18 = dynamicDetailActivity.c;
                        if (adVar18 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar18.l.setOnClickListener(new View.OnClickListener() { // from class: w44
                            public final void onClick(View view) {
                                DynamicRecentTopicBean shareTopic2;
                                int i11 = DynamicDetailActivity.t;
                                DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                if (media10 == null || (shareTopic2 = media10.getShareTopic()) == null) {
                                    return;
                                }
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_topic_page_card_1660);
                                long id2 = shareTopic2.getId();
                                String name = shareTopic2.getName();
                                DynamicDetailActivity dynamicDetailActivity2 = dynamicDetailActivity;
                                Intent intent = new Intent(dynamicDetailActivity2, DynamicTopicActivity.class);
                                intent.putExtra("id", id2);
                                intent.putExtra("topic", name);
                                dynamicDetailActivity2.startActivity(intent);
                            }
                        });
                        adVar19 = dynamicDetailActivity.c;
                        if (adVar19 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar19.i.setOnClickListener(new View.OnClickListener() { // from class: x44
                            public final void onClick(View view) {
                                DynamicClubBean shareClub2;
                                int i11 = DynamicDetailActivity.t;
                                DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                if (media10 == null || (shareClub2 = media10.getShareClub()) == null) {
                                    return;
                                }
                                int i12 = DynamicClubDetailActivity.n;
                                c42.F(dynamicDetailActivity, shareClub2.getClubId());
                            }
                        });
                        adVar110 = dynamicDetailActivity.c;
                        if (adVar110 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CommonViewExtKt.visible(adVar110.p, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                        adVar111 = dynamicDetailActivity.c;
                        if (adVar111 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        DynamicClubMiniTagView dynamicClubMiniTagView4 = adVar111.d;
                        dynamicClubMiniTagView4.getClass();
                        dynamicClubMiniTagView4.I(dynamicDetailBeanCopy$default.getClub());
                        if (dynamicDetailActivity.o) {
                            dynamicDetailActivity.o = false;
                            media = dynamicDetailBeanCopy$default.getMedia();
                            if (media != null) {
                                thValueOf = Integer.valueOf(media.getSafeMediaType());
                            } else {
                                thValueOf = th;
                            }
                            companion2 = DynamicDetailMediaBean.Companion;
                            int type_room4 = companion2.getTYPE_ROOM();
                            if (thValueOf == null) {
                                int type_topic4 = companion2.getTYPE_TOPIC();
                                if (thValueOf == null) {
                                    int type_club4 = companion2.getTYPE_CLUB();
                                    if (thValueOf == null) {
                                        int type_family4 = companion2.getTYPE_FAMILY();
                                        if (thValueOf == null) {
                                            int type_video4 = companion2.getTYPE_VIDEO();
                                            if (thValueOf == null) {
                                                dynamicShareRoomView.getClass();
                                                dynamicShareRoomView.I(th);
                                            } else {
                                                adVar112 = dynamicDetailActivity.c;
                                                if (adVar112 != null) {
                                                    Intrinsics.h((String) r8);
                                                    throw th;
                                                }
                                                CommonViewExtKt.setVisible(adVar112.K);
                                                adVar113 = dynamicDetailActivity.c;
                                                if (adVar113 != null) {
                                                    Intrinsics.h((String) r8);
                                                    throw th;
                                                }
                                                adVar113.K.setAutoStart(true);
                                                media2 = dynamicDetailBeanCopy$default.getMedia();
                                                if (media2 != null) {
                                                    if (dynamicMediaBean2.getWidth() > dynamicMediaBean2.getHeight()) {
                                                        adVar116 = dynamicDetailActivity.c;
                                                        if (adVar116 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        layoutParams = adVar116.K.getLayoutParams();
                                                        layoutParams.width = -1;
                                                        adVar117 = dynamicDetailActivity.c;
                                                        if (adVar117 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        adVar117.K.setLayoutParams(layoutParams);
                                                    }
                                                    adVar114 = dynamicDetailActivity.c;
                                                    if (adVar114 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    adVar114.K.g.f.setResizeMode(4);
                                                    if (dynamicDetailActivity.p == null) {
                                                        dynamicDetailActivity.p = new kl4(dynamicDetailActivity).a();
                                                    }
                                                    adVar115 = dynamicDetailActivity.c;
                                                    if (adVar115 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    VideoPlayerView videoPlayerView4 = adVar115.K;
                                                    videoPlayerView4.getClass();
                                                    am4 am4Var4 = dynamicDetailActivity.p;
                                                    am4Var4.getClass();
                                                    dynamicMediaBean2.getExtData();
                                                    videoPlayerView4.k(am4Var4, dynamicMediaBean2.getMediaUrl(), dynamicMediaBean2.getWidth(), dynamicMediaBean2.getHeight(), 0L);
                                                }
                                            }
                                        } else {
                                            media3 = dynamicDetailBeanCopy$default.getMedia();
                                            if (media3 != null) {
                                                adVar24.j.I(familyShareData.getFamilyId(), familyShareData.getFamilyLogo(), familyShareData.getFamilyName(), familyShareData.getCountryIcon(), familyShareData.getPowerLevel());
                                            }
                                        }
                                    } else {
                                        DynamicShareClubView dynamicShareClubView4 = adVar24.i;
                                        dynamicShareClubView4.getClass();
                                        media4 = dynamicDetailBeanCopy$default.getMedia();
                                        if (media4 != null) {
                                            shareClub = media4.getShareClub();
                                        } else {
                                            shareClub = th;
                                        }
                                        dynamicShareClubView4.I(shareClub);
                                    }
                                } else {
                                    DynamicShareTopicView dynamicShareTopicView4 = adVar24.l;
                                    dynamicShareTopicView4.getClass();
                                    media5 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media5 != null) {
                                        shareTopic = media5.getShareTopic();
                                    } else {
                                        shareTopic = th;
                                    }
                                    DynamicShareTopicView.I(dynamicShareTopicView4, shareTopic);
                                }
                            } else {
                                dynamicShareRoomView.getClass();
                                media6 = dynamicDetailBeanCopy$default.getMedia();
                                if (media6 != null) {
                                    shareRoom = media6.getShareRoom();
                                } else {
                                    shareRoom = th;
                                }
                                dynamicShareRoomView.I(shareRoom);
                            }
                            arrayList = new ArrayList(3);
                            arrayList.add(new TabInfo(0, dynamicDetailActivity.getString(R.string.dynamic_tab_like)));
                            arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_comment)));
                            arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_gift)));
                            arrayList2 = new ArrayList(3);
                            fragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f0");
                            if (fragmentE == null) {
                                Bundle bundleH7 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0()))});
                                Fragment dynamicLikeListFragment4 = new DynamicLikeListFragment();
                                dynamicLikeListFragment4.setArguments(bundleH7);
                                fragmentE = dynamicLikeListFragment4;
                            }
                            arrayList2.add(fragmentE);
                            dynamicCommentListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f1");
                            if (dynamicCommentListFragmentE == null) {
                                Bundle bundleH8 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0())), new Pair("uid", Long.valueOf(dynamicDetailBeanCopy$default.getUid())), new Pair("showInput", Boolean.FALSE)});
                                dynamicCommentListFragmentE = new DynamicCommentListFragment();
                                dynamicCommentListFragmentE.setArguments(bundleH8);
                            }
                            arrayList2.add(dynamicCommentListFragmentE);
                            dynamicGiftListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f2");
                            if (dynamicGiftListFragmentE == null) {
                                long jX3 = dynamicDetailActivity.X0();
                                dynamicGiftListFragmentE = new DynamicGiftListFragment();
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("id", jX3);
                                dynamicGiftListFragmentE.setArguments(bundle5);
                            }
                            arrayList2.add(dynamicGiftListFragmentE);
                            adVar118 = dynamicDetailActivity.c;
                            if (adVar118 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            MagicIndicator magicIndicator4 = adVar118.w;
                            r82 r82Var4 = new r82(dynamicDetailActivity);
                            o82 o82Var4 = new o82((List) arrayList);
                            o82Var4.l = dynamicDetailActivity;
                            o82Var4.d = R.color.color_999999;
                            o82Var4.f = R.color.color_FFFF5E54;
                            o82Var4.e = R.color.color_FFFF5E54;
                            o82Var4.k = Typeface.DEFAULT_BOLD;
                            r82Var4.setAdjustMode(false);
                            o82Var4.c = 12.0f;
                            o82Var4.g = 13.0f;
                            o82Var4.j = 14;
                            r82Var4.setAdapter(o82Var4);
                            magicIndicator4.setNavigator(r82Var4);
                            adVar119 = dynamicDetailActivity.c;
                            if (adVar119 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            ViewPager2 viewPager5 = adVar119.L;
                            viewPager5.setAdapter(new mv0(dynamicDetailActivity.getSupportFragmentManager(), arrayList2, dynamicDetailActivity.getLifecycle()));
                            viewPager5.setOffscreenPageLimit(arrayList2.size());
                            adVar20 = dynamicDetailActivity.c;
                            if (adVar20 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            iee.b(adVar20.w, adVar20.L);
                            adVar21 = dynamicDetailActivity.c;
                            if (adVar21 != null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            adVar21.L.setCurrentItem(1, false);
                        }
                        return Unit.a;
                    case 3:
                        DynamicGiftUserUpdate dynamicGiftUserUpdate = (DynamicGiftUserUpdate) obj;
                        int i11 = DynamicDetailActivity.t;
                        if (dynamicGiftUserUpdate == null || dynamicDetailActivity.X0() != dynamicGiftUserUpdate.getId()) {
                            return Unit.a;
                        }
                        DynamicGiftUserBean data = dynamicGiftUserUpdate.getData();
                        if (data == null) {
                            return Unit.a;
                        }
                        if (DemoCache.getDynamicGiftEffect(fo2.c(IAuthCore.class).getCurrentUid())) {
                            ad adVar25 = dynamicDetailActivity.c;
                            if (adVar25 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            DynamicBarrageView dynamicBarrageView = adVar25.g;
                            dynamicBarrageView.getClass();
                            dynamicBarrageView.a(data);
                        }
                        return Unit.a;
                    case 4:
                        long jLongValue = ((Long) obj).longValue();
                        int i12 = DynamicDetailActivity.t;
                        Intent intent = new Intent(dynamicDetailActivity, UserInfoActivity.class);
                        intent.putExtra("USER_ID", jLongValue);
                        dynamicDetailActivity.startActivity(intent);
                        return Unit.a;
                    default:
                        int i13 = DynamicDetailActivity.t;
                        ((View) obj).getClass();
                        DynamicDetailBean dynamicDetailBean8 = dynamicDetailActivity.f;
                        if (dynamicDetailBean8 != null && (club2 = dynamicDetailBean8.getClub()) != null && club2.getClubId() > 0) {
                            int i14 = DynamicClubDetailActivity.n;
                            c42.F(dynamicDetailActivity, club2.getClubId());
                        }
                        return Unit.a;
                }
            }
        }));
        companion.get().getDynamicUpdate().e(this, new u(i5, new Function1(this) { // from class: j44
            public final /* synthetic */ DynamicDetailActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:100:0x0297  */
            /* JADX WARN: Code duplicated, block: B:102:0x02a8  */
            /* JADX WARN: Code duplicated, block: B:104:0x02b0  */
            /* JADX WARN: Code duplicated, block: B:105:0x02b4  */
            /* JADX WARN: Code duplicated, block: B:108:0x02be  */
            /* JADX WARN: Code duplicated, block: B:110:0x02cd  */
            /* JADX WARN: Code duplicated, block: B:115:0x02df  */
            /* JADX WARN: Code duplicated, block: B:118:0x02e7  */
            /* JADX WARN: Code duplicated, block: B:123:0x02f9  */
            /* JADX WARN: Code duplicated, block: B:126:0x0301  */
            /* JADX WARN: Code duplicated, block: B:128:0x030f  */
            /* JADX WARN: Code duplicated, block: B:130:0x031d  */
            /* JADX WARN: Code duplicated, block: B:132:0x032b  */
            /* JADX WARN: Code duplicated, block: B:134:0x0343  */
            /* JADX WARN: Code duplicated, block: B:136:0x0353  */
            /* JADX WARN: Code duplicated, block: B:138:0x035b  */
            /* JADX WARN: Code duplicated, block: B:139:0x0364  */
            /* JADX WARN: Code duplicated, block: B:147:0x037d  */
            /* JADX WARN: Code duplicated, block: B:148:0x0382  */
            /* JADX WARN: Code duplicated, block: B:150:0x0388  */
            /* JADX WARN: Code duplicated, block: B:157:0x03a0  */
            /* JADX WARN: Code duplicated, block: B:158:0x03a5  */
            /* JADX WARN: Code duplicated, block: B:160:0x03ab  */
            /* JADX WARN: Code duplicated, block: B:167:0x03c3  */
            /* JADX WARN: Code duplicated, block: B:168:0x03c8  */
            /* JADX WARN: Code duplicated, block: B:170:0x03ce  */
            /* JADX WARN: Code duplicated, block: B:180:0x0404  */
            /* JADX WARN: Code duplicated, block: B:187:0x0416  */
            /* JADX WARN: Code duplicated, block: B:189:0x041f  */
            /* JADX WARN: Code duplicated, block: B:197:0x0442  */
            /* JADX WARN: Code duplicated, block: B:199:0x0446  */
            /* JADX WARN: Code duplicated, block: B:201:0x0453  */
            /* JADX WARN: Code duplicated, block: B:202:0x0459  */
            /* JADX WARN: Code duplicated, block: B:204:0x045d  */
            /* JADX WARN: Code duplicated, block: B:208:0x0465  */
            /* JADX WARN: Code duplicated, block: B:210:0x0473  */
            /* JADX WARN: Code duplicated, block: B:213:0x0482  */
            /* JADX WARN: Code duplicated, block: B:214:0x04a5  */
            /* JADX WARN: Code duplicated, block: B:216:0x04a9  */
            /* JADX WARN: Code duplicated, block: B:218:0x04ad  */
            /* JADX WARN: Code duplicated, block: B:220:0x04b1  */
            /* JADX WARN: Code duplicated, block: B:222:0x04b5  */
            /* JADX WARN: Code duplicated, block: B:225:0x0500  */
            /* JADX WARN: Code duplicated, block: B:228:0x052d  */
            /* JADX WARN: Code duplicated, block: B:231:0x0571  */
            /* JADX WARN: Code duplicated, block: B:234:0x058c  */
            /* JADX WARN: Code duplicated, block: B:236:0x05c3  */
            /* JADX WARN: Code duplicated, block: B:238:0x05e0  */
            /* JADX WARN: Code duplicated, block: B:240:0x05eb  */
            /* JADX WARN: Code duplicated, block: B:241:0x05f1  */
            /* JADX WARN: Code duplicated, block: B:243:0x05f6  */
            /* JADX WARN: Code duplicated, block: B:245:0x05fb  */
            /* JADX WARN: Code duplicated, block: B:247:0x0600  */
            /* JADX WARN: Code duplicated, block: B:251:0x0608  */
            /* JADX WARN: Code duplicated, block: B:253:0x060c  */
            /* JADX WARN: Code duplicated, block: B:255:0x0610  */
            /* JADX WARN: Code duplicated, block: B:257:0x0614  */
            /* JADX WARN: Code duplicated, block: B:259:0x0618  */
            /* JADX WARN: Code duplicated, block: B:261:0x061c  */
            /* JADX WARN: Code duplicated, block: B:263:0x0620  */
            /* JADX WARN: Code duplicated, block: B:265:0x0624  */
            /* JADX WARN: Code duplicated, block: B:267:0x0628  */
            /* JADX WARN: Code duplicated, block: B:269:0x062c  */
            /* JADX WARN: Code duplicated, block: B:271:0x0630  */
            /* JADX WARN: Code duplicated, block: B:87:0x0252  */
            /* JADX WARN: Code duplicated, block: B:88:0x0256  */
            /* JADX WARN: Code duplicated, block: B:95:0x0283  */
            /* JADX WARN: Code duplicated, block: B:98:0x028a  */
            public final Object invoke(Object obj) throws Throwable {
                DynamicDetailBean dynamicDetailBean;
                DynamicDetailBean dynamicDetailBean2;
                DynamicDetailBean dynamicDetailBean3;
                DynamicClubBean club;
                DynamicDetailBean dynamicDetailBean4;
                List picList;
                Throwable th;
                List picList2;
                List picList3;
                DynamicMediaBean dynamicMediaBean;
                int i6;
                String location;
                ad adVar11;
                ad adVar12;
                ad adVar13;
                int i7;
                ad adVar14;
                ad adVar15;
                boolean z;
                ad adVar16;
                boolean z2;
                ad adVar17;
                ad adVar18;
                ad adVar19;
                ad adVar110;
                ad adVar111;
                DynamicDetailMediaBean media;
                Throwable thValueOf;
                DynamicDetailMediaBean.Companion companion2;
                ad adVar112;
                ad adVar113;
                DynamicDetailMediaBean media2;
                List videoList;
                DynamicMediaBean dynamicMediaBean2;
                ad adVar114;
                ad adVar115;
                ad adVar116;
                ViewGroup.LayoutParams layoutParams;
                ad adVar117;
                DynamicDetailMediaBean media3;
                FamilyShareDataBean familyShareData;
                DynamicDetailMediaBean media4;
                Throwable shareClub;
                DynamicDetailMediaBean media5;
                Throwable shareTopic;
                ArrayList arrayList;
                ArrayList arrayList2;
                Fragment fragmentE;
                DynamicCommentListFragment dynamicCommentListFragmentE;
                DynamicGiftListFragment dynamicGiftListFragmentE;
                ad adVar118;
                ad adVar119;
                ad adVar20;
                ad adVar21;
                DynamicDetailMediaBean media6;
                Throwable shareRoom;
                DynamicClubBean club2;
                int i8 = i4;
                final DynamicDetailActivity dynamicDetailActivity = this.b;
                switch (i8) {
                    case 0:
                        ((Boolean) obj).getClass();
                        DynamicDetailBean dynamicDetailBean5 = dynamicDetailActivity.f;
                        if (dynamicDetailBean5 != null) {
                            ad adVar22 = dynamicDetailActivity.c;
                            if (adVar22 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            adVar22.K.h();
                            ug ugVar = dynamicDetailActivity.r;
                            long id = dynamicDetailBean5.getId();
                            ad adVar23 = dynamicDetailActivity.c;
                            if (adVar23 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            Intent intentPutExtra = new Intent(dynamicDetailActivity, DynamicVideoDetailActivity.class).putExtra("data", dynamicDetailBean5).putExtra("id", id).putExtra("seek", adVar23.K.getSeek()).putExtra("clubBean", dynamicDetailActivity.R0());
                            intentPutExtra.getClass();
                            ugVar.a(intentPutExtra);
                        }
                        return Boolean.TRUE;
                    case 1:
                        DynamicUserUpdate dynamicUserUpdate = (DynamicUserUpdate) obj;
                        int i9 = DynamicDetailActivity.t;
                        if (dynamicUserUpdate == null) {
                            return Unit.a;
                        }
                        int op = dynamicUserUpdate.getOp();
                        if (op == 1) {
                            DynamicDetailBean dynamicDetailBean6 = dynamicDetailActivity.f;
                            if (dynamicDetailBean6 != null && dynamicUserUpdate.getUid() == dynamicDetailBean6.getUid() && (dynamicDetailBean = dynamicDetailActivity.f) != null) {
                                dynamicDetailBean.setBanComment(dynamicUserUpdate.getB());
                            }
                        } else if (op == 2) {
                            DynamicDetailBean dynamicDetailBean7 = dynamicDetailActivity.f;
                            if (dynamicDetailBean7 != null && dynamicUserUpdate.getUid() == dynamicDetailBean7.getUid() && (dynamicDetailBean2 = dynamicDetailActivity.f) != null) {
                                dynamicDetailBean2.setBanPublish(dynamicUserUpdate.getB());
                            }
                        } else if (op == 3 && (dynamicDetailBean3 = dynamicDetailActivity.f) != null && (club = dynamicDetailBean3.getClub()) != null && dynamicUserUpdate.getClubId() == club.getClubId() && (dynamicDetailBean4 = dynamicDetailActivity.f) != null) {
                            dynamicDetailBean4.setClubBlackFlag(dynamicUserUpdate.getB() ? 1 : 0);
                        }
                        return Unit.a;
                    case 2:
                        DynamicDetailUpdate dynamicDetailUpdate = (DynamicDetailUpdate) obj;
                        int i10 = DynamicDetailActivity.t;
                        if (dynamicDetailUpdate == null) {
                            return Unit.a;
                        }
                        if (dynamicDetailUpdate.getData().getId() != dynamicDetailActivity.X0()) {
                            return Unit.a;
                        }
                        final DynamicDetailBean dynamicDetailBeanCopy$default = DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null);
                        dynamicDetailActivity.f = dynamicDetailBeanCopy$default;
                        dynamicDetailBeanCopy$default.getClass();
                        ad adVar24 = dynamicDetailActivity.c;
                        if (adVar24 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        DynamicShareRoomView dynamicShareRoomView = adVar24.k;
                        AppCompatImageView appCompatImageView = adVar24.a;
                        AppCompatImageView appCompatImageView2 = adVar24.o;
                        DrawableTextView drawableTextView = adVar24.G;
                        DynamicImageGridView dynamicImageGridView = adVar24.m;
                        ShapeableImageView shapeableImageView = adVar24.s;
                        adVar24.H.setText(dynamicDetailActivity.getString(R.string.dynamic_views, new Object[]{String.valueOf(dynamicDetailBeanCopy$default.getView())}));
                        adVar24.I.setText(dynamicDetailBeanCopy$default);
                        CommonViewExtKt.visible(adVar24.B, false);
                        adVar24.E.setText(dynamicDetailBeanCopy$default.getNick());
                        CommonViewExtKt.visible(adVar24.A, dynamicDetailBeanCopy$default.getUpdateTime() > 0);
                        CommonViewExtKt.visible(adVar24.D, (TextUtils.isEmpty(dynamicDetailBeanCopy$default.getLinkUrl()) || dynamicDetailBeanCopy$default.isBannerPic()) ? false : true);
                        appCompatImageView2.setImageResource(dynamicDetailBeanCopy$default.getGender() == 1 ? R.mipmap.ic_user_info_gender_male : R.mipmap.ic_user_info_gender_female);
                        CommonViewExtKt.visible(appCompatImageView2, dynamicDetailBeanCopy$default.getGender() != 0);
                        a.g(adVar24.t, dynamicDetailBeanCopy$default.getAvatar(), false, 0, 6);
                        AppCompatImageView appCompatImageView3 = adVar24.r;
                        if (TextUtils.isEmpty(dynamicDetailBeanCopy$default.getCountry())) {
                            CommonViewExtKt.setGone(appCompatImageView3);
                        } else {
                            CommonViewExtKt.setVisible(appCompatImageView3);
                            ImgExtKt.loadNationalFlag(appCompatImageView3, dynamicDetailBeanCopy$default.getCountry());
                        }
                        Unit unit = Unit.a;
                        DynamicBannerView dynamicBannerView = adVar24.f;
                        dynamicBannerView.getClass();
                        dynamicBannerView.I(dynamicDetailBeanCopy$default);
                        if (!dynamicDetailBeanCopy$default.isBannerPic()) {
                            DynamicDetailMediaBean media7 = dynamicDetailBeanCopy$default.getMedia();
                            if (media7 == null || (picList2 = media7.getPicList()) == null || picList2.size() != 1) {
                                DynamicDetailMediaBean media8 = dynamicDetailBeanCopy$default.getMedia();
                                if (media8 != null) {
                                    picList = media8.getPicList();
                                    th = null;
                                } else {
                                    picList = null;
                                    th = null;
                                }
                                dynamicImageGridView.e(dynamicDetailBeanCopy$default.getErbanNo(), picList);
                                CommonViewExtKt.setGone(shapeableImageView);
                            } else {
                                CommonViewExtKt.setGone(dynamicImageGridView);
                                CommonViewExtKt.setVisible(shapeableImageView);
                                DynamicDetailMediaBean media9 = dynamicDetailBeanCopy$default.getMedia();
                                if (media9 != null && (picList3 = media9.getPicList()) != null && (dynamicMediaBean = (DynamicMediaBean) CollectionsKt.N(0, picList3)) != null) {
                                    a.k(shapeableImageView, dynamicMediaBean.getMediaUrl(), dynamicMediaBean.getMediaType());
                                }
                            }
                            CommonViewExtKt.visible(appCompatImageView, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                            if (dynamicDetailBeanCopy$default.getFollow()) {
                                i6 = R.drawable.ic_message_title__has_attention;
                            } else {
                                i6 = R.drawable.ic_message_title_attention;
                            }
                            appCompatImageView.setImageResource(i6);
                            TextView textView4 = adVar24.J;
                            LinkedHashMap linkedHashMap4 = com.wooya.mobile.ui.dynamic.utils.a.a;
                            textView4.setText(com.wooya.mobile.ui.dynamic.utils.a.j(dynamicDetailBeanCopy$default.getCreateTime()));
                            location = dynamicDetailBeanCopy$default.getLocation();
                            if (location != null || location.length() == 0) {
                                CommonViewExtKt.setGone(drawableTextView);
                            } else {
                                drawableTextView.setText(dynamicDetailBeanCopy$default.getLocation());
                                CommonViewExtKt.setVisible(drawableTextView);
                            }
                            adVar11 = dynamicDetailActivity.c;
                            if (adVar11 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            ImgExtKt.loadLevel(adVar11.n, dynamicDetailBeanCopy$default.getDynamicLevePic());
                            adVar12 = dynamicDetailActivity.c;
                            if (adVar12 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar12.C.setText(String.valueOf(dynamicDetailBeanCopy$default.getLikeCount()));
                            adVar13 = dynamicDetailActivity.c;
                            if (adVar13 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            AppCompatImageView appCompatImageView7 = adVar13.q;
                            if (dynamicDetailBeanCopy$default.getLikeEd()) {
                                i7 = R.mipmap.ic_dynamic_like2;
                            } else {
                                i7 = R.mipmap.ic_dynamic_like;
                            }
                            appCompatImageView7.setImageResource(i7);
                            adVar14 = dynamicDetailActivity.c;
                            if (adVar14 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar14.h.a(dynamicDetailBeanCopy$default.getTransPondDetail(), dynamicDetailActivity.n);
                            adVar15 = dynamicDetailActivity.c;
                            if (adVar15 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CardView cardView4 = adVar15.y;
                            if (dynamicDetailBeanCopy$default.getInRoom() || dynamicDetailBeanCopy$default.getRoomId() <= 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            CommonViewExtKt.visible(cardView4, z);
                            adVar16 = dynamicDetailActivity.c;
                            if (adVar16 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            DynamicView dynamicView4 = adVar16.e;
                            if (dynamicDetailBeanCopy$default.getInRoom() || dynamicDetailBeanCopy$default.getRoomId() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            dynamicView4.setupDynamicView(z2);
                            adVar17 = dynamicDetailActivity.c;
                            if (adVar17 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CommonViewExtKt.visible(adVar17.F, !dynamicDetailBeanCopy$default.isSupport());
                            adVar18 = dynamicDetailActivity.c;
                            if (adVar18 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar18.l.setOnClickListener(new View.OnClickListener() { // from class: w44
                                public final void onClick(View view) {
                                    DynamicRecentTopicBean shareTopic2;
                                    int i11 = DynamicDetailActivity.t;
                                    DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media10 == null || (shareTopic2 = media10.getShareTopic()) == null) {
                                        return;
                                    }
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_topic_page_card_1660);
                                    long id2 = shareTopic2.getId();
                                    String name = shareTopic2.getName();
                                    DynamicDetailActivity dynamicDetailActivity2 = dynamicDetailActivity;
                                    Intent intent = new Intent(dynamicDetailActivity2, DynamicTopicActivity.class);
                                    intent.putExtra("id", id2);
                                    intent.putExtra("topic", name);
                                    dynamicDetailActivity2.startActivity(intent);
                                }
                            });
                            adVar19 = dynamicDetailActivity.c;
                            if (adVar19 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar19.i.setOnClickListener(new View.OnClickListener() { // from class: x44
                                public final void onClick(View view) {
                                    DynamicClubBean shareClub2;
                                    int i11 = DynamicDetailActivity.t;
                                    DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media10 == null || (shareClub2 = media10.getShareClub()) == null) {
                                        return;
                                    }
                                    int i12 = DynamicClubDetailActivity.n;
                                    c42.F(dynamicDetailActivity, shareClub2.getClubId());
                                }
                            });
                            adVar110 = dynamicDetailActivity.c;
                            if (adVar110 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CommonViewExtKt.visible(adVar110.p, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                            adVar111 = dynamicDetailActivity.c;
                            if (adVar111 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            DynamicClubMiniTagView dynamicClubMiniTagView4 = adVar111.d;
                            dynamicClubMiniTagView4.getClass();
                            dynamicClubMiniTagView4.I(dynamicDetailBeanCopy$default.getClub());
                            if (dynamicDetailActivity.o) {
                                dynamicDetailActivity.o = false;
                                media = dynamicDetailBeanCopy$default.getMedia();
                                if (media != null) {
                                    thValueOf = Integer.valueOf(media.getSafeMediaType());
                                } else {
                                    thValueOf = th;
                                }
                                companion2 = DynamicDetailMediaBean.Companion;
                                int type_room4 = companion2.getTYPE_ROOM();
                                if (thValueOf == null && thValueOf.intValue() == type_room4) {
                                    dynamicShareRoomView.getClass();
                                    media6 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media6 != null) {
                                        shareRoom = media6.getShareRoom();
                                    } else {
                                        shareRoom = th;
                                    }
                                    dynamicShareRoomView.I(shareRoom);
                                } else {
                                    int type_topic4 = companion2.getTYPE_TOPIC();
                                    if (thValueOf == null && thValueOf.intValue() == type_topic4) {
                                        DynamicShareTopicView dynamicShareTopicView4 = adVar24.l;
                                        dynamicShareTopicView4.getClass();
                                        media5 = dynamicDetailBeanCopy$default.getMedia();
                                        if (media5 != null) {
                                            shareTopic = media5.getShareTopic();
                                        } else {
                                            shareTopic = th;
                                        }
                                        DynamicShareTopicView.I(dynamicShareTopicView4, shareTopic);
                                    } else {
                                        int type_club4 = companion2.getTYPE_CLUB();
                                        if (thValueOf == null && thValueOf.intValue() == type_club4) {
                                            DynamicShareClubView dynamicShareClubView4 = adVar24.i;
                                            dynamicShareClubView4.getClass();
                                            media4 = dynamicDetailBeanCopy$default.getMedia();
                                            if (media4 != null) {
                                                shareClub = media4.getShareClub();
                                            } else {
                                                shareClub = th;
                                            }
                                            dynamicShareClubView4.I(shareClub);
                                        } else {
                                            int type_family4 = companion2.getTYPE_FAMILY();
                                            if (thValueOf == null && thValueOf.intValue() == type_family4) {
                                                media3 = dynamicDetailBeanCopy$default.getMedia();
                                                if (media3 != null && (familyShareData = media3.getFamilyShareData()) != null) {
                                                    adVar24.j.I(familyShareData.getFamilyId(), familyShareData.getFamilyLogo(), familyShareData.getFamilyName(), familyShareData.getCountryIcon(), familyShareData.getPowerLevel());
                                                }
                                            } else {
                                                int type_video4 = companion2.getTYPE_VIDEO();
                                                if (thValueOf == null && thValueOf.intValue() == type_video4) {
                                                    adVar112 = dynamicDetailActivity.c;
                                                    if (adVar112 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    CommonViewExtKt.setVisible(adVar112.K);
                                                    adVar113 = dynamicDetailActivity.c;
                                                    if (adVar113 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    adVar113.K.setAutoStart(true);
                                                    media2 = dynamicDetailBeanCopy$default.getMedia();
                                                    if (media2 != null && (videoList = media2.getVideoList()) != null && (dynamicMediaBean2 = (DynamicMediaBean) CollectionsKt.N(0, videoList)) != null) {
                                                        if (dynamicMediaBean2.getWidth() > dynamicMediaBean2.getHeight()) {
                                                            adVar116 = dynamicDetailActivity.c;
                                                            if (adVar116 != null) {
                                                                Intrinsics.h((String) r8);
                                                                throw th;
                                                            }
                                                            layoutParams = adVar116.K.getLayoutParams();
                                                            layoutParams.width = -1;
                                                            adVar117 = dynamicDetailActivity.c;
                                                            if (adVar117 != null) {
                                                                Intrinsics.h((String) r8);
                                                                throw th;
                                                            }
                                                            adVar117.K.setLayoutParams(layoutParams);
                                                        }
                                                        adVar114 = dynamicDetailActivity.c;
                                                        if (adVar114 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        adVar114.K.g.f.setResizeMode(4);
                                                        if (dynamicDetailActivity.p == null) {
                                                            dynamicDetailActivity.p = new kl4(dynamicDetailActivity).a();
                                                        }
                                                        adVar115 = dynamicDetailActivity.c;
                                                        if (adVar115 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        VideoPlayerView videoPlayerView4 = adVar115.K;
                                                        videoPlayerView4.getClass();
                                                        am4 am4Var4 = dynamicDetailActivity.p;
                                                        am4Var4.getClass();
                                                        dynamicMediaBean2.getExtData();
                                                        videoPlayerView4.k(am4Var4, dynamicMediaBean2.getMediaUrl(), dynamicMediaBean2.getWidth(), dynamicMediaBean2.getHeight(), 0L);
                                                    }
                                                } else {
                                                    dynamicShareRoomView.getClass();
                                                    dynamicShareRoomView.I(th);
                                                }
                                            }
                                        }
                                    }
                                }
                                arrayList = new ArrayList(3);
                                arrayList.add(new TabInfo(0, dynamicDetailActivity.getString(R.string.dynamic_tab_like)));
                                arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_comment)));
                                arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_gift)));
                                arrayList2 = new ArrayList(3);
                                fragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f0");
                                if (fragmentE == null) {
                                    Bundle bundleH7 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0()))});
                                    Fragment dynamicLikeListFragment4 = new DynamicLikeListFragment();
                                    dynamicLikeListFragment4.setArguments(bundleH7);
                                    fragmentE = dynamicLikeListFragment4;
                                }
                                arrayList2.add(fragmentE);
                                dynamicCommentListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f1");
                                if (dynamicCommentListFragmentE == null) {
                                    Bundle bundleH8 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0())), new Pair("uid", Long.valueOf(dynamicDetailBeanCopy$default.getUid())), new Pair("showInput", Boolean.FALSE)});
                                    dynamicCommentListFragmentE = new DynamicCommentListFragment();
                                    dynamicCommentListFragmentE.setArguments(bundleH8);
                                }
                                arrayList2.add(dynamicCommentListFragmentE);
                                dynamicGiftListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f2");
                                if (dynamicGiftListFragmentE == null) {
                                    long jX3 = dynamicDetailActivity.X0();
                                    dynamicGiftListFragmentE = new DynamicGiftListFragment();
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("id", jX3);
                                    dynamicGiftListFragmentE.setArguments(bundle5);
                                }
                                arrayList2.add(dynamicGiftListFragmentE);
                                adVar118 = dynamicDetailActivity.c;
                                if (adVar118 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                MagicIndicator magicIndicator4 = adVar118.w;
                                r82 r82Var4 = new r82(dynamicDetailActivity);
                                o82 o82Var4 = new o82((List) arrayList);
                                o82Var4.l = dynamicDetailActivity;
                                o82Var4.d = R.color.color_999999;
                                o82Var4.f = R.color.color_FFFF5E54;
                                o82Var4.e = R.color.color_FFFF5E54;
                                o82Var4.k = Typeface.DEFAULT_BOLD;
                                r82Var4.setAdjustMode(false);
                                o82Var4.c = 12.0f;
                                o82Var4.g = 13.0f;
                                o82Var4.j = 14;
                                r82Var4.setAdapter(o82Var4);
                                magicIndicator4.setNavigator(r82Var4);
                                adVar119 = dynamicDetailActivity.c;
                                if (adVar119 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                ViewPager2 viewPager5 = adVar119.L;
                                viewPager5.setAdapter(new mv0(dynamicDetailActivity.getSupportFragmentManager(), arrayList2, dynamicDetailActivity.getLifecycle()));
                                viewPager5.setOffscreenPageLimit(arrayList2.size());
                                adVar20 = dynamicDetailActivity.c;
                                if (adVar20 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                iee.b(adVar20.w, adVar20.L);
                                adVar21 = dynamicDetailActivity.c;
                                if (adVar21 != null) {
                                    Intrinsics.h("binding");
                                    throw null;
                                }
                                adVar21.L.setCurrentItem(1, false);
                            }
                            return Unit.a;
                        }
                        CommonViewExtKt.setGone(dynamicImageGridView);
                        CommonViewExtKt.setGone(shapeableImageView);
                        th = null;
                        CommonViewExtKt.visible(appCompatImageView, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                        if (dynamicDetailBeanCopy$default.getFollow()) {
                            i6 = R.drawable.ic_message_title_attention;
                        } else {
                            i6 = R.drawable.ic_message_title__has_attention;
                        }
                        appCompatImageView.setImageResource(i6);
                        TextView textView5 = adVar24.J;
                        LinkedHashMap linkedHashMap5 = com.wooya.mobile.ui.dynamic.utils.a.a;
                        textView5.setText(com.wooya.mobile.ui.dynamic.utils.a.j(dynamicDetailBeanCopy$default.getCreateTime()));
                        location = dynamicDetailBeanCopy$default.getLocation();
                        if (location != null) {
                            CommonViewExtKt.setGone(drawableTextView);
                        } else {
                            CommonViewExtKt.setGone(drawableTextView);
                        }
                        adVar11 = dynamicDetailActivity.c;
                        if (adVar11 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        ImgExtKt.loadLevel(adVar11.n, dynamicDetailBeanCopy$default.getDynamicLevePic());
                        adVar12 = dynamicDetailActivity.c;
                        if (adVar12 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar12.C.setText(String.valueOf(dynamicDetailBeanCopy$default.getLikeCount()));
                        adVar13 = dynamicDetailActivity.c;
                        if (adVar13 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        AppCompatImageView appCompatImageView8 = adVar13.q;
                        if (dynamicDetailBeanCopy$default.getLikeEd()) {
                            i7 = R.mipmap.ic_dynamic_like2;
                        } else {
                            i7 = R.mipmap.ic_dynamic_like;
                        }
                        appCompatImageView8.setImageResource(i7);
                        adVar14 = dynamicDetailActivity.c;
                        if (adVar14 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar14.h.a(dynamicDetailBeanCopy$default.getTransPondDetail(), dynamicDetailActivity.n);
                        adVar15 = dynamicDetailActivity.c;
                        if (adVar15 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CardView cardView5 = adVar15.y;
                        if (dynamicDetailBeanCopy$default.getInRoom()) {
                            z = false;
                        } else {
                            z = false;
                        }
                        CommonViewExtKt.visible(cardView5, z);
                        adVar16 = dynamicDetailActivity.c;
                        if (adVar16 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        DynamicView dynamicView5 = adVar16.e;
                        if (dynamicDetailBeanCopy$default.getInRoom()) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        dynamicView5.setupDynamicView(z2);
                        adVar17 = dynamicDetailActivity.c;
                        if (adVar17 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CommonViewExtKt.visible(adVar17.F, !dynamicDetailBeanCopy$default.isSupport());
                        adVar18 = dynamicDetailActivity.c;
                        if (adVar18 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar18.l.setOnClickListener(new View.OnClickListener() { // from class: w44
                            public final void onClick(View view) {
                                DynamicRecentTopicBean shareTopic2;
                                int i11 = DynamicDetailActivity.t;
                                DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                if (media10 == null || (shareTopic2 = media10.getShareTopic()) == null) {
                                    return;
                                }
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_topic_page_card_1660);
                                long id2 = shareTopic2.getId();
                                String name = shareTopic2.getName();
                                DynamicDetailActivity dynamicDetailActivity2 = dynamicDetailActivity;
                                Intent intent = new Intent(dynamicDetailActivity2, DynamicTopicActivity.class);
                                intent.putExtra("id", id2);
                                intent.putExtra("topic", name);
                                dynamicDetailActivity2.startActivity(intent);
                            }
                        });
                        adVar19 = dynamicDetailActivity.c;
                        if (adVar19 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar19.i.setOnClickListener(new View.OnClickListener() { // from class: x44
                            public final void onClick(View view) {
                                DynamicClubBean shareClub2;
                                int i11 = DynamicDetailActivity.t;
                                DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                if (media10 == null || (shareClub2 = media10.getShareClub()) == null) {
                                    return;
                                }
                                int i12 = DynamicClubDetailActivity.n;
                                c42.F(dynamicDetailActivity, shareClub2.getClubId());
                            }
                        });
                        adVar110 = dynamicDetailActivity.c;
                        if (adVar110 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CommonViewExtKt.visible(adVar110.p, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                        adVar111 = dynamicDetailActivity.c;
                        if (adVar111 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        DynamicClubMiniTagView dynamicClubMiniTagView5 = adVar111.d;
                        dynamicClubMiniTagView5.getClass();
                        dynamicClubMiniTagView5.I(dynamicDetailBeanCopy$default.getClub());
                        if (dynamicDetailActivity.o) {
                            dynamicDetailActivity.o = false;
                            media = dynamicDetailBeanCopy$default.getMedia();
                            if (media != null) {
                                thValueOf = Integer.valueOf(media.getSafeMediaType());
                            } else {
                                thValueOf = th;
                            }
                            companion2 = DynamicDetailMediaBean.Companion;
                            int type_room5 = companion2.getTYPE_ROOM();
                            if (thValueOf == null) {
                                int type_topic5 = companion2.getTYPE_TOPIC();
                                if (thValueOf == null) {
                                    int type_club5 = companion2.getTYPE_CLUB();
                                    if (thValueOf == null) {
                                        int type_family5 = companion2.getTYPE_FAMILY();
                                        if (thValueOf == null) {
                                            int type_video5 = companion2.getTYPE_VIDEO();
                                            if (thValueOf == null) {
                                                dynamicShareRoomView.getClass();
                                                dynamicShareRoomView.I(th);
                                            } else {
                                                adVar112 = dynamicDetailActivity.c;
                                                if (adVar112 != null) {
                                                    Intrinsics.h((String) r8);
                                                    throw th;
                                                }
                                                CommonViewExtKt.setVisible(adVar112.K);
                                                adVar113 = dynamicDetailActivity.c;
                                                if (adVar113 != null) {
                                                    Intrinsics.h((String) r8);
                                                    throw th;
                                                }
                                                adVar113.K.setAutoStart(true);
                                                media2 = dynamicDetailBeanCopy$default.getMedia();
                                                if (media2 != null) {
                                                    if (dynamicMediaBean2.getWidth() > dynamicMediaBean2.getHeight()) {
                                                        adVar116 = dynamicDetailActivity.c;
                                                        if (adVar116 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        layoutParams = adVar116.K.getLayoutParams();
                                                        layoutParams.width = -1;
                                                        adVar117 = dynamicDetailActivity.c;
                                                        if (adVar117 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        adVar117.K.setLayoutParams(layoutParams);
                                                    }
                                                    adVar114 = dynamicDetailActivity.c;
                                                    if (adVar114 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    adVar114.K.g.f.setResizeMode(4);
                                                    if (dynamicDetailActivity.p == null) {
                                                        dynamicDetailActivity.p = new kl4(dynamicDetailActivity).a();
                                                    }
                                                    adVar115 = dynamicDetailActivity.c;
                                                    if (adVar115 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    VideoPlayerView videoPlayerView5 = adVar115.K;
                                                    videoPlayerView5.getClass();
                                                    am4 am4Var5 = dynamicDetailActivity.p;
                                                    am4Var5.getClass();
                                                    dynamicMediaBean2.getExtData();
                                                    videoPlayerView5.k(am4Var5, dynamicMediaBean2.getMediaUrl(), dynamicMediaBean2.getWidth(), dynamicMediaBean2.getHeight(), 0L);
                                                }
                                            }
                                        } else {
                                            media3 = dynamicDetailBeanCopy$default.getMedia();
                                            if (media3 != null) {
                                                adVar24.j.I(familyShareData.getFamilyId(), familyShareData.getFamilyLogo(), familyShareData.getFamilyName(), familyShareData.getCountryIcon(), familyShareData.getPowerLevel());
                                            }
                                        }
                                    } else {
                                        DynamicShareClubView dynamicShareClubView5 = adVar24.i;
                                        dynamicShareClubView5.getClass();
                                        media4 = dynamicDetailBeanCopy$default.getMedia();
                                        if (media4 != null) {
                                            shareClub = media4.getShareClub();
                                        } else {
                                            shareClub = th;
                                        }
                                        dynamicShareClubView5.I(shareClub);
                                    }
                                } else {
                                    DynamicShareTopicView dynamicShareTopicView5 = adVar24.l;
                                    dynamicShareTopicView5.getClass();
                                    media5 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media5 != null) {
                                        shareTopic = media5.getShareTopic();
                                    } else {
                                        shareTopic = th;
                                    }
                                    DynamicShareTopicView.I(dynamicShareTopicView5, shareTopic);
                                }
                            } else {
                                dynamicShareRoomView.getClass();
                                media6 = dynamicDetailBeanCopy$default.getMedia();
                                if (media6 != null) {
                                    shareRoom = media6.getShareRoom();
                                } else {
                                    shareRoom = th;
                                }
                                dynamicShareRoomView.I(shareRoom);
                            }
                            arrayList = new ArrayList(3);
                            arrayList.add(new TabInfo(0, dynamicDetailActivity.getString(R.string.dynamic_tab_like)));
                            arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_comment)));
                            arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_gift)));
                            arrayList2 = new ArrayList(3);
                            fragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f0");
                            if (fragmentE == null) {
                                Bundle bundleH9 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0()))});
                                Fragment dynamicLikeListFragment5 = new DynamicLikeListFragment();
                                dynamicLikeListFragment5.setArguments(bundleH9);
                                fragmentE = dynamicLikeListFragment5;
                            }
                            arrayList2.add(fragmentE);
                            dynamicCommentListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f1");
                            if (dynamicCommentListFragmentE == null) {
                                Bundle bundleH10 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0())), new Pair("uid", Long.valueOf(dynamicDetailBeanCopy$default.getUid())), new Pair("showInput", Boolean.FALSE)});
                                dynamicCommentListFragmentE = new DynamicCommentListFragment();
                                dynamicCommentListFragmentE.setArguments(bundleH10);
                            }
                            arrayList2.add(dynamicCommentListFragmentE);
                            dynamicGiftListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f2");
                            if (dynamicGiftListFragmentE == null) {
                                long jX4 = dynamicDetailActivity.X0();
                                dynamicGiftListFragmentE = new DynamicGiftListFragment();
                                Bundle bundle6 = new Bundle();
                                bundle6.putLong("id", jX4);
                                dynamicGiftListFragmentE.setArguments(bundle6);
                            }
                            arrayList2.add(dynamicGiftListFragmentE);
                            adVar118 = dynamicDetailActivity.c;
                            if (adVar118 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            MagicIndicator magicIndicator5 = adVar118.w;
                            r82 r82Var5 = new r82(dynamicDetailActivity);
                            o82 o82Var5 = new o82((List) arrayList);
                            o82Var5.l = dynamicDetailActivity;
                            o82Var5.d = R.color.color_999999;
                            o82Var5.f = R.color.color_FFFF5E54;
                            o82Var5.e = R.color.color_FFFF5E54;
                            o82Var5.k = Typeface.DEFAULT_BOLD;
                            r82Var5.setAdjustMode(false);
                            o82Var5.c = 12.0f;
                            o82Var5.g = 13.0f;
                            o82Var5.j = 14;
                            r82Var5.setAdapter(o82Var5);
                            magicIndicator5.setNavigator(r82Var5);
                            adVar119 = dynamicDetailActivity.c;
                            if (adVar119 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            ViewPager2 viewPager6 = adVar119.L;
                            viewPager6.setAdapter(new mv0(dynamicDetailActivity.getSupportFragmentManager(), arrayList2, dynamicDetailActivity.getLifecycle()));
                            viewPager6.setOffscreenPageLimit(arrayList2.size());
                            adVar20 = dynamicDetailActivity.c;
                            if (adVar20 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            iee.b(adVar20.w, adVar20.L);
                            adVar21 = dynamicDetailActivity.c;
                            if (adVar21 != null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            adVar21.L.setCurrentItem(1, false);
                        }
                        return Unit.a;
                    case 3:
                        DynamicGiftUserUpdate dynamicGiftUserUpdate = (DynamicGiftUserUpdate) obj;
                        int i11 = DynamicDetailActivity.t;
                        if (dynamicGiftUserUpdate == null || dynamicDetailActivity.X0() != dynamicGiftUserUpdate.getId()) {
                            return Unit.a;
                        }
                        DynamicGiftUserBean data = dynamicGiftUserUpdate.getData();
                        if (data == null) {
                            return Unit.a;
                        }
                        if (DemoCache.getDynamicGiftEffect(fo2.c(IAuthCore.class).getCurrentUid())) {
                            ad adVar25 = dynamicDetailActivity.c;
                            if (adVar25 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            DynamicBarrageView dynamicBarrageView = adVar25.g;
                            dynamicBarrageView.getClass();
                            dynamicBarrageView.a(data);
                        }
                        return Unit.a;
                    case 4:
                        long jLongValue = ((Long) obj).longValue();
                        int i12 = DynamicDetailActivity.t;
                        Intent intent = new Intent(dynamicDetailActivity, UserInfoActivity.class);
                        intent.putExtra("USER_ID", jLongValue);
                        dynamicDetailActivity.startActivity(intent);
                        return Unit.a;
                    default:
                        int i13 = DynamicDetailActivity.t;
                        ((View) obj).getClass();
                        DynamicDetailBean dynamicDetailBean8 = dynamicDetailActivity.f;
                        if (dynamicDetailBean8 != null && (club2 = dynamicDetailBean8.getClub()) != null && club2.getClubId() > 0) {
                            int i14 = DynamicClubDetailActivity.n;
                            c42.F(dynamicDetailActivity, club2.getClubId());
                        }
                        return Unit.a;
                }
            }
        }));
        final int i6 = 3;
        companion.get().getDynamicGiftUpdate().e(this, new u(i5, new Function1(this) { // from class: j44
            public final /* synthetic */ DynamicDetailActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:100:0x0297  */
            /* JADX WARN: Code duplicated, block: B:102:0x02a8  */
            /* JADX WARN: Code duplicated, block: B:104:0x02b0  */
            /* JADX WARN: Code duplicated, block: B:105:0x02b4  */
            /* JADX WARN: Code duplicated, block: B:108:0x02be  */
            /* JADX WARN: Code duplicated, block: B:110:0x02cd  */
            /* JADX WARN: Code duplicated, block: B:115:0x02df  */
            /* JADX WARN: Code duplicated, block: B:118:0x02e7  */
            /* JADX WARN: Code duplicated, block: B:123:0x02f9  */
            /* JADX WARN: Code duplicated, block: B:126:0x0301  */
            /* JADX WARN: Code duplicated, block: B:128:0x030f  */
            /* JADX WARN: Code duplicated, block: B:130:0x031d  */
            /* JADX WARN: Code duplicated, block: B:132:0x032b  */
            /* JADX WARN: Code duplicated, block: B:134:0x0343  */
            /* JADX WARN: Code duplicated, block: B:136:0x0353  */
            /* JADX WARN: Code duplicated, block: B:138:0x035b  */
            /* JADX WARN: Code duplicated, block: B:139:0x0364  */
            /* JADX WARN: Code duplicated, block: B:147:0x037d  */
            /* JADX WARN: Code duplicated, block: B:148:0x0382  */
            /* JADX WARN: Code duplicated, block: B:150:0x0388  */
            /* JADX WARN: Code duplicated, block: B:157:0x03a0  */
            /* JADX WARN: Code duplicated, block: B:158:0x03a5  */
            /* JADX WARN: Code duplicated, block: B:160:0x03ab  */
            /* JADX WARN: Code duplicated, block: B:167:0x03c3  */
            /* JADX WARN: Code duplicated, block: B:168:0x03c8  */
            /* JADX WARN: Code duplicated, block: B:170:0x03ce  */
            /* JADX WARN: Code duplicated, block: B:180:0x0404  */
            /* JADX WARN: Code duplicated, block: B:187:0x0416  */
            /* JADX WARN: Code duplicated, block: B:189:0x041f  */
            /* JADX WARN: Code duplicated, block: B:197:0x0442  */
            /* JADX WARN: Code duplicated, block: B:199:0x0446  */
            /* JADX WARN: Code duplicated, block: B:201:0x0453  */
            /* JADX WARN: Code duplicated, block: B:202:0x0459  */
            /* JADX WARN: Code duplicated, block: B:204:0x045d  */
            /* JADX WARN: Code duplicated, block: B:208:0x0465  */
            /* JADX WARN: Code duplicated, block: B:210:0x0473  */
            /* JADX WARN: Code duplicated, block: B:213:0x0482  */
            /* JADX WARN: Code duplicated, block: B:214:0x04a5  */
            /* JADX WARN: Code duplicated, block: B:216:0x04a9  */
            /* JADX WARN: Code duplicated, block: B:218:0x04ad  */
            /* JADX WARN: Code duplicated, block: B:220:0x04b1  */
            /* JADX WARN: Code duplicated, block: B:222:0x04b5  */
            /* JADX WARN: Code duplicated, block: B:225:0x0500  */
            /* JADX WARN: Code duplicated, block: B:228:0x052d  */
            /* JADX WARN: Code duplicated, block: B:231:0x0571  */
            /* JADX WARN: Code duplicated, block: B:234:0x058c  */
            /* JADX WARN: Code duplicated, block: B:236:0x05c3  */
            /* JADX WARN: Code duplicated, block: B:238:0x05e0  */
            /* JADX WARN: Code duplicated, block: B:240:0x05eb  */
            /* JADX WARN: Code duplicated, block: B:241:0x05f1  */
            /* JADX WARN: Code duplicated, block: B:243:0x05f6  */
            /* JADX WARN: Code duplicated, block: B:245:0x05fb  */
            /* JADX WARN: Code duplicated, block: B:247:0x0600  */
            /* JADX WARN: Code duplicated, block: B:251:0x0608  */
            /* JADX WARN: Code duplicated, block: B:253:0x060c  */
            /* JADX WARN: Code duplicated, block: B:255:0x0610  */
            /* JADX WARN: Code duplicated, block: B:257:0x0614  */
            /* JADX WARN: Code duplicated, block: B:259:0x0618  */
            /* JADX WARN: Code duplicated, block: B:261:0x061c  */
            /* JADX WARN: Code duplicated, block: B:263:0x0620  */
            /* JADX WARN: Code duplicated, block: B:265:0x0624  */
            /* JADX WARN: Code duplicated, block: B:267:0x0628  */
            /* JADX WARN: Code duplicated, block: B:269:0x062c  */
            /* JADX WARN: Code duplicated, block: B:271:0x0630  */
            /* JADX WARN: Code duplicated, block: B:87:0x0252  */
            /* JADX WARN: Code duplicated, block: B:88:0x0256  */
            /* JADX WARN: Code duplicated, block: B:95:0x0283  */
            /* JADX WARN: Code duplicated, block: B:98:0x028a  */
            public final Object invoke(Object obj) throws Throwable {
                DynamicDetailBean dynamicDetailBean;
                DynamicDetailBean dynamicDetailBean2;
                DynamicDetailBean dynamicDetailBean3;
                DynamicClubBean club;
                DynamicDetailBean dynamicDetailBean4;
                List picList;
                Throwable th;
                List picList2;
                List picList3;
                DynamicMediaBean dynamicMediaBean;
                int i7;
                String location;
                ad adVar11;
                ad adVar12;
                ad adVar13;
                int i8;
                ad adVar14;
                ad adVar15;
                boolean z;
                ad adVar16;
                boolean z2;
                ad adVar17;
                ad adVar18;
                ad adVar19;
                ad adVar110;
                ad adVar111;
                DynamicDetailMediaBean media;
                Throwable thValueOf;
                DynamicDetailMediaBean.Companion companion2;
                ad adVar112;
                ad adVar113;
                DynamicDetailMediaBean media2;
                List videoList;
                DynamicMediaBean dynamicMediaBean2;
                ad adVar114;
                ad adVar115;
                ad adVar116;
                ViewGroup.LayoutParams layoutParams;
                ad adVar117;
                DynamicDetailMediaBean media3;
                FamilyShareDataBean familyShareData;
                DynamicDetailMediaBean media4;
                Throwable shareClub;
                DynamicDetailMediaBean media5;
                Throwable shareTopic;
                ArrayList arrayList;
                ArrayList arrayList2;
                Fragment fragmentE;
                DynamicCommentListFragment dynamicCommentListFragmentE;
                DynamicGiftListFragment dynamicGiftListFragmentE;
                ad adVar118;
                ad adVar119;
                ad adVar20;
                ad adVar21;
                DynamicDetailMediaBean media6;
                Throwable shareRoom;
                DynamicClubBean club2;
                int i9 = i6;
                final DynamicDetailActivity dynamicDetailActivity = this.b;
                switch (i9) {
                    case 0:
                        ((Boolean) obj).getClass();
                        DynamicDetailBean dynamicDetailBean5 = dynamicDetailActivity.f;
                        if (dynamicDetailBean5 != null) {
                            ad adVar22 = dynamicDetailActivity.c;
                            if (adVar22 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            adVar22.K.h();
                            ug ugVar = dynamicDetailActivity.r;
                            long id = dynamicDetailBean5.getId();
                            ad adVar23 = dynamicDetailActivity.c;
                            if (adVar23 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            Intent intentPutExtra = new Intent(dynamicDetailActivity, DynamicVideoDetailActivity.class).putExtra("data", dynamicDetailBean5).putExtra("id", id).putExtra("seek", adVar23.K.getSeek()).putExtra("clubBean", dynamicDetailActivity.R0());
                            intentPutExtra.getClass();
                            ugVar.a(intentPutExtra);
                        }
                        return Boolean.TRUE;
                    case 1:
                        DynamicUserUpdate dynamicUserUpdate = (DynamicUserUpdate) obj;
                        int i10 = DynamicDetailActivity.t;
                        if (dynamicUserUpdate == null) {
                            return Unit.a;
                        }
                        int op = dynamicUserUpdate.getOp();
                        if (op == 1) {
                            DynamicDetailBean dynamicDetailBean6 = dynamicDetailActivity.f;
                            if (dynamicDetailBean6 != null && dynamicUserUpdate.getUid() == dynamicDetailBean6.getUid() && (dynamicDetailBean = dynamicDetailActivity.f) != null) {
                                dynamicDetailBean.setBanComment(dynamicUserUpdate.getB());
                            }
                        } else if (op == 2) {
                            DynamicDetailBean dynamicDetailBean7 = dynamicDetailActivity.f;
                            if (dynamicDetailBean7 != null && dynamicUserUpdate.getUid() == dynamicDetailBean7.getUid() && (dynamicDetailBean2 = dynamicDetailActivity.f) != null) {
                                dynamicDetailBean2.setBanPublish(dynamicUserUpdate.getB());
                            }
                        } else if (op == 3 && (dynamicDetailBean3 = dynamicDetailActivity.f) != null && (club = dynamicDetailBean3.getClub()) != null && dynamicUserUpdate.getClubId() == club.getClubId() && (dynamicDetailBean4 = dynamicDetailActivity.f) != null) {
                            dynamicDetailBean4.setClubBlackFlag(dynamicUserUpdate.getB() ? 1 : 0);
                        }
                        return Unit.a;
                    case 2:
                        DynamicDetailUpdate dynamicDetailUpdate = (DynamicDetailUpdate) obj;
                        int i11 = DynamicDetailActivity.t;
                        if (dynamicDetailUpdate == null) {
                            return Unit.a;
                        }
                        if (dynamicDetailUpdate.getData().getId() != dynamicDetailActivity.X0()) {
                            return Unit.a;
                        }
                        final DynamicDetailBean dynamicDetailBeanCopy$default = DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null);
                        dynamicDetailActivity.f = dynamicDetailBeanCopy$default;
                        dynamicDetailBeanCopy$default.getClass();
                        ad adVar24 = dynamicDetailActivity.c;
                        if (adVar24 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        DynamicShareRoomView dynamicShareRoomView = adVar24.k;
                        AppCompatImageView appCompatImageView = adVar24.a;
                        AppCompatImageView appCompatImageView2 = adVar24.o;
                        DrawableTextView drawableTextView = adVar24.G;
                        DynamicImageGridView dynamicImageGridView = adVar24.m;
                        ShapeableImageView shapeableImageView = adVar24.s;
                        adVar24.H.setText(dynamicDetailActivity.getString(R.string.dynamic_views, new Object[]{String.valueOf(dynamicDetailBeanCopy$default.getView())}));
                        adVar24.I.setText(dynamicDetailBeanCopy$default);
                        CommonViewExtKt.visible(adVar24.B, false);
                        adVar24.E.setText(dynamicDetailBeanCopy$default.getNick());
                        CommonViewExtKt.visible(adVar24.A, dynamicDetailBeanCopy$default.getUpdateTime() > 0);
                        CommonViewExtKt.visible(adVar24.D, (TextUtils.isEmpty(dynamicDetailBeanCopy$default.getLinkUrl()) || dynamicDetailBeanCopy$default.isBannerPic()) ? false : true);
                        appCompatImageView2.setImageResource(dynamicDetailBeanCopy$default.getGender() == 1 ? R.mipmap.ic_user_info_gender_male : R.mipmap.ic_user_info_gender_female);
                        CommonViewExtKt.visible(appCompatImageView2, dynamicDetailBeanCopy$default.getGender() != 0);
                        a.g(adVar24.t, dynamicDetailBeanCopy$default.getAvatar(), false, 0, 6);
                        AppCompatImageView appCompatImageView3 = adVar24.r;
                        if (TextUtils.isEmpty(dynamicDetailBeanCopy$default.getCountry())) {
                            CommonViewExtKt.setGone(appCompatImageView3);
                        } else {
                            CommonViewExtKt.setVisible(appCompatImageView3);
                            ImgExtKt.loadNationalFlag(appCompatImageView3, dynamicDetailBeanCopy$default.getCountry());
                        }
                        Unit unit = Unit.a;
                        DynamicBannerView dynamicBannerView = adVar24.f;
                        dynamicBannerView.getClass();
                        dynamicBannerView.I(dynamicDetailBeanCopy$default);
                        if (!dynamicDetailBeanCopy$default.isBannerPic()) {
                            DynamicDetailMediaBean media7 = dynamicDetailBeanCopy$default.getMedia();
                            if (media7 == null || (picList2 = media7.getPicList()) == null || picList2.size() != 1) {
                                DynamicDetailMediaBean media8 = dynamicDetailBeanCopy$default.getMedia();
                                if (media8 != null) {
                                    picList = media8.getPicList();
                                    th = null;
                                } else {
                                    picList = null;
                                    th = null;
                                }
                                dynamicImageGridView.e(dynamicDetailBeanCopy$default.getErbanNo(), picList);
                                CommonViewExtKt.setGone(shapeableImageView);
                            } else {
                                CommonViewExtKt.setGone(dynamicImageGridView);
                                CommonViewExtKt.setVisible(shapeableImageView);
                                DynamicDetailMediaBean media9 = dynamicDetailBeanCopy$default.getMedia();
                                if (media9 != null && (picList3 = media9.getPicList()) != null && (dynamicMediaBean = (DynamicMediaBean) CollectionsKt.N(0, picList3)) != null) {
                                    a.k(shapeableImageView, dynamicMediaBean.getMediaUrl(), dynamicMediaBean.getMediaType());
                                }
                            }
                            CommonViewExtKt.visible(appCompatImageView, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                            if (dynamicDetailBeanCopy$default.getFollow()) {
                                i7 = R.drawable.ic_message_title__has_attention;
                            } else {
                                i7 = R.drawable.ic_message_title_attention;
                            }
                            appCompatImageView.setImageResource(i7);
                            TextView textView5 = adVar24.J;
                            LinkedHashMap linkedHashMap5 = com.wooya.mobile.ui.dynamic.utils.a.a;
                            textView5.setText(com.wooya.mobile.ui.dynamic.utils.a.j(dynamicDetailBeanCopy$default.getCreateTime()));
                            location = dynamicDetailBeanCopy$default.getLocation();
                            if (location != null || location.length() == 0) {
                                CommonViewExtKt.setGone(drawableTextView);
                            } else {
                                drawableTextView.setText(dynamicDetailBeanCopy$default.getLocation());
                                CommonViewExtKt.setVisible(drawableTextView);
                            }
                            adVar11 = dynamicDetailActivity.c;
                            if (adVar11 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            ImgExtKt.loadLevel(adVar11.n, dynamicDetailBeanCopy$default.getDynamicLevePic());
                            adVar12 = dynamicDetailActivity.c;
                            if (adVar12 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar12.C.setText(String.valueOf(dynamicDetailBeanCopy$default.getLikeCount()));
                            adVar13 = dynamicDetailActivity.c;
                            if (adVar13 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            AppCompatImageView appCompatImageView8 = adVar13.q;
                            if (dynamicDetailBeanCopy$default.getLikeEd()) {
                                i8 = R.mipmap.ic_dynamic_like2;
                            } else {
                                i8 = R.mipmap.ic_dynamic_like;
                            }
                            appCompatImageView8.setImageResource(i8);
                            adVar14 = dynamicDetailActivity.c;
                            if (adVar14 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar14.h.a(dynamicDetailBeanCopy$default.getTransPondDetail(), dynamicDetailActivity.n);
                            adVar15 = dynamicDetailActivity.c;
                            if (adVar15 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CardView cardView5 = adVar15.y;
                            if (dynamicDetailBeanCopy$default.getInRoom() || dynamicDetailBeanCopy$default.getRoomId() <= 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            CommonViewExtKt.visible(cardView5, z);
                            adVar16 = dynamicDetailActivity.c;
                            if (adVar16 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            DynamicView dynamicView5 = adVar16.e;
                            if (dynamicDetailBeanCopy$default.getInRoom() || dynamicDetailBeanCopy$default.getRoomId() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            dynamicView5.setupDynamicView(z2);
                            adVar17 = dynamicDetailActivity.c;
                            if (adVar17 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CommonViewExtKt.visible(adVar17.F, !dynamicDetailBeanCopy$default.isSupport());
                            adVar18 = dynamicDetailActivity.c;
                            if (adVar18 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar18.l.setOnClickListener(new View.OnClickListener() { // from class: w44
                                public final void onClick(View view) {
                                    DynamicRecentTopicBean shareTopic2;
                                    int i12 = DynamicDetailActivity.t;
                                    DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media10 == null || (shareTopic2 = media10.getShareTopic()) == null) {
                                        return;
                                    }
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_topic_page_card_1660);
                                    long id2 = shareTopic2.getId();
                                    String name = shareTopic2.getName();
                                    DynamicDetailActivity dynamicDetailActivity2 = dynamicDetailActivity;
                                    Intent intent = new Intent(dynamicDetailActivity2, DynamicTopicActivity.class);
                                    intent.putExtra("id", id2);
                                    intent.putExtra("topic", name);
                                    dynamicDetailActivity2.startActivity(intent);
                                }
                            });
                            adVar19 = dynamicDetailActivity.c;
                            if (adVar19 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar19.i.setOnClickListener(new View.OnClickListener() { // from class: x44
                                public final void onClick(View view) {
                                    DynamicClubBean shareClub2;
                                    int i12 = DynamicDetailActivity.t;
                                    DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media10 == null || (shareClub2 = media10.getShareClub()) == null) {
                                        return;
                                    }
                                    int i13 = DynamicClubDetailActivity.n;
                                    c42.F(dynamicDetailActivity, shareClub2.getClubId());
                                }
                            });
                            adVar110 = dynamicDetailActivity.c;
                            if (adVar110 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CommonViewExtKt.visible(adVar110.p, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                            adVar111 = dynamicDetailActivity.c;
                            if (adVar111 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            DynamicClubMiniTagView dynamicClubMiniTagView5 = adVar111.d;
                            dynamicClubMiniTagView5.getClass();
                            dynamicClubMiniTagView5.I(dynamicDetailBeanCopy$default.getClub());
                            if (dynamicDetailActivity.o) {
                                dynamicDetailActivity.o = false;
                                media = dynamicDetailBeanCopy$default.getMedia();
                                if (media != null) {
                                    thValueOf = Integer.valueOf(media.getSafeMediaType());
                                } else {
                                    thValueOf = th;
                                }
                                companion2 = DynamicDetailMediaBean.Companion;
                                int type_room5 = companion2.getTYPE_ROOM();
                                if (thValueOf == null && thValueOf.intValue() == type_room5) {
                                    dynamicShareRoomView.getClass();
                                    media6 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media6 != null) {
                                        shareRoom = media6.getShareRoom();
                                    } else {
                                        shareRoom = th;
                                    }
                                    dynamicShareRoomView.I(shareRoom);
                                } else {
                                    int type_topic5 = companion2.getTYPE_TOPIC();
                                    if (thValueOf == null && thValueOf.intValue() == type_topic5) {
                                        DynamicShareTopicView dynamicShareTopicView5 = adVar24.l;
                                        dynamicShareTopicView5.getClass();
                                        media5 = dynamicDetailBeanCopy$default.getMedia();
                                        if (media5 != null) {
                                            shareTopic = media5.getShareTopic();
                                        } else {
                                            shareTopic = th;
                                        }
                                        DynamicShareTopicView.I(dynamicShareTopicView5, shareTopic);
                                    } else {
                                        int type_club5 = companion2.getTYPE_CLUB();
                                        if (thValueOf == null && thValueOf.intValue() == type_club5) {
                                            DynamicShareClubView dynamicShareClubView5 = adVar24.i;
                                            dynamicShareClubView5.getClass();
                                            media4 = dynamicDetailBeanCopy$default.getMedia();
                                            if (media4 != null) {
                                                shareClub = media4.getShareClub();
                                            } else {
                                                shareClub = th;
                                            }
                                            dynamicShareClubView5.I(shareClub);
                                        } else {
                                            int type_family5 = companion2.getTYPE_FAMILY();
                                            if (thValueOf == null && thValueOf.intValue() == type_family5) {
                                                media3 = dynamicDetailBeanCopy$default.getMedia();
                                                if (media3 != null && (familyShareData = media3.getFamilyShareData()) != null) {
                                                    adVar24.j.I(familyShareData.getFamilyId(), familyShareData.getFamilyLogo(), familyShareData.getFamilyName(), familyShareData.getCountryIcon(), familyShareData.getPowerLevel());
                                                }
                                            } else {
                                                int type_video5 = companion2.getTYPE_VIDEO();
                                                if (thValueOf == null && thValueOf.intValue() == type_video5) {
                                                    adVar112 = dynamicDetailActivity.c;
                                                    if (adVar112 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    CommonViewExtKt.setVisible(adVar112.K);
                                                    adVar113 = dynamicDetailActivity.c;
                                                    if (adVar113 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    adVar113.K.setAutoStart(true);
                                                    media2 = dynamicDetailBeanCopy$default.getMedia();
                                                    if (media2 != null && (videoList = media2.getVideoList()) != null && (dynamicMediaBean2 = (DynamicMediaBean) CollectionsKt.N(0, videoList)) != null) {
                                                        if (dynamicMediaBean2.getWidth() > dynamicMediaBean2.getHeight()) {
                                                            adVar116 = dynamicDetailActivity.c;
                                                            if (adVar116 != null) {
                                                                Intrinsics.h((String) r8);
                                                                throw th;
                                                            }
                                                            layoutParams = adVar116.K.getLayoutParams();
                                                            layoutParams.width = -1;
                                                            adVar117 = dynamicDetailActivity.c;
                                                            if (adVar117 != null) {
                                                                Intrinsics.h((String) r8);
                                                                throw th;
                                                            }
                                                            adVar117.K.setLayoutParams(layoutParams);
                                                        }
                                                        adVar114 = dynamicDetailActivity.c;
                                                        if (adVar114 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        adVar114.K.g.f.setResizeMode(4);
                                                        if (dynamicDetailActivity.p == null) {
                                                            dynamicDetailActivity.p = new kl4(dynamicDetailActivity).a();
                                                        }
                                                        adVar115 = dynamicDetailActivity.c;
                                                        if (adVar115 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        VideoPlayerView videoPlayerView5 = adVar115.K;
                                                        videoPlayerView5.getClass();
                                                        am4 am4Var5 = dynamicDetailActivity.p;
                                                        am4Var5.getClass();
                                                        dynamicMediaBean2.getExtData();
                                                        videoPlayerView5.k(am4Var5, dynamicMediaBean2.getMediaUrl(), dynamicMediaBean2.getWidth(), dynamicMediaBean2.getHeight(), 0L);
                                                    }
                                                } else {
                                                    dynamicShareRoomView.getClass();
                                                    dynamicShareRoomView.I(th);
                                                }
                                            }
                                        }
                                    }
                                }
                                arrayList = new ArrayList(3);
                                arrayList.add(new TabInfo(0, dynamicDetailActivity.getString(R.string.dynamic_tab_like)));
                                arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_comment)));
                                arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_gift)));
                                arrayList2 = new ArrayList(3);
                                fragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f0");
                                if (fragmentE == null) {
                                    Bundle bundleH9 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0()))});
                                    Fragment dynamicLikeListFragment5 = new DynamicLikeListFragment();
                                    dynamicLikeListFragment5.setArguments(bundleH9);
                                    fragmentE = dynamicLikeListFragment5;
                                }
                                arrayList2.add(fragmentE);
                                dynamicCommentListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f1");
                                if (dynamicCommentListFragmentE == null) {
                                    Bundle bundleH10 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0())), new Pair("uid", Long.valueOf(dynamicDetailBeanCopy$default.getUid())), new Pair("showInput", Boolean.FALSE)});
                                    dynamicCommentListFragmentE = new DynamicCommentListFragment();
                                    dynamicCommentListFragmentE.setArguments(bundleH10);
                                }
                                arrayList2.add(dynamicCommentListFragmentE);
                                dynamicGiftListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f2");
                                if (dynamicGiftListFragmentE == null) {
                                    long jX4 = dynamicDetailActivity.X0();
                                    dynamicGiftListFragmentE = new DynamicGiftListFragment();
                                    Bundle bundle6 = new Bundle();
                                    bundle6.putLong("id", jX4);
                                    dynamicGiftListFragmentE.setArguments(bundle6);
                                }
                                arrayList2.add(dynamicGiftListFragmentE);
                                adVar118 = dynamicDetailActivity.c;
                                if (adVar118 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                MagicIndicator magicIndicator5 = adVar118.w;
                                r82 r82Var5 = new r82(dynamicDetailActivity);
                                o82 o82Var5 = new o82((List) arrayList);
                                o82Var5.l = dynamicDetailActivity;
                                o82Var5.d = R.color.color_999999;
                                o82Var5.f = R.color.color_FFFF5E54;
                                o82Var5.e = R.color.color_FFFF5E54;
                                o82Var5.k = Typeface.DEFAULT_BOLD;
                                r82Var5.setAdjustMode(false);
                                o82Var5.c = 12.0f;
                                o82Var5.g = 13.0f;
                                o82Var5.j = 14;
                                r82Var5.setAdapter(o82Var5);
                                magicIndicator5.setNavigator(r82Var5);
                                adVar119 = dynamicDetailActivity.c;
                                if (adVar119 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                ViewPager2 viewPager6 = adVar119.L;
                                viewPager6.setAdapter(new mv0(dynamicDetailActivity.getSupportFragmentManager(), arrayList2, dynamicDetailActivity.getLifecycle()));
                                viewPager6.setOffscreenPageLimit(arrayList2.size());
                                adVar20 = dynamicDetailActivity.c;
                                if (adVar20 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                iee.b(adVar20.w, adVar20.L);
                                adVar21 = dynamicDetailActivity.c;
                                if (adVar21 != null) {
                                    Intrinsics.h("binding");
                                    throw null;
                                }
                                adVar21.L.setCurrentItem(1, false);
                            }
                            return Unit.a;
                        }
                        CommonViewExtKt.setGone(dynamicImageGridView);
                        CommonViewExtKt.setGone(shapeableImageView);
                        th = null;
                        CommonViewExtKt.visible(appCompatImageView, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                        if (dynamicDetailBeanCopy$default.getFollow()) {
                            i7 = R.drawable.ic_message_title_attention;
                        } else {
                            i7 = R.drawable.ic_message_title__has_attention;
                        }
                        appCompatImageView.setImageResource(i7);
                        TextView textView6 = adVar24.J;
                        LinkedHashMap linkedHashMap6 = com.wooya.mobile.ui.dynamic.utils.a.a;
                        textView6.setText(com.wooya.mobile.ui.dynamic.utils.a.j(dynamicDetailBeanCopy$default.getCreateTime()));
                        location = dynamicDetailBeanCopy$default.getLocation();
                        if (location != null) {
                            CommonViewExtKt.setGone(drawableTextView);
                        } else {
                            CommonViewExtKt.setGone(drawableTextView);
                        }
                        adVar11 = dynamicDetailActivity.c;
                        if (adVar11 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        ImgExtKt.loadLevel(adVar11.n, dynamicDetailBeanCopy$default.getDynamicLevePic());
                        adVar12 = dynamicDetailActivity.c;
                        if (adVar12 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar12.C.setText(String.valueOf(dynamicDetailBeanCopy$default.getLikeCount()));
                        adVar13 = dynamicDetailActivity.c;
                        if (adVar13 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        AppCompatImageView appCompatImageView9 = adVar13.q;
                        if (dynamicDetailBeanCopy$default.getLikeEd()) {
                            i8 = R.mipmap.ic_dynamic_like2;
                        } else {
                            i8 = R.mipmap.ic_dynamic_like;
                        }
                        appCompatImageView9.setImageResource(i8);
                        adVar14 = dynamicDetailActivity.c;
                        if (adVar14 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar14.h.a(dynamicDetailBeanCopy$default.getTransPondDetail(), dynamicDetailActivity.n);
                        adVar15 = dynamicDetailActivity.c;
                        if (adVar15 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CardView cardView6 = adVar15.y;
                        if (dynamicDetailBeanCopy$default.getInRoom()) {
                            z = false;
                        } else {
                            z = false;
                        }
                        CommonViewExtKt.visible(cardView6, z);
                        adVar16 = dynamicDetailActivity.c;
                        if (adVar16 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        DynamicView dynamicView6 = adVar16.e;
                        if (dynamicDetailBeanCopy$default.getInRoom()) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        dynamicView6.setupDynamicView(z2);
                        adVar17 = dynamicDetailActivity.c;
                        if (adVar17 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CommonViewExtKt.visible(adVar17.F, !dynamicDetailBeanCopy$default.isSupport());
                        adVar18 = dynamicDetailActivity.c;
                        if (adVar18 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar18.l.setOnClickListener(new View.OnClickListener() { // from class: w44
                            public final void onClick(View view) {
                                DynamicRecentTopicBean shareTopic2;
                                int i12 = DynamicDetailActivity.t;
                                DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                if (media10 == null || (shareTopic2 = media10.getShareTopic()) == null) {
                                    return;
                                }
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_topic_page_card_1660);
                                long id2 = shareTopic2.getId();
                                String name = shareTopic2.getName();
                                DynamicDetailActivity dynamicDetailActivity2 = dynamicDetailActivity;
                                Intent intent = new Intent(dynamicDetailActivity2, DynamicTopicActivity.class);
                                intent.putExtra("id", id2);
                                intent.putExtra("topic", name);
                                dynamicDetailActivity2.startActivity(intent);
                            }
                        });
                        adVar19 = dynamicDetailActivity.c;
                        if (adVar19 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar19.i.setOnClickListener(new View.OnClickListener() { // from class: x44
                            public final void onClick(View view) {
                                DynamicClubBean shareClub2;
                                int i12 = DynamicDetailActivity.t;
                                DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                if (media10 == null || (shareClub2 = media10.getShareClub()) == null) {
                                    return;
                                }
                                int i13 = DynamicClubDetailActivity.n;
                                c42.F(dynamicDetailActivity, shareClub2.getClubId());
                            }
                        });
                        adVar110 = dynamicDetailActivity.c;
                        if (adVar110 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CommonViewExtKt.visible(adVar110.p, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                        adVar111 = dynamicDetailActivity.c;
                        if (adVar111 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        DynamicClubMiniTagView dynamicClubMiniTagView6 = adVar111.d;
                        dynamicClubMiniTagView6.getClass();
                        dynamicClubMiniTagView6.I(dynamicDetailBeanCopy$default.getClub());
                        if (dynamicDetailActivity.o) {
                            dynamicDetailActivity.o = false;
                            media = dynamicDetailBeanCopy$default.getMedia();
                            if (media != null) {
                                thValueOf = Integer.valueOf(media.getSafeMediaType());
                            } else {
                                thValueOf = th;
                            }
                            companion2 = DynamicDetailMediaBean.Companion;
                            int type_room6 = companion2.getTYPE_ROOM();
                            if (thValueOf == null) {
                                int type_topic6 = companion2.getTYPE_TOPIC();
                                if (thValueOf == null) {
                                    int type_club6 = companion2.getTYPE_CLUB();
                                    if (thValueOf == null) {
                                        int type_family6 = companion2.getTYPE_FAMILY();
                                        if (thValueOf == null) {
                                            int type_video6 = companion2.getTYPE_VIDEO();
                                            if (thValueOf == null) {
                                                dynamicShareRoomView.getClass();
                                                dynamicShareRoomView.I(th);
                                            } else {
                                                adVar112 = dynamicDetailActivity.c;
                                                if (adVar112 != null) {
                                                    Intrinsics.h((String) r8);
                                                    throw th;
                                                }
                                                CommonViewExtKt.setVisible(adVar112.K);
                                                adVar113 = dynamicDetailActivity.c;
                                                if (adVar113 != null) {
                                                    Intrinsics.h((String) r8);
                                                    throw th;
                                                }
                                                adVar113.K.setAutoStart(true);
                                                media2 = dynamicDetailBeanCopy$default.getMedia();
                                                if (media2 != null) {
                                                    if (dynamicMediaBean2.getWidth() > dynamicMediaBean2.getHeight()) {
                                                        adVar116 = dynamicDetailActivity.c;
                                                        if (adVar116 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        layoutParams = adVar116.K.getLayoutParams();
                                                        layoutParams.width = -1;
                                                        adVar117 = dynamicDetailActivity.c;
                                                        if (adVar117 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        adVar117.K.setLayoutParams(layoutParams);
                                                    }
                                                    adVar114 = dynamicDetailActivity.c;
                                                    if (adVar114 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    adVar114.K.g.f.setResizeMode(4);
                                                    if (dynamicDetailActivity.p == null) {
                                                        dynamicDetailActivity.p = new kl4(dynamicDetailActivity).a();
                                                    }
                                                    adVar115 = dynamicDetailActivity.c;
                                                    if (adVar115 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    VideoPlayerView videoPlayerView6 = adVar115.K;
                                                    videoPlayerView6.getClass();
                                                    am4 am4Var6 = dynamicDetailActivity.p;
                                                    am4Var6.getClass();
                                                    dynamicMediaBean2.getExtData();
                                                    videoPlayerView6.k(am4Var6, dynamicMediaBean2.getMediaUrl(), dynamicMediaBean2.getWidth(), dynamicMediaBean2.getHeight(), 0L);
                                                }
                                            }
                                        } else {
                                            media3 = dynamicDetailBeanCopy$default.getMedia();
                                            if (media3 != null) {
                                                adVar24.j.I(familyShareData.getFamilyId(), familyShareData.getFamilyLogo(), familyShareData.getFamilyName(), familyShareData.getCountryIcon(), familyShareData.getPowerLevel());
                                            }
                                        }
                                    } else {
                                        DynamicShareClubView dynamicShareClubView6 = adVar24.i;
                                        dynamicShareClubView6.getClass();
                                        media4 = dynamicDetailBeanCopy$default.getMedia();
                                        if (media4 != null) {
                                            shareClub = media4.getShareClub();
                                        } else {
                                            shareClub = th;
                                        }
                                        dynamicShareClubView6.I(shareClub);
                                    }
                                } else {
                                    DynamicShareTopicView dynamicShareTopicView6 = adVar24.l;
                                    dynamicShareTopicView6.getClass();
                                    media5 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media5 != null) {
                                        shareTopic = media5.getShareTopic();
                                    } else {
                                        shareTopic = th;
                                    }
                                    DynamicShareTopicView.I(dynamicShareTopicView6, shareTopic);
                                }
                            } else {
                                dynamicShareRoomView.getClass();
                                media6 = dynamicDetailBeanCopy$default.getMedia();
                                if (media6 != null) {
                                    shareRoom = media6.getShareRoom();
                                } else {
                                    shareRoom = th;
                                }
                                dynamicShareRoomView.I(shareRoom);
                            }
                            arrayList = new ArrayList(3);
                            arrayList.add(new TabInfo(0, dynamicDetailActivity.getString(R.string.dynamic_tab_like)));
                            arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_comment)));
                            arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_gift)));
                            arrayList2 = new ArrayList(3);
                            fragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f0");
                            if (fragmentE == null) {
                                Bundle bundleH11 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0()))});
                                Fragment dynamicLikeListFragment6 = new DynamicLikeListFragment();
                                dynamicLikeListFragment6.setArguments(bundleH11);
                                fragmentE = dynamicLikeListFragment6;
                            }
                            arrayList2.add(fragmentE);
                            dynamicCommentListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f1");
                            if (dynamicCommentListFragmentE == null) {
                                Bundle bundleH12 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0())), new Pair("uid", Long.valueOf(dynamicDetailBeanCopy$default.getUid())), new Pair("showInput", Boolean.FALSE)});
                                dynamicCommentListFragmentE = new DynamicCommentListFragment();
                                dynamicCommentListFragmentE.setArguments(bundleH12);
                            }
                            arrayList2.add(dynamicCommentListFragmentE);
                            dynamicGiftListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f2");
                            if (dynamicGiftListFragmentE == null) {
                                long jX5 = dynamicDetailActivity.X0();
                                dynamicGiftListFragmentE = new DynamicGiftListFragment();
                                Bundle bundle7 = new Bundle();
                                bundle7.putLong("id", jX5);
                                dynamicGiftListFragmentE.setArguments(bundle7);
                            }
                            arrayList2.add(dynamicGiftListFragmentE);
                            adVar118 = dynamicDetailActivity.c;
                            if (adVar118 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            MagicIndicator magicIndicator6 = adVar118.w;
                            r82 r82Var6 = new r82(dynamicDetailActivity);
                            o82 o82Var6 = new o82((List) arrayList);
                            o82Var6.l = dynamicDetailActivity;
                            o82Var6.d = R.color.color_999999;
                            o82Var6.f = R.color.color_FFFF5E54;
                            o82Var6.e = R.color.color_FFFF5E54;
                            o82Var6.k = Typeface.DEFAULT_BOLD;
                            r82Var6.setAdjustMode(false);
                            o82Var6.c = 12.0f;
                            o82Var6.g = 13.0f;
                            o82Var6.j = 14;
                            r82Var6.setAdapter(o82Var6);
                            magicIndicator6.setNavigator(r82Var6);
                            adVar119 = dynamicDetailActivity.c;
                            if (adVar119 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            ViewPager2 viewPager7 = adVar119.L;
                            viewPager7.setAdapter(new mv0(dynamicDetailActivity.getSupportFragmentManager(), arrayList2, dynamicDetailActivity.getLifecycle()));
                            viewPager7.setOffscreenPageLimit(arrayList2.size());
                            adVar20 = dynamicDetailActivity.c;
                            if (adVar20 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            iee.b(adVar20.w, adVar20.L);
                            adVar21 = dynamicDetailActivity.c;
                            if (adVar21 != null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            adVar21.L.setCurrentItem(1, false);
                        }
                        return Unit.a;
                    case 3:
                        DynamicGiftUserUpdate dynamicGiftUserUpdate = (DynamicGiftUserUpdate) obj;
                        int i12 = DynamicDetailActivity.t;
                        if (dynamicGiftUserUpdate == null || dynamicDetailActivity.X0() != dynamicGiftUserUpdate.getId()) {
                            return Unit.a;
                        }
                        DynamicGiftUserBean data = dynamicGiftUserUpdate.getData();
                        if (data == null) {
                            return Unit.a;
                        }
                        if (DemoCache.getDynamicGiftEffect(fo2.c(IAuthCore.class).getCurrentUid())) {
                            ad adVar25 = dynamicDetailActivity.c;
                            if (adVar25 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            DynamicBarrageView dynamicBarrageView = adVar25.g;
                            dynamicBarrageView.getClass();
                            dynamicBarrageView.a(data);
                        }
                        return Unit.a;
                    case 4:
                        long jLongValue = ((Long) obj).longValue();
                        int i13 = DynamicDetailActivity.t;
                        Intent intent = new Intent(dynamicDetailActivity, UserInfoActivity.class);
                        intent.putExtra("USER_ID", jLongValue);
                        dynamicDetailActivity.startActivity(intent);
                        return Unit.a;
                    default:
                        int i14 = DynamicDetailActivity.t;
                        ((View) obj).getClass();
                        DynamicDetailBean dynamicDetailBean8 = dynamicDetailActivity.f;
                        if (dynamicDetailBean8 != null && (club2 = dynamicDetailBean8.getClub()) != null && club2.getClubId() > 0) {
                            int i15 = DynamicClubDetailActivity.n;
                            c42.F(dynamicDetailActivity, club2.getClubId());
                        }
                        return Unit.a;
                }
            }
        }));
        ad adVar11 = this.c;
        if (adVar11 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar11.u.setOnClickListener(new View.OnClickListener() { // from class: com.wooya.mobile.ui.dynamic.activity.d
            public final void onClick(View view) {
                DynamicClubBean dynamicClubBeanR0;
                int i7 = DynamicDetailActivity.t;
                DynamicDetailActivity dynamicDetailActivity = this.a;
                if (dynamicDetailActivity.L0()) {
                    if (dynamicDetailActivity.R0() != null && (dynamicClubBeanR0 = dynamicDetailActivity.R0()) != null && dynamicClubBeanR0.getRoleType() == 0) {
                        SingleToastUtil.showToast(R.string.dynamic_outtobe_tip);
                        return;
                    }
                    DynamicDetailBean dynamicDetailBean = dynamicDetailActivity.f;
                    if (dynamicDetailBean != null) {
                        DynamicClubBean club = dynamicDetailBean.getClub();
                        long clubId = club != null ? club.getClubId() : 0L;
                        if (clubId == 0) {
                            dynamicDetailActivity.b1().dismiss();
                            dynamicDetailActivity.b1().A = dynamicDetailBean.getId();
                            dynamicDetailActivity.b1().j(dynamicDetailActivity);
                            dynamicDetailActivity.b1().show();
                        } else {
                            dynamicDetailActivity.getDialogManager().p();
                            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(dynamicDetailActivity), (dp2) null, new DynamicDetailActivity$initMyView$14$1$1(dynamicDetailActivity, clubId, dynamicDetailBean, null), 1, (Object) null);
                        }
                    }
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_dynamic_forwarding_v1_6_0_0);
                }
            }
        });
        ad adVar12 = this.c;
        if (adVar12 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar12.s.setOnClickListener(new View.OnClickListener() { // from class: k44
            public final void onClick(View view) {
                DynamicDetailMediaBean media;
                List picList;
                DynamicMediaBean dynamicMediaBean;
                DynamicDetailActivity dynamicDetailActivity = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicDetailActivity.f;
                if (dynamicDetailBean == null || (media = dynamicDetailBean.getMedia()) == null || (picList = media.getPicList()) == null || (dynamicMediaBean = (DynamicMediaBean) CollectionsKt.N(0, picList)) == null) {
                    return;
                }
                LinkedHashMap linkedHashMap = com.wooya.mobile.ui.dynamic.utils.a.a;
                long erbanNo = dynamicDetailBean.getErbanNo();
                ad adVar13 = dynamicDetailActivity.c;
                if (adVar13 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                ShapeableImageView shapeableImageView = adVar13.s;
                shapeableImageView.getClass();
                com.wooya.mobile.ui.dynamic.utils.a.h(dynamicDetailActivity, erbanNo, shapeableImageView, dynamicMediaBean);
            }
        });
        ad adVar13 = this.c;
        if (adVar13 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar13.p.setOnClickListener(new View.OnClickListener() { // from class: l44
            public final void onClick(View view) {
                DynamicDetailActivity dynamicDetailActivity = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicDetailActivity.f;
                if (dynamicDetailBean == null || !dynamicDetailActivity.L0()) {
                    return;
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamics_click_to_send_gifts_V1640);
                SendGiftDialog sendGiftDialog = new SendGiftDialog();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("DynamicDetailBean", dynamicDetailBean);
                bundle2.putInt("showType", 1);
                bundle2.putBoolean("isPrefecture", false);
                sendGiftDialog.setArguments(bundle2);
                a0 supportFragmentManager = dynamicDetailActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                sendGiftDialog.show(supportFragmentManager, "SendGiftDialog");
            }
        });
        ad adVar14 = this.c;
        if (adVar14 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar14.n.setOnClickListener(new View.OnClickListener() { // from class: m44
            public final void onClick(View view) {
                int i7 = DynamicDetailActivity.t;
                DynamicDetailActivity dynamicDetailActivity = this.a;
                dynamicDetailActivity.startActivity(new Intent(dynamicDetailActivity, DynamicLevelHelpActivity.class));
            }
        });
        ad adVar15 = this.c;
        if (adVar15 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar15.f.setOnClickListener(new View.OnClickListener() { // from class: n44
            public final void onClick(View view) {
                DynamicDetailActivity dynamicDetailActivity = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicDetailActivity.f;
                if (dynamicDetailBean != null) {
                    int i7 = CommonWebViewActivity.S;
                    f18.H0(dynamicDetailActivity, dynamicDetailBean.getBannerUrl());
                }
            }
        });
        ad adVar16 = this.c;
        if (adVar16 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar16.j.setOnClickListener(new View.OnClickListener() { // from class: p44
            public final void onClick(View view) {
                DynamicDetailMediaBean media;
                FamilyShareDataBean familyShareData;
                DynamicDetailActivity dynamicDetailActivity = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicDetailActivity.f;
                if (dynamicDetailBean == null || (media = dynamicDetailBean.getMedia()) == null || (familyShareData = media.getFamilyShareData()) == null) {
                    return;
                }
                int i7 = FamilyHomePageActivity.u;
                alb.u(dynamicDetailActivity, familyShareData.getFamilyTeamId(), false);
            }
        });
        getSupportFragmentManager().g0("SendGiftDialog_RESULT", this, new i44(this));
        zg7 lifecycle = getLifecycle();
        ad adVar17 = this.c;
        if (adVar17 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        DynamicBarrageView dynamicBarrageView = adVar17.g;
        dynamicBarrageView.getClass();
        lifecycle.a(dynamicBarrageView);
        DynamicPresenter mvpPresenter = getMvpPresenter();
        long jX0 = X0();
        g74 g74Var = mvpPresenter.a;
        DynamicPresenter$getDynamicDetail$1 dynamicPresenter$getDynamicDetail$1 = new DynamicPresenter$getDynamicDetail$1(mvpPresenter);
        g74Var.getClass();
        Map defaultParams = g74Var.getDefaultParams();
        defaultParams.put("dynamicId", String.valueOf(jX0));
        g74Var.postRequest(UriProvider.dynamicDetail(), defaultParams, dynamicPresenter$getDynamicDetail$1);
        ad adVar18 = this.c;
        if (adVar18 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar18.h.setOnClickListener(new View.OnClickListener() { // from class: h44
            public final void onClick(View view) {
                DynamicDetailBean transPondDetail;
                DynamicDetailActivity dynamicDetailActivity = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicDetailActivity.f;
                if (dynamicDetailBean == null || (transPondDetail = dynamicDetailBean.getTransPondDetail()) == null) {
                    return;
                }
                int i7 = DynamicDetailActivity.t;
                vu4.C(dynamicDetailActivity, transPondDetail.getId(), (DynamicClubBean) null);
            }
        });
        ad adVar19 = this.c;
        if (adVar19 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar19.t.setOnClickListener(new View.OnClickListener() { // from class: o44
            public final void onClick(View view) {
                DynamicDetailActivity dynamicDetailActivity = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicDetailActivity.f;
                if (dynamicDetailBean != null) {
                    if (!dynamicDetailBean.getInRoom() || dynamicDetailBean.getRoomId() <= 0) {
                        long uid = dynamicDetailBean.getUid();
                        Intent intent = new Intent(dynamicDetailActivity, UserInfoActivity.class);
                        intent.putExtra("USER_ID", uid);
                        dynamicDetailActivity.startActivity(intent);
                        return;
                    }
                    long uid2 = dynamicDetailBean.getUid();
                    int roomType = dynamicDetailBean.getRoomType();
                    String avatar = dynamicDetailBean.getAvatar();
                    if (avatar == null) {
                        avatar = UiStateKt.toastDefault;
                    }
                    mxa.f(dynamicDetailActivity, uid2, roomType, avatar, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_USERPAGER());
                }
            }
        });
        ad adVar20 = this.c;
        if (adVar20 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar20.D.setOnClickListener(new View.OnClickListener() { // from class: v44
            public final void onClick(View view) {
                String linkUrl;
                DynamicDetailActivity dynamicDetailActivity = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicDetailActivity.f;
                if (dynamicDetailBean == null || (linkUrl = dynamicDetailBean.getLinkUrl()) == null) {
                    return;
                }
                int i7 = CommonWebViewActivity.S;
                f18.H0(dynamicDetailActivity, linkUrl);
            }
        });
        ad adVar21 = this.c;
        if (adVar21 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar21.k.setOnClickListener(new View.OnClickListener() { // from class: y44
            public final void onClick(View view) {
                DynamicDetailMediaBean media;
                DynamicShareRoomBean shareRoom;
                DynamicDetailActivity dynamicDetailActivity = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicDetailActivity.f;
                if (dynamicDetailBean == null || (media = dynamicDetailBean.getMedia()) == null || (shareRoom = media.getShareRoom()) == null) {
                    return;
                }
                if (shareRoom.getRoomUid() != fo2.c(IAuthCore.class).getCurrentUid()) {
                    long roomUid = shareRoom.getRoomUid();
                    int roomType = shareRoom.getRoomType();
                    String roomHead = shareRoom.getRoomHead();
                    if (roomHead == null) {
                        roomHead = UiStateKt.toastDefault;
                    }
                    mxa.f(dynamicDetailActivity, roomUid, roomType, roomHead, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_MAIN());
                    return;
                }
                int roomType2 = shareRoom.getRoomType();
                RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                if (currentRoomInfo == null || !currentRoomInfo.isAudioLiveRoom()) {
                    mxa.d(dynamicDetailActivity, dynamicDetailActivity.getMvpPresenter().getCurrentUserId(), roomType2, UiStateKt.toastDefault, false, UiStateKt.toastDefault, UiStateKt.toastDefault, false, 0, 0, 0, null, null, false, null, 32256);
                    return;
                }
                if (roomType2 == 3) {
                    mxa.d(dynamicDetailActivity, dynamicDetailActivity.getMvpPresenter().getCurrentUserId(), 3, UiStateKt.toastDefault, false, UiStateKt.toastDefault, UiStateKt.toastDefault, false, 0, 0, 0, null, null, false, null, 32256);
                    return;
                }
                jm3 dialogManager = dynamicDetailActivity.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.m(dynamicDetailActivity.getString(R.string.audio_minimize_open_live_preview_tips), true, new g32(currentRoomInfo, dynamicDetailActivity, roomType2, 3));
                }
            }
        });
        ad adVar22 = this.c;
        if (adVar22 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar22.F.setOnClickListener(new View.OnClickListener() { // from class: z44
            public final void onClick(View view) {
                DynamicDetailActivity dynamicDetailActivity = this.a;
                int i7 = DynamicDetailActivity.t;
                try {
                    String str = "market://details?id=" + dynamicDetailActivity.getPackageName();
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    intent.addFlags(268435456);
                    intent.setPackage("com.android.vending");
                    dynamicDetailActivity.startActivity(intent);
                } catch (Exception unused) {
                }
            }
        });
        ad adVar23 = this.c;
        if (adVar23 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar23.b.setOnClickListener(new View.OnClickListener() { // from class: a54
            public final void onClick(View view) {
                DynamicDetailActivity dynamicDetailActivity = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicDetailActivity.f;
                if (dynamicDetailBean == null || !dynamicDetailActivity.L0()) {
                    return;
                }
                long id = dynamicDetailBean.getId();
                String nick = dynamicDetailBean.getNick();
                Bundle bundle2 = new Bundle();
                bundle2.putString("replayNick", nick);
                bundle2.putLong("replayUid", 0L);
                bundle2.putLong("RESULT_DYNAMIC_ID", id);
                bundle2.putLong("commentId", 0L);
                bundle2.putBoolean("isQuick", true);
                bundle2.putBoolean("isComment", false);
                DynamicInputFragment dynamicInputFragment = new DynamicInputFragment();
                dynamicInputFragment.setArguments(bundle2);
                dynamicDetailActivity.showDialogFragment(dynamicInputFragment);
            }
        });
        ad adVar24 = this.c;
        if (adVar24 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i7 = 5;
        CommonViewExtKt.setOneClickListener(adVar24.d, new Function1(this) { // from class: j44
            public final /* synthetic */ DynamicDetailActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:100:0x0297  */
            /* JADX WARN: Code duplicated, block: B:102:0x02a8  */
            /* JADX WARN: Code duplicated, block: B:104:0x02b0  */
            /* JADX WARN: Code duplicated, block: B:105:0x02b4  */
            /* JADX WARN: Code duplicated, block: B:108:0x02be  */
            /* JADX WARN: Code duplicated, block: B:110:0x02cd  */
            /* JADX WARN: Code duplicated, block: B:115:0x02df  */
            /* JADX WARN: Code duplicated, block: B:118:0x02e7  */
            /* JADX WARN: Code duplicated, block: B:123:0x02f9  */
            /* JADX WARN: Code duplicated, block: B:126:0x0301  */
            /* JADX WARN: Code duplicated, block: B:128:0x030f  */
            /* JADX WARN: Code duplicated, block: B:130:0x031d  */
            /* JADX WARN: Code duplicated, block: B:132:0x032b  */
            /* JADX WARN: Code duplicated, block: B:134:0x0343  */
            /* JADX WARN: Code duplicated, block: B:136:0x0353  */
            /* JADX WARN: Code duplicated, block: B:138:0x035b  */
            /* JADX WARN: Code duplicated, block: B:139:0x0364  */
            /* JADX WARN: Code duplicated, block: B:147:0x037d  */
            /* JADX WARN: Code duplicated, block: B:148:0x0382  */
            /* JADX WARN: Code duplicated, block: B:150:0x0388  */
            /* JADX WARN: Code duplicated, block: B:157:0x03a0  */
            /* JADX WARN: Code duplicated, block: B:158:0x03a5  */
            /* JADX WARN: Code duplicated, block: B:160:0x03ab  */
            /* JADX WARN: Code duplicated, block: B:167:0x03c3  */
            /* JADX WARN: Code duplicated, block: B:168:0x03c8  */
            /* JADX WARN: Code duplicated, block: B:170:0x03ce  */
            /* JADX WARN: Code duplicated, block: B:180:0x0404  */
            /* JADX WARN: Code duplicated, block: B:187:0x0416  */
            /* JADX WARN: Code duplicated, block: B:189:0x041f  */
            /* JADX WARN: Code duplicated, block: B:197:0x0442  */
            /* JADX WARN: Code duplicated, block: B:199:0x0446  */
            /* JADX WARN: Code duplicated, block: B:201:0x0453  */
            /* JADX WARN: Code duplicated, block: B:202:0x0459  */
            /* JADX WARN: Code duplicated, block: B:204:0x045d  */
            /* JADX WARN: Code duplicated, block: B:208:0x0465  */
            /* JADX WARN: Code duplicated, block: B:210:0x0473  */
            /* JADX WARN: Code duplicated, block: B:213:0x0482  */
            /* JADX WARN: Code duplicated, block: B:214:0x04a5  */
            /* JADX WARN: Code duplicated, block: B:216:0x04a9  */
            /* JADX WARN: Code duplicated, block: B:218:0x04ad  */
            /* JADX WARN: Code duplicated, block: B:220:0x04b1  */
            /* JADX WARN: Code duplicated, block: B:222:0x04b5  */
            /* JADX WARN: Code duplicated, block: B:225:0x0500  */
            /* JADX WARN: Code duplicated, block: B:228:0x052d  */
            /* JADX WARN: Code duplicated, block: B:231:0x0571  */
            /* JADX WARN: Code duplicated, block: B:234:0x058c  */
            /* JADX WARN: Code duplicated, block: B:236:0x05c3  */
            /* JADX WARN: Code duplicated, block: B:238:0x05e0  */
            /* JADX WARN: Code duplicated, block: B:240:0x05eb  */
            /* JADX WARN: Code duplicated, block: B:241:0x05f1  */
            /* JADX WARN: Code duplicated, block: B:243:0x05f6  */
            /* JADX WARN: Code duplicated, block: B:245:0x05fb  */
            /* JADX WARN: Code duplicated, block: B:247:0x0600  */
            /* JADX WARN: Code duplicated, block: B:251:0x0608  */
            /* JADX WARN: Code duplicated, block: B:253:0x060c  */
            /* JADX WARN: Code duplicated, block: B:255:0x0610  */
            /* JADX WARN: Code duplicated, block: B:257:0x0614  */
            /* JADX WARN: Code duplicated, block: B:259:0x0618  */
            /* JADX WARN: Code duplicated, block: B:261:0x061c  */
            /* JADX WARN: Code duplicated, block: B:263:0x0620  */
            /* JADX WARN: Code duplicated, block: B:265:0x0624  */
            /* JADX WARN: Code duplicated, block: B:267:0x0628  */
            /* JADX WARN: Code duplicated, block: B:269:0x062c  */
            /* JADX WARN: Code duplicated, block: B:271:0x0630  */
            /* JADX WARN: Code duplicated, block: B:87:0x0252  */
            /* JADX WARN: Code duplicated, block: B:88:0x0256  */
            /* JADX WARN: Code duplicated, block: B:95:0x0283  */
            /* JADX WARN: Code duplicated, block: B:98:0x028a  */
            public final Object invoke(Object obj) throws Throwable {
                DynamicDetailBean dynamicDetailBean;
                DynamicDetailBean dynamicDetailBean2;
                DynamicDetailBean dynamicDetailBean3;
                DynamicClubBean club;
                DynamicDetailBean dynamicDetailBean4;
                List picList;
                Throwable th;
                List picList2;
                List picList3;
                DynamicMediaBean dynamicMediaBean;
                int i8;
                String location;
                ad adVar110;
                ad adVar111;
                ad adVar112;
                int i9;
                ad adVar113;
                ad adVar114;
                boolean z;
                ad adVar115;
                boolean z2;
                ad adVar116;
                ad adVar117;
                ad adVar118;
                ad adVar119;
                ad adVar1110;
                DynamicDetailMediaBean media;
                Throwable thValueOf;
                DynamicDetailMediaBean.Companion companion2;
                ad adVar1111;
                ad adVar1112;
                DynamicDetailMediaBean media2;
                List videoList;
                DynamicMediaBean dynamicMediaBean2;
                ad adVar1113;
                ad adVar1114;
                ad adVar1115;
                ViewGroup.LayoutParams layoutParams;
                ad adVar1116;
                DynamicDetailMediaBean media3;
                FamilyShareDataBean familyShareData;
                DynamicDetailMediaBean media4;
                Throwable shareClub;
                DynamicDetailMediaBean media5;
                Throwable shareTopic;
                ArrayList arrayList;
                ArrayList arrayList2;
                Fragment fragmentE;
                DynamicCommentListFragment dynamicCommentListFragmentE;
                DynamicGiftListFragment dynamicGiftListFragmentE;
                ad adVar1117;
                ad adVar1118;
                ad adVar25;
                ad adVar26;
                DynamicDetailMediaBean media6;
                Throwable shareRoom;
                DynamicClubBean club2;
                int i10 = i7;
                final DynamicDetailActivity dynamicDetailActivity = this.b;
                switch (i10) {
                    case 0:
                        ((Boolean) obj).getClass();
                        DynamicDetailBean dynamicDetailBean5 = dynamicDetailActivity.f;
                        if (dynamicDetailBean5 != null) {
                            ad adVar27 = dynamicDetailActivity.c;
                            if (adVar27 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            adVar27.K.h();
                            ug ugVar = dynamicDetailActivity.r;
                            long id = dynamicDetailBean5.getId();
                            ad adVar28 = dynamicDetailActivity.c;
                            if (adVar28 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            Intent intentPutExtra = new Intent(dynamicDetailActivity, DynamicVideoDetailActivity.class).putExtra("data", dynamicDetailBean5).putExtra("id", id).putExtra("seek", adVar28.K.getSeek()).putExtra("clubBean", dynamicDetailActivity.R0());
                            intentPutExtra.getClass();
                            ugVar.a(intentPutExtra);
                        }
                        return Boolean.TRUE;
                    case 1:
                        DynamicUserUpdate dynamicUserUpdate = (DynamicUserUpdate) obj;
                        int i11 = DynamicDetailActivity.t;
                        if (dynamicUserUpdate == null) {
                            return Unit.a;
                        }
                        int op = dynamicUserUpdate.getOp();
                        if (op == 1) {
                            DynamicDetailBean dynamicDetailBean6 = dynamicDetailActivity.f;
                            if (dynamicDetailBean6 != null && dynamicUserUpdate.getUid() == dynamicDetailBean6.getUid() && (dynamicDetailBean = dynamicDetailActivity.f) != null) {
                                dynamicDetailBean.setBanComment(dynamicUserUpdate.getB());
                            }
                        } else if (op == 2) {
                            DynamicDetailBean dynamicDetailBean7 = dynamicDetailActivity.f;
                            if (dynamicDetailBean7 != null && dynamicUserUpdate.getUid() == dynamicDetailBean7.getUid() && (dynamicDetailBean2 = dynamicDetailActivity.f) != null) {
                                dynamicDetailBean2.setBanPublish(dynamicUserUpdate.getB());
                            }
                        } else if (op == 3 && (dynamicDetailBean3 = dynamicDetailActivity.f) != null && (club = dynamicDetailBean3.getClub()) != null && dynamicUserUpdate.getClubId() == club.getClubId() && (dynamicDetailBean4 = dynamicDetailActivity.f) != null) {
                            dynamicDetailBean4.setClubBlackFlag(dynamicUserUpdate.getB() ? 1 : 0);
                        }
                        return Unit.a;
                    case 2:
                        DynamicDetailUpdate dynamicDetailUpdate = (DynamicDetailUpdate) obj;
                        int i12 = DynamicDetailActivity.t;
                        if (dynamicDetailUpdate == null) {
                            return Unit.a;
                        }
                        if (dynamicDetailUpdate.getData().getId() != dynamicDetailActivity.X0()) {
                            return Unit.a;
                        }
                        final DynamicDetailBean dynamicDetailBeanCopy$default = DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null);
                        dynamicDetailActivity.f = dynamicDetailBeanCopy$default;
                        dynamicDetailBeanCopy$default.getClass();
                        ad adVar29 = dynamicDetailActivity.c;
                        if (adVar29 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        DynamicShareRoomView dynamicShareRoomView = adVar29.k;
                        AppCompatImageView appCompatImageView = adVar29.a;
                        AppCompatImageView appCompatImageView2 = adVar29.o;
                        DrawableTextView drawableTextView = adVar29.G;
                        DynamicImageGridView dynamicImageGridView = adVar29.m;
                        ShapeableImageView shapeableImageView = adVar29.s;
                        adVar29.H.setText(dynamicDetailActivity.getString(R.string.dynamic_views, new Object[]{String.valueOf(dynamicDetailBeanCopy$default.getView())}));
                        adVar29.I.setText(dynamicDetailBeanCopy$default);
                        CommonViewExtKt.visible(adVar29.B, false);
                        adVar29.E.setText(dynamicDetailBeanCopy$default.getNick());
                        CommonViewExtKt.visible(adVar29.A, dynamicDetailBeanCopy$default.getUpdateTime() > 0);
                        CommonViewExtKt.visible(adVar29.D, (TextUtils.isEmpty(dynamicDetailBeanCopy$default.getLinkUrl()) || dynamicDetailBeanCopy$default.isBannerPic()) ? false : true);
                        appCompatImageView2.setImageResource(dynamicDetailBeanCopy$default.getGender() == 1 ? R.mipmap.ic_user_info_gender_male : R.mipmap.ic_user_info_gender_female);
                        CommonViewExtKt.visible(appCompatImageView2, dynamicDetailBeanCopy$default.getGender() != 0);
                        a.g(adVar29.t, dynamicDetailBeanCopy$default.getAvatar(), false, 0, 6);
                        AppCompatImageView appCompatImageView3 = adVar29.r;
                        if (TextUtils.isEmpty(dynamicDetailBeanCopy$default.getCountry())) {
                            CommonViewExtKt.setGone(appCompatImageView3);
                        } else {
                            CommonViewExtKt.setVisible(appCompatImageView3);
                            ImgExtKt.loadNationalFlag(appCompatImageView3, dynamicDetailBeanCopy$default.getCountry());
                        }
                        Unit unit = Unit.a;
                        DynamicBannerView dynamicBannerView = adVar29.f;
                        dynamicBannerView.getClass();
                        dynamicBannerView.I(dynamicDetailBeanCopy$default);
                        if (!dynamicDetailBeanCopy$default.isBannerPic()) {
                            DynamicDetailMediaBean media7 = dynamicDetailBeanCopy$default.getMedia();
                            if (media7 == null || (picList2 = media7.getPicList()) == null || picList2.size() != 1) {
                                DynamicDetailMediaBean media8 = dynamicDetailBeanCopy$default.getMedia();
                                if (media8 != null) {
                                    picList = media8.getPicList();
                                    th = null;
                                } else {
                                    picList = null;
                                    th = null;
                                }
                                dynamicImageGridView.e(dynamicDetailBeanCopy$default.getErbanNo(), picList);
                                CommonViewExtKt.setGone(shapeableImageView);
                            } else {
                                CommonViewExtKt.setGone(dynamicImageGridView);
                                CommonViewExtKt.setVisible(shapeableImageView);
                                DynamicDetailMediaBean media9 = dynamicDetailBeanCopy$default.getMedia();
                                if (media9 != null && (picList3 = media9.getPicList()) != null && (dynamicMediaBean = (DynamicMediaBean) CollectionsKt.N(0, picList3)) != null) {
                                    a.k(shapeableImageView, dynamicMediaBean.getMediaUrl(), dynamicMediaBean.getMediaType());
                                }
                            }
                            CommonViewExtKt.visible(appCompatImageView, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                            if (dynamicDetailBeanCopy$default.getFollow()) {
                                i8 = R.drawable.ic_message_title__has_attention;
                            } else {
                                i8 = R.drawable.ic_message_title_attention;
                            }
                            appCompatImageView.setImageResource(i8);
                            TextView textView6 = adVar29.J;
                            LinkedHashMap linkedHashMap6 = com.wooya.mobile.ui.dynamic.utils.a.a;
                            textView6.setText(com.wooya.mobile.ui.dynamic.utils.a.j(dynamicDetailBeanCopy$default.getCreateTime()));
                            location = dynamicDetailBeanCopy$default.getLocation();
                            if (location != null || location.length() == 0) {
                                CommonViewExtKt.setGone(drawableTextView);
                            } else {
                                drawableTextView.setText(dynamicDetailBeanCopy$default.getLocation());
                                CommonViewExtKt.setVisible(drawableTextView);
                            }
                            adVar110 = dynamicDetailActivity.c;
                            if (adVar110 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            ImgExtKt.loadLevel(adVar110.n, dynamicDetailBeanCopy$default.getDynamicLevePic());
                            adVar111 = dynamicDetailActivity.c;
                            if (adVar111 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar111.C.setText(String.valueOf(dynamicDetailBeanCopy$default.getLikeCount()));
                            adVar112 = dynamicDetailActivity.c;
                            if (adVar112 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            AppCompatImageView appCompatImageView9 = adVar112.q;
                            if (dynamicDetailBeanCopy$default.getLikeEd()) {
                                i9 = R.mipmap.ic_dynamic_like2;
                            } else {
                                i9 = R.mipmap.ic_dynamic_like;
                            }
                            appCompatImageView9.setImageResource(i9);
                            adVar113 = dynamicDetailActivity.c;
                            if (adVar113 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar113.h.a(dynamicDetailBeanCopy$default.getTransPondDetail(), dynamicDetailActivity.n);
                            adVar114 = dynamicDetailActivity.c;
                            if (adVar114 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CardView cardView6 = adVar114.y;
                            if (dynamicDetailBeanCopy$default.getInRoom() || dynamicDetailBeanCopy$default.getRoomId() <= 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            CommonViewExtKt.visible(cardView6, z);
                            adVar115 = dynamicDetailActivity.c;
                            if (adVar115 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            DynamicView dynamicView6 = adVar115.e;
                            if (dynamicDetailBeanCopy$default.getInRoom() || dynamicDetailBeanCopy$default.getRoomId() <= 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            dynamicView6.setupDynamicView(z2);
                            adVar116 = dynamicDetailActivity.c;
                            if (adVar116 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CommonViewExtKt.visible(adVar116.F, !dynamicDetailBeanCopy$default.isSupport());
                            adVar117 = dynamicDetailActivity.c;
                            if (adVar117 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar117.l.setOnClickListener(new View.OnClickListener() { // from class: w44
                                public final void onClick(View view) {
                                    DynamicRecentTopicBean shareTopic2;
                                    int i13 = DynamicDetailActivity.t;
                                    DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media10 == null || (shareTopic2 = media10.getShareTopic()) == null) {
                                        return;
                                    }
                                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_topic_page_card_1660);
                                    long id2 = shareTopic2.getId();
                                    String name = shareTopic2.getName();
                                    DynamicDetailActivity dynamicDetailActivity2 = dynamicDetailActivity;
                                    Intent intent = new Intent(dynamicDetailActivity2, DynamicTopicActivity.class);
                                    intent.putExtra("id", id2);
                                    intent.putExtra("topic", name);
                                    dynamicDetailActivity2.startActivity(intent);
                                }
                            });
                            adVar118 = dynamicDetailActivity.c;
                            if (adVar118 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            adVar118.i.setOnClickListener(new View.OnClickListener() { // from class: x44
                                public final void onClick(View view) {
                                    DynamicClubBean shareClub2;
                                    int i13 = DynamicDetailActivity.t;
                                    DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media10 == null || (shareClub2 = media10.getShareClub()) == null) {
                                        return;
                                    }
                                    int i14 = DynamicClubDetailActivity.n;
                                    c42.F(dynamicDetailActivity, shareClub2.getClubId());
                                }
                            });
                            adVar119 = dynamicDetailActivity.c;
                            if (adVar119 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            CommonViewExtKt.visible(adVar119.p, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                            adVar1110 = dynamicDetailActivity.c;
                            if (adVar1110 != null) {
                                Intrinsics.h((String) r8);
                                throw th;
                            }
                            DynamicClubMiniTagView dynamicClubMiniTagView6 = adVar1110.d;
                            dynamicClubMiniTagView6.getClass();
                            dynamicClubMiniTagView6.I(dynamicDetailBeanCopy$default.getClub());
                            if (dynamicDetailActivity.o) {
                                dynamicDetailActivity.o = false;
                                media = dynamicDetailBeanCopy$default.getMedia();
                                if (media != null) {
                                    thValueOf = Integer.valueOf(media.getSafeMediaType());
                                } else {
                                    thValueOf = th;
                                }
                                companion2 = DynamicDetailMediaBean.Companion;
                                int type_room6 = companion2.getTYPE_ROOM();
                                if (thValueOf == null && thValueOf.intValue() == type_room6) {
                                    dynamicShareRoomView.getClass();
                                    media6 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media6 != null) {
                                        shareRoom = media6.getShareRoom();
                                    } else {
                                        shareRoom = th;
                                    }
                                    dynamicShareRoomView.I(shareRoom);
                                } else {
                                    int type_topic6 = companion2.getTYPE_TOPIC();
                                    if (thValueOf == null && thValueOf.intValue() == type_topic6) {
                                        DynamicShareTopicView dynamicShareTopicView6 = adVar29.l;
                                        dynamicShareTopicView6.getClass();
                                        media5 = dynamicDetailBeanCopy$default.getMedia();
                                        if (media5 != null) {
                                            shareTopic = media5.getShareTopic();
                                        } else {
                                            shareTopic = th;
                                        }
                                        DynamicShareTopicView.I(dynamicShareTopicView6, shareTopic);
                                    } else {
                                        int type_club6 = companion2.getTYPE_CLUB();
                                        if (thValueOf == null && thValueOf.intValue() == type_club6) {
                                            DynamicShareClubView dynamicShareClubView6 = adVar29.i;
                                            dynamicShareClubView6.getClass();
                                            media4 = dynamicDetailBeanCopy$default.getMedia();
                                            if (media4 != null) {
                                                shareClub = media4.getShareClub();
                                            } else {
                                                shareClub = th;
                                            }
                                            dynamicShareClubView6.I(shareClub);
                                        } else {
                                            int type_family6 = companion2.getTYPE_FAMILY();
                                            if (thValueOf == null && thValueOf.intValue() == type_family6) {
                                                media3 = dynamicDetailBeanCopy$default.getMedia();
                                                if (media3 != null && (familyShareData = media3.getFamilyShareData()) != null) {
                                                    adVar29.j.I(familyShareData.getFamilyId(), familyShareData.getFamilyLogo(), familyShareData.getFamilyName(), familyShareData.getCountryIcon(), familyShareData.getPowerLevel());
                                                }
                                            } else {
                                                int type_video6 = companion2.getTYPE_VIDEO();
                                                if (thValueOf == null && thValueOf.intValue() == type_video6) {
                                                    adVar1111 = dynamicDetailActivity.c;
                                                    if (adVar1111 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    CommonViewExtKt.setVisible(adVar1111.K);
                                                    adVar1112 = dynamicDetailActivity.c;
                                                    if (adVar1112 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    adVar1112.K.setAutoStart(true);
                                                    media2 = dynamicDetailBeanCopy$default.getMedia();
                                                    if (media2 != null && (videoList = media2.getVideoList()) != null && (dynamicMediaBean2 = (DynamicMediaBean) CollectionsKt.N(0, videoList)) != null) {
                                                        if (dynamicMediaBean2.getWidth() > dynamicMediaBean2.getHeight()) {
                                                            adVar1115 = dynamicDetailActivity.c;
                                                            if (adVar1115 != null) {
                                                                Intrinsics.h((String) r8);
                                                                throw th;
                                                            }
                                                            layoutParams = adVar1115.K.getLayoutParams();
                                                            layoutParams.width = -1;
                                                            adVar1116 = dynamicDetailActivity.c;
                                                            if (adVar1116 != null) {
                                                                Intrinsics.h((String) r8);
                                                                throw th;
                                                            }
                                                            adVar1116.K.setLayoutParams(layoutParams);
                                                        }
                                                        adVar1113 = dynamicDetailActivity.c;
                                                        if (adVar1113 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        adVar1113.K.g.f.setResizeMode(4);
                                                        if (dynamicDetailActivity.p == null) {
                                                            dynamicDetailActivity.p = new kl4(dynamicDetailActivity).a();
                                                        }
                                                        adVar1114 = dynamicDetailActivity.c;
                                                        if (adVar1114 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        VideoPlayerView videoPlayerView6 = adVar1114.K;
                                                        videoPlayerView6.getClass();
                                                        am4 am4Var6 = dynamicDetailActivity.p;
                                                        am4Var6.getClass();
                                                        dynamicMediaBean2.getExtData();
                                                        videoPlayerView6.k(am4Var6, dynamicMediaBean2.getMediaUrl(), dynamicMediaBean2.getWidth(), dynamicMediaBean2.getHeight(), 0L);
                                                    }
                                                } else {
                                                    dynamicShareRoomView.getClass();
                                                    dynamicShareRoomView.I(th);
                                                }
                                            }
                                        }
                                    }
                                }
                                arrayList = new ArrayList(3);
                                arrayList.add(new TabInfo(0, dynamicDetailActivity.getString(R.string.dynamic_tab_like)));
                                arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_comment)));
                                arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_gift)));
                                arrayList2 = new ArrayList(3);
                                fragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f0");
                                if (fragmentE == null) {
                                    Bundle bundleH11 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0()))});
                                    Fragment dynamicLikeListFragment6 = new DynamicLikeListFragment();
                                    dynamicLikeListFragment6.setArguments(bundleH11);
                                    fragmentE = dynamicLikeListFragment6;
                                }
                                arrayList2.add(fragmentE);
                                dynamicCommentListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f1");
                                if (dynamicCommentListFragmentE == null) {
                                    Bundle bundleH12 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0())), new Pair("uid", Long.valueOf(dynamicDetailBeanCopy$default.getUid())), new Pair("showInput", Boolean.FALSE)});
                                    dynamicCommentListFragmentE = new DynamicCommentListFragment();
                                    dynamicCommentListFragmentE.setArguments(bundleH12);
                                }
                                arrayList2.add(dynamicCommentListFragmentE);
                                dynamicGiftListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f2");
                                if (dynamicGiftListFragmentE == null) {
                                    long jX5 = dynamicDetailActivity.X0();
                                    dynamicGiftListFragmentE = new DynamicGiftListFragment();
                                    Bundle bundle7 = new Bundle();
                                    bundle7.putLong("id", jX5);
                                    dynamicGiftListFragmentE.setArguments(bundle7);
                                }
                                arrayList2.add(dynamicGiftListFragmentE);
                                adVar1117 = dynamicDetailActivity.c;
                                if (adVar1117 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                MagicIndicator magicIndicator6 = adVar1117.w;
                                r82 r82Var6 = new r82(dynamicDetailActivity);
                                o82 o82Var6 = new o82((List) arrayList);
                                o82Var6.l = dynamicDetailActivity;
                                o82Var6.d = R.color.color_999999;
                                o82Var6.f = R.color.color_FFFF5E54;
                                o82Var6.e = R.color.color_FFFF5E54;
                                o82Var6.k = Typeface.DEFAULT_BOLD;
                                r82Var6.setAdjustMode(false);
                                o82Var6.c = 12.0f;
                                o82Var6.g = 13.0f;
                                o82Var6.j = 14;
                                r82Var6.setAdapter(o82Var6);
                                magicIndicator6.setNavigator(r82Var6);
                                adVar1118 = dynamicDetailActivity.c;
                                if (adVar1118 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                ViewPager2 viewPager7 = adVar1118.L;
                                viewPager7.setAdapter(new mv0(dynamicDetailActivity.getSupportFragmentManager(), arrayList2, dynamicDetailActivity.getLifecycle()));
                                viewPager7.setOffscreenPageLimit(arrayList2.size());
                                adVar25 = dynamicDetailActivity.c;
                                if (adVar25 != null) {
                                    Intrinsics.h((String) r8);
                                    throw null;
                                }
                                iee.b(adVar25.w, adVar25.L);
                                adVar26 = dynamicDetailActivity.c;
                                if (adVar26 != null) {
                                    Intrinsics.h("binding");
                                    throw null;
                                }
                                adVar26.L.setCurrentItem(1, false);
                            }
                            return Unit.a;
                        }
                        CommonViewExtKt.setGone(dynamicImageGridView);
                        CommonViewExtKt.setGone(shapeableImageView);
                        th = null;
                        CommonViewExtKt.visible(appCompatImageView, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                        if (dynamicDetailBeanCopy$default.getFollow()) {
                            i8 = R.drawable.ic_message_title_attention;
                        } else {
                            i8 = R.drawable.ic_message_title__has_attention;
                        }
                        appCompatImageView.setImageResource(i8);
                        TextView textView7 = adVar29.J;
                        LinkedHashMap linkedHashMap7 = com.wooya.mobile.ui.dynamic.utils.a.a;
                        textView7.setText(com.wooya.mobile.ui.dynamic.utils.a.j(dynamicDetailBeanCopy$default.getCreateTime()));
                        location = dynamicDetailBeanCopy$default.getLocation();
                        if (location != null) {
                            CommonViewExtKt.setGone(drawableTextView);
                        } else {
                            CommonViewExtKt.setGone(drawableTextView);
                        }
                        adVar110 = dynamicDetailActivity.c;
                        if (adVar110 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        ImgExtKt.loadLevel(adVar110.n, dynamicDetailBeanCopy$default.getDynamicLevePic());
                        adVar111 = dynamicDetailActivity.c;
                        if (adVar111 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar111.C.setText(String.valueOf(dynamicDetailBeanCopy$default.getLikeCount()));
                        adVar112 = dynamicDetailActivity.c;
                        if (adVar112 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        AppCompatImageView appCompatImageView10 = adVar112.q;
                        if (dynamicDetailBeanCopy$default.getLikeEd()) {
                            i9 = R.mipmap.ic_dynamic_like2;
                        } else {
                            i9 = R.mipmap.ic_dynamic_like;
                        }
                        appCompatImageView10.setImageResource(i9);
                        adVar113 = dynamicDetailActivity.c;
                        if (adVar113 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar113.h.a(dynamicDetailBeanCopy$default.getTransPondDetail(), dynamicDetailActivity.n);
                        adVar114 = dynamicDetailActivity.c;
                        if (adVar114 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CardView cardView7 = adVar114.y;
                        if (dynamicDetailBeanCopy$default.getInRoom()) {
                            z = false;
                        } else {
                            z = false;
                        }
                        CommonViewExtKt.visible(cardView7, z);
                        adVar115 = dynamicDetailActivity.c;
                        if (adVar115 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        DynamicView dynamicView7 = adVar115.e;
                        if (dynamicDetailBeanCopy$default.getInRoom()) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        dynamicView7.setupDynamicView(z2);
                        adVar116 = dynamicDetailActivity.c;
                        if (adVar116 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CommonViewExtKt.visible(adVar116.F, !dynamicDetailBeanCopy$default.isSupport());
                        adVar117 = dynamicDetailActivity.c;
                        if (adVar117 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar117.l.setOnClickListener(new View.OnClickListener() { // from class: w44
                            public final void onClick(View view) {
                                DynamicRecentTopicBean shareTopic2;
                                int i13 = DynamicDetailActivity.t;
                                DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                if (media10 == null || (shareTopic2 = media10.getShareTopic()) == null) {
                                    return;
                                }
                                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_topic_page_card_1660);
                                long id2 = shareTopic2.getId();
                                String name = shareTopic2.getName();
                                DynamicDetailActivity dynamicDetailActivity2 = dynamicDetailActivity;
                                Intent intent = new Intent(dynamicDetailActivity2, DynamicTopicActivity.class);
                                intent.putExtra("id", id2);
                                intent.putExtra("topic", name);
                                dynamicDetailActivity2.startActivity(intent);
                            }
                        });
                        adVar118 = dynamicDetailActivity.c;
                        if (adVar118 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        adVar118.i.setOnClickListener(new View.OnClickListener() { // from class: x44
                            public final void onClick(View view) {
                                DynamicClubBean shareClub2;
                                int i13 = DynamicDetailActivity.t;
                                DynamicDetailMediaBean media10 = dynamicDetailBeanCopy$default.getMedia();
                                if (media10 == null || (shareClub2 = media10.getShareClub()) == null) {
                                    return;
                                }
                                int i14 = DynamicClubDetailActivity.n;
                                c42.F(dynamicDetailActivity, shareClub2.getClubId());
                            }
                        });
                        adVar119 = dynamicDetailActivity.c;
                        if (adVar119 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        CommonViewExtKt.visible(adVar119.p, !dynamicDetailActivity.getMvpPresenter().isMyself(dynamicDetailBeanCopy$default.getUid()));
                        adVar1110 = dynamicDetailActivity.c;
                        if (adVar1110 != null) {
                            Intrinsics.h((String) r8);
                            throw th;
                        }
                        DynamicClubMiniTagView dynamicClubMiniTagView7 = adVar1110.d;
                        dynamicClubMiniTagView7.getClass();
                        dynamicClubMiniTagView7.I(dynamicDetailBeanCopy$default.getClub());
                        if (dynamicDetailActivity.o) {
                            dynamicDetailActivity.o = false;
                            media = dynamicDetailBeanCopy$default.getMedia();
                            if (media != null) {
                                thValueOf = Integer.valueOf(media.getSafeMediaType());
                            } else {
                                thValueOf = th;
                            }
                            companion2 = DynamicDetailMediaBean.Companion;
                            int type_room7 = companion2.getTYPE_ROOM();
                            if (thValueOf == null) {
                                int type_topic7 = companion2.getTYPE_TOPIC();
                                if (thValueOf == null) {
                                    int type_club7 = companion2.getTYPE_CLUB();
                                    if (thValueOf == null) {
                                        int type_family7 = companion2.getTYPE_FAMILY();
                                        if (thValueOf == null) {
                                            int type_video7 = companion2.getTYPE_VIDEO();
                                            if (thValueOf == null) {
                                                dynamicShareRoomView.getClass();
                                                dynamicShareRoomView.I(th);
                                            } else {
                                                adVar1111 = dynamicDetailActivity.c;
                                                if (adVar1111 != null) {
                                                    Intrinsics.h((String) r8);
                                                    throw th;
                                                }
                                                CommonViewExtKt.setVisible(adVar1111.K);
                                                adVar1112 = dynamicDetailActivity.c;
                                                if (adVar1112 != null) {
                                                    Intrinsics.h((String) r8);
                                                    throw th;
                                                }
                                                adVar1112.K.setAutoStart(true);
                                                media2 = dynamicDetailBeanCopy$default.getMedia();
                                                if (media2 != null) {
                                                    if (dynamicMediaBean2.getWidth() > dynamicMediaBean2.getHeight()) {
                                                        adVar1115 = dynamicDetailActivity.c;
                                                        if (adVar1115 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        layoutParams = adVar1115.K.getLayoutParams();
                                                        layoutParams.width = -1;
                                                        adVar1116 = dynamicDetailActivity.c;
                                                        if (adVar1116 != null) {
                                                            Intrinsics.h((String) r8);
                                                            throw th;
                                                        }
                                                        adVar1116.K.setLayoutParams(layoutParams);
                                                    }
                                                    adVar1113 = dynamicDetailActivity.c;
                                                    if (adVar1113 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    adVar1113.K.g.f.setResizeMode(4);
                                                    if (dynamicDetailActivity.p == null) {
                                                        dynamicDetailActivity.p = new kl4(dynamicDetailActivity).a();
                                                    }
                                                    adVar1114 = dynamicDetailActivity.c;
                                                    if (adVar1114 != null) {
                                                        Intrinsics.h((String) r8);
                                                        throw th;
                                                    }
                                                    VideoPlayerView videoPlayerView7 = adVar1114.K;
                                                    videoPlayerView7.getClass();
                                                    am4 am4Var7 = dynamicDetailActivity.p;
                                                    am4Var7.getClass();
                                                    dynamicMediaBean2.getExtData();
                                                    videoPlayerView7.k(am4Var7, dynamicMediaBean2.getMediaUrl(), dynamicMediaBean2.getWidth(), dynamicMediaBean2.getHeight(), 0L);
                                                }
                                            }
                                        } else {
                                            media3 = dynamicDetailBeanCopy$default.getMedia();
                                            if (media3 != null) {
                                                adVar29.j.I(familyShareData.getFamilyId(), familyShareData.getFamilyLogo(), familyShareData.getFamilyName(), familyShareData.getCountryIcon(), familyShareData.getPowerLevel());
                                            }
                                        }
                                    } else {
                                        DynamicShareClubView dynamicShareClubView7 = adVar29.i;
                                        dynamicShareClubView7.getClass();
                                        media4 = dynamicDetailBeanCopy$default.getMedia();
                                        if (media4 != null) {
                                            shareClub = media4.getShareClub();
                                        } else {
                                            shareClub = th;
                                        }
                                        dynamicShareClubView7.I(shareClub);
                                    }
                                } else {
                                    DynamicShareTopicView dynamicShareTopicView7 = adVar29.l;
                                    dynamicShareTopicView7.getClass();
                                    media5 = dynamicDetailBeanCopy$default.getMedia();
                                    if (media5 != null) {
                                        shareTopic = media5.getShareTopic();
                                    } else {
                                        shareTopic = th;
                                    }
                                    DynamicShareTopicView.I(dynamicShareTopicView7, shareTopic);
                                }
                            } else {
                                dynamicShareRoomView.getClass();
                                media6 = dynamicDetailBeanCopy$default.getMedia();
                                if (media6 != null) {
                                    shareRoom = media6.getShareRoom();
                                } else {
                                    shareRoom = th;
                                }
                                dynamicShareRoomView.I(shareRoom);
                            }
                            arrayList = new ArrayList(3);
                            arrayList.add(new TabInfo(0, dynamicDetailActivity.getString(R.string.dynamic_tab_like)));
                            arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_comment)));
                            arrayList.add(new TabInfo(1, dynamicDetailActivity.getString(R.string.dynamic_tab_gift)));
                            arrayList2 = new ArrayList(3);
                            fragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f0");
                            if (fragmentE == null) {
                                Bundle bundleH13 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0()))});
                                Fragment dynamicLikeListFragment7 = new DynamicLikeListFragment();
                                dynamicLikeListFragment7.setArguments(bundleH13);
                                fragmentE = dynamicLikeListFragment7;
                            }
                            arrayList2.add(fragmentE);
                            dynamicCommentListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f1");
                            if (dynamicCommentListFragmentE == null) {
                                Bundle bundleH14 = ep.h(new Pair[]{new Pair("id", Long.valueOf(dynamicDetailActivity.X0())), new Pair("uid", Long.valueOf(dynamicDetailBeanCopy$default.getUid())), new Pair("showInput", Boolean.FALSE)});
                                dynamicCommentListFragmentE = new DynamicCommentListFragment();
                                dynamicCommentListFragmentE.setArguments(bundleH14);
                            }
                            arrayList2.add(dynamicCommentListFragmentE);
                            dynamicGiftListFragmentE = dynamicDetailActivity.getSupportFragmentManager().E("f2");
                            if (dynamicGiftListFragmentE == null) {
                                long jX6 = dynamicDetailActivity.X0();
                                dynamicGiftListFragmentE = new DynamicGiftListFragment();
                                Bundle bundle8 = new Bundle();
                                bundle8.putLong("id", jX6);
                                dynamicGiftListFragmentE.setArguments(bundle8);
                            }
                            arrayList2.add(dynamicGiftListFragmentE);
                            adVar1117 = dynamicDetailActivity.c;
                            if (adVar1117 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            MagicIndicator magicIndicator7 = adVar1117.w;
                            r82 r82Var7 = new r82(dynamicDetailActivity);
                            o82 o82Var7 = new o82((List) arrayList);
                            o82Var7.l = dynamicDetailActivity;
                            o82Var7.d = R.color.color_999999;
                            o82Var7.f = R.color.color_FFFF5E54;
                            o82Var7.e = R.color.color_FFFF5E54;
                            o82Var7.k = Typeface.DEFAULT_BOLD;
                            r82Var7.setAdjustMode(false);
                            o82Var7.c = 12.0f;
                            o82Var7.g = 13.0f;
                            o82Var7.j = 14;
                            r82Var7.setAdapter(o82Var7);
                            magicIndicator7.setNavigator(r82Var7);
                            adVar1118 = dynamicDetailActivity.c;
                            if (adVar1118 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            ViewPager2 viewPager8 = adVar1118.L;
                            viewPager8.setAdapter(new mv0(dynamicDetailActivity.getSupportFragmentManager(), arrayList2, dynamicDetailActivity.getLifecycle()));
                            viewPager8.setOffscreenPageLimit(arrayList2.size());
                            adVar25 = dynamicDetailActivity.c;
                            if (adVar25 != null) {
                                Intrinsics.h((String) r8);
                                throw null;
                            }
                            iee.b(adVar25.w, adVar25.L);
                            adVar26 = dynamicDetailActivity.c;
                            if (adVar26 != null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            adVar26.L.setCurrentItem(1, false);
                        }
                        return Unit.a;
                    case 3:
                        DynamicGiftUserUpdate dynamicGiftUserUpdate = (DynamicGiftUserUpdate) obj;
                        int i13 = DynamicDetailActivity.t;
                        if (dynamicGiftUserUpdate == null || dynamicDetailActivity.X0() != dynamicGiftUserUpdate.getId()) {
                            return Unit.a;
                        }
                        DynamicGiftUserBean data = dynamicGiftUserUpdate.getData();
                        if (data == null) {
                            return Unit.a;
                        }
                        if (DemoCache.getDynamicGiftEffect(fo2.c(IAuthCore.class).getCurrentUid())) {
                            ad adVar210 = dynamicDetailActivity.c;
                            if (adVar210 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            DynamicBarrageView dynamicBarrageView2 = adVar210.g;
                            dynamicBarrageView2.getClass();
                            dynamicBarrageView2.a(data);
                        }
                        return Unit.a;
                    case 4:
                        long jLongValue = ((Long) obj).longValue();
                        int i14 = DynamicDetailActivity.t;
                        Intent intent = new Intent(dynamicDetailActivity, UserInfoActivity.class);
                        intent.putExtra("USER_ID", jLongValue);
                        dynamicDetailActivity.startActivity(intent);
                        return Unit.a;
                    default:
                        int i15 = DynamicDetailActivity.t;
                        ((View) obj).getClass();
                        DynamicDetailBean dynamicDetailBean8 = dynamicDetailActivity.f;
                        if (dynamicDetailBean8 != null && (club2 = dynamicDetailBean8.getClub()) != null && club2.getClubId() > 0) {
                            int i16 = DynamicClubDetailActivity.n;
                            c42.F(dynamicDetailActivity, club2.getClubId());
                        }
                        return Unit.a;
                }
            }
        });
    }

    public final void onDestroy() {
        ad adVar = this.c;
        if (adVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar.I.d();
        ad adVar2 = this.c;
        if (adVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        adVar2.K.g();
        am4 am4Var = this.p;
        if (am4Var != null) {
            am4Var.U1();
        }
        super.onDestroy();
    }

    public final void onPause() {
        super.onPause();
        ad adVar = this.c;
        if (adVar != null) {
            adVar.K.j();
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onPraise(String str) {
        DynamicDetailBean transPondDetail;
        DynamicDetailBean transPondDetail2;
        str.getClass();
        DynamicDetailBean dynamicDetailBean = this.f;
        if (str.equals(dynamicDetailBean != null ? String.valueOf(dynamicDetailBean.getUid()) : null)) {
            if (this.m) {
                this.m = false;
                SingleToastUtil.showToast(R.string.pay_attention_success);
            }
            DynamicDetailBean dynamicDetailBean2 = this.f;
            if (dynamicDetailBean2 != null) {
                dynamicDetailBean2.setFollow(true);
            }
            ad adVar = this.c;
            if (adVar == null) {
                Intrinsics.h("binding");
                throw null;
            }
            adVar.a.setImageResource(R.drawable.ic_message_title__has_attention);
        }
        DynamicDetailBean dynamicDetailBean3 = this.f;
        if (str.equals((dynamicDetailBean3 == null || (transPondDetail2 = dynamicDetailBean3.getTransPondDetail()) == null) ? null : String.valueOf(transPondDetail2.getUid()))) {
            DynamicDetailBean dynamicDetailBean4 = this.f;
            if (dynamicDetailBean4 != null && (transPondDetail = dynamicDetailBean4.getTransPondDetail()) != null) {
                transPondDetail.setFollow(true);
            }
            ad adVar2 = this.c;
            if (adVar2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DynamicForwardView dynamicForwardView = adVar2.h;
            DynamicDetailBean dynamicDetailBean5 = this.f;
            dynamicForwardView.a(dynamicDetailBean5 != null ? dynamicDetailBean5.getTransPondDetail() : null, this.n);
            if (this.m) {
                this.m = false;
                SingleToastUtil.showToast(R.string.pay_attention_success);
            }
        }
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onPraiseFaith(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.m = false;
    }

    public final void onResume() {
        super.onResume();
        if (this.s) {
            ad adVar = this.c;
            if (adVar != null) {
                adVar.K.l();
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
    }

    @Override // defpackage.j56
    public final void V5() {
    }

    @Override // defpackage.j56
    public final void g6() {
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
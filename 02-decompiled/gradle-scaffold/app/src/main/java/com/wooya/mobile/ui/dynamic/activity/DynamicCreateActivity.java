package com.wooya.mobile.ui.dynamic.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.jph.takephoto.app.TakePhotoMvpActivity;
import com.jph.takephoto.model.TImage;
import com.jph.takephoto.model.TResult;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.library_utils.storage.StorageType;
import com.juxiao.library_utils.storage.StorageUtil;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.dynamic.DynamicCreateData;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailBean;
import com.tongdaxing.xchat_core.dynamic.DynamicH5ShareImageData;
import com.tongdaxing.xchat_core.dynamic.DynamicLocalImageData;
import com.tongdaxing.xchat_core.dynamic.DynamicLocalVideoData;
import com.tongdaxing.xchat_core.dynamic.DynamicRecentTopicBean;
import com.tongdaxing.xchat_core.dynamic.DynamicShareRoomBean;
import com.tongdaxing.xchat_core.dynamic.DynamicUserActShareBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.ThrottleClickWrapperImpl;
import com.tongdaxing.xchat_core.family.FamilyShareDataBean;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.roomdb.AppDatabase;
import com.tongdaxing.xchat_core.roomdb.DynamicDao;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.user.core.version.VersionsCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_core.utils.LocationUtils;
import com.tongdaxing.xchat_framework.util.util.FileUtils;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.club.activity.DynamicClubDetailActivity;
import com.wooya.mobile.ui.club.view.DynamicClubMiniTagView;
import com.wooya.mobile.ui.dynamic.activity.DynamicAtListActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicSeeSelectActivity;
import com.wooya.mobile.ui.dynamic.activity.RecordDynamicVideoActivity;
import com.wooya.mobile.ui.dynamic.activity.b;
import com.wooya.mobile.ui.dynamic.adapter.CreateDynamicImageAdapter;
import com.wooya.mobile.ui.dynamic.d;
import com.wooya.mobile.ui.dynamic.dialog.DynamicSketchSaveDialog;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.dynamic.utils.a;
import com.wooya.mobile.ui.dynamic.view.DynamicBannerView;
import com.wooya.mobile.ui.dynamic.view.DynamicEditView;
import com.wooya.mobile.ui.dynamic.view.DynamicEmojiView;
import com.wooya.mobile.ui.dynamic.view.DynamicShareRoomView;
import com.wooya.mobile.ui.dynamic.view.DynamicShareTopicView;
import com.wooya.mobile.ui.widget.view.VideoPlayerView;
import defpackage.d64;
import defpackage.g34;
import defpackage.h34;
import defpackage.i34;
import defpackage.j34;
import defpackage.j56;
import defpackage.sb;
import defpackage.tf0;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: currentUid
 */
public final class DynamicCreateActivity extends TakePhotoMvpActivity<j56, DynamicPresenter> implements j56, LocationUtils.OnLocationChangedListener {
    public static final /* synthetic */ int J = 0;
    public ug A;
    public ug B;
    public int C;
    public final ug E;
    public final ug F;
    public final ug G;
    public final py2 H;
    public LocationUtils I;
    public sb c;
    public am4 d;
    public final ta7 f;
    public final ta7 g;
    public final ta7 y;
    public DynamicCreateData e = new DynamicCreateData();
    public final ta7 h = kotlin.a.b(new g34(this, 5));
    public final ta7 i = kotlin.a.b(new g34(this, 6));
    public final ta7 j = kotlin.a.b(new g34(this, 7));
    public final ta7 k = kotlin.a.b(new g34(this, 9));
    public final ta7 l = kotlin.a.b(new g34(this, 10));
    public final ta7 m = kotlin.a.b(new g34(this, 11));
    public final ta7 n = kotlin.a.b(new g34(this, 12));
    public final ta7 o = kotlin.a.b(new g34(this, 13));
    public final ta7 p = kotlin.a.b(new g34(this, 8));
    public final ta7 q = kotlin.a.b(new g34(this, 14));
    public final ta7 r = kotlin.a.b(new g34(this, 16));
    public final ta7 s = kotlin.a.b(new g34(this, 17));
    public final ta7 t = kotlin.a.b(new g34(this, 18));
    public final ta7 u = kotlin.a.b(new g34(this, 19));
    public final ta7 v = kotlin.a.b(new g34(this, 20));
    public final ta7 w = kotlin.a.b(new g34(this, 21));
    public final ta7 x = kotlin.a.b(new g34(this, 22));
    public final ta7 z = kotlin.a.b(new g34(this, 3));
    public final ta7 D = kotlin.a.b(new g34(this, 4));

        @m43(c = "com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity$onCreate$22", f = "DynamicCreateActivity.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass22 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

                @m43(c = "com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity$onCreate$22$1", f = "DynamicCreateActivity.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ DynamicCreateActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DynamicCreateActivity dynamicCreateActivity, in2<? super AnonymousClass1> in2Var) {
                super(2, in2Var);
                this.this$0 = dynamicCreateActivity;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new AnonymousClass1(this.this$0, in2Var);
            }

            public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
                return create(np2Var, in2Var).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                DynamicCreateActivity dynamicCreateActivity = this.this$0;
                int i = DynamicCreateActivity.J;
                dynamicCreateActivity.Q1();
                return Unit.a;
            }
        }

        public AnonymousClass22(in2<? super AnonymousClass22> in2Var) {
            super(2, in2Var);
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            AnonymousClass22 anonymousClass22 = DynamicCreateActivity.this.new AnonymousClass22(in2Var);
            anonymousClass22.L$0 = obj;
            return anonymousClass22;
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            np2 np2Var = (np2) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                l10.k("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            try {
                DynamicDao dynamicDao = AppDatabase.Companion.getDatabase().dynamicDao();
                long currentUid = fo2.c(IAuthCore.class).getCurrentUid();
                DynamicCreateActivity dynamicCreateActivity = DynamicCreateActivity.this;
                int i = DynamicCreateActivity.J;
                DynamicCreateData dynamicCreateData = (DynamicCreateData) JsonParser.parseJsonObject(dynamicDao.getAsync(currentUid, ((Number) dynamicCreateActivity.h.getValue()).longValue()).getData(), DynamicCreateData.class);
                DynamicCreateActivity dynamicCreateActivity2 = DynamicCreateActivity.this;
                if (dynamicCreateData != null) {
                    dynamicCreateActivity2.e = dynamicCreateData;
                    CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new AnonymousClass1(dynamicCreateActivity2, null), 1, (Object) null);
                } else {
                    dynamicCreateActivity2.e.setLocalId(System.currentTimeMillis());
                }
            } catch (Exception unused) {
                DynamicCreateActivity.this.e.setLocalId(System.currentTimeMillis());
            }
            return Unit.a;
        }
    }

    public DynamicCreateActivity() {
        int i = 0;
        this.f = kotlin.a.b(new g34(this, i));
        int i2 = 2;
        this.g = kotlin.a.b(new g34(this, i2));
        int i3 = 1;
        this.y = kotlin.a.b(new g34(this, i3));
        this.E = registerForActivityResult(new tg(1), new h34(this, i));
        this.F = registerForActivityResult(new tg(1), new h34(this, i3));
        this.G = registerForActivityResult(new tg(1), new h34(this, i2));
        py2 py2Var = new py2();
        py2Var.a = 9;
        this.H = py2Var;
    }

    public static final void B1(DynamicCreateActivity dynamicCreateActivity, View view, WindowInsets windowInsets) {
        view.getClass();
        windowInsets.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            int i = windowInsets.getInsets(WindowInsets.Type.ime()).bottom;
            if (i > 0) {
                dynamicCreateActivity.C = i;
                sb sbVar = dynamicCreateActivity.c;
                if (sbVar == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                DynamicEmojiView dynamicEmojiView = sbVar.k;
                dynamicEmojiView.getClass();
                CommonViewExtKt.setGone(dynamicEmojiView);
                dynamicEmojiView.e = false;
                sb sbVar2 = dynamicCreateActivity.c;
                if (sbVar2 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                sbVar2.g.setAutoShowKeyBord(false);
            }
            sb sbVar3 = dynamicCreateActivity.c;
            if (sbVar3 != null) {
                sbVar3.m.setPadding(0, 0, 0, i);
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
    }

    public final void G1() {
        if (this.e.hasData()) {
            d1(true);
        } else {
            d1(false);
        }
    }

    public final void L1() {
        ArrayList imgs = this.e.getImgs();
        ArrayList arrayList = new ArrayList();
        for (Object obj : imgs) {
            if (!TextUtils.isEmpty(((DynamicLocalImageData) obj).getLocalUri())) {
                arrayList.add(obj);
            }
        }
        int size = 9 - arrayList.size();
        this.H.a = size;
        pg pgVar = pg.a;
        if (size == 1) {
            ug ugVar = this.B;
            if (ugVar != null) {
                ugVar.a(pia.i(pgVar));
                return;
            }
            return;
        }
        ug ugVar2 = this.A;
        if (ugVar2 != null) {
            ugVar2.a(pia.i(pgVar));
        }
    }

    public final void M1(boolean z) {
        sb sbVar = this.c;
        if (sbVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(sbVar.w, z);
        sb sbVar2 = this.c;
        if (sbVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(sbVar2.G, z);
        sb sbVar3 = this.c;
        if (sbVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(sbVar3.A, z);
        sb sbVar4 = this.c;
        if (sbVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(sbVar4.F, z);
        sb sbVar5 = this.c;
        if (sbVar5 != null) {
            CommonViewExtKt.visible(sbVar5.B, z);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void P1() {
        ug ugVar = this.B;
        if (ugVar != null) {
            ugVar.a(pia.i(qg.a));
        }
    }

    public final void Q1() {
        sb sbVar = this.c;
        if (sbVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        DynamicEditView dynamicEditView = sbVar.g;
        DynamicCreateData dynamicCreateData = this.e;
        dynamicEditView.i(dynamicCreateData, dynamicCreateData.getShareId() == 0);
        o1().setNewData(this.e.getImgs());
        if (!TextUtils.isEmpty(this.e.getLocation())) {
            sb sbVar2 = this.c;
            if (sbVar2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar2.E.setText(this.e.getLocation());
            sb sbVar3 = this.c;
            if (sbVar3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.visible(sbVar3.u, true);
        }
        long shareId = this.e.getShareId();
        sb sbVar4 = this.c;
        if (shareId > 0) {
            if (sbVar4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sbVar4.I);
            sb sbVar5 = this.c;
            if (sbVar5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DrawableTextView drawableTextView = sbVar5.I;
            int shareContentType = this.e.getShareContentType();
            int type_content_img = DynamicCreateData.Companion.getTYPE_CONTENT_IMG();
            DynamicCreateData dynamicCreateData2 = this.e;
            drawableTextView.setText(shareContentType == type_content_img ? getString(R.string.at_username_share, new Object[]{dynamicCreateData2.getShareUserName(), getString(R.string.forward_the_picture)}) : getString(R.string.at_username_share, new Object[]{dynamicCreateData2.getShareUserName(), this.e.getShareContent()}));
            sb sbVar6 = this.c;
            if (sbVar6 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar6.v.setEnabled(false);
            sb sbVar7 = this.c;
            if (sbVar7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar7.s.setEnabled(false);
            sb sbVar8 = this.c;
            if (sbVar8 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(sbVar8.D);
        } else {
            if (sbVar4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(sbVar4.I);
        }
        if (this.e.getShareRoom() != null) {
            sb sbVar9 = this.c;
            if (sbVar9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sbVar9.C);
            sb sbVar10 = this.c;
            if (sbVar10 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DynamicShareRoomView dynamicShareRoomView = sbVar10.C;
            dynamicShareRoomView.getClass();
            dynamicShareRoomView.I(this.e.getShareRoom());
            sb sbVar11 = this.c;
            if (sbVar11 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar11.v.setEnabled(false);
            sb sbVar12 = this.c;
            if (sbVar12 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar12.s.setEnabled(false);
            sb sbVar13 = this.c;
            if (sbVar13 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(sbVar13.D);
            sb sbVar14 = this.c;
            if (sbVar14 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DynamicEditView dynamicEditView2 = sbVar14.g;
            dynamicEditView2.getClass();
            dynamicEditView2.i(this.e, true);
        }
        if (this.e.getShareTopic() != null) {
            sb sbVar15 = this.c;
            if (sbVar15 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sbVar15.j);
            sb sbVar16 = this.c;
            if (sbVar16 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DynamicShareTopicView dynamicShareTopicView = sbVar16.j;
            dynamicShareTopicView.getClass();
            DynamicShareTopicView.I(dynamicShareTopicView, this.e.getShareTopic());
            sb sbVar17 = this.c;
            if (sbVar17 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar17.v.setEnabled(false);
            sb sbVar18 = this.c;
            if (sbVar18 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar18.s.setEnabled(false);
            sb sbVar19 = this.c;
            if (sbVar19 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(sbVar19.D);
            sb sbVar20 = this.c;
            if (sbVar20 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DynamicEditView dynamicEditView3 = sbVar20.g;
            dynamicEditView3.getClass();
            dynamicEditView3.i(this.e, true);
        }
        if (this.e.getShareClub() != null) {
            sb sbVar21 = this.c;
            if (sbVar21 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sbVar21.i);
            sb sbVar22 = this.c;
            if (sbVar22 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar22.i.I(this.e.getShareClub());
            sb sbVar23 = this.c;
            if (sbVar23 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar23.v.setEnabled(false);
            sb sbVar24 = this.c;
            if (sbVar24 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar24.s.setEnabled(false);
            sb sbVar25 = this.c;
            if (sbVar25 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(sbVar25.D);
            sb sbVar26 = this.c;
            if (sbVar26 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DynamicEditView dynamicEditView4 = sbVar26.g;
            dynamicEditView4.getClass();
            dynamicEditView4.i(this.e, true);
        }
        FamilyShareDataBean shareFamily = this.e.getShareFamily();
        if (shareFamily != null) {
            sb sbVar27 = this.c;
            if (sbVar27 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sbVar27.l);
            sb sbVar28 = this.c;
            if (sbVar28 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar28.l.I(shareFamily.getFamilyId(), shareFamily.getFamilyLogo(), shareFamily.getFamilyName(), shareFamily.getCountryIcon(), shareFamily.getPowerLevel());
            sb sbVar29 = this.c;
            if (sbVar29 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar29.v.setEnabled(false);
            sb sbVar30 = this.c;
            if (sbVar30 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar30.s.setEnabled(false);
            sb sbVar31 = this.c;
            if (sbVar31 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(sbVar31.D);
            sb sbVar32 = this.c;
            if (sbVar32 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DynamicEditView dynamicEditView5 = sbVar32.g;
            dynamicEditView5.getClass();
            dynamicEditView5.i(this.e, true);
        }
        DynamicLocalVideoData video = this.e.getVideo();
        if (video != null) {
            sb sbVar33 = this.c;
            if (sbVar33 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(sbVar33.D);
            sb sbVar34 = this.c;
            if (sbVar34 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(sbVar34.n);
            sb sbVar35 = this.c;
            if (sbVar35 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar35.v.setEnabled(false);
            sb sbVar36 = this.c;
            if (sbVar36 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar36.s.setEnabled(false);
            if (video.getState() == DynamicCreateData.Companion.getIMG_STATE_CHECK_ERROR()) {
                sb sbVar37 = this.c;
                if (sbVar37 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(sbVar37.f);
            } else {
                if (this.d == null) {
                    this.d = new kl4(this).a();
                }
                sb sbVar38 = this.c;
                if (sbVar38 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                VideoPlayerView videoPlayerView = sbVar38.J;
                videoPlayerView.getClass();
                am4 am4Var = this.d;
                am4Var.getClass();
                if (TextUtils.isEmpty(video.getLocalLogoUri())) {
                    video.getRemoteLogoUri();
                } else {
                    video.getLocalLogoUri();
                }
                videoPlayerView.k(am4Var, !TextUtils.isEmpty(video.getLocalVideoUri()) ? video.getLocalVideoUri() : video.getRemoteVideoUri(), video.getWidth(), video.getHeight(), 0L);
            }
        }
        if (this.e.getSelectClub() != null) {
            DynamicClubBean selectClub = this.e.getSelectClub();
            selectClub.getClass();
            if (selectClub.getClubId() > 0) {
                sb sbVar39 = this.c;
                if (sbVar39 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setGone(sbVar39.a);
                sb sbVar40 = this.c;
                if (sbVar40 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setGone(sbVar40.d);
                sb sbVar41 = this.c;
                if (sbVar41 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(sbVar41.z);
                sb sbVar42 = this.c;
                if (sbVar42 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.visible(sbVar42.o, this.e.getSyncSquare());
                sb sbVar43 = this.c;
                if (sbVar43 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                DynamicClubMiniTagView dynamicClubMiniTagView = sbVar43.e;
                dynamicClubMiniTagView.getClass();
                dynamicClubMiniTagView.I(this.e.getSelectClub());
            }
        }
        DynamicUserActShareBean actShareData = this.e.getActShareData();
        if (actShareData != null) {
            sb sbVar44 = this.c;
            if (sbVar44 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar44.v.setEnabled(false);
            sb sbVar45 = this.c;
            if (sbVar45 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar45.s.setEnabled(false);
            sb sbVar46 = this.c;
            if (sbVar46 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(sbVar46.D);
            sb sbVar47 = this.c;
            if (sbVar47 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DynamicBannerView dynamicBannerView = sbVar47.h;
            dynamicBannerView.getClass();
            dynamicBannerView.J(actShareData);
        }
        S1(this.e.getVisible());
        G1();
    }

    public final void S1(int i) {
        DynamicCreateData.Companion companion = DynamicCreateData.Companion;
        if (i == companion.getSEE_ALL()) {
            sb sbVar = this.c;
            if (sbVar == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar.x.setImageResource(R.mipmap.ic_dynamic_create_photo_see);
            sb sbVar2 = this.c;
            if (sbVar2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar2.H.setText(getString(R.string.dynamic_see1));
            sb sbVar3 = this.c;
            if (sbVar3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar3.H.setTextColor(-7827553);
        } else if (i == companion.getSEE_FLLOW()) {
            sb sbVar4 = this.c;
            if (sbVar4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar4.x.setImageResource(R.mipmap.ic_dynamic_create_photo_see2);
            sb sbVar5 = this.c;
            if (sbVar5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar5.H.setText(getString(R.string.dynamic_see2));
            sb sbVar6 = this.c;
            if (sbVar6 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar6.H.setTextColor(-14755109);
        } else if (i == companion.getSEE_ME()) {
            sb sbVar7 = this.c;
            if (sbVar7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar7.x.setImageResource(R.mipmap.ic_dynamic_create_photo_see3);
            sb sbVar8 = this.c;
            if (sbVar8 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar8.H.setText(getString(R.string.dynamic_see3));
            sb sbVar9 = this.c;
            if (sbVar9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar9.H.setTextColor(-7827553);
        }
        this.e.setVisible(i);
    }

    public final void b1(List list, boolean z) {
        if (list.isEmpty()) {
            return;
        }
        getDialogManager().p();
        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new DynamicCreateActivity$addImages$1(this, z, list, null), 1, (Object) null);
    }

    public final void d1(boolean z) {
        sb sbVar = this.c;
        if (z) {
            if (sbVar == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar.c.setTextColor(-1);
            sb sbVar2 = this.c;
            if (sbVar2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            sbVar2.c.setEnabled(true);
            sb sbVar3 = this.c;
            if (sbVar3 != null) {
                sbVar3.c.changeGradientColor(new int[]{-44156, -33165});
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        if (sbVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar.c.setTextColor(-3355444);
        sb sbVar4 = this.c;
        if (sbVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar4.c.setEnabled(false);
        sb sbVar5 = this.c;
        if (sbVar5 != null) {
            sbVar5.c.changeGradientColor(new int[]{-591879, -591879});
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final boolean handleBack() {
        sb sbVar = this.c;
        if (sbVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        if (sbVar.B.getVisibility() == 0) {
            return true;
        }
        sb sbVar2 = this.c;
        if (sbVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        if (sbVar2.k.getVisibility() == 0) {
            sb sbVar3 = this.c;
            if (sbVar3 != null) {
                sbVar3.k.I(this.C);
                return true;
            }
            Intrinsics.h("binding");
            throw null;
        }
        if (!u1() && this.e.hasData() && this.e.enableCG() && ((Boolean) this.q.getValue()).booleanValue()) {
            showDialogFragment(new DynamicSketchSaveDialog());
            return true;
        }
        if (u1()) {
            RoomEvent extData = new RoomEvent(-2L).setEvent(159).setExtData(Boolean.FALSE);
            extData.getClass();
            AppFlowBus.postRoomEvent(extData);
        }
        return super/*com.wooya.mobile.base.activity.BaseMvpActivity*/.handleBack();
    }

    public final CreateDynamicImageAdapter o1() {
        return (CreateDynamicImageAdapter) this.D.getValue();
    }

    public final void onCreate(Bundle bundle) throws IOException {
        super.onCreate(bundle);
        sb sbVarInflate = sb.inflate(getLayoutInflater());
        sbVarInflate.getClass();
        this.c = sbVarInflate;
        setContentView(sbVarInflate.getRoot());
        this.I = new LocationUtils(this, this);
        sb sbVar = this.c;
        if (sbVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i = 0;
        sbVar.getRoot().setOnApplyWindowInsetsListener(new i34(this, i));
        this.A = registerForActivityResult(this.H, new h34(this, 4));
        int i2 = 5;
        this.B = registerForActivityResult(new sg(false), new h34(this, i2));
        sb sbVar2 = this.c;
        if (sbVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int i3 = 3;
        sbVar2.D.setLayoutManager(new NoBugGridLayoutManager(this, 3));
        sb sbVar3 = this.c;
        if (sbVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar3.D.setAdapter(o1());
        if (!s1()) {
            ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new d64(o1()));
            sb sbVar4 = this.c;
            if (sbVar4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            itemTouchHelper.attachToRecyclerView(sbVar4.D);
        }
        sb sbVar5 = this.c;
        if (sbVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar5.b.setOnClickListener(new View.OnClickListener() { // from class: r34
            public final void onClick(View view) {
                int i4 = DynamicCreateActivity.J;
                DynamicCreateActivity dynamicCreateActivity = this.a;
                dynamicCreateActivity.checkPermission(new h34(dynamicCreateActivity, 10), R.string.ask_again, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"});
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Publish_click_locate_v1_6_0_0);
            }
        });
        sb sbVar6 = this.c;
        if (sbVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar6.u.setOnClickListener(new View.OnClickListener() { // from class: s34
            public final void onClick(View view) {
                DynamicCreateActivity dynamicCreateActivity = this.a;
                sb sbVar7 = dynamicCreateActivity.c;
                if (sbVar7 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                sbVar7.E.setText(dynamicCreateActivity.getString(R.string.dynamic_no_location));
                sb sbVar8 = dynamicCreateActivity.c;
                if (sbVar8 != null) {
                    CommonViewExtKt.setGone(sbVar8.u);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        sb sbVar7 = this.c;
        if (sbVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i4 = 1;
        CommonViewExtKt.setThrottleClickListener(sbVar7.c, new Function1(this) { // from class: m34
            public final /* synthetic */ DynamicCreateActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i5 = i4;
                DynamicCreateActivity dynamicCreateActivity = this.b;
                switch (i5) {
                    case 0:
                        String str = (String) obj;
                        int i6 = DynamicCreateActivity.J;
                        str.getClass();
                        sb sbVar8 = dynamicCreateActivity.c;
                        if (sbVar8 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        DynamicEditView dynamicEditView = sbVar8.g;
                        dynamicEditView.getClass();
                        int iMax = Math.max(dynamicEditView.getSelectionStart(), 0);
                        Editable text = dynamicEditView.getText();
                        if (text != null) {
                            text.insert(iMax, str);
                        }
                        dynamicEditView.setSelection(str.length() + iMax);
                        return Unit.a;
                    default:
                        int i7 = DynamicCreateActivity.J;
                        ((ThrottleClickWrapperImpl) obj).getClass();
                        if (!dynamicCreateActivity.e.hasData()) {
                            SingleToastUtil.showToast(R.string.dynamic_relese_tip1);
                            return Unit.a;
                        }
                        String sensitiveWordData = fo2.c(VersionsCore.class).getSensitiveWordData();
                        if (StringUtils.isNotEmpty(sensitiveWordData)) {
                            sb sbVar9 = dynamicCreateActivity.c;
                            if (sbVar9 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            String strValueOf = String.valueOf(sbVar9.g.getText());
                            sensitiveWordData.getClass();
                            if (new Regex(sensitiveWordData).matches(strValueOf)) {
                                SingleToastUtil.showToast(R.string.sensitive_word_data);
                                return Unit.a;
                            }
                        }
                        sb sbVar10 = dynamicCreateActivity.c;
                        if (sbVar10 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        int length = String.valueOf(sbVar10.g.getText()).length();
                        LinkedHashMap linkedHashMap = a.a;
                        if (length > 500) {
                            SingleToastUtil.showToast(dynamicCreateActivity.getString(R.string.dynamic_push_content_size_tip, new Object[]{String.valueOf(500)}));
                            return Unit.a;
                        }
                        dynamicCreateActivity.hideIME();
                        sb sbVar11 = dynamicCreateActivity.c;
                        if (sbVar11 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        List<String> topicList = sbVar11.g.getTopicList();
                        Iterator it = topicList.iterator();
                        while (it.hasNext()) {
                            if (TextUtils.isEmpty((String) it.next())) {
                                SingleToastUtil.showToast(R.string.dynamic_topic_empty);
                                return Unit.a;
                            }
                        }
                        dynamicCreateActivity.e.setTopic(topicList);
                        p40 p40Var = d.a;
                        d.f(dynamicCreateActivity.e);
                        dynamicCreateActivity.M1(true);
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Publish_dynamic_page_click_dynamic_square_v1_6_0_0);
                        if (dynamicCreateActivity.u1()) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_publish_v1630);
                        }
                        d.d(dynamicCreateActivity.getLifecycle(), dynamicCreateActivity.e, new b(dynamicCreateActivity));
                        return Unit.a;
                }
            }
        });
        sb sbVar8 = this.c;
        if (sbVar8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar8.v.setEnabled(!s1());
        sb sbVar9 = this.c;
        if (sbVar9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar9.s.setEnabled(!s1());
        sb sbVar10 = this.c;
        if (sbVar10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(sbVar10.y, !s1());
        sb sbVar11 = this.c;
        if (sbVar11 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar11.v.setOnClickListener(new View.OnClickListener() { // from class: t34
            public final void onClick(View view) {
                int i5 = DynamicCreateActivity.J;
                DynamicCreateActivity dynamicCreateActivity = this.a;
                if (dynamicCreateActivity.e.getVideo() != null) {
                    dynamicCreateActivity.P1();
                    return;
                }
                if (dynamicCreateActivity.e.getImgs().size() <= 0) {
                    dynamicCreateActivity.getDialogManager().g(dynamicCreateActivity.getString(R.string.cancel), y42.d(new te1[]{new te1(dynamicCreateActivity.getString(R.string.photo), new h34(dynamicCreateActivity, 6)), new te1(dynamicCreateActivity.getString(R.string.local_video), new h34(dynamicCreateActivity, 7))}));
                } else if (dynamicCreateActivity.e.getImgs().size() == 9) {
                    SingleToastUtil.showToast(R.string.dynamic_select_image_max_tip);
                } else {
                    dynamicCreateActivity.L1();
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Post_updates_click_upload_pictures_v1_6_0_0);
                }
            }
        });
        sb sbVar12 = this.c;
        if (sbVar12 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar12.s.setOnClickListener(new View.OnClickListener() { // from class: u34
            public final void onClick(View view) {
                DynamicCreateActivity dynamicCreateActivity = this.a;
                if (dynamicCreateActivity.e.getImgs().size() == 9) {
                    SingleToastUtil.showToast(R.string.dynamic_select_image_max_tip);
                    return;
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Creating_dynamics_shoot_V1640);
                ug ugVar = dynamicCreateActivity.G;
                Intent intentPutExtra = new Intent(dynamicCreateActivity, RecordDynamicVideoActivity.class).putExtra("enableVideo", dynamicCreateActivity.e.getImgs().size() == 0);
                intentPutExtra.getClass();
                ugVar.a(intentPutExtra);
                if (dynamicCreateActivity.e.getVideo() != null) {
                    new Intent(dynamicCreateActivity, RecordDynamicVideoActivity.class);
                }
            }
        });
        sb sbVar13 = this.c;
        if (sbVar13 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar13.q.setOnClickListener(new View.OnClickListener() { // from class: v34
            public final void onClick(View view) {
                int i5 = DynamicCreateActivity.J;
                DynamicCreateActivity dynamicCreateActivity = this.a;
                if (!dynamicCreateActivity.u1() && dynamicCreateActivity.e.hasData() && dynamicCreateActivity.e.enableCG() && ((Boolean) dynamicCreateActivity.q.getValue()).booleanValue()) {
                    dynamicCreateActivity.showDialogFragment(new DynamicSketchSaveDialog());
                    return;
                }
                if (dynamicCreateActivity.u1()) {
                    RoomEvent extData = new RoomEvent(-2L).setEvent(159).setExtData(Boolean.FALSE);
                    extData.getClass();
                    AppFlowBus.postRoomEvent(extData);
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_cancel_sharing_v1630);
                }
                dynamicCreateActivity.finish();
            }
        });
        sb sbVar14 = this.c;
        if (sbVar14 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar14.d.setOnClickListener(new View.OnClickListener() { // from class: w34
            public final void onClick(View view) {
                DynamicCreateActivity dynamicCreateActivity = this.a;
                ug ugVar = dynamicCreateActivity.E;
                Intent intentPutExtra = new Intent(dynamicCreateActivity, DynamicSeeSelectActivity.class).putExtra("type", dynamicCreateActivity.e.getVisible());
                intentPutExtra.getClass();
                ugVar.a(intentPutExtra);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Publish_click_who_can_see_v1_6_0_0);
            }
        });
        sb sbVar15 = this.c;
        if (sbVar15 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar15.B.setOnClickListener(new j34());
        sb sbVar16 = this.c;
        if (sbVar16 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar16.p.setOnClickListener(new View.OnClickListener() { // from class: k34
            public final void onClick(View view) {
                DynamicCreateActivity dynamicCreateActivity = this.a;
                dynamicCreateActivity.F.a(new Intent(dynamicCreateActivity, DynamicAtListActivity.class));
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Post_updates_click_watchlist_v1_6_0_0);
            }
        });
        sb sbVar17 = this.c;
        if (sbVar17 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar17.t.setOnClickListener(new View.OnClickListener() { // from class: l34
            public final void onClick(View view) {
                int i5 = DynamicCreateActivity.J;
                DynamicCreateActivity dynamicCreateActivity = this.a;
                dynamicCreateActivity.hideIME();
                sb sbVar18 = dynamicCreateActivity.c;
                if (sbVar18 != null) {
                    sbVar18.k.I(dynamicCreateActivity.C);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        sb sbVar18 = this.c;
        if (sbVar18 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar18.k.setEmojiCallBack(new Function1(this) { // from class: m34
            public final /* synthetic */ DynamicCreateActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i5 = i;
                DynamicCreateActivity dynamicCreateActivity = this.b;
                switch (i5) {
                    case 0:
                        String str = (String) obj;
                        int i6 = DynamicCreateActivity.J;
                        str.getClass();
                        sb sbVar19 = dynamicCreateActivity.c;
                        if (sbVar19 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        DynamicEditView dynamicEditView = sbVar19.g;
                        dynamicEditView.getClass();
                        int iMax = Math.max(dynamicEditView.getSelectionStart(), 0);
                        Editable text = dynamicEditView.getText();
                        if (text != null) {
                            text.insert(iMax, str);
                        }
                        dynamicEditView.setSelection(str.length() + iMax);
                        return Unit.a;
                    default:
                        int i7 = DynamicCreateActivity.J;
                        ((ThrottleClickWrapperImpl) obj).getClass();
                        if (!dynamicCreateActivity.e.hasData()) {
                            SingleToastUtil.showToast(R.string.dynamic_relese_tip1);
                            return Unit.a;
                        }
                        String sensitiveWordData = fo2.c(VersionsCore.class).getSensitiveWordData();
                        if (StringUtils.isNotEmpty(sensitiveWordData)) {
                            sb sbVar20 = dynamicCreateActivity.c;
                            if (sbVar20 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            String strValueOf = String.valueOf(sbVar20.g.getText());
                            sensitiveWordData.getClass();
                            if (new Regex(sensitiveWordData).matches(strValueOf)) {
                                SingleToastUtil.showToast(R.string.sensitive_word_data);
                                return Unit.a;
                            }
                        }
                        sb sbVar110 = dynamicCreateActivity.c;
                        if (sbVar110 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        int length = String.valueOf(sbVar110.g.getText()).length();
                        LinkedHashMap linkedHashMap = a.a;
                        if (length > 500) {
                            SingleToastUtil.showToast(dynamicCreateActivity.getString(R.string.dynamic_push_content_size_tip, new Object[]{String.valueOf(500)}));
                            return Unit.a;
                        }
                        dynamicCreateActivity.hideIME();
                        sb sbVar111 = dynamicCreateActivity.c;
                        if (sbVar111 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        List<String> topicList = sbVar111.g.getTopicList();
                        Iterator it = topicList.iterator();
                        while (it.hasNext()) {
                            if (TextUtils.isEmpty((String) it.next())) {
                                SingleToastUtil.showToast(R.string.dynamic_topic_empty);
                                return Unit.a;
                            }
                        }
                        dynamicCreateActivity.e.setTopic(topicList);
                        p40 p40Var = d.a;
                        d.f(dynamicCreateActivity.e);
                        dynamicCreateActivity.M1(true);
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Publish_dynamic_page_click_dynamic_square_v1_6_0_0);
                        if (dynamicCreateActivity.u1()) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_publish_v1630);
                        }
                        d.d(dynamicCreateActivity.getLifecycle(), dynamicCreateActivity.e, new b(dynamicCreateActivity));
                        return Unit.a;
                }
            }
        });
        sb sbVar19 = this.c;
        if (sbVar19 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar19.k.setDeleteCallBack(new g34(this, 15));
        sb sbVar20 = this.c;
        if (sbVar20 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        DynamicEditView dynamicEditView = sbVar20.g;
        dynamicEditView.getClass();
        dynamicEditView.addTextChangedListener(new tf0(this, i2));
        sb sbVar21 = this.c;
        if (sbVar21 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar21.a.setOnClickListener(new View.OnClickListener() { // from class: n34
            public final void onClick(View view) {
                sb sbVar22 = this.a.c;
                if (sbVar22 != null) {
                    sbVar22.g.f();
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        sb sbVar22 = this.c;
        if (sbVar22 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar22.y.setOnClickListener(new View.OnClickListener() { // from class: o34
            public final void onClick(View view) {
                int i5 = DynamicCreateActivity.J;
                DynamicCreateActivity dynamicCreateActivity = this.a;
                jm3 dialogManager = dynamicCreateActivity.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.m(dynamicCreateActivity.getString(R.string.dynamic_video_delete_tip), true, new h34(dynamicCreateActivity, 9));
                }
            }
        });
        sb sbVar23 = this.c;
        if (sbVar23 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar23.z.setOnClickListener(new View.OnClickListener() { // from class: p34
            public final void onClick(View view) {
                DynamicCreateActivity dynamicCreateActivity = this.a;
                DynamicCreateData dynamicCreateData = dynamicCreateActivity.e;
                dynamicCreateData.setSyncSquare(!dynamicCreateData.getSyncSquare());
                sb sbVar24 = dynamicCreateActivity.c;
                if (sbVar24 != null) {
                    CommonViewExtKt.visible(sbVar24.o, dynamicCreateActivity.e.getSyncSquare());
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        sb sbVar24 = this.c;
        if (sbVar24 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        sbVar24.e.setOnClickListener(new View.OnClickListener() { // from class: q34
            public final void onClick(View view) {
                DynamicCreateActivity dynamicCreateActivity = this.a;
                DynamicClubBean selectClub = dynamicCreateActivity.e.getSelectClub();
                if (selectClub != null) {
                    long clubId = selectClub.getClubId();
                    Intent intent = new Intent(dynamicCreateActivity, DynamicClubDetailActivity.class);
                    intent.putExtra("clubId", clubId);
                    intent.putExtra("color", 0);
                    dynamicCreateActivity.startActivity(intent);
                }
            }
        });
        d1(false);
        getSupportFragmentManager().g0("DynamicSketchSaveDialog_RESULT", this, new h34(this, i3));
        if (((Number) this.h.getValue()).longValue() != 0) {
            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new AnonymousClass22(null), 1, (Object) null);
            return;
        }
        ta7 ta7Var = this.g;
        if (((DynamicDetailBean) ta7Var.getValue()) != null) {
            DynamicCreateData.Companion companion = DynamicCreateData.Companion;
            DynamicDetailBean dynamicDetailBean = (DynamicDetailBean) ta7Var.getValue();
            dynamicDetailBean.getClass();
            this.e = companion.create(dynamicDetailBean);
            Q1();
            Unit unit = Unit.a;
            return;
        }
        String[] strArr = (String[]) this.o.getValue();
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            int length = strArr.length;
            while (i < length) {
                String str = strArr[i];
                String str2 = StorageUtil.getDirectoryByDirType(StorageType.TYPE_TEMP) + "dynamic/" + this.e.getLocalId();
                new File(str2).mkdirs();
                if (new File(str).exists()) {
                    String str3 = str2 + "/" + System.currentTimeMillis() + ".jpg";
                    File file = new File(str3);
                    if (file.exists()) {
                        file.delete();
                    }
                    try {
                        FileUtils.INSTANCE.copyFile(str, str3);
                    } catch (Exception unused) {
                    }
                    ArrayList imgs = this.e.getImgs();
                    DynamicLocalImageData dynamicLocalImageData = new DynamicLocalImageData();
                    dynamicLocalImageData.setLocalUri(str3);
                    dynamicLocalImageData.setMediaType("jpg");
                    imgs.add(dynamicLocalImageData);
                }
                arrayList.add(Unit.a);
                i++;
            }
        }
        this.e.setLocalId(System.currentTimeMillis());
        this.e.setShareId(((Number) this.i.getValue()).longValue());
        this.e.setShareUserName((String) this.j.getValue());
        this.e.setShareContent((String) this.k.getValue());
        this.e.setShareContentType(((Number) this.s.getValue()).intValue());
        this.e.setShareRoom((DynamicShareRoomBean) this.l.getValue());
        this.e.setShareTopic((DynamicRecentTopicBean) this.m.getValue());
        DynamicCreateData dynamicCreateData = this.e;
        ta7 ta7Var2 = this.w;
        dynamicCreateData.setShareClub((DynamicClubBean) ta7Var2.getValue());
        DynamicCreateData dynamicCreateData2 = this.e;
        ta7 ta7Var3 = this.x;
        dynamicCreateData2.setShareFamily((FamilyShareDataBean) ta7Var3.getValue());
        DynamicCreateData dynamicCreateData3 = this.e;
        String str4 = (String) this.n.getValue();
        if (str4 == null) {
            str4 = UiStateKt.toastDefault;
        }
        dynamicCreateData3.setText(str4);
        HashMap map = (HashMap) this.r.getValue();
        if (map != null) {
            this.e.setAtusers(map);
            Unit unit2 = Unit.a;
        }
        ArrayList arrayList2 = (ArrayList) this.t.getValue();
        if (arrayList2 != null) {
            this.e.setTopicList(CollectionsKt.o0(arrayList2));
            Unit unit3 = Unit.a;
        }
        ArrayList<DynamicH5ShareImageData> arrayList3 = (ArrayList) this.z.getValue();
        if (arrayList3 != null) {
            ArrayList arrayList4 = new ArrayList(z42.o(arrayList3, 10));
            for (DynamicH5ShareImageData dynamicH5ShareImageData : arrayList3) {
                DynamicLocalImageData dynamicLocalImageData2 = new DynamicLocalImageData();
                dynamicLocalImageData2.setRemoteUri(dynamicH5ShareImageData.getUrl());
                dynamicLocalImageData2.setLocalUri(dynamicH5ShareImageData.getUrl());
                dynamicLocalImageData2.setMediaType(dynamicH5ShareImageData.getMediaType());
                dynamicLocalImageData2.setWidth(dynamicH5ShareImageData.getWidth());
                dynamicLocalImageData2.setHeight(dynamicH5ShareImageData.getHeight());
                dynamicLocalImageData2.setState(DynamicCreateData.Companion.getIMG_STATE_SUCCESS());
                arrayList4.add(dynamicLocalImageData2);
            }
            this.e.getImgs().addAll(arrayList4);
        }
        DynamicClubBean dynamicClubBean = (DynamicClubBean) this.u.getValue();
        if (dynamicClubBean != null) {
            this.e.setSelectClub(dynamicClubBean);
            Unit unit4 = Unit.a;
        }
        DynamicUserActShareBean dynamicUserActShareBean = (DynamicUserActShareBean) this.v.getValue();
        if (dynamicUserActShareBean != null) {
            if (dynamicUserActShareBean.getUid() == 0) {
                dynamicUserActShareBean.setUid(fo2.c(IAuthCore.class).getCurrentUid());
            }
            if (TextUtils.isEmpty(dynamicUserActShareBean.getNick())) {
                UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                dynamicUserActShareBean.setNick(cacheLoginUserInfo != null ? cacheLoginUserInfo.nick : null);
            }
            this.e.setActShareData(dynamicUserActShareBean);
            Unit unit5 = Unit.a;
        }
        DynamicClubBean dynamicClubBean2 = (DynamicClubBean) ta7Var2.getValue();
        if (dynamicClubBean2 != null) {
            this.e.setShareClub(dynamicClubBean2);
            Unit unit6 = Unit.a;
        }
        FamilyShareDataBean familyShareDataBean = (FamilyShareDataBean) ta7Var3.getValue();
        if (familyShareDataBean != null) {
            this.e.setShareFamily(familyShareDataBean);
            Unit unit7 = Unit.a;
        }
        Q1();
        Unit unit8 = Unit.a;
    }

    public final void onDestroy() {
        super.onDestroy();
        am4 am4Var = this.d;
        if (am4Var != null) {
            am4Var.U1();
        }
        ug ugVar = this.A;
        if (ugVar != null) {
            ugVar.b();
        }
    }

    @Override // com.tongdaxing.xchat_core.utils.LocationUtils.OnLocationChangedListener
    public final void onLocationChanged(Location location) {
        if (location != null) {
            location.getLatitude();
        }
        if (location != null) {
            location.getLongitude();
        }
        if (location != null) {
            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new DynamicCreateActivity$onLocationChanged$1$1(this, location, null), 1, (Object) null);
        }
    }

    public final void onPause() {
        boe zneVar;
        super/*com.wooya.mobile.base.activity.BaseMvpActivity*/.onPause();
        if (isDestroyed() || isFinishing()) {
            Window window = getWindow();
            View currentFocus = window != null ? window.getCurrentFocus() : null;
            sb sbVar = this.c;
            if (sbVar == null) {
                Intrinsics.h("binding");
                throw null;
            }
            if (Intrinsics.b(currentFocus, sbVar.g)) {
                Window window2 = getWindow();
                e3c e3cVar = new e3c(currentFocus);
                int i = Build.VERSION.SDK_INT;
                if (i >= 35) {
                    zneVar = new boe(window2, e3cVar);
                } else if (i >= 30) {
                    zneVar = new aoe(window2, e3cVar);
                } else {
                    zneVar = i >= 26 ? new zne(window2, e3cVar) : new yne(window2, e3cVar);
                }
                zneVar.v(8);
                Object systemService = getSystemService("input_method");
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
                }
            }
            sb sbVar2 = this.c;
            if (sbVar2 != null) {
                sbVar2.g.clearFocus();
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
    }

    public final void onStop() {
        super/*com.hule.core.mvp.base.AbstractMvpActivity*/.onStop();
        LocationUtils locationUtils = this.I;
        if (locationUtils != null) {
            locationUtils.stopLocationUpdates();
        }
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUploadPhoto(String str) {
        str.getClass();
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUploadPhotoFail() {
        toast(getString(R.string.operate_failed_check_net));
        getDialogManager().b();
    }

    public final boolean s1() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final void takeFail(TResult tResult, String str) {
        toast(str);
    }

    public final void takeSuccess(TResult tResult) {
        TImage image;
        String originalPath;
        super.takeSuccess(tResult);
        if (tResult == null || (image = tResult.getImage()) == null || (originalPath = image.getOriginalPath()) == null) {
            return;
        }
        b1(kotlin.collections.a.b(Uri.parse(originalPath)), false);
    }

    public final boolean u1() {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    public final void takeCancel() {
    }

    @Override // com.tongdaxing.xchat_core.utils.LocationUtils.OnLocationChangedListener
    public final void onError(String str) {
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
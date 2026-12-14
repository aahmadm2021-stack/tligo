package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.a0;
import androidx.media3.exoplayer.ExoPlayer;
import com.jph.takephoto.app.TakePhotoFragmentDialog;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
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
import com.tongdaxing.xchat_core.dynamic.DynamicCreateData;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailBean;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailMediaBean;
import com.tongdaxing.xchat_core.dynamic.DynamicGiftListResponseBean;
import com.tongdaxing.xchat_core.dynamic.DynamicGiftUserBean;
import com.tongdaxing.xchat_core.dynamic.DynamicMediaBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.room.gift.fragment.SendGiftDialog;
import com.wooya.mobile.ui.club.activity.DynamicClubDetailActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicLevelHelpActivity;
import com.wooya.mobile.ui.dynamic.dialog.DynamicDeleteDialog;
import com.wooya.mobile.ui.dynamic.fragment.DynamicContentDialog;
import com.wooya.mobile.ui.dynamic.fragment.DynamicInputFragment;
import com.wooya.mobile.ui.dynamic.fragment.DynamicVideoDetailFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getDynamicDetail$1;
import com.wooya.mobile.ui.dynamic.view.DynamicCollapseTextView;
import com.wooya.mobile.ui.me.user.activity.ShareToFansActivity;
import com.wooya.mobile.ui.me.user.activity.ShareToFriendsActivity;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.widget.dialog.d;
import com.wooya.mobile.ui.widget.view.VideoPlayerView;
import defpackage.b63;
import defpackage.j56;
import defpackage.k56;
import defpackage.k74;
import defpackage.lc5;
import defpackage.u;
import defpackage.x34;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
public final class DynamicVideoDetailFragment extends BaseMvpFragment<j56, DynamicPresenter> implements j56, bg4, arb {
    public nq6 a;
    public lc5 b;
    public DynamicDetailBean c;
    public final ta7 d;
    public final ta7 e;
    public final ta7 f;
    public final ta7 g;
    public final ta7 h;
    public boolean i;
    public final ta7 j;
    public k74 k;
    public DynamicDeleteDialog l;
    public CommonSelectPopupDialog m;
    public CommonSelectPopupDialog n;
    public CommonSelectPopupDialog o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;

        @m43(c = "com.wooya.mobile.ui.dynamic.fragment.DynamicVideoDetailFragment$onViewCreated$2", f = "DynamicVideoDetailFragment.kt", l = {163}, m = "invokeSuspend", v = 2)
    final class AnonymousClass2 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

                @m43(c = "com.wooya.mobile.ui.dynamic.fragment.DynamicVideoDetailFragment$onViewCreated$2$1", f = "DynamicVideoDetailFragment.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ DynamicVideoDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DynamicVideoDetailFragment dynamicVideoDetailFragment, in2<? super AnonymousClass1> in2Var) {
                super(2, in2Var);
                this.this$0 = dynamicVideoDetailFragment;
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
                lc5 lc5Var = this.this$0.b;
                if (lc5Var != null) {
                    lc5Var.r.setProgress((int) (lc5Var.z.getProgress() * 1000.0f));
                    return Unit.a;
                }
                Intrinsics.h("binding");
                throw null;
            }
        }

        public AnonymousClass2(in2<? super AnonymousClass2> in2Var) {
            super(2, in2Var);
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            AnonymousClass2 anonymousClass2 = DynamicVideoDetailFragment.this.new AnonymousClass2(in2Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0027 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:12:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0027
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                np2 r0 = (np2) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r6.label
                r3 = 1
                if (r2 == 0) goto L18
                if (r2 != r3) goto L11
                kotlin.b.b(r7)
                goto L28
            L11:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                l10.k(r6)
                r6 = 0
                return r6
            L18:
                kotlin.b.b(r7)
            L1b:
                r6.L$0 = r0
                r6.label = r3
                r4 = 50
                java.lang.Object r7 = kotlinx.coroutines.a.c(r4, r6)
                if (r7 != r1) goto L28
                return r1
            L28:
                com.wooya.mobile.ui.dynamic.fragment.DynamicVideoDetailFragment$onViewCreated$2$1 r7 = new com.wooya.mobile.ui.dynamic.fragment.DynamicVideoDetailFragment$onViewCreated$2$1
                com.wooya.mobile.ui.dynamic.fragment.DynamicVideoDetailFragment r2 = com.wooya.mobile.ui.dynamic.fragment.DynamicVideoDetailFragment.this
                r4 = 0
                r7.<init>(r2, r4)
                com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt.launchMain$default(r0, r4, r7, r3, r4)
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.dynamic.fragment.DynamicVideoDetailFragment.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public DynamicVideoDetailFragment() {
        final int i = 0;
        this.d = kotlin.a.b(new Function0(this) { // from class: qa4
            public final /* synthetic */ DynamicVideoDetailFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = dynamicVideoDetailFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("id") : 0L);
                    case 1:
                        Bundle arguments2 = dynamicVideoDetailFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("seek") : 0L);
                    case 2:
                        Bundle arguments3 = dynamicVideoDetailFragment.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("showBottom") : true);
                    case 3:
                        Bundle arguments4 = dynamicVideoDetailFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("loopPlay") : true);
                    case 4:
                        Bundle arguments5 = dynamicVideoDetailFragment.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getParcelable("clubBean");
                        }
                        return null;
                    default:
                        Context contextRequireContext = dynamicVideoDetailFragment.requireContext();
                        contextRequireContext.getClass();
                        ta7 ta7Var = dynamicVideoDetailFragment.h;
                        return new d(contextRequireContext, ((DynamicClubBean) ta7Var.getValue()) != null, 224, ((DynamicClubBean) ta7Var.getValue()) == null);
                }
            }
        });
        final int i2 = 1;
        this.e = kotlin.a.b(new Function0(this) { // from class: qa4
            public final /* synthetic */ DynamicVideoDetailFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = dynamicVideoDetailFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("id") : 0L);
                    case 1:
                        Bundle arguments2 = dynamicVideoDetailFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("seek") : 0L);
                    case 2:
                        Bundle arguments3 = dynamicVideoDetailFragment.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("showBottom") : true);
                    case 3:
                        Bundle arguments4 = dynamicVideoDetailFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("loopPlay") : true);
                    case 4:
                        Bundle arguments5 = dynamicVideoDetailFragment.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getParcelable("clubBean");
                        }
                        return null;
                    default:
                        Context contextRequireContext = dynamicVideoDetailFragment.requireContext();
                        contextRequireContext.getClass();
                        ta7 ta7Var = dynamicVideoDetailFragment.h;
                        return new d(contextRequireContext, ((DynamicClubBean) ta7Var.getValue()) != null, 224, ((DynamicClubBean) ta7Var.getValue()) == null);
                }
            }
        });
        final int i3 = 2;
        this.f = kotlin.a.b(new Function0(this) { // from class: qa4
            public final /* synthetic */ DynamicVideoDetailFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = dynamicVideoDetailFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("id") : 0L);
                    case 1:
                        Bundle arguments2 = dynamicVideoDetailFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("seek") : 0L);
                    case 2:
                        Bundle arguments3 = dynamicVideoDetailFragment.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("showBottom") : true);
                    case 3:
                        Bundle arguments4 = dynamicVideoDetailFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("loopPlay") : true);
                    case 4:
                        Bundle arguments5 = dynamicVideoDetailFragment.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getParcelable("clubBean");
                        }
                        return null;
                    default:
                        Context contextRequireContext = dynamicVideoDetailFragment.requireContext();
                        contextRequireContext.getClass();
                        ta7 ta7Var = dynamicVideoDetailFragment.h;
                        return new d(contextRequireContext, ((DynamicClubBean) ta7Var.getValue()) != null, 224, ((DynamicClubBean) ta7Var.getValue()) == null);
                }
            }
        });
        final int i4 = 3;
        this.g = kotlin.a.b(new Function0(this) { // from class: qa4
            public final /* synthetic */ DynamicVideoDetailFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = dynamicVideoDetailFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("id") : 0L);
                    case 1:
                        Bundle arguments2 = dynamicVideoDetailFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("seek") : 0L);
                    case 2:
                        Bundle arguments3 = dynamicVideoDetailFragment.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("showBottom") : true);
                    case 3:
                        Bundle arguments4 = dynamicVideoDetailFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("loopPlay") : true);
                    case 4:
                        Bundle arguments5 = dynamicVideoDetailFragment.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getParcelable("clubBean");
                        }
                        return null;
                    default:
                        Context contextRequireContext = dynamicVideoDetailFragment.requireContext();
                        contextRequireContext.getClass();
                        ta7 ta7Var = dynamicVideoDetailFragment.h;
                        return new d(contextRequireContext, ((DynamicClubBean) ta7Var.getValue()) != null, 224, ((DynamicClubBean) ta7Var.getValue()) == null);
                }
            }
        });
        final int i5 = 4;
        this.h = kotlin.a.b(new Function0(this) { // from class: qa4
            public final /* synthetic */ DynamicVideoDetailFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i6 = i5;
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.b;
                switch (i6) {
                    case 0:
                        Bundle arguments = dynamicVideoDetailFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("id") : 0L);
                    case 1:
                        Bundle arguments2 = dynamicVideoDetailFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("seek") : 0L);
                    case 2:
                        Bundle arguments3 = dynamicVideoDetailFragment.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("showBottom") : true);
                    case 3:
                        Bundle arguments4 = dynamicVideoDetailFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("loopPlay") : true);
                    case 4:
                        Bundle arguments5 = dynamicVideoDetailFragment.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getParcelable("clubBean");
                        }
                        return null;
                    default:
                        Context contextRequireContext = dynamicVideoDetailFragment.requireContext();
                        contextRequireContext.getClass();
                        ta7 ta7Var = dynamicVideoDetailFragment.h;
                        return new d(contextRequireContext, ((DynamicClubBean) ta7Var.getValue()) != null, 224, ((DynamicClubBean) ta7Var.getValue()) == null);
                }
            }
        });
        final int i6 = 5;
        this.j = kotlin.a.b(new Function0(this) { // from class: qa4
            public final /* synthetic */ DynamicVideoDetailFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i7 = i6;
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.b;
                switch (i7) {
                    case 0:
                        Bundle arguments = dynamicVideoDetailFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("id") : 0L);
                    case 1:
                        Bundle arguments2 = dynamicVideoDetailFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("seek") : 0L);
                    case 2:
                        Bundle arguments3 = dynamicVideoDetailFragment.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("showBottom") : true);
                    case 3:
                        Bundle arguments4 = dynamicVideoDetailFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("loopPlay") : true);
                    case 4:
                        Bundle arguments5 = dynamicVideoDetailFragment.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getParcelable("clubBean");
                        }
                        return null;
                    default:
                        Context contextRequireContext = dynamicVideoDetailFragment.requireContext();
                        contextRequireContext.getClass();
                        ta7 ta7Var = dynamicVideoDetailFragment.h;
                        return new d(contextRequireContext, ((DynamicClubBean) ta7Var.getValue()) != null, 224, ((DynamicClubBean) ta7Var.getValue()) == null);
                }
            }
        });
    }

    @Override // defpackage.j56
    public final void D6() {
        TakePhotoFragmentDialog takePhotoFragmentDialog;
        if (this.c == null || (takePhotoFragmentDialog = this.l) == null) {
            return;
        }
        takePhotoFragmentDialog.dismiss();
    }

    public final void E3() {
        DynamicDetailBean dynamicDetailBean = this.c;
        if (dynamicDetailBean != null) {
            int i = ShareToFansActivity.l;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            Intent intentPutExtra = new Intent(contextRequireContext, ShareToFansActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_DYNAMIC()).putExtra("dataJson", JsonParser.toJson(dynamicDetailBean)).putExtra("eventId", !T6() ? FirebaseEventId.Video_Click_Share_fans_Click_share_1690 : UiStateKt.toastDefault);
            intentPutExtra.getClass();
            contextRequireContext.startActivity(intentPutExtra);
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_pop_up_window_click_forward_fan_list_v1_6_0_0);
            if (T6()) {
                return;
            }
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Video_Click_Share_fans_1690);
        }
    }

    public final void H5() {
        DynamicDetailBean dynamicDetailBean = this.c;
        if (dynamicDetailBean != null) {
            int i = ShareToFriendsActivity.l;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            Intent intentPutExtra = new Intent(contextRequireContext, ShareToFriendsActivity.class).putExtra("shareType", ShareViewModel.Companion.getTYPE_DYNAMIC()).putExtra("dataJson", JsonParser.toJson(dynamicDetailBean)).putExtra("eventId", !T6() ? FirebaseEventId.Video_Share_friends_Click_share_1690 : UiStateKt.toastDefault);
            intentPutExtra.getClass();
            contextRequireContext.startActivity(intentPutExtra);
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_pop_up_window_click_forward_friend_list_v1_6_0_0);
            if (T6()) {
                return;
            }
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Video_area_Share_friends_1690);
        }
    }

    public final ExoPlayer R6() {
        if (getActivity() instanceof k56) {
            k56 activity = getActivity();
            activity.getClass();
            return activity.T();
        }
        if (!(getParentFragment() instanceof k56)) {
            return null;
        }
        k56 parentFragment = getParentFragment();
        parentFragment.getClass();
        return parentFragment.T();
    }

    public final com.wooya.mobile.ui.widget.dialog.d S6() {
        return (com.wooya.mobile.ui.widget.dialog.d) this.j.getValue();
    }

    public final boolean T6() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final void U6(DynamicDetailBean dynamicDetailBean) {
        DynamicDetailMediaBean media;
        List videoList;
        DynamicMediaBean dynamicMediaBean;
        String strValueOf;
        DynamicDetailMediaBean media2;
        List videoList2;
        DynamicMediaBean dynamicMediaBean2;
        if (!this.p) {
            lc5 lc5Var = this.b;
            if (lc5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.g(lc5Var.c, dynamicDetailBean.getAvatar(), false, 0, 6);
            lc5 lc5Var2 = this.b;
            if (lc5Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            lc5Var2.x.setText(dynamicDetailBean.getNick());
        }
        DynamicDetailBean dynamicDetailBean2 = this.c;
        if (dynamicDetailBean2 != null && (media2 = dynamicDetailBean2.getMedia()) != null && (videoList2 = media2.getVideoList()) != null && (dynamicMediaBean2 = (DynamicMediaBean) CollectionsKt.N(0, videoList2)) != null) {
            lc5 lc5Var3 = this.b;
            if (lc5Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            lc5Var3.z.setLogo(dynamicMediaBean2.getExtData());
        }
        lc5 lc5Var4 = this.b;
        if (lc5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(lc5Var4.q, dynamicDetailBean.getInRoom());
        lc5 lc5Var5 = this.b;
        if (lc5Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var5.f.setupDynamicView(dynamicDetailBean.getInRoom());
        lc5 lc5Var6 = this.b;
        if (lc5Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var6.b.setImageResource(!dynamicDetailBean.getFollow() ? R.drawable.ic_message_title_attention : R.drawable.ic_message_title__has_attention);
        lc5 lc5Var7 = this.b;
        if (lc5Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ImgExtKt.loadLevel(lc5Var7.k, dynamicDetailBean.getDynamicLevePic());
        if (dynamicDetailBean.canVisible()) {
            lc5 lc5Var8 = this.b;
            if (lc5Var8 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            lc5Var8.m.setImageResource(dynamicDetailBean.getLikeEd() ? R.mipmap.ic_dynamic_like4 : R.mipmap.ic_dynamic_like3);
            lc5 lc5Var9 = this.b;
            if (lc5Var9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            TextView textView = lc5Var9.v;
            LinkedHashMap linkedHashMap = com.wooya.mobile.ui.dynamic.utils.a.a;
            textView.setText(com.wooya.mobile.ui.dynamic.utils.a.c(dynamicDetailBean.getLikeCount()));
            lc5 lc5Var10 = this.b;
            if (lc5Var10 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            lc5Var10.s.setText(com.wooya.mobile.ui.dynamic.utils.a.c(dynamicDetailBean.getReplayCount()));
            lc5 lc5Var11 = this.b;
            if (lc5Var11 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            TextView textView2 = lc5Var11.u;
            int receiveGiftCount = dynamicDetailBean.getReceiveGiftCount();
            if (receiveGiftCount < 0) {
                strValueOf = "0";
            } else {
                strValueOf = receiveGiftCount < 1000 ? String.valueOf(receiveGiftCount) : ric.g(new BigDecimal(((double) receiveGiftCount) / 1000.0d).setScale(1, RoundingMode.HALF_EVEN).toPlainString(), "k");
            }
            textView2.setText(strValueOf);
            lc5 lc5Var12 = this.b;
            if (lc5Var12 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            DynamicCollapseTextView dynamicCollapseTextView = lc5Var12.t;
            String text = dynamicDetailBean.getText();
            if (text == null) {
                text = UiStateKt.toastDefault;
            }
            dynamicCollapseTextView.setOriginalText(text);
            lc5 lc5Var13 = this.b;
            if (lc5Var13 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.visible(lc5Var13.b, !getMvpPresenter().isMyself(dynamicDetailBean.getUid()));
            lc5 lc5Var14 = this.b;
            if (lc5Var14 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(lc5Var14.i);
        } else {
            DynamicDetailBean dynamicDetailBean3 = this.c;
            if (dynamicDetailBean3 != null && (media = dynamicDetailBean3.getMedia()) != null && (videoList = media.getVideoList()) != null && (dynamicMediaBean = (DynamicMediaBean) CollectionsKt.N(0, videoList)) != null) {
                lc5 lc5Var15 = this.b;
                if (lc5Var15 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                com.tongdaxing.erban.libcommon.glide.a.J(lc5Var15.i, dynamicMediaBean.getExtData());
                lc5 lc5Var16 = this.b;
                if (lc5Var16 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(lc5Var16.i);
            }
        }
        lc5 lc5Var17 = this.b;
        if (lc5Var17 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var17.e.I(dynamicDetailBean.getClub());
        this.c = dynamicDetailBean;
        this.p = true;
    }

    public final void W0() {
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        if (!appGlobalVariable.canDynamicPost()) {
            DynamicConfig dynamicConfig = appGlobalVariable.getDynamicConfig();
            int canPublishLevel = dynamicConfig != null ? dynamicConfig.getCanPublishLevel() : 10;
            SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_cant_post_tip, new Object[]{String.valueOf(canPublishLevel), String.valueOf(canPublishLevel)}));
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Forward_pop_up_window_click_forward_my_news_v1_6_0_0);
        if (!T6()) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Video_Click_Share_dynamics_1690);
        }
        DynamicDetailBean dynamicDetailBean = this.c;
        if (dynamicDetailBean != null) {
            int i = DynamicCreateActivity.J;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            startActivity(x34.a(contextRequireContext, dynamicDetailBean, (DynamicClubBean) this.h.getValue()));
        }
    }

    @Override // defpackage.j56
    public final void d0(long j) {
        TakePhotoFragmentDialog takePhotoFragmentDialog;
        if (this.c == null || (takePhotoFragmentDialog = this.l) == null) {
            return;
        }
        takePhotoFragmentDialog.dismiss();
    }

    @Override // defpackage.j56
    public final void e1() {
        CommonSelectPopupDialog commonSelectPopupDialog = this.n;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
        CommonSelectPopupDialog commonSelectPopupDialog2 = this.m;
        if (commonSelectPopupDialog2 != null) {
            commonSelectPopupDialog2.dismiss();
        }
    }

    public final int getRootLayoutId() {
        return 0;
    }

    @Override // defpackage.j56
    public final void o4() {
        CommonSelectPopupDialog commonSelectPopupDialog = this.o;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        lc5 lc5VarInflate = lc5.inflate(layoutInflater);
        lc5VarInflate.getClass();
        this.b = lc5VarInflate;
        if (lc5VarInflate == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ConstraintLayout constraintLayout = lc5VarInflate.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraise(String str, boolean z) {
        DynamicDetailBean dynamicDetailBean = this.c;
        if (Intrinsics.b(str, dynamicDetailBean != null ? String.valueOf(dynamicDetailBean.getUid()) : null)) {
            DynamicDetailBean dynamicDetailBean2 = this.c;
            if (dynamicDetailBean2 != null) {
                dynamicDetailBean2.setFollow(false);
            }
            lc5 lc5Var = this.b;
            if (lc5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            lc5Var.b.setImageResource(R.drawable.ic_message_title_attention);
            if (this.i) {
                SingleToastUtil.showToast(R.string.cancel_attention_success);
                this.i = false;
            }
        }
    }

    public final void onDestroyView() {
        this.s = false;
        nq6 nq6Var = this.a;
        if (nq6Var != null) {
            nq6Var.cancel((CancellationException) null);
        }
        lc5 lc5Var = this.b;
        if (lc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var.z.g();
        super.onDestroyView();
    }

    public final void onHiddenChanged(boolean z) {
        super/*androidx.fragment.app.Fragment*/.onHiddenChanged(z);
        if (z) {
            lc5 lc5Var = this.b;
            if (lc5Var != null) {
                lc5Var.z.h();
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        if (this.r) {
            lc5 lc5Var2 = this.b;
            if (lc5Var2 != null) {
                lc5Var2.z.i(R6());
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
    }

    public final void onInitArguments(Bundle bundle) {
        super.onInitArguments(bundle);
        this.c = bundle != null ? (DynamicDetailBean) bundle.getParcelable("data") : null;
    }

    public final void onPause() {
        this.r = false;
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onPause();
        lc5 lc5Var = this.b;
        if (lc5Var != null) {
            lc5Var.z.h();
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onPraise(String str) {
        str.getClass();
        DynamicDetailBean dynamicDetailBean = this.c;
        if (str.equals(dynamicDetailBean != null ? String.valueOf(dynamicDetailBean.getUid()) : null)) {
            if (this.i) {
                this.i = false;
                SingleToastUtil.showToast(R.string.pay_attention_success);
            }
            DynamicDetailBean dynamicDetailBean2 = this.c;
            if (dynamicDetailBean2 != null) {
                dynamicDetailBean2.setFollow(true);
            }
            lc5 lc5Var = this.b;
            if (lc5Var != null) {
                lc5Var.b.setImageResource(R.drawable.ic_message_title__has_attention);
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
    }

    @co2(coreClientClass = IPraiseClient.class)
    public final void onPraiseFaith(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.i = false;
    }

    public final void onResume() {
        List videoList;
        DynamicMediaBean dynamicMediaBean;
        this.r = true;
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.r) {
            if (!this.s) {
                DynamicPresenter mvpPresenter = getMvpPresenter();
                ta7 ta7Var = this.d;
                long jLongValue = ((Number) ta7Var.getValue()).longValue();
                g74 g74Var = mvpPresenter.a;
                DynamicPresenter$getDynamicDetail$1 dynamicPresenter$getDynamicDetail$1 = new DynamicPresenter$getDynamicDetail$1(mvpPresenter);
                g74Var.getClass();
                Map defaultParams = g74Var.getDefaultParams();
                defaultParams.put("dynamicId", String.valueOf(jLongValue));
                g74Var.postRequest(UriProvider.dynamicDetail(), defaultParams, dynamicPresenter$getDynamicDetail$1);
                DynamicPresenter mvpPresenter2 = getMvpPresenter();
                mvpPresenter2.getClass();
                mvpPresenter2.v(((Number) ta7Var.getValue()).longValue(), 0L, false, 1);
                this.s = true;
                DynamicDetailBean dynamicDetailBean = this.c;
                if (dynamicDetailBean != null) {
                    if (dynamicDetailBean.canVisible()) {
                        DynamicDetailMediaBean media = dynamicDetailBean.getMedia();
                        if (media != null && (videoList = media.getVideoList()) != null && (dynamicMediaBean = (DynamicMediaBean) CollectionsKt.N(0, videoList)) != null) {
                            lc5 lc5Var = this.b;
                            if (lc5Var == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            VideoPlayerView videoPlayerView = lc5Var.z;
                            ExoPlayer exoPlayerR6 = R6();
                            dynamicMediaBean.getExtData();
                            videoPlayerView.k(exoPlayerR6, dynamicMediaBean.getMediaUrl(), dynamicMediaBean.getWidth(), dynamicMediaBean.getHeight(), ((Number) this.e.getValue()).longValue());
                        }
                    } else {
                        lc5 lc5Var2 = this.b;
                        if (lc5Var2 == null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        lc5Var2.z.d();
                    }
                    DynamicPresenter mvpPresenter3 = getMvpPresenter();
                    long id = dynamicDetailBean.getId();
                    g74 g74Var2 = mvpPresenter3.a;
                    HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$viewDynamic$1
                        public final void onFailure(int i, String str) {
                        }

                        public final void onSuccess(String str, Object obj) {
                        }
                    };
                    g74Var2.getClass();
                    Map defaultParams2 = g74Var2.getDefaultParams();
                    defaultParams2.put("dynamicId", String.valueOf(id));
                    g74Var2.postRequest(UriProvider.viewDynamic(), defaultParams2, httpRequestCallBack);
                }
            } else if (isVisible() && ((Boolean) this.g.getValue()).booleanValue()) {
                lc5 lc5Var3 = this.b;
                if (lc5Var3 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                lc5Var3.z.i(R6());
            }
        }
        lc5 lc5Var4 = this.b;
        if (lc5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(lc5Var4.w, false);
        this.t = false;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        final int i = 0;
        this.t = arguments != null ? arguments.getBoolean("showMoreTip") : false;
        lc5 lc5Var = this.b;
        if (lc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var.k.setOnClickListener(new View.OnClickListener() { // from class: ja4
            public final void onClick(View view2) {
                int i2 = DynamicLevelHelpActivity.e;
                Context contextRequireContext = this.a.requireContext();
                contextRequireContext.getClass();
                l06.P(contextRequireContext);
            }
        });
        zg7 lifecycle = getLifecycle();
        lc5 lc5Var2 = this.b;
        if (lc5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lifecycle.a(lc5Var2.g);
        lc5 lc5Var3 = this.b;
        if (lc5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var3.g.setDynamicId(((Number) this.d.getValue()).longValue());
        lc5 lc5Var4 = this.b;
        if (lc5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i2 = 1;
        lc5Var4.z.setLoop(true);
        lc5 lc5Var5 = this.b;
        if (lc5Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var5.z.setAutoStart(true);
        lc5 lc5Var6 = this.b;
        if (lc5Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(lc5Var6.h, T6());
        lc5 lc5Var7 = this.b;
        if (lc5Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var7.r.setMax(1000);
        this.a = CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new AnonymousClass2(null), 1, (Object) null);
        lc5 lc5Var8 = this.b;
        if (lc5Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var8.d.setOnClickListener(new View.OnClickListener() { // from class: sa4
            public final void onClick(View view2) {
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.a;
                if (!dynamicVideoDetailFragment.T6()) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_comment_icon_video_area_1690);
                }
                DynamicDetailBean dynamicDetailBean = dynamicVideoDetailFragment.c;
                if (dynamicDetailBean != null) {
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
                    dynamicVideoDetailFragment.showDialogFragment(dynamicInputFragment);
                }
            }
        });
        lc5 lc5Var9 = this.b;
        if (lc5Var9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var9.b.setOnClickListener(new View.OnClickListener() { // from class: ta4
            public final void onClick(View view2) {
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.a;
                dynamicVideoDetailFragment.i = true;
                DynamicDetailBean dynamicDetailBean = dynamicVideoDetailFragment.c;
                if (dynamicDetailBean != null) {
                    if (dynamicDetailBean.getFollow()) {
                        IPraiseCore iPraiseCoreC = fo2.c(IPraiseCore.class);
                        if (iPraiseCoreC != null) {
                            iPraiseCoreC.cancelPraise(String.valueOf(dynamicDetailBean.getUid()), false);
                        }
                    } else {
                        IPraiseCore iPraiseCoreC2 = fo2.c(IPraiseCore.class);
                        if (iPraiseCoreC2 != null) {
                            iPraiseCoreC2.praise(String.valueOf(dynamicDetailBean.getUid()));
                        }
                    }
                }
                if (dynamicVideoDetailFragment.T6()) {
                    return;
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Video_Click_follow_1690);
            }
        });
        lc5 lc5Var10 = this.b;
        if (lc5Var10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var10.m.setOnClickListener(new View.OnClickListener() { // from class: ka4
            public final void onClick(View view2) {
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicVideoDetailFragment.c;
                if (dynamicDetailBean != null) {
                    dynamicVideoDetailFragment.getMvpPresenter().C(dynamicDetailBean);
                    if (dynamicVideoDetailFragment.T6()) {
                        return;
                    }
                    if (dynamicDetailBean.getLikeEd()) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Cancel_likes_video_area_1690);
                    } else {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Like_video_area_1690);
                    }
                }
            }
        });
        lc5 lc5Var11 = this.b;
        if (lc5Var11 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var11.o.setOnClickListener(new View.OnClickListener() { // from class: com.wooya.mobile.ui.dynamic.fragment.f
            public final void onClick(View view2) {
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicVideoDetailFragment.c;
                if (dynamicDetailBean != null) {
                    UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                    if (dynamicDetailBean.getVisible() == DynamicCreateData.Companion.getSEE_ME() && dynamicDetailBean.getUid() != cacheLoginUserInfo.uid && cacheLoginUserInfo.isOuterTube()) {
                        SingleToastUtil.showToast(R.string.dynamic_can_not_op);
                    } else {
                        DynamicClubBean club = dynamicDetailBean.getClub();
                        long clubId = club != null ? club.getClubId() : 0L;
                        if (clubId == 0) {
                            dynamicVideoDetailFragment.S6().dismiss();
                            dynamicVideoDetailFragment.S6().A = dynamicDetailBean.getId();
                            dynamicVideoDetailFragment.S6().j(dynamicVideoDetailFragment);
                            dynamicVideoDetailFragment.S6().show();
                        } else {
                            jm3 dialogManager = dynamicVideoDetailFragment.getDialogManager();
                            if (dialogManager != null) {
                                dialogManager.p();
                            }
                            CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(dynamicVideoDetailFragment), (dp2) null, new DynamicVideoDetailFragment$onViewCreated$6$1$1(dynamicVideoDetailFragment, clubId, dynamicDetailBean, null), 1, (Object) null);
                        }
                    }
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_dynamic_forwarding_v1_6_0_0);
            }
        });
        lc5 lc5Var12 = this.b;
        if (lc5Var12 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var12.c.setOnClickListener(new View.OnClickListener() { // from class: la4
            public final void onClick(View view2) {
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicVideoDetailFragment.c;
                if (dynamicDetailBean != null) {
                    if (!dynamicDetailBean.getInRoom() || dynamicDetailBean.getRoomId() <= 0) {
                        int i3 = UserInfoActivity.x;
                        Context contextRequireContext = dynamicVideoDetailFragment.requireContext();
                        contextRequireContext.getClass();
                        rv1.K(contextRequireContext, dynamicDetailBean.getUid());
                    } else {
                        Context contextRequireContext2 = dynamicVideoDetailFragment.requireContext();
                        contextRequireContext2.getClass();
                        long uid = dynamicDetailBean.getUid();
                        int roomType = dynamicDetailBean.getRoomType();
                        String avatar = dynamicDetailBean.getAvatar();
                        if (avatar == null) {
                            avatar = UiStateKt.toastDefault;
                        }
                        mxa.f(contextRequireContext2, uid, roomType, avatar, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_USERPAGER());
                    }
                    if (dynamicVideoDetailFragment.T6()) {
                        return;
                    }
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Video_Click_authors_avatar_1690);
                }
            }
        });
        int iO = n10.O(requireContext()) - n10.I(requireContext(), 90.0f);
        lc5 lc5Var13 = this.b;
        if (lc5Var13 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i3 = 2;
        lc5Var13.t.setMaxLines(2);
        lc5 lc5Var14 = this.b;
        if (lc5Var14 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var14.t.g = iO;
        lc5Var14.y.setOnClickListener(new View.OnClickListener() { // from class: ma4
            public final void onClick(View view2) {
                DynamicDetailBean dynamicDetailBean;
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.a;
                lc5 lc5Var15 = dynamicVideoDetailFragment.b;
                if (lc5Var15 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                if (!lc5Var15.t.v || (dynamicDetailBean = dynamicVideoDetailFragment.c) == null) {
                    return;
                }
                Bundle bundleH = ep.h(new Pair[]{new Pair("data", dynamicDetailBean)});
                DynamicContentDialog dynamicContentDialog = new DynamicContentDialog();
                dynamicContentDialog.setArguments(bundleH);
                dynamicContentDialog.show(dynamicVideoDetailFragment.getChildFragmentManager(), "DynamicContentDialog");
            }
        });
        lc5 lc5Var15 = this.b;
        if (lc5Var15 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var15.n.setOnClickListener(new View.OnClickListener() { // from class: na4
            public final void onClick(View view2) {
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicVideoDetailFragment.c;
                if (dynamicDetailBean != null) {
                    lc5 lc5Var16 = dynamicVideoDetailFragment.b;
                    if (lc5Var16 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    AppCompatImageView appCompatImageView = lc5Var16.n;
                    k74 k74Var = dynamicVideoDetailFragment.k;
                    if (k74Var != null) {
                        k74Var.d();
                    }
                    Context contextRequireContext = dynamicVideoDetailFragment.requireContext();
                    contextRequireContext.getClass();
                    k74 k74Var2 = new k74(contextRequireContext, dynamicDetailBean, true, null);
                    k74Var2.v = new wa4(dynamicVideoDetailFragment, dynamicDetailBean);
                    dynamicVideoDetailFragment.k = k74Var2;
                    k74Var2.j(appCompatImageView, 2, 4, 0, 0);
                }
            }
        });
        lc5 lc5Var16 = this.b;
        if (lc5Var16 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var16.j.setOnClickListener(new View.OnClickListener() { // from class: oa4
            public final void onClick(View view2) {
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicVideoDetailFragment.c;
                if (dynamicDetailBean != null) {
                    z5f.u(dynamicDetailBean.getId(), dynamicDetailBean.getUid(), dynamicDetailBean.getLikeCount(), dynamicDetailBean.getReplayCount(), dynamicDetailBean.getReceiveGiftCount(), 1).show(dynamicVideoDetailFragment.getChildFragmentManager(), "DynamicVideoCommentTabDialog");
                }
            }
        });
        lc5 lc5Var17 = this.b;
        if (lc5Var17 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var17.l.setOnClickListener(new View.OnClickListener() { // from class: pa4
            public final void onClick(View view2) {
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.a;
                DynamicDetailBean dynamicDetailBean = dynamicVideoDetailFragment.c;
                if (dynamicDetailBean != null) {
                    if (dynamicVideoDetailFragment.getMvpPresenter().isMyself(dynamicDetailBean.getUid())) {
                        z5f.u(dynamicDetailBean.getId(), dynamicDetailBean.getUid(), dynamicDetailBean.getLikeCount(), dynamicDetailBean.getReplayCount(), dynamicDetailBean.getReceiveGiftCount(), 2).show(dynamicVideoDetailFragment.getChildFragmentManager(), "DynamicVideoCommentTabDialog");
                        return;
                    }
                    if (!dynamicVideoDetailFragment.T6()) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_gift_video_area_1690);
                    }
                    boolean z = !dynamicVideoDetailFragment.T6();
                    SendGiftDialog sendGiftDialog = new SendGiftDialog();
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelable("DynamicDetailBean", dynamicDetailBean);
                    bundle2.putInt("showType", 1);
                    bundle2.putBoolean("isPrefecture", z);
                    sendGiftDialog.setArguments(bundle2);
                    a0 childFragmentManager = dynamicVideoDetailFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    sendGiftDialog.show(childFragmentManager, "SendGiftDialog");
                }
            }
        });
        lc5 lc5Var18 = this.b;
        if (lc5Var18 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var18.z.setLoadListener(new Function1(this) { // from class: ra4
            public final /* synthetic */ DynamicVideoDetailFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                DynamicClubBean club;
                DynamicDetailBean dynamicDetailBean;
                DynamicDetailBean dynamicDetailBean2;
                DynamicDetailBean dynamicDetailBean3;
                DynamicClubBean club2;
                DynamicDetailBean dynamicDetailBean4;
                DynamicGiftUserBean data;
                int i4 = i;
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.b;
                switch (i4) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        lc5 lc5Var19 = dynamicVideoDetailFragment.b;
                        if (zBooleanValue) {
                            if (lc5Var19 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var19.p.a();
                            lc5 lc5Var20 = dynamicVideoDetailFragment.b;
                            if (lc5Var20 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var20.r.setVisibility(4);
                        } else {
                            if (lc5Var19 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var19.p.b();
                            lc5 lc5Var21 = dynamicVideoDetailFragment.b;
                            if (lc5Var21 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var21.r.setVisibility(0);
                        }
                        return Unit.a;
                    case 1:
                        ((View) obj).getClass();
                        DynamicDetailBean dynamicDetailBean5 = dynamicVideoDetailFragment.c;
                        if (dynamicDetailBean5 != null && (club = dynamicDetailBean5.getClub()) != null && club.getClubId() > 0) {
                            int i5 = DynamicClubDetailActivity.n;
                            Context contextRequireContext = dynamicVideoDetailFragment.requireContext();
                            contextRequireContext.getClass();
                            c42.F(contextRequireContext, club.getClubId());
                        }
                        return Unit.a;
                    case 2:
                        ((Boolean) obj).getClass();
                        if (!dynamicVideoDetailFragment.T6()) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Video_Click_pause_1690);
                        }
                        return Boolean.FALSE;
                    case 3:
                        DynamicUserUpdate dynamicUserUpdate = (DynamicUserUpdate) obj;
                        if (dynamicUserUpdate == null) {
                            return Unit.a;
                        }
                        int op = dynamicUserUpdate.getOp();
                        if (op == 1) {
                            DynamicDetailBean dynamicDetailBean6 = dynamicVideoDetailFragment.c;
                            if (dynamicDetailBean6 != null && dynamicUserUpdate.getUid() == dynamicDetailBean6.getUid() && (dynamicDetailBean = dynamicVideoDetailFragment.c) != null) {
                                dynamicDetailBean.setBanComment(dynamicUserUpdate.getB());
                            }
                        } else if (op == 2) {
                            DynamicDetailBean dynamicDetailBean7 = dynamicVideoDetailFragment.c;
                            if (dynamicDetailBean7 != null && dynamicUserUpdate.getUid() == dynamicDetailBean7.getUid() && (dynamicDetailBean2 = dynamicVideoDetailFragment.c) != null) {
                                dynamicDetailBean2.setBanPublish(dynamicUserUpdate.getB());
                            }
                        } else if (op == 3 && (dynamicDetailBean3 = dynamicVideoDetailFragment.c) != null && (club2 = dynamicDetailBean3.getClub()) != null && dynamicUserUpdate.getClubId() == club2.getClubId() && (dynamicDetailBean4 = dynamicVideoDetailFragment.c) != null) {
                            dynamicDetailBean4.setClubBlackFlag(dynamicUserUpdate.getB() ? 1 : 0);
                        }
                        return Unit.a;
                    case 4:
                        DynamicDetailUpdate dynamicDetailUpdate = (DynamicDetailUpdate) obj;
                        if (dynamicDetailUpdate == null) {
                            return Unit.a;
                        }
                        if (dynamicDetailUpdate.getData().getId() != ((Number) dynamicVideoDetailFragment.d.getValue()).longValue()) {
                            return Unit.a;
                        }
                        DynamicDetailBean dynamicDetailBeanCopy$default = DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null);
                        dynamicVideoDetailFragment.c = dynamicDetailBeanCopy$default;
                        dynamicDetailBeanCopy$default.getClass();
                        dynamicVideoDetailFragment.U6(dynamicDetailBeanCopy$default);
                        return Unit.a;
                    default:
                        DynamicGiftUserUpdate dynamicGiftUserUpdate = (DynamicGiftUserUpdate) obj;
                        DynamicDetailBean dynamicDetailBean8 = dynamicVideoDetailFragment.c;
                        if (!Intrinsics.b(dynamicDetailBean8 != null ? Long.valueOf(dynamicDetailBean8.getId()) : null, dynamicGiftUserUpdate != null ? Long.valueOf(dynamicGiftUserUpdate.getId()) : null)) {
                            return Unit.a;
                        }
                        if (dynamicGiftUserUpdate == null || (data = dynamicGiftUserUpdate.getData()) == null) {
                            return Unit.a;
                        }
                        if (DemoCache.getDynamicGiftEffect(fo2.c(IAuthCore.class).getCurrentUid())) {
                            lc5 lc5Var22 = dynamicVideoDetailFragment.b;
                            if (lc5Var22 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var22.g.a(data);
                        }
                        return Unit.a;
                }
            }
        });
        lc5 lc5Var19 = this.b;
        if (lc5Var19 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(lc5Var19.e, new Function1(this) { // from class: ra4
            public final /* synthetic */ DynamicVideoDetailFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                DynamicClubBean club;
                DynamicDetailBean dynamicDetailBean;
                DynamicDetailBean dynamicDetailBean2;
                DynamicDetailBean dynamicDetailBean3;
                DynamicClubBean club2;
                DynamicDetailBean dynamicDetailBean4;
                DynamicGiftUserBean data;
                int i4 = i2;
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.b;
                switch (i4) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        lc5 lc5Var110 = dynamicVideoDetailFragment.b;
                        if (zBooleanValue) {
                            if (lc5Var110 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var110.p.a();
                            lc5 lc5Var20 = dynamicVideoDetailFragment.b;
                            if (lc5Var20 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var20.r.setVisibility(4);
                        } else {
                            if (lc5Var110 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var110.p.b();
                            lc5 lc5Var21 = dynamicVideoDetailFragment.b;
                            if (lc5Var21 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var21.r.setVisibility(0);
                        }
                        return Unit.a;
                    case 1:
                        ((View) obj).getClass();
                        DynamicDetailBean dynamicDetailBean5 = dynamicVideoDetailFragment.c;
                        if (dynamicDetailBean5 != null && (club = dynamicDetailBean5.getClub()) != null && club.getClubId() > 0) {
                            int i5 = DynamicClubDetailActivity.n;
                            Context contextRequireContext = dynamicVideoDetailFragment.requireContext();
                            contextRequireContext.getClass();
                            c42.F(contextRequireContext, club.getClubId());
                        }
                        return Unit.a;
                    case 2:
                        ((Boolean) obj).getClass();
                        if (!dynamicVideoDetailFragment.T6()) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Video_Click_pause_1690);
                        }
                        return Boolean.FALSE;
                    case 3:
                        DynamicUserUpdate dynamicUserUpdate = (DynamicUserUpdate) obj;
                        if (dynamicUserUpdate == null) {
                            return Unit.a;
                        }
                        int op = dynamicUserUpdate.getOp();
                        if (op == 1) {
                            DynamicDetailBean dynamicDetailBean6 = dynamicVideoDetailFragment.c;
                            if (dynamicDetailBean6 != null && dynamicUserUpdate.getUid() == dynamicDetailBean6.getUid() && (dynamicDetailBean = dynamicVideoDetailFragment.c) != null) {
                                dynamicDetailBean.setBanComment(dynamicUserUpdate.getB());
                            }
                        } else if (op == 2) {
                            DynamicDetailBean dynamicDetailBean7 = dynamicVideoDetailFragment.c;
                            if (dynamicDetailBean7 != null && dynamicUserUpdate.getUid() == dynamicDetailBean7.getUid() && (dynamicDetailBean2 = dynamicVideoDetailFragment.c) != null) {
                                dynamicDetailBean2.setBanPublish(dynamicUserUpdate.getB());
                            }
                        } else if (op == 3 && (dynamicDetailBean3 = dynamicVideoDetailFragment.c) != null && (club2 = dynamicDetailBean3.getClub()) != null && dynamicUserUpdate.getClubId() == club2.getClubId() && (dynamicDetailBean4 = dynamicVideoDetailFragment.c) != null) {
                            dynamicDetailBean4.setClubBlackFlag(dynamicUserUpdate.getB() ? 1 : 0);
                        }
                        return Unit.a;
                    case 4:
                        DynamicDetailUpdate dynamicDetailUpdate = (DynamicDetailUpdate) obj;
                        if (dynamicDetailUpdate == null) {
                            return Unit.a;
                        }
                        if (dynamicDetailUpdate.getData().getId() != ((Number) dynamicVideoDetailFragment.d.getValue()).longValue()) {
                            return Unit.a;
                        }
                        DynamicDetailBean dynamicDetailBeanCopy$default = DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null);
                        dynamicVideoDetailFragment.c = dynamicDetailBeanCopy$default;
                        dynamicDetailBeanCopy$default.getClass();
                        dynamicVideoDetailFragment.U6(dynamicDetailBeanCopy$default);
                        return Unit.a;
                    default:
                        DynamicGiftUserUpdate dynamicGiftUserUpdate = (DynamicGiftUserUpdate) obj;
                        DynamicDetailBean dynamicDetailBean8 = dynamicVideoDetailFragment.c;
                        if (!Intrinsics.b(dynamicDetailBean8 != null ? Long.valueOf(dynamicDetailBean8.getId()) : null, dynamicGiftUserUpdate != null ? Long.valueOf(dynamicGiftUserUpdate.getId()) : null)) {
                            return Unit.a;
                        }
                        if (dynamicGiftUserUpdate == null || (data = dynamicGiftUserUpdate.getData()) == null) {
                            return Unit.a;
                        }
                        if (DemoCache.getDynamicGiftEffect(fo2.c(IAuthCore.class).getCurrentUid())) {
                            lc5 lc5Var22 = dynamicVideoDetailFragment.b;
                            if (lc5Var22 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var22.g.a(data);
                        }
                        return Unit.a;
                }
            }
        });
        lc5 lc5Var20 = this.b;
        if (lc5Var20 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(lc5Var20.w, this.t);
        lc5 lc5Var21 = this.b;
        if (lc5Var21 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        lc5Var21.z.setClickCallBack(new Function1(this) { // from class: ra4
            public final /* synthetic */ DynamicVideoDetailFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                DynamicClubBean club;
                DynamicDetailBean dynamicDetailBean;
                DynamicDetailBean dynamicDetailBean2;
                DynamicDetailBean dynamicDetailBean3;
                DynamicClubBean club2;
                DynamicDetailBean dynamicDetailBean4;
                DynamicGiftUserBean data;
                int i4 = i3;
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.b;
                switch (i4) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        lc5 lc5Var110 = dynamicVideoDetailFragment.b;
                        if (zBooleanValue) {
                            if (lc5Var110 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var110.p.a();
                            lc5 lc5Var22 = dynamicVideoDetailFragment.b;
                            if (lc5Var22 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var22.r.setVisibility(4);
                        } else {
                            if (lc5Var110 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var110.p.b();
                            lc5 lc5Var23 = dynamicVideoDetailFragment.b;
                            if (lc5Var23 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var23.r.setVisibility(0);
                        }
                        return Unit.a;
                    case 1:
                        ((View) obj).getClass();
                        DynamicDetailBean dynamicDetailBean5 = dynamicVideoDetailFragment.c;
                        if (dynamicDetailBean5 != null && (club = dynamicDetailBean5.getClub()) != null && club.getClubId() > 0) {
                            int i5 = DynamicClubDetailActivity.n;
                            Context contextRequireContext = dynamicVideoDetailFragment.requireContext();
                            contextRequireContext.getClass();
                            c42.F(contextRequireContext, club.getClubId());
                        }
                        return Unit.a;
                    case 2:
                        ((Boolean) obj).getClass();
                        if (!dynamicVideoDetailFragment.T6()) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Video_Click_pause_1690);
                        }
                        return Boolean.FALSE;
                    case 3:
                        DynamicUserUpdate dynamicUserUpdate = (DynamicUserUpdate) obj;
                        if (dynamicUserUpdate == null) {
                            return Unit.a;
                        }
                        int op = dynamicUserUpdate.getOp();
                        if (op == 1) {
                            DynamicDetailBean dynamicDetailBean6 = dynamicVideoDetailFragment.c;
                            if (dynamicDetailBean6 != null && dynamicUserUpdate.getUid() == dynamicDetailBean6.getUid() && (dynamicDetailBean = dynamicVideoDetailFragment.c) != null) {
                                dynamicDetailBean.setBanComment(dynamicUserUpdate.getB());
                            }
                        } else if (op == 2) {
                            DynamicDetailBean dynamicDetailBean7 = dynamicVideoDetailFragment.c;
                            if (dynamicDetailBean7 != null && dynamicUserUpdate.getUid() == dynamicDetailBean7.getUid() && (dynamicDetailBean2 = dynamicVideoDetailFragment.c) != null) {
                                dynamicDetailBean2.setBanPublish(dynamicUserUpdate.getB());
                            }
                        } else if (op == 3 && (dynamicDetailBean3 = dynamicVideoDetailFragment.c) != null && (club2 = dynamicDetailBean3.getClub()) != null && dynamicUserUpdate.getClubId() == club2.getClubId() && (dynamicDetailBean4 = dynamicVideoDetailFragment.c) != null) {
                            dynamicDetailBean4.setClubBlackFlag(dynamicUserUpdate.getB() ? 1 : 0);
                        }
                        return Unit.a;
                    case 4:
                        DynamicDetailUpdate dynamicDetailUpdate = (DynamicDetailUpdate) obj;
                        if (dynamicDetailUpdate == null) {
                            return Unit.a;
                        }
                        if (dynamicDetailUpdate.getData().getId() != ((Number) dynamicVideoDetailFragment.d.getValue()).longValue()) {
                            return Unit.a;
                        }
                        DynamicDetailBean dynamicDetailBeanCopy$default = DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null);
                        dynamicVideoDetailFragment.c = dynamicDetailBeanCopy$default;
                        dynamicDetailBeanCopy$default.getClass();
                        dynamicVideoDetailFragment.U6(dynamicDetailBeanCopy$default);
                        return Unit.a;
                    default:
                        DynamicGiftUserUpdate dynamicGiftUserUpdate = (DynamicGiftUserUpdate) obj;
                        DynamicDetailBean dynamicDetailBean8 = dynamicVideoDetailFragment.c;
                        if (!Intrinsics.b(dynamicDetailBean8 != null ? Long.valueOf(dynamicDetailBean8.getId()) : null, dynamicGiftUserUpdate != null ? Long.valueOf(dynamicGiftUserUpdate.getId()) : null)) {
                            return Unit.a;
                        }
                        if (dynamicGiftUserUpdate == null || (data = dynamicGiftUserUpdate.getData()) == null) {
                            return Unit.a;
                        }
                        if (DemoCache.getDynamicGiftEffect(fo2.c(IAuthCore.class).getCurrentUid())) {
                            lc5 lc5Var24 = dynamicVideoDetailFragment.b;
                            if (lc5Var24 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var24.g.a(data);
                        }
                        return Unit.a;
                }
            }
        });
        AppViewModel.Companion companion = AppViewModel.Companion;
        final int i4 = 3;
        int i5 = 10;
        companion.get().getDynamicUserUpdate().e(getViewLifecycleOwner(), new u(i5, new Function1(this) { // from class: ra4
            public final /* synthetic */ DynamicVideoDetailFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                DynamicClubBean club;
                DynamicDetailBean dynamicDetailBean;
                DynamicDetailBean dynamicDetailBean2;
                DynamicDetailBean dynamicDetailBean3;
                DynamicClubBean club2;
                DynamicDetailBean dynamicDetailBean4;
                DynamicGiftUserBean data;
                int i6 = i4;
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.b;
                switch (i6) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        lc5 lc5Var110 = dynamicVideoDetailFragment.b;
                        if (zBooleanValue) {
                            if (lc5Var110 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var110.p.a();
                            lc5 lc5Var22 = dynamicVideoDetailFragment.b;
                            if (lc5Var22 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var22.r.setVisibility(4);
                        } else {
                            if (lc5Var110 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var110.p.b();
                            lc5 lc5Var23 = dynamicVideoDetailFragment.b;
                            if (lc5Var23 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var23.r.setVisibility(0);
                        }
                        return Unit.a;
                    case 1:
                        ((View) obj).getClass();
                        DynamicDetailBean dynamicDetailBean5 = dynamicVideoDetailFragment.c;
                        if (dynamicDetailBean5 != null && (club = dynamicDetailBean5.getClub()) != null && club.getClubId() > 0) {
                            int i7 = DynamicClubDetailActivity.n;
                            Context contextRequireContext = dynamicVideoDetailFragment.requireContext();
                            contextRequireContext.getClass();
                            c42.F(contextRequireContext, club.getClubId());
                        }
                        return Unit.a;
                    case 2:
                        ((Boolean) obj).getClass();
                        if (!dynamicVideoDetailFragment.T6()) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Video_Click_pause_1690);
                        }
                        return Boolean.FALSE;
                    case 3:
                        DynamicUserUpdate dynamicUserUpdate = (DynamicUserUpdate) obj;
                        if (dynamicUserUpdate == null) {
                            return Unit.a;
                        }
                        int op = dynamicUserUpdate.getOp();
                        if (op == 1) {
                            DynamicDetailBean dynamicDetailBean6 = dynamicVideoDetailFragment.c;
                            if (dynamicDetailBean6 != null && dynamicUserUpdate.getUid() == dynamicDetailBean6.getUid() && (dynamicDetailBean = dynamicVideoDetailFragment.c) != null) {
                                dynamicDetailBean.setBanComment(dynamicUserUpdate.getB());
                            }
                        } else if (op == 2) {
                            DynamicDetailBean dynamicDetailBean7 = dynamicVideoDetailFragment.c;
                            if (dynamicDetailBean7 != null && dynamicUserUpdate.getUid() == dynamicDetailBean7.getUid() && (dynamicDetailBean2 = dynamicVideoDetailFragment.c) != null) {
                                dynamicDetailBean2.setBanPublish(dynamicUserUpdate.getB());
                            }
                        } else if (op == 3 && (dynamicDetailBean3 = dynamicVideoDetailFragment.c) != null && (club2 = dynamicDetailBean3.getClub()) != null && dynamicUserUpdate.getClubId() == club2.getClubId() && (dynamicDetailBean4 = dynamicVideoDetailFragment.c) != null) {
                            dynamicDetailBean4.setClubBlackFlag(dynamicUserUpdate.getB() ? 1 : 0);
                        }
                        return Unit.a;
                    case 4:
                        DynamicDetailUpdate dynamicDetailUpdate = (DynamicDetailUpdate) obj;
                        if (dynamicDetailUpdate == null) {
                            return Unit.a;
                        }
                        if (dynamicDetailUpdate.getData().getId() != ((Number) dynamicVideoDetailFragment.d.getValue()).longValue()) {
                            return Unit.a;
                        }
                        DynamicDetailBean dynamicDetailBeanCopy$default = DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null);
                        dynamicVideoDetailFragment.c = dynamicDetailBeanCopy$default;
                        dynamicDetailBeanCopy$default.getClass();
                        dynamicVideoDetailFragment.U6(dynamicDetailBeanCopy$default);
                        return Unit.a;
                    default:
                        DynamicGiftUserUpdate dynamicGiftUserUpdate = (DynamicGiftUserUpdate) obj;
                        DynamicDetailBean dynamicDetailBean8 = dynamicVideoDetailFragment.c;
                        if (!Intrinsics.b(dynamicDetailBean8 != null ? Long.valueOf(dynamicDetailBean8.getId()) : null, dynamicGiftUserUpdate != null ? Long.valueOf(dynamicGiftUserUpdate.getId()) : null)) {
                            return Unit.a;
                        }
                        if (dynamicGiftUserUpdate == null || (data = dynamicGiftUserUpdate.getData()) == null) {
                            return Unit.a;
                        }
                        if (DemoCache.getDynamicGiftEffect(fo2.c(IAuthCore.class).getCurrentUid())) {
                            lc5 lc5Var24 = dynamicVideoDetailFragment.b;
                            if (lc5Var24 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var24.g.a(data);
                        }
                        return Unit.a;
                }
            }
        }));
        final int i6 = 4;
        companion.get().getDynamicUpdate().e(getViewLifecycleOwner(), new u(i5, new Function1(this) { // from class: ra4
            public final /* synthetic */ DynamicVideoDetailFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                DynamicClubBean club;
                DynamicDetailBean dynamicDetailBean;
                DynamicDetailBean dynamicDetailBean2;
                DynamicDetailBean dynamicDetailBean3;
                DynamicClubBean club2;
                DynamicDetailBean dynamicDetailBean4;
                DynamicGiftUserBean data;
                int i7 = i6;
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.b;
                switch (i7) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        lc5 lc5Var110 = dynamicVideoDetailFragment.b;
                        if (zBooleanValue) {
                            if (lc5Var110 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var110.p.a();
                            lc5 lc5Var22 = dynamicVideoDetailFragment.b;
                            if (lc5Var22 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var22.r.setVisibility(4);
                        } else {
                            if (lc5Var110 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var110.p.b();
                            lc5 lc5Var23 = dynamicVideoDetailFragment.b;
                            if (lc5Var23 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var23.r.setVisibility(0);
                        }
                        return Unit.a;
                    case 1:
                        ((View) obj).getClass();
                        DynamicDetailBean dynamicDetailBean5 = dynamicVideoDetailFragment.c;
                        if (dynamicDetailBean5 != null && (club = dynamicDetailBean5.getClub()) != null && club.getClubId() > 0) {
                            int i8 = DynamicClubDetailActivity.n;
                            Context contextRequireContext = dynamicVideoDetailFragment.requireContext();
                            contextRequireContext.getClass();
                            c42.F(contextRequireContext, club.getClubId());
                        }
                        return Unit.a;
                    case 2:
                        ((Boolean) obj).getClass();
                        if (!dynamicVideoDetailFragment.T6()) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Video_Click_pause_1690);
                        }
                        return Boolean.FALSE;
                    case 3:
                        DynamicUserUpdate dynamicUserUpdate = (DynamicUserUpdate) obj;
                        if (dynamicUserUpdate == null) {
                            return Unit.a;
                        }
                        int op = dynamicUserUpdate.getOp();
                        if (op == 1) {
                            DynamicDetailBean dynamicDetailBean6 = dynamicVideoDetailFragment.c;
                            if (dynamicDetailBean6 != null && dynamicUserUpdate.getUid() == dynamicDetailBean6.getUid() && (dynamicDetailBean = dynamicVideoDetailFragment.c) != null) {
                                dynamicDetailBean.setBanComment(dynamicUserUpdate.getB());
                            }
                        } else if (op == 2) {
                            DynamicDetailBean dynamicDetailBean7 = dynamicVideoDetailFragment.c;
                            if (dynamicDetailBean7 != null && dynamicUserUpdate.getUid() == dynamicDetailBean7.getUid() && (dynamicDetailBean2 = dynamicVideoDetailFragment.c) != null) {
                                dynamicDetailBean2.setBanPublish(dynamicUserUpdate.getB());
                            }
                        } else if (op == 3 && (dynamicDetailBean3 = dynamicVideoDetailFragment.c) != null && (club2 = dynamicDetailBean3.getClub()) != null && dynamicUserUpdate.getClubId() == club2.getClubId() && (dynamicDetailBean4 = dynamicVideoDetailFragment.c) != null) {
                            dynamicDetailBean4.setClubBlackFlag(dynamicUserUpdate.getB() ? 1 : 0);
                        }
                        return Unit.a;
                    case 4:
                        DynamicDetailUpdate dynamicDetailUpdate = (DynamicDetailUpdate) obj;
                        if (dynamicDetailUpdate == null) {
                            return Unit.a;
                        }
                        if (dynamicDetailUpdate.getData().getId() != ((Number) dynamicVideoDetailFragment.d.getValue()).longValue()) {
                            return Unit.a;
                        }
                        DynamicDetailBean dynamicDetailBeanCopy$default = DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null);
                        dynamicVideoDetailFragment.c = dynamicDetailBeanCopy$default;
                        dynamicDetailBeanCopy$default.getClass();
                        dynamicVideoDetailFragment.U6(dynamicDetailBeanCopy$default);
                        return Unit.a;
                    default:
                        DynamicGiftUserUpdate dynamicGiftUserUpdate = (DynamicGiftUserUpdate) obj;
                        DynamicDetailBean dynamicDetailBean8 = dynamicVideoDetailFragment.c;
                        if (!Intrinsics.b(dynamicDetailBean8 != null ? Long.valueOf(dynamicDetailBean8.getId()) : null, dynamicGiftUserUpdate != null ? Long.valueOf(dynamicGiftUserUpdate.getId()) : null)) {
                            return Unit.a;
                        }
                        if (dynamicGiftUserUpdate == null || (data = dynamicGiftUserUpdate.getData()) == null) {
                            return Unit.a;
                        }
                        if (DemoCache.getDynamicGiftEffect(fo2.c(IAuthCore.class).getCurrentUid())) {
                            lc5 lc5Var24 = dynamicVideoDetailFragment.b;
                            if (lc5Var24 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var24.g.a(data);
                        }
                        return Unit.a;
                }
            }
        }));
        final int i7 = 5;
        companion.get().getDynamicGiftUpdate().e(getViewLifecycleOwner(), new u(i5, new Function1(this) { // from class: ra4
            public final /* synthetic */ DynamicVideoDetailFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                DynamicClubBean club;
                DynamicDetailBean dynamicDetailBean;
                DynamicDetailBean dynamicDetailBean2;
                DynamicDetailBean dynamicDetailBean3;
                DynamicClubBean club2;
                DynamicDetailBean dynamicDetailBean4;
                DynamicGiftUserBean data;
                int i8 = i7;
                DynamicVideoDetailFragment dynamicVideoDetailFragment = this.b;
                switch (i8) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        lc5 lc5Var110 = dynamicVideoDetailFragment.b;
                        if (zBooleanValue) {
                            if (lc5Var110 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var110.p.a();
                            lc5 lc5Var22 = dynamicVideoDetailFragment.b;
                            if (lc5Var22 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var22.r.setVisibility(4);
                        } else {
                            if (lc5Var110 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var110.p.b();
                            lc5 lc5Var23 = dynamicVideoDetailFragment.b;
                            if (lc5Var23 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var23.r.setVisibility(0);
                        }
                        return Unit.a;
                    case 1:
                        ((View) obj).getClass();
                        DynamicDetailBean dynamicDetailBean5 = dynamicVideoDetailFragment.c;
                        if (dynamicDetailBean5 != null && (club = dynamicDetailBean5.getClub()) != null && club.getClubId() > 0) {
                            int i9 = DynamicClubDetailActivity.n;
                            Context contextRequireContext = dynamicVideoDetailFragment.requireContext();
                            contextRequireContext.getClass();
                            c42.F(contextRequireContext, club.getClubId());
                        }
                        return Unit.a;
                    case 2:
                        ((Boolean) obj).getClass();
                        if (!dynamicVideoDetailFragment.T6()) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Video_Click_pause_1690);
                        }
                        return Boolean.FALSE;
                    case 3:
                        DynamicUserUpdate dynamicUserUpdate = (DynamicUserUpdate) obj;
                        if (dynamicUserUpdate == null) {
                            return Unit.a;
                        }
                        int op = dynamicUserUpdate.getOp();
                        if (op == 1) {
                            DynamicDetailBean dynamicDetailBean6 = dynamicVideoDetailFragment.c;
                            if (dynamicDetailBean6 != null && dynamicUserUpdate.getUid() == dynamicDetailBean6.getUid() && (dynamicDetailBean = dynamicVideoDetailFragment.c) != null) {
                                dynamicDetailBean.setBanComment(dynamicUserUpdate.getB());
                            }
                        } else if (op == 2) {
                            DynamicDetailBean dynamicDetailBean7 = dynamicVideoDetailFragment.c;
                            if (dynamicDetailBean7 != null && dynamicUserUpdate.getUid() == dynamicDetailBean7.getUid() && (dynamicDetailBean2 = dynamicVideoDetailFragment.c) != null) {
                                dynamicDetailBean2.setBanPublish(dynamicUserUpdate.getB());
                            }
                        } else if (op == 3 && (dynamicDetailBean3 = dynamicVideoDetailFragment.c) != null && (club2 = dynamicDetailBean3.getClub()) != null && dynamicUserUpdate.getClubId() == club2.getClubId() && (dynamicDetailBean4 = dynamicVideoDetailFragment.c) != null) {
                            dynamicDetailBean4.setClubBlackFlag(dynamicUserUpdate.getB() ? 1 : 0);
                        }
                        return Unit.a;
                    case 4:
                        DynamicDetailUpdate dynamicDetailUpdate = (DynamicDetailUpdate) obj;
                        if (dynamicDetailUpdate == null) {
                            return Unit.a;
                        }
                        if (dynamicDetailUpdate.getData().getId() != ((Number) dynamicVideoDetailFragment.d.getValue()).longValue()) {
                            return Unit.a;
                        }
                        DynamicDetailBean dynamicDetailBeanCopy$default = DynamicDetailBean.copy$default(dynamicDetailUpdate.getData(), 0L, 0L, 0L, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, false, 0, false, 0L, 0, 0, false, false, false, (DynamicDetailMediaBean) null, (DynamicCommentBean) null, 0L, (DynamicDetailBean) null, 0, (DynamicAboutMeBean) null, (DynamicGiftUserBean) null, (List) null, (String) null, (DynamicClubBean) null, 0, 0, 0, false, 0, -1, 16383, (Object) null);
                        dynamicVideoDetailFragment.c = dynamicDetailBeanCopy$default;
                        dynamicDetailBeanCopy$default.getClass();
                        dynamicVideoDetailFragment.U6(dynamicDetailBeanCopy$default);
                        return Unit.a;
                    default:
                        DynamicGiftUserUpdate dynamicGiftUserUpdate = (DynamicGiftUserUpdate) obj;
                        DynamicDetailBean dynamicDetailBean8 = dynamicVideoDetailFragment.c;
                        if (!Intrinsics.b(dynamicDetailBean8 != null ? Long.valueOf(dynamicDetailBean8.getId()) : null, dynamicGiftUserUpdate != null ? Long.valueOf(dynamicGiftUserUpdate.getId()) : null)) {
                            return Unit.a;
                        }
                        if (dynamicGiftUserUpdate == null || (data = dynamicGiftUserUpdate.getData()) == null) {
                            return Unit.a;
                        }
                        if (DemoCache.getDynamicGiftEffect(fo2.c(IAuthCore.class).getCurrentUid())) {
                            lc5 lc5Var24 = dynamicVideoDetailFragment.b;
                            if (lc5Var24 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            lc5Var24.g.a(data);
                        }
                        return Unit.a;
                }
            }
        }));
        DynamicDetailBean dynamicDetailBean = this.c;
        if (dynamicDetailBean != null) {
            U6(dynamicDetailBean);
        }
        getChildFragmentManager().g0("SendGiftDialog_RESULT", this, new b63(this, 19));
    }

    @Override // defpackage.j56
    public final void x1(DynamicGiftListResponseBean dynamicGiftListResponseBean) {
        List list = dynamicGiftListResponseBean != null ? dynamicGiftListResponseBean.getList() : null;
        if (list != null && !list.isEmpty() && !this.q && DemoCache.getDynamicGiftEffect(fo2.c(IAuthCore.class).getCurrentUid())) {
            lc5 lc5Var = this.b;
            if (lc5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            lc5Var.g.b(dynamicGiftListResponseBean != null ? dynamicGiftListResponseBean.getList() : null);
        }
        this.q = true;
    }
}
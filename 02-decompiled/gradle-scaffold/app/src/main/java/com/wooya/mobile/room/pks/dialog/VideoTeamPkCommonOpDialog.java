package com.wooya.mobile.room.pks.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import com.tongdaxing.xchat_core.AppGlobalVariableKt;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView;
import com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog;
import com.wooya.mobile.room.presenter.video.PkViewPresenter;
import defpackage.n3e;
import defpackage.o66;
import defpackage.vo3;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@ev2(PkViewPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 */
public final class VideoTeamPkCommonOpDialog extends BaseMvpDialogFragment<o66, PkViewPresenter> implements o66 {
    public vo3 i;
    public final ta7 j;
    public final ta7 k;
    public final ta7 l;
    public final ta7 m;
    public final ta7 n;
    public final ta7 o;
    public Function0 p;
    public Function0 q;

        @m43(c = "com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog$onViewCreated$2", f = "VideoTeamPkCommonOpDialog.kt", l = {172}, m = "invokeSuspend", v = 2)
    final class AnonymousClass2 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        final /* synthetic */ Ref.IntRef $time;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ VideoTeamPkCommonOpDialog this$0;

                @m43(c = "com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog$onViewCreated$2$1", f = "VideoTeamPkCommonOpDialog.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            final /* synthetic */ Ref.IntRef $time;
            int label;
            final /* synthetic */ VideoTeamPkCommonOpDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog, Ref.IntRef intRef, in2<? super AnonymousClass1> in2Var) {
                super(2, in2Var);
                this.this$0 = videoTeamPkCommonOpDialog;
                this.$time = intRef;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new AnonymousClass1(this.this$0, this.$time, in2Var);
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
                VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog = this.this$0;
                vo3 vo3Var = videoTeamPkCommonOpDialog.i;
                if (vo3Var != null) {
                    vo3Var.b.setText(videoTeamPkCommonOpDialog.getString(R.string.confirm_countdown, new Object[]{String.valueOf(this.$time.element)}));
                    return Unit.a;
                }
                Intrinsics.h("binding");
                throw null;
            }
        }

                @m43(c = "com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog$onViewCreated$2$2", f = "VideoTeamPkCommonOpDialog.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class C٠٠٠٢2 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ VideoTeamPkCommonOpDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C٠٠٠٢2(VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog, in2<? super C٠٠٠٢2> in2Var) {
                super(2, in2Var);
                this.this$0 = videoTeamPkCommonOpDialog;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new C٠٠٠٢2(this.this$0, in2Var);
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
                this.this$0.dismissAllowingStateLoss();
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.IntRef intRef, VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog, in2<? super AnonymousClass2> in2Var) {
            super(2, in2Var);
            this.$time = intRef;
            this.this$0 = videoTeamPkCommonOpDialog;
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$time, this.this$0, in2Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0022  */
        /* JADX WARN: Code duplicated, block: B:13:0x002e A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002c -> B:14:0x002f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                np2 r0 = (np2) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r7.label
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L19
                if (r2 != r3) goto L12
                kotlin.b.b(r8)
                goto L2f
            L12:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                l10.k(r7)
                r7 = 0
                return r7
            L19:
                kotlin.b.b(r8)
            L1c:
                kotlin.jvm.internal.Ref$IntRef r8 = r7.$time
                int r8 = r8.element
                if (r8 <= 0) goto L42
                r7.L$0 = r0
                r7.label = r3
                r5 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r8 = kotlinx.coroutines.a.c(r5, r7)
                if (r8 != r1) goto L2f
                return r1
            L2f:
                kotlin.jvm.internal.Ref$IntRef r8 = r7.$time
                int r2 = r8.element
                int r2 = r2 + (-1)
                r8.element = r2
                com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog$onViewCreated$2$1 r2 = new com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog$onViewCreated$2$1
                com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog r5 = r7.this$0
                r2.<init>(r5, r8, r4)
                com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt.launchMain$default(r0, r4, r2, r3, r4)
                goto L1c
            L42:
                com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog$onViewCreated$2$2 r8 = new com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog$onViewCreated$2$2
                com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog r7 = r7.this$0
                r8.<init>(r7, r4)
                com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt.launchMain$default(r0, r4, r8, r3, r4)
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

        @m43(c = "com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog$onViewCreated$3", f = "VideoTeamPkCommonOpDialog.kt", l = {254}, m = "invokeSuspend", v = 2)
    final class AnonymousClass3 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        final /* synthetic */ Ref.IntRef $time;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ VideoTeamPkCommonOpDialog this$0;

                @m43(c = "com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog$onViewCreated$3$1", f = "VideoTeamPkCommonOpDialog.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            final /* synthetic */ Ref.IntRef $time;
            int label;
            final /* synthetic */ VideoTeamPkCommonOpDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog, Ref.IntRef intRef, in2<? super AnonymousClass1> in2Var) {
                super(2, in2Var);
                this.this$0 = videoTeamPkCommonOpDialog;
                this.$time = intRef;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new AnonymousClass1(this.this$0, this.$time, in2Var);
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
                VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog = this.this$0;
                vo3 vo3Var = videoTeamPkCommonOpDialog.i;
                if (vo3Var != null) {
                    vo3Var.b.setText(videoTeamPkCommonOpDialog.getString(R.string.confirm_countdown, new Object[]{String.valueOf(this.$time.element)}));
                    return Unit.a;
                }
                Intrinsics.h("binding");
                throw null;
            }
        }

                @m43(c = "com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog$onViewCreated$3$2", f = "VideoTeamPkCommonOpDialog.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ VideoTeamPkCommonOpDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog, in2<? super AnonymousClass2> in2Var) {
                super(2, in2Var);
                this.this$0 = videoTeamPkCommonOpDialog;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new AnonymousClass2(this.this$0, in2Var);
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
                this.this$0.dismissAllowingStateLoss();
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Ref.IntRef intRef, VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog, in2<? super AnonymousClass3> in2Var) {
            super(2, in2Var);
            this.$time = intRef;
            this.this$0 = videoTeamPkCommonOpDialog;
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$time, this.this$0, in2Var);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0022  */
        /* JADX WARN: Code duplicated, block: B:13:0x002e A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002c -> B:14:0x002f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                np2 r0 = (np2) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r7.label
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L19
                if (r2 != r3) goto L12
                kotlin.b.b(r8)
                goto L2f
            L12:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                l10.k(r7)
                r7 = 0
                return r7
            L19:
                kotlin.b.b(r8)
            L1c:
                kotlin.jvm.internal.Ref$IntRef r8 = r7.$time
                int r8 = r8.element
                if (r8 <= 0) goto L42
                r7.L$0 = r0
                r7.label = r3
                r5 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r8 = kotlinx.coroutines.a.c(r5, r7)
                if (r8 != r1) goto L2f
                return r1
            L2f:
                kotlin.jvm.internal.Ref$IntRef r8 = r7.$time
                int r2 = r8.element
                int r2 = r2 + (-1)
                r8.element = r2
                com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog$onViewCreated$3$1 r2 = new com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog$onViewCreated$3$1
                com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog r5 = r7.this$0
                r2.<init>(r5, r8, r4)
                com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt.launchMain$default(r0, r4, r2, r3, r4)
                goto L1c
            L42:
                com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog$onViewCreated$3$2 r8 = new com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog$onViewCreated$3$2
                com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog r7 = r7.this$0
                r8.<init>(r7, r4)
                com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt.launchMain$default(r0, r4, r8, r3, r4)
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public VideoTeamPkCommonOpDialog() {
        final int i = 0;
        this.j = kotlin.a.b(new Function0(this) { // from class: v8e
            public final /* synthetic */ VideoTeamPkCommonOpDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getString("VideoTeamPkCommonOpDialog_RESULT_TYPE");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("tip");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("leftText");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("rightText");
                        }
                        return null;
                    case 4:
                        Bundle arguments5 = videoTeamPkCommonOpDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("roomId") : 0L);
                    default:
                        Bundle arguments6 = videoTeamPkCommonOpDialog.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("countDown") : 0);
                }
            }
        });
        final int i2 = 1;
        this.k = kotlin.a.b(new Function0(this) { // from class: v8e
            public final /* synthetic */ VideoTeamPkCommonOpDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getString("VideoTeamPkCommonOpDialog_RESULT_TYPE");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("tip");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("leftText");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("rightText");
                        }
                        return null;
                    case 4:
                        Bundle arguments5 = videoTeamPkCommonOpDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("roomId") : 0L);
                    default:
                        Bundle arguments6 = videoTeamPkCommonOpDialog.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("countDown") : 0);
                }
            }
        });
        final int i3 = 2;
        this.l = kotlin.a.b(new Function0(this) { // from class: v8e
            public final /* synthetic */ VideoTeamPkCommonOpDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getString("VideoTeamPkCommonOpDialog_RESULT_TYPE");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("tip");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("leftText");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("rightText");
                        }
                        return null;
                    case 4:
                        Bundle arguments5 = videoTeamPkCommonOpDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("roomId") : 0L);
                    default:
                        Bundle arguments6 = videoTeamPkCommonOpDialog.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("countDown") : 0);
                }
            }
        });
        final int i4 = 3;
        this.m = kotlin.a.b(new Function0(this) { // from class: v8e
            public final /* synthetic */ VideoTeamPkCommonOpDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getString("VideoTeamPkCommonOpDialog_RESULT_TYPE");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("tip");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("leftText");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("rightText");
                        }
                        return null;
                    case 4:
                        Bundle arguments5 = videoTeamPkCommonOpDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("roomId") : 0L);
                    default:
                        Bundle arguments6 = videoTeamPkCommonOpDialog.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("countDown") : 0);
                }
            }
        });
        final int i5 = 4;
        this.n = kotlin.a.b(new Function0(this) { // from class: v8e
            public final /* synthetic */ VideoTeamPkCommonOpDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i6 = i5;
                VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog = this.b;
                switch (i6) {
                    case 0:
                        Bundle arguments = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getString("VideoTeamPkCommonOpDialog_RESULT_TYPE");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("tip");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("leftText");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("rightText");
                        }
                        return null;
                    case 4:
                        Bundle arguments5 = videoTeamPkCommonOpDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("roomId") : 0L);
                    default:
                        Bundle arguments6 = videoTeamPkCommonOpDialog.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("countDown") : 0);
                }
            }
        });
        final int i6 = 5;
        this.o = kotlin.a.b(new Function0(this) { // from class: v8e
            public final /* synthetic */ VideoTeamPkCommonOpDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i7 = i6;
                VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog = this.b;
                switch (i7) {
                    case 0:
                        Bundle arguments = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments != null) {
                            return arguments.getString("VideoTeamPkCommonOpDialog_RESULT_TYPE");
                        }
                        return null;
                    case 1:
                        Bundle arguments2 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("tip");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("leftText");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = videoTeamPkCommonOpDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("rightText");
                        }
                        return null;
                    case 4:
                        Bundle arguments5 = videoTeamPkCommonOpDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("roomId") : 0L);
                    default:
                        Bundle arguments6 = videoTeamPkCommonOpDialog.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("countDown") : 0);
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int S6() {
        return 17;
    }

    public final String U6() {
        return (String) this.k.getValue();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        vo3 vo3VarInflate = vo3.inflate(layoutInflater);
        vo3VarInflate.getClass();
        this.i = vo3VarInflate;
        if (vo3VarInflate != null) {
            return vo3VarInflate.getRoot();
        }
        Intrinsics.h("binding");
        throw null;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jLongValue = ((Number) this.n.getValue()).longValue();
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new VideoTeamPkCommonOpDialog$onCreateView$$inlined$observeRoomEvent$1(jLongValue, null, this), 1, (Object) null);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        n3e n3eVar = new n3e(this, 7);
        hq5 hq5Var = new hq5(21);
        ba6 ba6Var = new ba6(contextRequireContext);
        ba6Var.c = R.mipmap.ic_pks_team_dialog_borad;
        ia6.a(ba6Var);
        ba6Var.d = new ex5(6, hq5Var, n3eVar);
        lyb.a(contextRequireContext).a(ba6Var.a());
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        String str = (String) this.j.getValue();
        if (Intrinsics.b(str, "VideoTeamPkCommonOpDialog_RESULT_CALLBACK")) {
            ta7 ta7Var = this.o;
            int iIntValue = ((Number) ta7Var.getValue()).intValue();
            vo3 vo3Var = this.i;
            ta7 ta7Var2 = this.m;
            if (iIntValue > 0) {
                if (vo3Var == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                vo3Var.b.setText(getString(R.string.confirm_countdown, new Object[]{String.valueOf(((Number) ta7Var.getValue()).intValue())}));
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = ((Number) ta7Var.getValue()).intValue();
                CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new AnonymousClass2(intRef, this, null), 1, (Object) null);
            } else {
                if (vo3Var == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                vo3Var.b.setText((String) ta7Var2.getValue());
            }
            vo3 vo3Var2 = this.i;
            if (vo3Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            MarqueeAutoTextView marqueeAutoTextView = vo3Var2.a;
            ta7 ta7Var3 = this.l;
            CommonViewExtKt.visible(marqueeAutoTextView, !TextUtils.isEmpty((String) ta7Var3.getValue()));
            vo3 vo3Var3 = this.i;
            if (vo3Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.visible(vo3Var3.b, !TextUtils.isEmpty((String) ta7Var2.getValue()) || ((Number) ta7Var.getValue()).intValue() > 0);
            vo3 vo3Var4 = this.i;
            if (vo3Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var4.a.setText((String) ta7Var3.getValue());
            vo3 vo3Var5 = this.i;
            if (vo3Var5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var5.f.setText(U6());
        } else if (Intrinsics.b(str, "VideoTeamPkCommonOpDialog_RESULT_INVATE_TIME_OUT")) {
            vo3 vo3Var6 = this.i;
            if (vo3Var6 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.visible(vo3Var6.a, false);
            vo3 vo3Var7 = this.i;
            if (vo3Var7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.visible(vo3Var7.b, true);
            vo3 vo3Var8 = this.i;
            if (vo3Var8 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var8.b.setText(R.string.confirm);
            vo3 vo3Var9 = this.i;
            if (vo3Var9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var9.f.setText(U6());
        } else if (Intrinsics.b(str, "VideoTeamPkCommonOpDialog_RESULT_WIN")) {
            vo3 vo3Var10 = this.i;
            if (vo3Var10 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            AppGlobalVariableKt.loadResourceByOnlineId(vo3Var10.e, R.string.ic_pks_enter_title2);
            vo3 vo3Var11 = this.i;
            if (vo3Var11 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(vo3Var11.d);
            vo3 vo3Var12 = this.i;
            if (vo3Var12 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(vo3Var12.a);
            vo3 vo3Var13 = this.i;
            if (vo3Var13 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(vo3Var13.b);
            vo3 vo3Var14 = this.i;
            if (vo3Var14 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var14.b.setText(R.string.confirm);
            vo3 vo3Var15 = this.i;
            if (vo3Var15 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var15.f.setText(U6());
        } else if (Intrinsics.b(str, "VideoTeamPkCommonOpDialog_RESULT_ING_CLOSE")) {
            vo3 vo3Var16 = this.i;
            if (vo3Var16 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(vo3Var16.d);
            vo3 vo3Var17 = this.i;
            if (vo3Var17 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(vo3Var17.a);
            vo3 vo3Var18 = this.i;
            if (vo3Var18 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(vo3Var18.b);
            vo3 vo3Var19 = this.i;
            if (vo3Var19 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var19.a.setText(R.string.cancel);
            vo3 vo3Var20 = this.i;
            if (vo3Var20 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var20.b.setText(R.string.pks_exit);
            vo3 vo3Var21 = this.i;
            if (vo3Var21 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var21.f.setText(U6());
        } else if (Intrinsics.b(str, "VideoTeamPkCommonOpDialog_RESULT_LEADER_REJECT")) {
            vo3 vo3Var22 = this.i;
            if (vo3Var22 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(vo3Var22.a);
            vo3 vo3Var23 = this.i;
            if (vo3Var23 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(vo3Var23.b);
            vo3 vo3Var24 = this.i;
            if (vo3Var24 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var24.a.setText(R.string.cancel);
            vo3 vo3Var25 = this.i;
            if (vo3Var25 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var25.b.setText(R.string.pks_invite_other);
            vo3 vo3Var26 = this.i;
            if (vo3Var26 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var26.f.setText(U6());
        } else if (Intrinsics.b(str, "VideoTeamPkCommonOpDialog_RESULT_CHANGE_CAPTAIN")) {
            vo3 vo3Var27 = this.i;
            if (vo3Var27 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(vo3Var27.a);
            vo3 vo3Var28 = this.i;
            if (vo3Var28 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(vo3Var28.b);
            vo3 vo3Var29 = this.i;
            if (vo3Var29 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var29.a.setText(R.string.pks_exit2);
            vo3 vo3Var30 = this.i;
            if (vo3Var30 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var30.b.setText(R.string.confirm);
            vo3 vo3Var31 = this.i;
            if (vo3Var31 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var31.f.setText(U6());
        } else if (Intrinsics.b(str, "VideoTeamPkCommonOpDialog_RESULT_READY_TIME_OUT")) {
            vo3 vo3Var32 = this.i;
            if (vo3Var32 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(vo3Var32.d);
            vo3 vo3Var33 = this.i;
            if (vo3Var33 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(vo3Var33.a);
            vo3 vo3Var34 = this.i;
            if (vo3Var34 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(vo3Var34.b);
            vo3 vo3Var35 = this.i;
            if (vo3Var35 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var35.b.setText(R.string.confirm);
            vo3 vo3Var36 = this.i;
            if (vo3Var36 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var36.f.setText(U6());
        } else if (Intrinsics.b(str, "VideoTeamPkCommonOpDialog_RESULT_SURRENDER")) {
            vo3 vo3Var37 = this.i;
            if (vo3Var37 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(vo3Var37.d);
            vo3 vo3Var38 = this.i;
            if (vo3Var38 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(vo3Var38.a);
            vo3 vo3Var39 = this.i;
            if (vo3Var39 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(vo3Var39.b);
            vo3 vo3Var40 = this.i;
            if (vo3Var40 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var40.b.setText(getString(R.string.confirm_countdown, new Object[]{"5"}));
            vo3 vo3Var41 = this.i;
            if (vo3Var41 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            vo3Var41.f.setText(U6());
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = 5;
            CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new AnonymousClass3(intRef2, this, null), 1, (Object) null);
        }
        vo3 vo3Var42 = this.i;
        if (vo3Var42 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vo3Var42.b.setOnClickListener(new View.OnClickListener() { // from class: w8e
            public final void onClick(View view2) {
                VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog = this.a;
                Function0 function0 = videoTeamPkCommonOpDialog.q;
                if (function0 != null) {
                    function0.invoke();
                }
                videoTeamPkCommonOpDialog.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("VideoTeamPkCommonOpDialog_RESULT_TYPE", (String) videoTeamPkCommonOpDialog.j.getValue()), new Pair("VideoTeamPkCommonOpDialog_BT_TYPE", "VideoTeamPkCommonOpDialog_TYPE_OK")}), "VideoTeamPkCommonOpDialog_RESULT");
                videoTeamPkCommonOpDialog.dismissAllowingStateLoss();
            }
        });
        vo3 vo3Var43 = this.i;
        if (vo3Var43 != null) {
            vo3Var43.a.setOnClickListener(new View.OnClickListener() { // from class: x8e
                public final void onClick(View view2) {
                    VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialog = this.a;
                    Function0 function0 = videoTeamPkCommonOpDialog.p;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    videoTeamPkCommonOpDialog.getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("VideoTeamPkCommonOpDialog_RESULT_TYPE", (String) videoTeamPkCommonOpDialog.j.getValue()), new Pair("VideoTeamPkCommonOpDialog_BT_TYPE", "VideoTeamPkCommonOpDialog_TYPE_CANCEL")}), "VideoTeamPkCommonOpDialog_RESULT");
                    videoTeamPkCommonOpDialog.dismissAllowingStateLoss();
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void show(a0 a0Var, String str) {
        androidx.fragment.app.a aVarF = zk3.f(a0Var, a0Var);
        ((kg5) aVarF).p = true;
        aVarF.d(0, this, str, 1);
        aVarF.i(true, true);
    }
}
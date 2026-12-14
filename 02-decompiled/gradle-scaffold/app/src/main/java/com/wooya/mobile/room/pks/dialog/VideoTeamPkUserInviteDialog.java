package com.wooya.mobile.room.pks.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.pks.dialog.VideoTeamPkUserInviteDialog;
import com.wooya.mobile.room.presenter.video.PkViewPresenter;
import com.wooya.mobile.ui.widget.view.CircleImageView;
import defpackage.bp3;
import defpackage.o66;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
public final class VideoTeamPkUserInviteDialog extends BaseMvpDialogFragment<o66, PkViewPresenter> implements o66 {
    public bp3 i;
    public final ta7 j;
    public final ta7 k;
    public final ta7 l;
    public final ta7 m;
    public final ta7 n;
    public final ta7 o;
    public final ta7 p;

        @m43(c = "com.wooya.mobile.room.pks.dialog.VideoTeamPkUserInviteDialog$onViewCreated$5", f = "VideoTeamPkUserInviteDialog.kt", l = {147}, m = "invokeSuspend", v = 2)
    final class AnonymousClass5 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

                @m43(c = "com.wooya.mobile.room.pks.dialog.VideoTeamPkUserInviteDialog$onViewCreated$5$1", f = "VideoTeamPkUserInviteDialog.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            final /* synthetic */ Ref.LongRef $time;
            int label;
            final /* synthetic */ VideoTeamPkUserInviteDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VideoTeamPkUserInviteDialog videoTeamPkUserInviteDialog, Ref.LongRef longRef, in2<? super AnonymousClass1> in2Var) {
                super(2, in2Var);
                this.this$0 = videoTeamPkUserInviteDialog;
                this.$time = longRef;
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
                VideoTeamPkUserInviteDialog videoTeamPkUserInviteDialog = this.this$0;
                bp3 bp3Var = videoTeamPkUserInviteDialog.i;
                if (bp3Var == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                bp3Var.a.setText(videoTeamPkUserInviteDialog.getResources().getString(R.string.room_audio_pk_rejected, new Object[]{String.valueOf(this.$time.element)}));
                this.$time.element--;
                return Unit.a;
            }
        }

        public AnonymousClass5(in2<? super AnonymousClass5> in2Var) {
            super(2, in2Var);
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            AnonymousClass5 anonymousClass5 = VideoTeamPkUserInviteDialog.this.new AnonymousClass5(in2Var);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Ref.LongRef longRef;
            np2 np2Var = (np2) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                Ref.LongRef longRef2 = new Ref.LongRef();
                longRef2.element = ((Number) VideoTeamPkUserInviteDialog.this.o.getValue()).longValue();
                longRef = longRef2;
            } else {
                if (i != 1) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                longRef = (Ref.LongRef) this.L$1;
                kotlin.b.b(obj);
            }
            do {
                long j = longRef.element;
                VideoTeamPkUserInviteDialog videoTeamPkUserInviteDialog = VideoTeamPkUserInviteDialog.this;
                if (j <= 0) {
                    videoTeamPkUserInviteDialog.dismissAllowingStateLoss();
                    return Unit.a;
                }
                CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new AnonymousClass1(videoTeamPkUserInviteDialog, longRef, null), 1, (Object) null);
                this.L$0 = np2Var;
                this.L$1 = longRef;
                this.label = 1;
            } while (kotlinx.coroutines.a.c(1000L, this) != coroutineSingletons);
            return coroutineSingletons;
        }
    }

    public VideoTeamPkUserInviteDialog() {
        final int i = 0;
        this.j = kotlin.a.b(new Function0(this) { // from class: o9e
            public final /* synthetic */ VideoTeamPkUserInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                VideoTeamPkUserInviteDialog videoTeamPkUserInviteDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("pkId") : 0L);
                    case 1:
                        Bundle arguments2 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("nick");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkUserInviteDialog.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isRed") : false);
                    case 3:
                        Bundle arguments4 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getStringArrayList("redAvatar");
                        }
                        return null;
                    case 4:
                        Bundle arguments5 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getStringArrayList("blueAvatar");
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments6 != null ? arguments6.getLong("countDown") : 0L);
                    default:
                        Bundle arguments7 = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments7 != null ? arguments7.getLong("time") : 0L);
                }
            }
        });
        final int i2 = 1;
        this.k = kotlin.a.b(new Function0(this) { // from class: o9e
            public final /* synthetic */ VideoTeamPkUserInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                VideoTeamPkUserInviteDialog videoTeamPkUserInviteDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("pkId") : 0L);
                    case 1:
                        Bundle arguments2 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("nick");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkUserInviteDialog.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isRed") : false);
                    case 3:
                        Bundle arguments4 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getStringArrayList("redAvatar");
                        }
                        return null;
                    case 4:
                        Bundle arguments5 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getStringArrayList("blueAvatar");
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments6 != null ? arguments6.getLong("countDown") : 0L);
                    default:
                        Bundle arguments7 = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments7 != null ? arguments7.getLong("time") : 0L);
                }
            }
        });
        final int i3 = 2;
        this.l = kotlin.a.b(new Function0(this) { // from class: o9e
            public final /* synthetic */ VideoTeamPkUserInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                VideoTeamPkUserInviteDialog videoTeamPkUserInviteDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("pkId") : 0L);
                    case 1:
                        Bundle arguments2 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("nick");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkUserInviteDialog.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isRed") : false);
                    case 3:
                        Bundle arguments4 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getStringArrayList("redAvatar");
                        }
                        return null;
                    case 4:
                        Bundle arguments5 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getStringArrayList("blueAvatar");
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments6 != null ? arguments6.getLong("countDown") : 0L);
                    default:
                        Bundle arguments7 = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments7 != null ? arguments7.getLong("time") : 0L);
                }
            }
        });
        final int i4 = 3;
        this.m = kotlin.a.b(new Function0(this) { // from class: o9e
            public final /* synthetic */ VideoTeamPkUserInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                VideoTeamPkUserInviteDialog videoTeamPkUserInviteDialog = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("pkId") : 0L);
                    case 1:
                        Bundle arguments2 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("nick");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkUserInviteDialog.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isRed") : false);
                    case 3:
                        Bundle arguments4 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getStringArrayList("redAvatar");
                        }
                        return null;
                    case 4:
                        Bundle arguments5 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getStringArrayList("blueAvatar");
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments6 != null ? arguments6.getLong("countDown") : 0L);
                    default:
                        Bundle arguments7 = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments7 != null ? arguments7.getLong("time") : 0L);
                }
            }
        });
        final int i5 = 4;
        this.n = kotlin.a.b(new Function0(this) { // from class: o9e
            public final /* synthetic */ VideoTeamPkUserInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i6 = i5;
                VideoTeamPkUserInviteDialog videoTeamPkUserInviteDialog = this.b;
                switch (i6) {
                    case 0:
                        Bundle arguments = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("pkId") : 0L);
                    case 1:
                        Bundle arguments2 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("nick");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkUserInviteDialog.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isRed") : false);
                    case 3:
                        Bundle arguments4 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getStringArrayList("redAvatar");
                        }
                        return null;
                    case 4:
                        Bundle arguments5 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getStringArrayList("blueAvatar");
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments6 != null ? arguments6.getLong("countDown") : 0L);
                    default:
                        Bundle arguments7 = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments7 != null ? arguments7.getLong("time") : 0L);
                }
            }
        });
        final int i6 = 5;
        this.o = kotlin.a.b(new Function0(this) { // from class: o9e
            public final /* synthetic */ VideoTeamPkUserInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i7 = i6;
                VideoTeamPkUserInviteDialog videoTeamPkUserInviteDialog = this.b;
                switch (i7) {
                    case 0:
                        Bundle arguments = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("pkId") : 0L);
                    case 1:
                        Bundle arguments2 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("nick");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkUserInviteDialog.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isRed") : false);
                    case 3:
                        Bundle arguments4 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getStringArrayList("redAvatar");
                        }
                        return null;
                    case 4:
                        Bundle arguments5 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getStringArrayList("blueAvatar");
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments6 != null ? arguments6.getLong("countDown") : 0L);
                    default:
                        Bundle arguments7 = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments7 != null ? arguments7.getLong("time") : 0L);
                }
            }
        });
        final int i7 = 6;
        this.p = kotlin.a.b(new Function0(this) { // from class: o9e
            public final /* synthetic */ VideoTeamPkUserInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i8 = i7;
                VideoTeamPkUserInviteDialog videoTeamPkUserInviteDialog = this.b;
                switch (i8) {
                    case 0:
                        Bundle arguments = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("pkId") : 0L);
                    case 1:
                        Bundle arguments2 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("nick");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkUserInviteDialog.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isRed") : false);
                    case 3:
                        Bundle arguments4 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getStringArrayList("redAvatar");
                        }
                        return null;
                    case 4:
                        Bundle arguments5 = videoTeamPkUserInviteDialog.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getStringArrayList("blueAvatar");
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments6 != null ? arguments6.getLong("countDown") : 0L);
                    default:
                        Bundle arguments7 = videoTeamPkUserInviteDialog.getArguments();
                        return Long.valueOf(arguments7 != null ? arguments7.getLong("time") : 0L);
                }
            }
        });
    }

    @Override // defpackage.o66
    public final void C2(Boolean bool) {
        if (bool.equals(Boolean.TRUE)) {
            getParentFragmentManager().f0(ep.g(), "VideoTeamPkUserInviteDialog_RESULT_OK");
        }
        dismissAllowingStateLoss();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int S6() {
        return 17;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        bp3 bp3VarInflate = bp3.inflate(layoutInflater);
        bp3VarInflate.getClass();
        this.i = bp3VarInflate;
        if (bp3VarInflate != null) {
            return bp3VarInflate.getRoot();
        }
        Intrinsics.h("binding");
        throw null;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        Resources resources;
        int i;
        view.getClass();
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        bp3 bp3Var = this.i;
        if (bp3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int i2 = 0;
        for (Object obj : y42.d(new CircleImageView[]{bp3Var.c, bp3Var.d, bp3Var.e, bp3Var.f})) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                y42.n();
                throw null;
            }
            CircleImageView circleImageView = (CircleImageView) obj;
            ArrayList arrayList = (ArrayList) this.m.getValue();
            String str = arrayList != null ? (String) CollectionsKt.N(i2, arrayList) : null;
            if (TextUtils.isEmpty(str)) {
                circleImageView.setImageResource(R.mipmap.ic_pks_team_invate_avatar_defalut_red);
            } else {
                CommonViewExtKt.setVisible(circleImageView);
                com.tongdaxing.erban.libcommon.glide.a.g(circleImageView, str, false, 0, 6);
            }
            i2 = i3;
        }
        bp3 bp3Var2 = this.i;
        if (bp3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int i4 = 0;
        for (Object obj2 : y42.d(new CircleImageView[]{bp3Var2.g, bp3Var2.h, bp3Var2.i, bp3Var2.j})) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                y42.n();
                throw null;
            }
            CircleImageView circleImageView2 = (CircleImageView) obj2;
            ArrayList arrayList2 = (ArrayList) this.n.getValue();
            String str2 = arrayList2 != null ? (String) CollectionsKt.N(i4, arrayList2) : null;
            if (TextUtils.isEmpty(str2)) {
                circleImageView2.setImageResource(R.mipmap.ic_pks_team_invate_avatar_defalut_blue);
            } else {
                CommonViewExtKt.setVisible(circleImageView2);
                com.tongdaxing.erban.libcommon.glide.a.g(circleImageView2, str2, false, 0, 6);
            }
            i4 = i5;
        }
        bp3 bp3Var3 = this.i;
        if (bp3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bp3Var3.k.setText(getResources().getString(R.string.pks_time, new Object[]{String.valueOf((((Number) this.p.getValue()).longValue() / 60) / 1000)}));
        bp3 bp3Var4 = this.i;
        if (bp3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        TextView textView = bp3Var4.l;
        Resources resources2 = getResources();
        String str3 = (String) this.k.getValue();
        if (((Boolean) this.l.getValue()).booleanValue()) {
            resources = getResources();
            i = R.string.pks_red;
        } else {
            resources = getResources();
            i = R.string.pks_blue;
        }
        textView.setText(resources2.getString(R.string.pks_invite_tip2, new Object[]{str3, resources.getString(i)}));
        bp3 bp3Var5 = this.i;
        if (bp3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bp3Var5.a.setOnClickListener(new View.OnClickListener() { // from class: m9e
            public final void onClick(View view2) {
                VideoTeamPkUserInviteDialog videoTeamPkUserInviteDialog = this.a;
                jm3 dialogManager = videoTeamPkUserInviteDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                PkViewPresenter mvpPresenter = videoTeamPkUserInviteDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    mvpPresenter.k(((Number) videoTeamPkUserInviteDialog.j.getValue()).longValue(), false);
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.members_reject_PK_1670);
            }
        });
        bp3 bp3Var6 = this.i;
        if (bp3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        bp3Var6.b.setOnClickListener(new View.OnClickListener() { // from class: n9e
            public final void onClick(View view2) {
                VideoTeamPkUserInviteDialog videoTeamPkUserInviteDialog = this.a;
                jm3 dialogManager = videoTeamPkUserInviteDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                PkViewPresenter mvpPresenter = videoTeamPkUserInviteDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    mvpPresenter.k(((Number) videoTeamPkUserInviteDialog.j.getValue()).longValue(), true);
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.members_accept_PK_1670);
            }
        });
        CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new AnonymousClass5(null), 1, (Object) null);
    }

    public final void show(a0 a0Var, String str) {
        androidx.fragment.app.a aVarF = zk3.f(a0Var, a0Var);
        ((kg5) aVarF).p = true;
        aVarF.d(0, this, str, 1);
        aVarF.i(true, true);
    }
}
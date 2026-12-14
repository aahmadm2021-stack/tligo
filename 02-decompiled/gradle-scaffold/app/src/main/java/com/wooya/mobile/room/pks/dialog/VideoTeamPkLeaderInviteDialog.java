package com.wooya.mobile.room.pks.dialog;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.pks.dialog.VideoTeamPkLeaderInviteDialog;
import com.wooya.mobile.room.presenter.video.PkViewPresenter;
import defpackage.n3e;
import defpackage.o66;
import defpackage.yo3;
import kotlin.Metadata;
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
public final class VideoTeamPkLeaderInviteDialog extends BaseMvpDialogFragment<o66, PkViewPresenter> implements o66 {
    public yo3 i;
    public final ta7 j;
    public final ta7 k;
    public final ta7 l;
    public final ta7 m;
    public final ta7 n;

        @m43(c = "com.wooya.mobile.room.pks.dialog.VideoTeamPkLeaderInviteDialog$onViewCreated$3", f = "VideoTeamPkLeaderInviteDialog.kt", l = {102}, m = "invokeSuspend", v = 2)
    final class AnonymousClass3 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

                @m43(c = "com.wooya.mobile.room.pks.dialog.VideoTeamPkLeaderInviteDialog$onViewCreated$3$1", f = "VideoTeamPkLeaderInviteDialog.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            final /* synthetic */ Ref.LongRef $time;
            int label;
            final /* synthetic */ VideoTeamPkLeaderInviteDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VideoTeamPkLeaderInviteDialog videoTeamPkLeaderInviteDialog, Ref.LongRef longRef, in2<? super AnonymousClass1> in2Var) {
                super(2, in2Var);
                this.this$0 = videoTeamPkLeaderInviteDialog;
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
                VideoTeamPkLeaderInviteDialog videoTeamPkLeaderInviteDialog = this.this$0;
                yo3 yo3Var = videoTeamPkLeaderInviteDialog.i;
                if (yo3Var == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                yo3Var.a.setText(videoTeamPkLeaderInviteDialog.getResources().getString(R.string.room_audio_pk_rejected, new Object[]{String.valueOf(this.$time.element)}));
                this.$time.element--;
                return Unit.a;
            }
        }

        public AnonymousClass3(in2<? super AnonymousClass3> in2Var) {
            super(2, in2Var);
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            AnonymousClass3 anonymousClass3 = VideoTeamPkLeaderInviteDialog.this.new AnonymousClass3(in2Var);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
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
                longRef2.element = ((Number) VideoTeamPkLeaderInviteDialog.this.l.getValue()).longValue();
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
                VideoTeamPkLeaderInviteDialog videoTeamPkLeaderInviteDialog = VideoTeamPkLeaderInviteDialog.this;
                if (j <= 0) {
                    videoTeamPkLeaderInviteDialog.dismissAllowingStateLoss();
                    return Unit.a;
                }
                CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new AnonymousClass1(videoTeamPkLeaderInviteDialog, longRef, null), 1, (Object) null);
                this.L$0 = np2Var;
                this.L$1 = longRef;
                this.label = 1;
            } while (kotlinx.coroutines.a.c(1000L, this) != coroutineSingletons);
            return coroutineSingletons;
        }
    }

    public VideoTeamPkLeaderInviteDialog() {
        final int i = 0;
        this.j = kotlin.a.b(new Function0(this) { // from class: y8e
            public final /* synthetic */ VideoTeamPkLeaderInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                VideoTeamPkLeaderInviteDialog videoTeamPkLeaderInviteDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("pkId") : 0L);
                    case 1:
                        Bundle arguments2 = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("time") : 0L);
                    case 2:
                        Bundle arguments3 = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("countdown") : 0L);
                    case 3:
                        Bundle arguments4 = videoTeamPkLeaderInviteDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("nick");
                        }
                        return null;
                    default:
                        Bundle arguments5 = videoTeamPkLeaderInviteDialog.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getString("avatar");
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.k = kotlin.a.b(new Function0(this) { // from class: y8e
            public final /* synthetic */ VideoTeamPkLeaderInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                VideoTeamPkLeaderInviteDialog videoTeamPkLeaderInviteDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("pkId") : 0L);
                    case 1:
                        Bundle arguments2 = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("time") : 0L);
                    case 2:
                        Bundle arguments3 = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("countdown") : 0L);
                    case 3:
                        Bundle arguments4 = videoTeamPkLeaderInviteDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("nick");
                        }
                        return null;
                    default:
                        Bundle arguments5 = videoTeamPkLeaderInviteDialog.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getString("avatar");
                        }
                        return null;
                }
            }
        });
        final int i3 = 2;
        this.l = kotlin.a.b(new Function0(this) { // from class: y8e
            public final /* synthetic */ VideoTeamPkLeaderInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                VideoTeamPkLeaderInviteDialog videoTeamPkLeaderInviteDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("pkId") : 0L);
                    case 1:
                        Bundle arguments2 = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("time") : 0L);
                    case 2:
                        Bundle arguments3 = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("countdown") : 0L);
                    case 3:
                        Bundle arguments4 = videoTeamPkLeaderInviteDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("nick");
                        }
                        return null;
                    default:
                        Bundle arguments5 = videoTeamPkLeaderInviteDialog.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getString("avatar");
                        }
                        return null;
                }
            }
        });
        final int i4 = 3;
        this.m = kotlin.a.b(new Function0(this) { // from class: y8e
            public final /* synthetic */ VideoTeamPkLeaderInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                VideoTeamPkLeaderInviteDialog videoTeamPkLeaderInviteDialog = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("pkId") : 0L);
                    case 1:
                        Bundle arguments2 = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("time") : 0L);
                    case 2:
                        Bundle arguments3 = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("countdown") : 0L);
                    case 3:
                        Bundle arguments4 = videoTeamPkLeaderInviteDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("nick");
                        }
                        return null;
                    default:
                        Bundle arguments5 = videoTeamPkLeaderInviteDialog.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getString("avatar");
                        }
                        return null;
                }
            }
        });
        final int i5 = 4;
        this.n = kotlin.a.b(new Function0(this) { // from class: y8e
            public final /* synthetic */ VideoTeamPkLeaderInviteDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i6 = i5;
                VideoTeamPkLeaderInviteDialog videoTeamPkLeaderInviteDialog = this.b;
                switch (i6) {
                    case 0:
                        Bundle arguments = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("pkId") : 0L);
                    case 1:
                        Bundle arguments2 = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("time") : 0L);
                    case 2:
                        Bundle arguments3 = videoTeamPkLeaderInviteDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("countdown") : 0L);
                    case 3:
                        Bundle arguments4 = videoTeamPkLeaderInviteDialog.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getString("nick");
                        }
                        return null;
                    default:
                        Bundle arguments5 = videoTeamPkLeaderInviteDialog.getArguments();
                        if (arguments5 != null) {
                            return arguments5.getString("avatar");
                        }
                        return null;
                }
            }
        });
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
        yo3 yo3VarInflate = yo3.inflate(layoutInflater);
        yo3VarInflate.getClass();
        this.i = yo3VarInflate;
        if (yo3VarInflate != null) {
            return yo3VarInflate.getRoot();
        }
        Intrinsics.h("binding");
        throw null;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        yo3 yo3Var = this.i;
        if (yo3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.g(yo3Var.c, (String) this.n.getValue(), false, 0, 6);
        yo3 yo3Var2 = this.i;
        if (yo3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yo3Var2.e.setText(getResources().getString(R.string.pks_time, new Object[]{String.valueOf((((Number) this.k.getValue()).longValue() / 1000) / 60)}));
        yo3 yo3Var3 = this.i;
        if (yo3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yo3Var3.f.setText(getResources().getString(R.string.pks_invite_tip, new Object[]{(String) this.m.getValue()}));
        yo3 yo3Var4 = this.i;
        if (yo3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yo3Var4.a.setOnClickListener(new View.OnClickListener() { // from class: z8e
            public final void onClick(View view2) {
                VideoTeamPkLeaderInviteDialog videoTeamPkLeaderInviteDialog = this.a;
                jm3 dialogManager = videoTeamPkLeaderInviteDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                PkViewPresenter mvpPresenter = videoTeamPkLeaderInviteDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    mvpPresenter.i(((Number) videoTeamPkLeaderInviteDialog.j.getValue()).longValue(), false);
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Leader_rejects_PK_1670);
            }
        });
        yo3 yo3Var5 = this.i;
        if (yo3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        yo3Var5.b.setOnClickListener(new View.OnClickListener() { // from class: a9e
            public final void onClick(View view2) {
                VideoTeamPkLeaderInviteDialog videoTeamPkLeaderInviteDialog = this.a;
                jm3 dialogManager = videoTeamPkLeaderInviteDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                PkViewPresenter mvpPresenter = videoTeamPkLeaderInviteDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    mvpPresenter.i(((Number) videoTeamPkLeaderInviteDialog.j.getValue()).longValue(), true);
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Leader_accepts_PK_1670);
            }
        });
        CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new AnonymousClass3(null), 1, (Object) null);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        n3e n3eVar = new n3e(this, 8);
        hq5 hq5Var = new hq5(21);
        ba6 ba6Var = new ba6(contextRequireContext);
        ba6Var.c = R.mipmap.ic_pks_team_dialog_borad;
        ia6.a(ba6Var);
        ba6Var.d = new ex5(6, hq5Var, n3eVar);
        lyb.a(contextRequireContext).a(ba6Var.a());
    }

    public final void show(a0 a0Var, String str) {
        androidx.fragment.app.a aVarF = zk3.f(a0Var, a0Var);
        ((kg5) aVarF).p = true;
        aVarF.d(0, this, str, 1);
        aVarF.i(true, true);
    }

    @Override // defpackage.o66
    public final void t1(Boolean bool) {
        if (bool.equals(Boolean.TRUE)) {
            getParentFragmentManager().f0(ep.g(), "VideoTeamPkLeaderInviteDialog_RESULT_OK");
        }
        dismissAllowingStateLoss();
    }
}
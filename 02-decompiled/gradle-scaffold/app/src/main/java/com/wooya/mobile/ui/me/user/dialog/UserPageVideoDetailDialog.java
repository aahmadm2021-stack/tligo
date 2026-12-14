package com.wooya.mobile.ui.me.user.dialog;

import com.wooya.mobile.R;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.LigoLiveApplication;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.ui.me.user.dialog.UserPageVideoDetailDialog;
import defpackage.b9d;
import defpackage.qo3;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class UserPageVideoDetailDialog extends BaseCustomDialogFragment implements hy9 {
    public nq6 d;
    public final ta7 e = kotlin.a.b(new b9d(this, 10));
    public qo3 f;
    public am4 g;

        @m43(c = "com.wooya.mobile.ui.me.user.dialog.UserPageVideoDetailDialog$onViewCreated$3", f = "UserPageVideoDetailDialog.kt", l = {101}, m = "invokeSuspend", v = 2)
    final class AnonymousClass3 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

                @m43(c = "com.wooya.mobile.ui.me.user.dialog.UserPageVideoDetailDialog$onViewCreated$3$1", f = "UserPageVideoDetailDialog.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ UserPageVideoDetailDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(UserPageVideoDetailDialog userPageVideoDetailDialog, in2<? super AnonymousClass1> in2Var) {
                super(2, in2Var);
                this.this$0 = userPageVideoDetailDialog;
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
                am4 am4Var = this.this$0.g;
                if (am4Var == null) {
                    Intrinsics.h("player");
                    throw null;
                }
                if (am4Var.I1() != 0) {
                    UserPageVideoDetailDialog userPageVideoDetailDialog = this.this$0;
                    qo3 qo3Var = userPageVideoDetailDialog.f;
                    if (qo3Var == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    LinearProgressIndicator linearProgressIndicator = qo3Var.h;
                    am4 am4Var2 = userPageVideoDetailDialog.g;
                    if (am4Var2 == null) {
                        Intrinsics.h("player");
                        throw null;
                    }
                    float fD1 = am4Var2.D1();
                    am4 am4Var3 = this.this$0.g;
                    if (am4Var3 == null) {
                        Intrinsics.h("player");
                        throw null;
                    }
                    linearProgressIndicator.setProgress((int) ((fD1 / am4Var3.I1()) * 1000.0f));
                }
                return Unit.a;
            }
        }

        public AnonymousClass3(in2<? super AnonymousClass3> in2Var) {
            super(2, in2Var);
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            AnonymousClass3 anonymousClass3 = UserPageVideoDetailDialog.this.new AnonymousClass3(in2Var);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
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
                com.wooya.mobile.ui.me.user.dialog.UserPageVideoDetailDialog$onViewCreated$3$1 r7 = new com.wooya.mobile.ui.me.user.dialog.UserPageVideoDetailDialog$onViewCreated$3$1
                com.wooya.mobile.ui.me.user.dialog.UserPageVideoDetailDialog r2 = com.wooya.mobile.ui.me.user.dialog.UserPageVideoDetailDialog.this
                r4 = 0
                r7.<init>(r2, r4)
                com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt.launchMain$default(r0, r4, r7, r3, r4)
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.me.user.dialog.UserPageVideoDetailDialog.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void I3(boolean z) {
        qo3 qo3Var = this.f;
        if (z) {
            if (qo3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(qo3Var.f);
            qo3 qo3Var2 = this.f;
            if (qo3Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            qo3Var2.f.a();
            qo3 qo3Var3 = this.f;
            if (qo3Var3 != null) {
                CommonViewExtKt.setGone(qo3Var3.h);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        if (qo3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(qo3Var.f);
        qo3 qo3Var4 = this.f;
        if (qo3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qo3Var4.f.b();
        qo3 qo3Var5 = this.f;
        if (qo3Var5 != null) {
            CommonViewExtKt.setVisible(qo3Var5.h);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void K6(boolean z) {
        qo3 qo3Var = this.f;
        if (!z) {
            if (qo3Var != null) {
                CommonViewExtKt.setVisible(qo3Var.e);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        if (qo3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(qo3Var.e);
        qo3 qo3Var2 = this.f;
        if (qo3Var2 != null) {
            CommonViewExtKt.setGone(qo3Var2.d);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void a(f8e f8eVar) {
        f8eVar.getClass();
        qo3 qo3Var = this.f;
        if (qo3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        kj2 layoutParams = qo3Var.b.getLayoutParams();
        layoutParams.getClass();
        kj2 kj2Var = layoutParams;
        int i = f8eVar.a;
        if (i > 0) {
            ((ViewGroup.MarginLayoutParams) kj2Var).height = (f8eVar.b * ((ViewGroup.MarginLayoutParams) kj2Var).width) / i;
            qo3 qo3Var2 = this.f;
            if (qo3Var2 != null) {
                qo3Var2.b.setLayoutParams(kj2Var);
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
    }

    public final void m0(int i) {
        if (i != 4) {
            return;
        }
        qo3 qo3Var = this.f;
        if (qo3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(qo3Var.e);
        qo3 qo3Var2 = this.f;
        if (qo3Var2 != null) {
            CommonViewExtKt.setVisible(qo3Var2.d);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        qo3 qo3VarBind = qo3.bind(layoutInflater.inflate(R.layout.dialog_user_page_video_detail, viewGroup, false));
        qo3VarBind.getClass();
        this.f = qo3VarBind;
        ConstraintLayout constraintLayout = qo3VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    public final void onDestroyView() {
        nq6 nq6Var = this.d;
        if (nq6Var != null) {
            nq6Var.cancel((CancellationException) null);
        }
        am4 am4Var = this.g;
        if (am4Var == null) {
            Intrinsics.h("player");
            throw null;
        }
        am4Var.U1();
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        am4 am4Var = this.g;
        if (am4Var == null) {
            Intrinsics.h("player");
            throw null;
        }
        Pair pair = new Pair("UserPageVideoDetailDialog_RESULT_PROGRESS", Long.valueOf(am4Var.D1()));
        am4 am4Var2 = this.g;
        if (am4Var2 == null) {
            Intrinsics.h("player");
            throw null;
        }
        getParentFragmentManager().f0(ep.h(new Pair[]{pair, new Pair("UserPageVideoDetailDialog_RESULT_RESULT_PLAYING", Boolean.valueOf(am4Var2.Z0()))}), "UserPageVideoDetailDialog_RESULT");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
    }

    @Override // com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void onPause() {
        super.onPause();
        am4 am4Var = this.g;
        if (am4Var != null) {
            am4Var.b1();
        } else {
            Intrinsics.h("player");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        am4 am4VarA = new kl4(requireContext()).a();
        this.g = am4VarA;
        am4VarA.n.a(this);
        am4 am4Var = this.g;
        if (am4Var == null) {
            Intrinsics.h("player");
            throw null;
        }
        am4Var.b2(true);
        qo3 qo3Var = this.f;
        if (qo3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qo3Var.g.setControllerAutoShow(false);
        qo3 qo3Var2 = this.f;
        if (qo3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qo3Var2.g.setControllerHideOnTouch(true);
        qo3 qo3Var3 = this.f;
        if (qo3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qo3Var3.g.setUseController(false);
        qo3 qo3Var4 = this.f;
        if (qo3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qo3Var4.g.setResizeMode(1);
        qo3 qo3Var5 = this.f;
        if (qo3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        PlayerView playerView = qo3Var5.g;
        am4 am4Var2 = this.g;
        if (am4Var2 == null) {
            Intrinsics.h("player");
            throw null;
        }
        playerView.setPlayer(am4Var2);
        ta7 ta7Var = this.e;
        ca8 ca8VarA = ca8.a((String) ta7Var.getValue());
        LigoLiveApplication ligoLiveApplication = LigoLiveApplication.h;
        p7a p7aVarE = ((o7a) n43.w().g.getValue()).e(ca8VarA);
        am4 am4Var3 = this.g;
        if (am4Var3 == null) {
            Intrinsics.h("player");
            throw null;
        }
        am4Var3.Y1(p7aVarE);
        am4 am4Var4 = this.g;
        if (am4Var4 == null) {
            Intrinsics.h("player");
            throw null;
        }
        am4Var4.T1();
        am4 am4Var5 = this.g;
        if (am4Var5 == null) {
            Intrinsics.h("player");
            throw null;
        }
        am4Var5.c1();
        qo3 qo3Var6 = this.f;
        if (qo3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qo3Var6.b.setOnClickListener(new View.OnClickListener() { // from class: lxd
            public final void onClick(View view2) {
                UserPageVideoDetailDialog userPageVideoDetailDialog = this.a;
                am4 am4Var6 = userPageVideoDetailDialog.g;
                if (am4Var6 == null) {
                    Intrinsics.h("player");
                    throw null;
                }
                boolean zZ0 = am4Var6.Z0();
                am4 am4Var7 = userPageVideoDetailDialog.g;
                if (zZ0) {
                    if (am4Var7 != null) {
                        am4Var7.b1();
                        return;
                    } else {
                        Intrinsics.h("player");
                        throw null;
                    }
                }
                if (am4Var7 == null) {
                    Intrinsics.h("player");
                    throw null;
                }
                if (am4Var7.K1() == 4) {
                    am4 am4Var8 = userPageVideoDetailDialog.g;
                    if (am4Var8 == null) {
                        Intrinsics.h("player");
                        throw null;
                    }
                    am4Var8.e1(5, 0L);
                }
                am4 am4Var9 = userPageVideoDetailDialog.g;
                if (am4Var9 != null) {
                    am4Var9.c1();
                } else {
                    Intrinsics.h("player");
                    throw null;
                }
            }
        });
        qo3 qo3Var7 = this.f;
        if (qo3Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qo3Var7.c.setOnClickListener(new View.OnClickListener() { // from class: mxd
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        qo3 qo3Var8 = this.f;
        if (qo3Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        qo3Var8.h.setMax(1000);
        this.d = CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new AnonymousClass3(null), 1, (Object) null);
        qo3 qo3Var9 = this.f;
        if (qo3Var9 != null) {
            com.tongdaxing.erban.libcommon.glide.a.q(qo3Var9.d, com.tongdaxing.erban.libcommon.glide.a.V(1080, (String) ta7Var.getValue()));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 17;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-2, -2);
    }
}
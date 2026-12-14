package com.wooya.mobile.room.avroom.dialog.paid;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.c;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.wooya.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog;
import com.wooya.mobile.room.presenter.video.VideoRoomDetailPresenter;
import defpackage.h76;
import defpackage.wjb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlinx.coroutines.a;

public final class SendFeeRoomGiftDialog extends BaseMvpStatusDialogFragment<h76, VideoRoomDetailPresenter> implements h76 {
    public AppCompatImageView b;
    public RecycledImageView c;
    public AppCompatTextView d;
    public DrawableTextView e;
    public DrawableTextView f;
    public DrawableTextView g;
    public int i;
    public int k;
    public final ta7 l;
    public final ta7 m;
    public static final /* synthetic */ kx6[] p = {new MutablePropertyReference1Impl(SendFeeRoomGiftDialog.class, "_delegate", "get_delegate()Lcom/wooya/mobile/room/avroom/dialog/paid/SendFeeRoomGiftDialogDelegate;", 0)};
    public static final mu9 o = new mu9(4);
    public final String a = "SendFeeRoomGiftDialog";
    public final WeakReferenceDelegate h = new WeakReferenceDelegate();
    public String j = UiStateKt.toastDefault;
    public int n = 60;

        @m43(c = "com.wooya.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog$initView$1", f = "SendFeeRoomGiftDialog.kt", l = {119}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

                @m43(c = "com.wooya.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog$initView$1$1", f = "SendFeeRoomGiftDialog.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class C٠٠٠٠1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ SendFeeRoomGiftDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C٠٠٠٠1(SendFeeRoomGiftDialog sendFeeRoomGiftDialog, in2<? super C٠٠٠٠1> in2Var) {
                super(2, in2Var);
                this.this$0 = sendFeeRoomGiftDialog;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new C٠٠٠٠1(this.this$0, in2Var);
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
                b.b(obj);
                SendFeeRoomGiftDialog sendFeeRoomGiftDialog = this.this$0;
                DrawableTextView drawableTextView = sendFeeRoomGiftDialog.g;
                if (drawableTextView != null) {
                    drawableTextView.setText(sendFeeRoomGiftDialog.getString(R.string.reject_time, new Object[]{String.valueOf(sendFeeRoomGiftDialog.n)}));
                }
                return Unit.a;
            }
        }

                @m43(c = "com.wooya.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog$initView$1$2", f = "SendFeeRoomGiftDialog.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ SendFeeRoomGiftDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(SendFeeRoomGiftDialog sendFeeRoomGiftDialog, in2<? super AnonymousClass2> in2Var) {
                super(2, in2Var);
                this.this$0 = sendFeeRoomGiftDialog;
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
                b.b(obj);
                SendFeeRoomGiftDialog sendFeeRoomGiftDialog = this.this$0;
                mu9 mu9Var = SendFeeRoomGiftDialog.o;
                wjb wjbVarS6 = sendFeeRoomGiftDialog.S6();
                if (wjbVarS6 != null) {
                    wjbVarS6.C0();
                }
                return Unit.a;
            }
        }

        public AnonymousClass1(in2<? super AnonymousClass1> in2Var) {
            super(2, in2Var);
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            AnonymousClass1 anonymousClass1 = SendFeeRoomGiftDialog.this.new AnonymousClass1(in2Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            np2 np2Var = (np2) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0 && i != 1) {
                l10.k("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            do {
                SendFeeRoomGiftDialog sendFeeRoomGiftDialog = SendFeeRoomGiftDialog.this;
                if (sendFeeRoomGiftDialog.n <= 0) {
                    CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new AnonymousClass2(sendFeeRoomGiftDialog, null), 1, (Object) null);
                    return Unit.a;
                }
                CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new C٠٠٠٠1(sendFeeRoomGiftDialog, null), 1, (Object) null);
                SendFeeRoomGiftDialog.this.n--;
                this.L$0 = np2Var;
                this.label = 1;
            } while (a.c(1000L, this) != coroutineSingletons);
            return coroutineSingletons;
        }
    }

    public SendFeeRoomGiftDialog() {
        final int i = 0;
        this.l = kotlin.a.b(new Function0(this) { // from class: rjb
            public final /* synthetic */ SendFeeRoomGiftDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                SendFeeRoomGiftDialog sendFeeRoomGiftDialog = this.b;
                switch (i2) {
                    case 0:
                        mu9 mu9Var = SendFeeRoomGiftDialog.o;
                        Bundle arguments = sendFeeRoomGiftDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("countDown", false) : false);
                    default:
                        mu9 mu9Var2 = SendFeeRoomGiftDialog.o;
                        Bundle arguments2 = sendFeeRoomGiftDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId", 0L) : 0L);
                }
            }
        });
        final int i2 = 1;
        this.m = kotlin.a.b(new Function0(this) { // from class: rjb
            public final /* synthetic */ SendFeeRoomGiftDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                SendFeeRoomGiftDialog sendFeeRoomGiftDialog = this.b;
                switch (i3) {
                    case 0:
                        mu9 mu9Var = SendFeeRoomGiftDialog.o;
                        Bundle arguments = sendFeeRoomGiftDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("countDown", false) : false);
                    default:
                        mu9 mu9Var2 = SendFeeRoomGiftDialog.o;
                        Bundle arguments2 = sendFeeRoomGiftDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId", 0L) : 0L);
                }
            }
        });
    }

    public final wjb S6() {
        return (wjb) this.h.getValue(this, p[0]);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initArguments(Bundle bundle) {
        bundle.getClass();
        this.i = bundle.getInt("GIFT_ID", 0);
        String string = bundle.getString("GIFT_URL", UiStateKt.toastDefault);
        string.getClass();
        this.j = string;
        this.k = bundle.getInt("GIFT_PRICE", 0);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void initView(View view, Bundle bundle) {
        view.getClass();
        this.b = view.findViewById(R.id.iv_close);
        this.c = view.findViewById(R.id.iv_gift);
        this.d = view.findViewById(R.id.tv_gift_gold);
        this.e = view.findViewById(R.id.dt_confirm);
        this.f = view.findViewById(R.id.dtSend);
        this.g = view.findViewById(R.id.dtCancel);
        DrawableTextView drawableTextView = this.e;
        ta7 ta7Var = this.l;
        CommonViewExtKt.visible(drawableTextView, !((Boolean) ta7Var.getValue()).booleanValue());
        CommonViewExtKt.visible(this.f, ((Boolean) ta7Var.getValue()).booleanValue());
        CommonViewExtKt.visible(this.g, ((Boolean) ta7Var.getValue()).booleanValue());
        if (((Boolean) ta7Var.getValue()).booleanValue()) {
            DrawableTextView drawableTextView2 = this.g;
            if (drawableTextView2 != null) {
                drawableTextView2.setText(getString(R.string.reject_time, new Object[]{String.valueOf(this.n)}));
            }
            CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new AnonymousClass1(null), 1, (Object) null);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onLoadData() {
        com.tongdaxing.erban.libcommon.glide.a.o(this.c, this.j);
        AppCompatTextView appCompatTextView = this.d;
        if (appCompatTextView != null) {
            appCompatTextView.setText(requireContext().getResources().getString(R.string.fee_room_coins, new Object[]{String.valueOf(this.k)}));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jLongValue = ((Number) this.m.getValue()).longValue();
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new SendFeeRoomGiftDialog$onViewCreated$$inlined$observeRoomEvent$1(jLongValue, null, this), 1, (Object) null);
        wt6.Y(this.a, "checkFeeRoomStatus --> SendFeeRoomGiftDialog : onViewCreated", new long[]{701});
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_send_fee_room_gift;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setOnClickListener() {
        AppCompatImageView appCompatImageView = this.b;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: sjb
                public final void onClick(View view) {
                    mu9 mu9Var = SendFeeRoomGiftDialog.o;
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Send_Gift_Popup_Click_Refuse_1780);
                    SendFeeRoomGiftDialog sendFeeRoomGiftDialog = this.a;
                    wjb wjbVarS6 = sendFeeRoomGiftDialog.S6();
                    if (wjbVarS6 != null) {
                        wjbVarS6.C0();
                    }
                    sendFeeRoomGiftDialog.dismiss();
                }
            });
        }
        DrawableTextView drawableTextView = this.g;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new View.OnClickListener() { // from class: tjb
                public final void onClick(View view) {
                    mu9 mu9Var = SendFeeRoomGiftDialog.o;
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Send_Gift_Popup_Click_Refuse_1780);
                    SendFeeRoomGiftDialog sendFeeRoomGiftDialog = this.a;
                    wjb wjbVarS6 = sendFeeRoomGiftDialog.S6();
                    if (wjbVarS6 != null) {
                        wjbVarS6.C0();
                    }
                    sendFeeRoomGiftDialog.dismiss();
                }
            });
        }
        DrawableTextView drawableTextView2 = this.e;
        if (drawableTextView2 != null) {
            drawableTextView2.setOnClickListener(new View.OnClickListener() { // from class: ujb
                public final void onClick(View view) {
                    mu9 mu9Var = SendFeeRoomGiftDialog.o;
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Send_Gift_Popup_Click_Send_1780);
                    SendFeeRoomGiftDialog sendFeeRoomGiftDialog = this.a;
                    wjb wjbVarS6 = sendFeeRoomGiftDialog.S6();
                    if (wjbVarS6 != null) {
                        wjbVarS6.a0(sendFeeRoomGiftDialog.i);
                    }
                    sendFeeRoomGiftDialog.dismiss();
                }
            });
        }
        DrawableTextView drawableTextView3 = this.f;
        if (drawableTextView3 != null) {
            drawableTextView3.setOnClickListener(new View.OnClickListener() { // from class: vjb
                public final void onClick(View view) {
                    mu9 mu9Var = SendFeeRoomGiftDialog.o;
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Send_Gift_Popup_Click_Send_1780);
                    SendFeeRoomGiftDialog sendFeeRoomGiftDialog = this.a;
                    wjb wjbVarS6 = sendFeeRoomGiftDialog.S6();
                    if (wjbVarS6 != null) {
                        wjbVarS6.a0(sendFeeRoomGiftDialog.i);
                    }
                    sendFeeRoomGiftDialog.dismiss();
                }
            });
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
        }
    }
}
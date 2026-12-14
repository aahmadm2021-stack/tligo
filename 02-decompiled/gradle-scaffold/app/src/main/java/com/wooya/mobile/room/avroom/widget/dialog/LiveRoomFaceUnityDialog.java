package com.wooya.mobile.room.avroom.widget.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.lifecycle.c;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.faceunity.repo.FaceBeautySource;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.sticker.StickerFileManager;
import com.tongdaxing.xchat_core.manager.sticker.StickerFileManagerDelegate;
import com.tongdaxing.xchat_core.rxnet.OkHttpManager;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.room.avroom.widget.dialog.BeautyType;
import com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog;
import com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView;
import defpackage.fp7;
import defpackage.jp7;
import defpackage.k26;
import defpackage.kp7;
import defpackage.mp4;
import defpackage.tl3;
import defpackage.wr6;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class LiveRoomFaceUnityDialog extends BaseCustomDialogFragment implements StickerFileManagerDelegate {
    public tl3 d;
    public jm3 e;
    public final ta7 f;
    public final ta7 g;
    public final ta7 h;
    public final ta7 i;
    public boolean j;
    public boolean k;
    public boolean l;
    public final ta7 m;
    public final ta7 n;
    public final ta7 o;
    public mp4 p;
    public final ta7 q;
    public final ta7 r;

        @m43(c = "com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$onViewCreated$1", f = "LiveRoomFaceUnityDialog.kt", l = {594}, m = "invokeSuspend", v = 2)
    final class C٠٠٥٥1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

                @m43(c = "com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$onViewCreated$1$1", f = "LiveRoomFaceUnityDialog.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class C٠٠٠١1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            final /* synthetic */ float $progress;
            int label;
            final /* synthetic */ LiveRoomFaceUnityDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C٠٠٠١1(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog, float f, in2<? super C٠٠٠١1> in2Var) {
                super(2, in2Var);
                this.this$0 = liveRoomFaceUnityDialog;
                this.$progress = f;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new C٠٠٠١1(this.this$0, this.$progress, in2Var);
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
                tl3 tl3Var = this.this$0.d;
                if (tl3Var == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                tl3Var.n.setProgress((int) (this.$progress * 100.0f));
                LiveRoomFaceUnityDialog liveRoomFaceUnityDialog = this.this$0;
                tl3 tl3Var2 = liveRoomFaceUnityDialog.d;
                if (tl3Var2 != null) {
                    tl3Var2.r.setText(liveRoomFaceUnityDialog.getString(R.string.faceunity_load_tip, new Object[]{String.format("%.2f", Arrays.copyOf(new Object[]{new Float(this.$progress * 100.0f)}, 1))}));
                    return Unit.a;
                }
                Intrinsics.h("_binding");
                throw null;
            }
        }

                @m43(c = "com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$onViewCreated$1$2", f = "LiveRoomFaceUnityDialog.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ LiveRoomFaceUnityDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog, in2<? super AnonymousClass2> in2Var) {
                super(2, in2Var);
                this.this$0 = liveRoomFaceUnityDialog;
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
                tl3 tl3Var = this.this$0.d;
                if (tl3Var == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setGone(tl3Var.n);
                tl3 tl3Var2 = this.this$0.d;
                if (tl3Var2 != null) {
                    CommonViewExtKt.setGone(tl3Var2.r);
                    return Unit.a;
                }
                Intrinsics.h("_binding");
                throw null;
            }
        }

        public C٠٠٥٥1(in2<? super C٠٠٥٥1> in2Var) {
            super(2, in2Var);
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            C٠٠٥٥1 r0 = LiveRoomFaceUnityDialog.this.new C٠٠٥٥1(in2Var);
            r0.L$0 = obj;
            return r0;
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0027 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0047  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:12:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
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
                if (r2 == 0) goto L18
                if (r2 != r3) goto L11
                kotlin.b.b(r8)
                goto L28
            L11:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                l10.k(r7)
                r7 = 0
                return r7
            L18:
                kotlin.b.b(r8)
            L1b:
                r7.L$0 = r0
                r7.label = r3
                r4 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r8 = kotlinx.coroutines.a.c(r4, r7)
                if (r8 != r1) goto L28
                return r1
            L28:
                com.tongdaxing.xchat_core.AppViewModel$Companion r8 = com.tongdaxing.xchat_core.AppViewModel.Companion
                com.tongdaxing.xchat_core.AppViewModel r2 = r8.get()
                float r2 = r2.faceUnityProgress()
                com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$onViewCreated$1$1 r4 = new com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$onViewCreated$1$1
                com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog r5 = com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog.this
                r6 = 0
                r4.<init>(r5, r2, r6)
                com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt.launchMain$default(r0, r6, r4, r3, r6)
                com.tongdaxing.xchat_core.AppViewModel r8 = r8.get()
                boolean r8 = r8.isInitFaceUnity()
                if (r8 == 0) goto L1b
                com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$onViewCreated$1$2 r8 = new com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$onViewCreated$1$2
                com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog r2 = com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog.this
                r8.<init>(r2, r6)
                com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt.launchMain$default(r0, r6, r8, r3, r6)
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog.C٠٠٥٥1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

        @m43(c = "com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$stickerFileManagerDelegateItemStateChanged$1", f = "LiveRoomFaceUnityDialog.kt", l = {}, m = "invokeSuspend", v = 2)
    final class C٠٠٥٦1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        int label;

        public C٠٠٥٦1(in2<? super C٠٠٥٦1> in2Var) {
            super(2, in2Var);
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            return LiveRoomFaceUnityDialog.this.new C٠٠٥٦1(in2Var);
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
            tl3 tl3Var = LiveRoomFaceUnityDialog.this.d;
            if (tl3Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            if (tl3Var.p.getVisibility() == 0) {
                StickerRecyclerAdapter stickerRecyclerAdapterZ6 = LiveRoomFaceUnityDialog.this.Z6();
                stickerRecyclerAdapterZ6.notifyItemRangeChanged(0, stickerRecyclerAdapterZ6.getItemCount());
            }
            return Unit.a;
        }
    }

    public LiveRoomFaceUnityDialog() {
        wr6 wr6Var = new wr6(12);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f = a.a(lazyThreadSafetyMode, wr6Var);
        this.g = a.a(lazyThreadSafetyMode, new wr6(14));
        this.h = a.a(lazyThreadSafetyMode, new wr6(20));
        this.i = a.a(lazyThreadSafetyMode, new wr6(25));
        this.m = a.b(new gp7(2));
        this.n = a.b(new gp7(7));
        this.o = a.b(new gp7(14));
        final int i = 0;
        this.q = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: ip7
            public final /* synthetic */ LiveRoomFaceUnityDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int color;
                int i2 = i;
                LiveRoomFaceUnityDialog liveRoomFaceUnityDialog = this.b;
                switch (i2) {
                    case 0:
                        color = liveRoomFaceUnityDialog.requireContext().getColor(R.color.color_ffa19f9f);
                        break;
                    default:
                        color = liveRoomFaceUnityDialog.requireContext().getColor(R.color.white);
                        break;
                }
                return Integer.valueOf(color);
            }
        });
        final int i2 = 1;
        this.r = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: ip7
            public final /* synthetic */ LiveRoomFaceUnityDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int color;
                int i3 = i2;
                LiveRoomFaceUnityDialog liveRoomFaceUnityDialog = this.b;
                switch (i3) {
                    case 0:
                        color = liveRoomFaceUnityDialog.requireContext().getColor(R.color.color_ffa19f9f);
                        break;
                    default:
                        color = liveRoomFaceUnityDialog.requireContext().getColor(R.color.white);
                        break;
                }
                return Integer.valueOf(color);
            }
        });
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void U6() {
        tl3 tl3Var = this.d;
        if (tl3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var.g.setOnProgressChangeListener(new zv4(this, 22));
        tl3 tl3Var2 = this.d;
        if (tl3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var2.q.setOnClickListener(new View.OnClickListener() { // from class: ap7
            public final void onClick(View view) {
                this.a.V6(BeautyType.Sticker);
            }
        });
        tl3 tl3Var3 = this.d;
        if (tl3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var3.h.setOnClickListener(new View.OnClickListener() { // from class: bp7
            public final void onClick(View view) {
                this.a.V6(BeautyType.Beauty);
            }
        });
        tl3 tl3Var4 = this.d;
        if (tl3Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var4.i.setOnClickListener(new View.OnClickListener() { // from class: cp7
            public final void onClick(View view) {
                this.a.V6(BeautyType.Beauty2);
            }
        });
        tl3 tl3Var5 = this.d;
        if (tl3Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var5.l.setOnClickListener(new View.OnClickListener() { // from class: dp7
            public final void onClick(View view) {
                this.a.V6(BeautyType.Filter);
            }
        });
        StickerFileManager.INSTANCE.set_delegate(this);
    }

    public final void V6(BeautyType beautyType) {
        Object next;
        tl3 tl3Var = this.d;
        if (tl3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        MarqueeAutoTextView marqueeAutoTextView = tl3Var.q;
        BeautyType beautyType2 = BeautyType.Sticker;
        ta7 ta7Var = this.q;
        ta7 ta7Var2 = this.r;
        marqueeAutoTextView.setTextColor(beautyType == beautyType2 ? ((Number) ta7Var2.getValue()).intValue() : ((Number) ta7Var.getValue()).intValue());
        tl3 tl3Var2 = this.d;
        if (tl3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        MarqueeAutoTextView marqueeAutoTextView2 = tl3Var2.h;
        BeautyType beautyType3 = BeautyType.Beauty;
        marqueeAutoTextView2.setTextColor(beautyType == beautyType3 ? ((Number) ta7Var2.getValue()).intValue() : ((Number) ta7Var.getValue()).intValue());
        tl3 tl3Var3 = this.d;
        if (tl3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        MarqueeAutoTextView marqueeAutoTextView3 = tl3Var3.i;
        BeautyType beautyType4 = BeautyType.Beauty2;
        marqueeAutoTextView3.setTextColor(beautyType == beautyType4 ? ((Number) ta7Var2.getValue()).intValue() : ((Number) ta7Var.getValue()).intValue());
        tl3 tl3Var4 = this.d;
        if (tl3Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        MarqueeAutoTextView marqueeAutoTextView4 = tl3Var4.l;
        BeautyType beautyType5 = BeautyType.Filter;
        marqueeAutoTextView4.setTextColor(beautyType == beautyType5 ? ((Number) ta7Var2.getValue()).intValue() : ((Number) ta7Var.getValue()).intValue());
        tl3 tl3Var5 = this.d;
        if (tl3Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.invisible(tl3Var5.o, beautyType == beautyType2);
        tl3 tl3Var6 = this.d;
        if (tl3Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.invisible(tl3Var6.c, beautyType == beautyType3);
        tl3 tl3Var7 = this.d;
        if (tl3Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.invisible(tl3Var7.d, beautyType == beautyType4);
        tl3 tl3Var8 = this.d;
        if (tl3Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.invisible(tl3Var8.j, beautyType == beautyType5);
        tl3 tl3Var9 = this.d;
        if (tl3Var9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(tl3Var9.p, beautyType == beautyType2);
        tl3 tl3Var10 = this.d;
        if (tl3Var10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(tl3Var10.e, beautyType == beautyType3);
        tl3 tl3Var11 = this.d;
        if (tl3Var11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(tl3Var11.f, beautyType == beautyType4);
        tl3 tl3Var12 = this.d;
        if (tl3Var12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(tl3Var12.k, beautyType == beautyType5);
        tl3 tl3Var13 = this.d;
        if (tl3Var13 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(tl3Var13.m, beautyType == beautyType3 || beautyType == beautyType4);
        int i = jp7.a[beautyType.ordinal()];
        if (i == 1) {
            tl3 tl3Var14 = this.d;
            if (tl3Var14 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.visible(tl3Var14.g, true);
            tl3 tl3Var15 = this.d;
            if (tl3Var15 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.visible(tl3Var15.b, true);
            BeautyRecyclerAdapter beautyRecyclerAdapterW6 = W6();
            List data = beautyRecyclerAdapterW6.getData();
            data.getClass();
            mp4 mp4Var = (mp4) CollectionsKt.N(beautyRecyclerAdapterW6.a, data);
            this.p = mp4Var;
            if (mp4Var != null) {
                boolean z = mp4Var.d;
                int i2 = (int) (mp4Var.c * 100.0d);
                tl3 tl3Var16 = this.d;
                if (tl3Var16 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                tl3Var16.b.setText(!z ? z8.j(i2, "%") : z8.j(i2 - 50, "%"));
                tl3 tl3Var17 = this.d;
                if (tl3Var17 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                tl3Var17.g.setMode(z);
                tl3 tl3Var18 = this.d;
                if (tl3Var18 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                BeautyProgressBar beautyProgressBar = tl3Var18.g;
                if (z) {
                    i2 -= 50;
                }
                beautyProgressBar.setProgress(i2);
            }
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Skin_Beautification_Tab_1790);
            return;
        }
        if (i == 2) {
            tl3 tl3Var19 = this.d;
            if (tl3Var19 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.visible(tl3Var19.g, true);
            tl3 tl3Var20 = this.d;
            if (tl3Var20 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.visible(tl3Var20.b, true);
            BeautyRecyclerAdapter beautyRecyclerAdapterX6 = X6();
            List data2 = beautyRecyclerAdapterX6.getData();
            data2.getClass();
            mp4 mp4Var2 = (mp4) CollectionsKt.N(beautyRecyclerAdapterX6.a, data2);
            this.p = mp4Var2;
            if (mp4Var2 != null) {
                boolean z2 = mp4Var2.d;
                int i3 = (int) (mp4Var2.c * 100.0d);
                tl3 tl3Var21 = this.d;
                if (tl3Var21 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                tl3Var21.b.setText(!z2 ? z8.j(i3, "%") : z8.j(i3 - 50, "%"));
                tl3 tl3Var22 = this.d;
                if (tl3Var22 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                tl3Var22.g.setMode(z2);
                tl3 tl3Var23 = this.d;
                if (tl3Var23 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                BeautyProgressBar beautyProgressBar2 = tl3Var23.g;
                if (z2) {
                    i3 -= 50;
                }
                beautyProgressBar2.setProgress(i3);
            }
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Shape_Beautification_Tab_1790);
            return;
        }
        if (i != 3) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Stickers_Tab_1790);
            this.p = null;
            tl3 tl3Var24 = this.d;
            if (tl3Var24 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.visible(tl3Var24.g, false);
            tl3 tl3Var25 = this.d;
            if (tl3Var25 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.visible(tl3Var25.b, false);
            Unit unit = Unit.a;
            return;
        }
        tl3 tl3Var26 = this.d;
        if (tl3Var26 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(tl3Var26.g, true);
        tl3 tl3Var27 = this.d;
        if (tl3Var27 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(tl3Var27.b, true);
        FilterRecyclerAdapter filterRecyclerAdapterY6 = Y6();
        List data3 = filterRecyclerAdapterY6.getData();
        data3.getClass();
        Iterator it = data3.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.b(((mp4) next).e, filterRecyclerAdapterY6.a));
        this.p = (mp4) next;
        int filterIntensity = (int) (FaceBeautySource.INSTANCE.getFilterIntensity() * 100.0d);
        tl3 tl3Var28 = this.d;
        if (tl3Var28 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var28.b.setText(filterIntensity + "%");
        tl3 tl3Var29 = this.d;
        if (tl3Var29 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var29.g.setMode(false);
        tl3 tl3Var30 = this.d;
        if (tl3Var30 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var30.g.setProgress(filterIntensity);
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Filters_Tab_1790);
    }

    public final BeautyRecyclerAdapter W6() {
        return (BeautyRecyclerAdapter) this.h.getValue();
    }

    public final BeautyRecyclerAdapter X6() {
        return (BeautyRecyclerAdapter) this.i.getValue();
    }

    public final FilterRecyclerAdapter Y6() {
        return (FilterRecyclerAdapter) this.f.getValue();
    }

    public final StickerRecyclerAdapter Z6() {
        return (StickerRecyclerAdapter) this.g.getValue();
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void initiate() {
        tl3 tl3Var = this.d;
        if (tl3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var.e.setItemAnimator((RecyclerView.ItemAnimator) null);
        tl3 tl3Var2 = this.d;
        if (tl3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var2.e.setAdapter(W6());
        tl3 tl3Var3 = this.d;
        if (tl3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = tl3Var3.e;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        recyclerView.addItemDecoration(new k26(15, contextRequireContext, 30));
        int i = 0;
        W6().setOnItemClickListener(new fp7(this, i));
        W6().setNewData((List) this.m.getValue());
        tl3 tl3Var4 = this.d;
        if (tl3Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var4.f.setItemAnimator((RecyclerView.ItemAnimator) null);
        tl3 tl3Var5 = this.d;
        if (tl3Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var5.f.setAdapter(X6());
        tl3 tl3Var6 = this.d;
        if (tl3Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView2 = tl3Var6.f;
        Context contextRequireContext2 = requireContext();
        contextRequireContext2.getClass();
        recyclerView2.addItemDecoration(new k26(15, contextRequireContext2, 30));
        X6().setOnItemClickListener(new fp7(this, 1));
        X6().setNewData((List) this.n.getValue());
        tl3 tl3Var7 = this.d;
        if (tl3Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var7.k.setItemAnimator((RecyclerView.ItemAnimator) null);
        tl3 tl3Var8 = this.d;
        if (tl3Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var8.k.setAdapter(Y6());
        Y6().setOnItemClickListener(new fp7(this, 2));
        Y6().setNewData((List) this.o.getValue());
        tl3 tl3Var9 = this.d;
        if (tl3Var9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var9.p.setItemAnimator((RecyclerView.ItemAnimator) null);
        tl3 tl3Var10 = this.d;
        if (tl3Var10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var10.p.setAdapter(Z6());
        Z6().setOnItemClickListener(new fp7(this, 3));
        List roomStickerList = DemoCache.readRoomStickerList();
        if (roomStickerList == null || roomStickerList.isEmpty()) {
            StickerFileManager.INSTANCE.set_requestCallbackListener(new kp7(i, roomStickerList, this));
            StickerFileManager.doRequestStickers();
        } else {
            StickerFileManager.bundleTransform(roomStickerList);
            Z6().setNewData(roomStickerList);
        }
        V6(BeautyType.Sticker);
        StickerRecyclerAdapter stickerRecyclerAdapterZ6 = Z6();
        stickerRecyclerAdapterZ6.a = FaceBeautySource.INSTANCE.readStickerPosition();
        stickerRecyclerAdapterZ6.notifyItemRangeChanged(0, stickerRecyclerAdapterZ6.getItemCount());
        List data = W6().getData();
        data.getClass();
        mp4 mp4Var = (mp4) CollectionsKt.firstOrNull(data);
        this.p = mp4Var;
        tl3 tl3Var11 = this.d;
        if (tl3Var11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        tl3Var11.g.setMode(mp4Var != null ? mp4Var.d : false);
        tl3 tl3Var12 = this.d;
        if (tl3Var12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        BeautyProgressBar beautyProgressBar = tl3Var12.g;
        mp4 mp4Var2 = this.p;
        beautyProgressBar.setProgress((mp4Var2 != null ? (int) mp4Var2.c : 0) * 100);
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        tl3 tl3VarBind = tl3.bind(layoutInflater.inflate(R.layout.dialog_live_room_faceunity, viewGroup, false));
        tl3VarBind.getClass();
        this.d = tl3VarBind;
        FrameLayout frameLayout = tl3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    public final void onDestroyView() {
        if (this.j) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Sticker_and_adjust_1790);
        }
        if (this.k) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Skin_beautification_adjust_1790);
        }
        if (this.l) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Shape_beautification_adjust_1790);
        }
        if (this.l) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Filter_and_adjust_1790);
        }
        StickerFileManager stickerFileManager = StickerFileManager.INSTANCE;
        stickerFileManager.set_requestCallbackListener((mi1) null);
        FaceBeautySource faceBeautySource = FaceBeautySource.INSTANCE;
        faceBeautySource.saveFaceUnityConfigure();
        stickerFileManager.set_delegate((StickerFileManagerDelegate) null);
        ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
        defaultParam.getClass();
        defaultParam.put("ticket", zk3.c(fo2.c(IAuthCore.class), defaultParam, "uid", IAuthCore.class).getTicket());
        defaultParam.put("setting", JsonParser.toJson(faceBeautySource.getFaceUnityConfigure()));
        OkHttpManager.Companion.getInstance().doPostRequest(UriProvider.saveFaceConfig(), defaultParam, new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog.onDestroyView.1
            public final void onFailure(int i, String str) {
            }

            public final void onSuccess(String str, Object obj) {
            }
        });
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getParcelable("config");
        }
        if (!AppViewModel.Companion.get().isInitFaceUnity()) {
            tl3 tl3Var = this.d;
            if (tl3Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(tl3Var.n);
            tl3 tl3Var2 = this.d;
            if (tl3Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(tl3Var2.r);
            CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new C٠٠٥٥1(null), 1, (Object) null);
        }
        tl3 tl3Var3 = this.d;
        if (tl3Var3 != null) {
            tl3Var3.m.setOnClickListener(new View.OnClickListener() { // from class: ep7
                public final void onClick(View view2) {
                    LiveRoomFaceUnityDialog liveRoomFaceUnityDialog = this.a;
                    if (liveRoomFaceUnityDialog.e == null) {
                        jm3 jm3Var = new jm3(liveRoomFaceUnityDialog.getActivity());
                        liveRoomFaceUnityDialog.e = jm3Var;
                        jm3Var.d = true;
                        jm3Var.e = AvRoomDataManager.get().getCurrentRoomInfo() == null ? R.mipmap.ic_dialog_common_confim_bg : R.mipmap.ic_dialog_common_confim_bg2;
                    }
                    jm3 jm3Var2 = liveRoomFaceUnityDialog.e;
                    if (jm3Var2 != null) {
                        jm3Var2.m(liveRoomFaceUnityDialog.getString(R.string.live_beauty_reset_tip), true, new fp7(liveRoomFaceUnityDialog, 4));
                    }
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_live_room_faceunity;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.getAttributes().dimAmount = 0.0f;
        window.setLayout(-1, -2);
    }

    @Override // com.tongdaxing.xchat_core.manager.sticker.StickerFileManagerDelegate
    public final void stickerFileManagerDelegateItemStateChanged() {
        CoroutineScopeExtKt.launchMain$default(c.a(this), (dp2) null, new C٠٠٥٦1(null), 1, (Object) null);
    }
}
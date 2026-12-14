package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.camera.video.i;
import androidx.media3.ui.PlayerView;
import com.jph.takephoto.model.CropOptions;
import com.jph.takephoto.model.TContextWrap;
import com.jph.takephoto.uitl.TUtils;
import com.juxiao.library_utils.storage.StorageType;
import com.juxiao.library_utils.storage.StorageUtil;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.dynamic.view.RecordVideoingView;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.activity.RecordUserVideoActivity;
import com.wooya.mobile.ui.me.user.widget.UserVideoReviewMaskView;
import defpackage.dg;
import defpackage.eha;
import defpackage.fha;
import defpackage.hha;
import defpackage.q50;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
public final class RecordUserVideoActivity extends BaseMvpActivity<c66, MinePresenter> implements c66 {
    public static final /* synthetic */ int v = 0;
    public nq6 c;
    public nq6 d;
    public am4 e;
    public androidx.camera.video.h f;
    public i g;
    public aw1 h;
    public dg i;
    public String k;
    public String l;
    public String m;
    public long n;
    public final ta7 o;
    public final ta7 p;
    public final ta7 q;
    public final ta7 r;
    public final ta7 s;
    public boolean t;
    public int j = 1;
    public final int u = 30;

        @m43(c = "com.wooya.mobile.ui.me.user.activity.RecordUserVideoActivity$onCreate$10", f = "RecordUserVideoActivity.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass10 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

                @m43(c = "com.wooya.mobile.ui.me.user.activity.RecordUserVideoActivity$onCreate$10$1", f = "RecordUserVideoActivity.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            final /* synthetic */ Integer[] $videoInfo;
            int label;
            final /* synthetic */ RecordUserVideoActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(RecordUserVideoActivity recordUserVideoActivity, Integer[] numArr, in2<? super AnonymousClass1> in2Var) {
                super(2, in2Var);
                this.this$0 = recordUserVideoActivity;
                this.$videoInfo = numArr;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new AnonymousClass1(this.this$0, this.$videoInfo, in2Var);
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
                dg dgVar = this.this$0.i;
                if (dgVar == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                UserVideoReviewMaskView userVideoReviewMaskView = dgVar.m;
                Integer num = this.$videoInfo[0];
                int iIntValue = num.intValue();
                Integer num2 = this.$videoInfo[1];
                int iIntValue2 = num2.intValue();
                if (iIntValue > 0 && iIntValue2 > 0) {
                    userVideoReviewMaskView.a.setValue(num);
                    userVideoReviewMaskView.b.setValue(num2);
                }
                RecordUserVideoActivity recordUserVideoActivity = this.this$0;
                String str = recordUserVideoActivity.k;
                if (str != null) {
                    Integer[] numArr = this.$videoInfo;
                    recordUserVideoActivity.d1(str, numArr[0].intValue() > numArr[1].intValue());
                }
                return Unit.a;
            }
        }

        public AnonymousClass10(in2<? super AnonymousClass10> in2Var) {
            super(2, in2Var);
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            AnonymousClass10 anonymousClass10 = RecordUserVideoActivity.this.new AnonymousClass10(in2Var);
            anonymousClass10.L$0 = obj;
            return anonymousClass10;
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
            RecordUserVideoActivity recordUserVideoActivity = RecordUserVideoActivity.this;
            CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new AnonymousClass1(RecordUserVideoActivity.this, hh1.x(recordUserVideoActivity, Uri.parse(recordUserVideoActivity.k)), null), 1, (Object) null);
            return Unit.a;
        }
    }

    public RecordUserVideoActivity() {
        final int i = 1;
        final int i2 = 0;
        this.o = kotlin.a.b(new Function0(this) { // from class: gha
            public final /* synthetic */ RecordUserVideoActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                RecordUserVideoActivity recordUserVideoActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("enableVideo", true));
                    case 1:
                        int i5 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("enablePhoto", true));
                    case 2:
                        int i6 = RecordUserVideoActivity.v;
                        return recordUserVideoActivity.getIntent().getStringExtra("initVideoPath");
                    case 3:
                        int i7 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("reViewMode", false));
                    default:
                        int i8 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("isReplace", false));
                }
            }
        });
        this.p = kotlin.a.b(new Function0(this) { // from class: gha
            public final /* synthetic */ RecordUserVideoActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i;
                RecordUserVideoActivity recordUserVideoActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("enableVideo", true));
                    case 1:
                        int i5 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("enablePhoto", true));
                    case 2:
                        int i6 = RecordUserVideoActivity.v;
                        return recordUserVideoActivity.getIntent().getStringExtra("initVideoPath");
                    case 3:
                        int i7 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("reViewMode", false));
                    default:
                        int i8 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("isReplace", false));
                }
            }
        });
        final int i3 = 2;
        this.q = kotlin.a.b(new Function0(this) { // from class: gha
            public final /* synthetic */ RecordUserVideoActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                RecordUserVideoActivity recordUserVideoActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("enableVideo", true));
                    case 1:
                        int i6 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("enablePhoto", true));
                    case 2:
                        int i7 = RecordUserVideoActivity.v;
                        return recordUserVideoActivity.getIntent().getStringExtra("initVideoPath");
                    case 3:
                        int i8 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("reViewMode", false));
                    default:
                        int i9 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("isReplace", false));
                }
            }
        });
        final int i4 = 3;
        this.r = kotlin.a.b(new Function0(this) { // from class: gha
            public final /* synthetic */ RecordUserVideoActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                RecordUserVideoActivity recordUserVideoActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("enableVideo", true));
                    case 1:
                        int i7 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("enablePhoto", true));
                    case 2:
                        int i8 = RecordUserVideoActivity.v;
                        return recordUserVideoActivity.getIntent().getStringExtra("initVideoPath");
                    case 3:
                        int i9 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("reViewMode", false));
                    default:
                        int i10 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("isReplace", false));
                }
            }
        });
        final int i5 = 4;
        this.s = kotlin.a.b(new Function0(this) { // from class: gha
            public final /* synthetic */ RecordUserVideoActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i6 = i5;
                RecordUserVideoActivity recordUserVideoActivity = this.b;
                switch (i6) {
                    case 0:
                        int i7 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("enableVideo", true));
                    case 1:
                        int i8 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("enablePhoto", true));
                    case 2:
                        int i9 = RecordUserVideoActivity.v;
                        return recordUserVideoActivity.getIntent().getStringExtra("initVideoPath");
                    case 3:
                        int i10 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("reViewMode", false));
                    default:
                        int i11 = RecordUserVideoActivity.v;
                        return Boolean.valueOf(recordUserVideoActivity.getIntent().getBooleanExtra("isReplace", false));
                }
            }
        });
    }

    public final void L0(k5a k5aVar) {
        k5aVar.a.n();
        androidx.camera.core.f fVarB = new zk1(2).b();
        dg dgVar = this.i;
        if (dgVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        fVarB.H(dgVar.h.getSurfaceProvider());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = this.j;
        sxe.n("The specified lens facing is invalid.", i != -1);
        linkedHashSet.add(new kg7(i));
        ArrayList arrayListB = k5aVar.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListB) {
            qn1 qn1Var = (qn1) obj;
            qn1Var.getClass();
            jk1 jk1Var = (jk1) rn2.j0(qn1Var, dka.a.b(jk1.class));
            if (jk1Var == null) {
                cia.q(qn1Var, "Could not unwrap ", " as Camera2CameraInfo!");
                return;
            }
            CameraCharacteristics.LENS_FACING.getClass();
            Integer num = (Integer) jk1Var.a();
            int i2 = this.j;
            if (num != null && num.intValue() == i2) {
                arrayList.add(obj);
            }
        }
        try {
            tn1 tn1Var = (qn1) arrayList.get(0);
            hba hbaVar = hba.c;
            Set set = androidx.camera.video.g.m0;
            tn1 tn1Var2 = tn1Var;
            zg4 zg4VarM = androidx.camera.video.g.m(1, tn1Var);
            tn1Var2.s();
            e84 e84Var = e84.d;
            zg4VarM.getClass();
            kr1 kr1VarA = zg4VarM.a(e84Var);
            ArrayList arrayList2 = kr1VarA != null ? new ArrayList(kr1VarA.a.keySet()) : EmptyList.INSTANCE;
            arrayList2.getClass();
            ArrayList arrayListD = y42.d(new xo0[]{xo0.h, xo0.g, xo0.f, xo0.e});
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayListD) {
                if (arrayList2.contains((xo0) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            hba hbaVarA = hba.a((xo0) arrayList3.get(0));
            mz9 mz9Var = androidx.camera.video.g.r0;
            mz9 mz9Var2 = androidx.camera.video.g.t0;
            mz9 mz9Var3 = androidx.camera.video.g.u0;
            ib8 ib8Var = androidx.camera.video.g.q0;
            ib8Var.getClass();
            ex5 ex5Var = new ex5(18, false);
            ex5Var.b = ng0.a;
            ex5Var.c = i8e.c;
            i8e i8eVar = ib8Var.a;
            i8eVar.getClass();
            ex5Var.c = i8eVar;
            ng0 ng0Var = ib8Var.b;
            ng0Var.getClass();
            ex5Var.b = ng0Var;
            i8e i8eVar2 = (i8e) ex5Var.c;
            i8eVar2.getClass();
            i8e i8eVar3 = i8e.c;
            i8e i8eVar4 = i8e.c;
            i8eVar2.a.getClass();
            ex5Var.c = new i8e(hbaVarA, i8eVar2.b);
            i8e i8eVar5 = (i8e) ex5Var.c;
            i8eVar5.getClass();
            i8e i8eVar6 = i8e.c;
            i8e i8eVar7 = i8e.c;
            hba hbaVar2 = i8eVar5.a;
            hbaVar2.getClass();
            ex5Var.c = new i8e(hbaVar2, 1);
            dw8 dw8Var = new bs1(new androidx.camera.video.g(new ib8((i8e) ex5Var.c, (ng0) ex5Var.b), mz9Var, mz9Var, mz9Var2, mz9Var3)).b;
            dw8Var.q(o96.F0, 2);
            this.g = new i(new a3e(ng9.b(dw8Var)));
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            int i3 = this.j;
            sxe.n("The specified lens facing is invalid.", i3 != -1);
            linkedHashSet2.add(new kg7(i3));
            k5aVar.a(this, new cp1(linkedHashSet2), new androidx.camera.core.f[]{fVarB, this.g});
        } catch (Exception unused) {
        }
    }

    public final void R0() {
        if (!TextUtils.isEmpty(this.k)) {
            try {
                File file = new File(this.k);
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception unused) {
            }
            this.k = null;
        }
        if (TextUtils.isEmpty(this.l)) {
            return;
        }
        try {
            File file2 = new File(this.l);
            if (file2.exists()) {
                file2.delete();
            }
        } catch (Exception unused2) {
        }
        this.l = null;
    }

    public final boolean X0() {
        return ((Boolean) this.o.getValue()).booleanValue();
    }

    public final void b1() {
        this.t = false;
        dg dgVar = this.i;
        if (dgVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(dgVar.m);
        o1();
        androidx.camera.video.h hVar = this.f;
        if (hVar != null) {
            hVar.close();
        }
        this.f = null;
        dg dgVar2 = this.i;
        if (dgVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecordVideoingView recordVideoingView = dgVar2.j;
        recordVideoingView.l = false;
        recordVideoingView.n = 0.0f;
        recordVideoingView.invalidate();
        dg dgVar3 = this.i;
        if (dgVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(dgVar3.j);
        if (X0()) {
            dg dgVar4 = this.i;
            if (dgVar4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(dgVar4.l);
        }
        dg dgVar5 = this.i;
        if (dgVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(dgVar5.k);
        dg dgVar6 = this.i;
        if (dgVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(dgVar6.g);
        dg dgVar7 = this.i;
        if (dgVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(dgVar7.c);
        dg dgVar8 = this.i;
        if (dgVar8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(dgVar8.i);
        dg dgVar9 = this.i;
        if (dgVar9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(dgVar9.d);
        dg dgVar10 = this.i;
        if (dgVar10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(dgVar10.b);
        dg dgVar11 = this.i;
        if (dgVar11 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(dgVar11.e);
        R0();
    }

    public final void d1(String str, boolean z) {
        dg dgVar = this.i;
        if (dgVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(dgVar.m);
        nq6 nq6Var = this.c;
        if (nq6Var != null) {
            nq6Var.cancel((CancellationException) null);
        }
        am4 am4Var = this.e;
        if (am4Var == null) {
            Intrinsics.h("player");
            throw null;
        }
        am4Var.f2();
        ca8 ca8VarA = ca8.a(str);
        dg dgVar2 = this.i;
        if (z) {
            if (dgVar2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            dgVar2.g.setResizeMode(1);
        } else {
            if (dgVar2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            dgVar2.g.setResizeMode(2);
        }
        am4 am4Var2 = this.e;
        if (am4Var2 == null) {
            Intrinsics.h("player");
            throw null;
        }
        am4Var2.i1(ca8VarA);
        am4 am4Var3 = this.e;
        if (am4Var3 == null) {
            Intrinsics.h("player");
            throw null;
        }
        am4Var3.T1();
        am4 am4Var4 = this.e;
        if (am4Var4 == null) {
            Intrinsics.h("player");
            throw null;
        }
        am4Var4.c1();
        this.c = CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new RecordUserVideoActivity$startPlay$1(this, null), 1, (Object) null);
    }

    public final void h4() {
        Intent intent = new Intent();
        intent.putExtra("RecordUserVideoActivity_RESULT_IS_VIDEO", true);
        intent.putExtra("RecordUserVideoActivity_RESULT_VIDEO", this.k);
        Unit unit = Unit.a;
        setResult(-1, intent);
        finish();
    }

    public final boolean handleBack() {
        if (TextUtils.isEmpty(this.k)) {
            return super.handleBack();
        }
        getDialogManager().l(getString(R.string.user_record_video_back_tip), getString(R.string.confirm), getString(R.string.cancel), true, new hha(this, 1));
        return true;
    }

    public final void o1() {
        dg dgVar = this.i;
        if (dgVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(dgVar.g);
        am4 am4Var = this.e;
        if (am4Var != null) {
            am4Var.f2();
        } else {
            Intrinsics.h("player");
            throw null;
        }
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if ((i == 1001 || i == 6709) && i2 == -1) {
            Intent intent2 = new Intent();
            intent2.putExtra("RecordUserVideoActivity_RESULT_IS_VIDEO", false);
            intent2.putExtra("RecordUserVideoActivity_RESULT_PHOTO", this.m);
            Unit unit = Unit.a;
            setResult(-1, intent2);
            finish();
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dg dgVarInflate = dg.inflate(getLayoutInflater());
        dgVarInflate.getClass();
        this.i = dgVarInflate;
        setContentView(dgVarInflate.a);
        k5a k5aVar = k5a.b;
        this.h = q50.A(this);
        ta7 ta7Var = this.r;
        if (!((Boolean) ta7Var.getValue()).booleanValue()) {
            aw1 aw1Var = this.h;
            if (aw1Var == null) {
                Intrinsics.h("cameraProviderFuture");
                throw null;
            }
            aw1Var.d(nq.h(this), new au8(this, 14));
        }
        boolean zX0 = X0();
        ta7 ta7Var2 = this.p;
        if (zX0 && ((Boolean) ta7Var2.getValue()).booleanValue()) {
            dg dgVar = this.i;
            if (dgVar == null) {
                Intrinsics.h("binding");
                throw null;
            }
            dgVar.l.setText(R.string.record_video_tip);
        } else if (X0()) {
            dg dgVar2 = this.i;
            if (dgVar2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            dgVar2.l.setText(R.string.record_video_tip5);
        } else if (((Boolean) ta7Var2.getValue()).booleanValue()) {
            dg dgVar3 = this.i;
            if (dgVar3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            dgVar3.l.setText(R.string.record_video_tip4);
        }
        dg dgVar4 = this.i;
        if (dgVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dgVar4.f.setOnClickListener(new View.OnClickListener() { // from class: iha
            public final void onClick(View view) {
                int i = RecordUserVideoActivity.v;
                this.a.getOnBackPressedDispatcher().c();
            }
        });
        dg dgVar5 = this.i;
        if (dgVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int i = 1;
        dgVar5.j.setListener(new eha(this, i));
        dg dgVar6 = this.i;
        if (dgVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dgVar6.b.setOnClickListener(new View.OnClickListener() { // from class: jha
            public final void onClick(View view) {
                int i2 = RecordUserVideoActivity.v;
                RecordUserVideoActivity recordUserVideoActivity = this.a;
                if (((Boolean) recordUserVideoActivity.r.getValue()).booleanValue()) {
                    recordUserVideoActivity.finish();
                } else {
                    recordUserVideoActivity.b1();
                }
            }
        });
        dg dgVar7 = this.i;
        if (dgVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dgVar7.c.setOnClickListener(new View.OnClickListener() { // from class: kha
            public final void onClick(View view) {
                RecordUserVideoActivity recordUserVideoActivity = this.a;
                if (recordUserVideoActivity.j == 1) {
                    recordUserVideoActivity.j = 0;
                } else {
                    recordUserVideoActivity.j = 1;
                }
                aw1 aw1Var2 = recordUserVideoActivity.h;
                if (aw1Var2 == null) {
                    Intrinsics.h("cameraProviderFuture");
                    throw null;
                }
                Object obj = aw1Var2.get();
                obj.getClass();
                recordUserVideoActivity.L0((k5a) obj);
            }
        });
        am4 am4VarA = new kl4(this).a();
        this.e = am4VarA;
        am4VarA.c2(2);
        am4 am4Var = this.e;
        if (am4Var == null) {
            Intrinsics.h("player");
            throw null;
        }
        am4Var.b2(true);
        am4 am4Var2 = this.e;
        if (am4Var2 == null) {
            Intrinsics.h("player");
            throw null;
        }
        am4Var2.n.a(new fha(this, i));
        dg dgVar8 = this.i;
        if (dgVar8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        PlayerView playerView = dgVar8.g;
        am4 am4Var3 = this.e;
        if (am4Var3 == null) {
            Intrinsics.h("player");
            throw null;
        }
        playerView.setPlayer(am4Var3);
        dg dgVar9 = this.i;
        if (dgVar9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int i2 = 0;
        dgVar9.g.setControllerAutoShow(false);
        dg dgVar10 = this.i;
        if (dgVar10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dgVar10.g.setControllerHideOnTouch(true);
        dg dgVar11 = this.i;
        if (dgVar11 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dgVar11.g.setUseController(false);
        dg dgVar12 = this.i;
        if (dgVar12 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dgVar12.g.setControllerVisibilityListener(new hha(this, i2));
        dg dgVar13 = this.i;
        if (dgVar13 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dgVar13.g.setResizeMode(2);
        dg dgVar14 = this.i;
        if (dgVar14 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dgVar14.i.setMax(100);
        dg dgVar15 = this.i;
        if (dgVar15 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dgVar15.d.setOnClickListener(new View.OnClickListener() { // from class: com.wooya.mobile.ui.me.user.activity.b
            public final void onClick(View view) {
                RecordUserVideoActivity recordUserVideoActivity = this.a;
                if (!TextUtils.isEmpty(recordUserVideoActivity.k)) {
                    if (((Boolean) recordUserVideoActivity.s.getValue()).booleanValue()) {
                        recordUserVideoActivity.getDialogManager().k(UiStateKt.toastDefault, recordUserVideoActivity.getString(R.string.record_video_tip3), recordUserVideoActivity.getString(R.string.confirm), recordUserVideoActivity.getString(R.string.cancel), (String) null, true, new c(recordUserVideoActivity, 0));
                        return;
                    } else {
                        if (recordUserVideoActivity.k == null) {
                            return;
                        }
                        recordUserVideoActivity.getDialogManager().p();
                        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(recordUserVideoActivity), (dp2) null, new RecordUserVideoActivity$upLoadVideo$1(recordUserVideoActivity, null), 1, (Object) null);
                        return;
                    }
                }
                if (TextUtils.isEmpty(recordUserVideoActivity.l)) {
                    return;
                }
                String strG = ric.g(StorageUtil.getDirectoryByDirType(StorageType.TYPE_TEMP), "user/img");
                File file = new File(strG);
                if (!file.exists()) {
                    file.mkdirs();
                }
                recordUserVideoActivity.m = ric.h(strG, "/", zk3.l(System.currentTimeMillis(), "LigoLive-user-", "-crop.jpg"));
                Uri uriFromFile = Uri.fromFile(new File(recordUserVideoActivity.l));
                Uri uriFromFile2 = Uri.fromFile(new File(recordUserVideoActivity.m));
                CropOptions cropOptionsCreate = new CropOptions.Builder().setWithOwnCrop(true).create();
                if (cropOptionsCreate != null) {
                    if (cropOptionsCreate.isWithOwnCrop()) {
                        TUtils.cropWithOwnApp(TContextWrap.of(recordUserVideoActivity), uriFromFile, uriFromFile2, cropOptionsCreate);
                    } else {
                        TUtils.cropWithOtherAppBySafely(TContextWrap.of(recordUserVideoActivity), uriFromFile, uriFromFile2, cropOptionsCreate);
                    }
                }
            }
        });
        if (!((Boolean) ta7Var.getValue()).booleanValue()) {
            checkPermission(new mz9(13), R.string.ask_camera, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"});
            return;
        }
        s1();
        dg dgVar16 = this.i;
        if (dgVar16 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dgVar16.b.setText(R.string.cancel);
        this.k = (String) this.q.getValue();
        CoroutineScopeExtKt.launchIo$default(androidx.lifecycle.c.a(this), (dp2) null, new AnonymousClass10(null), 1, (Object) null);
    }

    public final void onPause() {
        super.onPause();
        if (isDestroyed() || isFinishing()) {
            nq6 nq6Var = this.d;
            if (nq6Var != null) {
                nq6Var.cancel((CancellationException) null);
            }
            nq6 nq6Var2 = this.c;
            if (nq6Var2 != null) {
                nq6Var2.cancel((CancellationException) null);
            }
            am4 am4Var = this.e;
            if (am4Var != null) {
                am4Var.U1();
            } else {
                Intrinsics.h("player");
                throw null;
            }
        }
    }

    public final void s1() {
        androidx.camera.video.h hVar = this.f;
        if (hVar != null) {
            hVar.close();
        }
        this.f = null;
        dg dgVar = this.i;
        if (dgVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(dgVar.i);
        dg dgVar2 = this.i;
        if (dgVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(dgVar2.d);
        dg dgVar3 = this.i;
        if (dgVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(dgVar3.b);
        dg dgVar4 = this.i;
        if (dgVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecordVideoingView recordVideoingView = dgVar4.j;
        recordVideoingView.l = false;
        recordVideoingView.n = 0.0f;
        recordVideoingView.invalidate();
        dg dgVar5 = this.i;
        if (dgVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(dgVar5.k);
        dg dgVar6 = this.i;
        if (dgVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(dgVar6.c);
        dg dgVar7 = this.i;
        if (dgVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(dgVar7.j);
        dg dgVar8 = this.i;
        if (dgVar8 != null) {
            CommonViewExtKt.setGone(dgVar8.l);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
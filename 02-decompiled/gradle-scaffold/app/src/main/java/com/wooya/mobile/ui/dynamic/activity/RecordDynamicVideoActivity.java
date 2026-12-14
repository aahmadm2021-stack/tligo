package com.wooya.mobile.ui.dynamic.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.camera.video.h;
import androidx.camera.video.i;
import androidx.media3.ui.PlayerView;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.dynamic.activity.RecordDynamicVideoActivity;
import com.wooya.mobile.ui.dynamic.view.RecordVideoingView;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import defpackage.cg;
import defpackage.eha;
import defpackage.fha;
import defpackage.q50;
import defpackage.qu9;
import defpackage.zga;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
public final class RecordDynamicVideoActivity extends BaseMvpActivity<c66, MinePresenter> implements c66 {
    public static final /* synthetic */ int o = 0;
    public nq6 c;
    public nq6 d;
    public am4 e;
    public h f;
    public i g;
    public aw1 h;
    public cg i;
    public String k;
    public String l;
    public long m;
    public int j = 1;
    public final ta7 n = kotlin.a.b(new qu9(this, 8));

    public final void L0(k5a k5aVar) {
        k5aVar.a.n();
        androidx.camera.core.f fVarB = new zk1(2).b();
        cg cgVar = this.i;
        if (cgVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        fVarB.H(cgVar.h.getSurfaceProvider());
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

    public final void X0() {
        b1();
        h hVar = this.f;
        if (hVar != null) {
            hVar.close();
        }
        this.f = null;
        cg cgVar = this.i;
        if (cgVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecordVideoingView recordVideoingView = cgVar.j;
        recordVideoingView.l = false;
        recordVideoingView.n = 0.0f;
        recordVideoingView.invalidate();
        cg cgVar2 = this.i;
        if (cgVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(cgVar2.j);
        if (((Boolean) this.n.getValue()).booleanValue()) {
            cg cgVar3 = this.i;
            if (cgVar3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(cgVar3.l);
        }
        cg cgVar4 = this.i;
        if (cgVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(cgVar4.k);
        cg cgVar5 = this.i;
        if (cgVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(cgVar5.g);
        cg cgVar6 = this.i;
        if (cgVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(cgVar6.c);
        cg cgVar7 = this.i;
        if (cgVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(cgVar7.i);
        cg cgVar8 = this.i;
        if (cgVar8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(cgVar8.d);
        cg cgVar9 = this.i;
        if (cgVar9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(cgVar9.b);
        cg cgVar10 = this.i;
        if (cgVar10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(cgVar10.e);
        R0();
    }

    public final void b1() {
        cg cgVar = this.i;
        if (cgVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(cgVar.g);
        am4 am4Var = this.e;
        if (am4Var != null) {
            am4Var.f2();
        } else {
            Intrinsics.h("player");
            throw null;
        }
    }

    public final void d1() {
        h hVar = this.f;
        if (hVar != null) {
            hVar.close();
        }
        this.f = null;
        cg cgVar = this.i;
        if (cgVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(cgVar.i);
        cg cgVar2 = this.i;
        if (cgVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(cgVar2.d);
        cg cgVar3 = this.i;
        if (cgVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(cgVar3.b);
        cg cgVar4 = this.i;
        if (cgVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecordVideoingView recordVideoingView = cgVar4.j;
        recordVideoingView.l = false;
        recordVideoingView.n = 0.0f;
        recordVideoingView.invalidate();
        cg cgVar5 = this.i;
        if (cgVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(cgVar5.k);
        cg cgVar6 = this.i;
        if (cgVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(cgVar6.c);
        cg cgVar7 = this.i;
        if (cgVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(cgVar7.j);
        cg cgVar8 = this.i;
        if (cgVar8 != null) {
            CommonViewExtKt.setGone(cgVar8.l);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final boolean handleBack() {
        if (TextUtils.isEmpty(this.k)) {
            return super.handleBack();
        }
        getDialogManager().l(getString(R.string.dynamic_record_video_back_tip), getString(R.string.confirm), getString(R.string.cancel), true, new zga(this, 0));
        return true;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        cg cgVarInflate = cg.inflate(getLayoutInflater());
        cgVarInflate.getClass();
        this.i = cgVarInflate;
        setContentView(cgVarInflate.a);
        k5a k5aVar = k5a.b;
        aw1 aw1VarA = q50.A(this);
        this.h = aw1VarA;
        aw1VarA.d(nq.h(this), new au8(this, 13));
        checkPermission(new mz9(12), R.string.ask_camera, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"});
        cg cgVar = this.i;
        if (cgVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(cgVar.l, ((Boolean) this.n.getValue()).booleanValue());
        cg cgVar2 = this.i;
        if (cgVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cgVar2.f.setOnClickListener(new View.OnClickListener() { // from class: aha
            public final void onClick(View view) {
                int i = RecordDynamicVideoActivity.o;
                this.a.getOnBackPressedDispatcher().c();
            }
        });
        cg cgVar3 = this.i;
        if (cgVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int i = 0;
        cgVar3.j.setListener(new eha(this, i));
        cg cgVar4 = this.i;
        if (cgVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cgVar4.b.setOnClickListener(new View.OnClickListener() { // from class: bha
            public final void onClick(View view) {
                int i2 = RecordDynamicVideoActivity.o;
                this.a.X0();
            }
        });
        cg cgVar5 = this.i;
        if (cgVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cgVar5.c.setOnClickListener(new View.OnClickListener() { // from class: cha
            public final void onClick(View view) {
                RecordDynamicVideoActivity recordDynamicVideoActivity = this.a;
                if (recordDynamicVideoActivity.j == 1) {
                    recordDynamicVideoActivity.j = 0;
                } else {
                    recordDynamicVideoActivity.j = 1;
                }
                aw1 aw1Var = recordDynamicVideoActivity.h;
                if (aw1Var == null) {
                    Intrinsics.h("cameraProviderFuture");
                    throw null;
                }
                Object obj = aw1Var.get();
                obj.getClass();
                recordDynamicVideoActivity.L0((k5a) obj);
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
        int i2 = 1;
        am4Var.b2(true);
        am4 am4Var2 = this.e;
        if (am4Var2 == null) {
            Intrinsics.h("player");
            throw null;
        }
        am4Var2.n.a(new fha(this, i));
        cg cgVar6 = this.i;
        if (cgVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        PlayerView playerView = cgVar6.g;
        am4 am4Var3 = this.e;
        if (am4Var3 == null) {
            Intrinsics.h("player");
            throw null;
        }
        playerView.setPlayer(am4Var3);
        cg cgVar7 = this.i;
        if (cgVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cgVar7.g.setControllerAutoShow(false);
        cg cgVar8 = this.i;
        if (cgVar8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cgVar8.g.setControllerHideOnTouch(true);
        cg cgVar9 = this.i;
        if (cgVar9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cgVar9.g.setUseController(false);
        cg cgVar10 = this.i;
        if (cgVar10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cgVar10.g.setControllerVisibilityListener(new zga(this, i2));
        cg cgVar11 = this.i;
        if (cgVar11 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cgVar11.g.setResizeMode(2);
        cg cgVar12 = this.i;
        if (cgVar12 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        cgVar12.i.setMax(100);
        cg cgVar13 = this.i;
        if (cgVar13 != null) {
            cgVar13.d.setOnClickListener(new View.OnClickListener() { // from class: dha
                public final void onClick(View view) {
                    RecordDynamicVideoActivity recordDynamicVideoActivity = this.a;
                    if (TextUtils.isEmpty(recordDynamicVideoActivity.k) && TextUtils.isEmpty(recordDynamicVideoActivity.l)) {
                        return;
                    }
                    Intent intent = new Intent();
                    intent.putExtra("RecordDynamicVideoActivity_RESULT_VIDEO", recordDynamicVideoActivity.k);
                    intent.putExtra("RecordDynamicVideoActivity_RESULT_PHOTO", recordDynamicVideoActivity.l);
                    intent.putExtra("RecordDynamicVideoActivity_RESULT_IS_VIDEO", TextUtils.isEmpty(recordDynamicVideoActivity.l));
                    Unit unit = Unit.a;
                    recordDynamicVideoActivity.setResult(-1, intent);
                    recordDynamicVideoActivity.finish();
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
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

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
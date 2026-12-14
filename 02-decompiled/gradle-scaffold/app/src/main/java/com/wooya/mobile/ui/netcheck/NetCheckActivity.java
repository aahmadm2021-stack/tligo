package com.wooya.mobile.ui.netcheck;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.c;
import com.hule.core.mvp.base.AbstractMvpActivity;
import com.hule.domain.netdiagnostics.g;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import defpackage.wz8;
import defpackage.xz8;
import defpackage.zz8;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;

@ev2(MinePresenter.class)
public final class NetCheckActivity extends BaseMvpActivity<c66, MinePresenter> implements c66 {
    public static final /* synthetic */ int e = 0;
    public final h42 c;
    public final ta7 d;

    public NetCheckActivity() {
        int i = 0;
        this.c = new h42(dka.a.b(a09.class), new zz8(this, 1), new zz8(this, i), new zz8(this, 2));
        this.d = a.b(new xz8(this, i));
    }

    public static final Unit R0(NetCheckActivity netCheckActivity, s09 s09Var) {
        s09Var.getClass();
        String strG = ric.g(((AbstractMvpActivity) netCheckActivity).TAG, "NetworkDiagnosticTool");
        String string = s09Var.toString();
        String str = s09Var.b;
        wt6.F(strG, string, new long[]{716});
        switch (s09Var.a) {
            case -1:
                netCheckActivity.L0().a(str);
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                netCheckActivity.L0().a(str);
                break;
            case 6:
                netCheckActivity.L0().a(str);
                break;
        }
        return Unit.a;
    }

    public final a09 L0() {
        return (a09) this.c.getValue();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new NetCheckActivity$onCreate$$inlined$observeRoomEvent$1(-2L, null, this), 1, (Object) null);
        kb2.a(this, new androidx.compose.runtime.internal.a(892367021, true, new wz8(this, 0)));
        com.tongdaxing.erban.lib_stream.a.a.v(true);
        g.a((g) this.d.getValue(), new be8(this, 14), new wz8(this, 1));
    }

    public final void onDestroy() {
        n43.o(((g) this.d.getValue()).h, (CancellationException) null);
        g.k = null;
        com.tongdaxing.erban.lib_stream.a.a.v(false);
        super.onDestroy();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
package com.wooya.mobile.room.honor;

import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.room.bean.honor.HonorThroneRecord;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import com.wooya.mobile.room.honor.HonorThroneRecordDialog;
import defpackage.gs7;
import defpackage.gt4;
import defpackage.q16;
import defpackage.w16;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public final class HonorThroneRecordDialog extends BaseComposeDialogFragment {
    public final ta7 b = kotlin.a.b(new q16(this, 0));
    public final ta7 c = kotlin.a.b(new hq5(20));

    public final void S6(kd2 kd2Var, int i) {
        kd2 kd2Var2;
        Object honorThroneRecordDialog$GetComposeContent$1$1;
        int i2;
        Long l;
        int i3;
        boolean z;
        kd2 kd2Var3 = (um5) kd2Var;
        kd2Var3.c0(2036770432);
        int i4 = (kd2Var3.f(this) ? 4 : 2) | i;
        if (kd2Var3.R(i4 & 1, (i4 & 3) != 2)) {
            Object objO = kd2Var3.O();
            Object obj = id2.a;
            if (objO == obj) {
                objO = qi2.E(EmptyList.INSTANCE);
                kd2Var3.k0(objO);
            }
            final mw8 mw8Var = (mw8) objO;
            Object objO2 = kd2Var3.O();
            if (objO2 == obj) {
                objO2 = qi2.E(Boolean.TRUE);
                kd2Var3.k0(objO2);
            }
            final u7c u7cVar = (mw8) objO2;
            Object objO3 = kd2Var3.O();
            if (objO3 == obj) {
                objO3 = qi2.E(Boolean.FALSE);
                kd2Var3.k0(objO3);
            }
            final u7c u7cVar2 = (mw8) objO3;
            Object objO4 = kd2Var3.O();
            if (objO4 == obj) {
                objO4 = qi2.E(1);
                kd2Var3.k0(objO4);
            }
            final mw8 mw8Var2 = (mw8) objO4;
            Object objO5 = kd2Var3.O();
            if (objO5 == obj) {
                objO5 = qi2.E(Boolean.TRUE);
                kd2Var3.k0(objO5);
            }
            mw8 mw8Var3 = (mw8) objO5;
            Object objO6 = kd2Var3.O();
            if (objO6 == obj) {
                objO6 = qi2.E((Object) null);
                kd2Var3.k0(objO6);
            }
            mw8 mw8Var4 = (mw8) objO6;
            Object objO7 = kd2Var3.O();
            if (objO7 == obj) {
                objO7 = qi2.E((Object) null);
                kd2Var3.k0(objO7);
            }
            final mw8 mw8Var5 = (mw8) objO7;
            Long lValueOf = Long.valueOf(((Number) this.b.getValue()).longValue());
            int i5 = i4 & 14;
            boolean z2 = i5 == 4;
            Object objO8 = kd2Var3.O();
            if (z2 || objO8 == obj) {
                i2 = i5;
                l = lValueOf;
                honorThroneRecordDialog$GetComposeContent$1$1 = new HonorThroneRecordDialog$GetComposeContent$1$1(this, mw8Var, mw8Var2, mw8Var3, u7cVar, u7cVar2, mw8Var4, mw8Var5, null);
                mw8Var2 = mw8Var2;
                u7cVar = u7cVar;
                mw8Var3 = mw8Var3;
                u7cVar2 = u7cVar2;
                kd2Var3.k0(honorThroneRecordDialog$GetComposeContent$1$1);
            } else {
                i2 = i5;
                honorThroneRecordDialog$GetComposeContent$1$1 = objO8;
                l = lValueOf;
            }
            y00.e(kd2Var3, l, (Function2) honorThroneRecordDialog$GetComposeContent$1$1);
            List list = (List) mw8Var.getValue();
            boolean zBooleanValue = ((Boolean) u7cVar.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) u7cVar2.getValue()).booleanValue();
            boolean zBooleanValue3 = ((Boolean) mw8Var3.getValue()).booleanValue();
            String str = (String) mw8Var4.getValue();
            String str2 = (String) mw8Var5.getValue();
            boolean z3 = i2 == 4;
            Object objO9 = kd2Var3.O();
            if (z3 || objO9 == obj) {
                i3 = 1;
                objO9 = new q16(this, i3);
                kd2Var3.k0(objO9);
            } else {
                i3 = 1;
            }
            Function0 function0 = (Function0) objO9;
            int i6 = i2 != 4 ? 0 : i3;
            Object objO10 = kd2Var3.O();
            if (i6 != 0 || objO10 == obj) {
                final mw8 mw8Var6 = mw8Var3;
                z = true;
                objO10 = new Function0() { // from class: r16
                    public final Object invoke() {
                        mw8 mw8Var7 = mw8Var6;
                        if (((Boolean) mw8Var7.getValue()).booleanValue() && !((Boolean) u7cVar.getValue()).booleanValue()) {
                            mw8 mw8Var8 = u7cVar2;
                            if (!((Boolean) mw8Var8.getValue()).booleanValue()) {
                                mw8 mw8Var9 = mw8Var2;
                                int iIntValue = ((Number) mw8Var9.getValue()).intValue() + 1;
                                mw8Var8.setValue(Boolean.TRUE);
                                mw8 mw8Var10 = mw8Var5;
                                mw8Var10.setValue((Object) null);
                                HonorThroneRecordDialog honorThroneRecordDialog = this.a;
                                honorThroneRecordDialog.X6(((Number) honorThroneRecordDialog.b.getValue()).longValue(), iIntValue, new s16(iIntValue, mw8Var8, mw8Var10, mw8Var9, mw8Var, mw8Var7), new ft4(mw8Var8, mw8Var10, 1));
                                return Unit.a;
                            }
                        }
                        return Unit.a;
                    }
                };
                kd2Var3.k0(objO10);
            } else {
                z = true;
            }
            Function0 function1 = (Function0) objO10;
            if (i2 != 4) {
                z = false;
            }
            Object objO11 = kd2Var3.O();
            if (z || objO11 == obj) {
                objO11 = new zv4(this, 6);
                kd2Var3.k0(objO11);
            }
            kd2Var2 = kd2Var3;
            d.b(list, zBooleanValue, zBooleanValue2, zBooleanValue3, str, str2, function0, function1, (Function1) objO11, kd2Var2, 0);
        } else {
            kd2Var2 = kd2Var3;
            kd2Var2.U();
        }
        wga wgaVarT = kd2Var2.t();
        if (wgaVarT != null) {
            wgaVarT.d = new gt4(this, i, 16);
        }
    }

    public final int T6() {
        return 80;
    }

    public final void V6(Window window) {
        super.V6(window);
        window.setLayout(-1, -2);
    }

    public final void X6(long j, int i, final Function1 function1, final Function1 function2) {
        if (j <= 0) {
            function1.invoke(EmptyList.INSTANCE);
            return;
        }
        w16 w16Var = (w16) this.c.getValue();
        HttpRequestCallBack<List<? extends HonorThroneRecord>> httpRequestCallBack = new HttpRequestCallBack<List<? extends HonorThroneRecord>>() { // from class: com.wooya.mobile.room.honor.HonorThroneRecordDialog$loadRecords$1
            public final void onFailure(int i2, String str) {
                HonorThroneRecordDialog honorThroneRecordDialog = this.a;
                FragmentActivity activity = honorThroneRecordDialog.getActivity();
                if (activity != null) {
                    activity.runOnUiThread(new w0(honorThroneRecordDialog, 27, function2, str));
                }
            }

            public final void onSuccess(String str, Object obj) {
                List list = (List) obj;
                HonorThroneRecordDialog honorThroneRecordDialog = this.a;
                FragmentActivity activity = honorThroneRecordDialog.getActivity();
                if (activity != null) {
                    activity.runOnUiThread(new w0(honorThroneRecordDialog, 28, function1, list));
                }
            }
        };
        w16Var.getClass();
        Map defaultParams = w16Var.getDefaultParams();
        defaultParams.put("pageNum", gs7.j(j, defaultParams, "roomId", i));
        defaultParams.put("pageSize", String.valueOf(20));
        w16Var.getRequest(UriProvider.roomHonorThroneRecords(), defaultParams, httpRequestCallBack);
    }
}
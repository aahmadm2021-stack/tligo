package com.wooya.mobile.room.pks.dialog;

import android.os.Bundle;
import android.view.View;
import com.tongdaxing.xchat_core.manager.room.AvRoomVideoTeamPkData;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import com.wooya.mobile.room.pks.dialog.VideoTeamPkSenderDialog;
import defpackage.e9e;
import defpackage.ebc;
import defpackage.n3e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 */

public final class VideoTeamPkSenderDialog extends BaseComposeDialogFragment {
    public final ta7 b;
    public final ta7 c;
    public final ta7 d;
    public final ta7 e;
    public final ta7 f;

    public VideoTeamPkSenderDialog() {
        final int i = 0;
        this.b = kotlin.a.b(new Function0(this) { // from class: c9e
            public final /* synthetic */ VideoTeamPkSenderDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                VideoTeamPkSenderDialog videoTeamPkSenderDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = videoTeamPkSenderDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isRed") : false);
                    case 1:
                        Bundle arguments2 = videoTeamPkSenderDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("pkId");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkSenderDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("matchId");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = videoTeamPkSenderDialog.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("redId") : 0L);
                    default:
                        Bundle arguments5 = videoTeamPkSenderDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("blueId") : 0L);
                }
            }
        });
        final int i2 = 1;
        this.c = kotlin.a.b(new Function0(this) { // from class: c9e
            public final /* synthetic */ VideoTeamPkSenderDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                VideoTeamPkSenderDialog videoTeamPkSenderDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = videoTeamPkSenderDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isRed") : false);
                    case 1:
                        Bundle arguments2 = videoTeamPkSenderDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("pkId");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkSenderDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("matchId");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = videoTeamPkSenderDialog.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("redId") : 0L);
                    default:
                        Bundle arguments5 = videoTeamPkSenderDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("blueId") : 0L);
                }
            }
        });
        final int i3 = 2;
        this.d = kotlin.a.b(new Function0(this) { // from class: c9e
            public final /* synthetic */ VideoTeamPkSenderDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                VideoTeamPkSenderDialog videoTeamPkSenderDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = videoTeamPkSenderDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isRed") : false);
                    case 1:
                        Bundle arguments2 = videoTeamPkSenderDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("pkId");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkSenderDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("matchId");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = videoTeamPkSenderDialog.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("redId") : 0L);
                    default:
                        Bundle arguments5 = videoTeamPkSenderDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("blueId") : 0L);
                }
            }
        });
        final int i4 = 3;
        this.e = kotlin.a.b(new Function0(this) { // from class: c9e
            public final /* synthetic */ VideoTeamPkSenderDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                VideoTeamPkSenderDialog videoTeamPkSenderDialog = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = videoTeamPkSenderDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isRed") : false);
                    case 1:
                        Bundle arguments2 = videoTeamPkSenderDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("pkId");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkSenderDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("matchId");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = videoTeamPkSenderDialog.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("redId") : 0L);
                    default:
                        Bundle arguments5 = videoTeamPkSenderDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("blueId") : 0L);
                }
            }
        });
        final int i5 = 4;
        this.f = kotlin.a.b(new Function0(this) { // from class: c9e
            public final /* synthetic */ VideoTeamPkSenderDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i6 = i5;
                VideoTeamPkSenderDialog videoTeamPkSenderDialog = this.b;
                switch (i6) {
                    case 0:
                        Bundle arguments = videoTeamPkSenderDialog.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("isRed") : false);
                    case 1:
                        Bundle arguments2 = videoTeamPkSenderDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("pkId");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = videoTeamPkSenderDialog.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("matchId");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = videoTeamPkSenderDialog.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("redId") : 0L);
                    default:
                        Bundle arguments5 = videoTeamPkSenderDialog.getArguments();
                        return Long.valueOf(arguments5 != null ? arguments5.getLong("blueId") : 0L);
                }
            }
        });
    }

    public final void S6(kd2 kd2Var, int i) {
        Object obj;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1369043546);
        int i2 = (um5Var.f(this) ? 4 : 2) | i;
        if (um5Var.R(i2 & 1, (i2 & 3) != 2)) {
            jz1 jz1VarF = tbc.f(um5Var, 1390858916);
            boolean z = (i2 & 14) == 4;
            Object objO = um5Var.O();
            if (z || objO == id2.a) {
                obj = objO;
                n3e n3eVar = new n3e(this, 9);
                um5Var.k0(n3eVar);
                obj = n3eVar;
            }
            obj = objO;
            hka hkaVar = dka.a;
            mt4 mt4VarG = tbc.g(hkaVar, e9e.class, jz1VarF, (Function1) obj);
            um5Var.p(false);
            qde qdeVarA = or7.a(um5Var);
            if (qdeVarA == null) {
                l10.k("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            wr0.e((e9e) dl6.W(hkaVar.b(e9e.class), qdeVarA, mt4VarG, lff.u(qdeVarA), um5Var), !((Boolean) this.b.getValue()).booleanValue() ? 1 : 0, AvRoomVideoTeamPkData.INSTANCE.isRoomInRedTeam(), um5Var, 8);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new ebc(this, i, 27);
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
    }
}
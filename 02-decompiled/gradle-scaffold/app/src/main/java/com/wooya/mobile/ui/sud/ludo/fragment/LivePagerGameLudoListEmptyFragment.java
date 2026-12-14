package com.wooya.mobile.ui.sud.ludo.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.ui.sud.ludo.fragment.LivePagerGameLudoListEmptyFragment;
import defpackage.ed5;
import defpackage.lp5;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

public final class LivePagerGameLudoListEmptyFragment extends Fragment {
    public ed5 a;
    public final ta7 b = a.b(new lp5(this, 26));

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ed5 ed5VarBind = ed5.bind(layoutInflater.inflate(R.layout.fragment_ludo_list_empty, viewGroup, false));
        ed5VarBind.getClass();
        this.a = ed5VarBind;
        return ed5VarBind.a;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        String str = (String) this.b.getValue();
        GameConfigBean.Companion companion = GameConfigBean.Companion;
        if (Intrinsics.b(str, companion.getGAME_MARK_LUDO())) {
            ed5 ed5Var = this.a;
            if (ed5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ed5Var.b.setImageResource(R.mipmap.ic_sud_ludu_game_open_dialog_title3);
        } else if (Intrinsics.b(str, companion.getGAME_MARK_DOMINO())) {
            ed5 ed5Var2 = this.a;
            if (ed5Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ed5Var2.b.setImageResource(R.mipmap.ic_sud_domino_game_open_dialog_title3);
        }
        ed5 ed5Var3 = this.a;
        if (ed5Var3 != null) {
            ed5Var3.c.setOnClickListener(new View.OnClickListener() { // from class: tn7
                public final void onClick(View view2) {
                    LivePagerGameLudoListEmptyFragment livePagerGameLudoListEmptyFragment = this.a;
                    ta7 ta7Var = livePagerGameLudoListEmptyFragment.b;
                    String str2 = (String) ta7Var.getValue();
                    GameConfigBean.Companion companion2 = GameConfigBean.Companion;
                    if (Intrinsics.b(str2, companion2.getGAME_MARK_LUDO())) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.ludo_list_my_room_to_start_1710);
                    } else if (Intrinsics.b(str2, companion2.getGAME_MARK_DOMINO())) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Domi_list_my_room_to_start_1760);
                    }
                    Context contextRequireContext = livePagerGameLudoListEmptyFragment.requireContext();
                    contextRequireContext.getClass();
                    xfc.a(contextRequireContext, (String) ta7Var.getValue());
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}
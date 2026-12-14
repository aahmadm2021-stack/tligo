package com.wooya.mobile.room.partymode.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.player.IPlayerDbCore;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.audio.activity.MusicPlayerListActivity;
import com.wooya.mobile.room.partymode.adapter.PartyModeMusicAdapter;
import com.wooya.mobile.room.partymode.dialog.RoomModeMusicSelectDialog;
import com.wooya.mobile.room.partymode.presenter.PartyModePresenter;
import defpackage.n66;
import defpackage.rn3;
import defpackage.vda;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(PartyModePresenter.class)
public final class RoomModeMusicSelectDialog extends BaseMvpDialogFragment<n66, PartyModePresenter> implements n66 {
    public rn3 i;
    public final PartyModeMusicAdapter j = new PartyModeMusicAdapter(0);
    public final ta7 k;
    public final MediaPlayer l;

    public RoomModeMusicSelectDialog() {
        final int i = 0;
        this.k = kotlin.a.b(new Function0(this) { // from class: q0b
            public final /* synthetic */ RoomModeMusicSelectDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                RoomModeMusicSelectDialog roomModeMusicSelectDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = roomModeMusicSelectDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("roomMode") : -1);
                    default:
                        Bundle arguments2 = roomModeMusicSelectDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : -1L);
                }
            }
        });
        final int i2 = 1;
        kotlin.a.b(new Function0(this) { // from class: q0b
            public final /* synthetic */ RoomModeMusicSelectDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                RoomModeMusicSelectDialog roomModeMusicSelectDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = roomModeMusicSelectDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("roomMode") : -1);
                    default:
                        Bundle arguments2 = roomModeMusicSelectDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : -1L);
                }
            }
        });
        this.l = new MediaPlayer();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        rn3 rn3VarBind = rn3.bind(layoutInflater.inflate(R.layout.dialog_room_mode_music_select, viewGroup, false));
        rn3VarBind.getClass();
        this.i = rn3VarBind;
        FrameLayout frameLayout = rn3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onDestroyView() {
        try {
            this.l.release();
        } catch (Exception unused) {
        }
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        rn3 rn3Var = this.i;
        if (rn3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        rn3Var.b.setOnClickListener(new View.OnClickListener() { // from class: p0b
            public final void onClick(View view2) {
                int i = MusicPlayerListActivity.x;
                Context contextRequireContext = this.a.requireContext();
                contextRequireContext.getClass();
                od6.W(contextRequireContext);
            }
        });
        rn3 rn3Var2 = this.i;
        if (rn3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        rn3Var2.c.setLayoutManager(new LinearLayoutManager(getContext()));
        rn3 rn3Var3 = this.i;
        if (rn3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = rn3Var3.c;
        PartyModeMusicAdapter partyModeMusicAdapter = this.j;
        recyclerView.setAdapter(partyModeMusicAdapter);
        hxb hxbVarQueryRoomModeMusicInfos = fo2.c(IPlayerDbCore.class).queryRoomModeMusicInfos(((Number) this.k.getValue()).intValue());
        vda vdaVar = new vda(new a(this), 11);
        vda vdaVar2 = new vda(new haa(24), 12);
        hxbVarQueryRoomModeMusicInfos.getClass();
        hxbVarQueryRoomModeMusicInfos.d(new ConsumerSingleObserver(vdaVar, vdaVar2));
        if (fo2.c(IPlayerCore.class).getState() == 1) {
            LocalMusicInfo current = fo2.c(IPlayerCore.class).getCurrent();
            partyModeMusicAdapter.a = current != null ? current.getLocalId() : -1L;
            partyModeMusicAdapter.notifyDataSetChanged();
        }
        partyModeMusicAdapter.setOnItemChildClickListener(new vda(this, 13));
    }
}
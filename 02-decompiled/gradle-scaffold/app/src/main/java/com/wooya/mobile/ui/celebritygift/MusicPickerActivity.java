package com.wooya.mobile.ui.celebritygift;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Build;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginClient;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.player.IPlayerCoreClient;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.room.presenter.audio.AudioRoomDetailPresenter;
import com.wooya.mobile.ui.celebritygift.adapter.MusicListAdapter;
import defpackage.hh8;
import defpackage.n46;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.single.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

@ev2(AudioRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: celebritygift
 */
public final class MusicPickerActivity extends BaseMvpListActivity<MusicListAdapter, n46, AudioRoomDetailPresenter> implements n46 {
    public static final /* synthetic */ int j = 0;
    public final ug i = registerForActivityResult(new sg(1), new i67(this, 16));

    public static void v2() {
        if (fo2.c(IPlayerCore.class).isRefresh()) {
            return;
        }
        fo2.c(IPlayerCore.class).refreshLocalMusic((List) null);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new MusicListAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        ((MusicListAdapter) this.c).setOnItemClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void M1() {
        if (x2()) {
            e eVarB = fo2.c(IPlayerCore.class).requestLocalMusicInfos().b(ls.a());
            ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new hh8(new be8(this, 11), 7), new hh8(new wi8(2), 8));
            eVarB.d(consumerSingleObserver);
            addDisposable(consumerSingleObserver);
            v2();
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean o1() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onDestroy() {
        this.i.b();
        super.onDestroy();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LocalMusicInfo localMusicInfo;
        List data = ((MusicListAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (localMusicInfo = (LocalMusicInfo) data.get(i)) == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("data", localMusicInfo);
        Unit unit = Unit.a;
        setResult(-1, intent);
        finish();
    }

    @co2(coreClientClass = INetEaseLoginClient.class)
    public final void onKickedOut() {
        finish();
    }

    @co2(coreClientClass = IPlayerCoreClient.class)
    public final void onRefreshLocalMusic(List<? extends LocalMusicInfo> list) {
        if (this.h.isComputingLayout()) {
            return;
        }
        b1(getString(R.string.music_only_support_mp3), R.drawable.icon_music_refresh_big, list);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onReloadData() {
        if (x2()) {
            v2();
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.music);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean s1() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_music_list;
    }

    public final boolean x2() {
        int i = Build.VERSION.SDK_INT;
        if ((i >= 33 ? nq.c(this, "android.permission.READ_MEDIA_AUDIO") : nq.c(this, "android.permission.READ_EXTERNAL_STORAGE")) == 0) {
            return true;
        }
        ug ugVar = this.i;
        if (i >= 33) {
            ugVar.a("android.permission.READ_MEDIA_AUDIO");
            return false;
        }
        ugVar.a("android.permission.READ_EXTERNAL_STORAGE");
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
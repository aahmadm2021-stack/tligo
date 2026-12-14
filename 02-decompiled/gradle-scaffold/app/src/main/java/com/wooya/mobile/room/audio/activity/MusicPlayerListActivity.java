package com.wooya.mobile.room.audio.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginClient;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.player.IPlayerCoreClient;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.room.audio.activity.MusicPlayerListActivity;
import com.wooya.mobile.room.audio.adapter.MusicPlayerListAdapter;
import com.wooya.mobile.room.audio.fragment.MusicPlayerListEmptyFragment;
import com.wooya.mobile.room.presenter.audio.AudioRoomDetailPresenter;
import defpackage.hh8;
import defpackage.n46;
import defpackage.uu8;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.single.e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;

@ev2(AudioRoomDetailPresenter.class)
public final class MusicPlayerListActivity extends BaseMvpListActivity<MusicPlayerListAdapter, n46, AudioRoomDetailPresenter> implements n46 {
    public static final /* synthetic */ int x = 0;
    public AppCompatImageView j;
    public AppCompatImageView k;
    public AppCompatImageView l;
    public AppCompatImageView m;
    public AppCompatTextView n;
    public SeekBar o;
    public TextView p;
    public Group q;
    public DrawableTextView r;
    public DrawableTextView s;
    public LocalMusicInfo t;
    public boolean u;
    public nq6 v;
    public int i = -1;
    public final ug w = registerForActivityResult(new sg(1), new hh8(this, 9));

    public final void A2() {
        Unit unit;
        LocalMusicInfo localMusicInfo = this.t;
        if (localMusicInfo != null) {
            AppCompatTextView appCompatTextView = this.n;
            if (appCompatTextView != null) {
                appCompatTextView.setText(localMusicInfo.getSongName());
            }
            int state = fo2.c(IPlayerCore.class).getState();
            AppCompatImageView appCompatImageView = this.j;
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(state == 1 ? R.mipmap.icon_music_play : R.mipmap.icon_music_pause_small);
            }
            SeekBar seekBar = this.o;
            if (state == 1) {
                CommonViewExtKt.setVisible(seekBar);
                CommonViewExtKt.setVisible(this.p);
                nq6 nq6Var = this.v;
                if (nq6Var == null || !nq6Var.isActive()) {
                    nq6 nq6Var2 = this.v;
                    if (nq6Var2 != null) {
                        nq6Var2.cancel((CancellationException) null);
                    }
                    x2();
                    this.v = CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new MusicPlayerListActivity$startUpdateMusicSeek$1(this, null), 1, (Object) null);
                }
                unit = Unit.a;
            } else {
                CommonViewExtKt.setGone(seekBar);
                CommonViewExtKt.setGone(this.p);
                nq6 nq6Var3 = this.v;
                if (nq6Var3 != null) {
                    nq6Var3.cancel((CancellationException) null);
                    unit = Unit.a;
                } else {
                    unit = null;
                }
            }
            if (unit != null) {
                return;
            }
        }
        AppCompatTextView appCompatTextView2 = this.n;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(getString(R.string.music_no_play));
        }
        CommonViewExtKt.setGone(this.o);
        CommonViewExtKt.setGone(this.p);
        nq6 nq6Var4 = this.v;
        if (nq6Var4 != null) {
            nq6Var4.cancel((CancellationException) null);
        }
        AppCompatImageView appCompatImageView2 = this.j;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageResource(R.mipmap.icon_music_pause_small);
            Unit unit2 = Unit.a;
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new MusicPlayerListAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        ((MusicPlayerListAdapter) this.c).setOnItemClickListener(this);
        ((MusicPlayerListAdapter) this.c).setOnItemChildClickListener(this);
        AppCompatImageView appCompatImageView = this.k;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: pu8
                public final void onClick(View view) {
                    int i = MusicPlayerListActivity.x;
                    this.a.onReloadData();
                }
            });
        }
        AppCompatImageView appCompatImageView2 = this.l;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setOnClickListener(new View.OnClickListener() { // from class: qu8
                public final void onClick(View view) {
                    MusicPlayerListActivity musicPlayerListActivity = this.a;
                    musicPlayerListActivity.u = true;
                    musicPlayerListActivity.v2();
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Music_playlist_click_delete_icon_1740);
                }
            });
        }
        AppCompatImageView appCompatImageView3 = this.m;
        if (appCompatImageView3 != null) {
            appCompatImageView3.setOnClickListener(new View.OnClickListener() { // from class: ru8
                public final void onClick(View view) {
                    int i = MusicPlayerListActivity.x;
                    MusicPlayerListActivity musicPlayerListActivity = this.a;
                    MusicPlayerListAdapter musicPlayerListAdapter = (MusicPlayerListAdapter) musicPlayerListActivity.c;
                    int size = musicPlayerListAdapter.b.size();
                    int size2 = musicPlayerListAdapter.getData().size();
                    BaseQuickAdapter baseQuickAdapter = musicPlayerListActivity.c;
                    if (size == size2) {
                        MusicPlayerListAdapter musicPlayerListAdapter2 = (MusicPlayerListAdapter) baseQuickAdapter;
                        musicPlayerListAdapter2.b.clear();
                        musicPlayerListAdapter2.notifyDataSetChanged();
                    } else {
                        MusicPlayerListAdapter musicPlayerListAdapter3 = (MusicPlayerListAdapter) baseQuickAdapter;
                        HashSet hashSet = musicPlayerListAdapter3.b;
                        hashSet.clear();
                        List data = musicPlayerListAdapter3.getData();
                        data.getClass();
                        ArrayList arrayList = new ArrayList(z42.o(data, 10));
                        Iterator it = data.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Long.valueOf(((LocalMusicInfo) it.next()).getLocalId()));
                        }
                        hashSet.addAll(arrayList);
                        musicPlayerListAdapter3.notifyDataSetChanged();
                    }
                    musicPlayerListActivity.v2();
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Music_playlist_batch_delete_icon_1740);
                }
            });
        }
        DrawableTextView drawableTextView = this.s;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new View.OnClickListener() { // from class: su8
                public final void onClick(View view) {
                    MusicPlayerListActivity musicPlayerListActivity = this.a;
                    musicPlayerListActivity.u = false;
                    musicPlayerListActivity.v2();
                }
            });
        }
        DrawableTextView drawableTextView2 = this.r;
        if (drawableTextView2 != null) {
            drawableTextView2.setOnClickListener(new View.OnClickListener() { // from class: tu8
                public final void onClick(View view) {
                    Object next;
                    int i = MusicPlayerListActivity.x;
                    MusicPlayerListActivity musicPlayerListActivity = this.a;
                    ArrayList arrayListE = ((MusicPlayerListAdapter) musicPlayerListActivity.c).e();
                    if (arrayListE.isEmpty()) {
                        return;
                    }
                    fo2.c(IPlayerCore.class).deleteMusicFromPlayerList(arrayListE);
                    LocalMusicInfo current = fo2.c(IPlayerCore.class).getCurrent();
                    if (current != null) {
                        Iterator it = arrayListE.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (((LocalMusicInfo) next).getLocalId() != current.getLocalId());
                        if (next != null) {
                            fo2.c(IPlayerCore.class).stop();
                        }
                    }
                    MusicPlayerListAdapter musicPlayerListAdapter = (MusicPlayerListAdapter) musicPlayerListActivity.c;
                    musicPlayerListAdapter.b.clear();
                    musicPlayerListAdapter.notifyDataSetChanged();
                    SingleToastUtil.showToast(R.string.delete_success);
                    musicPlayerListActivity.u = false;
                    musicPlayerListActivity.v2();
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Music_upload_list_batch_delete_1740);
                }
            });
        }
        SeekBar seekBar = this.o;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(new uu8());
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void M1() {
        this.j = findViewById(R.id.iv_music_play_pause_btn);
        this.n = findViewById(R.id.tv_song_name);
        this.p = findViewById(R.id.tvProgress);
        this.o = findViewById(R.id.sbProgress);
        this.k = findViewById(R.id.ivAdd);
        this.l = findViewById(R.id.ivDelete);
        this.m = findViewById(R.id.ivCheck);
        this.q = findViewById(R.id.gPlay);
        this.r = findViewById(R.id.btDelete);
        this.s = findViewById(R.id.btCancel);
        AppCompatImageView appCompatImageView = this.j;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: nu8
                public final void onClick(View view) {
                    int i = MusicPlayerListActivity.x;
                    if (fo2.c(IPlayerCore.class) == null) {
                        return;
                    }
                    int state = fo2.c(IPlayerCore.class).getState();
                    if (state == 1) {
                        fo2.c(IPlayerCore.class).pause();
                        return;
                    }
                    MusicPlayerListActivity musicPlayerListActivity = this.a;
                    if (state == 2) {
                        int iPlay = fo2.c(IPlayerCore.class).play((LocalMusicInfo) null);
                        if ((iPlay < 0 ? Integer.valueOf(iPlay) : null) != null) {
                            musicPlayerListActivity.toast(musicPlayerListActivity.getString(R.string.music_play_failed_text));
                            return;
                        }
                        return;
                    }
                    int iPlayNext = fo2.c(IPlayerCore.class).playNext(true);
                    if (iPlayNext < 0) {
                        if (iPlayNext == -3) {
                            musicPlayerListActivity.toast(musicPlayerListActivity.getString(R.string.music_play_list_empty));
                        } else {
                            musicPlayerListActivity.toast(musicPlayerListActivity.getString(R.string.music_play_failed_text));
                        }
                    }
                }
            });
        }
        findViewById(R.id.iv_music_adjust_voice).setOnClickListener(new View.OnClickListener() { // from class: ou8
            public final void onClick(View view) {
                int i = MusicPlayerListActivity.x;
                MusicPlayerListActivity musicPlayerListActivity = this.a;
                uie uieVar = new uie(musicPlayerListActivity, R.style.ErbanBottomSheetDialog);
                uieVar.r = musicPlayerListActivity;
                uieVar.show();
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        if (fo2.c(IPlayerCore.class) == null) {
            return;
        }
        e eVarB = fo2.c(IPlayerCore.class).requestPlayerListLocalMusicInfos().b(ls.a());
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new hh8(new be8(this, 12), 11), new hh8(new wi8(3), 10));
        eVarB.d(consumerSingleObserver);
        addDisposable(consumerSingleObserver);
    }

    public final boolean blackStatusBar() {
        return false;
    }

    public final Fragment getCustomNoDataFragment() {
        return new MusicPlayerListEmptyFragment();
    }

    @co2(coreClientClass = IPlayerCoreClient.class)
    public final void onCurrentMusicUpdate(LocalMusicInfo localMusicInfo) {
        this.t = localMusicInfo;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onDestroy() {
        nq6 nq6Var = this.v;
        if (nq6Var != null) {
            nq6Var.cancel((CancellationException) null);
        }
        this.w.b();
        super.onDestroy();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LocalMusicInfo localMusicInfo;
        List data = ((MusicPlayerListAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (localMusicInfo = (LocalMusicInfo) data.get(i)) == null) {
            return;
        }
        ((MusicPlayerListAdapter) this.c).f(localMusicInfo.getLocalId());
        v2();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LocalMusicInfo localMusicInfo;
        LocalMusicInfo localMusicInfo2;
        List list = null;
        if (this.u) {
            List data = ((MusicPlayerListAdapter) this.c).getData();
            data.getClass();
            if (!data.isEmpty() && i >= 0 && i < data.size()) {
                list = data;
            }
            if (list == null || (localMusicInfo2 = (LocalMusicInfo) list.get(i)) == null) {
                return;
            }
            ((MusicPlayerListAdapter) this.c).f(localMusicInfo2.getLocalId());
            v2();
            return;
        }
        this.i = i;
        int i2 = Build.VERSION.SDK_INT;
        if ((i2 >= 33 ? nq.c(this, "android.permission.READ_MEDIA_AUDIO") : nq.c(this, "android.permission.READ_EXTERNAL_STORAGE")) != 0) {
            ug ugVar = this.w;
            if (i2 >= 33) {
                ugVar.a("android.permission.READ_MEDIA_AUDIO");
                return;
            } else {
                ugVar.a("android.permission.READ_EXTERNAL_STORAGE");
                return;
            }
        }
        List data2 = ((MusicPlayerListAdapter) this.c).getData();
        data2.getClass();
        if (!data2.isEmpty() && i >= 0 && i < data2.size()) {
            list = data2;
        }
        if (list == null || (localMusicInfo = (LocalMusicInfo) list.get(i)) == null) {
            return;
        }
        LocalMusicInfo current = fo2.c(IPlayerCore.class).getCurrent();
        if (current == null || current.getLocalId() != localMusicInfo.getLocalId()) {
            fo2.c(IPlayerCore.class).play(localMusicInfo);
        } else if (fo2.c(IPlayerCore.class).getState() == 1) {
            fo2.c(IPlayerCore.class).pause();
        } else {
            fo2.c(IPlayerCore.class).play(localMusicInfo);
        }
    }

    @co2(coreClientClass = INetEaseLoginClient.class)
    public final void onKickedOut() {
        finish();
    }

    @co2(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicPause(LocalMusicInfo localMusicInfo) {
        this.t = localMusicInfo;
        A2();
        BaseQuickAdapter baseQuickAdapter = this.c;
        ((MusicPlayerListAdapter) baseQuickAdapter).notifyItemRangeChanged(0, ((MusicPlayerListAdapter) baseQuickAdapter).getItemCount());
    }

    @co2(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicPlaying(LocalMusicInfo localMusicInfo) {
        this.t = localMusicInfo;
        A2();
        BaseQuickAdapter baseQuickAdapter = this.c;
        ((MusicPlayerListAdapter) baseQuickAdapter).notifyItemRangeChanged(0, ((MusicPlayerListAdapter) baseQuickAdapter).getItemCount());
    }

    @co2(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicStop() {
        this.t = null;
        A2();
        BaseQuickAdapter baseQuickAdapter = this.c;
        ((MusicPlayerListAdapter) baseQuickAdapter).notifyItemRangeChanged(0, ((MusicPlayerListAdapter) baseQuickAdapter).getItemCount());
    }

    @co2(coreClientClass = IPlayerCoreClient.class)
    public final void onRefreshPlayerList(List<? extends LocalMusicInfo> list) {
        AppCompatImageView appCompatImageView = this.l;
        if (appCompatImageView != null) {
            CommonViewExtKt.visible(appCompatImageView, (list == null || list.isEmpty() || this.u) ? false : true);
        }
        b1(getString(R.string.music_must_mp3), R.drawable.icon_music_empty, list);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onReloadData() {
        startActivity(new Intent(this, ScanLocalMusicListActivity.class));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.my_music_play);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_music_player_list;
    }

    public final void v2() {
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            recyclerView.post(new au8(this, 1));
        }
        AppCompatImageView appCompatImageView = this.l;
        if (appCompatImageView != null) {
            CommonViewExtKt.visible(appCompatImageView, !this.u);
        }
        AppCompatImageView appCompatImageView2 = this.m;
        if (appCompatImageView2 != null) {
            CommonViewExtKt.visible(appCompatImageView2, this.u);
        }
        Group group = this.q;
        if (group != null) {
            CommonViewExtKt.visible(group, !this.u);
        }
        DrawableTextView drawableTextView = this.s;
        if (drawableTextView != null) {
            CommonViewExtKt.visible(drawableTextView, this.u);
        }
        DrawableTextView drawableTextView2 = this.r;
        if (drawableTextView2 != null) {
            CommonViewExtKt.visible(drawableTextView2, this.u && !((MusicPlayerListAdapter) this.c).e().isEmpty());
        }
        AppCompatImageView appCompatImageView3 = this.m;
        if (appCompatImageView3 != null) {
            appCompatImageView3.setAlpha(!((MusicPlayerListAdapter) this.c).e().isEmpty() ? 1.0f : 0.5f);
        }
        DrawableTextView drawableTextView3 = this.r;
        if (drawableTextView3 != null) {
            drawableTextView3.setText(getString(R.string.delete_music, new Object[]{String.valueOf(((MusicPlayerListAdapter) this.c).e().size())}));
        }
    }

    public final void x2() {
        LocalMusicInfo current = fo2.c(IPlayerCore.class).getCurrent();
        if (current == null) {
            return;
        }
        long currentMusicPosition = fo2.c(IPlayerCore.class).getCurrentMusicPosition();
        if (current.getDuration() == 0) {
            return;
        }
        SeekBar seekBar = this.o;
        if (seekBar != null) {
            seekBar.setProgress((int) ((currentMusicPosition / current.getDuration()) * 300.0f));
        }
        long currentMusicPosition2 = fo2.c(IPlayerCore.class).getCurrentMusicPosition();
        TextView textView = this.p;
        if (textView != null) {
            textView.setText(TimeUtils.secToTime((int) (currentMusicPosition2 / 1000)) + "/" + TimeUtils.secToTime((int) (current.getDuration() / 1000)));
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
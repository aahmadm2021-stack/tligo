package com.wooya.mobile.room.audio.activity;

import com.wooya.mobile.R;

import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginClient;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.player.IPlayerCoreClient;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.room.audio.activity.ScanLocalMusicListActivity;
import com.wooya.mobile.room.audio.adapter.LocalMusicListAdapter;
import com.wooya.mobile.room.presenter.audio.AudioRoomDetailPresenter;
import defpackage.io8;
import defpackage.lzb;
import defpackage.n46;
import defpackage.rf4;
import defpackage.vda;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.single.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@ev2(AudioRoomDetailPresenter.class)
public final class ScanLocalMusicListActivity extends BaseMvpListActivity<LocalMusicListAdapter, n46, AudioRoomDetailPresenter> implements n46 {
    public static final /* synthetic */ int n = 0;
    public AppCompatImageView i;
    public AppCompatImageView j;
    public DrawableTextView k;
    public boolean l;
    public final ug m = registerForActivityResult(new sg(1), new vda(this, 18));

    public final void A2() {
        ArrayList arrayListE = ((LocalMusicListAdapter) this.c).e();
        AppCompatImageView appCompatImageView = this.j;
        if (appCompatImageView != null) {
            appCompatImageView.setAlpha(((LocalMusicListAdapter) this.c).f() ? 1.0f : 0.5f);
        }
        boolean zIsEmpty = arrayListE.isEmpty();
        DrawableTextView drawableTextView = this.k;
        if (zIsEmpty) {
            CommonViewExtKt.setGone(drawableTextView);
        } else {
            CommonViewExtKt.setVisible(drawableTextView);
        }
        DrawableTextView drawableTextView2 = this.k;
        if (drawableTextView2 != null) {
            drawableTextView2.setText(getString(R.string.upload_music, new Object[]{String.valueOf(arrayListE.size())}));
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        LocalMusicListAdapter localMusicListAdapter = new LocalMusicListAdapter();
        localMusicListAdapter.addFooterView(new rf4(this, getResources().getDimensionPixelSize(R.dimen.dp_132)));
        return localMusicListAdapter;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        ((LocalMusicListAdapter) this.c).setOnItemChildClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void M1() {
        this.i = findViewById(R.id.iv_refresh_btn);
        this.j = findViewById(R.id.ivCheckAll);
        this.k = findViewById(R.id.btUpload);
        AppCompatImageView appCompatImageView = this.i;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: jdb
                public final void onClick(View view) {
                    int i = ScanLocalMusicListActivity.n;
                    ScanLocalMusicListActivity scanLocalMusicListActivity = this.a;
                    if (scanLocalMusicListActivity.x2()) {
                        scanLocalMusicListActivity.v2();
                    }
                }
            });
        }
        AppCompatImageView appCompatImageView2 = this.j;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setOnClickListener(new View.OnClickListener() { // from class: kdb
                public final void onClick(View view) {
                    int i = ScanLocalMusicListActivity.n;
                    ScanLocalMusicListActivity scanLocalMusicListActivity = this.a;
                    RecyclerView recyclerView = scanLocalMusicListActivity.h;
                    recyclerView.getClass();
                    lzb.X(recyclerView, new h3b(scanLocalMusicListActivity, 6));
                }
            });
        }
        DrawableTextView drawableTextView = this.k;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new View.OnClickListener() { // from class: ldb
                public final void onClick(View view) {
                    int i = ScanLocalMusicListActivity.n;
                    ScanLocalMusicListActivity scanLocalMusicListActivity = this.a;
                    if (((LocalMusicListAdapter) scanLocalMusicListActivity.c).e().isEmpty()) {
                        return;
                    }
                    fo2.c(IPlayerCore.class).addMusicsToPlayerList(((LocalMusicListAdapter) scanLocalMusicListActivity.c).e());
                    SingleToastUtil.showToast(R.string.upload_music_success);
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Music_upload_list_upload_1740);
                    scanLocalMusicListActivity.finish();
                }
            });
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        if (x2()) {
            if (fo2.c(IPlayerCore.class).isRefresh()) {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate_fast_anim);
                animationLoadAnimation.setInterpolator(new LinearInterpolator());
                AppCompatImageView appCompatImageView = this.i;
                if (appCompatImageView != null) {
                    appCompatImageView.startAnimation(animationLoadAnimation);
                }
                this.l = true;
            }
            e eVarB = fo2.c(IPlayerCore.class).requestLocalMusicInfos().b(ls.a());
            ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new vda(new z9a(this, 18), 19), new vda(new x5b(10), 20));
            eVarB.d(consumerSingleObserver);
            addDisposable(consumerSingleObserver);
        }
    }

    public final boolean blackStatusBar() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean o1() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onDestroy() {
        this.m.b();
        AppCompatImageView appCompatImageView = this.i;
        if (appCompatImageView != null) {
            appCompatImageView.clearAnimation();
        }
        super.onDestroy();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data = ((LocalMusicListAdapter) this.c).getData();
        data.getClass();
        LocalMusicInfo localMusicInfo = (LocalMusicInfo) CollectionsKt.N(i, data);
        if (localMusicInfo != null) {
            if (localMusicInfo.isInPlayerList()) {
                localMusicInfo = null;
            }
            if (localMusicInfo != null) {
                long localId = localMusicInfo.getLocalId();
                RecyclerView recyclerView = this.h;
                recyclerView.getClass();
                lzb.X(recyclerView, new io8(localId, 1, this));
            }
        }
    }

    @co2(coreClientClass = INetEaseLoginClient.class)
    public final void onKickedOut() {
        finish();
    }

    @co2(coreClientClass = IPlayerCoreClient.class)
    public final void onRefreshLocalMusic(List<? extends LocalMusicInfo> list) {
        if (this.l) {
            toast(sxe.E(list) ? R.string.music_scan_no_result : R.string.music_scan_finish);
        }
        AppCompatImageView appCompatImageView = this.i;
        if (appCompatImageView != null) {
            appCompatImageView.clearAnimation();
        }
        this.l = false;
        if (this.h.isComputingLayout()) {
            return;
        }
        if (list == null || list.isEmpty()) {
            CommonViewExtKt.setGone(this.j);
        } else {
            CommonViewExtKt.setVisible(this.j);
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
        String string = getString(R.string.music_my_local);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean s1() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_scan_local_music_list;
    }

    public final void v2() {
        if (fo2.c(IPlayerCore.class).isRefresh()) {
            toast(getString(R.string.music_scanning_waiting));
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate_fast_anim);
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        AppCompatImageView appCompatImageView = this.i;
        if (appCompatImageView != null) {
            appCompatImageView.startAnimation(animationLoadAnimation);
        }
        this.l = true;
        toast(getString(R.string.music_begain_scan));
        fo2.c(IPlayerCore.class).refreshLocalMusic((List) null);
    }

    public final boolean x2() {
        int i = Build.VERSION.SDK_INT;
        if ((i >= 33 ? nq.c(this, "android.permission.READ_MEDIA_AUDIO") : nq.c(this, "android.permission.READ_EXTERNAL_STORAGE")) == 0) {
            return true;
        }
        ug ugVar = this.m;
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
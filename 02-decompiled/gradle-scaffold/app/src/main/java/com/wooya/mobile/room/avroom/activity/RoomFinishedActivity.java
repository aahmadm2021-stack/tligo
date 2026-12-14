package com.wooya.mobile.room.avroom.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a0;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.room.avroom.fragment.error.RoomFinishFragment;
import com.wooya.mobile.room.presenter.frame.RoomFramePresenter;
import defpackage.gs7;
import kotlin.Metadata;

@ev2(RoomFramePresenter.class)
public final class RoomFinishedActivity extends BaseMvpActivity<w66, RoomFramePresenter> implements w66 {
    public static final /* synthetic */ int c = 0;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        nh nhVarInflate = nh.inflate(getLayoutInflater());
        nhVarInflate.getClass();
        setContentView(nhVarInflate.getRoot());
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        long longExtra = getIntent().getLongExtra("ROOM_UID", 0L);
        int intExtra = getIntent().getIntExtra("ROOM_TYPE", 0);
        RoomFinishFragment roomFinishFragment = new RoomFinishFragment();
        roomFinishFragment.setArguments(gs7.g(intExtra, "ROOM_UID", "ROOM_TYPE", longExtra));
        aVar.d(R.id.fl_content, roomFinishFragment, (String) null, 1);
        aVar.i(true, true);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
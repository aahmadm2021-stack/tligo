package com.wooya.mobile.room.avroom.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.ChatSelectBackgroundInfo;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.room.avroom.activity.CustomRoomBackgroundActivity;
import com.wooya.mobile.room.avroom.activity.RoomSelectBackgroundActivity;
import com.wooya.mobile.room.avroom.adapter.set.RoomSelectBackgroundAdapter;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.room.presenter.audio.CustomRoomBackgroundPresenter;
import defpackage.t66;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@ev2(CustomRoomBackgroundPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 */
public final class RoomSelectBackgroundActivity extends BaseMvpListActivity<RoomSelectBackgroundAdapter, t66, CustomRoomBackgroundPresenter> implements t66 {
    public static final /* synthetic */ int l = 0;
    public final ta7 i;
    public ChatSelectBackgroundInfo j;
    public final ta7 k;

    public RoomSelectBackgroundActivity() {
        final int i = 0;
        this.i = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0(this) { // from class: v1b
            public final /* synthetic */ RoomSelectBackgroundActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String stringExtra;
                int i2 = i;
                RoomSelectBackgroundActivity roomSelectBackgroundActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = RoomSelectBackgroundActivity.l;
                        Intent intent = roomSelectBackgroundActivity.getIntent();
                        return (intent == null || (stringExtra = intent.getStringExtra("BACK_PIC_INDEX")) == null) ? "0" : stringExtra;
                    default:
                        int i4 = RoomSelectBackgroundActivity.l;
                        return Long.valueOf(roomSelectBackgroundActivity.getIntent().getLongExtra("roomId", 0L));
                }
            }
        });
        final int i2 = 1;
        this.k = kotlin.a.b(new Function0(this) { // from class: v1b
            public final /* synthetic */ RoomSelectBackgroundActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String stringExtra;
                int i3 = i2;
                RoomSelectBackgroundActivity roomSelectBackgroundActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = RoomSelectBackgroundActivity.l;
                        Intent intent = roomSelectBackgroundActivity.getIntent();
                        return (intent == null || (stringExtra = intent.getStringExtra("BACK_PIC_INDEX")) == null) ? "0" : stringExtra;
                    default:
                        int i5 = RoomSelectBackgroundActivity.l;
                        return Long.valueOf(roomSelectBackgroundActivity.getIntent().getLongExtra("roomId", 0L));
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new RoomSelectBackgroundAdapter((String) this.i.getValue());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final RecyclerView.LayoutManager G1() {
        return new NoBugGridLayoutManager(this, 2);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        this.c.setOnItemClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void M1() {
        DrawableTextView drawableTextViewFindViewById = findViewById(R.id.tv_custom);
        drawableTextViewFindViewById.setVisibility(AvRoomDataManager.get().isRoomOwner() ? 0 : 8); // [ROLE-UI: Host/Master/Slave UI]
        drawableTextViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: u1b
            public final void onClick(View view) {
                int i = RoomSelectBackgroundActivity.l;
                int i2 = CustomRoomBackgroundActivity.h;
                RoomSelectBackgroundActivity roomSelectBackgroundActivity = this.a;
                e18.R(roomSelectBackgroundActivity, ((Number) roomSelectBackgroundActivity.k.getValue()).longValue());
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().c(((Number) this.k.getValue()).longValue());
    }

    @Override // defpackage.t66
    public final void a5(List list) {
        d1(list);
    }

    public final void back(View view) {
        getOnBackPressedDispatcher().c();
        super.back(view);
    }

    public final boolean handleBack() {
        ChatSelectBackgroundInfo chatSelectBackgroundInfo = this.j;
        if (chatSelectBackgroundInfo != null) {
            Intent intent = new Intent();
            intent.putExtra("SELECT_INDEX", chatSelectBackgroundInfo.id);
            intent.putExtra("SELECT_URL", chatSelectBackgroundInfo.picUrl);
            Unit unit = Unit.a;
            setResult(2, intent);
        }
        return super.handleBack();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        getMvpPresenter().c(((Number) this.k.getValue()).longValue());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean o1() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ChatSelectBackgroundInfo chatSelectBackgroundInfo;
        if (X0()) {
            return;
        }
        List data = this.c.getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (chatSelectBackgroundInfo = (ChatSelectBackgroundInfo) data.get(i)) == null) {
            return;
        }
        if (chatSelectBackgroundInfo.getItemType() != 0) {
            int i2 = CustomRoomBackgroundActivity.h;
            e18.R(this, ((Number) this.k.getValue()).longValue());
            return;
        }
        this.j = chatSelectBackgroundInfo;
        RoomSelectBackgroundAdapter roomSelectBackgroundAdapter = this.c;
        roomSelectBackgroundAdapter.getClass();
        String str = chatSelectBackgroundInfo.id;
        str.getClass();
        roomSelectBackgroundAdapter.a = str;
        roomSelectBackgroundAdapter.notifyItemRangeChanged(0, roomSelectBackgroundAdapter.getData().size());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.room_bg);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_room_seelct_background;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
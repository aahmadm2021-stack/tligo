package com.wooya.mobile.room.avroom.activity;

import com.wooya.mobile.R;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomMicStyleBean;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.room.avroom.activity.RoomSelectMicBgActivity;
import com.wooya.mobile.room.avroom.adapter.audio.MicBgSelectAdapter;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.room.presenter.audio.CustomRoomBackgroundPresenter;
import defpackage.c2b;
import defpackage.qu9;
import defpackage.t66;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;

@ev2(CustomRoomBackgroundPresenter.class)
public final class RoomSelectMicBgActivity extends BaseMvpListActivity<MicBgSelectAdapter, t66, CustomRoomBackgroundPresenter> implements t66 {
    public static final /* synthetic */ int l = 0;
    public final ta7 i = kotlin.a.a(LazyThreadSafetyMode.NONE, new qu9(this, 27));
    public RoomMicStyleBean j;
    public DrawableTextView k;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new MicBgSelectAdapter(((Number) this.i.getValue()).intValue());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final RecyclerView.LayoutManager G1() {
        return new NoBugGridLayoutManager(this, 3);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        this.c.setOnItemClickListener(this);
        this.c.setOnItemChildClickListener(this);
        GridLayoutManager layoutManager = this.h.getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? layoutManager : null;
        if (gridLayoutManager != null) {
            gridLayoutManager.setSpanSizeLookup(new c2b(this));
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void M1() {
        DrawableTextView drawableTextViewFindViewById = findViewById(R.id.tv_custom);
        this.k = drawableTextViewFindViewById;
        if (drawableTextViewFindViewById != null) {
            drawableTextViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: b2b
                public final void onClick(View view) {
                    int i = RoomSelectMicBgActivity.l;
                    RoomSelectMicBgActivity roomSelectMicBgActivity = this.a;
                    jm3 dialogManager = roomSelectMicBgActivity.getDialogManager();
                    if (dialogManager != null) {
                        dialogManager.p();
                    }
                    final CustomRoomBackgroundPresenter mvpPresenter = roomSelectMicBgActivity.getMvpPresenter();
                    RoomMicStyleBean roomMicStyleBean = roomSelectMicBgActivity.j;
                    int id = roomMicStyleBean != null ? roomMicStyleBean.getId() : 0;
                    mvpPresenter.getClass();
                    RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                    if (currentRoomInfo == null) {
                        t66 t66Var = (t66) mvpPresenter.getMvpView();
                        if (t66Var != null) {
                            t66Var.dismissDialog();
                            t66Var.toast(R.string.data_exception);
                            return;
                        }
                        return;
                    }
                    tz2 tz2Var = (tz2) mvpPresenter.a.getValue();
                    long roomId = currentRoomInfo.getRoomId();
                    HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.presenter.audio.CustomRoomBackgroundPresenter$saveMicBg$1$1
                        public final void onFailure(int i2, String str) {
                            t66 t66Var2 = (t66) mvpPresenter.getMvpView();
                            if (t66Var2 != null) {
                                t66Var2.dismissDialog();
                                t66Var2.toast(str);
                            }
                        }

                        public final void onSuccess(String str, Object obj) {
                            t66 t66Var2 = (t66) mvpPresenter.getMvpView();
                            if (t66Var2 != null) {
                                t66Var2.dismissDialog();
                                t66Var2.toast(R.string.save_success);
                                t66Var2.finish();
                            }
                        }
                    };
                    tz2Var.getClass();
                    Map defaultParams = tz2Var.getDefaultParams();
                    defaultParams.put("styleId", gs7.j(roomId, defaultParams, "roomId", id));
                    tz2Var.postRequest(UriProvider.roomLevelUseMicStyle(), defaultParams, httpRequestCallBack);
                }
            });
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        getMvpPresenter().b();
    }

    public final void back(View view) {
        getOnBackPressedDispatcher().c();
        super.back(view);
    }

    @Override // defpackage.t66
    public final void l0(List list) {
        boolean z;
        ta7 ta7Var = this.i;
        int i = 0;
        if (list != null) {
            ArrayList arrayList = new ArrayList(z42.o(list, 10));
            Iterator it = list.iterator();
            z = false;
            while (it.hasNext()) {
                RoomMicStyleBean roomMicStyleBean = (RoomMicStyleBean) it.next();
                if (roomMicStyleBean.getStatus() == 1) {
                    this.c.b = roomMicStyleBean.getId();
                    this.j = roomMicStyleBean;
                }
                if (((Number) ta7Var.getValue()).intValue() >= roomMicStyleBean.getLevel()) {
                    z = true;
                }
                arrayList.add(Unit.a);
            }
        } else {
            z = false;
        }
        if (z) {
            findViewById(R.id.tv_tip).setText(getResources().getString(R.string.room_settings_room_mic_bg_set_tip, new Object[]{String.valueOf(((Number) ta7Var.getValue()).intValue())}));
            CommonViewExtKt.setVisible(findViewById(R.id.tv_tip));
        } else {
            CommonViewExtKt.setGone(findViewById(R.id.tv_tip));
        }
        if (list != null && list.size() > 1) {
            d52.r(list, new ho6(12));
        }
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            int i2 = -1;
            for (Object obj : list) {
                int i3 = i + 1;
                if (i < 0) {
                    y42.n();
                    throw null;
                }
                RoomMicStyleBean roomMicStyleBean2 = (RoomMicStyleBean) obj;
                if (i2 != roomMicStyleBean2.getLevel()) {
                    int level = roomMicStyleBean2.getLevel();
                    RoomMicStyleBean roomMicStyleBean3 = new RoomMicStyleBean();
                    roomMicStyleBean3.setTitle(true);
                    roomMicStyleBean3.setLevel(roomMicStyleBean2.getLevel());
                    arrayList2.add(roomMicStyleBean3);
                    i2 = level;
                }
                arrayList2.add(roomMicStyleBean2);
                i = i3;
            }
        }
        d1(arrayList2);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        getMvpPresenter().b();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean o1() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomMicStyleBean roomMicStyleBean;
        if (X0()) {
            return;
        }
        List data = this.c.getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (roomMicStyleBean = (RoomMicStyleBean) data.get(i)) == null || roomMicStyleBean.getItemType() == 1) {
            return;
        }
        if (roomMicStyleBean.getLevel() > ((Number) this.i.getValue()).intValue()) {
            SingleToastUtil.showToast(R.string.room_level_face_unlock);
            return;
        }
        DrawableTextView drawableTextView = this.k;
        if (drawableTextView != null) {
            CommonViewExtKt.setVisible(drawableTextView);
        }
        RoomMicStyleBean roomMicStyleBean2 = this.j;
        if (roomMicStyleBean2 != null && roomMicStyleBean2.getId() == roomMicStyleBean.getId()) {
            this.j = null;
            MicBgSelectAdapter micBgSelectAdapter = this.c;
            micBgSelectAdapter.b = -1;
            micBgSelectAdapter.notifyItemRangeChanged(0, micBgSelectAdapter.getData().size());
            return;
        }
        this.j = roomMicStyleBean;
        MicBgSelectAdapter micBgSelectAdapter2 = this.c;
        micBgSelectAdapter2.getClass();
        micBgSelectAdapter2.b = roomMicStyleBean.getId();
        micBgSelectAdapter2.notifyItemRangeChanged(0, micBgSelectAdapter2.getData().size());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.room_settings_room_mic_bg_set);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_room_select_mic_bg;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
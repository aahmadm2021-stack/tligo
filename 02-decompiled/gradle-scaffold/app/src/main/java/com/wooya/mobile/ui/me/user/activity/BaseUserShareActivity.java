package com.wooya.mobile.ui.me.user.activity;

import android.content.Intent;
import android.os.Bundle;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_core.discover.ActivityItemBean;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailBean;
import com.tongdaxing.xchat_core.dynamic.DynamicRecentTopicBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.roomdb.AppDatabase;
import com.tongdaxing.xchat_core.share.ShareRoomCardInfo;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import defpackage.ha;
import defpackage.qc0;
import defpackage.wy0;
import defpackage.xy0;
import defpackage.zy0;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import kotlin.Metadata;

public abstract class BaseUserShareActivity extends BaseMvvmActivity {
    public static final /* synthetic */ int f = 0;
    public final h42 c = new h42(dka.a.b(ShareViewModel.class), new zy0(this, 1), new zy0(this, 0), new zy0(this, 2));
    public int d = ShareViewModel.Companion.getTYPE_ROOM();
    public final ta7 e = kotlin.a.b(new ha(this, 22));

    public final ShareViewModel X0() {
        return (ShareViewModel) this.c.getValue();
    }

    public void onCreate(Bundle bundle) {
        DynamicClubBean dynamicClubBean;
        super.onCreate(bundle);
        Intent intent = getIntent();
        ShareViewModel.Companion companion = ShareViewModel.Companion;
        int intExtra = intent.getIntExtra("shareType", companion.getTYPE_ROOM());
        this.d = intExtra;
        int i = 1;
        int i2 = 0;
        int i3 = 2;
        if (intExtra == companion.getTYPE_ACTIVITY()) {
            ActivityItemBean activityItemBean = (ActivityItemBean) JsonParser.parseJsonObject(getIntent().getStringExtra("dataJson"), ActivityItemBean.class);
            if (activityItemBean != null) {
                AppDatabase.Companion.getDatabase().localShareDao().getShareLocalInfo(activityItemBean.getLocalShareKey()).f(CoroutineThread.getRxJavaIo()).b(ls.a()).d(new ConsumerSingleObserver(new xy0(new wy0(this, i2), i), new xy0(new ih0(15), i3)));
            }
        } else {
            int i4 = 4;
            int i5 = 3;
            if (intExtra == companion.getTYPE_ROOM_CARD()) {
                Bundle extras = getIntent().getExtras();
                if (extras == null) {
                    extras = new Bundle();
                }
                ShareRoomCardInfo shareRoomCardInfo = (ShareRoomCardInfo) lff.r(extras, "data", ShareRoomCardInfo.class);
                if (shareRoomCardInfo != null) {
                    AppDatabase.Companion.getDatabase().localShareDao().getShareLocalInfo(shareRoomCardInfo.getLocalShareKey()).f(CoroutineThread.getRxJavaIo()).b(ls.a()).d(new ConsumerSingleObserver(new xy0(new wy0(this, i3), i5), new xy0(new ih0(16), i4)));
                }
            } else {
                int i6 = 5;
                if (intExtra == companion.getTYPE_DYNAMIC()) {
                    DynamicDetailBean dynamicDetailBean = (DynamicDetailBean) JsonParser.parseJsonObject(getIntent().getStringExtra("dataJson"), DynamicDetailBean.class);
                    if (dynamicDetailBean != null) {
                        AppDatabase.Companion.getDatabase().localShareDao().getShareLocalInfo(dynamicDetailBean.getLocalShareKey()).f(CoroutineThread.getRxJavaIo()).b(ls.a()).d(new ConsumerSingleObserver(new xy0(new wy0(this, i5), i6), new xy0(new ih0(17), 6)));
                    }
                } else if (intExtra == companion.getTYPE_DYNAMIC_TOPIC()) {
                    DynamicRecentTopicBean dynamicRecentTopicBean = (DynamicRecentTopicBean) JsonParser.parseJsonObject(getIntent().getStringExtra("dataJson"), DynamicRecentTopicBean.class);
                    if (dynamicRecentTopicBean != null) {
                        AppDatabase.Companion.getDatabase().localShareDao().getShareLocalInfo(dynamicRecentTopicBean.getLocalShareKey()).f(CoroutineThread.getRxJavaIo()).b(ls.a()).d(new ConsumerSingleObserver(new xy0(new wy0(this, i4), 7), new xy0(new ih0(18), 8)));
                    }
                } else if (intExtra == companion.getTYPE_CLUB_SHARE() && (dynamicClubBean = (DynamicClubBean) JsonParser.parseJsonObject(getIntent().getStringExtra("dataJson"), DynamicClubBean.class)) != null) {
                    AppDatabase.Companion.getDatabase().localShareDao().getShareLocalInfo(dynamicClubBean.getLocalShareKey()).f(CoroutineThread.getRxJavaIo()).b(ls.a()).d(new ConsumerSingleObserver(new xy0(new wy0(this, i6), 9), new xy0(new ih0(19), i2)));
                }
            }
        }
        X0().get_uiState().e(this, new qc0(i3, new wy0(this, i)));
    }
}
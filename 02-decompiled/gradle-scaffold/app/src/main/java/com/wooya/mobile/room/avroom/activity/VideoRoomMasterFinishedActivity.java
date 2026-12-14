package com.wooya.mobile.room.avroom.activity;

import android.os.Bundle;
import android.view.View;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.room.bean.LiveRoomFinishInfo;
import com.tongdaxing.xchat_core.rxnet.OkHttpManager;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity;
import com.wooya.mobile.room.presenter.frame.RoomFramePresenter;
import defpackage.ej;
import defpackage.n3e;
import defpackage.uwd;
import defpackage.y4e;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(RoomFramePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Video Live Room (Camera / Stream), Room Master / Host Perspective
 */
public final class VideoRoomMasterFinishedActivity extends BaseMvpActivity<w66, RoomFramePresenter> implements w66 {
    public static final /* synthetic */ int d = 0;
    public ej c;

    public final void T1(LiveRoomFinishInfo liveRoomFinishInfo) {
        if (liveRoomFinishInfo == null) {
            return;
        }
        ej ejVar = this.c;
        if (ejVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ejVar.f.setText(StringUtils.isNotEmpty(liveRoomFinishInfo.getLiveTime()) ? liveRoomFinishInfo.getLiveTime() : "00:00:00");
        ej ejVar2 = this.c;
        if (ejVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ejVar2.c.setText(String.valueOf(liveRoomFinishInfo.getWatchNum()));
        ej ejVar3 = this.c;
        if (ejVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ejVar3.d.setText(String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(liveRoomFinishInfo.getRedBeanNum())}, 1)));
        ej ejVar4 = this.c;
        if (ejVar4 != null) {
            ejVar4.a.setText(String.valueOf(liveRoomFinishInfo.getFansNum()));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final boolean blackStatusBar() {
        return false;
    }

    public final void onCreate(Bundle bundle) {
        ConsumerSingleObserver consumerSingleObserver;
        super.onCreate(bundle);
        ej ejVarInflate = ej.inflate(getLayoutInflater());
        ejVarInflate.getClass();
        this.c = ejVarInflate;
        setContentView(ejVarInflate.getRoot());
        long longExtra = getIntent().getLongExtra("ROOM_ID", 0L);
        long longExtra2 = getIntent().getLongExtra("ROOM_UID", 0L);
        String stringExtra = getIntent().getStringExtra("ROOM_COVER");
        final RoomFramePresenter mvpPresenter = getMvpPresenter();
        com.wooya.mobile.room.model.a aVarG = mvpPresenter.g();
        HttpRequestCallBack<LiveRoomFinishInfo> httpRequestCallBack = new HttpRequestCallBack<LiveRoomFinishInfo>() { // from class: com.wooya.mobile.room.presenter.frame.RoomFramePresenter$getLiveRoomFinishInfo$1
            public final void onFailure(int i, String str) {
                w66 mvpView = mvpPresenter.getMvpView();
                if (mvpView != null) {
                    mvpView.toast(str);
                }
            }

            public final void onSuccess(String str, Object obj) {
                LiveRoomFinishInfo liveRoomFinishInfo = (LiveRoomFinishInfo) obj;
                w66 mvpView = mvpPresenter.getMvpView();
                if (mvpView != null) {
                    mvpView.T1(liveRoomFinishInfo);
                }
            }
        };
        Map defaultParams = aVarG.getDefaultParams();
        defaultParams.put("ticket", fo2.c(IAuthCore.class).getTicket());
        defaultParams.put("roomId", String.valueOf(longExtra));
        defaultParams.put("uid", String.valueOf(longExtra2));
        OkHttpManager.getInstance().doPostRequest(UriProvider.getLiveRoomFinish(), defaultParams, httpRequestCallBack);
        if (stringExtra == null || stringExtra.length() == 0) {
            hxb cacheUserInfoByUid = fo2.c(IUserCore.class).getCacheUserInfoByUid(longExtra2);
            if (cacheUserInfoByUid != null) {
                consumerSingleObserver = new ConsumerSingleObserver(new uwd(new n3e(this, 3), 12), new uwd(new y4e(2), 13));
                cacheUserInfoByUid.d(consumerSingleObserver);
            } else {
                consumerSingleObserver = null;
            }
            addDisposable(consumerSingleObserver);
        } else {
            ej ejVar = this.c;
            if (ejVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.e(ejVar.b, stringExtra, false, 200);
        }
        ej ejVar2 = this.c;
        if (ejVar2 != null) {
            ejVar2.e.setOnClickListener(new View.OnClickListener() { // from class: n6e
                public final void onClick(View view) {
                    int i = VideoRoomMasterFinishedActivity.d;
                    this.a.finish();
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
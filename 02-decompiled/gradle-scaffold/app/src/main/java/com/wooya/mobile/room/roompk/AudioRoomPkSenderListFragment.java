package com.wooya.mobile.room.roompk;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.room.bean.roompk.AudioPkSenderBean;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.roompk.AudioRoomPkSenderListFragment;
import com.wooya.mobile.room.roompk.adapter.AudioRoomPkSenderListAdapter;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.gs7;
import defpackage.o46;
import defpackage.od0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class AudioRoomPkSenderListFragment extends BaseMvpListFragment<AudioRoomPkSenderListAdapter, o46, AudioRoomPkPresenter> implements o46, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public final ta7 f;
    public final ta7 g;
    public boolean h;

    public AudioRoomPkSenderListFragment() {
        final int i = 0;
        kotlin.a.b(new Function0(this) { // from class: if0
            public final /* synthetic */ AudioRoomPkSenderListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                AudioRoomPkSenderListFragment audioRoomPkSenderListFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = audioRoomPkSenderListFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("group") : 0);
                    case 1:
                        Bundle arguments2 = audioRoomPkSenderListFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = audioRoomPkSenderListFragment.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("otherRoomId") : 0L);
                }
            }
        });
        final int i2 = 1;
        this.f = kotlin.a.b(new Function0(this) { // from class: if0
            public final /* synthetic */ AudioRoomPkSenderListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                AudioRoomPkSenderListFragment audioRoomPkSenderListFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = audioRoomPkSenderListFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("group") : 0);
                    case 1:
                        Bundle arguments2 = audioRoomPkSenderListFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = audioRoomPkSenderListFragment.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("otherRoomId") : 0L);
                }
            }
        });
        final int i3 = 2;
        this.g = kotlin.a.b(new Function0(this) { // from class: if0
            public final /* synthetic */ AudioRoomPkSenderListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                AudioRoomPkSenderListFragment audioRoomPkSenderListFragment = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = audioRoomPkSenderListFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("group") : 0);
                    case 1:
                        Bundle arguments2 = audioRoomPkSenderListFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = audioRoomPkSenderListFragment.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("otherRoomId") : 0L);
                }
            }
        });
    }

    public final BaseQuickAdapter W6() {
        AudioRoomPkSenderListAdapter audioRoomPkSenderListAdapter = new AudioRoomPkSenderListAdapter();
        audioRoomPkSenderListAdapter.setOnItemChildClickListener(this);
        audioRoomPkSenderListAdapter.setOnItemClickListener(this);
        return audioRoomPkSenderListAdapter;
    }

    public final void Y6() {
        f7();
    }

    public final void c7() {
        f7();
    }

    public final void d7() {
        f7();
    }

    @Override // defpackage.o46
    public final void f5(List list) {
        T6(list);
        if (((AudioRoomPkSenderListAdapter) ((BaseMvpListFragment) this).c).getData().size() >= 50) {
            ((AudioRoomPkSenderListAdapter) ((BaseMvpListFragment) this).c).loadMoreEnd(true);
        }
    }

    public final void f7() {
        final AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
        long jLongValue = ((Number) this.f.getValue()).longValue();
        long jLongValue2 = ((Number) this.g.getValue()).longValue();
        int i = ((BaseMvpListFragment) this).e;
        od0 od0Var = mvpPresenter.a;
        HttpRequestCallBack<List<? extends AudioPkSenderBean>> httpRequestCallBack = new HttpRequestCallBack<List<? extends AudioPkSenderBean>>() { // from class: com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter$audioRoomPkSendersList$1
            public final void onFailure(int i2, String str) {
                str.getClass();
                AudioRoomPkPresenter audioRoomPkPresenter = mvpPresenter;
                o46 o46Var = (o46) audioRoomPkPresenter.getMvpView();
                if (o46Var != null) {
                    o46Var.dismissDialog();
                }
                o46 o46Var2 = (o46) audioRoomPkPresenter.getMvpView();
                if (o46Var2 != null) {
                    o46Var2.f5(null);
                }
            }

            public final void onSuccess(String str, Object obj) {
                List list = (List) obj;
                AudioRoomPkPresenter audioRoomPkPresenter = mvpPresenter;
                o46 o46Var = (o46) audioRoomPkPresenter.getMvpView();
                if (o46Var != null) {
                    o46Var.dismissDialog();
                }
                o46 o46Var2 = (o46) audioRoomPkPresenter.getMvpView();
                if (o46Var2 != null) {
                    o46Var2.f5(list);
                }
            }
        };
        Map defaultParams = od0Var.getDefaultParams();
        defaultParams.put("roomId", String.valueOf(jLongValue));
        tbc.l(i, "pageNo", gs7.j(jLongValue2, defaultParams, "otherRoomId", i), "pageNum", defaultParams);
        defaultParams.put("pageSize", "10");
        od0Var.getRequest(UriProvider.audioRoomPkSendersList(), defaultParams, httpRequestCallBack);
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AudioPkSenderBean audioPkSenderBean;
        List data = ((AudioRoomPkSenderListAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (audioPkSenderBean = (AudioPkSenderBean) data.get(i)) == null) {
            return;
        }
        int i2 = UserInfoActivity.x;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        rv1.K(contextRequireContext, audioPkSenderBean.uid);
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.h) {
            return;
        }
        this.h = true;
        f7();
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }
}
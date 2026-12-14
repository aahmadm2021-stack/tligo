package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBinderMapperImpl;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.imageview.ShapeableImageView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.room.bean.roompk.AudioPkQuizUserBean;
import com.tongdaxing.xchat_core.room.bean.roompk.AudioPkQuizUserListBean;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.avroom.widget.rank.MarqueeTextView;
import com.wooya.mobile.room.roompk.AudioRoomPkQuizRankListFragment;
import com.wooya.mobile.room.roompk.adapter.AudioRoomPkQuizUserListAdapter;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.gs7;
import defpackage.o46;
import defpackage.od0;
import defpackage.pj3;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class AudioRoomPkQuizRankListFragment extends BaseMvpListFragment<AudioRoomPkQuizUserListAdapter, o46, AudioRoomPkPresenter> implements o46, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public pj3 f;
    public final ta7 g;
    public final ta7 h;
    public boolean i;

    public AudioRoomPkQuizRankListFragment() {
        final int i = 0;
        this.g = kotlin.a.b(new Function0(this) { // from class: ue0
            public final /* synthetic */ AudioRoomPkQuizRankListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                AudioRoomPkQuizRankListFragment audioRoomPkQuizRankListFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = audioRoomPkQuizRankListFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("pkId") : 0);
                    default:
                        Bundle arguments2 = audioRoomPkQuizRankListFragment.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isLeft") : true);
                }
            }
        });
        final int i2 = 1;
        this.h = kotlin.a.b(new Function0(this) { // from class: ue0
            public final /* synthetic */ AudioRoomPkQuizRankListFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                AudioRoomPkQuizRankListFragment audioRoomPkQuizRankListFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = audioRoomPkQuizRankListFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("pkId") : 0);
                    default:
                        Bundle arguments2 = audioRoomPkQuizRankListFragment.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("isLeft") : true);
                }
            }
        });
    }

    public final BaseQuickAdapter W6() {
        AudioRoomPkQuizUserListAdapter audioRoomPkQuizUserListAdapter = new AudioRoomPkQuizUserListAdapter();
        audioRoomPkQuizUserListAdapter.setOnItemChildClickListener(this);
        audioRoomPkQuizUserListAdapter.setOnItemClickListener(this);
        return audioRoomPkQuizUserListAdapter;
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

    public final void f7() {
        final AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
        int iIntValue = ((Number) this.g.getValue()).intValue();
        int i = ((Boolean) this.h.getValue()).booleanValue() ? 1 : 2;
        int i2 = ((BaseMvpListFragment) this).e;
        od0 od0Var = mvpPresenter.a;
        HttpRequestCallBack<AudioPkQuizUserListBean> httpRequestCallBack = new HttpRequestCallBack<AudioPkQuizUserListBean>() { // from class: com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter$audioRoomPkSendersList$2
            public final void onFailure(int i3, String str) {
                str.getClass();
                AudioRoomPkPresenter audioRoomPkPresenter = mvpPresenter;
                o46 o46Var = (o46) audioRoomPkPresenter.getMvpView();
                if (o46Var != null) {
                    o46Var.dismissDialog();
                }
                o46 o46Var2 = (o46) audioRoomPkPresenter.getMvpView();
                if (o46Var2 != null) {
                    o46Var2.x6(null);
                }
            }

            public final void onSuccess(String str, Object obj) {
                AudioPkQuizUserListBean audioPkQuizUserListBean = (AudioPkQuizUserListBean) obj;
                AudioRoomPkPresenter audioRoomPkPresenter = mvpPresenter;
                o46 o46Var = (o46) audioRoomPkPresenter.getMvpView();
                if (o46Var != null) {
                    o46Var.dismissDialog();
                }
                o46 o46Var2 = (o46) audioRoomPkPresenter.getMvpView();
                if (o46Var2 != null) {
                    o46Var2.x6(audioPkQuizUserListBean);
                }
            }
        };
        Map defaultParams = od0Var.getDefaultParams();
        gs7.o(iIntValue, defaultParams, "pkId", i, "type");
        gs7.o(i2, defaultParams, "pageNo", i2, "pageNum");
        defaultParams.put("pageSize", "10");
        od0Var.postRequest(UriProvider.roomPkPredictedPlayRank(), defaultParams, httpRequestCallBack);
    }

    public final int getNoDataLayoutId() {
        return R.layout.fragment_audio_pk_quiz_no_data;
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = pj3.j;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        pj3 pj3Var = (pj3) hbe.inflateInternal(layoutInflater, R.layout.dialog_audio_room_pk_quiz_rank_list, viewGroup, false, (Object) null);
        pj3Var.getClass();
        this.f = pj3Var;
        if (pj3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        View root = pj3Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AudioPkQuizUserBean audioPkQuizUserBean;
        List data = ((AudioRoomPkQuizUserListAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (audioPkQuizUserBean = (AudioPkQuizUserBean) data.get(i)) == null) {
            return;
        }
        int i2 = UserInfoActivity.x;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        rv1.K(contextRequireContext, audioPkQuizUserBean.getUid());
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.i) {
            return;
        }
        this.i = true;
        f7();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0111  */
    /* JADX WARN: Code duplicated, block: B:55:0x011a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0123  */
    /* JADX WARN: Code duplicated, block: B:58:0x0129  */
    /* JADX WARN: Code duplicated, block: B:60:0x012d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0131  */
    /* JADX WARN: Code duplicated, block: B:64:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0137  */
    /* JADX WARN: Code duplicated, block: B:67:0x0140  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149  */
    /* JADX WARN: Code duplicated, block: B:70:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0153  */
    /* JADX WARN: Code duplicated, block: B:74:0x0157  */
    @Override // defpackage.o46
    public final void x6(AudioPkQuizUserListBean audioPkQuizUserListBean) {
        boolean inPlay;
        pj3 pj3Var;
        pj3 pj3Var2;
        pj3 pj3Var3;
        pj3 pj3Var4;
        pj3 pj3Var5;
        String strValueOf;
        if (((BaseMvpListFragment) this).e == 1 && audioPkQuizUserListBean != null) {
            if (audioPkQuizUserListBean.getMyself() != null) {
                AudioPkQuizUserBean myself = audioPkQuizUserListBean.getMyself();
                myself.getClass();
                if (myself.getScore() > 0) {
                    pj3 pj3Var6 = this.f;
                    if (pj3Var6 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    TextView textView = pj3Var6.f;
                    AudioPkQuizUserBean myself2 = audioPkQuizUserListBean.getMyself();
                    myself2.getClass();
                    if (myself2.getRank() > 99) {
                        strValueOf = "99+";
                    } else {
                        AudioPkQuizUserBean myself3 = audioPkQuizUserListBean.getMyself();
                        myself3.getClass();
                        strValueOf = String.valueOf(myself3.getRank());
                    }
                    textView.setText(strValueOf);
                    pj3 pj3Var7 = this.f;
                    if (pj3Var7 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    ShapeableImageView shapeableImageView = pj3Var7.b;
                    AudioPkQuizUserBean myself4 = audioPkQuizUserListBean.getMyself();
                    myself4.getClass();
                    com.tongdaxing.erban.libcommon.glide.a.g(shapeableImageView, myself4.getUserHead(), false, 0, 6);
                    pj3 pj3Var8 = this.f;
                    if (pj3Var8 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    TextView textView2 = pj3Var8.e;
                    BasicConfig basicConfig = BasicConfig.INSTANCE;
                    AudioPkQuizUserBean myself5 = audioPkQuizUserListBean.getMyself();
                    myself5.getClass();
                    textView2.setText(basicConfig.getStringFromId(R.string.me_user_id, new Object[]{Long.valueOf(myself5.getErbanNo())}));
                    pj3 pj3Var9 = this.f;
                    if (pj3Var9 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    MarqueeTextView marqueeTextView = pj3Var9.g;
                    AudioPkQuizUserBean myself6 = audioPkQuizUserListBean.getMyself();
                    myself6.getClass();
                    marqueeTextView.setText(myself6.getUserName());
                    pj3 pj3Var10 = this.f;
                    if (pj3Var10 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    AppCompatImageView appCompatImageView = pj3Var10.d;
                    AudioPkQuizUserBean myself7 = audioPkQuizUserListBean.getMyself();
                    myself7.getClass();
                    ImgExtKt.loadLevel(appCompatImageView, myself7.getRichLevelPic());
                    pj3 pj3Var11 = this.f;
                    if (pj3Var11 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    TextView textView3 = pj3Var11.i;
                    AudioPkQuizUserBean myself8 = audioPkQuizUserListBean.getMyself();
                    myself8.getClass();
                    textView3.setText(String.valueOf(myself8.getScore()));
                    pj3 pj3Var12 = this.f;
                    if (pj3Var12 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(pj3Var12.a);
                    pj3 pj3Var13 = this.f;
                    if (pj3Var13 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(pj3Var13.h);
                    pj3 pj3Var14 = this.f;
                    if (pj3Var14 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(pj3Var14.c);
                } else {
                    inPlay = audioPkQuizUserListBean.getInPlay();
                    pj3Var = this.f;
                    if (inPlay) {
                        if (pj3Var != null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.setGone(pj3Var.a);
                        pj3Var2 = this.f;
                        if (pj3Var2 != null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.setGone(pj3Var2.h);
                        pj3Var3 = this.f;
                        if (pj3Var3 != null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.setGone(pj3Var3.c);
                    } else {
                        if (pj3Var != null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.setGone(pj3Var.a);
                        pj3Var4 = this.f;
                        if (pj3Var4 != null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.setVisible(pj3Var4.h);
                        pj3Var5 = this.f;
                        if (pj3Var5 != null) {
                            Intrinsics.h("binding");
                            throw null;
                        }
                        CommonViewExtKt.setVisible(pj3Var5.c);
                    }
                }
            } else {
                inPlay = audioPkQuizUserListBean.getInPlay();
                pj3Var = this.f;
                if (inPlay) {
                    if (pj3Var != null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(pj3Var.a);
                    pj3Var4 = this.f;
                    if (pj3Var4 != null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(pj3Var4.h);
                    pj3Var5 = this.f;
                    if (pj3Var5 != null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(pj3Var5.c);
                } else {
                    if (pj3Var != null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(pj3Var.a);
                    pj3Var2 = this.f;
                    if (pj3Var2 != null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(pj3Var2.h);
                    pj3Var3 = this.f;
                    if (pj3Var3 != null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(pj3Var3.c);
                }
            }
        }
        S6(getString(R.string.audio_pk_quiz_rank_empty), R.mipmap.ic_audio_pk_quiz_rank_empty, audioPkQuizUserListBean != null ? audioPkQuizUserListBean.getRanks() : null);
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }
}
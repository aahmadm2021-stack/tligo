package com.wooya.mobile.room.avroom.fragment.error;

import com.wooya.mobile.R;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.room.bean.RecommendRoomBean;
import com.tongdaxing.xchat_core.room.bean.RecommendRoomListBean;
import com.tongdaxing.xchat_core.room.bean.RoomClosedInfo;
import com.tongdaxing.xchat_core.rxnet.OkHttpManager;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.room.avroom.activity.RoomFinishedActivity;
import com.wooya.mobile.room.avroom.adapter.video.ExitRecommendRoomAdapter;
import com.wooya.mobile.room.avroom.fragment.error.RoomFinishFragment;
import com.wooya.mobile.room.presenter.frame.RoomFramePresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.cva;
import defpackage.gf5;
import defpackage.gs7;
import defpackage.mxa;
import defpackage.wq0;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

@ev2(RoomFramePresenter.class)
public final class RoomFinishFragment extends BaseMvpFragment<w66, RoomFramePresenter> implements w66, BaseQuickAdapter.OnItemClickListener {
    public gf5 a;
    public long b;
    public long c;
    public long d;
    public boolean e;
    public final ta7 f = a.a(LazyThreadSafetyMode.NONE, new cva(10));

    public final void P3(boolean z) {
        if (z) {
            SingleToastUtil.showToast(R.string.attention_success_tip);
        } else {
            SingleToastUtil.showToast(R.string.cancel_attention_success);
        }
        R6(z);
    }

    public final void R6(boolean z) {
        this.e = z;
        gf5 gf5Var = this.a;
        if (gf5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        gf5Var.c.setText(getString(z ? R.string.has_attention : R.string.attention));
        gf5 gf5Var2 = this.a;
        if (gf5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        gf5Var2.c.setBackgroundResource(z ? R.mipmap.icon_finish_attentions_already : R.drawable.bg_room_video_finish_btn);
        gf5 gf5Var3 = this.a;
        if (gf5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        gf5Var3.c.setTextColor(z ? -162700 : -1);
        Drawable drawable = z ? requireContext().getDrawable(R.mipmap.ic_room_video_finsih_follow) : requireContext().getDrawable(R.mipmap.ic_room_video_finsih_unfollow);
        gf5 gf5Var4 = this.a;
        if (gf5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int layoutDirection = gf5Var4.c.getLayoutDirection();
        gf5 gf5Var5 = this.a;
        if (layoutDirection == 1) {
            if (gf5Var5 != null) {
                gf5Var5.c.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        if (gf5Var5 != null) {
            gf5Var5.c.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void S6(boolean z) {
        final RoomFramePresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.g().m(this.c, z, 0, 6, new HttpRequestCallBack<RecommendRoomListBean>() { // from class: com.wooya.mobile.room.presenter.frame.RoomFramePresenter$getRecommendRoomList$1
            public final void onFailure(int i, String str) {
                str.getClass();
                w66 mvpView = mvpPresenter.getMvpView();
                if (mvpView != null) {
                    mvpView.j((List) null);
                }
            }

            public final void onSuccess(String str, Object obj) {
                RecommendRoomListBean recommendRoomListBean = (RecommendRoomListBean) obj;
                str.getClass();
                w66 mvpView = mvpPresenter.getMvpView();
                if (mvpView != null) {
                    mvpView.j(recommendRoomListBean != null ? recommendRoomListBean.getRooms() : null);
                }
            }
        });
    }

    public final void g3(RoomClosedInfo roomClosedInfo) {
        if (roomClosedInfo == null) {
            finish();
            return;
        }
        this.b = roomClosedInfo.getUid();
        this.d = roomClosedInfo.getRoomId();
        this.c = roomClosedInfo.getRoomId();
        gf5 gf5Var = this.a;
        if (gf5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.g(gf5Var.a, roomClosedInfo.getAvater(), false, 0, 6);
        R6(roomClosedInfo.isAttentions());
        S6(false);
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final void j(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gf5 gf5Var = this.a;
        if (gf5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        gf5Var.h.setVisibility(0);
        ((ExitRecommendRoomAdapter) this.f.getValue()).setNewData(list);
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = gf5.j;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        gf5 gf5Var = (gf5) hbe.inflateInternal(layoutInflater, R.layout.fragment_room_error_finish, viewGroup, false, (Object) null);
        gf5Var.getClass();
        this.a = gf5Var;
        if (gf5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        View root = gf5Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RecommendRoomBean recommendRoomBean;
        List data = ((ExitRecommendRoomAdapter) this.f.getValue()).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (recommendRoomBean = (RecommendRoomBean) data.get(i)) == null) {
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_the_recommended_live_broadcast_room_v1630);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        mxa.o(contextRequireContext, recommendRoomBean.getUid(), recommendRoomBean.getRoomType(), recommendRoomBean.getRoomHead(), 0, 112);
        if (getActivity() instanceof RoomFinishedActivity) {
            finish();
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        long j = arguments != null ? arguments.getLong("ROOM_UID", 0L) : 0L;
        Bundle arguments2 = getArguments();
        int i = arguments2 != null ? arguments2.getInt("ROOM_TYPE", 0) : 0;
        gf5 gf5Var = this.a;
        if (gf5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        NestedScrollView nestedScrollView = gf5Var.e;
        nestedScrollView.s(0 - nestedScrollView.getScrollX(), 20 - nestedScrollView.getScrollY(), false);
        gf5 gf5Var2 = this.a;
        if (gf5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView recyclerView = gf5Var2.g;
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        ta7 ta7Var = this.f;
        recyclerView.setAdapter((ExitRecommendRoomAdapter) ta7Var.getValue());
        recyclerView.setFocusableInTouchMode(false);
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new wq0((int) (n10.O(recyclerView.getContext()) - requireContext().getResources().getDimension(R.dimen.dp_28)), recyclerView.getResources().getDimension(R.dimen.dp_109), 0.0f));
        final RoomFramePresenter mvpPresenter = getMvpPresenter();
        com.wooya.mobile.room.model.a aVarG = mvpPresenter.g();
        HttpRequestCallBack<RoomClosedInfo> httpRequestCallBack = new HttpRequestCallBack<RoomClosedInfo>() { // from class: com.wooya.mobile.room.presenter.frame.RoomFramePresenter$requestRoomGuestFinishInfo$1
            public final void onFailure(int i2, String str) {
                w66 mvpView = mvpPresenter.getMvpView();
                if (mvpView != null) {
                    mvpView.g3((RoomClosedInfo) null);
                }
            }

            public final void onSuccess(String str, Object obj) {
                RoomClosedInfo roomClosedInfo = (RoomClosedInfo) obj;
                w66 mvpView = mvpPresenter.getMvpView();
                if (mvpView != null) {
                    mvpView.g3(roomClosedInfo);
                }
            }
        };
        Map defaultParams = aVarG.getDefaultParams();
        defaultParams.put("roomType", gs7.j(j, defaultParams, "roomUid", i));
        OkHttpManager.getInstance().getRequest(UriProvider.getClosedInfo(), defaultParams, httpRequestCallBack);
        ((ExitRecommendRoomAdapter) ta7Var.getValue()).setOnItemClickListener(this);
        gf5 gf5Var3 = this.a;
        if (gf5Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        gf5Var3.c.setOnClickListener(new View.OnClickListener() { // from class: dxa
            public final void onClick(View view2) {
                RoomFinishFragment roomFinishFragment = this.a;
                long j2 = roomFinishFragment.d;
                if (j2 <= 0) {
                    wt6.Y("RoomFinishedActivity", zk3.k(j2, "doAttentionRoom : "), new long[]{701});
                    return;
                }
                if (!roomFinishFragment.e) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Live_broadcast_end_page_Follow_v1630);
                }
                if (roomFinishFragment.e) {
                    final RoomFramePresenter mvpPresenter2 = roomFinishFragment.getMvpPresenter();
                    long j3 = roomFinishFragment.d;
                    com.wooya.mobile.room.model.a aVarG2 = mvpPresenter2.g();
                    HttpRequestCallBack<Object> httpRequestCallBack2 = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.presenter.frame.RoomFramePresenter$deleteAttention$1
                        public final void onFailure(int i2, String str) {
                            w66 mvpView = mvpPresenter2.getMvpView();
                            if (mvpView != null) {
                                mvpView.toast(str);
                            }
                        }

                        public final void onSuccess(String str, Object obj) {
                            w66 mvpView = mvpPresenter2.getMvpView();
                            if (mvpView != null) {
                                mvpView.P3(false);
                            }
                        }
                    };
                    Map defaultParams2 = aVarG2.getDefaultParams();
                    defaultParams2.put("roomId", String.valueOf(j3));
                    aVarG2.postRequest(UriProvider.deleteAttention(), defaultParams2, httpRequestCallBack2);
                    return;
                }
                final RoomFramePresenter mvpPresenter3 = roomFinishFragment.getMvpPresenter();
                long j4 = roomFinishFragment.d;
                com.wooya.mobile.room.model.a aVarG3 = mvpPresenter3.g();
                HttpRequestCallBack<Object> httpRequestCallBack3 = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.room.presenter.frame.RoomFramePresenter$roomAttention$1
                    public final void onFailure(int i2, String str) {
                        w66 mvpView = mvpPresenter3.getMvpView();
                        if (mvpView != null) {
                            mvpView.toast(str);
                        }
                    }

                    public final void onSuccess(String str, Object obj) {
                        w66 mvpView = mvpPresenter3.getMvpView();
                        if (mvpView != null) {
                            mvpView.P3(true);
                        }
                    }
                };
                Map defaultParams3 = aVarG3.getDefaultParams();
                defaultParams3.put("roomId", String.valueOf(j4));
                aVarG3.postRequest(UriProvider.roomAttention(), defaultParams3, httpRequestCallBack3);
            }
        });
        gf5 gf5Var4 = this.a;
        if (gf5Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        gf5Var4.f.setOnClickListener(new View.OnClickListener() { // from class: exa
            public final void onClick(View view2) {
                RoomFinishFragment roomFinishFragment = this.a;
                if (roomFinishFragment.b > 0) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Live_broadcast_end_page_Visit_home_page_v1630);
                    Context contextRequireContext = roomFinishFragment.requireContext();
                    long j2 = roomFinishFragment.b;
                    int i2 = UserInfoActivity.x;
                    rv1.K(contextRequireContext, j2);
                }
                roomFinishFragment.finish();
            }
        });
        gf5 gf5Var5 = this.a;
        if (gf5Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        gf5Var5.b.setOnClickListener(new View.OnClickListener() { // from class: fxa
            public final void onClick(View view2) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Live_broadcast_end_page_Close_v1630);
                this.a.finish();
            }
        });
        gf5 gf5Var6 = this.a;
        if (gf5Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        gf5Var6.d.setOnClickListener(new View.OnClickListener() { // from class: gxa
            public final void onClick(View view2) {
                this.a.S6(true);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_change_a_batch_of_live_broadcast_rooms_v1630);
            }
        });
        gf5 gf5Var7 = this.a;
        if (gf5Var7 != null) {
            gf5Var7.i.setOnClickListener(new View.OnClickListener() { // from class: hxa
                public final void onClick(View view2) {
                    this.a.S6(true);
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_change_a_batch_of_live_broadcast_rooms_v1630);
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}
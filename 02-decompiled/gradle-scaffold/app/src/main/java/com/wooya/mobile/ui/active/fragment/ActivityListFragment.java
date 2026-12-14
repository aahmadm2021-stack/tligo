package com.wooya.mobile.ui.active.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.basebean.ResponseListBean;
import com.tongdaxing.xchat_core.discover.ActivityItemBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.active.activity.ActivityCreateActivity;
import com.wooya.mobile.ui.active.activity.ActivityDetailActivity;
import com.wooya.mobile.ui.active.adapter.ActivityListItemAdapter;
import com.wooya.mobile.ui.active.fragment.ActivityListFragment;
import com.wooya.mobile.ui.active.presenter.ActivityPresenter;
import com.wooya.mobile.ui.active.presenter.ActivityPresenter$getActivityList$1;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import defpackage.j46;
import defpackage.kc9;
import defpackage.mxa;
import defpackage.u;
import defpackage.xe;
import defpackage.ye;
import defpackage.yp2;
import defpackage.ze;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

@ev2(ActivityPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId
 */
public final class ActivityListFragment extends BaseMvpListFragment<ActivityListItemAdapter, j46, ActivityPresenter> implements j46, kc9, BaseQuickAdapter.OnItemChildClickListener {
    public int f = 1;
    public boolean g;
    public View h;
    public RecyclerView i;

    public final BaseQuickAdapter W6() {
        ActivityListItemAdapter activityListItemAdapter = new ActivityListItemAdapter();
        activityListItemAdapter.setOnItemClickListener(new xe(activityListItemAdapter, this, 0));
        activityListItemAdapter.setOnItemChildClickListener(this);
        return activityListItemAdapter;
    }

    public final RecyclerView.LayoutManager Z6() {
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        return new NoBugLinearLayoutManager(context, 1);
    }

    @Override // defpackage.j46
    public final void a3(List list) {
        if (list == null || list.isEmpty()) {
            S6(getResources().getString(R.string.activity_list_empty_no_sub), R.mipmap.ic_list_data_empty, list);
            View view = this.h;
            if (view != null) {
                CommonViewExtKt.setGone(view);
                return;
            }
            return;
        }
        CommonViewExtKt.setGone(((BaseMvpListFragment) this).b);
        View view2 = this.h;
        if (view2 != null) {
            CommonViewExtKt.setVisible(view2);
        }
        if (list.size() > 3) {
            list = list.subList(0, 3);
        }
        ArrayList arrayList = new ArrayList(z42.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ActivityItemBean) it.next()).setViewItemType(1);
            arrayList.add(Unit.a);
        }
        RecyclerView recyclerView = this.i;
        RecyclerView.Adapter adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        ActivityListItemAdapter activityListItemAdapter = adapter instanceof ActivityListItemAdapter ? (ActivityListItemAdapter) adapter : null;
        if (activityListItemAdapter != null) {
            activityListItemAdapter.setNewData(list);
        }
    }

    public final void c7() {
        ActivityPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.a.f(this.f, 1, new ActivityPresenter$getActivityList$1(mvpPresenter));
    }

    public final void e7(boolean z) {
        if (z) {
            ActivityPresenter mvpPresenter = getMvpPresenter();
            mvpPresenter.a.f(this.f, 1, new ActivityPresenter$getActivityList$1(mvpPresenter));
        } else {
            ActivityPresenter mvpPresenter2 = getMvpPresenter();
            mvpPresenter2.a.f(this.f, ((BaseMvpListFragment) this).e, new ActivityPresenter$getActivityList$1(mvpPresenter2));
        }
    }

    public final void f7() {
        if (uhf.w(requireContext(), new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"})) {
            g7();
        } else {
            checkPermission(new ye(this), R.string.ask_again, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"});
        }
    }

    public final void g7() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null || !currentRoomInfo.isAudioLiveRoom()) {
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            mxa.d(contextRequireContext, getMvpPresenter().getCurrentUserId(), 6, UiStateKt.toastDefault, false, UiStateKt.toastDefault, UiStateKt.toastDefault, false, 0, 0, 0, null, null, false, null, 32256);
        } else {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.m(getString(R.string.audio_minimize_open_live_preview_tips), true, new ye(this));
            }
        }
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_activity_list;
    }

    public final void onCreate(Bundle bundle) {
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onCreate(bundle);
        AppViewModel viewModel = BaseApplication.INSTANCE.getViewModel(AppViewModel.class);
        final int i = 0;
        final int i2 = 1;
        viewModel.getActivitySub().e(this, new u(i2, new Function1(this) { // from class: we
            public final /* synthetic */ ActivityListFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i3 = i;
                int i4 = 0;
                ActivityListFragment activityListFragment = this.b;
                Integer num = (Integer) obj;
                switch (i3) {
                    case 0:
                        List data = ((BaseMvpListFragment) activityListFragment).c.getData();
                        data.getClass();
                        for (Object obj2 : data) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                y42.n();
                                throw null;
                            }
                            ActivityItemBean activityItemBean = (ActivityItemBean) obj2;
                            int id = activityItemBean.getId();
                            if (num != null && id == num.intValue()) {
                                activityItemBean.setSubscribe(true);
                                ((BaseMvpListFragment) activityListFragment).c.notifyItemChanged(i4);
                            }
                            i4 = i5;
                        }
                        return Unit.a;
                    default:
                        List data2 = ((BaseMvpListFragment) activityListFragment).c.getData();
                        data2.getClass();
                        int i6 = 0;
                        for (Object obj3 : data2) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                y42.n();
                                throw null;
                            }
                            ActivityItemBean activityItemBean2 = (ActivityItemBean) obj3;
                            int id2 = activityItemBean2.getId();
                            if (num != null && id2 == num.intValue()) {
                                activityItemBean2.setSubscribe(false);
                                ((BaseMvpListFragment) activityListFragment).c.notifyItemChanged(i6);
                            }
                            i6 = i7;
                        }
                        return Unit.a;
                }
            }
        }));
        viewModel.getActivityDisSub().e(this, new u(i2, new Function1(this) { // from class: we
            public final /* synthetic */ ActivityListFragment b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i3 = i2;
                int i4 = 0;
                ActivityListFragment activityListFragment = this.b;
                Integer num = (Integer) obj;
                switch (i3) {
                    case 0:
                        List data = ((BaseMvpListFragment) activityListFragment).c.getData();
                        data.getClass();
                        for (Object obj2 : data) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                y42.n();
                                throw null;
                            }
                            ActivityItemBean activityItemBean = (ActivityItemBean) obj2;
                            int id = activityItemBean.getId();
                            if (num != null && id == num.intValue()) {
                                activityItemBean.setSubscribe(true);
                                ((BaseMvpListFragment) activityListFragment).c.notifyItemChanged(i4);
                            }
                            i4 = i5;
                        }
                        return Unit.a;
                    default:
                        List data2 = ((BaseMvpListFragment) activityListFragment).c.getData();
                        data2.getClass();
                        int i6 = 0;
                        for (Object obj3 : data2) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                y42.n();
                                throw null;
                            }
                            ActivityItemBean activityItemBean2 = (ActivityItemBean) obj3;
                            int id2 = activityItemBean2.getId();
                            if (num != null && id2 == num.intValue()) {
                                activityItemBean2.setSubscribe(false);
                                ((BaseMvpListFragment) activityListFragment).c.notifyItemChanged(i6);
                            }
                            i6 = i7;
                        }
                        return Unit.a;
                }
            }
        }));
    }

    public final void onDestroyView() {
        yp2 yp2Var = yp2.a;
        yp2.b.remove(this);
        super.onDestroyView();
    }

    public final void onInitArguments(Bundle bundle) {
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onInitArguments(bundle);
        Bundle arguments = getArguments();
        this.f = arguments != null ? arguments.getInt("type") : 1;
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data;
        view.getClass();
        Object objN = (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null) ? null : CollectionsKt.N(i, data);
        ActivityItemBean activityItemBean = objN instanceof ActivityItemBean ? (ActivityItemBean) objN : null;
        if (activityItemBean == null) {
            return;
        }
        int id = view.getId();
        if (id == R.id.iv_avatar || id == R.id.tv_nick || id == R.id.iv_country || id == R.id.tv_id) {
            ActivityItemBean activityItemBean2 = activityItemBean;
            int i2 = UserInfoActivity.x;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            rv1.K(contextRequireContext, activityItemBean2.getUid());
            return;
        }
        if (id == R.id.bt_sub) {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.p();
            }
            getMvpPresenter().a(activityItemBean.getId(), 1);
            if (((BaseMvpListFragment) this).c.getData().isEmpty()) {
                u6(y42.d(new ActivityItemBean[]{activityItemBean}));
            }
            int i3 = this.f;
            if (i3 == 4) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click__My_Activity_subscription_activities_1490);
                return;
            } else {
                if (i3 == 1) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click__Activity_subscription_activities_1490);
                    return;
                }
                return;
            }
        }
        if (id == R.id.bt_has_sub) {
            jm3 dialogManager2 = getDialogManager();
            if (dialogManager2 != null) {
                dialogManager2.m(getResources().getString(R.string.activty_dialog_cancel_sub), true, new zlc(8, this, activityItemBean));
                return;
            }
            return;
        }
        if (id == R.id.bt_join) {
            if (getMvpPresenter().isMyself(activityItemBean.getUid())) {
                f7();
                return;
            }
            if (activityItemBean.getRoomType() == 0) {
                SingleToastUtil.showToast(R.string.activty_join_error_not_live);
                return;
            }
            ActivityItemBean activityItemBean3 = activityItemBean;
            Context contextRequireContext2 = requireContext();
            contextRequireContext2.getClass();
            long uid = activityItemBean3.getUid();
            int roomType = activityItemBean3.getRoomType();
            String avatar = activityItemBean3.getAvatar();
            if (avatar == null) {
                avatar = UiStateKt.toastDefault;
            }
            mxa.f(contextRequireContext2, uid, roomType, avatar, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_USERPAGER());
            return;
        }
        ActivityItemBean activityItemBean4 = activityItemBean;
        if (id == R.id.bt_my_state) {
            int status = activityItemBean4.getStatus();
            ActivityItemBean.Companion companion = ActivityItemBean.Companion;
            if (status == companion.getMY_STATE_DEFAILT()) {
                int i4 = ActivityCreateActivity.f;
                Context contextRequireContext3 = requireContext();
                contextRequireContext3.getClass();
                jkf.j(activityItemBean4.getId(), activityItemBean4.getTimeZone(), activityItemBean4.getConfigId(), activityItemBean4.getBeginTime(), contextRequireContext3, activityItemBean4.getActName(), activityItemBean4.getActDesc(), activityItemBean4.getPicUrl());
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click__My_Activity_edit_1490);
                return;
            }
            if (status == companion.getMY_STATE_SUCCESS()) {
                int actStatus = activityItemBean4.getActStatus();
                if (actStatus == companion.getACT_STATE_ING()) {
                    f7();
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click__My_Activity_enter_1490);
                    return;
                } else if (actStatus == companion.getACT_STATE_END()) {
                    int i5 = ActivityCreateActivity.f;
                    Context contextRequireContext4 = requireContext();
                    contextRequireContext4.getClass();
                    jkf.k(activityItemBean4.getTimeZone(), activityItemBean4.getConfigId(), 130, 0L, contextRequireContext4, activityItemBean4.getActName(), activityItemBean4.getActDesc(), activityItemBean4.getPicUrl());
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click__My_Activity_My_Creation_post_again_1490);
                    return;
                }
            } else if (status == companion.getMY_STATE_FAIL()) {
                int i6 = ActivityCreateActivity.f;
                Context contextRequireContext5 = requireContext();
                contextRequireContext5.getClass();
                jkf.k(activityItemBean4.getTimeZone(), activityItemBean4.getConfigId(), 2, activityItemBean4.getBeginTime(), contextRequireContext5, activityItemBean4.getActName(), activityItemBean4.getActDesc(), activityItemBean4.getPicUrl());
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click__My_Activity_edit_1490);
                return;
            }
            int i7 = ActivityDetailActivity.g;
            Context contextRequireContext6 = requireContext();
            contextRequireContext6.getClass();
            cg9.Z(contextRequireContext6, activityItemBean4.getId());
        }
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.g) {
            return;
        }
        this.g = true;
        onReloadData();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        this.h = view.findViewById(R.id.ll_hot);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rv_hot);
        this.i = recyclerViewFindViewById;
        if (recyclerViewFindViewById != null) {
            Context context = ((BaseMvpFragment) this).mContext;
            context.getClass();
            recyclerViewFindViewById.setLayoutManager(new NoBugLinearLayoutManager(context, 1));
            ActivityListItemAdapter activityListItemAdapter = new ActivityListItemAdapter();
            activityListItemAdapter.setOnItemClickListener(new xe(activityListItemAdapter, this, 1));
            activityListItemAdapter.setOnItemChildClickListener(this);
            recyclerViewFindViewById.setAdapter(activityListItemAdapter);
        }
        ((BaseMvpListFragment) this).b.addOnScrollListener(new ze(this));
        yp2.b.add(this);
    }

    @Override // defpackage.j46
    public final void t0(int i, int i2) {
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.b();
        }
        RecyclerView recyclerView = this.i;
        RecyclerView.Adapter adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        ActivityListItemAdapter activityListItemAdapter = adapter instanceof ActivityListItemAdapter ? (ActivityListItemAdapter) adapter : null;
        int i3 = -1;
        if (activityListItemAdapter != null) {
            List data = activityListItemAdapter.getData();
            data.getClass();
            Iterator it = data.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                } else if (((ActivityItemBean) it.next()).getId() == i) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 >= 0) {
                List data2 = activityListItemAdapter.getData();
                data2.getClass();
                ActivityItemBean activityItemBean = (ActivityItemBean) CollectionsKt.N(i4, data2);
                if (activityItemBean == null) {
                    return;
                }
                activityItemBean.setSubscribe(i2 == 1);
                activityListItemAdapter.notifyItemChanged(i4);
            }
        }
        List data3 = ((BaseMvpListFragment) this).c.getData();
        data3.getClass();
        Iterator it2 = data3.iterator();
        int i5 = 0;
        while (it2.hasNext()) {
            if (((ActivityItemBean) it2.next()).getId() == i) {
                i3 = i5;
                break;
            }
            i5++;
        }
        if (i3 < 0) {
            return;
        }
        List data4 = ((BaseMvpListFragment) this).c.getData();
        data4.getClass();
        ActivityItemBean activityItemBean2 = (ActivityItemBean) CollectionsKt.N(i3, data4);
        if (activityItemBean2 == null) {
            return;
        }
        activityItemBean2.setSubscribe(i2 == 1);
        ((BaseMvpListFragment) this).c.notifyItemChanged(i3);
    }

    @Override // defpackage.j46
    public final void u6(List list) {
        if ((list == null || list.isEmpty()) && ((BaseMvpListFragment) this).e == 1 && this.f == 3) {
            hideStatus();
            ((BaseMvpListFragment) this).a.setRefreshing(false);
            final ActivityPresenter mvpPresenter = getMvpPresenter();
            mvpPresenter.a.f(5, 1, new HttpRequestCallBack<ResponseListBean<ActivityItemBean>>() { // from class: com.wooya.mobile.ui.active.presenter.ActivityPresenter$getActivityHotList$1
                public final void onFailure(int i, String str) {
                    ActivityPresenter activityPresenter = mvpPresenter;
                    j46 j46Var = (j46) activityPresenter.getMvpView();
                    if (j46Var != null) {
                        j46Var.dismissDialog();
                    }
                    j46 j46Var2 = (j46) activityPresenter.getMvpView();
                    if (j46Var2 != null) {
                        j46Var2.a3(null);
                    }
                }

                public final void onSuccess(String str, Object obj) {
                    ResponseListBean responseListBean = (ResponseListBean) obj;
                    ActivityPresenter activityPresenter = mvpPresenter;
                    j46 j46Var = (j46) activityPresenter.getMvpView();
                    if (j46Var != null) {
                        j46Var.dismissDialog();
                    }
                    j46 j46Var2 = (j46) activityPresenter.getMvpView();
                    if (j46Var2 != null) {
                        j46Var2.a3(responseListBean != null ? responseListBean.getList() : null);
                    }
                }
            });
            return;
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((ActivityItemBean) it.next()).setViewItemType(this.f);
            }
        }
        CommonViewExtKt.setVisible(((BaseMvpListFragment) this).b);
        View view = this.h;
        if (view != null) {
            CommonViewExtKt.setGone(view);
        }
        int i = this.f;
        if (i == 1) {
            S6(getResources().getString(R.string.activty_list_empty), R.mipmap.ic_list_data_empty, list);
            return;
        }
        if (i == 2) {
            S6(getResources().getString(R.string.activity_list_empty_end), R.mipmap.ic_list_data_empty, list);
        } else if (i == 4) {
            S6(getResources().getString(R.string.activity_list_empty_no_create), R.mipmap.ic_list_data_empty, list);
        } else if (i == 3) {
            S6(getResources().getString(R.string.activity_list_empty_no_sub), R.mipmap.ic_list_data_empty, list);
        }
    }

    public final void Y6() {
    }

    @Override // defpackage.kc9
    public final void onCancel() {
    }

    @Override // defpackage.kc9
    public final void v() {
    }

    @Override // defpackage.kc9
    public final void r2(long j) {
    }
}
package com.wooya.mobile.ui.home.fragment.live;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.c;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.home.HomePkBean;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.room.bean.RoomInfoPreloadModel;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.MinUserInfo;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.home.HomePresenter;
import com.wooya.mobile.presenter.home.IHomeView;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.home.adpater.LivePkTeamListAdapter;
import defpackage.go7;
import defpackage.mxa;
import java.text.DecimalFormat;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@ev2(HomePresenter.class)
public final class LivePagerPKTeamListFragment extends BaseMvpListFragment<LivePkTeamListAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener, u56 {
    public boolean f;
    public boolean g;

    public final void N4() {
        if (isAdded() && ((BaseMvpFragment) this).isCreateView && !this.g) {
            R1();
        }
    }

    public final BaseQuickAdapter W6() {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        boolean zQ = iff.Q(contextRequireContext);
        LivePkTeamListAdapter livePkTeamListAdapter = new LivePkTeamListAdapter(R.layout.item_live_pager_team_pk);
        livePkTeamListAdapter.a = zQ;
        new DecimalFormat("#.#");
        livePkTeamListAdapter.setOnItemChildClickListener(this);
        return livePkTeamListAdapter;
    }

    public final void X6() {
        ((BaseMvpListFragment) this).b.addOnScrollListener(new go7());
    }

    public final RecyclerView.LayoutManager Z6() {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        return new NoBugLinearLayoutManager(contextRequireContext, 1);
    }

    public final void c7() {
        this.g = true;
        getMvpPresenter().getHomeTeamPkList(((BaseMvpListFragment) this).e);
    }

    public final void d7() {
        this.g = true;
        getMvpPresenter().getHomeTeamPkList(((BaseMvpListFragment) this).e);
    }

    public final void getHomePkListSuccess(List list) {
        S6(UiStateKt.toastDefault, R.mipmap.icon_yu_chat_list_empty2, list);
        this.g = false;
    }

    public final boolean m2() {
        BaseQuickAdapter baseQuickAdapter;
        return !isAdded() || !((BaseMvpFragment) this).isCreateView || (baseQuickAdapter = ((BaseMvpListFragment) this).c) == null || ((LivePkTeamListAdapter) baseQuickAdapter).getData().isEmpty() || ((BaseMvpListFragment) this).b.computeVerticalScrollOffset() == 0;
    }

    public final void onDestroyView() {
        this.f = false;
        this.g = false;
        super.onDestroyView();
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MinUserInfo minUserInfo;
        MinUserInfo minUserInfo2;
        List data = ((LivePkTeamListAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        HomePkBean homePkBean = (HomePkBean) CollectionsKt.N(i, data);
        if (homePkBean == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.v_left) {
            List<MinUserInfo> leftTeamUserInfo = homePkBean.getLeftTeamUserInfo();
            if (leftTeamUserInfo != null && (minUserInfo2 = (MinUserInfo) CollectionsKt.N(0, leftTeamUserInfo)) != null) {
                Context context = ((BaseMvpFragment) this).mContext;
                context.getClass();
                long uid = minUserInfo2.getUid();
                String leftAvatar = homePkBean.getLeftAvatar();
                mxa.f(context, uid, 6, leftAvatar == null ? UiStateKt.toastDefault : leftAvatar, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_MAIN());
            }
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Enter_PK_from_Teamfight_tab_1670);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.v_right) {
            List<MinUserInfo> rightTeamUserInfo = homePkBean.getRightTeamUserInfo();
            if (rightTeamUserInfo != null && (minUserInfo = (MinUserInfo) CollectionsKt.N(0, rightTeamUserInfo)) != null) {
                Context context2 = ((BaseMvpFragment) this).mContext;
                context2.getClass();
                long uid2 = minUserInfo.getUid();
                String leftAvatar2 = homePkBean.getLeftAvatar();
                mxa.f(context2, uid2, 6, leftAvatar2 == null ? UiStateKt.toastDefault : leftAvatar2, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_MAIN());
            }
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Enter_PK_from_Teamfight_tab_1670);
        }
    }

    public final void onPause() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onPause();
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        appGlobalVariable.setLocation(appGlobalVariable.getLOCATION_NONE());
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (!this.f) {
            this.f = true;
            R1();
        }
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        appGlobalVariable.setLocation(appGlobalVariable.getLOCATION_VIDEO_PK_PAGE());
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ih7 ih7VarA = c.a(viewLifecycleOwner);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new LivePagerPKTeamListFragment$onViewCreated$$inlined$observeRoomEvent$1(-2L, null, this), 1, (Object) null);
    }

    public final void y6() {
        if (isAdded() && ((BaseMvpFragment) this).isCreateView) {
            ((BaseMvpListFragment) this).b.smoothScrollToPosition(0);
        }
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }
}
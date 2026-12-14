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
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.home.HomePresenter;
import com.wooya.mobile.presenter.home.IHomeView;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.home.adpater.LivePkListAdapter;
import defpackage.bo7;
import defpackage.gt4;
import defpackage.lp5;
import defpackage.mxa;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

@ev2(HomePresenter.class)
public final class LivePagerPKListFragment extends BaseMvpListFragment<LivePkListAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener, u56 {
    public final ta7 f = kotlin.a.b(new lp5(this, 27));
    public boolean g;
    public boolean h;
    public gt4 i;

    public final void N4() {
        if (isAdded() && ((BaseMvpFragment) this).isCreateView && !this.h) {
            R1();
        }
    }

    public final BaseQuickAdapter W6() {
        int iF7 = f7();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        LivePkListAdapter livePkListAdapter = new LivePkListAdapter(iF7, iff.Q(contextRequireContext));
        livePkListAdapter.setOnItemChildClickListener(this);
        return livePkListAdapter;
    }

    public final void X6() {
        ((BaseMvpListFragment) this).b.addOnScrollListener(new bo7(this));
    }

    public final RecyclerView.LayoutManager Z6() {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        return new NoBugLinearLayoutManager(contextRequireContext, 1);
    }

    public final void c7() {
        this.h = true;
        getMvpPresenter().getHomePkList(f7(), ((BaseMvpListFragment) this).e);
    }

    public final void d7() {
        this.h = true;
        getMvpPresenter().getHomePkList(f7(), ((BaseMvpListFragment) this).e);
    }

    public final int f7() {
        return ((Number) this.f.getValue()).intValue();
    }

    public final void g7(Function2 function2) {
        this.i = null;
    }

    public final void getHomePkListSuccess(List list) {
        S6(UiStateKt.toastDefault, R.mipmap.icon_yu_chat_list_empty2, list);
        this.h = false;
    }

    public final boolean m2() {
        BaseQuickAdapter baseQuickAdapter;
        return !isAdded() || !((BaseMvpFragment) this).isCreateView || (baseQuickAdapter = ((BaseMvpListFragment) this).c) == null || ((LivePkListAdapter) baseQuickAdapter).getData().isEmpty() || ((BaseMvpListFragment) this).b.computeVerticalScrollOffset() == 0;
    }

    public final void onDestroyView() {
        this.g = false;
        this.h = false;
        super.onDestroyView();
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data = ((LivePkListAdapter) ((BaseMvpListFragment) this).c).getData();
        data.getClass();
        HomePkBean homePkBean = (HomePkBean) CollectionsKt.N(i, data);
        if (homePkBean == null) {
            return;
        }
        int iF7 = f7();
        if (iF7 == 1) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Home_PK_1v1_PK_enter_PK_room);
        } else if (iF7 == 2) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Home_PK_voice_room_PK_enter_PK_room);
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.v_left) {
            Context context = ((BaseMvpFragment) this).mContext;
            context.getClass();
            long leftUid = homePkBean.getLeftUid();
            int roomType = homePkBean.getRoomType();
            String leftAvatar = homePkBean.getLeftAvatar();
            mxa.f(context, leftUid, roomType, leftAvatar == null ? UiStateKt.toastDefault : leftAvatar, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_MAIN());
            int iF8 = f7();
            if (iF8 == 1) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Enter_PK_from_1v1_tab_1670);
                return;
            } else {
                if (iF8 == 2) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Enter_PK_Voice_PK_tab_1670);
                    return;
                }
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.v_right) {
            Context context2 = ((BaseMvpFragment) this).mContext;
            context2.getClass();
            long rightUid = homePkBean.getRightUid();
            int roomType2 = homePkBean.getRoomType();
            String rightAvatar = homePkBean.getRightAvatar();
            mxa.f(context2, rightUid, roomType2, rightAvatar == null ? UiStateKt.toastDefault : rightAvatar, RoomInfoPreloadModel.Companion.getRESOURCES_TYPE_MAIN());
            int iF9 = f7();
            if (iF9 == 1) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Enter_PK_from_1v1_tab_1670);
            } else if (iF9 == 2) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Enter_PK_Voice_PK_tab_1670);
            }
        }
    }

    public final void onPause() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onPause();
        AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
        appGlobalVariable.setLocation(appGlobalVariable.getLOCATION_NONE());
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (!this.g) {
            this.g = true;
            R1();
        }
        int iF7 = f7();
        if (iF7 == 1) {
            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
            appGlobalVariable.setLocation(appGlobalVariable.getLOCATION_VIDEO_PK_PAGE());
        } else if (iF7 == 2) {
            AppGlobalVariable appGlobalVariable2 = AppGlobalVariable.INSTANCE;
            appGlobalVariable2.setLocation(appGlobalVariable2.getLOCATION_VOICE_PK_PAGE());
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        nh7 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ih7 ih7VarA = c.a(viewLifecycleOwner);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new LivePagerPKListFragment$onViewCreated$$inlined$observeRoomEvent$1(-2L, null, this), 1, (Object) null);
    }

    public final void y6() {
        if (isAdded() && ((BaseMvpFragment) this).isCreateView) {
            ((BaseMvpListFragment) this).b.smoothScrollToPosition(0);
        }
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }
}
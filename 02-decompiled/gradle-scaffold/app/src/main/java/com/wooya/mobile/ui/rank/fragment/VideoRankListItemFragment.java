package com.wooya.mobile.ui.rank.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.common.widget.BottomBarView;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.rank.RankItemPreloadModel;
import com.tongdaxing.xchat_core.rank.RoomRankInfo;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.presenter.rankinglist.IRankingListView;
import com.wooya.mobile.presenter.rankinglist.RankingListPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.rank.adapter.VideoRankListAdapter;
import com.wooya.mobile.ui.rank.view.VideoRoomRankHeadView;
import defpackage.ghe;
import defpackage.kia;
import defpackage.ue5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

@ev2(RankingListPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: isMine
 */
public final class VideoRankListItemFragment extends BaseMvpListFragment<VideoRankListAdapter, IRankingListView, RankingListPresenter> implements IRankingListView, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public boolean f;
    public boolean g;
    public ue5 h;
    public RankItemPreloadModel i;

    public final boolean U6() {
        return false;
    }

    public final BaseQuickAdapter W6() {
        RankItemPreloadModel rankItemPreloadModel = this.i;
        if (rankItemPreloadModel == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        VideoRankListAdapter videoRankListAdapter = new VideoRankListAdapter(rankItemPreloadModel.isMine());
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        kia kiaVar = new kia(contextRequireContext, null);
        kiaVar.a = getResources().getDimensionPixelOffset(R.dimen.dp_20);
        videoRankListAdapter.addHeaderView(kiaVar);
        Context contextRequireContext2 = requireContext();
        contextRequireContext2.getClass();
        videoRankListAdapter.addFooterView(new BottomBarView(contextRequireContext2, (AttributeSet) null, 6));
        return videoRankListAdapter;
    }

    public final void X6() {
        ((BaseMvpListFragment) this).c.setOnItemClickListener(this);
        ((BaseMvpListFragment) this).c.setOnItemChildClickListener(this);
    }

    public final void c7() {
        if (this.g) {
            RankingListPresenter mvpPresenter = getMvpPresenter();
            RankItemPreloadModel rankItemPreloadModel = this.i;
            if (rankItemPreloadModel == null) {
                Intrinsics.h("_preloadModel");
                throw null;
            }
            int dateType = rankItemPreloadModel.getDateType();
            RankItemPreloadModel rankItemPreloadModel2 = this.i;
            if (rankItemPreloadModel2 == null) {
                Intrinsics.h("_preloadModel");
                throw null;
            }
            int rankType = rankItemPreloadModel2.getRankType();
            RankItemPreloadModel rankItemPreloadModel3 = this.i;
            if (rankItemPreloadModel3 != null) {
                mvpPresenter.getVideoRankList(dateType, rankType, rankItemPreloadModel3.getQueryUid());
            } else {
                Intrinsics.h("_preloadModel");
                throw null;
            }
        }
    }

    public final void d7() {
        if (this.g) {
            RankingListPresenter mvpPresenter = getMvpPresenter();
            RankItemPreloadModel rankItemPreloadModel = this.i;
            if (rankItemPreloadModel == null) {
                Intrinsics.h("_preloadModel");
                throw null;
            }
            int dateType = rankItemPreloadModel.getDateType();
            RankItemPreloadModel rankItemPreloadModel2 = this.i;
            if (rankItemPreloadModel2 == null) {
                Intrinsics.h("_preloadModel");
                throw null;
            }
            int rankType = rankItemPreloadModel2.getRankType();
            RankItemPreloadModel rankItemPreloadModel3 = this.i;
            if (rankItemPreloadModel3 != null) {
                mvpPresenter.getVideoRankList(dateType, rankType, rankItemPreloadModel3.getQueryUid());
            } else {
                Intrinsics.h("_preloadModel");
                throw null;
            }
        }
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = ue5.e;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        ue5 ue5Var = (ue5) hbe.inflateInternal(layoutInflater, R.layout.fragment_rank_video_room, viewGroup, false, (Object) null);
        ue5Var.getClass();
        this.h = ue5Var;
        View root = ue5Var.getRoot();
        root.getClass();
        return root;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wooya.mobile.presenter.rankinglist.IRankingListView
    public final void onGetVideoRankListResult(List list) {
        if (list == null) {
            ue5 ue5Var = this.h;
            if (ue5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            ue5Var.c.setData(null);
            ue5 ue5Var2 = this.h;
            if (ue5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(ue5Var2.b);
            S6(getString(R.string.have_no_people_send_gift), R.mipmap.icon_gift_top_empty, new ArrayList());
            return;
        }
        List listSubList = list.size() > 3 ? list.subList(0, 3) : list;
        List listSubList2 = list.size() > 3 ? list.subList(3, list.size()) : EmptyList.INSTANCE;
        ue5 ue5Var3 = this.h;
        if (ue5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ue5Var3.c.setData(listSubList);
        boolean zIsEmpty = listSubList2.isEmpty();
        ue5 ue5Var4 = this.h;
        if (zIsEmpty) {
            if (ue5Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(ue5Var4.b);
        } else {
            if (ue5Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(ue5Var4.b);
        }
        S6(getString(R.string.have_no_people_send_gift), R.mipmap.icon_gift_top_empty, listSubList2);
    }

    public final void onInitArguments(Bundle bundle) {
        RankItemPreloadModel rankItemPreloadModelInit;
        if (bundle == null || (rankItemPreloadModelInit = (RankItemPreloadModel) bundle.getParcelable("BUNDLE_KEY")) == null) {
            rankItemPreloadModelInit = RankItemPreloadModel.Companion.init();
        }
        this.i = rankItemPreloadModelInit;
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomRankInfo roomRankInfo;
        VideoRankListAdapter videoRankListAdapter = ((BaseMvpListFragment) this).c;
        VideoRankListAdapter videoRankListAdapter2 = videoRankListAdapter;
        List<RoomRankInfo> list = null;
        if (videoRankListAdapter == null || !sxe.F(videoRankListAdapter.getData()) || i < 0 || i >= videoRankListAdapter2.getData().size()) {
            videoRankListAdapter = null;
        }
        VideoRankListAdapter videoRankListAdapter3 = videoRankListAdapter;
        if (videoRankListAdapter3 == null || (roomRankInfo = (RoomRankInfo) videoRankListAdapter3.getData().get(i)) == null) {
            return;
        }
        int i2 = 0;
        int id = view != null ? view.getId() : 0;
        List<RoomRankInfo> topList = roomRankInfo.getTopList();
        if (topList != null) {
            if (!topList.isEmpty() && id != 0) {
                list = topList;
            }
            if (list != null) {
                if (id != R.id.iv_first_headwear) {
                    i2 = id == R.id.iv_second_headwear ? 1 : 2;
                }
                RoomRankInfo roomRankInfo2 = (RoomRankInfo) list.get(i2);
                if (roomRankInfo2 != null) {
                    int i3 = UserInfoActivity.x;
                    Context context = ((BaseMvpFragment) this).mContext;
                    context.getClass();
                    rv1.K(context, roomRankInfo2.getCtrbUid());
                }
            }
        }
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomRankInfo roomRankInfo;
        VideoRankListAdapter videoRankListAdapter = ((BaseMvpListFragment) this).c;
        VideoRankListAdapter videoRankListAdapter2 = videoRankListAdapter;
        if (videoRankListAdapter == null || !sxe.F(videoRankListAdapter.getData()) || i < 0 || i >= videoRankListAdapter2.getData().size()) {
            videoRankListAdapter = null;
        }
        VideoRankListAdapter videoRankListAdapter3 = videoRankListAdapter;
        if (videoRankListAdapter3 == null || (roomRankInfo = (RoomRankInfo) videoRankListAdapter3.getData().get(i)) == null) {
            return;
        }
        RoomRankInfo roomRankInfo2 = roomRankInfo.getItemType() == 0 ? roomRankInfo : null;
        if (roomRankInfo2 != null) {
            int i2 = UserInfoActivity.x;
            Context context = ((BaseMvpFragment) this).mContext;
            context.getClass();
            rv1.K(context, roomRankInfo2.getCtrbUid());
        }
    }

    public final void onLazyLoadData() {
        if (this.g) {
            RankingListPresenter mvpPresenter = getMvpPresenter();
            RankItemPreloadModel rankItemPreloadModel = this.i;
            if (rankItemPreloadModel == null) {
                Intrinsics.h("_preloadModel");
                throw null;
            }
            int dateType = rankItemPreloadModel.getDateType();
            RankItemPreloadModel rankItemPreloadModel2 = this.i;
            if (rankItemPreloadModel2 == null) {
                Intrinsics.h("_preloadModel");
                throw null;
            }
            int rankType = rankItemPreloadModel2.getRankType();
            RankItemPreloadModel rankItemPreloadModel3 = this.i;
            if (rankItemPreloadModel3 != null) {
                mvpPresenter.getVideoRankList(dateType, rankType, rankItemPreloadModel3.getQueryUid());
            } else {
                Intrinsics.h("_preloadModel");
                throw null;
            }
        }
    }

    public final void onPause() {
        this.g = false;
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onPause();
    }

    public final void onResume() {
        this.g = true;
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.f) {
            return;
        }
        RankingListPresenter mvpPresenter = getMvpPresenter();
        RankItemPreloadModel rankItemPreloadModel = this.i;
        if (rankItemPreloadModel == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        int dateType = rankItemPreloadModel.getDateType();
        RankItemPreloadModel rankItemPreloadModel2 = this.i;
        if (rankItemPreloadModel2 == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        int rankType = rankItemPreloadModel2.getRankType();
        RankItemPreloadModel rankItemPreloadModel3 = this.i;
        if (rankItemPreloadModel3 == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        mvpPresenter.getVideoRankList(dateType, rankType, rankItemPreloadModel3.getQueryUid());
        this.f = true;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        ue5 ue5Var = this.h;
        if (ue5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        VideoRoomRankHeadView videoRoomRankHeadView = ue5Var.c;
        RankItemPreloadModel rankItemPreloadModel = this.i;
        if (rankItemPreloadModel == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        boolean zIsMine = rankItemPreloadModel.isMine();
        RankItemPreloadModel rankItemPreloadModel2 = this.i;
        if (rankItemPreloadModel2 == null) {
            Intrinsics.h("_preloadModel");
            throw null;
        }
        int rankType = rankItemPreloadModel2.getRankType();
        View viewInflate = zIsMine ? LayoutInflater.from(videoRoomRankHeadView.getContext()).inflate(R.layout.view_video_room_rank_head2, videoRoomRankHeadView, false) : LayoutInflater.from(videoRoomRankHeadView.getContext()).inflate(R.layout.view_video_room_rank_head, videoRoomRankHeadView, false);
        videoRoomRankHeadView.addView(viewInflate, -1, -2);
        ghe gheVarBind = ghe.bind(viewInflate);
        videoRoomRankHeadView.a = gheVarBind;
        if (rankType == 2) {
            if (gheVarBind != null) {
                gheVarBind.n.changeStrikeColor(-892673);
            }
            ghe gheVar = videoRoomRankHeadView.a;
            if (gheVar != null) {
                gheVar.o.changeStrikeColor(-892673);
            }
            ghe gheVar2 = videoRoomRankHeadView.a;
            if (gheVar2 != null) {
                gheVar2.p.changeStrikeColor(-892673);
            }
            ghe gheVar3 = videoRoomRankHeadView.a;
            if (gheVar3 != null) {
                gheVar3.n.changeGradientColor(new int[]{-8778083, -2339842});
            }
            ghe gheVar4 = videoRoomRankHeadView.a;
            if (gheVar4 != null) {
                gheVar4.o.changeGradientColor(new int[]{-8778083, -2339842});
            }
            ghe gheVar5 = videoRoomRankHeadView.a;
            if (gheVar5 != null) {
                gheVar5.p.changeGradientColor(new int[]{-8778083, -2339842});
            }
        }
        ue5 ue5Var2 = this.h;
        if (ue5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        DrawableTextView drawableTextView = ue5Var2.a;
        RankItemPreloadModel rankItemPreloadModel3 = this.i;
        if (rankItemPreloadModel3 != null) {
            CommonViewExtKt.visible(drawableTextView, !rankItemPreloadModel3.isMine()); // [ROLE-UI: Role Visibility]
        } else {
            Intrinsics.h("_preloadModel");
            throw null;
        }
    }
}
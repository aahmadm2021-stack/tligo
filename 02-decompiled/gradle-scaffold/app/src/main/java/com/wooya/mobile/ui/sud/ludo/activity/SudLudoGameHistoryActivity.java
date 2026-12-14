package com.wooya.mobile.ui.sud.ludo.activity;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.sud.bean.SudGameLevelInfoBean;
import com.tongdaxing.xchat_core.sud.bean.SudLudoHistoryListBean;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.ui.sud.ludo.activity.SudLudoGameHistoryActivity;
import com.wooya.mobile.ui.sud.ludo.adapter.SudLudoGameHistoryAdapter;
import com.wooya.mobile.ui.sud.ludo.presenter.SudLudoPresenter;
import com.wooya.mobile.ui.sud.ludo.presenter.SudLudoPresenter$getHistoryList$1;
import com.wooya.mobile.ui.sud.ludo.view.SudLudoGameHistoryHeadView;
import defpackage.c76;
import defpackage.egc;
import defpackage.fgc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(SudLudoPresenter.class)
public final class SudLudoGameHistoryActivity extends BaseMvpListActivity<SudLudoGameHistoryAdapter, c76, SudLudoPresenter> implements c76 {
    public static final /* synthetic */ int j = 0;
    public final ta7 i = kotlin.a.b(new egc(this, 1));

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new SudLudoGameHistoryAdapter(v2());
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        SudLudoPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.a.getHistoryList(v2(), this.e, new SudLudoPresenter$getHistoryList$1(mvpPresenter));
    }

    public final int getNoDataLayoutId() {
        return Intrinsics.b(v2(), GameConfigBean.Companion.getGAME_MARK_LUDO()) ? R.layout.view_ludo_history_list_empty : R.layout.view_domino_history_list_empty;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        SudLudoPresenter mvpPresenter = getMvpPresenter();
        mvpPresenter.a.getHistoryList(v2(), this.e, new SudLudoPresenter$getHistoryList$1(mvpPresenter));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: dgc
            public final void onClick(View view) {
                int i = SudLudoGameHistoryActivity.j;
                this.a.finish();
            }
        });
        findViewById(R.id.sudLudoHeaderView).setGameMark(v2());
        findViewById(R.id.ivBg).setImageResource(Intrinsics.b(v2(), GameConfigBean.Companion.getGAME_MARK_LUDO()) ? R.mipmap.ic_sud_ludu_game_history_bg : R.mipmap.ic_sud_domino_game_history_bg);
        SudLudoGameHistoryHeadView sudLudoGameHistoryHeadViewFindViewById = findViewById(R.id.sudLudoHeaderView);
        if (sudLudoGameHistoryHeadViewFindViewById != null) {
            sudLudoGameHistoryHeadViewFindViewById.setRankClickCallBack(new egc(this, 0));
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onDestroy() {
        SudLudoGameHistoryHeadView sudLudoGameHistoryHeadViewFindViewById = findViewById(R.id.sudLudoHeaderView);
        if (sudLudoGameHistoryHeadViewFindViewById != null) {
            sudLudoGameHistoryHeadViewFindViewById.setRankClickCallBack(null);
        }
        super.onDestroy();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_sud_ludo_game_history;
    }

    public final String v2() {
        return (String) this.i.getValue();
    }

    public final void x2(SudLudoHistoryListBean sudLudoHistoryListBean) {
        d1(sudLudoHistoryListBean != null ? sudLudoHistoryListBean.getList() : null);
        SudLudoGameHistoryHeadView sudLudoGameHistoryHeadViewFindViewById = findViewById(R.id.sudLudoHeaderView);
        SudGameLevelInfoBean subGameLevelVO = sudLudoHistoryListBean != null ? sudLudoHistoryListBean.getSubGameLevelVO() : null;
        if (subGameLevelVO == null) {
            sudLudoGameHistoryHeadViewFindViewById.getClass();
            return;
        }
        hm9 hm9Var = sudLudoGameHistoryHeadViewFindViewById.a;
        Context context = sudLudoGameHistoryHeadViewFindViewById.getContext();
        String levelName = subGameLevelVO.getLevelName();
        if (levelName == null) {
            levelName = UiStateKt.toastDefault;
        }
        String startName = subGameLevelVO.getStartName();
        if (startName == null) {
            startName = UiStateKt.toastDefault;
        }
        String string = context.getString(R.string.string2, new Object[]{levelName, startName});
        string.getClass();
        String levelUrl = subGameLevelVO.getLevelUrl();
        hm9Var.setValue(new fgc(subGameLevelVO.getTotalAward(), string, levelUrl == null ? UiStateKt.toastDefault : levelUrl, subGameLevelVO.getCurrentAward(), subGameLevelVO.getNextAward(), subGameLevelVO.getStar(), subGameLevelVO.getRank()));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
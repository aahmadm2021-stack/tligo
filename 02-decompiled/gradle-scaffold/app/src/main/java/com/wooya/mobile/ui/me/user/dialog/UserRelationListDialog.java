package com.wooya.mobile.ui.me.user.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.user.bean.relation.UserRelationBindBean;
import com.tongdaxing.xchat_core.user.bean.user.MinUserInfo;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.me.user.adapter.RelationListAdapter;
import com.wooya.mobile.ui.me.user.fragment.UserRelationListEmptyFragment;
import defpackage.b9d;
import defpackage.fs2;
import defpackage.fxd;
import defpackage.gs7;
import defpackage.jla;
import defpackage.qc0;
import defpackage.xrd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 */
public final class UserRelationListDialog extends BaseMvpListStatusDialogFragment<RelationListAdapter, c66, MinePresenter> implements c66 {
    public final ta7 f = kotlin.a.b(new b9d(this, 12));
    public final h42 g;

    public UserRelationListDialog() {
        final Function0 function0 = null;
        this.g = new h42(dka.a.b(fs2.class), new Function0<pde>() { // from class: com.wooya.mobile.ui.me.user.dialog.UserRelationListDialog$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.ui.me.user.dialog.UserRelationListDialog$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final lde invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<mv2>() { // from class: com.wooya.mobile.ui.me.user.dialog.UserRelationListDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final mv2 invoke() {
                mv2 mv2Var;
                Function0 function1 = function0;
                return (function1 == null || (mv2Var = (mv2) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : mv2Var;
            }
        });
    }

    public final void J1(String str) {
        List<UserRelationBindBean> data = ((RelationListAdapter) this.c).getData();
        data.getClass();
        ArrayList arrayList = new ArrayList(z42.o(data, 10));
        for (UserRelationBindBean userRelationBindBean : data) {
            arrayList.add(Unit.a);
        }
    }

    public final void K(List list) {
        S6(getString(R.string.relation_list_empty), 0, list);
    }

    public final void M(String str, boolean z) {
        RelationListAdapter relationListAdapter = (RelationListAdapter) this.c;
        relationListAdapter.getClass();
        nib.a(relationListAdapter, new jla(relationListAdapter, 0), c42.k, new fc(relationListAdapter, str, z, 3));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final boolean U6() {
        return false;
    }

    public final void V2(Long l) {
        Object next;
        long jLongValue = l.longValue();
        List data = ((RelationListAdapter) this.c).getData();
        data.getClass();
        Iterator it = data.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            MinUserInfo relationUserVO = ((UserRelationBindBean) next).getRelationUserVO();
            if (relationUserVO != null && relationUserVO.getUid() == jLongValue) {
                break;
            }
        }
        UserRelationBindBean userRelationBindBean = (UserRelationBindBean) next;
        if (userRelationBindBean != null) {
            ((RelationListAdapter) this.c).getData().remove(userRelationBindBean);
            RelationListAdapter relationListAdapter = (RelationListAdapter) this.c;
            relationListAdapter.setNewData(relationListAdapter.getData());
        }
        if (sxe.E(((RelationListAdapter) this.c).getData())) {
            showNoData(getString(R.string.relation_list_empty));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        return new RelationListAdapter(e7());
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        MinePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.m(e7());
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final RecyclerView.LayoutManager Y6() {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        return new NoBugLinearLayoutManager(contextRequireContext, 1);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void Z6() {
        ((RelationListAdapter) this.c).setOnItemChildClickListener(this);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        MinePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.m(e7());
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        MinePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.m(e7());
        }
    }

    public final int e7() {
        return ((Number) this.f.getValue()).intValue();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final Fragment getCustomNoDataFragment() {
        return new UserRelationListEmptyFragment();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onDestroyView() {
        ImgExtKt.release((ImageView) null);
        getParentFragmentManager().f0(ep.g(), "UserRelationListDialog_RESULT");
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        UserRelationBindBean userRelationBindBean;
        final MinePresenter mvpPresenter;
        List data = ((RelationListAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (userRelationBindBean = (UserRelationBindBean) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_couple_avatar) {
            int i2 = UserInfoActivity.x;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            MinUserInfo relationUserVO = userRelationBindBean.getRelationUserVO();
            rv1.K(contextRequireContext, relationUserVO != null ? relationUserVO.getUid() : 0L);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.bt_remove) {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.m(getString(R.string.relation_remove_tip), true, new xrd(4, this, userRelationBindBean));
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.bt_switch) {
            final MinePresenter mvpPresenter2 = getMvpPresenter();
            if (mvpPresenter2 != null) {
                final String relationId = userRelationBindBean.getRelationId();
                int iE7 = e7();
                fxd fxdVar = mvpPresenter2.a;
                HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$chooseRelationUser$1
                    public final void onFailure(int i3, String str) {
                        MinePresenter minePresenter = mvpPresenter2;
                        if (minePresenter.getMvpView() != null) {
                            c66 mvpView = minePresenter.getMvpView();
                            mvpView.getClass();
                            gs7.c(mvpView, minePresenter).toast(str);
                        }
                    }

                    public final void onSuccess(String str, Object obj) {
                        MinePresenter minePresenter = mvpPresenter2;
                        if (minePresenter.getMvpView() != null) {
                            c66 mvpView = minePresenter.getMvpView();
                            mvpView.getClass();
                            gs7.c(mvpView, minePresenter).z4(relationId);
                        }
                    }
                };
                Map defaultParams = fxdVar.getDefaultParams();
                defaultParams.put("relationId", String.valueOf(relationId));
                defaultParams.put("relationType", String.valueOf(iE7));
                fxdVar.postRequest(UriProvider.chooseRelation(), defaultParams, httpRequestCallBack);
                return;
            }
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.bt_show || (mvpPresenter = getMvpPresenter()) == null) {
            return;
        }
        final String relationId2 = userRelationBindBean.getRelationId();
        final boolean chooseShow = userRelationBindBean.getChooseShow();
        fxd fxdVar2 = mvpPresenter.a;
        HttpRequestCallBack<Object> httpRequestCallBack2 = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$showRelationUser$1
            public final void onFailure(int i3, String str) {
                MinePresenter minePresenter = mvpPresenter;
                if (minePresenter.getMvpView() != null) {
                    c66 mvpView = minePresenter.getMvpView();
                    mvpView.getClass();
                    gs7.c(mvpView, minePresenter).toast(str);
                }
            }

            public final void onSuccess(String str, Object obj) {
                MinePresenter minePresenter = mvpPresenter;
                if (minePresenter.getMvpView() != null) {
                    c66 mvpView = minePresenter.getMvpView();
                    mvpView.getClass();
                    c66 c66VarC = gs7.c(mvpView, minePresenter);
                    boolean z = chooseShow;
                    c66VarC.M(relationId2, !z);
                    if (z) {
                        c66 mvpView2 = minePresenter.getMvpView();
                        if (mvpView2 != null) {
                            mvpView2.toast(R.string.relation_cancel_success);
                            return;
                        }
                        return;
                    }
                    c66 mvpView3 = minePresenter.getMvpView();
                    if (mvpView3 != null) {
                        mvpView3.toast(R.string.relation_show_success);
                    }
                }
            }
        };
        Map defaultParams2 = fxdVar2.getDefaultParams();
        defaultParams2.put("relationId", String.valueOf(relationId2));
        fxdVar2.postRequest(chooseShow ? UriProvider.hideRelation() : UriProvider.showRelation(), defaultParams2, httpRequestCallBack2);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        int i;
        view.getClass();
        super.onViewCreated(view, bundle);
        ((fs2) this.g.getValue()).f.e(this, new qc0(28, new bsa(this, 6)));
        view.findViewById(R.id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: rxd
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        TextView textViewFindViewById = view.findViewById(R.id.tvTitle);
        int iE7 = e7();
        if (iE7 != 1) {
            string = iE7 != 2 ? getString(R.string.relation_4) : getString(R.string.relation_3);
        } else {
            string = getString(R.string.relation_2);
        }
        textViewFindViewById.setText(getString(R.string.relation_list, new Object[]{string}));
        ImageView imageViewFindViewById = view.findViewById(R.id.iv_bg);
        int iE8 = e7();
        if (iE8 != 1) {
            i = iE8 != 2 ? R.mipmap.ic_couple_list_dialog_g4 : R.mipmap.ic_couple_list_dialog_g3;
        } else {
            i = R.mipmap.ic_couple_list_dialog_g2;
        }
        imageViewFindViewById.setImageResource(i);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_layout_couple_list;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setGravity() {
        return 17;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
        }
    }

    public final void z4(String str) {
        RelationListAdapter relationListAdapter = (RelationListAdapter) this.c;
        relationListAdapter.getClass();
        nib.a(relationListAdapter, new jla(relationListAdapter, 1), c42.k, new nka(2, relationListAdapter, str));
    }
}
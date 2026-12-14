package com.wooya.mobile.ui.me.user.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.cp.UserCpInfoMain;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.me.user.adapter.CoupleListAdapter;
import defpackage.fs2;
import defpackage.fxd;
import defpackage.gs7;
import defpackage.hb;
import defpackage.n0;
import defpackage.qc0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
public final class CoupleListDialog extends BaseMvpListStatusDialogFragment<CoupleListAdapter, c66, MinePresenter> implements c66 {
    public final h42 f;

    public CoupleListDialog() {
        final Function0 function0 = null;
        this.f = new h42(dka.a.b(fs2.class), new Function0<pde>() { // from class: com.wooya.mobile.ui.me.user.dialog.CoupleListDialog$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.ui.me.user.dialog.CoupleListDialog$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final lde invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<mv2>() { // from class: com.wooya.mobile.ui.me.user.dialog.CoupleListDialog$special$$inlined$activityViewModels$default$2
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
        List<UserCpInfoMain> data = ((CoupleListAdapter) this.c).getData();
        data.getClass();
        ArrayList arrayList = new ArrayList(z42.o(data, 10));
        for (UserCpInfoMain userCpInfoMain : data) {
            if (Intrinsics.b(userCpInfoMain.getCpId(), str)) {
                e7().e.i(userCpInfoMain);
                IUserCore iUserCoreC = fo2.c(IUserCore.class);
                if (iUserCoreC != null) {
                    iUserCoreC.updateCurrentUserInfo();
                }
                getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("RESULT_CP_ID", str)}), "CoupleListDialog_RESULT");
                dismiss();
                return;
            }
            arrayList.add(Unit.a);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final boolean U6() {
        return false;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        return new CoupleListAdapter();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        MinePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.j();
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
        ((CoupleListAdapter) this.c).setOnItemChildClickListener(this);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        MinePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.j();
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        MinePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.j();
        }
    }

    public final fs2 e7() {
        return (fs2) this.f.getValue();
    }

    public final void n3(Long l, String str) {
        Object next;
        long jLongValue = l.longValue();
        str.getClass();
        List data = ((CoupleListAdapter) this.c).getData();
        data.getClass();
        Iterator it = data.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((UserCpInfoMain) next).requireValidUid() != jLongValue);
        UserCpInfoMain userCpInfoMain = (UserCpInfoMain) next;
        if (userCpInfoMain != null) {
            ((CoupleListAdapter) this.c).getData().remove(userCpInfoMain);
            CoupleListAdapter coupleListAdapter = (CoupleListAdapter) this.c;
            coupleListAdapter.setNewData(coupleListAdapter.getData());
        }
        UserCpInfoMain userCpInfoMain2 = (UserCpInfoMain) e7().f.d();
        if (Intrinsics.b(userCpInfoMain2 != null ? userCpInfoMain2.getCpId() : null, str)) {
            c7();
        }
        IUserCore iUserCoreC = fo2.c(IUserCore.class);
        if (iUserCoreC != null) {
            iUserCoreC.updateCurrentUserInfo();
        }
        if (sxe.E(((CoupleListAdapter) this.c).getData())) {
            showNoData(getString(R.string.couple_list_empty_tips));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onDestroyView() {
        ImgExtKt.release((ImageView) null);
        super.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        UserCpInfoMain userCpInfoMain;
        final MinePresenter mvpPresenter;
        List data = ((CoupleListAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (userCpInfoMain = (UserCpInfoMain) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_couple_avatar) {
            int i2 = UserInfoActivity.x;
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            rv1.K(contextRequireContext, userCpInfoMain.requireValidUid());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.bt_remove) {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                String string = getString(R.string.remove_cp_title);
                String string2 = getString(R.string.remove_cp_content, new Object[]{userCpInfoMain.requireValidNick()});
                hb hbVar = new hb(20, this, userCpInfoMain);
                BasicConfig basicConfig = BasicConfig.INSTANCE;
                dialogManager.k(string, string2, basicConfig.getStringFromId(R.string.ensure), basicConfig.getStringFromId(R.string.cancel), (String) null, true, hbVar);
                return;
            }
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.bt_switch || (mvpPresenter = getMvpPresenter()) == null) {
            return;
        }
        final String cpId = userCpInfoMain.getCpId();
        if (cpId == null) {
            cpId = UiStateKt.toastDefault;
        }
        fxd fxdVar = mvpPresenter.a;
        HttpRequestCallBack<String> httpRequestCallBack = new HttpRequestCallBack<String>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$switchCouple$1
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
                    gs7.c(mvpView, minePresenter).J1(cpId);
                }
            }
        };
        Map defaultParams = fxdVar.getDefaultParams();
        defaultParams.put("cpId", cpId);
        fxdVar.getRequest(UriProvider.switchCouple(), defaultParams, httpRequestCallBack);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        String cpId;
        view.getClass();
        super.onViewCreated(view, bundle);
        e7().f.e(this, new qc0(4, new n0(this, 15)));
        CoupleListAdapter coupleListAdapter = (CoupleListAdapter) this.c;
        UserCpInfoMain userCpInfoMain = (UserCpInfoMain) e7().f.d();
        if (userCpInfoMain == null || (cpId = userCpInfoMain.getCpId()) == null) {
            cpId = UiStateKt.toastDefault;
        }
        coupleListAdapter.k(cpId);
        view.findViewById(R.id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: hq2
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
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

    public final void u2(List list) {
        S6(getString(R.string.couple_list_empty_tips), 0, list);
        if (list == null) {
            return;
        }
        if (list.isEmpty()) {
            fs2 fs2VarE7 = e7();
            UserCpInfoMain userCpInfoMainCreateEmpty = UserCpInfoMain.Companion.createEmpty();
            userCpInfoMainCreateEmpty.getClass();
            fs2VarE7.e.i(userCpInfoMainCreateEmpty);
            return;
        }
        List data = ((CoupleListAdapter) this.c).getData();
        data.getClass();
        UserCpInfoMain userCpInfoMain = (UserCpInfoMain) CollectionsKt.L(data);
        String cpId = userCpInfoMain != null ? userCpInfoMain.getCpId() : null;
        UserCpInfoMain userCpInfoMain2 = (UserCpInfoMain) e7().f.d();
        if (Intrinsics.b(cpId, userCpInfoMain2 != null ? userCpInfoMain2.getCpId() : null)) {
            return;
        }
        fs2 fs2VarE8 = e7();
        userCpInfoMain.getClass();
        fs2VarE8.e.i(userCpInfoMain);
        CoupleListAdapter coupleListAdapter = (CoupleListAdapter) this.c;
        String cpId2 = userCpInfoMain.getCpId();
        if (cpId2 == null) {
            cpId2 = UiStateKt.toastDefault;
        }
        coupleListAdapter.k(cpId2);
    }
}
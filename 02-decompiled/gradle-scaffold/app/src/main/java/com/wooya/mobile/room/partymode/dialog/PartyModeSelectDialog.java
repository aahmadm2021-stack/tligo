package com.wooya.mobile.room.partymode.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.room.bean.roommode.RoomModeInfoBean;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.partymode.adapter.PartyModeAdapter;
import com.wooya.mobile.room.partymode.dialog.PartyModeSelectDialog;
import com.wooya.mobile.room.partymode.presenter.PartyModePresenter;
import defpackage.dod;
import defpackage.kn9;
import defpackage.n66;
import defpackage.um3;
import defpackage.wq0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(PartyModePresenter.class)
public final class PartyModeSelectDialog extends BaseMvpDialogFragment<n66, PartyModePresenter> implements n66 {
    public um3 i;
    public final ta7 j;
    public final ta7 k;
    public final ta7 l;
    public final ArrayList m;
    public PartyModeAdapter n;

    public PartyModeSelectDialog() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i = 0;
        this.j = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: ln9
            public final /* synthetic */ PartyModeSelectDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                PartyModeSelectDialog partyModeSelectDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = partyModeSelectDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("roomModeId") : 0);
                    case 1:
                        Bundle arguments2 = partyModeSelectDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = partyModeSelectDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("roomSeat") : 0);
                }
            }
        });
        final int i2 = 1;
        this.k = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: ln9
            public final /* synthetic */ PartyModeSelectDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                PartyModeSelectDialog partyModeSelectDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = partyModeSelectDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("roomModeId") : 0);
                    case 1:
                        Bundle arguments2 = partyModeSelectDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = partyModeSelectDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("roomSeat") : 0);
                }
            }
        });
        final int i3 = 2;
        this.l = kotlin.a.a(lazyThreadSafetyMode, new Function0(this) { // from class: ln9
            public final /* synthetic */ PartyModeSelectDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                PartyModeSelectDialog partyModeSelectDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = partyModeSelectDialog.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("roomModeId") : 0);
                    case 1:
                        Bundle arguments2 = partyModeSelectDialog.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = partyModeSelectDialog.getArguments();
                        return Integer.valueOf(arguments3 != null ? arguments3.getInt("roomSeat") : 0);
                }
            }
        });
        this.m = new ArrayList();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // defpackage.n66
    public final void n1(RoomModeInfoBean roomModeInfoBean) {
        List<Integer> roomModeIds = roomModeInfoBean.getRoomModeIds();
        ArrayList arrayList = this.m;
        if (roomModeIds != null) {
            Iterator it = roomModeIds.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                SparseArray sparseArrayB = com.wooya.mobile.room.partymode.a.b(iIntValue, -1);
                if (sparseArrayB != null) {
                    arrayList.add(new dod(iIntValue, ((god) sparseArrayB.get(12)).a, ((god) sparseArrayB.get(14)).a, ((god) sparseArrayB.get(12)).b, ((god) sparseArrayB.get(14)).b));
                }
            }
        }
        PartyModeAdapter partyModeAdapter = this.n;
        if (partyModeAdapter != null) {
            partyModeAdapter.setNewData(arrayList);
        } else {
            Intrinsics.h("adapter");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        um3 um3VarBind = um3.bind(layoutInflater.inflate(R.layout.dialog_party_mode_select, viewGroup, false));
        um3VarBind.getClass();
        this.i = um3VarBind;
        ConstraintLayout constraintLayout = um3VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getChildFragmentManager().g0("PartyModeDetailDialog_RESULT_SAVE", this, new kn9(this));
        final PartyModePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            com.wooya.mobile.room.model.a aVar = mvpPresenter.a;
            HttpRequestCallBack<RoomModeInfoBean> httpRequestCallBack = new HttpRequestCallBack<RoomModeInfoBean>() { // from class: com.wooya.mobile.room.partymode.presenter.PartyModePresenter$getModeList$1
                public final void onFailure(int i, String str) {
                    n66 n66Var = (n66) mvpPresenter.getMvpView();
                    if (n66Var != null) {
                        n66Var.toast(str);
                    }
                }

                public final void onSuccess(String str, Object obj) {
                    n66 n66Var;
                    RoomModeInfoBean roomModeInfoBean = (RoomModeInfoBean) obj;
                    if (roomModeInfoBean == null || (n66Var = (n66) mvpPresenter.getMvpView()) == null) {
                        return;
                    }
                    n66Var.n1(roomModeInfoBean);
                }
            };
            aVar.getRequest(UriProvider.roomModeInfo(), aVar.getDefaultParams(), httpRequestCallBack);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        um3 um3Var = this.i;
        if (um3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        um3Var.b.setLayoutManager(new GridLayoutManager(getContext(), 3));
        um3 um3Var2 = this.i;
        if (um3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView recyclerView = um3Var2.b;
        PartyModeAdapter partyModeAdapter = new PartyModeAdapter(((Number) this.j.getValue()).intValue());
        this.n = partyModeAdapter;
        partyModeAdapter.setOnItemClickListener(new kn9(this));
        recyclerView.setAdapter(partyModeAdapter);
        um3 um3Var3 = this.i;
        if (um3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        um3Var3.b.addItemDecoration(new wq0((int) (n10.O(getContext()) - requireContext().getResources().getDimension(R.dimen.dp_62)), getResources().getDimension(R.dimen.dp_84), 0.0f));
    }
}
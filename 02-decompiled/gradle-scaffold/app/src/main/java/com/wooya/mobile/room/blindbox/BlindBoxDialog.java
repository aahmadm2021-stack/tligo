package com.wooya.mobile.room.blindbox;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.a0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.AppGlobalVariableKt;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.blindbox.BlindBoxConfig;
import com.tongdaxing.xchat_core.blindbox.BlindBoxGiftItem;
import com.tongdaxing.xchat_core.blindbox.BlindBoxNewest;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.blindbox.BlindBoxDialog;
import com.wooya.mobile.room.blindbox.BlindBoxRankDialog;
import com.wooya.mobile.room.blindbox.BlindBoxRecordDialog;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import com.wooya.mobile.ui.widget.recyclerview.AutoScrollRecyclerView;
import defpackage.bf;
import defpackage.ha;
import defpackage.iu9;
import defpackage.r46;
import defpackage.r51;
import defpackage.zj3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@ev2(BlindBoxPresenter.class)
public final class BlindBoxDialog extends BaseMvpDialogFragment<r46, BlindBoxPresenter> implements r46 {
    public zj3 i;
    public boolean j;
    public Function1 k;
    public Map l;
    public int m = 1;

        public final class AnonymousClass11 extends BaseQuickAdapter<String, BaseViewHolder> {
        public final void convert(BaseViewHolder baseViewHolder, Object obj) {
            String str = (String) obj;
            baseViewHolder.getClass();
            if (str == null) {
                return;
            }
            baseViewHolder.setText(R.id.tv, str);
        }

        public final Object getItem(int i) {
            List data = getData();
            if (data == null || data.isEmpty()) {
                return null;
            }
            return (String) getData().get(i % getData().size());
        }

        public final int getItemCount() {
            return Integer.MAX_VALUE;
        }

        public final int getItemViewType(int i) {
            return getDefItemViewType(i);
        }
    }

        public final class AnonymousClass2 extends BaseQuickAdapter<BlindBoxGiftItem, BaseViewHolder> {
        public final void convert(BaseViewHolder baseViewHolder, Object obj) {
            BlindBoxGiftItem blindBoxGiftItem = (BlindBoxGiftItem) obj;
            baseViewHolder.getClass();
            if (blindBoxGiftItem == null) {
                return;
            }
            com.tongdaxing.erban.libcommon.glide.a.o(baseViewHolder.getView(R.id.iv_gift), blindBoxGiftItem.getGiftUrl());
            baseViewHolder.getView(R.id.tv_coin).setText(String.valueOf(blindBoxGiftItem.getGoldNum()));
        }

        public final Object getItem(int i) {
            List data = getData();
            if (data == null || data.isEmpty()) {
                return null;
            }
            return (BlindBoxGiftItem) getData().get(i % getData().size());
        }

        public final int getItemCount() {
            return Integer.MAX_VALUE;
        }

        public final int getItemViewType(int i) {
            return getDefItemViewType(i);
        }
    }

    public final zj3 U6() {
        zj3 zj3Var = this.i;
        if (zj3Var != null) {
            return zj3Var;
        }
        Intrinsics.h("_binding");
        throw null;
    }

    public final void V6() {
        String resourceOnlinePathById;
        this.j = false;
        Map map = this.l;
        if (map != null) {
            CommonViewExtKt.setVisible(U6().h);
            BaseQuickAdapter adapter = U6().h.getAdapter();
            BaseQuickAdapter baseQuickAdapter = adapter instanceof BaseQuickAdapter ? adapter : null;
            if (baseQuickAdapter != null) {
                baseQuickAdapter.setNewData((List) map.get(String.valueOf(this.m)));
            }
        }
        CommonViewExtKt.setInvisible(U6().l);
        U6().l.m();
        U6().k.m();
        U6().k.setLoops(1);
        CommonViewExtKt.setInvisible(U6().k);
        CommonViewExtKt.setVisible(U6().f);
        U6().k.setCallback(new a(this));
        int i = this.m;
        if (i == 1) {
            AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
            String string = requireContext().getResources().getString(R.string.ic_blind_box1);
            string.getClass();
            resourceOnlinePathById = appGlobalVariable.getResourceOnlinePathById(string, false, n0f.h);
        } else if (i != 2) {
            AppGlobalVariable appGlobalVariable2 = AppGlobalVariable.INSTANCE;
            String string2 = requireContext().getResources().getString(R.string.ic_blind_box3);
            string2.getClass();
            resourceOnlinePathById = appGlobalVariable2.getResourceOnlinePathById(string2, false, n0f.h);
        } else {
            AppGlobalVariable appGlobalVariable3 = AppGlobalVariable.INSTANCE;
            String string3 = requireContext().getResources().getString(R.string.ic_blind_box2);
            string3.getClass();
            resourceOnlinePathById = appGlobalVariable3.getResourceOnlinePathById(string3, false, n0f.h);
        }
        String str = resourceOnlinePathById;
        CommonViewExtKt.setVisible(U6().f);
        a9b.h(U6().k, str, (SvgaLoading.SourceType) null, 0, 0, (iu9) null, new ha(this, 27), 46);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack, com.wooya.mobile.room.blindbox.BlindBoxPresenter$1] */
    public final void initiate() {
        String string;
        Bundle arguments = getArguments();
        int i = arguments != null ? arguments.getInt("initType") : 1;
        setCancelable(true);
        U6().h.setLayoutManager(new LinearLayoutManager(this.a, 0, false));
        U6().h.addItemDecoration(new r51(getResources().getDimensionPixelOffset(R.dimen.dp_8)));
        U6().h.setAdapter(new AnonymousClass2(R.layout.item_blindbox_gift));
        U6().o.setSelect(i == 1);
        U6().n.setSelect(i == 2);
        U6().m.setSelect(i == 3);
        U6().f.setImageResource(R.mipmap.icon_blind_box_gift_primary_big);
        this.m = i;
        if (i == 1) {
            U6().f.setImageResource(R.mipmap.icon_blind_box_gift_primary_big);
        } else if (i == 2) {
            U6().f.setImageResource(R.mipmap.icon_blind_box_gift_intermediate_big);
        } else if (i == 3) {
            U6().f.setImageResource(R.mipmap.icon_blind_box_gift_advanced_big);
        }
        U6().o.setOnClickListener(new View.OnClickListener() { // from class: j51
            public final void onClick(View view) {
                BlindBoxDialog blindBoxDialog = this.a;
                blindBoxDialog.U6().m.setSelect(false);
                blindBoxDialog.U6().n.setSelect(false);
                blindBoxDialog.U6().o.setSelect(true);
                blindBoxDialog.U6().f.setImageResource(R.mipmap.icon_blind_box_gift_primary_big);
                if (blindBoxDialog.m == 1) {
                    return;
                }
                blindBoxDialog.m = 1;
                blindBoxDialog.V6();
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_switch_blind_box);
            }
        });
        U6().n.setOnClickListener(new View.OnClickListener() { // from class: k51
            public final void onClick(View view) {
                BlindBoxDialog blindBoxDialog = this.a;
                blindBoxDialog.U6().m.setSelect(false);
                blindBoxDialog.U6().n.setSelect(true);
                blindBoxDialog.U6().o.setSelect(false);
                blindBoxDialog.U6().f.setImageResource(R.mipmap.icon_blind_box_gift_intermediate_big);
                if (blindBoxDialog.m == 2) {
                    return;
                }
                blindBoxDialog.m = 2;
                blindBoxDialog.V6();
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_switch_blind_box);
            }
        });
        U6().m.setOnClickListener(new View.OnClickListener() { // from class: l51
            public final void onClick(View view) {
                BlindBoxDialog blindBoxDialog = this.a;
                blindBoxDialog.U6().m.setSelect(true);
                blindBoxDialog.U6().n.setSelect(false);
                blindBoxDialog.U6().o.setSelect(false);
                blindBoxDialog.U6().f.setImageResource(R.mipmap.icon_blind_box_gift_advanced_big);
                if (blindBoxDialog.m == 3) {
                    return;
                }
                blindBoxDialog.m = 3;
                blindBoxDialog.V6();
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_switch_blind_box);
            }
        });
        U6().c.setOnClickListener(new View.OnClickListener() { // from class: m51
            public final void onClick(View view) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_blind_box_record_icon);
                BlindBoxRecordDialog blindBoxRecordDialog = new BlindBoxRecordDialog();
                a0 childFragmentManager = this.a.getChildFragmentManager();
                childFragmentManager.getClass();
                blindBoxRecordDialog.show(childFragmentManager, "BlindBoxRecordDialog");
            }
        });
        U6().d.setOnClickListener(new View.OnClickListener() { // from class: n51
            public final void onClick(View view) {
                int i2 = CommonWebViewActivity.S;
                BlindBoxDialog blindBoxDialog = this.a;
                Context contextRequireContext = blindBoxDialog.requireContext();
                contextRequireContext.getClass();
                f18.H0(contextRequireContext, BaseUrl.BLIND_BOX_RULE + "?blindBoxType=" + blindBoxDialog.m);
            }
        });
        U6().b.setOnClickListener(new View.OnClickListener() { // from class: o51
            public final void onClick(View view) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_blind_box_rank);
                new BlindBoxRankDialog().show(this.a.getChildFragmentManager(), "BlindBoxRankDialog");
            }
        });
        U6().g.setOnClickListener(new View.OnClickListener() { // from class: p51
            public final void onClick(View view) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_blind_box_rank);
                new BlindBoxRankDialog().show(this.a.getChildFragmentManager(), "BlindBoxRankDialog");
            }
        });
        U6().e.setOnClickListener(new View.OnClickListener() { // from class: q51
            public final void onClick(View view) {
                BlindBoxDialog blindBoxDialog = this.a;
                Function1 function1 = blindBoxDialog.k;
                if (function1 != null) {
                    int i2 = blindBoxDialog.m;
                    int i3 = 1;
                    if (i2 != 1) {
                        i3 = 2;
                        if (i2 != 2) {
                            i3 = 3;
                        }
                    }
                    function1.invoke(Integer.valueOf(i3));
                }
                blindBoxDialog.dismiss();
            }
        });
        U6().i.setLayoutManager(new LinearLayoutManager(this.a, 0, false));
        AutoScrollRecyclerView autoScrollRecyclerView = U6().i;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("name")) == null) {
            string = UiStateKt.toastDefault;
        }
        autoScrollRecyclerView.setAdapter(new AnonymousClass11(R.layout.item_blind_box_notice, y42.d(new String[]{getString(R.string.blindbox_gift_welcome_to_room, new Object[]{string})})));
        final BlindBoxPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            bf bfVar = mvpPresenter.a;
            final ?? r3 = new HttpRequestCallBack<BlindBoxConfig>() { // from class: com.wooya.mobile.room.blindbox.BlindBoxPresenter.1
                public final void onSuccess(String str, Object obj) {
                    BlindBoxConfig blindBoxConfig = (BlindBoxConfig) obj;
                    BlindBoxPresenter blindBoxPresenter = BlindBoxPresenter.this;
                    if (blindBoxPresenter.getMvpView() != null) {
                        ((r46) blindBoxPresenter.getMvpView()).k0(blindBoxConfig);
                    }
                }

                public final void onFailure(int i2, String str) {
                }
            };
            bfVar.getClass();
            BlindBoxConfig blindBoxConfig = bf.a;
            if (blindBoxConfig != null) {
                r3.onSuccess(UiStateKt.toastDefault, blindBoxConfig);
            } else {
                bfVar.getRequest(UriProvider.getBlindBoxGiftList(), bfVar.getDefaultParams(), new HttpRequestCallBack<BlindBoxConfig>() { // from class: com.wooya.mobile.room.blindbox.model.BlindBoxModel$getBlindBoxGiftList$1
                    public final void onSuccess(String str, Object obj) {
                        BlindBoxConfig blindBoxConfig2 = (BlindBoxConfig) obj;
                        if (blindBoxConfig2 != null) {
                            bf.a = blindBoxConfig2;
                        }
                        r3.onSuccess(str, blindBoxConfig2);
                    }

                    public final void onFailure(int i2, String str) {
                    }
                });
            }
        }
        final BlindBoxPresenter mvpPresenter2 = getMvpPresenter();
        if (mvpPresenter2 != null) {
            Bundle arguments3 = getArguments();
            long j = arguments3 != null ? arguments3.getLong("roomId") : 0L;
            bf bfVar2 = mvpPresenter2.a;
            HttpRequestCallBack<List<BlindBoxNewest>> httpRequestCallBack = new HttpRequestCallBack<List<BlindBoxNewest>>() { // from class: com.wooya.mobile.room.blindbox.BlindBoxPresenter.4
                public final void onSuccess(String str, Object obj) {
                    List list = (List) obj;
                    BlindBoxPresenter blindBoxPresenter = BlindBoxPresenter.this;
                    if (blindBoxPresenter.getMvpView() != null) {
                        ((r46) blindBoxPresenter.getMvpView()).o3(list);
                    }
                }

                public final void onFailure(int i2, String str) {
                }
            };
            bfVar2.getClass();
            Map defaultParams = bfVar2.getDefaultParams();
            defaultParams.put("roomId", String.valueOf(j));
            bfVar2.getRequest(UriProvider.getBlindBoxNewestDrawRecord(), defaultParams, httpRequestCallBack);
        }
    }

    @Override // defpackage.r46
    public final void k0(BlindBoxConfig blindBoxConfig) {
        if (blindBoxConfig != null) {
            Map giftMap = blindBoxConfig.getGiftMap();
            if (giftMap != null) {
                this.l = giftMap;
            }
            V6();
            if (U6().j.getDrawable() != null) {
                return;
            }
            AppGlobalVariableKt.loadSvgaByOnlineId$default(U6().j, R.string.ic_blind_box_bg, (fwc) null, (Function0) null, 6, (Object) null);
        }
    }

    @Override // defpackage.r46
    public final void o3(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(z42.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BlindBoxNewest blindBoxNewest = (BlindBoxNewest) it.next();
            arrayList.add(getString(R.string.blindbox_gift_congratulations_tip, new Object[]{blindBoxNewest.getNick(), blindBoxNewest.getGiftName(), String.valueOf(blindBoxNewest.getGiftNum())}));
        }
        BaseQuickAdapter adapter = U6().i.getAdapter();
        BaseQuickAdapter baseQuickAdapter = adapter instanceof BaseQuickAdapter ? adapter : null;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setNewData(arrayList);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        zj3 zj3VarBind = zj3.bind(layoutInflater.inflate(R.layout.dialog_blind_box, viewGroup, false));
        zj3VarBind.getClass();
        this.i = zj3VarBind;
        ConstraintLayout constraintLayout = zj3VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        U6().k.setCallback((n8b) null);
        U6().l.setCallback((n8b) null);
        U6().j.d();
        U6().k.d();
        U6().l.d();
        this.k = null;
    }
}
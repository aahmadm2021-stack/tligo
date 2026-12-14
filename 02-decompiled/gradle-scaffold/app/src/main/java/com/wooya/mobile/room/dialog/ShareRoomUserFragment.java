package com.wooya.mobile.room.dialog;

import com.wooya.mobile.R;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.roomdb.AppDatabase;
import com.tongdaxing.xchat_core.roomdb.ShareDao;
import com.tongdaxing.xchat_core.share.ShareMemberInfo;
import com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import defpackage.bsb;
import defpackage.csb;
import defpackage.do3;
import defpackage.esb;
import defpackage.gs7;
import defpackage.krb;
import defpackage.u;
import defpackage.vda;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class ShareRoomUserFragment extends Hilt_ShareRoomUserFragment implements ItemListViewWrapperDelegate<ShareMemberInfo> {
    public do3 f;
    public final h42 g;
    public krb h;
    public final int i;
    public final ta7 j;

    public ShareRoomUserFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.wooya.mobile.room.dialog.ShareRoomUserFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Fragment m١٧٤invoke() {
                return this;
            }
        };
        final ta7 ta7VarA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<qde>() { // from class: com.wooya.mobile.room.dialog.ShareRoomUserFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final qde invoke() {
                return (qde) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.g = new h42(dka.a.b(ShareViewModel.class), new Function0<pde>() { // from class: com.wooya.mobile.room.dialog.ShareRoomUserFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return ((qde) ta7VarA.getValue()).getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.room.dialog.ShareRoomUserFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final lde invoke() {
                lde defaultViewModelProviderFactory;
                az5 az5Var = (qde) ta7VarA.getValue();
                az5 az5Var2 = az5Var instanceof az5 ? az5Var : null;
                return (az5Var2 == null || (defaultViewModelProviderFactory = az5Var2.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        }, new Function0<mv2>() { // from class: com.wooya.mobile.room.dialog.ShareRoomUserFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final mv2 invoke() {
                mv2 mv2Var;
                Function0 function2 = function1;
                if (function2 != null && (mv2Var = (mv2) function2.invoke()) != null) {
                    return mv2Var;
                }
                az5 az5Var = (qde) ta7VarA.getValue();
                az5 az5Var2 = az5Var instanceof az5 ? az5Var : null;
                return az5Var2 != null ? az5Var2.getDefaultViewModelCreationExtras() : lv2.b;
            }
        });
        this.i = ShareViewModel.Companion.getTYPE_ROOM();
        this.j = kotlin.a.b(new h3b(this, 13));
    }

    public final List S6() {
        if (!isAdded()) {
            return EmptyList.INSTANCE;
        }
        krb krbVar = this.h;
        if (krbVar == null) {
            Intrinsics.h("_itemListViewWrapper");
            throw null;
        }
        List data = krbVar.getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (((ShareMemberInfo) obj).isSelect()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(z42.o(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((ShareMemberInfo) it.next()).getUid()));
        }
        return arrayList2;
    }

    public final int T6() {
        return ((Number) this.j.getValue()).intValue();
    }

    public final ShareViewModel U6() {
        return (ShareViewModel) this.g.getValue();
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final /* bridge */ void listViewControllerOnItemChildSelected(ShareMemberInfo shareMemberInfo, int i, View view) {
        super.listViewControllerOnItemChildSelected(shareMemberInfo, i, view);
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final void listViewControllerOnItemSelected(ShareMemberInfo shareMemberInfo, int i) {
        ShareMemberInfo shareMemberInfo2 = shareMemberInfo;
        shareMemberInfo2.getClass();
        krb krbVar = this.h;
        if (krbVar == null) {
            Intrinsics.h("_itemListViewWrapper");
            throw null;
        }
        krbVar.notifyItemChanged(shareMemberInfo2, i);
        do3 do3Var = this.f;
        if (do3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = do3Var.e;
        krb krbVar2 = this.h;
        if (krbVar2 == null) {
            Intrinsics.h("_itemListViewWrapper");
            throw null;
        }
        CommonViewExtKt.selected(appCompatTextView, krbVar2.c > 0);
        getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("ShareRoomUserFragment_RESULT_LIST", S6())}), "ShareRoomUserFragment_RESULT");
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = do3.g;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        do3 do3Var = (do3) hbe.inflateInternal(layoutInflater, R.layout.dialog_share_room_user, viewGroup, false, (Object) null);
        do3Var.getClass();
        this.f = do3Var;
        View root = do3Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        int i = 1;
        if (roomInfo != null) {
            ShareDao shareDaoLocalShareDao = AppDatabase.Companion.getDatabase().localShareDao();
            String localShareKey = roomInfo.getLocalShareKey();
            localShareKey.getClass();
            shareDaoLocalShareDao.getShareLocalInfo(localShareKey).f(CoroutineThread.getRxJavaIo()).b(ls.a()).d(new ConsumerSingleObserver(new vda(new z9a(this, 25), 27), new sqb(new x5b(22), 1)));
        }
        do3 do3Var = this.f;
        if (do3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int i2 = 0;
        CommonViewExtKt.selected(do3Var.e, false);
        do3 do3Var2 = this.f;
        if (do3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        View root = do3Var2.getRoot();
        root.getClass();
        krb krbVar = new krb(this, root, T6());
        krbVar.set_itemListViewWrapperDelegate(this);
        krbVar.doLoadNextPageData();
        this.h = krbVar;
        int i3 = 17;
        U6().get_shareMemberList().e(this, new u(i3, new esb(this, i)));
        U6().get_hasShareUidsList().e(this, new u(i3, new esb(this, 2)));
        U6().get_shareSuccess().e(this, new u(i3, new esb(this, 3)));
        U6().get_uiState().e(this, new u(i3, new esb(this, i2)));
        do3 do3Var3 = this.f;
        if (do3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = do3Var3.c;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new bsb(appCompatTextView, this));
        }
        do3 do3Var4 = this.f;
        if (do3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatTextView appCompatTextView2 = do3Var4.e;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setOnClickListener(new csb(appCompatTextView2, this));
        }
        if (T6() == 0) {
            do3 do3Var5 = this.f;
            if (do3Var5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            do3Var5.b.setHint(R.string.share_search_hint2);
        }
        if (T6() == 3) {
            do3 do3Var6 = this.f;
            if (do3Var6 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            do3Var6.d.changeSolidColor(-67093);
            do3 do3Var7 = this.f;
            if (do3Var7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(do3Var7.e);
            do3 do3Var8 = this.f;
            if (do3Var8 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            do3Var8.b.setBackgroundResource(R.drawable.shape_r_16_ffbb22);
            do3 do3Var9 = this.f;
            if (do3Var9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            do3Var9.b.setHintTextColor(-4699904);
            do3 do3Var10 = this.f;
            if (do3Var10 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            do3Var10.b.setTextColor(-4699904);
            do3 do3Var11 = this.f;
            if (do3Var11 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            do3Var11.c.setTextColor(-4699904);
            do3 do3Var12 = this.f;
            if (do3Var12 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            do3Var12.b.setCompoundDrawableTintList(ColorStateList.valueOf(-4699904));
            do3 do3Var13 = this.f;
            if (do3Var13 != null) {
                CommonViewExtKt.setVisible(do3Var13.f);
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final void refreshOrLoadMore(int i) {
        do3 do3Var = this.f;
        if (do3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        String strM = gs7.m(do3Var.b);
        int iT6 = T6();
        if (iT6 == 0) {
            U6().getChatList(i, strM);
            return;
        }
        if (iT6 == 1) {
            U6().getShareFriendsList(i, strM);
        } else if (iT6 == 2) {
            U6().getFansList(i, strM);
        } else if (iT6 == 3) {
            U6().getAllUserList(i, strM);
        }
    }
}
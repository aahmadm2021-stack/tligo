package com.wooya.mobile.ui.club.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubMemberBean;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.roomdb.AppDatabase;
import com.tongdaxing.xchat_core.roomdb.ShareDao;
import com.tongdaxing.xchat_core.share.ShareMemberInfo;
import com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import com.wooya.mobile.ui.club.dialog.ShareUserFragment;
import defpackage.ctb;
import defpackage.do3;
import defpackage.etb;
import defpackage.gs7;
import defpackage.irb;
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
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Self / Owner View, Family / Club Hierarchy (Leader vs Admin vs Member)
 * Self / Owner View Signals: getCurrentUserId
 * Domain Role Signals: clubMembers
 * Key Role Branches:
 *   - L264 [Self vs Other]: if (shareMemberInfo2.getUid() == T6().getCurrentUserId()) {
 */

public final class ShareUserFragment extends Hilt_ShareUserFragment implements ItemListViewWrapperDelegate<ShareMemberInfo> {
    public do3 f;
    public final h42 g;
    public irb h;
    public final ta7 i;
    public final ta7 j;
    public final ta7 k;
    public final ta7 l;

    public ShareUserFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.wooya.mobile.ui.club.dialog.ShareUserFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Fragment m١٩٤invoke() {
                return this;
            }
        };
        final ta7 ta7VarA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<qde>() { // from class: com.wooya.mobile.ui.club.dialog.ShareUserFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final qde invoke() {
                return (qde) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.g = new h42(dka.a.b(ShareViewModel.class), new Function0<pde>() { // from class: com.wooya.mobile.ui.club.dialog.ShareUserFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return ((qde) ta7VarA.getValue()).getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.ui.club.dialog.ShareUserFragment$special$$inlined$viewModels$default$5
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
        }, new Function0<mv2>() { // from class: com.wooya.mobile.ui.club.dialog.ShareUserFragment$special$$inlined$viewModels$default$4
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
        final int i = 0;
        this.i = kotlin.a.b(new Function0(this) { // from class: btb
            public final /* synthetic */ ShareUserFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                ShareUserFragment shareUserFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = shareUserFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("shareType") : 0);
                    case 1:
                        Bundle arguments2 = shareUserFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("dataType") : 0);
                    case 2:
                        Bundle arguments3 = shareUserFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelable("clubBean");
                        }
                        return null;
                    default:
                        Bundle arguments4 = shareUserFragment.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getParcelableArrayList("clubMembers");
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.j = kotlin.a.b(new Function0(this) { // from class: btb
            public final /* synthetic */ ShareUserFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                ShareUserFragment shareUserFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = shareUserFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("shareType") : 0);
                    case 1:
                        Bundle arguments2 = shareUserFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("dataType") : 0);
                    case 2:
                        Bundle arguments3 = shareUserFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelable("clubBean");
                        }
                        return null;
                    default:
                        Bundle arguments4 = shareUserFragment.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getParcelableArrayList("clubMembers");
                        }
                        return null;
                }
            }
        });
        final int i3 = 2;
        this.k = kotlin.a.b(new Function0(this) { // from class: btb
            public final /* synthetic */ ShareUserFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                ShareUserFragment shareUserFragment = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = shareUserFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("shareType") : 0);
                    case 1:
                        Bundle arguments2 = shareUserFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("dataType") : 0);
                    case 2:
                        Bundle arguments3 = shareUserFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelable("clubBean");
                        }
                        return null;
                    default:
                        Bundle arguments4 = shareUserFragment.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getParcelableArrayList("clubMembers");
                        }
                        return null;
                }
            }
        });
        final int i4 = 3;
        this.l = kotlin.a.b(new Function0(this) { // from class: btb
            public final /* synthetic */ ShareUserFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                ShareUserFragment shareUserFragment = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = shareUserFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("shareType") : 0);
                    case 1:
                        Bundle arguments2 = shareUserFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("dataType") : 0);
                    case 2:
                        Bundle arguments3 = shareUserFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelable("clubBean");
                        }
                        return null;
                    default:
                        Bundle arguments4 = shareUserFragment.getArguments();
                        if (arguments4 != null) {
                            return arguments4.getParcelableArrayList("clubMembers");
                        }
                        return null;
                }
            }
        });
    }

    public final int S6() {
        return ((Number) this.i.getValue()).intValue();
    }

    public final ShareViewModel T6() {
        return (ShareViewModel) this.g.getValue();
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final /* bridge */ void listViewControllerOnItemChildSelected(ShareMemberInfo shareMemberInfo, int i, View view) {
        super.listViewControllerOnItemChildSelected(shareMemberInfo, i, view);
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final void listViewControllerOnItemSelected(ShareMemberInfo shareMemberInfo, int i) {
        DynamicClubMemberBean dynamicClubMemberBean;
        EmptyList arrayList;
        Object next;
        ShareMemberInfo shareMemberInfo2 = shareMemberInfo;
        shareMemberInfo2.getClass();
        if (shareMemberInfo2.getUid() == T6().getCurrentUserId()) { // [ROLE: Self vs Other]
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.l.getValue();
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((DynamicClubMemberBean) next).getUid() != shareMemberInfo2.getUid());
            dynamicClubMemberBean = (DynamicClubMemberBean) next;
        } else {
            dynamicClubMemberBean = null;
        }
        if (dynamicClubMemberBean == null || S6() != ShareViewModel.Companion.getTYPE_CLUB_MANAGER()) {
            int iS6 = S6();
            ShareViewModel.Companion companion = ShareViewModel.Companion;
            if ((iS6 == companion.getTYPE_CLUB_MANAGER() || iS6 == companion.getTYPE_CLUB_OWNER()) && shareMemberInfo2.getCharmLevel() < 5 && shareMemberInfo2.getVideoRoomExperLevel() < 5) {
                SingleToastUtil.showToast(R.string.club_managers_invite_tip);
                return;
            }
            irb irbVar = this.h;
            if (irbVar == null) {
                Intrinsics.h("_itemListViewWrapper");
                throw null;
            }
            if (irbVar.d >= 5 && !shareMemberInfo2.isSelect()) {
                SingleToastUtil.showToast(R.string.select_user_max_5);
                return;
            }
            irb irbVar2 = this.h;
            if (irbVar2 == null) {
                Intrinsics.h("_itemListViewWrapper");
                throw null;
            }
            irbVar2.notifyItemChanged(shareMemberInfo2, i);
            do3 do3Var = this.f;
            if (do3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            AppCompatTextView appCompatTextView = do3Var.e;
            irb irbVar3 = this.h;
            if (irbVar3 == null) {
                Intrinsics.h("_itemListViewWrapper");
                throw null;
            }
            CommonViewExtKt.selected(appCompatTextView, irbVar3.d > 0);
            if (isAdded()) {
                irb irbVar4 = this.h;
                if (irbVar4 == null) {
                    Intrinsics.h("_itemListViewWrapper");
                    throw null;
                }
                List data = irbVar4.getData();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : data) {
                    if (((ShareMemberInfo) obj).isSelect()) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = new ArrayList(z42.o(arrayList3, 10));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Long.valueOf(((ShareMemberInfo) it2.next()).getUid()));
                }
            } else {
                arrayList = EmptyList.INSTANCE;
            }
            getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("ShareUserFragment_RESULT_UID_LIST", arrayList)}), "ShareUserFragment_RESULT");
        }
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
        int iS6 = S6();
        ShareViewModel.Companion companion = ShareViewModel.Companion;
        int i = 2;
        if (iS6 == companion.getTYPE_CLUB_OWNER() || iS6 == companion.getTYPE_CLUB_MANAGER()) {
            ShareDao shareDaoLocalShareDao = AppDatabase.Companion.getDatabase().localShareDao();
            DynamicClubBean dynamicClubBean = (DynamicClubBean) this.k.getValue();
            Long lValueOf = dynamicClubBean != null ? Long.valueOf(dynamicClubBean.getClubId()) : null;
            shareDaoLocalShareDao.getShareLocalInfo("club_" + lValueOf + "_" + S6()).f(CoroutineThread.getRxJavaIo()).b(ls.a()).d(new ConsumerSingleObserver(new vda(new z9a(this, 26), 28), new sqb(new x5b(23), 2)));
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
        irb irbVar = new irb(this, root, ((Number) this.j.getValue()).intValue(), (ArrayList) this.l.getValue());
        irbVar.set_itemListViewWrapperDelegate(this);
        irbVar.doLoadNextPageData();
        this.h = irbVar;
        int i3 = 21;
        T6().get_shareMemberList().e(this, new u(i3, new etb(this, 1)));
        T6().get_hasShareUidsList().e(this, new u(i3, new etb(this, i)));
        T6().get_shareSuccess().e(this, new u(i3, new etb(this, 3)));
        T6().get_uiState().e(this, new u(i3, new etb(this, i2)));
        int iS7 = S6();
        if (iS7 == companion.getTYPE_CLUB_MANAGER() || iS7 == companion.getTYPE_CLUB_OWNER()) {
            do3 do3Var3 = this.f;
            if (do3Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            do3Var3.e.setText(R.string.invite_text);
        }
        do3 do3Var4 = this.f;
        if (do3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = do3Var4.c;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new ctb(appCompatTextView, this));
        }
        do3 do3Var5 = this.f;
        if (do3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatTextView appCompatTextView2 = do3Var5.e;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setOnClickListener(new a(appCompatTextView2, this));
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
        int iIntValue = ((Number) this.j.getValue()).intValue();
        if (iIntValue == 0) {
            T6().getFollowList(i, strM);
            return;
        }
        if (iIntValue == 2) {
            T6().getFansList(i, strM);
        } else if (iIntValue == 1) {
            T6().getShareFriendsList(i, strM);
        } else if (iIntValue == 3) {
            T6().getSearchUserList(strM);
        }
    }
}
package com.wooya.mobile.ui.sud.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.roomdb.AppDatabase;
import com.tongdaxing.xchat_core.share.ShareMemberInfo;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.sud.bean.SudGameInfoBean;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import com.wooya.mobile.ui.sud.dialog.SudGameUserFragment;
import defpackage.bgc;
import defpackage.g2c;
import defpackage.gs7;
import defpackage.jrb;
import defpackage.mo3;
import defpackage.u;
import defpackage.zfc;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.LinkedHashMap;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class SudGameUserFragment extends Hilt_SudGameUserFragment implements ItemListViewWrapperDelegate<ShareMemberInfo> {
    public mo3 f;
    public final h42 g;
    public jrb h;
    public final ta7 i;
    public final ta7 j;
    public final ta7 k;
    public boolean l;
    public final LinkedHashMap m;

    public SudGameUserFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.wooya.mobile.ui.sud.dialog.SudGameUserFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Fragment m٢٣٩invoke() {
                return this;
            }
        };
        final ta7 ta7VarA = a.a(LazyThreadSafetyMode.NONE, new Function0<qde>() { // from class: com.wooya.mobile.ui.sud.dialog.SudGameUserFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final qde invoke() {
                return (qde) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.g = new h42(dka.a.b(ShareViewModel.class), new Function0<pde>() { // from class: com.wooya.mobile.ui.sud.dialog.SudGameUserFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return ((qde) ta7VarA.getValue()).getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.ui.sud.dialog.SudGameUserFragment$special$$inlined$viewModels$default$5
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
        }, new Function0<mv2>() { // from class: com.wooya.mobile.ui.sud.dialog.SudGameUserFragment$special$$inlined$viewModels$default$4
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
        this.i = a.b(new Function0(this) { // from class: yfc
            public final /* synthetic */ SudGameUserFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                SudGameUserFragment sudGameUserFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = sudGameUserFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("dataType") : 0);
                    case 1:
                        Bundle arguments2 = sudGameUserFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = sudGameUserFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("gameMark");
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.j = a.b(new Function0(this) { // from class: yfc
            public final /* synthetic */ SudGameUserFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                SudGameUserFragment sudGameUserFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = sudGameUserFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("dataType") : 0);
                    case 1:
                        Bundle arguments2 = sudGameUserFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = sudGameUserFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("gameMark");
                        }
                        return null;
                }
            }
        });
        final int i3 = 2;
        this.k = a.b(new Function0(this) { // from class: yfc
            public final /* synthetic */ SudGameUserFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                SudGameUserFragment sudGameUserFragment = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = sudGameUserFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("dataType") : 0);
                    case 1:
                        Bundle arguments2 = sudGameUserFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("roomId") : 0L);
                    default:
                        Bundle arguments3 = sudGameUserFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getString("gameMark");
                        }
                        return null;
                }
            }
        });
        this.m = new LinkedHashMap();
    }

    public final int S6() {
        return ((Number) this.i.getValue()).intValue();
    }

    public final ShareViewModel T6() {
        return (ShareViewModel) this.g.getValue();
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final void listViewControllerOnItemChildSelected(ShareMemberInfo shareMemberInfo, int i, View view) {
        shareMemberInfo.getClass();
        jrb jrbVar = this.h;
        if (jrbVar == null) {
            Intrinsics.h("_itemListViewWrapper");
            throw null;
        }
        ShareMemberInfo shareMemberInfo2 = (ShareMemberInfo) CollectionsKt.N(i, jrbVar.getData());
        if (shareMemberInfo2 == null) {
            return;
        }
        if (shareMemberInfo2.getCharmLevel() >= 2 || shareMemberInfo2.getVideoRoomExperLevel() >= 2) {
            Long lValueOf = Long.valueOf(shareMemberInfo2.getUid());
            LinkedHashMap linkedHashMap = this.m;
            Long l = (Long) linkedHashMap.get(lValueOf);
            if (System.currentTimeMillis() - (l != null ? l.longValue() : 0L) < 1000) {
                return;
            }
            linkedHashMap.put(Long.valueOf(shareMemberInfo2.getUid()), Long.valueOf(System.currentTimeMillis()));
            SudGameInfoBean sudGameInfo = AvRoomDataManager.get().getSudGameInfo();
            if (sudGameInfo != null) {
                T6().inviteSudGameUser(sudGameInfo, shareMemberInfo2.getUid());
            }
            int iS6 = S6();
            ta7 ta7Var = this.k;
            if (iS6 == 3) {
                String str = (String) ta7Var.getValue();
                GameConfigBean.Companion companion = GameConfigBean.Companion;
                if (Intrinsics.b(str, companion.getGAME_MARK_LUDO())) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.room_invite_1710);
                    return;
                } else {
                    if (Intrinsics.b(str, companion.getGAME_MARK_DOMINO())) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.room_invite_1760);
                        return;
                    }
                    return;
                }
            }
            if (iS6 == 5) {
                String str2 = (String) ta7Var.getValue();
                GameConfigBean.Companion companion2 = GameConfigBean.Companion;
                if (Intrinsics.b(str2, companion2.getGAME_MARK_LUDO())) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Recent_contacts_invite_1710);
                    return;
                } else {
                    if (Intrinsics.b(str2, companion2.getGAME_MARK_DOMINO())) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Recent_contacts_invite_1760);
                        return;
                    }
                    return;
                }
            }
            if (iS6 == 1) {
                String str3 = (String) ta7Var.getValue();
                GameConfigBean.Companion companion3 = GameConfigBean.Companion;
                if (Intrinsics.b(str3, companion3.getGAME_MARK_LUDO())) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Friends_invite_1710);
                    return;
                } else {
                    if (Intrinsics.b(str3, companion3.getGAME_MARK_DOMINO())) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Friends_invite_1760);
                        return;
                    }
                    return;
                }
            }
            if (iS6 == 2) {
                String str4 = (String) ta7Var.getValue();
                GameConfigBean.Companion companion4 = GameConfigBean.Companion;
                if (Intrinsics.b(str4, companion4.getGAME_MARK_LUDO())) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Fans_invite_1710);
                } else if (Intrinsics.b(str4, companion4.getGAME_MARK_DOMINO())) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Fans_invite_1760);
                }
            }
        }
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final /* bridge */ void listViewControllerOnItemSelected(ShareMemberInfo shareMemberInfo, int i) {
        super.listViewControllerOnItemSelected(shareMemberInfo, i);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = mo3.e;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        mo3 mo3Var = (mo3) hbe.inflateInternal(layoutInflater, R.layout.dialog_sud_game_user_list, viewGroup, false, (Object) null);
        mo3Var.getClass();
        this.f = mo3Var;
        if (mo3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        View root = mo3Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onResume() {
        super.onResume();
        if (this.l) {
            return;
        }
        this.l = true;
        jrb jrbVar = this.h;
        if (jrbVar != null) {
            jrbVar.doLoadNextPageData();
        } else {
            Intrinsics.h("_itemListViewWrapper");
            throw null;
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        SudGameInfoBean sudGameInfo = AvRoomDataManager.get().getSudGameInfo();
        int i = 3;
        if (sudGameInfo != null) {
            AppDatabase.Companion.getDatabase().localShareDao().getShareLocalInfo(sudGameInfo.getLocalShareKey()).f(CoroutineThread.getRxJavaIo()).b(ls.a()).d(new ConsumerSingleObserver(new ptb(new g2c(this, i), 27), new sqb(new qtb(7), 8)));
        }
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jLongValue = ((Number) this.j.getValue()).longValue();
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        SudGameUserFragment$onViewCreated$$inlined$observeRoomEvent$1 sudGameUserFragment$onViewCreated$$inlined$observeRoomEvent$1 = new SudGameUserFragment$onViewCreated$$inlined$observeRoomEvent$1(jLongValue, null, this);
        char c = 1;
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, sudGameUserFragment$onViewCreated$$inlined$observeRoomEvent$1, 1, (Object) null);
        mo3 mo3Var = this.f;
        if (mo3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        View root = mo3Var.getRoot();
        root.getClass();
        jrb jrbVar = new jrb(this, root, S6());
        jrbVar.set_itemListViewWrapperDelegate(this);
        this.h = jrbVar;
        int i2 = 22;
        T6().get_shareMemberList().e(this, new u(i2, new bgc(this, c == true ? 1 : 0)));
        T6().get_hasShareUidsList().e(this, new u(i2, new bgc(this, 2)));
        T6().get_uiState().e(this, new u(i2, new bgc(this, 0)));
        mo3 mo3Var2 = this.f;
        if (mo3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = mo3Var2.d;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new zfc(appCompatTextView, this));
        }
        mo3 mo3Var3 = this.f;
        if (mo3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(mo3Var3.c, S6() != 3);
        if (S6() == 5) {
            mo3 mo3Var4 = this.f;
            if (mo3Var4 != null) {
                mo3Var4.b.setHint(getString(R.string.share_search_hint2));
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
    }

    @Override // com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate
    public final void refreshOrLoadMore(int i) {
        mo3 mo3Var = this.f;
        if (mo3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        String strM = gs7.m(mo3Var.b);
        int iS6 = S6();
        if (iS6 == 0) {
            T6().getFollowList(i, strM);
            return;
        }
        if (iS6 == 2) {
            T6().getFansList(i, strM);
            return;
        }
        if (iS6 == 1) {
            T6().getShareFriendsList(i, strM);
            return;
        }
        if (iS6 == 5) {
            T6().getRecentContactsList(i, strM);
        } else if (iS6 == 3) {
            T6().getRoomUserList(((Number) this.j.getValue()).longValue(), i);
        } else {
            T6().getSearchUserList(strM);
        }
    }
}
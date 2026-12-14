package com.wooya.mobile.ui.home.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import androidx.compose.runtime.j;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.gift.IGiftCore;
import com.tongdaxing.xchat_core.user.bean.relation.UserRelationBindBean;
import com.tongdaxing.xchat_core.user.bean.relation.UserRelationGradleInfoRewardBean;
import com.tongdaxing.xchat_core.user.bean.relation.UserRelationTaskBean;
import com.tongdaxing.xchat_core.user.bean.relation.UserRelationTaskRewardBean;
import com.tongdaxing.xchat_core.user.bean.user.MinUserInfo;
import com.wooya.mobile.base.fragment.BaseComposeDialogFragment;
import com.wooya.mobile.ui.home.dialog.RelationYearMissionDialog;
import defpackage.kma;
import defpackage.mma;
import defpackage.nma;
import defpackage.xla;
import defpackage.zla;
import io.agora.rtc2.RtcEngineConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.h0;

public final class RelationYearMissionDialog extends BaseComposeDialogFragment {
    public final h42 b;
    public final ta7 c;

    public RelationYearMissionDialog() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.wooya.mobile.ui.home.dialog.RelationYearMissionDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Fragment m١٩٩invoke() {
                return this;
            }
        };
        final ta7 ta7VarA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<qde>() { // from class: com.wooya.mobile.ui.home.dialog.RelationYearMissionDialog$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final qde invoke() {
                return (qde) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.b = new h42(dka.a.b(com.wooya.mobile.ui.home.dialog.viewmodel.a.class), new Function0<pde>() { // from class: com.wooya.mobile.ui.home.dialog.RelationYearMissionDialog$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return ((qde) ta7VarA.getValue()).getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.ui.home.dialog.RelationYearMissionDialog$special$$inlined$viewModels$default$5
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
        }, new Function0<mv2>() { // from class: com.wooya.mobile.ui.home.dialog.RelationYearMissionDialog$special$$inlined$viewModels$default$4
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
        this.c = kotlin.a.b(new xla(this, 0));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:45:0x0106  */
    public final void S6(kd2 kd2Var, int i) {
        Object next;
        Object next2;
        Object next3;
        List rewardList;
        UserRelationGradleInfoRewardBean userRelationGradleInfoRewardBean;
        Object next4;
        Object next5;
        String str;
        Object next6;
        um5 um5Var = (um5) kd2Var;
        um5Var.c0(1182118854);
        final int i2 = 2;
        int i3 = (um5Var.h(this) ? 4 : 2) | i;
        final int i4 = 1;
        final int i5 = 0;
        if (um5Var.R(i3 & 1, (i3 & 3) != 2)) {
            mw8 mw8VarA = j.a(X6().c, um5Var);
            el8 el8VarE = bzb.e(bl8.a, 1.0f);
            p68 p68VarC = ka1.c(kd6.g, false);
            int iHashCode = Long.hashCode(um5Var.T);
            oq9 oq9VarL = um5Var.l();
            el8 el8VarA = rja.A(um5Var, el8VarE);
            uc2.r0.getClass();
            um5Var.e0();
            if (um5Var.S) {
                um5Var.k(d67.T);
            } else {
                um5Var.n0();
            }
            ep.P(um5Var, p68VarC, e08.i);
            ep.P(um5Var, oq9VarL, e08.h);
            ep.P(um5Var, Integer.valueOf(iHashCode), e08.j);
            ep.N(um5Var);
            ep.P(um5Var, el8VarA, e08.g);
            boolean z = ((kma) mw8VarA.getValue()).f;
            Object obj = id2.a;
            if (z) {
                um5Var.a0(454835126);
                um5Var.p(false);
            } else {
                um5Var.a0(453294643);
                List<UserRelationBindBean> list = ((kma) mw8VarA.getValue()).a;
                ArrayList arrayList = new ArrayList(z42.o(list, 10));
                for (UserRelationBindBean userRelationBindBean : list) {
                    MinUserInfo relationUserVO = userRelationBindBean.getRelationUserVO();
                    String nick = relationUserVO != null ? relationUserVO.getNick() : null;
                    if (nick == null || StringsKt.K(nick)) {
                        nick = null;
                    }
                    if (nick == null) {
                        nick = "--";
                    }
                    String str2 = nick;
                    int bidingYear = userRelationBindBean.getBidingYear();
                    List rewardList2 = userRelationBindBean.getRewardList();
                    if (rewardList2 != null) {
                        Iterator it = rewardList2.iterator();
                        do {
                            if (!it.hasNext()) {
                                next6 = null;
                                break;
                            }
                            next6 = it.next();
                        } while (((UserRelationGradleInfoRewardBean) next6).getRewardType() != 1);
                        userRelationGradleInfoRewardBean = (UserRelationGradleInfoRewardBean) next6;
                        if (userRelationGradleInfoRewardBean == null) {
                            rewardList = userRelationBindBean.getRewardList();
                            if (rewardList != null) {
                                userRelationGradleInfoRewardBean = (UserRelationGradleInfoRewardBean) CollectionsKt.firstOrNull(rewardList);
                            } else {
                                userRelationGradleInfoRewardBean = null;
                            }
                        }
                    } else {
                        rewardList = userRelationBindBean.getRewardList();
                        if (rewardList != null) {
                            userRelationGradleInfoRewardBean = (UserRelationGradleInfoRewardBean) CollectionsKt.firstOrNull(rewardList);
                        } else {
                            userRelationGradleInfoRewardBean = null;
                        }
                    }
                    EmptyList taskList = userRelationBindBean.getTaskList();
                    if (taskList == null) {
                        taskList = EmptyList.INSTANCE;
                    }
                    Iterator it2 = taskList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next4 = null;
                            break;
                        }
                        next4 = it2.next();
                    } while (((UserRelationTaskBean) next4).getTaskId() != 1);
                    UserRelationTaskBean userRelationTaskBean = (UserRelationTaskBean) next4;
                    if (userRelationTaskBean == null) {
                        userRelationTaskBean = (UserRelationTaskBean) CollectionsKt.N(0, taskList);
                    }
                    Iterator it3 = taskList.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next5 = null;
                            break;
                        }
                        next5 = it3.next();
                    } while (((UserRelationTaskBean) next5).getTaskId() != 2);
                    UserRelationTaskBean userRelationTaskBean2 = (UserRelationTaskBean) next5;
                    if (userRelationTaskBean2 == null) {
                        userRelationTaskBean2 = (UserRelationTaskBean) CollectionsKt.N(1, taskList);
                    }
                    UserRelationTaskBean userRelationTaskBean3 = userRelationTaskBean;
                    int iX = f.x(userRelationBindBean.getRelationType());
                    MinUserInfo myUserVO = userRelationBindBean.getMyUserVO();
                    String avatar = myUserVO != null ? myUserVO.getAvatar() : null;
                    MinUserInfo relationUserVO2 = userRelationBindBean.getRelationUserVO();
                    String avatar2 = relationUserVO2 != null ? relationUserVO2.getAvatar() : null;
                    String strValueOf = String.valueOf(bidingYear);
                    String strValueOf2 = String.valueOf(bidingYear);
                    long dieTime = userRelationBindBean.getDieTime();
                    boolean z2 = (userRelationTaskBean3 != null && userRelationTaskBean3.getState() == 1) || (userRelationTaskBean3 != null && userRelationTaskBean3.getState() == 2);
                    boolean z3 = (userRelationTaskBean2 != null && userRelationTaskBean2.getState() == 1) || (userRelationTaskBean2 != null && userRelationTaskBean2.getState() == 2);
                    boolean z4 = userRelationBindBean.getReceiveStatus() == 2;
                    if (userRelationGradleInfoRewardBean != null && (unlockUrl = userRelationGradleInfoRewardBean.getUrl()) != null) {
                        str = unlockUrl;
                    } else if (userRelationGradleInfoRewardBean != null) {
                        String unlockUrl = userRelationGradleInfoRewardBean.getUnlockUrl();
                        str = unlockUrl;
                    } else {
                        str = null;
                    }
                    arrayList.add(new mma(userRelationBindBean, iX, str2, str2, avatar, avatar2, strValueOf, strValueOf2, dieTime, z2, z3, z4, str, userRelationGradleInfoRewardBean != null ? userRelationGradleInfoRewardBean.getVggUrl() : null, RtcEngineConfig.AreaCode.AREA_CODE_RU));
                }
                boolean z5 = ((kma) mw8VarA.getValue()).c;
                boolean zH = um5Var.h(this);
                Object objO = um5Var.O();
                if (zH || objO == obj) {
                    objO = new Function1(this) { // from class: yla
                        public final /* synthetic */ RelationYearMissionDialog b;

                        {
                            this.b = this;
                        }

                        public final Object invoke(Object obj2) {
                            Object value;
                            kma kmaVar;
                            int size;
                            GiftInfo giftInfo;
                            int i6 = i5;
                            int giftId = 0;
                            RelationYearMissionDialog relationYearMissionDialog = this.b;
                            switch (i6) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    h0 h0Var = relationYearMissionDialog.X6().b;
                                    do {
                                        value = h0Var.getValue();
                                        kmaVar = (kma) value;
                                        size = kmaVar.a.size() - 1;
                                        if (size < 0) {
                                            size = 0;
                                        }
                                    } while (!h0Var.j(value, kma.a(kmaVar, null, tda.c(iIntValue, 0, size), false, null, 0, false, 61)));
                                    break;
                                case 1:
                                    mma mmaVar = (mma) obj2;
                                    mmaVar.getClass();
                                    UserRelationBindBean userRelationBindBean2 = mmaVar.a;
                                    if (userRelationBindBean2 != null) {
                                        Context contextRequireContext = relationYearMissionDialog.requireContext();
                                        MinUserInfo relationUserVO3 = userRelationBindBean2.getRelationUserVO();
                                        dl6.S(contextRequireContext, relationUserVO3 != null ? relationUserVO3.getUid() : 0L);
                                    }
                                    break;
                                default:
                                    mma mmaVar2 = (mma) obj2;
                                    mmaVar2.getClass();
                                    UserRelationBindBean userRelationBindBean3 = mmaVar2.a;
                                    if (userRelationBindBean3 != null) {
                                        Context contextRequireContext2 = relationYearMissionDialog.requireContext();
                                        MinUserInfo relationUserVO4 = userRelationBindBean3.getRelationUserVO();
                                        long uid = relationUserVO4 != null ? relationUserVO4.getUid() : 0L;
                                        List normalGiftList = fo2.c(IGiftCore.class).getNormalGiftList(false);
                                        if (normalGiftList != null && (giftInfo = (GiftInfo) CollectionsKt.N(0, normalGiftList)) != null) {
                                            giftId = giftInfo.getGiftId();
                                        }
                                        dl6.T(contextRequireContext2, uid, giftId);
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    um5Var.k0(objO);
                }
                Function1 function1 = (Function1) objO;
                boolean zH2 = um5Var.h(this);
                Object objO2 = um5Var.O();
                if (zH2 || objO2 == obj) {
                    objO2 = new Function1(this) { // from class: yla
                        public final /* synthetic */ RelationYearMissionDialog b;

                        {
                            this.b = this;
                        }

                        public final Object invoke(Object obj2) {
                            Object value;
                            kma kmaVar;
                            int size;
                            GiftInfo giftInfo;
                            int i6 = i4;
                            int giftId = 0;
                            RelationYearMissionDialog relationYearMissionDialog = this.b;
                            switch (i6) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    h0 h0Var = relationYearMissionDialog.X6().b;
                                    do {
                                        value = h0Var.getValue();
                                        kmaVar = (kma) value;
                                        size = kmaVar.a.size() - 1;
                                        if (size < 0) {
                                            size = 0;
                                        }
                                    } while (!h0Var.j(value, kma.a(kmaVar, null, tda.c(iIntValue, 0, size), false, null, 0, false, 61)));
                                    break;
                                case 1:
                                    mma mmaVar = (mma) obj2;
                                    mmaVar.getClass();
                                    UserRelationBindBean userRelationBindBean2 = mmaVar.a;
                                    if (userRelationBindBean2 != null) {
                                        Context contextRequireContext = relationYearMissionDialog.requireContext();
                                        MinUserInfo relationUserVO3 = userRelationBindBean2.getRelationUserVO();
                                        dl6.S(contextRequireContext, relationUserVO3 != null ? relationUserVO3.getUid() : 0L);
                                    }
                                    break;
                                default:
                                    mma mmaVar2 = (mma) obj2;
                                    mmaVar2.getClass();
                                    UserRelationBindBean userRelationBindBean3 = mmaVar2.a;
                                    if (userRelationBindBean3 != null) {
                                        Context contextRequireContext2 = relationYearMissionDialog.requireContext();
                                        MinUserInfo relationUserVO4 = userRelationBindBean3.getRelationUserVO();
                                        long uid = relationUserVO4 != null ? relationUserVO4.getUid() : 0L;
                                        List normalGiftList = fo2.c(IGiftCore.class).getNormalGiftList(false);
                                        if (normalGiftList != null && (giftInfo = (GiftInfo) CollectionsKt.N(0, normalGiftList)) != null) {
                                            giftId = giftInfo.getGiftId();
                                        }
                                        dl6.T(contextRequireContext2, uid, giftId);
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    um5Var.k0(objO2);
                }
                Function1 function2 = (Function1) objO2;
                boolean zH3 = um5Var.h(this);
                Object objO3 = um5Var.O();
                if (zH3 || objO3 == obj) {
                    objO3 = new Function1(this) { // from class: yla
                        public final /* synthetic */ RelationYearMissionDialog b;

                        {
                            this.b = this;
                        }

                        public final Object invoke(Object obj2) {
                            Object value;
                            kma kmaVar;
                            int size;
                            GiftInfo giftInfo;
                            int i6 = i2;
                            int giftId = 0;
                            RelationYearMissionDialog relationYearMissionDialog = this.b;
                            switch (i6) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    h0 h0Var = relationYearMissionDialog.X6().b;
                                    do {
                                        value = h0Var.getValue();
                                        kmaVar = (kma) value;
                                        size = kmaVar.a.size() - 1;
                                        if (size < 0) {
                                            size = 0;
                                        }
                                    } while (!h0Var.j(value, kma.a(kmaVar, null, tda.c(iIntValue, 0, size), false, null, 0, false, 61)));
                                    break;
                                case 1:
                                    mma mmaVar = (mma) obj2;
                                    mmaVar.getClass();
                                    UserRelationBindBean userRelationBindBean2 = mmaVar.a;
                                    if (userRelationBindBean2 != null) {
                                        Context contextRequireContext = relationYearMissionDialog.requireContext();
                                        MinUserInfo relationUserVO3 = userRelationBindBean2.getRelationUserVO();
                                        dl6.S(contextRequireContext, relationUserVO3 != null ? relationUserVO3.getUid() : 0L);
                                    }
                                    break;
                                default:
                                    mma mmaVar2 = (mma) obj2;
                                    mmaVar2.getClass();
                                    UserRelationBindBean userRelationBindBean3 = mmaVar2.a;
                                    if (userRelationBindBean3 != null) {
                                        Context contextRequireContext2 = relationYearMissionDialog.requireContext();
                                        MinUserInfo relationUserVO4 = userRelationBindBean3.getRelationUserVO();
                                        long uid = relationUserVO4 != null ? relationUserVO4.getUid() : 0L;
                                        List normalGiftList = fo2.c(IGiftCore.class).getNormalGiftList(false);
                                        if (normalGiftList != null && (giftInfo = (GiftInfo) CollectionsKt.N(0, normalGiftList)) != null) {
                                            giftId = giftInfo.getGiftId();
                                        }
                                        dl6.T(contextRequireContext2, uid, giftId);
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    um5Var.k0(objO3);
                }
                Function1 function3 = (Function1) objO3;
                boolean zH4 = um5Var.h(this);
                Object objO4 = um5Var.O();
                if (zH4 || objO4 == obj) {
                    objO4 = new zla(this);
                    um5Var.k0(objO4);
                }
                f.l(arrayList, z5, function1, function2, function3, (Function2) objO4, um5Var, 0);
                um5Var.p(false);
            }
            if (((kma) mw8VarA.getValue()).f) {
                um5Var.a0(454892755);
                int iX2 = f.x(((kma) mw8VarA.getValue()).e);
                List<UserRelationTaskRewardBean> list2 = ((kma) mw8VarA.getValue()).d;
                ArrayList arrayList2 = new ArrayList(z42.o(list2, 10));
                for (UserRelationTaskRewardBean userRelationTaskRewardBean : list2) {
                    Iterator it4 = y42.h(new Integer[]{Integer.valueOf(userRelationTaskRewardBean.getValidDays()), Integer.valueOf(userRelationTaskRewardBean.getDays()), Integer.valueOf(userRelationTaskRewardBean.getNumOrDays())}).iterator();
                    do {
                        if (!it4.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it4.next();
                    } while (((Number) next).intValue() <= 0);
                    Integer num = (Integer) next;
                    int iIntValue = num != null ? num.intValue() : 0;
                    Iterator it5 = y42.h(new String[]{userRelationTaskRewardBean.getGiftName(), userRelationTaskRewardBean.getName(), userRelationTaskRewardBean.getDrawName()}).iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it5.next();
                        String str3 = (String) next2;
                        if (str3 != null && !StringsKt.K(str3)) {
                            break;
                        }
                    }
                    String str4 = (String) next2;
                    if (str4 == null) {
                        str4 = "Reward";
                    }
                    String str5 = str4;
                    Iterator it6 = y42.h(new String[]{userRelationTaskRewardBean.getUrl(), userRelationTaskRewardBean.getPic(), userRelationTaskRewardBean.getDrawUrl()}).iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it6.next();
                        String str6 = (String) next3;
                        if (str6 != null && !StringsKt.K(str6)) {
                            break;
                        }
                    }
                    String str7 = (String) next3;
                    int giftNum = userRelationTaskRewardBean.getGiftNum();
                    Integer numValueOf = Integer.valueOf(giftNum);
                    if (giftNum <= 0) {
                        numValueOf = null;
                    }
                    int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 1;
                    String showName = userRelationTaskRewardBean.getShowName();
                    arrayList2.add(new nma(iIntValue, iIntValue2, str5, str7, (showName == null || StringsKt.K(showName)) ? null : showName));
                }
                boolean zH5 = um5Var.h(this);
                Object objO5 = um5Var.O();
                if (zH5 || objO5 == obj) {
                    objO5 = new xla(this, i4);
                    um5Var.k0(objO5);
                }
                f.p(iX2, arrayList2, (Function0) objO5, um5Var, 0);
                um5Var.p(false);
            } else {
                um5Var.a0(455356918);
                um5Var.p(false);
            }
            um5Var.p(true);
        } else {
            um5Var.U();
        }
        wga wgaVarT = um5Var.t();
        if (wgaVarT != null) {
            wgaVarT.d = new zla(this, i);
        }
    }

    public final void V6(Window window) {
        super.V6(window);
        window.setLayout(-1, -2);
        window.setGravity(17);
    }

    public final com.wooya.mobile.ui.home.dialog.viewmodel.a X6() {
        return (com.wooya.mobile.ui.home.dialog.viewmodel.a) this.b.getValue();
    }

    public final void onCreate(Bundle bundle) {
        Object value;
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        com.wooya.mobile.ui.home.dialog.viewmodel.a aVarX6 = X6();
        List list = (List) this.c.getValue();
        list.getClass();
        h0 h0Var = aVarX6.b;
        if (!((kma) h0Var.getValue()).a.isEmpty() || list.isEmpty()) {
            return;
        }
        do {
            value = h0Var.getValue();
        } while (!h0Var.j(value, kma.a((kma) value, list, 0, false, null, 0, false, 62)));
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        X6().c();
    }
}
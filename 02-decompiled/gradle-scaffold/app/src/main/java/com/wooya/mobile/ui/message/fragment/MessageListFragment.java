package com.wooya.mobile.ui.message.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.c;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.common.badger.Badger;
import com.netease.nim.uikit.databinding.FragmentNimRecentContactsBinding;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.friend.FriendServiceObserve;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.MsgServiceObserve;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.netease.nimlib.sdk.team.TeamService;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.AccountInfo;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ViewExtKt;
import com.tongdaxing.xchat_core.family.FamilyInfoBean;
import com.tongdaxing.xchat_core.family.FamilyMemberBean;
import com.tongdaxing.xchat_core.home.ThemeConfigBean;
import com.tongdaxing.xchat_core.home.ThemeConfigJsonBean;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginClient;
import com.tongdaxing.xchat_core.nim.cache.FriendDataCache;
import com.tongdaxing.xchat_core.nim.cache.NimUserInfoCache;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoHelper;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoObservable;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.bean.vip.VipDetailInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserClient;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.presenter.message.PrivateChatListPresenter;
import com.wooya.mobile.presenter.message.PrivateChatListView;
import com.wooya.mobile.room.avroom.activity.MainPersonalChatActivity;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.home.fragment.BaseThemeFragment;
import com.wooya.mobile.ui.message.activity.MessageSettingActivity;
import com.wooya.mobile.ui.message.adapter.PrivateChatListAdapter;
import com.wooya.mobile.ui.message.dialog.RecentLongClickDialog;
import com.wooya.mobile.ui.message.fragment.MessageListFragment;
import com.wooya.mobile.ui.vip.dialog.SendVipDialog;
import defpackage.bf8;
import defpackage.bw7;
import defpackage.df8;
import defpackage.ef8;
import defpackage.fq3;
import defpackage.gf8;
import defpackage.hf8;
import defpackage.iy7;
import defpackage.jg8;
import defpackage.rfd;
import defpackage.sfd;
import defpackage.xf8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;

@ev2(PrivateChatListPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Self / Owner View, Family / Club Hierarchy (Leader vs Admin vs Member), VIP / Noble / CP Couple / Paid Access
 * Self / Owner View Signals: currentUid, getCurrentUserId
 * Domain Role Signals: FamilyMemberBean, patriarch, SendVipDialog, vipGrade
 * Key Role Branches:
 *   - L737 [Self vs Other]: if (patriarch == null || currentUid != patriarch.getUid()) {
 *   - L886 [VIP / CP / Paid]: if (vipGrade >= 6) {
 */
public final class MessageListFragment extends BaseThemeFragment<PrivateChatListView, PrivateChatListPresenter> implements PrivateChatListView, BaseQuickAdapter.OnItemClickListener, UserInfoObservable.UserInfoObserver, BaseQuickAdapter.OnItemLongClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public final xe8 A;
    public final xe8 B;
    public final xe8 C;
    public final xe8 D;
    public final df8 E;
    public final a F;
    public final ta7 c;
    public final ta7 d;
    public FragmentNimRecentContactsBinding e;
    public boolean f;
    public boolean g;
    public final HashMap h;
    public final HashMap i;
    public long j;
    public final LinkedHashSet k;
    public boolean l;
    public final HashMap m;
    public final LinkedHashSet n;
    public final LinkedHashMap o;
    public a7c p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public a7c w;
    public final LinkedHashSet x;
    public final LinkedHashMap y;
    public boolean z;

    public MessageListFragment() {
        iy7 iy7Var = new iy7(26);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = kotlin.a.a(lazyThreadSafetyMode, iy7Var);
        this.d = kotlin.a.a(lazyThreadSafetyMode, new bw7(this, 11));
        this.h = new HashMap();
        this.i = new HashMap();
        this.k = new LinkedHashSet();
        this.l = true;
        this.m = new HashMap();
        this.n = new LinkedHashSet();
        this.o = new LinkedHashMap();
        this.x = new LinkedHashSet();
        this.y = new LinkedHashMap();
        this.A = new xe8(this, 0);
        this.B = new xe8(this, 1);
        this.C = new xe8(this, 2);
        this.D = new xe8(this, 3);
        this.E = new df8(this);
        this.F = new a(this);
    }

    public static boolean b7(RecentContact recentContact) {
        return (recentContact.getTag() & 1) == 1;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    public final void R6(ThemeConfigBean themeConfigBean) {
        int iIntValue;
        ThemeConfigJsonBean colorBean;
        String messageColor;
        Integer numValueOf;
        if (themeConfigBean != null) {
            String topBackgroundSvga = themeConfigBean.getTopBackgroundSvga();
            if (topBackgroundSvga == null || topBackgroundSvga.length() <= 0 || !themeConfigBean.getBackgroundUseSvga()) {
                String topBackground = themeConfigBean.getTopBackground();
                if (topBackground == null || topBackground.length() <= 0) {
                    FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding = this.e;
                    if (fragmentNimRecentContactsBinding == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(fragmentNimRecentContactsBinding.ivBg);
                    FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding2 = this.e;
                    if (fragmentNimRecentContactsBinding2 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setGone(fragmentNimRecentContactsBinding2.svgaBg);
                } else {
                    FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding3 = this.e;
                    if (fragmentNimRecentContactsBinding3 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    CommonViewExtKt.setVisible(fragmentNimRecentContactsBinding3.ivBg);
                    FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding4 = this.e;
                    if (fragmentNimRecentContactsBinding4 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    com.tongdaxing.erban.libcommon.glide.a.E(fragmentNimRecentContactsBinding4.ivBg, themeConfigBean.getTopBackground(), 0);
                }
            } else {
                FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding5 = this.e;
                if (fragmentNimRecentContactsBinding5 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                SVGAImageView sVGAImageView = fragmentNimRecentContactsBinding5.svgaBg;
                sVGAImageView.getClass();
                a9b.e(sVGAImageView, themeConfigBean.getTopBackgroundSvga(), (SvgaLoading.SourceType) null, false, 14);
            }
        } else {
            FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding6 = this.e;
            if (fragmentNimRecentContactsBinding6 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(fragmentNimRecentContactsBinding6.ivBg);
            FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding7 = this.e;
            if (fragmentNimRecentContactsBinding7 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(fragmentNimRecentContactsBinding7.svgaBg);
        }
        if (themeConfigBean == null || (colorBean = themeConfigBean.getColorBean()) == null || (messageColor = colorBean.getMessageColor()) == null) {
            iIntValue = -109986;
        } else {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(messageColor));
            } catch (Exception unused) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = -109986;
            }
        }
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding8 = this.e;
        if (fragmentNimRecentContactsBinding8 != null) {
            fragmentNimRecentContactsBinding8.tvTitle.setTextColor(iIntValue);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void U6(Set set) {
        jg8 jg8Var;
        ArrayList arrayListZ6 = Z6();
        arrayListZ6.getClass();
        set.getClass();
        HashMap map = this.m;
        map.getClass();
        if (set.isEmpty()) {
            jg8Var = new jg8(EmptyList.INSTANCE, false);
        } else {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            int i = 0;
            for (Object obj : arrayListZ6) {
                int i2 = i + 1;
                if (i < 0) {
                    y42.n();
                    throw null;
                }
                RecentContact recentContact = (RecentContact) obj;
                recentContact.getClass();
                if (!(recentContact.getSessionType() == SessionTypeEnum.Team)) {
                    RecentContact recentContact2 = (RecentContact) obj;
                    recentContact2.getClass();
                    String contactId = recentContact2.getContactId();
                    contactId.getClass();
                    if (set.contains(contactId)) {
                        Boolean boolIsSystemUser = NimUserInfoCache.getInstance().isSystemUser(contactId);
                        boolIsSystemUser.getClass();
                        Boolean bool = (Boolean) map.put(contactId, boolIsSystemUser);
                        if (bool != null && !bool.equals(boolIsSystemUser)) {
                            z = true;
                        }
                        arrayList.add(Integer.valueOf(i));
                    }
                }
                i = i2;
            }
            jg8Var = new jg8(arrayList, z);
        }
        List list = jg8Var.a;
        if (list.isEmpty()) {
            return;
        }
        if (jg8Var.b) {
            refreshMessages(false);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d7(((Number) it.next()).intValue());
        }
    }

    public final void V6(long j, String str) {
        if (a7(j, str)) {
            this.i.remove(str);
            this.h.put(str, (Object) null);
            c7(str);
        }
    }

    public final void W6(RecentContact recentContact) {
        Z6().remove(recentContact);
        refreshMessages(true);
        MsgService msgService = (MsgService) NIMClient.getService(MsgService.class);
        msgService.clearUnreadCount(recentContact.getContactId(), recentContact.getSessionType());
        msgService.deleteRecentContact(recentContact);
        msgService.clearChattingHistory(recentContact.getContactId(), recentContact.getSessionType());
        DemoCache.deleteFamilyTip(fo2.c(IAuthCore.class).getCurrentUid(), recentContact.getContactId());
    }

    public final void X6(long j, String str) {
        if (a7(j, str)) {
            this.i.remove(str);
            c7(str);
        }
    }

    public final PrivateChatListAdapter Y6() {
        return (PrivateChatListAdapter) this.d.getValue();
    }

    public final ArrayList Z6() {
        return (ArrayList) this.c.getValue();
    }

    public final boolean a7(long j, String str) {
        Long l = (Long) this.i.get(str);
        return l != null && l.longValue() == j;
    }

    public final void c7(String str) {
        if (this.f && this.k.remove(str)) {
            h7(str);
        }
    }

    public final void d7(int i) {
        RecentContact recentContact = (RecentContact) CollectionsKt.N(i, Z6());
        if (recentContact == null) {
            return;
        }
        List data = Y6().getData();
        data.getClass();
        Iterator it = data.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            RecentContact recentContact2 = (RecentContact) it.next();
            if (Intrinsics.b(recentContact2.getContactId(), recentContact.getContactId()) && recentContact2.getSessionType() == recentContact.getSessionType()) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            Y6().notifyItemChanged(i2);
        }
    }

    public final boolean e7() {
        if (!this.f) {
            this.t = true;
            return false;
        }
        if (TextUtils.isEmpty(NimUserInfoCache.getInstance().getAccount())) {
            this.t = true;
            return false;
        }
        if (this.g) {
            this.t = true;
            return true;
        }
        this.t = false;
        this.r = false;
        this.s = false;
        this.n.clear();
        this.q = false;
        this.g = true;
        this.y.clear();
        this.z = false;
        int i = this.v + 1;
        this.v = i;
        ((MsgService) NIMClient.getService(MsgService.class)).queryRecentContacts().setCallback(new ef8(i, this, NimUserInfoCache.getInstance().getAccount()));
        return true;
    }

    @Override // com.wooya.mobile.presenter.message.PrivateChatListView
    public final void exitFamilySuccess(String str) {
        Object next;
        str.getClass();
        List data = Y6().getData();
        data.getClass();
        Iterator it = data.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.b(((RecentContact) next).getContactId(), str));
        RecentContact recentContact = (RecentContact) next;
        if (recentContact == null) {
            return;
        }
        W6(recentContact);
    }

    public final void f7(RecentContact recentContact) {
        int i = 0;
        if (recentContact.getSessionType() == SessionTypeEnum.Team) {
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.p();
            }
            ((TeamService) NIMClient.getService(TeamService.class)).searchTeam(recentContact.getContactId()).setCallback(new gf8(this, recentContact, i));
            return;
        }
        if (recentContact.getSessionType() == SessionTypeEnum.P2P) {
            int i2 = MainPersonalChatActivity.h;
            Context context = ((BaseMvpFragment) this).mContext;
            context.getClass();
            r10.r0(context, recentContact.getContactId(), NimUIKit.INSTANCE.get_commonP2PSessionCustomization(), 0);
        }
    }

    public final void g7(boolean z, boolean z2) {
        LinkedHashSet linkedHashSet = this.n;
        if (!z) {
            this.f = false;
            if (!linkedHashSet.isEmpty()) {
                this.q = true;
            }
            a7c a7cVar = this.p;
            if (a7cVar != null) {
                a7cVar.cancel((CancellationException) null);
            }
            this.p = null;
            return;
        }
        if (((BaseMvpFragment) this).isCreateView) {
            this.f = true;
            a7c a7cVar2 = this.p;
            if (a7cVar2 != null) {
                a7cVar2.cancel((CancellationException) null);
            }
            this.p = null;
            if ((!z2 && !this.t) || !e7()) {
                if (this.r) {
                    boolean z3 = this.s;
                    linkedHashSet.clear();
                    this.q = false;
                    refreshMessages(z3);
                } else if (this.q || !linkedHashSet.isEmpty()) {
                    Set setU0 = CollectionsKt.u0(linkedHashSet);
                    linkedHashSet.clear();
                    this.q = false;
                    U6(setU0);
                }
            }
            LinkedHashSet linkedHashSet2 = this.k;
            if (linkedHashSet2.isEmpty()) {
                return;
            }
            List listQ0 = CollectionsKt.q0(linkedHashSet2);
            linkedHashSet2.clear();
            Iterator it = listQ0.iterator();
            while (it.hasNext()) {
                h7((String) it.next());
            }
        }
    }

    @Override // com.wooya.mobile.presenter.message.PrivateChatListView
    public final void getFamilyInfoFailed(String str, long j) {
        str.getClass();
        X6(j, str);
    }

    @Override // com.wooya.mobile.presenter.message.PrivateChatListView
    public final void getFamilyInfoSuccess(String str, FamilyInfoBean familyInfoBean, long j) {
        str.getClass();
        if (a7(j, str)) {
            this.i.remove(str);
            HashMap map = this.h;
            if (familyInfoBean == null || familyInfoBean.getFamilyTeamId() == 0) {
                map.put(str, (Object) null);
                c7(str);
                return;
            }
            map.put(str, familyInfoBean);
            if (this.f && isAdded() && ((BaseMvpFragment) this).isCreateView) {
                PrivateChatListAdapter privateChatListAdapterY6 = Y6();
                privateChatListAdapterY6.getClass();
                List data = privateChatListAdapterY6.getData();
                data.getClass();
                int i = 0;
                for (Object obj : data) {
                    int i2 = i + 1;
                    if (i < 0) {
                        y42.n();
                        throw null;
                    }
                    if (Intrinsics.b(((RecentContact) obj).getContactId(), str)) {
                        privateChatListAdapterY6.b.put(str, familyInfoBean);
                        privateChatListAdapterY6.notifyItemChanged(i);
                    }
                    i = i2;
                }
            } else {
                this.r = true;
            }
            c7(str);
        }
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_nim_recent_contacts;
    }

    public final void h7(String str) {
        MessageListFragment messageListFragment;
        String str2;
        boolean z = this.f;
        LinkedHashSet linkedHashSet = this.k;
        if (!z) {
            linkedHashSet.add(str);
            return;
        }
        HashMap map = this.i;
        if (map.containsKey(str)) {
            linkedHashSet.add(str);
            return;
        }
        this.h.remove(str);
        long j = this.j + 1;
        this.j = j;
        map.put(str, Long.valueOf(j));
        try {
            messageListFragment = this;
            str2 = str;
            try {
                ((TeamService) NIMClient.getService(TeamService.class)).searchTeam(str).setCallback(new hf8(1, j, messageListFragment, str2));
            } catch (Exception unused) {
                messageListFragment.X6(j, str2);
            }
        } catch (Exception unused2) {
            messageListFragment = this;
            str2 = str;
        }
    }

    public final void initiate() {
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null && cacheLoginUserInfo.isOuterTube()) {
            this.l = false;
        }
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding = this.e;
        if (fragmentNimRecentContactsBinding == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = fragmentNimRecentContactsBinding.tvTitle;
        appCompatTextView.getClass();
        ViewExtKt.setFontWight(appCompatTextView, 900);
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding2 = this.e;
        if (fragmentNimRecentContactsBinding2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        fragmentNimRecentContactsBinding2.ivMsgClean.setOnClickListener(new View.OnClickListener() { // from class: we8
            public final void onClick(View view) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Message_clean_all_info);
                MessageListFragment messageListFragment = this.a;
                jm3 dialogManager = messageListFragment.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.m(messageListFragment.getString(R.string.message_clear_all_unread), true, new o56(messageListFragment, 23));
                }
            }
        });
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding3 = this.e;
        if (fragmentNimRecentContactsBinding3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        fragmentNimRecentContactsBinding3.ivMsgSet.setOnClickListener(new View.OnClickListener() { // from class: ye8
            public final void onClick(View view) {
                MessageListFragment messageListFragment = this.a;
                messageListFragment.startActivity(new Intent(messageListFragment.getContext(), MessageSettingActivity.class));
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.ClickMsgPage_RightSettings_1730);
            }
        });
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding4 = this.e;
        if (fragmentNimRecentContactsBinding4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = fragmentNimRecentContactsBinding4.recyclerView;
        Context context = ((BaseMvpFragment) this).mContext;
        context.getClass();
        recyclerView.setLayoutManager(new NoBugLinearLayoutManager(context, 1));
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(Y6());
        Y6().setOnItemLongClickListener(this);
        Y6().setOnItemClickListener(this);
        Y6().setOnItemChildClickListener(this);
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding5 = this.e;
        if (fragmentNimRecentContactsBinding5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        fragmentNimRecentContactsBinding5.ivVip.setOnClickListener(new View.OnClickListener() { // from class: ze8
            public final void onClick(View view) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_message_page_send_VIP_1660);
                new SendVipDialog().show(this.a.getChildFragmentManager(), "SendVipDialog");
            }
        });
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding6 = this.e;
        if (fragmentNimRecentContactsBinding6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        fragmentNimRecentContactsBinding6.ssRefreshView.setOnRefreshListener(new fq3(this, 2));
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding7 = this.e;
        if (fragmentNimRecentContactsBinding7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setOneClickListener(fragmentNimRecentContactsBinding7.llFamilyEnter, new be8(this, 3));
        boolean zIsShowMessageFamilyEnter = AppGlobalVariable.INSTANCE.isShowMessageFamilyEnter();
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding8 = this.e;
        if (zIsShowMessageFamilyEnter) {
            if (fragmentNimRecentContactsBinding8 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(fragmentNimRecentContactsBinding8.llFamilyEnter);
        } else {
            if (fragmentNimRecentContactsBinding8 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(fragmentNimRecentContactsBinding8.llFamilyEnter);
        }
        registerObservers(true);
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBindingInflate = FragmentNimRecentContactsBinding.inflate(layoutInflater, viewGroup, false);
        fragmentNimRecentContactsBindingInflate.getClass();
        this.e = fragmentNimRecentContactsBindingInflate;
        View root = fragmentNimRecentContactsBindingInflate.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.presenter.message.PrivateChatListView
    public final void onCheckBlacklist(boolean z, RecentContact recentContact) {
        if (z) {
            toast(getString(R.string.already_on_blacklist));
        } else if (recentContact != null) {
            f7(recentContact);
        }
    }

    public final void onDestroyView() {
        this.v++;
        this.u = false;
        a7c a7cVar = this.w;
        if (a7cVar != null) {
            a7cVar.cancel((CancellationException) null);
        }
        this.w = null;
        this.y.clear();
        this.x.clear();
        this.f = false;
        this.g = false;
        a7c a7cVar2 = this.p;
        if (a7cVar2 != null) {
            a7cVar2.cancel((CancellationException) null);
        }
        this.p = null;
        this.n.clear();
        this.o.clear();
        this.k.clear();
        this.i.clear();
        this.m.clear();
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = false;
        registerObservers(false);
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onDestroyView();
    }

    public final void onHiddenChanged(boolean z) {
        super/*androidx.fragment.app.Fragment*/.onHiddenChanged(z);
        g7(!z && isResumed(), false);
    }

    @co2(coreClientClass = INetEaseLoginClient.class)
    public final void onImLoginSuccess() {
        ArrayList arrayListZ6 = Z6();
        if (arrayListZ6 == null || arrayListZ6.isEmpty()) {
            e7();
        }
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        final RecentContact recentContact;
        final FamilyInfoBean familyInfoBean;
        if (view == null || view.getId() != R.id.btExit) {
            return;
        }
        List data = Y6().getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (recentContact = (RecentContact) data.get(i)) == null || (familyInfoBean = (FamilyInfoBean) this.h.get(recentContact.getContactId())) == null) {
            return;
        }
        jm3 jm3Var = ((BaseMvpFragment) this).mDialogManager;
        if (jm3Var != null) {
            jm3Var.p();
        }
        long currentUid = fo2.c(IAuthCore.class).getCurrentUid();
        FamilyMemberBean patriarch = familyInfoBean.getPatriarch();
        final int i2 = 1;
        if (patriarch == null || currentUid != patriarch.getUid()) { // [ROLE: Self vs Other]
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.m(getString(R.string.family_member_exit_tip, new Object[]{familyInfoBean.getFamilyName()}), true, new hm3(this) { // from class: af8
                    public final /* synthetic */ MessageListFragment b;

                    {
                        this.b = this;
                    }

                    public final void onOk() {
                        int i3 = i2;
                        FamilyInfoBean familyInfoBean2 = familyInfoBean;
                        RecentContact recentContact2 = recentContact;
                        MessageListFragment messageListFragment = this.b;
                        switch (i3) {
                            case 0:
                                PrivateChatListPresenter mvpPresenter = messageListFragment.getMvpPresenter();
                                String contactId = recentContact2.getContactId();
                                contactId.getClass();
                                mvpPresenter.disbandFamily(contactId, familyInfoBean2.getFamilyTeamId());
                                break;
                            default:
                                PrivateChatListPresenter mvpPresenter2 = messageListFragment.getMvpPresenter();
                                String contactId2 = recentContact2.getContactId();
                                contactId2.getClass();
                                mvpPresenter2.familyExit(contactId2, familyInfoBean2.getFamilyTeamId());
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        jm3 dialogManager2 = getDialogManager();
        if (dialogManager2 != null) {
            final int i3 = 0;
            dialogManager2.m(getString(R.string.family_disband_title, new Object[]{familyInfoBean.getFamilyName()}), true, new hm3(this) { // from class: af8
                public final /* synthetic */ MessageListFragment b;

                {
                    this.b = this;
                }

                public final void onOk() {
                    int i4 = i3;
                    FamilyInfoBean familyInfoBean2 = familyInfoBean;
                    RecentContact recentContact2 = recentContact;
                    MessageListFragment messageListFragment = this.b;
                    switch (i4) {
                        case 0:
                            PrivateChatListPresenter mvpPresenter = messageListFragment.getMvpPresenter();
                            String contactId = recentContact2.getContactId();
                            contactId.getClass();
                            mvpPresenter.disbandFamily(contactId, familyInfoBean2.getFamilyTeamId());
                            break;
                        default:
                            PrivateChatListPresenter mvpPresenter2 = messageListFragment.getMvpPresenter();
                            String contactId2 = recentContact2.getContactId();
                            contactId2.getClass();
                            mvpPresenter2.familyExit(contactId2, familyInfoBean2.getFamilyTeamId());
                            break;
                    }
                }
            });
        }
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RecentContact recentContact;
        List data = Y6().getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (recentContact = (RecentContact) data.get(i)) == null) {
            return;
        }
        f7(recentContact);
    }

    public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RecentContact recentContact;
        List data = Y6().getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        int i2 = 0;
        if (data != null && (recentContact = (RecentContact) data.get(i)) != null) {
            String userTitleName = UserInfoHelper.getUserTitleName(recentContact.getContactId(), recentContact.getSessionType());
            boolean zB7 = b7(recentContact);
            int i3 = 1;
            boolean z = recentContact.getSessionType() == SessionTypeEnum.P2P;
            boolean z2 = recentContact.getSessionType() == SessionTypeEnum.Team;
            boolean z3 = !NimUIKit.isSystemUser(recentContact.getContactId());
            bf8 bf8Var = new bf8(this, recentContact, i2);
            bf8 bf8Var2 = new bf8(this, recentContact, i3);
            bf8 bf8Var3 = new bf8(this, recentContact, 2);
            Bundle bundle = new Bundle();
            bundle.putString("nick", userTitleName);
            bundle.putBoolean("isTop", zB7);
            bundle.putBoolean("showDeleteChat", z);
            bundle.putBoolean("showDeleteMessage", z2);
            bundle.putBoolean("showTop", z3);
            RecentLongClickDialog recentLongClickDialog = new RecentLongClickDialog();
            recentLongClickDialog.setArguments(bundle);
            recentLongClickDialog.b = bf8Var;
            recentLongClickDialog.c = bf8Var2;
            recentLongClickDialog.d = bf8Var3;
            recentLongClickDialog.show(getChildFragmentManager(), "RecentLongClickDialog");
        }
        return false;
    }

    @co2(coreClientClass = IAuthClient.class)
    public final void onLogin(AccountInfo accountInfo) {
        this.u = false;
        this.v++;
        this.g = false;
        e7();
    }

    public final void onPause() {
        g7(false, false);
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onPause();
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (!getMvpPresenter().isMyself(userInfo != null ? userInfo.uid : 0L) || userInfo == null) {
            return;
        }
        boolean z = this.l;
        boolean z2 = true;
        if (userInfo.isOuterTube()) {
            this.l = false;
            z2 = false;
        } else {
            this.l = true;
        }
        if (z != z2) {
            e7();
        }
        userInfo.getFamilyTeamId();
        VipDetailInfo vip = userInfo.getVip();
        int vipGrade = vip != null ? vip.getVipGrade() : 0;
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding = this.e;
        if (vipGrade >= 6) { // [ROLE: VIP / CP / Paid]
            if (fragmentNimRecentContactsBinding == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(fragmentNimRecentContactsBinding.ivVip);
            VipDetailInfo vip2 = userInfo.getVip();
            int freeGiveCount = vip2 != null ? vip2.getFreeGiveCount() : 0;
            FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding2 = this.e;
            if (freeGiveCount > 0) {
                if (fragmentNimRecentContactsBinding2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(fragmentNimRecentContactsBinding2.cvVipDot);
            } else {
                if (fragmentNimRecentContactsBinding2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setGone(fragmentNimRecentContactsBinding2.cvVipDot);
            }
        } else {
            if (fragmentNimRecentContactsBinding == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(fragmentNimRecentContactsBinding.ivVip);
            FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding3 = this.e;
            if (fragmentNimRecentContactsBinding3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(fragmentNimRecentContactsBinding3.cvVipDot);
        }
        boolean zIsShowMessageFamilyEnter = AppGlobalVariable.INSTANCE.isShowMessageFamilyEnter();
        FragmentNimRecentContactsBinding fragmentNimRecentContactsBinding4 = this.e;
        if (zIsShowMessageFamilyEnter) {
            if (fragmentNimRecentContactsBinding4 != null) {
                CommonViewExtKt.setVisible(fragmentNimRecentContactsBinding4.llFamilyEnter);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (fragmentNimRecentContactsBinding4 != null) {
            CommonViewExtKt.setGone(fragmentNimRecentContactsBinding4.llFamilyEnter);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        boolean zIsHidden = isHidden();
        boolean z = !zIsHidden;
        if (!zIsHidden) {
            fo2.c(IUserCore.class).requestUserInfo(getMvpPresenter().getCurrentUserId());
        }
        g7(z, (zIsHidden || this.u) ? false : true);
    }

    public final void onUserInfoChanged(List list) {
        if (list == null || list.isEmpty() || !isAdded() || !((BaseMvpFragment) this).isCreateView) {
            return;
        }
        this.n.addAll(list);
        if (!this.f) {
            this.q = true;
            return;
        }
        a7c a7cVar = this.p;
        if (a7cVar == null || !a7cVar.isActive()) {
            nh7 viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            this.p = sxe.I(c.a(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new MessageListFragment$scheduleUserInfoRefresh$1(this, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x018d  */
    public final void refreshMessages(boolean z) {
        MessageListFragment messageListFragment;
        int i;
        if (isAdded() && ((BaseMvpFragment) this).isCreateView) {
            boolean z2 = true;
            int unreadCount = 0;
            if (!this.f) {
                this.r = true;
                if (!this.s && !z) {
                    z2 = false;
                }
                this.s = z2;
                return;
            }
            this.r = false;
            this.s = false;
            LinkedHashMap linkedHashMap = this.o;
            if (!linkedHashMap.isEmpty()) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Y6().l((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue(), false);
                }
                linkedHashMap.clear();
            }
            Collection collectionZ6 = Z6();
            sfd sfdVarN = kotlin.sequences.a.n(kotlin.sequences.a.h(CollectionsKt.E(collectionZ6), new hp7(26)), new hp7(27));
            HashSet hashSet = new HashSet();
            Iterator it = sfdVarN.iterator();
            while (true) {
                rfd rfdVar = (rfd) it;
                if (!rfdVar.hasNext()) {
                    break;
                } else {
                    hashSet.add(rfdVar.next());
                }
            }
            HashMap map = this.m;
            map.keySet().retainAll(hashSet);
            NimUserInfoCache nimUserInfoCache = NimUserInfoCache.getInstance();
            if (!collectionZ6.isEmpty()) {
                HashMap map2 = new HashMap(collectionZ6.size());
                ArrayList arrayList = new ArrayList(z42.o(collectionZ6, 10));
                for (Object obj : collectionZ6) {
                    RecentContact recentContact = (RecentContact) obj;
                    recentContact.getClass();
                    String contactId = recentContact.getContactId();
                    contactId.getClass();
                    if (recentContact.getSessionType() == SessionTypeEnum.Team) {
                        i = 3;
                    } else {
                        Object objIsSystemUser = map2.get(contactId);
                        if (objIsSystemUser == null) {
                            objIsSystemUser = nimUserInfoCache.isSystemUser(contactId);
                            map.put(contactId, objIsSystemUser);
                            objIsSystemUser.getClass();
                            map2.put(contactId, objIsSystemUser);
                        }
                        i = ((Boolean) objIsSystemUser).booleanValue() ? 4 : b7(recentContact) ? 2 : 1;
                    }
                    arrayList.add(new xf8(obj, recentContact.getTime() * ((long) i)));
                }
                List listJ0 = CollectionsKt.j0(arrayList, new ho6(8));
                Collection arrayList2 = new ArrayList(z42.o(listJ0, 10));
                Iterator it2 = listJ0.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((xf8) it2.next()).a);
                }
                collectionZ6 = arrayList2;
            }
            Z6().clear();
            Z6().addAll(collectionZ6);
            PrivateChatListAdapter privateChatListAdapterY6 = Y6();
            ArrayList arrayListZ6 = Z6();
            HashMap map3 = this.h;
            LinkedHashSet linkedHashSet = this.x;
            privateChatListAdapterY6.k(arrayListZ6, map3, linkedHashSet);
            linkedHashSet.clear();
            Iterator it3 = Z6().iterator();
            it3.getClass();
            while (it3.hasNext()) {
                Object next = it3.next();
                next.getClass();
                RecentContact recentContact2 = (RecentContact) next;
                if (recentContact2.getSessionType() == SessionTypeEnum.Team) {
                    String contactId2 = recentContact2.getContactId();
                    contactId2.getClass();
                    if (this.f && !map3.containsKey(contactId2)) {
                        HashMap map4 = this.i;
                        if (map4.containsKey(contactId2)) {
                            messageListFragment = this;
                        } else {
                            long j = this.j + 1;
                            this.j = j;
                            map4.put(contactId2, Long.valueOf(j));
                            try {
                                messageListFragment = this;
                                try {
                                    ((TeamService) NIMClient.getService(TeamService.class)).queryTeam(contactId2).setCallback(new hf8(0, j, messageListFragment, contactId2));
                                } catch (Exception unused) {
                                    messageListFragment.X6(j, contactId2);
                                }
                            } catch (Exception unused2) {
                                messageListFragment = this;
                            }
                        }
                    } else {
                        messageListFragment = this;
                    }
                    this = messageListFragment;
                }
            }
            MessageListFragment messageListFragment2 = this;
            ArrayList arrayListZ7 = messageListFragment2.Z6();
            if (arrayListZ7 == null || arrayListZ7.isEmpty()) {
                messageListFragment2.showNoData(R.drawable.icon_message_list_empty, messageListFragment2.getString(R.string.no_recent_message));
            } else {
                messageListFragment2.hideStatus();
            }
            if (z) {
                Iterator it4 = messageListFragment2.Z6().iterator();
                it4.getClass();
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    next2.getClass();
                    unreadCount += ((RecentContact) next2).getUnreadCount();
                }
                Badger.updateBadgerCount(unreadCount);
            }
        }
    }

    public final void registerObservers(boolean z) {
        MsgServiceObserve msgServiceObserve = (MsgServiceObserve) NIMClient.getService(MsgServiceObserve.class);
        msgServiceObserve.observeRecentContact(this.F, z);
        msgServiceObserve.observeMsgStatus(this.B, z);
        msgServiceObserve.observeRecentContactDeleted(this.D, z);
        msgServiceObserve.observeReceiveMessage(this.C, z);
        FriendDataCache.getInstance().registerFriendDataChangedObserver(this.E, z);
        if (z) {
            UserInfoHelper.registerObserver(this);
        } else {
            UserInfoHelper.unregisterObserver(this);
        }
        ((FriendServiceObserve) NIMClient.getService(FriendServiceObserve.class)).observeMuteListChangedNotify(this.A, z);
    }
}
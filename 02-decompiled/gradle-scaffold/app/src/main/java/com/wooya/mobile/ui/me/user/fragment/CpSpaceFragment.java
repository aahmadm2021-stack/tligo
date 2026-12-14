package com.wooya.mobile.ui.me.user.fragment;

import com.wooya.mobile.R;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ViewPager2Kt;
import com.tongdaxing.xchat_core.state.UiState;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.cp.CpConfig;
import com.tongdaxing.xchat_core.user.bean.cp.CpPet;
import com.tongdaxing.xchat_core.user.bean.cp.CpPetConfig;
import com.tongdaxing.xchat_core.user.bean.cp.CpPetInfo;
import com.tongdaxing.xchat_core.user.bean.cp.CpUser;
import com.tongdaxing.xchat_core.user.bean.cp.CpUserInfo;
import com.tongdaxing.xchat_core.user.bean.cp.UserCpInfoMain;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.ui.me.model.a;
import com.wooya.mobile.ui.me.user.activity.CpSpaceActivity;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.me.user.dialog.CoupleListDialog;
import com.wooya.mobile.ui.me.user.fragment.CpSpaceFragment;
import com.wooya.mobile.ui.message.activity.FriendListActivity;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import com.wooya.mobile.ui.widget.recyclerview.AutoScrollRecyclerView;
import com.wooya.mobile.ui.widget.view.AutoGoneView;
import com.wooya.mobile.ui.widget.view.VapAnimView;
import defpackage.fs2;
import defpackage.g11;
import defpackage.ha;
import defpackage.lr2;
import defpackage.nq2;
import defpackage.q50;
import defpackage.rr2;
import defpackage.sq2;
import defpackage.sr2;
import defpackage.sr9;
import defpackage.sw5;
import defpackage.u;
import defpackage.ur2;
import defpackage.vr2;
import defpackage.ye5;
import defpackage.zs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: CpSpaceActivity, CpSpaceFragment, cpSpaceFragment, CpSpaceViewModel
 * Key Role Branches:
 *   - L332 [VIP / CP / Paid]: if (cpSpaceFragment.h) {
 */

public final class CpSpaceFragment extends Hilt_CpSpaceFragment {
    public String f = UiStateKt.toastDefault;
    public long g;
    public boolean h;
    public ye5 i;
    public final h42 j;
    public int k;
    public final p40 l;
    public final ta7 m;
    public final ta7 n;
    public boolean o;

        public final class AnonymousClass19 extends BaseQuickAdapter<CpPetConfig, BaseViewHolder> {
        public final void convert(BaseViewHolder baseViewHolder, Object obj) {
            CpPetConfig cpPetConfig = (CpPetConfig) obj;
            baseViewHolder.getClass();
            com.tongdaxing.erban.libcommon.glide.a.E(baseViewHolder.getView(R.id.iv), cpPetConfig != null ? cpPetConfig.getBackdropURL() : null, 0);
        }
    }

        public final class AnonymousClass6 extends BaseQuickAdapter<String, BaseViewHolder> {
        public final void convert(BaseViewHolder baseViewHolder, Object obj) {
            baseViewHolder.getClass();
            com.tongdaxing.erban.libcommon.glide.a.q(baseViewHolder.getView(R.id.iv), (String) obj);
        }

        public final Object getItem(int i) {
            List data = getData();
            return (data == null || data.isEmpty()) ? UiStateKt.toastDefault : (String) getData().get(i % getData().size());
        }

        public final int getItemCount() {
            return Integer.MAX_VALUE;
        }

        public final int getItemViewType(int i) {
            return getDefItemViewType(i);
        }
    }

        public final class AnonymousClass8 extends GridLayoutManager {
        public final boolean canScrollVertically() {
            return false;
        }
    }

    public CpSpaceFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.wooya.mobile.ui.me.user.fragment.CpSpaceFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Fragment m٢٢٩invoke() {
                return this;
            }
        };
        final ta7 ta7VarA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<qde>() { // from class: com.wooya.mobile.ui.me.user.fragment.CpSpaceFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final qde invoke() {
                return (qde) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.j = new h42(dka.a.b(fs2.class), new Function0<pde>() { // from class: com.wooya.mobile.ui.me.user.fragment.CpSpaceFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return ((qde) ta7VarA.getValue()).getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.ui.me.user.fragment.CpSpaceFragment$special$$inlined$viewModels$default$5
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
        }, new Function0<mv2>() { // from class: com.wooya.mobile.ui.me.user.fragment.CpSpaceFragment$special$$inlined$viewModels$default$4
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
        final int i = 1;
        this.k = 1;
        this.l = fb9.q(new Pair[]{new Pair(1, R.string.cp_pet_name1), new Pair(2, R.string.cp_pet_name2), new Pair(3, R.string.cp_pet_name3), new Pair(4, R.string.cp_pet_name4)});
        final int i2 = 0;
        this.m = kotlin.a.b(new Function0(this) { // from class: dr2
            public final /* synthetic */ CpSpaceFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                CpSpaceFragment cpSpaceFragment = this.b;
                switch (i3) {
                    case 0:
                        ye5 ye5Var = cpSpaceFragment.i;
                        if (ye5Var == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(ye5Var.j, View.SCALE_Y, new float[]{0.0f, 1.0f});
                        objectAnimatorOfFloat.setDuration(300L);
                        objectAnimatorOfFloat.addListener(new wr2(cpSpaceFragment, 1));
                        return objectAnimatorOfFloat;
                    default:
                        ye5 ye5Var2 = cpSpaceFragment.i;
                        if (ye5Var2 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(ye5Var2.j, View.SCALE_Y, new float[]{1.0f, 0.0f});
                        objectAnimatorOfFloat2.setDuration(300L);
                        objectAnimatorOfFloat2.addListener(new wr2(cpSpaceFragment, 0));
                        return objectAnimatorOfFloat2;
                }
            }
        });
        this.n = kotlin.a.b(new Function0(this) { // from class: dr2
            public final /* synthetic */ CpSpaceFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i;
                CpSpaceFragment cpSpaceFragment = this.b;
                switch (i3) {
                    case 0:
                        ye5 ye5Var = cpSpaceFragment.i;
                        if (ye5Var == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(ye5Var.j, View.SCALE_Y, new float[]{0.0f, 1.0f});
                        objectAnimatorOfFloat.setDuration(300L);
                        objectAnimatorOfFloat.addListener(new wr2(cpSpaceFragment, 1));
                        return objectAnimatorOfFloat;
                    default:
                        ye5 ye5Var2 = cpSpaceFragment.i;
                        if (ye5Var2 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(ye5Var2.j, View.SCALE_Y, new float[]{1.0f, 0.0f});
                        objectAnimatorOfFloat2.setDuration(300L);
                        objectAnimatorOfFloat2.addListener(new wr2(cpSpaceFragment, 0));
                        return objectAnimatorOfFloat2;
                }
            }
        });
        this.o = true;
    }

    public final fs2 S6() {
        return (fs2) this.j.getValue();
    }

    public final void T6(int i) {
        int i2;
        Map petMap;
        Map petMap2;
        CpPetInfo cpPetInfoVO;
        List<CpPet> petList;
        CpConfig cpConfig;
        Map petMap3;
        List list;
        UserCpInfoMain userCpInfoMain = (UserCpInfoMain) S6().f.d();
        List list2 = null;
        if (userCpInfoMain == null || (cpPetInfoVO = userCpInfoMain.getCpPetInfoVO()) == null || (petList = cpPetInfoVO.getPetList()) == null) {
            i2 = 0;
        } else {
            ArrayList arrayList = new ArrayList(z42.o(petList, 10));
            i2 = 0;
            for (CpPet cpPet : petList) {
                if (cpPet.getPetId() == i && (cpConfig = (CpConfig) S6().j.d()) != null && (petMap3 = cpConfig.getPetMap()) != null && (list = (List) petMap3.get(String.valueOf(i))) != null) {
                    ArrayList arrayList2 = new ArrayList(z42.o(list, 10));
                    int i3 = 0;
                    for (Object obj : list) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            y42.n();
                            throw null;
                        }
                        if (cpPet.getPetGrade() == ((CpPetConfig) obj).getGrade()) {
                            i2 = i3;
                            break;
                        } else {
                            arrayList2.add(Unit.a);
                            i3 = i4;
                        }
                    }
                }
                arrayList.add(Unit.a);
            }
        }
        ye5 ye5Var = this.i;
        if (ye5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ViewPager2 viewPager2 = ye5Var.z;
        viewPager2.getClass();
        ViewPager2Kt.cancelCurrentItemAnim(viewPager2);
        this.k = i;
        CpConfig cpConfig2 = (CpConfig) S6().j.d();
        final List list3 = (cpConfig2 == null || (petMap2 = cpConfig2.getPetMap()) == null) ? null : (List) petMap2.get(String.valueOf(i));
        ye5 ye5Var2 = this.i;
        if (ye5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var2.z.setAdapter(new BaseQuickAdapter<CpPetConfig, BaseViewHolder>(list3) { // from class: com.wooya.mobile.ui.me.user.fragment.CpSpaceFragment$initVpPets$1
            public final void convert(BaseViewHolder baseViewHolder, Object obj2) {
                String nick;
                CpUserInfo myUserVO;
                CpUser userVO;
                CpPetConfig cpPetConfig = (CpPetConfig) obj2;
                baseViewHolder.getClass();
                cpPetConfig.getClass();
                SVGAImageView view = baseViewHolder.getView(R.id.svga);
                VapAnimView view2 = baseViewHolder.getView(R.id.vap);
                CpSpaceFragment cpSpaceFragment = this;
                if (cpSpaceFragment.h) { // [ROLE: VIP / CP / Paid]
                    baseViewHolder.setText(R.id.tv, R.string.cp_space_pet_chat_2);
                } else {
                    UserCpInfoMain userCpInfoMain2 = (UserCpInfoMain) cpSpaceFragment.S6().f.d();
                    if (userCpInfoMain2 == null || (myUserVO = userCpInfoMain2.getMyUserVO()) == null || (userVO = myUserVO.getUserVO()) == null || (nick = userVO.getNick()) == null) {
                        nick = UiStateKt.toastDefault;
                    }
                    baseViewHolder.setText(R.id.tv, cpSpaceFragment.getString(R.string.cp_space_pet_chat_1, new Object[]{nick}));
                }
                UserCpInfoMain userCpInfoMain3 = (UserCpInfoMain) cpSpaceFragment.S6().f.d();
                boolean z = (userCpInfoMain3 != null ? userCpInfoMain3.getPetGrade(cpSpaceFragment.k) : -1) >= cpPetConfig.getGrade();
                ye5 ye5Var3 = cpSpaceFragment.i;
                if (ye5Var3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                if (ye5Var3.z.getCurrentItem() == baseViewHolder.getAdapterPosition() && z) {
                    AutoGoneView view3 = baseViewHolder.getView(R.id.agv);
                    view3.a();
                    ha haVar = view3.b;
                    view3.removeCallbacks(new zs(3, haVar));
                    view3.postDelayed(new zs(4, haVar), 5000L);
                }
                if (!z) {
                    view.getClass();
                    a9b.e(view, (String) null, (SvgaLoading.SourceType) null, false, 14);
                    view2.f();
                    baseViewHolder.setVisible(R.id.iv, true);
                    baseViewHolder.setVisible(R.id.svga, false);
                    baseViewHolder.setVisible(R.id.vap, false);
                    com.tongdaxing.erban.libcommon.glide.a.q(baseViewHolder.getView(R.id.iv), cpPetConfig.getBodyUnlockURL());
                    return;
                }
                String bodyDynamicMP4URL = cpPetConfig.getBodyDynamicMP4URL();
                if (bodyDynamicMP4URL != null && bodyDynamicMP4URL.length() != 0) {
                    view2.getClass();
                    view2.a(cpPetConfig.getBodyDynamicMP4URL(), null);
                    baseViewHolder.setVisible(R.id.iv, false);
                    baseViewHolder.setVisible(R.id.svga, false);
                    baseViewHolder.setVisible(R.id.vap, true);
                    return;
                }
                String decryptBodyUrl = cpPetConfig.getDecryptBodyUrl();
                if (decryptBodyUrl == null || decryptBodyUrl.length() == 0) {
                    com.tongdaxing.erban.libcommon.glide.a.q(baseViewHolder.getView(R.id.iv), cpPetConfig.getBodyStaticURL());
                    baseViewHolder.setVisible(R.id.iv, true);
                    baseViewHolder.setVisible(R.id.svga, false);
                    baseViewHolder.setVisible(R.id.vap, false);
                    return;
                }
                view.getClass();
                a9b.e(view, cpPetConfig.getDecryptBodyUrl(), (SvgaLoading.SourceType) null, false, 14);
                baseViewHolder.setVisible(R.id.iv, false);
                baseViewHolder.setVisible(R.id.svga, true);
                baseViewHolder.setVisible(R.id.vap, false);
            }

            public final void convertPayloads(BaseViewHolder baseViewHolder, Object obj2, List list4) {
                CpPetConfig cpPetConfig = (CpPetConfig) obj2;
                baseViewHolder.getClass();
                list4.getClass();
                super.convertPayloads(baseViewHolder, cpPetConfig, list4);
                if (cpPetConfig == null) {
                    return;
                }
                CpSpaceFragment cpSpaceFragment = this;
                UserCpInfoMain userCpInfoMain2 = (UserCpInfoMain) cpSpaceFragment.S6().f.d();
                boolean z = (userCpInfoMain2 != null ? userCpInfoMain2.getPetGrade(cpSpaceFragment.k) : -1) >= cpPetConfig.getGrade();
                ArrayList arrayList3 = new ArrayList(z42.o(list4, 10));
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.b(it.next(), "hi") && z) {
                        AutoGoneView view = baseViewHolder.getView(R.id.agv);
                        view.a();
                        ha haVar = view.b;
                        view.removeCallbacks(new zs(3, haVar));
                        view.postDelayed(new zs(4, haVar), 5000L);
                    }
                    arrayList3.add(Unit.a);
                }
            }
        });
        ye5 ye5Var3 = this.i;
        if (ye5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        BaseQuickAdapter adapter = ye5Var3.y.getAdapter();
        adapter.getClass();
        BaseQuickAdapter baseQuickAdapter = adapter;
        CpConfig cpConfig3 = (CpConfig) S6().j.d();
        if (cpConfig3 != null && (petMap = cpConfig3.getPetMap()) != null) {
            list2 = (List) petMap.get(String.valueOf(i));
        }
        baseQuickAdapter.setNewData(list2);
        U6(i2, false);
    }

    public final void U6(int i, boolean z) {
        ye5 ye5Var = this.i;
        if (ye5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var.y.endFakeDrag();
        ye5 ye5Var2 = this.i;
        if (ye5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var2.z.endFakeDrag();
        ye5 ye5Var3 = this.i;
        if (z) {
            if (ye5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            ViewPager2 viewPager2 = ye5Var3.y;
            viewPager2.getClass();
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            ViewPager2Kt.setCurrentItem$default(viewPager2, i, 750L, iff.Q(contextRequireContext), (TimeInterpolator) null, 0, 0, 56, (Object) null);
            ye5 ye5Var4 = this.i;
            if (ye5Var4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            ViewPager2 viewPager3 = ye5Var4.z;
            viewPager3.getClass();
            Context contextRequireContext2 = requireContext();
            contextRequireContext2.getClass();
            ViewPager2Kt.setCurrentItem$default(viewPager3, i, 750L, iff.Q(contextRequireContext2), (TimeInterpolator) null, 0, 0, 56, (Object) null);
        } else {
            if (ye5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            ye5Var3.y.setCurrentItem(i, false);
            ye5 ye5Var5 = this.i;
            if (ye5Var5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            ye5Var5.z.setCurrentItem(i, false);
        }
        ye5 ye5Var6 = this.i;
        if (ye5Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        BaseQuickAdapter adapter = ye5Var6.v.getAdapter();
        adapter.getClass();
        adapter.setNewData(q50.z(i));
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        super.onCreateView(layoutInflater, viewGroup, bundle);
        int i = ye5.A;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        ye5 ye5Var = (ye5) hbe.inflateInternal(layoutInflater, R.layout.fragment_relation_cp, viewGroup, false, (Object) null);
        ye5Var.getClass();
        this.i = ye5Var;
        if (ye5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        View root = ye5Var.getRoot();
        root.getClass();
        return root;
    }

    public final void onResume() {
        super.onResume();
        if (this.o || this.h) {
            S6().a(this.g, this.f, this.o);
        }
        this.o = false;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        view.getClass();
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("cpId")) == null) {
            string = UiStateKt.toastDefault;
        }
        this.f = string;
        Bundle arguments2 = getArguments();
        this.g = arguments2 != null ? arguments2.getLong("uid") : 0L;
        this.h = fo2.c(IAuthCore.class).isMySelf(this.g);
        int i = 0;
        getChildFragmentManager().g0("CoupleListDialog_RESULT", getViewLifecycleOwner(), new lr2(this, i));
        int i2 = 1;
        int i3 = 4;
        S6().f.e(this, new u(i3, new rr2(this, i2)));
        S6().d.e(this, new u(i3, new rr2(this, i)));
        int i4 = 2;
        S6().h.e(this, new u(i3, new rr2(this, i4)));
        S6().j.e(this, new u(i3, new rr2(this, 3)));
        ye5 ye5Var = this.i;
        if (ye5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var.w.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        float dimension = ((getResources().getDisplayMetrics().widthPixels - (getResources().getDimension(R.dimen.dp_73) * 4.0f)) - getResources().getDimension(R.dimen.dp_42)) / 3.0f;
        ye5 ye5Var2 = this.i;
        if (ye5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var2.w.addItemDecoration(new vr2(dimension));
        ye5 ye5Var3 = this.i;
        if (ye5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AutoScrollRecyclerView autoScrollRecyclerView = ye5Var3.w;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6(R.layout.item_cp_space_reward);
        CpConfig cpConfig = (CpConfig) S6().j.d();
        anonymousClass6.setNewData(cpConfig != null ? cpConfig.getCpRewardURLList() : null);
        autoScrollRecyclerView.setAdapter(anonymousClass6);
        ye5 ye5Var4 = this.i;
        if (ye5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var4.v.setLayoutManager(new AnonymousClass8(requireContext(), 3));
        ye5 ye5Var5 = this.i;
        if (ye5Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var5.v.addItemDecoration(new sw5(getResources().getDimensionPixelSize(R.dimen.dp_3), getResources().getDimensionPixelSize(R.dimen.dp_18)));
        ye5 ye5Var6 = this.i;
        if (ye5Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = ye5Var6.v;
        BaseQuickAdapter<nq2, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<nq2, BaseViewHolder>() { // from class: com.wooya.mobile.ui.me.user.fragment.CpSpaceFragment.onViewCreated.9
            public final void convert(BaseViewHolder baseViewHolder, Object obj) {
                nq2 nq2Var = (nq2) obj;
                baseViewHolder.getClass();
                nq2Var.getClass();
                baseViewHolder.getView(R.id.iv).setResourceOnlineId(nq2Var.a());
                baseViewHolder.setText(R.id.tv_name, CpSpaceFragment.this.getString(nq2Var.b));
            }
        };
        baseQuickAdapter.setOnItemClickListener(new lr2(this, i2));
        recyclerView.setAdapter(baseQuickAdapter);
        ye5 ye5Var7 = this.i;
        if (ye5Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var7.u.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        ye5 ye5Var8 = this.i;
        if (ye5Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var8.u.addItemDecoration(new sr2(this));
        ye5 ye5Var9 = this.i;
        if (ye5Var9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView2 = ye5Var9.u;
        BaseQuickAdapter<Integer, BaseViewHolder> baseQuickAdapter2 = new BaseQuickAdapter<Integer, BaseViewHolder>() { // from class: com.wooya.mobile.ui.me.user.fragment.CpSpaceFragment.onViewCreated.12
            public final void convert(BaseViewHolder baseViewHolder, Object obj) {
                int iIntValue = ((Number) obj).intValue();
                baseViewHolder.getClass();
                CpSpaceFragment cpSpaceFragment = CpSpaceFragment.this;
                Integer num = (Integer) cpSpaceFragment.l.get(Integer.valueOf(iIntValue));
                int iIntValue2 = num != null ? num.intValue() : 0;
                if (iIntValue2 != 0) {
                    TextView textView = ((RecyclerView.ViewHolder) baseViewHolder).itemView;
                    TextView textView2 = textView instanceof TextView ? textView : null;
                    if (textView2 != null) {
                        textView2.setText(cpSpaceFragment.getString(iIntValue2));
                    }
                }
            }
        };
        baseQuickAdapter2.setOnItemClickListener(new lr2(this, i4));
        recyclerView2.setAdapter(baseQuickAdapter2);
        ye5 ye5Var10 = this.i;
        if (ye5Var10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        List listH = y42.h(new Object[]{ye5Var10.p, ye5Var10.o});
        ArrayList arrayList = new ArrayList(z42.o(listH, 10));
        for (Object obj : listH) {
            if (this.h) {
                ((View) obj).setOnClickListener(new View.OnClickListener() { // from class: er2
                    public final void onClick(View view2) {
                        final fs2 fs2VarS6 = this.a.S6();
                        fs2VarS6.c.k(fs2VarS6.b().showLoading());
                        a aVar = fs2VarS6.a;
                        HttpRequestCallBack<Boolean> httpRequestCallBack = new HttpRequestCallBack<Boolean>() { // from class: com.wooya.mobile.ui.me.viewmodels.CpSpaceViewModel$switchShow$1
                            public final void onFailure(int i5, String str) {
                                fs2 fs2Var = fs2VarS6;
                                lpd lpdVar = fs2Var.c;
                                UiState uiStateB = fs2Var.b();
                                if (str == null) {
                                    str = UiStateKt.toastDefault;
                                }
                                lpdVar.k(uiStateB.dismissLoading(str));
                            }

                            public final void onSuccess(String str, Object obj2) {
                                Boolean bool = (Boolean) obj2;
                                fs2 fs2Var = fs2VarS6;
                                fs2Var.c.k(UiState.dismissLoading$default(fs2Var.b(), null, 1, null));
                                if (bool != null) {
                                    fs2Var.g.k(bool);
                                }
                            }
                        };
                        aVar.getRequest(UriProvider.switchCpShow(), aVar.getDefaultParams(), httpRequestCallBack);
                    }
                });
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_close_room_card);
            } else {
                CommonViewExtKt.setGone((View) obj);
            }
            arrayList.add(Unit.a);
        }
        ye5 ye5Var11 = this.i;
        if (ye5Var11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var11.g.setOnClickListener(new View.OnClickListener() { // from class: fr2
            public final void onClick(View view2) {
                CoupleListDialog coupleListDialog = new CoupleListDialog();
                a0 childFragmentManager = this.a.getChildFragmentManager();
                childFragmentManager.getClass();
                coupleListDialog.show(childFragmentManager, "coupleListDialog");
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_switch_CP);
            }
        });
        ye5 ye5Var12 = this.i;
        if (ye5Var12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var12.c.setOnClickListener(new View.OnClickListener() { // from class: gr2
            public final void onClick(View view2) {
                String str;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.CP_Tab_Pet_Feeding_button_1810);
                CpSpaceFragment cpSpaceFragment = this.a;
                CpConfig cpConfig2 = (CpConfig) cpSpaceFragment.S6().j.d();
                String h5Url = cpConfig2 != null ? cpConfig2.getH5Url() : null;
                if (h5Url == null || h5Url.length() <= 0) {
                    cpSpaceFragment.toast(R.string.cp_not_start);
                } else {
                    boolean zD = StringsKt.D(h5Url, "?", false);
                    String str2 = cpSpaceFragment.f;
                    int i5 = cpSpaceFragment.k;
                    if (zD) {
                        str = h5Url + "&cpId=" + str2 + "&petId=" + i5;
                    } else {
                        str = h5Url + "?cpId=" + str2 + "&petId=" + i5;
                    }
                    int i6 = CommonWebViewActivity.S;
                    Context contextRequireContext = cpSpaceFragment.requireContext();
                    contextRequireContext.getClass();
                    f18.H0(contextRequireContext, str);
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_view_more);
            }
        });
        ye5 ye5Var13 = this.i;
        if (ye5Var13 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var13.f.setOnClickListener(new View.OnClickListener() { // from class: hr2
            public final void onClick(View view2) {
                int i5 = CommonWebViewActivity.S;
                Context contextRequireContext = this.a.requireContext();
                contextRequireContext.getClass();
                f18.H0(contextRequireContext, BaseUrl.CP_RULE);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_rule);
            }
        });
        ye5 ye5Var14 = this.i;
        if (ye5Var14 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var14.h.setOnClickListener(new View.OnClickListener() { // from class: ir2
            public final void onClick(View view2) {
                CpSpaceFragment cpSpaceFragment = this.a;
                ta7 ta7Var = cpSpaceFragment.n;
                ta7 ta7Var2 = cpSpaceFragment.m;
                if (((ObjectAnimator) ta7Var2.getValue()).isRunning()) {
                    ((ObjectAnimator) ta7Var2.getValue()).cancel();
                    ((ObjectAnimator) ta7Var.getValue()).start();
                    return;
                }
                if (((ObjectAnimator) ta7Var.getValue()).isRunning()) {
                    ((ObjectAnimator) ta7Var.getValue()).cancel();
                    ((ObjectAnimator) ta7Var2.getValue()).start();
                    return;
                }
                ye5 ye5Var15 = cpSpaceFragment.i;
                if (ye5Var15 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                if (ye5Var15.j.getVisibility() == 0) {
                    ((ObjectAnimator) ta7Var.getValue()).start();
                } else {
                    ((ObjectAnimator) ta7Var2.getValue()).start();
                }
            }
        });
        ye5 ye5Var15 = this.i;
        if (ye5Var15 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var15.y.setUserInputEnabled(false);
        ye5 ye5Var16 = this.i;
        if (ye5Var16 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ViewPager2 viewPager2 = ye5Var16.y;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        boolean zQ = iff.Q(contextRequireContext);
        g11 g11Var = new g11();
        g11Var.a = zQ;
        viewPager2.setPageTransformer(g11Var);
        ye5 ye5Var17 = this.i;
        if (ye5Var17 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var17.y.setAdapter(new AnonymousClass19(R.layout.item_cp_space_pet_bg));
        ye5 ye5Var18 = this.i;
        if (ye5Var18 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ViewPager2 viewPager3 = ye5Var18.z;
        Context contextRequireContext2 = requireContext();
        contextRequireContext2.getClass();
        boolean zQ2 = iff.Q(contextRequireContext2);
        sr9 sr9Var = new sr9();
        sr9Var.a = zQ2;
        viewPager3.setPageTransformer(sr9Var);
        ye5 ye5Var19 = this.i;
        if (ye5Var19 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var19.z.registerOnPageChangeCallback(new ur2(this));
        ye5 ye5Var20 = this.i;
        if (ye5Var20 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var20.z.setOffscreenPageLimit(3);
        ye5 ye5Var21 = this.i;
        if (ye5Var21 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var21.z.setUserInputEnabled(false);
        ye5 ye5Var22 = this.i;
        if (ye5Var22 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var22.d.setOnClickListener(new View.OnClickListener() { // from class: jr2
            public final void onClick(View view2) {
                CpSpaceFragment cpSpaceFragment = this.a;
                ye5 ye5Var23 = cpSpaceFragment.i;
                if (ye5Var23 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                ViewPager2 viewPager4 = ye5Var23.z;
                viewPager4.getClass();
                if (ViewPager2Kt.isCurrentItemAnim(viewPager4)) {
                    return;
                }
                ye5 ye5Var24 = cpSpaceFragment.i;
                if (ye5Var24 != null) {
                    cpSpaceFragment.U6(Math.max(0, ye5Var24.z.getCurrentItem() - 1), true);
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        ye5 ye5Var23 = this.i;
        if (ye5Var23 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var23.e.setOnClickListener(new View.OnClickListener() { // from class: kr2
            public final void onClick(View view2) {
                Map petMap;
                List list;
                CpSpaceFragment cpSpaceFragment = this.a;
                ye5 ye5Var24 = cpSpaceFragment.i;
                if (ye5Var24 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                ViewPager2 viewPager4 = ye5Var24.z;
                viewPager4.getClass();
                if (ViewPager2Kt.isCurrentItemAnim(viewPager4)) {
                    return;
                }
                CpConfig cpConfig2 = (CpConfig) cpSpaceFragment.S6().j.d();
                int size = ((cpConfig2 == null || (petMap = cpConfig2.getPetMap()) == null || (list = (List) petMap.get(String.valueOf(cpSpaceFragment.k))) == null) ? 1 : list.size()) - 1;
                ye5 ye5Var25 = cpSpaceFragment.i;
                if (ye5Var25 != null) {
                    cpSpaceFragment.U6(Math.min(size, ye5Var25.z.getCurrentItem() + 1), true);
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
        });
        ye5 ye5Var24 = this.i;
        if (ye5Var24 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var24.k.setOnClickListener(new View.OnClickListener() { // from class: mr2
            public final void onClick(View view2) {
                CpUserInfo myUserVO;
                CpUser userVO;
                CpSpaceFragment cpSpaceFragment = this.a;
                UserCpInfoMain userCpInfoMain = (UserCpInfoMain) cpSpaceFragment.S6().f.d();
                if (userCpInfoMain == null || (myUserVO = userCpInfoMain.getMyUserVO()) == null || (userVO = myUserVO.getUserVO()) == null) {
                    return;
                }
                long uid = userVO.getUid();
                int i5 = UserInfoActivity.x;
                FragmentActivity fragmentActivityRequireActivity = cpSpaceFragment.requireActivity();
                fragmentActivityRequireActivity.getClass();
                rv1.K(fragmentActivityRequireActivity, uid);
            }
        });
        ye5 ye5Var25 = this.i;
        if (ye5Var25 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var25.m.setOnClickListener(new View.OnClickListener() { // from class: nr2
            public final void onClick(View view2) {
                CpUserInfo cpUserVO;
                CpUser userVO;
                CpSpaceFragment cpSpaceFragment = this.a;
                UserCpInfoMain userCpInfoMain = (UserCpInfoMain) cpSpaceFragment.S6().f.d();
                if (userCpInfoMain == null || (cpUserVO = userCpInfoMain.getCpUserVO()) == null || (userVO = cpUserVO.getUserVO()) == null) {
                    return;
                }
                long uid = userVO.getUid();
                int i5 = UserInfoActivity.x;
                FragmentActivity fragmentActivityRequireActivity = cpSpaceFragment.requireActivity();
                fragmentActivityRequireActivity.getClass();
                rv1.K(fragmentActivityRequireActivity, uid);
            }
        });
        ye5 ye5Var26 = this.i;
        if (ye5Var26 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var26.a.setOnClickListener(new View.OnClickListener() { // from class: or2
            public final void onClick(View view2) {
                CpSpaceFragment cpSpaceFragment = this.a;
                cpSpaceFragment.startActivity(new Intent(cpSpaceFragment.requireContext(), FriendListActivity.class));
            }
        });
        ye5 ye5Var27 = this.i;
        if (ye5Var27 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var27.b.setOnClickListener(new View.OnClickListener() { // from class: pr2
            public final void onClick(View view2) {
                int i5 = CpSpaceActivity.t;
                Context contextRequireContext3 = this.a.requireContext();
                contextRequireContext3.getClass();
                ph8.W0(contextRequireContext3, fo2.c(IAuthCore.class).getCurrentUid(), UiStateKt.toastDefault, (16 & 8) != 0 ? 0 : null, (16 & 16) != 0 ? 0 : 0);
            }
        });
        ye5 ye5Var28 = this.i;
        if (ye5Var28 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(ye5Var28.g, this.h);
        ye5 ye5Var29 = this.i;
        if (ye5Var29 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(ye5Var29.a, this.h);
        ye5 ye5Var30 = this.i;
        if (ye5Var30 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(ye5Var30.d, this.h);
        ye5 ye5Var31 = this.i;
        if (ye5Var31 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(ye5Var31.e, this.h);
        ye5 ye5Var32 = this.i;
        if (ye5Var32 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(ye5Var32.h, this.h);
        ye5 ye5Var33 = this.i;
        if (ye5Var33 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(ye5Var33.c, this.h);
        ye5 ye5Var34 = this.i;
        if (ye5Var34 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.visible(ye5Var34.i, !this.h);
        ye5 ye5Var35 = this.i;
        if (ye5Var35 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ye5Var35.j.setPivotY(0.0f);
        Context contextRequireContext3 = requireContext();
        contextRequireContext3.getClass();
        String resourceOnlinePathById = AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_cp_space_privilege_bg);
        sq2 sq2Var = new sq2(this, i2);
        hq5 hq5Var = new hq5(21);
        ba6 ba6Var = new ba6(contextRequireContext3);
        ba6Var.c = resourceOnlinePathById;
        ia6.a(ba6Var);
        ba6Var.d = new ex5(6, hq5Var, sq2Var);
        lyb.a(contextRequireContext3).a(ba6Var.a());
    }
}
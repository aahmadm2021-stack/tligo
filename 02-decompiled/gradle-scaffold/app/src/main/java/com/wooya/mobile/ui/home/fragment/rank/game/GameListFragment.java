package com.wooya.mobile.ui.home.fragment.rank.game;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.game.DomiModularInfo;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment;
import com.wooya.mobile.ui.widget.viewpager.RtlViewPagerFixed;
import defpackage.ce5;
import defpackage.hm5;
import defpackage.im5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class GameListFragment extends BaseLazyFragment {
    public int c;
    public String d;
    public ce5 e;

    public static final boolean Y6(int i, ArrayList arrayList) {
        if (i == 5) {
            return arrayList.contains(GameConfigBean.Companion.getGAME_MARK_POKE());
        }
        if (i == 6) {
            return arrayList.contains(GameConfigBean.Companion.getGAME_MARK_FRUIT());
        }
        if (i == 8) {
            return arrayList.contains(GameConfigBean.Companion.getGAME_MARK_WHELL());
        }
        if (i == 12) {
            return arrayList.contains(GameConfigBean.Companion.getGAME_MARK_BEAN());
        }
        if (i == 14) {
            return arrayList.contains(GameConfigBean.Companion.getGAME_MARK_777());
        }
        if (i != 16) {
            return false;
        }
        return arrayList.contains(GameConfigBean.Companion.getGAME_MARK_BIG());
    }

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final View W6(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        ce5 ce5VarInflate = ce5.inflate(layoutInflater);
        ce5VarInflate.getClass();
        this.e = ce5VarInflate;
        View root = ce5VarInflate.getRoot();
        root.getClass();
        return root;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01da  */
    /* JADX WARN: Code duplicated, block: B:101:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:102:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:103:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x01d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d6  */
    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final void X6() {
        int iIndexOf;
        String game_mark_poke;
        CharSequence gameName;
        char c;
        char c2;
        int i;
        int i2 = 5;
        Bundle arguments = getArguments();
        this.d = arguments != null ? arguments.getString("initGameMark") : null;
        new HashMap();
        ArrayList arrayList = new ArrayList();
        List<DomiModularInfo> gameConfigs = AppGlobalVariable.INSTANCE.getGameConfigs();
        if (gameConfigs != null) {
            for (DomiModularInfo domiModularInfo : gameConfigs) {
                if (domiModularInfo.getShowRank()) {
                    arrayList.add(domiModularInfo.getGameMarkStr());
                }
            }
        }
        wt6.F("GameListFragment", "GameListFragment enableGameMark ".concat(CollectionsKt.R(arrayList, ",", (String) null, (String) null, (Function1) null, 62)), new long[]{703});
        ArrayList arrayList2 = new ArrayList();
        if (Y6(8, arrayList)) {
            arrayList2.add(8);
        }
        if (Y6(14, arrayList)) {
            arrayList2.add(14);
        }
        if (Y6(16, arrayList)) {
            arrayList2.add(16);
        }
        if (Y6(12, arrayList)) {
            arrayList2.add(12);
        }
        if (Y6(5, arrayList)) {
            arrayList2.add(5);
        }
        if (Y6(6, arrayList)) {
            arrayList2.add(6);
        }
        String str = this.d;
        GameConfigBean.Companion companion = GameConfigBean.Companion;
        if (Intrinsics.b(str, companion.getGAME_MARK_WHELL())) {
            iIndexOf = arrayList2.indexOf(8);
        } else if (Intrinsics.b(str, companion.getGAME_MARK_777())) {
            iIndexOf = arrayList2.indexOf(14);
        } else if (Intrinsics.b(str, companion.getGAME_MARK_BIG())) {
            iIndexOf = arrayList2.indexOf(16);
        } else if (Intrinsics.b(str, companion.getGAME_MARK_BEAN())) {
            iIndexOf = arrayList2.indexOf(12);
        } else if (Intrinsics.b(str, companion.getGAME_MARK_POKE())) {
            iIndexOf = arrayList2.indexOf(5);
        } else {
            iIndexOf = Intrinsics.b(str, companion.getGAME_MARK_FRUIT()) ? arrayList2.indexOf(6) : 0;
        }
        if (iIndexOf < 0) {
            iIndexOf = 0;
        }
        ArrayList arrayList3 = new ArrayList(z42.o(arrayList2, 10));
        int i3 = 0;
        for (Object obj : arrayList2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                y42.n();
                throw null;
            }
            int iIntValue = ((Number) obj).intValue();
            ce5 ce5Var = this.e;
            if (ce5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            TabLayout tabLayout = ce5Var.a;
            yyc yycVarH = tabLayout.h();
            View viewInflate = LayoutInflater.from(requireContext()).inflate(R.layout.item_rank_game_tab, (ViewGroup) null);
            CommonViewExtKt.selected(viewInflate, i3 == iIndexOf);
            TextView textViewFindViewById = viewInflate.findViewById(R.id.tv);
            if (iIntValue == i2) {
                game_mark_poke = GameConfigBean.Companion.getGAME_MARK_POKE();
            } else if (iIntValue == 6) {
                game_mark_poke = GameConfigBean.Companion.getGAME_MARK_FRUIT();
            } else if (iIntValue == 8) {
                game_mark_poke = GameConfigBean.Companion.getGAME_MARK_WHELL();
            } else if (iIntValue == 12) {
                game_mark_poke = GameConfigBean.Companion.getGAME_MARK_BEAN();
            } else if (iIntValue != 14) {
                game_mark_poke = iIntValue != 16 ? null : GameConfigBean.Companion.getGAME_MARK_BIG();
            } else {
                game_mark_poke = GameConfigBean.Companion.getGAME_MARK_777();
            }
            DomiModularInfo modularGameConfigByMark = AppGlobalVariable.INSTANCE.getModularGameConfigByMark(game_mark_poke);
            if (modularGameConfigByMark != null && (gameName = modularGameConfigByMark.getGameName()) != null) {
                if (StringsKt.K(gameName)) {
                    gameName = null;
                }
                if (gameName == null) {
                    if (iIntValue != i2) {
                        gameName = "Teen Patti";
                    } else if (iIntValue != 6) {
                        gameName = "Fruit Loops";
                    } else if (iIntValue != 8) {
                        gameName = "Roulette";
                    } else if (iIntValue != 12) {
                        gameName = "Seed Beans";
                    } else if (iIntValue != 14) {
                        gameName = "Slots";
                    } else if (iIntValue != 16) {
                        gameName = UiStateKt.toastDefault;
                    } else {
                        gameName = "Slices";
                    }
                }
            } else if (iIntValue != i2) {
                gameName = "Teen Patti";
            } else if (iIntValue != 6) {
                gameName = "Fruit Loops";
            } else if (iIntValue != 8) {
                gameName = "Roulette";
            } else if (iIntValue != 12) {
                gameName = "Seed Beans";
            } else if (iIntValue != 14) {
                gameName = "Slots";
            } else if (iIntValue != 16) {
                gameName = UiStateKt.toastDefault;
            } else {
                gameName = "Slices";
            }
            textViewFindViewById.setText(gameName);
            ImageView imageViewFindViewById = viewInflate.findViewById(R.id.iv);
            if (iIntValue == i2) {
                c = 16;
                c2 = 14;
                i = R.mipmap.ic_rank_patti;
            } else if (iIntValue == 6) {
                c = 16;
                c2 = 14;
                i = R.mipmap.ic_rank_fruit;
            } else if (iIntValue == 8) {
                c = 16;
                c2 = 14;
                i = R.mipmap.ic_rank_roulette;
            } else if (iIntValue != 12) {
                c2 = 14;
                if (iIntValue != 14) {
                    c = 16;
                    i = iIntValue != 16 ? 0 : R.mipmap.ic_rank_big_wei;
                } else {
                    c = 16;
                    i = R.mipmap.ic_rank_777;
                }
            } else {
                c = 16;
                c2 = 14;
                i = R.mipmap.ic_rank_bean;
            }
            imageViewFindViewById.setImageResource(i);
            yycVarH.c = viewInflate;
            bzc bzcVar = yycVarH.e;
            if (bzcVar != null) {
                bzcVar.d();
            }
            tabLayout.b(yycVarH, tabLayout.b.isEmpty());
            arrayList3.add(Unit.a);
            i3 = i4;
            i2 = 5;
        }
        ArrayList arrayList4 = new ArrayList(3);
        ArrayList arrayList5 = new ArrayList(z42.o(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            GameListGroupFragment gameListGroupFragment = new GameListGroupFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("rankGameType", iIntValue2);
            gameListGroupFragment.setArguments(bundle);
            arrayList5.add(Boolean.valueOf(arrayList4.add(gameListGroupFragment)));
        }
        ce5 ce5Var2 = this.e;
        if (ce5Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ce5Var2.a.a(new hm5(this, arrayList2));
        ce5 ce5Var3 = this.e;
        if (ce5Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RtlViewPagerFixed rtlViewPagerFixed = ce5Var3.b;
        rtlViewPagerFixed.setAdapter(new nv0(getChildFragmentManager(), arrayList4));
        rtlViewPagerFixed.b(new im5(this, 0));
        rtlViewPagerFixed.setOffscreenPageLimit(arrayList4.size());
        ce5 ce5Var4 = this.e;
        if (ce5Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ce5Var4.b.setCurrentItem(iIndexOf);
    }

    public final void onDestroyView() {
        ce5 ce5Var = this.e;
        if (ce5Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ce5Var.getRoot().setBackgroundResource(0);
        super.onDestroyView();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
    }
}
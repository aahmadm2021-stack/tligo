package com.wooya.mobile.ui.home.fragment.rank.game;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.game.DomiModularInfo;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment;
import defpackage.d24;
import defpackage.ke5;
import defpackage.km5;
import defpackage.lm5;
import defpackage.mv0;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class GameRecordFragment extends BaseLazyFragment {
    public int c;
    public ke5 d;
    public final int[] e = {11, 15, 17, 13, 9, 10};
    public final ta7 f = a.a(LazyThreadSafetyMode.NONE, new d24(this, 28));

    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final View W6(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = ke5.c;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        ke5 ke5Var = (ke5) hbe.inflateInternal(layoutInflater, R.layout.fragment_rank_contribute_game_record, viewGroup, false, (Object) null);
        ke5Var.getClass();
        this.d = ke5Var;
        View root = ke5Var.getRoot();
        root.getClass();
        return root;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    @Override // com.wooya.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public final void X6() throws String {
        int i;
        String game_mark_poke;
        String str;
        String gameName;
        int i2;
        Bundle arguments = getArguments();
        String str2 = null;
        String string = arguments != null ? arguments.getString("initGameMark") : null;
        GameConfigBean.Companion companion = GameConfigBean.Companion;
        int i3 = 0;
        if (Intrinsics.b(string, companion.getGAME_MARK_WHELL())) {
            i = 0;
        } else if (Intrinsics.b(string, companion.getGAME_MARK_777())) {
            i = 1;
        } else if (Intrinsics.b(string, companion.getGAME_MARK_BIG())) {
            i = 2;
        } else if (Intrinsics.b(string, companion.getGAME_MARK_BEAN())) {
            i = 3;
        } else if (Intrinsics.b(string, companion.getGAME_MARK_POKE())) {
            i = 4;
        } else if (Intrinsics.b(string, companion.getGAME_MARK_FRUIT())) {
            i = 5;
        } else {
            i = 0;
        }
        int[] iArr = this.e;
        ArrayList arrayList = new ArrayList(iArr.length);
        int length = iArr.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int i6 = iArr[i4];
            int i7 = i5 + 1;
            ke5 ke5Var = this.d;
            if (ke5Var == null) {
                String str3 = str2;
                Intrinsics.h("_binding");
                throw str3;
            }
            TabLayout tabLayout = ke5Var.a;
            yyc yycVarH = tabLayout.h();
            View viewInflate = LayoutInflater.from(requireContext()).inflate(R.layout.item_rank_game_tab, str2);
            TextView textViewFindViewById = viewInflate.findViewById(R.id.tv);
            CommonViewExtKt.selected(textViewFindViewById, i5 == i);
            switch (i6) {
                case 9:
                    game_mark_poke = GameConfigBean.Companion.getGAME_MARK_POKE();
                    str = str2;
                    break;
                case 10:
                    game_mark_poke = GameConfigBean.Companion.getGAME_MARK_FRUIT();
                    str = str2;
                    break;
                case 11:
                    game_mark_poke = GameConfigBean.Companion.getGAME_MARK_WHELL();
                    str = str2;
                    break;
                case 12:
                case 14:
                case 16:
                default:
                    game_mark_poke = str2;
                    str = game_mark_poke;
                    break;
                case 13:
                    game_mark_poke = GameConfigBean.Companion.getGAME_MARK_BEAN();
                    str = str2;
                    break;
                case 15:
                    game_mark_poke = GameConfigBean.Companion.getGAME_MARK_777();
                    str = str2;
                    break;
                case 17:
                    game_mark_poke = GameConfigBean.Companion.getGAME_MARK_BIG();
                    str = str2;
                    break;
            }
            DomiModularInfo modularGameConfigByMark = AppGlobalVariable.INSTANCE.getModularGameConfigByMark(game_mark_poke);
            if (modularGameConfigByMark != null && (gameName = modularGameConfigByMark.getGameName()) != null) {
                if (StringsKt.K(gameName)) {
                    gameName = str;
                }
                if (gameName == null) {
                    switch (i6) {
                        case 9:
                            gameName = "Teen Patti";
                            break;
                        case 10:
                            gameName = "Fruit Loops";
                            break;
                        case 11:
                            gameName = "Roulette";
                            break;
                        case 12:
                        case 14:
                        case 16:
                        default:
                            gameName = UiStateKt.toastDefault;
                            break;
                        case 13:
                            gameName = "Seed Beans";
                            break;
                        case 15:
                            gameName = "Slots";
                            break;
                        case 17:
                            gameName = "Slices";
                            break;
                    }
                }
            } else {
                switch (i6) {
                    case 9:
                        gameName = "Teen Patti";
                        break;
                    case 10:
                        gameName = "Fruit Loops";
                        break;
                    case 11:
                        gameName = "Roulette";
                        break;
                    case 12:
                    case 14:
                    case 16:
                    default:
                        gameName = UiStateKt.toastDefault;
                        break;
                    case 13:
                        gameName = "Seed Beans";
                        break;
                    case 15:
                        gameName = "Slots";
                        break;
                    case 17:
                        gameName = "Slices";
                        break;
                }
            }
            textViewFindViewById.setText(gameName);
            ImageView imageViewFindViewById = viewInflate.findViewById(R.id.iv);
            switch (i6) {
                case 9:
                    i2 = R.mipmap.ic_rank_patti;
                    break;
                case 10:
                    i2 = R.mipmap.ic_rank_fruit;
                    break;
                case 11:
                    i2 = R.mipmap.ic_rank_roulette;
                    break;
                case 12:
                case 14:
                case 16:
                default:
                    i2 = 0;
                    break;
                case 13:
                    i2 = R.mipmap.ic_rank_bean;
                    break;
                case 15:
                    i2 = R.mipmap.ic_rank_777;
                    break;
                case 17:
                    i2 = R.mipmap.ic_rank_big_wei;
                    break;
            }
            imageViewFindViewById.setImageResource(i2);
            yycVarH.c = viewInflate;
            bzc bzcVar = yycVarH.e;
            if (bzcVar != null) {
                bzcVar.d();
            }
            tabLayout.b(yycVarH, tabLayout.b.isEmpty());
            arrayList.add(Unit.a);
            i4++;
            i5 = i7;
            str2 = str;
        }
        String str4 = str2;
        ke5 ke5Var2 = this.d;
        if (ke5Var2 == null) {
            Intrinsics.h("_binding");
            throw str4;
        }
        ke5Var2.a.a(new km5(this, i3));
        ke5 ke5Var3 = this.d;
        if (ke5Var3 == null) {
            Intrinsics.h("_binding");
            throw str4;
        }
        ViewPager2 viewPager2 = ke5Var3.b;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        viewPager2.setAdapter(new mv0(fragmentActivityRequireActivity, (ArrayList) this.f.getValue()));
        viewPager2.registerOnPageChangeCallback(new lm5(this));
        viewPager2.setOffscreenPageLimit(3);
        ke5 ke5Var4 = this.d;
        if (ke5Var4 != null) {
            ke5Var4.b.setCurrentItem(i);
        } else {
            Intrinsics.h("_binding");
            throw str4;
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ke5 ke5Var = this.d;
        if (ke5Var != null) {
            ke5Var.getRoot().setBackgroundResource(R.mipmap.ic_rank_contribute_game_record);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}
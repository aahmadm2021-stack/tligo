package com.wooya.mobile.room.blindbox;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.blindbox.BlindBoxRankItem;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.blindbox.BlindBoxRankDialog;
import com.wooya.mobile.room.blindbox.BlindBoxRuleDialog;
import defpackage.ak3;
import defpackage.b61;
import defpackage.h61;
import defpackage.n0;
import defpackage.qc0;
import defpackage.r46;
import defpackage.te;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(BlindBoxPresenter.class)
public final class BlindBoxRankDialog extends BaseMvpDialogFragment<r46, BlindBoxPresenter> implements r46 {
    public final h42 i;
    public int j;
    public final ArrayList k;
    public ak3 l;

    public BlindBoxRankDialog() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.wooya.mobile.room.blindbox.BlindBoxRankDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Fragment m١٣٧invoke() {
                return this;
            }
        };
        final ta7 ta7VarA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<qde>() { // from class: com.wooya.mobile.room.blindbox.BlindBoxRankDialog$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final qde invoke() {
                return (qde) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.i = new h42(dka.a.b(h61.class), new Function0<pde>() { // from class: com.wooya.mobile.room.blindbox.BlindBoxRankDialog$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final pde invoke() {
                return ((qde) ta7VarA.getValue()).getViewModelStore();
            }
        }, new Function0<lde>() { // from class: com.wooya.mobile.room.blindbox.BlindBoxRankDialog$special$$inlined$viewModels$default$5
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
        }, new Function0<mv2>() { // from class: com.wooya.mobile.room.blindbox.BlindBoxRankDialog$special$$inlined$viewModels$default$4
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
        this.j = 1;
        BlindBoxRankListFragment blindBoxRankListFragment = new BlindBoxRankListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        blindBoxRankListFragment.setArguments(bundle);
        BlindBoxRankListFragment blindBoxRankListFragment2 = new BlindBoxRankListFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("type", 2);
        blindBoxRankListFragment2.setArguments(bundle2);
        BlindBoxRankListFragment blindBoxRankListFragment3 = new BlindBoxRankListFragment();
        Bundle bundle3 = new Bundle();
        bundle3.putInt("type", 3);
        blindBoxRankListFragment3.setArguments(bundle3);
        this.k = y42.d(new BlindBoxRankListFragment[]{blindBoxRankListFragment, blindBoxRankListFragment2, blindBoxRankListFragment3});
    }

    public final ak3 U6() {
        ak3 ak3Var = this.l;
        if (ak3Var != null) {
            return ak3Var;
        }
        Intrinsics.h("_binding");
        throw null;
    }

    public final void V6(int i) {
        if (i == 0) {
            U6().e.setBackgroundResource(R.mipmap.icon_blind_box_rank_tab_bg);
            U6().d.setBackgroundResource(0);
            U6().a.setBackgroundResource(0);
            CommonViewExtKt.setVisible(U6().g);
            CommonViewExtKt.setGone(U6().h);
            CommonViewExtKt.setGone(U6().i);
            return;
        }
        if (i == 1) {
            U6().d.setBackgroundResource(R.mipmap.icon_blind_box_rank_tab_bg);
            U6().e.setBackgroundResource(0);
            U6().a.setBackgroundResource(0);
            CommonViewExtKt.setGone(U6().g);
            CommonViewExtKt.setVisible(U6().h);
            CommonViewExtKt.setGone(U6().i);
            return;
        }
        if (i != 2) {
            return;
        }
        U6().a.setBackgroundResource(R.mipmap.icon_blind_box_rank_tab_bg);
        U6().e.setBackgroundResource(0);
        U6().d.setBackgroundResource(0);
        CommonViewExtKt.setGone(U6().g);
        CommonViewExtKt.setGone(U6().h);
        CommonViewExtKt.setVisible(U6().i);
    }

    public final void W6(BlindBoxRankItem blindBoxRankItem) {
        int i;
        int seqNo = blindBoxRankItem.getSeqNo();
        if (seqNo == 1) {
            ImageView imageViewFindViewById = U6().f.findViewById(R.id.iv_index);
            CommonViewExtKt.setVisible(imageViewFindViewById);
            imageViewFindViewById.setImageResource(R.mipmap.icon_blindbox_rank_top1);
        } else if (seqNo == 2) {
            ImageView imageViewFindViewById2 = U6().f.findViewById(R.id.iv_index);
            CommonViewExtKt.setVisible(imageViewFindViewById2);
            imageViewFindViewById2.setImageResource(R.mipmap.icon_blindbox_rank_top2);
        } else if (seqNo != 3) {
            CommonViewExtKt.setGone(U6().f.findViewById(R.id.iv_index));
        } else {
            ImageView imageViewFindViewById3 = U6().f.findViewById(R.id.iv_index);
            CommonViewExtKt.setVisible(imageViewFindViewById3);
            imageViewFindViewById3.setImageResource(R.mipmap.icon_blindbox_rank_top3);
        }
        U6().f.findViewById(R.id.tv_index).setText(String.valueOf(blindBoxRankItem.getSeqNo() <= 0 ? "--" : Integer.valueOf(blindBoxRankItem.getSeqNo())));
        U6().f.findViewById(R.id.tv_nick).setText(String.valueOf(blindBoxRankItem.getNick()));
        U6().f.findViewById(R.id.tv_coin).setText("x" + blindBoxRankItem.getNumber());
        ImgExtKt.loadLevel(U6().f.findViewById(R.id.iv_user_level), blindBoxRankItem.getWealthLvPic());
        com.tongdaxing.erban.libcommon.glide.a.g(U6().f.findViewById(R.id.iv_avater), blindBoxRankItem.getAvatar(), false, 0, 6);
        ImageView imageViewFindViewById4 = U6().f.findViewById(R.id.iv_gift);
        int i2 = this.j;
        if (i2 != 1) {
            i = i2 != 2 ? R.mipmap.icon_blind_box_gift_advanced : R.mipmap.icon_blind_box_gift_intermediate;
        } else {
            i = R.mipmap.icon_blind_box_gift_primary;
        }
        imageViewFindViewById4.setImageResource(i);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    public final void initiate() {
        super.initiate();
        setCancelable(true);
        U6().e.setOnClickListener(new View.OnClickListener() { // from class: x51
            public final void onClick(View view) {
                BlindBoxRankDialog blindBoxRankDialog = this.a;
                blindBoxRankDialog.V6(0);
                blindBoxRankDialog.U6().j.setCurrentItem(0, true);
            }
        });
        U6().d.setOnClickListener(new View.OnClickListener() { // from class: y51
            public final void onClick(View view) {
                BlindBoxRankDialog blindBoxRankDialog = this.a;
                blindBoxRankDialog.V6(1);
                blindBoxRankDialog.U6().j.setCurrentItem(1, true);
            }
        });
        U6().a.setOnClickListener(new View.OnClickListener() { // from class: z51
            public final void onClick(View view) {
                BlindBoxRankDialog blindBoxRankDialog = this.a;
                blindBoxRankDialog.V6(2);
                blindBoxRankDialog.U6().j.setCurrentItem(2, true);
            }
        });
        U6().b.setOnClickListener(new View.OnClickListener() { // from class: a61
            public final void onClick(View view) {
                this.a.dismiss();
            }
        });
        U6().j.setOffscreenPageLimit(3);
        U6().j.setAdapter(new te(this, getChildFragmentManager(), getLifecycle(), 6));
        U6().j.registerOnPageChangeCallback(new b61(this));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = ak3.k;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        ak3 ak3Var = (ak3) hbe.inflateInternal(layoutInflater, R.layout.dialog_blind_box_rank, viewGroup, false, (Object) null);
        ak3Var.getClass();
        this.l = ak3Var;
        View root = ak3Var.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((h61) this.i.getValue()).b.e(this, new qc0(3, new n0(this, 6)));
        U6().c.setOnClickListener(new View.OnClickListener() { // from class: w51
            public final void onClick(View view2) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.click_blind_gift_rank_rule_icon);
                new BlindBoxRuleDialog().show(this.a.getChildFragmentManager(), "BlindBoxRuleDialog");
            }
        });
    }
}
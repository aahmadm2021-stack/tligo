package com.wooya.mobile.room.avroom.dialog.exit;

import android.R;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.game.GameConfigBean;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.sud.bean.SudGameInfoBean;
import com.tongdaxing.xchat_core.sud.ludo.LudoGameConfigBean;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.avroom.adapter.video.ExitRecommendRoomAdapter;
import com.wooya.mobile.room.avroom.dialog.exit.ExitRecommendRoomDialog;
import com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.wooya.mobile.room.presenter.base.BaseRoomDetailPresenter$getRecommendRoomList$1;
import defpackage.b63;
import defpackage.d24;
import defpackage.d74;
import defpackage.u66;
import defpackage.vk3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@ev2(BaseRoomDetailPresenter.class)
public final class ExitRecommendRoomDialog extends BaseMvpDialogFragment<u66, BaseRoomDetailPresenter<u66>> implements u66 {
    public vk3 i;
    public final ta7 j = kotlin.a.b(new d24(this, 13));
    public final ta7 k = kotlin.a.b(new d74(14));
    public final RotateAnimation l;

    public ExitRecommendRoomDialog() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setDuration(2000L);
        rotateAnimation.setRepeatCount(-1);
        this.l = rotateAnimation;
    }

    public final void U6() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null) {
            return;
        }
        vk3 vk3Var = this.i;
        if (vk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vk3Var.e.startAnimation(this.l);
        BaseRoomDetailPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.l().m(currentRoomInfo.getRoomId(), true, currentRoomInfo.getRoomType() == 3 ? 2 : 1, 4, new BaseRoomDetailPresenter$getRecommendRoomList$1(mvpPresenter));
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // defpackage.u66
    public final void j(List list) {
        if (list != null && !list.isEmpty()) {
            ((ExitRecommendRoomAdapter) this.k.getValue()).setNewData(list);
        }
        vk3 vk3Var = this.i;
        if (vk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vk3Var.e.clearAnimation();
        vk3 vk3Var2 = this.i;
        if (vk3Var2 != null) {
            vk3Var2.e.setRotation(0.0f);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        vk3 vk3VarBind = vk3.bind(layoutInflater.inflate(R.layout.dialog_exit_recommend_room, viewGroup, false));
        vk3VarBind.getClass();
        this.i = vk3VarBind;
        ConstraintLayout constraintLayout = vk3VarBind.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        dialog.getClass();
        Window window = dialog.getWindow();
        window.getClass();
        View viewOnBindView = onBindView(layoutInflater, (ViewGroup) window.findViewById(R.id.content));
        window.setLayout(-2, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(R.style.WindowBottomAnimationStyleEnd);
        window.setGravity(8388693);
        return viewOnBindView;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        vk3 vk3Var = this.i;
        if (vk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        if (vk3Var.d.d) {
            DemoCache.setRecommendRoomNextTipTime(fo2.c(IAuthCore.class).getCurrentUid(), System.currentTimeMillis() + 604800000);
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Check_do_not_recommend_within_seven_days_v1630);
        } else if (vk3Var.c.d) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Check_do_not_recommend_today_v1630);
            DemoCache.setRecommendRoomNextTipTime(fo2.c(IAuthCore.class).getCurrentUid(), System.currentTimeMillis() + 86400000);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        vk3 vk3Var = this.i;
        if (vk3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vk3Var.f.setLayoutManager(new LinearLayoutManager(getContext()));
        vk3 vk3Var2 = this.i;
        if (vk3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView recyclerView = vk3Var2.f;
        ta7 ta7Var = this.k;
        recyclerView.setAdapter((ExitRecommendRoomAdapter) ta7Var.getValue());
        ((ExitRecommendRoomAdapter) ta7Var.getValue()).setOnItemClickListener(new b63(this, 23));
        ((ExitRecommendRoomAdapter) ta7Var.getValue()).setNewData((ArrayList) this.j.getValue());
        vk3 vk3Var3 = this.i;
        if (vk3Var3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vk3Var3.b.setOnClickListener(new View.OnClickListener() { // from class: com.wooya.mobile.room.avroom.dialog.exit.a
            public final void onClick(View view2) {
                String string;
                LudoGameConfigBean baseConf;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Still_exit_v1630);
                ExitRecommendRoomDialog exitRecommendRoomDialog = this.a;
                if (exitRecommendRoomDialog.isAdded()) {
                    SudGameInfoBean sudGameInfo = AvRoomDataManager.get().getSudGameInfo();
                    if (AvRoomDataManager.get().isMyInSudGame() && sudGameInfo != null) {
                        int status = sudGameInfo.getStatus();
                        String string2 = UiStateKt.toastDefault;
                        if (status != 2 || ((baseConf = sudGameInfo.getBaseConf()) != null && baseConf.getFee() == 0)) {
                            String gameMark = sudGameInfo.getGameMark();
                            GameConfigBean.Companion companion = GameConfigBean.Companion;
                            if (Intrinsics.b(gameMark, companion.getGAME_MARK_LUDO())) {
                                string2 = exitRecommendRoomDialog.getString(R.string.ludo);
                            } else if (Intrinsics.b(gameMark, companion.getGAME_MARK_DOMINO())) {
                                string2 = exitRecommendRoomDialog.getString(R.string.sud_domino);
                            }
                            string = exitRecommendRoomDialog.getString(R.string.sud_game_exit_room_tip2, new Object[]{string2});
                        } else {
                            String gameMark2 = sudGameInfo.getGameMark();
                            GameConfigBean.Companion companion2 = GameConfigBean.Companion;
                            if (Intrinsics.b(gameMark2, companion2.getGAME_MARK_LUDO())) {
                                string2 = exitRecommendRoomDialog.getString(R.string.ludo);
                            } else if (Intrinsics.b(gameMark2, companion2.getGAME_MARK_DOMINO())) {
                                string2 = exitRecommendRoomDialog.getString(R.string.sud_domino);
                            }
                            string = exitRecommendRoomDialog.getString(R.string.sud_game_exit_room_tip, new Object[]{string2});
                        }
                        string.getClass();
                        s6a.c(sudGameInfo.getGameMark(), string, (String) null, new ExitRecommendRoomDialog$checkInSudGame$1(sudGameInfo, exitRecommendRoomDialog, null), 28).show(exitRecommendRoomDialog.getChildFragmentManager(), "LudoConfirmCancelViewDialog");
                        return;
                    }
                }
                AvRoomDataManager.get().cleanExitCounts();
                BaseRoomDetailPresenter mvpPresenter = exitRecommendRoomDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    mvpPresenter.h("Room guest exit room.");
                }
            }
        });
        vk3 vk3Var4 = this.i;
        if (vk3Var4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vk3Var4.e.setOnClickListener(new View.OnClickListener() { // from class: bl4
            public final void onClick(View view2) {
                this.a.U6();
            }
        });
        vk3 vk3Var5 = this.i;
        if (vk3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        vk3Var5.g.setOnClickListener(new View.OnClickListener() { // from class: cl4
            public final void onClick(View view2) {
                this.a.U6();
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_change_batch_live_broadcast_rooms_v1630);
            }
        });
        vk3 vk3Var6 = this.i;
        if (vk3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i = 0;
        vk3Var6.d.setCheckListener(new Function1(this) { // from class: dl4
            public final /* synthetic */ ExitRecommendRoomDialog b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i2 = i;
                ExitRecommendRoomDialog exitRecommendRoomDialog = this.b;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                switch (i2) {
                    case 0:
                        if (zBooleanValue) {
                            vk3 vk3Var7 = exitRecommendRoomDialog.i;
                            if (vk3Var7 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            vk3Var7.c.setCheck(zBooleanValue);
                        }
                        return Unit.a;
                    default:
                        if (!zBooleanValue) {
                            vk3 vk3Var8 = exitRecommendRoomDialog.i;
                            if (vk3Var8 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            vk3Var8.d.setCheck(false);
                        }
                        return Unit.a;
                }
            }
        });
        vk3 vk3Var7 = this.i;
        if (vk3Var7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i2 = 1;
        vk3Var7.c.setCheckListener(new Function1(this) { // from class: dl4
            public final /* synthetic */ ExitRecommendRoomDialog b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj) {
                int i3 = i2;
                ExitRecommendRoomDialog exitRecommendRoomDialog = this.b;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                switch (i3) {
                    case 0:
                        if (zBooleanValue) {
                            vk3 vk3Var8 = exitRecommendRoomDialog.i;
                            if (vk3Var8 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            vk3Var8.c.setCheck(zBooleanValue);
                        }
                        return Unit.a;
                    default:
                        if (!zBooleanValue) {
                            vk3 vk3Var9 = exitRecommendRoomDialog.i;
                            if (vk3Var9 == null) {
                                Intrinsics.h("binding");
                                throw null;
                            }
                            vk3Var9.d.setCheck(false);
                        }
                        return Unit.a;
                }
            }
        });
    }
}
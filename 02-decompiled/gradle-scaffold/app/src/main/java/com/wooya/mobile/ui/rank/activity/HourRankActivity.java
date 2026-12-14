package com.wooya.mobile.ui.rank.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.AppGlobalVariableKt;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.gift.GiftInfo;
import com.tongdaxing.xchat_core.gift.IGiftCore;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.rank.HourRankBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.rankinglist.IRankingListView;
import com.wooya.mobile.presenter.rankinglist.RankingListPresenter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import com.wooya.mobile.ui.rank.activity.HourRankActivity;
import defpackage.ee;
import defpackage.gs7;
import defpackage.te;
import defpackage.u26;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(RankingListPresenter.class)
public final class HourRankActivity extends BaseMvpActivity<IRankingListView, RankingListPresenter> implements IRankingListView {
    public static final /* synthetic */ int k = 0;
    public HourRankBean c;
    public HourRankBean d;
    public final ta7 e;
    public final ta7 f;
    public final ta7 g;
    public final ArrayList h = new ArrayList();
    public final u26 i = new u26(this);
    public ee j;

    public HourRankActivity() {
        final int i = 0;
        this.e = a.b(new Function0(this) { // from class: n26
            public final /* synthetic */ HourRankActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                HourRankActivity hourRankActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = HourRankActivity.k;
                        return Long.valueOf(hourRankActivity.getIntent().getLongExtra("roomId", 0L));
                    case 1:
                        int i4 = HourRankActivity.k;
                        return Integer.valueOf(hourRankActivity.getIntent().getIntExtra("roomType", 0));
                    default:
                        int i5 = HourRankActivity.k;
                        return Boolean.valueOf(hourRankActivity.getIntent().getIntExtra("roomType", 0) == 3);
                }
            }
        });
        final int i2 = 1;
        this.f = a.b(new Function0(this) { // from class: n26
            public final /* synthetic */ HourRankActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                HourRankActivity hourRankActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = HourRankActivity.k;
                        return Long.valueOf(hourRankActivity.getIntent().getLongExtra("roomId", 0L));
                    case 1:
                        int i5 = HourRankActivity.k;
                        return Integer.valueOf(hourRankActivity.getIntent().getIntExtra("roomType", 0));
                    default:
                        int i6 = HourRankActivity.k;
                        return Boolean.valueOf(hourRankActivity.getIntent().getIntExtra("roomType", 0) == 3);
                }
            }
        });
        final int i3 = 2;
        this.g = a.b(new Function0(this) { // from class: n26
            public final /* synthetic */ HourRankActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                HourRankActivity hourRankActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = HourRankActivity.k;
                        return Long.valueOf(hourRankActivity.getIntent().getLongExtra("roomId", 0L));
                    case 1:
                        int i6 = HourRankActivity.k;
                        return Integer.valueOf(hourRankActivity.getIntent().getIntExtra("roomType", 0));
                    default:
                        int i7 = HourRankActivity.k;
                        return Boolean.valueOf(hourRankActivity.getIntent().getIntExtra("roomType", 0) == 3);
                }
            }
        });
    }

    public final boolean L0() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    public final void R0(HourRankBean hourRankBean) {
        int i;
        if (hourRankBean == null || hourRankBean.getUid() == 0) {
            ee eeVar = this.j;
            if (eeVar != null) {
                CommonViewExtKt.setGone(eeVar.d);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        ee eeVar2 = this.j;
        if (eeVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(eeVar2.d);
        ee eeVar3 = this.j;
        if (eeVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar3.z.setText((hourRankBean.getRank() > 50 || hourRankBean.getRank() <= 0) ? "50+" : String.valueOf(hourRankBean.getRank()));
        ee eeVar4 = this.j;
        if (eeVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar4.x.setText(hourRankBean.getUserName());
        ee eeVar5 = this.j;
        if (eeVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(eeVar5.y, hourRankBean.getRank() != 1);
        if (hourRankBean.getUid() == fo2.c(IAuthCore.class).getCurrentUid()) {
            int rank = hourRankBean.getRank();
            ee eeVar6 = this.j;
            if (rank == 1) {
                if (eeVar6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(eeVar6.r);
            } else {
                if (eeVar6 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                CommonViewExtKt.setGone(eeVar6.r);
            }
            ee eeVar7 = this.j;
            if (eeVar7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(eeVar7.b);
        } else {
            ee eeVar8 = this.j;
            if (eeVar8 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(eeVar8.r);
            ee eeVar9 = this.j;
            if (eeVar9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.visible(eeVar9.b, eeVar9.D.getCurrentItem() == 0);
        }
        ee eeVar10 = this.j;
        if (eeVar10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar10.y.setText(StringUtils.INSTANCE.transformToKM(hourRankBean.getPrevScoreGap() <= 0 ? 1L : hourRankBean.getPrevScoreGap()));
        ee eeVar11 = this.j;
        if (eeVar11 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = eeVar11.n;
        int rank2 = hourRankBean.getRank();
        CommonViewExtKt.visible(appCompatImageView, 1 <= rank2 && rank2 < 4);
        int rank3 = hourRankBean.getRank();
        if (rank3 != 1) {
            ee eeVar12 = this.j;
            if (rank3 != 2) {
                if (rank3 != 3) {
                    if (eeVar12 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    eeVar12.n.setImageResource(0);
                } else {
                    if (eeVar12 == null) {
                        Intrinsics.h("binding");
                        throw null;
                    }
                    AppGlobalVariableKt.loadResourceByOnlineId(eeVar12.n, R.string.ic_room_rank_item_head3);
                }
            } else {
                if (eeVar12 == null) {
                    Intrinsics.h("binding");
                    throw null;
                }
                AppGlobalVariableKt.loadResourceByOnlineId(eeVar12.n, R.string.ic_room_rank_item_head2);
            }
        } else {
            ee eeVar13 = this.j;
            if (eeVar13 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            AppGlobalVariableKt.loadResourceByOnlineId(eeVar13.n, R.string.ic_room_rank_item_head1);
        }
        ee eeVar14 = this.j;
        if (eeVar14 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecycledImageView recycledImageView = eeVar14.k;
        int gender = hourRankBean.getGender();
        if (1 > gender || gender >= 3) {
            i = 0;
        } else {
            i = hourRankBean.getGender() == 1 ? R.mipmap.ic_ranking_male : R.mipmap.ic_ranking_female;
        }
        recycledImageView.setImageResource(i);
        ee eeVar15 = this.j;
        if (eeVar15 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.visible(eeVar15.k, hourRankBean.getGender() != 0);
        ee eeVar16 = this.j;
        if (eeVar16 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar16.c.setupDynamicView(hourRankBean.getInRoom());
        ee eeVar17 = this.j;
        if (eeVar17 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.g(eeVar17.e, hourRankBean.getUserHead(), false, 0, 6);
        ee eeVar18 = this.j;
        if (eeVar18 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecycledImageView recycledImageView2 = eeVar18.j;
        if (eeVar18 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecycledImageView recycledImageView3 = eeVar18.m;
        if (StringUtils.isNotEmpty(hourRankBean.getLevelPic())) {
            recycledImageView2.setVisibility(0);
            com.tongdaxing.erban.libcommon.glide.a.q(recycledImageView2, hourRankBean.getLevelPic());
        } else {
            CommonViewExtKt.setGone(recycledImageView2);
            recycledImageView2.setImageDrawable((Drawable) null);
        }
        if (StringUtils.isNotEmpty(hourRankBean.getAnchorLevelPic())) {
            recycledImageView3.setVisibility(0);
            com.tongdaxing.erban.libcommon.glide.a.q(recycledImageView3, hourRankBean.getAnchorLevelPic());
        } else {
            CommonViewExtKt.setGone(recycledImageView3);
            recycledImageView3.setImageDrawable((Drawable) null);
        }
        boolean zIsEmpty = TextUtils.isEmpty(hourRankBean.getHeadwearVggUrl());
        ee eeVar19 = this.j;
        if (zIsEmpty) {
            if (eeVar19 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            a9b.a(eeVar19.t, (String) null);
            ee eeVar20 = this.j;
            if (eeVar20 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            RecycledImageView recycledImageView4 = eeVar20.l;
            int rank4 = hourRankBean.getRank();
            if (1 > rank4 || rank4 >= 4) {
                ImgExtKt.loadByListValue(recycledImageView4, hourRankBean.getHeadwearUrl(), true);
                return;
            } else {
                ImgExtKt.loadByListValue(recycledImageView4, hourRankBean.getHeadwearUrl(), false);
                return;
            }
        }
        if (eeVar19 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(eeVar19.l);
        ee eeVar21 = this.j;
        if (eeVar21 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        SVGAImageView sVGAImageView = eeVar21.t;
        int rank5 = hourRankBean.getRank();
        if (1 > rank5 || rank5 >= 4) {
            a9b.a(sVGAImageView, hourRankBean.getHeadwearVggUrl());
        } else {
            a9b.a(sVGAImageView, (String) null);
        }
    }

    public final void X0(HourRankBean hourRankBean, HourRankBean hourRankBean2) {
        this.c = hourRankBean;
        this.d = hourRankBean2;
        if (hourRankBean == null || hourRankBean.getUid() <= 0) {
            ee eeVar = this.j;
            if (eeVar == null) {
                Intrinsics.h("binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.s(eeVar.f, R.mipmap.ic_video_room_rank_top_avatar);
            ee eeVar2 = this.j;
            if (eeVar2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            eeVar2.v.setText(UiStateKt.toastDefault);
        } else {
            ee eeVar3 = this.j;
            if (eeVar3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.g(eeVar3.f, hourRankBean.getUserHead(), false, 0, 6);
            ee eeVar4 = this.j;
            if (eeVar4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            eeVar4.v.setText(hourRankBean.getUserName());
        }
        if (hourRankBean2 == null || hourRankBean2.getUid() <= 0) {
            ee eeVar5 = this.j;
            if (eeVar5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.s(eeVar5.g, R.mipmap.ic_video_room_rank_top_avatar);
            ee eeVar6 = this.j;
            if (eeVar6 != null) {
                eeVar6.w.setText(UiStateKt.toastDefault);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        ee eeVar7 = this.j;
        if (eeVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.g(eeVar7.g, hourRankBean2.getUserHead(), false, 0, 6);
        ee eeVar8 = this.j;
        if (eeVar8 != null) {
            eeVar8.w.setText(hourRankBean2.getUserName());
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ee eeVarInflate = ee.inflate(getLayoutInflater());
        eeVarInflate.getClass();
        this.j = eeVarInflate;
        setContentView(eeVarInflate.a);
        ee eeVar = this.j;
        if (eeVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppGlobalVariableKt.loadResourceByOnlineId(eeVar.i, L0() ? R.string.ic_room_rank_voice_bg : R.string.ic_room_rank_video_bg);
        ee eeVar2 = this.j;
        if (eeVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar2.q.setImageResource(L0() ? R.mipmap.ic_room_rank_voice_title : R.mipmap.ic_room_rank_video_title);
        ee eeVar3 = this.j;
        if (eeVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar3.o.setImageResource(L0() ? R.mipmap.ic_room_rank_voice_tab_bg : R.mipmap.ic_room_rank_video_tab_bg);
        ee eeVar4 = this.j;
        if (eeVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar4.p.setImageResource(L0() ? R.mipmap.ic_room_rank_voice_tab_select : R.mipmap.ic_room_rank_video_tab_select);
        ee eeVar5 = this.j;
        if (eeVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar5.E.changeGradientColor(L0() ? new int[]{-13031076, -14938303} : new int[]{-9757419, -10151149});
        Fragment fragmentE = getSupportFragmentManager().E("f1");
        HourRankTabFragment hourRankTabFragment = fragmentE instanceof HourRankTabFragment ? (HourRankTabFragment) fragmentE : null;
        ta7 ta7Var = this.f;
        ta7 ta7Var2 = this.e;
        if (hourRankTabFragment == null) {
            Bundle bundleG = gs7.g(((Number) ta7Var.getValue()).intValue(), "roomId", "roomType", ((Number) ta7Var2.getValue()).longValue());
            bundleG.putBoolean("isNow", true);
            HourRankTabFragment hourRankTabFragment2 = new HourRankTabFragment();
            hourRankTabFragment2.setArguments(bundleG);
            hourRankTabFragment = hourRankTabFragment2;
        }
        Fragment fragmentE2 = getSupportFragmentManager().E("f2");
        HourRankTabFragment hourRankTabFragment3 = fragmentE2 instanceof HourRankTabFragment ? (HourRankTabFragment) fragmentE2 : null;
        if (hourRankTabFragment3 == null) {
            Bundle bundleG2 = gs7.g(((Number) ta7Var.getValue()).intValue(), "roomId", "roomType", ((Number) ta7Var2.getValue()).longValue());
            bundleG2.putBoolean("isNow", false);
            hourRankTabFragment3 = new HourRankTabFragment();
            hourRankTabFragment3.setArguments(bundleG2);
        }
        ArrayList arrayList = this.h;
        arrayList.add(hourRankTabFragment);
        arrayList.add(hourRankTabFragment3);
        ee eeVar6 = this.j;
        if (eeVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar6.D.setOffscreenPageLimit(arrayList.size());
        ee eeVar7 = this.j;
        if (eeVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar7.D.setAdapter(new te((AppCompatActivity) this, 20));
        ee eeVar8 = this.j;
        if (eeVar8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar8.D.registerOnPageChangeCallback(this.i);
        ee eeVar9 = this.j;
        if (eeVar9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar9.A.setOnClickListener(new View.OnClickListener() { // from class: o26
            public final void onClick(View view) {
                ee eeVar10 = this.a.j;
                if (eeVar10 != null) {
                    eeVar10.D.setCurrentItem(0);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        ee eeVar10 = this.j;
        if (eeVar10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar10.B.setOnClickListener(new View.OnClickListener() { // from class: p26
            public final void onClick(View view) {
                ee eeVar11 = this.a.j;
                if (eeVar11 != null) {
                    eeVar11.D.setCurrentItem(1);
                } else {
                    Intrinsics.h("binding");
                    throw null;
                }
            }
        });
        ee eeVar11 = this.j;
        if (eeVar11 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar11.u.setText(L0() ? R.string.voice_anchor : R.string.video_anchor);
        ee eeVar12 = this.j;
        if (eeVar12 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar12.f.setOnClickListener(new View.OnClickListener() { // from class: q26
            public final void onClick(View view) {
                HourRankActivity hourRankActivity = this.a;
                HourRankBean hourRankBean = hourRankActivity.c;
                if (hourRankBean != null) {
                    if (hourRankBean.getUid() <= 0) {
                        hourRankBean = null;
                    }
                    if (hourRankBean != null) {
                        if (hourRankBean.getInRoom()) {
                            mxa.o(hourRankActivity, hourRankBean.getUid(), hourRankBean.getRoomType(), hourRankBean.getUserHead(), 0, 112);
                            return;
                        }
                        long uid = hourRankBean.getUid();
                        Intent intent = new Intent(hourRankActivity, UserInfoActivity.class);
                        intent.putExtra("USER_ID", uid);
                        hourRankActivity.startActivity(intent);
                    }
                }
            }
        });
        ee eeVar13 = this.j;
        if (eeVar13 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar13.g.setOnClickListener(new View.OnClickListener() { // from class: r26
            public final void onClick(View view) {
                HourRankActivity hourRankActivity = this.a;
                HourRankBean hourRankBean = hourRankActivity.d;
                if (hourRankBean != null) {
                    if (hourRankBean.getUid() <= 0) {
                        hourRankBean = null;
                    }
                    if (hourRankBean != null) {
                        if (hourRankBean.getInRoom()) {
                            mxa.o(hourRankActivity, hourRankBean.getUid(), hourRankBean.getRoomType(), hourRankBean.getUserHead(), 0, 112);
                            return;
                        }
                        long uid = hourRankBean.getUid();
                        Intent intent = new Intent(hourRankActivity, UserInfoActivity.class);
                        intent.putExtra("USER_ID", uid);
                        hourRankActivity.startActivity(intent);
                    }
                }
            }
        });
        ee eeVar14 = this.j;
        if (eeVar14 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar14.d.setBackgroundColor(L0() ? -13952895 : -12121331);
        ee eeVar15 = this.j;
        if (eeVar15 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar15.b.setOnClickListener(new View.OnClickListener() { // from class: s26
            public final void onClick(View view) {
                GiftInfo giftInfo;
                int i = HourRankActivity.k;
                List giftInfosByType2And4 = fo2.c(IGiftCore.class).getGiftInfosByType2And4();
                RoomEvent event = new RoomEvent(-2L).setGiftId((giftInfosByType2And4 == null || (giftInfo = (GiftInfo) CollectionsKt.N(0, giftInfosByType2And4)) == null) ? -1 : giftInfo.getGiftId()).setCode(1).setEvent(123);
                event.getClass();
                AppFlowBus.postRoomEvent(event);
                HourRankActivity hourRankActivity = this.a;
                if (hourRankActivity.L0()) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Video_Hourly_Ranking_Click_to_help_the_anchor_v1630);
                } else {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Voice_Hourly_Ranking_Click_to_help_the_anchor_v1630);
                }
                hourRankActivity.finish();
            }
        });
        ee eeVar16 = this.j;
        if (eeVar16 != null) {
            eeVar16.h.setOnClickListener(new View.OnClickListener() { // from class: t26
                public final void onClick(View view) {
                    int i = HourRankActivity.k;
                    this.a.finish();
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    public final void onDestroy() {
        ee eeVar = this.j;
        if (eeVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        eeVar.D.unregisterOnPageChangeCallback(this.i);
        super.onDestroy();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
package com.wooya.mobile.room.roomlevel.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.a0;
import androidx.viewpager2.widget.ViewPager2;
import com.tongdaxing.xchat_core.AppGlobalVariableKt;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.home.TabInfo;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.room.roomlevel.activity.RoomContributionActivity;
import com.wooya.mobile.room.roomlevel.dialog.RoomContributionHelpDialog;
import com.wooya.mobile.room.roomlevel.fragment.RoomContributionFragment;
import defpackage.bwa;
import defpackage.kea;
import defpackage.lea;
import defpackage.te;
import defpackage.u8;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.h0;

@ev2(BaseMvpPresenter.class)
public final class RoomContributionActivity extends BaseMvpActivity<h66, BaseMvpPresenter<h66>> implements h66, kea {
    public static final /* synthetic */ int g = 0;
    public u8 c;
    public final ta7 d;
    public final ta7 e;
    public boolean f;

    public RoomContributionActivity() {
        final int i = 0;
        Function0 function0 = new Function0(this) { // from class: xva
            public final /* synthetic */ RoomContributionActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                RoomContributionActivity roomContributionActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = RoomContributionActivity.g;
                        ArrayList arrayList = new ArrayList(3);
                        arrayList.add(new TabInfo(1, roomContributionActivity.getString(R.string.room_contribution_send_tab)));
                        arrayList.add(new TabInfo(2, roomContributionActivity.getString(R.string.room_contribution_get_tab)));
                        arrayList.add(new TabInfo(3, roomContributionActivity.getString(R.string.room_contribution_exp_tab)));
                        return arrayList;
                    default:
                        int i4 = RoomContributionActivity.g;
                        Intent intent = roomContributionActivity.getIntent();
                        RoomContributionFragment roomContributionFragmentN = od6.N(1, intent != null ? intent.getLongExtra("roomId", 0L) : 0L);
                        Intent intent2 = roomContributionActivity.getIntent();
                        RoomContributionFragment roomContributionFragmentN2 = od6.N(2, intent2 != null ? intent2.getLongExtra("roomId", 0L) : 0L);
                        Intent intent3 = roomContributionActivity.getIntent();
                        return y42.d(new RoomContributionFragment[]{roomContributionFragmentN, roomContributionFragmentN2, od6.N(3, intent3 != null ? intent3.getLongExtra("roomId", 0L) : 0L)});
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.d = a.a(lazyThreadSafetyMode, function0);
        final int i2 = 1;
        this.e = a.a(lazyThreadSafetyMode, new Function0(this) { // from class: xva
            public final /* synthetic */ RoomContributionActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                RoomContributionActivity roomContributionActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = RoomContributionActivity.g;
                        ArrayList arrayList = new ArrayList(3);
                        arrayList.add(new TabInfo(1, roomContributionActivity.getString(R.string.room_contribution_send_tab)));
                        arrayList.add(new TabInfo(2, roomContributionActivity.getString(R.string.room_contribution_get_tab)));
                        arrayList.add(new TabInfo(3, roomContributionActivity.getString(R.string.room_contribution_exp_tab)));
                        return arrayList;
                    default:
                        int i5 = RoomContributionActivity.g;
                        Intent intent = roomContributionActivity.getIntent();
                        RoomContributionFragment roomContributionFragmentN = od6.N(1, intent != null ? intent.getLongExtra("roomId", 0L) : 0L);
                        Intent intent2 = roomContributionActivity.getIntent();
                        RoomContributionFragment roomContributionFragmentN2 = od6.N(2, intent2 != null ? intent2.getLongExtra("roomId", 0L) : 0L);
                        Intent intent3 = roomContributionActivity.getIntent();
                        return y42.d(new RoomContributionFragment[]{roomContributionFragmentN, roomContributionFragmentN2, od6.N(3, intent3 != null ? intent3.getLongExtra("roomId", 0L) : 0L)});
                }
            }
        });
        this.f = true;
    }

    @Override // defpackage.kea
    public final void c(int i) {
        if (i == 0) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_the_room_contributor_list_gift_list_1510);
        } else if (i == 1) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_the_room_contributor_list_reward_list_1510);
        } else if (i == 2) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_the_room_contributor_list_experience_value_list_1510);
        }
        u8 u8Var = this.c;
        if (u8Var != null) {
            u8Var.f.setCurrentItem(i);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        u8 u8VarInflate = u8.inflate(getLayoutInflater());
        u8VarInflate.getClass();
        this.c = u8VarInflate;
        setContentView(u8VarInflate.getRoot());
        u8 u8Var = this.c;
        if (u8Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppGlobalVariableKt.loadResourceByOnlineId(u8Var.c, R.string.ic_room_contribution_rank_bg);
        u8 u8Var2 = this.c;
        if (u8Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        u8Var2.b.setOnClickListener(new View.OnClickListener() { // from class: yva
            public final void onClick(View view) {
                int i = RoomContributionActivity.g;
                this.a.finish();
            }
        });
        ta7 ta7Var = this.d;
        lea leaVar = new lea((List) ta7Var.getValue());
        leaVar.p = this;
        leaVar.d = R.color.white_alpha_50;
        leaVar.o = Typeface.DEFAULT_BOLD;
        leaVar.g = R.color.white;
        leaVar.e = new int[]{-10399692, -10399692, -10399692};
        leaVar.c = 22.0f;
        leaVar.l = 1.0f;
        leaVar.k = 32.0f;
        leaVar.n = 14;
        r82 r82Var = new r82(this);
        r82Var.setAdapter(leaVar);
        u8 u8Var3 = this.c;
        if (u8Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        u8Var3.e.setNavigator(r82Var);
        u8 u8Var4 = this.c;
        if (u8Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ViewPager2 viewPager2 = u8Var4.f;
        viewPager2.registerOnPageChangeCallback(new bwa(this));
        viewPager2.setAdapter(new te((AppCompatActivity) this, 27));
        viewPager2.setOffscreenPageLimit(((List) ta7Var.getValue()).size());
        int i = 0;
        int intExtra = getIntent().getIntExtra("type", 0);
        if (intExtra != 1) {
            if (intExtra == 2) {
                i = 1;
            } else if (intExtra == 3) {
                i = 2;
            }
        }
        viewPager2.setCurrentItem(i);
        u8 u8Var5 = this.c;
        if (u8Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        u8Var5.a.setOnClickListener(new View.OnClickListener() { // from class: zva
            public final void onClick(View view) {
                Object value;
                RoomContributionActivity roomContributionActivity = this.a;
                boolean z = roomContributionActivity.f;
                roomContributionActivity.f = !z;
                if (z) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_view_last_months_data_1510);
                }
                boolean z2 = roomContributionActivity.f;
                u8 u8Var6 = roomContributionActivity.c;
                if (z2) {
                    if (u8Var6 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    u8Var6.a.setText(roomContributionActivity.getString(R.string.room_contribution_last_rank));
                } else {
                    if (u8Var6 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    u8Var6.a.setText(roomContributionActivity.getString(R.string.room_contribution_this_rank));
                }
                ArrayList<RoomContributionFragment> arrayList = (ArrayList) roomContributionActivity.e.getValue();
                ArrayList arrayList2 = new ArrayList(z42.o(arrayList, 10));
                for (RoomContributionFragment roomContributionFragment : arrayList) {
                    boolean z3 = roomContributionActivity.f;
                    if (roomContributionFragment.isAdded()) {
                        boolean z4 = roomContributionFragment.b;
                        com.wooya.mobile.room.roomlevel.viewmodel.a aVar = roomContributionFragment.a;
                        if (z4) {
                            if (aVar != null) {
                                aVar.a(z3);
                            }
                        } else if (aVar != null) {
                            h0 h0Var = aVar.d;
                            do {
                                value = h0Var.getValue();
                            } while (!h0Var.j(value, fwa.a((fwa) value, null, false, z3, 3)));
                        }
                    }
                    arrayList2.add(Unit.a);
                }
            }
        });
        u8 u8Var6 = this.c;
        if (u8Var6 != null) {
            u8Var6.d.setOnClickListener(new View.OnClickListener() { // from class: awa
                public final void onClick(View view) {
                    int i2 = RoomContributionActivity.g;
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_the_list_of_room_contributors_rules_1510);
                    RoomContributionHelpDialog roomContributionHelpDialog = new RoomContributionHelpDialog();
                    a0 supportFragmentManager = this.a.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    roomContributionHelpDialog.show(supportFragmentManager, "RoomContributionHelpDialog");
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
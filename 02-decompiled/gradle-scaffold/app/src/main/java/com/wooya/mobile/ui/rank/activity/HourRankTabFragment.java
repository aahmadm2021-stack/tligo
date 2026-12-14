package com.wooya.mobile.ui.rank.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a0;
import androidx.viewpager2.widget.ViewPager2;
import com.juxiao.androidx.widget.DrawableTextView;
import com.wooya.mobile.room.dialog.RoomHourRankRuleDialog;
import com.wooya.mobile.ui.rank.activity.HourRankTabFragment;
import defpackage.gs7;
import defpackage.lp5;
import defpackage.sc5;
import defpackage.te;
import defpackage.z26;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.a;

public final class HourRankTabFragment extends Fragment {
    public sc5 b;
    public z26 d;
    public final ArrayList a = new ArrayList();
    public final ta7 c = a.b(new lp5(this, 15));

    public final sc5 R6() {
        sc5 sc5Var = this.b;
        if (sc5Var != null) {
            return sc5Var;
        }
        l10.n("Required value was null.");
        return null;
    }

    public final int S6() {
        return ((Number) this.c.getValue()).intValue();
    }

    public final void T6(int i) {
        int i2;
        R6().d.setTextColor(i == 0 ? -4762 : -2130706433);
        R6().e.setTextColor(i == 1 ? -4762 : -2130706433);
        DrawableTextView drawableTextView = R6().d;
        int i3 = 16777215;
        if (i == 0) {
            i2 = S6() == 3 ? -9226246 : -12121331;
        } else {
            i2 = 16777215;
        }
        drawableTextView.changeSolidColor(i2);
        DrawableTextView drawableTextView2 = R6().e;
        if (i == 1) {
            i3 = S6() == 3 ? -9226246 : -12121331;
        }
        drawableTextView2.changeSolidColor(i3);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.b = sc5.bind(layoutInflater.inflate(R.layout.fragment_hour_rank_tab, viewGroup, false));
        return R6().a;
    }

    public final void onDestroyView() {
        sc5 sc5Var;
        z26 z26Var = this.d;
        if (z26Var != null && (sc5Var = this.b) != null) {
            sc5Var.f.unregisterOnPageChangeCallback(z26Var);
        }
        this.d = null;
        this.b = null;
        super.onDestroyView();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        HourRankFragment hourRankFragmentE = getChildFragmentManager().E("f1");
        HourRankFragment hourRankFragment = hourRankFragmentE instanceof HourRankFragment ? hourRankFragmentE : null;
        if (hourRankFragment == null) {
            Bundle arguments = getArguments();
            long j = arguments != null ? arguments.getLong("roomId") : 0L;
            Bundle arguments2 = getArguments();
            int i = arguments2 != null ? arguments2.getInt("roomType") : 0;
            Bundle arguments3 = getArguments();
            boolean z = arguments3 != null ? arguments3.getBoolean("isNow") : false;
            Bundle bundleG = gs7.g(i, "roomId", "roomType", j);
            bundleG.putBoolean("isUser", false);
            bundleG.putBoolean("isNow", z);
            HourRankFragment hourRankFragment2 = new HourRankFragment();
            hourRankFragment2.setArguments(bundleG);
            hourRankFragment = hourRankFragment2;
        }
        Fragment fragmentE = getChildFragmentManager().E("f2");
        HourRankFragment hourRankFragment3 = fragmentE instanceof HourRankFragment ? (HourRankFragment) fragmentE : null;
        if (hourRankFragment3 == null) {
            Bundle arguments4 = getArguments();
            long j2 = arguments4 != null ? arguments4.getLong("roomId") : 0L;
            Bundle arguments5 = getArguments();
            int i2 = arguments5 != null ? arguments5.getInt("roomType") : 0;
            Bundle arguments6 = getArguments();
            boolean z2 = arguments6 != null ? arguments6.getBoolean("isNow") : false;
            Bundle bundleG2 = gs7.g(i2, "roomId", "roomType", j2);
            bundleG2.putBoolean("isUser", true);
            bundleG2.putBoolean("isNow", z2);
            HourRankFragment hourRankFragment4 = new HourRankFragment();
            hourRankFragment4.setArguments(bundleG2);
            hourRankFragment3 = hourRankFragment4;
        }
        ArrayList arrayList = this.a;
        arrayList.add(hourRankFragment);
        arrayList.add(hourRankFragment3);
        R6().f.setOffscreenPageLimit(arrayList.size());
        R6().f.setAdapter(new te(this, 21));
        this.d = new z26(this);
        ViewPager2 viewPager2 = R6().f;
        z26 z26Var = this.d;
        z26Var.getClass();
        viewPager2.registerOnPageChangeCallback(z26Var);
        R6().d.setOnClickListener(new View.OnClickListener() { // from class: w26
            public final void onClick(View view2) {
                HourRankTabFragment hourRankTabFragment = this.a;
                hourRankTabFragment.R6().f.setCurrentItem(0);
                hourRankTabFragment.T6(0);
            }
        });
        R6().e.setOnClickListener(new View.OnClickListener() { // from class: x26
            public final void onClick(View view2) {
                HourRankTabFragment hourRankTabFragment = this.a;
                hourRankTabFragment.R6().f.setCurrentItem(1);
                hourRankTabFragment.T6(1);
            }
        });
        R6().d.setText(S6() == 3 ? R.string.voice_rank : R.string.video_rank);
        R6().c.changeGradientColor(S6() == 3 ? new int[]{-16448724, -13090659} : new int[]{-12055533, -8312552});
        R6().d.changeSolidColor(S6() == 3 ? -9226246 : -12121331);
        R6().b.setOnClickListener(new View.OnClickListener() { // from class: y26
            public final void onClick(View view2) {
                HourRankTabFragment hourRankTabFragment = this.a;
                Bundle arguments7 = hourRankTabFragment.getArguments();
                boolean z3 = (arguments7 != null ? arguments7.getInt("roomType") : 0) == 3;
                RoomHourRankRuleDialog roomHourRankRuleDialog = new RoomHourRankRuleDialog();
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("isVoice", z3);
                roomHourRankRuleDialog.setArguments(bundle2);
                a0 childFragmentManager = hourRankTabFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                roomHourRankRuleDialog.show(childFragmentManager, "RoomHourRankRuleDialog");
            }
        });
    }
}
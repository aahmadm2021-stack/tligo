package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailBean;
import com.tongdaxing.xchat_core.dynamic.DynamicListResponseBean;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.ui.dynamic.fragment.DynamicVideoLoopFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import defpackage.a82;
import defpackage.fq3;
import defpackage.is2;
import defpackage.j56;
import defpackage.k56;
import defpackage.kr0;
import defpackage.mc5;
import defpackage.qc0;
import defpackage.sq2;
import defpackage.ya4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 * Other-User / Visitor Signals: targetUid
 */
public class DynamicVideoLoopFragment extends BaseMvpFragment<j56, DynamicPresenter> implements j56, k56 {
    public am4 a;
    public mc5 b;
    public ya4 c;
    public final ta7 d;
    public final ta7 e;
    public final ta7 f;
    public final ta7 g;
    public final ta7 h;
    public final ta7 i;
    public final ta7 j;
    public final ta7 k;
    public final ta7 l;
    public final ta7 m;
    public boolean n;
    public boolean o;
    public long p;
    public boolean q;
    public boolean r;
    public boolean t;
    public a7c u;
    public int x;
    public long s = System.currentTimeMillis();
    public boolean v = true;
    public boolean w = true;
    public final g y = new g(this);

    public DynamicVideoLoopFragment() {
        final int i = 2;
        this.d = kotlin.a.b(new Function0(this) { // from class: xa4
            public final /* synthetic */ DynamicVideoLoopFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                DynamicVideoLoopFragment dynamicVideoLoopFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("videoLoop", true) : true);
                    case 1:
                        Bundle arguments2 = dynamicVideoLoopFragment.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getParcelable("clubBean");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = dynamicVideoLoopFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelableArrayList("initDatas");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("isPrefecture", false) : false);
                    case 4:
                        Bundle arguments5 = dynamicVideoLoopFragment.getArguments();
                        if (arguments5 != null) {
                            return Long.valueOf(arguments5.getLong("showId", 0L));
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("enterType", 0) : 0);
                    case 6:
                        Bundle arguments7 = dynamicVideoLoopFragment.getArguments();
                        if (arguments7 != null) {
                            return arguments7.getString("country");
                        }
                        return null;
                    case 7:
                        Bundle arguments8 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments8 != null ? arguments8.getInt("sortType") : 0);
                    case 8:
                        Bundle arguments9 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments9 != null ? arguments9.getLong("targetUid") : 0L);
                    default:
                        Bundle arguments10 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments10 != null ? arguments10.getLong("topicId") : 0L);
                }
            }
        });
        final int i2 = 3;
        this.e = kotlin.a.b(new Function0(this) { // from class: xa4
            public final /* synthetic */ DynamicVideoLoopFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                DynamicVideoLoopFragment dynamicVideoLoopFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("videoLoop", true) : true);
                    case 1:
                        Bundle arguments2 = dynamicVideoLoopFragment.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getParcelable("clubBean");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = dynamicVideoLoopFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelableArrayList("initDatas");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("isPrefecture", false) : false);
                    case 4:
                        Bundle arguments5 = dynamicVideoLoopFragment.getArguments();
                        if (arguments5 != null) {
                            return Long.valueOf(arguments5.getLong("showId", 0L));
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("enterType", 0) : 0);
                    case 6:
                        Bundle arguments7 = dynamicVideoLoopFragment.getArguments();
                        if (arguments7 != null) {
                            return arguments7.getString("country");
                        }
                        return null;
                    case 7:
                        Bundle arguments8 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments8 != null ? arguments8.getInt("sortType") : 0);
                    case 8:
                        Bundle arguments9 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments9 != null ? arguments9.getLong("targetUid") : 0L);
                    default:
                        Bundle arguments10 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments10 != null ? arguments10.getLong("topicId") : 0L);
                }
            }
        });
        final int i3 = 4;
        this.f = kotlin.a.b(new Function0(this) { // from class: xa4
            public final /* synthetic */ DynamicVideoLoopFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i4 = i3;
                DynamicVideoLoopFragment dynamicVideoLoopFragment = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("videoLoop", true) : true);
                    case 1:
                        Bundle arguments2 = dynamicVideoLoopFragment.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getParcelable("clubBean");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = dynamicVideoLoopFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelableArrayList("initDatas");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("isPrefecture", false) : false);
                    case 4:
                        Bundle arguments5 = dynamicVideoLoopFragment.getArguments();
                        if (arguments5 != null) {
                            return Long.valueOf(arguments5.getLong("showId", 0L));
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("enterType", 0) : 0);
                    case 6:
                        Bundle arguments7 = dynamicVideoLoopFragment.getArguments();
                        if (arguments7 != null) {
                            return arguments7.getString("country");
                        }
                        return null;
                    case 7:
                        Bundle arguments8 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments8 != null ? arguments8.getInt("sortType") : 0);
                    case 8:
                        Bundle arguments9 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments9 != null ? arguments9.getLong("targetUid") : 0L);
                    default:
                        Bundle arguments10 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments10 != null ? arguments10.getLong("topicId") : 0L);
                }
            }
        });
        final int i4 = 5;
        this.g = kotlin.a.b(new Function0(this) { // from class: xa4
            public final /* synthetic */ DynamicVideoLoopFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i5 = i4;
                DynamicVideoLoopFragment dynamicVideoLoopFragment = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("videoLoop", true) : true);
                    case 1:
                        Bundle arguments2 = dynamicVideoLoopFragment.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getParcelable("clubBean");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = dynamicVideoLoopFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelableArrayList("initDatas");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("isPrefecture", false) : false);
                    case 4:
                        Bundle arguments5 = dynamicVideoLoopFragment.getArguments();
                        if (arguments5 != null) {
                            return Long.valueOf(arguments5.getLong("showId", 0L));
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("enterType", 0) : 0);
                    case 6:
                        Bundle arguments7 = dynamicVideoLoopFragment.getArguments();
                        if (arguments7 != null) {
                            return arguments7.getString("country");
                        }
                        return null;
                    case 7:
                        Bundle arguments8 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments8 != null ? arguments8.getInt("sortType") : 0);
                    case 8:
                        Bundle arguments9 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments9 != null ? arguments9.getLong("targetUid") : 0L);
                    default:
                        Bundle arguments10 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments10 != null ? arguments10.getLong("topicId") : 0L);
                }
            }
        });
        final int i5 = 6;
        this.h = kotlin.a.b(new Function0(this) { // from class: xa4
            public final /* synthetic */ DynamicVideoLoopFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i6 = i5;
                DynamicVideoLoopFragment dynamicVideoLoopFragment = this.b;
                switch (i6) {
                    case 0:
                        Bundle arguments = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("videoLoop", true) : true);
                    case 1:
                        Bundle arguments2 = dynamicVideoLoopFragment.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getParcelable("clubBean");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = dynamicVideoLoopFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelableArrayList("initDatas");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("isPrefecture", false) : false);
                    case 4:
                        Bundle arguments5 = dynamicVideoLoopFragment.getArguments();
                        if (arguments5 != null) {
                            return Long.valueOf(arguments5.getLong("showId", 0L));
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("enterType", 0) : 0);
                    case 6:
                        Bundle arguments7 = dynamicVideoLoopFragment.getArguments();
                        if (arguments7 != null) {
                            return arguments7.getString("country");
                        }
                        return null;
                    case 7:
                        Bundle arguments8 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments8 != null ? arguments8.getInt("sortType") : 0);
                    case 8:
                        Bundle arguments9 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments9 != null ? arguments9.getLong("targetUid") : 0L);
                    default:
                        Bundle arguments10 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments10 != null ? arguments10.getLong("topicId") : 0L);
                }
            }
        });
        final int i6 = 7;
        this.i = kotlin.a.b(new Function0(this) { // from class: xa4
            public final /* synthetic */ DynamicVideoLoopFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i7 = i6;
                DynamicVideoLoopFragment dynamicVideoLoopFragment = this.b;
                switch (i7) {
                    case 0:
                        Bundle arguments = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("videoLoop", true) : true);
                    case 1:
                        Bundle arguments2 = dynamicVideoLoopFragment.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getParcelable("clubBean");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = dynamicVideoLoopFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelableArrayList("initDatas");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("isPrefecture", false) : false);
                    case 4:
                        Bundle arguments5 = dynamicVideoLoopFragment.getArguments();
                        if (arguments5 != null) {
                            return Long.valueOf(arguments5.getLong("showId", 0L));
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("enterType", 0) : 0);
                    case 6:
                        Bundle arguments7 = dynamicVideoLoopFragment.getArguments();
                        if (arguments7 != null) {
                            return arguments7.getString("country");
                        }
                        return null;
                    case 7:
                        Bundle arguments8 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments8 != null ? arguments8.getInt("sortType") : 0);
                    case 8:
                        Bundle arguments9 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments9 != null ? arguments9.getLong("targetUid") : 0L);
                    default:
                        Bundle arguments10 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments10 != null ? arguments10.getLong("topicId") : 0L);
                }
            }
        });
        final int i7 = 8;
        this.j = kotlin.a.b(new Function0(this) { // from class: xa4
            public final /* synthetic */ DynamicVideoLoopFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i8 = i7;
                DynamicVideoLoopFragment dynamicVideoLoopFragment = this.b;
                switch (i8) {
                    case 0:
                        Bundle arguments = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("videoLoop", true) : true);
                    case 1:
                        Bundle arguments2 = dynamicVideoLoopFragment.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getParcelable("clubBean");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = dynamicVideoLoopFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelableArrayList("initDatas");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("isPrefecture", false) : false);
                    case 4:
                        Bundle arguments5 = dynamicVideoLoopFragment.getArguments();
                        if (arguments5 != null) {
                            return Long.valueOf(arguments5.getLong("showId", 0L));
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("enterType", 0) : 0);
                    case 6:
                        Bundle arguments7 = dynamicVideoLoopFragment.getArguments();
                        if (arguments7 != null) {
                            return arguments7.getString("country");
                        }
                        return null;
                    case 7:
                        Bundle arguments8 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments8 != null ? arguments8.getInt("sortType") : 0);
                    case 8:
                        Bundle arguments9 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments9 != null ? arguments9.getLong("targetUid") : 0L);
                    default:
                        Bundle arguments10 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments10 != null ? arguments10.getLong("topicId") : 0L);
                }
            }
        });
        final int i8 = 9;
        this.k = kotlin.a.b(new Function0(this) { // from class: xa4
            public final /* synthetic */ DynamicVideoLoopFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i9 = i8;
                DynamicVideoLoopFragment dynamicVideoLoopFragment = this.b;
                switch (i9) {
                    case 0:
                        Bundle arguments = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("videoLoop", true) : true);
                    case 1:
                        Bundle arguments2 = dynamicVideoLoopFragment.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getParcelable("clubBean");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = dynamicVideoLoopFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelableArrayList("initDatas");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("isPrefecture", false) : false);
                    case 4:
                        Bundle arguments5 = dynamicVideoLoopFragment.getArguments();
                        if (arguments5 != null) {
                            return Long.valueOf(arguments5.getLong("showId", 0L));
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("enterType", 0) : 0);
                    case 6:
                        Bundle arguments7 = dynamicVideoLoopFragment.getArguments();
                        if (arguments7 != null) {
                            return arguments7.getString("country");
                        }
                        return null;
                    case 7:
                        Bundle arguments8 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments8 != null ? arguments8.getInt("sortType") : 0);
                    case 8:
                        Bundle arguments9 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments9 != null ? arguments9.getLong("targetUid") : 0L);
                    default:
                        Bundle arguments10 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments10 != null ? arguments10.getLong("topicId") : 0L);
                }
            }
        });
        final int i9 = 0;
        this.l = kotlin.a.b(new Function0(this) { // from class: xa4
            public final /* synthetic */ DynamicVideoLoopFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i10 = i9;
                DynamicVideoLoopFragment dynamicVideoLoopFragment = this.b;
                switch (i10) {
                    case 0:
                        Bundle arguments = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("videoLoop", true) : true);
                    case 1:
                        Bundle arguments2 = dynamicVideoLoopFragment.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getParcelable("clubBean");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = dynamicVideoLoopFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelableArrayList("initDatas");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("isPrefecture", false) : false);
                    case 4:
                        Bundle arguments5 = dynamicVideoLoopFragment.getArguments();
                        if (arguments5 != null) {
                            return Long.valueOf(arguments5.getLong("showId", 0L));
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("enterType", 0) : 0);
                    case 6:
                        Bundle arguments7 = dynamicVideoLoopFragment.getArguments();
                        if (arguments7 != null) {
                            return arguments7.getString("country");
                        }
                        return null;
                    case 7:
                        Bundle arguments8 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments8 != null ? arguments8.getInt("sortType") : 0);
                    case 8:
                        Bundle arguments9 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments9 != null ? arguments9.getLong("targetUid") : 0L);
                    default:
                        Bundle arguments10 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments10 != null ? arguments10.getLong("topicId") : 0L);
                }
            }
        });
        final int i10 = 1;
        this.m = kotlin.a.b(new Function0(this) { // from class: xa4
            public final /* synthetic */ DynamicVideoLoopFragment b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i11 = i10;
                DynamicVideoLoopFragment dynamicVideoLoopFragment = this.b;
                switch (i11) {
                    case 0:
                        Bundle arguments = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments != null ? arguments.getBoolean("videoLoop", true) : true);
                    case 1:
                        Bundle arguments2 = dynamicVideoLoopFragment.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getParcelable("clubBean");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = dynamicVideoLoopFragment.getArguments();
                        if (arguments3 != null) {
                            return arguments3.getParcelableArrayList("initDatas");
                        }
                        return null;
                    case 3:
                        Bundle arguments4 = dynamicVideoLoopFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("isPrefecture", false) : false);
                    case 4:
                        Bundle arguments5 = dynamicVideoLoopFragment.getArguments();
                        if (arguments5 != null) {
                            return Long.valueOf(arguments5.getLong("showId", 0L));
                        }
                        return null;
                    case 5:
                        Bundle arguments6 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments6 != null ? arguments6.getInt("enterType", 0) : 0);
                    case 6:
                        Bundle arguments7 = dynamicVideoLoopFragment.getArguments();
                        if (arguments7 != null) {
                            return arguments7.getString("country");
                        }
                        return null;
                    case 7:
                        Bundle arguments8 = dynamicVideoLoopFragment.getArguments();
                        return Integer.valueOf(arguments8 != null ? arguments8.getInt("sortType") : 0);
                    case 8:
                        Bundle arguments9 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments9 != null ? arguments9.getLong("targetUid") : 0L);
                    default:
                        Bundle arguments10 = dynamicVideoLoopFragment.getArguments();
                        return Long.valueOf(arguments10 != null ? arguments10.getLong("topicId") : 0L);
                }
            }
        });
    }

    public final int S6() {
        return ((Number) this.g.getValue()).intValue();
    }

    @Override // defpackage.k56
    public final ExoPlayer T() {
        am4 am4Var = this.a;
        if (am4Var != null) {
            return am4Var;
        }
        LinkedHashMap linkedHashMap = com.wooya.mobile.ui.dynamic.utils.a.a;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        am4 am4VarA = com.wooya.mobile.ui.dynamic.utils.a.a(contextRequireContext);
        this.a = am4VarA;
        return am4VarA;
    }

    public final List T6() {
        ya4 ya4Var = this.c;
        List list = ya4Var != null ? ya4Var.l : null;
        return list == null ? EmptyList.INSTANCE : list;
    }

    public final boolean U6() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final boolean V6() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    public final void W6() {
        if (this.n || this.o) {
            return;
        }
        this.n = true;
        if (V6()) {
            X6(null);
        } else if (this.v && this.t && this.w) {
            X6(null);
        } else {
            Y6();
        }
        int iS6 = S6();
        if (iS6 == 1) {
            if (this.v && this.t && this.w && this.p == 0) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_All_moved_Video_1690);
                return;
            } else {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_All_Video_down_1690);
                return;
            }
        }
        if (iS6 == 2) {
            if (this.v && this.t && this.w && this.p == 0) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_Follow_moved_Video_1690);
                return;
            } else {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_Follow_Video_down_1690);
                return;
            }
        }
        if (iS6 == 8) {
            if (this.v && this.t && this.w && this.p == 0) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_Daily_list_moved_Video_1690);
                return;
            } else {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_Daily_list_video_down_1690);
                return;
            }
        }
        if (iS6 != 9) {
            if (V6()) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Scroll_down_video_area_1690);
                return;
            } else {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_All_Video_down_1690);
                return;
            }
        }
        if (this.v && this.t && this.w && this.p == 0) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_Weekly_list_moved_Video_1690);
        } else {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Dynamic_Weekly_list_video_down_1690);
        }
    }

    public final void X6(final DynamicDetailBean dynamicDetailBean) {
        final DynamicPresenter mvpPresenter = getMvpPresenter();
        long j = this.p;
        long j2 = this.s;
        g74 g74Var = mvpPresenter.a;
        HttpRequestCallBack<DynamicListResponseBean> httpRequestCallBack = new HttpRequestCallBack<DynamicListResponseBean>() { // from class: com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter$getPrefectureDynamicVideoList$1
            public final void onFailure(int i, String str) {
                j56 j56Var = (j56) mvpPresenter.getMvpView();
                if (j56Var != null) {
                    j56Var.d2(null, null);
                }
            }

            public final void onSuccess(String str, Object obj) {
                DynamicListResponseBean dynamicListResponseBean = (DynamicListResponseBean) obj;
                j56 j56Var = (j56) mvpPresenter.getMvpView();
                if (j56Var != null) {
                    j56Var.d2(dynamicListResponseBean, dynamicDetailBean);
                }
            }
        };
        g74Var.getClass();
        Map defaultParams = g74Var.getDefaultParams();
        defaultParams.put("lastId", String.valueOf(j));
        tbc.l(1, "pageSize", "10", "type", defaultParams);
        defaultParams.put("pageNo", String.valueOf(0));
        if (!TextUtils.isEmpty((CharSequence) null)) {
            defaultParams.put("country", (Object) null);
        }
        defaultParams.put("videoType", "true");
        defaultParams.put("videoTime", String.valueOf(j2));
        g74Var.postRequest(UriProvider.dynamicVideoList(), defaultParams, httpRequestCallBack);
    }

    public final void Y6() {
        int iS6 = S6();
        ta7 ta7Var = this.h;
        if (iS6 == 1) {
            DynamicPresenter mvpPresenter = getMvpPresenter();
            mvpPresenter.getClass();
            DynamicPresenter.u(mvpPresenter, this.p, 1, (String) ta7Var.getValue(), 0L, 2, 16);
            return;
        }
        if (iS6 == 2) {
            DynamicPresenter mvpPresenter2 = getMvpPresenter();
            mvpPresenter2.getClass();
            DynamicPresenter.u(mvpPresenter2, this.p, 2, null, 0L, 2, 24);
            return;
        }
        if (iS6 == 3) {
            DynamicPresenter mvpPresenter3 = getMvpPresenter();
            mvpPresenter3.getClass();
            DynamicPresenter.u(mvpPresenter3, this.p, 1, null, 0L, 1, 24);
            return;
        }
        ta7 ta7Var2 = this.j;
        ta7 ta7Var3 = this.i;
        if (iS6 == 4) {
            getMvpPresenter().y(((Number) ta7Var3.getValue()).intValue(), 0, this.p, ((Number) ta7Var2.getValue()).longValue(), 2);
        } else {
            if (iS6 == 14) {
                getMvpPresenter().y(((Number) ta7Var3.getValue()).intValue(), 0, this.p, ((Number) ta7Var2.getValue()).longValue(), 1);
                return;
            }
            switch (iS6) {
                case 8:
                    getMvpPresenter().x(this.p, 1, 0, (String) ta7Var.getValue());
                    break;
                case 9:
                    getMvpPresenter().x(this.p, 2, 0, (String) ta7Var.getValue());
                    break;
                case 10:
                    DynamicPresenter mvpPresenter4 = getMvpPresenter();
                    mvpPresenter4.getClass();
                    DynamicPresenter.u(mvpPresenter4, this.p, 1, null, ((Number) this.k.getValue()).longValue(), 0, 32);
                    break;
            }
        }
    }

    public final void Z6(Function0 function0) {
        if (((BaseMvpFragment) this).isCreateView) {
            mc5 mc5Var = this.b;
            if (mc5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ViewPager2 viewPager2 = mc5Var.c;
            ya4 ya4Var = this.c;
            if (ya4Var == null) {
                return;
            }
            viewPager2.post(new mt1(this, ya4Var, viewPager2, function0, 1, false));
        }
    }

    public final void a7(boolean z) {
        DynamicDetailBean dynamicDetailBean;
        if (!this.q || !((BaseMvpFragment) this).isCreateView || this.o || this.n) {
            return;
        }
        a7c a7cVar = this.u;
        if (a7cVar != null) {
            a7cVar.cancel((CancellationException) null);
        }
        this.s = System.currentTimeMillis();
        this.o = true;
        this.p = 0L;
        if (!z) {
            mc5 mc5Var = this.b;
            if (mc5Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            mc5Var.b.setRefreshing(true);
        }
        if (!V6()) {
            this.t = false;
            Y6();
            return;
        }
        ya4 ya4Var = this.c;
        if (ya4Var != null) {
            mc5 mc5Var2 = this.b;
            if (mc5Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            dynamicDetailBean = (DynamicDetailBean) CollectionsKt.N(ya4Var.k.c(mc5Var2.c.getCurrentItem()), ya4Var.l);
        } else {
            dynamicDetailBean = null;
        }
        X6(z ? dynamicDetailBean : null);
    }

    public final void b7(ArrayList arrayList, boolean z, boolean z2) {
        ya4 ya4Var = this.c;
        if (ya4Var == null) {
            return;
        }
        a7c a7cVar = this.u;
        if (a7cVar != null) {
            a7cVar.cancel((CancellationException) null);
        }
        mc5 mc5Var = this.b;
        if (mc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        int iN = ya4Var.n(arrayList, mc5Var.c.getCurrentItem(), z, z2);
        mc5 mc5Var2 = this.b;
        if (mc5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        mc5Var2.c.setCurrentItem(iN, false);
        this.y.onPageSelected(iN);
    }

    @Override // defpackage.j56
    public final void c6(DynamicListResponseBean dynamicListResponseBean) {
        Z6(new is2(10, dynamicListResponseBean, this));
    }

    @Override // defpackage.j56
    public final void d2(DynamicListResponseBean dynamicListResponseBean, DynamicDetailBean dynamicDetailBean) {
        Z6(new kr0(dynamicListResponseBean, 5, this, dynamicDetailBean));
    }

    public final int getRootLayoutId() {
        return 0;
    }

    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        mc5 mc5VarBind = mc5.bind(layoutInflater.inflate(R.layout.fragment_dynamic_video_loop, viewGroup, false));
        mc5VarBind.getClass();
        this.b = mc5VarBind;
        return mc5VarBind.a;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        DynamicDetailBean dynamicDetailBean;
        layoutInflater.getClass();
        wt6.F("DynamicVideoLoopFragment", "DynamicVideoLoopFragment onCreateView", new long[]{709});
        boolean zV6 = V6();
        ta7 ta7Var = this.d;
        if (zV6) {
            this.t = true;
        } else {
            ArrayList arrayList = (ArrayList) ta7Var.getValue();
            this.x = arrayList != null ? arrayList.size() : 0;
        }
        if (S6() == 3 || S6() == 11 || S6() == 9 || S6() == 8) {
            this.t = true;
        }
        int i = 14;
        if (S6() == 4 || S6() == 12 || S6() == 13 || S6() == 14) {
            this.v = false;
        }
        if (S6() == 10 || S6() == 12 || S6() == 13) {
            this.w = false;
        }
        ArrayList arrayList2 = (ArrayList) ta7Var.getValue();
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            ArrayList arrayList3 = (ArrayList) ta7Var.getValue();
            this.p = (arrayList3 == null || (dynamicDetailBean = (DynamicDetailBean) CollectionsKt.T(arrayList3)) == null) ? 0L : dynamicDetailBean.getId();
        }
        AppViewModel.Companion.get().getDynamicUpdate().e(getViewLifecycleOwner(), new qc0(i, new sq2(this, 19)));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public final void onDestroyView() {
        a7c a7cVar = this.u;
        if (a7cVar != null) {
            a7cVar.cancel((CancellationException) null);
        }
        this.u = null;
        this.q = false;
        this.n = false;
        this.o = false;
        wt6.F("DynamicVideoLoopFragment", "DynamicVideoLoopFragment onDestroyView", new long[]{709});
        mc5 mc5Var = this.b;
        if (mc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        mc5Var.c.unregisterOnPageChangeCallback(this.y);
        mc5 mc5Var2 = this.b;
        if (mc5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        mc5Var2.c.setAdapter((RecyclerView.Adapter) null);
        this.c = null;
        am4 am4Var = this.a;
        if (am4Var != null) {
            am4Var.U1();
        }
        this.a = null;
        super.onDestroyView();
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.q) {
            return;
        }
        this.q = true;
        if (T6().isEmpty()) {
            W6();
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ya4 ya4Var = new ya4(this, new a82(this, 25));
        this.c = ya4Var;
        EmptyList emptyList = (ArrayList) this.d.getValue();
        if (emptyList == null) {
            emptyList = EmptyList.INSTANCE;
        }
        int i = 1;
        ya4Var.n(emptyList, 0, true, false);
        mc5 mc5Var = this.b;
        if (mc5Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        mc5Var.c.setAdapter(ya4Var);
        mc5 mc5Var2 = this.b;
        if (mc5Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        mc5Var2.c.registerOnPageChangeCallback(this.y);
        Iterator it = T6().iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            long id = ((DynamicDetailBean) it.next()).getId();
            Long l = (Long) this.f.getValue();
            if (l != null && id == l.longValue()) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 > 0) {
            mc5 mc5Var3 = this.b;
            if (mc5Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            mc5Var3.c.setCurrentItem(i2, false);
        }
        if (!this.v && !this.w && T6().size() == 1) {
            mc5 mc5Var4 = this.b;
            if (mc5Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            mc5Var4.c.setUserInputEnabled(false);
            mc5 mc5Var5 = this.b;
            if (mc5Var5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            mc5Var5.b.setEnabled(false);
        }
        if (!U6()) {
            mc5 mc5Var6 = this.b;
            if (mc5Var6 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            mc5Var6.c.setUserInputEnabled(false);
            mc5 mc5Var7 = this.b;
            if (mc5Var7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            mc5Var7.b.setEnabled(false);
        }
        mc5 mc5Var8 = this.b;
        if (mc5Var8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        mc5Var8.b.setOnRefreshListener(new fq3(this, i));
        if (this.t && this.v && !V6()) {
            W6();
        }
    }
}
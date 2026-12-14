package com.wooya.mobile.ui.search;

import com.wooya.mobile.R;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.fragment.app.a0;
import androidx.recyclerview.widget.RecyclerView;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.SpEvent;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.home.IRoomSearchView;
import com.wooya.mobile.presenter.home.SearchRoomPresenter;
import com.wooya.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.wooya.mobile.ui.search.SearchActivity;
import defpackage.bi;
import defpackage.cgb;
import defpackage.i34;
import defpackage.iy1;
import defpackage.y8b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(SearchRoomPresenter.class)
public final class SearchActivity extends BaseMvpActivity<IRoomSearchView, SearchRoomPresenter> implements IRoomSearchView {
    public static final /* synthetic */ int h = 0;
    public final ta7 c;
    public final ta7 d;
    public final ta7 e;
    public bi f;
    public String g;

    public SearchActivity() {
        y8b y8bVar = new y8b(6);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = a.a(lazyThreadSafetyMode, y8bVar);
        this.d = a.a(lazyThreadSafetyMode, new y8b(7));
        this.e = a.a(lazyThreadSafetyMode, new y8b(8));
    }

    public static final void X0(SearchActivity searchActivity, View view, WindowInsets windowInsets) {
        view.getClass();
        windowInsets.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            int i = windowInsets.getInsets(WindowInsets.Type.ime()).bottom;
            bi biVar = searchActivity.f;
            if (biVar != null) {
                biVar.getRoot().setPadding(0, 0, 0, i);
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    public final List L0() {
        return (List) this.d.getValue();
    }

    public final Json R0() {
        return (Json) this.c.getValue();
    }

    public final void b1() {
        L0().clear();
        String[] strArrKey_names = R0().key_names();
        ArrayList arrayList = new ArrayList(strArrKey_names.length);
        int i = 0;
        for (String str : strArrKey_names) {
            if (str != null && str.length() != 0) {
                L0().add(str);
            }
            arrayList.add(Unit.a);
        }
        bi biVar = this.f;
        if (biVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        biVar.c.setVisibility(0);
        cgb cgbVar = new cgb(L0(), i, this);
        if (L0().size() <= 0) {
            bi biVar2 = this.f;
            if (biVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            biVar2.j.setVisibility(0);
            bi biVar3 = this.f;
            if (biVar3 != null) {
                biVar3.b.setAdapter(cgbVar);
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        List listL0 = L0();
        listL0.getClass();
        Collections.reverse(listL0);
        bi biVar4 = this.f;
        if (biVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        biVar4.j.setVisibility(8);
        if (iff.Q(this)) {
            bi biVar5 = this.f;
            if (biVar5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            biVar5.b.setGravity(1);
        }
        bi biVar6 = this.f;
        if (biVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        biVar6.b.setAdapter(cgbVar);
        bi biVar7 = this.f;
        if (biVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        biVar7.b.setOnTagClickListener(new cu8(this, 21));
    }

    public final void d1() {
        bi biVar = this.f;
        if (biVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        String string = StringsKt.b0(String.valueOf(biVar.h.getText())).toString();
        if (string.length() == 0 || string.equals(this.g)) {
            return;
        }
        bi biVar2 = this.f;
        if (biVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        String strValueOf = String.valueOf(biVar2.h.getText());
        int length = strValueOf.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = strValueOf.charAt(!z ? i : length) <= ' ';
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String string2 = strValueOf.subSequence(i, length + 1).toString();
        if (!TextUtils.isEmpty(string2)) {
            bi biVar3 = this.f;
            if (biVar3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.visible(biVar3.c, false);
            bi biVar4 = this.f;
            if (biVar4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            biVar4.j.setVisibility(8);
            String[] strArrKey_names = R0().key_names();
            if (strArrKey_names.length > 9) {
                R0().remove(strArrKey_names[0]);
            }
            R0().set(string2, UiStateKt.toastDefault);
            ml2.F(SpEvent.search_history, R0().toString());
        }
        showLoading(0, 0);
        this.g = string;
        getMvpPresenter().roomSearch(string);
    }

    public final void onCreate(Bundle bundle) {
        boe zneVar;
        super.onCreate(bundle);
        bi biVarInflate = bi.inflate(getLayoutInflater());
        biVarInflate.getClass();
        this.f = biVarInflate;
        setContentView(biVarInflate.getRoot());
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        }
        bi biVar = this.f;
        if (biVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        biVar.getRoot().setOnApplyWindowInsetsListener(new i34(this, 1));
        bi biVar2 = this.f;
        if (biVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = biVar2.g;
        recyclerView.setLayoutManager(new NoBugLinearLayoutManager(this, 1));
        ta7 ta7Var = this.e;
        recyclerView.setAdapter((SearchAdapter) ta7Var.getValue());
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        bi biVar3 = this.f;
        if (biVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        biVar3.d.setOnClickListener(new View.OnClickListener() { // from class: zfb
            public final void onClick(View view) {
                int i = SearchActivity.h;
                this.a.finish();
            }
        });
        bi biVar4 = this.f;
        if (biVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        biVar4.e.setOnClickListener(new View.OnClickListener() { // from class: agb
            public final void onClick(View view) {
                int i = SearchActivity.h;
                ml2.F(SpEvent.search_history, UiStateKt.toastDefault);
                SearchActivity searchActivity = this.a;
                searchActivity.R0().clear();
                searchActivity.b1();
            }
        });
        bi biVar5 = this.f;
        if (biVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        biVar5.i.setOnClickListener(new View.OnClickListener() { // from class: bgb
            public final void onClick(View view) {
                int i = SearchActivity.h;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Home_search_use_any_content);
                this.a.d1();
            }
        });
        bi biVar6 = this.f;
        if (biVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        biVar6.h.setOnEditorActionListener(new iy1(this, 8));
        ((SearchAdapter) ta7Var.getValue()).a = new mz9(22);
        b1();
        Window window = getWindow();
        if (window != null) {
            bi biVar7 = this.f;
            if (biVar7 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            e3c e3cVar = new e3c(biVar7.h);
            int i = Build.VERSION.SDK_INT;
            if (i >= 35) {
                zneVar = new boe(window, e3cVar);
            } else if (i >= 30) {
                zneVar = new aoe(window, e3cVar);
            } else {
                zneVar = i >= 26 ? new zne(window, e3cVar) : new yne(window, e3cVar);
            }
            zneVar.O(8);
        }
        a0 supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.a aVarF = zk3.f(supportFragmentManager, supportFragmentManager);
        aVarF.e(R.id.flHot, new SearchHotPagerFragment(), (String) null);
        aVarF.i(true, true);
    }

    @Override // com.wooya.mobile.presenter.home.IRoomSearchView
    public final void onSearchRoomListResult(List list) {
        bi biVar = this.f;
        if (biVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(biVar.a);
        bi biVar2 = this.f;
        if (biVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(biVar2.f);
        ta7 ta7Var = this.e;
        if (list != null && !list.isEmpty()) {
            hideStatus();
            ((SearchAdapter) ta7Var.getValue()).setNewData(list);
            return;
        }
        ((SearchAdapter) ta7Var.getValue()).setNewData((List) null);
        if (NetworkUtils.isNetworkAvailable(this)) {
            showNoData(R.mipmap.icon_yu_chat_list_empty2, getString(R.string.search_no_data));
        } else {
            showNetworkErr();
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.xchat_core.user.bean.dress.UserHomeDressUpInfo;
import com.tongdaxing.xchat_core.user.bean.medal.MedalInfo;
import com.tongdaxing.xchat_core.user.bean.user.UserHomeWearGalleryBean;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.activity.UserWearGalleryActivity;
import com.wooya.mobile.ui.me.user.adapter.CarWallAdapter;
import com.wooya.mobile.ui.me.user.adapter.UserMedalAdapter;
import com.wooya.mobile.ui.me.user.adapter.WearGalleryTitleAdapter;
import com.wooya.mobile.ui.me.user.dialog.HeadWearDetailDialog;
import com.wooya.mobile.ui.me.user.dialog.MedalInfoDetailDialog;
import defpackage.gyd;
import defpackage.kj;
import defpackage.pyc;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Domain Role Signals: HeadWearDetailDialog, headwearVos, headWearDetailDialog, headWearDetailDialog2
 * Key Role Branches:
 *   - L75 [Store / Equip / Wear]: if (headwearVos != null && !headwearVos.isEmpty()) {
 */
public final class UserWearGalleryActivity extends BaseMvpActivity<c66, MinePresenter> implements c66 {
    public static final /* synthetic */ int h = 0;
    public final ta7 c;
    public final ta7 d;
    public final ta7 e;
    public kj f;
    public long g;

    public UserWearGalleryActivity() {
        pyc pycVar = new pyc(20);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = kotlin.a.a(lazyThreadSafetyMode, pycVar);
        this.d = kotlin.a.a(lazyThreadSafetyMode, new pyc(21));
        this.e = kotlin.a.a(lazyThreadSafetyMode, new pyc(22));
    }

    public final void a1(UserHomeWearGalleryBean userHomeWearGalleryBean) {
        if (userHomeWearGalleryBean == null) {
            return;
        }
        int I = n10.I(this, 10.0f);
        ArrayList arrayList = new ArrayList();
        List<MedalInfo> medalVos = userHomeWearGalleryBean.getMedalVos();
        if (medalVos != null && !medalVos.isEmpty()) {
            ta7 ta7Var = this.c;
            ((UserMedalAdapter) ta7Var.getValue()).setNewData(medalVos);
            String string = getString(R.string.user_home_medail_title, new Object[]{Integer.valueOf(medalVos.size())});
            string.getClass();
            arrayList.add(new WearGalleryTitleAdapter(string));
            arrayList.add((UserMedalAdapter) ta7Var.getValue());
        }
        List<UserHomeDressUpInfo> carVos = userHomeWearGalleryBean.getCarVos();
        if (carVos != null && !carVos.isEmpty()) {
            ta7 ta7Var2 = this.d;
            ((CarWallAdapter) ta7Var2.getValue()).setNewData(carVos);
            String string2 = getString(R.string.user_home_car_title, new Object[]{Integer.valueOf(carVos.size())});
            string2.getClass();
            arrayList.add(new WearGalleryTitleAdapter(string2));
            arrayList.add((CarWallAdapter) ta7Var2.getValue());
        }
        List<UserHomeDressUpInfo> headwearVos = userHomeWearGalleryBean.getHeadwearVos();
        if (headwearVos != null && !headwearVos.isEmpty()) { // [ROLE: Store / Equip / Wear]
            ta7 ta7Var3 = this.e;
            ((CarWallAdapter) ta7Var3.getValue()).setNewData(headwearVos);
            String string3 = getString(R.string.user_home_headwear_title, new Object[]{Integer.valueOf(headwearVos.size())});
            string3.getClass();
            arrayList.add(new WearGalleryTitleAdapter(string3));
            arrayList.add((CarWallAdapter) ta7Var3.getValue());
        }
        ConcatAdapter.Config configBuild = new ConcatAdapter.Config.Builder().setIsolateViewTypes(true).build();
        configBuild.getClass();
        ConcatAdapter concatAdapter = new ConcatAdapter(configBuild, arrayList);
        kj kjVar = this.f;
        if (kjVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kjVar.a.setAdapter(concatAdapter);
        kj kjVar2 = this.f;
        if (kjVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kjVar2.a.addItemDecoration(new SpacingDecoration(I, I, false));
        kj kjVar3 = this.f;
        if (kjVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = kjVar3.a;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 4);
        gridLayoutManager.setSpanSizeLookup(new gyd(concatAdapter));
        recyclerView.setLayoutManager(gridLayoutManager);
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kj kjVarInflate = kj.inflate(getLayoutInflater());
        kjVarInflate.getClass();
        this.f = kjVarInflate;
        setContentView(kjVarInflate.getRoot());
        kj kjVar = this.f;
        if (kjVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kjVar.b.getIvLeft().setOnClickListener(new View.OnClickListener() { // from class: eyd
            public final void onClick(View view) {
                int i = UserWearGalleryActivity.h;
                this.a.finish();
            }
        });
        this.g = getIntent().getLongExtra("userId", -1L);
        getMvpPresenter().n(this.g);
        final int i = 0;
        ((UserMedalAdapter) this.c.getValue()).setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(this) { // from class: fyd
            public final /* synthetic */ UserWearGalleryActivity b;

            {
                this.b = this;
            }

            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                int i3 = i;
                UserWearGalleryActivity userWearGalleryActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = UserWearGalleryActivity.h;
                        List data = ((UserMedalAdapter) userWearGalleryActivity.c.getValue()).getData();
                        data.getClass();
                        MedalInfo medalInfo = (MedalInfo) CollectionsKt.N(i2, data);
                        if (medalInfo != null) {
                            Bundle bundleD = pze.d(userWearGalleryActivity.g, "UID");
                            bundleD.putInt("medalId", medalInfo.getId());
                            bundleD.putInt("grade", medalInfo.getGrade());
                            MedalInfoDetailDialog medalInfoDetailDialog = new MedalInfoDetailDialog();
                            medalInfoDetailDialog.setArguments(bundleD);
                            userWearGalleryActivity.showDialogFragment(medalInfoDetailDialog);
                        }
                        break;
                    case 1:
                        int i5 = UserWearGalleryActivity.h;
                        List data2 = ((CarWallAdapter) userWearGalleryActivity.d.getValue()).getData();
                        data2.getClass();
                        UserHomeDressUpInfo userHomeDressUpInfo = (UserHomeDressUpInfo) CollectionsKt.N(i2, data2);
                        if (userHomeDressUpInfo != null) {
                            long j = userWearGalleryActivity.g;
                            Bundle bundle2 = new Bundle();
                            bundle2.putParcelable("MEDAL_INFO", userHomeDressUpInfo);
                            bundle2.putLong("UID", j);
                            bundle2.putBoolean("isCar", true);
                            HeadWearDetailDialog headWearDetailDialog = new HeadWearDetailDialog();
                            headWearDetailDialog.setArguments(bundle2);
                            userWearGalleryActivity.showDialogFragment(headWearDetailDialog);
                        }
                        break;
                    default:
                        int i6 = UserWearGalleryActivity.h;
                        List data3 = ((CarWallAdapter) userWearGalleryActivity.e.getValue()).getData();
                        data3.getClass();
                        UserHomeDressUpInfo userHomeDressUpInfo2 = (UserHomeDressUpInfo) CollectionsKt.N(i2, data3);
                        if (userHomeDressUpInfo2 != null) {
                            long j2 = userWearGalleryActivity.g;
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelable("MEDAL_INFO", userHomeDressUpInfo2);
                            bundle3.putLong("UID", j2);
                            bundle3.putBoolean("isCar", false);
                            HeadWearDetailDialog headWearDetailDialog2 = new HeadWearDetailDialog();
                            headWearDetailDialog2.setArguments(bundle3);
                            userWearGalleryActivity.showDialogFragment(headWearDetailDialog2);
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        ((CarWallAdapter) this.d.getValue()).setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(this) { // from class: fyd
            public final /* synthetic */ UserWearGalleryActivity b;

            {
                this.b = this;
            }

            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                int i4 = i2;
                UserWearGalleryActivity userWearGalleryActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = UserWearGalleryActivity.h;
                        List data = ((UserMedalAdapter) userWearGalleryActivity.c.getValue()).getData();
                        data.getClass();
                        MedalInfo medalInfo = (MedalInfo) CollectionsKt.N(i3, data);
                        if (medalInfo != null) {
                            Bundle bundleD = pze.d(userWearGalleryActivity.g, "UID");
                            bundleD.putInt("medalId", medalInfo.getId());
                            bundleD.putInt("grade", medalInfo.getGrade());
                            MedalInfoDetailDialog medalInfoDetailDialog = new MedalInfoDetailDialog();
                            medalInfoDetailDialog.setArguments(bundleD);
                            userWearGalleryActivity.showDialogFragment(medalInfoDetailDialog);
                        }
                        break;
                    case 1:
                        int i6 = UserWearGalleryActivity.h;
                        List data2 = ((CarWallAdapter) userWearGalleryActivity.d.getValue()).getData();
                        data2.getClass();
                        UserHomeDressUpInfo userHomeDressUpInfo = (UserHomeDressUpInfo) CollectionsKt.N(i3, data2);
                        if (userHomeDressUpInfo != null) {
                            long j = userWearGalleryActivity.g;
                            Bundle bundle2 = new Bundle();
                            bundle2.putParcelable("MEDAL_INFO", userHomeDressUpInfo);
                            bundle2.putLong("UID", j);
                            bundle2.putBoolean("isCar", true);
                            HeadWearDetailDialog headWearDetailDialog = new HeadWearDetailDialog();
                            headWearDetailDialog.setArguments(bundle2);
                            userWearGalleryActivity.showDialogFragment(headWearDetailDialog);
                        }
                        break;
                    default:
                        int i7 = UserWearGalleryActivity.h;
                        List data3 = ((CarWallAdapter) userWearGalleryActivity.e.getValue()).getData();
                        data3.getClass();
                        UserHomeDressUpInfo userHomeDressUpInfo2 = (UserHomeDressUpInfo) CollectionsKt.N(i3, data3);
                        if (userHomeDressUpInfo2 != null) {
                            long j2 = userWearGalleryActivity.g;
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelable("MEDAL_INFO", userHomeDressUpInfo2);
                            bundle3.putLong("UID", j2);
                            bundle3.putBoolean("isCar", false);
                            HeadWearDetailDialog headWearDetailDialog2 = new HeadWearDetailDialog();
                            headWearDetailDialog2.setArguments(bundle3);
                            userWearGalleryActivity.showDialogFragment(headWearDetailDialog2);
                        }
                        break;
                }
            }
        });
        final int i3 = 2;
        ((CarWallAdapter) this.e.getValue()).setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(this) { // from class: fyd
            public final /* synthetic */ UserWearGalleryActivity b;

            {
                this.b = this;
            }

            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i4) {
                int i5 = i3;
                UserWearGalleryActivity userWearGalleryActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = UserWearGalleryActivity.h;
                        List data = ((UserMedalAdapter) userWearGalleryActivity.c.getValue()).getData();
                        data.getClass();
                        MedalInfo medalInfo = (MedalInfo) CollectionsKt.N(i4, data);
                        if (medalInfo != null) {
                            Bundle bundleD = pze.d(userWearGalleryActivity.g, "UID");
                            bundleD.putInt("medalId", medalInfo.getId());
                            bundleD.putInt("grade", medalInfo.getGrade());
                            MedalInfoDetailDialog medalInfoDetailDialog = new MedalInfoDetailDialog();
                            medalInfoDetailDialog.setArguments(bundleD);
                            userWearGalleryActivity.showDialogFragment(medalInfoDetailDialog);
                        }
                        break;
                    case 1:
                        int i7 = UserWearGalleryActivity.h;
                        List data2 = ((CarWallAdapter) userWearGalleryActivity.d.getValue()).getData();
                        data2.getClass();
                        UserHomeDressUpInfo userHomeDressUpInfo = (UserHomeDressUpInfo) CollectionsKt.N(i4, data2);
                        if (userHomeDressUpInfo != null) {
                            long j = userWearGalleryActivity.g;
                            Bundle bundle2 = new Bundle();
                            bundle2.putParcelable("MEDAL_INFO", userHomeDressUpInfo);
                            bundle2.putLong("UID", j);
                            bundle2.putBoolean("isCar", true);
                            HeadWearDetailDialog headWearDetailDialog = new HeadWearDetailDialog();
                            headWearDetailDialog.setArguments(bundle2);
                            userWearGalleryActivity.showDialogFragment(headWearDetailDialog);
                        }
                        break;
                    default:
                        int i8 = UserWearGalleryActivity.h;
                        List data3 = ((CarWallAdapter) userWearGalleryActivity.e.getValue()).getData();
                        data3.getClass();
                        UserHomeDressUpInfo userHomeDressUpInfo2 = (UserHomeDressUpInfo) CollectionsKt.N(i4, data3);
                        if (userHomeDressUpInfo2 != null) {
                            long j2 = userWearGalleryActivity.g;
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelable("MEDAL_INFO", userHomeDressUpInfo2);
                            bundle3.putLong("UID", j2);
                            bundle3.putBoolean("isCar", false);
                            HeadWearDetailDialog headWearDetailDialog2 = new HeadWearDetailDialog();
                            headWearDetailDialog2.setArguments(bundle3);
                            userWearGalleryActivity.showDialogFragment(headWearDetailDialog2);
                        }
                        break;
                }
            }
        });
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
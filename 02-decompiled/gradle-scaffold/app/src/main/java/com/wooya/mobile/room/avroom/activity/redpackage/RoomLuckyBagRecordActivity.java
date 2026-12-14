package com.wooya.mobile.room.avroom.activity.redpackage;

import com.wooya.mobile.R;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.glide.a;
import com.tongdaxing.xchat_core.room.bean.lucky.LuckyBagInfo;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.presenter.redpackage.IRedPackageView;
import com.wooya.mobile.presenter.redpackage.RedPackagePresenter;
import com.wooya.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity;
import com.wooya.mobile.room.avroom.adapter.packet.RoomLuckyBagRecordAdapter;
import com.wooya.mobile.ui.me.user.activity.UserInfoActivity;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(RedPackagePresenter.class)
public final class RoomLuckyBagRecordActivity extends BaseMvpListActivity<RoomLuckyBagRecordAdapter, IRedPackageView, RedPackagePresenter> implements IRedPackageView {
    public static final /* synthetic */ int n = 0;
    public LuckyBagInfo i;
    public ImageView j;
    public TextView k;
    public TextView l;
    public TextView m;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new RoomLuckyBagRecordAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        this.c.setOnItemClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void M1() {
        this.j = findViewById(R.id.iv_avatar);
        this.k = findViewById(R.id.tv_nick);
        this.l = findViewById(R.id.tv_receive_count);
        this.m = findViewById(R.id.tv_total_count);
        ImageView imageView = this.j;
        LuckyBagInfo luckyBagInfo = this.i;
        if (luckyBagInfo == null) {
            Intrinsics.h("luckyBagInfo");
            throw null;
        }
        a.g(imageView, luckyBagInfo.getAvatar(), false, 0, 6);
        TextView textView = this.k;
        if (textView != null) {
            LuckyBagInfo luckyBagInfo2 = this.i;
            if (luckyBagInfo2 == null) {
                Intrinsics.h("luckyBagInfo");
                throw null;
            }
            textView.setText(getString(R.string.send_lucky_bag, new Object[]{luckyBagInfo2.getNick()}));
        }
        findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: tza
            public final void onClick(View view) {
                int i = RoomLuckyBagRecordActivity.n;
                this.a.finish();
            }
        });
        v2();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void Q1(Intent intent) {
        LuckyBagInfo luckyBagInfo;
        if (intent == null || (luckyBagInfo = (LuckyBagInfo) intent.getParcelableExtra("LUCKY_BAG_ID")) == null) {
            luckyBagInfo = new LuckyBagInfo();
        }
        this.i = luckyBagInfo;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        this.f.setRefreshing(true);
        RedPackagePresenter mvpPresenter = getMvpPresenter();
        LuckyBagInfo luckyBagInfo = this.i;
        if (luckyBagInfo != null) {
            mvpPresenter.getRoomLuckyDetailList(luckyBagInfo, this.e);
        } else {
            Intrinsics.h("luckyBagInfo");
            throw null;
        }
    }

    public final boolean blackStatusBar() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        RedPackagePresenter mvpPresenter = getMvpPresenter();
        LuckyBagInfo luckyBagInfo = this.i;
        if (luckyBagInfo != null) {
            mvpPresenter.getRoomLuckyDetailList(luckyBagInfo, this.e);
        } else {
            Intrinsics.h("luckyBagInfo");
            throw null;
        }
    }

    @Override // com.wooya.mobile.presenter.redpackage.IRedPackageView
    public final void onGetRoomLuckyDetailListResult(List list, LuckyBagInfo luckyBagInfo) {
        d1(list);
        if (luckyBagInfo != null) {
            this.i = luckyBagInfo;
            v2();
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LuckyBagInfo luckyBagInfo;
        if (X0()) {
            return;
        }
        List data = this.c.getData();
        if (i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (luckyBagInfo = (LuckyBagInfo) data.get(i)) == null) {
            return;
        }
        long uid = luckyBagInfo.getUid();
        Intent intent = new Intent(this, UserInfoActivity.class);
        intent.putExtra("USER_ID", uid);
        startActivity(intent);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onReloadData() {
        RedPackagePresenter mvpPresenter = getMvpPresenter();
        LuckyBagInfo luckyBagInfo = this.i;
        if (luckyBagInfo != null) {
            mvpPresenter.getRoomLuckyDetailList(luckyBagInfo, this.e);
        } else {
            Intrinsics.h("luckyBagInfo");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_layout_bag_record_list;
    }

    public final void v2() {
        Locale locale;
        String str;
        LuckyBagInfo luckyBagInfo = this.i;
        if (luckyBagInfo == null) {
            Intrinsics.h("luckyBagInfo");
            throw null;
        }
        if (Intrinsics.b(luckyBagInfo.getBagType(), LuckyBagInfo.LUCKY_BAG_TYPE_ROOM)) {
            locale = Locale.US;
            String string = getString(R.string.lucky_bag_room_record_total);
            string.getClass();
            LuckyBagInfo luckyBagInfo2 = this.i;
            if (luckyBagInfo2 == null) {
                Intrinsics.h("luckyBagInfo");
                throw null;
            }
            Integer numValueOf = Integer.valueOf(luckyBagInfo2.getBagNum());
            LuckyBagInfo luckyBagInfo3 = this.i;
            if (luckyBagInfo3 == null) {
                Intrinsics.h("luckyBagInfo");
                throw null;
            }
            str = String.format(locale, string, Arrays.copyOf(new Object[]{numValueOf, Long.valueOf(luckyBagInfo3.getTotalGold())}, 2));
        } else {
            locale = Locale.US;
            String string2 = getString(R.string.lucky_bag_word_record_total);
            string2.getClass();
            LuckyBagInfo luckyBagInfo4 = this.i;
            if (luckyBagInfo4 == null) {
                Intrinsics.h("luckyBagInfo");
                throw null;
            }
            str = String.format(locale, string2, Arrays.copyOf(new Object[]{Long.valueOf(luckyBagInfo4.getTotalGold())}, 1));
        }
        TextView textView = this.m;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            String string3 = getString(R.string.lucky_bag_record_received);
            string3.getClass();
            LuckyBagInfo luckyBagInfo5 = this.i;
            if (luckyBagInfo5 != null) {
                textView2.setText(String.format(locale, string3, Arrays.copyOf(new Object[]{Integer.valueOf(luckyBagInfo5.getGrabBagNum())}, 1)));
            } else {
                Intrinsics.h("luckyBagInfo");
                throw null;
            }
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
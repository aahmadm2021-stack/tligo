package com.wooya.mobile.room.avroom.fragment.redpackage;

import com.wooya.mobile.R;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tongdaxing.erban.libcommon.glide.a;
import com.tongdaxing.xchat_core.ext.WeakReferenceDelegate;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.presenter.redpackage.IRedPackageView;
import com.wooya.mobile.presenter.redpackage.RedPackagePresenter;
import com.wooya.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment;
import com.wooya.mobile.room.avroom.widget.rank.MarqueeTextView;
import com.wooya.mobile.room.avroom.widget.redpackage.LuckyBagTypeView;
import defpackage.gs7;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@ev2(RedPackagePresenter.class)
public final class WorldLuckyBagFragment extends BaseMvpFragment<IRedPackageView, RedPackagePresenter> implements IRedPackageView {
    public LuckyBagTypeView a;
    public UserInfo b;
    public AppCompatImageView c;
    public MarqueeTextView d;
    public MarqueeTextView e;
    public AppCompatTextView f;
    public AppCompatTextView g;
    public final WeakReferenceDelegate h = new WeakReferenceDelegate();
    public static final /* synthetic */ kx6[] j = {new MutablePropertyReference1Impl(WorldLuckyBagFragment.class, "_worldDelegate", "get_worldDelegate()Lcom/wooya/mobile/room/dialog/packet/RoomLuckyBagDialogDelegate;", 0)};
    public static final mu9 i = new mu9(10);

    public final void R6(String str, String str2) {
        MarqueeTextView marqueeTextView = this.d;
        if (marqueeTextView != null) {
            marqueeTextView.setText(StringUtils.INSTANCE.toRichText(R.string.room_lucky_bag_banner, y42.h(new String[]{str, str2}), y42.h(new Integer[]{-5963776, -1})));
        }
        MarqueeTextView marqueeTextView2 = this.d;
        if (marqueeTextView2 != null) {
            marqueeTextView2.setText(getString(R.string.room_lucky_bag_banner2, new Object[]{str2}));
        }
        MarqueeTextView marqueeTextView3 = this.e;
        if (marqueeTextView3 != null) {
            marqueeTextView3.setText(str);
        }
    }

    public final int getRootLayoutId() {
        return R.layout.fragment_world_lucky_bag;
    }

    public final void initiate() {
        List<String> allRoomLuckyBagGolds = getMvpPresenter().getAllRoomLuckyBagGolds();
        LuckyBagTypeView luckyBagTypeView = this.a;
        if (luckyBagTypeView != null) {
            luckyBagTypeView.setupLuckyBagTypeView(allRoomLuckyBagGolds);
        }
        UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
        if (currentUserInfo != null) {
            String str = currentUserInfo.nick;
            str.getClass();
            R6(str, (String) allRoomLuckyBagGolds.get(0));
            a.g(this.c, currentUserInfo.avatar, true, 0, 4);
            MarqueeTextView marqueeTextView = this.d;
            if (marqueeTextView != null) {
                marqueeTextView.setFocusableInTouchMode(true);
            }
            MarqueeTextView marqueeTextView2 = this.d;
            if (marqueeTextView2 != null) {
                marqueeTextView2.setFocusable(true);
            }
            MarqueeTextView marqueeTextView3 = this.d;
            if (marqueeTextView3 != null) {
                marqueeTextView3.setSelected(true);
            }
        } else {
            currentUserInfo = null;
        }
        this.b = currentUserInfo;
        AppCompatTextView appCompatTextView = this.g;
        if (appCompatTextView != null) {
            Locale locale = Locale.US;
            String string = getString(R.string.tv_send_redpackage_handing_fee_tips);
            string.getClass();
            gs7.A(new Object[]{Integer.valueOf(getMvpPresenter().doCalculateHandingFee((String) allRoomLuckyBagGolds.get(0)))}, 1, locale, string, appCompatTextView);
        }
    }

    public final void onFindViews() {
        this.a = ((BaseMvpFragment) this).mView.findViewById(R.id.lucky_type_coins);
        this.g = ((BaseMvpFragment) this).mView.findViewById(R.id.tv_handing_fee);
        this.c = ((BaseMvpFragment) this).mView.findViewById(R.id.user_avatar);
        this.d = ((BaseMvpFragment) this).mView.findViewById(R.id.tv_tip);
        this.e = ((BaseMvpFragment) this).mView.findViewById(R.id.tvName);
        this.f = ((BaseMvpFragment) this).mView.findViewById(R.id.tv_send);
    }

    public final void onSetListener() {
        LuckyBagTypeView luckyBagTypeView = this.a;
        if (luckyBagTypeView != null) {
            luckyBagTypeView.setOnItemSelectListener(new bje(this, 2));
        }
        AppCompatTextView appCompatTextView = this.f;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: nre
                public final void onClick(View view) {
                    WorldLuckyBagFragment worldLuckyBagFragment = this.a;
                    WeakReferenceDelegate weakReferenceDelegate = worldLuckyBagFragment.h;
                    LuckyBagTypeView luckyBagTypeView2 = worldLuckyBagFragment.a;
                    String selectData = luckyBagTypeView2 != null ? luckyBagTypeView2.getSelectData() : null;
                    if (!StringUtils.isEmpty(selectData)) {
                        rza rzaVar = (rza) weakReferenceDelegate.getValue(worldLuckyBagFragment, WorldLuckyBagFragment.j[0]);
                        if (rzaVar != null) {
                            rzaVar.j6(selectData);
                            return;
                        }
                        return;
                    }
                    worldLuckyBagFragment.toast("Select Data Error, Please try again later !");
                    rza rzaVar2 = (rza) weakReferenceDelegate.getValue(worldLuckyBagFragment, WorldLuckyBagFragment.j[0]);
                    if (rzaVar2 != null) {
                        rzaVar2.j6(UiStateKt.toastDefault);
                    }
                }
            });
        }
    }
}
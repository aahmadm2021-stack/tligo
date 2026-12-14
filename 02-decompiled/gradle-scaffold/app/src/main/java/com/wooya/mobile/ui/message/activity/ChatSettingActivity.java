package com.wooya.mobile.ui.message.activity;

import android.os.Bundle;
import android.view.View;
import com.juxiao.androidx.widget.AppToolBar;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.friend.FriendService;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.tongdaxing.erban.libcommon.glide.a;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.im.attachment.nim.CustomAttachment;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserClient;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import defpackage.c66;
import defpackage.co2;
import defpackage.ev2;
import defpackage.fo2;
import defpackage.hxb;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
public final class ChatSettingActivity extends BaseMvpActivity<c66, MinePresenter> implements c66 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public ra e;

    @Override // defpackage.c66
    public final void H(boolean z) {
        this.d = z;
        ra raVar = this.e;
        if (raVar != null) {
            raVar.i.setChecked(z);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void L0(UserInfo userInfo) {
        ra raVar = this.e;
        if (raVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        raVar.n.setText(userInfo.nick);
        ra raVar2 = this.e;
        if (raVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        a.g(raVar2.b, userInfo.avatar, false, 0, 6);
        ra raVar3 = this.e;
        if (raVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecycledImageView recycledImageView = raVar3.d;
        String str = userInfo.experLevelPic;
        ImgExtKt.loadLevel(recycledImageView, (str == null || str.length() == 0) ? userInfo.videoRoomExperLevelPic : userInfo.experLevelPic);
        ra raVar4 = this.e;
        if (raVar4 != null) {
            ImgExtKt.loadLevel(raVar4.c, userInfo.charmLevelPic);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onCreate(Bundle bundle) {
        hxb<UserInfo> cacheUserInfoByUid;
        super.onCreate(bundle);
        ra raVarInflate = ra.inflate(getLayoutInflater());
        raVarInflate.getClass();
        this.e = raVarInflate;
        setContentView(raVarInflate.getRoot());
        this.c = getIntent().getLongExtra("USER_ID", 0L);
        ra raVar = this.e;
        if (raVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = raVar.m;
        appToolBar.getClass();
        back(appToolBar);
        IUserCore iUserCore = (IUserCore) fo2.c(IUserCore.class);
        if (iUserCore != null && (cacheUserInfoByUid = iUserCore.getCacheUserInfoByUid(this.c, true)) != null) {
            cacheUserInfoByUid.d(new ConsumerSingleObserver(new xy0(new t(this, 27), 19), new xy0(new wv1(1), 20)));
        }
        ra raVar2 = this.e;
        if (raVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        raVar2.e.setOnClickListener(new by1(this));
        ra raVar3 = this.e;
        if (raVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        raVar3.f.setOnClickListener(new cy1(this));
        ra raVar4 = this.e;
        if (raVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        raVar4.g.setOnClickListener(new dy1(this));
        ra raVar5 = this.e;
        if (raVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        raVar5.o.setOnClickListener(new ey1(this));
        ra raVar6 = this.e;
        if (raVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        raVar6.k.setOnClickListener(new fy1(this));
        ra raVar7 = this.e;
        if (raVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        raVar7.a.setOnClickListener(new yx1(this));
        ra raVar8 = this.e;
        if (raVar8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        raVar8.h.setOnClickListener(new ay1(this));
        ra raVar9 = this.e;
        if (raVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        raVar9.j.setChecked(!((FriendService) NIMClient.getService(FriendService.class)).isNeedMessageNotify(String.valueOf(this.c)));
        RecentContact recentContactQueryRecentContact = ((MsgService) NIMClient.getService(MsgService.class)).queryRecentContact(String.valueOf(this.c), SessionTypeEnum.P2P);
        if (recentContactQueryRecentContact == null) {
            return;
        }
        ra raVar10 = this.e;
        if (raVar10 != null) {
            raVar10.l.setChecked((recentContactQueryRecentContact.getTag() & 1) == 1);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.uid != this.c) {
                userInfo = null;
            }
            if (userInfo != null) {
                L0(userInfo);
            }
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity, com.hule.core.mvp.base.AbstractMvpActivity, androidx.fragment.app.FragmentActivity
    public final void onResume() {
        super.onResume();
        ((MinePresenter) getMvpPresenter()).e(String.valueOf(this.c));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
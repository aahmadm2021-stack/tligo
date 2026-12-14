package com.wooya.mobile.room.avroom.activity;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import com.juxiao.androidx.widget.AppToolBar;
import com.netease.nim.uikit.session.fragment.MessageFragment;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.presenter.find.FindSquarePresenter;
import com.wooya.mobile.presenter.find.IFindSquareView;
import com.wooya.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.wooya.mobile.room.dialog.PersonalChatFragment;
import com.wooya.mobile.ui.dynamic.utils.a;
import com.wooya.mobile.ui.message.fragment.RecentListFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(FindSquarePresenter.class)
public final class RoomPersonalChatDialog extends BaseMvpActivity<IFindSquareView, FindSquarePresenter> implements IFindSquareView {
    public static final /* synthetic */ int f = 0;
    public PersonalChatFragment c;
    public mh d;
    public final RecentListFragment e = new RecentListFragment();

    public final void L0() {
        mh mhVar = this.d;
        if (mhVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = mhVar.c;
        appToolBar.setTitle(getString(R.string.recent_message_default_title));
        appToolBar.setLeftImageVisibility(8);
        if (getSupportFragmentManager().Q()) {
            return;
        }
        if (!this.e.isAdded()) {
            finish();
        }
        try {
            getSupportFragmentManager().T();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean handleBack() {
        if (this.e.isVisible()) {
            return super.handleBack();
        }
        L0();
        return true;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        mh mhVarInflate = mh.inflate(getLayoutInflater());
        mhVarInflate.getClass();
        this.d = mhVarInflate;
        setContentView(mhVarInflate.a);
        Window window = getWindow();
        final int i = 0;
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window.setWindowAnimations(R.style.WindowScaleAnimationStyle);
        attributes.gravity = 80;
        window.setAttributes(attributes);
        a0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        String stringExtra = getIntent().getStringExtra("BUNDLE_SESSION_ID");
        final int i2 = 1;
        if (TextUtils.isEmpty(stringExtra)) {
            aVar.d(R.id.fl_room_chat_container, this.e, (String) null, 1);
        } else {
            this.c = new PersonalChatFragment();
            Bundle bundleC = z6d.c("account", stringExtra);
            PersonalChatFragment personalChatFragment = this.c;
            personalChatFragment.getClass();
            personalChatFragment.setArguments(bundleC);
            PersonalChatFragment personalChatFragment2 = this.c;
            personalChatFragment2.getClass();
            aVar.d(R.id.fl_room_chat_container, personalChatFragment2, (String) null, 1);
        }
        aVar.i(true, true);
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long longExtra = getIntent().getLongExtra("roomId", 0L);
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new RoomPersonalChatDialog$onCreate$$inlined$observeRoomEvent$1(longExtra, null, this), 1, (Object) null);
        mh mhVar = this.d;
        if (mhVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        mhVar.c.setOnBackBtnListener(new View.OnClickListener() { // from class: j1b
            public final void onClick(View view) {
                int i3 = RoomPersonalChatDialog.f;
                this.a.L0();
            }
        });
        mh mhVar2 = this.d;
        if (mhVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        mhVar2.b.setOnClickListener(new View.OnClickListener() { // from class: k1b
            public final void onClick(View view) {
                int i3 = RoomPersonalChatDialog.f;
                this.a.finish();
            }
        });
        getSupportFragmentManager().g0("SendGiftDialog_RESULT", this, new cf5(this) { // from class: l1b
            public final /* synthetic */ RoomPersonalChatDialog b;

            {
                this.b = this;
            }

            public final void h(Bundle bundle2, String str) {
                IMMessage iMMessage;
                PersonalChatFragment personalChatFragment3;
                MessageFragment messageFragment;
                int i3 = i;
                RoomPersonalChatDialog roomPersonalChatDialog = this.b;
                switch (i3) {
                    case 0:
                        int i4 = RoomPersonalChatDialog.f;
                        IMMessage serializable = bundle2.getSerializable("SendGiftDialog_DATA");
                        iMMessage = serializable instanceof GiftReceiveInfo ? (GiftReceiveInfo) serializable : null;
                        if (iMMessage != null) {
                            a.g(roomPersonalChatDialog, iMMessage);
                            break;
                        }
                        break;
                    default:
                        int i5 = RoomPersonalChatDialog.f;
                        IMMessage serializable2 = bundle2.getSerializable("SendGiftDialog_DATA");
                        iMMessage = serializable2 instanceof IMMessage ? serializable2 : null;
                        if (iMMessage != null && (personalChatFragment3 = roomPersonalChatDialog.c) != null && (messageFragment = personalChatFragment3.b) != null) {
                            messageFragment.insertMessage(iMMessage);
                        }
                        break;
                }
            }
        });
        getSupportFragmentManager().g0("SendGiftDialog_RESULT_IM", this, new cf5(this) { // from class: l1b
            public final /* synthetic */ RoomPersonalChatDialog b;

            {
                this.b = this;
            }

            public final void h(Bundle bundle2, String str) {
                IMMessage iMMessage;
                PersonalChatFragment personalChatFragment3;
                MessageFragment messageFragment;
                int i3 = i2;
                RoomPersonalChatDialog roomPersonalChatDialog = this.b;
                switch (i3) {
                    case 0:
                        int i4 = RoomPersonalChatDialog.f;
                        IMMessage serializable = bundle2.getSerializable("SendGiftDialog_DATA");
                        iMMessage = serializable instanceof GiftReceiveInfo ? (GiftReceiveInfo) serializable : null;
                        if (iMMessage != null) {
                            a.g(roomPersonalChatDialog, iMMessage);
                            break;
                        }
                        break;
                    default:
                        int i5 = RoomPersonalChatDialog.f;
                        IMMessage serializable2 = bundle2.getSerializable("SendGiftDialog_DATA");
                        iMMessage = serializable2 instanceof IMMessage ? serializable2 : null;
                        if (iMMessage != null && (personalChatFragment3 = roomPersonalChatDialog.c) != null && (messageFragment = personalChatFragment3.b) != null) {
                            messageFragment.insertMessage(iMMessage);
                        }
                        break;
                }
            }
        });
    }

    public final void onDestroy() {
        a0 supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.a aVarF = zk3.f(supportFragmentManager, supportFragmentManager);
        aVarF.n(this.e);
        aVarF.i(true, true);
        super.onDestroy();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
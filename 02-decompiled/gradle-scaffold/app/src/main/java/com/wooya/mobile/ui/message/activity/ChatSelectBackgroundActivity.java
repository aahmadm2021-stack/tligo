package com.wooya.mobile.ui.message.activity;

import com.wooya.mobile.R;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.im.set.ChatBgInfo;
import com.tongdaxing.xchat_core.im.set.ImChatSetBean;
import com.tongdaxing.xchat_core.roomdb.AppDatabase;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.bean.vip.VipDetailInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_framework.util.util.thread.CoroutineThread;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.wooya.mobile.ui.message.activity.ChatSelectBackgroundActivity;
import com.wooya.mobile.ui.message.adapter.ChatSelectBackgroundAdapter;
import com.wooya.mobile.ui.message.presenter.MessageSettingPresenter;
import com.wooya.mobile.ui.message.presenter.MessageSettingPresenter$getBgList$1;
import defpackage.a66;
import defpackage.fxd;
import io.reactivex.internal.observers.CallbackCompletableObserver;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;

@ev2(MessageSettingPresenter.class)
public final class ChatSelectBackgroundActivity extends BaseMvpListActivity<ChatSelectBackgroundAdapter, a66, MessageSettingPresenter> implements a66 {
    public static final /* synthetic */ int k = 0;
    public final ta7 i = a.a(LazyThreadSafetyMode.NONE, new p81(this, 12));
    public ChatBgInfo j;

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        return new ChatSelectBackgroundAdapter();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final RecyclerView.LayoutManager G1() {
        return new NoBugGridLayoutManager(this, 2);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void L1() {
        ((ChatSelectBackgroundAdapter) this.c).setOnItemClickListener(this);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void M1() {
        findViewById(R.id.tv_custom).setOnClickListener(new View.OnClickListener() { // from class: wx1
            public final void onClick(View view) {
                final String url;
                int i = ChatSelectBackgroundActivity.k;
                ChatSelectBackgroundActivity chatSelectBackgroundActivity = this.a;
                chatSelectBackgroundActivity.getDialogManager().p();
                final MessageSettingPresenter mvpPresenter = chatSelectBackgroundActivity.getMvpPresenter();
                final long jLongValue = ((Number) chatSelectBackgroundActivity.i.getValue()).longValue();
                ChatBgInfo chatBgInfo = chatSelectBackgroundActivity.j;
                int id = chatBgInfo != null ? chatBgInfo.getId() : 0;
                ChatBgInfo chatBgInfo2 = chatSelectBackgroundActivity.j;
                if (chatBgInfo2 == null || (url = chatBgInfo2.getUrl()) == null) {
                    url = UiStateKt.toastDefault;
                }
                mvpPresenter.getClass();
                fxd fxdVar = mvpPresenter.a;
                HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.message.presenter.MessageSettingPresenter$setBg$1
                    public final void onFailure(int i2, String str) {
                        MessageSettingPresenter messageSettingPresenter = mvpPresenter;
                        a66 a66Var = (a66) messageSettingPresenter.getMvpView();
                        if (a66Var != null) {
                            a66Var.dismissDialog();
                        }
                        a66 a66Var2 = (a66) messageSettingPresenter.getMvpView();
                        if (a66Var2 != null) {
                            a66Var2.toast(str);
                        }
                    }

                    public final void onSuccess(String str, Object obj) {
                        ImChatSetBean imChatSetBean = new ImChatSetBean();
                        imChatSetBean.setUid(jLongValue);
                        imChatSetBean.setImChatBg(url);
                        AppDatabase.Companion.getDatabase().imChatSetDao().saveInfo(imChatSetBean).d(CoroutineThread.getRxJavaIo()).b(new CallbackCompletableObserver(new i67(new hp7(28), 10), new bv2(0)));
                        MessageSettingPresenter messageSettingPresenter = mvpPresenter;
                        a66 a66Var = (a66) messageSettingPresenter.getMvpView();
                        if (a66Var != null) {
                            a66Var.dismissDialog();
                        }
                        a66 a66Var2 = (a66) messageSettingPresenter.getMvpView();
                        if (a66Var2 != null) {
                            a66Var2.toast(R.string.save_success);
                        }
                        a66 a66Var3 = (a66) messageSettingPresenter.getMvpView();
                        if (a66Var3 != null) {
                            a66Var3.finish();
                        }
                    }
                };
                Map defaultParams = fxdVar.getDefaultParams();
                defaultParams.put("picId", gs7.j(jLongValue, defaultParams, "queryUid", id));
                fxdVar.postRequest(UriProvider.chatBgUse(), defaultParams, httpRequestCallBack);
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        MessageSettingPresenter mvpPresenter = getMvpPresenter();
        long jLongValue = ((Number) this.i.getValue()).longValue();
        fxd fxdVar = mvpPresenter.a;
        MessageSettingPresenter$getBgList$1 messageSettingPresenter$getBgList$1 = new MessageSettingPresenter$getBgList$1(mvpPresenter);
        Map defaultParams = fxdVar.getDefaultParams();
        defaultParams.put("queryUid", String.valueOf(jLongValue));
        fxdVar.getRequest(UriProvider.chatBgList(), defaultParams, messageSettingPresenter$getBgList$1);
    }

    @Override // defpackage.a66
    public final void U1(List list) {
        Iterator it = list.iterator();
        int id = -1;
        while (it.hasNext()) {
            ChatBgInfo chatBgInfo = (ChatBgInfo) it.next();
            if (chatBgInfo.getUse() == 1) {
                id = chatBgInfo.getId();
            }
        }
        ((ChatSelectBackgroundAdapter) this.c).a = id;
        d1(list);
    }

    public final void back(View view) {
        getOnBackPressedDispatcher().c();
        super.back(view);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void m2() {
        MessageSettingPresenter mvpPresenter = getMvpPresenter();
        long jLongValue = ((Number) this.i.getValue()).longValue();
        fxd fxdVar = mvpPresenter.a;
        MessageSettingPresenter$getBgList$1 messageSettingPresenter$getBgList$1 = new MessageSettingPresenter$getBgList$1(mvpPresenter);
        Map defaultParams = fxdVar.getDefaultParams();
        defaultParams.put("queryUid", String.valueOf(jLongValue));
        fxdVar.getRequest(UriProvider.chatBgList(), defaultParams, messageSettingPresenter$getBgList$1);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final boolean o1() {
        return false;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ChatBgInfo chatBgInfo;
        VipDetailInfo vip;
        if (X0()) {
            return;
        }
        List data = ((ChatSelectBackgroundAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (chatBgInfo = (ChatBgInfo) data.get(i)) == null) {
            return;
        }
        int type = chatBgInfo.getType();
        if (3 <= type && type < 6) {
            CommonViewExtKt.setVisible(findViewById(R.id.tv_custom));
            ChatBgInfo chatBgInfo2 = this.j;
            if (chatBgInfo2 == null || chatBgInfo2.getId() != chatBgInfo.getId()) {
                this.j = chatBgInfo;
                ((ChatSelectBackgroundAdapter) this.c).m(chatBgInfo);
                return;
            } else {
                this.j = null;
                ((ChatSelectBackgroundAdapter) this.c).m(null);
                return;
            }
        }
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if (((cacheLoginUserInfo == null || (vip = cacheLoginUserInfo.getVip()) == null) ? 0 : vip.getVipGrade()) < chatBgInfo.getCondition()) {
            getDialogManager().l(getString(R.string.chat_to_vip_title, new Object[]{Integer.valueOf(chatBgInfo.getCondition())}), getString(R.string.become_vip), getString(R.string.cancel), true, new chf(this, 25));
            return;
        }
        CommonViewExtKt.setVisible(findViewById(R.id.tv_custom));
        ChatBgInfo chatBgInfo3 = this.j;
        if (chatBgInfo3 == null || chatBgInfo3.getId() != chatBgInfo.getId()) {
            this.j = chatBgInfo;
            ((ChatSelectBackgroundAdapter) this.c).m(chatBgInfo);
        } else {
            this.j = null;
            ((ChatSelectBackgroundAdapter) this.c).m(null);
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getString(R.string.chat_bg_title);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_chat_seelct_background;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
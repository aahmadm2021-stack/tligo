package com.wooya.mobile.ui.message.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.StringExtKt;
import com.tongdaxing.xchat_core.nim.bean.MessageSettingBean;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.activity.BaseMvpActivity;
import com.wooya.mobile.room.avroom.widget.msg.InputMessageFragment;
import com.wooya.mobile.ui.message.activity.MessageSettingActivity;
import com.wooya.mobile.ui.message.presenter.MessageSettingPresenter;
import defpackage.a66;
import defpackage.cg8;
import defpackage.fxd;
import defpackage.mf;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ev2(MessageSettingPresenter.class)
public final class MessageSettingActivity extends BaseMvpActivity<a66, MessageSettingPresenter> implements a66 {
    public static final /* synthetic */ int l = 0;
    public boolean c;
    public boolean d;
    public boolean e;
    public mf f;
    public MessageSettingBean g;
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();

    public final void L0(int i) {
        mf mfVar = this.f;
        if (mfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        mfVar.b.setImageResource(i == 0 ? R.mipmap.ic_message_set_select : R.drawable.ic_message_set_unselect);
        mf mfVar2 = this.f;
        if (mfVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        mfVar2.d.setImageResource(1 == i ? R.mipmap.ic_message_set_select : R.drawable.ic_message_set_unselect);
        mf mfVar3 = this.f;
        if (mfVar3 != null) {
            mfVar3.c.setImageResource(2 == i ? R.mipmap.ic_message_set_select : R.drawable.ic_message_set_unselect);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void finish() {
        setResult(-1, new Intent().putExtra("data", this.g));
        super/*android.app.Activity*/.finish();
    }

    @Override // defpackage.a66
    public final void getMessageSettingSuccess(MessageSettingBean messageSettingBean) {
        this.g = messageSettingBean;
        L0(messageSettingBean.getType());
        mf mfVar = this.f;
        if (mfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int i = 0;
        mfVar.i.setChecked(messageSettingBean.getQuickReplyStatus() == 1);
        mf mfVar2 = this.f;
        if (mfVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        mfVar2.h.setChecked(messageSettingBean.getAutoReplyStatus() == 1);
        mf mfVar3 = this.f;
        if (mfVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        mfVar3.j.setChecked(messageSettingBean.getThankReplyStatus() == 1);
        mf mfVar4 = this.f;
        if (mfVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        mfVar4.l.setText(StringExtKt.fixDirection(messageSettingBean.getAutoReplyContent(), this));
        ArrayList arrayList = this.h;
        arrayList.clear();
        List jsonList = JsonParser.parseJsonList(messageSettingBean.getQuickReplyContent(), String.class);
        if (jsonList != null) {
            int i2 = 0;
            for (Object obj : jsonList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    y42.n();
                    throw null;
                }
                String str = (String) obj;
                arrayList.add(str);
                if (i2 < 3) {
                    TextView textView = (TextView) this.j.get(i2);
                    CharSequence charSequenceFixDirection = StringExtKt.fixDirection(str, this);
                    if (charSequenceFixDirection == null) {
                        charSequenceFixDirection = UiStateKt.toastDefault;
                    }
                    textView.setText(charSequenceFixDirection);
                }
                i2 = i3;
            }
        }
        ArrayList arrayList2 = this.i;
        arrayList2.clear();
        List jsonList2 = JsonParser.parseJsonList(messageSettingBean.getThankReplyContent(), String.class);
        if (jsonList2 != null) {
            for (Object obj2 : jsonList2) {
                int i4 = i + 1;
                if (i < 0) {
                    y42.n();
                    throw null;
                }
                String str2 = (String) obj2;
                arrayList2.add(str2);
                if (i < 3) {
                    TextView textView2 = (TextView) this.k.get(i);
                    CharSequence charSequenceFixDirection2 = StringExtKt.fixDirection(str2, this);
                    if (charSequenceFixDirection2 == null) {
                        charSequenceFixDirection2 = UiStateKt.toastDefault;
                    }
                    textView2.setText(charSequenceFixDirection2);
                }
                i = i4;
            }
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        mf mfVarInflate = mf.inflate(getLayoutInflater());
        mfVarInflate.getClass();
        this.f = mfVarInflate;
        setContentView(mfVarInflate.a);
        mf mfVar = this.f;
        if (mfVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        back(mfVar.k);
        mf mfVar2 = this.f;
        if (mfVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        mfVar2.e.setOnClickListener(new View.OnClickListener() { // from class: ag8
            public final void onClick(View view) {
                MessageSettingActivity messageSettingActivity = this.a;
                MessageSettingBean messageSettingBean = messageSettingActivity.g;
                if (messageSettingBean != null) {
                    messageSettingBean.setType(0);
                }
                messageSettingActivity.L0(0);
            }
        });
        mf mfVar3 = this.f;
        if (mfVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        mfVar3.g.setOnClickListener(new View.OnClickListener() { // from class: dg8
            public final void onClick(View view) {
                MessageSettingActivity messageSettingActivity = this.a;
                MessageSettingBean messageSettingBean = messageSettingActivity.g;
                if (messageSettingBean != null) {
                    messageSettingBean.setType(1);
                }
                messageSettingActivity.L0(1);
            }
        });
        mf mfVar4 = this.f;
        if (mfVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        mfVar4.f.setOnClickListener(new View.OnClickListener() { // from class: eg8
            public final void onClick(View view) {
                MessageSettingActivity messageSettingActivity = this.a;
                MessageSettingBean messageSettingBean = messageSettingActivity.g;
                if (messageSettingBean != null) {
                    messageSettingBean.setType(2);
                }
                messageSettingActivity.L0(2);
            }
        });
        mf mfVar5 = this.f;
        if (mfVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        mfVar5.k.setOnRightBtnClickListener(new View.OnClickListener() { // from class: fg8
            public final void onClick(View view) {
                int i = MessageSettingActivity.l;
                MessageSettingActivity messageSettingActivity = this.a;
                messageSettingActivity.getDialogManager().m(messageSettingActivity.getString(R.string.gift_wall_edit_post_tips), true, new cg8(messageSettingActivity));
            }
        });
        mf mfVar6 = this.f;
        if (mfVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        final int i = 0;
        mfVar6.h.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: gg8
            public final /* synthetic */ MessageSettingActivity b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i2 = i;
                MessageSettingActivity messageSettingActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = MessageSettingActivity.l;
                        compoundButton.getClass();
                        mf mfVar7 = messageSettingActivity.f;
                        if (mfVar7 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar7.l, z);
                        MessageSettingBean messageSettingBean = messageSettingActivity.g;
                        if (messageSettingBean != null) {
                            messageSettingBean.setAutoReplyStatus(z ? 1 : 0);
                        }
                        messageSettingActivity.c = true;
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.AutoReply_Switch_1730);
                        return;
                    case 1:
                        int i4 = MessageSettingActivity.l;
                        compoundButton.getClass();
                        mf mfVar8 = messageSettingActivity.f;
                        if (mfVar8 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar8.m, z);
                        mf mfVar9 = messageSettingActivity.f;
                        if (mfVar9 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar9.n, z);
                        mf mfVar10 = messageSettingActivity.f;
                        if (mfVar10 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar10.o, z);
                        MessageSettingBean messageSettingBean2 = messageSettingActivity.g;
                        if (messageSettingBean2 != null) {
                            messageSettingBean2.setQuickReplyStatus(z ? 1 : 0);
                        }
                        messageSettingActivity.d = true;
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.QuickMsg_Switch_1730);
                        return;
                    default:
                        int i5 = MessageSettingActivity.l;
                        compoundButton.getClass();
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Thank_message_setting_click_switch_1740);
                        messageSettingActivity.e = true;
                        mf mfVar11 = messageSettingActivity.f;
                        if (mfVar11 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar11.p, z);
                        mf mfVar12 = messageSettingActivity.f;
                        if (mfVar12 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar12.q, z);
                        mf mfVar13 = messageSettingActivity.f;
                        if (mfVar13 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar13.r, z);
                        MessageSettingBean messageSettingBean3 = messageSettingActivity.g;
                        if (messageSettingBean3 != null) {
                            messageSettingBean3.setThankReplyStatus(z ? 1 : 0);
                            return;
                        }
                        return;
                }
            }
        });
        mf mfVar7 = this.f;
        if (mfVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        final int i2 = 1;
        mfVar7.i.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: gg8
            public final /* synthetic */ MessageSettingActivity b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i3 = i2;
                MessageSettingActivity messageSettingActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = MessageSettingActivity.l;
                        compoundButton.getClass();
                        mf mfVar8 = messageSettingActivity.f;
                        if (mfVar8 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar8.l, z);
                        MessageSettingBean messageSettingBean = messageSettingActivity.g;
                        if (messageSettingBean != null) {
                            messageSettingBean.setAutoReplyStatus(z ? 1 : 0);
                        }
                        messageSettingActivity.c = true;
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.AutoReply_Switch_1730);
                        return;
                    case 1:
                        int i5 = MessageSettingActivity.l;
                        compoundButton.getClass();
                        mf mfVar9 = messageSettingActivity.f;
                        if (mfVar9 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar9.m, z);
                        mf mfVar10 = messageSettingActivity.f;
                        if (mfVar10 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar10.n, z);
                        mf mfVar11 = messageSettingActivity.f;
                        if (mfVar11 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar11.o, z);
                        MessageSettingBean messageSettingBean2 = messageSettingActivity.g;
                        if (messageSettingBean2 != null) {
                            messageSettingBean2.setQuickReplyStatus(z ? 1 : 0);
                        }
                        messageSettingActivity.d = true;
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.QuickMsg_Switch_1730);
                        return;
                    default:
                        int i6 = MessageSettingActivity.l;
                        compoundButton.getClass();
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Thank_message_setting_click_switch_1740);
                        messageSettingActivity.e = true;
                        mf mfVar12 = messageSettingActivity.f;
                        if (mfVar12 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar12.p, z);
                        mf mfVar13 = messageSettingActivity.f;
                        if (mfVar13 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar13.q, z);
                        mf mfVar14 = messageSettingActivity.f;
                        if (mfVar14 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar14.r, z);
                        MessageSettingBean messageSettingBean3 = messageSettingActivity.g;
                        if (messageSettingBean3 != null) {
                            messageSettingBean3.setThankReplyStatus(z ? 1 : 0);
                            return;
                        }
                        return;
                }
            }
        });
        mf mfVar8 = this.f;
        if (mfVar8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        final int i3 = 2;
        mfVar8.j.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: gg8
            public final /* synthetic */ MessageSettingActivity b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i4 = i3;
                MessageSettingActivity messageSettingActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = MessageSettingActivity.l;
                        compoundButton.getClass();
                        mf mfVar9 = messageSettingActivity.f;
                        if (mfVar9 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar9.l, z);
                        MessageSettingBean messageSettingBean = messageSettingActivity.g;
                        if (messageSettingBean != null) {
                            messageSettingBean.setAutoReplyStatus(z ? 1 : 0);
                        }
                        messageSettingActivity.c = true;
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.AutoReply_Switch_1730);
                        return;
                    case 1:
                        int i6 = MessageSettingActivity.l;
                        compoundButton.getClass();
                        mf mfVar10 = messageSettingActivity.f;
                        if (mfVar10 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar10.m, z);
                        mf mfVar11 = messageSettingActivity.f;
                        if (mfVar11 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar11.n, z);
                        mf mfVar12 = messageSettingActivity.f;
                        if (mfVar12 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar12.o, z);
                        MessageSettingBean messageSettingBean2 = messageSettingActivity.g;
                        if (messageSettingBean2 != null) {
                            messageSettingBean2.setQuickReplyStatus(z ? 1 : 0);
                        }
                        messageSettingActivity.d = true;
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.QuickMsg_Switch_1730);
                        return;
                    default:
                        int i7 = MessageSettingActivity.l;
                        compoundButton.getClass();
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Thank_message_setting_click_switch_1740);
                        messageSettingActivity.e = true;
                        mf mfVar13 = messageSettingActivity.f;
                        if (mfVar13 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar13.p, z);
                        mf mfVar14 = messageSettingActivity.f;
                        if (mfVar14 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar14.q, z);
                        mf mfVar15 = messageSettingActivity.f;
                        if (mfVar15 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.visible(mfVar15.r, z);
                        MessageSettingBean messageSettingBean3 = messageSettingActivity.g;
                        if (messageSettingBean3 != null) {
                            messageSettingBean3.setThankReplyStatus(z ? 1 : 0);
                            return;
                        }
                        return;
                }
            }
        });
        mf mfVar9 = this.f;
        if (mfVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        DrawableTextView drawableTextView = mfVar9.m;
        ArrayList arrayList = this.j;
        arrayList.add(drawableTextView);
        mf mfVar10 = this.f;
        if (mfVar10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        arrayList.add(mfVar10.n);
        mf mfVar11 = this.f;
        if (mfVar11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        arrayList.add(mfVar11.o);
        mf mfVar12 = this.f;
        if (mfVar12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        DrawableTextView drawableTextView2 = mfVar12.p;
        ArrayList arrayList2 = this.k;
        arrayList2.add(drawableTextView2);
        mf mfVar13 = this.f;
        if (mfVar13 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        arrayList2.add(mfVar13.q);
        mf mfVar14 = this.f;
        if (mfVar14 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        arrayList2.add(mfVar14.r);
        final int i4 = 0;
        for (Object obj : arrayList) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                y42.n();
                throw null;
            }
            ((TextView) obj).setOnClickListener(new View.OnClickListener() { // from class: hg8
                public final void onClick(View view) {
                    int i6 = MessageSettingActivity.l;
                    int i7 = i4;
                    Bundle bundleH = ep.h(new Pair[]{new Pair("index", Integer.valueOf(i7))});
                    MessageSettingActivity messageSettingActivity = this.a;
                    String str = (String) CollectionsKt.N(i7, messageSettingActivity.h);
                    Bundle bundle2 = new Bundle();
                    bundle2.putBundle("data", bundleH);
                    bundle2.putString("text", str);
                    bundle2.putInt("maxLength", 50);
                    bundle2.putBoolean("showConfirm", true);
                    InputMessageFragment inputMessageFragment = new InputMessageFragment();
                    inputMessageFragment.setArguments(bundle2);
                    messageSettingActivity.showDialogFragment(inputMessageFragment);
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.QuickMsg_Edit_1730);
                }
            });
            i4 = i5;
        }
        for (Object obj2 : arrayList2) {
            int i6 = i + 1;
            if (i < 0) {
                y42.n();
                throw null;
            }
            ((TextView) obj2).setOnClickListener(new View.OnClickListener() { // from class: ig8
                public final void onClick(View view) {
                    int i7 = MessageSettingActivity.l;
                    int i8 = i;
                    Bundle bundleH = ep.h(new Pair[]{new Pair("index", Integer.valueOf(i8 + 3))});
                    MessageSettingActivity messageSettingActivity = this.a;
                    String str = (String) CollectionsKt.N(i8, messageSettingActivity.i);
                    Bundle bundle2 = new Bundle();
                    bundle2.putBundle("data", bundleH);
                    bundle2.putString("text", str);
                    bundle2.putInt("maxLength", 50);
                    bundle2.putBoolean("showConfirm", true);
                    InputMessageFragment inputMessageFragment = new InputMessageFragment();
                    inputMessageFragment.setArguments(bundle2);
                    messageSettingActivity.showDialogFragment(inputMessageFragment);
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Thank_message_setting_click_edit_1740);
                }
            });
            i = i6;
        }
        mf mfVar15 = this.f;
        if (mfVar15 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        mfVar15.l.setOnClickListener(new View.OnClickListener() { // from class: bg8
            public final void onClick(View view) {
                int i7 = MessageSettingActivity.l;
                Bundle bundleH = ep.h(new Pair[]{new Pair("index", -1)});
                MessageSettingActivity messageSettingActivity = this.a;
                MessageSettingBean messageSettingBean = messageSettingActivity.g;
                String autoReplyContent = messageSettingBean != null ? messageSettingBean.getAutoReplyContent() : null;
                Bundle bundle2 = new Bundle();
                bundle2.putBundle("data", bundleH);
                bundle2.putString("text", autoReplyContent);
                bundle2.putInt("maxLength", 50);
                bundle2.putBoolean("showConfirm", true);
                InputMessageFragment inputMessageFragment = new InputMessageFragment();
                inputMessageFragment.setArguments(bundle2);
                messageSettingActivity.showDialogFragment(inputMessageFragment);
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.AutoReply_Edit_1730);
            }
        });
        getSupportFragmentManager().g0("InputMessageFragment_RESULT", this, new cg8(this));
        final MessageSettingPresenter mvpPresenter = getMvpPresenter();
        fxd fxdVar = mvpPresenter.a;
        fxdVar.getRequest(UriProvider.userMsgRestrict(), fxdVar.getDefaultParams(), new HttpRequestCallBack<MessageSettingBean>() { // from class: com.wooya.mobile.ui.message.presenter.MessageSettingPresenter$getMessageSetting$1
            public final void onFailure(int i7, String str) {
                a66 a66Var = (a66) mvpPresenter.getMvpView();
                if (a66Var != null) {
                    a66Var.toast(str);
                }
            }

            public final void onSuccess(String str, Object obj3) {
                a66 a66Var;
                MessageSettingBean messageSettingBean = (MessageSettingBean) obj3;
                if (messageSettingBean == null || (a66Var = (a66) mvpPresenter.getMvpView()) == null) {
                    return;
                }
                a66Var.getMessageSettingSuccess(messageSettingBean);
            }
        });
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
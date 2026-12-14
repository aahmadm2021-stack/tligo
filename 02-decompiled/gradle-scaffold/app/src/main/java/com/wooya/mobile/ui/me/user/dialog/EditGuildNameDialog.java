package com.wooya.mobile.ui.me.user.dialog;

import android.R;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.rxnet.OkHttpManager;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.core.version.VersionsCore;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.dialog.EditGuildNameDialog;
import com.wooya.mobile.ui.widget.view.CenterStretchImageView;
import defpackage.qc4;
import defpackage.uk3;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 */
public final class EditGuildNameDialog extends BaseMvpDialogFragment<c66, MinePresenter> implements c66 {
    public uk3 i;
    public final ta7 j;
    public final ta7 k;
    public boolean l;
    public int m = -1;
    public final int[] n = {R.string.guild_edit_reason_s1, R.string.guild_edit_reason_s2, R.string.guild_edit_reason_s3, R.string.guild_edit_reason_s4};

    public EditGuildNameDialog() {
        final int i = 0;
        this.j = kotlin.a.b(new Function0(this) { // from class: pc4
            public final /* synthetic */ EditGuildNameDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String string;
                int i2 = i;
                EditGuildNameDialog editGuildNameDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = editGuildNameDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("id", 0L) : 0L);
                    default:
                        Bundle arguments2 = editGuildNameDialog.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("name")) == null) ? UiStateKt.toastDefault : string;
                }
            }
        });
        final int i2 = 1;
        this.k = kotlin.a.b(new Function0(this) { // from class: pc4
            public final /* synthetic */ EditGuildNameDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String string;
                int i3 = i2;
                EditGuildNameDialog editGuildNameDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = editGuildNameDialog.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("id", 0L) : 0L);
                    default:
                        Bundle arguments2 = editGuildNameDialog.getArguments();
                        return (arguments2 == null || (string = arguments2.getString("name")) == null) ? UiStateKt.toastDefault : string;
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0027  */
    /* JADX WARN: Code duplicated, block: B:17:0x002b  */
    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0073  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x0087  */
    /* JADX WARN: Code duplicated, block: B:40:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:51:0x00af  */
    public final void U6() {
        uk3 uk3Var;
        uk3 uk3Var2;
        uk3 uk3Var3;
        int i;
        uk3 uk3Var4;
        uk3 uk3Var5;
        uk3 uk3Var6;
        uk3 uk3Var7;
        if (!this.l || (i = this.m) < 0) {
            uk3Var = this.i;
            if (uk3Var != null) {
                Intrinsics.h("_binding");
                throw null;
            }
            uk3Var.c.changeGradientColor(new int[]{-527630, -527630});
            uk3Var2 = this.i;
            if (uk3Var2 != null) {
                Intrinsics.h("_binding");
                throw null;
            }
            uk3Var2.c.setTextColor(-5197648);
            uk3Var3 = this.i;
            if (uk3Var3 != null) {
                Intrinsics.h("_binding");
                throw null;
            }
            uk3Var3.c.setEnabled(false);
        } else if (i != 3) {
            uk3Var4 = this.i;
            if (uk3Var4 != null) {
                Intrinsics.h("_binding");
                throw null;
            }
            if (uk3Var4.e.getText().toString().length() > 0) {
                uk3Var5 = this.i;
                if (uk3Var5 != null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                uk3Var5.c.changeGradientColor(new int[]{-36270, -109986});
                uk3Var6 = this.i;
                if (uk3Var6 != null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                uk3Var6.c.setTextColor(-1);
                uk3Var7 = this.i;
                if (uk3Var7 != null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                uk3Var7.c.setEnabled(true);
            } else {
                uk3Var = this.i;
                if (uk3Var != null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                uk3Var.c.changeGradientColor(new int[]{-527630, -527630});
                uk3Var2 = this.i;
                if (uk3Var2 != null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                uk3Var2.c.setTextColor(-5197648);
                uk3Var3 = this.i;
                if (uk3Var3 != null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                uk3Var3.c.setEnabled(false);
            }
        } else {
            uk3 uk3Var8 = this.i;
            if (uk3Var8 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            if (uk3Var8.f.getText().toString().length() > 0) {
                uk3Var4 = this.i;
                if (uk3Var4 != null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                if (uk3Var4.e.getText().toString().length() > 0) {
                    uk3Var5 = this.i;
                    if (uk3Var5 != null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    uk3Var5.c.changeGradientColor(new int[]{-36270, -109986});
                    uk3Var6 = this.i;
                    if (uk3Var6 != null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    uk3Var6.c.setTextColor(-1);
                    uk3Var7 = this.i;
                    if (uk3Var7 != null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    uk3Var7.c.setEnabled(true);
                } else {
                    uk3Var = this.i;
                    if (uk3Var != null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    uk3Var.c.changeGradientColor(new int[]{-527630, -527630});
                    uk3Var2 = this.i;
                    if (uk3Var2 != null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    uk3Var2.c.setTextColor(-5197648);
                    uk3Var3 = this.i;
                    if (uk3Var3 != null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    uk3Var3.c.setEnabled(false);
                }
            } else {
                uk3Var = this.i;
                if (uk3Var != null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                uk3Var.c.changeGradientColor(new int[]{-527630, -527630});
                uk3Var2 = this.i;
                if (uk3Var2 != null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                uk3Var2.c.setTextColor(-5197648);
                uk3Var3 = this.i;
                if (uk3Var3 != null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                uk3Var3.c.setEnabled(false);
            }
        }
        uk3 uk3Var9 = this.i;
        if (uk3Var9 != null) {
            CommonViewExtKt.setGone(uk3Var9.r);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        uk3 uk3VarInflate = uk3.inflate(layoutInflater);
        uk3VarInflate.getClass();
        this.i = uk3VarInflate;
        if (uk3VarInflate == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ConstraintLayout constraintLayout = uk3VarInflate.a;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        dialog.getClass();
        Window window = dialog.getWindow();
        window.getClass();
        ViewGroup viewGroup2 = (ViewGroup) window.findViewById(R.id.content);
        View viewOnBindView = onBindView(layoutInflater, viewGroup2);
        if (viewOnBindView == null) {
            viewOnBindView = layoutInflater.inflate(0, viewGroup2, false);
        }
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        window.setGravity(17);
        return viewOnBindView;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        uk3 uk3Var = this.i;
        if (uk3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CenterStretchImageView centerStretchImageView = uk3Var.g;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(centerStretchImageView.getResources(), R.mipmap.ic_guild_name_edit_bg);
        centerStretchImageView.j = bitmapDecodeResource;
        int i = 0;
        centerStretchImageView.d(bitmapDecodeResource, false);
        uk3 uk3Var2 = this.i;
        if (uk3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uk3Var2.d.setText((String) this.k.getValue());
        uk3 uk3Var3 = this.i;
        if (uk3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uk3Var3.l.setOnClickListener(new View.OnClickListener() { // from class: kc4
            public final void onClick(View view2) {
                EditGuildNameDialog editGuildNameDialog = this.a;
                editGuildNameDialog.l = true;
                uk3 uk3Var4 = editGuildNameDialog.i;
                if (uk3Var4 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setVisible(uk3Var4.m);
                editGuildNameDialog.U6();
            }
        });
        uk3 uk3Var4 = this.i;
        if (uk3Var4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uk3Var4.m.setOnClickListener(new View.OnClickListener() { // from class: lc4
            public final void onClick(View view2) {
                EditGuildNameDialog editGuildNameDialog = this.a;
                editGuildNameDialog.l = false;
                uk3 uk3Var5 = editGuildNameDialog.i;
                if (uk3Var5 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setGone(uk3Var5.m);
                editGuildNameDialog.U6();
            }
        });
        uk3 uk3Var5 = this.i;
        if (uk3Var5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        ArrayList arrayListD = y42.d(new LinearLayout[]{uk3Var5.n, uk3Var5.o, uk3Var5.p, uk3Var5.q});
        ArrayList arrayList = new ArrayList(z42.o(arrayListD, 10));
        final int i2 = 0;
        for (Object obj : arrayListD) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                y42.n();
                throw null;
            }
            ((LinearLayout) obj).setOnClickListener(new View.OnClickListener() { // from class: mc4
                public final void onClick(View view2) {
                    EditGuildNameDialog editGuildNameDialog = this.a;
                    uk3 uk3Var6 = editGuildNameDialog.i;
                    if (uk3Var6 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    EditText editText = uk3Var6.f;
                    int i4 = i2;
                    CommonViewExtKt.visible(editText, i4 == 3);
                    editGuildNameDialog.m = i4;
                    uk3 uk3Var7 = editGuildNameDialog.i;
                    if (uk3Var7 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    uk3Var7.h.setImageResource(i4 == 0 ? R.mipmap.ic_guild_name_edit_select : R.mipmap.ic_guild_name_edit_normal);
                    uk3 uk3Var8 = editGuildNameDialog.i;
                    if (uk3Var8 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    uk3Var8.i.setImageResource(editGuildNameDialog.m == 1 ? R.mipmap.ic_guild_name_edit_select : R.mipmap.ic_guild_name_edit_normal);
                    uk3 uk3Var9 = editGuildNameDialog.i;
                    if (uk3Var9 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    uk3Var9.j.setImageResource(editGuildNameDialog.m == 2 ? R.mipmap.ic_guild_name_edit_select : R.mipmap.ic_guild_name_edit_normal);
                    uk3 uk3Var10 = editGuildNameDialog.i;
                    if (uk3Var10 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    uk3Var10.k.setImageResource(editGuildNameDialog.m == 3 ? R.mipmap.ic_guild_name_edit_select : R.mipmap.ic_guild_name_edit_normal);
                    editGuildNameDialog.U6();
                }
            });
            arrayList.add(Unit.a);
            i2 = i3;
        }
        uk3 uk3Var6 = this.i;
        if (uk3Var6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uk3Var6.f.addTextChangedListener(new qc4(this, i));
        uk3 uk3Var7 = this.i;
        if (uk3Var7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uk3Var7.e.addTextChangedListener(new qc4(this, 1));
        uk3 uk3Var8 = this.i;
        if (uk3Var8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uk3Var8.c.setOnClickListener(new View.OnClickListener() { // from class: nc4
            public final void onClick(View view2) {
                String string;
                EditGuildNameDialog editGuildNameDialog = this.a;
                if (editGuildNameDialog.m < 0) {
                    return;
                }
                uk3 uk3Var9 = editGuildNameDialog.i;
                if (uk3Var9 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                String string2 = uk3Var9.e.getText().toString();
                String sensitiveWordData = fo2.c(VersionsCore.class).getSensitiveWordData();
                if (StringUtils.isNotEmpty(sensitiveWordData)) {
                    sensitiveWordData.getClass();
                    if (new Regex(sensitiveWordData).matches(string2)) {
                        SingleToastUtil.showToast(R.string.new_guild_name_has_error);
                        return;
                    }
                }
                if (string2.length() > 30) {
                    SingleToastUtil.showToast(R.string.guild_name_max_length);
                    return;
                }
                jm3 dialogManager = editGuildNameDialog.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                final MinePresenter mvpPresenter = editGuildNameDialog.getMvpPresenter();
                if (mvpPresenter != null) {
                    uk3 uk3Var10 = editGuildNameDialog.i;
                    if (uk3Var10 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    String string3 = uk3Var10.d.getText().toString();
                    uk3 uk3Var11 = editGuildNameDialog.i;
                    if (uk3Var11 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    String string4 = uk3Var11.e.getText().toString();
                    if (editGuildNameDialog.m == 3) {
                        uk3 uk3Var12 = editGuildNameDialog.i;
                        if (uk3Var12 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        string = uk3Var12.f.getText().toString();
                    } else {
                        string = editGuildNameDialog.getResources().getString(editGuildNameDialog.n[editGuildNameDialog.m]);
                        string.getClass();
                    }
                    int i4 = editGuildNameDialog.m + 1;
                    long jLongValue = ((Number) editGuildNameDialog.j.getValue()).longValue();
                    ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
                    defaultParam.getClass();
                    defaultParam.put("ticket", zk3.c(fo2.c(IAuthCore.class), defaultParam, "uid", IAuthCore.class).getTicket().toString());
                    defaultParam.put("beforeName", string3);
                    defaultParam.put("afterName", string4);
                    defaultParam.put("reason", string);
                    defaultParam.put("reasonType", String.valueOf(i4));
                    defaultParam.put("unionId", String.valueOf(jLongValue));
                    OkHttpManager.Companion.getInstance().doPostRequest(UriProvider.unionUpdateName(), defaultParam, new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$unionUpdateName$1
                        public final void onFailure(int i5, String str) {
                            MinePresenter minePresenter = mvpPresenter;
                            if (((t3) minePresenter).mMvpView != null) {
                                c66 c66Var = ((t3) minePresenter).mMvpView;
                                c66Var.getClass();
                                c66Var.y3(str);
                            }
                        }

                        public final void onFinish() {
                            super.onFinish();
                            MinePresenter minePresenter = mvpPresenter;
                            if (((t3) minePresenter).mMvpView != null) {
                                c66 c66Var = ((t3) minePresenter).mMvpView;
                                c66Var.getClass();
                                c66Var.dismissDialog();
                            }
                        }

                        public final void onSuccess(String str, Object obj2) {
                            MinePresenter minePresenter = mvpPresenter;
                            if (((t3) minePresenter).mMvpView != null) {
                                c66 c66Var = ((t3) minePresenter).mMvpView;
                                c66Var.getClass();
                                c66Var.r4();
                            }
                        }
                    });
                }
            }
        });
        uk3 uk3Var9 = this.i;
        if (uk3Var9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        uk3Var9.b.setOnClickListener(new View.OnClickListener() { // from class: oc4
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
    }

    public final void r4() {
        getParentFragmentManager().f0(new Bundle(), "EditGuildNameDialog_RESULT");
        SingleToastUtil.showToast(R.string.update_success);
        dismiss();
    }

    public final void y3(String str) {
        uk3 uk3Var = this.i;
        if (uk3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(uk3Var.r);
        uk3 uk3Var2 = this.i;
        if (uk3Var2 != null) {
            uk3Var2.r.setText(str);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }
}
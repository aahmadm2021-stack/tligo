package com.wooya.mobile.ui.me.user.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.user.bean.cp.CpBase;
import com.tongdaxing.xchat_core.user.bean.cp.CpConfig;
import com.tongdaxing.xchat_core.user.bean.cp.CpHeadWear;
import com.tongdaxing.xchat_core.user.bean.cp.CpMedalInfo;
import com.tongdaxing.xchat_core.user.bean.cp.CpUser;
import com.tongdaxing.xchat_core.user.bean.cp.CpUserInfo;
import com.tongdaxing.xchat_core.user.bean.cp.UserCpInfoMain;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseCustomDialogFragment;
import com.wooya.mobile.ui.web.activity.CommonWebViewActivity;
import defpackage.dq2;
import defpackage.kl3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class CoupleCertificateDialog extends BaseCustomDialogFragment {
    public kl3 d;
    public UserInfo e;

    /* JADX WARN: Code duplicated, block: B:143:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:145:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:166:0x026c  */
    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void S6(View view) {
        kl3 kl3Var;
        Object objG;
        CpHeadWear cpHeadWearVO;
        CpHeadWear cpHeadWearVO2;
        CpUser userVO;
        CpUser userVO2;
        Bundle arguments = getArguments();
        this.e = arguments != null ? (UserInfo) arguments.getParcelable("userInfo") : null;
        AppCompatImageView appCompatImageViewFindViewById = view.findViewById(R.id.iv_couple_gift);
        if (appCompatImageViewFindViewById != null) {
            Bundle arguments2 = getArguments();
            com.tongdaxing.erban.libcommon.glide.a.q(appCompatImageViewFindViewById, arguments2 != null ? arguments2.getString("imgUrl") : null);
        }
        TextView textViewFindViewById = view.findViewById(R.id.tv_rule_content);
        if (textViewFindViewById != null) {
            Bundle arguments3 = getArguments();
            textViewFindViewById.setText(arguments3 != null ? arguments3.getString("text") : null);
        }
        DrawableTextView drawableTextViewFindViewById = view.findViewById(R.id.tv_confirm);
        int i = 0;
        if (drawableTextViewFindViewById != null) {
            CommonViewExtKt.setThrottleClickListener(drawableTextViewFindViewById, new dq2(this, i));
        }
        UserInfo userInfo = this.e;
        if (userInfo != null) {
            UserCpInfoMain userCpInfoVO = userInfo.getUserCpInfoVO();
            String strValueOf = "50+";
            if (userCpInfoVO != null) {
                CpUserInfo myUserVO = userCpInfoVO.getMyUserVO();
                String avatar = (myUserVO == null || (userVO2 = myUserVO.getUserVO()) == null) ? null : userVO2.getAvatar();
                kl3 kl3Var2 = this.d;
                if (kl3Var2 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                if (com.tongdaxing.erban.libcommon.glide.a.g(kl3Var2.e, avatar, true, 0, 4) == null) {
                    kl3 kl3Var3 = this.d;
                    if (kl3Var3 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    com.tongdaxing.erban.libcommon.glide.a.v(kl3Var3.e, R.mipmap.bg_user_info_couple_empty);
                }
                CpUserInfo cpUserVO = userCpInfoVO.getCpUserVO();
                String avatar2 = (cpUserVO == null || (userVO = cpUserVO.getUserVO()) == null) ? null : userVO.getAvatar();
                kl3 kl3Var4 = this.d;
                if (kl3Var4 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                if (com.tongdaxing.erban.libcommon.glide.a.g(kl3Var4.b, avatar2, true, 0, 4) == null) {
                    kl3 kl3Var5 = this.d;
                    if (kl3Var5 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    com.tongdaxing.erban.libcommon.glide.a.v(kl3Var5.b, R.mipmap.bg_user_info_couple_empty);
                }
                kl3 kl3Var6 = this.d;
                if (kl3Var6 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                a9b.d(kl3Var6.f, (String) null);
                kl3 kl3Var7 = this.d;
                if (kl3Var7 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                a9b.d(kl3Var7.c, (String) null);
                CpUserInfo myUserVO2 = userCpInfoVO.getMyUserVO();
                if (myUserVO2 != null && (cpHeadWearVO2 = myUserVO2.getCpHeadWearVO()) != null) {
                    String decryptVggUrl = cpHeadWearVO2.getDecryptVggUrl();
                    if (decryptVggUrl == null || decryptVggUrl.length() == 0) {
                        kl3 kl3Var8 = this.d;
                        if (kl3Var8 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        a9b.d(kl3Var8.f, (String) null);
                        kl3 kl3Var9 = this.d;
                        if (kl3Var9 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.setVisible(kl3Var9.f);
                        kl3 kl3Var10 = this.d;
                        if (kl3Var10 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        com.tongdaxing.erban.libcommon.glide.a.C(kl3Var10.f, cpHeadWearVO2.getPicUrl());
                    } else {
                        kl3 kl3Var11 = this.d;
                        if (kl3Var11 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        a9b.d(kl3Var11.f, cpHeadWearVO2.getDecryptVggUrl());
                    }
                }
                CpUserInfo cpUserVO2 = userCpInfoVO.getCpUserVO();
                if (cpUserVO2 != null && (cpHeadWearVO = cpUserVO2.getCpHeadWearVO()) != null) {
                    String decryptVggUrl2 = cpHeadWearVO.getDecryptVggUrl();
                    if (decryptVggUrl2 == null || decryptVggUrl2.length() == 0) {
                        kl3 kl3Var12 = this.d;
                        if (kl3Var12 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        a9b.d(kl3Var12.c, (String) null);
                        kl3 kl3Var13 = this.d;
                        if (kl3Var13 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.setVisible(kl3Var13.c);
                        kl3 kl3Var14 = this.d;
                        if (kl3Var14 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        com.tongdaxing.erban.libcommon.glide.a.C(kl3Var14.c, cpHeadWearVO.getPicUrl());
                    } else {
                        kl3 kl3Var15 = this.d;
                        if (kl3Var15 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        a9b.d(kl3Var15.c, cpHeadWearVO.getDecryptVggUrl());
                    }
                }
                CpMedalInfo cpMedalInfoVO = userCpInfoVO.getCpMedalInfoVO();
                if (cpMedalInfoVO == null) {
                    kl3Var = this.d;
                    if (kl3Var != null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    com.tongdaxing.erban.libcommon.glide.a.v(kl3Var.d, R.mipmap.ic_user_info_couple_decoration_heart);
                } else {
                    String decryptVggUrl3 = cpMedalInfoVO.getDecryptVggUrl();
                    if (decryptVggUrl3 == null || decryptVggUrl3.length() == 0) {
                        kl3 kl3Var16 = this.d;
                        if (kl3Var16 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        a9b.a(kl3Var16.d, (String) null);
                        kl3 kl3Var17 = this.d;
                        if (kl3Var17 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        CommonViewExtKt.setVisible(kl3Var17.d);
                        kl3 kl3Var18 = this.d;
                        if (kl3Var18 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        objG = com.tongdaxing.erban.libcommon.glide.a.g(kl3Var18.d, cpMedalInfoVO.getUrl(), false, 0, 6);
                    } else {
                        kl3 kl3Var19 = this.d;
                        if (kl3Var19 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        a9b.a(kl3Var19.d, cpMedalInfoVO.getDecryptVggUrl());
                        objG = Unit.a;
                    }
                    if (objG == null) {
                        kl3Var = this.d;
                        if (kl3Var != null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        com.tongdaxing.erban.libcommon.glide.a.v(kl3Var.d, R.mipmap.ic_user_info_couple_decoration_heart);
                    }
                }
                CpBase cpBaseVO = userCpInfoVO.getCpBaseVO();
                kl3 kl3Var20 = this.d;
                if (cpBaseVO != null) {
                    if (kl3Var20 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    TextView textView = kl3Var20.i;
                    if (cpBaseVO.getCpRank() != 0 && cpBaseVO.getCpRank() <= 50) {
                        strValueOf = String.valueOf(cpBaseVO.getCpRank());
                    }
                    textView.setText(getString(R.string.cp_rank, new Object[]{strValueOf}));
                    kl3 kl3Var21 = this.d;
                    if (kl3Var21 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    kl3Var21.h.setText(cpBaseVO.getCpTime() + getResources().getString(R.string.tian));
                } else {
                    if (kl3Var20 == null) {
                        Intrinsics.h("_binding");
                        throw null;
                    }
                    kl3Var20.i.setText(getString(R.string.cp_rank, new Object[]{"50+"}));
                }
            } else {
                kl3 kl3Var22 = this.d;
                if (kl3Var22 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                kl3Var22.i.setText(getString(R.string.cp_rank, new Object[]{"50+"}));
                kl3 kl3Var23 = this.d;
                if (kl3Var23 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                com.tongdaxing.erban.libcommon.glide.a.g(kl3Var23.e, userInfo.avatar, true, 0, 4);
                kl3 kl3Var24 = this.d;
                if (kl3Var24 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                com.tongdaxing.erban.libcommon.glide.a.v(kl3Var24.b, R.mipmap.bg_user_info_couple_empty);
                kl3 kl3Var25 = this.d;
                if (kl3Var25 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                a9b.d(kl3Var25.f, (String) null);
                kl3 kl3Var26 = this.d;
                if (kl3Var26 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                a9b.d(kl3Var26.c, (String) null);
                kl3 kl3Var27 = this.d;
                if (kl3Var27 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                com.tongdaxing.erban.libcommon.glide.a.v(kl3Var27.d, R.mipmap.ic_user_info_couple_decoration_heart);
            }
        }
        kl3 kl3Var28 = this.d;
        if (kl3Var28 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        kl3Var28.g.post(new r22(this, 8));
        kl3 kl3Var29 = this.d;
        if (kl3Var29 != null) {
            kl3Var29.i.setOnClickListener(new View.OnClickListener() { // from class: eq2
                public final void onClick(View view2) {
                    String h5Url;
                    String h5Url2;
                    CpConfig cpConfig = DemoCache.readCpConfig();
                    if (cpConfig == null || (h5Url = cpConfig.getH5Url()) == null || h5Url.length() <= 0) {
                        SingleToastUtil.showToast(R.string.cp_not_start);
                        return;
                    }
                    int i2 = CommonWebViewActivity.S;
                    Context contextRequireContext = this.a.requireContext();
                    contextRequireContext.getClass();
                    CpConfig cpConfig2 = DemoCache.readCpConfig();
                    if (cpConfig2 == null || (h5Url2 = cpConfig2.getH5Url()) == null) {
                        h5Url2 = UiStateKt.toastDefault;
                    }
                    f18.H0(contextRequireContext, h5Url2);
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        kl3 kl3VarBind = kl3.bind(layoutInflater.inflate(R.layout.dialog_layout_couple_certificate, viewGroup, false));
        kl3VarBind.getClass();
        this.d = kl3VarBind;
        FrameLayout frameLayout = kl3VarBind.a;
        frameLayout.getClass();
        return frameLayout;
    }

    public final void onDestroyView() {
        kl3 kl3Var = this.d;
        if (kl3Var == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SVGAExtKt.release(kl3Var.c);
        kl3 kl3Var2 = this.d;
        if (kl3Var2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SVGAExtKt.release(kl3Var2.f);
        kl3 kl3Var3 = this.d;
        if (kl3Var3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        SVGAExtKt.release(kl3Var3.d);
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment, com.wooya.mobile.base.fragment.BaseDialogFragment
    public final int setGravity() {
        return 17;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseCustomDialogFragment
    public final void setWindowLayout(Window window) {
        window.setLayout(-2, -2);
    }
}
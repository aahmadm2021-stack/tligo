package com.wooya.mobile.ui.dynamic.fragment;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.netease.nim.uikit.session.emoji.IEmoticonSelectedListener;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.dynamic.DynamicCommentBean;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailMediaBean;
import com.tongdaxing.xchat_core.dynamic.DynamicGiftUserBean;
import com.tongdaxing.xchat_core.dynamic.DynamicMediaBean;
import com.tongdaxing.xchat_core.dynamic.DynamicRecentTopicBean;
import com.tongdaxing.xchat_core.dynamic.DynamicShareRoomBean;
import com.tongdaxing.xchat_core.dynamic.DynamicUserActShareBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.family.FamilyShareDataBean;
import com.tongdaxing.xchat_core.room.face.DynamicFaceDialogDelegate;
import com.tongdaxing.xchat_core.room.face.FaceInfo;
import com.tongdaxing.xchat_core.room.face.IFaceCore;
import com.tongdaxing.xchat_core.room.face.NewFaceInfo;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import defpackage.d74;
import defpackage.dc5;
import defpackage.ik3;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ExpressionFragment extends Fragment implements DynamicFaceDialogDelegate, IEmoticonSelectedListener {
    public final ta7 a = kotlin.a.a(LazyThreadSafetyMode.NONE, new d74(15));
    public ik3 b;
    public DynamicInputFragment c;

    public final void dynamicFaceDialogDelegateOnUnzipSuccess() {
        ik3 ik3Var = this.b;
        if (ik3Var != null) {
            ik3Var.a.show(this);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ik3 ik3VarInflate = ik3.inflate(getLayoutInflater());
        ik3VarInflate.getClass();
        this.b = ik3VarInflate;
        return ik3VarInflate.getRoot();
    }

    public final void onEmojiSelected(String str) {
        DynamicInputFragment dynamicInputFragment = this.c;
        if (dynamicInputFragment != null) {
            dc5 dc5Var = dynamicInputFragment.c;
            if (dc5Var == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            Editable text = dc5Var.b.getText();
            boolean zB = Intrinsics.b(str, "/DEL");
            dc5 dc5Var2 = dynamicInputFragment.c;
            if (zB) {
                if (dc5Var2 != null) {
                    dc5Var2.b.dispatchKeyEvent(new KeyEvent(0, 67));
                    return;
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
            if (dc5Var2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            int selectionStart = dc5Var2.b.getSelectionStart();
            dc5 dc5Var3 = dynamicInputFragment.c;
            if (dc5Var3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            int selectionEnd = dc5Var3.b.getSelectionEnd();
            if (selectionStart < 0) {
                selectionStart = 0;
            }
            int i = selectionStart >= 0 ? selectionEnd : 0;
            if (text != null) {
                text.replace(selectionStart, i, str);
            }
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.UseNewEmoji_1730);
        }
    }

    public final void onFaceSelected(String str, NewFaceInfo newFaceInfo) {
        FaceInfo faceInfo;
        str.getClass();
        if (newFaceInfo != null) {
            FaceInfo faceInfo2 = newFaceInfo.getFaceInfo();
            ArrayList arrayList = null;
            if ((faceInfo2 != null ? faceInfo2.getResultCount() : 0) > 0 && (faceInfo = newFaceInfo.getFaceInfo()) != null) {
                int resultCount = faceInfo.getResultCount();
                int resultIndexStart = faceInfo.getResultIndexStart();
                int resultIndexEnd = faceInfo.getResultIndexEnd();
                ArrayList arrayList2 = new ArrayList();
                while (arrayList2.size() < resultCount) {
                    int iNextInt = ((Random) this.a.getValue()).nextInt((resultIndexEnd - resultIndexStart) + 1) + resultIndexStart;
                    if (faceInfo.getRepeat() != 0) {
                        arrayList2.add(Integer.valueOf(iNextInt));
                    } else if (!arrayList2.contains(Integer.valueOf(iNextInt))) {
                        arrayList2.add(Integer.valueOf(iNextInt));
                    }
                }
                arrayList = arrayList2;
            }
            final DynamicInputFragment dynamicInputFragment = this.c;
            if (dynamicInputFragment != null) {
                int id = newFaceInfo.getId();
                DynamicMediaBean dynamicMediaBean = new DynamicMediaBean((String) null, (String) null, (String) null, 0L, (String) null, 0, 0, 0, 255, (DefaultConstructorMarker) null);
                dynamicMediaBean.setId(id);
                dynamicMediaBean.setExtData(JsonParser.toJson(arrayList));
                final boolean zBooleanValue = ((Boolean) dynamicInputFragment.n.getValue()).booleanValue();
                dynamicInputFragment.getDialogManager().p();
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Comment_click_emoticon_package_v1_6_0_0);
                HttpRequestCallBack<DynamicCommentBean> httpRequestCallBack = new HttpRequestCallBack<DynamicCommentBean>() { // from class: com.wooya.mobile.ui.dynamic.fragment.DynamicInputFragment$sendFaceComment$callback$1
                    public final void onFailure(int i, String str2) {
                        if (dynamicInputFragment.isAdded()) {
                            SingleToastUtil.showToast(str2);
                        }
                    }

                    public final void onFinish() {
                        DynamicInputFragment dynamicInputFragment2 = dynamicInputFragment;
                        if (dynamicInputFragment2.isAdded()) {
                            dynamicInputFragment2.getDialogManager().b();
                        }
                    }

                    public final void onSuccess(String str2, Object obj) {
                        DynamicCommentBean dynamicCommentBean = (DynamicCommentBean) obj;
                        DynamicInputFragment dynamicInputFragment2 = dynamicInputFragment;
                        if (dynamicInputFragment2.isAdded()) {
                            if (dynamicCommentBean != null) {
                                if (zBooleanValue) {
                                    AppViewModel.Companion.get().addCommentCommentData(dynamicCommentBean);
                                } else {
                                    AppViewModel.Companion.get().addCommentData(dynamicCommentBean);
                                }
                            }
                            SingleToastUtil.showToast(dynamicInputFragment2.getString(R.string.dynamic_comment_success));
                            dynamicInputFragment2.dismiss();
                        }
                    }
                };
                DynamicDetailMediaBean dynamicDetailMediaBean = new DynamicDetailMediaBean((List) null, (List) null, (List) null, (List) null, (List) null, (List) null, (DynamicShareRoomBean) null, (DynamicGiftUserBean) null, (DynamicRecentTopicBean) null, (DynamicClubBean) null, (FamilyShareDataBean) null, (DynamicUserActShareBean) null, 0, 8191, (DefaultConstructorMarker) null);
                dynamicDetailMediaBean.setIconList(y42.j(new DynamicMediaBean[]{dynamicMediaBean}));
                String json = JsonParser.toJson(dynamicDetailMediaBean);
                g74 g74Var = dynamicInputFragment.d;
                if (zBooleanValue) {
                    g74Var.d(dynamicInputFragment.U6(), ((Number) dynamicInputFragment.l.getValue()).longValue(), UiStateKt.toastDefault, json, httpRequestCallBack);
                } else {
                    g74Var.e(dynamicInputFragment.U6(), UiStateKt.toastDefault, json, httpRequestCallBack);
                }
            }
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        fo2.b(this);
        fo2.c(IFaceCore.class).bindDelegate(this);
        ik3 ik3Var = this.b;
        if (ik3Var != null) {
            ik3Var.a.show(this);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onStickerSelected(String str, String str2) {
    }
}
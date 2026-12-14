package com.wooya.mobile.room.avroom.dialog.room;

import com.wooya.mobile.R;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.netease.nim.uikit.common.util.sys.ClipboardUtil;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.share.IShareCoreClient;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment;
import com.wooya.mobile.room.avroom.dialog.room.RoomShareScreenShotDialog;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import defpackage.ao3;
import defpackage.hrb;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class RoomShareScreenShotDialog extends BaseBottomSheetDialogFragment {
    public ao3 c;
    public final ta7 d;
    public final ta7 e;
    public final ta7 f;
    public final ta7 g;

    public RoomShareScreenShotDialog() {
        final int i = 0;
        this.d = kotlin.a.b(new Function0(this) { // from class: u2b
            public final /* synthetic */ RoomShareScreenShotDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String string;
                int i2 = i;
                RoomShareScreenShotDialog roomShareScreenShotDialog = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = roomShareScreenShotDialog.getArguments();
                        return (arguments == null || (string = arguments.getString("imgPath")) == null) ? UiStateKt.toastDefault : string;
                    case 1:
                        Bundle arguments2 = roomShareScreenShotDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("nick");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = roomShareScreenShotDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("uid") : 0L);
                    default:
                        Bundle arguments4 = roomShareScreenShotDialog.getArguments();
                        if (arguments4 != null) {
                            return Integer.valueOf(arguments4.getInt("roomType"));
                        }
                        return 0L;
                }
            }
        });
        final int i2 = 1;
        this.e = kotlin.a.b(new Function0(this) { // from class: u2b
            public final /* synthetic */ RoomShareScreenShotDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String string;
                int i3 = i2;
                RoomShareScreenShotDialog roomShareScreenShotDialog = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = roomShareScreenShotDialog.getArguments();
                        return (arguments == null || (string = arguments.getString("imgPath")) == null) ? UiStateKt.toastDefault : string;
                    case 1:
                        Bundle arguments2 = roomShareScreenShotDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("nick");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = roomShareScreenShotDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("uid") : 0L);
                    default:
                        Bundle arguments4 = roomShareScreenShotDialog.getArguments();
                        if (arguments4 != null) {
                            return Integer.valueOf(arguments4.getInt("roomType"));
                        }
                        return 0L;
                }
            }
        });
        final int i3 = 2;
        this.f = kotlin.a.b(new Function0(this) { // from class: u2b
            public final /* synthetic */ RoomShareScreenShotDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String string;
                int i4 = i3;
                RoomShareScreenShotDialog roomShareScreenShotDialog = this.b;
                switch (i4) {
                    case 0:
                        Bundle arguments = roomShareScreenShotDialog.getArguments();
                        return (arguments == null || (string = arguments.getString("imgPath")) == null) ? UiStateKt.toastDefault : string;
                    case 1:
                        Bundle arguments2 = roomShareScreenShotDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("nick");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = roomShareScreenShotDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("uid") : 0L);
                    default:
                        Bundle arguments4 = roomShareScreenShotDialog.getArguments();
                        if (arguments4 != null) {
                            return Integer.valueOf(arguments4.getInt("roomType"));
                        }
                        return 0L;
                }
            }
        });
        final int i4 = 3;
        this.g = kotlin.a.b(new Function0(this) { // from class: u2b
            public final /* synthetic */ RoomShareScreenShotDialog b;

            {
                this.b = this;
            }

            public final Object invoke() {
                String string;
                int i5 = i4;
                RoomShareScreenShotDialog roomShareScreenShotDialog = this.b;
                switch (i5) {
                    case 0:
                        Bundle arguments = roomShareScreenShotDialog.getArguments();
                        return (arguments == null || (string = arguments.getString("imgPath")) == null) ? UiStateKt.toastDefault : string;
                    case 1:
                        Bundle arguments2 = roomShareScreenShotDialog.getArguments();
                        if (arguments2 != null) {
                            return arguments2.getString("nick");
                        }
                        return null;
                    case 2:
                        Bundle arguments3 = roomShareScreenShotDialog.getArguments();
                        return Long.valueOf(arguments3 != null ? arguments3.getLong("uid") : 0L);
                    default:
                        Bundle arguments4 = roomShareScreenShotDialog.getArguments();
                        if (arguments4 != null) {
                            return Integer.valueOf(arguments4.getInt("roomType"));
                        }
                        return 0L;
                }
            }
        });
    }

    public final int getTheme() {
        return R.style.TransparentBottomSheetDialogTheme;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        View viewFindViewById;
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        Window window2 = dialog != null ? dialog.getWindow() : null;
        if (window2 != null) {
            window2.setLayout(-1, -2);
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null && (viewFindViewById = window.findViewById(R.id.design_bottom_sheet)) != null) {
            viewFindViewById.setBackgroundColor(0);
        }
        ao3 ao3VarBind = ao3.bind(layoutInflater.inflate(R.layout.dialog_share_room_screen, viewGroup, false));
        ao3VarBind.getClass();
        this.c = ao3VarBind;
        return ao3VarBind.a;
    }

    @Override // com.wooya.mobile.base.fragment.BaseBottomSheetDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ao3 ao3Var = this.c;
        if (ao3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ao3Var.d.setOnClickListener(new View.OnClickListener() { // from class: s2b
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        boolean zCanDynamicPost = AppGlobalVariable.INSTANCE.canDynamicPost();
        ao3 ao3Var2 = this.c;
        if (zCanDynamicPost) {
            if (ao3Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ao3Var2.g.setText(R.string.share_dynamic);
            ao3 ao3Var3 = this.c;
            if (ao3Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ao3Var3.b.setText(R.string.share_dynamic2);
            ao3 ao3Var4 = this.c;
            if (ao3Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ao3Var4.b.setIcon(requireContext().getDrawable(R.mipmap.ic_screen_shot_dialog_share));
            ao3 ao3Var5 = this.c;
            if (ao3Var5 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setGone(ao3Var5.h);
        } else {
            if (ao3Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ao3Var2.g.setText(R.string.share_url);
            ao3 ao3Var6 = this.c;
            if (ao3Var6 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ao3Var6.b.setText(R.string.dynamic_copy_comment);
            ao3 ao3Var7 = this.c;
            if (ao3Var7 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            ao3Var7.b.setIcon(requireContext().getDrawable(R.mipmap.ic_screen_shot_dialog_url));
            ao3 ao3Var8 = this.c;
            if (ao3Var8 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            CommonViewExtKt.setVisible(ao3Var8.h);
        }
        ao3 ao3Var9 = this.c;
        if (ao3Var9 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.q(ao3Var9.c, (String) this.d.getValue());
        final String str = UriProvider.JAVA_WEB_CDN_URL + IShareCoreClient.SHARE_SHORT_URL + ((Number) this.f.getValue()).longValue() + IShareCoreClient.SHARE_SHORT_TYPE + this.g.getValue() + IShareCoreClient.SHARE_SHORT_LANG + n0f.h;
        ta7 ta7Var = this.e;
        String strH = ric.h("@", (String) ta7Var.getValue(), " ");
        final String string = getString(R.string.dynamic_share_room_text, new Object[]{ric.h("@", (String) ta7Var.getValue(), " ")});
        string.getClass();
        int iJ = StringsKt.J(string, strH, 0, false, 6);
        int length = strH.length() + iJ;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-47290), iJ, length, 33);
        ao3 ao3Var10 = this.c;
        if (ao3Var10 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ao3Var10.f.setText(spannableStringBuilder);
        ao3 ao3Var11 = this.c;
        if (ao3Var11 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ao3Var11.h.setText(str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hrb(0, "FaceBook", R.mipmap.ic_overseas_fb));
        arrayList.add(new hrb(1, "Line", R.mipmap.ic_overseas_line));
        arrayList.add(new hrb(2, "WhatsApp", R.mipmap.ic_overseas_whatsapp));
        ao3 ao3Var12 = this.c;
        if (ao3Var12 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ao3Var12.e.setLayoutManager(new GridLayoutManager(getContext(), 4));
        ao3 ao3Var13 = this.c;
        if (ao3Var13 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView recyclerView = ao3Var13.e;
        BaseQuickAdapter<hrb, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<hrb, BaseViewHolder>(arrayList) { // from class: com.wooya.mobile.room.avroom.dialog.room.RoomShareScreenShotDialog.onViewCreated.2
            public final void convert(BaseViewHolder baseViewHolder, Object obj) {
                hrb hrbVar = (hrb) obj;
                baseViewHolder.getClass();
                if (hrbVar == null) {
                    return;
                }
                baseViewHolder.setText(R.id.tv, hrbVar.b);
                TextView view2 = baseViewHolder.getView(R.id.tv);
                Context context = this.getContext();
                view2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, context != null ? context.getDrawable(hrbVar.c) : null, (Drawable) null, (Drawable) null);
            }
        };
        baseQuickAdapter.setOnItemClickListener(new sq8(15, arrayList, this));
        recyclerView.setAdapter(baseQuickAdapter);
        ao3 ao3Var14 = this.c;
        if (ao3Var14 != null) {
            ao3Var14.b.setOnClickListener(new View.OnClickListener() { // from class: t2b
                public final void onClick(View view2) {
                    boolean zCanDynamicPost2 = AppGlobalVariable.INSTANCE.canDynamicPost();
                    RoomShareScreenShotDialog roomShareScreenShotDialog = this.a;
                    if (!zCanDynamicPost2) {
                        ClipboardUtil.clipboardCopyText(roomShareScreenShotDialog.requireContext(), string + "\n" + str);
                        SingleToastUtil.showToast(R.string.message_view_copy_success);
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Screenshot_sharing_Copy_sharing_link_v1630);
                        return;
                    }
                    int i = DynamicCreateActivity.J;
                    Context contextRequireContext = roomShareScreenShotDialog.requireContext();
                    contextRequireContext.getClass();
                    String str2 = (String) roomShareScreenShotDialog.d.getValue();
                    long jLongValue = ((Number) roomShareScreenShotDialog.f.getValue()).longValue();
                    String str3 = (String) roomShareScreenShotDialog.e.getValue();
                    if (str3 == null) {
                        str3 = UiStateKt.toastDefault;
                    }
                    str2.getClass();
                    Intent intentPutExtra = new Intent(contextRequireContext, DynamicCreateActivity.class).putExtra("initAtUserList", jLongValue > 0 ? b.e(new Pair[]{new Pair(Long.valueOf(jLongValue), str3)}) : null).putExtra("initImageUrl", new String[]{str2}).putExtra("initContent", BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_share_room_text, new Object[]{ric.h("@", str3, " ")})).putExtra("isShare", true).putExtra("isSketch", false);
                    intentPutExtra.getClass();
                    roomShareScreenShotDialog.startActivity(intentPutExtra);
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Screenshot_sharing_Click_to_share_to_the_dynamic_square_v1630);
                    roomShareScreenShotDialog.dismiss();
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}
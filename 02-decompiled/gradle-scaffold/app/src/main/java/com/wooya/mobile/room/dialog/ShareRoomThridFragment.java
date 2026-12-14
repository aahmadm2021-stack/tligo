package com.wooya.mobile.room.dialog;

import com.wooya.mobile.R;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.juxiao.androidx.international.share.PlatformName;
import com.netease.nim.uikit.common.util.sys.ClipboardUtil;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.dynamic.DynamicShareRoomBean;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.share.IShareCoreClient;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.wooya.mobile.ui.dynamic.activity.DynamicCreateActivity;
import defpackage.co3;
import defpackage.hrb;
import defpackage.x34;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class ShareRoomThridFragment extends Fragment {
    public co3 a;

    public final void R6() {
        ShareRoomTabDialog parentFragment = getParentFragment();
        ShareRoomTabDialog shareRoomTabDialog = parentFragment instanceof ShareRoomTabDialog ? parentFragment : null;
        if (shareRoomTabDialog != null) {
            shareRoomTabDialog.dismiss();
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        co3 co3VarBind = co3.bind(layoutInflater.inflate(R.layout.dialog_share_room_thrid, viewGroup, false));
        co3VarBind.getClass();
        this.a = co3VarBind;
        return co3VarBind.a;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            co3 co3Var = this.a;
            if (co3Var == null) {
                Intrinsics.h("binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.g(co3Var.c, currentRoomInfo.getAvatar(), false, 0, 6);
            final String str = UriProvider.JAVA_WEB_CDN_URL + IShareCoreClient.SHARE_SHORT_URL + currentRoomInfo.getUid() + IShareCoreClient.SHARE_SHORT_TYPE + currentRoomInfo.getRoomType() + IShareCoreClient.SHARE_SHORT_LANG + n0f.h;
            String strH = ric.h("@", currentRoomInfo.getNick(), " ");
            final String string = getString(R.string.dynamic_share_room_text, new Object[]{ric.h("@", currentRoomInfo.getNick(), " ")});
            string.getClass();
            int iJ = StringsKt.J(string, strH, 0, false, 6);
            int length = strH.length() + iJ;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-47290), iJ, length, 33);
            co3 co3Var2 = this.a;
            if (co3Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            co3Var2.e.setText(spannableStringBuilder);
            co3 co3Var3 = this.a;
            if (co3Var3 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            co3Var3.f.setText(str);
            co3 co3Var4 = this.a;
            if (co3Var4 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            co3Var4.b.setOnClickListener(new View.OnClickListener() { // from class: zrb
                public final void onClick(View view2) {
                    ClipboardUtil.clipboardCopyText(this.a.requireContext(), string + "\n" + str);
                    SingleToastUtil.showToast(R.string.message_view_copy_success);
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Copy_Link_v1630);
                }
            });
        }
        final ArrayList arrayList = new ArrayList();
        arrayList.add(new hrb(0, "FaceBook", R.mipmap.ic_overseas_fb));
        arrayList.add(new hrb(1, "Line", R.mipmap.ic_overseas_line));
        arrayList.add(new hrb(2, "WhatsApp", R.mipmap.ic_overseas_whatsapp));
        if (AppGlobalVariable.INSTANCE.canDynamicPost()) {
            String string2 = requireContext().getString(R.string.dynamic2);
            string2.getClass();
            arrayList.add(new hrb(5, string2, R.mipmap.ic_share_to_my_dynamic));
        }
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        if ((cacheLoginUserInfo != null ? cacheLoginUserInfo.getFamilyTeamId() : 0L) > 0) {
            String string3 = requireContext().getString(R.string.menu_family);
            string3.getClass();
            arrayList.add(new hrb(7, string3, R.mipmap.ic_share_to_my_family));
        }
        co3 co3Var5 = this.a;
        if (co3Var5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        co3Var5.d.setLayoutManager(new GridLayoutManager(getContext(), 4));
        co3 co3Var6 = this.a;
        if (co3Var6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        RecyclerView recyclerView = co3Var6.d;
        BaseQuickAdapter<hrb, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<hrb, BaseViewHolder>(arrayList) { // from class: com.wooya.mobile.room.dialog.ShareRoomThridFragment.onViewCreated.2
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
        baseQuickAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.wooya.mobile.room.dialog.a
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter2, View view2, int i) {
                String nick;
                RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
                if (currentRoomInfo2 == null) {
                    return;
                }
                int i2 = ((hrb) arrayList.get(i)).a;
                ShareRoomThridFragment shareRoomThridFragment = this;
                if (i2 == 0) {
                    com.juxiao.androidx.international.share.a.e.getClass();
                    dw9.l().c(PlatformName.Facebook);
                    fo2.c(IShareCore.class).shareRoom(shareRoomThridFragment, currentRoomInfo2.getUid(), currentRoomInfo2.getType());
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_share_on_Facebook_v1630);
                    shareRoomThridFragment.R6();
                    return;
                }
                if (i2 == 1) {
                    com.juxiao.androidx.international.share.a.e.getClass();
                    dw9.l().c(PlatformName.Line);
                    fo2.c(IShareCore.class).shareRoom(shareRoomThridFragment, currentRoomInfo2.getUid(), currentRoomInfo2.getType());
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_Line_to_share_v1630);
                    shareRoomThridFragment.R6();
                    return;
                }
                if (i2 == 2) {
                    com.juxiao.androidx.international.share.a.e.getClass();
                    dw9.l().c(PlatformName.WhatsApp);
                    fo2.c(IShareCore.class).shareRoom(shareRoomThridFragment, currentRoomInfo2.getUid(), currentRoomInfo2.getType());
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_share_via_WhatsApp_v1630);
                    shareRoomThridFragment.R6();
                    return;
                }
                if (i2 != 5) {
                    if (i2 == 7) {
                        CoroutineScopeExtKt.launchIo$default(c.a(shareRoomThridFragment), (dp2) null, new ShareRoomThridFragment$getFamilyInfo$1(shareRoomThridFragment, null), 1, (Object) null);
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Room_Click_share_Family);
                        return;
                    }
                    return;
                }
                RoomInfo currentRoomInfo3 = AvRoomDataManager.get().getCurrentRoomInfo();
                if (currentRoomInfo3 == null) {
                    return;
                }
                Context contextRequireContext = shareRoomThridFragment.requireContext();
                int i3 = DynamicCreateActivity.J;
                Context contextRequireContext2 = shareRoomThridFragment.requireContext();
                contextRequireContext2.getClass();
                long roomId = currentRoomInfo3.getRoomId();
                String avatar = currentRoomInfo3.getAvatar();
                String title = currentRoomInfo3.getTitle();
                long uid = currentRoomInfo3.getUid();
                String nick2 = currentRoomInfo3.getNick();
                int onlineNum = currentRoomInfo3.getOnlineNum();
                RoomQueueInfo roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(-1);
                DynamicShareRoomBean dynamicShareRoomBean = new DynamicShareRoomBean((roomQueueMemberInfoByMicPosition != null ? roomQueueMemberInfoByMicPosition.mChatRoomMember : null) != null, onlineNum, roomId, uid, nick2, avatar, title, 0, 128, (DefaultConstructorMarker) null);
                UserInfo userInfo = new UserInfo();
                IMChatRoomMember roomUser = AvRoomDataManager.get().getRoomUser();
                userInfo.uid = roomUser != null ? roomUser.getLongAccount() : 0L;
                IMChatRoomMember roomUser2 = AvRoomDataManager.get().getRoomUser();
                if (roomUser2 == null || (nick = roomUser2.getNick()) == null) {
                    nick = UiStateKt.toastDefault;
                }
                userInfo.nick = nick;
                Unit unit = Unit.a;
                contextRequireContext.startActivity(x34.b(contextRequireContext2, dynamicShareRoomBean, userInfo));
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_the_dynamic_square_to_share_v1630);
                shareRoomThridFragment.R6();
            }
        });
        recyclerView.setAdapter(baseQuickAdapter);
    }
}
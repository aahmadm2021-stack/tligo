package com.wooya.mobile.room.avroom.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import com.jph.takephoto.app.TakePhotoMvpActivity;
import com.jph.takephoto.compress.CompressConfig;
import com.jph.takephoto.model.CropOptions;
import com.jph.takephoto.model.TResult;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.room.bean.level.RoomCardEditInfoBean;
import com.tongdaxing.xchat_core.room.bean.level.RoomLevelConfigBean;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomSettingView;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.wooya.mobile.room.avroom.activity.RoomCardSettingsActivity;
import com.wooya.mobile.room.avroom.activity.RoomManagerListActivity;
import defpackage.kh;
import defpackage.ki8;
import defpackage.kva;
import defpackage.ova;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

@ev2(RoomSettingsPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 * Domain Role Signals: RoomManagerListActivity
 */
public final class RoomCardSettingsActivity extends TakePhotoMvpActivity<IRoomSettingView, RoomSettingsPresenter> implements IRoomSettingView, ki8 {
    public static final /* synthetic */ int i = 0;
    public kh c;
    public String d;
    public String e;
    public String f;
    public long g;
    public RoomCardEditInfoBean h;

    public final boolean X0() {
        RoomCardEditInfoBean roomCardEditInfoBean = this.h;
        if (roomCardEditInfoBean == null) {
            return true;
        }
        if (Intrinsics.b(roomCardEditInfoBean != null ? roomCardEditInfoBean.getAvatar() : null, this.e)) {
            RoomCardEditInfoBean roomCardEditInfoBean2 = this.h;
            if (Intrinsics.b(roomCardEditInfoBean2 != null ? roomCardEditInfoBean2.getTitle() : null, this.d)) {
                RoomCardEditInfoBean roomCardEditInfoBean3 = this.h;
                if (Intrinsics.b(roomCardEditInfoBean3 != null ? roomCardEditInfoBean3.getPublicity() : null, this.f)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void b1() {
        RoomCardEditInfoBean roomCardEditInfoBean = this.h;
        if (!Intrinsics.b(roomCardEditInfoBean != null ? roomCardEditInfoBean.getAvatar() : null, this.e)) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_edit_room_cover_1510);
        }
        RoomCardEditInfoBean roomCardEditInfoBean2 = this.h;
        if (!Intrinsics.b(roomCardEditInfoBean2 != null ? roomCardEditInfoBean2.getTitle() : null, this.d)) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_edit_room_theme_1510);
        }
        RoomCardEditInfoBean roomCardEditInfoBean3 = this.h;
        if (!Intrinsics.b(roomCardEditInfoBean3 != null ? roomCardEditInfoBean3.getPublicity() : null, this.f)) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_edit_room_announcement_1510);
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager != null) {
            dialogManager.p();
        }
        RoomSettingsPresenter mvpPresenter = getMvpPresenter();
        kh khVar = this.c;
        if (khVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        String strP = d.p(String.valueOf(khVar.i.getText()), "\n", UiStateKt.toastDefault);
        String str = this.e;
        kh khVar2 = this.c;
        if (khVar2 != null) {
            mvpPresenter.updateRoomCardInfo(strP, str, String.valueOf(khVar2.a.getText()));
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void d1(boolean z) {
        Uri uriFromFile = Uri.fromFile(getTakePhotoTempFile());
        getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), z);
        if (z) {
            getTakePhotoImpl().onPickFromGalleryWithCrop(uriFromFile, new CropOptions.Builder().setWithOwnCrop(true).create());
        } else {
            getTakePhotoImpl().onPickFromCaptureWithCrop(uriFromFile, new CropOptions.Builder().setWithOwnCrop(true).create());
        }
    }

    public final boolean handleBack() {
        if (!X0()) {
            return super/*com.wooya.mobile.base.activity.BaseMvpActivity*/.handleBack();
        }
        jm3 dialogManager = getDialogManager();
        if (dialogManager == null) {
            return true;
        }
        dialogManager.l(getString(R.string.room_card_save_tip), getString(R.string.save), getString(R.string.cancel), true, new n49(this, 17));
        return true;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kh khVarInflate = kh.inflate(getLayoutInflater());
        khVarInflate.getClass();
        this.c = khVarInflate;
        setContentView(khVarInflate.getRoot());
        this.g = getIntent().getLongExtra("roomId", 0L);
        getMvpPresenter().queryRoomCardInfo(this.g);
        kh khVar = this.c;
        if (khVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        khVar.h.setOnClickListener(new View.OnClickListener() { // from class: jva
            public final void onClick(View view) {
                int i2 = RoomCardSettingsActivity.i;
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_on_room_manager_1510);
                RoomCardSettingsActivity roomCardSettingsActivity = this.a;
                roomCardSettingsActivity.startActivity(new Intent(roomCardSettingsActivity, RoomManagerListActivity.class));
            }
        });
        kh khVar2 = this.c;
        if (khVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        int i2 = 0;
        khVar2.j.setOnRightTitleClickListener(new kva(this, i2));
        kh khVar3 = this.c;
        if (khVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        khVar3.j.setOnBackBtnListener(new View.OnClickListener() { // from class: lva
            public final void onClick(View view) {
                int i3 = RoomCardSettingsActivity.i;
                RoomCardSettingsActivity roomCardSettingsActivity = this.a;
                if (!roomCardSettingsActivity.X0()) {
                    roomCardSettingsActivity.finish();
                    return;
                }
                jm3 dialogManager = roomCardSettingsActivity.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.l(roomCardSettingsActivity.getString(R.string.room_card_save_tip), roomCardSettingsActivity.getString(R.string.save), roomCardSettingsActivity.getString(R.string.cancel), true, new n49(roomCardSettingsActivity, 17));
                }
            }
        });
        kh khVar4 = this.c;
        if (khVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = khVar4.i;
        appCompatEditText.getClass();
        appCompatEditText.addTextChangedListener(new ova(this, i2));
        kh khVar5 = this.c;
        if (khVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = khVar5.a;
        appCompatEditText2.getClass();
        appCompatEditText2.addTextChangedListener(new ova(this, 1));
        kh khVar6 = this.c;
        if (khVar6 != null) {
            khVar6.g.setOnClickListener(new View.OnClickListener() { // from class: mva
                public final void onClick(View view) {
                    int i3 = RoomCardSettingsActivity.i;
                    ArrayList arrayList = new ArrayList(2);
                    RoomCardSettingsActivity roomCardSettingsActivity = this.a;
                    arrayList.add(new te1(roomCardSettingsActivity.getString(R.string.take_pic_upload), new kva(roomCardSettingsActivity, 1)));
                    arrayList.add(new te1(roomCardSettingsActivity.getString(R.string.local_album), new kva(roomCardSettingsActivity, 2)));
                    roomCardSettingsActivity.getDialogManager().h(arrayList, new te1(roomCardSettingsActivity.getString(R.string.cancel), new mz9(19)));
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onResume() {
        super/*com.wooya.mobile.base.activity.BaseMvpActivity*/.onResume();
        getMvpPresenter().queryManagerList();
        if (isDestroyed() || isFinishing()) {
            hideIME();
        }
    }

    @Override // com.tongdaxing.xchat_core.room.view.IRoomSettingView
    public final void onRoomCardInfoSuccess(RoomCardEditInfoBean roomCardEditInfoBean) {
        String pic;
        if (roomCardEditInfoBean == null) {
            return;
        }
        this.h = roomCardEditInfoBean;
        this.e = roomCardEditInfoBean.getAvatar();
        RoomCardEditInfoBean roomCardEditInfoBean2 = this.h;
        this.d = roomCardEditInfoBean2 != null ? roomCardEditInfoBean2.getTitle() : null;
        RoomCardEditInfoBean roomCardEditInfoBean3 = this.h;
        this.f = roomCardEditInfoBean3 != null ? roomCardEditInfoBean3.getPublicity() : null;
        if (!TextUtils.isEmpty(roomCardEditInfoBean.getTitle())) {
            kh khVar = this.c;
            if (khVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            khVar.i.setText(roomCardEditInfoBean.getTitle());
            kh khVar2 = this.c;
            if (khVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            TextView textView = khVar2.k;
            String title = roomCardEditInfoBean.getTitle();
            textView.setText(Math.min(title != null ? title.length() : 0, 15) + "/30");
        }
        kh khVar3 = this.c;
        if (khVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.a.q(khVar3.b, roomCardEditInfoBean.getAvatar());
        if (!TextUtils.isEmpty(roomCardEditInfoBean.getPublicity())) {
            kh khVar4 = this.c;
            if (khVar4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            khVar4.a.setText(roomCardEditInfoBean.getPublicity());
            kh khVar5 = this.c;
            if (khVar5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            TextView textView2 = khVar5.l;
            String publicity = roomCardEditInfoBean.getPublicity();
            textView2.setText((publicity != null ? publicity.length() : 0) + "/300");
        }
        kh khVar6 = this.c;
        if (khVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = khVar6.c;
        RoomLevelConfigBean roomLevelUpConfig = AppGlobalVariable.INSTANCE.getRoomLevelUpConfig(roomCardEditInfoBean.getRoomLv());
        if (roomLevelUpConfig == null || (pic = roomLevelUpConfig.getPic()) == null) {
            pic = UiStateKt.toastDefault;
        }
        com.tongdaxing.erban.libcommon.glide.a.q(appCompatImageView, pic);
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2) {
        str.getClass();
        getDialogManager().b();
        this.e = str;
        kh khVar = this.c;
        if (khVar != null) {
            com.tongdaxing.erban.libcommon.glide.a.q(khVar.b, str);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str) {
        toast(getString(R.string.upload_failed));
        getDialogManager().b();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    /* JADX WARN: Code duplicated, block: B:19:0x0035  */
    /* JADX WARN: Code duplicated, block: B:34:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b6  */
    @Override // com.tongdaxing.xchat_core.room.view.IRoomSettingView
    public final void queryManagerListSuccess(List list) {
        kh khVar;
        kh khVar2;
        IMChatRoomMember iMChatRoomMember;
        IMChatRoomMember iMChatRoomMember2;
        IMChatRoomMember iMChatRoomMember3;
        if (list == null || (iMChatRoomMember3 = (IMChatRoomMember) CollectionsKt.N(0, list)) == null) {
            khVar = this.c;
            if (khVar != null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(khVar.d);
            Unit unit = Unit.a;
        } else {
            kh khVar3 = this.c;
            if (khVar3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(khVar3.d);
            kh khVar4 = this.c;
            if (khVar4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            if (com.tongdaxing.erban.libcommon.glide.a.g(khVar4.d, iMChatRoomMember3.getAvatar(), false, 0, 6) == null) {
                khVar = this.c;
                if (khVar != null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setGone(khVar.d);
                Unit unit2 = Unit.a;
            }
        }
        if (list == null || (iMChatRoomMember2 = (IMChatRoomMember) CollectionsKt.N(1, list)) == null) {
            khVar2 = this.c;
            if (khVar2 != null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setGone(khVar2.e);
            Unit unit3 = Unit.a;
        } else {
            kh khVar5 = this.c;
            if (khVar5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(khVar5.e);
            kh khVar6 = this.c;
            if (khVar6 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            if (com.tongdaxing.erban.libcommon.glide.a.g(khVar6.e, iMChatRoomMember2.getAvatar(), false, 0, 6) == null) {
                khVar2 = this.c;
                if (khVar2 != null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                CommonViewExtKt.setGone(khVar2.e);
                Unit unit4 = Unit.a;
            }
        }
        if (list != null && (iMChatRoomMember = (IMChatRoomMember) CollectionsKt.N(2, list)) != null) {
            kh khVar7 = this.c;
            if (khVar7 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.setVisible(khVar7.f);
            kh khVar8 = this.c;
            if (khVar8 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            if (com.tongdaxing.erban.libcommon.glide.a.g(khVar8.f, iMChatRoomMember.getAvatar(), false, 0, 6) != null) {
                return;
            }
        }
        kh khVar9 = this.c;
        if (khVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setGone(khVar9.f);
        Unit unit5 = Unit.a;
    }

    public final void takeSuccess(TResult tResult) {
        if (tResult != null) {
            if (tResult.getImage() == null || !StringUtils.isNotEmpty(tResult.getImage().getCompressPath())) {
                tResult = null;
            }
            if (tResult != null) {
                String compressPath = tResult.getImage().getCompressPath();
                compressPath.getClass();
                if (d.k(compressPath, "gif", false)) {
                    toast(getString(R.string.gif_not_supported));
                    return;
                }
                getDialogManager().p();
                IFileCore iFileCoreC = fo2.c(IFileCore.class);
                if (iFileCoreC != null) {
                    iFileCoreC.upload(new File(tResult.getImage().getCompressPath()));
                }
            }
        }
    }

    @Override // defpackage.ki8
    public final void d5(boolean z) {
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
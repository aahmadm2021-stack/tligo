package com.wooya.mobile.room.pks.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import com.google.android.material.imageview.ShapeableImageView;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog;
import com.wooya.mobile.room.pks.dialog.VideoTeamUserStateDialog;
import com.wooya.mobile.room.presenter.video.PkViewPresenter;
import defpackage.dp3;
import defpackage.o66;
import defpackage.r9e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(PkViewPresenter.class)
public final class VideoTeamUserStateDialog extends BaseMvpDialogFragment<o66, PkViewPresenter> implements o66 {
    public dp3 i;
    public final ta7 j = kotlin.a.b(new r9e(this, 0));

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        dp3 dp3VarInflate = dp3.inflate(layoutInflater);
        dp3VarInflate.getClass();
        this.i = dp3VarInflate;
        if (dp3VarInflate != null) {
            return dp3VarInflate.getRoot();
        }
        Intrinsics.h("binding");
        throw null;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jLongValue = ((Number) this.j.getValue()).longValue();
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new VideoTeamUserStateDialog$onCreateView$$inlined$observeRoomEvent$1(jLongValue, null, this), 1, (Object) null);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        dp3 dp3Var = this.i;
        if (dp3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ShapeableImageView shapeableImageView = dp3Var.b;
        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
        com.tongdaxing.erban.libcommon.glide.a.g(shapeableImageView, cacheLoginUserInfo != null ? cacheLoginUserInfo.avatar : null, false, 0, 6);
        dp3 dp3Var2 = this.i;
        if (dp3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        dp3Var2.c.setOnClickListener(new View.OnClickListener() { // from class: p9e
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        dp3 dp3Var3 = this.i;
        if (dp3Var3 != null) {
            dp3Var3.a.setOnClickListener(new View.OnClickListener() { // from class: q9e
                public final void onClick(View view2) {
                    VideoTeamUserStateDialog videoTeamUserStateDialog = this.a;
                    long jLongValue = ((Number) videoTeamUserStateDialog.j.getValue()).longValue();
                    String string = videoTeamUserStateDialog.getString(R.string.pks_close_tip2);
                    string.getClass();
                    VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialogF = d5a.f(jLongValue, string, videoTeamUserStateDialog.getString(R.string.cancel), videoTeamUserStateDialog.getString(R.string.pks_exit), new c6e(12), new r9e(videoTeamUserStateDialog, 1), 4);
                    a0 childFragmentManager = videoTeamUserStateDialog.getChildFragmentManager();
                    childFragmentManager.getClass();
                    videoTeamPkCommonOpDialogF.show(childFragmentManager, "VideoTeamPkCommonOpDialog");
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }
}
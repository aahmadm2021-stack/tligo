package com.wooya.mobile.room.pks.dialog;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a0;
import androidx.lifecycle.c;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.manager.room.AppFlowBus;
import com.tongdaxing.xchat_core.manager.room.AvRoomVideoTeamPkData;
import com.tongdaxing.xchat_core.room.im.pks.IMRoomVideoPKMemberInfoBean;
import com.wooya.mobile.base.fragment.BaseMvpDialogFragment;
import com.wooya.mobile.room.pks.dialog.VideoTeamPkCommonOpDialog;
import com.wooya.mobile.room.pks.dialog.VideoTeamPkFightDialog;
import com.wooya.mobile.room.pks.dialog.VideoTeamPkTeamDialog;
import com.wooya.mobile.room.presenter.video.PkViewPresenter;
import com.wooya.mobile.ui.widget.view.CircleImageView;
import defpackage.ap3;
import defpackage.f9e;
import defpackage.o66;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ev2(PkViewPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 */
public final class VideoTeamPkTeamDialog extends BaseMvpDialogFragment<o66, PkViewPresenter> implements o66 {
    public ap3 i;
    public long k;
    public final ta7 j = kotlin.a.b(new f9e(this, 0));
    public final ta7 l = kotlin.a.a(LazyThreadSafetyMode.NONE, new f9e(this, 2));

    public final long U6() {
        return ((Number) this.j.getValue()).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050  */
    /* JADX WARN: Code duplicated, block: B:20:0x0070  */
    public final void V6() {
        Object objG;
        ap3 ap3Var = this.i;
        if (ap3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        List listH = y42.h(new CircleImageView[]{ap3Var.b, ap3Var.c, ap3Var.d, ap3Var.e});
        ArrayList arrayList = new ArrayList(z42.o(listH, 10));
        int i = 0;
        for (Object obj : listH) {
            int i2 = i + 1;
            if (i < 0) {
                y42.n();
                throw null;
            }
            CircleImageView circleImageView = (CircleImageView) obj;
            AvRoomVideoTeamPkData avRoomVideoTeamPkData = AvRoomVideoTeamPkData.INSTANCE;
            IMRoomVideoPKMemberInfoBean iMRoomVideoPKMemberInfoBean = (IMRoomVideoPKMemberInfoBean) CollectionsKt.N(i, avRoomVideoTeamPkData.getMyTeamMembers());
            if (iMRoomVideoPKMemberInfoBean != null) {
                CommonViewExtKt.setVisible(circleImageView);
                objG = com.tongdaxing.erban.libcommon.glide.a.g(circleImageView, iMRoomVideoPKMemberInfoBean.avatar, false, 0, 6);
                if (objG == null) {
                    if (i != avRoomVideoTeamPkData.getMyTeamMembers().size() && avRoomVideoTeamPkData.isInReady() && avRoomVideoTeamPkData.isMyLeader()) {
                        CommonViewExtKt.setVisible(circleImageView);
                        circleImageView.setImageResource(R.mipmap.ic_pks_team_add);
                    } else {
                        CommonViewExtKt.setGone(circleImageView);
                    }
                    objG = Unit.a;
                }
            } else {
                if (i != avRoomVideoTeamPkData.getMyTeamMembers().size()) {
                    CommonViewExtKt.setGone(circleImageView);
                } else {
                    CommonViewExtKt.setGone(circleImageView);
                }
                objG = Unit.a;
            }
            arrayList.add(objG);
            i = i2;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final int getRootLayoutId() {
        return 0;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        ap3 ap3VarInflate = ap3.inflate(layoutInflater);
        ap3VarInflate.getClass();
        this.i = ap3VarInflate;
        if (ap3VarInflate != null) {
            return ap3VarInflate.a;
        }
        Intrinsics.h("binding");
        throw null;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        AppFlowBus appFlowBus = AppFlowBus.INSTANCE;
        long jU6 = U6();
        ih7 ih7VarA = c.a(this);
        appFlowBus.initEvent("BUS_EVENT_ROOM_EVENT");
        CoroutineScopeExtKt.launchIo$default(ih7VarA, (dp2) null, new VideoTeamPkTeamDialog$onCreateView$$inlined$observeRoomEvent$1(jU6, null, this), 1, (Object) null);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ap3 ap3Var = this.i;
        if (ap3Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        ap3Var.f.setOnClickListener(new View.OnClickListener() { // from class: h9e
            public final void onClick(View view2) {
                AvRoomVideoTeamPkData avRoomVideoTeamPkData = AvRoomVideoTeamPkData.INSTANCE;
                boolean zIsMyLeader = avRoomVideoTeamPkData.isMyLeader();
                VideoTeamPkTeamDialog videoTeamPkTeamDialog = this.a;
                if (!zIsMyLeader || avRoomVideoTeamPkData.getMyTeamMembers().size() <= 1) {
                    long jU6 = videoTeamPkTeamDialog.U6();
                    String string = videoTeamPkTeamDialog.getString(R.string.pks_close_tip2);
                    string.getClass();
                    VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialogF = d5a.f(jU6, string, videoTeamPkTeamDialog.getString(R.string.cancel), videoTeamPkTeamDialog.getString(R.string.pks_exit), new c6e(11), new f9e(videoTeamPkTeamDialog, 4), 4);
                    a0 childFragmentManager = videoTeamPkTeamDialog.getChildFragmentManager();
                    childFragmentManager.getClass();
                    videoTeamPkCommonOpDialogF.show(childFragmentManager, "VideoTeamPkCommonOpDialog");
                    return;
                }
                long jU7 = videoTeamPkTeamDialog.U6();
                String string2 = videoTeamPkTeamDialog.getString(R.string.pks_close_tip1);
                string2.getClass();
                VideoTeamPkCommonOpDialog videoTeamPkCommonOpDialogF2 = d5a.f(jU7, string2, videoTeamPkTeamDialog.getString(R.string.pks_exit2), videoTeamPkTeamDialog.getString(R.string.ok), new f9e(videoTeamPkTeamDialog, 3), new c6e(10), 4);
                a0 childFragmentManager2 = videoTeamPkTeamDialog.getChildFragmentManager();
                childFragmentManager2.getClass();
                videoTeamPkCommonOpDialogF2.show(childFragmentManager2, "VideoTeamPkCommonOpDialog");
            }
        });
        ap3 ap3Var2 = this.i;
        if (ap3Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        List listH = y42.h(new CircleImageView[]{ap3Var2.b, ap3Var2.c, ap3Var2.d, ap3Var2.e});
        ArrayList arrayList = new ArrayList(z42.o(listH, 10));
        final int i = 0;
        for (Object obj : listH) {
            int i2 = i + 1;
            if (i < 0) {
                y42.n();
                throw null;
            }
            final CircleImageView circleImageView = (CircleImageView) obj;
            AvRoomVideoTeamPkData avRoomVideoTeamPkData = AvRoomVideoTeamPkData.INSTANCE;
            IMRoomVideoPKMemberInfoBean iMRoomVideoPKMemberInfoBean = (IMRoomVideoPKMemberInfoBean) CollectionsKt.N(i, avRoomVideoTeamPkData.getMyTeamMembers());
            if (iMRoomVideoPKMemberInfoBean != null) {
                com.tongdaxing.erban.libcommon.glide.a.g(circleImageView, iMRoomVideoPKMemberInfoBean.avatar, false, 0, 6);
                CommonViewExtKt.setVisible(circleImageView);
            } else if (i == avRoomVideoTeamPkData.getMyTeamMembers().size() && avRoomVideoTeamPkData.isInReady()) {
                circleImageView.setImageResource(R.mipmap.ic_pks_team_add);
                CommonViewExtKt.setVisible(circleImageView);
            } else {
                CommonViewExtKt.setGone(circleImageView);
            }
            circleImageView.setOnClickListener(new View.OnClickListener() { // from class: i9e
                public final void onClick(View view2) {
                    IMRoomVideoPKMemberInfoBean iMRoomVideoPKMemberInfoBean2;
                    AvRoomVideoTeamPkData avRoomVideoTeamPkData2 = AvRoomVideoTeamPkData.INSTANCE;
                    if (avRoomVideoTeamPkData2.isMyLeader()) {
                        List myTeamMembers = avRoomVideoTeamPkData2.getMyTeamMembers();
                        int i3 = i;
                        IMRoomVideoPKMemberInfoBean iMRoomVideoPKMemberInfoBean3 = (IMRoomVideoPKMemberInfoBean) CollectionsKt.N(i3, myTeamMembers);
                        VideoTeamPkTeamDialog videoTeamPkTeamDialog = this;
                        if (iMRoomVideoPKMemberInfoBean3 == null) {
                            Bundle bundleD = pze.d(videoTeamPkTeamDialog.U6(), "roomId");
                            VideoTeamPkFightDialog videoTeamPkFightDialog = new VideoTeamPkFightDialog();
                            videoTeamPkFightDialog.setArguments(bundleD);
                            a0 childFragmentManager = videoTeamPkTeamDialog.getChildFragmentManager();
                            childFragmentManager.getClass();
                            videoTeamPkFightDialog.show(childFragmentManager, "VideoTeamPkFightDialog");
                            return;
                        }
                        if (iMRoomVideoPKMemberInfoBean3.uid == fo2.c(IAuthCore.class).getCurrentUid() || (iMRoomVideoPKMemberInfoBean2 = (IMRoomVideoPKMemberInfoBean) CollectionsKt.N(i3, avRoomVideoTeamPkData2.getMyTeamMembers())) == null) {
                            return;
                        }
                        videoTeamPkTeamDialog.k = iMRoomVideoPKMemberInfoBean2.uid;
                        ((tb4) videoTeamPkTeamDialog.l.getValue()).j(circleImageView, 2, 3, 0, 0);
                        ap3 ap3Var3 = videoTeamPkTeamDialog.i;
                        if (ap3Var3 != null) {
                            CommonViewExtKt.setGone(ap3Var3.f);
                        } else {
                            Intrinsics.h("binding");
                            throw null;
                        }
                    }
                }
            });
            arrayList.add(Unit.a);
            i = i2;
        }
    }
}
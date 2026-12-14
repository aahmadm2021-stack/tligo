package com.wooya.mobile.ui.dynamic.activity;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.dynamic.DynamicCommentBean;
import com.tongdaxing.xchat_core.dynamic.DynamicCommentListResponseBean;
import com.tongdaxing.xchat_core.dynamic.DynamicDetailMediaBean;
import com.tongdaxing.xchat_core.dynamic.DynamicMediaBean;
import com.tongdaxing.xchat_core.dynamic.DynamicUserInfo;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.ImgExtKt;
import com.tongdaxing.xchat_core.view.VipNameView;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.wooya.mobile.base.activity.BaseMvpListActivity;
import com.wooya.mobile.room.face.view.LocalFaceImageView;
import com.wooya.mobile.ui.dynamic.activity.CommentDetailActivity;
import com.wooya.mobile.ui.dynamic.activity.DynamicTopicActivity;
import com.wooya.mobile.ui.dynamic.adapter.CommentListAdapter;
import com.wooya.mobile.ui.dynamic.fragment.DynamicInputFragment;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.dynamic.view.DynamicImageGridView;
import com.wooya.mobile.ui.dynamic.view.DynamicTextView;
import com.wooya.mobile.ui.widget.view.CircleImageView;
import defpackage.a34;
import defpackage.hb;
import defpackage.j56;
import defpackage.o72;
import defpackage.p72;
import defpackage.ta;
import defpackage.u;
import defpackage.xy0;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@ev2(DynamicPresenter.class)
public final class CommentDetailActivity extends BaseMvpListActivity<CommentListAdapter, j56, DynamicPresenter> implements j56 {
    public static final /* synthetic */ int q = 0;
    public final ta7 i;
    public final ta7 j;
    public ta k;
    public long l;
    public a34 m;
    public CommonSelectPopupDialog n;
    public CommonSelectPopupDialog o;
    public CommonSelectPopupDialog p;

    public CommentDetailActivity() {
        final int i = 0;
        this.i = kotlin.a.b(new Function0(this) { // from class: v72
            public final /* synthetic */ CommentDetailActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                CommentDetailActivity commentDetailActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = CommentDetailActivity.q;
                        DynamicCommentBean parcelableExtra = commentDetailActivity.getIntent().getParcelableExtra("COMMENT_DATA");
                        return parcelableExtra == null ? new DynamicCommentBean(0L, 0L, 0L, 0L, (String) null, (String) null, (DynamicUserInfo) null, (DynamicUserInfo) null, 0, (DynamicCommentBean) null, 0, false, (DynamicDetailMediaBean) null, 0, false, false, 65535, (DefaultConstructorMarker) null) : parcelableExtra;
                    default:
                        int i4 = CommentDetailActivity.q;
                        return Long.valueOf(commentDetailActivity.getIntent().getLongExtra("dynamicUid", 0L));
                }
            }
        });
        final int i2 = 1;
        this.j = kotlin.a.b(new Function0(this) { // from class: v72
            public final /* synthetic */ CommentDetailActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                CommentDetailActivity commentDetailActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = CommentDetailActivity.q;
                        DynamicCommentBean parcelableExtra = commentDetailActivity.getIntent().getParcelableExtra("COMMENT_DATA");
                        return parcelableExtra == null ? new DynamicCommentBean(0L, 0L, 0L, 0L, (String) null, (String) null, (DynamicUserInfo) null, (DynamicUserInfo) null, 0, (DynamicCommentBean) null, 0, false, (DynamicDetailMediaBean) null, 0, false, false, 65535, (DefaultConstructorMarker) null) : parcelableExtra;
                    default:
                        int i5 = CommentDetailActivity.q;
                        return Long.valueOf(commentDetailActivity.getIntent().getLongExtra("dynamicUid", 0L));
                }
            }
        });
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final BaseQuickAdapter B1() {
        CommentListAdapter commentListAdapter = new CommentListAdapter(true);
        commentListAdapter.setOnItemClickListener(new xy0(this, 22));
        commentListAdapter.setOnItemChildClickListener(new hb(13, this, commentListAdapter));
        return commentListAdapter;
    }

    @Override // defpackage.j56
    public final void E() {
        this.f.setRefreshing(false);
        ta taVar = this.k;
        if (taVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(taVar.j);
        ta taVar2 = this.k;
        if (taVar2 != null) {
            CommonViewExtKt.setGone(taVar2.k);
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void M1() {
        List iconList;
        DynamicMediaBean dynamicMediaBean;
        EmptyList jsonList;
        ta taVarBind = ta.bind(findViewById(R.id.cl_dynamic_detail));
        taVarBind.getClass();
        this.k = taVarBind;
        taVarBind.l.setOnBackBtnListener(new View.OnClickListener() { // from class: n72
            public final void onClick(View view) {
                int i = CommentDetailActivity.q;
                this.a.finish();
            }
        });
        ta taVar = this.k;
        if (taVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        taVar.l.setOnRightBtnClickListener(new View.OnClickListener() { // from class: u72
            public final void onClick(View view) {
                int i = CommentDetailActivity.q;
                CommentDetailActivity commentDetailActivity = this.a;
                DynamicCommentBean dynamicCommentBeanV2 = commentDetailActivity.v2();
                view.getClass();
                a34 a34Var = commentDetailActivity.m;
                if (a34Var != null) {
                    a34Var.d();
                }
                a34 a34Var2 = new a34((Context) commentDetailActivity, ((Number) commentDetailActivity.j.getValue()).longValue(), dynamicCommentBeanV2);
                a34Var2.u = new dw0(15, commentDetailActivity, dynamicCommentBeanV2);
                commentDetailActivity.m = a34Var2;
                a34Var2.j(view, 2, 4, 0, 0);
            }
        });
        ta taVar2 = this.k;
        if (taVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        taVar2.q.setUserClick(new o72(this, 2));
        ta taVar3 = this.k;
        if (taVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        final int i = 1;
        taVar3.q.setTopicClick(new Function2(this) { // from class: t72
            public final /* synthetic */ CommentDetailActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj, Object obj2) {
                int i2 = i;
                CommentDetailActivity commentDetailActivity = this.b;
                long jLongValue = ((Long) obj).longValue();
                String str = (String) obj2;
                int i3 = CommentDetailActivity.q;
                switch (i2) {
                    case 0:
                        Intent intent = new Intent(commentDetailActivity, DynamicTopicActivity.class);
                        intent.putExtra("id", jLongValue);
                        intent.putExtra("topic", str);
                        commentDetailActivity.startActivity(intent);
                        break;
                    default:
                        Intent intent2 = new Intent(commentDetailActivity, DynamicTopicActivity.class);
                        intent2.putExtra("id", jLongValue);
                        intent2.putExtra("topic", str);
                        commentDetailActivity.startActivity(intent2);
                        break;
                }
                return Unit.a;
            }
        });
        DynamicCommentBean dynamicCommentBeanV2 = v2();
        ta taVar4 = this.k;
        if (taVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = taVar4.e;
        DynamicTextView dynamicTextView = taVar4.q;
        final int i2 = 0;
        dynamicTextView.e(dynamicCommentBeanV2, false);
        dynamicTextView.setUserClick(new o72(this, i));
        dynamicTextView.setTopicClick(new Function2(this) { // from class: t72
            public final /* synthetic */ CommentDetailActivity b;

            {
                this.b = this;
            }

            public final Object invoke(Object obj, Object obj2) {
                int i3 = i2;
                CommentDetailActivity commentDetailActivity = this.b;
                long jLongValue = ((Long) obj).longValue();
                String str = (String) obj2;
                int i4 = CommentDetailActivity.q;
                switch (i3) {
                    case 0:
                        Intent intent = new Intent(commentDetailActivity, DynamicTopicActivity.class);
                        intent.putExtra("id", jLongValue);
                        intent.putExtra("topic", str);
                        commentDetailActivity.startActivity(intent);
                        break;
                    default:
                        Intent intent2 = new Intent(commentDetailActivity, DynamicTopicActivity.class);
                        intent2.putExtra("id", jLongValue);
                        intent2.putExtra("topic", str);
                        commentDetailActivity.startActivity(intent2);
                        break;
                }
                return Unit.a;
            }
        });
        VipNameView vipNameView = taVar4.p;
        DynamicUserInfo userInfo = dynamicCommentBeanV2.getUserInfo();
        vipNameView.setText(userInfo != null ? userInfo.getNick() : null);
        DynamicUserInfo userInfo2 = dynamicCommentBeanV2.getUserInfo();
        appCompatImageView.setImageResource((userInfo2 == null || userInfo2.getGender() != 1) ? R.mipmap.ic_user_info_gender_female : R.mipmap.ic_user_info_gender_male);
        DynamicUserInfo userInfo3 = dynamicCommentBeanV2.getUserInfo();
        CommonViewExtKt.visible(appCompatImageView, !(userInfo3 != null && userInfo3.getGender() == 0));
        CircleImageView circleImageView = taVar4.i;
        DynamicUserInfo userInfo4 = dynamicCommentBeanV2.getUserInfo();
        com.tongdaxing.erban.libcommon.glide.a.g(circleImageView, userInfo4 != null ? userInfo4.getAvatar() : null, false, 0, 6);
        AppCompatImageView appCompatImageView2 = taVar4.h;
        DynamicUserInfo userInfo5 = dynamicCommentBeanV2.getUserInfo();
        if (TextUtils.isEmpty(userInfo5 != null ? userInfo5.getCountry() : null)) {
            CommonViewExtKt.setGone(appCompatImageView2);
        } else {
            CommonViewExtKt.setVisible(appCompatImageView2);
            DynamicUserInfo userInfo6 = dynamicCommentBeanV2.getUserInfo();
            ImgExtKt.loadNationalFlag(appCompatImageView2, userInfo6 != null ? userInfo6.getCountry() : null);
        }
        DynamicImageGridView dynamicImageGridView = taVar4.c;
        DynamicDetailMediaBean media = dynamicCommentBeanV2.getMedia();
        List picList = media != null ? media.getPicList() : null;
        DynamicUserInfo userInfo7 = dynamicCommentBeanV2.getUserInfo();
        dynamicImageGridView.e(userInfo7 != null ? userInfo7.getErbanNo() : 0L, picList);
        TextView textView = taVar4.r;
        LinkedHashMap linkedHashMap = com.wooya.mobile.ui.dynamic.utils.a.a;
        textView.setText(com.wooya.mobile.ui.dynamic.utils.a.j(dynamicCommentBeanV2.getCreateTime()));
        ta taVar5 = this.k;
        if (taVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        taVar5.o.setText(com.wooya.mobile.ui.dynamic.utils.a.b(dynamicCommentBeanV2.getLikeCount()));
        ta taVar6 = this.k;
        if (taVar6 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        taVar6.n.setText(com.wooya.mobile.ui.dynamic.utils.a.b(dynamicCommentBeanV2.getLikeCount()));
        ta taVar7 = this.k;
        if (taVar7 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        taVar7.g.setImageResource(dynamicCommentBeanV2.getLikeEd() ? R.mipmap.ic_dynamic_like2 : R.mipmap.ic_dynamic_like);
        ta taVar8 = this.k;
        if (taVar8 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        taVar8.f.setImageResource(dynamicCommentBeanV2.getLikeEd() ? R.mipmap.ic_dynamic_like2 : R.mipmap.ic_dynamic_like);
        DynamicDetailMediaBean media2 = dynamicCommentBeanV2.getMedia();
        List iconList2 = media2 != null ? media2.getIconList() : null;
        if (iconList2 == null || iconList2.isEmpty()) {
            ta taVar9 = this.k;
            if (taVar9 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            taVar9.d.a();
            ta taVar10 = this.k;
            if (taVar10 != null) {
                CommonViewExtKt.setGone(taVar10.d);
                return;
            } else {
                Intrinsics.h("binding");
                throw null;
            }
        }
        DynamicDetailMediaBean media3 = dynamicCommentBeanV2.getMedia();
        if (media3 == null || (iconList = media3.getIconList()) == null || (dynamicMediaBean = (DynamicMediaBean) CollectionsKt.N(0, iconList)) == null) {
            return;
        }
        if (TextUtils.isEmpty(dynamicMediaBean.getExtData()) || (jsonList = JsonParser.parseJsonList(dynamicMediaBean.getExtData(), Integer.TYPE)) == null) {
            jsonList = EmptyList.INSTANCE;
        }
        LocalFaceImageView localFaceImageView = taVar4.d;
        localFaceImageView.getClass();
        localFaceImageView.d((int) dynamicMediaBean.getId(), jsonList, true);
    }

    @Override // defpackage.j56
    public final void Q0() {
        finish();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void S1() {
        this.l = 0L;
        getMvpPresenter().j(2, this.e, this.l, v2().getId(), 1);
    }

    @Override // defpackage.j56
    public final void T5() {
        finish();
    }

    @Override // defpackage.j56
    public final void V5() {
        CommonSelectPopupDialog commonSelectPopupDialog = this.n;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
    }

    @Override // defpackage.j56
    public final void e1() {
        CommonSelectPopupDialog commonSelectPopupDialog = this.o;
        if (commonSelectPopupDialog != null) {
            commonSelectPopupDialog.dismiss();
        }
        CommonSelectPopupDialog commonSelectPopupDialog2 = this.p;
        if (commonSelectPopupDialog2 != null) {
            commonSelectPopupDialog2.dismiss();
        }
    }

    @Override // defpackage.j56
    public final void g4(DynamicCommentListResponseBean dynamicCommentListResponseBean) {
        this.l = dynamicCommentListResponseBean != null ? dynamicCommentListResponseBean.getLastId() : 0L;
        ta taVar = this.k;
        if (taVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setGone(taVar.j);
        ta taVar2 = this.k;
        if (taVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        CommonViewExtKt.setVisible(taVar2.k);
        d1(dynamicCommentListResponseBean != null ? dynamicCommentListResponseBean.getList() : null);
        ta taVar3 = this.k;
        if (taVar3 != null) {
            taVar3.m.setText(BasicConfig.INSTANCE.getStringFromId(R.string.dynamic_comment_size, new Object[]{dynamicCommentListResponseBean != null ? Integer.valueOf(dynamicCommentListResponseBean.getTotalCount()) : null}));
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // defpackage.j56
    public final void g6() {
        finish();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppViewModel.Companion companion = AppViewModel.Companion;
        int i = 3;
        companion.get().getCommentUpdate().e(this, new u(i, new o72(this, i)));
        companion.get().getDynamicUserUpdate().e(this, new u(i, new o72(this, 4)));
        companion.get().getDynamicCommentUpdate().e(this, new u(i, new o72(this, 0)));
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void onDestroy() {
        ta taVar = this.k;
        if (taVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        taVar.q.d();
        super.onDestroy();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void p2(boolean z) {
        super.p2(z);
        if (!z) {
            getMvpPresenter().j(2, this.e, this.l, v2().getId(), 1);
            return;
        }
        this.l = 0L;
        this.e = 1;
        getMvpPresenter().j(2, this.e, this.l, v2().getId(), 1);
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final String r2() {
        String string = getResources().getString(R.string.comment_detail_title);
        string.getClass();
        return string;
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final void s2() {
        super.s2();
        ta taVar = this.k;
        if (taVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        taVar.g.setOnClickListener(new p72());
        ta taVar2 = this.k;
        if (taVar2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        taVar2.a.setOnClickListener(new View.OnClickListener() { // from class: q72
            public final void onClick(View view) {
                int i = CommentDetailActivity.q;
                CommentDetailActivity commentDetailActivity = this.a;
                long dynamicId = commentDetailActivity.v2().getDynamicId();
                long id = commentDetailActivity.v2().getId();
                DynamicUserInfo replayUserInfo = commentDetailActivity.v2().getReplayUserInfo();
                long uid = replayUserInfo != null ? replayUserInfo.getUid() : 0L;
                DynamicUserInfo userInfo = commentDetailActivity.v2().getUserInfo();
                String nick = userInfo != null ? userInfo.getNick() : null;
                Bundle bundle = new Bundle();
                bundle.putString("replayNick", nick);
                bundle.putLong("replayUid", uid);
                bundle.putLong("RESULT_DYNAMIC_ID", dynamicId);
                bundle.putLong("commentId", id);
                bundle.putBoolean("isQuick", true);
                bundle.putBoolean("isComment", true);
                DynamicInputFragment dynamicInputFragment = new DynamicInputFragment();
                dynamicInputFragment.setArguments(bundle);
                commentDetailActivity.showDialogFragment(dynamicInputFragment);
            }
        });
        ta taVar3 = this.k;
        if (taVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        taVar3.g.setOnClickListener(new View.OnClickListener() { // from class: r72
            public final void onClick(View view) {
                int i = CommentDetailActivity.q;
                CommentDetailActivity commentDetailActivity = this.a;
                DynamicCommentBean dynamicCommentBeanV2 = commentDetailActivity.v2();
                if (dynamicCommentBeanV2 != null) {
                    jm3 dialogManager = commentDetailActivity.getDialogManager();
                    if (dialogManager != null) {
                        dialogManager.p();
                    }
                    commentDetailActivity.getMvpPresenter().B(dynamicCommentBeanV2);
                }
            }
        });
        ta taVar4 = this.k;
        if (taVar4 != null) {
            taVar4.f.setOnClickListener(new View.OnClickListener() { // from class: s72
                public final void onClick(View view) {
                    int i = CommentDetailActivity.q;
                    CommentDetailActivity commentDetailActivity = this.a;
                    DynamicCommentBean dynamicCommentBeanV2 = commentDetailActivity.v2();
                    if (dynamicCommentBeanV2 != null) {
                        jm3 dialogManager = commentDetailActivity.getDialogManager();
                        if (dialogManager != null) {
                            dialogManager.p();
                        }
                        commentDetailActivity.getMvpPresenter().B(dynamicCommentBeanV2);
                    }
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public final int u1() {
        return R.layout.activity_comment_detail;
    }

    public final DynamicCommentBean v2() {
        return (DynamicCommentBean) this.i.getValue();
    }

    @Override // com.wooya.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
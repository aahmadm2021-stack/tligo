package com.wooya.mobile.ui.me.setting.activity;

import com.wooya.mobile.R;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.c;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jph.takephoto.app.TakePhotoMvpActivity;
import com.jph.takephoto.compress.CompressConfig;
import com.jph.takephoto.model.TImage;
import com.jph.takephoto.model.TResult;
import com.juxiao.library_utils.storage.StorageType;
import com.juxiao.library_utils.storage.StorageUtil;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.feedback.FeedbackPicModel;
import com.tongdaxing.xchat_core.manager.log.LogEvent;
import com.tongdaxing.xchat_core.room.bean.MiniRoomInfo;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.setting.activity.FeedbackActivity;
import com.wooya.mobile.ui.me.setting.adapter.FeedbackPictureAdapter;
import com.wooya.mobile.ui.me.setting.dialog.FeedBackUserRoomDialog;
import defpackage.d24;
import defpackage.fxd;
import defpackage.hx0;
import defpackage.xd;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
public final class FeedbackActivity extends TakePhotoMvpActivity<c66, MinePresenter> implements c66, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public static final /* synthetic */ int h = 0;
    public xd c;
    public FeedbackPictureAdapter d;
    public List e;
    public final String f = ric.g(StorageUtil.getDirectoryByDirType(StorageType.TYPE_TEMP), "/FEEDBACK_TEMP");
    public final ta7 g = kotlin.a.a(LazyThreadSafetyMode.NONE, new d24(this, 24));

    public final void E5(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.e = list;
        xd xdVar = this.c;
        if (xdVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        CommonViewExtKt.setVisible(xdVar.e);
        xd xdVar2 = this.c;
        if (xdVar2 != null) {
            CommonViewExtKt.setVisible(xdVar2.g);
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void b1(boolean z) {
        getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), true);
        if (z) {
            getTakePhotoImpl().onPickFromGallery();
        } else {
            getTakePhotoImpl().onPickFromCapture(Uri.fromFile(getTakePhotoTempFile()));
        }
    }

    public final void d1(String str) {
        xd xdVar = this.c;
        if (xdVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        String strValueOf = String.valueOf(xdVar.c.getText());
        int i = 1;
        int length = strValueOf.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = strValueOf.charAt(!z ? i2 : length) <= ' ';
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        String string = strValueOf.subSequence(i2, length + 1).toString();
        final MinePresenter mvpPresenter = getMvpPresenter();
        fxd fxdVar = mvpPresenter.a;
        HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$commitFeedback$1
            public final void onFailure(int i3, String str2) {
                MinePresenter minePresenter = mvpPresenter;
                if (minePresenter.getMvpView() != null) {
                    c66 mvpView = minePresenter.getMvpView();
                    mvpView.getClass();
                    mvpView.toast(str2);
                }
            }

            public final void onSuccess(String str2, Object obj) {
                MinePresenter minePresenter = mvpPresenter;
                if (minePresenter.getMvpView() != null) {
                    minePresenter.getMvpView().getClass();
                }
            }
        };
        Map defaultParams = fxdVar.getDefaultParams();
        defaultParams.put("feedbackDesc", string);
        defaultParams.put("img", str);
        fxdVar.postRequest(UriProvider.commitFeedback(), defaultParams, httpRequestCallBack);
        MinePresenter mvpPresenter2 = getMvpPresenter();
        com.wooya.mobile.model.log.a aVar = mvpPresenter2.e;
        if (aVar == null) {
            aVar = new com.wooya.mobile.model.log.a();
            mvpPresenter2.e = aVar;
        }
        hx0 hx0Var = new hx0(mvpPresenter2, i);
        LogEvent day = new LogEvent().setDay(-1);
        day.getClass();
        aVar.c(hx0Var, day);
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xd xdVarInflate = xd.inflate(getLayoutInflater());
        xdVarInflate.getClass();
        this.c = xdVarInflate;
        setContentView(xdVarInflate.a);
        xd xdVar = this.c;
        if (xdVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        xdVar.f.setOnBackBtnListener(new View.OnClickListener() { // from class: kv4
            public final void onClick(View view) {
                int i = FeedbackActivity.h;
                FeedbackActivity feedbackActivity = this.a;
                feedbackActivity.hideIME();
                feedbackActivity.finish();
            }
        });
        xd xdVar2 = this.c;
        if (xdVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        xdVar2.b.setOnClickListener(new View.OnClickListener() { // from class: com.wooya.mobile.ui.me.setting.activity.a
            public final void onClick(View view) {
                int i = FeedbackActivity.h;
                FeedbackActivity feedbackActivity = this.a;
                xd xdVar3 = feedbackActivity.c;
                if (xdVar3 == null) {
                    Intrinsics.h("_binding");
                    throw null;
                }
                String strValueOf = String.valueOf(xdVar3.c.getText());
                int length = strValueOf.length() - 1;
                int i2 = 0;
                boolean z = false;
                while (i2 <= length) {
                    boolean z2 = strValueOf.charAt(!z ? i2 : length) <= ' ';
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i2++;
                    } else {
                        z = true;
                    }
                }
                if (strValueOf.subSequence(i2, length + 1).toString().length() == 0) {
                    feedbackActivity.toast(R.string.feedback_content_desc);
                    return;
                }
                feedbackActivity.hideIME();
                feedbackActivity.getDialogManager().q(feedbackActivity.getString(R.string.waiting_text), false);
                FeedbackPictureAdapter feedbackPictureAdapter = feedbackActivity.d;
                if (feedbackPictureAdapter == null) {
                    Intrinsics.h("_adapter");
                    throw null;
                }
                if (feedbackPictureAdapter.getData().size() > 1) {
                    CoroutineScopeExtKt.launchIo$default(c.a(feedbackActivity), (dp2) null, new FeedbackActivity$uploadFeedbackPicture$1(feedbackActivity, null), 1, (Object) null);
                } else {
                    feedbackActivity.d1(null);
                }
            }
        });
        xd xdVar3 = this.c;
        if (xdVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        RecyclerView recyclerView = xdVar3.d;
        recyclerView.setLayoutManager(new FeedbackActivity$onCreate$4$1(this, 3));
        FeedbackPictureAdapter feedbackPictureAdapter = new FeedbackPictureAdapter();
        feedbackPictureAdapter.setOnItemClickListener(this);
        feedbackPictureAdapter.setOnItemChildClickListener(this);
        this.d = feedbackPictureAdapter;
        recyclerView.setAdapter(feedbackPictureAdapter);
        DefaultItemAnimator itemAnimator = recyclerView.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        FeedbackPictureAdapter feedbackPictureAdapter2 = this.d;
        if (feedbackPictureAdapter2 == null) {
            Intrinsics.h("_adapter");
            throw null;
        }
        feedbackPictureAdapter2.setNewData(FeedbackPicModel.Companion.create());
        File file = new File(this.f);
        if (file.exists()) {
            file.delete();
        }
        file.mkdirs();
        final MinePresenter mvpPresenter = getMvpPresenter();
        fxd fxdVar = mvpPresenter.a;
        fxdVar.getRequest(UriProvider.getFeedbackOfficialRoom(), fxdVar.getDefaultParams(), new HttpRequestCallBack<List<? extends MiniRoomInfo>>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$getFeedbackOfficialRoom$1
            public final void onFinish() {
                c66 mvpView = mvpPresenter.getMvpView();
                if (mvpView != null) {
                    mvpView.dismissDialog();
                }
            }

            public final void onSuccess(String str, Object obj) {
                c66 mvpView;
                List list = (List) obj;
                if (list == null || (mvpView = mvpPresenter.getMvpView()) == null) {
                    return;
                }
                mvpView.E5(list);
            }

            public final void onFailure(int i, String str) {
            }
        });
        xd xdVar4 = this.c;
        if (xdVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        xdVar4.g.setOnClickListener(new View.OnClickListener() { // from class: lv4
            public final void onClick(View view) {
                FeedbackActivity feedbackActivity = this.a;
                List list = feedbackActivity.e;
                if (list == null || list.isEmpty()) {
                    return;
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_entrance_customer_service_1780);
                ArrayList arrayList = feedbackActivity.e;
                arrayList.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelableArrayList("rooms", arrayList);
                FeedBackUserRoomDialog feedBackUserRoomDialog = new FeedBackUserRoomDialog();
                feedBackUserRoomDialog.setArguments(bundle2);
                feedBackUserRoomDialog.show(feedbackActivity.getSupportFragmentManager(), "FeedBackUserRoomDialog");
            }
        });
        xd xdVar5 = this.c;
        if (xdVar5 != null) {
            xdVar5.e.setOnClickListener(new View.OnClickListener() { // from class: mv4
                public final void onClick(View view) {
                    FeedbackActivity feedbackActivity = this.a;
                    List list = feedbackActivity.e;
                    if (list == null || list.isEmpty()) {
                        return;
                    }
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_entrance_customer_service_1780);
                    ArrayList arrayList = feedbackActivity.e;
                    arrayList.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelableArrayList("rooms", arrayList);
                    FeedBackUserRoomDialog feedBackUserRoomDialog = new FeedBackUserRoomDialog();
                    feedBackUserRoomDialog.setArguments(bundle2);
                    feedBackUserRoomDialog.show(feedbackActivity.getSupportFragmentManager(), "FeedBackUserRoomDialog");
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        FeedbackPictureAdapter feedbackPictureAdapter = this.d;
        if (feedbackPictureAdapter == null) {
            Intrinsics.h("_adapter");
            throw null;
        }
        List data = feedbackPictureAdapter.getData();
        data.getClass();
        if (data.isEmpty() || i < 1 || i >= data.size()) {
            data = null;
        }
        if (data != null) {
            FeedbackPictureAdapter feedbackPictureAdapter2 = this.d;
            if (feedbackPictureAdapter2 != null) {
                feedbackPictureAdapter2.remove(i);
            } else {
                Intrinsics.h("_adapter");
                throw null;
            }
        }
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (i == 0) {
            FeedbackPictureAdapter feedbackPictureAdapter = this.d;
            if (feedbackPictureAdapter == null) {
                Intrinsics.h("_adapter");
                throw null;
            }
            if (feedbackPictureAdapter.getData().size() >= 4) {
                toast(getString(R.string.only_supports_3_pictures));
                return;
            }
            getDialogManager().g(getString(R.string.cancel), (ArrayList) this.g.getValue());
        }
    }

    public final void takeSuccess(TResult tResult) {
        TImage image;
        if (tResult == null || (image = tResult.getImage()) == null) {
            return;
        }
        File file = new File(this.f + System.currentTimeMillis() + ".jpg");
        File file2 = new File(image.getCompressPath());
        if (file2.exists()) {
            sx4.f(6, file2, file);
            FeedbackPicModel feedbackPicModelInit = FeedbackPicModel.Companion.init(image.getCompressPath(), file.getPath());
            if (feedbackPicModelInit == null) {
                return;
            }
            FeedbackPictureAdapter feedbackPictureAdapter = this.d;
            if (feedbackPictureAdapter != null) {
                feedbackPictureAdapter.addData(feedbackPicModelInit);
            } else {
                Intrinsics.h("_adapter");
                throw null;
            }
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
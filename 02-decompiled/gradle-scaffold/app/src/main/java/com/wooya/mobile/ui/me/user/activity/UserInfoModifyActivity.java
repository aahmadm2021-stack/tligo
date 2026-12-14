package com.wooya.mobile.ui.me.user.activity;

import com.wooya.mobile.R;

import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.jph.takephoto.app.TakePhoto;
import com.jph.takephoto.app.TakePhotoMvpActivity;
import com.jph.takephoto.compress.CompressConfig;
import com.jph.takephoto.model.CropOptions;
import com.jph.takephoto.model.TResult;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.svga.SvgaLoading;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.home.CountryInfo;
import com.tongdaxing.xchat_core.manager.game.GameManager;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.bean.user.UserPhoto;
import com.tongdaxing.xchat_core.user.bean.user.UserPrivateMediaDTO;
import com.tongdaxing.xchat_core.user.core.user.IUserClient;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.SingleToastUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.wooya.mobile.ui.login.activity.SelectCountryActivity;
import com.wooya.mobile.ui.me.presenter.MinePresenter;
import com.wooya.mobile.ui.me.user.activity.ModifyUserInfoActivity;
import com.wooya.mobile.ui.me.user.activity.UserInfoModifyActivity;
import com.wooya.mobile.ui.me.user.dialog.UserTimePickerDialog;
import com.wooya.mobile.ui.me.user.widget.UserModifyMiniVoiceView;
import defpackage.b9d;
import defpackage.byd;
import defpackage.fxd;
import defpackage.g2c;
import defpackage.gs7;
import defpackage.gwd;
import defpackage.pxd;
import defpackage.qge;
import defpackage.uwd;
import defpackage.wi;
import defpackage.xrd;
import io.agora.rtc2.internal.RtcEngineEvent;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@ev2(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 */
public final class UserInfoModifyActivity extends TakePhotoMvpActivity<c66, MinePresenter> implements View.OnClickListener, c66, pxd, lc9 {
    public static final /* synthetic */ int m = 0;
    public long c;
    public UserInfo d;
    public int e;
    public boolean f;
    public wi i;
    public final String g = "KEY_AVATAR";
    public final String h = "KEY_PHOTO";
    public final ta7 j = kotlin.a.a(LazyThreadSafetyMode.NONE, new b9d(this, 7));
    public final ug k = registerForActivityResult(new tg(1), new gwd(this, 8));
    public final ug l = registerForActivityResult(new tg(1), new qvd(3));

    public final void X0() {
        byd bydVar = (byd) this.j.getValue();
        UserInfo userInfo = this.d;
        bydVar.a.o = new ule(userInfo != null ? userInfo.birth : 0L);
        kt9 kt9Var = bydVar.a;
        UserTimePickerDialog userTimePickerDialog = new UserTimePickerDialog();
        userTimePickerDialog.a = kt9Var;
        userTimePickerDialog.show(getSupportFragmentManager(), "year_month_day");
    }

    public final void b1(final boolean z, final UserPhoto userPhoto) {
        this.f = z;
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new te1(getString(R.string.camera), new se1() { // from class: vwd
            public final void onClick() {
                int i = UserInfoModifyActivity.m;
                boolean z2 = z;
                UserInfoModifyActivity userInfoModifyActivity = this;
                if (z2) {
                    userInfoModifyActivity.checkPermissionAndStartCamera(new sfc(userInfoModifyActivity, 19));
                } else {
                    userInfoModifyActivity.checkPermissionAndStartCamera(new hwd(userInfoModifyActivity, userPhoto, 0));
                }
            }
        }));
        arrayList.add(new te1(getString(R.string.local_album), new xrd(3, this, userPhoto)));
        getDialogManager().h(arrayList, new te1(getString(R.string.cancel), new gwd(this, 7)));
    }

    public final void b4() {
        fo2.c(IUserCore.class).updateCurrentUserInfo();
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00de  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:60:0x0112  */
    /* JADX WARN: Code duplicated, block: B:62:0x0163  */
    /* JADX WARN: Code duplicated, block: B:64:0x0169  */
    /* JADX WARN: Code duplicated, block: B:67:0x0172  */
    /* JADX WARN: Code duplicated, block: B:70:0x017d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0182  */
    /* JADX WARN: Code duplicated, block: B:74:0x0186  */
    /* JADX WARN: Code duplicated, block: B:77:0x018d  */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x0112, please report this as an issue */
    public final void d1(UserInfo userInfo) {
        int i;
        String countryNameStr;
        MediaPlayer mediaPlayer;
        MediaPlayer mediaPlayer2;
        MediaPlayer mediaPlayer3;
        MediaPlayer mediaPlayer4;
        MediaPlayer mediaPlayer5;
        if (userInfo != null) {
            wi wiVar = this.i;
            if (wiVar == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            wiVar.o.setText(userInfo.nick);
            wi wiVar2 = this.i;
            if (wiVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            wiVar2.g.setupUserPhotoView(userInfo);
            wi wiVar3 = this.i;
            if (wiVar3 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            wiVar3.n.setText(StringUtils.isNotEmpty(userInfo.userDesc) ? userInfo.userDesc : getString(R.string.empty));
            wi wiVar4 = this.i;
            if (wiVar4 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            AppCompatTextView appCompatTextView = wiVar4.p;
            int i2 = userInfo.gender;
            if (i2 != 1) {
                i = i2 != 2 ? R.string.ligo_sex_unkown : R.string.female;
            } else {
                i = R.string.male;
            }
            appCompatTextView.setText(getString(i));
            wi wiVar5 = this.i;
            if (wiVar5 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            AppCompatTextView appCompatTextView2 = wiVar5.m;
            CountryInfo countryInfo = userInfo.countryInfo;
            if (countryInfo == null || (countryNameStr = countryInfo.getCountryNameStr(this)) == null) {
                countryNameStr = UiStateKt.toastDefault;
            }
            appCompatTextView2.setText(countryNameStr);
            wi wiVar6 = this.i;
            if (wiVar6 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            gs7.A(new Object[]{TimeUtils.getDateTimeUTC8String(userInfo.birth, "yyyy-MM-dd")}, 1, Locale.US, "%s", wiVar6.l);
            wi wiVar7 = this.i;
            if (wiVar7 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            wiVar7.p.setTextColor(getColor(userInfo.isNewRegister ? R.color.color_ff383950 : R.color.color_999999));
            wi wiVar8 = this.i;
            if (wiVar8 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.glide.a.g(wiVar8.b, userInfo.avatar, false, 0, 6);
            wi wiVar9 = this.i;
            if (wiVar9 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            wiVar9.i.setCheckedNoEvent(userInfo.getLurkStatus() == 1);
            wi wiVar10 = this.i;
            if (wiVar10 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            UserModifyMiniVoiceView userModifyMiniVoiceView = wiVar10.z;
            UserPrivateMediaDTO privateAudioDTO = userInfo.getPrivateAudioDTO();
            qge qgeVar = userModifyMiniVoiceView.b;
            UserPrivateMediaDTO userPrivateMediaDTO = userModifyMiniVoiceView.a;
            if (userPrivateMediaDTO != null) {
                if (!Intrinsics.b(userPrivateMediaDTO.getAudioUrl(), privateAudioDTO != null ? privateAudioDTO.getAudioUrl() : null)) {
                    userModifyMiniVoiceView.a = privateAudioDTO;
                    if (privateAudioDTO == null) {
                        AppCompatImageView appCompatImageView = qgeVar.d;
                        CommonViewExtKt.setVisible(appCompatImageView);
                        appCompatImageView.setImageResource(R.mipmap.ic_user_voice_add);
                        int dimensionPixelOffset = userModifyMiniVoiceView.getResources().getDimensionPixelOffset(R.dimen.dp_7);
                        appCompatImageView.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
                        a9b.e(qgeVar.f, (String) null, (SvgaLoading.SourceType) null, false, 14);
                        CommonViewExtKt.setGone(qgeVar.b);
                        CommonViewExtKt.setGone(qgeVar.h);
                        CommonViewExtKt.setVisible(qgeVar.g);
                    } else {
                        AppCompatImageView appCompatImageView2 = qgeVar.d;
                        TextView textView = qgeVar.h;
                        CommonViewExtKt.setVisible(appCompatImageView2);
                        appCompatImageView2.setImageResource(R.mipmap.ic_user_voice2);
                        int dimensionPixelOffset2 = userModifyMiniVoiceView.getResources().getDimensionPixelOffset(R.dimen.dp_0);
                        appCompatImageView2.setPadding(dimensionPixelOffset2, dimensionPixelOffset2, dimensionPixelOffset2, dimensionPixelOffset2);
                        a9b.e(qgeVar.f, (String) null, (SvgaLoading.SourceType) null, false, 14);
                        a9b.e(qgeVar.e, (String) null, (SvgaLoading.SourceType) null, false, 14);
                        CommonViewExtKt.setVisible(qgeVar.c);
                        CommonViewExtKt.setVisible(qgeVar.b);
                        CommonViewExtKt.setVisible(textView);
                        CommonViewExtKt.setGone(qgeVar.g);
                        textView.setText(privateAudioDTO.getAudioSeconds() + "\"");
                    }
                    if (privateAudioDTO != null) {
                        userModifyMiniVoiceView.d = false;
                        mediaPlayer3 = userModifyMiniVoiceView.c;
                        if (mediaPlayer3 != null) {
                            mediaPlayer3.reset();
                        }
                        userModifyMiniVoiceView.e = false;
                        mediaPlayer4 = userModifyMiniVoiceView.c;
                        if (mediaPlayer4 != null) {
                            mediaPlayer4.setDataSource(privateAudioDTO.getAudioUrl());
                        }
                        mediaPlayer5 = userModifyMiniVoiceView.c;
                        if (mediaPlayer5 != null) {
                            mediaPlayer5.prepareAsync();
                        }
                    }
                    if (privateAudioDTO == null) {
                        mediaPlayer = userModifyMiniVoiceView.c;
                        if (mediaPlayer != null) {
                            mediaPlayer.stop();
                        }
                        mediaPlayer2 = userModifyMiniVoiceView.c;
                        if (mediaPlayer2 != null) {
                            mediaPlayer2.reset();
                        }
                    }
                }
            } else {
                userModifyMiniVoiceView.a = privateAudioDTO;
                if (privateAudioDTO == null) {
                    AppCompatImageView appCompatImageView3 = qgeVar.d;
                    CommonViewExtKt.setVisible(appCompatImageView3);
                    appCompatImageView3.setImageResource(R.mipmap.ic_user_voice_add);
                    int dimensionPixelOffset3 = userModifyMiniVoiceView.getResources().getDimensionPixelOffset(R.dimen.dp_7);
                    appCompatImageView3.setPadding(dimensionPixelOffset3, dimensionPixelOffset3, dimensionPixelOffset3, dimensionPixelOffset3);
                    a9b.e(qgeVar.f, (String) null, (SvgaLoading.SourceType) null, false, 14);
                    CommonViewExtKt.setGone(qgeVar.b);
                    CommonViewExtKt.setGone(qgeVar.h);
                    CommonViewExtKt.setVisible(qgeVar.g);
                } else {
                    AppCompatImageView appCompatImageView4 = qgeVar.d;
                    TextView textView2 = qgeVar.h;
                    CommonViewExtKt.setVisible(appCompatImageView4);
                    appCompatImageView4.setImageResource(R.mipmap.ic_user_voice2);
                    int dimensionPixelOffset4 = userModifyMiniVoiceView.getResources().getDimensionPixelOffset(R.dimen.dp_0);
                    appCompatImageView4.setPadding(dimensionPixelOffset4, dimensionPixelOffset4, dimensionPixelOffset4, dimensionPixelOffset4);
                    a9b.e(qgeVar.f, (String) null, (SvgaLoading.SourceType) null, false, 14);
                    a9b.e(qgeVar.e, (String) null, (SvgaLoading.SourceType) null, false, 14);
                    CommonViewExtKt.setVisible(qgeVar.c);
                    CommonViewExtKt.setVisible(qgeVar.b);
                    CommonViewExtKt.setVisible(textView2);
                    CommonViewExtKt.setGone(qgeVar.g);
                    textView2.setText(privateAudioDTO.getAudioSeconds() + "\"");
                }
                if (privateAudioDTO != null) {
                    userModifyMiniVoiceView.d = false;
                    mediaPlayer3 = userModifyMiniVoiceView.c;
                    if (mediaPlayer3 != null) {
                        mediaPlayer3.reset();
                    }
                    userModifyMiniVoiceView.e = false;
                    mediaPlayer4 = userModifyMiniVoiceView.c;
                    if (mediaPlayer4 != null) {
                        mediaPlayer4.setDataSource(privateAudioDTO.getAudioUrl());
                    }
                    mediaPlayer5 = userModifyMiniVoiceView.c;
                    if (mediaPlayer5 != null) {
                        mediaPlayer5.prepareAsync();
                    }
                }
                if (privateAudioDTO == null) {
                    mediaPlayer = userModifyMiniVoiceView.c;
                    if (mediaPlayer != null) {
                        mediaPlayer.stop();
                    }
                    mediaPlayer2 = userModifyMiniVoiceView.c;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.reset();
                    }
                }
            }
            wi wiVar11 = this.i;
            if (wiVar11 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.visible(wiVar11.f, userInfo.isOuterTube() || userInfo.isSuperRoomManger() || userInfo.isOfficialUser());
            wi wiVar12 = this.i;
            if (wiVar12 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            CommonViewExtKt.visible(wiVar12.q, userInfo.isOuterTube() || userInfo.isSuperRoomManger() || userInfo.isOfficialUser());
            wi wiVar13 = this.i;
            if (wiVar13 != null) {
                wiVar13.h.setCheckedNoEvent(userInfo.getOfficialSignStatus() == 1);
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    public final void o1(boolean z, UserPhoto userPhoto) {
        List list;
        Uri uriFromFile = Uri.fromFile(getTakePhotoTempFile());
        getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), z);
        if (this.f) {
            getTakePhotoImpl().enableVideo(Boolean.FALSE);
            getTakePhotoImpl().enablePhoto(Boolean.TRUE);
        } else {
            TakePhoto takePhotoImpl = getTakePhotoImpl();
            UserInfo userInfo = this.d;
            boolean z2 = false;
            takePhotoImpl.enableVideo(Boolean.valueOf((userInfo != null ? userInfo.getPrivateVideoDTO() : null) == null || (userPhoto != null && userPhoto.isVideo())));
            TakePhoto takePhotoImpl2 = getTakePhotoImpl();
            UserInfo userInfo2 = this.d;
            if (((userInfo2 == null || (list = userInfo2.privatePhoto) == null) ? 0 : list.size()) < 5 || (userPhoto != null && !userPhoto.isVideo())) {
                z2 = true;
            }
            takePhotoImpl2.enablePhoto(Boolean.valueOf(z2));
        }
        if (z) {
            getTakePhotoImpl().onPickFromGalleryWithCrop(uriFromFile, new CropOptions.Builder().setWithOwnCrop(true).create());
        } else {
            getTakePhotoImpl().onPickFromCaptureWithCrop(uriFromFile, new CropOptions.Builder().setWithOwnCrop(true).create());
        }
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo countryInfo;
        if (intent != null) {
            CountryInfo countryInfo2 = null;
            Intent intent2 = i2 == -1 ? intent : null;
            if (intent2 != null) {
                if (i == 3 || i == 4) {
                    String stringExtra = intent2.getStringExtra(i == 3 ? "contentNick" : "content");
                    UserInfo userInfo = new UserInfo();
                    userInfo.uid = fo2.c(IAuthCore.class).getCurrentUid();
                    if (i == 3) {
                        userInfo.nick = stringExtra;
                        wi wiVar = this.i;
                        if (wiVar == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        wiVar.o.setText(stringExtra);
                    } else {
                        userInfo.userDesc = stringExtra;
                        wi wiVar2 = this.i;
                        if (wiVar2 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        wiVar2.n.setText(stringExtra);
                    }
                    this.f = false;
                    this.e = -1;
                    IUserCore iUserCoreC = fo2.c(IUserCore.class);
                    if (iUserCoreC != null) {
                        iUserCoreC.requestUpdateUserInfo(userInfo);
                    }
                } else if (i == 10001) {
                    CountryInfo parcelableExtra = intent2.getParcelableExtra("selectedCountry");
                    UserInfo userInfo2 = this.d;
                    if (userInfo2 != null && (countryInfo = userInfo2.countryInfo) != null) {
                        if (parcelableExtra != null && !countryInfo.getCountryShort().equals(parcelableExtra.getCountryShort())) {
                            countryInfo2 = countryInfo;
                        }
                        if (countryInfo2 != null) {
                            UserInfo userInfo3 = new UserInfo();
                            userInfo3.uid = this.c;
                            userInfo3.countryInfo = parcelableExtra;
                            this.f = false;
                            this.e = -1;
                            IUserCore iUserCoreC2 = fo2.c(IUserCore.class);
                            if (iUserCoreC2 != null) {
                                iUserCoreC2.requestUpdateUserInfo(userInfo3);
                            }
                        }
                    }
                }
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    public final void onCreate(Bundle bundle) {
        ConsumerSingleObserver consumerSingleObserver;
        hxb cacheUserInfoByUid;
        super.onCreate(bundle);
        wi wiVarInflate = wi.inflate(getLayoutInflater());
        wiVarInflate.getClass();
        this.i = wiVarInflate;
        setContentView(wiVarInflate.getRoot());
        this.c = getIntent().getLongExtra("USER_ID", 0L);
        IUserCore iUserCoreC = fo2.c(IUserCore.class);
        final int i = 0;
        if (iUserCoreC == null || (cacheUserInfoByUid = iUserCoreC.getCacheUserInfoByUid(this.c)) == null) {
            consumerSingleObserver = null;
        } else {
            consumerSingleObserver = new ConsumerSingleObserver(new m0d(new g2c(this, 26), 29), new uwd(new l4d(26), i));
            cacheUserInfoByUid.d(consumerSingleObserver);
        }
        addDisposable(consumerSingleObserver);
        wi wiVar = this.i;
        if (wiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        AppToolBar appToolBar = wiVar.k;
        final int i2 = 1;
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
        back(appToolBar);
        d1(this.d);
        wi wiVar2 = this.i;
        if (wiVar2 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar2.b.setOnClickListener(new View.OnClickListener() { // from class: iwd
            public final void onClick(View view) {
                int i3 = UserInfoModifyActivity.m;
                this.a.b1(true, null);
            }
        });
        wi wiVar3 = this.i;
        if (wiVar3 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar3.c.setOnClickListener(new View.OnClickListener() { // from class: mwd
            public final void onClick(View view) {
                int i3 = UserInfoModifyActivity.m;
                UserInfoModifyActivity userInfoModifyActivity = this.a;
                userInfoModifyActivity.startActivityForResult(new Intent(userInfoModifyActivity, SelectCountryActivity.class), RtcEngineEvent.EvtType.EVT_LOOKUP_CHANNEL_SUCCESS);
            }
        });
        wi wiVar4 = this.i;
        if (wiVar4 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar4.m.setOnClickListener(new View.OnClickListener() { // from class: nwd
            public final void onClick(View view) {
                int i3 = UserInfoModifyActivity.m;
                UserInfoModifyActivity userInfoModifyActivity = this.a;
                userInfoModifyActivity.startActivityForResult(new Intent(userInfoModifyActivity, SelectCountryActivity.class), RtcEngineEvent.EvtType.EVT_LOOKUP_CHANNEL_SUCCESS);
            }
        });
        wi wiVar5 = this.i;
        if (wiVar5 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar5.a.setOnClickListener(new View.OnClickListener() { // from class: owd
            public final void onClick(View view) {
                int i3 = UserInfoModifyActivity.m;
                this.a.X0();
            }
        });
        wi wiVar6 = this.i;
        if (wiVar6 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar6.l.setOnClickListener(new View.OnClickListener() { // from class: pwd
            public final void onClick(View view) {
                int i3 = UserInfoModifyActivity.m;
                this.a.X0();
            }
        });
        wi wiVar7 = this.i;
        if (wiVar7 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar7.e.setOnClickListener(new View.OnClickListener() { // from class: qwd
            public final void onClick(View view) {
                int i3 = UserInfoModifyActivity.m;
                UserInfoModifyActivity userInfoModifyActivity = this.a;
                Intent intent = new Intent(userInfoModifyActivity, ModifyUserInfoActivity.class);
                intent.putExtra("type", 3);
                userInfoModifyActivity.startActivityForResult(intent, 3);
            }
        });
        wi wiVar8 = this.i;
        if (wiVar8 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar8.o.setOnClickListener(new View.OnClickListener() { // from class: rwd
            public final void onClick(View view) {
                int i3 = UserInfoModifyActivity.m;
                UserInfoModifyActivity userInfoModifyActivity = this.a;
                Intent intent = new Intent(userInfoModifyActivity, ModifyUserInfoActivity.class);
                intent.putExtra("type", 3);
                userInfoModifyActivity.startActivityForResult(intent, 3);
            }
        });
        wi wiVar9 = this.i;
        if (wiVar9 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar9.j.setOnClickListener(new View.OnClickListener() { // from class: swd
            public final void onClick(View view) {
                int i3 = UserInfoModifyActivity.m;
                UserInfoModifyActivity userInfoModifyActivity = this.a;
                Intent intent = new Intent(userInfoModifyActivity, ModifyUserInfoActivity.class);
                intent.putExtra("type", 4);
                userInfoModifyActivity.startActivityForResult(intent, 4);
            }
        });
        wi wiVar10 = this.i;
        if (wiVar10 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar10.n.setOnClickListener(new View.OnClickListener() { // from class: twd
            public final void onClick(View view) {
                int i3 = UserInfoModifyActivity.m;
                UserInfoModifyActivity userInfoModifyActivity = this.a;
                Intent intent = new Intent(userInfoModifyActivity, ModifyUserInfoActivity.class);
                intent.putExtra("type", 4);
                userInfoModifyActivity.startActivityForResult(intent, 4);
            }
        });
        wi wiVar11 = this.i;
        if (wiVar11 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar11.g.c(this);
        wi wiVar12 = this.i;
        if (wiVar12 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar12.i.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: jwd
            public final /* synthetic */ UserInfoModifyActivity b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i3 = i2;
                UserInfoModifyActivity userInfoModifyActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = UserInfoModifyActivity.m;
                        compoundButton.getClass();
                        userInfoModifyActivity.f = false;
                        userInfoModifyActivity.e = -1;
                        UserInfo userInfo = new UserInfo();
                        userInfo.uid = userInfoModifyActivity.c;
                        userInfo.setOfficialSignStatus(z ? 1 : 0);
                        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                        userInfo.setLurkStatus(cacheLoginUserInfo != null ? cacheLoginUserInfo.getLurkStatus() : 0);
                        UserInfo cacheLoginUserInfo2 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                        if (cacheLoginUserInfo2 != null) {
                            cacheLoginUserInfo2.setOfficialSignStatus(userInfo.getOfficialSignStatus());
                        }
                        IUserCore iUserCoreC2 = fo2.c(IUserCore.class);
                        if (iUserCoreC2 != null) {
                            iUserCoreC2.requestUpdateUserInfo(userInfo);
                        }
                        if (!z) {
                            SingleToastUtil.showToast(R.string.admin_visible_close);
                        } else {
                            SingleToastUtil.showToast(R.string.admin_visible_open);
                        }
                        break;
                    default:
                        int i5 = UserInfoModifyActivity.m;
                        compoundButton.getClass();
                        userInfoModifyActivity.f = false;
                        userInfoModifyActivity.e = -1;
                        UserInfo userInfo2 = new UserInfo();
                        userInfo2.uid = userInfoModifyActivity.c;
                        userInfo2.setLurkStatus(z ? 1 : 0);
                        UserInfo cacheLoginUserInfo3 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                        userInfo2.setOfficialSignStatus(cacheLoginUserInfo3 != null ? cacheLoginUserInfo3.getOfficialSignStatus() : 0);
                        UserInfo cacheLoginUserInfo4 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                        if (cacheLoginUserInfo4 != null) {
                            cacheLoginUserInfo4.setLurkStatus(userInfo2.getLurkStatus());
                        }
                        IUserCore iUserCoreC3 = fo2.c(IUserCore.class);
                        if (iUserCoreC3 != null) {
                            iUserCoreC3.requestUpdateUserInfo(userInfo2);
                        }
                        if (!z) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_turn_off_the_online_logo);
                        } else {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_turn_on_the_online_logo);
                        }
                        break;
                }
            }
        });
        wi wiVar13 = this.i;
        if (wiVar13 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar13.h.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: jwd
            public final /* synthetic */ UserInfoModifyActivity b;

            {
                this.b = this;
            }

            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i3 = i;
                UserInfoModifyActivity userInfoModifyActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = UserInfoModifyActivity.m;
                        compoundButton.getClass();
                        userInfoModifyActivity.f = false;
                        userInfoModifyActivity.e = -1;
                        UserInfo userInfo = new UserInfo();
                        userInfo.uid = userInfoModifyActivity.c;
                        userInfo.setOfficialSignStatus(z ? 1 : 0);
                        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                        userInfo.setLurkStatus(cacheLoginUserInfo != null ? cacheLoginUserInfo.getLurkStatus() : 0);
                        UserInfo cacheLoginUserInfo2 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                        if (cacheLoginUserInfo2 != null) {
                            cacheLoginUserInfo2.setOfficialSignStatus(userInfo.getOfficialSignStatus());
                        }
                        IUserCore iUserCoreC2 = fo2.c(IUserCore.class);
                        if (iUserCoreC2 != null) {
                            iUserCoreC2.requestUpdateUserInfo(userInfo);
                        }
                        if (!z) {
                            SingleToastUtil.showToast(R.string.admin_visible_close);
                        } else {
                            SingleToastUtil.showToast(R.string.admin_visible_open);
                        }
                        break;
                    default:
                        int i5 = UserInfoModifyActivity.m;
                        compoundButton.getClass();
                        userInfoModifyActivity.f = false;
                        userInfoModifyActivity.e = -1;
                        UserInfo userInfo2 = new UserInfo();
                        userInfo2.uid = userInfoModifyActivity.c;
                        userInfo2.setLurkStatus(z ? 1 : 0);
                        UserInfo cacheLoginUserInfo3 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                        userInfo2.setOfficialSignStatus(cacheLoginUserInfo3 != null ? cacheLoginUserInfo3.getOfficialSignStatus() : 0);
                        UserInfo cacheLoginUserInfo4 = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                        if (cacheLoginUserInfo4 != null) {
                            cacheLoginUserInfo4.setLurkStatus(userInfo2.getLurkStatus());
                        }
                        IUserCore iUserCoreC3 = fo2.c(IUserCore.class);
                        if (iUserCoreC3 != null) {
                            iUserCoreC3.requestUpdateUserInfo(userInfo2);
                        }
                        if (!z) {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_turn_off_the_online_logo);
                        } else {
                            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Click_to_turn_on_the_online_logo);
                        }
                        break;
                }
            }
        });
        wi wiVar14 = this.i;
        if (wiVar14 == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar14.d.setOnClickListener(new View.OnClickListener() { // from class: kwd
            public final void onClick(View view) {
                UserInfoModifyActivity userInfoModifyActivity = this.a;
                UserInfo userInfo = userInfoModifyActivity.d;
                if (userInfo != null) {
                    if (userInfo.getPrivateAudioDTO() == null) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Information_page_recording_page_1740);
                        userInfoModifyActivity.checkPermission(new gwd(userInfoModifyActivity, 4), R.string.ask_again, new String[]{"android.permission.RECORD_AUDIO"});
                    } else {
                        ArrayList arrayList = new ArrayList(2);
                        arrayList.add(new te1(userInfoModifyActivity.getString(R.string.delete), new xrd(2, userInfoModifyActivity, userInfo)));
                        arrayList.add(new te1(userInfoModifyActivity.getString(R.string.audio_record), new gwd(userInfoModifyActivity, 3)));
                        userInfoModifyActivity.getDialogManager().h(arrayList, new te1(userInfoModifyActivity.getString(R.string.cancel), new qvd(2)));
                    }
                }
            }
        });
        wi wiVar15 = this.i;
        if (wiVar15 != null) {
            wiVar15.z.setOnClickListener(new View.OnClickListener() { // from class: lwd
                public final void onClick(View view) {
                    UserInfoModifyActivity userInfoModifyActivity = this.a;
                    UserInfo userInfo = userInfoModifyActivity.d;
                    if (userInfo != null) {
                        if (userInfo.getPrivateAudioDTO() == null) {
                            userInfoModifyActivity.checkPermission(new gwd(userInfoModifyActivity, 5), R.string.ask_again, new String[]{"android.permission.RECORD_AUDIO"});
                            return;
                        }
                        wi wiVar16 = userInfoModifyActivity.i;
                        if (wiVar16 == null) {
                            Intrinsics.h("_binding");
                            throw null;
                        }
                        UserModifyMiniVoiceView userModifyMiniVoiceView = wiVar16.z;
                        qge qgeVar = userModifyMiniVoiceView.b;
                        int i3 = 1;
                        if (userModifyMiniVoiceView.c == null) {
                            MediaPlayer mediaPlayer = new MediaPlayer();
                            mediaPlayer.setLooping(false);
                            mediaPlayer.setAudioStreamType(3);
                            userModifyMiniVoiceView.c = mediaPlayer;
                            mediaPlayer.setOnPreparedListener(new zu1(userModifyMiniVoiceView, i3));
                            MediaPlayer mediaPlayer2 = userModifyMiniVoiceView.c;
                            if (mediaPlayer2 != null) {
                                mediaPlayer2.setOnCompletionListener(new av1(userModifyMiniVoiceView, 2));
                            }
                            UserPrivateMediaDTO userPrivateMediaDTO = userModifyMiniVoiceView.a;
                            if (userPrivateMediaDTO != null) {
                                userModifyMiniVoiceView.e = false;
                                MediaPlayer mediaPlayer3 = userModifyMiniVoiceView.c;
                                if (mediaPlayer3 != null) {
                                    mediaPlayer3.setDataSource(userPrivateMediaDTO.getAudioUrl());
                                }
                                MediaPlayer mediaPlayer4 = userModifyMiniVoiceView.c;
                                if (mediaPlayer4 != null) {
                                    mediaPlayer4.prepareAsync();
                                }
                            }
                        }
                        MediaPlayer mediaPlayer5 = userModifyMiniVoiceView.c;
                        if (mediaPlayer5 != null && mediaPlayer5.isPlaying()) {
                            userModifyMiniVoiceView.I();
                            userModifyMiniVoiceView.d = false;
                            return;
                        }
                        userModifyMiniVoiceView.d = true;
                        if (userModifyMiniVoiceView.e) {
                            try {
                                MediaPlayer mediaPlayer6 = userModifyMiniVoiceView.c;
                                if (mediaPlayer6 != null) {
                                    mediaPlayer6.start();
                                }
                                userModifyMiniVoiceView.J();
                                CommonViewExtKt.setGone(qgeVar.d);
                                a9b.f(qgeVar.f, "roommode/music_play.svga");
                                CommonViewExtKt.setGone(qgeVar.c);
                                a9b.f(qgeVar.e, "roommode/music_play2.svga");
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            });
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.uid != this.c) {
                userInfo = null;
            }
            if (userInfo != null) {
                getDialogManager().b();
                this.d = userInfo;
                d1(userInfo);
            }
        }
    }

    public final void onPause() {
        super/*com.wooya.mobile.base.activity.BaseMvpActivity*/.onPause();
        wi wiVar = this.i;
        if (wiVar != null) {
            wiVar.z.I();
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestAddPhoto() {
        toast(getString(R.string.upload_success_wait_review));
        this.e = 0;
        getDialogManager().b();
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestAddPhotoFaith(String str) {
        str.getClass();
        this.e = 0;
        getDialogManager().b();
        toast(str);
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestDeletePhoto() {
        getDialogManager().b();
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestDeletePhotoFaith(String str) {
        str.getClass();
        toast(getString(R.string.operate_failed_check_net));
        getDialogManager().b();
        toast(str);
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestReplacePhoto() {
        toast(getString(R.string.upload_success_wait_review));
        this.e = 0;
        getDialogManager().b();
        wi wiVar = this.i;
        if (wiVar != null) {
            wiVar.g.e = null;
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestReplacePhotoFaith(String str) {
        str.getClass();
        this.e = 0;
        getDialogManager().b();
        wi wiVar = this.i;
        if (wiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar.g.e = null;
        toast(str);
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.uid != this.c) {
                userInfo = null;
            }
            if (userInfo != null) {
                getDialogManager().b();
                this.d = userInfo;
                d1(userInfo);
            }
        }
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestUserInfoUpdate(UserInfo userInfo) {
        getDialogManager().b();
        if (userInfo != null) {
            if (userInfo.uid != this.c) {
                userInfo = null;
            }
            if (userInfo != null) {
                if (this.f) {
                    this.f = false;
                    toast(getString(R.string.upload_success_wait_review));
                } else {
                    int i = this.e;
                    if (i == 1 || i == 2) {
                        toast(getString(R.string.upload_success_wait_review));
                        this.e = 0;
                        this.f = false;
                    }
                }
                d1(userInfo);
            }
        }
        getMvpPresenter().getClass();
        GameManager.doRequestGameConfig(null);
    }

    @co2(coreClientClass = IUserClient.class)
    public final void onRequestUserInfoUpdateError(int i, String str, UserInfo userInfo) {
        UserInfo cacheLoginUserInfo;
        CountryInfo countryInfo;
        str.getClass();
        userInfo.getClass();
        getDialogManager().b();
        wi wiVar = this.i;
        if (wiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar.g.e = null;
        IUserCore iUserCoreC = fo2.c(IUserCore.class);
        if (iUserCoreC != null && (cacheLoginUserInfo = iUserCoreC.getCacheLoginUserInfo()) != null && (countryInfo = cacheLoginUserInfo.countryInfo) != null) {
            countryInfo.getCountryNameStr(this);
        }
        CountryInfo countryInfo2 = userInfo.countryInfo;
        if (countryInfo2 != null) {
            countryInfo2.getCountryNameStr(this);
        }
        if (i == 2103) {
            pia.S(this);
            toast(str);
        } else if (i != 12016) {
            toast(str);
        } else {
            getDialogManager().m(str, true, new rkc(userInfo, 16));
        }
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUpload(final String str, String str2) {
        str.getClass();
        if (!Intrinsics.b(str2, this.h)) {
            if (Intrinsics.b(str2, this.g)) {
                IUserCore iUserCoreC = fo2.c(IUserCore.class);
                UserInfo userInfo = new UserInfo();
                userInfo.uid = fo2.c(IAuthCore.class).getCurrentUid();
                userInfo.avatar = str;
                iUserCoreC.requestUpdateUserInfo(userInfo);
                wi wiVar = this.i;
                if (wiVar != null) {
                    wiVar.g.e = null;
                    return;
                } else {
                    Intrinsics.h("_binding");
                    throw null;
                }
            }
            return;
        }
        int i = this.e;
        if (i == 1) {
            IUserCore iUserCoreC2 = fo2.c(IUserCore.class);
            if (iUserCoreC2 != null) {
                iUserCoreC2.requestAddPhoto(str);
                return;
            }
            return;
        }
        if (i == 2) {
            wi wiVar2 = this.i;
            if (wiVar2 == null) {
                Intrinsics.h("_binding");
                throw null;
            }
            UserPhoto selectUserPhoto = wiVar2.g.getSelectUserPhoto();
            if (selectUserPhoto != null) {
                if (!selectUserPhoto.isVideo()) {
                    IUserCore iUserCoreC3 = fo2.c(IUserCore.class);
                    if (iUserCoreC3 != null) {
                        iUserCoreC3.replacePhoto(selectUserPhoto, str);
                        return;
                    }
                    return;
                }
                final MinePresenter mvpPresenter = getMvpPresenter();
                long pid = selectUserPhoto.getPid();
                mvpPresenter.getClass();
                fxd fxdVar = mvpPresenter.a;
                HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.wooya.mobile.ui.me.presenter.MinePresenter$videoDeleteReplace$1
                    public final void onFailure(int i2, String str3) {
                        MinePresenter minePresenter = mvpPresenter;
                        if (minePresenter.getMvpView() != null) {
                            SingleToastUtil.showToast(str3);
                            c66 mvpView = minePresenter.getMvpView();
                            mvpView.getClass();
                            mvpView.dismissDialog();
                        }
                    }

                    public final void onSuccess(String str3, Object obj) {
                        c66 mvpView = mvpPresenter.getMvpView();
                        if (mvpView != null) {
                            mvpView.t6(str);
                        }
                    }

                    public final void onFinish() {
                    }
                };
                Map defaultParams = fxdVar.getDefaultParams();
                defaultParams.put("aid", String.valueOf(pid));
                fxdVar.postRequest(UriProvider.videoDelete(), defaultParams, httpRequestCallBack);
            }
        }
    }

    @co2(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str) {
        if (Intrinsics.b(str, this.h)) {
            toast(getString(R.string.operate_failed_check_net));
            this.e = 0;
            getDialogManager().b();
            wi wiVar = this.i;
            if (wiVar != null) {
                wiVar.g.e = null;
                return;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
        if (Intrinsics.b(str, this.g)) {
            toast(getString(R.string.upload_failed));
            getDialogManager().b();
            wi wiVar2 = this.i;
            if (wiVar2 != null) {
                wiVar2.g.e = null;
            } else {
                Intrinsics.h("_binding");
                throw null;
            }
        }
    }

    public final void q4(long j) {
        String dateTimeString = TimeUtils.getDateTimeString(j, "yyyy-MM-dd");
        this.f = false;
        this.e = -1;
        IUserCore iUserCoreC = fo2.c(IUserCore.class);
        if (iUserCoreC != null) {
            UserInfo userInfo = new UserInfo();
            IAuthCore iAuthCoreC = fo2.c(IAuthCore.class);
            userInfo.uid = iAuthCoreC != null ? iAuthCoreC.getCurrentUid() : 0L;
            userInfo.birthStr = dateTimeString;
            iUserCoreC.requestUpdateUserInfo(userInfo);
        }
    }

    public final void t2() {
        fo2.c(IUserCore.class).updateCurrentUserInfo();
    }

    public final void t6(String str) {
        IUserCore iUserCoreC = fo2.c(IUserCore.class);
        if (iUserCoreC != null) {
            iUserCoreC.requestAddPhoto(str);
        }
    }

    public final void takeCancel() {
        this.e = 0;
        this.f = false;
        wi wiVar = this.i;
        if (wiVar != null) {
            wiVar.g.e = null;
        } else {
            Intrinsics.h("_binding");
            throw null;
        }
    }

    public final void takeFail(TResult tResult, String str) {
        this.e = 0;
        this.f = false;
        wi wiVar = this.i;
        if (wiVar == null) {
            Intrinsics.h("_binding");
            throw null;
        }
        wiVar.g.e = null;
        toast(str);
    }

    public final void takeSuccess(TResult tResult) {
        if (tResult != null) {
            if (tResult.getImage() == null || !StringUtils.isNotEmpty(tResult.getImage().getCompressPath())) {
                tResult = null;
            }
            if (tResult != null) {
                String compressPath = tResult.getImage().getCompressPath();
                compressPath.getClass();
                if (kotlin.text.d.k(compressPath, "mp4", false)) {
                    if (hh1.x(this, Uri.parse(tResult.getImage().getCompressPath()))[2].intValue() > 30000) {
                        SingleToastUtil.showToast(R.string.record_video_tip1);
                        return;
                    }
                    String compressPath2 = tResult.getImage().getCompressPath();
                    UserInfo userInfo = this.d;
                    Intent intentPutExtra = new Intent(this, RecordUserVideoActivity.class).putExtra("initVideoPath", compressPath2).putExtra("reViewMode", true).putExtra("isReplace", (userInfo != null ? userInfo.getPrivateVideoDTO() : null) != null);
                    intentPutExtra.getClass();
                    this.k.a(intentPutExtra);
                    return;
                }
                String compressPath3 = tResult.getImage().getCompressPath();
                compressPath3.getClass();
                if (kotlin.text.d.k(compressPath3, "gif", false)) {
                    AppGlobalVariable appGlobalVariable = AppGlobalVariable.INSTANCE;
                    if (!appGlobalVariable.enableUploadGif()) {
                        SingleToastUtil.showToast(BasicConfig.INSTANCE.getStringFromId(R.string.upload_avatar_gif_level_tip, new Object[]{String.valueOf(appGlobalVariable.enableUpLoadLevel())}));
                        return;
                    } else if (tResult.getImage().getSize() > 2097152) {
                        SingleToastUtil.showToast(R.string.upload_avatar_gif_big_tip);
                        return;
                    }
                }
                if (this.f) {
                    getDialogManager().p();
                    IFileCore iFileCoreC = fo2.c(IFileCore.class);
                    if (iFileCoreC != null) {
                        iFileCoreC.upload(new File(tResult.getImage().getCompressPath()), this.g);
                    }
                    String compressPath4 = tResult.getImage().getCompressPath();
                    compressPath4.getClass();
                    if (kotlin.text.d.k(compressPath4, ".gif", false)) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Use_GIF_as_avatar_1660);
                    }
                }
                int i = this.e;
                if (i == 1 || i == 2) {
                    getDialogManager().p();
                    IFileCore iFileCoreC2 = fo2.c(IFileCore.class);
                    if (iFileCoreC2 != null) {
                        iFileCoreC2.upload(new File(tResult.getImage().getCompressPath()), this.h);
                    }
                    String compressPath5 = tResult.getImage().getCompressPath();
                    compressPath5.getClass();
                    if (kotlin.text.d.k(compressPath5, ".gif", false)) {
                        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Upload_GIF_in_the_album_1660);
                    }
                }
            }
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}
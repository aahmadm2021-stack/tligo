package com.wooya.mobile.room.roompk;

import com.wooya.mobile.R;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.room.bean.roompk.AudioPkRecordBean;
import com.tongdaxing.xchat_core.room.bean.roompk.AudioPkRecordDetailBean;
import com.tongdaxing.xchat_core.room.bean.roompk.ImAudioPkScoreBean;
import com.tongdaxing.xchat_core.room.bean.roompk.ImAudioPkSenderBean;
import com.tongdaxing.xchat_core.room.bean.roompk.ImVoiceRoomResultBean;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.roompk.adapter.AudioRoomPkRecordListAdapter;
import com.wooya.mobile.room.roompk.presenter.AudioRoomPkPresenter;
import defpackage.o46;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@ev2(AudioRoomPkPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class AudioRoomPkRecordDialog extends BaseMvpListStatusDialogFragment<AudioRoomPkRecordListAdapter, o46, AudioRoomPkPresenter> implements o46 {
    public xm3 f;
    public long g;

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        AudioRoomPkRecordListAdapter audioRoomPkRecordListAdapter = new AudioRoomPkRecordListAdapter();
        audioRoomPkRecordListAdapter.setOnItemChildClickListener(this);
        return audioRoomPkRecordListAdapter;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.e(this.e, this.g);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.e(this.e, this.g);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        AudioRoomPkPresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.e(this.e, this.g);
        }
    }

    public final boolean isCancelable() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onBindView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        int i = xm3.b;
        DataBinderMapperImpl dataBinderMapperImpl = r23.a;
        xm3 xm3VarInflateInternal = hbe.inflateInternal(layoutInflater, R.layout.dialog_party_room_pk_record, viewGroup, false, (Object) null);
        xm3VarInflateInternal.getClass();
        this.f = xm3VarInflateInternal;
        View root = xm3VarInflateInternal.getRoot();
        root.getClass();
        return root;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        this.g = roomInfo != null ? roomInfo.getRoomId() : 0L;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x014a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:81:0x010a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0129  */
    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AudioPkRecordBean audioPkRecordBean;
        int joinCount;
        Integer numValueOf;
        int joinCount2;
        Integer numValueOf2;
        float winRate;
        Float fValueOf;
        float winRate2;
        Float fValueOf2;
        int result;
        Integer numValueOf3;
        float pkScore;
        Float fValueOf3;
        float pkScore2;
        Float fValueOf4;
        ImAudioPkSenderBean roomUser;
        List data = ((AudioRoomPkRecordListAdapter) this.c).getData();
        data.getClass();
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (audioPkRecordBean = (AudioPkRecordBean) data.get(i)) == null) {
            return;
        }
        AudioPkRecordDetailBean left = audioPkRecordBean.getLeft();
        AudioPkRecordDetailBean right = (left == null || left.getGroupNo() != 1) ? audioPkRecordBean.getRight() : audioPkRecordBean.getLeft();
        AudioPkRecordDetailBean left2 = audioPkRecordBean.getLeft();
        AudioPkRecordDetailBean left3 = (left2 == null || left2.getGroupNo() != 1) ? audioPkRecordBean.getLeft() : audioPkRecordBean.getRight();
        boolean zIsMySelf = fo2.c(IAuthCore.class).isMySelf((right == null || (roomUser = right.getRoomUser()) == null) ? 0L : roomUser.uid);
        ImVoiceRoomResultBean imVoiceRoomResultBean = new ImVoiceRoomResultBean();
        imVoiceRoomResultBean.setRunningRecordId(-1);
        if (zIsMySelf) {
            if (right != null) {
                joinCount = right.getJoinCount();
                numValueOf = Integer.valueOf(joinCount);
            } else {
                numValueOf = null;
            }
        } else if (left3 != null) {
            joinCount = left3.getJoinCount();
            numValueOf = Integer.valueOf(joinCount);
        } else {
            numValueOf = null;
        }
        imVoiceRoomResultBean.setJoinCount(numValueOf != null ? numValueOf.intValue() : 0);
        if (zIsMySelf) {
            if (left3 != null) {
                joinCount2 = left3.getJoinCount();
                numValueOf2 = Integer.valueOf(joinCount2);
            } else {
                numValueOf2 = null;
            }
        } else if (right != null) {
            joinCount2 = right.getJoinCount();
            numValueOf2 = Integer.valueOf(joinCount2);
        } else {
            numValueOf2 = null;
        }
        imVoiceRoomResultBean.setOtherJoinCount(numValueOf2 != null ? numValueOf2.intValue() : 0);
        if (zIsMySelf) {
            if (right != null) {
                winRate = right.getWinRate();
                fValueOf = Float.valueOf(winRate);
            } else {
                fValueOf = null;
            }
        } else if (left3 != null) {
            winRate = left3.getWinRate();
            fValueOf = Float.valueOf(winRate);
        } else {
            fValueOf = null;
        }
        imVoiceRoomResultBean.setWinRate(fValueOf != null ? fValueOf.floatValue() : 0.0f);
        if (zIsMySelf) {
            if (left3 != null) {
                winRate2 = left3.getWinRate();
                fValueOf2 = Float.valueOf(winRate2);
            } else {
                fValueOf2 = null;
            }
        } else if (right != null) {
            winRate2 = right.getWinRate();
            fValueOf2 = Float.valueOf(winRate2);
        } else {
            fValueOf2 = null;
        }
        imVoiceRoomResultBean.setOtherWinRate(fValueOf2 != null ? fValueOf2.floatValue() : 0.0f);
        if (zIsMySelf) {
            if (right != null) {
                result = right.getResult();
                numValueOf3 = Integer.valueOf(result);
            } else {
                numValueOf3 = null;
            }
        } else if (left3 != null) {
            result = left3.getResult();
            numValueOf3 = Integer.valueOf(result);
        } else {
            numValueOf3 = null;
        }
        imVoiceRoomResultBean.setResult(numValueOf3 != null ? numValueOf3.intValue() : 0);
        if (zIsMySelf) {
            if (right != null) {
                pkScore = right.getPkScore();
                fValueOf3 = Float.valueOf(pkScore);
            } else {
                fValueOf3 = null;
            }
        } else if (left3 != null) {
            pkScore = left3.getPkScore();
            fValueOf3 = Float.valueOf(pkScore);
        } else {
            fValueOf3 = null;
        }
        imVoiceRoomResultBean.setPkScore(fValueOf3 != null ? fValueOf3.floatValue() : 0.0f);
        if (zIsMySelf) {
            if (left3 != null) {
                pkScore2 = left3.getPkScore();
                fValueOf4 = Float.valueOf(pkScore2);
            } else {
                fValueOf4 = null;
            }
        } else if (right != null) {
            pkScore2 = right.getPkScore();
            fValueOf4 = Float.valueOf(pkScore2);
        } else {
            fValueOf4 = null;
        }
        imVoiceRoomResultBean.setOtherPkScore(fValueOf4 != null ? fValueOf4.floatValue() : 0.0f);
        imVoiceRoomResultBean.setBattleMinutes(audioPkRecordBean.getBattleMinutes());
        Unit unit = Unit.a;
        ImAudioPkSenderBean roomUser2 = right != null ? right.getRoomUser() : null;
        ImAudioPkSenderBean roomUser3 = left3 != null ? left3.getRoomUser() : null;
        List<ImAudioPkScoreBean> receiveList = right != null ? right.getReceiveList() : null;
        ArrayList arrayList = receiveList instanceof ArrayList ? (ArrayList) receiveList : null;
        List<ImAudioPkScoreBean> receiveList2 = left3 != null ? left3.getReceiveList() : null;
        ArrayList arrayList2 = receiveList2 instanceof ArrayList ? (ArrayList) receiveList2 : null;
        List<ImAudioPkSenderBean> sendList = right != null ? right.getSendList() : null;
        ArrayList arrayList3 = sendList instanceof ArrayList ? (ArrayList) sendList : null;
        List<ImAudioPkSenderBean> sendList2 = left3 != null ? left3.getSendList() : null;
        AudioRoomPkResultDialog audioRoomPkResultDialogG = br.G(0L, false, false, imVoiceRoomResultBean, roomUser2, roomUser3, arrayList, arrayList2, arrayList3, sendList2 instanceof ArrayList ? (ArrayList) sendList2 : null, Math.min(audioPkRecordBean.getPkTime(), ((long) (audioPkRecordBean.getBattleMinutes() * 60)) * 1000), zIsMySelf);
        a0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        audioRoomPkResultDialogG.show(childFragmentManager, "AudioRoomPkResultDialog");
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        xm3 xm3Var = this.f;
        if (xm3Var != null) {
            xm3Var.a.setOnClickListener(new View.OnClickListener() { // from class: ye0
                public final void onClick(View view2) {
                    this.a.dismiss();
                }
            });
        } else {
            Intrinsics.h("binding");
            throw null;
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void setWindowLayout(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (window != null) {
            window.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        }
        if (window != null) {
            window.setGravity(80);
        }
    }

    @Override // defpackage.o46
    public final void w1(List list) {
        T6(list);
    }
}
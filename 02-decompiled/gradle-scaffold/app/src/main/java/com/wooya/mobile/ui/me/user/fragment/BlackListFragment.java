package com.wooya.mobile.ui.me.user.fragment;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.tongdaxing.xchat_core.user.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.core.user.IUserCore;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.me.presenter.BlackPresenter;
import com.wooya.mobile.ui.me.user.fragment.BlackListFragment;
import com.wooya.mobile.ui.message.adapter.BlackUserAdapter;
import defpackage.s46;
import defpackage.u41;
import defpackage.v41;
import defpackage.vnd;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

@ev2(BlackPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 */
public final class BlackListFragment extends BaseMvpListFragment<BlackUserAdapter, s46, BlackPresenter> implements s46 {
    public final ta7 f;
    public final ta7 g;

    public BlackListFragment() {
        final int i = 0;
        this.f = kotlin.a.b(new Function0(this) { // from class: t41
            public final /* synthetic */ BlackListFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x004c  */
            /* JADX WARN: Code duplicated, block: B:31:0x0073  */
            /* JADX WARN: Code duplicated, block: B:42:0x009a  */
            public final Object invoke() {
                RoomInfo roomInfo;
                RoomInfo roomInfo2;
                RoomInfo roomInfo3;
                int i2 = i;
                BlackListFragment blackListFragment = this.b;
                switch (i2) {
                    case 0:
                        Bundle arguments = blackListFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("type", 0) : 0);
                    default:
                        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                        Object obj = null;
                        List roomIdList = cacheLoginUserInfo != null ? cacheLoginUserInfo.getRoomIdList() : null;
                        int iIntValue = ((Number) blackListFragment.f.getValue()).intValue();
                        long roomId = 0;
                        if (iIntValue == 1) {
                            if (roomIdList != null) {
                                for (Object obj2 : roomIdList) {
                                    if (((RoomInfo) obj2).getType() == 3) {
                                        obj = obj2;
                                        roomInfo3 = (RoomInfo) obj;
                                        if (roomInfo3 != null) {
                                            roomId = roomInfo3.getRoomId();
                                        }
                                    }
                                }
                                roomInfo3 = (RoomInfo) obj;
                                if (roomInfo3 != null) {
                                    roomId = roomInfo3.getRoomId();
                                }
                            }
                        } else if (iIntValue == 2) {
                            if (roomIdList != null) {
                                for (Object obj3 : roomIdList) {
                                    if (((RoomInfo) obj3).getType() == 6) {
                                        obj = obj3;
                                        roomInfo2 = (RoomInfo) obj;
                                        if (roomInfo2 != null) {
                                            roomId = roomInfo2.getRoomId();
                                        }
                                    }
                                }
                                roomInfo2 = (RoomInfo) obj;
                                if (roomInfo2 != null) {
                                    roomId = roomInfo2.getRoomId();
                                }
                            }
                        } else if (iIntValue == 3 && roomIdList != null) {
                            for (Object obj4 : roomIdList) {
                                if (((RoomInfo) obj4).getType() == 8) {
                                    obj = obj4;
                                    roomInfo = (RoomInfo) obj;
                                    if (roomInfo != null) {
                                        roomId = roomInfo.getRoomId();
                                    }
                                }
                            }
                            roomInfo = (RoomInfo) obj;
                            if (roomInfo != null) {
                                roomId = roomInfo.getRoomId();
                            }
                        }
                        return Long.valueOf(roomId);
                }
            }
        });
        final int i2 = 1;
        this.g = kotlin.a.b(new Function0(this) { // from class: t41
            public final /* synthetic */ BlackListFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x004c  */
            /* JADX WARN: Code duplicated, block: B:31:0x0073  */
            /* JADX WARN: Code duplicated, block: B:42:0x009a  */
            public final Object invoke() {
                RoomInfo roomInfo;
                RoomInfo roomInfo2;
                RoomInfo roomInfo3;
                int i3 = i2;
                BlackListFragment blackListFragment = this.b;
                switch (i3) {
                    case 0:
                        Bundle arguments = blackListFragment.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("type", 0) : 0);
                    default:
                        UserInfo cacheLoginUserInfo = fo2.c(IUserCore.class).getCacheLoginUserInfo();
                        Object obj = null;
                        List roomIdList = cacheLoginUserInfo != null ? cacheLoginUserInfo.getRoomIdList() : null;
                        int iIntValue = ((Number) blackListFragment.f.getValue()).intValue();
                        long roomId = 0;
                        if (iIntValue == 1) {
                            if (roomIdList != null) {
                                for (Object obj2 : roomIdList) {
                                    if (((RoomInfo) obj2).getType() == 3) {
                                        obj = obj2;
                                        roomInfo3 = (RoomInfo) obj;
                                        if (roomInfo3 != null) {
                                            roomId = roomInfo3.getRoomId();
                                        }
                                    }
                                }
                                roomInfo3 = (RoomInfo) obj;
                                if (roomInfo3 != null) {
                                    roomId = roomInfo3.getRoomId();
                                }
                            }
                        } else if (iIntValue == 2) {
                            if (roomIdList != null) {
                                for (Object obj3 : roomIdList) {
                                    if (((RoomInfo) obj3).getType() == 6) {
                                        obj = obj3;
                                        roomInfo2 = (RoomInfo) obj;
                                        if (roomInfo2 != null) {
                                            roomId = roomInfo2.getRoomId();
                                        }
                                    }
                                }
                                roomInfo2 = (RoomInfo) obj;
                                if (roomInfo2 != null) {
                                    roomId = roomInfo2.getRoomId();
                                }
                            }
                        } else if (iIntValue == 3 && roomIdList != null) {
                            for (Object obj4 : roomIdList) {
                                if (((RoomInfo) obj4).getType() == 8) {
                                    obj = obj4;
                                    roomInfo = (RoomInfo) obj;
                                    if (roomInfo != null) {
                                        roomId = roomInfo.getRoomId();
                                    }
                                }
                            }
                            roomInfo = (RoomInfo) obj;
                            if (roomInfo != null) {
                                roomId = roomInfo.getRoomId();
                            }
                        }
                        return Long.valueOf(roomId);
                }
            }
        });
    }

    public final BaseQuickAdapter W6() {
        BlackUserAdapter blackUserAdapter = new BlackUserAdapter();
        blackUserAdapter.setOnItemClickListener(new u41(this));
        blackUserAdapter.setOnItemChildClickListener(new v41(this));
        return blackUserAdapter;
    }

    public final void c7() {
        getMvpPresenter().a(((Number) this.f.getValue()).intValue(), ((BaseMvpListFragment) this).e, ((Number) this.g.getValue()).longValue());
    }

    public final void d7() {
        getMvpPresenter().a(((Number) this.f.getValue()).intValue(), ((BaseMvpListFragment) this).e, ((Number) this.g.getValue()).longValue());
    }

    @Override // defpackage.s46
    public final void onRemoveBlacklist(long j) {
        BlackUserAdapter blackUserAdapter = (BlackUserAdapter) ((BaseMvpListFragment) this).c;
        List data = blackUserAdapter.getData();
        data.getClass();
        Iterator it = data.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            vnd vndVar = (vnd) it.next();
            if (vndVar != null && vndVar.a == j) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            blackUserAdapter.getData().remove(i);
            blackUserAdapter.notifyItemRemoved(i);
        }
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        c7();
    }
}
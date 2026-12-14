package com.wooya.mobile.room.youtube;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.international.widget.tags.RtlTagFlowLayout;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.youtube.YoutubeSearchResultBean;
import com.tongdaxing.xchat_framework.util.config.SpEvent;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.wooya.mobile.room.avroom.widget.msg.KeyBoardEditText;
import com.wooya.mobile.room.partymode.presenter.PartyModePresenter;
import com.wooya.mobile.room.youtube.VideoSearchDialog;
import defpackage.b9d;
import defpackage.cgb;
import defpackage.iy1;
import defpackage.n66;
import defpackage.uwd;
import defpackage.xrd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@ev2(PartyModePresenter.class)
public final class VideoSearchDialog extends BaseMvpListStatusDialogFragment<VideoSearchAdapter, n66, PartyModePresenter> implements n66 {
    public final ta7 f;
    public final ta7 g;
    public final ta7 h;
    public String i;
    public KeyBoardEditText j;
    public Group k;
    public View l;
    public RtlTagFlowLayout m;
    public String n;
    public VideoDetailWebFragment o;

    public VideoSearchDialog() {
        b9d b9dVar = new b9d(this, 25);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f = a.a(lazyThreadSafetyMode, b9dVar);
        this.g = a.a(lazyThreadSafetyMode, new c6e(3));
        this.h = a.a(lazyThreadSafetyMode, new c6e(4));
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final BaseQuickAdapter W6() {
        VideoSearchAdapter videoSearchAdapter = new VideoSearchAdapter();
        videoSearchAdapter.setOnItemClickListener(new xrd(7, videoSearchAdapter, this));
        return videoSearchAdapter;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void X6() {
        T6(EmptyList.INSTANCE);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void c7() {
        this.n = null;
        PartyModePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            long jLongValue = ((Number) this.f.getValue()).longValue();
            String str = this.i;
            if (str == null) {
                str = UiStateKt.toastDefault;
            }
            mvpPresenter.b(jLongValue, str, this.n);
        }
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public final void d7() {
        this.n = null;
        PartyModePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            long jLongValue = ((Number) this.f.getValue()).longValue();
            String str = this.i;
            if (str == null) {
                str = UiStateKt.toastDefault;
            }
            mvpPresenter.b(jLongValue, str, this.n);
        }
    }

    public final List e7() {
        return (List) this.h.getValue();
    }

    public final Json f7() {
        return (Json) this.g.getValue();
    }

    public final void g7() {
        e7().clear();
        String[] strArrKey_names = f7().key_names();
        ArrayList arrayList = new ArrayList(strArrKey_names.length);
        for (String str : strArrKey_names) {
            if (str != null && str.length() != 0) {
                e7().add(str);
            }
            arrayList.add(Unit.a);
        }
        if (e7().size() <= 0) {
            Group group = this.k;
            if (group != null) {
                group.setVisibility(8);
                return;
            } else {
                Intrinsics.h("groupSearchHistory");
                throw null;
            }
        }
        List listE7 = e7();
        listE7.getClass();
        Collections.reverse(listE7);
        Group group2 = this.k;
        if (group2 == null) {
            Intrinsics.h("groupSearchHistory");
            throw null;
        }
        group2.setVisibility(0);
        cgb cgbVar = new cgb(e7(), 1, this);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        if (iff.Q(contextRequireContext)) {
            RtlTagFlowLayout rtlTagFlowLayout = this.m;
            if (rtlTagFlowLayout == null) {
                Intrinsics.h("flowSearch");
                throw null;
            }
            rtlTagFlowLayout.setGravity(1);
        }
        RtlTagFlowLayout rtlTagFlowLayout2 = this.m;
        if (rtlTagFlowLayout2 == null) {
            Intrinsics.h("flowSearch");
            throw null;
        }
        rtlTagFlowLayout2.setAdapter(cgbVar);
        RtlTagFlowLayout rtlTagFlowLayout3 = this.m;
        if (rtlTagFlowLayout3 == null) {
            Intrinsics.h("flowSearch");
            throw null;
        }
        rtlTagFlowLayout3.setOnTagClickListener(new rdc(this, 28));
    }

    public final void h7() {
        KeyBoardEditText keyBoardEditText = this.j;
        if (keyBoardEditText == null) {
            Intrinsics.h("searchEdit");
            throw null;
        }
        String string = StringsKt.b0(String.valueOf(keyBoardEditText.getText())).toString();
        if (string.length() == 0 || string.equals(this.i)) {
            return;
        }
        KeyBoardEditText keyBoardEditText2 = this.j;
        if (keyBoardEditText2 == null) {
            Intrinsics.h("searchEdit");
            throw null;
        }
        String strValueOf = String.valueOf(keyBoardEditText2.getText());
        int length = strValueOf.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = strValueOf.charAt(!z ? i : length) <= ' ';
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String string2 = strValueOf.subSequence(i, length + 1).toString();
        if (!TextUtils.isEmpty(string2)) {
            String[] strArrKey_names = f7().key_names();
            if (strArrKey_names.length > 9) {
                f7().remove(strArrKey_names[0]);
            }
            f7().set(string2, UiStateKt.toastDefault);
            ml2.F(SpEvent.search_youtube_history, f7().toString());
            g7();
        }
        showLoading();
        this.i = string;
        this.n = null;
        if (!TextUtils.isEmpty(string)) {
            Group group = this.k;
            if (group == null) {
                Intrinsics.h("groupSearchHistory");
                throw null;
            }
            CommonViewExtKt.visible(group, false);
            View view = this.l;
            if (view == null) {
                Intrinsics.h("ivYoutube");
                throw null;
            }
            CommonViewExtKt.visible(view, true);
        }
        PartyModePresenter mvpPresenter = getMvpPresenter();
        if (mvpPresenter != null) {
            mvpPresenter.b(((Number) this.f.getValue()).longValue(), string, this.n);
        }
    }

    @Override // defpackage.n66
    public final void o(YoutubeSearchResultBean youtubeSearchResultBean) {
        this.n = youtubeSearchResultBean != null ? youtubeSearchResultBean.getNextPageToken() : null;
        T6(youtubeSearchResultBean != null ? youtubeSearchResultBean.getItems() : null);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        getChildFragmentManager().g0("VideoDetailWebFragment_RESULT", this, new uwd(this, 15));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        view.findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: l7e
            public final void onClick(View view2) {
                this.a.dismiss();
            }
        });
        view.findViewById(R.id.iv_search_clear_history).setOnClickListener(new View.OnClickListener() { // from class: m7e
            public final void onClick(View view2) {
                ml2.F(SpEvent.search_youtube_history, UiStateKt.toastDefault);
                VideoSearchDialog videoSearchDialog = this.a;
                videoSearchDialog.f7().clear();
                videoSearchDialog.g7();
            }
        });
        view.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: n7e
            public final void onClick(View view2) {
                this.a.h7();
            }
        });
        KeyBoardEditText keyBoardEditTextFindViewById = view.findViewById(R.id.search_edit);
        keyBoardEditTextFindViewById.getClass();
        this.j = keyBoardEditTextFindViewById;
        View viewFindViewById = view.findViewById(R.id.ivYoutube);
        viewFindViewById.getClass();
        this.l = viewFindViewById;
        KeyBoardEditText keyBoardEditText = this.j;
        if (keyBoardEditText == null) {
            Intrinsics.h("searchEdit");
            throw null;
        }
        keyBoardEditText.setOnEditorActionListener(new iy1(this, 12));
        Group groupFindViewById = view.findViewById(R.id.group_search_history);
        groupFindViewById.getClass();
        this.k = groupFindViewById;
        RtlTagFlowLayout rtlTagFlowLayoutFindViewById = view.findViewById(R.id.flow_search);
        rtlTagFlowLayoutFindViewById.getClass();
        this.m = rtlTagFlowLayoutFindViewById;
        g7();
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setContentLayout() {
        return R.layout.dialog_youtube_video_search;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final int setGravity() {
        return 80;
    }

    @Override // com.wooya.mobile.base.fragment.BaseMvpStatusDialogFragment
    public final boolean setOnTouchOutSideCancel() {
        return true;
    }
}
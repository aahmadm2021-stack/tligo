package com.wooya.mobile.ui.family.fragment;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tongdaxing.xchat_core.family.FamilyApplyBean;
import com.tongdaxing.xchat_core.family.FamilyApplyListBean;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.family.adapter.FamilyHomeApplysAdapter;
import com.wooya.mobile.ui.family.presenter.FamilyPresenter;
import defpackage.d24;
import defpackage.l56;
import defpackage.sr4;
import defpackage.tr4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;

@ev2(FamilyPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Family / Club Role Hierarchy
 * Detected Roles: Family / Club Hierarchy (Leader vs Admin vs Member)
 * Domain Role Signals: FamilyApplyBean, FamilyApplyListBean, FamilyHomeApplysAdapter, FamilyHomeApplysFragment, familyApplyListBean, familyHomeApplysAdapter
 * Key Role Branches:
 *   - L127 [Family / Club Role]: if (((FamilyApplyBean) familyHomeApplysAdapter.getData().get(i)).getApplyId() == j) {
 */
public final class FamilyHomeApplysFragment extends BaseMvpListFragment<FamilyHomeApplysAdapter, l56, FamilyPresenter> implements l56 {
    public boolean f;
    public final ta7 g = a.b(new d24(this, 20));

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.util.Collections$UnmodifiableCollection.add(Collections.java:1138)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @Override // defpackage.l56
    public final void D0(int r4, long r5) {
        /*
            r3 = this;
            switch(r4) {
                case 2100008: goto La;
                case 2100009: goto La;
                case 2100010: goto La;
                case 2100011: goto La;
                case 2100012: goto La;
                default: goto L3;
            }
        L3:
            switch(r4) {
                case 2100018: goto La;
                case 2100019: goto La;
                default: goto L6;
            }
        L6:
            switch(r4) {
                case 2100027: goto La;
                case 2100028: goto La;
                default: goto L9;
            }
        L9:
            goto L40
        La:
            com.chad.library.adapter.base.BaseQuickAdapter r3 = r3.c
            com.wooya.mobile.ui.family.adapter.FamilyHomeApplysAdapter r3 = (com.wooya.mobile.ui.family.adapter.FamilyHomeApplysAdapter) r3
            java.util.List r4 = r3.getData()
            int r4 = r4.size()
            r0 = 0
        L17:
            if (r0 >= r4) goto L40
            java.util.List r1 = r3.getData()
            java.lang.Object r1 = r1.get(r0)
            com.tongdaxing.xchat_core.family.FamilyApplyBean r1 = (com.tongdaxing.xchat_core.family.FamilyApplyBean) r1
            long r1 = r1.getApplyId()
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto L3d
            java.util.List r4 = r3.getData()
            java.lang.Object r4 = r4.get(r0)
            com.tongdaxing.xchat_core.family.FamilyApplyBean r4 = (com.tongdaxing.xchat_core.family.FamilyApplyBean) r4
            r5 = -1
            r4.setStatus(r5)
            r3.notifyItemChanged(r0)
            return
        L3d:
            int r0 = r0 + 1
            goto L17
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wooya.mobile.ui.family.fragment.FamilyHomeApplysFragment.D0(int, long):void");
    }

    @Override // defpackage.l56
    public final void H1(FamilyApplyListBean familyApplyListBean) {
        T6(familyApplyListBean != null ? familyApplyListBean.getFamilyApplyJoinRecords() : null);
    }

    public final BaseQuickAdapter W6() {
        FamilyHomeApplysAdapter familyHomeApplysAdapter = new FamilyHomeApplysAdapter();
        familyHomeApplysAdapter.setOnItemClickListener(new sr4(this));
        familyHomeApplysAdapter.setOnItemChildClickListener(new tr4(this));
        return familyHomeApplysAdapter;
    }

    public final void c7() {
        getMvpPresenter().g(((BaseMvpListFragment) this).e, ((Number) this.g.getValue()).longValue());
    }

    public final void e7(boolean z) {
        getMvpPresenter().g(((BaseMvpListFragment) this).e, ((Number) this.g.getValue()).longValue());
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.f) {
            return;
        }
        this.f = true;
        onReloadData();
    }

    @Override // defpackage.l56
    public final void v5(long j, boolean z) {
        FamilyHomeApplysAdapter familyHomeApplysAdapter = (FamilyHomeApplysAdapter) ((BaseMvpListFragment) this).c;
        int size = familyHomeApplysAdapter.getData().size();
        for (int i = 0; i < size; i++) {
            if (((FamilyApplyBean) familyHomeApplysAdapter.getData().get(i)).getApplyId() == j) { // [ROLE: Family / Club Role]
                ((FamilyApplyBean) familyHomeApplysAdapter.getData().get(i)).setStatus(z ? 1 : 2);
                familyHomeApplysAdapter.notifyItemChanged(i);
                break;
            }
        }
        Bundle bundle = new Bundle();
        Unit unit = Unit.a;
        getParentFragmentManager().f0(bundle, "FamilyHomeApplysFragment_RESULT");
    }

    public final void Y6() {
    }
}
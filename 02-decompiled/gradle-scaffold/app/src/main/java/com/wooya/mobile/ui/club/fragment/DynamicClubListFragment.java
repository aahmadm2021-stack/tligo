package com.wooya.mobile.ui.club.fragment;

import com.wooya.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jph.takephoto.app.TakePhotoFragmentDialog;
import com.tongdaxing.xchat_core.AppViewModel;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubBean;
import com.tongdaxing.xchat_core.dynamic.club.DynamicClubListBean;
import com.tongdaxing.xchat_core.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.state.UiStateKt;
import com.tongdaxing.xchat_core.statistic.FirebaseEventId;
import com.tongdaxing.xchat_core.utils.FirebaseStatisticManager;
import com.wooya.mobile.base.fragment.BaseMvpFragment;
import com.wooya.mobile.base.fragment.BaseMvpListFragment;
import com.wooya.mobile.ui.club.activity.DynamicClubDetailActivity;
import com.wooya.mobile.ui.club.activity.DynamicClubModifyActivity;
import com.wooya.mobile.ui.club.adapter.DynamicClubListAdapter;
import com.wooya.mobile.ui.dynamic.presenter.DynamicPresenter;
import com.wooya.mobile.ui.widget.dialog.CommonWarringDialog;
import defpackage.a34;
import defpackage.bn6;
import defpackage.f14;
import defpackage.g14;
import defpackage.j56;
import defpackage.lzb;
import defpackage.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@ev2(DynamicPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 * Domain Role Signals: roleType
 * Key Role Branches:
 *   - L311 [Moderator / Ban]: if (roleType == 1) {
 */
public final class DynamicClubListFragment extends BaseMvpListFragment<DynamicClubListAdapter, j56, DynamicPresenter> implements j56, bg4, arb, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {
    public boolean f;
    public final ta7 g = a.b(new p81(this, 29));
    public a34 h;
    public CommonWarringDialog i;

        @m43(c = "com.wooya.mobile.ui.club.fragment.DynamicClubListFragment$onItemChildClick$1", f = "DynamicClubListFragment.kt", l = {148}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        final /* synthetic */ DynamicClubBean $item;
        final /* synthetic */ View $view;
        private /* synthetic */ Object L$0;
        int label;

                @m43(c = "com.wooya.mobile.ui.club.fragment.DynamicClubListFragment$onItemChildClick$1$1", f = "DynamicClubListFragment.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class C٠٠٠٣1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ DynamicClubListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C٠٠٠٣1(DynamicClubListFragment dynamicClubListFragment, in2<? super C٠٠٠٣1> in2Var) {
                super(2, in2Var);
                this.this$0 = dynamicClubListFragment;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new C٠٠٠٣1(this.this$0, in2Var);
            }

            public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
                return create(np2Var, in2Var).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                jm3 dialogManager = this.this$0.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                return Unit.a;
            }
        }

                @m43(c = "com.wooya.mobile.ui.club.fragment.DynamicClubListFragment$onItemChildClick$1$2", f = "DynamicClubListFragment.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            final /* synthetic */ DynamicClubBean $data;
            final /* synthetic */ View $view;
            int label;
            final /* synthetic */ DynamicClubListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(DynamicClubListFragment dynamicClubListFragment, DynamicClubBean dynamicClubBean, View view, in2<? super AnonymousClass2> in2Var) {
                super(2, in2Var);
                this.this$0 = dynamicClubListFragment;
                this.$data = dynamicClubBean;
                this.$view = view;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new AnonymousClass2(this.this$0, this.$data, this.$view, in2Var);
            }

            public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
                return create(np2Var, in2Var).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                jm3 dialogManager = this.this$0.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.b();
                }
                DynamicClubBean dynamicClubBean = this.$data;
                Integer num = dynamicClubBean != null ? new Integer(dynamicClubBean.getRoleType()) : null;
                if (num != null && num.intValue() == 1) {
                    int i = DynamicClubModifyActivity.j;
                    Context contextRequireContext = this.this$0.requireContext();
                    contextRequireContext.getClass();
                    lzb.h0(contextRequireContext, this.$data);
                } else if (num != null && num.intValue() == 2) {
                    this.this$0.g7(this.$data, this.$view);
                }
                return Unit.a;
            }
        }

                @m43(c = "com.wooya.mobile.ui.club.fragment.DynamicClubListFragment$onItemChildClick$1$3", f = "DynamicClubListFragment.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ DynamicClubListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(DynamicClubListFragment dynamicClubListFragment, in2<? super AnonymousClass3> in2Var) {
                super(2, in2Var);
                this.this$0 = dynamicClubListFragment;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new AnonymousClass3(this.this$0, in2Var);
            }

            public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
                return create(np2Var, in2Var).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                jm3 dialogManager = this.this$0.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.b();
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DynamicClubBean dynamicClubBean, View view, in2<? super AnonymousClass1> in2Var) {
            super(2, in2Var);
            this.$item = dynamicClubBean;
            this.$view = view;
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            AnonymousClass1 anonymousClass1 = DynamicClubListFragment.this.new AnonymousClass1(this.$item, this.$view, in2Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            np2 np2Var = (np2) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i == 0) {
                    b.b(obj);
                    CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new C٠٠٠٣1(DynamicClubListFragment.this, null), 1, (Object) null);
                    DynamicPresenter mvpPresenter = DynamicClubListFragment.this.getMvpPresenter();
                    long clubId = this.$item.getClubId();
                    this.L$0 = np2Var;
                    this.label = 1;
                    obj = mvpPresenter.o(clubId, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        l10.k("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    b.b(obj);
                }
                CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new AnonymousClass2(DynamicClubListFragment.this, (DynamicClubBean) obj, this.$view, null), 1, (Object) null);
            } catch (Throwable unused) {
                CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new AnonymousClass3(DynamicClubListFragment.this, null), 1, (Object) null);
            }
            return Unit.a;
        }
    }

        @m43(c = "com.wooya.mobile.ui.club.fragment.DynamicClubListFragment$onItemChildClick$2", f = "DynamicClubListFragment.kt", l = {173}, m = "invokeSuspend", v = 2)
    final class AnonymousClass2 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        final /* synthetic */ DynamicClubBean $item;
        final /* synthetic */ View $view;
        private /* synthetic */ Object L$0;
        int label;

                @m43(c = "com.wooya.mobile.ui.club.fragment.DynamicClubListFragment$onItemChildClick$2$1", f = "DynamicClubListFragment.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ DynamicClubListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DynamicClubListFragment dynamicClubListFragment, in2<? super AnonymousClass1> in2Var) {
                super(2, in2Var);
                this.this$0 = dynamicClubListFragment;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new AnonymousClass1(this.this$0, in2Var);
            }

            public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
                return create(np2Var, in2Var).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                jm3 dialogManager = this.this$0.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                return Unit.a;
            }
        }

                @m43(c = "com.wooya.mobile.ui.club.fragment.DynamicClubListFragment$onItemChildClick$2$2", f = "DynamicClubListFragment.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class C٠٠٠٤2 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            final /* synthetic */ DynamicClubBean $data;
            final /* synthetic */ View $view;
            int label;
            final /* synthetic */ DynamicClubListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C٠٠٠٤2(DynamicClubListFragment dynamicClubListFragment, DynamicClubBean dynamicClubBean, View view, in2<? super C٠٠٠٤2> in2Var) {
                super(2, in2Var);
                this.this$0 = dynamicClubListFragment;
                this.$data = dynamicClubBean;
                this.$view = view;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new C٠٠٠٤2(this.this$0, this.$data, this.$view, in2Var);
            }

            public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
                return create(np2Var, in2Var).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                jm3 dialogManager = this.this$0.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.b();
                }
                DynamicClubBean dynamicClubBean = this.$data;
                if (dynamicClubBean != null) {
                    DynamicClubListFragment dynamicClubListFragment = this.this$0;
                    View view = this.$view;
                    a34 a34Var = dynamicClubListFragment.h;
                    if (a34Var != null) {
                        a34Var.d();
                    }
                    ArrayList arrayList = new ArrayList();
                    int roleType = dynamicClubBean.getRoleType();
                    int i = 3;
                    if (roleType == 1) { // [ROLE: Moderator / Ban]
                        String string = dynamicClubListFragment.getString(R.string.setting);
                        string.getClass();
                        arrayList.add(new bn6(string, -16777216, new f14(dynamicClubListFragment, dynamicClubBean, 0)));
                    } else if (roleType == 3) {
                        if (dynamicClubBean.getViewDynamic() == 0) {
                            String string2 = dynamicClubListFragment.getString(R.string.club_open_notify);
                            string2.getClass();
                            arrayList.add(new bn6(string2, -16777216, new f14(dynamicClubListFragment, dynamicClubBean, i)));
                        } else {
                            String string3 = dynamicClubListFragment.getString(R.string.club_close_notify);
                            string3.getClass();
                            arrayList.add(new bn6(string3, -16777216, new f14(dynamicClubListFragment, dynamicClubBean, 4)));
                        }
                    }
                    int i2 = 2;
                    if (dynamicClubBean.getRoleType() == 2) {
                        if (dynamicClubBean.getStatus() != 0) {
                            String string4 = dynamicClubListFragment.getString(R.string.club_managers_black_item);
                            string4.getClass();
                            arrayList.add(new bn6(string4, -16777216, new f14(dynamicClubListFragment, dynamicClubBean, 5)));
                        }
                        String string5 = dynamicClubListFragment.getString(R.string.resignation);
                        string5.getClass();
                        arrayList.add(new bn6(string5, -16777216, new f14(dynamicClubListFragment, dynamicClubBean, 6)));
                    }
                    if (dynamicClubBean.getRoleType() == 3) {
                        String string6 = dynamicClubListFragment.getString(R.string.club_exit);
                        string6.getClass();
                        arrayList.add(new bn6(string6, -43926, new f14(dynamicClubListFragment, dynamicClubBean, 7)));
                    }
                    String string7 = dynamicClubListFragment.getString(R.string.cancel);
                    string7.getClass();
                    arrayList.add(new bn6(string7, -16777216, new g14(dynamicClubListFragment, i2)));
                    Context contextRequireContext = dynamicClubListFragment.requireContext();
                    contextRequireContext.getClass();
                    a34 a34Var2 = new a34(contextRequireContext, arrayList, dynamicClubBean);
                    dynamicClubListFragment.h = a34Var2;
                    a34.l(a34Var2, view);
                }
                return Unit.a;
            }
        }

                @m43(c = "com.wooya.mobile.ui.club.fragment.DynamicClubListFragment$onItemChildClick$2$3", f = "DynamicClubListFragment.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ DynamicClubListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(DynamicClubListFragment dynamicClubListFragment, in2<? super AnonymousClass3> in2Var) {
                super(2, in2Var);
                this.this$0 = dynamicClubListFragment;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new AnonymousClass3(this.this$0, in2Var);
            }

            public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
                return create(np2Var, in2Var).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                jm3 dialogManager = this.this$0.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.b();
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DynamicClubBean dynamicClubBean, View view, in2<? super AnonymousClass2> in2Var) {
            super(2, in2Var);
            this.$item = dynamicClubBean;
            this.$view = view;
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            AnonymousClass2 anonymousClass2 = DynamicClubListFragment.this.new AnonymousClass2(this.$item, this.$view, in2Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            np2 np2Var = (np2) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i == 0) {
                    b.b(obj);
                    CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new AnonymousClass1(DynamicClubListFragment.this, null), 1, (Object) null);
                    DynamicPresenter mvpPresenter = DynamicClubListFragment.this.getMvpPresenter();
                    long clubId = this.$item.getClubId();
                    this.L$0 = np2Var;
                    this.label = 1;
                    obj = mvpPresenter.o(clubId, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        l10.k("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    b.b(obj);
                }
                CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new C٠٠٠٤2(DynamicClubListFragment.this, (DynamicClubBean) obj, this.$view, null), 1, (Object) null);
            } catch (Throwable unused) {
                CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new AnonymousClass3(DynamicClubListFragment.this, null), 1, (Object) null);
            }
            return Unit.a;
        }
    }

        @m43(c = "com.wooya.mobile.ui.club.fragment.DynamicClubListFragment$onItemChildClick$3", f = "DynamicClubListFragment.kt", l = {196}, m = "invokeSuspend", v = 2)
    final class AnonymousClass3 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
        final /* synthetic */ DynamicClubBean $item;
        final /* synthetic */ View $view;
        private /* synthetic */ Object L$0;
        int label;

                @m43(c = "com.wooya.mobile.ui.club.fragment.DynamicClubListFragment$onItemChildClick$3$1", f = "DynamicClubListFragment.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ DynamicClubListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DynamicClubListFragment dynamicClubListFragment, in2<? super AnonymousClass1> in2Var) {
                super(2, in2Var);
                this.this$0 = dynamicClubListFragment;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new AnonymousClass1(this.this$0, in2Var);
            }

            public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
                return create(np2Var, in2Var).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                jm3 dialogManager = this.this$0.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.p();
                }
                return Unit.a;
            }
        }

                @m43(c = "com.wooya.mobile.ui.club.fragment.DynamicClubListFragment$onItemChildClick$3$2", f = "DynamicClubListFragment.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            final /* synthetic */ DynamicClubBean $data;
            final /* synthetic */ View $view;
            int label;
            final /* synthetic */ DynamicClubListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(DynamicClubListFragment dynamicClubListFragment, DynamicClubBean dynamicClubBean, View view, in2<? super AnonymousClass2> in2Var) {
                super(2, in2Var);
                this.this$0 = dynamicClubListFragment;
                this.$data = dynamicClubBean;
                this.$view = view;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new AnonymousClass2(this.this$0, this.$data, this.$view, in2Var);
            }

            public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
                return create(np2Var, in2Var).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                jm3 dialogManager = this.this$0.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.b();
                }
                DynamicClubBean dynamicClubBean = this.$data;
                Integer num = dynamicClubBean != null ? new Integer(dynamicClubBean.getRoleType()) : null;
                if (num != null && num.intValue() == 1) {
                    int i = DynamicClubModifyActivity.j;
                    Context contextRequireContext = this.this$0.requireContext();
                    contextRequireContext.getClass();
                    lzb.h0(contextRequireContext, this.$data);
                } else if (num != null && num.intValue() == 2) {
                    this.this$0.g7(this.$data, this.$view);
                }
                return Unit.a;
            }
        }

                @m43(c = "com.wooya.mobile.ui.club.fragment.DynamicClubListFragment$onItemChildClick$3$3", f = "DynamicClubListFragment.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class C٠٠٠٥3 extends SuspendLambda implements Function2<np2, in2<? super Unit>, Object> {
            int label;
            final /* synthetic */ DynamicClubListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C٠٠٠٥3(DynamicClubListFragment dynamicClubListFragment, in2<? super C٠٠٠٥3> in2Var) {
                super(2, in2Var);
                this.this$0 = dynamicClubListFragment;
            }

            public final in2<Unit> create(Object obj, in2<?> in2Var) {
                return new C٠٠٠٥3(this.this$0, in2Var);
            }

            public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
                return create(np2Var, in2Var).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    l10.k("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                jm3 dialogManager = this.this$0.getDialogManager();
                if (dialogManager != null) {
                    dialogManager.b();
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(DynamicClubBean dynamicClubBean, View view, in2<? super AnonymousClass3> in2Var) {
            super(2, in2Var);
            this.$item = dynamicClubBean;
            this.$view = view;
        }

        public final in2<Unit> create(Object obj, in2<?> in2Var) {
            AnonymousClass3 anonymousClass3 = DynamicClubListFragment.this.new AnonymousClass3(this.$item, this.$view, in2Var);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        public final Object invoke(np2 np2Var, in2<? super Unit> in2Var) {
            return create(np2Var, in2Var).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            np2 np2Var = (np2) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i == 0) {
                    b.b(obj);
                    CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new AnonymousClass1(DynamicClubListFragment.this, null), 1, (Object) null);
                    DynamicPresenter mvpPresenter = DynamicClubListFragment.this.getMvpPresenter();
                    long clubId = this.$item.getClubId();
                    this.L$0 = np2Var;
                    this.label = 1;
                    obj = mvpPresenter.o(clubId, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        l10.k("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    b.b(obj);
                }
                CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new AnonymousClass2(DynamicClubListFragment.this, (DynamicClubBean) obj, this.$view, null), 1, (Object) null);
            } catch (Throwable unused) {
                CoroutineScopeExtKt.launchMain$default(np2Var, (dp2) null, new C٠٠٠٥3(DynamicClubListFragment.this, null), 1, (Object) null);
            }
            return Unit.a;
        }
    }

    public static final void h7(DynamicClubListFragment dynamicClubListFragment, DynamicClubBean dynamicClubBean) {
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.turn_on_circle_dynamic_push_1700);
        jm3 jm3Var = ((BaseMvpFragment) dynamicClubListFragment).mDialogManager;
        if (jm3Var != null) {
            jm3Var.p();
        }
        dynamicClubListFragment.getMvpPresenter().f(dynamicClubBean.getClubId(), true);
    }

    public static final void i7(DynamicClubListFragment dynamicClubListFragment, DynamicClubBean dynamicClubBean) {
        FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.turn_off_circle_dynamic_push_1700);
        jm3 jm3Var = ((BaseMvpFragment) dynamicClubListFragment).mDialogManager;
        if (jm3Var != null) {
            jm3Var.p();
        }
        dynamicClubListFragment.getMvpPresenter().f(dynamicClubBean.getClubId(), false);
    }

    public static final void j7(DynamicClubListFragment dynamicClubListFragment, DynamicClubBean dynamicClubBean) {
        if (dynamicClubListFragment.f7() == 0) {
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Circle_my_exit_circle_1700);
        }
        jm3 jm3Var = ((BaseMvpFragment) dynamicClubListFragment).mDialogManager;
        if (jm3Var != null) {
            jm3Var.p();
        }
        dynamicClubListFragment.getMvpPresenter().k(dynamicClubBean);
    }

    @Override // defpackage.j56
    public final void J0(DynamicClubListBean dynamicClubListBean) {
        if (f7() == 0 && ((BaseMvpListFragment) this).e == 1) {
            getParentFragmentManager().f0(ep.h(new Pair[]{new Pair("RESULT_COUNT", Integer.valueOf(dynamicClubListBean != null ? dynamicClubListBean.getDynamicCount() : 0))}), "DynamicClubListFragment_RESULT");
        }
        T6(dynamicClubListBean != null ? dynamicClubListBean.getList() : null);
    }

    @Override // defpackage.j56
    public final void O1(long j) {
        int iF7 = f7();
        if (iF7 == 0) {
            ((DynamicClubListAdapter) ((BaseMvpListFragment) this).c).e(j);
            if (((DynamicClubListAdapter) ((BaseMvpListFragment) this).c).getData().isEmpty()) {
                T6(EmptyList.INSTANCE);
                return;
            }
            return;
        }
        if (iF7 == 1) {
            ((DynamicClubListAdapter) ((BaseMvpListFragment) this).c).e(j);
            if (((DynamicClubListAdapter) ((BaseMvpListFragment) this).c).getData().isEmpty()) {
                T6(EmptyList.INSTANCE);
                return;
            }
            return;
        }
        if (iF7 == 2) {
            DynamicClubListAdapter dynamicClubListAdapter = (DynamicClubListAdapter) ((BaseMvpListFragment) this).c;
            List data = dynamicClubListAdapter.getData();
            data.getClass();
            Iterator it = data.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (((DynamicClubBean) it.next()).getClubId() == j) {
                    break;
                } else {
                    i++;
                }
            }
            if (i >= 0) {
                ((DynamicClubBean) dynamicClubListAdapter.getData().get(i)).setRoleType(0);
                dynamicClubListAdapter.notifyItemChanged(i);
            }
        }
    }

    @Override // defpackage.j56
    public final void S(long j) {
        TakePhotoFragmentDialog takePhotoFragmentDialog = this.i;
        if (takePhotoFragmentDialog != null) {
            takePhotoFragmentDialog.dismiss();
        }
        if (f7() == 1) {
            ((DynamicClubListAdapter) ((BaseMvpListFragment) this).c).e(j);
        }
    }

    public final boolean U6() {
        return f7() != 2;
    }

    public final BaseQuickAdapter W6() {
        DynamicClubListAdapter dynamicClubListAdapter = new DynamicClubListAdapter(f7());
        dynamicClubListAdapter.setOnItemClickListener(this);
        dynamicClubListAdapter.setOnItemChildClickListener(this);
        return dynamicClubListAdapter;
    }

    public final void c7() {
        int iF7 = f7();
        if (iF7 == 0) {
            getMvpPresenter().q(((BaseMvpListFragment) this).e);
        } else if (iF7 == 1) {
            getMvpPresenter().r(((BaseMvpListFragment) this).e);
        } else if (iF7 == 2) {
            getMvpPresenter().t(((BaseMvpListFragment) this).e);
        }
    }

    public final void e7(boolean z) {
        int iF7 = f7();
        if (iF7 == 0) {
            getMvpPresenter().q(((BaseMvpListFragment) this).e);
        } else if (iF7 == 1) {
            getMvpPresenter().r(((BaseMvpListFragment) this).e);
        } else if (iF7 == 2) {
            getMvpPresenter().t(((BaseMvpListFragment) this).e);
        }
    }

    public final int f7() {
        return ((Number) this.g.getValue()).intValue();
    }

    public final void g7(DynamicClubBean dynamicClubBean, View view) {
        a34 a34Var = this.h;
        if (a34Var != null) {
            a34Var.d();
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        if (dynamicClubBean.getStatus() != 0) {
            String string = getString(R.string.club_managers_black_item);
            string.getClass();
            arrayList.add(new bn6(string, -16777216, new f14(this, dynamicClubBean, i)));
        }
        String string2 = getString(R.string.resignation);
        string2.getClass();
        arrayList.add(new bn6(string2, -16777216, new f14(this, dynamicClubBean, 2)));
        String string3 = getString(R.string.cancel);
        string3.getClass();
        arrayList.add(new bn6(string3, -16777216, new g14(this, i)));
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        a34 a34Var2 = new a34(contextRequireContext, arrayList, dynamicClubBean);
        this.h = a34Var2;
        a34Var2.j(view, 2, 4, 0, 0);
    }

    @Override // defpackage.j56
    public final void getDynamicClubJoinSuccess(long j) {
        DynamicClubListAdapter dynamicClubListAdapter = (DynamicClubListAdapter) ((BaseMvpListFragment) this).c;
        if (dynamicClubListAdapter != null) {
            List data = dynamicClubListAdapter.getData();
            data.getClass();
            int i = 0;
            for (Object obj : data) {
                int i2 = i + 1;
                if (i < 0) {
                    y42.n();
                    throw null;
                }
                DynamicClubBean dynamicClubBean = (DynamicClubBean) obj;
                if (dynamicClubBean.getClubId() == j) {
                    dynamicClubBean.setRoleType(3);
                    dynamicClubListAdapter.notifyItemChanged(i);
                }
                i = i2;
            }
        }
    }

    public final void onDestroyView() {
        a34 a34Var = this.h;
        if (a34Var != null) {
            a34Var.d();
        }
        super.onDestroyView();
    }

    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data;
        DynamicClubBean dynamicClubBean;
        DynamicClubListAdapter dynamicClubListAdapter = (DynamicClubListAdapter) ((BaseMvpListFragment) this).c;
        if (dynamicClubListAdapter == null || (data = dynamicClubListAdapter.getData()) == null || (dynamicClubBean = (DynamicClubBean) CollectionsKt.N(i, data)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.ivJoin) {
            if (dynamicClubBean.getRoleType() != 0) {
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Circle_management_exit_circle_1700);
                getMvpPresenter().k(dynamicClubBean);
                return;
            }
            jm3 dialogManager = getDialogManager();
            if (dialogManager != null) {
                dialogManager.p();
            }
            FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Circle_management_join_circle_1700);
            getMvpPresenter().A(dynamicClubBean);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.ivSet) {
            CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new AnonymousClass1(dynamicClubBean, view, null), 1, (Object) null);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.ivMore) {
            CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new AnonymousClass2(dynamicClubBean, view, null), 1, (Object) null);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tvOp) {
            int iF7 = f7();
            if (iF7 == 0 || iF7 == 1) {
                CoroutineScopeExtKt.launchIo$default(c.a(this), (dp2) null, new AnonymousClass3(dynamicClubBean, view, null), 1, (Object) null);
                return;
            }
            if (iF7 == 2) {
                if (dynamicClubBean.getRoleType() != 0) {
                    FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Circle_management_exit_circle_1700);
                    getMvpPresenter().k(dynamicClubBean);
                    return;
                }
                jm3 dialogManager2 = getDialogManager();
                if (dialogManager2 != null) {
                    dialogManager2.p();
                }
                FirebaseStatisticManager.onFirebaseEvent(FirebaseEventId.Circle_management_join_circle_1700);
                getMvpPresenter().A(dynamicClubBean);
            }
        }
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data;
        DynamicClubBean dynamicClubBean;
        DynamicClubListAdapter dynamicClubListAdapter = (DynamicClubListAdapter) ((BaseMvpListFragment) this).c;
        if (dynamicClubListAdapter == null || (data = dynamicClubListAdapter.getData()) == null || (dynamicClubBean = (DynamicClubBean) CollectionsKt.N(i, data)) == null) {
            return;
        }
        DynamicClubListAdapter dynamicClubListAdapter2 = (DynamicClubListAdapter) ((BaseMvpListFragment) this).c;
        if (dynamicClubListAdapter2 != null) {
            long clubId = dynamicClubBean.getClubId();
            List data2 = dynamicClubListAdapter2.getData();
            data2.getClass();
            int i2 = 0;
            for (Object obj : data2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    y42.n();
                    throw null;
                }
                DynamicClubBean dynamicClubBean2 = (DynamicClubBean) obj;
                if (dynamicClubBean2.getClubId() == clubId) {
                    dynamicClubBean2.setUnreadCount(0);
                    dynamicClubListAdapter2.notifyItemChanged(i2);
                }
                i2 = i3;
            }
        }
        View viewFindViewById = view != null ? view.findViewById(R.id.ivAvatar) : null;
        View viewFindViewById2 = view != null ? view.findViewById(R.id.tvTitle) : null;
        if (viewFindViewById != null) {
            int i4 = DynamicClubDetailActivity.n;
            viewFindViewById.setTransitionName("CLUB_AVATAR_SHARE_VIEW_NAME");
        }
        if (viewFindViewById2 != null) {
            int i5 = DynamicClubDetailActivity.n;
            viewFindViewById2.setTransitionName("CLUB_NAME_SHARE_VIEW_NAME");
        }
        int i6 = DynamicClubDetailActivity.n;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        ArrayList arrayList = com.wooya.mobile.ui.dynamic.utils.a.c;
        Object obj2 = arrayList.get(i % arrayList.size());
        obj2.getClass();
        c42.D(fragmentActivityRequireActivity, dynamicClubBean, ((int[]) obj2)[1], new View[]{viewFindViewById, viewFindViewById2});
    }

    public final void onResume() {
        super/*com.hule.core.mvp.base.AbstractMvpFragment*/.onResume();
        if (this.f) {
            return;
        }
        this.f = true;
        onReloadData();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super/*com.wooya.mobile.base.fragment.BaseMvpFragment*/.onViewCreated(view, bundle);
        AppViewModel.Companion companion = AppViewModel.Companion;
        int i = 6;
        companion.get().getDynamicClubUserRoleState().e(getViewLifecycleOwner(), new u(i, new g14(this, 3)));
        companion.get().getDynamicClubDetailUpdate().e(getViewLifecycleOwner(), new u(i, new g14(this, 4)));
        companion.get().getDynamicClubRecentUpdate().e(getViewLifecycleOwner(), new u(i, new g14(this, 0)));
    }

    @Override // defpackage.j56
    public final void q2(long j, boolean z) {
        DynamicClubListAdapter dynamicClubListAdapter = (DynamicClubListAdapter) ((BaseMvpListFragment) this).c;
        List data = dynamicClubListAdapter.getData();
        data.getClass();
        int i = 0;
        for (Object obj : data) {
            int i2 = i + 1;
            if (i < 0) {
                y42.n();
                throw null;
            }
            DynamicClubBean dynamicClubBean = (DynamicClubBean) obj;
            if (dynamicClubBean.getClubId() == j) {
                dynamicClubBean.setViewDynamic(z ? 1 : 0);
                dynamicClubListAdapter.notifyItemChanged(i);
            }
            i = i2;
        }
    }
}
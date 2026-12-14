package net.mikaelzero.mojito.ui;

import com.wooya.mobile.R;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import com.tongdaxing.xchat_core.image.MojitoCoilImageLoader;
import defpackage.hzb;
import defpackage.i96;
import defpackage.jee;
import defpackage.k96;
import defpackage.m61;
import defpackage.m96;
import defpackage.mzb;
import defpackage.pb5;
import defpackage.tc5;
import defpackage.ur8;
import defpackage.xc9;
import defpackage.za6;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.mikaelzero.mojito.MojitoView;
import net.mikaelzero.mojito.ui.ImageMojitoActivity;
import net.mikaelzero.mojito.ui.ImageMojitoFragment;
import org.apache.commons.logging.impl.SimpleLog;

public final class ImageMojitoFragment extends Fragment implements xc9 {
    public tc5 a;
    public pb5 b;
    public mzb c;
    public MojitoCoilImageLoader d;
    public wa6 e;
    public hzb f;
    public final Handler g = new Handler(Looper.getMainLooper());

    public static void Z6(ImageMojitoFragment imageMojitoFragment, String str) {
        int i = 1;
        boolean z = !imageMojitoFragment.S6().getAutoLoadTarget();
        MojitoCoilImageLoader mojitoCoilImageLoader = imageMojitoFragment.d;
        if (mojitoCoilImageLoader == null) {
            return;
        }
        mzb mzbVar = imageMojitoFragment.c;
        mojitoCoilImageLoader.loadImage(mzbVar != null ? mzbVar.hashCode() : 0, Uri.parse(str), z, new m96(imageMojitoFragment, z, i));
    }

    public final void R6() {
        tc5 tc5Var = this.a;
        if (tc5Var == null) {
            return;
        }
        tc5Var.d.a(false);
    }

    public final pb5 S6() {
        pb5 pb5Var = this.b;
        if (pb5Var != null) {
            return pb5Var;
        }
        Intrinsics.h("fragmentConfig");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
    public final Integer[] T6(File file) {
        int attributeInt;
        Integer[] numArr;
        boolean z;
        BitmapFactory.Options options = new BitmapFactory.Options();
        boolean z2 = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        String path = file.getPath();
        path.getClass();
        try {
            attributeInt = new ExifInterface(path).getAttributeInt("Orientation", 0);
        } catch (Exception unused) {
            attributeInt = 0;
        }
        if (attributeInt == 5 || attributeInt == 6) {
            numArr = new Integer[]{Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth)};
        } else {
            numArr = (attributeInt == 7 || attributeInt == 8) ? new Integer[]{Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth)} : new Integer[]{Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight)};
        }
        int iIntValue = numArr[0].intValue();
        int iIntValue2 = numArr[1].intValue();
        hzb hzbVar = this.f;
        Boolean boolValueOf = null;
        if (hzbVar != null) {
            hzbVar.c = ((float) iIntValue2) > ((float) iIntValue) * 2.5f;
            if (iIntValue > iIntValue2 * 5) {
                double d = iIntValue;
                mzb mzbVar = hzbVar.a;
                if (mzbVar == null) {
                    Intrinsics.h("sketchImageView");
                    throw null;
                }
                if (d > ((double) v00.I(mzbVar.getContext())) * 1.5d) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            hzbVar.d = z;
            mzb mzbVar2 = hzbVar.a;
            if (mzbVar2 == null) {
                Intrinsics.h("sketchImageView");
                throw null;
            }
            za6 zoomer = mzbVar2.getZoomer();
            if (zoomer != null) {
                boolean z3 = hzbVar.c || hzbVar.d;
                if (zoomer.e != z3) {
                    zoomer.e = z3;
                    zoomer.d("setReadMode");
                }
            }
            boolean z4 = hzbVar.d;
            if (!hzbVar.c && !z4) {
                mzb mzbVar3 = hzbVar.a;
                if (mzbVar3 == null) {
                    Intrinsics.h("sketchImageView");
                    throw null;
                }
                mzbVar3.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            if (!hzbVar.c && !hzbVar.d) {
                z2 = false;
            }
            boolValueOf = Boolean.valueOf(z2);
        }
        if (boolValueOf != null && boolValueOf.booleanValue()) {
            iIntValue = v00.I(getContext());
            iIntValue2 = v00.H(getContext());
        }
        return new Integer[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)};
    }

    public final void U6(File file) {
        tc5 tc5Var = this.a;
        tc5Var.getClass();
        if (tc5Var.c.getVisibility() == 0) {
            tc5 tc5Var2 = this.a;
            tc5Var2.getClass();
            tc5Var2.c.setVisibility(8);
        }
        wa6 wa6Var = this.e;
        if (wa6Var == null) {
            return;
        }
        mzb mzbVar = this.c;
        mzbVar.getClass();
        Uri uriFromFile = Uri.fromFile(file);
        uriFromFile.getClass();
        wa6Var.h0(mzbVar, uriFromFile);
    }

    public final void V6() {
        boolean zIsFile = new File(S6().getOriginUrl()).isFile();
        Uri uriFromFile = zIsFile ? Uri.fromFile(new File(S6().getOriginUrl())) : Uri.parse(S6().getOriginUrl());
        MojitoCoilImageLoader mojitoCoilImageLoader = this.d;
        if (mojitoCoilImageLoader == null) {
            return;
        }
        mzb mzbVar = this.c;
        mojitoCoilImageLoader.loadImage(mzbVar != null ? mzbVar.hashCode() : 0, uriFromFile, !zIsFile, new k96(this));
    }

    public final void W6(boolean z) {
        int errorDrawableResId;
        wa6 wa6Var;
        int i = 0;
        if (!z) {
            if (S6().getErrorDrawableResId() != 0) {
                errorDrawableResId = S6().getErrorDrawableResId();
            } else {
                tl8 tl8Var = tl8.d;
                if (tl8Var.c == null) {
                    tl8Var.c = new i08(16);
                }
                errorDrawableResId = 0;
            }
            if (errorDrawableResId != 0 && (wa6Var = this.e) != null) {
                mzb mzbVar = this.c;
                mzbVar.getClass();
                wa6Var.r(mzbVar, errorDrawableResId);
            }
        }
        this.g.post(new i96(this, i));
    }

    public final void X6() {
        if (ImageMojitoActivity.k != null) {
            S6().getPosition();
        }
        if (getContext() instanceof ImageMojitoActivity) {
            ImageMojitoActivity context = getContext();
            if (context == null) {
                eqc.i("null cannot be cast to non-null type net.mikaelzero.mojito.ui.ImageMojitoActivity");
                return;
            }
            ImageMojitoActivity imageMojitoActivity = context;
            ImageMojitoActivity.i = null;
            ImageMojitoActivity.j = null;
            ImageMojitoActivity.k = null;
            imageMojitoActivity.d = null;
            imageMojitoActivity.g.clear();
            lzb.o = null;
            MojitoCoilImageLoader mojitoCoilImageLoader = tl8.d.a;
            if (mojitoCoilImageLoader != null) {
                mojitoCoilImageLoader.cancelAll();
            }
            imageMojitoActivity.finish();
            imageMojitoActivity.overridePendingTransition(0, 0);
        }
    }

    public final void Y6(boolean z, boolean z2) {
        i04 i04Var = ImageMojitoActivity.j;
        if (i04Var == null) {
            return;
        }
        if (z2) {
            View view = i04Var.e;
            if (view == null) {
                Intrinsics.h("viewInfoTop");
                throw null;
            }
            view.setVisibility(8);
            View view2 = i04Var.f;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            } else {
                Intrinsics.h("viewInfoBottom");
                throw null;
            }
        }
        if (z) {
            View view3 = i04Var.e;
            if (view3 == null) {
                Intrinsics.h("viewInfoTop");
                throw null;
            }
            view3.animate().translationY(0.0f);
            View view4 = i04Var.f;
            if (view4 != null) {
                view4.animate().translationY(0.0f);
            } else {
                Intrinsics.h("viewInfoBottom");
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a7(String str, int i, boolean z, int i2) {
        MojitoCoilImageLoader mojitoCoilImageLoader;
        if (!S6().getShowImmediately() && ImageMojitoActivity.k != null) {
            S6().getPosition();
        }
        jee viewParams = S6().getViewParams();
        tc5 tc5Var = this.a;
        float f = 1.0f;
        int i3 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (viewParams == null) {
            tc5Var.getClass();
            MojitoView mojitoView = tc5Var.d;
            boolean showImmediately = Intrinsics.b(ImageMojitoActivity.h.get(Integer.valueOf(S6().getPosition())), Boolean.TRUE) ? true : S6().getShowImmediately();
            long j = mojitoView.j;
            FrameLayout frameLayout = mojitoView.h;
            View view = mojitoView.i;
            mojitoView.z = i;
            mojitoView.A = i2;
            mojitoView.k = 0;
            mojitoView.l = 0;
            mojitoView.n = 0;
            mojitoView.m = 0;
            mojitoView.setVisibility(0);
            mojitoView.i();
            mojitoView.h(true, 0.0f, 0.0f, mojitoView.q, 0.0f, mojitoView.t, 0.0f, mojitoView.r, 0.0f, mojitoView.s);
            if (showImmediately) {
                mojitoView.a = 1.0f;
                view.setAlpha(1.0f);
            } else {
                mojitoView.a = 0.0f;
                view.setAlpha(0.0f);
                frameLayout.setAlpha(0.0f);
                frameLayout.animate().alpha(1.0f).setDuration(j).start();
                view.animate().alpha(1.0f).setDuration(j).start();
            }
            mojitoView.j();
        } else {
            tc5Var.getClass();
            MojitoView mojitoView2 = tc5Var.d;
            jee viewParams2 = S6().getViewParams();
            viewParams2.getClass();
            int left = viewParams2.getLeft();
            jee viewParams3 = S6().getViewParams();
            viewParams3.getClass();
            int top = viewParams3.getTop();
            jee viewParams4 = S6().getViewParams();
            viewParams4.getClass();
            int width = viewParams4.getWidth();
            jee viewParams5 = S6().getViewParams();
            viewParams5.getClass();
            int height = viewParams5.getHeight();
            mojitoView2.z = i;
            mojitoView2.A = i2;
            mojitoView2.k = left;
            mojitoView2.l = top;
            mojitoView2.n = width;
            mojitoView2.m = height;
            tc5 tc5Var2 = this.a;
            tc5Var2.getClass();
            MojitoView mojitoView3 = tc5Var2.d;
            boolean showImmediately2 = Intrinsics.b(ImageMojitoActivity.h.get(Integer.valueOf(S6().getPosition())), Boolean.TRUE) ? true : S6().getShowImmediately();
            if (showImmediately2) {
                mojitoView3.a = 1.0f;
            } else {
                f = 0.0f;
            }
            mojitoView3.a = f;
            mojitoView3.i.setAlpha(f);
            mojitoView3.setVisibility(0);
            mojitoView3.i();
            mojitoView3.c(showImmediately2);
        }
        if (ImageMojitoActivity.i != null) {
            S6().getPosition();
        }
        if (z && str.length() > 0) {
            boolean z2 = S6().getTargetUrl() != null;
            MojitoCoilImageLoader mojitoCoilImageLoader2 = this.d;
            if (mojitoCoilImageLoader2 == null) {
                return;
            }
            mzb mzbVar = this.c;
            mojitoCoilImageLoader2.loadImage(mzbVar != null ? mzbVar.hashCode() : 0, Uri.parse(str), false, new m96(this, z2, i3));
            return;
        }
        if (S6().getTargetUrl() != null) {
            String targetUrl = S6().getTargetUrl();
            targetUrl.getClass();
            Z6(this, targetUrl);
        } else {
            if (str.length() <= 0 || (mojitoCoilImageLoader = this.d) == null) {
                return;
            }
            mzb mzbVar2 = this.c;
            mojitoCoilImageLoader.loadImage(mzbVar2 != null ? mzbVar2.hashCode() : 0, Uri.parse(str), false, new m96(this, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0));
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        V6();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        tc5 tc5VarBind = tc5.bind(layoutInflater.inflate(R.layout.fragment_image, viewGroup, false));
        this.a = tc5VarBind;
        tc5VarBind.getClass();
        return tc5VarBind.a;
    }

    public final void onDestroyView() {
        super.onDestroyView();
        this.a = null;
        MojitoCoilImageLoader mojitoCoilImageLoader = this.d;
        if (mojitoCoilImageLoader == null) {
            return;
        }
        mzb mzbVar = this.c;
        mojitoCoilImageLoader.cancel(mzbVar != null ? mzbVar.hashCode() : 0);
    }

    public final void onViewCreated(final View view, Bundle bundle) {
        mzb mzbVar;
        m61 m61Var;
        view.getClass();
        super.onViewCreated(view, bundle);
        if (getContext() == null || getActivity() == null) {
            return;
        }
        if (getArguments() != null) {
            Parcelable parcelable = requireArguments().getParcelable("KEY_FRAGMENT_PARAMS");
            parcelable.getClass();
            this.b = (pb5) parcelable;
        }
        tl8 tl8Var = tl8.d;
        this.d = tl8Var.a;
        ur8 ur8Var = ImageMojitoActivity.i;
        this.e = ur8Var != null ? ur8Var.p(S6().getPosition()) : tl8Var.b;
        tc5 tc5Var = this.a;
        tc5Var.getClass();
        tc5Var.b.removeAllViews();
        tc5 tc5Var2 = this.a;
        tc5Var2.getClass();
        tc5Var2.b.setVisibility(8);
        wa6 wa6Var = this.e;
        this.f = wa6Var == null ? null : wa6Var.c0();
        tc5 tc5Var3 = this.a;
        tc5Var3.getClass();
        MojitoView mojitoView = tc5Var3.d;
        float f = 1.0f;
        if (!Intrinsics.b(ImageMojitoActivity.h.get(Integer.valueOf(S6().getPosition())), Boolean.TRUE) && !S6().getShowImmediately()) {
            f = 0.0f;
        }
        mojitoView.setBackgroundAlpha(f);
        tc5 tc5Var4 = this.a;
        tc5Var4.getClass();
        tc5Var4.d.setOnMojitoViewCallback(this);
        tc5 tc5Var5 = this.a;
        tc5Var5.getClass();
        MojitoView mojitoView2 = tc5Var5.d;
        hzb hzbVar = this.f;
        String originUrl = S6().getOriginUrl();
        S6().getTargetUrl();
        mojitoView2.K = hzbVar;
        Context context = mojitoView2.getContext();
        xc9 xc9Var = mojitoView2.L;
        hzbVar.getClass();
        context.getClass();
        originUrl.getClass();
        hzbVar.b = new FrameLayout(context);
        mzb mzbVar2 = new mzb(context);
        hzbVar.a = mzbVar2;
        mzbVar2.setZoomEnabled(true);
        mzb mzbVar3 = hzbVar.a;
        if (mzbVar3 == null) {
            Intrinsics.h("sketchImageView");
            throw null;
        }
        mzbVar3.getOptions().b = true;
        FrameLayout frameLayout = hzbVar.b;
        if (frameLayout == null) {
            Intrinsics.h("frameLayout");
            throw null;
        }
        mzb mzbVar4 = hzbVar.a;
        if (mzbVar4 == null) {
            Intrinsics.h("sketchImageView");
            throw null;
        }
        frameLayout.addView(mzbVar4);
        if (tl8Var.c == null) {
            tl8Var.c = new i08(16);
        }
        hzbVar.e = v00.H(context);
        v00.I(context);
        hzbVar.f = xc9Var;
        mzb mzbVar5 = hzbVar.a;
        if (mzbVar5 == null) {
            Intrinsics.h("sketchImageView");
            throw null;
        }
        za6 zoomer = mzbVar5.getZoomer();
        if (zoomer != null && (m61Var = zoomer.l) != null) {
            m61Var.c(true);
        }
        FrameLayout frameLayout2 = mojitoView2.h;
        FrameLayout frameLayout3 = mojitoView2.K.b;
        if (frameLayout3 == null) {
            Intrinsics.h("frameLayout");
            throw null;
        }
        frameLayout2.addView(frameLayout3);
        hzb hzbVar2 = this.f;
        if (hzbVar2 == null) {
            mzbVar = null;
        } else {
            mzbVar = hzbVar2.a;
            if (mzbVar == null) {
                Intrinsics.h("sketchImageView");
                throw null;
            }
        }
        this.c = mzbVar;
        if (hzbVar2 != null) {
            hr5 hr5Var = new hr5(this, 6);
            mzb mzbVar6 = hzbVar2.a;
            if (mzbVar6 == null) {
                Intrinsics.h("sketchImageView");
                throw null;
            }
            za6 zoomer2 = mzbVar6.getZoomer();
            if (zoomer2 != null) {
                zoomer2.h = new ptb(hr5Var, 12);
            }
        }
        tc5 tc5Var6 = this.a;
        tc5Var6.getClass();
        tc5Var6.c.setOnClickListener(new View.OnClickListener() { // from class: h96
            public final void onClick(View view2) {
                View view3 = view;
                view3.getClass();
                ImageMojitoFragment imageMojitoFragment = this.a;
                imageMojitoFragment.R6();
                wc9 wc9Var = ImageMojitoActivity.k;
                if (wc9Var == null) {
                    return;
                }
                imageMojitoFragment.S6().getPosition();
                wc9Var.onClick(view3);
            }
        });
        hzb hzbVar3 = this.f;
        if (hzbVar3 != null) {
            o56 o56Var = new o56(this, 4);
            mzb mzbVar7 = hzbVar3.a;
            if (mzbVar7 == null) {
                Intrinsics.h("sketchImageView");
                throw null;
            }
            za6 zoomer3 = mzbVar7.getZoomer();
            if (zoomer3 != null) {
                zoomer3.i = new ptb(o56Var, 11);
            }
        }
        V6();
    }
}
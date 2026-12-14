package net.mikaelzero.mojito.ui;

import com.wooya.mobile.R;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.gyf.immersionbar.a;
import com.tongdaxing.xchat_core.ext.CommonViewExtKt;
import defpackage.bpa;
import defpackage.cb;
import defpackage.f96;
import defpackage.fe;
import defpackage.gee;
import defpackage.jee;
import defpackage.ur8;
import defpackage.wc9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.logging.impl.SimpleLog;

public final class ImageMojitoActivity extends AppCompatActivity {
    public static final HashMap h = new HashMap();
    public static ur8 i;
    public static i04 j;
    public static wc9 k;
    public fe c;
    public List d;
    public cb e;
    public f96 f;
    public final HashMap g = new HashMap();

    public final cb K0() {
        cb cbVar = this.e;
        if (cbVar != null) {
            return cbVar;
        }
        Intrinsics.h("activityConfig");
        throw null;
    }

    public final ImageMojitoFragment L0() {
        f96 f96Var = this.f;
        if (f96Var == null) {
            Intrinsics.h("imageViewPagerAdapter");
            throw null;
        }
        fe feVar = this.c;
        if (feVar != null) {
            return (ImageMojitoFragment) f96Var.a(feVar.c.getCurrentItem());
        }
        Intrinsics.h("binding");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0180  */
    public final void onCreate(Bundle bundle) {
        String str;
        List list;
        requestWindowFeature(1);
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        tl8 tl8Var = tl8.d;
        if (tl8Var.c == null) {
            tl8Var.c = new i08(16);
        }
        a aVarA = bpa.a.a(this);
        it0 it0Var = aVarA.g;
        it0Var.getClass();
        it0Var.a = 0;
        it0Var.c = true;
        aVarA.c();
        fe feVarInflate = fe.inflate(getLayoutInflater());
        feVarInflate.getClass();
        this.c = feVarInflate;
        setContentView(feVarInflate.a);
        fe feVar = this.c;
        if (feVar == null) {
            Intrinsics.h("binding");
            throw null;
        }
        feVar.b.removeAllViews();
        final i04 i04Var = j;
        if (i04Var != null) {
            i04Var.i = this;
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.view_dynamic_image_cover, (ViewGroup) null);
            viewInflate.getClass();
            i04Var.d = viewInflate;
            View viewFindViewById = i04Var.b().findViewById(R.id.ll_top);
            viewFindViewById.getClass();
            i04Var.e = viewFindViewById;
            View viewFindViewById2 = i04Var.b().findViewById(R.id.ll_bottom);
            viewFindViewById2.getClass();
            i04Var.f = viewFindViewById2;
            TextView textViewFindViewById = i04Var.b().findViewById(R.id.tv_size);
            textViewFindViewById.getClass();
            i04Var.g = textViewFindViewById;
            View viewFindViewById3 = i04Var.b().findViewById(R.id.ll_top);
            viewFindViewById3.getClass();
            i04Var.e = viewFindViewById3;
            i04Var.b().findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: g04
                public final void onClick(View view) {
                    this.a.L0().R6();
                }
            });
            i04Var.b().findViewById(R.id.iv_more).setOnClickListener(new View.OnClickListener() { // from class: h04
                public final void onClick(View view) {
                    i04Var.d(this.L0().getActivity());
                }
            });
            if (!i04Var.h) {
                CommonViewExtKt.setGone(i04Var.b().findViewById(R.id.iv_more));
            }
            TextView textView = i04Var.g;
            if (textView == null) {
                Intrinsics.h("tvSize");
                throw null;
            }
            textView.setText((i04Var.a + 1) + "/" + i04Var.c.size());
            fe feVar2 = this.c;
            if (feVar2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            feVar2.b.addView(i04Var.b());
        }
        cb cbVar = lzb.o;
        if (cbVar == null) {
            finish();
            return;
        }
        this.e = cbVar;
        int position = K0().getPosition();
        this.d = K0().getViewParams();
        ArrayList arrayList = new ArrayList();
        if (K0().getOriginImageUrls() == null) {
            finish();
            return;
        }
        List<String> originImageUrls = K0().getOriginImageUrls();
        originImageUrls.getClass();
        int size = originImageUrls.size() - 1;
        if (size >= 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (K0().getTargetImageUrls() != null) {
                    List<String> targetImageUrls = K0().getTargetImageUrls();
                    targetImageUrls.getClass();
                    if (i2 < targetImageUrls.size()) {
                        List<String> targetImageUrls2 = K0().getTargetImageUrls();
                        targetImageUrls2.getClass();
                        str = (String) targetImageUrls2.get(i2);
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                List list2 = this.d;
                jee jeeVar = (list2 == null || i2 >= list2.size() || (list = this.d) == null) ? null : (jee) list.get(i2);
                List<String> originImageUrls2 = K0().getOriginImageUrls();
                originImageUrls2.getClass();
                arrayList.add(new gee((String) originImageUrls2.get(i2), str, i2, position != i2, jeeVar));
                if (i3 > size) {
                    break;
                } else {
                    i2 = i3;
                }
            }
        }
        f96 f96Var = new f96(this, arrayList, getSupportFragmentManager());
        this.f = f96Var;
        fe feVar3 = this.c;
        if (feVar3 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        feVar3.c.setAdapter(f96Var);
        fe feVar4 = this.c;
        if (feVar4 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        feVar4.c.x(position, false);
        fe feVar5 = this.c;
        if (feVar5 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        feVar5.c.b(new g96(arrayList, 0));
        i04 i04Var2 = j;
        if (i04Var2 != null) {
            i04Var2.c(arrayList.size(), K0().getPosition());
        }
        List<String> originImageUrls3 = K0().getOriginImageUrls();
        if (originImageUrls3 != null) {
            originImageUrls3.isEmpty();
        }
        new WeakReference(this);
    }

    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        keyEvent.getClass();
        if (i2 != 4) {
            return super.onKeyDown(i2, keyEvent);
        }
        f96 f96Var = this.f;
        if (f96Var == null) {
            Intrinsics.h("imageViewPagerAdapter");
            throw null;
        }
        fe feVar = this.c;
        if (feVar != null) {
            ((ImageMojitoFragment) f96Var.a(feVar.c.getCurrentItem())).R6();
            return true;
        }
        Intrinsics.h("binding");
        throw null;
    }
}
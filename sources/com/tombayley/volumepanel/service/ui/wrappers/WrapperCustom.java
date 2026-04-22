package com.tombayley.volumepanel.service.ui.wrappers;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.slidermaster.SliderMaster;
import defpackage.ah0;
import defpackage.an3;
import defpackage.as4;
import defpackage.bc1;
import defpackage.bh4;
import defpackage.cn3;
import defpackage.d55;
import defpackage.ea4;
import defpackage.fd2;
import defpackage.fi0;
import defpackage.gj2;
import defpackage.hi0;
import defpackage.ii0;
import defpackage.ii1;
import defpackage.io2;
import defpackage.ji0;
import defpackage.mi1;
import defpackage.mr2;
import defpackage.ni1;
import defpackage.nm4;
import defpackage.o44;
import defpackage.om3;
import defpackage.p1;
import defpackage.pk4;
import defpackage.pl0;
import defpackage.pm3;
import defpackage.qm2;
import defpackage.qm3;
import defpackage.rn2;
import defpackage.sn2;
import defpackage.t83;
import defpackage.um1;
import defpackage.v50;
import defpackage.vm2;
import defpackage.vz3;
import defpackage.x60;
import defpackage.xi1;
import defpackage.zz3;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class WrapperCustom extends CardView implements mi1 {
    public static final /* synthetic */ int M = 0;
    public ArrowAnim A;
    public final float B;
    public sn2 C;
    public boolean D;
    public final zz3 E;
    public final an3 F;
    public final cn3 G;
    public v50 H;
    public int I;
    public bh4 J;
    public om3 K;
    public final gj2 L;
    public ji0 g;
    public boolean h;
    public o44 i;
    public rn2 j;
    public LinearLayout k;
    public SliderMaster l;
    public final vz3 m;
    public final boolean n;
    public xi1 o;
    public fd2 p;
    public mr2 q;
    public ah0 r;
    public LinearLayout s;
    public LinearLayout t;
    public LinearLayout u;
    public LinearLayout v;
    public LinearLayout w;
    public final int x;
    public boolean y;
    public FrameLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperCustom(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.m = new vz3();
        this.n = context.getResources().getConfiguration().getLayoutDirection() == 1;
        this.x = d55.o(context, 40);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        this.z = frameLayout;
        ArrowAnim arrowAnim = new ArrowAnim(context, null, 0, 6, null);
        arrowAnim.setId(R.id.expand_btn);
        arrowAnim.setForeground(context.getDrawable(R.drawable.ripple_circle_inside));
        this.A = arrowAnim;
        this.B = context.getResources().getDimension(R.dimen.elevation_volume_panel);
        this.E = new zz3(4, 1.0f);
        this.F = new an3(4, 1.0f);
        this.G = new cn3(1.0f, 0.0f, 10);
        bh4 bh4Var = new bh4();
        bh4Var.a = 0;
        bh4Var.b = 0;
        bh4Var.c = 0;
        bh4Var.d = 0;
        this.J = bh4Var;
        this.L = new gj2((Object) this);
    }

    private final int getLinearOrientation() {
        sn2 sn2Var = this.C;
        if (sn2Var == null) {
            um1.w("panelPosition");
            throw null;
        }
        int iOrdinal = sn2Var.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return 1;
        }
        return (iOrdinal == 2 || iOrdinal == 3) ? 0 : 1;
    }

    private final void setSliderType(hi0 hi0Var) {
        int iOrdinal = hi0Var.ordinal();
        if (iOrdinal == 2) {
            getSlider().setEffect(qm3.b);
            q();
        } else if (iOrdinal == 3) {
            getSlider().setEffect(qm3.c);
            l();
        } else if (iOrdinal != 4) {
            getSlider().setEffect(qm3.a);
        } else {
            getSlider().setEffect(qm3.d);
        }
    }

    @Override // defpackage.mi1
    public final void a(int i, boolean z) {
        super.a(i, z);
        n(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LinearLayout d(LinkedList linkedList) {
        ViewGroup.LayoutParams layoutParams;
        boolean zF = f();
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (zF) {
                view.getClass();
                layoutParams = new LinearLayout.LayoutParams(-1, ((ni1) view).getItemParamsHeight());
            } else {
                layoutParams = new LinearLayout.LayoutParams(this.x, -1);
            }
            linearLayout.addView(view, layoutParams);
        }
        return linearLayout;
    }

    public final LinkedList e(String[] strArr) {
        LinkedList linkedList = new LinkedList();
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                if (um1.d(str, getContext().getString(R.string.value_custom_style_wrapper_item_percent))) {
                    if (this.q == null) {
                        Context context = getContext();
                        context.getClass();
                        mr2 mr2Var = new mr2(context, null, 0);
                        mr2Var.setGravity(17);
                        mr2Var.setTextSize(13.0f);
                        this.q = mr2Var;
                        n(this.J.c);
                    }
                    mr2 mr2Var2 = this.q;
                    mr2Var2.getClass();
                    linkedList.add(mr2Var2);
                } else if (um1.d(str, getContext().getString(R.string.value_custom_style_wrapper_item_current_max))) {
                    if (this.r == null) {
                        Context context2 = getContext();
                        context2.getClass();
                        ah0 ah0Var = new ah0(context2);
                        this.r = ah0Var;
                        ah0.g(ah0Var, String.valueOf(this.J.a), String.valueOf(this.J.b), 4);
                    }
                    ah0 ah0Var2 = this.r;
                    ah0Var2.getClass();
                    linkedList.add(ah0Var2);
                } else if (um1.d(str, getContext().getString(R.string.value_custom_style_wrapper_item_icon))) {
                    if (this.o == null) {
                        Context context3 = getContext();
                        context3.getClass();
                        xi1 xi1Var = new xi1(context3, null, 0);
                        int iO = d55.o(context3, 10);
                        xi1Var.setPadding(iO, iO, iO, iO);
                        xi1Var.setForeground(context3.getDrawable(R.drawable.ripple_circle_inside));
                        this.o = xi1Var;
                        xi1Var.setOnClickListener(new ea4(3, this));
                        xi1 xi1Var2 = this.o;
                        if (xi1Var2 != null) {
                            xi1Var2.setImageResource(this.J.d);
                        }
                    }
                    xi1 xi1Var3 = this.o;
                    xi1Var3.getClass();
                    linkedList.add(xi1Var3);
                } else if (um1.d(str, getContext().getString(R.string.value_custom_style_wrapper_item_name))) {
                    if (this.p == null) {
                        Context context4 = getContext();
                        context4.getClass();
                        fd2 fd2Var = new fd2(context4, null, 0);
                        fd2Var.setGravity(17);
                        fd2Var.setTextSize(10.0f);
                        int iO2 = d55.o(context4, 1);
                        fd2Var.setPadding(iO2, 0, iO2, 0);
                        fd2Var.setMaxLines(2);
                        this.p = fd2Var;
                        o44 type = getType();
                        type.getClass();
                        Context context5 = getContext();
                        context5.getClass();
                        fd2Var.setText(as4.x(type, context5));
                    }
                    fd2 fd2Var2 = this.p;
                    fd2Var2.getClass();
                    linkedList.add(fd2Var2);
                }
            }
        }
        return linkedList;
    }

    public final boolean f() {
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        sn2 sn2VarF0 = customStyleData.f0(context);
        return sn2VarF0 == sn2.a || sn2VarF0 == sn2.b;
    }

    public final void g() {
        p();
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        setSliderType(customStyleData.j1(context));
    }

    public final bh4 getCachedState() {
        return this.J;
    }

    public final ji0 getCustomStyleData() {
        ji0 ji0Var = this.g;
        if (ji0Var != null) {
            return ji0Var;
        }
        um1.w("customStyleData");
        throw null;
    }

    public final ArrowAnim getExpandBtn() {
        return this.A;
    }

    public final FrameLayout getExpandBtnContainer() {
        return this.z;
    }

    public final boolean getHasInitialisedLayout() {
        return this.D;
    }

    public final boolean getHasOutlineOnWrapper() {
        return this.y;
    }

    public rn2 getPanelActions() {
        return this.j;
    }

    public final float getProgressPct() {
        float height = f() ? getSlider().getHeight() : getSlider().getWidth();
        return height - ((getSlider().getProgress() / 100.0f) * height);
    }

    @Override // defpackage.mi1
    public final SliderMaster getSlider() {
        SliderMaster sliderMaster = this.l;
        if (sliderMaster != null) {
            return sliderMaster;
        }
        um1.w("slider");
        throw null;
    }

    public final an3 getSliderModifierScale() {
        return this.F;
    }

    public final cn3 getSliderModifierThickness() {
        return this.G;
    }

    public final vz3 getSliderThumb() {
        return this.m;
    }

    public final zz3 getThumbModifierScale() {
        return this.E;
    }

    @Override // defpackage.mi1
    public o44 getType() {
        return this.i;
    }

    @Override // defpackage.mi1
    public View getView() {
        return this;
    }

    public final LinearLayout getWrapperContent() {
        LinearLayout linearLayout = this.k;
        if (linearLayout != null) {
            return linearLayout;
        }
        um1.w("wrapperContent");
        throw null;
    }

    public final void i(ji0 ji0Var, boolean z) {
        ji0Var.getClass();
        setCustomStyleData(ji0Var);
        if (z) {
            m();
        }
        Context context = getContext();
        context.getClass();
        setSliderType(ji0Var.j1(context));
    }

    public final void j() {
        int iArgb;
        if (this.H == null) {
            return;
        }
        if (getCustomStyleData().U()) {
            v50 v50Var = this.H;
            if (v50Var == null) {
                um1.w("accentColorData");
                throw null;
            }
            iArgb = v50Var.b;
        } else {
            int i = x60.c(this.I) > 0.4d ? -16777216 : -1;
            iArgb = Build.VERSION.SDK_INT >= 26 ? Color.argb(0.85f, Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f) : Color.argb((int) (0.85f * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
        }
        LinearLayout linearLayout = this.s;
        int i2 = 3;
        if (linearLayout != null) {
            p1 p1Var = new p1(i2, linearLayout);
            while (p1Var.hasNext()) {
                KeyEvent.Callback callback = (View) p1Var.next();
                if (callback instanceof ni1) {
                    ((ni1) callback).setAccentColor(iArgb);
                }
            }
        }
        LinearLayout linearLayout2 = this.w;
        if (linearLayout2 != null) {
            p1 p1Var2 = new p1(i2, linearLayout2);
            while (p1Var2.hasNext()) {
                KeyEvent.Callback callback2 = (View) p1Var2.next();
                if (callback2 instanceof ni1) {
                    ((ni1) callback2).setAccentColor(iArgb);
                }
            }
        }
        ArrowAnim arrowAnim = this.A;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iArgb);
        colorStateListValueOf.getClass();
        arrowAnim.setArrowColor(colorStateListValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k() {
        float x;
        int width;
        float x2;
        int width2;
        float x3;
        int width3;
        if (this.H == null) {
            return;
        }
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        if (customStyleData.j1(context) == hi0.c) {
            SliderMaster slider = getSlider();
            v50 v50Var = this.H;
            if (v50Var == null) {
                um1.w("accentColorData");
                throw null;
            }
            slider.setWaveParticleSplashColor(v50Var.b);
        }
        v50 v50Var2 = this.H;
        if (v50Var2 == null) {
            um1.w("accentColorData");
            throw null;
        }
        int i = v50Var2.b;
        int i2 = this.I;
        boolean zF = f();
        SliderMaster slider2 = getSlider();
        int height = zF ? slider2.getHeight() : slider2.getWidth();
        float progressPct = getProgressPct();
        ji0 customStyleData2 = getCustomStyleData();
        Context context2 = getContext();
        context2.getClass();
        pm3 pm3VarI1 = customStyleData2.i1(context2);
        if (pm3VarI1 == pm3.d || pm3VarI1 == pm3.a) {
            progressPct = height - progressPct;
            i2 = i;
            i = i2;
        }
        LinearLayout linearLayout = this.t;
        int i3 = 3;
        if (linearLayout != null) {
            p1 p1Var = new p1(i3, linearLayout);
            while (p1Var.hasNext()) {
                View view = (View) p1Var.next();
                if (zF) {
                    x3 = view.getY();
                    width3 = view.getHeight() / 2;
                } else {
                    x3 = view.getX();
                    width3 = view.getWidth() / 2;
                }
                int i4 = progressPct > x3 + ((float) width3) ? i : i2;
                if (view instanceof ni1) {
                    ((ni1) view).setAccentColor(i4);
                }
            }
        }
        LinearLayout linearLayout2 = this.u;
        int width4 = linearLayout2 != null ? linearLayout2.getWidth() : 0;
        LinearLayout linearLayout3 = this.u;
        int height2 = linearLayout3 != null ? linearLayout3.getHeight() : 0;
        LinearLayout linearLayout4 = this.u;
        if (linearLayout4 != null) {
            p1 p1Var2 = new p1(i3, linearLayout4);
            while (p1Var2.hasNext()) {
                View view2 = (View) p1Var2.next();
                if (zF) {
                    x2 = (height / 2) + view2.getY() + ((-height2) / 2);
                    width2 = view2.getHeight() / 2;
                } else {
                    x2 = (height / 2) + view2.getX() + ((-width4) / 2);
                    width2 = view2.getWidth() / 2;
                }
                int i5 = progressPct > x2 + ((float) width2) ? i : i2;
                if (view2 instanceof ni1) {
                    ((ni1) view2).setAccentColor(i5);
                }
            }
        }
        LinearLayout linearLayout5 = this.v;
        int height3 = linearLayout5 != null ? linearLayout5.getHeight() : 0;
        LinearLayout linearLayout6 = this.v;
        int width5 = linearLayout6 != null ? linearLayout6.getWidth() : 0;
        LinearLayout linearLayout7 = this.v;
        if (linearLayout7 != null) {
            p1 p1Var3 = new p1(i3, linearLayout7);
            while (p1Var3.hasNext()) {
                View view3 = (View) p1Var3.next();
                if (zF) {
                    x = height - (height3 - view3.getY());
                    width = view3.getHeight() / 2;
                } else {
                    x = height - (width5 - view3.getX());
                    width = view3.getWidth() / 2;
                }
                int i6 = progressPct > x + ((float) width) ? i : i2;
                if (view3 instanceof ni1) {
                    ((ni1) view3).setAccentColor(i6);
                }
            }
        }
    }

    public final void l() {
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        if (customStyleData.j1(context) == hi0.d) {
            SliderMaster slider = getSlider();
            Boolean boolE = getCustomStyleData().E();
            boolE.getClass();
            slider.setParticles(boolE.booleanValue());
            if (this.H != null) {
                SliderMaster slider2 = getSlider();
                v50 v50Var = this.H;
                if (v50Var != null) {
                    slider2.setAccentColorData(v50Var);
                } else {
                    um1.w("accentColorData");
                    throw null;
                }
            }
        }
    }

    public final void m() {
        LinearLayout.LayoutParams layoutParams;
        int i;
        boolean z;
        this.D = true;
        LinearLayout wrapperContent = getWrapperContent();
        int i2 = 0;
        while (true) {
            if (!(i2 < wrapperContent.getChildCount())) {
                LinearLayout linearLayout = this.s;
                if (linearLayout != null) {
                    linearLayout.removeAllViews();
                }
                LinearLayout linearLayout2 = this.t;
                if (linearLayout2 != null) {
                    linearLayout2.removeAllViews();
                }
                LinearLayout linearLayout3 = this.u;
                if (linearLayout3 != null) {
                    linearLayout3.removeAllViews();
                }
                LinearLayout linearLayout4 = this.v;
                if (linearLayout4 != null) {
                    linearLayout4.removeAllViews();
                }
                LinearLayout linearLayout5 = this.w;
                if (linearLayout5 != null) {
                    linearLayout5.removeAllViews();
                }
                LinkedList linkedListE = e(getCustomStyleData().Z());
                LinkedList linkedListE2 = e(getCustomStyleData().a0());
                LinkedList linkedListE3 = e(getCustomStyleData().W());
                LinkedList linkedListE4 = e(getCustomStyleData().Y());
                LinkedList linkedListE5 = e(getCustomStyleData().X());
                ji0 customStyleData = getCustomStyleData();
                Context context = getContext();
                context.getClass();
                setSliderDirection(customStyleData.i1(context));
                ji0 customStyleData2 = getCustomStyleData();
                Context context2 = getContext();
                context2.getClass();
                int iOrdinal = customStyleData2.f0(context2).ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    SliderMaster slider = getSlider();
                    Context context3 = getContext();
                    context3.getClass();
                    int iO = d55.o(context3, Integer.valueOf(getCustomStyleData().c0()));
                    Context context4 = getContext();
                    context4.getClass();
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iO, d55.o(context4, Integer.valueOf(getCustomStyleData().G())));
                    layoutParams2.weight = 0.0f;
                    slider.setLayoutParams(layoutParams2);
                    layoutParams = new LinearLayout.LayoutParams(-1, -2);
                } else if (iOrdinal == 2 || iOrdinal == 3) {
                    SliderMaster slider2 = getSlider();
                    Context context5 = getContext();
                    int iF = nm4.f(context5, -1, context5);
                    Context context6 = getContext();
                    context6.getClass();
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(iF, d55.o(context6, Integer.valueOf(getCustomStyleData().c0())));
                    layoutParams3.weight = 1.0f;
                    slider2.setLayoutParams(layoutParams3);
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                } else {
                    RuntimeException runtimeException = new RuntimeException("Unexpected panel position");
                    Log.e("VolumeStyles", "", runtimeException);
                    FirebaseCrashlytics.getInstance().recordException(runtimeException);
                    layoutParams = new LinearLayout.LayoutParams(-1, -2);
                }
                if (linkedListE.isEmpty()) {
                    i = 0;
                } else {
                    this.s = d(linkedListE);
                    i = 0;
                    getWrapperContent().addView(this.s, 0, layoutParams);
                    boolean zF = f();
                    LinearLayout linearLayout6 = this.s;
                    if (zF) {
                        linearLayout6.getClass();
                        Context context7 = getContext();
                        context7.getClass();
                        int iO2 = d55.o(context7, 2);
                        Context context8 = getContext();
                        context8.getClass();
                        linearLayout6.setPadding(0, iO2, 0, d55.o(context8, 6));
                    } else {
                        linearLayout6.getClass();
                        Context context9 = getContext();
                        context9.getClass();
                        int iO3 = d55.o(context9, 2);
                        Context context10 = getContext();
                        context10.getClass();
                        linearLayout6.setPadding(iO3, 0, d55.o(context10, 6), 0);
                    }
                }
                if (!linkedListE2.isEmpty()) {
                    this.t = d(linkedListE2);
                    getSlider().addView(this.t, i, layoutParams);
                    LinearLayout linearLayout7 = this.t;
                    linearLayout7.getClass();
                    ViewGroup.LayoutParams layoutParams4 = linearLayout7.getLayoutParams();
                    layoutParams4.getClass();
                    ((FrameLayout.LayoutParams) layoutParams4).gravity = 51;
                    LinearLayout linearLayout8 = this.t;
                    linearLayout8.getClass();
                    linearLayout8.setTranslationZ(1.0f);
                    boolean zF2 = f();
                    LinearLayout linearLayout9 = this.t;
                    if (zF2) {
                        linearLayout9.getClass();
                        Context context11 = getContext();
                        context11.getClass();
                        linearLayout9.setPadding(0, d55.o(context11, 4), 0, 0);
                    } else {
                        linearLayout9.getClass();
                        Context context12 = getContext();
                        context12.getClass();
                        linearLayout9.setPadding(d55.o(context12, 4), 0, 0, 0);
                    }
                }
                if (!linkedListE3.isEmpty()) {
                    this.u = d(linkedListE3);
                    getSlider().addView(this.u, -1, layoutParams);
                    LinearLayout linearLayout10 = this.u;
                    linearLayout10.getClass();
                    ViewGroup.LayoutParams layoutParams5 = linearLayout10.getLayoutParams();
                    layoutParams5.getClass();
                    ((FrameLayout.LayoutParams) layoutParams5).gravity = 17;
                    LinearLayout linearLayout11 = this.u;
                    linearLayout11.getClass();
                    linearLayout11.setTranslationZ(1.0f);
                }
                if (!linkedListE4.isEmpty()) {
                    this.v = d(linkedListE4);
                    getSlider().addView(this.v, -1, layoutParams);
                    LinearLayout linearLayout12 = this.v;
                    linearLayout12.getClass();
                    ViewGroup.LayoutParams layoutParams6 = linearLayout12.getLayoutParams();
                    layoutParams6.getClass();
                    ((FrameLayout.LayoutParams) layoutParams6).gravity = 85;
                    LinearLayout linearLayout13 = this.v;
                    linearLayout13.getClass();
                    linearLayout13.setTranslationZ(1.0f);
                    boolean zF3 = f();
                    LinearLayout linearLayout14 = this.v;
                    if (zF3) {
                        linearLayout14.getClass();
                        Context context13 = getContext();
                        context13.getClass();
                        linearLayout14.setPadding(0, 0, 0, d55.o(context13, 4));
                    } else {
                        linearLayout14.getClass();
                        Context context14 = getContext();
                        context14.getClass();
                        linearLayout14.setPadding(0, 0, d55.o(context14, 4), 0);
                    }
                }
                this.w = d(linkedListE5);
                getWrapperContent().addView(this.w, -1, layoutParams);
                if (linkedListE5.isEmpty()) {
                    z = false;
                } else {
                    boolean zF4 = f();
                    LinearLayout linearLayout15 = this.w;
                    if (zF4) {
                        linearLayout15.getClass();
                        Context context15 = getContext();
                        context15.getClass();
                        int iO4 = d55.o(context15, 6);
                        Context context16 = getContext();
                        context16.getClass();
                        z = false;
                        linearLayout15.setPadding(0, iO4, 0, d55.o(context16, 2));
                    } else {
                        z = false;
                        linearLayout15.getClass();
                        Context context17 = getContext();
                        context17.getClass();
                        int iO5 = d55.o(context17, 6);
                        Context context18 = getContext();
                        context18.getClass();
                        linearLayout15.setPadding(iO5, 0, d55.o(context18, 2), 0);
                    }
                }
                xi1 xi1Var = this.o;
                if (xi1Var != null) {
                    ViewParent parent = xi1Var.getParent();
                    xi1 xi1Var2 = this.o;
                    xi1Var2.getClass();
                    if (!um1.d(parent, this.t) && !um1.d(parent, this.u) && !um1.d(parent, this.v)) {
                        z = true;
                    }
                    xi1Var2.setClickable(z);
                }
                int linearOrientation = getLinearOrientation();
                getWrapperContent().setOrientation(linearOrientation);
                LinearLayout linearLayout16 = this.s;
                if (linearLayout16 != null) {
                    linearLayout16.setOrientation(linearOrientation);
                }
                LinearLayout linearLayout17 = this.t;
                if (linearLayout17 != null) {
                    linearLayout17.setOrientation(linearOrientation);
                }
                LinearLayout linearLayout18 = this.u;
                if (linearLayout18 != null) {
                    linearLayout18.setOrientation(linearOrientation);
                }
                LinearLayout linearLayout19 = this.v;
                if (linearLayout19 != null) {
                    linearLayout19.setOrientation(linearOrientation);
                }
                LinearLayout linearLayout20 = this.w;
                if (linearLayout20 != null) {
                    linearLayout20.setOrientation(linearOrientation);
                }
                ViewGroup viewGroup = (ViewGroup) this.z.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.z);
                }
                if (this.A.getParent() != null) {
                    this.z.removeView(this.A);
                }
                ji0 customStyleData3 = getCustomStyleData();
                Context context19 = getContext();
                context19.getClass();
                if (customStyleData3.e(context19) != fi0.b) {
                    Context context20 = getContext();
                    int iF2 = nm4.f(context20, 45, context20);
                    Context context21 = getContext();
                    int iF3 = nm4.f(context21, 24, context21);
                    boolean zF5 = f();
                    int i3 = zF5 ? -1 : iF2;
                    int i4 = zF5 ? iF2 : -1;
                    if (this.h || !f()) {
                        LinearLayout linearLayout21 = this.w;
                        linearLayout21.getClass();
                        linearLayout21.addView(this.z, new LinearLayout.LayoutParams(i3, i4));
                        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(iF3, iF3);
                        layoutParams7.gravity = 17;
                        this.z.addView(this.A, layoutParams7);
                    }
                }
                p();
                j();
                post(new qm2(this, 1));
                return;
            }
            int i5 = i2 + 1;
            View childAt = wrapperContent.getChildAt(i2);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt.getId() != getSlider().getId()) {
                getWrapperContent().removeView(childAt);
            }
            i2 = i5;
        }
    }

    public final void n(int i) {
        String strK;
        this.J.c = i;
        if (this.n) {
            strK = pk4.k(i, "%");
        } else {
            strK = i + "%";
        }
        mr2 mr2Var = this.q;
        if (mr2Var != null) {
            mr2Var.getClass();
            if (um1.d(mr2Var.getText(), strK)) {
                return;
            }
            mr2 mr2Var2 = this.q;
            mr2Var2.getClass();
            mr2Var2.setText(strK);
        }
    }

    public final void o() {
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        if (customStyleData.e0(context)) {
            getSlider().setProgressBackgroundColor(this.I);
            return;
        }
        if (this.H != null) {
            SliderMaster slider = getSlider();
            v50 v50Var = this.H;
            if (v50Var == null) {
                um1.w("accentColorData");
                throw null;
            }
            int i = v50Var.b;
            slider.setProgressBackgroundColor(Build.VERSION.SDK_INT >= 26 ? Color.argb(0.2f, Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f) : Color.argb((int) (0.2f * 255.0f), Color.red(i), Color.green(i), Color.blue(i)));
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.slider);
        SliderMaster sliderMaster = (SliderMaster) viewFindViewById;
        sliderMaster.setSliderListener(this.L);
        sliderMaster.setThumb(this.m);
        sliderMaster.d(this.E);
        sliderMaster.c(this.F);
        sliderMaster.c(this.G);
        sliderMaster.setProgressChangedListener(new io2(24, this));
        viewFindViewById.getClass();
        setSlider((SliderMaster) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.wrapper_content);
        viewFindViewById2.getClass();
        setWrapperContent((LinearLayout) viewFindViewById2);
    }

    public final void p() {
        int i;
        int iF;
        int i2;
        int i3;
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        int i4 = 0;
        boolean z = customStyleData.e(context) == fi0.a;
        ji0 customStyleData2 = getCustomStyleData();
        Context context2 = getContext();
        context2.getClass();
        boolean z2 = customStyleData2.k1(context2) == ii0.a;
        ji0 customStyleData3 = getCustomStyleData();
        Context context3 = getContext();
        context3.getClass();
        if (customStyleData3.j1(context3) == hi0.a) {
            Context context4 = getContext();
            iF = nm4.f(context4, 20, context4);
            String[] strArrZ = getCustomStyleData().Z();
            if ((strArrZ != null ? strArrZ.length : 0) != 0) {
                i3 = 0;
                i2 = 0;
            } else if (f()) {
                i2 = iF;
                i3 = 0;
            } else {
                i3 = iF;
                i2 = 0;
            }
            String[] strArrX = getCustomStyleData().X();
            if ((strArrX != null ? strArrX.length : 0) != 0) {
                i = 0;
                iF = 0;
            } else if (f()) {
                if (z && !z2) {
                    Context context5 = getContext();
                    iF = nm4.f(context5, 8, context5);
                }
                i = iF;
                iF = 0;
            } else {
                i = 0;
            }
            i4 = i3;
        } else {
            i = 0;
            iF = 0;
            i2 = 0;
        }
        getSlider().setPadding(i4, i2, iF, i);
    }

    public final void q() {
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        if (customStyleData.j1(context) == hi0.c) {
            getSlider().setWaveCount(getCustomStyleData().M());
            getSlider().setWaveHeight(getCustomStyleData().L());
            getSlider().setWaveVelocity(getCustomStyleData().V());
            SliderMaster slider = getSlider();
            Boolean boolN = getCustomStyleData().N();
            boolN.getClass();
            slider.setParticles(boolN.booleanValue());
            if (this.H != null) {
                SliderMaster slider2 = getSlider();
                v50 v50Var = this.H;
                if (v50Var != null) {
                    slider2.setAccentColorData(v50Var);
                } else {
                    um1.w("accentColorData");
                    throw null;
                }
            }
        }
    }

    public final void r() {
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        boolean z = customStyleData.k1(context) == ii0.a;
        ji0 customStyleData2 = getCustomStyleData();
        Context context2 = getContext();
        context2.getClass();
        hi0 hi0VarJ1 = customStyleData2.j1(context2);
        boolean z2 = hi0VarJ1 == hi0.a;
        ji0 customStyleData3 = getCustomStyleData();
        Context context3 = getContext();
        context3.getClass();
        boolean zD0 = customStyleData3.d0(context3);
        if (hi0VarJ1 == hi0.c) {
            getSlider().setWaveParticleBubbleColor(this.I);
        }
        float f = this.B;
        if (z2 && z) {
            t83.D(this, this.I, f);
            getSlider().setElevation(0.0f);
            invalidate();
        } else if (!z2 && zD0) {
            if (!z) {
                f = 0.0f;
            }
            t83.D(this, this.I, f);
            getSlider().setElevation(0.0f);
            invalidate();
        } else if (z2 && !z) {
            t83.D(this, 0, 0.0f);
            getSlider().setElevation(0.0f);
            invalidate();
        } else if (z2 || zD0) {
            FirebaseCrashlytics.getInstance().recordException(nm4.h("Unexpected config for coloring background.", "VolumeStyles", ""));
        } else {
            t83.D(this, 0, 0.0f);
            getSlider().setElevation(f);
        }
        o();
    }

    @Override // defpackage.mi1
    public void setAccentColorData(v50 v50Var) {
        v50Var.getClass();
        this.H = v50Var;
        getSlider().setAccentColorData(v50Var);
        getSlider().setThumbColor(v50Var.b);
        o();
        k();
        j();
    }

    public final void setCachedState(bh4 bh4Var) {
        bh4Var.getClass();
        this.J = bh4Var;
    }

    @Override // defpackage.mi1
    public void setCornerRadius(float f) {
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        boolean z = customStyleData.j1(context) == hi0.a;
        ji0 customStyleData2 = getCustomStyleData();
        Context context2 = getContext();
        context2.getClass();
        boolean z2 = customStyleData2.k1(context2) == ii0.a;
        ji0 customStyleData3 = getCustomStyleData();
        Context context3 = getContext();
        context3.getClass();
        boolean z3 = customStyleData3.e(context3) == fi0.a;
        String[] strArrZ = getCustomStyleData().Z();
        int length = strArrZ != null ? strArrZ.length : 0;
        String[] strArrX = getCustomStyleData().X();
        boolean z4 = length + (strArrX != null ? strArrX.length : 0) > 0;
        if ((!z2 || !z) && (!z2 || (!z4 && !z3))) {
            f = 0.0f;
        }
        setRadius(f);
    }

    public final void setCustomStyleData(ji0 ji0Var) {
        ji0Var.getClass();
        this.g = ji0Var;
    }

    public final void setExpandBtn(ArrowAnim arrowAnim) {
        arrowAnim.getClass();
        this.A = arrowAnim;
    }

    public final void setExpandBtnContainer(FrameLayout frameLayout) {
        frameLayout.getClass();
        this.z = frameLayout;
    }

    public final void setHasInitialisedLayout(boolean z) {
        this.D = z;
    }

    public final void setMainWrapper(boolean z) {
        this.h = z;
    }

    public void setPanelActions(rn2 rn2Var) {
        this.j = rn2Var;
    }

    @Override // defpackage.mi1
    public void setPanelBackgroundColor(int i) {
        this.I = i;
        r();
        k();
        j();
    }

    public final void setPanelOutline(bc1 bc1Var) {
        setForeground(null);
        getSlider().setStrokeDrawable(null);
        if (bc1Var == null) {
            SliderMaster slider = getSlider();
            slider.G = false;
            slider.invalidate();
            this.y = false;
            return;
        }
        ji0 customStyleData = getCustomStyleData();
        Context context = getContext();
        context.getClass();
        boolean z = customStyleData.j1(context) == hi0.a;
        ji0 customStyleData2 = getCustomStyleData();
        Context context2 = getContext();
        context2.getClass();
        if (customStyleData2.d0(context2) || z) {
            setForeground(bc1Var);
            SliderMaster slider2 = getSlider();
            slider2.G = false;
            slider2.invalidate();
            this.y = true;
            return;
        }
        bc1Var.g = new vm2(24, this);
        getSlider().setStrokeDrawable(bc1Var);
        SliderMaster slider3 = getSlider();
        slider3.G = true;
        slider3.k();
        slider3.invalidate();
        this.y = false;
    }

    public final void setSlider(SliderMaster sliderMaster) {
        sliderMaster.getClass();
        this.l = sliderMaster;
    }

    public final void setSliderDirection(pm3 pm3Var) {
        pm3Var.getClass();
        getSlider().setDirection(pm3Var);
        k();
    }

    @Override // defpackage.mi1
    public void setSliderHeight(int i) {
        ViewGroup.LayoutParams layoutParams = getSlider().getLayoutParams();
        if (f()) {
            i = getSlider().getPaddingBottom() + getSlider().getPaddingTop() + i;
        }
        layoutParams.height = i;
        getSlider().requestLayout();
    }

    @Override // defpackage.mi1
    public void setSliderIcon(int i) {
        this.J.d = i;
        xi1 xi1Var = this.o;
        if (xi1Var != null) {
            xi1Var.setImageResource(i);
        }
    }

    public final void setSliderListener(om3 om3Var) {
        om3Var.getClass();
        this.K = om3Var;
    }

    public final void setSliderThicknessPx(float f) {
        getSlider().setThickness(f);
        this.G.b = f;
    }

    public void setType(o44 o44Var) {
        this.i = o44Var;
        fd2 fd2Var = this.p;
        if (fd2Var != null) {
            o44Var.getClass();
            Context context = getContext();
            context.getClass();
            fd2Var.setText(as4.x(o44Var, context));
        }
    }

    public final void setWrapperContent(LinearLayout linearLayout) {
        linearLayout.getClass();
        this.k = linearLayout;
    }

    @Override // defpackage.mi1
    public void setWrapperWidth(int i) {
        if (!f()) {
            super.setWrapperWidth(i);
        } else {
            getSlider().getLayoutParams().width = i;
            getSlider().requestLayout();
        }
    }

    @Override // defpackage.mi1
    public ii1 getSlider() {
        return getSlider();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperCustom(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperCustom(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ WrapperCustom(Context context, AttributeSet attributeSet, int i, int i2, pl0 pl0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}

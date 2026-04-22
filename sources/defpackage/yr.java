package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.slider.Slider;
import com.tombayley.preferences.AdvancedSeekBarLayout;
import com.tombayley.volumepanel.R;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yr extends View {
    public static final /* synthetic */ int c1 = 0;
    public final int A;
    public ColorStateList A0;
    public int B;
    public ColorStateList B0;
    public int C;
    public ColorStateList C0;
    public int D;
    public ColorStateList D0;
    public int E;
    public ColorStateList E0;
    public int F;
    public final Path F0;
    public int G;
    public final RectF G0;
    public int H;
    public final RectF H0;
    public int I;
    public final RectF I0;
    public int J;
    public final RectF J0;
    public int K;
    public final Rect K0;
    public int L;
    public final RectF L0;
    public int M;
    public final Rect M0;
    public int N;
    public final Matrix N0;
    public boolean O;
    public final ArrayList O0;
    public Drawable P;
    public Drawable P0;
    public boolean Q;
    public List Q0;
    public Drawable R;
    public float R0;
    public boolean S;
    public float S0;
    public ColorStateList T;
    public ColorStateList T0;
    public Drawable U;
    public ColorStateList U0;
    public boolean V;
    public float V0;
    public Drawable W;
    public int W0;
    public final int X0;
    public final tr Y0;
    public final ur Z0;
    public final Paint a;
    public boolean a0;
    public final d5 a1;
    public final Paint b;
    public ColorStateList b0;
    public boolean b1;
    public final Paint c;
    public int c0;
    public final Paint d;
    public final int d0;
    public final Paint e;
    public final int e0;
    public final Paint f;
    public float f0;
    public final Paint g;
    public float g0;
    public final wr h;
    public MotionEvent h0;
    public final AccessibilityManager i;
    public final Rect i0;
    public vr j;
    public final ArrayList j0;
    public final int k;
    public List k0;
    public final ArrayList l;
    public boolean l0;
    public final ArrayList m;
    public float m0;
    public final ArrayList n;
    public float n0;
    public boolean o;
    public ArrayList o0;
    public ValueAnimator p;
    public int p0;
    public ValueAnimator q;
    public int q0;
    public final int r;
    public float r0;
    public final int s;
    public int s0;
    public final int t;
    public float[] t0;
    public final int u;
    public int u0;
    public final int v;
    public int v0;
    public final int w;
    public int w0;
    public final int x;
    public int x0;
    public final int y;
    public boolean y0;
    public int z;
    public boolean z0;

    /* JADX WARN: Type inference failed for: r2v11, types: [tr] */
    /* JADX WARN: Type inference failed for: r2v12, types: [ur] */
    public yr(Context context, AttributeSet attributeSet, int i) {
        super(qg0.S(context, attributeSet, i, R.style.Widget_MaterialComponents_Slider), attributeSet, i);
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = false;
        this.J = -1;
        this.K = -1;
        this.O = false;
        this.Q = false;
        this.S = false;
        this.V = false;
        this.a0 = false;
        this.i0 = new Rect();
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.l0 = false;
        this.o0 = new ArrayList();
        this.p0 = -1;
        this.q0 = -1;
        this.r0 = 0.0f;
        this.s0 = 0;
        this.y0 = false;
        this.F0 = new Path();
        this.G0 = new RectF();
        this.H0 = new RectF();
        this.I0 = new RectF();
        this.J0 = new RectF();
        this.K0 = new Rect();
        this.L0 = new RectF();
        this.M0 = new Rect();
        this.N0 = new Matrix();
        this.O0 = new ArrayList();
        this.Q0 = Collections.EMPTY_LIST;
        this.W0 = 0;
        final Slider slider = (Slider) this;
        this.Y0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: tr
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                slider.F();
            }
        };
        this.Z0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: ur
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                slider.F();
            }
        };
        this.a1 = new d5(7, slider);
        Context context2 = getContext();
        this.b1 = isShown();
        this.a = new Paint();
        this.b = new Paint();
        Paint paint = new Paint(1);
        this.c = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.e = paint3;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.f = paint4;
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.g = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Resources resources = context2.getResources();
        this.A = resources.getDimensionPixelSize(R.dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_side_padding);
        this.s = dimensionPixelOffset;
        this.E = dimensionPixelOffset;
        this.t = resources.getDimensionPixelSize(R.dimen.mtrl_slider_thumb_radius);
        this.u = resources.getDimensionPixelSize(R.dimen.mtrl_slider_track_height);
        this.v = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.w = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.x = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_min_spacing);
        this.e0 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_label_padding);
        this.d0 = resources.getDimensionPixelOffset(R.dimen.m3_slider_track_icon_padding);
        jw.g(context2, attributeSet, i, R.style.Widget_MaterialComponents_Slider);
        int[] iArr = zz2.D;
        jw.i(context2, attributeSet, iArr, i, R.style.Widget_MaterialComponents_Slider, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, R.style.Widget_MaterialComponents_Slider);
        setOrientation(typedArrayObtainStyledAttributes.getInt(2, 0));
        this.k = typedArrayObtainStyledAttributes.getResourceId(11, R.style.Widget_MaterialComponents_Tooltip);
        this.m0 = typedArrayObtainStyledAttributes.getFloat(4, 0.0f);
        this.n0 = typedArrayObtainStyledAttributes.getFloat(5, 1.0f);
        setCentered(typedArrayObtainStyledAttributes.getBoolean(6, false));
        this.r0 = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
        this.s0 = typedArrayObtainStyledAttributes.getInt(7, 0);
        this.y = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(12, k85.B(context2)));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(28);
        int i2 = zHasValue ? 28 : 30;
        int i3 = zHasValue ? 28 : 29;
        ColorStateList colorStateListH = mk5.H(context2, typedArrayObtainStyledAttributes, i2);
        setTrackInactiveTintList(colorStateListH == null ? yi1.o(context2, R.color.material_slider_inactive_track_color) : colorStateListH);
        ColorStateList colorStateListH2 = mk5.H(context2, typedArrayObtainStyledAttributes, i3);
        setTrackActiveTintList(colorStateListH2 == null ? yi1.o(context2, R.color.material_slider_active_track_color) : colorStateListH2);
        ColorStateList colorStateListH3 = mk5.H(context2, typedArrayObtainStyledAttributes, 13);
        setThumbTintList(colorStateListH3 == null ? yi1.o(context2, R.color.material_slider_thumb_color) : colorStateListH3);
        if (typedArrayObtainStyledAttributes.hasValue(17)) {
            setThumbStrokeColor(mk5.H(context2, typedArrayObtainStyledAttributes, 17));
        }
        setThumbStrokeWidth(typedArrayObtainStyledAttributes.getDimension(18, 0.0f));
        ColorStateList colorStateListH4 = mk5.H(context2, typedArrayObtainStyledAttributes, 8);
        setHaloTintList(colorStateListH4 == null ? yi1.o(context2, R.color.material_slider_halo_color) : colorStateListH4);
        this.u0 = typedArrayObtainStyledAttributes.hasValue(26) ? typedArrayObtainStyledAttributes.getInt(26, -1) : typedArrayObtainStyledAttributes.getBoolean(27, true) ? 0 : 2;
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(21);
        int i4 = zHasValue2 ? 21 : 23;
        int i5 = zHasValue2 ? 21 : 22;
        ColorStateList colorStateListH5 = mk5.H(context2, typedArrayObtainStyledAttributes, i4);
        setTickInactiveTintList(colorStateListH5 == null ? yi1.o(context2, R.color.material_slider_inactive_tick_marks_color) : colorStateListH5);
        ColorStateList colorStateListH6 = mk5.H(context2, typedArrayObtainStyledAttributes, i5);
        setTickActiveTintList(colorStateListH6 == null ? yi1.o(context2, R.color.material_slider_active_tick_marks_color) : colorStateListH6);
        setThumbTrackGapSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(19, 0));
        setTrackStopIndicatorSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(41, 0));
        setTrackCornerSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(31, -1));
        setTrackInsideCornerSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(40, 0));
        setTrackIconActiveStart(mk5.I(context2, typedArrayObtainStyledAttributes, 35));
        setTrackIconActiveEnd(mk5.I(context2, typedArrayObtainStyledAttributes, 34));
        setTrackIconActiveColor(mk5.H(context2, typedArrayObtainStyledAttributes, 33));
        setTrackIconInactiveStart(mk5.I(context2, typedArrayObtainStyledAttributes, 38));
        setTrackIconInactiveEnd(mk5.I(context2, typedArrayObtainStyledAttributes, 37));
        setTrackIconInactiveColor(mk5.H(context2, typedArrayObtainStyledAttributes, 36));
        setTrackIconSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(39, 0));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, 0) * 2;
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(20, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, dimensionPixelSize);
        setThumbWidth(dimensionPixelSize2);
        setThumbHeight(dimensionPixelSize3);
        setHaloRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0));
        setThumbElevation(typedArrayObtainStyledAttributes.getDimension(14, 0.0f));
        setTrackHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(32, 0));
        setTickActiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(24, this.L / 2));
        setTickInactiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(25, this.L / 2));
        setLabelBehavior(typedArrayObtainStyledAttributes.getInt(10, 0));
        if (!typedArrayObtainStyledAttributes.getBoolean(0, true)) {
            setEnabled(false);
        }
        setValues(Float.valueOf(this.m0));
        typedArrayObtainStyledAttributes.recycle();
        setFocusable(true);
        setClickable(true);
        this.r = ViewConfiguration.get(context2).getScaledTouchSlop();
        wr wrVar = new wr(slider);
        this.h = wrVar;
        s94.n(this, wrVar);
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.i = accessibilityManager;
        if (Build.VERSION.SDK_INT >= 29) {
            this.X0 = accessibilityManager.getRecommendedTimeoutMillis(10000, 6);
        } else {
            this.X0 = 120000;
        }
    }

    public final void A(ArrayList arrayList) {
        ViewGroup viewGroupX;
        int resourceId;
        ViewGroup viewGroupX2;
        if (arrayList.isEmpty()) {
            xw.l("At least one value must be set");
            return;
        }
        Collections.sort(arrayList);
        if (this.o0.size() == arrayList.size() && this.o0.equals(arrayList)) {
            return;
        }
        this.o0 = arrayList;
        this.z0 = true;
        ArrayList arrayList2 = this.O0;
        int i = 0;
        if (arrayList2.size() != this.o0.size()) {
            arrayList2.clear();
            for (int i2 = 0; i2 < this.o0.size(); i2++) {
                j52 j52Var = new j52();
                j52Var.v();
                j52Var.s(getThumbTintList());
                ju0 ju0Var = new ju0(i);
                ju0 ju0Var2 = new ju0(i);
                ju0 ju0Var3 = new ju0(i);
                ju0 ju0Var4 = new ju0(i);
                float f = this.F / 2.0f;
                rj2 rj2VarI = vk5.i(0);
                x xVar = new x(f);
                x xVar2 = new x(f);
                x xVar3 = new x(f);
                x xVar4 = new x(f);
                oi3 oi3Var = new oi3();
                oi3Var.a = rj2VarI;
                oi3Var.b = rj2VarI;
                oi3Var.c = rj2VarI;
                oi3Var.d = rj2VarI;
                oi3Var.e = xVar;
                oi3Var.f = xVar2;
                oi3Var.g = xVar3;
                oi3Var.h = xVar4;
                oi3Var.i = ju0Var;
                oi3Var.j = ju0Var2;
                oi3Var.k = ju0Var3;
                oi3Var.l = ju0Var4;
                j52Var.setShapeAppearanceModel(oi3Var);
                j52Var.setBounds(0, 0, this.F, this.G);
                j52Var.r(getThumbElevation());
                j52Var.z(getThumbStrokeWidth());
                j52Var.y(getThumbStrokeColor());
                j52Var.setState(getDrawableState());
                arrayList2.add(j52Var);
            }
        }
        this.q0 = 0;
        E();
        ArrayList arrayList3 = this.l;
        if (arrayList3.size() > this.o0.size()) {
            List<d14> listSubList = arrayList3.subList(this.o0.size(), arrayList3.size());
            for (d14 d14Var : listSubList) {
                if (isAttachedToWindow() && (viewGroupX2 = z34.x(this)) != null) {
                    viewGroupX2.getOverlay().remove(d14Var);
                    viewGroupX2.removeOnLayoutChangeListener(d14Var.L);
                }
            }
            listSubList.clear();
        }
        while (arrayList3.size() < this.o0.size()) {
            Context context = getContext();
            int i3 = this.k;
            d14 d14Var2 = new d14(context, i3);
            TypedArray typedArrayW = jw.w(d14Var2.I, null, zz2.K, 0, i3, new int[0]);
            Context context2 = d14Var2.I;
            d14Var2.S = context2.getResources().getDimensionPixelSize(R.dimen.mtrl_tooltip_arrowSize);
            boolean z = typedArrayW.getBoolean(8, true);
            d14Var2.R = z;
            if (z) {
                j5 j5VarJ = d14Var2.j().j();
                j5VarJ.k = d14Var2.F();
                d14Var2.setShapeAppearanceModel(j5VarJ.a());
            } else {
                d14Var2.S = 0;
            }
            CharSequence text = typedArrayW.getText(6);
            boolean zEquals = TextUtils.equals(d14Var2.H, text);
            by3 by3Var = d14Var2.K;
            if (!zEquals) {
                d14Var2.H = text;
                by3Var.e = true;
                d14Var2.invalidateSelf();
            }
            sx3 sx3Var = (!typedArrayW.hasValue(0) || (resourceId = typedArrayW.getResourceId(0, 0)) == 0) ? null : new sx3(context2, resourceId);
            if (sx3Var != null && typedArrayW.hasValue(1)) {
                sx3Var.k = mk5.H(context2, typedArrayW, 1);
            }
            by3Var.c(sx3Var, context2);
            d14Var2.s(ColorStateList.valueOf(typedArrayW.getColor(7, x60.d(x60.f(n95.r(R.attr.colorOnBackground, context2, d14.class.getCanonicalName()), 153), x60.f(n95.r(android.R.attr.colorBackground, context2, d14.class.getCanonicalName()), 229)))));
            d14Var2.x(ColorStateList.valueOf(n95.r(R.attr.colorSurface, context2, d14.class.getCanonicalName())));
            d14Var2.N = typedArrayW.getDimensionPixelSize(2, 0);
            d14Var2.O = typedArrayW.getDimensionPixelSize(4, 0);
            d14Var2.P = typedArrayW.getDimensionPixelSize(5, 0);
            d14Var2.Q = typedArrayW.getDimensionPixelSize(3, 0);
            typedArrayW.recycle();
            arrayList3.add(d14Var2);
            if (isAttachedToWindow() && (viewGroupX = z34.x(this)) != null) {
                int[] iArr = new int[2];
                viewGroupX.getLocationOnScreen(iArr);
                d14Var2.T = iArr[0];
                viewGroupX.getWindowVisibleDisplayFrame(d14Var2.M);
                viewGroupX.addOnLayoutChangeListener(d14Var2.L);
            }
        }
        int i4 = arrayList3.size() == 1 ? 0 : 1;
        int size = arrayList3.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList3.get(i5);
            i5++;
            ((d14) obj).z(i4);
        }
        ArrayList arrayList4 = this.m;
        int size2 = arrayList4.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayList4.get(i6);
            i6++;
            l7 l7Var = (l7) obj2;
            ArrayList arrayList5 = this.o0;
            int size3 = arrayList5.size();
            int i7 = 0;
            while (i7 < size3) {
                Object obj3 = arrayList5.get(i7);
                i7++;
                float fFloatValue = ((Float) obj3).floatValue();
                l7Var.getClass();
                AdvancedSeekBarLayout advancedSeekBarLayout = l7Var.a;
                int i8 = AdvancedSeekBarLayout.C;
                int iRound = Math.round(fFloatValue + advancedSeekBarLayout.v);
                advancedSeekBarLayout.q(Integer.valueOf(iRound));
                n7 n7Var = advancedSeekBarLayout.A;
                if (n7Var != null) {
                    n7Var.b(iRound, false);
                }
            }
        }
        postInvalidate();
    }

    public final boolean B(int i, float f) {
        this.q0 = i;
        int i2 = 0;
        if (Math.abs(f - ((Float) this.o0.get(i)).floatValue()) < 1.0E-4d) {
            return false;
        }
        float minSeparation = getMinSeparation();
        if (this.W0 == 0) {
            if (minSeparation == 0.0f) {
                minSeparation = 0.0f;
            } else {
                float f2 = this.m0;
                minSeparation = nm4.d(f2, this.n0, (minSeparation - this.E) / this.x0, f2);
            }
        }
        if (r() || s()) {
            minSeparation = -minSeparation;
        }
        int i3 = i + 1;
        int i4 = i - 1;
        this.o0.set(i, Float.valueOf(a74.g(f, i4 < 0 ? this.m0 : minSeparation + ((Float) this.o0.get(i4)).floatValue(), i3 >= this.o0.size() ? this.n0 : ((Float) this.o0.get(i3)).floatValue() - minSeparation)));
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            l7 l7Var = (l7) obj;
            float fFloatValue = ((Float) this.o0.get(i)).floatValue();
            l7Var.getClass();
            AdvancedSeekBarLayout advancedSeekBarLayout = l7Var.a;
            int i5 = AdvancedSeekBarLayout.C;
            int iRound = Math.round(fFloatValue + advancedSeekBarLayout.v);
            advancedSeekBarLayout.q(Integer.valueOf(iRound));
            n7 n7Var = advancedSeekBarLayout.A;
            if (n7Var != null) {
                n7Var.b(iRound, true);
            }
        }
        AccessibilityManager accessibilityManager = this.i;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            Runnable runnable = this.j;
            if (runnable == null) {
                this.j = new vr(this);
            } else {
                removeCallbacks(runnable);
            }
            vr vrVar = this.j;
            vrVar.b = i;
            postDelayed(vrVar, 200L);
        }
        return true;
    }

    public final void C() {
        double dRound;
        float f = this.V0;
        float f2 = this.r0;
        if (f2 > 0.0f) {
            int i = (int) ((this.n0 - this.m0) / f2);
            dRound = ((double) Math.round(f * i)) / ((double) i);
        } else {
            dRound = f;
        }
        if (r() || s()) {
            dRound = 1.0d - dRound;
        }
        float f3 = this.n0;
        float f4 = this.m0;
        B(this.p0, (float) ((dRound * ((double) (f3 - f4))) + ((double) f4)));
    }

    public final void D(int i, Rect rect) {
        int iU = this.E + ((int) (u(getValues().get(i).floatValue()) * this.x0));
        int iD = d();
        int iMax = Math.max(this.F / 2, this.y / 2);
        int iMax2 = Math.max(this.G / 2, this.y / 2);
        RectF rectF = new RectF(iU - iMax, iD - iMax2, iU + iMax, iD + iMax2);
        if (s()) {
            this.N0.mapRect(rectF);
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    public final void E() {
        if (!(getBackground() instanceof RippleDrawable) || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            float fU = (u(((Float) this.o0.get(this.q0)).floatValue()) * this.x0) + this.E;
            int iD = d();
            float f = this.H;
            float[] fArr = {fU - f, iD - r3, fU + f, iD + r3};
            if (s()) {
                this.N0.mapPoints(fArr);
            }
            background.setHotspotBounds((int) fArr[0], (int) fArr[1], (int) fArr[2], (int) fArr[3]);
        }
    }

    public final void F() {
        float f;
        boolean zS = s();
        boolean zR = r();
        float f2 = 0.5f;
        if (zS && zR) {
            f = 0.5f;
            f2 = -0.2f;
        } else {
            f = 1.2f;
            if (zS) {
                f2 = 1.2f;
                f = 0.5f;
            }
        }
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d14 d14Var = (d14) obj;
            d14Var.W = f2;
            d14Var.X = f;
            d14Var.invalidateSelf();
        }
        int i2 = this.C;
        if (i2 == 0 || i2 == 1) {
            if (this.p0 == -1 || !isEnabled()) {
                l();
                return;
            } else {
                k(false);
                return;
            }
        }
        if (i2 == 2) {
            l();
            return;
        }
        if (i2 != 3) {
            zz0.n(this.C, "Unexpected labelBehavior: ");
            return;
        }
        if (isEnabled()) {
            Rect rect = new Rect();
            z34.x(this).getHitRect(rect);
            if (getLocalVisibleRect(rect) && this.b1) {
                k(true);
                return;
            }
        }
        l();
    }

    public final void G() {
        if (this.I > 0 && this.P0 == null && this.Q0.isEmpty()) {
            int i = this.F;
            this.J = i;
            this.K = this.I;
            y(Math.round(i * 0.5f), Integer.valueOf(this.p0));
        }
    }

    public final void H() {
        int iMin;
        P();
        float f = this.r0;
        if (f <= 0.0f) {
            I(this.s0);
            return;
        }
        int i = this.u0;
        if (i != 0) {
            iMin = 0;
            if (i == 1) {
                int i2 = (int) (((this.n0 - this.m0) / f) + 1.0f);
                if (i2 <= (this.x0 / this.x) + 1) {
                    iMin = i2;
                }
            } else if (i != 2) {
                zz0.e(this.u0, "Unexpected tickVisibilityMode: ");
                return;
            }
        } else {
            iMin = Math.min((int) (((this.n0 - this.m0) / f) + 1.0f), (this.x0 / this.x) + 1);
        }
        I(iMin);
    }

    public final void I(int i) {
        if (i == 0) {
            this.t0 = null;
            return;
        }
        float[] fArr = this.t0;
        if (fArr == null || fArr.length != i * 2) {
            this.t0 = new float[i * 2];
        }
        float f = this.x0 / (i - 1);
        float fD = d();
        for (int i2 = 0; i2 < i * 2; i2 += 2) {
            float[] fArr2 = this.t0;
            fArr2[i2] = ((i2 / 2.0f) * f) + this.E;
            fArr2[i2 + 1] = fD;
        }
        if (s()) {
            this.N0.mapPoints(this.t0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J(android.graphics.Canvas r11, android.graphics.Paint r12, android.graphics.RectF r13, float r14, int r15) {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr.J(android.graphics.Canvas, android.graphics.Paint, android.graphics.RectF, float, int):void");
    }

    public final void K() {
        Drawable drawable = this.R;
        if (drawable != null) {
            if (!this.S && this.T != null) {
                this.R = drawable.mutate();
                this.S = true;
            }
            if (this.S) {
                this.R.setTintList(this.T);
            }
        }
    }

    public final void L() {
        Drawable drawable = this.P;
        if (drawable != null) {
            if (!this.Q && this.T != null) {
                this.P = drawable.mutate();
                this.Q = true;
            }
            if (this.Q) {
                this.P.setTintList(this.T);
            }
        }
    }

    public final void M() {
        Drawable drawable = this.W;
        if (drawable != null) {
            if (!this.a0 && this.b0 != null) {
                this.W = drawable.mutate();
                this.a0 = true;
            }
            if (this.a0) {
                this.W.setTintList(this.b0);
            }
        }
    }

    public final void N() {
        Drawable drawable = this.U;
        if (drawable != null) {
            if (!this.V && this.b0 != null) {
                this.U = drawable.mutate();
                this.V = true;
            }
            if (this.V) {
                this.U.setTintList(this.b0);
            }
        }
    }

    public final void O(boolean z) {
        int paddingTop;
        int paddingBottom;
        boolean z2;
        if (s()) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        int i = paddingBottom + paddingTop;
        int iMax = Math.max(this.A, Math.max(this.D + i, this.G + i));
        boolean z3 = true;
        if (iMax == this.B) {
            z2 = false;
        } else {
            this.B = iMax;
            z2 = true;
        }
        int iMax2 = Math.max(Math.max(Math.max((this.F / 2) - this.t, 0), Math.max((this.D - this.u) / 2, 0)), Math.max(Math.max(this.v0 - this.v, 0), Math.max(this.w0 - this.w, 0))) + this.s;
        if (this.E == iMax2) {
            z3 = false;
        } else {
            this.E = iMax2;
            if (isLaidOut()) {
                this.x0 = Math.max((s() ? getHeight() : getWidth()) - (this.E * 2), 0);
                H();
            }
        }
        if (s()) {
            float fD = d();
            Matrix matrix = this.N0;
            matrix.reset();
            matrix.setRotate(90.0f, fD, fD);
        }
        if (z2 || z) {
            requestLayout();
        } else if (z3) {
            postInvalidate();
        }
    }

    public final void P() {
        if (this.z0) {
            float f = this.m0;
            float f2 = this.n0;
            if (f >= f2) {
                throw new IllegalStateException("valueFrom(" + f + ") must be smaller than valueTo(" + f2 + ")");
            }
            ArrayList arrayList = this.o0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Float f3 = (Float) obj;
                if (f3.floatValue() < this.m0 || f3.floatValue() > this.n0) {
                    throw new IllegalStateException("Slider value(" + f3 + ") must be greater or equal to valueFrom(" + this.m0 + "), and lower or equal to valueTo(" + this.n0 + ")");
                }
                if (this.r0 > 0.0f && !Q(f3.floatValue())) {
                    float f4 = this.m0;
                    float f5 = this.r0;
                    throw new IllegalStateException("Value(" + f3 + ") must be equal to valueFrom(" + f4 + ") plus a multiple of stepSize(" + f5 + ") when using stepSize(" + f5 + ")");
                }
            }
            if (this.r0 > 0.0f && !Q(this.n0)) {
                throw new IllegalStateException("The stepSize(" + this.r0 + ") must be 0, or a factor of the valueFrom(" + this.m0 + ")-valueTo(" + this.n0 + ") range");
            }
            float minSeparation = getMinSeparation();
            if (minSeparation < 0.0f) {
                throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal to 0");
            }
            float f6 = this.r0;
            if (f6 > 0.0f && minSeparation > 0.0f) {
                if (this.W0 != 1) {
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") cannot be set as a dimension when using stepSize(" + f6 + ")");
                }
                if (minSeparation < f6 || !o(minSeparation)) {
                    float f7 = this.r0;
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal and a multiple of stepSize(" + f7 + ") when using stepSize(" + f7 + ")");
                }
            }
            float f8 = this.r0;
            if (f8 != 0.0f) {
                if (((int) f8) != f8) {
                    Log.w("yr", "Floating point value used for stepSize(" + f8 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
                float f9 = this.m0;
                if (((int) f9) != f9) {
                    Log.w("yr", "Floating point value used for valueFrom(" + f9 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
                float f10 = this.n0;
                if (((int) f10) != f10) {
                    Log.w("yr", "Floating point value used for valueTo(" + f10 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
            }
            this.z0 = false;
        }
    }

    public final boolean Q(float f) {
        return o(new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.m0)), MathContext.DECIMAL64).doubleValue());
    }

    public final float R(float f) {
        return (u(f) * this.x0) + this.E;
    }

    public final void a(int i, Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, i, this.G);
        } else {
            float fMax = Math.max(i, this.G) / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    public final void b(Canvas canvas, RectF rectF, Drawable drawable, boolean z) {
        if (drawable != null) {
            int i = this.c0;
            float f = rectF.right - rectF.left;
            int i2 = this.d0;
            float f2 = (i2 * 2) + i;
            RectF rectF2 = this.L0;
            if (f >= f2) {
                float f3 = z ^ (r() || s()) ? rectF.left + i2 : (rectF.right - i2) - i;
                float f4 = i;
                float fD = d() - (f4 / 2.0f);
                rectF2.set(f3, fD, f3 + f4, f4 + fD);
            } else {
                rectF2.setEmpty();
            }
            if (rectF2.isEmpty()) {
                return;
            }
            if (s()) {
                this.N0.mapRect(rectF2);
            }
            Rect rect = this.M0;
            rectF2.round(rect);
            drawable.setBounds(rect);
            drawable.draw(canvas);
        }
    }

    public final int c(int i) {
        if (!this.l0 || i != this.p0 || this.P0 != null || !this.Q0.isEmpty()) {
            return this.I;
        }
        return this.I - ((this.F - Math.round(this.F * 0.5f)) / 2);
    }

    public final int d() {
        int i = this.B / 2;
        int i2 = this.C;
        return i + ((i2 == 1 || i2 == 3) ? ((d14) this.l.get(0)).getIntrinsicHeight() : 0);
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.h.m(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.a.setColor(n(this.E0));
        this.b.setColor(n(this.D0));
        this.e.setColor(n(this.C0));
        this.f.setColor(n(this.B0));
        this.g.setColor(n(this.C0));
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            d14 d14Var = (d14) obj;
            if (d14Var.isStateful()) {
                d14Var.setState(getDrawableState());
            }
        }
        while (true) {
            ArrayList arrayList2 = this.O0;
            if (i >= arrayList2.size()) {
                int iN = n(this.A0);
                Paint paint = this.d;
                paint.setColor(iN);
                paint.setAlpha(63);
                return;
            }
            if (((j52) arrayList2.get(i)).isStateful()) {
                ((j52) arrayList2.get(i)).setState(getDrawableState());
            }
            i++;
        }
    }

    public final ValueAnimator e(boolean z) {
        int iJ;
        TimeInterpolator timeInterpolatorK;
        float fFloatValue = z ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = z ? this.q : this.p;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        int i = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z ? 1.0f : 0.0f);
        if (z) {
            iJ = nl1.J(getContext(), R.attr.motionDurationMedium4, 83);
            timeInterpolatorK = nl1.K(getContext(), R.attr.motionEasingEmphasizedInterpolator, yg.e);
        } else {
            iJ = nl1.J(getContext(), R.attr.motionDurationShort3, 117);
            timeInterpolatorK = nl1.K(getContext(), R.attr.motionEasingEmphasizedAccelerateInterpolator, yg.c);
        }
        valueAnimatorOfFloat.setDuration(iJ);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorK);
        valueAnimatorOfFloat.addUpdateListener(new tb(i, this));
        return valueAnimatorOfFloat;
    }

    public final void f(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF, int i, int i2) {
        if (f2 - f > getTrackCornerSize() - i2) {
            rectF.set(f, f3, f2, f4);
        } else {
            rectF.setEmpty();
        }
        J(canvas, this.a, rectF, getTrackCornerSize(), i);
    }

    public final void g(Canvas canvas, float f, float f2) {
        for (int i = 0; i < this.o0.size(); i++) {
            float fR = R(((Float) this.o0.get(i)).floatValue());
            float fC = (this.F / 2.0f) + c(i);
            if (f >= fR - fC && f <= fR + fC) {
                return;
            }
        }
        boolean zS = s();
        Paint paint = this.g;
        if (zS) {
            canvas.drawPoint(f2, f, paint);
        } else {
            canvas.drawPoint(f, f2, paint);
        }
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.h.k;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public abstract float getThumbElevation();

    public abstract int getThumbRadius();

    public abstract ColorStateList getThumbStrokeColor();

    public abstract float getThumbStrokeWidth();

    public abstract ColorStateList getThumbTintList();

    public abstract int getTrackCornerSize();

    public List<Float> getValues() {
        return new ArrayList(this.o0);
    }

    public final void h(Canvas canvas, int i, int i2, float f, Drawable drawable) {
        canvas.save();
        if (s()) {
            canvas.concat(this.N0);
        }
        canvas.translate((this.E + ((int) (u(f) * i))) - (drawable.getBounds().width() / 2.0f), i2 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(int r7, int r8, android.graphics.Canvas r9, android.graphics.Paint r10) {
        /*
            r6 = this;
        L0:
            if (r7 >= r8) goto L6f
            boolean r0 = r6.s()
            float[] r1 = r6.t0
            if (r0 == 0) goto Lf
            int r0 = r7 + 1
            r0 = r1[r0]
            goto L11
        Lf:
            r0 = r1[r7]
        L11:
            r1 = 0
        L12:
            java.util.ArrayList r2 = r6.o0
            int r2 = r2.size()
            r3 = 1073741824(0x40000000, float:2.0)
            if (r1 >= r2) goto L45
            java.util.ArrayList r2 = r6.o0
            java.lang.Object r2 = r2.get(r1)
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            float r2 = r6.R(r2)
            int r4 = r6.c(r1)
            float r4 = (float) r4
            int r5 = r6.F
            float r5 = (float) r5
            float r5 = r5 / r3
            float r5 = r5 + r4
            float r3 = r2 - r5
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 < 0) goto L42
            float r2 = r2 + r5
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L42
            goto L6c
        L42:
            int r1 = r1 + 1
            goto L12
        L45:
            boolean r1 = r6.O
            if (r1 == 0) goto L61
            int r1 = r6.x0
            int r2 = r6.E
            int r2 = r2 * 2
            int r2 = r2 + r1
            float r1 = (float) r2
            float r1 = r1 / r3
            int r2 = r6.I
            float r2 = (float) r2
            float r3 = r1 - r2
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 < 0) goto L61
            float r1 = r1 + r2
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L61
            goto L6c
        L61:
            float[] r0 = r6.t0
            r1 = r0[r7]
            int r2 = r7 + 1
            r0 = r0[r2]
            r9.drawPoint(r1, r0, r10)
        L6c:
            int r7 = r7 + 2
            goto L0
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr.i(int, int, android.graphics.Canvas, android.graphics.Paint):void");
    }

    public final void j(Canvas canvas, RectF rectF, RectF rectF2) {
        if (this.P == null && this.R == null && this.U == null && this.W == null) {
            return;
        }
        if (this.o0.size() > 1) {
            Log.w("yr", "Track icons can only be used when only 1 thumb is present.");
        }
        b(canvas, rectF, this.P, true);
        b(canvas, rectF2, this.U, true);
        b(canvas, rectF, this.R, false);
        b(canvas, rectF2, this.W, false);
    }

    public final void k(boolean z) {
        if (!this.o) {
            this.o = true;
            ValueAnimator valueAnimatorE = e(true);
            this.p = valueAnimatorE;
            this.q = null;
            valueAnimatorE.start();
        }
        ArrayList arrayList = this.l;
        Iterator it = arrayList.iterator();
        if (z) {
            for (int i = 0; i < this.o0.size() && it.hasNext(); i++) {
                if (i != this.q0) {
                    z((d14) it.next(), ((Float) this.o0.get(i)).floatValue());
                }
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(arrayList.size()), Integer.valueOf(this.o0.size())));
        }
        z((d14) it.next(), ((Float) this.o0.get(this.q0)).floatValue());
    }

    public final void l() {
        if (this.o) {
            this.o = false;
            ValueAnimator valueAnimatorE = e(false);
            this.q = valueAnimatorE;
            this.p = null;
            valueAnimatorE.addListener(new j4(2, this));
            this.q.start();
        }
    }

    public final float[] m() {
        float fFloatValue = ((Float) this.o0.get(0)).floatValue();
        ArrayList arrayList = this.o0;
        float fFloatValue2 = ((Float) arrayList.get(arrayList.size() - 1)).floatValue();
        if (this.o0.size() == 1) {
            fFloatValue = this.m0;
        }
        float fU = u(fFloatValue);
        float fU2 = u(fFloatValue2);
        if (this.O) {
            float fMin = Math.min(0.5f, fU2);
            fU2 = Math.max(0.5f, fU2);
            fU = fMin;
        }
        return (this.O || !(r() || s())) ? new float[]{fU, fU2} : new float[]{fU2, fU};
    }

    public final int n(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final boolean o(double d) {
        double dDoubleValue = new BigDecimal(Double.toString(d)).divide(new BigDecimal(Float.toString(this.r0)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b1 = isShown();
        getViewTreeObserver().addOnScrollChangedListener(this.Y0);
        getViewTreeObserver().addOnGlobalLayoutListener(this.Z0);
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d14 d14Var = (d14) obj;
            ViewGroup viewGroupX = z34.x(this);
            if (viewGroupX == null) {
                d14Var.getClass();
            } else {
                d14Var.getClass();
                int[] iArr = new int[2];
                viewGroupX.getLocationOnScreen(iArr);
                d14Var.T = iArr[0];
                viewGroupX.getWindowVisibleDisplayFrame(d14Var.M);
                viewGroupX.addOnLayoutChangeListener(d14Var.L);
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        vr vrVar = this.j;
        if (vrVar != null) {
            removeCallbacks(vrVar);
        }
        int i = 0;
        this.o = false;
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d14 d14Var = (d14) obj;
            ViewGroup viewGroupX = z34.x(this);
            if (viewGroupX != null) {
                viewGroupX.getOverlay().remove(d14Var);
                viewGroupX.removeOnLayoutChangeListener(d14Var.L);
            }
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.Y0);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.Z0);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instruction units count: 852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        wr wrVar = this.h;
        if (!z) {
            x();
            this.p0 = -1;
            wrVar.j(this.q0);
            return;
        }
        if (this.p0 == -1) {
            if (i == 1) {
                t(Integer.MAX_VALUE);
            } else if (i == 2) {
                t(Integer.MIN_VALUE);
            } else if (i == 17) {
                t((r() || s()) ? -2147483647 : Integer.MAX_VALUE);
            } else if (i == 66) {
                if (!r() && !s()) {
                    i = Integer.MIN_VALUE;
                }
                t(i);
            }
            this.p0 = this.q0;
        }
        x();
        G();
        wrVar.w(this.q0);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setVisibleToUser(false);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        Float fValueOf;
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        this.p0 = this.q0;
        boolean zIsLongPress = this.y0 | keyEvent.isLongPress();
        this.y0 = zIsLongPress;
        float fRound = this.r0;
        if (zIsLongPress) {
            if (fRound == 0.0f) {
                fRound = 1.0f;
            }
            if ((this.n0 - this.m0) / fRound > 20.0f) {
                fRound *= Math.round(r0 / 20.0f);
            }
        } else if (fRound == 0.0f) {
            fRound = 1.0f;
        }
        if (i == 21) {
            if (!r()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i != 22) {
            fValueOf = i != 69 ? (i == 70 || i == 81) ? Float.valueOf(fRound) : null : Float.valueOf(-fRound);
        } else {
            if (r()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        }
        if (fValueOf != null) {
            if (B(this.p0, fValueOf.floatValue() + ((Float) this.o0.get(this.p0)).floatValue())) {
                E();
                postInvalidate();
            }
            return true;
        }
        if (i != 61) {
            return super.onKeyDown(i, keyEvent);
        }
        x();
        if (keyEvent.hasNoModifiers()) {
            return t(1);
        }
        if (keyEvent.isShiftPressed()) {
            return t(-1);
        }
        return false;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.y0 = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Rect rect = this.i0;
        rect.left = 0;
        rect.top = 0;
        rect.right = i3 - i;
        rect.bottom = i4 - i2;
        ArrayList arrayList = this.j0;
        if (!arrayList.contains(rect)) {
            arrayList.add(rect);
        }
        WeakHashMap weakHashMap = s94.a;
        if (Build.VERSION.SDK_INT >= 29) {
            o94.c(this, arrayList);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.C;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.B + ((i3 == 1 || i3 == 3) ? ((d14) this.l.get(0)).getIntrinsicHeight() : 0), 1073741824);
        if (s()) {
            super.onMeasure(iMakeMeasureSpec, i2);
        } else {
            super.onMeasure(i, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        xr xrVar = (xr) parcelable;
        super.onRestoreInstanceState(xrVar.getSuperState());
        this.m0 = xrVar.a;
        this.n0 = xrVar.b;
        A(xrVar.c);
        this.r0 = xrVar.d;
        if (xrVar.e) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        xr xrVar = new xr(super.onSaveInstanceState());
        xrVar.a = this.m0;
        xrVar.b = this.n0;
        xrVar.c = new ArrayList(this.o0);
        xrVar.d = this.r0;
        xrVar.e = hasFocus();
        return xrVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (s()) {
            i = i2;
        }
        this.x0 = Math.max(i - (this.E * 2), 0);
        H();
        E();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i = 0;
        if (isEnabled()) {
            float y = s() ? motionEvent.getY() : motionEvent.getX();
            float x = s() ? motionEvent.getX() : motionEvent.getY();
            float f = (y - this.E) / this.x0;
            this.V0 = f;
            float fMax = Math.max(0.0f, f);
            this.V0 = fMax;
            this.V0 = Math.min(1.0f, fMax);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                int i2 = this.r;
                if (actionMasked == 1) {
                    this.l0 = false;
                    MotionEvent motionEvent2 = this.h0;
                    if (motionEvent2 != null && motionEvent2.getActionMasked() == 0) {
                        float f2 = i2;
                        if (Math.abs(this.h0.getX() - motionEvent.getX()) <= f2 && Math.abs(this.h0.getY() - motionEvent.getY()) <= f2) {
                            Slider slider = (Slider) this;
                            if (slider.getActiveThumbIndex() == -1) {
                                slider.setActiveThumbIndex(0);
                            }
                            v();
                        }
                    }
                    if (this.p0 != -1) {
                        C();
                        E();
                        x();
                        this.p0 = -1;
                        w();
                    }
                    invalidate();
                } else if (actionMasked == 2) {
                    if (!this.l0) {
                        if ((s() || !q(motionEvent) || Math.abs(y - this.f0) >= i2) && (!s() || !p(motionEvent) || Math.abs(x - this.g0) >= i2 * 0.8f)) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            Slider slider2 = (Slider) this;
                            if (slider2.getActiveThumbIndex() == -1) {
                                slider2.setActiveThumbIndex(0);
                            }
                            this.l0 = true;
                            G();
                            v();
                        }
                    }
                    C();
                    E();
                    invalidate();
                } else if (actionMasked == 3) {
                    this.l0 = false;
                    if (this.p0 != -1 && !this.k0.isEmpty()) {
                        while (true) {
                            if (i >= this.o0.size()) {
                                break;
                            }
                            if (i == this.p0) {
                                B(i, ((Float) this.k0.get(i)).floatValue());
                                break;
                            }
                            i++;
                        }
                    }
                    E();
                    x();
                    this.p0 = -1;
                    w();
                    invalidate();
                }
            } else {
                this.f0 = y;
                this.g0 = x;
                this.k0.clear();
                this.k0 = getValues();
                if ((s() || !q(motionEvent)) && (!s() || !p(motionEvent))) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    Slider slider3 = (Slider) this;
                    if (slider3.getActiveThumbIndex() == -1) {
                        slider3.setActiveThumbIndex(0);
                    }
                    requestFocus();
                    this.l0 = true;
                    G();
                    v();
                    C();
                    E();
                    invalidate();
                }
            }
            setPressed(this.l0);
            this.h0 = MotionEvent.obtain(motionEvent);
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        this.b1 = z;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            ViewGroup viewGroupX = z34.x(this);
            ViewOverlay overlay = viewGroupX == null ? null : viewGroupX.getOverlay();
            if (overlay == null) {
                return;
            }
            ArrayList arrayList = this.l;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                overlay.remove((d14) obj);
            }
        }
    }

    public final boolean p(MotionEvent motionEvent) {
        if (motionEvent.getToolType(0) != 3) {
            for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if ((viewGroup.canScrollHorizontally(1) || viewGroup.canScrollHorizontally(-1)) && viewGroup.shouldDelayChildPressedState()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean q(MotionEvent motionEvent) {
        if (motionEvent.getToolType(0) != 3) {
            for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean r() {
        return getLayoutDirection() == 1;
    }

    public final boolean s() {
        return this.z == 1;
    }

    public void setActiveThumbIndex(int i) {
        this.p0 = i;
    }

    public abstract void setCentered(boolean z);

    public void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.P0 = null;
        this.Q0 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            List list = this.Q0;
            Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
            a(this.F, drawableNewDrawable);
            list.add(drawableNewDrawable);
        }
        postInvalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public abstract void setHaloRadius(int i);

    public abstract void setHaloTintList(ColorStateList colorStateList);

    public abstract void setLabelBehavior(int i);

    public abstract void setOrientation(int i);

    public void setSeparationUnit(int i) {
        this.W0 = i;
        this.z0 = true;
        postInvalidate();
    }

    public abstract void setThumbElevation(float f);

    public abstract void setThumbHeight(int i);

    public abstract void setThumbStrokeColor(ColorStateList colorStateList);

    public abstract void setThumbStrokeWidth(float f);

    public abstract void setThumbTintList(ColorStateList colorStateList);

    public abstract void setThumbTrackGapSize(int i);

    public abstract void setThumbWidth(int i);

    public abstract void setTickActiveRadius(int i);

    public abstract void setTickActiveTintList(ColorStateList colorStateList);

    public abstract void setTickInactiveRadius(int i);

    public abstract void setTickInactiveTintList(ColorStateList colorStateList);

    public abstract void setTrackActiveTintList(ColorStateList colorStateList);

    public abstract void setTrackCornerSize(int i);

    public abstract void setTrackHeight(int i);

    public abstract void setTrackIconActiveColor(ColorStateList colorStateList);

    public abstract void setTrackIconActiveEnd(Drawable drawable);

    public abstract void setTrackIconActiveStart(Drawable drawable);

    public abstract void setTrackIconInactiveColor(ColorStateList colorStateList);

    public abstract void setTrackIconInactiveEnd(Drawable drawable);

    public abstract void setTrackIconInactiveStart(Drawable drawable);

    public abstract void setTrackIconSize(int i);

    public abstract void setTrackInactiveTintList(ColorStateList colorStateList);

    public abstract void setTrackInsideCornerSize(int i);

    public abstract void setTrackStopIndicatorSize(int i);

    public void setValues(Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        A(arrayList);
    }

    public final boolean t(int i) {
        int i2 = this.q0;
        long j = ((long) i2) + ((long) i);
        long size = this.o0.size() - 1;
        if (j < 0) {
            j = 0;
        } else if (j > size) {
            j = size;
        }
        int i3 = (int) j;
        this.q0 = i3;
        if (i3 == i2) {
            return false;
        }
        this.p0 = i3;
        G();
        E();
        postInvalidate();
        return true;
    }

    public final float u(float f) {
        float f2 = this.m0;
        float f3 = (f - f2) / (this.n0 - f2);
        return (r() || s()) ? 1.0f - f3 : f3;
    }

    public final void v() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o7 o7Var = (o7) obj;
            o7Var.getClass();
            n7 seekBarChangeListener = o7Var.a.getSeekBarChangeListener();
            if (seekBarChangeListener != null) {
                seekBarChangeListener.a();
            }
        }
    }

    public final void w() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o7 o7Var = (o7) obj;
            o7Var.getClass();
            AdvancedSeekBarLayout advancedSeekBarLayout = o7Var.a;
            int progress = advancedSeekBarLayout.getProgress();
            n7 seekBarChangeListener = advancedSeekBarLayout.getSeekBarChangeListener();
            if (seekBarChangeListener != null) {
                seekBarChangeListener.i(progress);
            }
        }
    }

    public final void x() {
        int i;
        if (this.I <= 0 || (i = this.J) == -1 || this.K == -1) {
            return;
        }
        y(i, Integer.valueOf(this.p0));
    }

    public final void y(int i, Integer num) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.O0;
            if (i3 >= arrayList.size()) {
                O(false);
                return;
            }
            if (num == null || i3 == num.intValue()) {
                j52 j52Var = (j52) arrayList.get(i3);
                ju0 ju0Var = new ju0(i2);
                ju0 ju0Var2 = new ju0(i2);
                ju0 ju0Var3 = new ju0(i2);
                ju0 ju0Var4 = new ju0(i2);
                float f = i / 2.0f;
                rj2 rj2VarI = vk5.i(0);
                x xVar = new x(f);
                x xVar2 = new x(f);
                x xVar3 = new x(f);
                x xVar4 = new x(f);
                oi3 oi3Var = new oi3();
                oi3Var.a = rj2VarI;
                oi3Var.b = rj2VarI;
                oi3Var.c = rj2VarI;
                oi3Var.d = rj2VarI;
                oi3Var.e = xVar;
                oi3Var.f = xVar2;
                oi3Var.g = xVar3;
                oi3Var.h = xVar4;
                oi3Var.i = ju0Var;
                oi3Var.j = ju0Var2;
                oi3Var.k = ju0Var3;
                oi3Var.l = ju0Var4;
                j52Var.setShapeAppearanceModel(oi3Var);
                ((j52) arrayList.get(i3)).setBounds(0, 0, i, this.G);
            }
            i3++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(defpackage.d14 r5, float r6) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr.z(d14, float):void");
    }

    public void setValues(List<Float> list) {
        A(new ArrayList(list));
    }

    public void setCustomThumbDrawablesForValues(int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            drawableArr[i] = getResources().getDrawable(iArr[i]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }
}

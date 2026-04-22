package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.a33;
import defpackage.b33;
import defpackage.c33;
import defpackage.cp0;
import defpackage.d55;
import defpackage.e33;
import defpackage.ei4;
import defpackage.ez0;
import defpackage.f33;
import defpackage.g33;
import defpackage.h33;
import defpackage.hh;
import defpackage.hm0;
import defpackage.io2;
import defpackage.iw;
import defpackage.j94;
import defpackage.ju2;
import defpackage.k33;
import defpackage.l33;
import defpackage.m23;
import defpackage.m33;
import defpackage.m94;
import defpackage.ma4;
import defpackage.n23;
import defpackage.n33;
import defpackage.nm4;
import defpackage.o23;
import defpackage.o33;
import defpackage.oe2;
import defpackage.oe3;
import defpackage.p02;
import defpackage.p23;
import defpackage.pe2;
import defpackage.pk4;
import defpackage.ps3;
import defpackage.q33;
import defpackage.r20;
import defpackage.s20;
import defpackage.s42;
import defpackage.s94;
import defpackage.se2;
import defpackage.t03;
import defpackage.t23;
import defpackage.t94;
import defpackage.tk3;
import defpackage.u23;
import defpackage.u6;
import defpackage.u71;
import defpackage.ul3;
import defpackage.v23;
import defpackage.v6;
import defpackage.vm2;
import defpackage.w23;
import defpackage.w91;
import defpackage.w94;
import defpackage.xw;
import defpackage.y23;
import defpackage.y25;
import defpackage.y40;
import defpackage.yw1;
import defpackage.z23;
import defpackage.zz0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements oe3, oe2 {
    public static boolean D0;
    public static boolean E0;
    public static final int[] F0 = {R.attr.nestedScrollingEnabled};
    public static final float G0 = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final boolean H0 = true;
    public static final boolean I0 = true;
    public static final Class[] J0;
    public static final iw K0;
    public static final l33 L0;
    public int A;
    public final boolean A0;
    public boolean B;
    public final o23 B0;
    public final AccessibilityManager C;
    public final cp0 C0;
    public ArrayList D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public u23 I;
    public EdgeEffect J;
    public EdgeEffect K;
    public EdgeEffect L;
    public EdgeEffect M;
    public v23 N;
    public int O;
    public int P;
    public VelocityTracker Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public a33 W;
    public final float a;
    public final int a0;
    public final u71 b;
    public final int b0;
    public final f33 c;
    public final float c0;
    public h33 d;
    public final float d0;
    public final v6 e;
    public boolean e0;
    public final s20 f;
    public final n33 f0;
    public final ps3 g;
    public w91 g0;
    public boolean h;
    public final y40 h0;
    public final n23 i;
    public final k33 i0;
    public final Rect j;
    public c33 j0;
    public final Rect k;
    public ArrayList k0;
    public final RectF l;
    public boolean l0;
    public p23 m;
    public boolean m0;
    public a n;
    public final o23 n0;
    public g33 o;
    public boolean o0;
    public final ArrayList p;
    public q33 p0;
    public final ArrayList q;
    public final int[] q0;
    public final ArrayList r;
    public pe2 r0;
    public b33 s;
    public final int[] s0;
    public boolean t;
    public final int[] t0;
    public boolean u;
    public final int[] u0;
    public boolean v;
    public final ArrayList v0;
    public int w;
    public final n23 w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public int y0;
    public boolean z;
    public int z0;

    static {
        Class cls = Integer.TYPE;
        J0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        K0 = new iw(3);
        L0 = new l33();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerView(Context context, AttributeSet attributeSet, int i) throws NoSuchMethodException {
        float fA;
        AttributeSet attributeSet2;
        TypedArray typedArray;
        char c;
        char c2;
        char c3;
        Context context2;
        int i2;
        int i3;
        Object[] objArr;
        Constructor constructor;
        super(context, attributeSet, i);
        this.b = new u71(2, this);
        f33 f33Var = new f33();
        f33Var.h = this;
        ArrayList arrayList = new ArrayList();
        f33Var.d = arrayList;
        f33Var.e = null;
        f33Var.f = new ArrayList();
        f33Var.a = Collections.unmodifiableList(arrayList);
        f33Var.b = 2;
        f33Var.c = 2;
        this.c = f33Var;
        this.g = new ps3(9);
        this.i = new n23(this, 0);
        this.j = new Rect();
        this.k = new Rect();
        this.l = new RectF();
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.w = 0;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = 0;
        this.I = L0;
        hm0 hm0Var = new hm0();
        hm0Var.a = null;
        hm0Var.b = new ArrayList();
        hm0Var.c = 120L;
        hm0Var.d = 120L;
        hm0Var.e = 250L;
        hm0Var.f = 250L;
        int i4 = 1;
        hm0Var.g = true;
        hm0Var.h = new ArrayList();
        hm0Var.i = new ArrayList();
        hm0Var.j = new ArrayList();
        hm0Var.k = new ArrayList();
        hm0Var.l = new ArrayList();
        hm0Var.m = new ArrayList();
        hm0Var.n = new ArrayList();
        hm0Var.o = new ArrayList();
        hm0Var.p = new ArrayList();
        hm0Var.q = new ArrayList();
        hm0Var.r = new ArrayList();
        this.N = hm0Var;
        this.O = 0;
        this.P = -1;
        this.c0 = Float.MIN_VALUE;
        this.d0 = Float.MIN_VALUE;
        this.e0 = true;
        this.f0 = new n33(this);
        this.h0 = I0 ? new y40() : null;
        k33 k33Var = new k33();
        k33Var.a = -1;
        k33Var.b = 0;
        k33Var.c = 0;
        k33Var.d = 1;
        k33Var.e = 0;
        k33Var.f = false;
        k33Var.g = false;
        k33Var.h = false;
        k33Var.i = false;
        k33Var.j = false;
        k33Var.k = false;
        this.i0 = k33Var;
        this.l0 = false;
        this.m0 = false;
        o23 o23Var = new o23(this);
        this.n0 = o23Var;
        this.o0 = false;
        this.q0 = new int[2];
        this.s0 = new int[2];
        this.t0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new ArrayList();
        this.w0 = new n23(this, i4);
        this.y0 = 0;
        this.z0 = 0;
        this.B0 = new o23(this);
        this.C0 = new cp0(getContext(), new s42(14, this));
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.V = viewConfiguration.getScaledTouchSlop();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            Method method = w94.a;
            fA = hh.d(viewConfiguration);
        } else {
            fA = w94.a(viewConfiguration, context);
        }
        this.c0 = fA;
        this.d0 = i5 >= 26 ? hh.e(viewConfiguration) : w94.a(viewConfiguration, context);
        this.a0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.b0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.N.a = o23Var;
        vm2 vm2Var = new vm2(8, this);
        v6 v6Var = new v6();
        v6Var.b = new ju2(30);
        v6Var.c = new ArrayList();
        v6Var.d = new ArrayList();
        v6Var.a = 0;
        v6Var.e = vm2Var;
        v6Var.f = new s42(3, v6Var);
        this.e = v6Var;
        this.f = new s20(new io2(7, this));
        WeakHashMap weakHashMap = s94.a;
        if ((i5 >= 26 ? m94.a(this) : 0) == 0 && i5 >= 26) {
            m94.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.C = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new q33(this));
        int[] iArr = t03.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        s94.m(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.h = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                xw.l("Trying to set fast scroller without both required drawables.".concat(B()));
                throw null;
            }
            Resources resources = getContext().getResources();
            c = 2;
            context2 = context;
            typedArray = typedArrayObtainStyledAttributes;
            c2 = 1;
            c3 = 3;
            i3 = 4;
            i2 = i;
            attributeSet2 = attributeSet;
            new ez0(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.tombayley.volumepanel.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.tombayley.volumepanel.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.tombayley.volumepanel.R.dimen.fastscroll_margin));
        } else {
            attributeSet2 = attributeSet;
            typedArray = typedArrayObtainStyledAttributes;
            c = 2;
            c2 = 1;
            c3 = 3;
            context2 = context;
            i2 = i;
            i3 = 4;
        }
        typedArray.recycle();
        this.A0 = context2.getPackageManager().hasSystemFeature("android.hardware.rotaryencoder.lowres");
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context2.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context2.getClassLoader()).asSubclass(a.class);
                    try {
                        Constructor constructor2 = clsAsSubclass.getConstructor(J0);
                        objArr = new Object[i3];
                        objArr[0] = context2;
                        objArr[c2] = attributeSet2;
                        objArr[c] = Integer.valueOf(i2);
                        objArr[c3] = 0;
                        constructor = constructor2;
                    } catch (NoSuchMethodException e) {
                        try {
                            objArr = null;
                            constructor = clsAsSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Error creating LayoutManager " + str, e2);
                        }
                    }
                    constructor.setAccessible(c2);
                    setLayoutManager((a) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    m23.k(attributeSet2.getPositionDescription(), ": Class is not a LayoutManager ", str, e3);
                    throw null;
                } catch (ClassNotFoundException e4) {
                    m23.k(attributeSet2.getPositionDescription(), ": Unable to find LayoutManager ", str, e4);
                    throw null;
                } catch (IllegalAccessException e5) {
                    m23.k(attributeSet2.getPositionDescription(), ": Cannot access non-public constructor ", str, e5);
                    throw null;
                } catch (InstantiationException e6) {
                    m23.k(attributeSet2.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e6);
                    throw null;
                } catch (InvocationTargetException e7) {
                    m23.k(attributeSet2.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e7);
                    throw null;
                }
            }
        }
        int[] iArr2 = F0;
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet2, iArr2, i2, 0);
        s94.m(this, context2, iArr2, attributeSet2, typedArrayObtainStyledAttributes2, i2);
        boolean z = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z);
        setTag(com.tombayley.volumepanel.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    public static RecyclerView H(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewH = H(viewGroup.getChildAt(i));
            if (recyclerViewH != null) {
                return recyclerViewH;
            }
        }
        return null;
    }

    public static o33 N(View view) {
        if (view == null) {
            return null;
        }
        return ((y23) view.getLayoutParams()).a;
    }

    public static void O(View view, Rect rect) {
        y23 y23Var = (y23) view.getLayoutParams();
        Rect rect2 = y23Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) y23Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) y23Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) y23Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) y23Var).bottomMargin);
    }

    private pe2 getScrollingChildHelper() {
        if (this.r0 == null) {
            this.r0 = new pe2(this);
        }
        return this.r0;
    }

    public static void k(o33 o33Var) {
        WeakReference weakReference = o33Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == o33Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            o33Var.b = null;
        }
    }

    public static int n(int i, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i2) {
        if (i > 0 && edgeEffect != null && y25.n(edgeEffect) != 0.0f) {
            int iRound = Math.round(y25.x(edgeEffect, ((-i) * 4.0f) / i2, 0.5f) * ((-i2) / 4.0f));
            if (iRound != i) {
                edgeEffect.finish();
            }
            return i - iRound;
        }
        if (i >= 0 || edgeEffect2 == null || y25.n(edgeEffect2) == 0.0f) {
            return i;
        }
        float f = i2;
        int iRound2 = Math.round(y25.x(edgeEffect2, (i * 4.0f) / f, 0.5f) * (f / 4.0f));
        if (iRound2 != i) {
            edgeEffect2.finish();
        }
        return i - iRound2;
    }

    public static void setDebugAssertionsEnabled(boolean z) {
        D0 = z;
    }

    public static void setVerboseLoggingEnabled(boolean z) {
        E0 = z;
    }

    public final void A() {
        if (this.K != null) {
            return;
        }
        ((l33) this.I).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.K = edgeEffect;
        if (this.h) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String B() {
        return " " + super.toString() + ", adapter:" + this.m + ", layout:" + this.n + ", context:" + getContext();
    }

    public final void C(k33 k33Var) {
        if (getScrollState() != 2) {
            k33Var.getClass();
            return;
        }
        OverScroller overScroller = this.f0.c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        k33Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final View D(float f, float f2) {
        s20 s20Var = this.f;
        for (int iQ = s20Var.q() - 1; iQ >= 0; iQ--) {
            View viewP = s20Var.p(iQ);
            float translationX = viewP.getTranslationX();
            float translationY = viewP.getTranslationY();
            if (f >= viewP.getLeft() + translationX && f <= viewP.getRight() + translationX && f2 >= viewP.getTop() + translationY && f2 <= viewP.getBottom() + translationY) {
                return viewP;
            }
        }
        return null;
    }

    public final View E(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean F(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            b33 b33Var = (b33) arrayList.get(i);
            if (b33Var.c(this, motionEvent) && action != 3) {
                this.s = b33Var;
                return true;
            }
        }
        return false;
    }

    public final void G(int[] iArr) {
        s20 s20Var = this.f;
        int iQ = s20Var.q();
        if (iQ == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iQ; i3++) {
            o33 o33VarN = N(s20Var.p(i3));
            if (!o33VarN.q()) {
                int iD = o33VarN.d();
                if (iD < i) {
                    i = iD;
                }
                if (iD > i2) {
                    i2 = iD;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final o33 I(int i) {
        o33 o33Var = null;
        if (this.E) {
            return null;
        }
        s20 s20Var = this.f;
        int iT = s20Var.t();
        for (int i2 = 0; i2 < iT; i2++) {
            o33 o33VarN = N(s20Var.s(i2));
            if (o33VarN != null && !o33VarN.j() && K(o33VarN) == i) {
                if (!((ArrayList) s20Var.e).contains(o33VarN.a)) {
                    return o33VarN;
                }
                o33Var = o33VarN;
            }
        }
        return o33Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean J(int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instruction units count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.J(int, int, int, int):boolean");
    }

    public final int K(o33 o33Var) {
        if ((o33Var.j & 524) == 0 && o33Var.g()) {
            int i = o33Var.c;
            ArrayList arrayList = (ArrayList) this.e.c;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                u6 u6Var = (u6) arrayList.get(i2);
                int i3 = u6Var.a;
                if (i3 != 1) {
                    if (i3 == 2) {
                        int i4 = u6Var.b;
                        if (i4 <= i) {
                            int i5 = u6Var.d;
                            if (i4 + i5 <= i) {
                                i -= i5;
                            }
                        } else {
                            continue;
                        }
                    } else if (i3 == 8) {
                        int i6 = u6Var.b;
                        if (i6 == i) {
                            i = u6Var.d;
                        } else {
                            if (i6 < i) {
                                i--;
                            }
                            if (u6Var.d <= i) {
                                i++;
                            }
                        }
                    }
                } else if (u6Var.b <= i) {
                    i += u6Var.d;
                }
            }
            return i;
        }
        return -1;
    }

    public final long L(o33 o33Var) {
        return this.m.b ? o33Var.e : o33Var.c;
    }

    public final o33 M(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return N(view);
        }
        tk3.m("View ", view, " is not a direct child of ", this);
        return null;
    }

    public final Rect P(View view) {
        y23 y23Var = (y23) view.getLayoutParams();
        boolean z = y23Var.c;
        Rect rect = y23Var.b;
        if (z) {
            k33 k33Var = this.i0;
            if (!k33Var.g || (!y23Var.a.m() && !y23Var.a.h())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.q;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Rect rect2 = this.j;
                    rect2.set(0, 0, 0, 0);
                    ((w23) arrayList.get(i)).f(rect2, view, this, k33Var);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                y23Var.c = false;
                return rect;
            }
        }
        return rect;
    }

    public final boolean Q() {
        return !this.v || this.E || this.e.x();
    }

    public final boolean R() {
        return this.G > 0;
    }

    public final void S(int i) {
        if (this.n == null) {
            return;
        }
        setScrollState(2);
        this.n.D0(i);
        awakenScrollBars();
    }

    public final void T() {
        s20 s20Var = this.f;
        int iT = s20Var.t();
        for (int i = 0; i < iT; i++) {
            ((y23) s20Var.s(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = (ArrayList) this.c.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            y23 y23Var = (y23) ((o33) arrayList.get(i2)).a.getLayoutParams();
            if (y23Var != null) {
                y23Var.c = true;
            }
        }
    }

    public final void U(int i, int i2, boolean z) {
        int i3 = i + i2;
        s20 s20Var = this.f;
        int iT = s20Var.t();
        for (int i4 = 0; i4 < iT; i4++) {
            o33 o33VarN = N(s20Var.s(i4));
            if (o33VarN != null && !o33VarN.q()) {
                int i5 = o33VarN.c;
                k33 k33Var = this.i0;
                if (i5 >= i3) {
                    if (E0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i4 + " holder " + o33VarN + " now at position " + (o33VarN.c - i2));
                    }
                    o33VarN.n(-i2, z);
                    k33Var.f = true;
                } else if (i5 >= i) {
                    if (E0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i4 + " holder " + o33VarN + " now REMOVED");
                    }
                    o33VarN.a(8);
                    o33VarN.n(-i2, z);
                    o33VarN.c = i - 1;
                    k33Var.f = true;
                }
            }
        }
        f33 f33Var = this.c;
        ArrayList arrayList = (ArrayList) f33Var.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            o33 o33Var = (o33) arrayList.get(size);
            if (o33Var != null) {
                int i6 = o33Var.c;
                if (i6 >= i3) {
                    if (E0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove cached " + size + " holder " + o33Var + " now at position " + (o33Var.c - i2));
                    }
                    o33Var.n(-i2, z);
                } else if (i6 >= i) {
                    o33Var.a(8);
                    f33Var.h(size);
                }
            }
        }
        requestLayout();
    }

    public final void V() {
        this.G++;
    }

    public final void W(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.G - 1;
        this.G = i2;
        if (i2 < 1) {
            if (D0 && i2 < 0) {
                xw.p("layout or scroll counter cannot go below zero.Some calls are not matching".concat(B()));
                return;
            }
            this.G = 0;
            if (z) {
                int i3 = this.A;
                this.A = 0;
                if (i3 != 0 && (accessibilityManager = this.C) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    accessibilityEventObtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.v0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    o33 o33Var = (o33) arrayList.get(size);
                    if (o33Var.a.getParent() == this && !o33Var.q() && (i = o33Var.q) != -1) {
                        o33Var.a.setImportantForAccessibility(i);
                        o33Var.q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void X(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.P) {
            int i = actionIndex == 0 ? 1 : 0;
            this.P = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.T = x;
            this.R = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.U = y;
            this.S = y;
        }
    }

    public final void Y() {
        if (this.o0 || !this.t) {
            return;
        }
        WeakHashMap weakHashMap = s94.a;
        postOnAnimation(this.w0);
        this.o0 = true;
    }

    public final void Z() {
        boolean z;
        boolean z2 = this.E;
        v6 v6Var = this.e;
        boolean z3 = false;
        if (z2) {
            v6Var.E((ArrayList) v6Var.c);
            v6Var.E((ArrayList) v6Var.d);
            v6Var.a = 0;
            if (this.F) {
                this.n.k0();
            }
        }
        if (this.N != null && this.n.P0()) {
            v6Var.D();
        } else {
            v6Var.e();
        }
        boolean z4 = this.l0 || this.m0;
        boolean z5 = this.v && this.N != null && ((z = this.E) || z4 || this.n.f) && (!z || this.m.b);
        k33 k33Var = this.i0;
        k33Var.j = z5;
        if (z5 && z4 && !this.E && this.N != null && this.n.P0()) {
            z3 = true;
        }
        k33Var.k = z3;
    }

    public final void a0(boolean z) {
        this.F = z | this.F;
        this.E = true;
        s20 s20Var = this.f;
        int iT = s20Var.t();
        for (int i = 0; i < iT; i++) {
            o33 o33VarN = N(s20Var.s(i));
            if (o33VarN != null && !o33VarN.q()) {
                o33VarN.a(6);
            }
        }
        T();
        f33 f33Var = this.c;
        ArrayList arrayList = (ArrayList) f33Var.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            o33 o33Var = (o33) arrayList.get(i2);
            if (o33Var != null) {
                o33Var.a(6);
                o33Var.a(UserMetadata.MAX_ATTRIBUTE_SIZE);
            }
        }
        p23 p23Var = ((RecyclerView) f33Var.h).m;
        if (p23Var == null || !p23Var.b) {
            f33Var.g();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        a aVar = this.n;
        if (aVar != null) {
            aVar.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final void b0(o33 o33Var, se2 se2Var) {
        o33Var.j &= -8193;
        boolean z = this.i0.h;
        ps3 ps3Var = this.g;
        if (z && o33Var.m() && !o33Var.j() && !o33Var.q()) {
            ((p02) ps3Var.c).h(o33Var, L(o33Var));
        }
        ul3 ul3Var = (ul3) ps3Var.b;
        ma4 ma4VarA = (ma4) ul3Var.get(o33Var);
        if (ma4VarA == null) {
            ma4VarA = ma4.a();
            ul3Var.put(o33Var, ma4VarA);
        }
        ma4VarA.b = se2Var;
        ma4VarA.a |= 4;
    }

    public final void c0() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.J.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.K;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.L;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        EdgeEffect edgeEffect4 = this.M;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.M.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof y23) && this.n.q((y23) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        a aVar = this.n;
        if (aVar != null && aVar.o()) {
            return this.n.u(this.i0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        a aVar = this.n;
        if (aVar != null && aVar.o()) {
            return this.n.v(this.i0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        a aVar = this.n;
        if (aVar != null && aVar.o()) {
            return this.n.w(this.i0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        a aVar = this.n;
        if (aVar != null && aVar.p()) {
            return this.n.x(this.i0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        a aVar = this.n;
        if (aVar != null && aVar.p()) {
            return this.n.y(this.i0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        a aVar = this.n;
        if (aVar != null && aVar.p()) {
            return this.n.z(this.i0);
        }
        return 0;
    }

    public final int d0(int i, float f) {
        float height = f / getHeight();
        float width = i / getWidth();
        EdgeEffect edgeEffect = this.J;
        float f2 = 0.0f;
        if (edgeEffect == null || y25.n(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.L;
            if (edgeEffect2 != null && y25.n(edgeEffect2) != 0.0f) {
                boolean zCanScrollHorizontally = canScrollHorizontally(1);
                EdgeEffect edgeEffect3 = this.L;
                if (zCanScrollHorizontally) {
                    edgeEffect3.onRelease();
                } else {
                    float fX = y25.x(edgeEffect3, width, height);
                    if (y25.n(this.L) == 0.0f) {
                        this.L.onRelease();
                    }
                    f2 = fX;
                }
                invalidate();
            }
        } else {
            boolean zCanScrollHorizontally2 = canScrollHorizontally(-1);
            EdgeEffect edgeEffect4 = this.J;
            if (zCanScrollHorizontally2) {
                edgeEffect4.onRelease();
            } else {
                float f3 = -y25.x(edgeEffect4, -width, 1.0f - height);
                if (y25.n(this.J) == 0.0f) {
                    this.J.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getWidth());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        a layoutManager = getLayoutManager();
        int iA = 0;
        if (layoutManager != null) {
            if (layoutManager.p()) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 92 || keyCode == 93) {
                    int measuredHeight = getMeasuredHeight();
                    if (keyCode == 93) {
                        l0(0, measuredHeight, false);
                        return true;
                    }
                    l0(0, -measuredHeight, false);
                    return true;
                }
                if (keyCode == 122 || keyCode == 123) {
                    boolean zW = layoutManager.W();
                    if (keyCode == 122) {
                        if (zW) {
                            iA = getAdapter().a();
                        }
                    } else if (!zW) {
                        iA = getAdapter().a();
                    }
                    m0(iA);
                    return true;
                }
            } else if (layoutManager.o()) {
                int keyCode2 = keyEvent.getKeyCode();
                if (keyCode2 == 92 || keyCode2 == 93) {
                    int measuredWidth = getMeasuredWidth();
                    if (keyCode2 == 93) {
                        l0(measuredWidth, 0, false);
                        return true;
                    }
                    l0(-measuredWidth, 0, false);
                    return true;
                }
                if (keyCode2 == 122 || keyCode2 == 123) {
                    boolean zW2 = layoutManager.W();
                    if (keyCode2 == 122) {
                        if (zW2) {
                            iA = getAdapter().a();
                        }
                    } else if (!zW2) {
                        iA = getAdapter().a();
                    }
                    m0(iA);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().d(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((w23) arrayList.get(i)).h(canvas, this);
        }
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.J;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.K;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.L;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.L;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.M;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.h) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.M;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.N == null || arrayList.size() <= 0 || !this.N.f()) ? z : true) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final int e0(int i, float f) {
        float width = f / getWidth();
        float height = i / getHeight();
        EdgeEffect edgeEffect = this.K;
        float f2 = 0.0f;
        if (edgeEffect == null || y25.n(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.M;
            if (edgeEffect2 != null && y25.n(edgeEffect2) != 0.0f) {
                boolean zCanScrollVertically = canScrollVertically(1);
                EdgeEffect edgeEffect3 = this.M;
                if (zCanScrollVertically) {
                    edgeEffect3.onRelease();
                } else {
                    float fX = y25.x(edgeEffect3, height, 1.0f - width);
                    if (y25.n(this.M) == 0.0f) {
                        this.M.onRelease();
                    }
                    f2 = fX;
                }
                invalidate();
            }
        } else {
            boolean zCanScrollVertically2 = canScrollVertically(-1);
            EdgeEffect edgeEffect4 = this.K;
            if (zCanScrollVertically2) {
                edgeEffect4.onRelease();
            } else {
                float f3 = -y25.x(edgeEffect4, -height, width);
                if (y25.n(this.K) == 0.0f) {
                    this.K.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        }
        return Math.round(f2 * getHeight());
    }

    public final void f0(w23 w23Var) {
        a aVar = this.n;
        if (aVar != null) {
            aVar.m("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.q;
        arrayList.remove(w23Var);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        T();
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ce A[ADDED_TO_REGION] */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View focusSearch(android.view.View r17, int r18) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final void g(o33 o33Var) {
        View view = o33Var.a;
        boolean z = view.getParent() == this;
        this.c.m(M(view));
        boolean zL = o33Var.l();
        s20 s20Var = this.f;
        if (zL) {
            s20Var.c(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            s20Var.a(view, -1, true);
            return;
        }
        int iIndexOfChild = ((RecyclerView) ((io2) s20Var.c).b).indexOfChild(view);
        if (iIndexOfChild < 0) {
            zz0.p(view, "view is not a child, cannot hide ");
        } else {
            ((r20) s20Var.d).j(iIndexOfChild);
            s20Var.u(view);
        }
    }

    public final void g0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.j;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof y23) {
            y23 y23Var = (y23) layoutParams;
            if (!y23Var.c) {
                Rect rect2 = y23Var.b;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.n.A0(this, view, this.j, !this.v, view2 == null);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        a aVar = this.n;
        if (aVar != null) {
            return aVar.C();
        }
        xw.p("RecyclerView has no LayoutManager".concat(B()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        a aVar = this.n;
        if (aVar != null) {
            return aVar.D(getContext(), attributeSet);
        }
        xw.p("RecyclerView has no LayoutManager".concat(B()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public p23 getAdapter() {
        return this.m;
    }

    @Override // android.view.View
    public int getBaseline() {
        a aVar = this.n;
        if (aVar == null) {
            return super.getBaseline();
        }
        aVar.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.h;
    }

    public q33 getCompatAccessibilityDelegate() {
        return this.p0;
    }

    public u23 getEdgeEffectFactory() {
        return this.I;
    }

    public v23 getItemAnimator() {
        return this.N;
    }

    public int getItemDecorationCount() {
        return this.q.size();
    }

    public a getLayoutManager() {
        return this.n;
    }

    public int getMaxFlingVelocity() {
        return this.b0;
    }

    public int getMinFlingVelocity() {
        return this.a0;
    }

    public long getNanoTime() {
        if (I0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public a33 getOnFlingListener() {
        return this.W;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.e0;
    }

    public e33 getRecycledViewPool() {
        return this.c.c();
    }

    public int getScrollState() {
        return this.O;
    }

    public final void h(w23 w23Var) {
        a aVar = this.n;
        if (aVar != null) {
            aVar.m("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.q;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(w23Var);
        T();
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h0(int r19, int r20, android.view.MotionEvent r21, int r22) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.h0(int, int, android.view.MotionEvent, int):boolean");
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(c33 c33Var) {
        if (this.k0 == null) {
            this.k0 = new ArrayList();
        }
        this.k0.add(c33Var);
    }

    public final void i0(int i, int i2, int[] iArr) {
        o33 o33Var;
        n0();
        V();
        Trace.beginSection("RV Scroll");
        k33 k33Var = this.i0;
        C(k33Var);
        f33 f33Var = this.c;
        int iC0 = i != 0 ? this.n.C0(i, f33Var, k33Var) : 0;
        int iE0 = i2 != 0 ? this.n.E0(i2, f33Var, k33Var) : 0;
        Trace.endSection();
        s20 s20Var = this.f;
        int iQ = s20Var.q();
        for (int i3 = 0; i3 < iQ; i3++) {
            View viewP = s20Var.p(i3);
            o33 o33VarM = M(viewP);
            if (o33VarM != null && (o33Var = o33VarM.i) != null) {
                View view = o33Var.a;
                int left = viewP.getLeft();
                int top = viewP.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        W(true);
        p0(false);
        if (iArr != null) {
            iArr[0] = iC0;
            iArr[1] = iE0;
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.t;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.y;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void j(String str) {
        if (!R()) {
            if (this.H > 0) {
                Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(B()));
            }
        } else if (str == null) {
            xw.p("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(B()));
        } else {
            xw.p(str);
        }
    }

    public final void j0(int i) {
        if (this.y) {
            return;
        }
        r0();
        a aVar = this.n;
        if (aVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            aVar.D0(i);
            awakenScrollBars();
        }
    }

    public final boolean k0(EdgeEffect edgeEffect, int i, int i2) {
        if (i > 0) {
            return true;
        }
        float fN = y25.n(edgeEffect) * i2;
        float fAbs = Math.abs(-i) * 0.35f;
        float f = this.a * 0.015f;
        double dLog = Math.log(fAbs / f);
        double d = G0;
        return ((float) (Math.exp((d / (d - 1.0d)) * dLog) * ((double) f))) < fN;
    }

    public final void l() {
        s20 s20Var = this.f;
        int iT = s20Var.t();
        for (int i = 0; i < iT; i++) {
            o33 o33VarN = N(s20Var.s(i));
            if (!o33VarN.q()) {
                o33VarN.d = -1;
                o33VarN.g = -1;
            }
        }
        f33 f33Var = this.c;
        ArrayList arrayList = (ArrayList) f33Var.d;
        ArrayList arrayList2 = (ArrayList) f33Var.f;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            o33 o33Var = (o33) arrayList2.get(i2);
            o33Var.d = -1;
            o33Var.g = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            o33 o33Var2 = (o33) arrayList.get(i3);
            o33Var2.d = -1;
            o33Var2.g = -1;
        }
        ArrayList arrayList3 = (ArrayList) f33Var.e;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                o33 o33Var3 = (o33) ((ArrayList) f33Var.e).get(i4);
                o33Var3.d = -1;
                o33Var3.g = -1;
            }
        }
    }

    public final void l0(int i, int i2, boolean z) {
        a aVar = this.n;
        if (aVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.y) {
            return;
        }
        if (!aVar.o()) {
            i = 0;
        }
        if (!this.n.p()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (z) {
            int i3 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i3 |= 2;
            }
            getScrollingChildHelper().g(i3, 1);
        }
        this.f0.c(i, i2, Integer.MIN_VALUE, null);
    }

    public final void m(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.J.onRelease();
            zIsFinished = this.J.isFinished();
        }
        EdgeEffect edgeEffect2 = this.L;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.L.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.K.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.M;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.M.onRelease();
            zIsFinished |= this.M.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    public final void m0(int i) {
        if (this.y) {
            return;
        }
        a aVar = this.n;
        if (aVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            aVar.N0(this, i);
        }
    }

    public final void n0() {
        int i = this.w + 1;
        this.w = i;
        if (i != 1 || this.y) {
            return;
        }
        this.x = false;
    }

    public final void o() {
        if (!this.v || this.E) {
            Trace.beginSection("RV FullInvalidate");
            r();
            Trace.endSection();
            return;
        }
        v6 v6Var = this.e;
        if (v6Var.x()) {
            int i = v6Var.a;
            if ((i & 4) == 0 || (i & 11) != 0) {
                if (v6Var.x()) {
                    Trace.beginSection("RV FullInvalidate");
                    r();
                    Trace.endSection();
                    return;
                }
                return;
            }
            Trace.beginSection("RV PartialInvalidate");
            n0();
            V();
            v6Var.D();
            if (!this.x) {
                s20 s20Var = this.f;
                int iQ = s20Var.q();
                int i2 = 0;
                while (true) {
                    if (i2 < iQ) {
                        o33 o33VarN = N(s20Var.p(i2));
                        if (o33VarN != null && !o33VarN.q() && o33VarN.m()) {
                            r();
                            break;
                        }
                        i2++;
                    } else {
                        v6Var.d();
                        break;
                    }
                }
            }
            p0(true);
            W(true);
            Trace.endSection();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0(int i) {
        boolean zO = this.n.o();
        int i2 = zO;
        if (this.n.p()) {
            i2 = (zO ? 1 : 0) | 2;
        }
        getScrollingChildHelper().g(i2, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.G = r0
            r1 = 1
            r5.t = r1
            boolean r2 = r5.v
            if (r2 == 0) goto L15
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L15
            r2 = r1
            goto L16
        L15:
            r2 = r0
        L16:
            r5.v = r2
            f33 r2 = r5.c
            r2.e()
            androidx.recyclerview.widget.a r2 = r5.n
            if (r2 == 0) goto L26
            r2.g = r1
            r2.c0(r5)
        L26:
            r5.o0 = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.I0
            if (r0 == 0) goto L7e
            java.lang.ThreadLocal r0 = defpackage.w91.e
            java.lang.Object r1 = r0.get()
            w91 r1 = (defpackage.w91) r1
            r5.g0 = r1
            if (r1 != 0) goto L66
            w91 r1 = new w91
            r1.<init>()
            r5.g0 = r1
            java.util.WeakHashMap r1 = defpackage.s94.a
            android.view.Display r1 = r5.getDisplay()
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L58
            if (r1 == 0) goto L58
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L58
            goto L5a
        L58:
            r1 = 1114636288(0x42700000, float:60.0)
        L5a:
            w91 r2 = r5.g0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.c = r3
            r0.set(r2)
        L66:
            w91 r0 = r5.g0
            java.util.ArrayList r0 = r0.a
            boolean r1 = androidx.recyclerview.widget.RecyclerView.D0
            if (r1 == 0) goto L7b
            boolean r1 = r0.contains(r5)
            if (r1 != 0) goto L75
            goto L7b
        L75:
            java.lang.String r5 = "RecyclerView already present in worker list!"
            defpackage.xw.p(r5)
            return
        L7b:
            r0.add(r5)
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        w91 w91Var;
        super.onDetachedFromWindow();
        v23 v23Var = this.N;
        if (v23Var != null) {
            v23Var.e();
        }
        r0();
        int i = 0;
        this.t = false;
        a aVar = this.n;
        if (aVar != null) {
            aVar.g = false;
            aVar.d0(this);
        }
        this.v0.clear();
        removeCallbacks(this.w0);
        this.g.getClass();
        while (ma4.d.a() != null) {
        }
        f33 f33Var = this.c;
        ArrayList arrayList = (ArrayList) f33Var.f;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            d55.h(((o33) arrayList.get(i2)).a);
        }
        f33Var.f(((RecyclerView) f33Var.h).m, false);
        while (i < getChildCount()) {
            int i3 = i + 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            ArrayList arrayList2 = d55.t(childAt).a;
            for (int iM = ei4.m(arrayList2); -1 < iM; iM--) {
                ((t94) arrayList2.get(iM)).a.c();
            }
            i = i3;
        }
        if (!I0 || (w91Var = this.g0) == null) {
            return;
        }
        boolean zRemove = w91Var.a.remove(this);
        if (!D0 || zRemove) {
            this.g0 = null;
        } else {
            xw.p("RecyclerView removal failed!");
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((w23) arrayList.get(i)).g(canvas, this);
        }
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue;
        int i;
        boolean z;
        if (this.n != null && !this.y && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                float f = this.n.p() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.n.o() ? motionEvent.getAxisValue(10) : 0.0f;
                i = 0;
                z = false;
                f = f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                axisValue = motionEvent.getAxisValue(26);
                if (this.n.p()) {
                    float f2 = -axisValue;
                    axisValue = 0.0f;
                    f = f2;
                } else if (!this.n.o()) {
                    axisValue = 0.0f;
                }
                i = 26;
                z = this.A0;
            } else {
                axisValue = 0.0f;
                i = 0;
                z = false;
            }
            int i2 = (int) (f * this.d0);
            int i3 = (int) (axisValue * this.c0);
            if (z) {
                OverScroller overScroller = this.f0.c;
                l0((overScroller.getFinalX() - overScroller.getCurrX()) + i3, (overScroller.getFinalY() - overScroller.getCurrY()) + i2, true);
            } else {
                a aVar = this.n;
                if (aVar == null) {
                    Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                } else if (!this.y) {
                    int[] iArr = this.u0;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    boolean zO = aVar.o();
                    boolean zP = this.n.p();
                    int i4 = zP ? (zO ? 1 : 0) | 2 : zO ? 1 : 0;
                    float y = motionEvent.getY();
                    float x = motionEvent.getX();
                    int iD0 = i3 - d0(i3, y);
                    int iE0 = i2 - e0(i2, x);
                    getScrollingChildHelper().g(i4, 1);
                    if (u(zO ? iD0 : 0, zP ? iE0 : 0, 1, this.u0, this.s0)) {
                        iD0 -= iArr[0];
                        iE0 -= iArr[1];
                    }
                    h0(zO ? iD0 : 0, zP ? iE0 : 0, motionEvent, 1);
                    w91 w91Var = this.g0;
                    if (w91Var != null && (iD0 != 0 || iE0 != 0)) {
                        w91Var.a(this, iD0, iE0);
                    }
                    q0(1);
                }
            }
            if (i != 0 && !z) {
                this.C0.a(motionEvent, i);
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (!this.y) {
            this.s = null;
            if (F(motionEvent)) {
                VelocityTracker velocityTracker = this.Q;
                if (velocityTracker != null) {
                    velocityTracker.clear();
                }
                q0(0);
                c0();
                setScrollState(0);
                return true;
            }
            a aVar = this.n;
            if (aVar != null) {
                boolean zO = aVar.o();
                boolean zP = this.n.p();
                if (this.Q == null) {
                    this.Q = VelocityTracker.obtain();
                }
                this.Q.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.z) {
                        this.z = false;
                    }
                    this.P = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.T = x;
                    this.R = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.U = y;
                    this.S = y;
                    EdgeEffect edgeEffect = this.J;
                    if (edgeEffect == null || y25.n(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                        z = false;
                    } else {
                        y25.x(this.J, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                        z = true;
                    }
                    EdgeEffect edgeEffect2 = this.L;
                    if (edgeEffect2 != null && y25.n(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
                        y25.x(this.L, 0.0f, motionEvent.getY() / getHeight());
                        z = true;
                    }
                    EdgeEffect edgeEffect3 = this.K;
                    if (edgeEffect3 != null && y25.n(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
                        y25.x(this.K, 0.0f, motionEvent.getX() / getWidth());
                        z = true;
                    }
                    EdgeEffect edgeEffect4 = this.M;
                    if (edgeEffect4 != null && y25.n(edgeEffect4) != 0.0f && !canScrollVertically(1)) {
                        y25.x(this.M, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                        z = true;
                    }
                    if (z || this.O == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        q0(1);
                    }
                    int[] iArr = this.t0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    o0(0);
                } else if (actionMasked == 1) {
                    this.Q.clear();
                    q0(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.P);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.P + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.O != 1) {
                        int i = x2 - this.R;
                        int i2 = y2 - this.S;
                        if (!zO || Math.abs(i) <= this.V) {
                            z2 = false;
                        } else {
                            this.T = x2;
                            z2 = true;
                        }
                        if (zP && Math.abs(i2) > this.V) {
                            this.U = y2;
                            z2 = true;
                        }
                        if (z2) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    VelocityTracker velocityTracker2 = this.Q;
                    if (velocityTracker2 != null) {
                        velocityTracker2.clear();
                    }
                    q0(0);
                    c0();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.P = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.T = x3;
                    this.R = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.U = y3;
                    this.S = y3;
                } else if (actionMasked == 6) {
                    X(motionEvent);
                }
                if (this.O == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("RV OnLayout");
        r();
        Trace.endSection();
        this.v = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar = this.n;
        if (aVar == null) {
            p(i, i2);
            return;
        }
        boolean zV = aVar.V();
        boolean z = false;
        k33 k33Var = this.i0;
        if (zV) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.n.b.p(i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.x0 = z;
            if (z || this.m == null) {
                return;
            }
            if (k33Var.d == 1) {
                s();
            }
            this.n.G0(i, i2);
            k33Var.i = true;
            t();
            this.n.I0(i, i2);
            if (this.n.L0()) {
                this.n.G0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                k33Var.i = true;
                t();
                this.n.I0(i, i2);
            }
            this.y0 = getMeasuredWidth();
            this.z0 = getMeasuredHeight();
            return;
        }
        if (this.u) {
            this.n.b.p(i, i2);
            return;
        }
        if (this.B) {
            n0();
            V();
            Z();
            W(true);
            if (k33Var.k) {
                k33Var.g = true;
            } else {
                this.e.e();
                k33Var.g = false;
            }
            this.B = false;
            p0(false);
        } else if (k33Var.k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        p23 p23Var = this.m;
        if (p23Var != null) {
            k33Var.e = p23Var.a();
        } else {
            k33Var.e = 0;
        }
        n0();
        this.n.b.p(i, i2);
        p0(false);
        k33Var.g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (R()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h33)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h33 h33Var = (h33) parcelable;
        this.d = h33Var;
        super.onRestoreInstanceState(h33Var.a);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        h33 h33Var = new h33(super.onSaveInstanceState());
        h33 h33Var2 = this.d;
        if (h33Var2 != null) {
            h33Var.c = h33Var2.c;
            return h33Var;
        }
        a aVar = this.n;
        if (aVar != null) {
            h33Var.c = aVar.s0();
            return h33Var;
        }
        h33Var.c = null;
        return h33Var;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.M = null;
        this.K = null;
        this.L = null;
        this.J = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x010f A[PHI: r1
      0x010f: PHI (r1v46 int) = (r1v30 int), (r1v50 int) binds: [B:56:0x00fa, B:61:0x010b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instruction units count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = s94.a;
        setMeasuredDimension(a.r(i, paddingRight, getMinimumWidth()), a.r(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void p0(boolean z) {
        if (this.w < 1) {
            if (D0) {
                xw.p("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.".concat(B()));
                return;
            }
            this.w = 1;
        }
        if (!z && !this.y) {
            this.x = false;
        }
        if (this.w == 1) {
            if (z && this.x && !this.y && this.n != null && this.m != null) {
                r();
            }
            if (!this.y) {
                this.x = false;
            }
        }
        this.w--;
    }

    public final void q(View view) {
        N(view);
        ArrayList arrayList = this.D;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((z23) this.D.get(size)).b(view);
            }
        }
    }

    public final void q0(int i) {
        getScrollingChildHelper().h(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r() {
        /*
            Method dump skipped, instruction units count: 1035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.r():void");
    }

    public final void r0() {
        yw1 yw1Var;
        setScrollState(0);
        n33 n33Var = this.f0;
        n33Var.g.removeCallbacks(n33Var);
        n33Var.c.abortAnimation();
        a aVar = this.n;
        if (aVar == null || (yw1Var = aVar.e) == null) {
            return;
        }
        yw1Var.i();
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        o33 o33VarN = N(view);
        if (o33VarN != null) {
            if (o33VarN.l()) {
                o33VarN.j &= -257;
            } else if (!o33VarN.q()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(o33VarN);
                xw.n(sb, B());
                return;
            }
        } else if (D0) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            xw.n(sb2, B());
            return;
        }
        view.clearAnimation();
        q(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        yw1 yw1Var = this.n.e;
        if ((yw1Var == null || !yw1Var.e) && !R() && view2 != null) {
            g0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.n.A0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((b33) arrayList.get(i)).e(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.w != 0 || this.y) {
            this.x = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s() {
        ma4 ma4Var;
        View viewE;
        k33 k33Var = this.i0;
        k33Var.a(1);
        C(k33Var);
        k33Var.i = false;
        n0();
        ps3 ps3Var = this.g;
        ul3 ul3Var = (ul3) ps3Var.b;
        ul3 ul3Var2 = (ul3) ps3Var.b;
        ul3Var.clear();
        p02 p02Var = (p02) ps3Var.c;
        p02Var.a();
        V();
        Z();
        o33 o33VarM = null;
        View focusedChild = (this.e0 && hasFocus() && this.m != null) ? getFocusedChild() : null;
        if (focusedChild != null && (viewE = E(focusedChild)) != null) {
            o33VarM = M(viewE);
        }
        if (o33VarM == null) {
            k33Var.m = -1L;
            k33Var.l = -1;
            k33Var.n = -1;
        } else {
            k33Var.m = this.m.b ? o33VarM.e : -1L;
            k33Var.l = this.E ? -1 : o33VarM.j() ? o33VarM.d : o33VarM.b();
            View focusedChild2 = o33VarM.a;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            k33Var.n = id;
        }
        k33Var.h = k33Var.j && this.m0;
        this.m0 = false;
        this.l0 = false;
        k33Var.g = k33Var.k;
        k33Var.e = this.m.a();
        G(this.q0);
        boolean z = k33Var.j;
        s20 s20Var = this.f;
        if (z) {
            int iQ = s20Var.q();
            for (int i = 0; i < iQ; i++) {
                o33 o33VarN = N(s20Var.p(i));
                if (!o33VarN.q() && (!o33VarN.h() || this.m.b)) {
                    v23 v23Var = this.N;
                    v23.b(o33VarN);
                    o33VarN.e();
                    v23Var.getClass();
                    se2 se2Var = new se2();
                    se2Var.a(o33VarN);
                    ma4 ma4VarA = (ma4) ul3Var2.get(o33VarN);
                    if (ma4VarA == null) {
                        ma4VarA = ma4.a();
                        ul3Var2.put(o33VarN, ma4VarA);
                    }
                    ma4VarA.b = se2Var;
                    ma4VarA.a |= 4;
                    if (k33Var.h && o33VarN.m() && !o33VarN.j() && !o33VarN.q() && !o33VarN.h()) {
                        p02Var.h(o33VarN, L(o33VarN));
                    }
                }
            }
        }
        if (k33Var.k) {
            int iT = s20Var.t();
            for (int i2 = 0; i2 < iT; i2++) {
                o33 o33VarN2 = N(s20Var.s(i2));
                if (D0 && o33VarN2.c == -1 && !o33VarN2.j()) {
                    xw.p("view holder cannot have position -1 unless it is removed".concat(B()));
                    return;
                }
                if (!o33VarN2.q() && o33VarN2.d == -1) {
                    o33VarN2.d = o33VarN2.c;
                }
            }
            boolean z2 = k33Var.f;
            k33Var.f = false;
            this.n.p0(this.c, k33Var);
            k33Var.f = z2;
            for (int i3 = 0; i3 < s20Var.q(); i3++) {
                o33 o33VarN3 = N(s20Var.p(i3));
                if (!o33VarN3.q() && ((ma4Var = (ma4) ul3Var2.get(o33VarN3)) == null || (ma4Var.a & 4) == 0)) {
                    v23.b(o33VarN3);
                    boolean z3 = (o33VarN3.j & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0;
                    v23 v23Var2 = this.N;
                    o33VarN3.e();
                    v23Var2.getClass();
                    se2 se2Var2 = new se2();
                    se2Var2.a(o33VarN3);
                    if (z3) {
                        b0(o33VarN3, se2Var2);
                    } else {
                        ma4 ma4VarA2 = (ma4) ul3Var2.get(o33VarN3);
                        if (ma4VarA2 == null) {
                            ma4VarA2 = ma4.a();
                            ul3Var2.put(o33VarN3, ma4VarA2);
                        }
                        ma4VarA2.a |= 2;
                        ma4VarA2.b = se2Var2;
                    }
                }
            }
            l();
        } else {
            l();
        }
        W(true);
        p0(false);
        k33Var.d = 2;
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        a aVar = this.n;
        if (aVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.y) {
            return;
        }
        boolean zO = aVar.o();
        boolean zP = this.n.p();
        if (zO || zP) {
            if (!zO) {
                i = 0;
            }
            if (!zP) {
                i2 = 0;
            }
            h0(i, i2, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!R()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.A |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(q33 q33Var) {
        this.p0 = q33Var;
        s94.n(this, q33Var);
    }

    public void setAdapter(p23 p23Var) {
        setLayoutFrozen(false);
        p23 p23Var2 = this.m;
        u71 u71Var = this.b;
        if (p23Var2 != null) {
            p23Var2.a.unregisterObserver(u71Var);
            this.m.l(this);
        }
        v23 v23Var = this.N;
        if (v23Var != null) {
            v23Var.e();
        }
        a aVar = this.n;
        f33 f33Var = this.c;
        if (aVar != null) {
            aVar.x0(f33Var);
            this.n.y0(f33Var);
        }
        ((ArrayList) f33Var.d).clear();
        f33Var.g();
        v6 v6Var = this.e;
        v6Var.E((ArrayList) v6Var.c);
        v6Var.E((ArrayList) v6Var.d);
        v6Var.a = 0;
        p23 p23Var3 = this.m;
        this.m = p23Var;
        if (p23Var != null) {
            p23Var.p(u71Var);
            p23Var.i(this);
        }
        a aVar2 = this.n;
        if (aVar2 != null) {
            aVar2.b0();
        }
        p23 p23Var4 = this.m;
        ((ArrayList) f33Var.d).clear();
        f33Var.g();
        f33Var.f(p23Var3, true);
        e33 e33VarC = f33Var.c();
        if (p23Var3 != null) {
            e33VarC.b--;
        }
        if (e33VarC.b == 0) {
            e33VarC.a();
        }
        if (p23Var4 != null) {
            e33VarC.b++;
        }
        f33Var.e();
        this.i0.f = true;
        a0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(t23 t23Var) {
        if (t23Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.h) {
            this.M = null;
            this.K = null;
            this.L = null;
            this.J = null;
        }
        this.h = z;
        super.setClipToPadding(z);
        if (this.v) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(u23 u23Var) {
        u23Var.getClass();
        this.I = u23Var;
        this.M = null;
        this.K = null;
        this.L = null;
        this.J = null;
    }

    public void setHasFixedSize(boolean z) {
        this.u = z;
    }

    public void setItemAnimator(v23 v23Var) {
        v23 v23Var2 = this.N;
        if (v23Var2 != null) {
            v23Var2.e();
            this.N.a = null;
        }
        this.N = v23Var;
        if (v23Var != null) {
            v23Var.a = this.n0;
        }
    }

    public void setItemViewCacheSize(int i) {
        f33 f33Var = this.c;
        f33Var.b = i;
        f33Var.n();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(a aVar) {
        RecyclerView recyclerView;
        if (aVar == this.n) {
            return;
        }
        r0();
        a aVar2 = this.n;
        f33 f33Var = this.c;
        if (aVar2 != null) {
            v23 v23Var = this.N;
            if (v23Var != null) {
                v23Var.e();
            }
            this.n.x0(f33Var);
            this.n.y0(f33Var);
            ((ArrayList) f33Var.d).clear();
            f33Var.g();
            if (this.t) {
                a aVar3 = this.n;
                aVar3.g = false;
                aVar3.d0(this);
            }
            this.n.J0(null);
            this.n = null;
        } else {
            ((ArrayList) f33Var.d).clear();
            f33Var.g();
        }
        s20 s20Var = this.f;
        ((r20) s20Var.d).i();
        ArrayList arrayList = (ArrayList) s20Var.e;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = (RecyclerView) ((io2) s20Var.c).b;
            if (size < 0) {
                break;
            }
            o33 o33VarN = N((View) arrayList.get(size));
            if (o33VarN != null) {
                int i = o33VarN.p;
                if (recyclerView.R()) {
                    o33VarN.q = i;
                    recyclerView.v0.add(o33VarN);
                } else {
                    o33VarN.a.setImportantForAccessibility(i);
                }
                o33VarN.p = 0;
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            recyclerView.q(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.n = aVar;
        if (aVar != null) {
            if (aVar.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(aVar);
                tk3.n(sb, " is already attached to a RecyclerView:", aVar.b.B());
                return;
            } else {
                aVar.J0(this);
                if (this.t) {
                    a aVar4 = this.n;
                    aVar4.g = true;
                    aVar4.c0(this);
                }
            }
        }
        f33Var.n();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            xw.l("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        pe2 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = s94.a;
            j94.m(viewGroup);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(a33 a33Var) {
        this.W = a33Var;
    }

    @Deprecated
    public void setOnScrollListener(c33 c33Var) {
        this.j0 = c33Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.e0 = z;
    }

    public void setRecycledViewPool(e33 e33Var) {
        f33 f33Var = this.c;
        RecyclerView recyclerView = (RecyclerView) f33Var.h;
        f33Var.f(recyclerView.m, false);
        if (((e33) f33Var.g) != null) {
            r1.b--;
        }
        f33Var.g = e33Var;
        if (e33Var != null && recyclerView.getAdapter() != null) {
            ((e33) f33Var.g).b++;
        }
        f33Var.e();
    }

    @Deprecated
    public void setRecyclerListener(g33 g33Var) {
        this.o = g33Var;
    }

    public void setScrollState(int i) {
        yw1 yw1Var;
        if (i == this.O) {
            return;
        }
        if (E0) {
            StringBuilder sbR = pk4.r(i, "setting scroll state to ", " from ");
            sbR.append(this.O);
            Log.d("RecyclerView", sbR.toString(), new Exception());
        }
        this.O = i;
        if (i != 2) {
            n33 n33Var = this.f0;
            n33Var.g.removeCallbacks(n33Var);
            n33Var.c.abortAnimation();
            a aVar = this.n;
            if (aVar != null && (yw1Var = aVar.e) != null) {
                yw1Var.i();
            }
        }
        a aVar2 = this.n;
        if (aVar2 != null) {
            aVar2.t0(i);
        }
        c33 c33Var = this.j0;
        if (c33Var != null) {
            c33Var.a(i);
        }
        ArrayList arrayList = this.k0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((c33) this.k0.get(size)).a(i);
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.V = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.V = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(m33 m33Var) {
        this.c.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.y) {
            j("Do not suppressLayout in layout or scroll");
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.y = true;
                this.z = true;
                r0();
                return;
            }
            this.y = false;
            if (this.x && this.n != null && this.m != null) {
                requestLayout();
            }
            this.x = false;
        }
    }

    public final void t() {
        n0();
        V();
        k33 k33Var = this.i0;
        k33Var.a(6);
        this.e.e();
        k33Var.e = this.m.a();
        k33Var.c = 0;
        if (this.d != null) {
            p23 p23Var = this.m;
            int iQ = nm4.q(p23Var.c);
            if (iQ == 1 ? p23Var.a() > 0 : iQ != 2) {
                Parcelable parcelable = this.d.c;
                if (parcelable != null) {
                    this.n.r0(parcelable);
                }
                this.d = null;
            }
        }
        k33Var.g = false;
        this.n.p0(this.c, k33Var);
        k33Var.f = false;
        k33Var.j = k33Var.j && this.N != null;
        k33Var.d = 4;
        W(true);
        p0(false);
    }

    public final boolean u(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, i3, iArr, iArr2);
    }

    public final void v(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().d(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public final void w(int i, int i2) {
        this.H++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        c33 c33Var = this.j0;
        if (c33Var != null) {
            c33Var.b(this, i, i2);
        }
        ArrayList arrayList = this.k0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((c33) this.k0.get(size)).b(this, i, i2);
            }
        }
        this.H--;
    }

    public final void x() {
        if (this.M != null) {
            return;
        }
        ((l33) this.I).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.M = edgeEffect;
        if (this.h) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void y() {
        if (this.J != null) {
            return;
        }
        ((l33) this.I).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.J = edgeEffect;
        if (this.h) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void z() {
        if (this.L != null) {
            return;
        }
        ((l33) this.I).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.L = edgeEffect;
        if (this.h) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        a aVar = this.n;
        if (aVar != null) {
            return aVar.E(layoutParams);
        }
        xw.p("RecyclerView has no LayoutManager".concat(B()));
        return null;
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tombayley.volumepanel.R.attr.recyclerViewStyle);
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}

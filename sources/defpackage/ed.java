package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.os.StrictMode;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.translation.TranslationRequestValue;
import android.view.translation.ViewTranslationRequest;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ed extends ViewGroup implements z83, im0, jl2, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, n41 {
    public static Class G0;
    public static Method H0;
    public static Method I0;
    public static final ec2 J0 = new ec2();
    public static ra K0;
    public final ip A;
    public final bd A0;
    public final ec2 B;
    public final sy B0;
    public ec2 C;
    public boolean C0;
    public boolean D;
    public final uu1 D0;
    public final ia2 E;
    public View E0;
    public final oe F;
    public final uk5 F0;
    public final cq2 G;
    public final o14 H;
    public final ec I;
    public boolean J;
    public final pc K;
    public final oc L;
    public final vl2 M;
    public boolean N;
    public ag O;
    public dd0 P;
    public boolean Q;
    public final r52 R;
    public long S;
    public final int[] T;
    public final float[] U;
    public final float[] V;
    public long W;
    public long a;
    public boolean a0;
    public final boolean b;
    public long b0;
    public final fu1 c;
    public final cq2 c0;
    public ew1 d;
    public final ho0 d0;
    public fw1 e;
    public q81 e0;
    public o73 f;
    public final gj2 f0;
    public final ql g;
    public final jy3 g0;
    public final cq2 h;
    public final AtomicReference h0;
    public final View i;
    public final xm5 i0;
    public final boolean j;
    public final xm5 j0;
    public final xa0 k;
    public final cq2 k0;
    public ye0 l;
    public final cq2 l0;
    public final ie m;
    public final wl0 m0;
    public final uu1 n;
    public final al1 n0;
    public final a00 o;
    public final y92 o0;
    public final yf p;
    public final xm5 p0;
    public final hl1 q;
    public MotionEvent q0;
    public final du1 r;
    public long r0;
    public final sb2 s;
    public final ps3 s0;
    public final h23 t;
    public final ec2 t0;
    public final ed u;
    public float u0;
    public final rf3 v;
    public float v0;
    public final kd w;
    public final cd w0;
    public de x;
    public final rc x0;
    public final bc y;
    public boolean y0;
    public final oe z;
    public final kv z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed(Context context, ye0 ye0Var) {
        ec ecVar;
        super(context);
        ed edVar = this;
        edVar.a = 9205357640488583168L;
        int i = 1;
        edVar.b = true;
        edVar.c = new fu1();
        edVar.f = ke1.j;
        edVar.g = new ql();
        int i2 = 0;
        new rc(edVar, i2);
        wn0 wn0VarA = k85.a(context);
        ju0 ju0Var = ju0.p;
        edVar.h = new cq2(wn0VarA, ju0Var);
        int i3 = Build.VERSION.SDK_INT;
        boolean z = i3 >= 35;
        edVar.j = z;
        ew0 ew0Var = new ew0();
        edVar.k = new xa0(edVar, edVar);
        edVar.l = ye0Var;
        edVar.m = new ie();
        edVar.n = new uu1(0);
        edVar.o = new a00();
        ViewConfiguration.get(context);
        edVar.p = new yf();
        edVar.q = new hl1();
        du1 du1Var = new du1(3);
        u52 u52Var = du1Var.x;
        a93 a93Var = a93.b;
        if (!um1.d(u52Var, a93Var)) {
            du1Var.x = a93Var;
            du1Var.z();
        }
        du1Var.R(edVar.getDensity());
        du1Var.V(edVar.getViewConfiguration());
        du1Var.U(new dd(edVar).c((p41) ((xa0) edVar.getFocusOwner()).e).c(edVar.m17getDragAndDropManager().c));
        edVar.r = du1Var;
        sb2 sb2Var = vl1.a;
        edVar.s = new sb2();
        edVar.m18getLayoutNodes();
        edVar.t = new h23();
        edVar.u = edVar;
        edVar.v = new rf3(edVar.getRoot(), ew0Var, edVar.m18getLayoutNodes());
        kd kdVar = new kd(edVar);
        edVar.w = kdVar;
        edVar.x = new de(edVar, new vc(0, edVar, rd.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1, 0));
        bc bcVar = new bc();
        Object systemService = context.getSystemService("accessibility");
        systemService.getClass();
        edVar.y = bcVar;
        oe oeVar = new oe();
        oeVar.b = edVar;
        oeVar.c = new Object();
        me meVar = new me();
        oeVar.e = meVar;
        if (edVar.isAttachedToWindow()) {
            Context context2 = edVar.getContext();
            if (!oeVar.a) {
                context2.getApplicationContext().registerComponentCallbacks(meVar);
                oeVar.a = true;
            }
        }
        edVar.addOnAttachStateChangeListener(new ne(i2, oeVar));
        edVar.z = oeVar;
        edVar.A = new ip();
        edVar.B = new ec2();
        edVar.E = new ia2();
        du1 root = edVar.getRoot();
        oe oeVar2 = new oe();
        oeVar2.b = root;
        oeVar2.c = new ef1((rk1) root.F.d);
        oeVar2.d = new io2(4);
        oeVar2.e = new hf1();
        edVar.F = oeVar2;
        edVar.G = sg0.L(new Configuration(context.getResources().getConfiguration()));
        edVar.H = i() ? new o14(edVar, edVar.getAutofillTree()) : null;
        if (i()) {
            AutofillManager autofillManagerF = k3.f(context.getSystemService(k3.i()));
            if (autofillManagerF == null) {
                throw nm4.g("Autofill service could not be located.");
            }
            edVar = this;
            ecVar = new ec(new gj2(autofillManagerF), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        } else {
            ecVar = null;
        }
        edVar.I = ecVar;
        edVar.K = new pc(context);
        edVar.getClipboardManager();
        edVar.L = new oc();
        edVar.M = new vl2(new zc(edVar, i));
        edVar.R = new r52(edVar.getRoot());
        edVar.S = 9223372034707292159L;
        edVar.T = new int[]{0, 0};
        float[] fArrP = sg0.p();
        edVar.U = sg0.p();
        edVar.V = sg0.p();
        edVar.W = -1L;
        edVar.b0 = 9187343241974906880L;
        edVar.c0 = sg0.L(null);
        bd bdVar = new bd(edVar, i);
        jo2 jo2Var = mo3.a;
        edVar.d0 = new ho0(bdVar);
        View view = edVar.getView();
        new wa1(view);
        Choreographer.getInstance();
        gj2 gj2Var = new gj2();
        gj2Var.a = view;
        vl5.m(new ah("").b.length(), ry3.b);
        int i4 = ij1.e;
        new ArrayList();
        n52.v(su1.b, new q(13, gj2Var));
        new CursorAnchorInfo.Builder();
        new Matrix();
        edVar.f0 = gj2Var;
        jy3 jy3Var = new jy3();
        new AtomicReference(null);
        edVar.g0 = jy3Var;
        edVar.h0 = new AtomicReference(null);
        edVar.getTextInputService();
        edVar.i0 = new xm5(23);
        edVar.j0 = new xm5(11);
        edVar.k0 = new cq2(n52.o(context), ju0Var);
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int[] iArr = l41.a;
        ut1 ut1Var = ut1.a;
        ut1 ut1Var2 = layoutDirection != 0 ? layoutDirection != 1 ? null : ut1.b : ut1Var;
        edVar.l0 = sg0.L(ut1Var2 != null ? ut1Var2 : ut1Var);
        edVar.m0 = new wl0();
        edVar.n0 = new al1(edVar.isInTouchMode() ? 1 : 2);
        y92 y92Var = new y92();
        new wc2(new fq[16]);
        new wc2(new qg0[16]);
        new wc2(new du1[16]);
        new wc2(new qg0[16]);
        edVar.o0 = y92Var;
        edVar.p0 = new xm5(12);
        edVar.s0 = new ps3(12);
        edVar.t0 = new ec2();
        edVar.w0 = new cd(i2, edVar);
        edVar.x0 = new rc(edVar, i);
        edVar.z0 = new kv(context, new zc(edVar, i2));
        edVar.A0 = new bd(edVar, i2);
        edVar.B0 = i3 < 29 ? new ty(fArrP) : new uy();
        edVar.addOnAttachStateChangeListener(edVar.x);
        edVar.setWillNotDraw(false);
        edVar.setFocusable(true);
        if (i3 >= 26) {
            qd.a.a(edVar, 1, false);
        }
        edVar.setFocusableInTouchMode(true);
        edVar.setClipChildren(false);
        s94.n(edVar, kdVar);
        edVar.setOnDragListener(edVar.m17getDragAndDropManager());
        edVar.getRoot().d(edVar);
        if (i3 >= 29) {
            md.a.a(edVar);
        }
        if (z) {
            View view2 = new View(context);
            view2.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view2.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
            edVar.i = view2;
            edVar.addView(view2, -1);
        }
        edVar.D0 = i3 >= 31 ? new uu1(1) : null;
        edVar.F0 = new uk5(edVar);
    }

    @eo0
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m11getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @eo0
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final uc get_viewTreeOwners() {
        return (uc) this.c0.getValue();
    }

    public static boolean i() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static void j(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ed) {
                ((ed) childAt).v();
            } else if (childAt instanceof ViewGroup) {
                j((ViewGroup) childAt);
            }
        }
    }

    public static long k(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return size;
        }
        if (mode == 0) {
            return 2147483647L;
        }
        if (mode == 1073741824) {
            long j = size;
            return j | (j << 32);
        }
        ki4.i();
        return 0L;
    }

    public static View l(View view, int i) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (um1.d(declaredMethod.invoke(view, null), Integer.valueOf(i))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View viewL = l(viewGroup.getChildAt(i2), i);
                    if (viewL != null) {
                        return viewL;
                    }
                }
            }
        }
        return null;
    }

    public static void o(du1 du1Var) {
        du1Var.y();
        wc2 wc2VarU = du1Var.u();
        Object[] objArr = wc2VarU.a;
        int i = wc2VarU.c;
        for (int i2 = 0; i2 < i; i2++) {
            o((du1) objArr[i2]);
        }
    }

    public static boolean q(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || (Build.VERSION.SDK_INT >= 29 && !ja2.a.a(motionEvent, i));
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    private void setDensity(un0 un0Var) {
        this.h.setValue(un0Var);
    }

    private void setFontFamilyResolver(d51 d51Var) {
        this.k0.setValue(d51Var);
    }

    private void setLayoutDirection(ut1 ut1Var) {
        this.l0.setValue(ut1Var);
    }

    private final void set_viewTreeOwners(uc ucVar) {
        this.c0.setValue(ucVar);
    }

    public final void A() {
        if (this.a0) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.W) {
            this.W = jCurrentAnimationTimeMillis;
            sy syVar = this.B0;
            float[] fArr = this.U;
            syVar.a(this, fArr);
            k85.s(fArr, this.V);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.T;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.b0 = (((long) Float.floatToRawIntBits(f - iArr[0])) << 32) | (((long) Float.floatToRawIntBits(f2 - iArr[1])) & 4294967295L);
        }
    }

    public final void B(MotionEvent motionEvent) {
        this.W = AnimationUtils.currentAnimationTimeMillis();
        sy syVar = this.B0;
        float[] fArr = this.U;
        syVar.a(this, fArr);
        k85.s(fArr, this.V);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long J = sg0.J(fArr, (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L));
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (J >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (J & 4294967295L));
        this.b0 = (((long) Float.floatToRawIntBits(rawX)) << 32) | (((long) Float.floatToRawIntBits(rawY)) & 4294967295L);
    }

    public final boolean C() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void D(du1 du1Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (du1Var != null) {
            while (du1Var != null && du1Var.o() == bu1.a) {
                if (!this.Q) {
                    du1 du1VarQ = du1Var.q();
                    if (du1VarQ == null) {
                        break;
                    }
                    long j = ((rk1) du1VarQ.F.d).e;
                    if (dd0.c(j) && dd0.b(j)) {
                        break;
                    }
                }
                du1Var = du1Var.q();
            }
            if (du1Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long E(long j) {
        A();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.b0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.b0 & 4294967295L));
        long jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
        return sg0.J(this.V, (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (jFloatToRawIntBits << 32));
    }

    public final int F(MotionEvent motionEvent) {
        Object obj;
        if (this.C0) {
            this.C0 = false;
            int metaState = motionEvent.getMetaState();
            this.n.getClass();
            wd4.a.setValue(new st2(metaState));
        }
        ia2 ia2Var = this.E;
        l92 l92VarC = ia2Var.c(this, motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        oe oeVar = this.F;
        if (l92VarC == null) {
            if (!oeVar.a) {
                ((p02) ((io2) oeVar.d).b).a();
                ((ef1) oeVar.c).c();
            }
            return 0;
        }
        List list = (List) l92VarC.b;
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                obj = list.get(size);
                if (((qt2) obj).e && (actionMasked == 0 || actionMasked == 5)) {
                    break;
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
            obj = null;
        } else {
            obj = null;
        }
        qt2 qt2Var = (qt2) obj;
        if (qt2Var != null) {
            this.a = qt2Var.d;
        }
        int i2 = oeVar.i(l92VarC, this, r(motionEvent));
        l92VarC.c = null;
        if ((actionMasked != 0 && actionMasked != 5) || (i2 & 1) != 0) {
            return i2;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        ia2Var.c.delete(pointerId);
        ia2Var.b.delete(pointerId);
        return i2;
    }

    public final void G(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            pointerPropertiesArr[i2] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerCoordsArr[i3] = new MotionEvent.PointerCoords();
        }
        int i4 = 0;
        while (i4 < pointerCount) {
            int i5 = ((actionIndex < 0 || i4 < actionIndex) ? 0 : 1) + i4;
            motionEvent.getPointerProperties(i5, pointerPropertiesArr[i4]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i4];
            motionEvent.getPointerCoords(i5, pointerCoords);
            float f = pointerCoords.x;
            long jT = t((((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (jT >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jT & 4294967295L));
            i4++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        l92 l92VarC = this.E.c(this, motionEventObtain);
        l92VarC.getClass();
        this.F.i(l92VarC, this, true);
        motionEventObtain.recycle();
    }

    public final void H(Configuration configuration) {
        Configuration configuration2 = getConfiguration();
        if (um1.d(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale != configuration.fontScale || configuration2.densityDpi != configuration.densityDpi) {
            setDensity(k85.a(getContext()));
        }
        if ((configuration2.diff(configuration) & (-1342235264)) != 0) {
            this.n.getClass();
        }
        int i = Build.VERSION.SDK_INT;
        if ((i >= 31 ? configuration2.fontWeightAdjustment : 0) != (i >= 31 ? configuration.fontWeightAdjustment : 0)) {
            setFontFamilyResolver(n52.o(getContext()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I() {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed.I():void");
    }

    public final void J(float f) {
        if (this.j) {
            if (f > 0.0f) {
                if (Float.isNaN(this.u0) || f > this.u0) {
                    this.u0 = f;
                    return;
                }
                return;
            }
            if (f < 0.0f) {
                if (Float.isNaN(this.v0) || f < this.v0) {
                    this.v0 = f;
                }
            }
        }
    }

    @Override // defpackage.n41
    public final void a(v41 v41Var, v41 v41Var2) {
        eo eoVar;
        eo eoVar2;
        if (v41Var != null) {
            v41 v41Var3 = v41Var;
            if (!v41Var3.b.o) {
                mk1.b("visitAncestors called on an unattached node");
            }
            w92 w92Var = v41Var3.b;
            du1 du1VarX = jg0.x(v41Var);
            LinkedHashSet linkedHashSet = null;
            ArrayList arrayList = null;
            while (du1VarX != null) {
                if ((((w92) du1VarX.F.g).e & 2097152) != 0) {
                    while (w92Var != null) {
                        if ((w92Var.d & 2097152) != 0) {
                            w92 w92VarG = w92Var;
                            wc2 wc2Var = null;
                            while (w92VarG != null) {
                                if (w92VarG instanceof gk1) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(w92VarG);
                                } else if ((w92VarG.d & 2097152) != 0 && (w92VarG instanceof hn0)) {
                                    int i = 0;
                                    for (w92 w92Var2 = null; w92Var2 != null; w92Var2 = w92Var2.g) {
                                        if ((w92Var2.d & 2097152) != 0) {
                                            i++;
                                            if (i == 1) {
                                                w92VarG = w92Var2;
                                            } else {
                                                if (wc2Var == null) {
                                                    wc2Var = new wc2(new w92[16]);
                                                }
                                                if (w92VarG != null) {
                                                    wc2Var.b(w92VarG);
                                                    w92VarG = null;
                                                }
                                                wc2Var.b(w92Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                w92VarG = jg0.g(wc2Var);
                            }
                        }
                        w92Var = w92Var.f;
                    }
                }
                du1VarX = du1VarX.q();
                w92Var = (du1VarX == null || (eoVar2 = du1VarX.F) == null) ? null : (dx3) eoVar2.f;
            }
            if (arrayList == null) {
                return;
            }
            if (v41Var2 != null) {
                if (!v41Var2.b.o) {
                    mk1.b("visitAncestors called on an unattached node");
                }
                w92 w92Var3 = v41Var2.b;
                du1 du1VarX2 = jg0.x(v41Var2);
                LinkedHashSet linkedHashSet2 = null;
                while (du1VarX2 != null) {
                    if ((((w92) du1VarX2.F.g).e & 2097152) != 0) {
                        while (w92Var3 != null) {
                            if ((w92Var3.d & 2097152) != 0) {
                                w92 w92VarG2 = w92Var3;
                                wc2 wc2Var2 = null;
                                while (w92VarG2 != null) {
                                    if (w92VarG2 instanceof gk1) {
                                        if (linkedHashSet2 == null) {
                                            linkedHashSet2 = new LinkedHashSet();
                                        }
                                        linkedHashSet2.add(w92VarG2);
                                    } else if ((w92VarG2.d & 2097152) != 0 && (w92VarG2 instanceof hn0)) {
                                        int i2 = 0;
                                        for (w92 w92Var4 = null; w92Var4 != null; w92Var4 = w92Var4.g) {
                                            if ((w92Var4.d & 2097152) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    w92VarG2 = w92Var4;
                                                } else {
                                                    if (wc2Var2 == null) {
                                                        wc2Var2 = new wc2(new w92[16]);
                                                    }
                                                    if (w92VarG2 != null) {
                                                        wc2Var2.b(w92VarG2);
                                                        w92VarG2 = null;
                                                    }
                                                    wc2Var2.b(w92Var4);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    w92VarG2 = jg0.g(wc2Var2);
                                }
                            }
                            w92Var3 = w92Var3.f;
                        }
                    }
                    du1VarX2 = du1VarX2.q();
                    w92Var3 = (du1VarX2 == null || (eoVar = du1VarX2.F) == null) ? null : (dx3) eoVar.f;
                }
                linkedHashSet = linkedHashSet2;
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                gk1 gk1Var = (gk1) arrayList.get(i3);
                if (!(linkedHashSet != null ? linkedHashSet.contains(gk1Var) : false)) {
                    gk1Var.y();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        v41 v41Var = (v41) ((xa0) getFocusOwner()).c;
        if (!v41Var.o) {
            return;
        }
        if (!v41Var.b.o) {
            mk1.b("visitSubtreeIf called on an unattached node");
        }
        wc2 wc2Var = new wc2(new w92[16]);
        w92 w92Var = v41Var.b;
        w92 w92Var2 = w92Var.g;
        if (w92Var2 == null) {
            jg0.e(wc2Var, w92Var);
        } else {
            wc2Var.b(w92Var2);
        }
        while (true) {
            int i3 = wc2Var.c;
            if (i3 == 0) {
                return;
            }
            w92 w92Var3 = (w92) wc2Var.l(i3 - 1);
            if ((w92Var3.e & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                for (w92 w92Var4 = w92Var3; w92Var4 != null && w92Var4.o; w92Var4 = w92Var4.g) {
                    if ((w92Var4.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                        w92 w92VarG = w92Var4;
                        wc2 wc2Var2 = null;
                        while (w92VarG != null) {
                            int i4 = 0;
                            if (w92VarG instanceof v41) {
                                v41 v41Var2 = (v41) w92VarG;
                                if (v41Var2.o && v41Var2.b0().a) {
                                    super.addFocusables(arrayList, i, i2);
                                    v41 v41Var3 = (v41) ((xa0) getFocusOwner()).c;
                                    if (v41Var3.o) {
                                        if (!v41Var3.b.o) {
                                            mk1.b("visitSubtreeIf called on an unattached node");
                                        }
                                        wc2 wc2Var3 = new wc2(new w92[16]);
                                        w92 w92Var5 = v41Var3.b;
                                        w92 w92Var6 = w92Var5.g;
                                        if (w92Var6 == null) {
                                            jg0.e(wc2Var3, w92Var5);
                                        } else {
                                            wc2Var3.b(w92Var6);
                                        }
                                        while (true) {
                                            int i5 = wc2Var3.c;
                                            if (i5 == 0) {
                                                break;
                                            }
                                            w92 w92Var7 = (w92) wc2Var3.l(i5 - 1);
                                            if ((w92Var7.e & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                                                for (w92 w92Var8 = w92Var7; w92Var8 != null && w92Var8.o; w92Var8 = w92Var8.g) {
                                                    if ((w92Var8.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                                                        w92 w92VarG2 = w92Var8;
                                                        wc2 wc2Var4 = null;
                                                        while (w92VarG2 != null) {
                                                            if (w92VarG2 instanceof v41) {
                                                                v41 v41Var4 = (v41) w92VarG2;
                                                                if (v41Var4.o) {
                                                                    r41 r41VarB0 = v41Var4.b0();
                                                                    if (v41Var4.o && r41VarB0.a) {
                                                                        return;
                                                                    }
                                                                }
                                                            } else if ((w92VarG2.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 && (w92VarG2 instanceof hn0)) {
                                                                int i6 = 0;
                                                                for (w92 w92Var9 = null; w92Var9 != null; w92Var9 = w92Var9.g) {
                                                                    if ((w92Var9.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                                                                        i6++;
                                                                        if (i6 == 1) {
                                                                            w92VarG2 = w92Var9;
                                                                        } else {
                                                                            if (wc2Var4 == null) {
                                                                                wc2Var4 = new wc2(new w92[16]);
                                                                            }
                                                                            if (w92VarG2 != null) {
                                                                                wc2Var4.b(w92VarG2);
                                                                                w92VarG2 = null;
                                                                            }
                                                                            wc2Var4.b(w92Var9);
                                                                        }
                                                                    }
                                                                }
                                                                if (i6 == 1) {
                                                                }
                                                            }
                                                            w92VarG2 = jg0.g(wc2Var4);
                                                        }
                                                    }
                                                }
                                            }
                                            jg0.e(wc2Var3, w92Var7);
                                        }
                                    }
                                    if (arrayList != null) {
                                        arrayList.remove(this);
                                        return;
                                    }
                                    return;
                                }
                            } else if ((w92VarG.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 && (w92VarG instanceof hn0)) {
                                for (w92 w92Var10 = null; w92Var10 != null; w92Var10 = w92Var10.g) {
                                    if ((w92Var10.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            w92VarG = w92Var10;
                                        } else {
                                            if (wc2Var2 == null) {
                                                wc2Var2 = new wc2(new w92[16]);
                                            }
                                            if (w92VarG != null) {
                                                wc2Var2.b(w92VarG);
                                                w92VarG = null;
                                            }
                                            wc2Var2.b(w92Var10);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            w92VarG = jg0.g(wc2Var2);
                        }
                    }
                }
            }
            jg0.e(wc2Var, w92Var3);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        kf3 kf3VarS;
        q81 q81Var;
        q81 q81Var2;
        if (i()) {
            ec ecVar = this.I;
            if (ecVar != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    int iKeyAt = sparseArray.keyAt(i);
                    AutofillValue autofillValueG = k3.g(sparseArray.get(iKeyAt));
                    du1 du1Var = (du1) ecVar.b.c.b(iKeyAt);
                    if (du1Var != null && (kf3VarS = du1Var.s()) != null) {
                        lc2 lc2Var = kf3VarS.a;
                        Object objG = lc2Var.g(jf3.f);
                        if (objG == null) {
                            objG = null;
                        }
                        a3 a3Var = (a3) objG;
                        if (a3Var != null && (q81Var2 = (q81) a3Var.b) != null) {
                        }
                        Object objG2 = lc2Var.g(jf3.g);
                        a3 a3Var2 = (a3) (objG2 != null ? objG2 : null);
                        if (a3Var2 != null && (q81Var = (q81) a3Var2.b) != null) {
                        }
                    }
                }
            }
            o14 o14Var = this.H;
            if (o14Var != null) {
                ip ipVar = (ip) o14Var.c;
                if (ipVar.a.isEmpty()) {
                    return;
                }
                int size2 = sparseArray.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    int iKeyAt2 = sparseArray.keyAt(i2);
                    AutofillValue autofillValueG2 = k3.g(sparseArray.get(iKeyAt2));
                    if (autofillValueG2.isText()) {
                        autofillValueG2.getTextValue().toString();
                        if (ipVar.a.get(Integer.valueOf(iKeyAt2)) != null) {
                            ki4.p();
                            return;
                        }
                    } else {
                        if (autofillValueG2.isDate()) {
                            throw new hg2("An operation is not implemented: b/138604541: Add onFill() callback for date");
                        }
                        if (autofillValueG2.isList()) {
                            throw new hg2("An operation is not implemented: b/138604541: Add onFill() callback for list");
                        }
                        if (autofillValueG2.isToggle()) {
                            throw new hg2("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.im0
    public final void b(bw1 bw1Var) {
        fw1 fw1Var = this.e;
        if (fw1Var != null) {
            y22 y22Var = (y22) fw1Var.a.b;
            if (y22Var.a && !y22Var.c) {
                sz szVar = fw1Var.d;
                if (szVar != null) {
                    szVar.cancel();
                }
                fw1Var.d = null;
                return;
            }
            if (y22Var.b) {
                return;
            }
            if (!y22Var.c) {
                ru2.a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
            }
            if (!y22Var.d.i()) {
                ru2.a("Attempted to start retaining exited values with pending exited values");
            }
            y22Var.c = false;
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        this.w.l(this.a, false);
        return false;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        this.w.l(this.a, true);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            o(getRoot());
        }
        u(true);
        fo3.j().m();
        this.D = true;
        a00 a00Var = this.o;
        kc kcVar = a00Var.a;
        Canvas canvas2 = kcVar.a;
        kcVar.a = canvas;
        getRoot().j(kcVar, null);
        a00Var.a.a = canvas2;
        ec2 ec2Var = this.B;
        if (ec2Var.i()) {
            int i = ec2Var.b;
            for (int i2 = 0; i2 < i; i2++) {
                ((oc1) ((tl2) ec2Var.f(i2))).g();
            }
        }
        int i3 = qa4.a;
        ec2Var.d();
        this.D = false;
        ec2 ec2Var2 = this.C;
        if (ec2Var2 != null) {
            ec2Var.b(ec2Var2);
            ec2Var2.d();
        }
        if (this.j) {
            jh.a(this, this.u0);
            View view = this.i;
            if (view == null) {
                um1.w("frameRateCategoryView");
                throw null;
            }
            jh.a(view, this.v0);
            if (!Float.isNaN(this.v0)) {
                view.invalidate();
                drawChild(canvas, view, getDrawingTime());
            }
            this.u0 = Float.NaN;
            this.v0 = Float.NaN;
        }
        getRectManager().a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04d6 A[PHI: r5
      0x04d6: PHI (r5v43 ??) = (r5v65 ??), (r5v66 ??), (r5v67 ??) binds: [B:304:0x049d, B:306:0x04a1, B:321:0x04cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0691 A[PHI: r4
      0x0691: PHI (r4v32 ??) = (r4v70 ??), (r4v71 ??), (r4v72 ??) binds: [B:432:0x065c, B:434:0x0660, B:449:0x068c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0772  */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r37v0 */
    /* JADX WARN: Type inference failed for: r37v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r37v2 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30, types: [w92] */
    /* JADX WARN: Type inference failed for: r3v31, types: [w92] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32, types: [wc2] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36, types: [wc2] */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54, types: [w92] */
    /* JADX WARN: Type inference failed for: r4v55, types: [w92] */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v57, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43, types: [wc2] */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47, types: [wc2] */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v64 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r43) {
        /*
            Method dump skipped, instruction units count: 1923
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed.dispatchGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0109, code lost:
    
        r5.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(r24);
        r5 = r2.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0112, code lost:
    
        if (r5 != r14) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0115, code lost:
    
        r2.e = r14;
        defpackage.kd.A(r2, r14, com.google.firebase.crashlytics.internal.metadata.UserMetadata.MAX_ROLLOUT_ASSIGNMENTS, null, 12);
        defpackage.kd.A(r2, r5, 256, null, 12);
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015b  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i = 0;
        if (!isFocused()) {
            return ((xa0) getFocusOwner()).e(keyEvent, new wc(i, this, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.n.getClass();
        wd4.a.setValue(new st2(metaState));
        return ((xa0) getFocusOwner()).e(keyEvent, yt1.k) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        eo eoVar;
        if (isFocused()) {
            xa0 xa0Var = (xa0) getFocusOwner();
            if (((m41) xa0Var.d).e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                v41 v41VarR = nl1.r((v41) xa0Var.c);
                if (v41VarR != null) {
                    if (!v41VarR.b.o) {
                        mk1.b("visitAncestors called on an unattached node");
                    }
                    w92 w92Var = v41VarR.b;
                    du1 du1VarX = jg0.x(v41VarR);
                    while (du1VarX != null) {
                        if ((((w92) du1VarX.F.g).e & 131072) != 0) {
                            while (w92Var != null) {
                                if ((w92Var.d & 131072) != 0) {
                                    w92 w92VarG = w92Var;
                                    wc2 wc2Var = null;
                                    while (w92VarG != null) {
                                        if ((w92VarG.d & 131072) != 0 && (w92VarG instanceof hn0)) {
                                            int i = 0;
                                            for (w92 w92Var2 = null; w92Var2 != null; w92Var2 = w92Var2.g) {
                                                if ((w92Var2.d & 131072) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        w92VarG = w92Var2;
                                                    } else {
                                                        if (wc2Var == null) {
                                                            wc2Var = new wc2(new w92[16]);
                                                        }
                                                        if (w92VarG != null) {
                                                            wc2Var.b(w92VarG);
                                                            w92VarG = null;
                                                        }
                                                        wc2Var.b(w92Var2);
                                                    }
                                                }
                                            }
                                            if (i == 1) {
                                            }
                                        }
                                        w92VarG = jg0.g(wc2Var);
                                    }
                                }
                                w92Var = w92Var.f;
                            }
                        }
                        du1VarX = du1VarX.q();
                        w92Var = (du1VarX == null || (eoVar = du1VarX.F) == null) ? null : (dx3) eoVar.f;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            ld.a.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object dnVar;
        v41 v41VarL;
        if (this.y0) {
            rc rcVar = this.x0;
            removeCallbacks(rcVar);
            MotionEvent motionEvent2 = this.q0;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.y0 = false;
            } else {
                rcVar.run();
            }
        }
        if (!q(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || s(motionEvent))) {
            int iN = n(motionEvent);
            if ((iN & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z2 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z && z2) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (dnVar = view.getTag(R.id.auto_clear_focus_behavior_tag)) == null) {
                    dnVar = new dn(1);
                }
                if (dnVar.equals(new dn(1)) && (v41VarL = ((xa0) getFocusOwner()).l()) != null) {
                    yf2 yf2VarW = jg0.w(v41VarL);
                    f23 f23VarH = ll0.t(yf2VarW).H(yf2VarW, true);
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L);
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                    if (!((fIntBitsToFloat < f23VarH.c) & (fIntBitsToFloat >= f23VarH.a) & (fIntBitsToFloat2 >= f23VarH.b) & (fIntBitsToFloat2 < f23VarH.d))) {
                        ((xa0) getFocusOwner()).c(8, false, true);
                    }
                }
            }
            if ((iN & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.im0
    public final void e(bw1 bw1Var) {
        sz szVarO;
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(as4.v());
        }
        fw1 fw1Var = this.e;
        if (fw1Var != null) {
            ew1 ew1Var = this.d;
            ew1Var.getClass();
            te2 te2Var = fw1Var.a;
            y22 y22Var = (y22) te2Var.b;
            if (!y22Var.a || y22Var.c) {
                return;
            }
            try {
                szVarO = ((hh4) ew1Var).a.o(new q(9, fw1Var));
            } catch (CancellationException unused) {
                y22 y22Var2 = (y22) te2Var.b;
                if (!y22Var2.b) {
                    if (y22Var2.c) {
                        ru2.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    y22Var2.a();
                    y22Var2.c = true;
                }
                szVarO = null;
            }
            sz szVar = fw1Var.d;
            if (szVar != null) {
                szVar.cancel();
            }
            fw1Var.d = szVarO;
        }
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return l(this, i);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        f23 f23VarA;
        if (view == null || this.R.c) {
            return super.focusSearch(view, i);
        }
        View rootView = getRootView();
        rootView.getClass();
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i);
        if (viewFindNextFocus == null || viewFindNextFocus.equals(this)) {
            viewFindNextFocus = null;
        } else {
            for (ViewParent parent = viewFindNextFocus.getParent(); parent != null; parent = parent.getParent()) {
                if (parent == this) {
                    break;
                }
            }
            viewFindNextFocus = null;
        }
        if (view == this) {
            v41 v41VarR = nl1.r((v41) ((xa0) getFocusOwner()).c);
            f23VarA = v41VarR != null ? nl1.t(v41VarR) : null;
            if (f23VarA == null) {
                f23VarA = l41.a(view, this);
            }
        } else {
            f23VarA = l41.a(view, this);
        }
        k41 k41VarB = l41.b(i);
        int i2 = k41VarB != null ? k41VarB.a : 6;
        v33 v33Var = new v33();
        if (((xa0) getFocusOwner()).k(i2, f23VarA, new eb(3, v33Var)) == null) {
            return view;
        }
        Object obj = v33Var.a;
        if (obj != null) {
            if (viewFindNextFocus == null || i2 == 1 || i2 == 2 || rj2.y(nl1.t((v41) obj), l41.a(viewFindNextFocus, this), f23VarA, i2)) {
                return this;
            }
        } else if (viewFindNextFocus == null) {
            return super.focusSearch(view, i);
        }
        return viewFindNextFocus;
    }

    public final ag getAndroidViewsHandler$ui() {
        if (this.O == null) {
            ag agVar = new ag(getContext());
            this.O = agVar;
            addView(agVar, -1);
            requestLayout();
        }
        ag agVar2 = this.O;
        agVar2.getClass();
        return agVar2;
    }

    public dp getAutofill() {
        return this.H;
    }

    public hp getAutofillManager() {
        return this.I;
    }

    public ip getAutofillTree() {
        return this.A;
    }

    public final Configuration getConfiguration() {
        return (Configuration) this.G.getValue();
    }

    public final de getContentCaptureManager$ui() {
        return this.x;
    }

    public ye0 getCoroutineContext() {
        return this.l;
    }

    public un0 getDensity() {
        return (un0) this.h.getValue();
    }

    public f23 getEmbeddedViewFocusRect() {
        if (isFocused()) {
            v41 v41VarR = nl1.r((v41) ((xa0) getFocusOwner()).c);
            if (v41VarR != null) {
                return nl1.t(v41VarR);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return l41.a(viewFindFocus, this);
        }
        return null;
    }

    public o41 getFocusOwner() {
        return this.k;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        f23 embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.a);
            rect.top = Math.round(embeddedViewFocusRect.b);
            rect.right = Math.round(embeddedViewFocusRect.c);
            rect.bottom = Math.round(embeddedViewFocusRect.d);
            return;
        }
        if (um1.d(((xa0) getFocusOwner()).k(6, null, yc.j), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public d51 getFontFamilyResolver() {
        return (d51) this.k0.getValue();
    }

    public y41 getFontLoader() {
        return this.j0;
    }

    public final ew1 getFrameEndScheduler$ui() {
        return this.d;
    }

    public lc1 getGraphicsContext() {
        return this.z;
    }

    public wd1 getHapticFeedBack() {
        return this.m0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.R.b.v() || !this.g.isEmpty();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    public zk1 getInputModeManager() {
        return this.n0;
    }

    public final hl1 getInsetsListener() {
        return this.q;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.W;
    }

    @Override // android.view.View, android.view.ViewParent
    public ut1 getLayoutDirection() {
        return (ut1) this.l0.getValue();
    }

    public long getMeasureIteration() {
        r52 r52Var = this.R;
        if (!r52Var.c) {
            mk1.a("measureIteration should be only used during the measure/layout pass");
        }
        return r52Var.g;
    }

    public y92 getModifierLocalManager() {
        return this.o0;
    }

    /* JADX INFO: renamed from: getOutOfFrameExecutor, reason: merged with bridge method [inline-methods] */
    public ed m19getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    public qs2 getPlacementScope() {
        int i = ss2.b;
        return new u02(1, this);
    }

    public nt2 getPointerIconService() {
        return this.F0;
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui, reason: not valid java name */
    public final ek1 m12getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
        return null;
    }

    public h23 getRectManager() {
        return this.t;
    }

    public o73 getRetainedValuesStore() {
        return this.f;
    }

    public du1 getRoot() {
        return this.r;
    }

    public z83 getRootForTest() {
        return this.u;
    }

    public final boolean getScrollCaptureInProgress$ui() {
        uu1 uu1Var;
        if (Build.VERSION.SDK_INT < 31 || (uu1Var = this.D0) == null) {
            return false;
        }
        return ((Boolean) uu1Var.a.getValue()).booleanValue();
    }

    public rf3 getSemanticsOwner() {
        return this.v;
    }

    public fu1 getSharedDrawScope() {
        return this.c;
    }

    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? ih.a.a(this) : this.N;
    }

    public vl2 getSnapshotObserver() {
        return this.M;
    }

    public so3 getSoftwareKeyboardController() {
        return this.i0;
    }

    public jy3 getTextInputService() {
        return this.g0;
    }

    public sy3 getTextToolbar() {
        return this.p0;
    }

    public final y83 getUncaughtExceptionHandler$ui() {
        return null;
    }

    public View getView() {
        return this;
    }

    public v94 getViewConfiguration() {
        return this.p;
    }

    public final uc getViewTreeOwners() {
        return (uc) this.d0.getValue();
    }

    public vd4 getWindowInfo() {
        return this.n;
    }

    public final ec get_autofillManager$ui() {
        return this.I;
    }

    public final void m(du1 du1Var, boolean z) {
        this.R.d(du1Var, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int n(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed.n(android.view.MotionEvent):int");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        o73 o73Var;
        tv1 lifecycle;
        Object obj;
        o14 o14Var;
        super.onAttachedToWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            setShowLayoutBounds(as4.v());
        }
        this.q.onViewAttachedToWindow(this);
        int i2 = 28;
        int i3 = 0;
        if (i > 28) {
            if (K0 == null) {
                ra raVar = new ra(i);
                K0 = raVar;
                StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                try {
                    if (G0 == null) {
                        G0 = Class.forName("android.os.SystemProperties");
                    }
                    if (I0 == null) {
                        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                        Class cls = G0;
                        I0 = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                    }
                    Method method = I0;
                    if (method != null) {
                        method.invoke(null, raVar);
                    }
                } catch (Throwable unused) {
                }
                StrictMode.setVmPolicy(vmPolicy);
            }
            ec2 ec2Var = J0;
            synchronized (ec2Var) {
                ec2Var.a(this);
            }
        }
        this.n.a.setValue(Boolean.valueOf(hasWindowFocus()));
        this.n.getClass();
        this.n.getClass();
        p(getRoot());
        o(getRoot());
        lv2 lv2Var = getSnapshotObserver().a;
        r90 r90Var = (r90) lv2Var.e;
        fo3.e(fo3.a);
        synchronized (fo3.c) {
            fo3.h = l50.Y(fo3.h, r90Var);
        }
        lv2Var.i = new g7(i2, r90Var);
        if (i() && (o14Var = this.H) != null) {
            gp gpVar = gp.a;
            gpVar.getClass();
            ((AutofillManager) o14Var.d).registerCallback(ep.g(gpVar));
        }
        bw1 bw1VarJ = um1.j(this);
        qc3 qc3VarR = n52.r(this);
        za4 za4VarR = rj2.r(this);
        ew1 ew1Var = this.d;
        if (bw1VarJ == null || za4VarR == null || ew1Var == null) {
            o73Var = null;
        } else {
            ya4 viewModelStore = za4VarR.getViewModelStore();
            xa4 xa4Var = new xa4();
            cg0 cg0Var = cg0.b;
            viewModelStore.getClass();
            cg0Var.getClass();
            k24 k24Var = new k24(viewModelStore, xa4Var, cg0Var);
            u30 u30VarA = x33.a(gw1.class);
            String strB = u30VarA.b();
            if (strB == null) {
                xw.l("Local and anonymous classes can not be ViewModels");
                return;
            }
            gw1 gw1Var = (gw1) k24Var.b(u30VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
            Object parent = getParent();
            parent.getClass();
            int id = ((View) parent).getId();
            sb2 sb2Var = gw1Var.b;
            Object objB = sb2Var.b(id);
            if (objB == null) {
                objB = new ec2(1);
                sb2Var.g(id, objB);
            }
            ec2 ec2Var2 = (ec2) objB;
            Object[] objArr = ec2Var2.a;
            int i4 = ec2Var2.b;
            while (true) {
                if (i3 >= i4) {
                    obj = null;
                    break;
                }
                obj = objArr[i3];
                if (!((fw1) obj).c) {
                    break;
                } else {
                    i3++;
                }
            }
            fw1 fw1Var = (fw1) obj;
            if (fw1Var == null) {
                fw1Var = new fw1();
                ec2Var2.a(fw1Var);
            }
            fw1Var.c = true;
            this.e = fw1Var;
            o73Var = fw1Var.b;
        }
        if (o73Var == null) {
            o73Var = ke1.j;
        }
        this.f = o73Var;
        uc viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (bw1VarJ != null && qc3VarR != null && (bw1VarJ != viewTreeOwners.a || qc3VarR != viewTreeOwners.b || za4VarR != viewTreeOwners.c))) {
            if (bw1VarJ == null) {
                xw.p("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
                return;
            }
            if (qc3VarR == null) {
                xw.p("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
                return;
            }
            if (viewTreeOwners != null && (lifecycle = viewTreeOwners.a.getLifecycle()) != null) {
                lifecycle.b(this);
            }
            bw1VarJ.getLifecycle().a(this);
            uc ucVar = new uc(bw1VarJ, qc3VarR, za4VarR);
            set_viewTreeOwners(ucVar);
            q81 q81Var = this.e0;
            if (q81Var != null) {
                q81Var.invoke(ucVar);
            }
            this.e0 = null;
        }
        this.n0.a.setValue(new yk1(isInTouchMode() ? 1 : 2));
        uc viewTreeOwners2 = getViewTreeOwners();
        tv1 lifecycle2 = viewTreeOwners2 != null ? viewTreeOwners2.a.getLifecycle() : null;
        if (lifecycle2 == null) {
            throw nm4.g("No lifecycle owner exists");
        }
        lifecycle2.a(this);
        lifecycle2.a(this.x);
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            pd.a.b(this);
        }
        ec ecVar = this.I;
        if (ecVar != null) {
            ((ec2) ((xa0) getFocusOwner()).g).a(ecVar);
            getSemanticsOwner().d.a(ecVar);
        }
        ((ec2) ((xa0) getFocusOwner()).g).a(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        if (this.h0.get() == null) {
            this.f0.getClass();
            return false;
        }
        ki4.p();
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        H(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (this.h0.get() == null) {
            this.f0.getClass();
            return null;
        }
        ki4.p();
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        of3 of3Var;
        de deVar = this.x;
        deVar.getClass();
        for (long j : jArr) {
            qf3 qf3Var = (qf3) deVar.h().b((int) j);
            if (qf3Var != null && (of3Var = qf3Var.a) != null) {
                qc.t();
                ViewTranslationRequest.Builder builderO = qc.o(deVar.a.getAutofillId(), of3Var.g);
                Object objG = of3Var.d.a.g(sf3.y);
                if (objG == null) {
                    objG = null;
                }
                List list = (List) objG;
                if (list != null) {
                    builderO.setValue("android:text", TranslationRequestValue.forText(new ah(ky1.a(list, "\n", null, 62))));
                    consumer.accept(builderO.build());
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        o14 o14Var;
        super.onDetachedFromWindow();
        this.q.onViewDetachedFromWindow(this);
        if (this.j) {
            View view = this.i;
            if (view == null) {
                um1.w("frameRateCategoryView");
                throw null;
            }
            removeView(view);
        }
        if (Build.VERSION.SDK_INT > 28) {
            ec2 ec2Var = J0;
            synchronized (ec2Var) {
                ec2Var.j(this);
            }
        }
        vl2 snapshotObserver = getSnapshotObserver();
        g7 g7Var = (g7) snapshotObserver.a.i;
        if (g7Var != null) {
            g7Var.g();
        }
        lv2 lv2Var = snapshotObserver.a;
        synchronized (lv2Var.h) {
            wc2 wc2Var = (wc2) lv2Var.g;
            Object[] objArr = wc2Var.a;
            int i = wc2Var.c;
            for (int i2 = 0; i2 < i; i2++) {
                po3 po3Var = (po3) objArr[i2];
                po3Var.e.a();
                po3Var.f.a();
                po3Var.l.a();
                po3Var.m.clear();
            }
        }
        this.n.getClass();
        uc viewTreeOwners = getViewTreeOwners();
        tv1 lifecycle = viewTreeOwners != null ? viewTreeOwners.a.getLifecycle() : null;
        if (lifecycle == null) {
            throw nm4.g("No lifecycle owner exists");
        }
        lifecycle.b(this.x);
        lifecycle.b(this);
        if (i() && (o14Var = this.H) != null) {
            gp gpVar = gp.a;
            gpVar.getClass();
            ((AutofillManager) o14Var.d).unregisterCallback(ep.g(gpVar));
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        fw1 fw1Var = this.e;
        if (fw1Var != null) {
            fw1Var.c = false;
        }
        this.e = null;
        if (Build.VERSION.SDK_INT >= 31) {
            pd.a.a(this);
        }
        ec ecVar = this.I;
        if (ecVar != null) {
            getSemanticsOwner().d.j(ecVar);
            ((ec2) ((xa0) getFocusOwner()).g).j(ecVar);
        }
        h23 rectManager = getRectManager();
        w5 w5Var = rectManager.g;
        if (w5Var != null) {
            x5.a.removeCallbacks(w5Var);
            rectManager.g = null;
        }
        ((ec2) ((xa0) getFocusOwner()).g).j(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        xa0 xa0Var = (xa0) getFocusOwner();
        yi1.h((v41) xa0Var.c, true);
        if (xa0Var.l() != null) {
            v41 v41VarL = xa0Var.l();
            xa0Var.o(null);
            if (v41VarL != null) {
                v41VarL.a0(t41.a, t41.c);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.W = 0L;
        I();
        int i = Build.VERSION.SDK_INT;
        if (32 > i || i >= 34) {
            return;
        }
        H(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.W = 0L;
        this.R.h(this.A0);
        this.P = null;
        I();
        if (this.O != null) {
            getAndroidViewsHandler$ui().layout(0, 0, i3 - i, i4 - i2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        r52 r52Var = this.R;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                p(getRoot());
            }
            long jK = k(i);
            long jK2 = k(i2);
            long jV = qg0.v((int) (jK >>> 32), (int) (jK & 4294967295L), (int) (jK2 >>> 32), (int) (4294967295L & jK2));
            dd0 dd0Var = this.P;
            if (dd0Var == null) {
                this.P = new dd0(jV);
                this.Q = false;
            } else if (!dd0.a(dd0Var.a, jV)) {
                this.Q = true;
            }
            r52Var.n(jV);
            r52Var.i();
            setMeasuredDimension(getRoot().G.p.b, getRoot().G.p.c);
            if (this.O != null) {
                getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().G.p.b, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().G.p.c, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onProvideAutofillVirtualStructure(android.view.ViewStructure r12, int r13) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed.onProvideAutofillVirtualStructure(android.view.ViewStructure, int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        int toolType = motionEvent.getToolType(i);
        if (!motionEvent.isFromSource(8194) && motionEvent.isFromSource(16386) && (toolType == 2 || toolType == 4)) {
            getPointerIconService().getClass();
        }
        return super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (this.b) {
            int[] iArr = l41.a;
            ut1 ut1Var = ut1.a;
            ut1 ut1Var2 = i != 0 ? i != 1 ? null : ut1.b : ut1Var;
            if (ut1Var2 != null) {
                ut1Var = ut1Var2;
            }
            setLayoutDirection(ut1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        r0 = r2.g(defpackage.jf3.e);
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r0 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006f, code lost:
    
        r0 = (defpackage.e91) r0;
        r0 = r2.g(defpackage.sf3.u);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0077, code lost:
    
        if (r0 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007b, code lost:
    
        if (r1 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        defpackage.ki4.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        return;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onScrollCaptureSearch(android.graphics.Rect r5, android.graphics.Point r6, java.util.function.Consumer r7) {
        /*
            r4 = this;
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 31
            if (r5 < r6) goto La0
            uu1 r5 = r4.D0
            if (r5 == 0) goto La0
            rf3 r5 = r4.getSemanticsOwner()
            r4.getCoroutineContext()
            r4 = 16
            ge3[] r6 = new defpackage.ge3[r4]
            of3 r5 = r5.a()
            wc2 r7 = new wc2
            of3[] r4 = new defpackage.of3[r4]
            r7.<init>(r4)
            r4 = 0
            java.util.List r5 = r5.i(r4, r4)
        L25:
            int r0 = r7.c
            r7.d(r0, r5)
        L2a:
            int r5 = r7.c
            r0 = 1
            if (r5 == 0) goto L8d
            int r5 = r5 + (-1)
            java.lang.Object r5 = r7.l(r5)
            of3 r5 = (defpackage.of3) r5
            boolean r1 = defpackage.mk5.O(r5)
            kf3 r2 = r5.d
            lc2 r2 = r2.a
            if (r1 != 0) goto L2a
            vf3 r1 = defpackage.sf3.i
            boolean r1 = r2.c(r1)
            if (r1 == 0) goto L4a
            goto L2a
        L4a:
            yf2 r1 = r5.d()
            if (r1 == 0) goto L86
            f23 r0 = defpackage.ll0.j(r1, r0)
            zl1 r0 = defpackage.ei4.z(r0)
            int r1 = r0.a
            int r3 = r0.c
            if (r1 >= r3) goto L2a
            int r1 = r0.b
            int r0 = r0.d
            if (r1 < r0) goto L65
            goto L2a
        L65:
            vf3 r0 = defpackage.jf3.e
            java.lang.Object r0 = r2.g(r0)
            r1 = 0
            if (r0 != 0) goto L6f
            r0 = r1
        L6f:
            e91 r0 = (defpackage.e91) r0
            vf3 r0 = defpackage.sf3.u
            java.lang.Object r0 = r2.g(r0)
            if (r0 != 0) goto L7a
            goto L7b
        L7a:
            r1 = r0
        L7b:
            if (r1 != 0) goto L82
            java.util.List r5 = r5.i(r4, r4)
            goto L25
        L82:
            defpackage.ki4.p()
            return
        L86:
            java.lang.String r4 = "Expected semantics node to have a coordinator."
            x70 r4 = defpackage.nm4.g(r4)
            throw r4
        L8d:
            r5 = 2
            q81[] r5 = new defpackage.q81[r5]
            yc r7 = defpackage.yc.H
            r5[r4] = r7
            yc r7 = defpackage.yc.I
            r5[r0] = r7
            o70 r7 = new o70
            r7.<init>(r4, r5)
            java.util.Arrays.sort(r6, r4, r4, r7)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed.onScrollCaptureSearch(android.graphics.Rect, android.graphics.Point, java.util.function.Consumer):void");
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        I();
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        this.n0.a.setValue(new yk1(z ? 1 : 2));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        de deVar = this.x;
        deVar.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (um1.d(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            d55.n(deVar, longSparseArray);
        } else {
            deVar.a.post(new ma(2, deVar, longSparseArray));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zV;
        this.n.a.setValue(Boolean.valueOf(z));
        this.C0 = true;
        super.onWindowFocusChanged(z);
        if (!z || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (zV = as4.v())) {
            return;
        }
        setShowLayoutBounds(zV);
        o(getRoot());
    }

    public final void p(du1 du1Var) {
        this.R.m(du1Var, false);
        wc2 wc2VarU = du1Var.u();
        Object[] objArr = wc2VarU.a;
        int i = wc2VarU.c;
        for (int i2 = 0; i2 < i; i2++) {
            p((du1) objArr[i2]);
        }
    }

    public final boolean r(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        int i2 = 1;
        if (!isFocused()) {
            k41 k41VarB = l41.b(i);
            int i3 = k41VarB != null ? k41VarB.a : 7;
            Boolean boolK = ((xa0) getFocusOwner()).k(i3, rect != null ? um1.x(rect) : null, new ad(i3, 0));
            Boolean bool = Boolean.TRUE;
            if (!um1.d(boolK, bool)) {
                if (!um1.d(((xa0) getFocusOwner()).k(i3, null, new ad(i3, i2)), bool)) {
                    if (hasFocus() && (i3 == 1 || i3 == 2)) {
                        return ((xa0) getFocusOwner()).n(i3);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean s(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.q0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.w.h = j;
    }

    public final void setConfiguration(Configuration configuration) {
        this.G.setValue(configuration);
    }

    public final void setContentCaptureManager$ui(de deVar) {
        this.x = deVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [w92] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [w92] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [wc2] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [wc2] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public void setCoroutineContext(ye0 ye0Var) {
        this.l = ye0Var;
        w92 w92Var = (w92) getRoot().F.g;
        if (w92Var instanceof ev3) {
            ((ev3) w92Var).Z();
        }
        if (!w92Var.b.o) {
            mk1.b("visitSubtreeIf called on an unattached node");
        }
        wc2 wc2Var = new wc2(new w92[16]);
        w92 w92Var2 = w92Var.b;
        w92 w92Var3 = w92Var2.g;
        if (w92Var3 == null) {
            jg0.e(wc2Var, w92Var2);
        } else {
            wc2Var.b(w92Var3);
        }
        while (true) {
            int i = wc2Var.c;
            if (i == 0) {
                return;
            }
            w92 w92Var4 = (w92) wc2Var.l(i - 1);
            if ((w92Var4.e & 16) != 0) {
                for (w92 w92Var5 = w92Var4; w92Var5 != null && w92Var5.o; w92Var5 = w92Var5.g) {
                    if ((w92Var5.d & 16) != 0) {
                        ?? G = w92Var5;
                        ?? wc2Var2 = 0;
                        while (G != 0) {
                            if (G instanceof rt2) {
                                rt2 rt2Var = (rt2) G;
                                if (rt2Var instanceof ev3) {
                                    ((ev3) rt2Var).Z();
                                }
                            } else if ((G.d & 16) != 0 && (G instanceof hn0)) {
                                int i2 = 0;
                                w92 w92Var6 = null;
                                G = G;
                                wc2Var2 = wc2Var2;
                                while (w92Var6 != null) {
                                    if ((w92Var6.d & 16) != 0) {
                                        i2++;
                                        wc2Var2 = wc2Var2;
                                        if (i2 == 1) {
                                            G = w92Var6;
                                        } else {
                                            if (wc2Var2 == 0) {
                                                wc2Var2 = new wc2(new w92[16]);
                                            }
                                            if (G != 0) {
                                                wc2Var2.b(G);
                                                G = 0;
                                            }
                                            wc2Var2.b(w92Var6);
                                        }
                                    }
                                    w92Var6 = w92Var6.g;
                                    G = G;
                                    wc2Var2 = wc2Var2;
                                }
                                if (i2 == 1) {
                                }
                            }
                            G = jg0.g(wc2Var2);
                        }
                    }
                }
            }
            jg0.e(wc2Var, w92Var4);
        }
    }

    public final void setFrameEndScheduler$ui(ew1 ew1Var) {
        this.d = ew1Var;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j) {
        this.W = j;
    }

    public final void setOnViewTreeOwnersAvailable(q81 q81Var) {
        uc viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            q81Var.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.e0 = q81Var;
    }

    /* JADX INFO: renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui, reason: not valid java name */
    public final void m13setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(ek1 ek1Var) {
    }

    public void setShowLayoutBounds(boolean z) {
        this.N = z;
    }

    public void setUncaughtExceptionHandler(y83 y83Var) {
        this.R.getClass();
    }

    public final void setUncaughtExceptionHandler$ui(y83 y83Var) {
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final long t(long j) {
        A();
        long J = sg0.J(this.U, j);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.b0 >> 32)) + Float.intBitsToFloat((int) (J >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.b0 & 4294967295L)) + Float.intBitsToFloat((int) (J & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public final void u(boolean z) {
        bd bdVar;
        r52 r52Var = this.R;
        if (r52Var.b.v() || ((wc2) r52Var.e.b).c != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z) {
                try {
                    bdVar = this.A0;
                } finally {
                    Trace.endSection();
                }
            } else {
                bdVar = null;
            }
            if (r52Var.h(bdVar)) {
                requestLayout();
            }
            r52Var.a(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b3, code lost:
    
        r4.l(0, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v() {
        /*
            r11 = this;
            boolean r0 = r11.J
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L4e
            vl2 r0 = r11.getSnapshotObserver()
            lv2 r0 = r0.a
            java.lang.Object r4 = r0.h
            monitor-enter(r4)
            java.lang.Object r0 = r0.g     // Catch: java.lang.Throwable -> L3c
            wc2 r0 = (defpackage.wc2) r0     // Catch: java.lang.Throwable -> L3c
            int r5 = r0.c     // Catch: java.lang.Throwable -> L3c
            r6 = r3
            r7 = r6
        L18:
            java.lang.Object[] r8 = r0.a
            if (r6 >= r5) goto L41
            r8 = r8[r6]     // Catch: java.lang.Throwable -> L3c
            po3 r8 = (defpackage.po3) r8     // Catch: java.lang.Throwable -> L3c
            r8.c()     // Catch: java.lang.Throwable -> L3c
            lc2 r8 = r8.f     // Catch: java.lang.Throwable -> L3c
            int r8 = r8.e     // Catch: java.lang.Throwable -> L3c
            if (r8 == 0) goto L2b
            r8 = r2
            goto L2c
        L2b:
            r8 = r3
        L2c:
            if (r8 != 0) goto L31
            int r7 = r7 + 1
            goto L3e
        L31:
            if (r7 <= 0) goto L3e
            java.lang.Object[] r8 = r0.a     // Catch: java.lang.Throwable -> L3c
            int r9 = r6 - r7
            r10 = r8[r6]     // Catch: java.lang.Throwable -> L3c
            r8[r9] = r10     // Catch: java.lang.Throwable -> L3c
            goto L3e
        L3c:
            r11 = move-exception
            goto L4c
        L3e:
            int r6 = r6 + 1
            goto L18
        L41:
            int r6 = r5 - r7
            java.util.Arrays.fill(r8, r6, r5, r1)     // Catch: java.lang.Throwable -> L3c
            r0.c = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)
            r11.J = r3
            goto L4e
        L4c:
            monitor-exit(r4)
            throw r11
        L4e:
            ag r0 = r11.O
            if (r0 == 0) goto L55
            j(r0)
        L55:
            boolean r0 = i()
            if (r0 == 0) goto L7a
            ec r0 = r11.I
            if (r0 == 0) goto L7a
            tb2 r4 = r0.g
            int r5 = r4.d
            if (r5 != 0) goto L74
            boolean r5 = r0.h
            if (r5 == 0) goto L74
            gj2 r5 = r0.a
            java.lang.Object r5 = r5.a
            android.view.autofill.AutofillManager r5 = (android.view.autofill.AutofillManager) r5
            defpackage.lb1.q(r5)
            r0.h = r3
        L74:
            int r4 = r4.d
            if (r4 == 0) goto L7a
            r0.h = r2
        L7a:
            ec2 r0 = r11.t0
            boolean r0 = r0.i()
            if (r0 == 0) goto Lb7
            ec2 r0 = r11.t0
            java.lang.Object r0 = r0.f(r3)
            if (r0 == 0) goto Lb7
            ec2 r0 = r11.t0
            int r0 = r0.b
            r2 = r3
        L8f:
            ec2 r4 = r11.t0
            if (r2 >= r0) goto Lb3
            java.lang.Object r4 = r4.f(r2)
            o81 r4 = (defpackage.o81) r4
            ec2 r5 = r11.t0
            if (r2 < 0) goto Laf
            int r6 = r5.b
            if (r2 >= r6) goto Laf
            java.lang.Object[] r5 = r5.a
            r6 = r5[r2]
            r5[r2] = r1
            if (r4 == 0) goto Lac
            r4.invoke()
        Lac:
            int r2 = r2 + 1
            goto L8f
        Laf:
            r5.n(r2)
            throw r1
        Lb3:
            r4.l(r3, r0)
            goto L7a
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed.v():void");
    }

    public final void w(du1 du1Var) {
        kd kdVar = this.w;
        kdVar.v = true;
        if (kdVar.u()) {
            kdVar.v(du1Var);
        }
        de deVar = this.x;
        deVar.g = true;
        if (deVar.i()) {
            deVar.h.l(y44.a);
        }
    }

    public final void x(du1 du1Var, boolean z, boolean z2) {
        du1 du1VarQ;
        du1 du1VarQ2;
        r52 r52Var = this.R;
        if (!z) {
            if (r52Var.m(du1Var, z2)) {
                D(du1Var);
                return;
            }
            return;
        }
        s15 s15Var = r52Var.b;
        du1 du1Var2 = du1Var.j;
        gu1 gu1Var = du1Var.G;
        if (du1Var2 == null) {
            mk1.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int iOrdinal = gu1Var.d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2 && iOrdinal != 3) {
                if (iOrdinal != 4) {
                    ki4.a();
                    return;
                }
                if (!gu1Var.e || z2) {
                    gu1Var.e = true;
                    gu1Var.p.t = true;
                    if (du1Var.N) {
                        return;
                    }
                    if ((um1.d(du1Var.E(), Boolean.TRUE) || r52.f(du1Var)) && ((du1VarQ = du1Var.q()) == null || !du1VarQ.G.e)) {
                        s15Var.a(du1Var, gn1.a);
                    } else if ((du1Var.D() || r52.g(du1Var)) && ((du1VarQ2 = du1Var.q()) == null || !du1VarQ2.n())) {
                        s15Var.a(du1Var, gn1.c);
                    }
                    if (r52Var.d) {
                        return;
                    }
                    D(du1Var);
                    return;
                }
                return;
            }
        }
        r52Var.h.b(new q52(du1Var, true, z2));
    }

    public final void y(du1 du1Var, boolean z, boolean z2) {
        gu1 gu1Var = du1Var.G;
        gn1 gn1Var = gn1.d;
        r52 r52Var = this.R;
        if (!z) {
            r52Var.getClass();
            int iOrdinal = gu1Var.d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return;
            }
            if (iOrdinal != 4) {
                ki4.a();
                return;
            }
            du1 du1VarQ = du1Var.q();
            boolean z3 = du1VarQ == null || du1VarQ.D();
            if (!z2) {
                if (du1Var.n()) {
                    return;
                }
                if (du1Var.m() && du1Var.D() == z3 && du1Var.D() == gu1Var.p.s) {
                    return;
                }
            }
            t52 t52Var = gu1Var.p;
            t52Var.u = true;
            t52Var.v = true;
            if (!du1Var.N && t52Var.s && z3) {
                if ((du1VarQ == null || !du1VarQ.m()) && (du1VarQ == null || !du1VarQ.n())) {
                    r52Var.b.a(du1Var, gn1Var);
                }
                if (r52Var.d) {
                    return;
                }
                D(null);
                return;
            }
            return;
        }
        s15 s15Var = r52Var.b;
        int iOrdinal2 = gu1Var.d.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                return;
            }
            if (iOrdinal2 != 2) {
                if (iOrdinal2 == 3) {
                    return;
                }
                if (iOrdinal2 != 4) {
                    ki4.a();
                    return;
                }
            }
        }
        if ((gu1Var.e || gu1Var.f) && !z2) {
            return;
        }
        gu1Var.f = true;
        gu1Var.g = true;
        t52 t52Var2 = gu1Var.p;
        t52Var2.u = true;
        t52Var2.v = true;
        if (du1Var.N) {
            return;
        }
        du1 du1VarQ2 = du1Var.q();
        if (um1.d(du1Var.E(), Boolean.TRUE) && ((du1VarQ2 == null || !du1VarQ2.G.e) && (du1VarQ2 == null || !du1VarQ2.G.f))) {
            s15Var.a(du1Var, gn1.b);
        } else if (du1Var.D() && ((du1VarQ2 == null || !du1VarQ2.m()) && (du1VarQ2 == null || !du1VarQ2.n()))) {
            s15Var.a(du1Var, gn1Var);
        }
        if (r52Var.d) {
            return;
        }
        D(null);
    }

    public final void z() {
        kd kdVar = this.w;
        kdVar.v = true;
        if (kdVar.u() && !kdVar.G) {
            kdVar.G = true;
            kdVar.j.post(kdVar.I);
        }
        de deVar = this.x;
        deVar.g = true;
        if (!deVar.i() || deVar.n) {
            return;
        }
        deVar.n = true;
        deVar.i.post(deVar.o);
    }

    /* JADX INFO: renamed from: getAccessibilityManager, reason: merged with bridge method [inline-methods] */
    public bc m14getAccessibilityManager() {
        return this.y;
    }

    public oc getClipboard() {
        return this.L;
    }

    public pc getClipboardManager() {
        return this.K;
    }

    /* JADX INFO: renamed from: getDragAndDropManager, reason: merged with bridge method [inline-methods] */
    public ie m17getDragAndDropManager() {
        return this.m;
    }

    /* JADX INFO: renamed from: getLayoutNodes, reason: merged with bridge method [inline-methods] */
    public sb2 m18getLayoutNodes() {
        return this.s;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}

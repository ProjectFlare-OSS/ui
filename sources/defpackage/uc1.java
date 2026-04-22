package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uc1 implements nc1 {
    public static final tc1 w = new tc1();
    public final wq0 b;
    public final a00 c;
    public final ra4 d;
    public final Resources e;
    public final Rect f;
    public Paint g;
    public int h;
    public int i;
    public long j;
    public boolean k;
    public boolean l;
    public boolean m;
    public int n;
    public int o;
    public float p;
    public boolean q;
    public float r;
    public float s;
    public float t;
    public long u;
    public long v;

    public uc1(wq0 wq0Var) {
        a00 a00Var = new a00();
        zz zzVar = new zz();
        this.b = wq0Var;
        this.c = a00Var;
        ra4 ra4Var = new ra4(wq0Var, a00Var, zzVar);
        this.d = ra4Var;
        this.e = wq0Var.getResources();
        this.f = new Rect();
        wq0Var.addView(ra4Var);
        ra4Var.setClipBounds(null);
        this.j = 0L;
        View.generateViewId();
        this.n = 3;
        this.o = 0;
        this.p = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        long j = s50.b;
        this.u = j;
        this.v = j;
    }

    @Override // defpackage.nc1
    public final float A() {
        return 0.0f;
    }

    @Override // defpackage.nc1
    public final void B() {
        this.d.setTranslationX(0.0f);
    }

    @Override // defpackage.nc1
    public final void C(boolean z) {
        boolean z2 = false;
        this.m = z && !this.l;
        this.k = true;
        if (z && this.l) {
            z2 = true;
        }
        this.d.setClipToOutline(z2);
    }

    @Override // defpackage.nc1
    public final float D() {
        return 0.0f;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.nc1
    public final void E(un0 un0Var, ut1 ut1Var, mc1 mc1Var, eb ebVar) {
        ra4 ra4Var = this.d;
        ViewParent parent = ra4Var.getParent();
        wq0 wq0Var = this.b;
        if (parent == null) {
            wq0Var.addView(ra4Var);
        }
        ra4Var.g = un0Var;
        ra4Var.h = ut1Var;
        ra4Var.i = ebVar;
        ra4Var.j = mc1Var;
        if (ra4Var.isAttachedToWindow()) {
            ra4Var.setVisibility(4);
            ra4Var.setVisibility(0);
            try {
                a00 a00Var = this.c;
                tc1 tc1Var = w;
                kc kcVar = a00Var.a;
                Canvas canvas = kcVar.a;
                kcVar.a = tc1Var;
                wq0Var.a(kcVar, ra4Var, ra4Var.getDrawingTime());
                a00Var.a.a = canvas;
            } catch (ClassCastException unused) {
            }
        }
    }

    @Override // defpackage.nc1
    public final void F(int i) {
        this.o = i;
        O();
    }

    @Override // defpackage.nc1
    public final void G() {
        this.d.setRotation(0.0f);
    }

    @Override // defpackage.nc1
    public final void H(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.v = j;
            this.d.setOutlineSpotShadowColor(wx4.M(j));
        }
    }

    @Override // defpackage.nc1
    public final Matrix I() {
        return this.d.getMatrix();
    }

    @Override // defpackage.nc1
    public final void J(float f) {
        this.d.setCameraDistance(f * this.e.getDisplayMetrics().densityDpi);
    }

    @Override // defpackage.nc1
    public final float K() {
        return this.t;
    }

    @Override // defpackage.nc1
    public final float L() {
        return this.s;
    }

    @Override // defpackage.nc1
    public final int M() {
        return this.n;
    }

    public final void N(int i) {
        ra4 ra4Var = this.d;
        boolean z = true;
        if (i == 1) {
            ra4Var.setLayerType(2, this.g);
        } else {
            Paint paint = this.g;
            if (i == 2) {
                ra4Var.setLayerType(0, paint);
                z = false;
            } else {
                ra4Var.setLayerType(0, paint);
            }
        }
        ra4Var.setCanUseCompositingLayer$ui_graphics(z);
    }

    public final void O() {
        int i = this.o;
        if (i != 1 && this.n == 3) {
            N(i);
        } else {
            N(1);
        }
    }

    @Override // defpackage.nc1
    public final float a() {
        return this.p;
    }

    @Override // defpackage.nc1
    public final float b() {
        return this.r;
    }

    @Override // defpackage.nc1
    public final void c(float f) {
        this.t = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.nc1
    public final void d(Outline outline, long j) {
        ra4 ra4Var = this.d;
        ra4Var.e = outline;
        ra4Var.invalidateOutline();
        if ((this.m || ra4Var.getClipToOutline()) && outline != null) {
            ra4Var.setClipToOutline(true);
            if (this.m) {
                this.m = false;
                this.k = true;
            }
        }
        this.l = outline != null;
    }

    @Override // defpackage.nc1
    public final void e(int i) {
        this.n = i;
        Paint paint = this.g;
        if (paint == null) {
            paint = new Paint();
            this.g = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(ei4.C(i)));
        O();
    }

    @Override // defpackage.nc1
    public final void f() {
        this.b.removeViewInLayout(this.d);
    }

    @Override // defpackage.nc1
    public final void g(int i, long j, int i2) {
        boolean zQ = as4.q(this.j, j);
        ra4 ra4Var = this.d;
        if (zQ) {
            int i3 = this.h;
            if (i3 != i) {
                ra4Var.offsetLeftAndRight(i - i3);
            }
            int i4 = this.i;
            if (i4 != i2) {
                ra4Var.offsetTopAndBottom(i2 - i4);
            }
        } else {
            if (this.m || ra4Var.getClipToOutline()) {
                this.k = true;
            }
            int i5 = (int) (j >> 32);
            int i6 = (int) (4294967295L & j);
            ra4Var.layout(i, i2, i + i5, i2 + i6);
            this.j = j;
            if (this.q) {
                ra4Var.setPivotX(i5 / 2.0f);
                ra4Var.setPivotY(i6 / 2.0f);
            }
        }
        this.h = i;
        this.i = i2;
    }

    @Override // defpackage.nc1
    public final void h(xz xzVar) {
        Rect rect;
        boolean z = this.k;
        ra4 ra4Var = this.d;
        if (z) {
            if ((this.m || ra4Var.getClipToOutline()) && !this.l) {
                rect = this.f;
                rect.left = 0;
                rect.top = 0;
                rect.right = ra4Var.getWidth();
                rect.bottom = ra4Var.getHeight();
            } else {
                rect = null;
            }
            ra4Var.setClipBounds(rect);
        }
        Canvas canvas = lc.a;
        if (((kc) xzVar).a.isHardwareAccelerated()) {
            this.b.a(xzVar, ra4Var, ra4Var.getDrawingTime());
        }
    }

    @Override // defpackage.nc1
    public final int i() {
        return this.o;
    }

    @Override // defpackage.nc1
    public final as4 j() {
        return null;
    }

    @Override // defpackage.nc1
    public final void k(float f) {
        this.s = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.nc1
    public final float l() {
        return 0.0f;
    }

    @Override // defpackage.nc1
    public final float n() {
        return 0.0f;
    }

    @Override // defpackage.nc1
    public final void o(long j) {
        long j2 = 9223372034707292159L & j;
        ra4 ra4Var = this.d;
        if (j2 != 9205357640488583168L) {
            this.q = false;
            ra4Var.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            ra4Var.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                ra4Var.resetPivot();
                return;
            }
            this.q = true;
            ra4Var.setPivotX(((int) (this.j >> 32)) / 2.0f);
            ra4Var.setPivotY(((int) (this.j & 4294967295L)) / 2.0f);
        }
    }

    @Override // defpackage.nc1
    public final long p() {
        return this.u;
    }

    @Override // defpackage.nc1
    public final void q() {
        this.d.setRotationX(0.0f);
    }

    @Override // defpackage.nc1
    public final void r(float f) {
        this.p = f;
        this.d.setAlpha(f);
    }

    @Override // defpackage.nc1
    public final float s() {
        return 0.0f;
    }

    @Override // defpackage.nc1
    public final void t() {
        this.d.setTranslationY(0.0f);
    }

    @Override // defpackage.nc1
    public final void u() {
        this.d.setRotationY(0.0f);
    }

    @Override // defpackage.nc1
    public final long v() {
        return this.v;
    }

    @Override // defpackage.nc1
    public final void w(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.u = j;
            this.d.setOutlineAmbientShadowColor(wx4.M(j));
        }
    }

    @Override // defpackage.nc1
    public final void x() {
        Paint paint = this.g;
        if (paint == null) {
            paint = new Paint();
            this.g = paint;
        }
        paint.setColorFilter(null);
        O();
    }

    @Override // defpackage.nc1
    public final void y(float f) {
        this.r = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.nc1
    public final float z() {
        return this.d.getCameraDistance() / this.e.getDisplayMetrics().densityDpi;
    }
}

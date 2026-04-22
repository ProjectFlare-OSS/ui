package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qc1 implements nc1 {
    public static final AtomicBoolean w = new AtomicBoolean(true);
    public final a00 b;
    public final zz c;
    public final RenderNode d;
    public long e;
    public Paint f;
    public Matrix g;
    public boolean h;
    public long i;
    public int j;
    public int k;
    public float l;
    public boolean m;
    public float n;
    public float o;
    public float p;
    public long q;
    public long r;
    public float s;
    public boolean t;
    public boolean u;
    public boolean v;

    public qc1(ed edVar, a00 a00Var, zz zzVar) {
        this.b = a00Var;
        this.c = zzVar;
        RenderNode renderNodeCreate = RenderNode.create("Compose", edVar);
        this.d = renderNodeCreate;
        this.e = 0L;
        this.i = 0L;
        if (w.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                l53.c(renderNodeCreate, l53.a(renderNodeCreate));
                l53.d(renderNodeCreate, l53.b(renderNodeCreate));
            }
            k53.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        renderNodeCreate.setClipToBounds(false);
        O(0);
        this.j = 0;
        this.k = 3;
        this.l = 1.0f;
        this.n = 1.0f;
        this.o = 1.0f;
        long j = s50.b;
        this.q = j;
        this.r = j;
        this.s = 8.0f;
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
        this.t = z;
        N();
    }

    @Override // defpackage.nc1
    public final float D() {
        return 0.0f;
    }

    @Override // defpackage.nc1
    public final void E(un0 un0Var, ut1 ut1Var, mc1 mc1Var, eb ebVar) {
        Canvas canvasStart = this.d.start(Math.max((int) (this.e >> 32), (int) (this.i >> 32)), Math.max((int) (this.e & 4294967295L), (int) (this.i & 4294967295L)));
        try {
            kc kcVar = this.b.a;
            Canvas canvas = kcVar.a;
            kcVar.a = canvasStart;
            zz zzVar = this.c;
            s15 s15Var = zzVar.c;
            long jO = wx4.O(this.e);
            yz yzVar = ((zz) s15Var.d).b;
            un0 un0Var2 = yzVar.a;
            ut1 ut1Var2 = yzVar.b;
            xz xzVarP = s15Var.p();
            long jR = s15Var.r();
            mc1 mc1Var2 = (mc1) s15Var.c;
            s15Var.A(un0Var);
            s15Var.C(ut1Var);
            s15Var.z(kcVar);
            s15Var.D(jO);
            s15Var.c = mc1Var;
            kcVar.d();
            try {
                ebVar.invoke(zzVar);
                kcVar.i();
                s15Var.A(un0Var2);
                s15Var.C(ut1Var2);
                s15Var.z(xzVarP);
                s15Var.D(jR);
                s15Var.c = mc1Var2;
                kcVar.a = canvas;
            } catch (Throwable th) {
                kcVar.i();
                s15 s15Var2 = zzVar.c;
                s15Var2.A(un0Var2);
                s15Var2.C(ut1Var2);
                s15Var2.z(xzVarP);
                s15Var2.D(jR);
                s15Var2.c = mc1Var2;
                throw th;
            }
        } finally {
            this.d.end(canvasStart);
        }
    }

    @Override // defpackage.nc1
    public final void F(int i) {
        this.j = i;
        P();
    }

    @Override // defpackage.nc1
    public final void G() {
        this.d.setRotation(0.0f);
    }

    @Override // defpackage.nc1
    public final void H(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.r = j;
            l53.d(this.d, wx4.M(j));
        }
    }

    @Override // defpackage.nc1
    public final Matrix I() {
        Matrix matrix = this.g;
        if (matrix == null) {
            matrix = new Matrix();
            this.g = matrix;
        }
        this.d.getMatrix(matrix);
        return matrix;
    }

    @Override // defpackage.nc1
    public final void J(float f) {
        this.s = f;
        this.d.setCameraDistance(-f);
    }

    @Override // defpackage.nc1
    public final float K() {
        return this.p;
    }

    @Override // defpackage.nc1
    public final float L() {
        return this.o;
    }

    @Override // defpackage.nc1
    public final int M() {
        return this.k;
    }

    public final void N() {
        boolean z = this.t;
        boolean z2 = false;
        boolean z3 = z && !this.h;
        if (z && this.h) {
            z2 = true;
        }
        if (z3 != this.u) {
            this.u = z3;
            this.d.setClipToBounds(z3);
        }
        if (z2 != this.v) {
            this.v = z2;
            this.d.setClipToOutline(z2);
        }
    }

    public final void O(int i) {
        RenderNode renderNode = this.d;
        if (i == 1) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.f);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void P() {
        int i = this.j;
        if (i != 1 && this.k == 3) {
            O(i);
        } else {
            O(1);
        }
    }

    @Override // defpackage.nc1
    public final float a() {
        return this.l;
    }

    @Override // defpackage.nc1
    public final float b() {
        return this.n;
    }

    @Override // defpackage.nc1
    public final void c(float f) {
        this.p = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.nc1
    public final void d(Outline outline, long j) {
        this.i = j;
        this.d.setOutline(outline);
        this.h = outline != null;
        N();
    }

    @Override // defpackage.nc1
    public final void e(int i) {
        if (this.k == i) {
            return;
        }
        this.k = i;
        Paint paint = this.f;
        if (paint == null) {
            paint = new Paint();
            this.f = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(ei4.C(i)));
        P();
    }

    @Override // defpackage.nc1
    public final void f() {
        k53.a(this.d);
    }

    @Override // defpackage.nc1
    public final void g(int i, long j, int i2) {
        int i3 = (int) (j >> 32);
        int i4 = (int) (4294967295L & j);
        this.d.setLeftTopRightBottom(i, i2, i + i3, i2 + i4);
        if (as4.q(this.e, j)) {
            return;
        }
        if (this.m) {
            this.d.setPivotX(i3 / 2.0f);
            this.d.setPivotY(i4 / 2.0f);
        }
        this.e = j;
    }

    @Override // defpackage.nc1
    public final void h(xz xzVar) {
        Canvas canvas = lc.a;
        DisplayListCanvas displayListCanvas = ((kc) xzVar).a;
        displayListCanvas.getClass();
        displayListCanvas.drawRenderNode(this.d);
    }

    @Override // defpackage.nc1
    public final int i() {
        return this.j;
    }

    @Override // defpackage.nc1
    public final as4 j() {
        return null;
    }

    @Override // defpackage.nc1
    public final void k(float f) {
        this.o = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.nc1
    public final float l() {
        return 0.0f;
    }

    @Override // defpackage.nc1
    public final boolean m() {
        return this.d.isValid();
    }

    @Override // defpackage.nc1
    public final float n() {
        return 0.0f;
    }

    @Override // defpackage.nc1
    public final void o(long j) {
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            this.m = true;
            this.d.setPivotX(((int) (this.e >> 32)) / 2.0f);
            this.d.setPivotY(((int) (4294967295L & this.e)) / 2.0f);
        } else {
            this.m = false;
            this.d.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            this.d.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }

    @Override // defpackage.nc1
    public final long p() {
        return this.q;
    }

    @Override // defpackage.nc1
    public final void q() {
        this.d.setRotationX(0.0f);
    }

    @Override // defpackage.nc1
    public final void r(float f) {
        this.l = f;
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
        return this.r;
    }

    @Override // defpackage.nc1
    public final void w(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.q = j;
            l53.c(this.d, wx4.M(j));
        }
    }

    @Override // defpackage.nc1
    public final void x() {
        P();
    }

    @Override // defpackage.nc1
    public final void y(float f) {
        this.n = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.nc1
    public final float z() {
        return this.s;
    }
}

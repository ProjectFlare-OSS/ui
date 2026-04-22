package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sc1 implements nc1 {
    public final a00 b;
    public final zz c;
    public final RenderNode d;
    public long e;
    public Paint f;
    public Matrix g;
    public boolean h;
    public float i;
    public int j;
    public float k;
    public float l;
    public float m;
    public long n;
    public long o;
    public float p;
    public boolean q;
    public boolean r;
    public boolean s;
    public int t;

    public sc1() {
        a00 a00Var = new a00();
        zz zzVar = new zz();
        this.b = a00Var;
        this.c = zzVar;
        RenderNode renderNodeD = rc1.d();
        this.d = renderNodeD;
        this.e = 0L;
        renderNodeD.setClipToBounds(false);
        O(renderNodeD, 0);
        this.i = 1.0f;
        this.j = 3;
        this.k = 1.0f;
        this.l = 1.0f;
        long j = s50.b;
        this.n = j;
        this.o = j;
        this.p = 8.0f;
        this.t = 0;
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
        this.q = z;
        N();
    }

    @Override // defpackage.nc1
    public final float D() {
        return 0.0f;
    }

    @Override // defpackage.nc1
    public final void E(un0 un0Var, ut1 ut1Var, mc1 mc1Var, eb ebVar) {
        zz zzVar = this.c;
        RecordingCanvas recordingCanvasBeginRecording = this.d.beginRecording();
        try {
            a00 a00Var = this.b;
            kc kcVar = a00Var.a;
            Canvas canvas = kcVar.a;
            kcVar.a = recordingCanvasBeginRecording;
            s15 s15Var = zzVar.c;
            s15Var.A(un0Var);
            s15Var.C(ut1Var);
            s15Var.c = mc1Var;
            s15Var.D(this.e);
            s15Var.z(kcVar);
            ebVar.invoke(zzVar);
            a00Var.a.a = canvas;
        } finally {
            this.d.endRecording();
        }
    }

    @Override // defpackage.nc1
    public final void F(int i) {
        this.t = i;
        P();
    }

    @Override // defpackage.nc1
    public final void G() {
        this.d.setRotationZ(0.0f);
    }

    @Override // defpackage.nc1
    public final void H(long j) {
        this.o = j;
        this.d.setSpotShadowColor(wx4.M(j));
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
        this.p = f;
        this.d.setCameraDistance(f);
    }

    @Override // defpackage.nc1
    public final float K() {
        return this.m;
    }

    @Override // defpackage.nc1
    public final float L() {
        return this.l;
    }

    @Override // defpackage.nc1
    public final int M() {
        return this.j;
    }

    public final void N() {
        boolean z = this.q;
        boolean z2 = false;
        boolean z3 = z && !this.h;
        if (z && this.h) {
            z2 = true;
        }
        if (z3 != this.r) {
            this.r = z3;
            this.d.setClipToBounds(z3);
        }
        if (z2 != this.s) {
            this.s = z2;
            this.d.setClipToOutline(z2);
        }
    }

    public final void O(RenderNode renderNode, int i) {
        Paint paint = this.f;
        if (i == 1) {
            renderNode.setUseCompositingLayer(true, paint);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void P() {
        int i = this.t;
        if (i != 1 && this.j == 3) {
            O(this.d, i);
        } else {
            O(this.d, 1);
        }
    }

    @Override // defpackage.nc1
    public final float a() {
        return this.i;
    }

    @Override // defpackage.nc1
    public final float b() {
        return this.k;
    }

    @Override // defpackage.nc1
    public final void c(float f) {
        this.m = f;
        this.d.setElevation(f);
    }

    @Override // defpackage.nc1
    public final void d(Outline outline, long j) {
        this.d.setOutline(outline);
        this.h = outline != null;
        N();
    }

    @Override // defpackage.nc1
    public final void e(int i) {
        this.j = i;
        Paint paint = this.f;
        if (paint == null) {
            paint = new Paint();
            this.f = paint;
        }
        paint.setBlendMode(ei4.B(i));
        P();
    }

    @Override // defpackage.nc1
    public final void f() {
        this.d.discardDisplayList();
    }

    @Override // defpackage.nc1
    public final void g(int i, long j, int i2) {
        this.d.setPosition(i, i2, ((int) (j >> 32)) + i, ((int) (4294967295L & j)) + i2);
        this.e = wx4.O(j);
    }

    @Override // defpackage.nc1
    public final void h(xz xzVar) {
        Canvas canvas = lc.a;
        ((kc) xzVar).a.drawRenderNode(this.d);
    }

    @Override // defpackage.nc1
    public final int i() {
        return this.t;
    }

    @Override // defpackage.nc1
    public final as4 j() {
        return null;
    }

    @Override // defpackage.nc1
    public final void k(float f) {
        this.l = f;
        this.d.setScaleY(f);
    }

    @Override // defpackage.nc1
    public final float l() {
        return 0.0f;
    }

    @Override // defpackage.nc1
    public final boolean m() {
        return this.d.hasDisplayList();
    }

    @Override // defpackage.nc1
    public final float n() {
        return 0.0f;
    }

    @Override // defpackage.nc1
    public final void o(long j) {
        long j2 = 9223372034707292159L & j;
        RenderNode renderNode = this.d;
        if (j2 == 9205357640488583168L) {
            renderNode.resetPivot();
        } else {
            renderNode.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            this.d.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }

    @Override // defpackage.nc1
    public final long p() {
        return this.n;
    }

    @Override // defpackage.nc1
    public final void q() {
        this.d.setRotationX(0.0f);
    }

    @Override // defpackage.nc1
    public final void r(float f) {
        this.i = f;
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
        return this.o;
    }

    @Override // defpackage.nc1
    public final void w(long j) {
        this.n = j;
        this.d.setAmbientShadowColor(wx4.M(j));
    }

    @Override // defpackage.nc1
    public final void x() {
        Paint paint = this.f;
        if (paint == null) {
            paint = new Paint();
            this.f = paint;
        }
        paint.setColorFilter(null);
        P();
    }

    @Override // defpackage.nc1
    public final void y(float f) {
        this.k = f;
        this.d.setScaleX(f);
    }

    @Override // defpackage.nc1
    public final float z() {
        return this.p;
    }
}

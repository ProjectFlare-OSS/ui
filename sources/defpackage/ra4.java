package defpackage;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ra4 extends View {
    public static final pa4 k = new pa4(0);
    public final wq0 a;
    public final a00 b;
    public final zz c;
    public boolean d;
    public Outline e;
    public boolean f;
    public un0 g;
    public ut1 h;
    public q81 i;
    public mc1 j;

    public ra4(wq0 wq0Var, a00 a00Var, zz zzVar) {
        super(wq0Var.getContext());
        this.a = wq0Var;
        this.b = a00Var;
        this.c = zzVar;
        setOutlineProvider(k);
        this.f = true;
        this.g = ei4.a;
        this.h = ut1.a;
        nc1.a.getClass();
        this.i = yc.s;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a00 a00Var = this.b;
        kc kcVar = a00Var.a;
        Canvas canvas2 = kcVar.a;
        kcVar.a = canvas;
        un0 un0Var = this.g;
        ut1 ut1Var = this.h;
        float width = getWidth();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32);
        mc1 mc1Var = this.j;
        q81 q81Var = this.i;
        zz zzVar = this.c;
        s15 s15Var = zzVar.c;
        yz yzVar = ((zz) s15Var.d).b;
        un0 un0Var2 = yzVar.a;
        ut1 ut1Var2 = yzVar.b;
        xz xzVarP = s15Var.p();
        s15 s15Var2 = zzVar.c;
        long jR = s15Var2.r();
        mc1 mc1Var2 = (mc1) s15Var2.c;
        s15Var2.A(un0Var);
        s15Var2.C(ut1Var);
        s15Var2.z(kcVar);
        s15Var2.D(jFloatToRawIntBits);
        s15Var2.c = mc1Var;
        kcVar.d();
        try {
            q81Var.invoke(zzVar);
            kcVar.i();
            s15Var2.A(un0Var2);
            s15Var2.C(ut1Var2);
            s15Var2.z(xzVarP);
            s15Var2.D(jR);
            s15Var2.c = mc1Var2;
            a00Var.a.a = canvas2;
            this.d = false;
        } catch (Throwable th) {
            kcVar.i();
            s15Var2.A(un0Var2);
            s15Var2.C(ut1Var2);
            s15Var2.z(xzVarP);
            s15Var2.D(jR);
            s15Var2.c = mc1Var2;
            throw th;
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    public final boolean getCanUseCompositingLayer$ui_graphics() {
        return this.f;
    }

    public final a00 getCanvasHolder() {
        return this.b;
    }

    public final View getOwnerView() {
        return this.a;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.d) {
            return;
        }
        this.d = true;
        super.invalidate();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setCanUseCompositingLayer$ui_graphics(boolean z) {
        if (this.f != z) {
            this.f = z;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z) {
        this.d = z;
    }
}

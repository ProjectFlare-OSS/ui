package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c90 extends View.DragShadowBuilder {
    public final vn0 a;
    public final long b;
    public final q81 c;

    public c90(vn0 vn0Var, long j, q81 q81Var) {
        this.a = vn0Var;
        this.b = j;
        this.c = q81Var;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        zz zzVar = new zz();
        Canvas canvas2 = lc.a;
        kc kcVar = new kc();
        kcVar.a = canvas;
        yz yzVar = zzVar.b;
        un0 un0Var = yzVar.a;
        ut1 ut1Var = yzVar.b;
        xz xzVar = yzVar.c;
        long j = yzVar.d;
        yzVar.a = this.a;
        yzVar.b = ut1.a;
        yzVar.c = kcVar;
        yzVar.d = this.b;
        kcVar.d();
        this.c.invoke(zzVar);
        kcVar.i();
        yzVar.a = un0Var;
        yzVar.b = ut1Var;
        yzVar.c = xzVar;
        yzVar.d = j;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        long j = this.b;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        vn0 vn0Var = this.a;
        point.set(vn0Var.F(fIntBitsToFloat / vn0Var.d()), vn0Var.F(Float.intBitsToFloat((int) (j & 4294967295L)) / vn0Var.d()));
        point2.set(point.x / 2, point.y / 2);
    }
}

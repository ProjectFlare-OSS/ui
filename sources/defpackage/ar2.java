package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ar2 extends es1 {
    public final PointF i;
    public final float[] j;
    public final float[] k;
    public final PathMeasure l;
    public zq2 m;

    public ar2(ArrayList arrayList) {
        super(arrayList);
        this.i = new PointF();
        this.j = new float[2];
        this.k = new float[2];
        this.l = new PathMeasure();
    }

    @Override // defpackage.or
    public final Object f(ds1 ds1Var, float f) {
        float f2;
        zq2 zq2Var = (zq2) ds1Var;
        Path path = zq2Var.q;
        xg0 xg0Var = this.e;
        if (xg0Var == null || ds1Var.h == null) {
            f2 = f;
        } else {
            f2 = f;
            PointF pointF = (PointF) xg0Var.J(zq2Var.g, zq2Var.h.floatValue(), (PointF) zq2Var.b, (PointF) zq2Var.c, d(), f2, this.d);
            if (pointF != null) {
                return pointF;
            }
        }
        if (path == null) {
            return (PointF) ds1Var.b;
        }
        zq2 zq2Var2 = this.m;
        PathMeasure pathMeasure = this.l;
        if (zq2Var2 != zq2Var) {
            pathMeasure.setPath(path, false);
            this.m = zq2Var;
        }
        float length = pathMeasure.getLength();
        float f3 = f2 * length;
        float[] fArr = this.j;
        float[] fArr2 = this.k;
        pathMeasure.getPosTan(f3, fArr, fArr2);
        float f4 = fArr[0];
        float f5 = fArr[1];
        PointF pointF2 = this.i;
        pointF2.set(f4, f5);
        if (f3 < 0.0f) {
            pointF2.offset(fArr2[0] * f3, fArr2[1] * f3);
            return pointF2;
        }
        if (f3 > length) {
            float f6 = f3 - length;
            pointF2.offset(fArr2[0] * f6, fArr2[1] * f6);
        }
        return pointF2;
    }
}

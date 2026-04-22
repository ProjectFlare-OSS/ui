package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dc1 extends es1 {
    public final /* synthetic */ int i;
    public final Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc1(int i, List list) {
        super(list);
        this.i = i;
        switch (i) {
            case 1:
                super(list);
                this.j = new PointF();
                break;
            case 2:
                super(list);
                this.j = new ed3();
                break;
            default:
                int iMax = 0;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    cc1 cc1Var = (cc1) ((ds1) list.get(i2)).b;
                    if (cc1Var != null) {
                        iMax = Math.max(iMax, cc1Var.b.length);
                    }
                }
                this.j = new cc1(new float[iMax], new int[iMax]);
                break;
        }
    }

    @Override // defpackage.or
    public final Object f(ds1 ds1Var, float f) {
        Object obj;
        float f2;
        int i = this.i;
        Object obj2 = this.j;
        switch (i) {
            case 0:
                cc1 cc1Var = (cc1) obj2;
                cc1 cc1Var2 = (cc1) ds1Var.b;
                cc1 cc1Var3 = (cc1) ds1Var.c;
                int[] iArr = cc1Var.b;
                float[] fArr = cc1Var.a;
                boolean zEquals = cc1Var2.equals(cc1Var3);
                int[] iArr2 = cc1Var2.b;
                if (zEquals || f <= 0.0f) {
                    cc1Var.a(cc1Var2);
                } else if (f >= 1.0f) {
                    cc1Var.a(cc1Var3);
                } else {
                    int length = iArr2.length;
                    int[] iArr3 = cc1Var3.b;
                    if (length != iArr3.length) {
                        StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
                        sb.append(iArr2.length);
                        sb.append(" vs ");
                        xw.l(pk4.n(sb, iArr3.length, ")"));
                        return null;
                    }
                    for (int i2 = 0; i2 < iArr2.length; i2++) {
                        fArr[i2] = r92.f(cc1Var2.a[i2], cc1Var3.a[i2], f);
                        iArr[i2] = y25.l(iArr2[i2], f, iArr3[i2]);
                    }
                    for (int length2 = iArr2.length; length2 < fArr.length; length2++) {
                        fArr[length2] = fArr[iArr2.length - 1];
                        iArr[length2] = iArr[iArr2.length - 1];
                    }
                }
                return cc1Var;
            case 1:
                return l(ds1Var, f, f, f);
            default:
                ed3 ed3Var = (ed3) obj2;
                Object obj3 = ds1Var.b;
                if (obj3 == null || (obj = ds1Var.c) == null) {
                    xw.p("Missing values for keyframe.");
                    return null;
                }
                ed3 ed3Var2 = (ed3) obj3;
                ed3 ed3Var3 = (ed3) obj;
                xg0 xg0Var = this.e;
                if (xg0Var != null) {
                    f2 = f;
                    ed3 ed3Var4 = (ed3) xg0Var.J(ds1Var.g, ds1Var.h.floatValue(), ed3Var2, ed3Var3, f2, d(), this.d);
                    if (ed3Var4 != null) {
                        return ed3Var4;
                    }
                } else {
                    f2 = f;
                }
                float f3 = r92.f(ed3Var2.a, ed3Var3.a, f2);
                float f4 = r92.f(ed3Var2.b, ed3Var3.b, f2);
                ed3Var.a = f3;
                ed3Var.b = f4;
                return ed3Var;
        }
    }

    @Override // defpackage.or
    public /* bridge */ /* synthetic */ Object g(ds1 ds1Var, float f, float f2, float f3) {
        switch (this.i) {
            case 1:
                return l(ds1Var, f, f2, f3);
            default:
                return super.g(ds1Var, f, f2, f3);
        }
    }

    public PointF l(ds1 ds1Var, float f, float f2, float f3) {
        Object obj;
        PointF pointF;
        PointF pointF2 = (PointF) this.j;
        Object obj2 = ds1Var.b;
        if (obj2 == null || (obj = ds1Var.c) == null) {
            xw.p("Missing values for keyframe.");
            return null;
        }
        PointF pointF3 = (PointF) obj2;
        PointF pointF4 = (PointF) obj;
        xg0 xg0Var = this.e;
        if (xg0Var != null && (pointF = (PointF) xg0Var.J(ds1Var.g, ds1Var.h.floatValue(), pointF3, pointF4, f, d(), this.d)) != null) {
            return pointF;
        }
        float f4 = pointF3.x;
        float fD = nm4.d(pointF4.x, f4, f2, f4);
        float f5 = pointF3.y;
        pointF2.set(fD, nm4.d(pointF4.y, f5, f3, f5));
        return pointF2;
    }
}

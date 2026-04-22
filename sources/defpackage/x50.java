package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x50 extends es1 {
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x50(int i, List list) {
        super(list);
        this.i = i;
    }

    @Override // defpackage.or
    public final Object f(ds1 ds1Var, float f) {
        int i;
        int iIntValue;
        Integer num;
        Object obj;
        switch (this.i) {
            case 0:
                return Integer.valueOf(l(ds1Var, f));
            case 1:
                Object obj2 = ds1Var.b;
                if (obj2 == null) {
                    xw.p("Missing values for keyframe.");
                    return null;
                }
                Object obj3 = ds1Var.c;
                if (obj3 == null) {
                    if (ds1Var.k == 784923401) {
                        ds1Var.k = ((Integer) obj2).intValue();
                    }
                    i = ds1Var.k;
                } else {
                    if (ds1Var.l == 784923401) {
                        ds1Var.l = ((Integer) obj3).intValue();
                    }
                    i = ds1Var.l;
                }
                int i2 = i;
                xg0 xg0Var = this.e;
                if (xg0Var == null || (num = (Integer) xg0Var.J(ds1Var.g, ds1Var.h.floatValue(), (Integer) obj2, Integer.valueOf(i2), f, d(), this.d)) == null) {
                    if (ds1Var.k == 784923401) {
                        ds1Var.k = ((Integer) obj2).intValue();
                    }
                    int i3 = ds1Var.k;
                    PointF pointF = r92.a;
                    iIntValue = (int) ((f * (i2 - i3)) + i3);
                } else {
                    iIntValue = num.intValue();
                }
                return Integer.valueOf(iIntValue);
            default:
                Object obj4 = ds1Var.b;
                xg0 xg0Var2 = this.e;
                if (xg0Var2 == null) {
                    return (f != 1.0f || (obj = ds1Var.c) == null) ? (eq0) obj4 : (eq0) obj;
                }
                float f2 = ds1Var.g;
                Float f3 = ds1Var.h;
                float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
                eq0 eq0Var = (eq0) obj4;
                Object obj5 = ds1Var.c;
                return (eq0) xg0Var2.J(f2, fFloatValue, eq0Var, obj5 == null ? eq0Var : (eq0) obj5, f, c(), this.d);
        }
    }

    public int l(ds1 ds1Var, float f) {
        float f2;
        Float f3;
        Object obj = ds1Var.b;
        Object obj2 = ds1Var.b;
        if (obj == null || ds1Var.c == null) {
            xw.p("Missing values for keyframe.");
            return 0;
        }
        xg0 xg0Var = this.e;
        if (xg0Var == null || (f3 = ds1Var.h) == null) {
            f2 = f;
        } else {
            f2 = f;
            Integer num = (Integer) xg0Var.J(ds1Var.g, f3.floatValue(), (Integer) obj2, (Integer) ds1Var.c, f2, d(), this.d);
            if (num != null) {
                return num.intValue();
            }
        }
        return y25.l(((Integer) obj2).intValue(), r92.b(f2, 0.0f, 1.0f), ((Integer) ds1Var.c).intValue());
    }
}

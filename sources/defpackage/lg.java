package defpackage;

import android.view.animation.Interpolator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lg {
    public static final xg0 a = xg0.M("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa", "rx", "ry");
    public static final xg0 b = xg0.M("k");

    public static void a(dg dgVar, f12 f12Var) {
        Float fValueOf = Float.valueOf(0.0f);
        List list = (List) dgVar.b;
        if (list.isEmpty()) {
            list.add(new ds1(f12Var, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(f12Var.m)));
        } else if (((ds1) list.get(0)).b == null) {
            list.set(0, new ds1(f12Var, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(f12Var.m)));
        }
    }

    public static boolean b(dg dgVar) {
        if (dgVar != null) {
            return dgVar.i() && ((Float) ((ds1) ((List) dgVar.b).get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.kg c(defpackage.rq1 r27, defpackage.f12 r28) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg.c(rq1, f12):kg");
    }
}

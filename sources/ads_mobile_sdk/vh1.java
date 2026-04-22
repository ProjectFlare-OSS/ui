package ads_mobile_sdk;

import android.content.Context;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vh1 {
    public final Context a;
    public final defpackage.kf0 b;
    public final x c;

    public vh1(Context context, defpackage.kf0 kf0Var, x xVar) {
        context.getClass();
        kf0Var.getClass();
        xVar.getClass();
        this.a = context;
        this.b = kf0Var;
        this.c = xVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.y44 a(ads_mobile_sdk.bs0 r10) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.vh1.a(ads_mobile_sdk.bs0):y44");
    }

    public static Object a(bs0 bs0Var, String str, String str2, defpackage.ee0 ee0Var) throws Throwable {
        defpackage.fq1 fq1Var = new defpackage.fq1();
        fq1Var.w("action", str2);
        fq1Var.w("message", str);
        Object objA = bs0Var.a(fq1Var, "onError", ee0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    public static Object a(bs0 bs0Var, int i, int i2, int i3, int i4, hj1 hj1Var) throws Throwable {
        defpackage.fq1 fq1Var = new defpackage.fq1();
        fq1Var.u(new Integer(i), "x");
        fq1Var.u(new Integer(i2), "y");
        fq1Var.u(new Integer(i3), "width");
        fq1Var.u(new Integer(i4), "height");
        Object objA = bs0Var.a(fq1Var, "onSizeChanged", hj1Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }

    public static Object a(bs0 bs0Var, String str, defpackage.ge0 ge0Var) throws Throwable {
        defpackage.fq1 fq1Var = new defpackage.fq1();
        fq1Var.w("state", str);
        Object objA = bs0Var.a(fq1Var, "onStateChanged", ge0Var);
        return objA == defpackage.lf0.a ? objA : y44.a;
    }
}

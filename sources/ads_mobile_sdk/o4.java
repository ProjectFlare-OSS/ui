package ads_mobile_sdk;

import defpackage.xw;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o4 {
    public final l12 a;
    public final l12 b;
    public final boolean c;
    public final cx d;
    public final fx0 e;

    public o4(cx cxVar, fx0 fx0Var, l12 l12Var, l12 l12Var2, boolean z) {
        this.d = cxVar;
        this.e = fx0Var;
        this.a = l12Var;
        if (l12Var2 == null) {
            this.b = l12.d;
        } else {
            this.b = l12Var2;
        }
        this.c = z;
    }

    public static o4 a(cx cxVar, fx0 fx0Var, l12 l12Var, l12 l12Var2, boolean z) {
        if (cxVar == null) {
            xw.l("CreativeType is null");
            return null;
        }
        if (fx0Var == null) {
            xw.l("ImpressionType is null");
            return null;
        }
        if (l12Var == null) {
            xw.l("Impression owner is null");
            return null;
        }
        if (l12Var == l12.d) {
            xw.l("Impression owner is none");
            return null;
        }
        if (cxVar == cx.b && l12Var == l12.b) {
            xw.l("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
            return null;
        }
        if (fx0Var != fx0.b || l12Var != l12.b) {
            return new o4(cxVar, fx0Var, l12Var, l12Var2, z);
        }
        xw.l("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        return null;
    }
}

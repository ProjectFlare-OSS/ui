package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v13 implements gm1 {
    public final q13 a;
    public final ArrayList b;
    public final int c;
    public final oe d;
    public final s53 e;
    public final int f;
    public final int g;
    public final int h;
    public int i;

    public v13(q13 q13Var, ArrayList arrayList, int i, oe oeVar, s53 s53Var, int i2, int i3, int i4) {
        s53Var.getClass();
        this.a = q13Var;
        this.b = arrayList;
        this.c = i;
        this.d = oeVar;
        this.e = s53Var;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public static v13 a(v13 v13Var, int i, oe oeVar, s53 s53Var, int i2) {
        if ((i2 & 1) != 0) {
            i = v13Var.c;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            oeVar = v13Var.d;
        }
        oe oeVar2 = oeVar;
        if ((i2 & 4) != 0) {
            s53Var = v13Var.e;
        }
        s53 s53Var2 = s53Var;
        int i4 = v13Var.f;
        int i5 = v13Var.g;
        int i6 = v13Var.h;
        s53Var2.getClass();
        return new v13(v13Var.a, v13Var.b, i3, oeVar2, s53Var2, i4, i5, i6);
    }

    public final a73 b(s53 s53Var) {
        s53Var.getClass();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = this.c;
        if (i >= size) {
            xw.p("Check failed.");
            return null;
        }
        this.i++;
        oe oeVar = this.d;
        if (oeVar != null) {
            ux0 ux0Var = (ux0) oeVar.c;
            ih1 ih1Var = s53Var.a;
            ux0Var.getClass();
            ih1Var.getClass();
            ih1 ih1Var2 = ux0Var.b.h;
            if (ih1Var.e != ih1Var2.e || !um1.d(ih1Var.d, ih1Var2.d)) {
                ms1.k(arrayList.get(i - 1), " must retain the same host and port", "network interceptor ");
                return null;
            }
            if (this.i != 1) {
                ms1.k(arrayList.get(i - 1), " must call proceed() exactly once", "network interceptor ");
                return null;
            }
        }
        int i2 = i + 1;
        v13 v13VarA = a(this, i2, null, s53Var, 58);
        hm1 hm1Var = (hm1) arrayList.get(i);
        a73 a73VarIntercept = hm1Var.intercept(v13VarA);
        if (a73VarIntercept == null) {
            throw new NullPointerException("interceptor " + hm1Var + " returned null");
        }
        if (oeVar != null && i2 < arrayList.size() && v13VarA.i != 1) {
            ms1.k(hm1Var, " must call proceed() exactly once", "network interceptor ");
            return null;
        }
        if (a73VarIntercept.g != null) {
            return a73VarIntercept;
        }
        ms1.k(hm1Var, " returned a response with no body", "interceptor ");
        return null;
    }
}

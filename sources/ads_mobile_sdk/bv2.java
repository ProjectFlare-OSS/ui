package ads_mobile_sdk;

import defpackage.ep0;
import defpackage.fz4;
import defpackage.j41;
import defpackage.vj4;
import defpackage.wj4;
import defpackage.wx4;
import defpackage.xk4;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bv2 {
    public final xk4 a;
    public final xk4 b;
    public final xk4 c;
    public final ExecutorService d;
    public final n33 e;
    public final y5 f;

    public bv2(xk4 xk4Var, xk4 xk4Var2, xk4 xk4Var3, j5 j5Var, ExecutorService executorService, n33 n33Var) {
        this.a = xk4Var;
        this.b = xk4Var2;
        this.c = xk4Var3;
        this.d = executorService;
        this.e = n33Var;
        this.f = j5Var.z();
    }

    public final j41 a(y5 y5Var, boolean z) {
        j41 j41VarA = a(y5Var);
        if (!z || y5Var == this.f) {
            return j41VarA;
        }
        j41 j41VarS = j41.s(j41VarA);
        vj4 vj4Var = new vj4(0);
        ep0 ep0Var = ep0.a;
        return wx4.R(j41VarS.r(Throwable.class, vj4Var, ep0Var), new av2(this), ep0Var);
    }

    public final fz4 b(y5 y5Var) {
        int iOrdinal = y5Var.ordinal();
        if (iOrdinal == 1) {
            return (fz4) this.a.get();
        }
        if (iOrdinal == 2) {
            return (fz4) this.b.get();
        }
        if (iOrdinal == 3) {
            return (fz4) this.c.get();
        }
        defpackage.m23.h();
        return null;
    }

    public final j41 a(y5 y5Var) {
        return wx4.R(j41.s(wx4.K(new defpackage.pa0(3, this, y5Var), this.d)), new wj4(), ep0.a);
    }

    public static /* synthetic */ fz4 a(Throwable th) {
        return null;
    }

    public static /* synthetic */ fz4 a(fz4 fz4Var, Void r1) {
        return fz4Var;
    }
}

package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n05 extends b05 {
    public final kv b;
    public final hx3 c;
    public final ul5 d;

    public n05(int i, kv kvVar, hx3 hx3Var, ul5 ul5Var) {
        super(i);
        this.c = hx3Var;
        this.b = kvVar;
        this.d = ul5Var;
        if (i == 2 && kvVar.c) {
            xw.l("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // defpackage.s05
    public final void a(Status status) {
        this.d.getClass();
        this.c.b(jw.n(status));
    }

    @Override // defpackage.s05
    public final void b(Exception exc) {
        this.c.b(exc);
    }

    @Override // defpackage.s05
    public final void c(xz4 xz4Var) throws DeadObjectException {
        hx3 hx3Var = this.c;
        try {
            kv kvVar = this.b;
            ((a53) ((kv) kvVar.e).d).accept(xz4Var.b, hx3Var);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(s05.e(e2));
        } catch (RuntimeException e3) {
            hx3Var.b(e3);
        }
    }

    @Override // defpackage.s05
    public final void d(dx0 dx0Var, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = dx0Var.b;
        hx3 hx3Var = this.c;
        map.put(hx3Var, boolValueOf);
        hx3Var.a.k(new ps3(16, dx0Var, hx3Var, false));
    }

    @Override // defpackage.b05
    public final boolean f(xz4 xz4Var) {
        return this.b.c;
    }

    @Override // defpackage.b05
    public final fz0[] g(xz4 xz4Var) {
        return (fz0[]) this.b.d;
    }
}

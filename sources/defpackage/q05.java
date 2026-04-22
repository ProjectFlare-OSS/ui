package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q05 extends b05 {
    public final hx3 b;

    public q05(hx3 hx3Var) {
        super(4);
        this.b = hx3Var;
    }

    @Override // defpackage.s05
    public final void a(Status status) {
        this.b.b(new kh(status));
    }

    @Override // defpackage.s05
    public final void b(Exception exc) {
        this.b.b(exc);
    }

    @Override // defpackage.s05
    public final void c(xz4 xz4Var) throws DeadObjectException {
        try {
            h(xz4Var);
        } catch (DeadObjectException e) {
            a(s05.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(s05.e(e2));
        } catch (RuntimeException e3) {
            this.b.b(e3);
        }
    }

    @Override // defpackage.s05
    public final /* bridge */ /* synthetic */ void d(dx0 dx0Var, boolean z) {
    }

    @Override // defpackage.b05
    public final boolean f(xz4 xz4Var) {
        if (xz4Var.f.get(null) == null) {
            return false;
        }
        ki4.p();
        return false;
    }

    @Override // defpackage.b05
    public final fz0[] g(xz4 xz4Var) {
        if (xz4Var.f.get(null) == null) {
            return null;
        }
        ki4.p();
        return null;
    }

    public final void h(xz4 xz4Var) {
        if (xz4Var.f.remove(null) == null) {
            this.b.c(Boolean.FALSE);
        } else {
            ki4.p();
        }
    }
}

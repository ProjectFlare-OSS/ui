package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class l05 extends s05 {
    public final q15 b;

    public l05(int i, q15 q15Var) {
        super(i);
        this.b = q15Var;
    }

    @Override // defpackage.s05
    public final void a(Status status) {
        try {
            this.b.a0(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // defpackage.s05
    public final void b(Exception exc) {
        try {
            this.b.a0(new Status(10, s82.y(exc.getClass().getSimpleName(), ": ", exc.getLocalizedMessage()), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // defpackage.s05
    public final void c(xz4 xz4Var) throws DeadObjectException {
        try {
            q15 q15Var = this.b;
            gh ghVar = xz4Var.b;
            q15Var.getClass();
            try {
                q15Var.Z(ghVar);
            } catch (DeadObjectException e) {
                q15Var.a0(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                q15Var.a0(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }

    @Override // defpackage.s05
    public final void d(dx0 dx0Var, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = dx0Var.a;
        q15 q15Var = this.b;
        map.put(q15Var, boolValueOf);
        q15Var.U(new sz4(dx0Var, q15Var));
    }
}

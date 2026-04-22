package ads_mobile_sdk;

import defpackage.dk4;
import defpackage.lr4;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 implements lr4 {
    public final Map a;
    public final dk4 b;
    public final o23 c;
    public final long d;

    public p0(dk4 dk4Var, Map map, j5 j5Var, n33 n33Var) {
        this.a = map;
        this.b = dk4Var;
        this.c = n33Var.a(zg0.EVENT_ID_AD_ATTEST_SIGNALS_TASK);
        this.d = j5Var.B();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ib ibVar;
        try {
            try {
                this.c.b();
                defpackage.my1 my1Var = (defpackage.my1) this.a.get("gs");
                if (my1Var != null && (ibVar = (ib) my1Var.get(this.d, TimeUnit.MILLISECONDS)) != null) {
                    synchronized (this.b) {
                        dk4 dk4Var = this.b;
                        ac acVarQ = ibVar.q();
                        dk4Var.b();
                        ib ibVar2 = (ib) dk4Var.b;
                        ibVar2.getClass();
                        acVarQ.getClass();
                        ibVar2.rawAdAttestationSignal_ = acVarQ;
                        ibVar2.bitField3_ |= 64;
                        dk4 dk4Var2 = this.b;
                        long jO = ibVar.o();
                        dk4Var2.b();
                        ib ibVar3 = (ib) dk4Var2.b;
                        ibVar3.bitField1_ |= 1048576;
                        ibVar3.gmscoreVersionSignal_ = jO;
                    }
                }
                return null;
            } finally {
                this.c.a();
            }
        } catch (ClassCastException | InterruptedException | ExecutionException | TimeoutException e) {
            this.c.a(e);
            return null;
        }
    }
}

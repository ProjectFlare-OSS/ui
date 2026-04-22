package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cn0 implements qo3 {
    public final bn0 a;
    public qo3 b;

    public cn0(bn0 bn0Var) {
        this.a = bn0Var;
    }

    @Override // defpackage.qo3
    public final boolean a() {
        return true;
    }

    @Override // defpackage.qo3
    public final boolean b(SSLSocket sSLSocket) {
        return this.a.b(sSLSocket);
    }

    @Override // defpackage.qo3
    public final String c(SSLSocket sSLSocket) {
        qo3 qo3VarE = e(sSLSocket);
        if (qo3VarE != null) {
            return qo3VarE.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.qo3
    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        qo3 qo3VarE = e(sSLSocket);
        if (qo3VarE != null) {
            qo3VarE.d(sSLSocket, str, list);
        }
    }

    public final synchronized qo3 e(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.b(sSLSocket)) {
                this.b = this.a.c(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }
}

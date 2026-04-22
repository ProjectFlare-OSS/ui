package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dg1 implements dm3 {
    public final r61 a;
    public boolean b;
    public final /* synthetic */ ig1 c;

    public dg1(ig1 ig1Var) {
        this.c = ig1Var;
        this.a = new r61(ig1Var.d.j());
    }

    @Override // defpackage.dm3
    public final void A(ex exVar, long j) {
        ox oxVar = this.c.d;
        if (this.b) {
            xw.p("closed");
        } else {
            if (j == 0) {
                return;
            }
            oxVar.B(j);
            oxVar.x("\r\n");
            oxVar.A(exVar, j);
            oxVar.x("\r\n");
        }
    }

    @Override // defpackage.dm3, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.c.d.x("0\r\n\r\n");
        r61 r61Var = this.a;
        h04 h04Var = r61Var.e;
        r61Var.e = h04.d;
        h04Var.a();
        h04Var.b();
        this.c.e = 3;
    }

    @Override // defpackage.dm3, java.io.Flushable
    public final synchronized void flush() {
        if (this.b) {
            return;
        }
        this.c.d.flush();
    }

    @Override // defpackage.dm3
    public final h04 j() {
        return this.a;
    }
}

package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eg1 extends cg1 {
    public final ih1 d;
    public long e;
    public boolean f;
    public final /* synthetic */ ig1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg1(ig1 ig1Var, ih1 ih1Var) {
        super(ig1Var);
        ih1Var.getClass();
        this.g = ig1Var;
        this.d = ih1Var;
        this.e = -1L;
        this.f = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (r9.f == false) goto L25;
     */
    @Override // defpackage.cg1, defpackage.ap3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long J(defpackage.ex r10, long r11) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg1.J(ex, long):long");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zS;
        if (this.b) {
            return;
        }
        if (this.f) {
            byte[] bArr = k74.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zS = k74.s(this, 100);
            } catch (IOException unused) {
                zS = false;
            }
            if (!zS) {
                this.g.b.k();
                b();
            }
        }
        this.b = true;
    }
}

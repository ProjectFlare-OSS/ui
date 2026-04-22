package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qr5 implements Runnable {
    public final long a;
    public final long b;
    public final /* synthetic */ ol5 c;

    public qr5(ol5 ol5Var, long j, long j2) {
        Objects.requireNonNull(ol5Var);
        this.c = ol5Var;
        this.a = j;
        this.b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ci5 ci5Var = ((ji5) ((cs5) this.c.b).b).g;
        ji5.l(ci5Var);
        ci5Var.y(new wz4(13, this));
    }
}

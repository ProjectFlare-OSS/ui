package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oh2 extends c73 {
    public final c73 b;
    public final m13 c;
    public IOException d;

    public oh2(c73 c73Var) {
        this.b = c73Var;
        this.c = new m13(new nh2(this, c73Var.h()));
    }

    @Override // defpackage.c73, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // defpackage.c73
    public final long d() {
        return this.b.d();
    }

    @Override // defpackage.c73
    public final e72 e() {
        return this.b.e();
    }

    @Override // defpackage.c73
    public final px h() {
        return this.c;
    }
}

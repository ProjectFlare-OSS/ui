package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ov0 {
    public int a = 1;
    public final o92 b;
    public o92 c;
    public o92 d;
    public int e;
    public int f;

    public ov0(o92 o92Var) {
        this.b = o92Var;
        this.c = o92Var;
    }

    public final void a() {
        this.a = 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean b() {
        m92 m92VarB = this.c.b.b();
        int iA = m92VarB.a(6);
        return !(iA == 0 || ((ByteBuffer) m92VarB.d).get(iA + m92VarB.a) == 0) || this.e == 65039;
    }
}

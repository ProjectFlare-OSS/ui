package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pn3 implements x90, Iterable, zq1 {
    public final on3 a;
    public final int b;
    public final int c;

    public pn3(on3 on3Var, int i, int i2) {
        this.a = on3Var;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pn3)) {
            return false;
        }
        pn3 pn3Var = (pn3) obj;
        return pn3Var.b == this.b && pn3Var.c == this.c && pn3Var.a == this.a;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        on3 on3Var = this.a;
        if (on3Var.h != this.c) {
            qn3.e();
        }
        int i = this.b;
        on3Var.o(i);
        return new zc1(on3Var, i + 1, on3Var.a[(i * 5) + 3] + i);
    }
}

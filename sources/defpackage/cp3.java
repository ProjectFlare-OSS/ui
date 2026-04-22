package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cp3 implements x90, Iterable, zq1 {
    public final on3 a;
    public final int b;
    public final w43 c;

    public cp3(on3 on3Var, int i, ad1 ad1Var, w43 w43Var) {
        this.a = on3Var;
        this.b = i;
        this.c = w43Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cp3)) {
            return false;
        }
        cp3 cp3Var = (cp3) obj;
        return cp3Var.b == this.b && cp3Var.a == this.a && cp3Var.c.equals(this.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.a.hashCode() + (this.b * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new bp3(this.a, this.b, null, this.c);
    }
}

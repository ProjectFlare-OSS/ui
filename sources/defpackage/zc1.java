package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zc1 implements Iterator, zq1 {
    public final on3 a;
    public final int b;
    public int c;
    public final int d;

    public zc1(on3 on3Var, int i, int i2) {
        this.a = on3Var;
        this.b = i2;
        this.c = i;
        this.d = on3Var.h;
        if (on3Var.g) {
            qn3.e();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        on3 on3Var = this.a;
        int i = on3Var.h;
        int i2 = this.d;
        if (i != i2) {
            qn3.e();
        }
        int i3 = this.c;
        this.c = on3Var.a[(i3 * 5) + 3] + i3;
        return new pn3(on3Var, i3, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

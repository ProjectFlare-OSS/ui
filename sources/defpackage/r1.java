package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r1 extends s1 implements RandomAccess {
    public final s1 a;
    public final int b;
    public final int c;

    public r1(s1 s1Var, int i, int i2) {
        this.a = s1Var;
        this.b = i;
        qg0.m(i, i2, s1Var.a());
        this.c = i2 - i;
    }

    @Override // defpackage.g0
    public final int a() {
        return this.c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.c;
        if (i < 0 || i >= i2) {
            ki4.o(pk4.j(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.a.get(this.b + i);
    }

    @Override // defpackage.s1, java.util.List
    public final List subList(int i, int i2) {
        qg0.m(i, i2, this.c);
        int i3 = this.b;
        return new r1(this.a, i + i3, i3 + i2);
    }
}

package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pj1 extends s1 {
    public final c2 a;
    public final int b;
    public final int c;

    public pj1(c2 c2Var, int i, int i2) {
        this.a = c2Var;
        this.b = i;
        as4.j(i, i2, c2Var.size());
        this.c = i2 - i;
    }

    @Override // defpackage.g0
    public final int a() {
        return this.c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        as4.h(i, this.c);
        return this.a.get(this.b + i);
    }

    @Override // defpackage.s1, java.util.List
    public final List subList(int i, int i2) {
        as4.j(i, i2, this.c);
        int i3 = this.b;
        return new pj1(this.a, i + i3, i3 + i2);
    }
}

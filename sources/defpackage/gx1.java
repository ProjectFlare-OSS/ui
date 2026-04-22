package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gx1 implements Iterator {
    public ix1 a;
    public ix1 b = null;
    public int c;
    public final /* synthetic */ jx1 d;
    public final /* synthetic */ int e;

    public gx1(jx1 jx1Var, int i) {
        this.e = i;
        this.d = jx1Var;
        this.a = jx1Var.f.d;
        this.c = jx1Var.e;
    }

    public final Object b() {
        return c();
    }

    public final ix1 c() {
        ix1 ix1Var = this.a;
        jx1 jx1Var = this.d;
        if (ix1Var == jx1Var.f) {
            tk3.h();
            return null;
        }
        if (jx1Var.e != this.c) {
            y2.c();
            return null;
        }
        this.a = ix1Var.d;
        this.b = ix1Var;
        return ix1Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a != this.d.f;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.e) {
            case 1:
                return c().f;
            default:
                return b();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        ix1 ix1Var = this.b;
        if (ix1Var == null) {
            ki4.i();
            return;
        }
        jx1 jx1Var = this.d;
        jx1Var.c(ix1Var, true);
        this.b = null;
        this.c = jx1Var.e;
    }
}

package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h01 implements Iterator, zq1 {
    public final Iterator a;
    public int b = -1;
    public Object c;
    public final /* synthetic */ i01 d;

    public h01(i01 i01Var) {
        this.d = i01Var;
        this.a = ((Iterable) ((r50) i01Var.c).b).iterator();
    }

    public final void b() {
        Object next;
        do {
            Iterator it = this.a;
            if (!it.hasNext()) {
                this.b = 0;
                return;
            }
            next = it.next();
        } while (!((Boolean) this.d.b.invoke(next)).booleanValue());
        this.c = next;
        this.b = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b == -1) {
            b();
        }
        return this.b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b == -1) {
            b();
        }
        if (this.b == 0) {
            tk3.h();
            return null;
        }
        Object obj = this.c;
        this.c = null;
        this.b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

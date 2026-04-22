package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dw2 implements Iterator {
    public final /* synthetic */ int a = 1;
    public final Iterator b;
    public final Iterator c;

    public dw2(a35 a35Var, Iterator it, Iterator it2) {
        this.b = it;
        this.c = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                return this.b.hasNext() || this.c.hasNext();
            default:
                if (this.b.hasNext()) {
                    return true;
                }
                return this.c.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.a;
        Iterator it = this.c;
        Iterator it2 = this.b;
        switch (i) {
            case 0:
                return it2.hasNext() ? it2.next() : it.next();
            default:
                if (it2.hasNext()) {
                    return new m45(((Integer) it2.next()).toString());
                }
                if (it.hasNext()) {
                    return new m45((String) it.next());
                }
                tk3.h();
                return null;
        }
    }

    public dw2(Iterator it, Iterator it2) {
        this.b = it;
        this.c = it2;
    }
}

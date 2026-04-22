package ads_mobile_sdk;

import defpackage.xw;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lw2 implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ nw2 d;

    public lw2(nw2 nw2Var) {
        this.d = nw2Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a + 1;
        nw2 nw2Var = this.d;
        if (i >= nw2Var.b) {
            if (nw2Var.c.isEmpty()) {
                return false;
            }
            if (this.c == null) {
                this.c = this.d.c.entrySet().iterator();
            }
            if (!this.c.hasNext()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        nw2 nw2Var = this.d;
        if (i < nw2Var.b) {
            return (kw2) nw2Var.a[i];
        }
        if (this.c == null) {
            this.c = nw2Var.c.entrySet().iterator();
        }
        return (Map.Entry) this.c.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            xw.p("remove() was called before next()");
            return;
        }
        this.b = false;
        this.d.a();
        int i = this.a;
        nw2 nw2Var = this.d;
        if (i < nw2Var.b) {
            this.a = i - 1;
            nw2Var.b(i);
        } else {
            if (this.c == null) {
                this.c = nw2Var.c.entrySet().iterator();
            }
            this.c.remove();
        }
    }
}

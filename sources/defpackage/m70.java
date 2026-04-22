package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m70 implements Iterator {
    public int a;
    public int b;
    public int c;
    public final /* synthetic */ n70 d;

    public m70(n70 n70Var) {
        this.d = n70Var;
        this.a = n70Var.d;
        this.b = n70Var.isEmpty() ? -1 : 0;
        this.c = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        n70 n70Var = this.d;
        if (n70Var.d != this.a) {
            y2.c();
            return null;
        }
        if (!hasNext()) {
            tk3.h();
            return null;
        }
        int i = this.b;
        this.c = i;
        Object obj = n70Var.d()[i];
        int i2 = this.b + 1;
        if (i2 >= n70Var.e) {
            i2 = -1;
        }
        this.b = i2;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        n70 n70Var = this.d;
        if (n70Var.d != this.a) {
            y2.c();
            return;
        }
        mk5.t("no calls to next() since the last call to remove()", this.c >= 0);
        this.a += 32;
        n70Var.remove(n70Var.d()[this.c]);
        this.b--;
        this.c = -1;
    }
}

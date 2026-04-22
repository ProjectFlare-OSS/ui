package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h70 implements Iterator {
    public int a;
    public int b;
    public int c;
    public final /* synthetic */ l70 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ l70 f;

    public h70(l70 l70Var, int i) {
        this.e = i;
        this.f = l70Var;
        this.d = l70Var;
        this.a = l70Var.e;
        this.b = l70Var.isEmpty() ? -1 : 0;
        this.c = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object j70Var;
        l70 l70Var = this.d;
        if (l70Var.e != this.a) {
            y2.c();
            return null;
        }
        if (!hasNext()) {
            tk3.h();
            return null;
        }
        int i = this.b;
        this.c = i;
        int i2 = this.e;
        l70 l70Var2 = this.f;
        switch (i2) {
            case 0:
                j70Var = l70Var2.j()[i];
                break;
            case 1:
                j70Var = new j70(l70Var2, i);
                break;
            default:
                j70Var = l70Var2.k()[i];
                break;
        }
        int i3 = this.b + 1;
        if (i3 >= l70Var.f) {
            i3 = -1;
        }
        this.b = i3;
        return j70Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        l70 l70Var = this.d;
        if (l70Var.e != this.a) {
            y2.c();
            return;
        }
        mk5.t("no calls to next() since the last call to remove()", this.c >= 0);
        this.a += 32;
        l70Var.remove(l70Var.j()[this.c]);
        this.b--;
        this.c = -1;
    }
}

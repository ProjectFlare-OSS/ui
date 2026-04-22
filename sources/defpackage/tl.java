package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tl implements Iterator, zq1 {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tl(xl xlVar, int i) {
        this(xlVar.c);
        this.d = i;
        switch (i) {
            case 1:
                this.e = xlVar;
                this(xlVar.c);
                break;
            default:
                this.e = xlVar;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objG;
        if (!hasNext()) {
            tk3.h();
            return null;
        }
        int i = this.b;
        int i2 = this.d;
        Object obj = this.e;
        switch (i2) {
            case 0:
                objG = ((xl) obj).g(i);
                break;
            case 1:
                objG = ((xl) obj).j(i);
                break;
            default:
                objG = ((am) obj).b[i];
                break;
        }
        this.b++;
        this.c = true;
        return objG;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            xw.p("Call next() before removing an element.");
            return;
        }
        int i = this.b - 1;
        this.b = i;
        int i2 = this.d;
        Object obj = this.e;
        switch (i2) {
            case 0:
                ((xl) obj).h(i);
                break;
            case 1:
                ((xl) obj).h(i);
                break;
            default:
                ((am) obj).b(i);
                break;
        }
        this.a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tl(am amVar) {
        this(amVar.c);
        this.d = 2;
        this.e = amVar;
    }

    public tl(int i) {
        this.a = i;
    }
}

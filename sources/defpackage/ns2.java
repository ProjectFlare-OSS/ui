package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ns2 extends t1 {
    public final ls2 c;
    public int d;
    public b34 e;
    public int f;

    public ns2(ls2 ls2Var, int i) {
        super(i, ls2Var.h);
        this.c = ls2Var;
        this.d = ls2Var.k();
        this.f = -1;
        c();
    }

    @Override // defpackage.t1, java.util.ListIterator
    public final void add(Object obj) {
        b();
        int i = this.a;
        ls2 ls2Var = this.c;
        ls2Var.add(i, obj);
        this.a++;
        this.b = ls2Var.a();
        this.d = ls2Var.k();
        this.f = -1;
        c();
    }

    public final void b() {
        if (this.d == this.c.k()) {
            return;
        }
        y2.c();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void c() {
        ls2 ls2Var = this.c;
        Object[] objArr = ls2Var.f;
        if (objArr == null) {
            this.e = null;
            return;
        }
        int i = (ls2Var.h - 1) & (-32);
        int i2 = this.a;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (ls2Var.d / 5) + 1;
        b34 b34Var = this.e;
        if (b34Var == null) {
            this.e = new b34(objArr, i2, i, i3);
            return;
        }
        b34Var.a = i2;
        b34Var.b = i;
        b34Var.c = i3;
        if (b34Var.d.length < i3) {
            b34Var.d = new Object[i3];
        }
        b34Var.d[0] = objArr;
        ?? r0 = i2 == i ? 1 : 0;
        b34Var.e = r0;
        b34Var.c(i2 - r0, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        b();
        if (!hasNext()) {
            tk3.h();
            return null;
        }
        int i = this.a;
        this.f = i;
        b34 b34Var = this.e;
        ls2 ls2Var = this.c;
        if (b34Var == null) {
            Object[] objArr = ls2Var.g;
            this.a = i + 1;
            return objArr[i];
        }
        if (b34Var.hasNext()) {
            this.a++;
            return b34Var.next();
        }
        Object[] objArr2 = ls2Var.g;
        int i2 = this.a;
        this.a = i2 + 1;
        return objArr2[i2 - b34Var.b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        b();
        if (!hasPrevious()) {
            tk3.h();
            return null;
        }
        int i = this.a;
        this.f = i - 1;
        b34 b34Var = this.e;
        ls2 ls2Var = this.c;
        if (b34Var == null) {
            Object[] objArr = ls2Var.g;
            int i2 = i - 1;
            this.a = i2;
            return objArr[i2];
        }
        int i3 = b34Var.b;
        if (i <= i3) {
            this.a = i - 1;
            return b34Var.previous();
        }
        Object[] objArr2 = ls2Var.g;
        int i4 = i - 1;
        this.a = i4;
        return objArr2[i4 - i3];
    }

    @Override // defpackage.t1, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        b();
        int i = this.f;
        if (i == -1) {
            ki4.i();
            return;
        }
        ls2 ls2Var = this.c;
        ls2Var.b(i);
        int i2 = this.f;
        if (i2 < this.a) {
            this.a = i2;
        }
        this.b = ls2Var.a();
        this.d = ls2Var.k();
        this.f = -1;
        c();
    }

    @Override // defpackage.t1, java.util.ListIterator
    public final void set(Object obj) {
        b();
        int i = this.f;
        if (i == -1) {
            ki4.i();
            return;
        }
        ls2 ls2Var = this.c;
        ls2Var.set(i, obj);
        this.d = ls2Var.k();
        c();
    }
}

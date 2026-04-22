package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ms2 extends t1 {
    public final Object[] c;
    public final b34 d;

    public ms2(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(i, i2);
        this.c = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.d = new b34(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            tk3.h();
            return null;
        }
        b34 b34Var = this.d;
        if (b34Var.hasNext()) {
            this.a++;
            return b34Var.next();
        }
        int i = this.a;
        this.a = i + 1;
        return this.c[i - b34Var.b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            tk3.h();
            return null;
        }
        int i = this.a;
        b34 b34Var = this.d;
        int i2 = b34Var.b;
        if (i <= i2) {
            this.a = i - 1;
            return b34Var.previous();
        }
        int i3 = i - 1;
        this.a = i3;
        return this.c[i3 - i2];
    }
}

package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bs2 implements Iterator, zq1 {
    public final d34[] a;
    public int b;
    public boolean c = true;

    public bs2(c34 c34Var, d34[] d34VarArr) {
        this.a = d34VarArr;
        d34VarArr[0].a(c34Var.d, Integer.bitCount(c34Var.a) * 2, 0);
        this.b = 0;
        b();
    }

    public final void b() {
        int i = this.b;
        d34[] d34VarArr = this.a;
        d34 d34Var = d34VarArr[i];
        if (d34Var.c < d34Var.b) {
            return;
        }
        while (-1 < i) {
            int iC = c(i);
            if (iC == -1) {
                d34 d34Var2 = d34VarArr[i];
                int i2 = d34Var2.c;
                Object[] objArr = d34Var2.a;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    d34Var2.c = i2 + 1;
                    iC = c(i);
                }
            }
            if (iC != -1) {
                this.b = iC;
                return;
            }
            if (i > 0) {
                d34 d34Var3 = d34VarArr[i - 1];
                int i3 = d34Var3.c;
                int length2 = d34Var3.a.length;
                d34Var3.c = i3 + 1;
            }
            d34VarArr[i].a(c34.e.d, 0, 0);
            i--;
        }
        this.c = false;
    }

    public final int c(int i) {
        d34[] d34VarArr = this.a;
        d34 d34Var = d34VarArr[i];
        int i2 = d34Var.c;
        if (i2 < d34Var.b) {
            return i;
        }
        Object[] objArr = d34Var.a;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        c34 c34Var = (c34) obj;
        if (i == 6) {
            d34 d34Var2 = d34VarArr[i + 1];
            Object[] objArr2 = c34Var.d;
            d34Var2.a(objArr2, objArr2.length, 0);
        } else {
            d34VarArr[i + 1].a(c34Var.d, Integer.bitCount(c34Var.a) * 2, 0);
        }
        return c(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.c) {
            tk3.h();
            return null;
        }
        Object next = this.a[this.b].next();
        b();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

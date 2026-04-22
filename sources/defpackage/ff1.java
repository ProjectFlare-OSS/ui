package defpackage;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ff1 implements ListIterator, zq1 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public final Object e;

    public ff1(oo3 oo3Var, int i) {
        this.a = 3;
        this.e = oo3Var;
        this.b = i - 1;
        this.c = -1;
        this.d = sg0.E(oo3Var);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i = this.a;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                b();
                lx1 lx1Var = (lx1) obj2;
                int i2 = this.b;
                this.b = i2 + 1;
                lx1Var.add(i2, obj);
                this.c = -1;
                this.d = ((AbstractList) lx1Var).modCount;
                return;
            case 2:
                c();
                mx1 mx1Var = (mx1) obj2;
                int i3 = this.b;
                this.b = i3 + 1;
                mx1Var.add(i3, obj);
                this.c = -1;
                this.d = ((AbstractList) mx1Var).modCount;
                return;
            default:
                d();
                oo3 oo3Var = (oo3) obj2;
                oo3Var.add(this.b + 1, obj);
                this.c = -1;
                this.b++;
                this.d = sg0.E(oo3Var);
                return;
        }
    }

    public void b() {
        if (((AbstractList) ((lx1) this.e).e).modCount == this.d) {
            return;
        }
        y2.c();
    }

    public void c() {
        if (((AbstractList) ((mx1) this.e)).modCount == this.d) {
            return;
        }
        y2.c();
    }

    public void d() {
        if (sg0.E((oo3) this.e) == this.d) {
            return;
        }
        y2.c();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i = this.a;
        Object obj = this.e;
        switch (i) {
            case 0:
                if (this.b < this.d) {
                }
                break;
            case 1:
                if (this.b < ((lx1) obj).c) {
                }
                break;
            case 2:
                if (this.b < ((mx1) obj).b) {
                }
                break;
            default:
                if (this.b < ((oo3) obj).size() - 1) {
                }
                break;
        }
        return true;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.a) {
            case 0:
                if (this.b > this.c) {
                }
                break;
            case 1:
                if (this.b > 0) {
                }
                break;
            case 2:
                if (this.b > 0) {
                }
                break;
            default:
                if (this.b >= 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.a;
        Object obj = this.e;
        switch (i) {
            case 0:
                ec2 ec2Var = ((hf1) obj).a;
                int i2 = this.b;
                this.b = i2 + 1;
                Object objF = ec2Var.f(i2);
                objF.getClass();
                return (w92) objF;
            case 1:
                b();
                int i3 = this.b;
                lx1 lx1Var = (lx1) obj;
                if (i3 >= lx1Var.c) {
                    tk3.h();
                    return null;
                }
                this.b = i3 + 1;
                this.c = i3;
                return lx1Var.a[lx1Var.b + i3];
            case 2:
                c();
                int i4 = this.b;
                mx1 mx1Var = (mx1) obj;
                if (i4 >= mx1Var.b) {
                    tk3.h();
                    return null;
                }
                this.b = i4 + 1;
                this.c = i4;
                return mx1Var.a[i4];
            default:
                d();
                int i5 = this.b + 1;
                this.c = i5;
                oo3 oo3Var = (oo3) obj;
                sg0.e(i5, oo3Var.size());
                Object obj2 = oo3Var.get(i5);
                this.b = i5;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.a) {
            case 0:
                return this.b - this.c;
            case 1:
                return this.b;
            case 2:
                return this.b;
            default:
                return this.b + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.a;
        Object obj = this.e;
        switch (i) {
            case 0:
                ec2 ec2Var = ((hf1) obj).a;
                int i2 = this.b - 1;
                this.b = i2;
                Object objF = ec2Var.f(i2);
                objF.getClass();
                return (w92) objF;
            case 1:
                b();
                int i3 = this.b;
                if (i3 <= 0) {
                    tk3.h();
                    return null;
                }
                int i4 = i3 - 1;
                this.b = i4;
                this.c = i4;
                lx1 lx1Var = (lx1) obj;
                return lx1Var.a[lx1Var.b + i4];
            case 2:
                c();
                int i5 = this.b;
                if (i5 <= 0) {
                    tk3.h();
                    return null;
                }
                int i6 = i5 - 1;
                this.b = i6;
                this.c = i6;
                return ((mx1) obj).a[i6];
            default:
                d();
                oo3 oo3Var = (oo3) obj;
                sg0.e(this.b, oo3Var.size());
                int i7 = this.b;
                this.c = i7;
                this.b--;
                return oo3Var.get(i7);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.a) {
            case 0:
                return (this.b - this.c) - 1;
            case 1:
                i = this.b;
                break;
            case 2:
                i = this.b;
                break;
            default:
                return this.b;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i = this.a;
        Object obj = this.e;
        switch (i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                lx1 lx1Var = (lx1) obj;
                b();
                int i2 = this.c;
                if (i2 == -1) {
                    xw.p("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                lx1Var.b(i2);
                this.b = this.c;
                this.c = -1;
                this.d = ((AbstractList) lx1Var).modCount;
                return;
            case 2:
                mx1 mx1Var = (mx1) obj;
                c();
                int i3 = this.c;
                if (i3 == -1) {
                    xw.p("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                mx1Var.b(i3);
                this.b = this.c;
                this.c = -1;
                this.d = ((AbstractList) mx1Var).modCount;
                return;
            default:
                d();
                oo3 oo3Var = (oo3) obj;
                oo3Var.remove(this.c);
                this.b--;
                this.c = -1;
                this.d = sg0.E(oo3Var);
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        int i = this.a;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                b();
                int i2 = this.c;
                if (i2 != -1) {
                    ((lx1) obj2).set(i2, obj);
                    return;
                } else {
                    xw.p("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            case 2:
                c();
                int i3 = this.c;
                if (i3 != -1) {
                    ((mx1) obj2).set(i3, obj);
                    return;
                } else {
                    xw.p("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            default:
                oo3 oo3Var = (oo3) obj2;
                d();
                int i4 = this.c;
                if (i4 < 0) {
                    xw.p("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                    return;
                } else {
                    oo3Var.set(i4, obj);
                    this.d = sg0.E(oo3Var);
                    return;
                }
        }
    }

    public ff1(mx1 mx1Var, int i) {
        this.a = 2;
        this.e = mx1Var;
        this.b = i;
        this.c = -1;
        this.d = ((AbstractList) mx1Var).modCount;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ff1(hf1 hf1Var, int i, int i2) {
        this(hf1Var, (i2 & 1) != 0 ? 0 : i, 0, hf1Var.a.b);
        this.a = 0;
    }

    public ff1(hf1 hf1Var, int i, int i2, int i3) {
        this.a = 0;
        this.e = hf1Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public ff1(lx1 lx1Var, int i) {
        this.a = 1;
        this.e = lx1Var;
        this.b = i;
        this.c = -1;
        this.d = ((AbstractList) lx1Var).modCount;
    }
}

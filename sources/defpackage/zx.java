package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zx implements Iterator {
    public final /* synthetic */ int a = 5;
    public int b = 0;
    public final int c;
    public final /* synthetic */ Object d;

    public zx(rb5 rb5Var) {
        this.d = rb5Var;
        this.c = rb5Var.e();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.b < this.c) {
                }
                break;
            case 1:
                if (this.b < this.c) {
                }
                break;
            case 2:
                if (this.b < this.c) {
                }
                break;
            case 3:
                if (this.b < this.c) {
                }
                break;
            case 4:
                if (this.b < this.c) {
                }
                break;
            default:
                if (this.b < this.c) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.a;
        Object obj = this.d;
        int i2 = this.c;
        switch (i) {
            case 0:
                int i3 = this.b;
                if (i3 >= i2) {
                    tk3.h();
                } else {
                    this.b = i3 + 1;
                }
                break;
            case 1:
                int i4 = this.b;
                if (i4 >= i2) {
                    tk3.h();
                } else {
                    this.b = i4 + 1;
                }
                break;
            case 2:
                int i5 = this.b;
                if (i5 >= i2) {
                    tk3.h();
                } else {
                    this.b = i5 + 1;
                }
                break;
            case 3:
                int i6 = this.b;
                if (i6 >= i2) {
                    tk3.h();
                } else {
                    this.b = i6 + 1;
                }
                break;
            case 4:
                int i7 = this.b;
                if (i7 >= i2) {
                    tk3.h();
                } else {
                    this.b = i7 + 1;
                }
                break;
            default:
                int i8 = this.b;
                if (i8 >= i2) {
                    tk3.h();
                } else {
                    this.b = i8 + 1;
                }
                break;
        }
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public zx(bo5 bo5Var) {
        this.d = bo5Var;
        this.c = bo5Var.d();
    }

    public zx(au5 au5Var) {
        this.d = au5Var;
        this.c = au5Var.d();
    }

    public zx(hy hyVar) {
        this.d = hyVar;
        this.c = hyVar.size();
    }

    public zx(jy jyVar) {
        this.d = jyVar;
        this.c = jyVar.size();
    }

    public zx(iy iyVar) {
        this.d = iyVar;
        this.c = iyVar.size();
    }
}

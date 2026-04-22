package defpackage;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vn3 implements Iterator {
    public final /* synthetic */ int a;
    public int b;
    public boolean c;
    public Iterator d;
    public final /* synthetic */ AbstractMap e;

    public /* synthetic */ vn3(yr5 yr5Var) {
        this.a = 1;
        Objects.requireNonNull(yr5Var);
        this.e = yr5Var;
        this.b = -1;
    }

    public Iterator b() {
        if (this.d == null) {
            this.d = ((tn3) this.e).b.entrySet().iterator();
        }
        return this.d;
    }

    public Iterator c() {
        switch (this.a) {
            case 1:
                if (this.d == null) {
                    this.d = ((yr5) this.e).c.entrySet().iterator();
                }
                break;
            default:
                if (this.d == null) {
                    this.d = ((ix5) this.e).c.entrySet().iterator();
                }
                break;
        }
        return this.d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a;
        AbstractMap abstractMap = this.e;
        switch (i) {
            case 0:
                tn3 tn3Var = (tn3) abstractMap;
                if (this.b + 1 >= tn3Var.a.size()) {
                    if (tn3Var.b.isEmpty() || !b().hasNext()) {
                    }
                }
                break;
            case 1:
                yr5 yr5Var = (yr5) abstractMap;
                if (this.b + 1 >= yr5Var.b) {
                    if (yr5Var.c.isEmpty() || !c().hasNext()) {
                    }
                }
                break;
            default:
                ix5 ix5Var = (ix5) abstractMap;
                if (this.b + 1 >= ix5Var.b) {
                    if (ix5Var.c.isEmpty() || !c().hasNext()) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.a;
        AbstractMap abstractMap = this.e;
        switch (i) {
            case 0:
                this.c = true;
                int i2 = this.b + 1;
                this.b = i2;
                tn3 tn3Var = (tn3) abstractMap;
                if (i2 >= tn3Var.a.size()) {
                }
                break;
            case 1:
                this.c = true;
                int i3 = this.b + 1;
                this.b = i3;
                yr5 yr5Var = (yr5) abstractMap;
                if (i3 >= yr5Var.b) {
                }
                break;
            default:
                this.c = true;
                int i4 = this.b + 1;
                this.b = i4;
                ix5 ix5Var = (ix5) abstractMap;
                if (i4 >= ix5Var.b) {
                }
                break;
        }
        return (Map.Entry) c().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.a;
        AbstractMap abstractMap = this.e;
        switch (i) {
            case 0:
                tn3 tn3Var = (tn3) abstractMap;
                if (!this.c) {
                    xw.p("remove() was called before next()");
                } else {
                    this.c = false;
                    int i2 = tn3.f;
                    tn3Var.b();
                    if (this.b >= tn3Var.a.size()) {
                        b().remove();
                    } else {
                        int i3 = this.b;
                        this.b = i3 - 1;
                        tn3Var.i(i3);
                    }
                }
                break;
            case 1:
                if (!this.c) {
                    xw.p("remove() was called before next()");
                } else {
                    this.c = false;
                    yr5 yr5Var = (yr5) abstractMap;
                    yr5Var.g();
                    int i4 = this.b;
                    if (i4 >= yr5Var.b) {
                        c().remove();
                    } else {
                        this.b = i4 - 1;
                        yr5Var.d(i4);
                    }
                }
                break;
            default:
                if (!this.c) {
                    xw.p("remove() was called before next()");
                } else {
                    this.c = false;
                    ix5 ix5Var = (ix5) abstractMap;
                    int i5 = ix5.g;
                    ix5Var.h();
                    int i6 = this.b;
                    if (i6 >= ix5Var.b) {
                        c().remove();
                    } else {
                        this.b = i6 - 1;
                        ix5Var.f(i6);
                    }
                }
                break;
        }
    }

    public /* synthetic */ vn3(ix5 ix5Var) {
        this.a = 2;
        Objects.requireNonNull(ix5Var);
        this.e = ix5Var;
        this.b = -1;
    }

    public vn3(tn3 tn3Var) {
        this.a = 0;
        this.e = tn3Var;
        this.b = -1;
    }
}

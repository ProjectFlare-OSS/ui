package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m90 {
    public final q90 a;
    public h10 b;
    public boolean c;
    public int f;
    public int g;
    public int l;
    public final dm1 d = new dm1();
    public boolean e = true;
    public final ArrayList h = new ArrayList();
    public int i = -1;
    public int j = -1;
    public int k = -1;

    public m90(q90 q90Var, h10 h10Var) {
        this.a = q90Var;
        this.b = h10Var;
    }

    public final void a() {
        c();
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            this.g++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        int i = this.g;
        if (i > 0) {
            bl2 bl2Var = this.b.o;
            bl2Var.K(xk2.c);
            bl2Var.q[bl2Var.r - bl2Var.o[bl2Var.p - 1].a] = i;
            this.g = 0;
        }
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return;
        }
        h10 h10Var = this.b;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = arrayList.get(i2);
        }
        h10Var.getClass();
        if (size != 0) {
            bl2 bl2Var2 = h10Var.o;
            bl2Var2.K(zj2.c);
            rd.u(bl2Var2, 0, objArr);
        }
        arrayList.clear();
    }

    public final void c() {
        int i = this.l;
        if (i > 0) {
            int i2 = this.i;
            if (i2 >= 0) {
                b();
                bl2 bl2Var = this.b.o;
                bl2Var.K(nk2.c);
                int i3 = bl2Var.r - bl2Var.o[bl2Var.p - 1].a;
                int[] iArr = bl2Var.q;
                iArr[i3] = i2;
                iArr[i3 + 1] = i;
                this.i = -1;
            } else {
                int i4 = this.k;
                int i5 = this.j;
                b();
                bl2 bl2Var2 = this.b.o;
                bl2Var2.K(kk2.c);
                int i6 = bl2Var2.r - bl2Var2.o[bl2Var2.p - 1].a;
                int[] iArr2 = bl2Var2.q;
                iArr2[i6 + 1] = i4;
                iArr2[i6] = i5;
                iArr2[i6 + 2] = i;
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    public final void d(boolean z) {
        nn3 nn3Var = this.a.G;
        int i = z ? nn3Var.i : nn3Var.g;
        int i2 = i - this.f;
        if (i2 < 0) {
            s90.a("Tried to seek backward");
        }
        if (i2 > 0) {
            bl2 bl2Var = this.b.o;
            bl2Var.K(tj2.c);
            bl2Var.q[bl2Var.r - bl2Var.o[bl2Var.p - 1].a] = i2;
            this.f = i;
        }
    }

    public final void e(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                s90.a("Invalid remove index " + i);
            }
            if (this.i == i) {
                this.l += i2;
                return;
            }
            c();
            this.i = i;
            this.l = i2;
        }
    }
}

package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ve1 extends od4 {
    @Override // defpackage.zn0
    public final void a(zn0 zn0Var) {
        qq qqVar = (qq) this.b;
        int i = qqVar.r0;
        do0 do0Var = this.h;
        ArrayList arrayList = do0Var.l;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = -1;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            int i5 = ((do0) obj).g;
            if (i3 == -1 || i5 < i3) {
                i3 = i5;
            }
            if (i2 < i5) {
                i2 = i5;
            }
        }
        if (i == 0 || i == 2) {
            do0Var.d(i3 + qqVar.t0);
        } else {
            do0Var.d(i2 + qqVar.t0);
        }
    }

    @Override // defpackage.od4
    public final void d() {
        ad0 ad0Var = this.b;
        if (ad0Var instanceof qq) {
            do0 do0Var = this.h;
            do0Var.b = true;
            ArrayList arrayList = do0Var.l;
            qq qqVar = (qq) ad0Var;
            int i = qqVar.r0;
            boolean z = qqVar.s0;
            int i2 = 0;
            if (i == 0) {
                do0Var.e = 4;
                while (i2 < qqVar.q0) {
                    ad0 ad0Var2 = qqVar.p0[i2];
                    if (z || ad0Var2.f0 != 8) {
                        do0 do0Var2 = ad0Var2.d.h;
                        do0Var2.k.add(do0Var);
                        arrayList.add(do0Var2);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 1) {
                do0Var.e = 5;
                while (i2 < qqVar.q0) {
                    ad0 ad0Var3 = qqVar.p0[i2];
                    if (z || ad0Var3.f0 != 8) {
                        do0 do0Var3 = ad0Var3.d.i;
                        do0Var3.k.add(do0Var);
                        arrayList.add(do0Var3);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 2) {
                do0Var.e = 6;
                while (i2 < qqVar.q0) {
                    ad0 ad0Var4 = qqVar.p0[i2];
                    if (z || ad0Var4.f0 != 8) {
                        do0 do0Var4 = ad0Var4.e.h;
                        do0Var4.k.add(do0Var);
                        arrayList.add(do0Var4);
                    }
                    i2++;
                }
                m(this.b.e.h);
                m(this.b.e.i);
                return;
            }
            if (i != 3) {
                return;
            }
            do0Var.e = 7;
            while (i2 < qqVar.q0) {
                ad0 ad0Var5 = qqVar.p0[i2];
                if (z || ad0Var5.f0 != 8) {
                    do0 do0Var5 = ad0Var5.e.i;
                    do0Var5.k.add(do0Var);
                    arrayList.add(do0Var5);
                }
                i2++;
            }
            m(this.b.e.h);
            m(this.b.e.i);
        }
    }

    @Override // defpackage.od4
    public final void e() {
        ad0 ad0Var = this.b;
        if (ad0Var instanceof qq) {
            int i = ((qq) ad0Var).r0;
            do0 do0Var = this.h;
            if (i == 0 || i == 1) {
                ad0Var.X = do0Var.g;
            } else {
                ad0Var.Y = do0Var.g;
            }
        }
    }

    @Override // defpackage.od4
    public final void f() {
        this.c = null;
        this.h.c();
    }

    @Override // defpackage.od4
    public final boolean k() {
        return false;
    }

    public final void m(do0 do0Var) {
        do0 do0Var2 = this.h;
        do0Var2.k.add(do0Var);
        do0Var.l.add(do0Var2);
    }
}

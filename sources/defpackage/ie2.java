package defpackage;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ie2 extends rc2 {
    public final rc2 o;
    public boolean p;

    public ie2(long j, do3 do3Var, q81 q81Var, q81 q81Var2, rc2 rc2Var) {
        super(j, do3Var, q81Var, q81Var2);
        this.o = rc2Var;
        rc2Var.k();
    }

    @Override // defpackage.rc2, defpackage.zn3
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    @Override // defpackage.rc2
    public final vl5 w() {
        ie2 ie2Var;
        rc2 rc2Var = this.o;
        if (rc2Var.m || rc2Var.c) {
            return new ao3(this);
        }
        mc2 mc2Var = this.h;
        long j = this.b;
        HashMap mapB = mc2Var != null ? fo3.b(rc2Var.g(), this, this.o.d()) : null;
        Object obj = fo3.c;
        synchronized (obj) {
            try {
                fo3.c(this);
                if (mc2Var == null || mc2Var.d == 0) {
                    ie2Var = this;
                    ie2Var.a();
                } else {
                    ie2Var = this;
                    vl5 vl5VarZ = ie2Var.z(this.o.g(), mc2Var, mapB, this.o.d());
                    if (!vl5VarZ.equals(bo3.h)) {
                        return vl5VarZ;
                    }
                    mc2 mc2VarX = ie2Var.o.x();
                    if (mc2VarX != null) {
                        mc2VarX.i(mc2Var);
                    } else {
                        ie2Var.o.B(mc2Var);
                        ie2Var.h = null;
                    }
                }
                if (um1.h(ie2Var.o.g(), j) < 0) {
                    ie2Var.o.v();
                }
                rc2 rc2Var2 = ie2Var.o;
                rc2Var2.r(rc2Var2.d().b(j).a(ie2Var.j));
                ie2Var.o.A(j);
                rc2 rc2Var3 = ie2Var.o;
                int i = ie2Var.d;
                ie2Var.d = -1;
                if (i >= 0) {
                    int[] iArr = rc2Var3.k;
                    iArr.getClass();
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i;
                    rc2Var3.k = iArrCopyOf;
                } else {
                    rc2Var3.getClass();
                }
                rc2 rc2Var4 = ie2Var.o;
                do3 do3Var = ie2Var.j;
                rc2Var4.getClass();
                synchronized (obj) {
                    rc2Var4.j = rc2Var4.j.d(do3Var);
                    rc2 rc2Var5 = ie2Var.o;
                    int[] iArr2 = ie2Var.k;
                    rc2Var5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = rc2Var5.k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            iArr2 = iArrCopyOf2;
                        }
                        rc2Var5.k = iArr2;
                    }
                }
                ie2Var.m = true;
                if (!ie2Var.p) {
                    ie2Var.p = true;
                    ie2Var.o.l();
                }
                return bo3.h;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

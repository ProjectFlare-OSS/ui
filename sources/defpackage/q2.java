package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q2 {
    public r2[] a;
    public int b;
    public int c;
    public cu3 d;

    public final r2 b() {
        r2 r2VarE;
        cu3 cu3Var;
        synchronized (this) {
            try {
                r2[] r2VarArrF = this.a;
                if (r2VarArrF == null) {
                    r2VarArrF = f();
                    this.a = r2VarArrF;
                } else if (this.b >= r2VarArrF.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(r2VarArrF, r2VarArrF.length * 2);
                    this.a = (r2[]) objArrCopyOf;
                    r2VarArrF = (r2[]) objArrCopyOf;
                }
                int i = this.c;
                do {
                    r2VarE = r2VarArrF[i];
                    if (r2VarE == null) {
                        r2VarE = e();
                        r2VarArrF[i] = r2VarE;
                    }
                    i++;
                    if (i >= r2VarArrF.length) {
                        i = 0;
                    }
                } while (!r2VarE.a(this));
                this.c = i;
                this.b++;
                cu3Var = this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cu3Var != null) {
            cu3Var.v(1);
        }
        return r2VarE;
    }

    public abstract r2 e();

    public abstract r2[] f();

    public final void g(r2 r2Var) {
        cu3 cu3Var;
        int i;
        ee0[] ee0VarArrB;
        synchronized (this) {
            try {
                int i2 = this.b - 1;
                this.b = i2;
                cu3Var = this.d;
                if (i2 == 0) {
                    this.c = 0;
                }
                r2Var.getClass();
                ee0VarArrB = r2Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (ee0 ee0Var : ee0VarArrB) {
            if (ee0Var != null) {
                ee0Var.resumeWith(y44.a);
            }
        }
        if (cu3Var != null) {
            cu3Var.v(-1);
        }
    }

    public final cu3 h() {
        cu3 cu3Var;
        synchronized (this) {
            cu3Var = this.d;
            if (cu3Var == null) {
                int i = this.b;
                cu3Var = new cu3(1, Integer.MAX_VALUE, gx.b);
                cu3Var.d(Integer.valueOf(i));
                this.d = cu3Var;
            }
        }
        return cu3Var;
    }
}

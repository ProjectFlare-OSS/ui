package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nx0 implements Runnable, Comparable, vp0 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public nx0(long j) {
        this.a = j;
    }

    @Override // defpackage.vp0
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                n9 n9Var = k85.b;
                if (obj == n9Var) {
                    return;
                }
                ox0 ox0Var = obj instanceof ox0 ? (ox0) obj : null;
                if (ox0Var != null) {
                    synchronized (ox0Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof mz3 ? (mz3) obj2 : null) != null) {
                            ox0Var.b(this.b);
                        }
                    }
                }
                this._heap = n9Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int b(long j, ox0 ox0Var, px0 px0Var) {
        synchronized (this) {
            if (this._heap == k85.b) {
                return 2;
            }
            synchronized (ox0Var) {
                try {
                    nx0[] nx0VarArr = ox0Var.a;
                    nx0 nx0Var = nx0VarArr != null ? nx0VarArr[0] : null;
                    if (px0.i.get(px0Var) == 1) {
                        return 1;
                    }
                    if (nx0Var == null) {
                        ox0Var.c = j;
                    } else {
                        long j2 = nx0Var.a;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - ox0Var.c > 0) {
                            ox0Var.c = j;
                        }
                    }
                    long j3 = this.a;
                    long j4 = ox0Var.c;
                    if (j3 - j4 < 0) {
                        this.a = j4;
                    }
                    ox0Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((nx0) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(ox0 ox0Var) {
        if (this._heap != k85.b) {
            this._heap = ox0Var;
        } else {
            xw.l("Failed requirement.");
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}

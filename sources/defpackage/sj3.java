package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sj3 implements vp0 {
    public final uj3 a;
    public final long b;
    public final Object c;
    public final rz d;

    public sj3(uj3 uj3Var, long j, Object obj, rz rzVar) {
        this.a = uj3Var;
        this.b = j;
        this.c = obj;
        this.d = rzVar;
    }

    @Override // defpackage.vp0
    public final void a() {
        uj3 uj3Var = this.a;
        synchronized (uj3Var) {
            if (this.b < uj3Var.o()) {
                return;
            }
            Object[] objArr = uj3Var.h;
            objArr.getClass();
            long j = this.b;
            if (objArr[((int) j) & (objArr.length - 1)] != this) {
                return;
            }
            vl5.h(objArr, j, vl5.c);
            uj3Var.j();
        }
    }
}

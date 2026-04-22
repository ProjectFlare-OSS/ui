package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rx1 extends sx1 {
    @Override // defpackage.sx1
    public final void a(Object obj, long j) {
        ((f2) f64.c.i(obj, j)).a = false;
    }

    @Override // defpackage.sx1
    public final void b(long j, Object obj, Object obj2) {
        c64 c64Var = f64.c;
        f2 f2VarB = (f2) c64Var.i(obj, j);
        f2 f2Var = (f2) c64Var.i(obj2, j);
        int size = f2VarB.size();
        int size2 = f2Var.size();
        if (size > 0 && size2 > 0) {
            if (!f2VarB.a) {
                f2VarB = f2VarB.b(size2 + size);
            }
            f2VarB.addAll(f2Var);
        }
        if (size > 0) {
            f2Var = f2VarB;
        }
        f64.o(j, obj, f2Var);
    }

    @Override // defpackage.sx1
    public final List c(Object obj, long j) {
        f2 f2Var = (f2) f64.c.i(obj, j);
        if (f2Var.a) {
            return f2Var;
        }
        int size = f2Var.size();
        f2 f2VarB = f2Var.b(size == 0 ? 10 : size * 2);
        f64.o(j, obj, f2VarB);
        return f2VarB;
    }
}

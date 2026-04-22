package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class np0 implements Executor {
    public final bf0 a;

    public np0(bf0 bf0Var) {
        this.a = bf0Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) throws jp0 {
        bf0 bf0Var = this.a;
        zv0 zv0Var = zv0.a;
        if (z34.O(bf0Var, zv0Var)) {
            z34.N(bf0Var, zv0Var, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.a.toString();
    }
}

package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j41 extends m1 {
    public static j41 s(my1 my1Var) {
        return my1Var instanceof j41 ? (j41) my1Var : new m61(my1Var);
    }

    public final e0 r(Class cls, m91 m91Var, Executor executor) {
        e0 e0Var = new e0(this, cls, m91Var);
        a(e0Var, ll0.K(executor, e0Var));
        return e0Var;
    }
}

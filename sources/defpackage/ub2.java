package defpackage;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ub2 {
    public static final ub2 b;
    public final HashMap a = new HashMap();

    static {
        e8 e8Var = new e8(11);
        ub2 ub2Var = new ub2();
        try {
            ub2Var.a(e8Var, gv1.class);
            b = ub2Var;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("unexpected error.", e);
        }
    }

    public final synchronized void a(e8 e8Var, Class cls) {
        try {
            e8 e8Var2 = (e8) this.a.get(cls);
            if (e8Var2 != null && !e8Var2.equals(e8Var)) {
                throw new GeneralSecurityException("Different key creator for parameters class " + cls + " already inserted");
            }
            this.a.put(cls, e8Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final jw b(sp2 sp2Var, Integer num) {
        jw jwVarA;
        synchronized (this) {
            e8 e8Var = (e8) this.a.get(sp2Var.getClass());
            if (e8Var == null) {
                throw new GeneralSecurityException("Cannot create a new key for parameters " + sp2Var + ": no key creator for this class was registered.");
            }
            jwVarA = e8Var.a(sp2Var, num);
        }
        return jwVarA;
    }
}

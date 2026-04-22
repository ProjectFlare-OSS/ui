package defpackage;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rr1 {
    public static final Logger c = Logger.getLogger(rr1.class.getName());
    public static final rr1 d;
    public ConcurrentHashMap a;
    public ConcurrentHashMap b;

    static {
        rr1 rr1Var = new rr1();
        rr1Var.a = new ConcurrentHashMap();
        rr1Var.b = new ConcurrentHashMap();
        d = rr1Var;
    }

    public final xu1 a(Class cls, String str) throws GeneralSecurityException {
        xu1 xu1VarB = b(str);
        if (xu1VarB.b.equals(cls)) {
            return xu1VarB;
        }
        StringBuilder sb = new StringBuilder("Primitive type ");
        sb.append(cls.getName());
        sb.append(" not supported by key manager of type ");
        sb.append(xu1VarB.getClass());
        Class cls2 = xu1VarB.b;
        sb.append(", which only supports: ");
        sb.append(cls2);
        throw new GeneralSecurityException(sb.toString());
    }

    public final synchronized xu1 b(String str) {
        if (!this.a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str + ", see https://developers.google.com/tink/faq/registration_errors");
        }
        return (xu1) this.a.get(str);
    }

    public final synchronized void c(xu1 xu1Var, boolean z) {
        try {
            String str = xu1Var.a;
            if (z && this.b.containsKey(str) && !((Boolean) this.b.get(str)).booleanValue()) {
                throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(str));
            }
            xu1 xu1Var2 = (xu1) this.a.get(str);
            if (xu1Var2 != null && !xu1Var2.getClass().equals(xu1Var.getClass())) {
                c.warning("Attempted overwrite of a registered key manager for key type ".concat(str));
                throw new GeneralSecurityException("typeUrl (" + str + ") is already registered with " + xu1Var2.getClass().getName() + ", cannot be re-registered with " + xu1Var.getClass().getName());
            }
            this.a.putIfAbsent(str, xu1Var);
            this.b.put(str, Boolean.valueOf(z));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(xu1 xu1Var, boolean z) {
        e(xu1Var, 1, z);
    }

    public final synchronized void e(xu1 xu1Var, int i, boolean z) {
        if (!(i != 1 ? s82.g(i) : s82.f(i))) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        c(xu1Var, z);
    }
}

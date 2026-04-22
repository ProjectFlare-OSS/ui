package defpackage;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vb2 {
    public static final vb2 b = new vb2();
    public final HashMap a = new HashMap();

    public final synchronized void a(s8 s8Var, Class cls) {
        try {
            s8 s8Var2 = (s8) this.a.get(cls);
            if (s8Var2 != null && !s8Var2.equals(s8Var)) {
                throw new GeneralSecurityException("Different key creator for parameters class already inserted");
            }
            this.a.put(cls, s8Var);
        } catch (Throwable th) {
            throw th;
        }
    }
}

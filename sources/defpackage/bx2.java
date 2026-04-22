package defpackage;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bx2 {
    public final HashMap a;
    public final HashMap b;

    public bx2(cx0 cx0Var) {
        this.a = new HashMap(cx0Var.a);
        this.b = new HashMap(cx0Var.b);
    }

    public final Object a(jw jwVar, Class cls) throws GeneralSecurityException {
        ax2 ax2Var = new ax2(jwVar.getClass(), cls);
        HashMap map = this.a;
        if (map.containsKey(ax2Var)) {
            return ((vw2) map.get(ax2Var)).c.g(jwVar);
        }
        tk3.j(ax2Var, " available, see https://developers.google.com/tink/faq/registration_errors", "No PrimitiveConstructor for ");
        return null;
    }
}

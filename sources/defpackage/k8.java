package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k8 extends jw {
    public final l8 o;
    public final gj2 p;

    public k8(l8 l8Var, gj2 gj2Var) {
        this.o = l8Var;
        this.p = gj2Var;
    }

    public static k8 G(l8 l8Var, gj2 gj2Var) throws GeneralSecurityException {
        if (l8Var.a == ((my) gj2Var.a).a.length) {
            return new k8(l8Var, gj2Var);
        }
        ki4.s("Key size mismatch");
        return null;
    }

    @Override // defpackage.jw
    public final Integer p() {
        return null;
    }

    @Override // defpackage.jw
    public final sp2 s() {
        return this.o;
    }
}

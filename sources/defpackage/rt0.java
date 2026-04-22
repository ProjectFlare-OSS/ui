package defpackage;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rt0 extends rl3 {
    public final wt0 o;
    public final gj2 p;

    public rt0(wt0 wt0Var, gj2 gj2Var) {
        this.o = wt0Var;
        this.p = gj2Var;
    }

    public static rt0 I(wt0 wt0Var, gj2 gj2Var) throws GeneralSecurityException {
        my myVar = (my) gj2Var.a;
        if (myVar.a.length == 32) {
            if (Arrays.equals(wt0Var.p.b(), lt0.h(lt0.e(myVar.b())).G())) {
                return new rt0(wt0Var, gj2Var);
            }
            ki4.s("Ed25519 keys mismatch");
            return null;
        }
        throw new GeneralSecurityException("Ed25519 key must be constructed with key of length 32 bytes, not " + myVar.a.length);
    }

    @Override // defpackage.rl3
    public final sl3 H() {
        return this.o;
    }

    @Override // defpackage.jw
    public final sp2 s() {
        return this.o.o;
    }
}

package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xh4 extends v7 {
    public final ai4 o;
    public final gj2 p;
    public final my q;
    public final Integer r;

    public xh4(ai4 ai4Var, gj2 gj2Var, my myVar, Integer num) {
        this.o = ai4Var;
        this.p = gj2Var;
        this.q = myVar;
        this.r = num;
    }

    public static xh4 H(n9 n9Var, gj2 gj2Var, Integer num) throws GeneralSecurityException {
        my myVarB;
        my myVar = (my) gj2Var.a;
        n9 n9Var2 = n9.k;
        if (n9Var != n9Var2 && num == null) {
            tk3.j(n9Var, " the value of idRequirement must be non-null", "For given Variant ");
            return null;
        }
        if (n9Var == n9Var2 && num != null) {
            ki4.s("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (myVar.a.length != 32) {
            throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + myVar.a.length);
        }
        ai4 ai4Var = new ai4(n9Var);
        if (n9Var == n9Var2) {
            myVarB = pl2.a;
        } else if (n9Var == n9.j) {
            myVarB = pl2.a(num.intValue());
        } else {
            if (n9Var != n9.i) {
                zz0.s(n9Var, "Unknown Variant: ");
                return null;
            }
            myVarB = pl2.b(num.intValue());
        }
        return new xh4(ai4Var, gj2Var, myVarB, num);
    }

    @Override // defpackage.v7
    public final my G() {
        return this.q;
    }

    @Override // defpackage.jw
    public final Integer p() {
        return this.r;
    }

    @Override // defpackage.jw
    public final sp2 s() {
        return this.o;
    }
}

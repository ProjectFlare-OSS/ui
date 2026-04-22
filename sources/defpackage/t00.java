package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t00 extends v7 {
    public final x00 o;
    public final gj2 p;
    public final my q;
    public final Integer r;

    public t00(x00 x00Var, gj2 gj2Var, my myVar, Integer num) {
        this.o = x00Var;
        this.p = gj2Var;
        this.q = myVar;
        this.r = num;
    }

    public static t00 H(v8 v8Var, gj2 gj2Var, Integer num) throws GeneralSecurityException {
        my myVarB;
        my myVar = (my) gj2Var.a;
        v8 v8Var2 = v8.h;
        if (v8Var != v8Var2 && num == null) {
            tk3.j(v8Var, " the value of idRequirement must be non-null", "For given Variant ");
            return null;
        }
        if (v8Var == v8Var2 && num != null) {
            ki4.s("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (myVar.a.length != 32) {
            throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + myVar.a.length);
        }
        x00 x00Var = new x00(v8Var);
        if (v8Var == v8Var2) {
            myVarB = pl2.a;
        } else if (v8Var == v8.g) {
            myVarB = pl2.a(num.intValue());
        } else {
            if (v8Var != v8.f) {
                zz0.s(v8Var, "Unknown Variant: ");
                return null;
            }
            myVarB = pl2.b(num.intValue());
        }
        return new t00(x00Var, gj2Var, myVarB, num);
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

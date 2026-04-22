package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oh4 extends v7 {
    public final rh4 o;
    public final gj2 p;
    public final my q;
    public final Integer r;

    public oh4(rh4 rh4Var, gj2 gj2Var, my myVar, Integer num) {
        this.o = rh4Var;
        this.p = gj2Var;
        this.q = myVar;
        this.r = num;
    }

    public static oh4 H(rh4 rh4Var, gj2 gj2Var, Integer num) throws GeneralSecurityException {
        my myVarB;
        my myVar = (my) gj2Var.a;
        v8 v8Var = rh4Var.a;
        v8 v8Var2 = v8.p;
        if (v8Var != v8Var2 && num == null) {
            tk3.j(v8Var, " the value of idRequirement must be non-null", "For given Variant ");
            return null;
        }
        if (v8Var == v8Var2 && num != null) {
            ki4.s("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (myVar.a.length != 32) {
            throw new GeneralSecurityException("XAesGcmKey key must be constructed with key of length 32 bytes, not " + myVar.a.length);
        }
        if (v8Var == v8Var2) {
            myVarB = pl2.a;
        } else {
            if (v8Var != v8.o) {
                zz0.s(v8Var, "Unknown Variant: ");
                return null;
            }
            myVarB = pl2.b(num.intValue());
        }
        return new oh4(rh4Var, gj2Var, myVarB, num);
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

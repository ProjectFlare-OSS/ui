package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bv1 extends v7 {
    public final cv1 o;
    public final my p;
    public final Integer q;

    public bv1(cv1 cv1Var, my myVar, Integer num) {
        this.o = cv1Var;
        this.p = myVar;
        this.q = num;
    }

    public static bv1 H(cv1 cv1Var, Integer num) throws GeneralSecurityException {
        my myVarB;
        v8 v8Var = cv1Var.a;
        if (v8Var == v8.n) {
            if (num != null) {
                ki4.s("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            myVarB = pl2.a;
        } else {
            if (v8Var != v8.m) {
                ms1.l(v8Var, "Unknown Variant: ");
                return null;
            }
            if (num == null) {
                ki4.s("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            myVarB = pl2.b(num.intValue());
        }
        return new bv1(cv1Var, myVarB, num);
    }

    @Override // defpackage.v7
    public final my G() {
        return this.p;
    }

    @Override // defpackage.jw
    public final Integer p() {
        return this.q;
    }

    @Override // defpackage.jw
    public final sp2 s() {
        return this.o;
    }
}

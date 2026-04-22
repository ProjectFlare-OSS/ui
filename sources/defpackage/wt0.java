package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wt0 extends sl3 {
    public final pt0 o;
    public final my p;
    public final my q;
    public final Integer r;

    public wt0(pt0 pt0Var, my myVar, my myVar2, Integer num) {
        this.o = pt0Var;
        this.p = myVar;
        this.q = myVar2;
        this.r = num;
    }

    public static wt0 H(ot0 ot0Var, my myVar, Integer num) throws GeneralSecurityException {
        my myVarA;
        byte[] bArr = myVar.a;
        pt0 pt0Var = new pt0(ot0Var);
        ot0 ot0Var2 = ot0.e;
        if (ot0Var != ot0Var2 && num == null) {
            tk3.j(ot0Var, " the value of idRequirement must be non-null", "For given Variant ");
            return null;
        }
        if (ot0Var == ot0Var2 && num != null) {
            ki4.s("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (bArr.length != 32) {
            throw new GeneralSecurityException("Ed25519 key must be constructed with key of length 32 bytes, not " + bArr.length);
        }
        if (ot0Var == ot0Var2) {
            myVarA = pl2.a;
        } else if (ot0Var == ot0.c || ot0Var == ot0.d) {
            myVarA = pl2.a(num.intValue());
        } else {
            if (ot0Var != ot0.b) {
                zz0.s(ot0Var, "Unknown Variant: ");
                return null;
            }
            myVarA = pl2.b(num.intValue());
        }
        return new wt0(pt0Var, myVar, myVarA, num);
    }

    @Override // defpackage.sl3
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

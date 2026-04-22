package defpackage;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yu1 extends v7 {
    public final zu1 o;
    public final my p;
    public final Integer q;

    public yu1(zu1 zu1Var, my myVar, Integer num) {
        this.o = zu1Var;
        this.p = myVar;
        this.q = num;
    }

    public static yu1 H(zu1 zu1Var, Integer num) throws GeneralSecurityException {
        my myVarA;
        g8 g8Var = zu1Var.b;
        if (g8Var == g8.m) {
            if (num == null) {
                ki4.s("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            myVarA = my.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (g8Var != g8.n) {
                ms1.l(g8Var, "Unknown Variant: ");
                return null;
            }
            if (num != null) {
                ki4.s("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            myVarA = my.a(new byte[0]);
        }
        return new yu1(zu1Var, myVarA, num);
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

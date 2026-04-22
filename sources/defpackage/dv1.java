package defpackage;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dv1 {
    public static final vp2 a;
    public static final tp2 b;
    public static final xr1 c;
    public static final sr1 d;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        a = new vp2(cv1.class, new ms1(10));
        b = new tp2(myVarC, new ms1(11));
        c = new xr1(bv1.class, new ms1(12));
        d = new sr1(myVarC, new ms1(13));
    }

    public static cv1 a(ct1 ct1Var, ol2 ol2Var) throws GeneralSecurityException {
        u8 u8Var;
        v8 v8Var = v8.n;
        u8 u8Var2 = u8.r;
        u8 u8Var3 = u8.q;
        u8 u8Var4 = u8.p;
        u8 u8Var5 = u8.n;
        u8 u8Var6 = u8.o;
        u8 u8Var7 = u8.m;
        as1 as1VarD = bs1.D();
        as1VarD.i(ct1Var.z().B());
        as1VarD.j(ct1Var.z().C());
        as1VarD.h(ol2.RAW);
        try {
            bs1 bs1VarE = bs1.E(((bs1) as1VarD.c()).e(), jy0.a());
            nc2 nc2Var = nc2.b;
            my myVarA = j74.a(bs1VarE.B());
            ly2 ly2Var = new ly2(0, bs1VarE, myVarA);
            vg3 vg3Var = (vg3) nc2Var.a.get();
            vg3Var.getClass();
            sp2 gv1Var = !vg3Var.d.containsKey(new tg3(ly2.class, myVarA)) ? new gv1(ly2Var) : nc2Var.b(ly2Var);
            if (gv1Var instanceof z9) {
                u8Var = u8Var7;
            } else if (gv1Var instanceof x00) {
                u8Var = u8Var6;
            } else if (gv1Var instanceof ai4) {
                u8Var = u8Var5;
            } else if (gv1Var instanceof w8) {
                u8Var = u8Var4;
            } else if (gv1Var instanceof o9) {
                u8Var = u8Var3;
            } else {
                if (!(gv1Var instanceof ja)) {
                    ms1.l(gv1Var, "Unsupported DEK parameters when parsing ");
                    return null;
                }
                u8Var = u8Var2;
            }
            int iOrdinal = ol2Var.ordinal();
            if (iOrdinal == 1) {
                v8Var = v8.m;
            } else if (iOrdinal != 3) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + ol2Var.b());
            }
            String strA = ct1Var.A();
            w7 w7Var = (w7) gv1Var;
            if (strA == null) {
                ki4.s("kekUri must be set");
                return null;
            }
            if (w7Var == null) {
                ki4.s("dekParametersForNewKeys must be set");
                return null;
            }
            if (w7Var.a()) {
                ki4.s("dekParametersForNewKeys must not have ID Requirements");
                return null;
            }
            if ((u8Var == u8Var7 && (w7Var instanceof z9)) || ((u8Var == u8Var6 && (w7Var instanceof x00)) || ((u8Var == u8Var5 && (w7Var instanceof ai4)) || ((u8Var == u8Var4 && (w7Var instanceof w8)) || ((u8Var == u8Var3 && (w7Var instanceof o9)) || (u8Var == u8Var2 && (w7Var instanceof ja))))))) {
                return new cv1(v8Var, strA, u8Var, w7Var);
            }
            throw new GeneralSecurityException("Cannot use parsing strategy " + u8Var.b + " when new keys are picked according to " + w7Var + ".");
        } catch (IOException e) {
            throw new GeneralSecurityException("Failed to parse proto", e);
        }
    }

    public static ct1 b(cv1 cv1Var) {
        w7 w7Var = cv1Var.d;
        vg3 vg3Var = (vg3) nc2.b.a.get();
        vg3Var.getClass();
        ug3 ug3Var = new ug3(w7Var.getClass(), ly2.class);
        HashMap map = vg3Var.c;
        if (!map.containsKey(ug3Var)) {
            tk3.j(ug3Var, " available", "No Key Format serializer for ");
            return null;
        }
        try {
            bs1 bs1VarE = bs1.E(((bs1) ((vp2) map.get(ug3Var)).b.d(w7Var).c).e(), jy0.a());
            bt1 bt1VarB = ct1.B();
            String str = cv1Var.b;
            bt1VarB.g();
            ct1.w((ct1) bt1VarB.b, str);
            bt1VarB.g();
            ct1.x((ct1) bt1VarB.b, bs1VarE);
            return (ct1) bt1VarB.c();
        } catch (cn1 e) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
        }
    }

    public static ol2 c(v8 v8Var) throws GeneralSecurityException {
        if (v8.m == v8Var) {
            return ol2.TINK;
        }
        if (v8.n == v8Var) {
            return ol2.RAW;
        }
        ms1.l(v8Var, "Unable to serialize variant: ");
        return null;
    }
}

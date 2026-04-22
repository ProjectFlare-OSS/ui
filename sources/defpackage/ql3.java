package defpackage;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ql3 {
    static {
        int i = n43.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void a() throws GeneralSecurityException {
        ic2 ic2Var = ic2.b;
        ic2Var.b(y7.g);
        ic2Var.a(y7.h);
        ic2Var.b(y7.i);
        ic2Var.a(y7.j);
        int i = ft0.f;
        if (!s82.g(i)) {
            ki4.s("Can not use ECDSA in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        vp2 vp2Var = at0.a;
        nc2 nc2Var = nc2.b;
        nc2Var.f(at0.a);
        nc2Var.e(at0.b);
        nc2Var.d(at0.c);
        nc2Var.c(at0.d);
        nc2Var.d(at0.e);
        nc2Var.c(at0.f);
        gc2 gc2Var = gc2.b;
        HashMap map = new HashMap();
        map.put("ECDSA_P256", vu2.a);
        map.put("ECDSA_P256_IEEE_P1363", vu2.d);
        o14 o14VarB = us0.b();
        o14VarB.d = g8.j;
        o14VarB.c = ts0.c;
        o14VarB.b = u8.k;
        o14VarB.e = v8.l;
        map.put("ECDSA_P256_RAW", o14VarB.k());
        map.put("ECDSA_P256_IEEE_P1363_WITHOUT_PREFIX", vu2.f);
        map.put("ECDSA_P384", vu2.b);
        map.put("ECDSA_P384_IEEE_P1363", vu2.e);
        o14 o14VarB2 = us0.b();
        o14VarB2.d = g8.l;
        ts0 ts0Var = ts0.d;
        o14VarB2.c = ts0Var;
        u8 u8Var = u8.l;
        o14VarB2.b = u8Var;
        v8 v8Var = v8.i;
        o14VarB2.e = v8Var;
        map.put("ECDSA_P384_SHA512", o14VarB2.k());
        o14 o14VarB3 = us0.b();
        o14VarB3.d = g8.k;
        o14VarB3.c = ts0Var;
        o14VarB3.b = u8Var;
        o14VarB3.e = v8Var;
        map.put("ECDSA_P384_SHA384", o14VarB3.k());
        map.put("ECDSA_P521", vu2.c);
        map.put("ECDSA_P521_IEEE_P1363", vu2.g);
        gc2Var.b(Collections.unmodifiableMap(map));
        ic2Var.a(ft0.a);
        ic2Var.a(ft0.b);
        ub2 ub2Var = ub2.b;
        ub2Var.a(ft0.e, us0.class);
        rr1 rr1Var = rr1.d;
        rr1Var.e(ft0.c, i, true);
        rr1Var.e(ft0.d, i, false);
        int i2 = fa3.f;
        if (!s82.g(i2)) {
            ki4.s("Can not use RSA SSA PKCS1 in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        nc2Var.f(aa3.a);
        nc2Var.e(aa3.b);
        nc2Var.d(aa3.c);
        nc2Var.c(aa3.d);
        nc2Var.d(aa3.e);
        nc2Var.c(aa3.f);
        HashMap map2 = new HashMap();
        map2.put("RSA_SSA_PKCS1_3072_SHA256_F4", vu2.h);
        r93 r93VarB = u93.b();
        r93VarB.c = s93.b;
        r93VarB.a = 3072;
        BigInteger bigInteger = u93.e;
        r93VarB.b = bigInteger;
        t93 t93Var = t93.e;
        r93VarB.d = t93Var;
        map2.put("RSA_SSA_PKCS1_3072_SHA256_F4_RAW", r93VarB.a());
        map2.put("RSA_SSA_PKCS1_3072_SHA256_F4_WITHOUT_PREFIX", vu2.i);
        map2.put("RSA_SSA_PKCS1_4096_SHA512_F4", vu2.j);
        r93 r93VarB2 = u93.b();
        r93VarB2.c = s93.d;
        r93VarB2.a = 4096;
        r93VarB2.b = bigInteger;
        r93VarB2.d = t93Var;
        map2.put("RSA_SSA_PKCS1_4096_SHA512_F4_RAW", r93VarB2.a());
        gc2Var.b(map2);
        ic2Var.a(fa3.a);
        ic2Var.a(fa3.b);
        ub2Var.a(fa3.e, u93.class);
        rr1Var.e(fa3.c, i2, true);
        rr1Var.e(fa3.d, i2, false);
        int i3 = ya3.f;
        if (!s82.g(i3)) {
            ki4.s("Can not use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        nc2Var.f(ta3.a);
        nc2Var.e(ta3.b);
        nc2Var.d(ta3.c);
        nc2Var.c(ta3.d);
        nc2Var.d(ta3.e);
        nc2Var.c(ta3.f);
        HashMap map3 = new HashMap();
        ka3 ka3VarB = na3.b();
        la3 la3Var = la3.b;
        ka3VarB.c = la3Var;
        ka3VarB.d = la3Var;
        ka3VarB.b(32);
        ka3VarB.a = 3072;
        BigInteger bigInteger2 = na3.g;
        ka3VarB.b = bigInteger2;
        ma3 ma3Var = ma3.b;
        ka3VarB.f = ma3Var;
        map3.put("RSA_SSA_PSS_3072_SHA256_F4", ka3VarB.a());
        ka3 ka3VarB2 = na3.b();
        ka3VarB2.c = la3Var;
        ka3VarB2.d = la3Var;
        ka3VarB2.b(32);
        ka3VarB2.a = 3072;
        ka3VarB2.b = bigInteger2;
        ma3 ma3Var2 = ma3.e;
        ka3VarB2.f = ma3Var2;
        map3.put("RSA_SSA_PSS_3072_SHA256_F4_RAW", ka3VarB2.a());
        map3.put("RSA_SSA_PSS_3072_SHA256_SHA256_32_F4", vu2.k);
        ka3 ka3VarB3 = na3.b();
        la3 la3Var2 = la3.d;
        ka3VarB3.c = la3Var2;
        ka3VarB3.d = la3Var2;
        ka3VarB3.b(64);
        ka3VarB3.a = 4096;
        ka3VarB3.b = bigInteger2;
        ka3VarB3.f = ma3Var;
        map3.put("RSA_SSA_PSS_4096_SHA512_F4", ka3VarB3.a());
        ka3 ka3VarB4 = na3.b();
        ka3VarB4.c = la3Var2;
        ka3VarB4.d = la3Var2;
        ka3VarB4.b(64);
        ka3VarB4.a = 4096;
        ka3VarB4.b = bigInteger2;
        ka3VarB4.f = ma3Var2;
        map3.put("RSA_SSA_PSS_4096_SHA512_F4_RAW", ka3VarB4.a());
        map3.put("RSA_SSA_PSS_4096_SHA512_SHA512_64_F4", vu2.l);
        gc2Var.b(Collections.unmodifiableMap(map3));
        ic2Var.a(ya3.a);
        ic2Var.a(ya3.b);
        ub2Var.a(ya3.e, na3.class);
        rr1Var.e(ya3.c, i3, true);
        rr1Var.e(ya3.d, i3, false);
        if (l04.a()) {
            return;
        }
        vw2 vw2Var = tt0.a;
        if (!s82.f(1)) {
            ki4.s("Registering AES GCM SIV is not supported in FIPS mode");
            return;
        }
        nc2Var.f(ut0.a);
        nc2Var.e(ut0.b);
        nc2Var.d(ut0.c);
        nc2Var.c(ut0.d);
        nc2Var.d(ut0.e);
        nc2Var.c(ut0.f);
        HashMap map4 = new HashMap();
        map4.put("ED25519", new pt0(ot0.b));
        ot0 ot0Var = ot0.e;
        map4.put("ED25519_RAW", new pt0(ot0Var));
        map4.put("ED25519WithRawOutput", new pt0(ot0Var));
        gc2Var.b(Collections.unmodifiableMap(map4));
        ub2Var.a(tt0.f, pt0.class);
        vb2.b.a(tt0.e, pt0.class);
        ic2Var.a(tt0.a);
        ic2Var.a(tt0.b);
        rr1Var.d(tt0.c, true);
        rr1Var.d(tt0.d, false);
    }
}

package defpackage;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u7 {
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
        ic2Var.b(y7.b);
        ic2Var.a(y7.c);
        j22.a();
        int i = t8.e;
        if (!s82.g(i)) {
            ki4.s("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        vp2 vp2Var = x8.a;
        nc2 nc2Var = nc2.b;
        nc2Var.f(x8.a);
        nc2Var.e(x8.b);
        nc2Var.d(x8.c);
        nc2Var.c(x8.d);
        ic2Var.a(t8.a);
        gc2 gc2Var = gc2.b;
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", tu2.e);
        q7 q7VarB = w8.b();
        q7VarB.q(16);
        q7VarB.r(32);
        q7VarB.u(16);
        q7VarB.s(16);
        u8 u8Var = u8.e;
        q7VarB.e = u8Var;
        v8 v8Var = v8.e;
        q7VarB.f = v8Var;
        map.put("AES128_CTR_HMAC_SHA256_RAW", q7VarB.k());
        map.put("AES256_CTR_HMAC_SHA256", tu2.f);
        q7 q7VarB2 = w8.b();
        q7VarB2.q(32);
        q7VarB2.r(32);
        q7VarB2.u(32);
        q7VarB2.s(16);
        q7VarB2.e = u8Var;
        q7VarB2.f = v8Var;
        map.put("AES256_CTR_HMAC_SHA256_RAW", q7VarB2.k());
        gc2Var.b(Collections.unmodifiableMap(map));
        vb2 vb2Var = vb2.b;
        vb2Var.a(t8.c, w8.class);
        ub2 ub2Var = ub2.b;
        ub2Var.a(t8.d, w8.class);
        rr1 rr1Var = rr1.d;
        rr1Var.e(t8.b, i, true);
        int i2 = y9.e;
        if (!s82.g(i2)) {
            ki4.s("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        nc2Var.f(aa.a);
        nc2Var.e(aa.b);
        nc2Var.d(aa.c);
        nc2Var.c(aa.d);
        ic2Var.a(y9.a);
        HashMap map2 = new HashMap();
        map2.put("AES128_GCM", tu2.a);
        o14 o14VarB = z9.b();
        o14VarB.N();
        o14VarB.P(16);
        o14VarB.Q();
        g8 g8Var = g8.i;
        o14VarB.e = g8Var;
        map2.put("AES128_GCM_RAW", o14VarB.j());
        map2.put("AES256_GCM", tu2.b);
        o14 o14VarB2 = z9.b();
        o14VarB2.N();
        o14VarB2.P(32);
        o14VarB2.Q();
        o14VarB2.e = g8Var;
        map2.put("AES256_GCM_RAW", o14VarB2.j());
        gc2Var.b(Collections.unmodifiableMap(map2));
        vb2Var.a(y9.c, z9.class);
        ub2Var.a(y9.d, z9.class);
        rr1Var.e(y9.b, i2, true);
        if (l04.a()) {
            return;
        }
        vw2 vw2Var = m9.a;
        if (!s82.f(1)) {
            ki4.s("Registering AES EAX is not supported in FIPS mode");
            return;
        }
        nc2Var.f(r9.a);
        nc2Var.e(r9.b);
        nc2Var.d(r9.c);
        nc2Var.c(r9.d);
        ic2Var.a(m9.a);
        HashMap map3 = new HashMap();
        map3.put("AES128_EAX", tu2.c);
        o14 o14VarB3 = o9.b();
        o14VarB3.O(16);
        o14VarB3.P(16);
        o14VarB3.Q();
        n9 n9Var = n9.e;
        o14VarB3.e = n9Var;
        map3.put("AES128_EAX_RAW", o14VarB3.i());
        map3.put("AES256_EAX", tu2.d);
        o14 o14VarB4 = o9.b();
        o14VarB4.O(16);
        o14VarB4.P(32);
        o14VarB4.Q();
        o14VarB4.e = n9Var;
        map3.put("AES256_EAX_RAW", o14VarB4.i());
        gc2Var.b(Collections.unmodifiableMap(map3));
        ub2Var.a(m9.c, o9.class);
        rr1Var.d(m9.b, true);
        vw2 vw2Var2 = ia.a;
        if (!s82.f(1)) {
            ki4.s("Registering AES GCM SIV is not supported in FIPS mode");
            return;
        }
        nc2Var.f(ka.a);
        nc2Var.e(ka.b);
        nc2Var.d(ka.c);
        nc2Var.c(ka.d);
        HashMap map4 = new HashMap();
        ly2 ly2VarB = ja.b();
        ly2VarB.x(16);
        u8 u8Var2 = u8.h;
        ly2VarB.c = u8Var2;
        map4.put("AES128_GCM_SIV", ly2VarB.c());
        ly2 ly2VarB2 = ja.b();
        ly2VarB2.x(16);
        u8 u8Var3 = u8.j;
        ly2VarB2.c = u8Var3;
        map4.put("AES128_GCM_SIV_RAW", ly2VarB2.c());
        ly2 ly2VarB3 = ja.b();
        ly2VarB3.x(32);
        ly2VarB3.c = u8Var2;
        map4.put("AES256_GCM_SIV", ly2VarB3.c());
        ly2 ly2VarB4 = ja.b();
        ly2VarB4.x(32);
        ly2VarB4.c = u8Var3;
        map4.put("AES256_GCM_SIV_RAW", ly2VarB4.c());
        gc2Var.b(Collections.unmodifiableMap(map4));
        vb2Var.a(ia.c, ja.class);
        ub2Var.a(ia.b, ja.class);
        ic2Var.a(ia.a);
        rr1Var.d(ia.d, true);
        vw2 vw2Var3 = w00.a;
        if (!s82.f(1)) {
            ki4.s("Registering ChaCha20Poly1305 is not supported in FIPS mode");
            return;
        }
        nc2Var.f(y00.a);
        nc2Var.e(y00.b);
        nc2Var.d(y00.c);
        nc2Var.c(y00.d);
        ic2Var.a(w00.a);
        ub2Var.a(w00.b, x00.class);
        HashMap map5 = new HashMap();
        map5.put("CHACHA20_POLY1305", new x00(v8.f));
        map5.put("CHACHA20_POLY1305_RAW", new x00(v8.h));
        gc2Var.b(Collections.unmodifiableMap(map5));
        rr1Var.d(w00.c, true);
        vw2 vw2Var4 = xs1.a;
        if (!s82.f(1)) {
            ki4.s("Registering KMS AEAD is not supported in FIPS mode");
            return;
        }
        nc2Var.f(av1.a);
        nc2Var.e(av1.b);
        nc2Var.d(av1.c);
        nc2Var.c(av1.d);
        ic2Var.a(xs1.a);
        ub2Var.a(xs1.c, zu1.class);
        rr1Var.d(xs1.b, true);
        xu1 xu1Var = dt1.a;
        if (!s82.f(1)) {
            ki4.s("Registering KMS Envelope AEAD is not supported in FIPS mode");
            return;
        }
        nc2Var.f(dv1.a);
        nc2Var.e(dv1.b);
        nc2Var.d(dv1.c);
        nc2Var.c(dv1.d);
        ub2Var.a(dt1.b, cv1.class);
        ic2Var.a(dt1.c);
        rr1Var.d(dt1.a, true);
        vw2 vw2Var5 = zh4.a;
        if (!s82.f(1)) {
            ki4.s("Registering XChaCha20Poly1305 is not supported in FIPS mode");
            return;
        }
        nc2Var.f(bi4.a);
        nc2Var.e(bi4.b);
        nc2Var.d(bi4.c);
        nc2Var.c(bi4.d);
        ic2Var.a(zh4.a);
        HashMap map6 = new HashMap();
        map6.put("XCHACHA20_POLY1305", new ai4(n9.i));
        map6.put("XCHACHA20_POLY1305_RAW", new ai4(n9.k));
        gc2Var.b(Collections.unmodifiableMap(map6));
        ub2Var.a(zh4.d, ai4.class);
        vb2Var.a(zh4.c, ai4.class);
        rr1Var.d(zh4.b, true);
        nc2Var.f(uh4.a);
        nc2Var.e(uh4.b);
        nc2Var.d(uh4.c);
        nc2Var.c(uh4.d);
        HashMap map7 = new HashMap();
        map7.put("XAES_256_GCM_192_BIT_NONCE", tu2.g);
        map7.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", tu2.h);
        map7.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", tu2.i);
        map7.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", tu2.j);
        gc2Var.b(Collections.unmodifiableMap(map7));
        ic2Var.a(nl1.f);
        ub2Var.a(nl1.e, rh4.class);
    }
}

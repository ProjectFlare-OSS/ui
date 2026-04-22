package defpackage;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j22 {
    static {
        int i = n43.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void a() {
        ic2 ic2Var = ic2.b;
        ic2Var.b(y7.e);
        ic2Var.a(y7.f);
        ic2Var.b(y7.d);
        int i = nf1.f;
        if (!s82.g(i)) {
            ki4.s("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        dx0 dx0Var = tf1.a;
        nc2 nc2Var = nc2.b;
        nc2Var.f(tf1.c);
        nc2Var.e(tf1.d);
        nc2Var.d(tf1.e);
        nc2Var.c(tf1.f);
        ic2Var.a(nf1.a);
        ic2Var.a(nf1.b);
        gc2 gc2Var = gc2.b;
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", uu2.a);
        o14 o14VarB = qf1.b();
        o14VarB.b = 32;
        o14VarB.c = 16;
        pf1 pf1Var = pf1.e;
        o14VarB.e = pf1Var;
        of1 of1Var = of1.d;
        o14VarB.d = of1Var;
        map.put("HMAC_SHA256_128BITTAG_RAW", o14VarB.l());
        o14 o14VarB2 = qf1.b();
        o14VarB2.b = 32;
        o14VarB2.c = 32;
        pf1 pf1Var2 = pf1.b;
        o14VarB2.e = pf1Var2;
        o14VarB2.d = of1Var;
        map.put("HMAC_SHA256_256BITTAG", o14VarB2.l());
        o14 o14VarB3 = qf1.b();
        o14VarB3.b = 32;
        o14VarB3.c = 32;
        o14VarB3.e = pf1Var;
        o14VarB3.d = of1Var;
        map.put("HMAC_SHA256_256BITTAG_RAW", o14VarB3.l());
        o14 o14VarB4 = qf1.b();
        o14VarB4.b = 64;
        o14VarB4.c = 16;
        o14VarB4.e = pf1Var2;
        of1 of1Var2 = of1.f;
        o14VarB4.d = of1Var2;
        map.put("HMAC_SHA512_128BITTAG", o14VarB4.l());
        o14 o14VarB5 = qf1.b();
        o14VarB5.b = 64;
        o14VarB5.c = 16;
        o14VarB5.e = pf1Var;
        o14VarB5.d = of1Var2;
        map.put("HMAC_SHA512_128BITTAG_RAW", o14VarB5.l());
        o14 o14VarB6 = qf1.b();
        o14VarB6.b = 64;
        o14VarB6.c = 32;
        o14VarB6.e = pf1Var2;
        o14VarB6.d = of1Var2;
        map.put("HMAC_SHA512_256BITTAG", o14VarB6.l());
        o14 o14VarB7 = qf1.b();
        o14VarB7.b = 64;
        o14VarB7.c = 32;
        o14VarB7.e = pf1Var;
        o14VarB7.d = of1Var2;
        map.put("HMAC_SHA512_256BITTAG_RAW", o14VarB7.l());
        map.put("HMAC_SHA512_512BITTAG", uu2.b);
        o14 o14VarB8 = qf1.b();
        o14VarB8.b = 64;
        o14VarB8.c = 64;
        o14VarB8.e = pf1Var;
        o14VarB8.d = of1Var2;
        map.put("HMAC_SHA512_512BITTAG_RAW", o14VarB8.l());
        gc2Var.b(Collections.unmodifiableMap(map));
        ub2 ub2Var = ub2.b;
        ub2Var.a(nf1.e, qf1.class);
        vb2.b.a(nf1.d, qf1.class);
        rr1 rr1Var = rr1.d;
        rr1Var.e(nf1.c, i, true);
        if (l04.a()) {
            return;
        }
        e8 e8Var = f8.a;
        if (!s82.f(1)) {
            ki4.s("Registering AES CMAC is not supported in FIPS mode");
            return;
        }
        nc2Var.f(m8.a);
        nc2Var.e(m8.b);
        nc2Var.d(m8.c);
        nc2Var.c(m8.d);
        ub2Var.a(f8.a, h8.class);
        ic2Var.a(f8.b);
        ic2Var.a(f8.c);
        HashMap map2 = new HashMap();
        h8 h8Var = uu2.c;
        map2.put("AES_CMAC", h8Var);
        map2.put("AES256_CMAC", h8Var);
        s15 s15VarB = h8.b();
        s15VarB.B(32);
        s15VarB.E(16);
        s15VarB.d = g8.f;
        map2.put("AES256_CMAC_RAW", s15VarB.e());
        gc2Var.b(Collections.unmodifiableMap(map2));
        rr1Var.d(f8.d, true);
    }
}

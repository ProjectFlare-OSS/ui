package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ky2 implements rg3 {
    public final String a;
    public final my b;
    public final ky c;
    public final jr1 d;
    public final ol2 e;
    public final Integer f;

    public ky2(String str, my myVar, ky kyVar, jr1 jr1Var, ol2 ol2Var, Integer num) {
        this.a = str;
        this.b = myVar;
        this.c = kyVar;
        this.d = jr1Var;
        this.e = ol2Var;
        this.f = num;
    }

    public static ky2 a(String str, ky kyVar, jr1 jr1Var, ol2 ol2Var, Integer num) throws GeneralSecurityException {
        if (ol2Var == ol2.RAW) {
            if (num != null) {
                ki4.s("Keys with output prefix type raw should not have an id requirement.");
                return null;
            }
        } else if (num == null) {
            ki4.s("Keys with output prefix type different from raw should have an id requirement.");
            return null;
        }
        return new ky2(str, j74.a(str), kyVar, jr1Var, ol2Var, num);
    }
}

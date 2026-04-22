package defpackage;

import ads_mobile_sdk.es;
import ads_mobile_sdk.s63;
import ads_mobile_sdk.sa1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bu4 {
    public static boolean b(int i, es esVar, Object obj) throws sa1 {
        int i2 = esVar.b;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            esVar.b(0);
            ((s63) obj).a(i3 << 3, Long.valueOf(esVar.a.k()));
            return true;
        }
        if (i4 == 1) {
            esVar.b(1);
            ((s63) obj).a((i3 << 3) | 1, Long.valueOf(esVar.a.h()));
            return true;
        }
        if (i4 == 2) {
            esVar.b(2);
            ((s63) obj).a((i3 << 3) | 2, esVar.a.d());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i != 0) {
                    return false;
                }
                ki4.l("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i4 != 5) {
                ki4.n();
                return false;
            }
            esVar.b(5);
            ((s63) obj).a(5 | (i3 << 3), Integer.valueOf(esVar.a.g()));
            return true;
        }
        s63 s63VarB = s63.b();
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            ki4.l("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (esVar.a() != Integer.MAX_VALUE && b(i7, esVar, s63VarB)) {
        }
        if (i6 != esVar.b) {
            ki4.l("Protocol message end-group tag did not match expected tag.");
            return false;
        }
        if (s63VarB.e) {
            s63VarB.e = false;
        }
        ((s63) obj).a(i5 | 3, s63VarB);
        return true;
    }

    public abstract s63 a(Object obj);
}

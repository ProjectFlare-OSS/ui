package defpackage;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tk5 {
    public static final tk5 c = new tk5(100);
    public final EnumMap a;
    public final int b;

    public tk5(int i) {
        EnumMap enumMap = new EnumMap(sk5.class);
        this.a = enumMap;
        sk5 sk5Var = sk5.b;
        ok5 ok5Var = ok5.b;
        enumMap.put(sk5Var, ok5Var);
        enumMap.put(sk5.c, ok5Var);
        this.b = i;
    }

    public static String a(int i) {
        return i != -30 ? i != -20 ? i != -10 ? i != 0 ? i != 30 ? i != 90 ? i != 100 ? "OTHER" : "UNKNOWN" : "REMOTE_CONFIG" : "1P_INIT" : "1P_API" : "MANIFEST" : "API" : "TCF";
    }

    public static tk5 b(int i, Bundle bundle) {
        if (bundle == null) {
            return new tk5(i);
        }
        EnumMap enumMap = new EnumMap(sk5.class);
        for (sk5 sk5Var : pk5.STORAGE.a) {
            enumMap.put(sk5Var, d(bundle.getString(sk5Var.a)));
        }
        return new tk5(enumMap, i);
    }

    public static tk5 c(int i, String str) {
        EnumMap enumMap = new EnumMap(sk5.class);
        sk5[] sk5VarArr = pk5.STORAGE.a;
        for (int i2 = 0; i2 < sk5VarArr.length; i2++) {
            String str2 = str == null ? "" : str;
            sk5 sk5Var = sk5VarArr[i2];
            int i3 = i2 + 2;
            if (i3 < str2.length()) {
                enumMap.put(sk5Var, e(str2.charAt(i3)));
            } else {
                enumMap.put(sk5Var, ok5.b);
            }
        }
        return new tk5(enumMap, i);
    }

    public static ok5 d(String str) {
        ok5 ok5Var = ok5.b;
        return str == null ? ok5Var : str.equals("granted") ? ok5.e : str.equals("denied") ? ok5.d : ok5Var;
    }

    public static ok5 e(char c2) {
        return c2 != '+' ? c2 != '0' ? c2 != '1' ? ok5.b : ok5.e : ok5.d : ok5.c;
    }

    public static char h(ok5 ok5Var) {
        if (ok5Var == null) {
            return '-';
        }
        int iOrdinal = ok5Var.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    public static boolean l(int i, int i2) {
        int i3 = -30;
        if (i == -20) {
            if (i2 == -30) {
                return true;
            }
            i = -20;
        }
        if (i != -30) {
            i3 = i;
        } else if (i2 == -20) {
            return true;
        }
        return i3 == i2 || i < i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tk5) {
            tk5 tk5Var = (tk5) obj;
            sk5[] sk5VarArr = pk5.STORAGE.a;
            int length = sk5VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    sk5 sk5Var = sk5VarArr[i];
                    if (this.a.get(sk5Var) != tk5Var.a.get(sk5Var)) {
                        break;
                    }
                    i++;
                } else if (this.b == tk5Var.b) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String f() {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "G1"
            r0.<init>(r1)
            pk5 r1 = defpackage.pk5.STORAGE
            sk5[] r1 = r1.a
            int r2 = r1.length
            r3 = 0
        Ld:
            if (r3 >= r2) goto L38
            r4 = r1[r3]
            java.util.EnumMap r5 = r7.a
            java.lang.Object r4 = r5.get(r4)
            ok5 r4 = (defpackage.ok5) r4
            r5 = 45
            if (r4 == 0) goto L32
            int r4 = r4.ordinal()
            if (r4 == 0) goto L32
            r6 = 1
            if (r4 == r6) goto L30
            r6 = 2
            if (r4 == r6) goto L2d
            r6 = 3
            if (r4 == r6) goto L30
            goto L32
        L2d:
            r5 = 48
            goto L32
        L30:
            r5 = 49
        L32:
            r0.append(r5)
            int r3 = r3 + 1
            goto Ld
        L38:
            java.lang.String r7 = r0.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk5.f():java.lang.String");
    }

    public final String g() {
        StringBuilder sb = new StringBuilder("G1");
        for (sk5 sk5Var : pk5.STORAGE.a) {
            sb.append(h((ok5) this.a.get(sk5Var)));
        }
        return sb.toString();
    }

    public final int hashCode() {
        Iterator it = this.a.values().iterator();
        int iHashCode = this.b * 17;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((ok5) it.next()).hashCode();
        }
        return iHashCode;
    }

    public final boolean i(sk5 sk5Var) {
        return ((ok5) this.a.get(sk5Var)) != ok5.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.tk5 j(defpackage.tk5 r9) {
        /*
            r8 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<sk5> r1 = defpackage.sk5.class
            r0.<init>(r1)
            pk5 r1 = defpackage.pk5.STORAGE
            sk5[] r1 = r1.a
            int r2 = r1.length
            r3 = 0
        Ld:
            if (r3 >= r2) goto L48
            r4 = r1[r3]
            java.util.EnumMap r5 = r8.a
            java.lang.Object r5 = r5.get(r4)
            ok5 r5 = (defpackage.ok5) r5
            java.util.EnumMap r6 = r9.a
            java.lang.Object r6 = r6.get(r4)
            ok5 r6 = (defpackage.ok5) r6
            if (r5 != 0) goto L24
            goto L31
        L24:
            if (r6 == 0) goto L40
            ok5 r7 = defpackage.ok5.b
            if (r5 != r7) goto L2b
            goto L31
        L2b:
            if (r6 == r7) goto L40
            ok5 r7 = defpackage.ok5.c
            if (r5 != r7) goto L33
        L31:
            r5 = r6
            goto L40
        L33:
            if (r6 == r7) goto L40
            ok5 r7 = defpackage.ok5.d
            if (r5 == r7) goto L3f
            if (r6 != r7) goto L3c
            goto L3f
        L3c:
            ok5 r5 = defpackage.ok5.e
            goto L40
        L3f:
            r5 = r7
        L40:
            if (r5 == 0) goto L45
            r0.put(r4, r5)
        L45:
            int r3 = r3 + 1
            goto Ld
        L48:
            tk5 r8 = new tk5
            r9 = 100
            r8.<init>(r0, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk5.j(tk5):tk5");
    }

    public final tk5 k(tk5 tk5Var) {
        EnumMap enumMap = new EnumMap(sk5.class);
        for (sk5 sk5Var : pk5.STORAGE.a) {
            ok5 ok5Var = (ok5) this.a.get(sk5Var);
            if (ok5Var == ok5.b) {
                ok5Var = (ok5) tk5Var.a.get(sk5Var);
            }
            if (ok5Var != null) {
                enumMap.put(sk5Var, ok5Var);
            }
        }
        return new tk5(enumMap, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(a(this.b));
        for (sk5 sk5Var : pk5.STORAGE.a) {
            sb.append(",");
            sb.append(sk5Var.a);
            sb.append("=");
            ok5 ok5Var = (ok5) this.a.get(sk5Var);
            if (ok5Var == null) {
                ok5Var = ok5.b;
            }
            sb.append(ok5Var);
        }
        return sb.toString();
    }

    public tk5(EnumMap enumMap, int i) {
        EnumMap enumMap2 = new EnumMap(sk5.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
        this.b = i;
    }
}

package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yw3 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final int f;
    public final int g;

    public yw3(String str, String str2, boolean z, int i, String str3, int i2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
        this.f = i2;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        this.g = bs3.N(upperCase, "INT", false) ? 3 : (bs3.N(upperCase, "CHAR", false) || bs3.N(upperCase, "CLOB", false) || bs3.N(upperCase, "TEXT", false)) ? 2 : bs3.N(upperCase, "BLOB", false) ? 5 : (bs3.N(upperCase, "REAL", false) || bs3.N(upperCase, "FLOA", false) || bs3.N(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yw3) {
                boolean z = this.d > 0;
                yw3 yw3Var = (yw3) obj;
                int i = yw3Var.f;
                if (z == (yw3Var.d > 0) && um1.d(this.a, yw3Var.a) && this.c == yw3Var.c) {
                    String str = yw3Var.e;
                    int i2 = this.f;
                    String str2 = this.e;
                    if ((i2 != 1 || i != 2 || str2 == null || q74.j(str2, str)) && ((i2 != 2 || i != 1 || str == null || q74.j(str, str2)) && ((i2 == 0 || i2 != i || (str2 == null ? str == null : q74.j(str2, str))) && this.g == yw3Var.g))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.a);
        sb.append("',\n            |   type = '");
        sb.append(this.b);
        sb.append("',\n            |   affinity = '");
        sb.append(this.g);
        sb.append("',\n            |   notNull = '");
        sb.append(this.c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.d);
        sb.append("',\n            |   defaultValue = '");
        String str = this.e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return cs3.A(cs3.C(sb.toString()));
    }
}

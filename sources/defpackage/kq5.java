package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kq5 {
    public final String a;
    public final String b;
    public final boolean c;

    public kq5(String str, String str2, boolean z) {
        n95.g(str);
        this.a = str;
        n95.g(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kq5)) {
            return false;
        }
        kq5 kq5Var = (kq5) obj;
        return mk5.A(this.a, kq5Var.a) && mk5.A(this.b, kq5Var.b) && mk5.A(null, null) && this.c == kq5Var.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        n95.j(null);
        throw null;
    }
}

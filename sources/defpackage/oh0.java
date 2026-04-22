package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oh0 implements Serializable {
    public final String a;
    public final int b;
    public final String c;
    public final String d;

    public oh0(String str, int i, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oh0)) {
            return false;
        }
        oh0 oh0Var = (oh0) obj;
        return um1.d(this.a, oh0Var.a) && this.b == oh0Var.b && um1.d(this.c, oh0Var.c) && um1.d(this.d, oh0Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + s82.k(pk4.e(this.b, this.a.hashCode() * 31, 31), this.c, 31);
    }

    public final String toString() {
        return "CustomShortcutEntity(shortcutKey=" + this.a + ", shortcutType=" + this.b + ", intentUri=" + this.c + ", packageName=" + this.d + ")";
    }
}

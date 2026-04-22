package ads_mobile_sdk;

import defpackage.tw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t40 extends tw4 {
    public final String a;
    public final a81 b;

    public t40(String str, a81 a81Var) {
        str.getClass();
        a81Var.getClass();
        this.a = str;
        this.b = a81Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t40)) {
            return false;
        }
        t40 t40Var = (t40) obj;
        return defpackage.um1.d(this.a, t40Var.a) && defpackage.um1.d(this.b, t40Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ImageCustomAsset(key=" + this.a + ", imageValue=" + this.b + ")";
    }
}

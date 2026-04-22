package ads_mobile_sdk;

import defpackage.s82;
import defpackage.tw4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u40 extends tw4 {
    public final String a;
    public final String b;

    public u40(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u40)) {
            return false;
        }
        u40 u40Var = (u40) obj;
        return defpackage.um1.d(this.a, u40Var.a) && defpackage.um1.d(this.b, u40Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return s82.r("StringCustomAsset(key=", this.a, ", stringValue=", this.b, ")");
    }
}

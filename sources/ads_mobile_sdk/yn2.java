package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yn2 {
    public final List a;
    public final qs b;
    public final List c;

    public yn2(ArrayList arrayList, qs qsVar, ArrayList arrayList2) {
        arrayList.getClass();
        qsVar.getClass();
        arrayList2.getClass();
        this.a = arrayList;
        this.b = qsVar;
        this.c = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yn2)) {
            return false;
        }
        yn2 yn2Var = (yn2) obj;
        return defpackage.um1.d(this.a, yn2Var.a) && defpackage.um1.d(this.b, yn2Var.b) && defpackage.um1.d(this.c, yn2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ServerResponse(adConfigurations=" + this.a + ", commonConfiguration=" + this.b + ", actions=" + this.c + ")";
    }
}

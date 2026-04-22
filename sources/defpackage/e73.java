package defpackage;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e73 {
    public final String a;
    public final String b;
    public final Bundle c;
    public final n6 d;
    public final List e;

    public e73(String str, String str2, Bundle bundle, n6 n6Var, List list) {
        bundle.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = bundle;
        this.d = n6Var;
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e73)) {
            return false;
        }
        e73 e73Var = (e73) obj;
        return um1.d(this.a, e73Var.a) && um1.d(this.b, e73Var.b) && um1.d(this.c, e73Var.c) && um1.d(this.d, e73Var.d) && um1.d(this.e, e73Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        n6 n6Var = this.d;
        return this.e.hashCode() + ((iHashCode2 + (n6Var != null ? n6Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = pk4.t("ResponseInfo(adapterClassName=", this.a, ", responseId=", this.b, ", responseExtras=");
        sbT.append(this.c);
        sbT.append(", loadedAdSourceResponseInfo=");
        sbT.append(this.d);
        sbT.append(", adSourceResponses=");
        sbT.append(this.e);
        sbT.append(")");
        return sbT.toString();
    }
}

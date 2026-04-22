package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eq2 {

    @wg3("nofill_urls")
    public final List<String> a;

    @wg3("refresh_interval")
    public final long b;

    @wg3("gws_query_id")
    public final String c;

    @wg3("response_info_extras")
    public final fq1 d;

    public eq2(ArrayList arrayList, long j, String str, fq1 fq1Var) {
        str.getClass();
        fq1Var.getClass();
        this.a = arrayList;
        this.b = j;
        this.c = str;
        this.d = fq1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eq2)) {
            return false;
        }
        eq2 eq2Var = (eq2) obj;
        return um1.d(this.a, eq2Var.a) && this.b == eq2Var.b && um1.d(this.c, eq2Var.c) && um1.d(this.d, eq2Var.d);
    }

    public final int hashCode() {
        return this.d.a.hashCode() + rd.c(this.c, pk4.h(this.a.hashCode() * 31, this.b, 31));
    }

    public final String toString() {
        return "ParentCommonConfig(noFillUrls=" + this.a + ", refreshIntervalInSeconds=" + this.b + ", gwsQueryId=" + this.c + ", responseInfoExtras=" + this.d + ")";
    }
}

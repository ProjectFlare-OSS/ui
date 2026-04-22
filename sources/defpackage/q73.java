package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q73 implements Serializable {

    @wg3("sort_mode")
    private String a;

    @wg3("sort_duration")
    private String b;

    @wg3("filters")
    private ArrayList<String> c;

    public q73(int i) {
        ArrayList<String> arrayList = new ArrayList<>();
        this.a = "top";
        this.b = "all";
        this.c = arrayList;
    }

    public final ArrayList a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final void d(ArrayList arrayList) {
        this.c = arrayList;
    }

    public final void e(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q73)) {
            return false;
        }
        q73 q73Var = (q73) obj;
        return um1.d(this.a, q73Var.a) && um1.d(this.b, q73Var.b) && um1.d(this.c, q73Var.c);
    }

    public final void f(String str) {
        str.getClass();
        this.a = str;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        ArrayList<String> arrayList = this.c;
        StringBuilder sbT = pk4.t("SortFilterData(sortMode=", str, ", sortDuration=", str2, ", filters=");
        sbT.append(arrayList);
        sbT.append(")");
        return sbT.toString();
    }

    public q73() {
        this(0);
    }
}

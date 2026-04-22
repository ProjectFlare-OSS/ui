package defpackage;

import android.graphics.drawable.Drawable;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fq2 {
    public final String a;
    public final String b;
    public final Drawable c;
    public LinkedList d;
    public boolean e;

    public fq2(String str, String str2, Drawable drawable, LinkedList linkedList, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = drawable;
        this.d = linkedList;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq2)) {
            return false;
        }
        fq2 fq2Var = (fq2) obj;
        return this.a.equals(fq2Var.a) && this.b.equals(fq2Var.b) && this.c.equals(fq2Var.c) && um1.d(this.d, fq2Var.d) && this.e == fq2Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ((this.c.hashCode() + s82.k(this.a.hashCode() * 31, this.b, 31)) * 31)) * 31);
    }

    public final String toString() {
        LinkedList linkedList = this.d;
        boolean z = this.e;
        StringBuilder sbT = pk4.t("ParentData(packageName=", this.a, ", appName=", this.b, ", icon=");
        sbT.append(this.c);
        sbT.append(", children=");
        sbT.append(linkedList);
        sbT.append(", isExpanded=");
        return s82.u(sbT, z, ")");
    }
}

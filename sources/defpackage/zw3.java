package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zw3 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public zw3(String str, String str2, String str3, List list, List list2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zw3)) {
            return false;
        }
        zw3 zw3Var = (zw3) obj;
        if (um1.d(this.a, zw3Var.a) && um1.d(this.b, zw3Var.b) && um1.d(this.c, zw3Var.c) && um1.d(this.d, zw3Var.d)) {
            return um1.d(this.e, zw3Var.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + s82.k(s82.k(this.a.hashCode() * 31, this.b, 31), this.c, 31)) * 31);
    }

    public final String toString() {
        return cs3.A(cs3.C("\n            |ForeignKey {\n            |   referenceTable = '" + this.a + "',\n            |   onDelete = '" + this.b + "',\n            |   onUpdate = '" + this.c + "',\n            |   columnNames = {" + q74.F(l50.Z(this.d)) + "\n            |   referenceColumnNames = {" + q74.E(l50.Z(this.e)) + "\n            |}\n        "));
    }
}

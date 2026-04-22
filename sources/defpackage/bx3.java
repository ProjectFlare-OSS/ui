package defpackage;

import java.util.AbstractSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bx3 {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public bx3(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.a = str;
        this.b = map;
        this.c = abstractSet;
        this.d = abstractSet2;
    }

    public static final bx3 a(e81 e81Var, String str) {
        return z34.L(new uu3(e81Var), str);
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bx3)) {
            return false;
        }
        bx3 bx3Var = (bx3) obj;
        if (!this.a.equals(bx3Var.a) || !this.b.equals(bx3Var.b) || !um1.d(this.c, bx3Var.c)) {
            return false;
        }
        Set set2 = this.d;
        if (set2 == null || (set = bx3Var.d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.a);
        sb.append("',\n            |    columns = {");
        sb.append(q74.l(l50.a0(this.b.values(), new w41(19))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(q74.l(this.c));
        sb.append("\n            |    indices = {");
        Set set = this.d;
        sb.append(q74.l(set != null ? l50.a0(set, new w41(20)) : cw0.a));
        sb.append("\n            |}\n        ");
        return cs3.C(sb.toString());
    }
}

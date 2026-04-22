package defpackage;

import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pt1 {
    public final List a;
    public final f12 b;
    public final String c;
    public final long d;
    public final int e;
    public final long f;
    public final String g;
    public final List h;
    public final kg i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final cg q;
    public final ly2 r;
    public final dg s;
    public final List t;
    public final int u;
    public final boolean v;
    public final b93 w;
    public final jg x;
    public final int y;

    public pt1(List list, f12 f12Var, String str, long j, int i, long j2, String str2, List list2, kg kgVar, int i2, int i3, int i4, float f, float f2, float f3, float f4, cg cgVar, ly2 ly2Var, List list3, int i5, dg dgVar, boolean z, b93 b93Var, jg jgVar, int i6) {
        this.a = list;
        this.b = f12Var;
        this.c = str;
        this.d = j;
        this.e = i;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = kgVar;
        this.j = i2;
        this.k = i3;
        this.l = i4;
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = cgVar;
        this.r = ly2Var;
        this.t = list3;
        this.u = i5;
        this.s = dgVar;
        this.v = z;
        this.w = b93Var;
        this.x = jgVar;
        this.y = i6;
    }

    public final String a(String str) {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(this.c);
        sb.append("\n");
        long j = this.f;
        f12 f12Var = this.b;
        pt1 pt1Var = (pt1) f12Var.i.c(j);
        if (pt1Var != null) {
            sb.append("\t\tParents: ");
            sb.append(pt1Var.c);
            for (pt1 pt1Var2 = (pt1) f12Var.i.c(pt1Var.f); pt1Var2 != null; pt1Var2 = (pt1) f12Var.i.c(pt1Var2.f)) {
                sb.append("->");
                sb.append(pt1Var2.c);
            }
            sb.append(str);
            sb.append("\n");
        }
        List list = this.h;
        if (!list.isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(list.size());
            sb.append("\n");
        }
        int i2 = this.j;
        if (i2 != 0 && (i = this.k) != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(this.l)));
        }
        List list2 = this.a;
        if (!list2.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (Object obj : list2) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(obj);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public final String toString() {
        return a("");
    }
}

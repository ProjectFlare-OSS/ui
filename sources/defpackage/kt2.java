package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class kt2 implements ng3, ry {
    public final String a;
    public final ma1 b;
    public final int c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final ku1 i;
    public final ku1 j;
    public final ku1 k;

    public kt2(String str, ma1 ma1Var, int i) {
        this.a = str;
        this.b = ma1Var;
        this.c = i;
        String[] strArr = new String[i];
        final int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            strArr[i3] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i4 = this.c;
        this.f = new List[i4];
        this.g = new boolean[i4];
        this.h = dw0.a;
        o81 o81Var = new o81(this) { // from class: jt2
            public final /* synthetic */ kt2 b;

            {
                this.b = this;
            }

            @Override // defpackage.o81
            public final Object invoke() {
                int i5 = i2;
                kt2 kt2Var = this.b;
                switch (i5) {
                    case 0:
                        return kt2Var.b.c();
                    default:
                        return Integer.valueOf(ei4.p(kt2Var, (ng3[]) kt2Var.j.getValue()));
                }
            }
        };
        su1 su1Var = su1.a;
        this.i = n52.v(su1Var, o81Var);
        this.j = n52.v(su1Var, new r5(15, this));
        final int i5 = 1;
        this.k = n52.v(su1Var, new o81(this) { // from class: jt2
            public final /* synthetic */ kt2 b;

            {
                this.b = this;
            }

            @Override // defpackage.o81
            public final Object invoke() {
                int i52 = i5;
                kt2 kt2Var = this.b;
                switch (i52) {
                    case 0:
                        return kt2Var.b.c();
                    default:
                        return Integer.valueOf(ei4.p(kt2Var, (ng3[]) kt2Var.j.getValue()));
                }
            }
        });
    }

    @Override // defpackage.ng3
    public final String a() {
        return this.a;
    }

    @Override // defpackage.ry
    public final Set b() {
        return this.h.keySet();
    }

    @Override // defpackage.ng3
    public final boolean c() {
        return false;
    }

    @Override // defpackage.ng3
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.ng3
    public final n52 e() {
        return ls3.g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kt2) {
            ng3 ng3Var = (ng3) obj;
            if (this.a.equals(ng3Var.a()) && Arrays.equals((ng3[]) this.j.getValue(), (ng3[]) ((kt2) obj).j.getValue())) {
                int iF = ng3Var.f();
                int i = this.c;
                if (i == iF) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (um1.d(i(i2).a(), ng3Var.i(i2).a()) && um1.d(i(i2).e(), ng3Var.i(i2).e())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.ng3
    public final int f() {
        return this.c;
    }

    @Override // defpackage.ng3
    public final String g(int i) {
        return this.e[i];
    }

    @Override // defpackage.ng3
    public final List getAnnotations() {
        return cw0.a;
    }

    @Override // defpackage.ng3
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? cw0.a : list;
    }

    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // defpackage.ng3
    public final ng3 i(int i) {
        return ((er1[]) this.i.getValue())[i].d();
    }

    @Override // defpackage.ng3
    public boolean isInline() {
        return false;
    }

    @Override // defpackage.ng3
    public final boolean j(int i) {
        return this.g[i];
    }

    public final void k(String str, boolean z) {
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = map;
        }
    }

    public final String toString() {
        return l50.T(ll0.Q(0, this.c), ", ", this.a.concat("("), ")", 0, new h(18, this), 24);
    }
}

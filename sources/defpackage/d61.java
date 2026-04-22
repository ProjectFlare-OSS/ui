package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d61 implements Comparable {
    public static final d61 b;
    public static final d61 c;
    public final int a;

    static {
        d61 d61Var = new d61(100);
        d61 d61Var2 = new d61(200);
        d61 d61Var3 = new d61(300);
        d61 d61Var4 = new d61(400);
        d61 d61Var5 = new d61(500);
        d61 d61Var6 = new d61(600);
        b = d61Var6;
        d61 d61Var7 = new d61(700);
        d61 d61Var8 = new d61(800);
        d61 d61Var9 = new d61(900);
        c = d61Var4;
        ei4.s(d61Var, d61Var2, d61Var3, d61Var4, d61Var5, d61Var6, d61Var7, d61Var8, d61Var9);
    }

    public d61(int i) {
        this.a = i;
        boolean z = false;
        if (1 <= i && i < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        nk1.a("Font weight can be in range [1, 1000]. Current value: " + i);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return um1.g(this.a, ((d61) obj).a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d61) {
            return this.a == ((d61) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return s82.s(new StringBuilder("FontWeight(weight="), this.a, ')');
    }
}

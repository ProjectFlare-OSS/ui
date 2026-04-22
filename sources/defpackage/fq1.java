package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fq1 extends xp1 {
    public final jx1 a;

    public fq1() {
        w41 w41Var = jx1.i;
        this.a = new jx1(false);
    }

    public final xp1 A(String str) {
        return (xp1) this.a.get(str);
    }

    public final pp1 B(String str) {
        return (pp1) this.a.get(str);
    }

    public final fq1 D(String str) {
        return (fq1) this.a.get(str);
    }

    public final boolean E() {
        return this.a.containsKey("ping_strategy");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof fq1) && ((fq1) obj).a.equals(this.a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void t(String str, xp1 xp1Var) {
        if (xp1Var == null) {
            xp1Var = eq1.a;
        }
        this.a.put(str, xp1Var);
    }

    public final void u(Number number, String str) {
        t(str, new iq1(number));
    }

    public final void v(String str, Boolean bool) {
        t(str, bool == null ? eq1.a : new iq1(bool));
    }

    public final void w(String str, String str2) {
        t(str, str2 == null ? eq1.a : new iq1(str2));
    }

    @Override // defpackage.xp1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final fq1 a() {
        fq1 fq1Var = new fq1();
        for (Map.Entry entry : (hx1) this.a.entrySet()) {
            fq1Var.t((String) entry.getKey(), ((xp1) entry.getValue()).a());
        }
        return fq1Var;
    }

    public final hx1 z() {
        return (hx1) this.a.entrySet();
    }
}

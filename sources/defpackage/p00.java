package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p00 {
    public static final p00 c = new p00(l50.h0(new ArrayList()), null);
    public final Set a;
    public final qg0 b;

    public p00(Set set, qg0 qg0Var) {
        this.a = set;
        this.b = qg0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p00)) {
            return false;
        }
        p00 p00Var = (p00) obj;
        return p00Var.a.equals(this.a) && um1.d(p00Var.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + 1517) * 41;
        qg0 qg0Var = this.b;
        return iHashCode + (qg0Var != null ? qg0Var.hashCode() : 0);
    }
}

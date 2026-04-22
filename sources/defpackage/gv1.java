package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gv1 extends sp2 {
    public final ly2 a;

    public gv1(ly2 ly2Var) {
        this.a = ly2Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return ((bs1) this.a.c).A() != ol2.RAW;
    }

    public final boolean equals(Object obj) {
        bs1 bs1Var = (bs1) this.a.c;
        if (!(obj instanceof gv1)) {
            return false;
        }
        ly2 ly2Var = ((gv1) obj).a;
        ol2 ol2VarA = bs1Var.A();
        bs1 bs1Var2 = (bs1) ly2Var.c;
        return ol2VarA.equals(bs1Var2.A()) && bs1Var.B().equals(bs1Var2.B()) && bs1Var.C().equals(bs1Var2.C());
    }

    public final int hashCode() {
        ly2 ly2Var = this.a;
        return Objects.hash((bs1) ly2Var.c, (my) ly2Var.b);
    }

    public final String toString() {
        bs1 bs1Var = (bs1) this.a.c;
        String strB = bs1Var.B();
        int iOrdinal = bs1Var.A().ordinal();
        return s82.r("(typeUrl=", strB, ", outputPrefixType=", iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? "UNKNOWN" : "CRUNCHY" : "RAW" : "LEGACY" : "TINK", ")");
    }
}

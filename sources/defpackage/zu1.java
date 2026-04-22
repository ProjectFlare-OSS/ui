package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zu1 extends w7 {
    public final String a;
    public final g8 b;

    public zu1(String str, g8 g8Var) {
        this.a = str;
        this.b = g8Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.b != g8.n;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zu1) {
            zu1 zu1Var = (zu1) obj;
            return zu1Var.a.equals(this.a) && zu1Var.b == this.b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(zu1.class, this.a, this.b);
    }

    public final String toString() {
        return "LegacyKmsAead Parameters (keyUri: " + this.a + ", variant: " + this.b + ")";
    }
}

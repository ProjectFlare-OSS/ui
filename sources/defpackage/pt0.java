package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pt0 extends l22 {
    public final ot0 a;

    public pt0(ot0 ot0Var) {
        this.a = ot0Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.a != ot0.e;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof pt0) && ((pt0) obj).a == this.a;
    }

    public final int hashCode() {
        return Objects.hash(pt0.class, this.a);
    }

    public final String toString() {
        return "Ed25519 Parameters (variant: " + this.a + ")";
    }
}

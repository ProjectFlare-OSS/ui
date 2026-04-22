package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ai4 extends w7 {
    public final n9 a;

    public ai4(n9 n9Var) {
        this.a = n9Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.a != n9.k;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ai4) && ((ai4) obj).a == this.a;
    }

    public final int hashCode() {
        return Objects.hash(ai4.class, this.a);
    }

    public final String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.a + ")";
    }
}

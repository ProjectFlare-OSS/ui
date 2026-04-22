package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x00 extends w7 {
    public final v8 a;

    public x00(v8 v8Var) {
        this.a = v8Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.a != v8.h;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof x00) && ((x00) obj).a == this.a;
    }

    public final int hashCode() {
        return Objects.hash(x00.class, this.a);
    }

    public final String toString() {
        return "ChaCha20Poly1305 Parameters (variant: " + this.a + ")";
    }
}

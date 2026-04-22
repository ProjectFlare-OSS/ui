package defpackage;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rh4 extends w7 {
    public final v8 a;
    public final int b;

    public rh4(v8 v8Var, int i) {
        this.a = v8Var;
        this.b = i;
    }

    public static rh4 b(v8 v8Var, int i) throws GeneralSecurityException {
        if (i >= 8 && i <= 12) {
            return new rh4(v8Var, i);
        }
        ki4.s("Salt size must be between 8 and 12 bytes");
        return null;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.a != v8.p;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rh4)) {
            return false;
        }
        rh4 rh4Var = (rh4) obj;
        return rh4Var.a == this.a && rh4Var.b == this.b;
    }

    public final int hashCode() {
        return Objects.hash(rh4.class, this.a, Integer.valueOf(this.b));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("X-AES-GCM Parameters (variant: ");
        sb.append(this.a);
        sb.append("salt_size_bytes: ");
        return pk4.n(sb, this.b, ")");
    }
}

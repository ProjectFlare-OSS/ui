package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hw0 {
    public final kw0 a;
    public final byte[] b;

    public hw0(kw0 kw0Var, byte[] bArr) {
        if (kw0Var == null) {
            ki4.q("encoding is null");
            throw null;
        }
        if (bArr == null) {
            ki4.q("bytes is null");
            throw null;
        }
        this.a = kw0Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hw0)) {
            return false;
        }
        hw0 hw0Var = (hw0) obj;
        if (this.a.equals(hw0Var.a)) {
            return Arrays.equals(this.b, hw0Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}

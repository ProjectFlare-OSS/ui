package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cv1 extends w7 {
    public final v8 a;
    public final String b;
    public final u8 c;
    public final w7 d;

    public cv1(v8 v8Var, String str, u8 u8Var, w7 w7Var) {
        this.a = v8Var;
        this.b = str;
        this.c = u8Var;
        this.d = w7Var;
    }

    @Override // defpackage.sp2
    public final boolean a() {
        return this.a != v8.n;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cv1) {
            cv1 cv1Var = (cv1) obj;
            return cv1Var.c == this.c && cv1Var.d.equals(this.d) && cv1Var.b.equals(this.b) && cv1Var.a == this.a;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(cv1.class, this.b, this.c, this.d, this.a);
    }

    public final String toString() {
        return "LegacyKmsEnvelopeAead Parameters (kekUri: " + this.b + ", dekParsingStrategy: " + this.c + ", dekParametersForNewKeys: " + this.d + ", variant: " + this.a + ")";
    }
}

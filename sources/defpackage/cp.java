package defpackage;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cp {
    public final String a;
    public final byte[] b;
    public final dx2 c;

    public cp(String str, byte[] bArr, dx2 dx2Var) {
        this.a = str;
        this.b = bArr;
        this.c = dx2Var;
    }

    public static s15 a() {
        s15 s15Var = new s15(11, false);
        s15Var.d = dx2.a;
        return s15Var;
    }

    public final cp b(dx2 dx2Var) {
        s15 s15VarA = a();
        s15VarA.y(this.a);
        if (dx2Var == null) {
            ki4.q("Null priority");
            return null;
        }
        s15VarA.d = dx2Var;
        s15VarA.c = this.b;
        return s15VarA.i();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cp) {
            cp cpVar = (cp) obj;
            if (this.a.equals(cpVar.a) && Arrays.equals(this.b, cpVar.b) && this.c.equals(cpVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return pk4.p(sb, strEncodeToString, ")");
    }
}

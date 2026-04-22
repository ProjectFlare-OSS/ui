package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qw2 {
    public final int a;
    public final Object b;
    public final long c;

    public qw2(int i, Object obj) {
        long jHashCode = UUID.randomUUID().hashCode();
        obj.getClass();
        this.a = i;
        this.b = obj;
        this.c = jHashCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qw2)) {
            return false;
        }
        qw2 qw2Var = (qw2) obj;
        return this.a == qw2Var.a && um1.d(this.b, qw2Var.b) && this.c == qw2Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PreviewData(itemType=");
        sb.append(this.a);
        sb.append(", data=");
        sb.append(this.b);
        sb.append(", uniqueId=");
        return pk4.o(sb, this.c, ")");
    }
}

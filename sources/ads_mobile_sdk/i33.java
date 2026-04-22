package ads_mobile_sdk;

import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i33 {
    public final UUID a;
    public final h32[] b;

    public i33(UUID uuid, h32[] h32VarArr) {
        uuid.getClass();
        h32VarArr.getClass();
        this.a = uuid;
        this.b = h32VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i33)) {
            return false;
        }
        i33 i33Var = (i33) obj;
        return defpackage.um1.d(this.a, i33Var.a) && defpackage.um1.d(this.b, i33Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TraceSnapshot(rootTraceId=" + this.a + ", perTraceMeta=" + Arrays.toString(this.b) + ")";
    }
}

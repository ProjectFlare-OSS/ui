package defpackage;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t82 implements vd0 {
    public final int a;
    public final boolean b;

    public t82(int i, String str, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // defpackage.vd0
    public final md0 a(u12 u12Var, f12 f12Var, pr prVar) {
        if (((HashSet) u12Var.l.b).contains(v12.a)) {
            return new u82(this);
        }
        h02.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MergePaths{mode=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "EXCLUDE_INTERSECTIONS" : "INTERSECT" : "SUBTRACT" : "ADD" : "MERGE");
        sb.append('}');
        return sb.toString();
    }
}

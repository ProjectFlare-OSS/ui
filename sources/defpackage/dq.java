package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dq {

    @wg3("backup_version")
    private final int a;

    @wg3("prefs")
    private final Map<String, eq> b;

    @wg3("shortcuts")
    private final zk3[] c;

    public dq(int i, HashMap map, zk3[] zk3VarArr) {
        this.a = i;
        this.b = map;
        this.c = zk3VarArr;
    }

    public final int a() {
        return this.a;
    }

    public final Map b() {
        return this.b;
    }

    public final zk3[] c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dq)) {
            return false;
        }
        dq dqVar = (dq) obj;
        return this.a == dqVar.a && um1.d(this.b, dqVar.b) && um1.d(this.c, dqVar.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Map<String, eq> map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        zk3[] zk3VarArr = this.c;
        return iHashCode2 + (zk3VarArr != null ? Arrays.hashCode(zk3VarArr) : 0);
    }

    public final String toString() {
        int i = this.a;
        Map<String, eq> map = this.b;
        String string = Arrays.toString(this.c);
        StringBuilder sb = new StringBuilder("BackupData(backupVersion=");
        sb.append(i);
        sb.append(", prefs=");
        sb.append(map);
        sb.append(", shortcuts=");
        return pk4.p(sb, string, ")");
    }
}

package defpackage;

import com.tombayley.volumepanel.app.ui.views.PermissionSwitch;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tr2 {
    public final sr2 a;
    public final PermissionSwitch b;

    public tr2(sr2 sr2Var, PermissionSwitch permissionSwitch) {
        this.a = sr2Var;
        this.b = permissionSwitch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tr2) {
            tr2 tr2Var = (tr2) obj;
            return this.a.equals(tr2Var.a) && this.b == tr2Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PermissionItem(info=" + this.a + ", view=" + this.b + ")";
    }
}

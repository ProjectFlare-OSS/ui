package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ll {
    public final String a;
    public final boolean b;

    public ll(String str) {
        this.a = str;
        this.b = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ll)) {
            return false;
        }
        ll llVar = (ll) obj;
        return um1.d(this.a, llVar.a) && this.b == llVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SettingItem(title=" + this.a + ", checked=" + this.b + ")";
    }

    public ll(String str, boolean z) {
        this.a = str;
        this.b = z;
    }
}

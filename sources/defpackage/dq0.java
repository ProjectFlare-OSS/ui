package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dq0 {
    public final Integer a;
    public final boolean b;

    public dq0(Integer num) {
        boolean z = num.intValue() != 1;
        this.a = num;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dq0)) {
            return false;
        }
        dq0 dq0Var = (dq0) obj;
        return this.a.equals(dq0Var.a) && this.b == dq0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + ((this.a.hashCode() + (Boolean.hashCode(true) * 31)) * 31);
    }

    public final String toString() {
        return "DnDChangedEvent(doesDeviceHaveDnd=true, state=" + this.a + ", isDndOn=" + this.b + ")";
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wj5 {
    public final j45 a;
    public final l35 b;
    public final h85 d;
    public final Object c = new Object();
    public boolean e = false;

    public wj5(j45 j45Var, l35 l35Var, h85 h85Var) {
        this.a = j45Var;
        this.b = l35Var;
        this.d = h85Var;
    }

    public final boolean a() {
        boolean z;
        j45 j45Var = this.a;
        if (!j45Var.b.getBoolean("is_pub_misconfigured", false)) {
            synchronized (this.c) {
                z = this.e;
            }
            int i = !z ? 0 : j45Var.b.getInt("consent_status", 0);
            if (i != 1 && i != 3) {
                return false;
            }
        }
        return true;
    }
}

package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m62 {
    public final Bundle a;
    public s62 b;

    public m62(s62 s62Var, boolean z) {
        if (s62Var == null) {
            xw.l("selector must not be null");
            throw null;
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = s62Var;
        bundle.putBundle("selector", s62Var.a);
        bundle.putBoolean("activeScan", z);
    }

    public final void a() {
        if (this.b == null) {
            Bundle bundle = this.a.getBundle("selector");
            s62 s62Var = null;
            if (bundle != null) {
                s62Var = new s62(bundle, null);
            } else {
                s62 s62Var2 = s62.c;
            }
            this.b = s62Var;
            if (s62Var == null) {
                this.b = s62.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m62) {
            m62 m62Var = (m62) obj;
            a();
            s62 s62Var = this.b;
            m62Var.a();
            if (s62Var.equals(m62Var.b) && b() == m62Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        a();
        return (b() ? 1 : 0) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveryRequest{ selector=");
        a();
        sb.append(this.b);
        sb.append(", activeScan=");
        sb.append(b());
        sb.append(", isValid=");
        a();
        this.b.a();
        return s82.u(sb, !r2.b.contains(null), " }");
    }
}

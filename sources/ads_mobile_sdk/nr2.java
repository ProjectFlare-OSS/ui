package ads_mobile_sdk;

import defpackage.d25;
import defpackage.pl3;
import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nr2 implements d25 {
    public final String a;

    public nr2(String str) {
        this.a = str;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        pl3Var.M = this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nr2) && defpackage.um1.d(this.a, ((nr2) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return s82.q("SignalGenerationResponseKeySignal(encryptionKey=", this.a, ")");
    }
}

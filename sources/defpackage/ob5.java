package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ob5 extends x85 {
    public final bl5 a;

    public ob5(uk ukVar) {
        this.a = ukVar;
    }

    @Override // defpackage.l95
    public final void c(String str, String str2, Bundle bundle, long j) {
        ((ol5) this.a).a(str, str2, bundle, j);
    }

    @Override // defpackage.l95
    public final int k() {
        return System.identityHashCode(this.a);
    }
}

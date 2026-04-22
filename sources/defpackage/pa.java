package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pa extends z34 {
    @Override // defpackage.z34
    public final void k(na naVar, Set set) {
        synchronized (naVar) {
            try {
                if (naVar.h == null) {
                    naVar.h = set;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.z34
    public final int p(na naVar) {
        int i;
        synchronized (naVar) {
            i = naVar.i - 1;
            naVar.i = i;
        }
        return i;
    }
}

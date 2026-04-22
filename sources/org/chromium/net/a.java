package org.chromium.net;

import defpackage.ug0;
import java.util.Comparator;
import org.chromium.net.CronetEngine;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ug0 ug0Var = (ug0) obj;
        ug0 ug0Var2 = (ug0) obj2;
        if (CronetProvider.PROVIDER_NAME_FALLBACK.equals(ug0Var.a.getName())) {
            return 1;
        }
        if (CronetProvider.PROVIDER_NAME_FALLBACK.equals(ug0Var2.a.getName())) {
            return -1;
        }
        return -CronetEngine.Builder.compareVersions(ug0Var.a.getVersion(), ug0Var2.a.getVersion());
    }
}

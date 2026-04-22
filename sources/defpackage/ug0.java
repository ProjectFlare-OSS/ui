package defpackage;

import org.chromium.net.CronetProvider;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ug0 {
    public CronetProvider a;
    public og0 b;

    public final boolean equals(Object obj) {
        return (obj instanceof ug0) && this.a.equals(((ug0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

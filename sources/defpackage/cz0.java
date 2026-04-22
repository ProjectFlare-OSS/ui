package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cz0 extends zb3 {
    public final HashMap e = new HashMap();

    @Override // defpackage.zb3
    public final wb3 a(Object obj) {
        return (wb3) this.e.get(obj);
    }

    @Override // defpackage.zb3
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.e.remove(obj);
        return objB;
    }
}

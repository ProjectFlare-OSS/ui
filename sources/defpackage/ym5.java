package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ym5 {
    public static final xl a = new xl(0);

    public static synchronized void a() {
        xl xlVar = a;
        Iterator it = ((wl) xlVar.values()).iterator();
        if (it.hasNext()) {
            ((ym5) it.next()).getClass();
            throw null;
        }
        xlVar.clear();
    }
}

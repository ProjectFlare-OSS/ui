package defpackage;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qa extends e1 {
    public static final z34 j;
    public static final Logger k = Logger.getLogger(qa.class.getName());
    public volatile Set h;
    public volatile int i;

    static {
        z34 paVar;
        try {
            paVar = new oa(AtomicReferenceFieldUpdater.newUpdater(qa.class, Set.class, "h"), AtomicIntegerFieldUpdater.newUpdater(qa.class, "i"));
            e = null;
        } catch (Error | RuntimeException e) {
            e = e;
            paVar = new pa();
        }
        j = paVar;
        if (e != null) {
            k.log(Level.SEVERE, "SafeAtomicHelper is broken!", e);
        }
    }
}

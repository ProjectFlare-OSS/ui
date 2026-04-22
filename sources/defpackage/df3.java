package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class df3 {
    public static final bf3 a = new bf3(new byte[0], 0, 0, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(bf3 bf3Var) {
        bf3Var.getClass();
        if (bf3Var.f != null || bf3Var.g != null) {
            xw.l("Failed requirement.");
            return;
        }
        if (bf3Var.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        bf3 bf3Var2 = a;
        bf3 bf3Var3 = (bf3) atomicReference.getAndSet(bf3Var2);
        if (bf3Var3 == bf3Var2) {
            return;
        }
        int i = bf3Var3 != null ? bf3Var3.c : 0;
        if (i >= 65536) {
            atomicReference.set(bf3Var3);
            return;
        }
        bf3Var.f = bf3Var3;
        bf3Var.b = 0;
        bf3Var.c = i + UserMetadata.MAX_INTERNAL_KEY_SIZE;
        atomicReference.set(bf3Var);
    }

    public static final bf3 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        bf3 bf3Var = a;
        bf3 bf3Var2 = (bf3) atomicReference.getAndSet(bf3Var);
        if (bf3Var2 == bf3Var) {
            return new bf3();
        }
        if (bf3Var2 == null) {
            atomicReference.set(null);
            return new bf3();
        }
        atomicReference.set(bf3Var2.f);
        bf3Var2.f = null;
        bf3Var2.c = 0;
        return bf3Var2;
    }
}

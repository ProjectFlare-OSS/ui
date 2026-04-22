package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b11 extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b11(String str) {
        super(str);
        n95.h(str, "Detail message must not be empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b11(String str, Throwable th) {
        super(str, th);
        n95.h(str, "Detail message must not be empty");
    }
}

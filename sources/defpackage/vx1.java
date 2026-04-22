package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vx1 {
    public static final tx1 a;
    public static final tx1 b;

    static {
        ny2 ny2Var = ny2.c;
        tx1 tx1Var = null;
        try {
            tx1Var = (tx1) Class.forName("com.google.crypto.tink.shaded.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = tx1Var;
        b = new tx1();
    }
}

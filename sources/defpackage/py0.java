package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class py0 {
    public static final my0 a = new my0();
    public static final my0 b;

    static {
        ny2 ny2Var = ny2.c;
        my0 my0Var = null;
        try {
            my0Var = (my0) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = my0Var;
    }
}

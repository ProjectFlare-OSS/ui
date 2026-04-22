package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qy0 {
    public static final ny0 a = new ny0();
    public static final ny0 b;

    static {
        ny0 ny0Var = null;
        try {
            ny0Var = (ny0) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = ny0Var;
    }
}

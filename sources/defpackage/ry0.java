package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ry0 {
    public static final oy0 a = new oy0();
    public static final oy0 b;

    static {
        qy2 qy2Var = qy2.c;
        oy0 oy0Var = null;
        try {
            oy0Var = (oy0) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = oy0Var;
    }
}

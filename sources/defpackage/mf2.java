package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mf2 {
    public static final jf2 a;
    public static final jf2 b;

    static {
        jf2 jf2Var = null;
        try {
            jf2Var = (jf2) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = jf2Var;
        b = new jf2();
    }
}

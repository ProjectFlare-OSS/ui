package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wx1 {
    public static final ux1 a;
    public static final ux1 b;

    static {
        qy2 qy2Var = qy2.c;
        ux1 ux1Var = null;
        try {
            ux1Var = (ux1) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ux1Var;
        b = new ux1();
    }
}

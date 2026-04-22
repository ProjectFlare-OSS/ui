package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nf2 {
    public static final kf2 a;
    public static final kf2 b;

    static {
        qy2 qy2Var = qy2.c;
        kf2 kf2Var = null;
        try {
            kf2Var = (kf2) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = kf2Var;
        b = new kf2();
    }
}

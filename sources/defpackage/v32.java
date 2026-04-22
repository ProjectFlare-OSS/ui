package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v32 {
    public static final s32 a;
    public static final s32 b;

    static {
        qy2 qy2Var = qy2.c;
        s32 s32Var = null;
        try {
            s32Var = (s32) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = s32Var;
        b = new s32();
    }
}

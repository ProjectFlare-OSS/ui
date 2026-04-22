package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t32 {
    public static final q32 a;
    public static final q32 b;

    static {
        ny2 ny2Var = ny2.c;
        q32 q32Var = null;
        try {
            q32Var = (q32) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = q32Var;
        b = new q32();
    }
}

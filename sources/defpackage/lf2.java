package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lf2 {
    public static final if2 a;
    public static final if2 b;

    static {
        ny2 ny2Var = ny2.c;
        if2 if2Var = null;
        try {
            if2Var = (if2) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = if2Var;
        b = new if2();
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yl {
    public static final int a;

    static {
        Object i73Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            i73Var = is3.L(property);
        } catch (Throwable th) {
            i73Var = new i73(th);
        }
        if (i73Var instanceof i73) {
            i73Var = null;
        }
        Integer num = (Integer) i73Var;
        a = num != null ? num.intValue() : 2097152;
    }
}

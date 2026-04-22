package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x33 {
    public static final y33 a;

    static {
        y33 y33Var = null;
        try {
            y33Var = (y33) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (y33Var == null) {
            y33Var = new y33();
        }
        a = y33Var;
    }

    public static u30 a(Class cls) {
        a.getClass();
        return new u30(cls);
    }
}

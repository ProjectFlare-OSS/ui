package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dx2 {
    public static final dx2 a;
    public static final dx2 b;
    public static final dx2 c;
    public static final /* synthetic */ dx2[] d;

    static {
        dx2 dx2Var = new dx2("DEFAULT", 0);
        a = dx2Var;
        dx2 dx2Var2 = new dx2("VERY_LOW", 1);
        b = dx2Var2;
        dx2 dx2Var3 = new dx2("HIGHEST", 2);
        c = dx2Var3;
        d = new dx2[]{dx2Var, dx2Var2, dx2Var3};
    }

    public static dx2 valueOf(String str) {
        return (dx2) Enum.valueOf(dx2.class, str);
    }

    public static dx2[] values() {
        return (dx2[]) d.clone();
    }
}

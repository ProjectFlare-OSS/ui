package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t41 {
    public static final t41 a;
    public static final t41 b;
    public static final t41 c;
    public static final /* synthetic */ t41[] d;

    static {
        t41 t41Var = new t41("Active", 0);
        a = t41Var;
        t41 t41Var2 = new t41("ActiveParent", 1);
        b = t41Var2;
        t41 t41Var3 = new t41("Captured", 2);
        t41 t41Var4 = new t41("Inactive", 3);
        c = t41Var4;
        d = new t41[]{t41Var, t41Var2, t41Var3, t41Var4};
    }

    public static t41 valueOf(String str) {
        return (t41) Enum.valueOf(t41.class, str);
    }

    public static t41[] values() {
        return (t41[]) d.clone();
    }
}

package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fs5 {
    public static final fs5 a;
    public static final fs5 b;
    public static final /* synthetic */ fs5[] c;

    static {
        fs5 fs5Var = new fs5("CONSENT", 0);
        a = fs5Var;
        fs5 fs5Var2 = new fs5("LEGITIMATE_INTEREST", 1);
        fs5 fs5Var3 = new fs5("FLEXIBLE_CONSENT", 2);
        fs5 fs5Var4 = new fs5("FLEXIBLE_LEGITIMATE_INTEREST", 3);
        b = fs5Var4;
        c = new fs5[]{fs5Var, fs5Var2, fs5Var3, fs5Var4};
    }

    public static fs5[] values() {
        return (fs5[]) c.clone();
    }
}

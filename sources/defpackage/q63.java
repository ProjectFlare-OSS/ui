package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q63 {
    public static final q63 a;
    public static final q63 b;
    public static final /* synthetic */ q63[] c;

    static {
        q63 q63Var = new q63("Ltr", 0);
        a = q63Var;
        q63 q63Var2 = new q63("Rtl", 1);
        b = q63Var2;
        c = new q63[]{q63Var, q63Var2};
    }

    public static q63 valueOf(String str) {
        return (q63) Enum.valueOf(q63.class, str);
    }

    public static q63[] values() {
        return (q63[]) c.clone();
    }
}

package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tt3 {
    public static final tt3 a;
    public static final tt3 b;
    public static final /* synthetic */ tt3[] c;

    static {
        tt3 tt3Var = new tt3("SOLID", 0);
        a = tt3Var;
        tt3 tt3Var2 = new tt3("GRADIENT", 1);
        b = tt3Var2;
        c = new tt3[]{tt3Var, tt3Var2};
    }

    public static tt3 valueOf(String str) {
        return (tt3) Enum.valueOf(tt3.class, str);
    }

    public static tt3[] values() {
        return (tt3[]) c.clone();
    }
}

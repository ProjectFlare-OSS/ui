package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fk3 {
    public static final fk3 a;
    public static final fk3 b;
    public static final /* synthetic */ fk3[] c;

    static {
        fk3 fk3Var = new fk3("GENERAL", 0);
        a = fk3Var;
        fk3 fk3Var2 = new fk3("FALLBACK", 1);
        b = fk3Var2;
        c = new fk3[]{fk3Var, fk3Var2};
    }

    public static fk3 valueOf(String str) {
        return (fk3) Enum.valueOf(fk3.class, str);
    }

    public static fk3[] values() {
        return (fk3[]) c.clone();
    }
}

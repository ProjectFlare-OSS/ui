package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wi1 {
    public static final wi1 a;
    public static final wi1 b;
    public static final wi1 c;
    public static final /* synthetic */ wi1[] d;

    static {
        wi1 wi1Var = new wi1("Heart", 0);
        a = wi1Var;
        wi1 wi1Var2 = new wi1("Thumb", 1);
        b = wi1Var2;
        wi1 wi1Var3 = new wi1("Star", 2);
        c = wi1Var3;
        d = new wi1[]{wi1Var, wi1Var2, wi1Var3};
    }

    public static wi1 valueOf(String str) {
        return (wi1) Enum.valueOf(wi1.class, str);
    }

    public static wi1[] values() {
        return (wi1[]) d.clone();
    }
}

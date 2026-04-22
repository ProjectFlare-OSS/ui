package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class th3 {
    public static final th3 a;
    public static final th3 b;
    public static final /* synthetic */ th3[] c;

    static {
        th3 th3Var = new th3("CRASHLYTICS", 0);
        a = th3Var;
        th3 th3Var2 = new th3("PERFORMANCE", 1);
        b = th3Var2;
        c = new th3[]{th3Var, th3Var2, new th3("MATT_SAYS_HI", 2)};
    }

    public static th3 valueOf(String str) {
        return (th3) Enum.valueOf(th3.class, str);
    }

    public static th3[] values() {
        return (th3[]) c.clone();
    }
}

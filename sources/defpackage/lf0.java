package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lf0 {
    public static final lf0 a;
    public static final /* synthetic */ lf0[] b;

    static {
        lf0 lf0Var = new lf0("COROUTINE_SUSPENDED", 0);
        a = lf0Var;
        b = new lf0[]{lf0Var, new lf0("UNDECIDED", 1), new lf0("RESUMED", 2)};
    }

    public static lf0 valueOf(String str) {
        return (lf0) Enum.valueOf(lf0.class, str);
    }

    public static lf0[] values() {
        return (lf0[]) b.clone();
    }
}

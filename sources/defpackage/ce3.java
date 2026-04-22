package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ce3 {
    public static final ce3 a;
    public static final ce3 b;
    public static final /* synthetic */ ce3[] c;

    static {
        ce3 ce3Var = new ce3("SERVICE_NOT_READY", 0);
        a = ce3Var;
        ce3 ce3Var2 = new ce3("OTHER", 1);
        b = ce3Var2;
        c = new ce3[]{ce3Var, ce3Var2};
    }

    public static ce3 valueOf(String str) {
        return (ce3) Enum.valueOf(ce3.class, str);
    }

    public static ce3[] values() {
        return (ce3[]) c.clone();
    }
}

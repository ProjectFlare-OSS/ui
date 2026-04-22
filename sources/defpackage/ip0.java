package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ip0 {
    public static final ip0 a;
    public static final ip0 b;
    public static final ip0 c;
    public static final /* synthetic */ ip0[] d;

    static {
        ip0 ip0Var = new ip0("Vertical", 0);
        a = ip0Var;
        ip0 ip0Var2 = new ip0("Horizontal", 1);
        b = ip0Var2;
        ip0 ip0Var3 = new ip0("Both", 2);
        c = ip0Var3;
        d = new ip0[]{ip0Var, ip0Var2, ip0Var3};
    }

    public static ip0 valueOf(String str) {
        return (ip0) Enum.valueOf(ip0.class, str);
    }

    public static ip0[] values() {
        return (ip0[]) d.clone();
    }
}

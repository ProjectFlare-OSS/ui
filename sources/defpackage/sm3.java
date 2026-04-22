package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sm3 {
    public static final sm3 a;
    public static final sm3 b;
    public static final /* synthetic */ sm3[] c;

    static {
        sm3 sm3Var = new sm3("FILL", 0);
        a = sm3Var;
        sm3 sm3Var2 = new sm3("TRACK", 1);
        b = sm3Var2;
        c = new sm3[]{sm3Var, sm3Var2};
    }

    public static sm3 valueOf(String str) {
        return (sm3) Enum.valueOf(sm3.class, str);
    }

    public static sm3[] values() {
        return (sm3[]) c.clone();
    }
}

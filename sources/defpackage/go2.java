package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class go2 {
    public static final go2 a;
    public static final go2 b;
    public static final /* synthetic */ go2[] c;

    static {
        go2 go2Var = new go2("HORIZONTAL", 0);
        a = go2Var;
        go2 go2Var2 = new go2("VERTICAL", 1);
        b = go2Var2;
        c = new go2[]{go2Var, go2Var2};
    }

    public static go2 valueOf(String str) {
        return (go2) Enum.valueOf(go2.class, str);
    }

    public static go2[] values() {
        return (go2[]) c.clone();
    }
}

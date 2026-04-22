package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d93 {
    public static final d93 a;
    public static final d93 b;
    public static final d93 c;
    public static final /* synthetic */ d93[] d;

    static {
        d93 d93Var = new d93("PORTRAIT", 0);
        a = d93Var;
        d93 d93Var2 = new d93("LANDSCAPE", 1);
        b = d93Var2;
        d93 d93Var3 = new d93("AUTO_ROTATE", 2);
        c = d93Var3;
        d = new d93[]{d93Var, d93Var2, d93Var3};
    }

    public static d93 valueOf(String str) {
        return (d93) Enum.valueOf(d93.class, str);
    }

    public static d93[] values() {
        return (d93[]) d.clone();
    }
}

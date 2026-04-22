package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d12 {
    public static final d12 a;
    public static final d12 b;
    public static final d12 c;
    public static final d12 d;
    public static final d12 e;
    public static final d12 f;
    public static final /* synthetic */ d12[] g;

    static {
        d12 d12Var = new d12("SET_ANIMATION", 0);
        a = d12Var;
        d12 d12Var2 = new d12("SET_PROGRESS", 1);
        b = d12Var2;
        d12 d12Var3 = new d12("SET_REPEAT_MODE", 2);
        c = d12Var3;
        d12 d12Var4 = new d12("SET_REPEAT_COUNT", 3);
        d = d12Var4;
        d12 d12Var5 = new d12("SET_IMAGE_ASSETS", 4);
        e = d12Var5;
        d12 d12Var6 = new d12("PLAY_OPTION", 5);
        f = d12Var6;
        g = new d12[]{d12Var, d12Var2, d12Var3, d12Var4, d12Var5, d12Var6};
    }

    public static d12 valueOf(String str) {
        return (d12) Enum.valueOf(d12.class, str);
    }

    public static d12[] values() {
        return (d12[]) g.clone();
    }
}

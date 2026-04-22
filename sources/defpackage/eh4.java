package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eh4 {
    public static final eh4 a;
    public static final eh4 b;
    public static final eh4 c;
    public static final eh4 d;
    public static final eh4 e;
    public static final eh4 f;
    public static final /* synthetic */ eh4[] g;

    static {
        eh4 eh4Var = new eh4("START", 0);
        a = eh4Var;
        eh4 eh4Var2 = new eh4("START_INSIDE_SLIDER", 1);
        b = eh4Var2;
        eh4 eh4Var3 = new eh4("CENTER", 2);
        c = eh4Var3;
        eh4 eh4Var4 = new eh4("END_INSIDE_SLIDER", 3);
        d = eh4Var4;
        eh4 eh4Var5 = new eh4("END", 4);
        e = eh4Var5;
        eh4 eh4Var6 = new eh4("DISABLED", 5);
        f = eh4Var6;
        g = new eh4[]{eh4Var, eh4Var2, eh4Var3, eh4Var4, eh4Var5, eh4Var6};
    }

    public static eh4 valueOf(String str) {
        return (eh4) Enum.valueOf(eh4.class, str);
    }

    public static eh4[] values() {
        return (eh4[]) g.clone();
    }
}

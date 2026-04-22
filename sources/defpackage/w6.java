package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w6 {
    public static final w6 a;
    public static final w6 b;
    public static final w6 c;
    public static final w6 d;
    public static final w6 e;
    public static final /* synthetic */ w6[] f;

    static {
        w6 w6Var = new w6("NOT_STARTED", 0);
        a = w6Var;
        w6 w6Var2 = new w6("INITIALIZING", 1);
        b = w6Var2;
        w6 w6Var3 = new w6("COMPLETE", 2);
        c = w6Var3;
        w6 w6Var4 = new w6("TIMED_OUT", 3);
        d = w6Var4;
        w6 w6Var5 = new w6("FAILED", 4);
        e = w6Var5;
        f = new w6[]{w6Var, w6Var2, w6Var3, w6Var4, w6Var5};
    }

    public static w6[] values() {
        return (w6[]) f.clone();
    }
}

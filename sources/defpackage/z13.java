package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z13 {
    public static final z13 a;
    public static final z13 b;
    public static final z13 c;
    public static final z13 d;
    public static final z13 e;
    public static final z13 f;
    public static final /* synthetic */ z13[] g;

    static {
        z13 z13Var = new z13("ShutDown", 0);
        a = z13Var;
        z13 z13Var2 = new z13("ShuttingDown", 1);
        b = z13Var2;
        z13 z13Var3 = new z13("Inactive", 2);
        c = z13Var3;
        z13 z13Var4 = new z13("InactivePendingWork", 3);
        d = z13Var4;
        z13 z13Var5 = new z13("Idle", 4);
        e = z13Var5;
        z13 z13Var6 = new z13("PendingWork", 5);
        f = z13Var6;
        g = new z13[]{z13Var, z13Var2, z13Var3, z13Var4, z13Var5, z13Var6};
    }

    public static z13 valueOf(String str) {
        return (z13) Enum.valueOf(z13.class, str);
    }

    public static z13[] values() {
        return (z13[]) g.clone();
    }
}

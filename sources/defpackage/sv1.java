package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sv1 {
    public static final sv1 a;
    public static final sv1 b;
    public static final sv1 c;
    public static final sv1 d;
    public static final sv1 e;
    public static final /* synthetic */ sv1[] f;

    static {
        sv1 sv1Var = new sv1("DESTROYED", 0);
        a = sv1Var;
        sv1 sv1Var2 = new sv1("INITIALIZED", 1);
        b = sv1Var2;
        sv1 sv1Var3 = new sv1("CREATED", 2);
        c = sv1Var3;
        sv1 sv1Var4 = new sv1("STARTED", 3);
        d = sv1Var4;
        sv1 sv1Var5 = new sv1("RESUMED", 4);
        e = sv1Var5;
        f = new sv1[]{sv1Var, sv1Var2, sv1Var3, sv1Var4, sv1Var5};
    }

    public static sv1 valueOf(String str) {
        return (sv1) Enum.valueOf(sv1.class, str);
    }

    public static sv1[] values() {
        return (sv1[]) f.clone();
    }
}

package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nu0 {
    public static final nu0 a;
    public static final nu0 b;
    public static final nu0 c;
    public static final /* synthetic */ nu0[] d;

    static {
        nu0 nu0Var = new nu0("LINEAR", 0);
        a = nu0Var;
        nu0 nu0Var2 = new nu0("CUBIC", 1);
        b = nu0Var2;
        nu0 nu0Var3 = new nu0("RIGID", 2);
        c = nu0Var3;
        d = new nu0[]{nu0Var, nu0Var2, nu0Var3};
    }

    public static nu0 valueOf(String str) {
        return (nu0) Enum.valueOf(nu0.class, str);
    }

    public static nu0[] values() {
        return (nu0[]) d.clone();
    }
}

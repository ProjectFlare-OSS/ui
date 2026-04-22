package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ii0 {
    public static final ii0 a;
    public static final ii0 b;
    public static final /* synthetic */ ii0[] c;

    static {
        ii0 ii0Var = new ii0("SEPARATE", 0);
        a = ii0Var;
        ii0 ii0Var2 = new ii0("MERGED", 1);
        b = ii0Var2;
        c = new ii0[]{ii0Var, ii0Var2};
    }

    public static ii0 valueOf(String str) {
        return (ii0) Enum.valueOf(ii0.class, str);
    }

    public static ii0[] values() {
        return (ii0[]) c.clone();
    }
}

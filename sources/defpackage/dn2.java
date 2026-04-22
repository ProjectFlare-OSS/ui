package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dn2 {
    public static final dn2 a;
    public static final dn2 b;
    public static final /* synthetic */ dn2[] c;

    static {
        dn2 dn2Var = new dn2("EXPANDED", 0);
        a = dn2Var;
        dn2 dn2Var2 = new dn2("COLLAPSED", 1);
        b = dn2Var2;
        c = new dn2[]{dn2Var, dn2Var2};
    }

    public static dn2 valueOf(String str) {
        return (dn2) Enum.valueOf(dn2.class, str);
    }

    public static dn2[] values() {
        return (dn2[]) c.clone();
    }
}

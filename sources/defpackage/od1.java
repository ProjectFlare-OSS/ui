package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class od1 {
    public static final od1 a;
    public static final od1 b;
    public static final /* synthetic */ od1[] c;

    static {
        od1 od1Var = new od1("LEFT", 0);
        a = od1Var;
        od1 od1Var2 = new od1("RIGHT", 1);
        b = od1Var2;
        c = new od1[]{od1Var, od1Var2};
    }

    public static od1 valueOf(String str) {
        return (od1) Enum.valueOf(od1.class, str);
    }

    public static od1[] values() {
        return (od1[]) c.clone();
    }
}

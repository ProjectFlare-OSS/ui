package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class og0 {
    public static final og0 a;
    public static final og0 b;
    public static final og0 c;
    public static final og0 d;
    public static final og0 e;
    public static final /* synthetic */ og0[] f;

    static {
        og0 og0Var = new og0("CRONET_SOURCE_UNSPECIFIED", 0);
        a = og0Var;
        og0 og0Var2 = new og0("CRONET_SOURCE_STATICALLY_LINKED", 1);
        b = og0Var2;
        og0 og0Var3 = new og0("CRONET_SOURCE_PLAY_SERVICES", 2);
        c = og0Var3;
        og0 og0Var4 = new og0("CRONET_SOURCE_FALLBACK", 3);
        d = og0Var4;
        og0 og0Var5 = new og0("CRONET_SOURCE_PLATFORM", 4);
        e = og0Var5;
        f = new og0[]{og0Var, og0Var2, og0Var3, og0Var4, og0Var5, new og0("CRONET_SOURCE_FAKE", 5)};
    }

    public static og0 valueOf(String str) {
        return (og0) Enum.valueOf(og0.class, str);
    }

    public static og0[] values() {
        return (og0[]) f.clone();
    }
}

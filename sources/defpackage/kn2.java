package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kn2 {
    public static final kn2 a;
    public static final kn2 b;
    public static final kn2 c;
    public static final /* synthetic */ kn2[] d;

    static {
        kn2 kn2Var = new kn2("NONE", 0);
        a = kn2Var;
        kn2 kn2Var2 = new kn2("DND", 1);
        b = kn2Var2;
        kn2 kn2Var3 = new kn2("VIBRATE", 2);
        c = kn2Var3;
        d = new kn2[]{kn2Var, kn2Var2, kn2Var3};
    }

    public static kn2 valueOf(String str) {
        return (kn2) Enum.valueOf(kn2.class, str);
    }

    public static kn2[] values() {
        return (kn2[]) d.clone();
    }
}

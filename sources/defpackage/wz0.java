package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wz0 {
    public static final wz0 a;
    public static final /* synthetic */ wz0[] b;

    static {
        wz0 wz0Var = new wz0("APPEND", 0);
        a = wz0Var;
        b = new wz0[]{wz0Var};
    }

    public static wz0 valueOf(String str) {
        return (wz0) Enum.valueOf(wz0.class, str);
    }

    public static wz0[] values() {
        return (wz0[]) b.clone();
    }
}

package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class om {
    public static final om a;
    public static final om b;
    public static final /* synthetic */ om[] c;

    static {
        om omVar = new om("AUTOMATIC", 0);
        a = omVar;
        om omVar2 = new om("ENABLED", 1);
        b = omVar2;
        c = new om[]{omVar, omVar2, new om("DISABLED", 2)};
    }

    public static om valueOf(String str) {
        return (om) Enum.valueOf(om.class, str);
    }

    public static om[] values() {
        return (om[]) c.clone();
    }
}

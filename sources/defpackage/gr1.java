package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gr1 {
    public static final /* synthetic */ gr1[] a = {new gr1("PUBLIC", 0), new gr1("PROTECTED", 1), new gr1("INTERNAL", 2), new gr1("PRIVATE", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    gr1 EF5;

    public static gr1 valueOf(String str) {
        return (gr1) Enum.valueOf(gr1.class, str);
    }

    public static gr1[] values() {
        return (gr1[]) a.clone();
    }
}

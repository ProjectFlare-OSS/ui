package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v01 {
    public static final /* synthetic */ v01[] a = {new v01("GRANTED", 0), new v01("DENIED", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    v01 EF5;

    public static v01 valueOf(String str) {
        return (v01) Enum.valueOf(v01.class, str);
    }

    public static v01[] values() {
        return (v01[]) a.clone();
    }
}

package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w01 {
    public static final /* synthetic */ w01[] a = {new w01("AD_STORAGE", 0), new w01("ANALYTICS_STORAGE", 1), new w01("AD_USER_DATA", 2), new w01("AD_PERSONALIZATION", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    w01 EF5;

    public static w01 valueOf(String str) {
        return (w01) Enum.valueOf(w01.class, str);
    }

    public static w01[] values() {
        return (w01[]) a.clone();
    }
}

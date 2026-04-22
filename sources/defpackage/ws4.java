package defpackage;

import ads_mobile_sdk.q6;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ws4 {
    public static q6 a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase.equals("app_open_ad") ? q6.APP_OPEN : (q6) Enum.valueOf(q6.class, str);
    }
}

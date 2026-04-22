package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ii {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static qz1 b(Configuration configuration) {
        return qz1.a(configuration.getLocales().toLanguageTags());
    }

    public static void c(qz1 qz1Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(qz1Var.a.a.toLanguageTags()));
    }

    public static void d(Configuration configuration, qz1 qz1Var) {
        configuration.setLocales(LocaleList.forLanguageTags(qz1Var.a.a.toLanguageTags()));
    }
}

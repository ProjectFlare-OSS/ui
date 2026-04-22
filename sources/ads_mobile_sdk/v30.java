package ads_mobile_sdk;

import defpackage.lo4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v30 implements lo4 {
    public static final v30 a = new v30();

    @Override // defpackage.lo4
    public final boolean a(int i) {
        return (i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? null : w30.NOTIFICATION_INITIATED : w30.COPY_PASTE_USER_INITIATED : w30.RENDERER_INITIATED_WITH_USER_GESTURE : w30.RENDERER_INITIATED_WITHOUT_USER_GESTURE : w30.BROWSER_INITIATED : w30.UNDEFINED) != null;
    }
}

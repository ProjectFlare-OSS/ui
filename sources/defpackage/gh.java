package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface gh {
    Set a();

    void connect(gr grVar);

    void disconnect();

    void disconnect(String str);

    fz0[] getAvailableFeatures();

    String getEndpointPackageName();

    String getLastDisconnectMessage();

    int getMinApkVersion();

    void getRemoteService(lh1 lh1Var, Set set);

    boolean isConnected();

    boolean isConnecting();

    void onUserSignOut(hr hrVar);

    boolean requiresGooglePlayServices();

    boolean requiresSignIn();
}

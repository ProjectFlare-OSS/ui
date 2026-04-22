package com.google.firebase.crashlytics.internal;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.az2;
import defpackage.d53;
import defpackage.fl2;
import defpackage.g7;
import defpackage.gx3;
import defpackage.j;
import defpackage.o11;
import defpackage.o14;
import defpackage.ra0;
import defpackage.zm0;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteConfigDeferredProxy {
    private final zm0 remoteConfigInteropDeferred;

    public RemoteConfigDeferredProxy(zm0 zm0Var) {
        this.remoteConfigInteropDeferred = zm0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$setupListener$0(CrashlyticsRemoteConfigListener crashlyticsRemoteConfigListener, az2 az2Var) {
        o14 o14Var = ((d53) ((o11) az2Var.get())).a().j;
        ((Set) o14Var.e).add(crashlyticsRemoteConfigListener);
        gx3 gx3VarB = ((ra0) o14Var.b).b();
        gx3VarB.c((Executor) o14Var.d, new j(o14Var, gx3VarB, crashlyticsRemoteConfigListener, 13));
        Logger.getLogger().d("Registering RemoteConfig Rollouts subscriber");
    }

    public void setupListener(UserMetadata userMetadata) {
        if (userMetadata == null) {
            Logger.getLogger().w("Didn't successfully register with UserMetadata for rollouts listener");
            return;
        }
        CrashlyticsRemoteConfigListener crashlyticsRemoteConfigListener = new CrashlyticsRemoteConfigListener(userMetadata);
        ((fl2) this.remoteConfigInteropDeferred).a(new g7(23, crashlyticsRemoteConfigListener));
    }
}

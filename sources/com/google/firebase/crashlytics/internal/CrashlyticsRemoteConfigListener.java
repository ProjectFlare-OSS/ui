package com.google.firebase.crashlytics.internal;

import com.google.firebase.crashlytics.internal.metadata.RolloutAssignment;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.j83;
import defpackage.k83;
import defpackage.m50;
import defpackage.wo;
import defpackage.xo;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class CrashlyticsRemoteConfigListener {
    private final UserMetadata userMetadata;

    public CrashlyticsRemoteConfigListener(UserMetadata userMetadata) {
        userMetadata.getClass();
        this.userMetadata = userMetadata;
    }

    public void onRolloutsStateChanged(k83 k83Var) {
        k83Var.getClass();
        UserMetadata userMetadata = this.userMetadata;
        HashSet<j83> hashSet = ((xo) k83Var).a;
        ArrayList arrayList = new ArrayList(m50.E(hashSet, 10));
        for (j83 j83Var : hashSet) {
            String str = ((wo) j83Var).b;
            wo woVar = (wo) j83Var;
            arrayList.add(RolloutAssignment.create(str, woVar.d, woVar.e, woVar.c, woVar.f));
        }
        userMetadata.updateRolloutsState(arrayList);
        Logger.getLogger().d("Updated Crashlytics Rollout State");
    }
}

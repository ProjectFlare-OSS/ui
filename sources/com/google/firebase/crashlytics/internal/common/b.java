package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return CrashlyticsAppQualitySessionsStore.lambda$static$1((File) obj, (File) obj2);
    }
}

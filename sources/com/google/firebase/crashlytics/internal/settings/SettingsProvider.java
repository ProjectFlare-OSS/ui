package com.google.firebase.crashlytics.internal.settings;

import defpackage.gx3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface SettingsProvider {
    gx3 getSettingsAsync();

    Settings getSettingsSync();
}

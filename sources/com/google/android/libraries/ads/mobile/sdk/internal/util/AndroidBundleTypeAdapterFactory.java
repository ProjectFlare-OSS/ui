package com.google.android.libraries.ads.mobile.sdk.internal.util;

import android.os.Bundle;
import com.google.gson.a;
import com.google.gson.b;
import defpackage.a44;
import defpackage.x34;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidBundleTypeAdapterFactory implements x34 {
    @Override // defpackage.x34
    public final b a(a aVar, a44 a44Var) {
        a44Var.getClass();
        if (Bundle.class.isAssignableFrom(a44Var.a)) {
            return new BundleTypeAdapter(aVar);
        }
        return null;
    }
}

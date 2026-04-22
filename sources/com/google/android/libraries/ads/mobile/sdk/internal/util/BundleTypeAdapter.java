package com.google.android.libraries.ads.mobile.sdk.internal.util;

import android.os.Bundle;
import com.google.gson.a;
import com.google.gson.b;
import defpackage.jq1;
import defpackage.uq1;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class BundleTypeAdapter extends b {
    public final a a;

    public BundleTypeAdapter(a aVar) {
        this.a = aVar;
    }

    @Override // com.google.gson.b
    public final Object b(jq1 jq1Var) {
        return new Bundle();
    }

    @Override // com.google.gson.b
    public final void c(uq1 uq1Var, Object obj) throws IOException {
        Bundle bundle = (Bundle) obj;
        if (uq1Var == null) {
            return;
        }
        if (bundle == null) {
            uq1Var.u();
            return;
        }
        uq1Var.d();
        for (String str : bundle.keySet()) {
            if (str != null) {
                uq1Var.p(str);
                Object obj2 = bundle.get(str);
                if (obj2 == null) {
                    uq1Var.u();
                } else {
                    this.a.k(obj2, obj2.getClass(), uq1Var);
                }
            }
        }
        uq1Var.n();
    }
}

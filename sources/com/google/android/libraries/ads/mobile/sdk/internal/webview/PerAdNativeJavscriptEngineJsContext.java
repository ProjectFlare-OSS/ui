package com.google.android.libraries.ads.mobile.sdk.internal.webview;

import ads_mobile_sdk.bs0;
import ads_mobile_sdk.hr0;
import android.net.Uri;
import defpackage.ad2;
import defpackage.ee0;
import defpackage.oo4;
import defpackage.p70;
import defpackage.yi4;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PerAdNativeJavscriptEngineJsContext implements oo4 {
    public final oo4 a;
    public final String b;
    public final ad2 c;
    private final Set<yi4> perAdGmsgHandlers;

    public PerAdNativeJavscriptEngineJsContext(oo4 oo4Var, String str) {
        oo4Var.getClass();
        this.a = oo4Var;
        this.b = str;
        this.c = new ad2(false);
        this.perAdGmsgHandlers = new LinkedHashSet();
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c5, code lost:
    
        if (r8.a(r9, r10, r0) != r6) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.oo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r9, defpackage.yi4 r10, defpackage.ee0 r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.ads.mobile.sdk.internal.webview.PerAdNativeJavscriptEngineJsContext.a(java.lang.String, yi4, ee0):java.lang.Object");
    }

    @Override // defpackage.oo4
    public final Object a(bs0 bs0Var, String str, ee0 ee0Var) {
        return this.a.a(bs0Var, str, ee0Var);
    }

    @Override // defpackage.oo4
    public final Object a(bs0 bs0Var, Uri uri, ee0 ee0Var) {
        return this.a.a(bs0Var, uri, ee0Var);
    }

    @Override // defpackage.oo4
    public final Object a(String str, p70 p70Var, hr0 hr0Var) {
        return this.a.a(str, p70Var, hr0Var);
    }
}

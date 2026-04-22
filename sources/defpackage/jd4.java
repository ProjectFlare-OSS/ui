package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.chromium.support_lib_boundary.WebViewStartUpResultBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jd4 implements ld4 {
    public final ArrayList a;
    public final List b;
    public final /* synthetic */ WebViewStartUpResultBoundaryInterface c;

    public jd4(ArrayList arrayList, ArrayList arrayList2, WebViewStartUpResultBoundaryInterface webViewStartUpResultBoundaryInterface) {
        this.c = webViewStartUpResultBoundaryInterface;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // defpackage.ld4
    public final List a() {
        return this.a;
    }

    @Override // defpackage.ld4
    public final List b() {
        return this.b;
    }

    @Override // defpackage.ld4
    public final Long getMaxTimePerTaskInUiThreadMillis() {
        return this.c.getMaxTimePerTaskInUiThreadMillis();
    }

    @Override // defpackage.ld4
    public final Long getTotalTimeInUiThreadMillis() {
        return this.c.getTotalTimeInUiThreadMillis();
    }
}

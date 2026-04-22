package defpackage;

import ads_mobile_sdk.d4;
import ads_mobile_sdk.i71;
import ads_mobile_sdk.lu1;
import ads_mobile_sdk.rp;
import ads_mobile_sdk.uv0;
import ads_mobile_sdk.wi0;
import java.net.URL;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface vl4 {
    static /* synthetic */ Object a(vl4 vl4Var, uv0 uv0Var, es0 es0Var, Map map, ee0 ee0Var, int i) {
        if ((i & 2) != 0) {
            es0Var = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        return vl4Var.a(uv0Var, es0Var, map, (i & 8) == 0, ee0Var);
    }

    static /* synthetic */ Object b(vl4 vl4Var, URL url, Map map, ge0 ge0Var, int i) {
        if ((i & 4) != 0) {
            map = null;
        }
        return vl4Var.a(url, (es0) null, map, false, (ee0) ge0Var);
    }

    Object a(int i, long j, d4 d4Var);

    Object a(i71 i71Var);

    Object a(uv0 uv0Var, es0 es0Var, lu1 lu1Var);

    Object a(uv0 uv0Var, es0 es0Var, Map map, boolean z, ee0 ee0Var);

    Object a(String str, Map map, ee0 ee0Var);

    Object a(URL url, wi0 wi0Var, ee0 ee0Var);

    Object a(URL url, ee0 ee0Var);

    Object a(URL url, es0 es0Var, Map map, boolean z, ee0 ee0Var);

    void a(rp rpVar);

    void a(fp4 fp4Var);

    void a(lg0 lg0Var);
}

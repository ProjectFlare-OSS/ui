package ads_mobile_sdk;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h extends hx1 {
    public final HashSet c;
    public final JSONObject d;
    public final long e;

    public h(sw2 sw2Var, HashSet hashSet, JSONObject jSONObject, long j) {
        super(sw2Var);
        this.c = new HashSet(hashSet);
        this.d = jSONObject;
        this.e = j;
    }
}

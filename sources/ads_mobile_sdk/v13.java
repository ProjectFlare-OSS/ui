package ads_mobile_sdk;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.bn4;
import defpackage.dk4;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v13 extends ru2 {
    public final Map f;
    public final rw2 g;

    public v13(dk4 dk4Var, bn4 bn4Var, rw2 rw2Var, Map map, n33 n33Var) {
        super("pAenDo2rBHTcuei2ItETkHMlBGuSho4OzNGc2PVVBoBSdhrR9pT2dYJ8rxAWVUvy", "lUWlo1a1IwYm0iPTo2/IL8b9A63WENK+2CJtjzV6rWQ=", dk4Var, bn4Var, n33Var.a(zg0.EVENT_ID_TIME_SIGNALS_TASK));
        this.f = map;
        this.g = rw2Var;
    }

    @Override // ads_mobile_sdk.ru2
    public final void a(Method method, dk4 dk4Var) {
        Long[] lArr = new Long[9];
        Arrays.fill((Object[]) lArr, (Object) (-1L));
        Long l = (Long) this.f.get("tcq");
        if (l == null) {
            l = -1L;
        }
        lArr[0] = l;
        Long l2 = (Long) this.f.get("tpq");
        if (l2 == null) {
            l2 = -1L;
        }
        lArr[1] = l2;
        Long l3 = (Long) this.f.get("tcv");
        if (l3 == null) {
            l3 = -1L;
        }
        lArr[2] = l3;
        Long l4 = (Long) this.f.get("tpv");
        if (l4 == null) {
            l4 = -1L;
        }
        lArr[3] = l4;
        Long l5 = (Long) this.f.get("tchv");
        if (l5 == null) {
            l5 = -1L;
        }
        lArr[4] = l5;
        Long l6 = (Long) this.f.get("tphv");
        if (l6 == null) {
            l6 = -1L;
        }
        lArr[5] = l6;
        Long l7 = (Long) this.f.get("tcc");
        if (l7 == null) {
            l7 = -1L;
        }
        lArr[6] = l7;
        Long l8 = (Long) this.f.get("tpc");
        if (l8 == null) {
            l8 = -1L;
        }
        lArr[7] = l8;
        Long l9 = (Long) this.f.get("tst");
        if (l9 == null) {
            l9 = -1L;
        }
        lArr[8] = l9;
        for (int i = 0; i < 9; i++) {
            if (lArr[i] == null) {
                lArr[i] = -1L;
            }
        }
        Long[] lArr2 = (Long[]) method.invoke("", lArr, Integer.valueOf(this.g.ordinal()));
        lArr2.getClass();
        synchronized (dk4Var) {
            long jLongValue = lArr2[0].longValue();
            dk4Var.b();
            ib ibVar = (ib) dk4Var.b;
            ibVar.bitField3_ |= 32;
            ibVar.evtTime_ = jLongValue;
            long jLongValue2 = lArr2[1].longValue();
            dk4Var.b();
            ib ibVar2 = (ib) dk4Var.b;
            ibVar2.bitField0_ |= 134217728;
            ibVar2.utzSignal_ = jLongValue2;
            long jLongValue3 = lArr2[2].longValue();
            dk4Var.b();
            ib ibVar3 = (ib) dk4Var.b;
            ibVar3.bitField0_ |= 2097152;
            ibVar3.usgSignal_ = jLongValue3;
            long jLongValue4 = lArr2[3].longValue();
            dk4Var.b();
            ib ibVar4 = (ib) dk4Var.b;
            ibVar4.bitField0_ |= 65536;
            ibVar4.uptSignal_ = jLongValue4;
            long jLongValue5 = lArr2[4].longValue();
            dk4Var.b();
            ib ibVar5 = (ib) dk4Var.b;
            ibVar5.bitField2_ |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
            ibVar5.impressionDurationMs_ = jLongValue5;
            long jLongValue6 = lArr2[5].longValue();
            dk4Var.b();
            ib ibVar6 = (ib) dk4Var.b;
            ibVar6.bitField2_ |= 16384;
            ibVar6.impressionDurationHighAttentionMs_ = jLongValue6;
            long jLongValue7 = lArr2[6].longValue();
            dk4Var.b();
            ib ibVar7 = (ib) dk4Var.b;
            ibVar7.bitField1_ |= 4096;
            ibVar7.deviceElapsedRealTimeSignal_ = jLongValue7;
            long jLongValue8 = lArr2[7].longValue();
            dk4Var.b();
            ib ibVar8 = (ib) dk4Var.b;
            ibVar8.bitField1_ |= UserMetadata.MAX_INTERNAL_KEY_SIZE;
            ibVar8.deviceUptimeSignal_ = jLongValue8;
        }
    }
}

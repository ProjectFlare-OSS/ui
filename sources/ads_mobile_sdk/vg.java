package ads_mobile_sdk;

import defpackage.em4;
import defpackage.zp4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vg {
    public final zp4 a;

    public vg(zp4 zp4Var) {
        this.a = zp4Var;
    }

    public final void a(rf0 rf0Var, ArrayList arrayList) {
        rf0Var.getClass();
        arrayList.getClass();
        zp4 zp4Var = this.a;
        zp4Var.b();
        mg mgVar = (mg) zp4Var.b;
        RandomAccess randomAccess = mgVar.loggingOnlyExperimentIds_;
        if (!((j) randomAccess).a) {
            le1 le1Var = (le1) randomAccess;
            mgVar.loggingOnlyExperimentIds_ = le1Var.a(le1Var.c * 2);
        }
        em4.a(arrayList, mgVar.loggingOnlyExperimentIds_);
    }

    public final void b(sf0 sf0Var, LinkedHashMap linkedHashMap) {
        sf0Var.getClass();
        linkedHashMap.getClass();
        zp4 zp4Var = this.a;
        zp4Var.b();
        mg mgVar = (mg) zp4Var.b;
        xe1 xe1Var = mgVar.adUnitAndFormatToMediationConfigs_;
        if (!xe1Var.a) {
            mgVar.adUnitAndFormatToMediationConfigs_ = xe1Var.b();
        }
        mgVar.adUnitAndFormatToMediationConfigs_.putAll(linkedHashMap);
    }

    public final void c(sf0 sf0Var, LinkedHashMap linkedHashMap) {
        sf0Var.getClass();
        linkedHashMap.getClass();
        zp4 zp4Var = this.a;
        zp4Var.b();
        mg mgVar = (mg) zp4Var.b;
        xe1 xe1Var = mgVar.adUnitAndFormatToRequestSignals_;
        if (!xe1Var.a) {
            mgVar.adUnitAndFormatToRequestSignals_ = xe1Var.b();
        }
        mgVar.adUnitAndFormatToRequestSignals_.putAll(linkedHashMap);
    }

    public final void d(sf0 sf0Var, LinkedHashMap linkedHashMap) {
        sf0Var.getClass();
        linkedHashMap.getClass();
        zp4 zp4Var = this.a;
        zp4Var.b();
        mg mgVar = (mg) zp4Var.b;
        xe1 xe1Var = mgVar.adUnitPatterns_;
        if (!xe1Var.a) {
            mgVar.adUnitPatterns_ = xe1Var.b();
        }
        mgVar.adUnitPatterns_.putAll(linkedHashMap);
    }

    public final void e(sf0 sf0Var, LinkedHashMap linkedHashMap) {
        sf0Var.getClass();
        linkedHashMap.getClass();
        zp4 zp4Var = this.a;
        zp4Var.b();
        mg mgVar = (mg) zp4Var.b;
        xe1 xe1Var = mgVar.adapterInitializationConfigs_;
        if (!xe1Var.a) {
            mgVar.adapterInitializationConfigs_ = xe1Var.b();
        }
        mgVar.adapterInitializationConfigs_.putAll(linkedHashMap);
    }

    public final void f(sf0 sf0Var, LinkedHashMap linkedHashMap) {
        sf0Var.getClass();
        linkedHashMap.getClass();
        zp4 zp4Var = this.a;
        zp4Var.b();
        mg mgVar = (mg) zp4Var.b;
        xe1 xe1Var = mgVar.admobSignalAdapterConfigs_;
        if (!xe1Var.a) {
            mgVar.admobSignalAdapterConfigs_ = xe1Var.b();
        }
        mgVar.admobSignalAdapterConfigs_.putAll(linkedHashMap);
    }

    public final void g(sf0 sf0Var, LinkedHashMap linkedHashMap) {
        sf0Var.getClass();
        linkedHashMap.getClass();
        zp4 zp4Var = this.a;
        zp4Var.b();
        mg mgVar = (mg) zp4Var.b;
        xe1 xe1Var = mgVar.signalAdapterConfigs_;
        if (!xe1Var.a) {
            mgVar.signalAdapterConfigs_ = xe1Var.b();
        }
        mgVar.signalAdapterConfigs_.putAll(linkedHashMap);
    }

    public final rf0 h() {
        List listUnmodifiableList = Collections.unmodifiableList(((mg) this.a.b).loggingOnlyExperimentIds_);
        listUnmodifiableList.getClass();
        return new rf0(listUnmodifiableList);
    }

    public final sf0 i() {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.unmodifiableMap(((mg) this.a.b).signalAdapterConfigs_));
        mapUnmodifiableMap.getClass();
        return new sf0(mapUnmodifiableMap);
    }

    public final void j() {
        zp4 zp4Var = this.a;
        zp4Var.b();
        mg mgVar = (mg) zp4Var.b;
        mgVar.bitField0_ |= 1;
        mgVar.appSettingsVersion_ = 2;
    }

    public final void b(String str) {
        str.getClass();
        zp4 zp4Var = this.a;
        zp4Var.b();
        mg mgVar = (mg) zp4Var.b;
        mgVar.getClass();
        mgVar.bitField0_ |= 16;
        mgVar.commonSettingsJson_ = str;
    }

    public final sf0 c() {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.unmodifiableMap(((mg) this.a.b).adUnitAndFormatToMediationConfigs_));
        mapUnmodifiableMap.getClass();
        return new sf0(mapUnmodifiableMap);
    }

    public final sf0 d() {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.unmodifiableMap(((mg) this.a.b).adUnitAndFormatToRequestSignals_));
        mapUnmodifiableMap.getClass();
        return new sf0(mapUnmodifiableMap);
    }

    public final sf0 e() {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.unmodifiableMap(((mg) this.a.b).adUnitPatterns_));
        mapUnmodifiableMap.getClass();
        return new sf0(mapUnmodifiableMap);
    }

    public final sf0 f() {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.unmodifiableMap(((mg) this.a.b).adapterInitializationConfigs_));
        mapUnmodifiableMap.getClass();
        return new sf0(mapUnmodifiableMap);
    }

    public final sf0 g() {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.unmodifiableMap(((mg) this.a.b).admobSignalAdapterConfigs_));
        mapUnmodifiableMap.getClass();
        return new sf0(mapUnmodifiableMap);
    }

    public final void b(long j) {
        zp4 zp4Var = this.a;
        zp4Var.b();
        mg mgVar = (mg) zp4Var.b;
        mgVar.bitField0_ |= 8;
        mgVar.serverCacheTtlSecs_ = j;
    }

    public final /* synthetic */ mg a() {
        ro0 ro0VarA = this.a.a();
        ro0VarA.getClass();
        return (mg) ro0VarA;
    }

    public final void a(sf0 sf0Var, LinkedHashMap linkedHashMap) {
        sf0Var.getClass();
        linkedHashMap.getClass();
        zp4 zp4Var = this.a;
        zp4Var.b();
        mg mgVar = (mg) zp4Var.b;
        xe1 xe1Var = mgVar.adManagerSignalAdapterConfigs_;
        if (!xe1Var.a) {
            mgVar.adManagerSignalAdapterConfigs_ = xe1Var.b();
        }
        mgVar.adManagerSignalAdapterConfigs_.putAll(linkedHashMap);
    }

    public final sf0 b() {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(Collections.unmodifiableMap(((mg) this.a.b).adManagerSignalAdapterConfigs_));
        mapUnmodifiableMap.getClass();
        return new sf0(mapUnmodifiableMap);
    }

    public final void a(String str) {
        str.getClass();
        zp4 zp4Var = this.a;
        zp4Var.b();
        mg mgVar = (mg) zp4Var.b;
        mgVar.getClass();
        mgVar.bitField0_ |= 2;
        mgVar.appSettingsJson_ = str;
    }

    public final void a(long j) {
        zp4 zp4Var = this.a;
        zp4Var.b();
        mg mgVar = (mg) zp4Var.b;
        mgVar.bitField0_ |= 4;
        mgVar.lastUpdateTimeMs_ = j;
    }
}

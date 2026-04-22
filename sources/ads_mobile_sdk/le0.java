package ads_mobile_sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import defpackage.ei4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class le0 {
    public final cm0 a;
    public final AtomicReference b;
    public final AtomicReference c;
    public final ActivityManager d;

    public le0(Context context, cm0 cm0Var) {
        context.getClass();
        cm0Var.getClass();
        this.a = cm0Var;
        this.b = new AtomicReference(wd0.TIER_UNKNOWN);
        this.c = new AtomicReference(xd0.PROCESSOR_TIER_UNKNOWN);
        this.d = (ActivityManager) context.getSystemService(ActivityManager.class);
    }

    public final void a() {
        long j;
        cm0 cm0Var = this.a;
        cm0Var.getClass();
        if (((Boolean) cm0Var.a("gads:device_tier_manager:enabled", Boolean.FALSE, vl.b)).booleanValue()) {
            if (this.b.get() == wd0.TIER_UNKNOWN || this.c.get() == xd0.PROCESSOR_TIER_UNKNOWN) {
                if (Build.VERSION.SDK_INT >= 34) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    this.d.getMemoryInfo(memoryInfo);
                    j = memoryInfo.advertisedMem;
                } else {
                    ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                    this.d.getMemoryInfo(memoryInfo2);
                    j = memoryInfo2.totalMem;
                }
                AtomicReference atomicReference = this.b;
                cm0 cm0Var2 = this.a;
                cm0Var2.getClass();
                List listS = ei4.s(1, 2, 4, 6, 8, 12, 16);
                ll llVar = vl.h;
                atomicReference.set((wd0) a(j, (List) cm0Var2.a("gads:device_tier:advertised_memory_thresholds_gb", listS, llVar), ei4.s(1L, 2L, 4L, 6L, 8L, 12L, 16L), ei4.s(wd0.TIER_EXTREME_LOW, wd0.TIER_VERY_LOW, wd0.TIER_LOW, wd0.TIER_MID, wd0.TIER_MID_PLUS, wd0.TIER_HIGH, wd0.TIER_VERY_HIGH), wd0.TIER_INVALID_DATA_SOURCE, wd0.TIER_EXTREME_HIGH, 1073741824L));
                int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                AtomicReference atomicReference2 = this.c;
                cm0 cm0Var3 = this.a;
                cm0Var3.getClass();
                atomicReference2.set((xd0) a(iAvailableProcessors, (List) cm0Var3.a("gads:device_tier:available_processor_thresholds", ei4.s(2, 4, 6, 8, 10), llVar), ei4.s(2L, 4L, 6L, 8L, 10L), ei4.s(xd0.PROCESSOR_TIER_EXTREME_LOW, xd0.PROCESSOR_TIER_LOW, xd0.PROCESSOR_TIER_MID, xd0.PROCESSOR_TIER_MID_PLUS, xd0.PROCESSOR_TIER_HIGH), xd0.PROCESSOR_TIER_INVALID_DATA_SOURCE, xd0.PROCESSOR_TIER_EXTREME_HIGH, 1L));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public static Object a(long j, List list, List list2, List list3, Enum r7, Enum r8, long j2) {
        if (j <= 0) {
            return r7;
        }
        if (!list.isEmpty()) {
            list2 = new ArrayList(defpackage.m50.E(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                list2.add(Long.valueOf(((Number) it.next()).intValue()));
            }
        }
        int size = list2.size();
        for (int i = 0; i < size && i < list3.size(); i++) {
            if (j <= ((Number) list2.get(i)).longValue() * j2) {
                return list3.get(i);
            }
        }
        return r8;
    }
}

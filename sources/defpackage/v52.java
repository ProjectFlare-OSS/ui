package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.adservices.topics.TopicsManager;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v52 extends nt1 implements q81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ Context j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v52(Context context, int i) {
        super(1);
        this.i = i;
        this.j = context;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.i;
        Context context = this.j;
        switch (i) {
            case 0:
                ((Context) obj).getClass();
                context.getClass();
                MeasurementManager measurementManager = MeasurementManager.get(context);
                measurementManager.getClass();
                return new w52(measurementManager);
            case 1:
                ((Context) obj).getClass();
                context.getClass();
                TopicsManager topicsManager = TopicsManager.get(context);
                topicsManager.getClass();
                return new g14(topicsManager, 0);
            default:
                ((Context) obj).getClass();
                context.getClass();
                TopicsManager topicsManager2 = TopicsManager.get(context);
                topicsManager2.getClass();
                return new g14(topicsManager2, 1);
        }
    }
}

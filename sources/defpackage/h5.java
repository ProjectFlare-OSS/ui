package defpackage;

import com.google.firebase.crashlytics.internal.common.SessionReportingCoordinator;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import java.io.File;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h5 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ h5(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int iCompareTo = ((fq2) obj).b.compareTo(((fq2) obj2).b);
                if (iCompareTo == 0) {
                    return -1;
                }
                return iCompareTo;
            case 1:
                return um1.g(((hn1) obj).b, ((hn1) obj2).b);
            case 2:
                return CrashlyticsReportPersistence.lambda$static$0((File) obj, (File) obj2);
            case 3:
                return CrashlyticsReportPersistence.oldestEventFileFirst((File) obj, (File) obj2);
            case 4:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 5:
                du1 du1Var = (du1) obj;
                du1 du1Var2 = (du1) obj2;
                float f = du1Var.G.p.D;
                float f2 = du1Var2.G.p.D;
                return f == f2 ? um1.g(du1Var.r(), du1Var2.r()) : Float.compare(f, f2);
            default:
                return SessionReportingCoordinator.lambda$getSortedCustomAttributes$1((CrashlyticsReport.CustomAttribute) obj, (CrashlyticsReport.CustomAttribute) obj2);
        }
    }
}

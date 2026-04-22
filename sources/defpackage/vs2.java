package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vs2 {
    public static final ye a;
    public static final m51 b;
    public static final ul5 c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            a = null;
            b = new m51(22);
            c = new ul5(16);
        } else if (property.equals("Dalvik")) {
            a = new ye();
            b = new w33(0);
            c = new vx(16);
        } else {
            a = null;
            b = new w33(1);
            c = new vx(16);
        }
    }
}

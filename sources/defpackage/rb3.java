package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public interface rb3 extends AutoCloseable {
    String C(int i);

    boolean N();

    void a(int i, long j);

    int getColumnCount();

    String getColumnName(int i);

    long getLong(int i);

    boolean isNull(int i);

    void k();

    void r(int i, String str);

    void reset();

    default boolean t() {
        return getLong(0) != 0;
    }
}

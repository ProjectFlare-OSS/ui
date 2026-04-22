package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class k44 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final o14 b;
    public volatile int c = 0;

    public k44(o14 o14Var, int i) {
        this.b = o14Var;
        this.a = i;
    }

    public final int a(int i) {
        m92 m92VarB = b();
        int iA = m92VarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) m92VarB.d;
        int i2 = iA + m92VarB.a;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final m92 b() {
        ThreadLocal threadLocal = d;
        m92 m92Var = (m92) threadLocal.get();
        if (m92Var == null) {
            m92Var = new m92();
            threadLocal.set(m92Var);
        }
        n92 n92Var = (n92) this.b.b;
        int iA = n92Var.a(6);
        if (iA != 0) {
            int i = iA + n92Var.a;
            int i2 = (this.a * 4) + ((ByteBuffer) n92Var.d).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) n92Var.d).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) n92Var.d;
            m92Var.d = byteBuffer;
            if (byteBuffer != null) {
                m92Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                m92Var.b = i4;
                m92Var.c = ((ByteBuffer) m92Var.d).getShort(i4);
                return m92Var;
            }
            m92Var.a = 0;
            m92Var.b = 0;
            m92Var.c = 0;
        }
        return m92Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        m92 m92VarB = b();
        int iA = m92VarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) m92VarB.d).getInt(iA + m92VarB.a) : 0));
        sb.append(", codepoints:");
        m92 m92VarB2 = b();
        int iA2 = m92VarB2.a(16);
        if (iA2 != 0) {
            int i2 = iA2 + m92VarB2.a;
            i = ((ByteBuffer) m92VarB2.d).getInt(((ByteBuffer) m92VarB2.d).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}

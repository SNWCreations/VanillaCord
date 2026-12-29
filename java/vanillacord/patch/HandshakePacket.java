package vanillacord.patch;

import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;

import java.util.function.Function;

import static org.objectweb.asm.Opcodes.ASM9;
import static org.objectweb.asm.Opcodes.SIPUSH;

public class HandshakePacket extends ClassVisitor implements Function<ClassVisitor, ClassVisitor> {
    private int hostLength;

    public HandshakePacket() {
        super(ASM9);
    }

    @Override
    public ClassVisitor apply(ClassVisitor visitor) {
        cv = visitor;
        return this;
    }

    @Override
    public FieldVisitor visitField(int access, String name, String descriptor, String signature, Object value) {
        // Since Minecraft 26.4, the handshake codec inlines this constant in <clinit>.
        if (name.equals("MAX_HOST_LENGTH") && value instanceof Integer) {
            hostLength = (Integer) value;
        }
        return super.visitField(access, name, descriptor, signature, value);
    }

    @Override
    public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
        boolean initializesCodec = name.equals("<clinit>") && hostLength > 255;
        return new MethodVisitor(ASM9, super.visitMethod(access, name, descriptor, signature, exceptions)) {

            @Override
            public void visitIntInsn(int opcode, int operand) {
                if (opcode == SIPUSH && (operand == 255 || (initializesCodec && operand == hostLength))) {
                    operand = Short.MAX_VALUE;
                }
                super.visitIntInsn(opcode, operand);
            }
        };
    }
}

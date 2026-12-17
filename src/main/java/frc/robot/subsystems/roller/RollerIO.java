package frc.robot.subsystems.roller;

/**
 * 滚轮机构共用的单电机硬件契约。每个 RollerSubsystem 实例持有自己的 I/O。
 */
public interface RollerIO {
    class Inputs {
        public double output, motorRps;
        public boolean hasMotorRps;
    }

    void setOutput(double output);

    void updateInputs(Inputs inputs);
}

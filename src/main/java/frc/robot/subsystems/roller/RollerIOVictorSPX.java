package frc.robot.subsystems.roller;

import com.ctre.phoenix.motorcontrol.VictorSPXControlMode;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;

/**
 * Phoenix 5 I/O adapter for a single CAN VictorSPX.
 */
public class RollerIOVictorSPX implements RollerIO {
    private final VictorSPX motor;
    private double requestedOutput;

    public RollerIOVictorSPX(int canId, boolean inverted) {
        motor = new VictorSPX(canId);
        motor.configFactoryDefault();
        motor.setInverted(inverted);
    }

    @Override
    public void setOutput(double output) {
        requestedOutput = output;
        motor.set(VictorSPXControlMode.PercentOutput, output);
    }

    @Override
    public void updateInputs(Inputs inputs) {
        inputs.output = requestedOutput;
        // VictorSPX 没有内置编码器；未配置外接传感器时不提供真实转速。
        inputs.motorRps = 0.0;
        inputs.hasMotorRps = false;
    }
}

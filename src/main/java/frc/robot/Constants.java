package frc.robot;
/** 集中保存端口和教学参数。示例 CAN ID 不代表你们当前实车接线。 */
public final class Constants {
  private Constants() {}
  public static final int DRIVER_PORT = 0; // DS USB Devices 的第 0 槽
  public static final double DEADBAND = 0.08;
  public static final double DRIVE_LIMIT = 0.25; // 第一课只展示低输出
  public static final double LOOP_SECONDS = 0.02;
  // WPILib 软件速度闭环参数；仅用于桌面教学模拟，不是 TalonFX 内部 PID 配置。
  public static final double DRIVE_VELOCITY_KP = 0.04;
  public static final double DRIVE_VELOCITY_KI = 0.0;
  public static final double DRIVE_VELOCITY_KD = 0.0;
  // 默认禁止实车启动。核对实车 CAN ID、方向、限流并完成架空测试后再显式放行。
  public static final boolean ALLOW_REAL_HARDWARE = false;
  public static final int LEFT_LEADER = 3, LEFT_FOLLOWER = 2;
  public static final int RIGHT_LEADER = 1, RIGHT_FOLLOWER = 0;
  public static final int INTAKE_ID = 4, SHOOTER_ID = 7;
  public static final double STATOR_LIMIT_AMPS = 30.0; // 教学起始值，需按机构评审
}

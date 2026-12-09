package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.AutoLog;

public interface IntakeIO {
  @AutoLog
  public static class IntakeIOInputs {
    public boolean leftConnected = false;
    public double leftAppliedVolts = 0.0;
    public double leftVelocityRadPerSec = 0.0;
    public double leftCurrentAmps = 0.0;

    public boolean rightConnected = false;
    public double rightAppliedVolts = 0.0;
    public double rightVelocityRadPerSec = 0.0;
    public double rightCurrentAmps = 0.0;
  }

  public default void updateInputs(IntakeIOInputs inputs) {}

  /**
   * Set Intake to a proportional velocity
   *
   * @param proportion proportion from [-1.0, 1.0]
   */
  public default void setIntake(double proportion) {}
}

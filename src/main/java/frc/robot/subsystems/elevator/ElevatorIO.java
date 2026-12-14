package frc.robot.subsystems.elevator;

import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.math.geometry.Rotation2d;

public interface ElevatorIO {
  @AutoLog
  public static class ElevatorIOInputs {
    public boolean leftConnected = false;
    public double leftAppliedVolts = 0.0;
    public double leftVelocityRadPerSec = 0.0;
    public double leftCurrentAmps = 0.0;
    public Rotation2d leftyawPosition = Rotation2d.kZero;
    public double leftyawVelocityRadPerSec = 0.0;
    public double [] leftodometryYawTimestamps = new double[] {};
    public Rotation2d[] leftodometryYawPositions = new Rotation2d[] {};

    public boolean rightConnected = false;
    public double rightAppliedVolts = 0.0;
    public double rightVelocityRadPerSec = 0.0;
    public double rightCurrentAmps = 0.0;
  }

  public default void updateInputs(ElevatorIOInputsAutoLogged elevatorInputs) {}

  public default void setElevatorVelocity(double velocityRadPerSec) {}

  /**
   * Set Elevator to a proportional velocity
   * 
   * @param proportion  proportion from [-1.0, 1.0]
   */
  public default void setElevator(double proportion) {}

public void updateInputs(ElevatorIOInputsAutoLogged elevatorInputs);
}

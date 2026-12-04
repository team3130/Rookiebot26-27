package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.AutoLog;

public interface IntakeIO {
    @AutoLog
    public static class IntakeIOInputs {
        public boolean leftConnected = false;
        public double leftAppliedVolts = 0.0;
        public double leftVelocituRadPerSec = 0.0;

        public boolean rightConnected = false;
        public boolean rightAppliedVolts = 0.0;
        public double rightVelocityRadPerSec = 0.0;
        
    }
    public default void updateInputs (IntakeIOInputs inputs) {}
    
    public default void setIntakeVelocity(double velocityRadPerSec) {}
}

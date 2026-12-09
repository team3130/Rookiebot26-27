package frc.robot.subsystems.elevator;

import org.littletonrobotics.junction.AutoLog;

public interface ElevatorIO {
    @AutoLog
    public static class ElevatorIOInputs {
        public boolean leftConnected = false;
        public double leftAppliedVolts = 0.0;
        public double lefVelocityRadPerSec = 0.0;
        public double leftCurrentAmps = 0.0;

        public boolean rightConnected = false;
        public double rightAppliedVolts = 0.0;
        public double rightVelocityRadPerSec = 0.0;

    }
    public default void updateInputs (ElevatorIOInputs inputs) {}

    public default void setElevatorVelocity (double velocityRadPerSec) {}
    
} 

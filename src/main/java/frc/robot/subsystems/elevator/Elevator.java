package frc.robot.subsystems.elevator;

import java.lang.System.Logger;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Elevator extends SubsystemBase{
    private final ElevatorIO elevator;
    private final ElevatorIOInputsAutoLogged elevatorInputs = new ElevatorIOInputsAutoLogged();

    public Elevator (ElevatorIO elevatorIO) {
        elevator = elevatorIO;
    };

    @Override
    public void periodic() {
        elevator.updateInputs(elevatorInputs);
        Logger.processInputs("Elevator", elevatorInputs);
    }

    public void setElevator(double prop) {
        elevator.setElevator(prop);
    }
}


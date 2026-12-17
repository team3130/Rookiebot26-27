package frc.robot.subsystems.elevator;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class Elevator extends SubsystemBase {
  private final ElevatorIO io;
  private final ElevatorIOInputsAutoLogged elevatorInputs = new ElevatorIOInputsAutoLogged();

  public static enum ElevatorDirection {
    UP,
    DOWN
  }

  public Elevator(ElevatorIO elevatorIO) {
    io = elevatorIO;
  }
  ;

  @Override
  public void periodic() {
    io.updateInputs(elevatorInputs);
    Logger.processInputs("Elevator", elevatorInputs);
  }

  public void moveElevator(ElevatorDirection dir) {
    switch (dir) {
      case UP:
        io.moveElevatorUp();
      default:
        io.moveElevatorDown();
    }
  }
}

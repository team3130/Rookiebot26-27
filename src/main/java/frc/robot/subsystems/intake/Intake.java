package frc.robot.subsystems.intake;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class Intake extends SubsystemBase {
  private final IntakeIO intake;
  private final IntakeIOInputsAutoLogged intakeInputs = new IntakeIOInputsAutoLogged();

  public Intake(IntakeIO intakeIO) {
    intake = intakeIO;
  }
  ;

  @Override
  public void periodic() {
    intake.updateInputs(intakeInputs);
    Logger.processInputs("Intake", intakeInputs);
  }

  public void setIntake(double prop) {
    intake.setIntake(prop);
  }
}

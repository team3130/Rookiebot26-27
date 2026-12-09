package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.intake.IntakeIO.IntakeIOInputs;

public class Intake extends SubsystemBase{
    private final IntakeIO intake;
    private final IntakeIOInputsAutoLogged intakeInputs = new IntakeIOInputsAutoLogged();

    public Intake(IntakeIO intakeIO) {
        intake = intakeIO;
    };

    @Override
    public void periodic() {
        intake.updateInputs(intakeInputs);
        Logger.processInputs("Intake", intakeInputs);
    }
    
}

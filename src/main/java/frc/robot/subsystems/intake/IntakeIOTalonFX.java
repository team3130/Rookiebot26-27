package frc.robot.subsystems.intake;

import com.ctre.phoenix6.hardware.TalonFX;

public class IntakeIOTalonFX implements IntakeIO {
    
    private final TalonFX leftTalon;
    
    private final TalonFX rightTalon;

    private final IntakeConstants constants;

    public IntakeIOTalonFX (IntakeConstants constants) {
        this.constants = constants;
        leftTalon = new TalonFX(constants.leftCanID, constants.canBus);
        rightTalon = new TalonFX(constants.rightCanID, constants.canBus)
    }

}

package frc.robot.subsystems.elevator;

import com.ctre.phoenix6.hardware.TalonFX;

public class ElevatorIOTalonFX implements ElevatorIO {

    private final TalonFX leftTalon;

    private final TalonFX rightTalon;

    private final ElevatorConstants constants;

    public ElevatorIOTalonFX (ElevatorConstants constants) {
        this.constants = constants;
        leftTalon = new TalonFX(constants.leftCanID, constants.canBus);
        rightTalon = new TalonFX(constants.rightCanID, constants.canBus);

    }



}

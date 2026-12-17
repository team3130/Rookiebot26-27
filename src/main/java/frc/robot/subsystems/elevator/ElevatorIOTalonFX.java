package frc.robot.subsystems.elevator;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import edu.wpi.first.math.filter.Debouncer;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Voltage;

public class ElevatorIOTalonFX implements ElevatorIO {

  private final TalonFX leftTalon;

  private final TalonFX rightTalon;

  private final ElevatorConstants constants = new ElevatorConstants();

  private final StatusSignal<AngularVelocity> leftVelocity;
  private final StatusSignal<Voltage> leftAppliedVolts;
  private final StatusSignal<Current> leftCurrent;

  private final StatusSignal<AngularVelocity> rightVelocity;
  private final StatusSignal<Voltage> rightAppliedVolts;
  private final StatusSignal<Current> rightCurrent;

  private final Debouncer leftConnectedDebounce =
      new Debouncer(0.5, Debouncer.DebounceType.kFalling);
  private final Debouncer rightConnectedDebounce =
      new Debouncer(0.5, Debouncer.DebounceType.kFalling);

  final DutyCycleOut elevatorRequest = new DutyCycleOut(0.0);

  public ElevatorIOTalonFX() {
    this.leftTalon = new TalonFX(ElevatorConstants.leftCanID, constants.canBus);
    this.rightTalon = new TalonFX(ElevatorConstants.rightCanID, constants.canBus);

    this.rightTalon.setControl(
        new Follower(this.leftTalon.getDeviceID(), MotorAlignmentValue.Opposed));

    leftVelocity = leftTalon.getVelocity();
    leftAppliedVolts = leftTalon.getMotorVoltage();
    leftCurrent = leftTalon.getStatorCurrent();

    rightVelocity = rightTalon.getVelocity();
    rightAppliedVolts = rightTalon.getMotorVoltage();
    rightCurrent = rightTalon.getStatorCurrent();

    BaseStatusSignal.setUpdateFrequencyForAll(50, rightVelocity, rightAppliedVolts, rightCurrent);
    BaseStatusSignal.setUpdateFrequencyForAll(50, leftVelocity, leftAppliedVolts, leftCurrent);
  }

  @Override
  public void updateInputs(ElevatorIOInputs inputs) {
    var leftStatus = BaseStatusSignal.refreshAll(leftVelocity, leftAppliedVolts, leftCurrent);
    var rightStatus = BaseStatusSignal.refreshAll(rightVelocity, rightAppliedVolts, rightCurrent);

    inputs.leftConnected = leftConnectedDebounce.calculate(leftStatus.isOK());
    inputs.rightConnected = rightConnectedDebounce.calculate(rightStatus.isOK());

    inputs.leftAppliedVolts = leftAppliedVolts.getValueAsDouble();
    inputs.rightAppliedVolts = rightAppliedVolts.getValueAsDouble();
    inputs.leftVelocityRadPerSec = Units.rotationsToRadians(leftVelocity.getValueAsDouble());
    inputs.rightVelocityRadPerSec = Units.rotationsToRadians(rightVelocity.getValueAsDouble());
    inputs.leftCurrentAmps = leftCurrent.getValueAsDouble();
    inputs.rightCurrentAmps = rightCurrent.getValueAsDouble();
  }

  @Override
  public void moveElevatorUp() {
    leftTalon.setControl(elevatorRequest.withOutput(-constants.speed));
  }

  @Override
  public void moveElevatorDown() {
    leftTalon.setControl(elevatorRequest.withOutput(constants.speed));
  }
}

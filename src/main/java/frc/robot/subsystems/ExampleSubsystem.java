// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import frc.robot.Constants;
import frc.robot.commands.ExampleCommand;

public class ExampleSubsystem extends SubsystemBase {
  /** Creates a new ExampleSubsystem. */
  public ExampleSubsystem() {}

  /**
   * Example command factory method.
   *
   * @return a command
   */
  public static final PWMSparkMax motor1 = new PWMSparkMax(Constants.portOne);
  public static final PWMSparkMax motor2 = new PWMSparkMax(Constants.portTwo);

  public Command exampleMethodCommand() 
{
    return runEnd(
        () -> {
          motor1.set(ExampleCommand.yPos + ExampleCommand.rightX);
          motor2.set(ExampleCommand.yPos + ExampleCommand.leftX);
        },
        () -> 
        {
          motor1.set(0);
          motor2.set(0);
        }
    );
}

public Command motorTestChange()
{
  return runOnce(
    () -> {
      if (ExampleCommand.motorTest > 8)
      {
        ExampleCommand.motorTest = 0;
      }
      ExampleCommand.motorTest++;
    }  
  );
}

public Command motorTest()
{
  return runEnd(
    () -> {
    ExampleCommand.testingMotor.set(1);
    } ,
    () -> {
    ExampleCommand.testingMotor.set(0);
    } 
  );
}

  /**
   * An example method querying a boolean state of the subsystem (for example, a digital sensor).
   *
   * @return value of some boolean subsystem state, such as a digital sensor.
   */
  public boolean exampleCondition() {
    // Query some boolean state, such as a digital sensor.
    return false;
  }


  @Override
  public void periodic() {}

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}

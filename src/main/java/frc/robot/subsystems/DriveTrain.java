// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import frc.robot.Constants;
import frc.robot.commands.ExampleCommand;

public class DriveTrain extends SubsystemBase {


  /** Creates a new ExampleSubsystem. */
  public DriveTrain() {}

  /**
   * Example command factory method.
   *
   * @return a command
   */


  //Once we figure out how to get the command declaration working in RobotContainer, just paste this in there and we should be good.
  public static final PWMSparkMax motor1 = new PWMSparkMax(Constants.portOne);
  public static final PWMSparkMax motor2 = new PWMSparkMax(Constants.portTwo);

  public XboxController controller = new XboxController(0);
  public static boolean leftBumper = false;
  public static double yPos = 0;
  public static double rightX = 0;
  public static double leftX = 0;
  public static int motorTest = 2;
  public static PWMSparkMax testingMotor = new PWMSparkMax(motorTest);

public Command exampleMethodCommand() 
{
    return runEnd(
        () -> {
          yPos = controller.getRawAxis(Constants.yAxis);
          rightX = controller.getRawAxis(Constants.rightXAxis);
          leftX = controller.getRawAxis(Constants.leftXAxis);
          motor1.set(yPos + rightX);
          motor2.set(yPos + leftX);
          System.out.println("Command is running!");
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
      if (motorTest > 8)
      {
        motorTest = 0;
      }
      motorTest++;
    }  
  );
}

public Command motorTest()
{
  return runEnd(
    () -> {
    testingMotor.set(1);
    } ,
    () -> {
    testingMotor.set(0);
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

  public void setDefaultCommand(DriveTrain driveTrain) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'setDefaultCommand'");
  }
}

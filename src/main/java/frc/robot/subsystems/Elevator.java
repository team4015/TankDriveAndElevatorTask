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
import frc.robot.RobotContainer;


public class Elevator extends SubsystemBase {


  /** Creates a new ExampleSubsystem. */
  public Elevator() {}

  /**
   * Example command factory method.
   *
   * @return a command
   */


  public static final PWMSparkMax elevatorMotor = new PWMSparkMax(Constants.portOne);
  public XboxController controller = new XboxController(0);

  //THE THINGETH WE HAVETH TO DO - BOXE NGUYEN
  private double height = 0;

//Once we figure out how to get the command declaration working in RobotContainer, just paste this in there and we should be good. -Ryan
public Command exampleMethodCommand() 
{
    return runEnd(
        () -> {
          //if the height is over maximum
          if(height > Constants.maxTopHeight)
          {
            height = Constants.maxTopHeight;
          }
          else if(height < Constants.maxBottomHeight)
          {
            height = Constants.maxBottomHeight;
          }
          System.out.println("Command is running!"); //Debug line. Ignore. Will remove when task is done. -Ryan

          //the rest is yours ;) - Boxe
        },
        () -> 
        {
          elevatorMotor.set(0);
        }
    );
}

//get
public double getHeight()
{
  return height;
}

//set the height to something
public Command setHeight(double _height)
{
  return runOnce(() ->
  {
    //yo guys add ur code here - Boxe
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

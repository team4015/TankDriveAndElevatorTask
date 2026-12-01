// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.ExampleSubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import frc.robot.Constants;

/** An example command that uses an example subsystem. */
public class ExampleCommand extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final ExampleSubsystem m_subsystem;

  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public ExampleCommand(ExampleSubsystem subsystem) {
    m_subsystem = subsystem;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(subsystem);

  }

  public XboxController controller = new XboxController(0);
  public static boolean leftBumper = false;
  public static double yPos = 0;
  public static double rightX = 0;
  public static double leftX = 0;
  public static int motorTest = 0;
  public static PWMSparkMax testingMotor = new PWMSparkMax(motorTest);
  
    // Called when the command is initially scheduled.
    @Override
    public void initialize() {}
  
    // Called every time the scheduler runs while the command is scheduled.
    @Override
    public void execute() 
    {
      yPos = controller.getRawAxis(Constants.yAxis);
      rightX = controller.getRawAxis(Constants.rightXAxis);
      leftX = controller.getRawAxis(Constants.leftXAxis);
      testingMotor = new PWMSparkMax(motorTest);
    if (yPos <= -Constants.deadZone && yPos >= Constants.deadZone)
    {
      yPos = 0;
    }
    if (rightX <= -Constants.deadZone && rightX >= Constants.deadZone)
    {
      rightX = 0;
    }
    if (leftX <= -Constants.deadZone && leftX >= Constants.deadZone)
    {
      leftX = 0;
    }
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}

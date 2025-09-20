// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.util.sendable.SendableRegistry;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.MotorController;
import edu.wpi.first.wpilibj.motorcontrol.PWMMotorController;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

/**
 * This is a demo program showing the use of the DifferentialDrive class, specifically it contains
 * the code necessary to operate a robot with tank drive.
 */
public class Robot extends TimedRobot {
  private final DifferentialDrive m_robotDrive;
  private final CommandXboxController xboxController;
  

  private final PWMSparkMax m_leftMotor0 = new PWMSparkMax(0);
  private final PWMSparkMax m_rightMotor0 = new PWMSparkMax(1);
  private final PWMSparkMax m_leftMotor1 = new PWMSparkMax(2);
  private final PWMSparkMax m_rightMotor1 = new PWMSparkMax(3);
  private final PWMSparkMax m_shooterMotor = new PWMSparkMax(4);
  private final PWMSparkMax m_rotorMotor = new PWMSparkMax(5);
  /** Called once at the beginning of the robot program. */
  public Robot() {
    // We need to invert one side of the drivetrain so that positive voltages
    // result in both sides moving forward. Depending on how your robot's
    // gearbox is constructed, you might have to invert the left side instead.
    m_rightMotor0.setInverted(true);
    m_rightMotor0.addFollower(m_rightMotor1);
    m_leftMotor0.addFollower(m_leftMotor1);
    m_robotDrive = new DifferentialDrive(m_leftMotor0::set, m_rightMotor0::set);
    xboxController = new CommandXboxController(0);

    SendableRegistry.addChild(m_robotDrive, m_leftMotor0);
    SendableRegistry.addChild(m_robotDrive, m_leftMotor1);
    SendableRegistry.addChild(m_robotDrive, m_rightMotor0);
    SendableRegistry.addChild(m_robotDrive, m_rightMotor1);
  }
  

  @Override
  public void teleopPeriodic() {
    
    m_robotDrive.tankDrive((xboxController.getRightY()), (xboxController.getLeftY()));
    if (xboxController.leftBumper().getAsBoolean()) {
      m_shooterMotor.set(-1);
    
      }else{
      m_shooterMotor.stopMotor();
   }
 
  if (xboxController.rightBumper().getAsBoolean()) {
    m_rotorMotor.set(.2);
  
    }else if (xboxController.b().getAsBoolean()) {
   
      m_rotorMotor.set(-.2); 
   
    }else{
   
      m_rotorMotor.stopMotor();
  }

  
 }
}
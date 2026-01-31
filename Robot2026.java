// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.AnalogInput;
import edu.wpi.first.wpilibj.AnalogTrigger;
import edu.wpi.first.wpilibj.DigitalInput;
// import edu.wpi.first.wpilibj.Joystick;
// import edu.wpi.first.net.PortForwarder;
import edu.wpi.first.wpilibj2.command.InstantCommand;
// import edu.wpi.first.util.sendable.SendableRegistry;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;

import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

/**
 * This is a demo program showing the use of the ArcadeDrive class, specifically it contains
 * the code necessary to operate a robot with tank drive.
 */
public class Robot extends TimedRobot {

  private final SparkMax m_leftLeadSparkMax = new SparkMax(2, MotorType.kBrushless);
  private final SparkMax m_rightLeadSparkMax = new SparkMax(1, MotorType.kBrushless);
  private final SparkMax m_leftFollowSparkMax = new SparkMax(3, MotorType.kBrushless);
  private final SparkMax m_rightFollowSparkMax = new SparkMax(4, MotorType.kBrushless);
  
  private final DifferentialDrive m_robotDrive = new DifferentialDrive(m_leftLeadSparkMax::set, m_rightLeadSparkMax::set);

  SparkMax m_LimitTestMotor = new SparkMax(9, MotorType.kBrushless);

  private final XboxController m_controller = new XboxController(0);

  private final Timer m_timer = new Timer();
  
  // DigitalInput m_toplimitSwitch = new DigitalInput(0);
  // DigitalInput m_bottomlimitSwitch = new DigitalInput(1);
  // private final DigitalInput m_limitSwitch = new DigitalInput(0);

  /** Called once at the beginning of the robot program. */
  public Robot() {
    // Invert right side motors so both sides drive forward together
    // Test to confirm which side needs inversion based on your gearbox
    m_rightLeadSparkMax.setInverted(true);
    m_rightFollowSparkMax.setInverted(true);

    // Configure left follower (CAN 3) to follow left lead (CAN 2)
    SparkMaxConfig leftFollowConfig = new SparkMaxConfig();
    leftFollowConfig.follow(2);
    m_leftFollowSparkMax.configure(leftFollowConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // Configure right follower (CAN 4) to follow right lead (CAN 1)
    SparkMaxConfig rightFollowConfig = new SparkMaxConfig();
    rightFollowConfig.follow(1);
    m_rightFollowSparkMax.configure(rightFollowConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  

  @Override
  public void teleopPeriodic() {
    // Follower motors automatically mirror lead motors - only command m_robotDrive
    m_robotDrive.arcadeDrive(m_controller.getLeftY(), m_controller.getLeftX());

    // DigitalInput m_toplimitSwitch = new DigitalInput(2);
   //  DigitalInput m_bottomlimitSwitch = new DigitalInput(1);

    if (m_controller.getAButtonPressed()) {
      m_LimitTestMotor.set(.4);
    } 

    if (m_controller.getAButtonReleased()) {
      m_LimitTestMotor.set(.0);
    }
     
    if (m_controller.getBButtonPressed()) {
      m_LimitTestMotor.setInverted(true);
      m_LimitTestMotor.set(.4);
    }
    if (m_controller.getBButtonReleased()) {
      m_LimitTestMotor.setInverted(false);
      m_LimitTestMotor.set(.0);
    }


    if (m_controller.getYButtonPressed()) {
      // PERIPHERAL FOR Y HERE
    }
    if (m_controller.getYButtonReleased()) {

    }

    if (m_controller.getXButtonPressed()) {
      // PERIPHERAL FOR X HERE
    }
    if (m_controller.getXButtonReleased()) {

    }


  }

  @Override
  public void autonomousInit() {
    m_timer.restart();
  }

  @Override
  public void autonomousPeriodic() {
    if (m_timer.get() < 2.0) {
      // arcadeDrive(speed, rotation) - rotation = 0 for driving straight
      m_robotDrive.arcadeDrive(0.1, 0, false);
    } else {
      m_robotDrive.stopMotor();
    }
  }


  /** private final limitClimbThing(double speed) {
       if (!topLimit.get() && speed > 0 {
          climbMotor.set(0);
        }
        else {
          climbMotor.set(speed);
        }
        );
      }
  */
}

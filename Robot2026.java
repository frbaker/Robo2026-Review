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

// import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
// import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
// import com.revrobotics.spark.config.SparkBaseConfig;
// import com.revrobotics.spark.SparkBase;

/**
 * This is a demo program showing the use of the ArcadeDrive class, specifically it contains
 * the code necessary to operate a robot with tank drive.
 */
public class Robot extends TimedRobot {

  // TODO: Verify these CAN IDs match your physical wiring
  private final SparkMax m_leftLeadSparkMax = new SparkMax(2, MotorType.kBrushless);
  private final SparkMax m_rightLeadSparkMax = new SparkMax(1, MotorType.kBrushless);
  private final SparkMax m_leftFollowSparkMax = new SparkMax(3, MotorType.kBrushless);
  private final SparkMax m_rightFollowSparkMax = new SparkMax(4, MotorType.kBrushless);

  // TODO: You only need ONE DifferentialDrive object. The follow motors should be
  // configured to "follow" the lead motors instead of being commanded separately.
  // Look into SparkMax.follow() method - this ensures both motors on each side
  // always spin together and reduces the chance of commanding them differently.
  private final DifferentialDrive m_robotDrive = new DifferentialDrive(m_leftLeadSparkMax::set, m_rightLeadSparkMax::set);
  private final DifferentialDrive m_robotDrive2 = new DifferentialDrive(m_leftFollowSparkMax::set, m_rightFollowSparkMax::set);

  // TODO: Rename this to describe what mechanism it controls (e.g., m_climbMotor, m_intakeMotor)
  // Good variable names make code easier to understand and maintain.
  SparkMax m_LimitTestMotor = new SparkMax(9, MotorType.kBrushless);

  private final XboxController m_controller = new XboxController(0);

  private final Timer m_timer = new Timer();
  
  // TODO: When ready to add limit switches, uncomment and update DIO port numbers.
  // Limit switches protect mechanisms from over-traveling. See the 'robot2' file
  // for example code showing how to check limit switches before running a motor.
  // DigitalInput m_toplimitSwitch = new DigitalInput(0);
  // DigitalInput m_bottomlimitSwitch = new DigitalInput(1);

  /** Called once at the beginning of the robot program. */
  public Robot() {
    // TODO: IMPORTANT - You need to uncomment the inversion lines below!
    // Without inverting one side, both sides spin the same direction and
    // the robot will spin in circles instead of driving straight.
    // Test which side needs inversion based on your gearbox setup.
    // m_rightLeadSparkMax.setInverted(true);
    // m_rightFollowSparkMax.setInverted(true);
    // m_rightLeadSparkMax.configure(new SparkBaseConfig.inverted(true), ResetMode.kFollower, PersistMode.kPersistParameters);

    // SendableRegistry.addChild(m_robotDrive, m_leftLeadSparkMax);
    // SendableRegistry.addChild(m_robotDrive, m_rightLeadSparkMax);
    // SendableRegistry.addChild(m_robotDrive, m_leftFollowSparkMax);
    // SendableRegistry.addChild(m_robotDrive, m_rightFollowSparkMax);
    
    // DigitalInput m_input = new DigitalInput(0);
    
    // AnalogTrigger m_Trigger0 = new AnalogTrigger(0);
    // AnalogInput m_input = new AnalogInput(1);
    // AnalogTrigger m_Trigger1 = new AnalogTrigger(m_input);
    /**
     * DigitalInput m_toplimitSwitch = new DigitalInput(2);
    DigitalInput m_bottomlimitSwitch = new DigitalInput(1);
    */
  }

  

  @Override
  public void teleopPeriodic() {
    m_robotDrive.arcadeDrive(m_controller.getLeftY(), m_controller.getLeftX());
    m_robotDrive2.arcadeDrive(m_controller.getLeftY(), m_controller.getLeftX());

    // DigitalInput m_toplimitSwitch = new DigitalInput(2);
   //  DigitalInput m_bottomlimitSwitch = new DigitalInput(1);

    // A Button: Run motor forward while held
    if (m_controller.getAButtonPressed()) {
      m_LimitTestMotor.set(.4);
    }
    if (m_controller.getAButtonReleased()) {
      m_LimitTestMotor.set(0);
    }

    // B Button: Run motor in reverse while held
    // TODO: Consider using negative speed instead of setInverted().
    // Calling setInverted(true) then setInverted(false) can cause confusion.
    // Simpler approach: m_LimitTestMotor.set(-0.4) for reverse.
    if (m_controller.getBButtonPressed()) {
      m_LimitTestMotor.setInverted(true);
      m_LimitTestMotor.set(.4);
    }
    if (m_controller.getBButtonReleased()) {
      m_LimitTestMotor.setInverted(false);
      m_LimitTestMotor.set(0);
    }


    // TODO: Decide what Y and X buttons should control and implement them.
    // Examples: intake, shooter, climber, etc.
    if (m_controller.getYButtonPressed()) {
    }
    if (m_controller.getYButtonReleased()) {
    }

    if (m_controller.getXButtonPressed()) {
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
    // TODO: This autonomous drives forward AND turns right for 2 seconds.
    // arcadeDrive(speed, rotation) - if you want to drive straight, rotation should be 0.
    // Example: arcadeDrive(0.5, 0) drives forward at 50% speed with no turning.
    if (m_timer.get() < 2.0) {
      m_robotDrive.arcadeDrive(0.1, 0.1, false);
      m_robotDrive2.arcadeDrive(0.1, 0.1, false);
    } else {
      m_robotDrive.stopMotor();
      m_robotDrive2.stopMotor();
    }
  }


  // TODO: Fix this method - it has syntax errors:
  // 1. Missing closing parenthesis on the if condition
  // 2. Remove the extra ");" before the closing brace
  // 3. Change "private final" to "private void" (methods need a return type)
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

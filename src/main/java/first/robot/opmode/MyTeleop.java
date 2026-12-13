/*
 * Copyright 2026 FRCSoftware
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package first.robot.opmode;

import first.robot.Robot;
import org.wpilib.command3.button.CommandGamepad;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;

@Teleop
public class MyTeleop extends PeriodicOpMode {
  private final Robot robot;
  private final CommandGamepad gamepad = new CommandGamepad(0);

  /** The Robot instance is passed into the opmode via the constructor. */
  public MyTeleop(Robot robot) {
    this.robot = robot;
    gamepad.leftBumper().whileTrue(robot.intakeLauncher.Intake()).whileTrue(robot.feeder.Intake());
    gamepad.rightBumper().whileTrue(robot.intakeLauncher.Shoot()).whileTrue(robot.feeder.Feed());
    gamepad.faceRight().whileTrue(robot.intakeLauncher.Outtake()).whileTrue(robot.feeder.Outtake());
    robot.drivetrain.setDefaultCommand(
        robot.drivetrain.ArcadeDrive(() -> -gamepad.getLeftY(), () -> gamepad.getRightX()));
  }

  @Override
  public void periodic() {}
}

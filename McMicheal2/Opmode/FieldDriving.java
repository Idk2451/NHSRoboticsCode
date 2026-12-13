package org.firstinspires.ftc.teamcode.NHSRoboticsCode.McMicheal2.Opmode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.NHSRoboticsCode.McMicheal2.Mechanisms.Drivetrain;

@TeleOp
public class FieldDriving extends OpMode {
    Drivetrain drive = new Drivetrain();

    @Override
    public void init() {
        drive.init(hardwareMap);
        drive.resetYaw();
    }

    @Override
    public void loop() {
        telemetry.addData("Welcome to Field Driving!", null);
        telemetry.addData("Heading", drive.getHeading());
        telemetry.update();

        float forward = -gamepad1.left_stick_y;
        float right = gamepad1.left_stick_x;
        float rotate = gamepad1.right_stick_x;
        double launch = gamepad1.right_trigger + gamepad1.left_trigger;

        drive.driveFieldRelative(forward, right, rotate);
        drive.setLauncher(launch);
        if (gamepad1.a) {
            drive.setRightServo(1.0);
            drive.setLeftServo(0);
        }
        if (gamepad1.b) {
            drive.setRightServo(0.5);
            drive.setLeftServo(0.5);
        }
        if (gamepad1.triangle) {
            drive.setIntake(3000);
        }
        if (gamepad1.x) {
            drive.setIntake(0);
        }
    }
}

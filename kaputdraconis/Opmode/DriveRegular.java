package org.firstinspires.ftc.teamcode.NHSRoboticsCode.kaputdraconis.Opmode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.NHSRoboticsCode.kaputdraconis.Mechanisms.Drivetrain;

@TeleOp
public class DriveRegular extends OpMode {
    Drivetrain drive = new Drivetrain();

    @Override
    public void init() {
        drive.init(hardwareMap);
    }

    @Override
    public void loop() {
        telemetry.addData("Driving robot facing", null);

        // Setting variables for driving
        float forward = -gamepad1.left_stick_y;
        float right = gamepad1.left_stick_x;
        float rotate = gamepad1.right_stick_x;
        double launch = gamepad1.right_trigger;

        drive.drive(forward, right, rotate);
        drive.setLauncher(launch);
        if (gamepad1.triangle) {
            drive.setIntake(3000);
        }
        if (gamepad1.x) {
            drive.setIntake(0);
        }
    }
}

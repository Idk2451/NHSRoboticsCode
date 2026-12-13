package org.firstinspires.ftc.teamcode.NHSRoboticsCode.Base.Opmode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.NHSRoboticsCode.Base.Mechanisms.Drivetrain;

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

        drive.drive(forward, right, rotate);
    }
}

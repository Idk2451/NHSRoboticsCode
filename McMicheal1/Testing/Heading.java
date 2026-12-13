package org.firstinspires.ftc.teamcode.NHSRoboticsCode.McMicheal1.Testing;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.NHSRoboticsCode.McMicheal1.Mechanisms.Drivetrain;

@TeleOp
public class Heading extends OpMode {
    Drivetrain drive = new Drivetrain();

    @Override
    public void init() {
        drive.init(hardwareMap);
        drive.resetYaw();
    }

    @Override
    public void loop () {
        telemetry.addData("Heading from drive.getheading()", drive.getHeading());
        telemetry.update();
    }
}

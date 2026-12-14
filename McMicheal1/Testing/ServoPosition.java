package org.firstinspires.ftc.teamcode.NHSRoboticsCode.McMicheal1.Testing;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.NHSRoboticsCode.McMicheal1.Mechanisms.Drivetrain;

@TeleOp
public class ServoPosition extends OpMode {
    private int servo_choice;
    private double servo_value;
    Drivetrain drive = new Drivetrain();

    @Override
    public void init() {
        drive.init(hardwareMap);
    }

    @Override
    public void loop() {
        if (gamepad1.dpad_up) {
            servo_choice = 1;
        }
        else if (gamepad1.dpad_down) {
            servo_choice = 2;
        }
        switch (servo_choice) {
            case 1:
                if (gamepad1.dpad_left) {
                    servo_value -= 0.1;
                    drive.setLeftServo(servo_value);
                }
                else if (gamepad1.dpad_right) {
                    servo_value += 0.1;
                    drive.setLeftServo(servo_value);
                }
                else if (gamepad1.left_bumper) {
                    servo_value += 0.01;
                    drive.setLeftServo(servo_value);
                }
                else if (gamepad1.right_bumper) {
                    servo_value -= 0.01;
                    drive.setLeftServo(servo_value);
                }

            case 2:
                if (gamepad1.dpad_left) {
                    servo_value -= 0.1;
                    drive.setRightServo(servo_value);
                }
                else if (gamepad1.dpad_right) {
                    servo_value += 0.1;
                    drive.setRightServo(servo_value);
                }
                else if (gamepad1.left_bumper) {
                    servo_value += 0.01;
                    drive.setRightServo(servo_value);
                }
                else if (gamepad1.right_bumper) {
                    servo_value -= 0.01;
                    drive.setRightServo(servo_value);
                }
        }
        telemetry.addData("Servo value ", servo_value);
        telemetry.addData("Left servo value ", drive.getLeftServo());
        telemetry.addData("Right servo value", drive.getRightServo());
        telemetry.update();
    }
}

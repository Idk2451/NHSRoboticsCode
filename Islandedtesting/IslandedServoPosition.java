package org.firstinspires.ftc.teamcode.NHSRoboticsCode.Islandedtesting;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class IslandedServoPosition extends OpMode {
    private int servo_choice;
    private double servo_value;
    private Servo intake_servo_left;
    private Servo intake_servo_right;

    @Override
    public void init() {
        intake_servo_left = hardwareMap.servo.get("intake_servo_left");
        intake_servo_right = hardwareMap.servo.get("intake_servo_right");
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
                    intake_servo_left.setPosition(servo_value);
                }
                else if (gamepad1.dpad_right) {
                    servo_value += 0.1;
                    intake_servo_left.setPosition(servo_value);
                }
                else if (gamepad1.left_bumper) {
                    servo_value += 0.01;
                    intake_servo_left.setPosition(servo_value);
                }
                else if (gamepad1.right_bumper) {
                    servo_value -= 0.01;
                    intake_servo_left.setPosition(servo_value);
                }

            case 2:
                if (gamepad1.dpad_left) {
                    servo_value += 0.1;
                    intake_servo_right.setPosition(servo_value);
                }
                else if (gamepad1.dpad_right) {
                    servo_value -= 0.1;
                    intake_servo_right.setPosition(servo_value);
                }
                else if (gamepad1.left_bumper) {
                    servo_value += 0.01;
                    intake_servo_right.setPosition(servo_value);
                }
                else if (gamepad1.right_bumper) {
                    servo_value -= 0.01;
                    intake_servo_right.setPosition(servo_value);
                }
        }
        telemetry.addData("Servo value ", servo_value);
        telemetry.addData("Left servo value ", intake_servo_left.getPosition());
        telemetry.addData("Right servo value", intake_servo_right.getPosition());
        telemetry.update();
    }
}

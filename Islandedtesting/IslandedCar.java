package org.firstinspires.ftc.teamcode.NHSRoboticsCode.Islandedtesting;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp
public class IslandedCar extends OpMode {
    private DcMotor core_motor;
    private String motor_name;


    @Override
    public void init() {
        core_motor = hardwareMap.get(DcMotor.class, "front_right");
        motor_name = "front_right";
    }

    @Override
    public void loop() {
        telemetry.addData("This class is only for testing components and these tests are decided upon by the programmer", null);
        telemetry.addData("front_right is right on DPAD \n front_left is left on DPAD \n back_right is up on DPAD \n back_left is down on DPAD. \n Choose any of these to switch motor", null);
        float right_trigger_value = (gamepad1.right_trigger);
        float left_trigger_value = (-gamepad1.left_trigger);
        float speed = left_trigger_value + right_trigger_value;
        core_motor.setPower(speed);
        telemetry.addData("Motor power", speed);
        telemetry.addData("Your are using motor: ", motor_name);


        if (gamepad1.dpad_right) {
            core_motor = hardwareMap.get(DcMotor.class, "front_right");
            motor_name = "front_right";
        }
        if (gamepad1.dpad_left) {
            core_motor = hardwareMap.get(DcMotor.class, "front_left");
            motor_name = "front_left";
        }
        if (gamepad1.dpad_up) {
            core_motor = hardwareMap.get(DcMotor.class, "back_right");
            motor_name = "back_right";
        }
        if (gamepad1.dpad_down) {
            core_motor = hardwareMap.get(DcMotor.class, "back_left");
            motor_name = "back_left";
        }
        telemetry.update();
    }
}

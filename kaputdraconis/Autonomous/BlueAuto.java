package org.firstinspires.ftc.teamcode.NHSRoboticsCode.kaputdraconis.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.NHSRoboticsCode.kaputdraconis.Mechanisms.Drivetrain;

@Autonomous
public class BlueAuto extends OpMode {
    Drivetrain drive = new Drivetrain();
    ElapsedTime timer1 = new ElapsedTime();
    State state = State.START;
    enum State {
        START
    }



    @Override
    public void init() {
        drive.init(hardwareMap);
        drive.resetIMU();
    }

    @Override
    public void init_loop() {
        telemetry.addData("Heading ", drive.getHeading());
        telemetry.update();
    }

    @Override
    public void start() {
        timer1.reset();
    }

    @Override
    public void loop() {
        telemetry.addData("State ", state);
        telemetry.addData("Time Elapsed", timer1);
        switch (state) {
            case START:
                if (timer1.milliseconds() >= 1500) {
                    timer1.reset();
                }
                else {
                    drive.driveStraight(1,0);
                }
        }
    }

}

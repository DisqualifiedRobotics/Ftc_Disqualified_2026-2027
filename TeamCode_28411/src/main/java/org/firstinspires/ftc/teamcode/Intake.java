package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

public class Intake {

    DcMotor intakeMotor;
    Servo indexingBlocker;

    ElapsedTime wait;

    float servoPose = 1;

    public Intake(HardwareMap hardwareMap) {

        wait = new ElapsedTime();

        intakeMotor = hardwareMap.get(DcMotor.class, "intake_motor");
        indexingBlocker = hardwareMap.get(Servo.class, "indexing_blocker");
        indexingBlocker.setDirection(Servo.Direction.REVERSE);
        intakeMotor.setDirection(DcMotor.Direction.REVERSE);
        wait.startTime();
    }


    public void update(boolean isIntaking, boolean isShooting, boolean isOuttaking, float intakeSpeed, float desiredFlywheelVelocity, float currentFlywheelVelocity, boolean isIndexing) {

        servoPose = 0.8F;

        if(isIntaking) {
            if(isOuttaking) {
                intakeSpeed *= -intakeSpeed;
            }
        } else {
            intakeSpeed = 0;
        }

        if (isShooting) {

            //(wait.seconds() > 2)

            if(isIndexing) {
                servoPose = 0;
            }
        } else {
            wait.reset();
        }

        indexingBlocker.setPosition(servoPose);
        intakeMotor.setPower(intakeSpeed);
    }
}

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {
    DcMotorEx shooterMotor;


    public Shooter(HardwareMap hardwareMap) {

        shooterMotor = hardwareMap.get(DcMotorEx.class, "shooter_motor");
        shooterMotor.setDirection(DcMotorEx.Direction.REVERSE);
        shooterMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER); // for velocity readings
    }

    public void shoot(boolean isShooting, float desiredSpeed) {
        if (isShooting) {
            shooterMotor.setVelocity(desiredSpeed);
        } else {
            shooterMotor.setVelocity(0);
        }
    }

    public float currentFlywheelVelocity() {
        return (float) shooterMotor.getVelocity();
    }
}

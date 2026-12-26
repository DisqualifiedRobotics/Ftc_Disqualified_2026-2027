package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp
public class MainTeleop extends OpMode {

    MecanumDrive driveTrian;
    Intake intake;
    Shooter pollenShooter;

    private static float shootingSpeed = 0.5F, intakeSpeed = 0.7F;

    private static boolean isShooting = false, isIntaking = false, isOuttaking = false, isIndexing = false;

    @Override
    public void init() {
        driveTrian = new MecanumDrive(hardwareMap);
        intake = new Intake(hardwareMap);
        pollenShooter = new Shooter(hardwareMap);
    }

    @Override
    public void loop() {

        telemetry.addData("Shoot", isShooting);
        telemetry.addData("Intake", isIntaking);
        telemetry.addData("Outtake", isOuttaking);
        telemetry.addData("Index:", isIndexing);
        telemetry.addData("Flywheel Speed", pollenShooter.currentFlywheelVelocity());
        telemetry.addData("WantedSpeed:", shootingSpeed);

        if (gamepad1.rightBumperWasReleased()){
            isShooting = !isShooting;
        }


        if (gamepad1.leftBumperWasReleased()){
            isIntaking = !isIntaking;
        }

        isIndexing = false;
        if (gamepad1.right_trigger > 0){
            isIndexing = true; 
        }


       // isIntaking = false;
        //if (gamepad1.left_trigger_pressed) {
       //     isIntaking = true;
       // }

        isOuttaking = false;
        if (gamepad1.left_bumper) {
            isOuttaking = true;
        }



        if(gamepad1.dpadUpWasPressed()) {
            shootingSpeed += 0.1F;
        } else if (gamepad1.dpadDownWasPressed()) {
            shootingSpeed -= 0.1F;
        }

        driveTrian.drive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        intake.update(isIntaking, isShooting, isOuttaking, intakeSpeed, shootingSpeed, pollenShooter.currentFlywheelVelocity(), isIndexing);
        pollenShooter.shoot(isShooting, shootingSpeed);
    }
}
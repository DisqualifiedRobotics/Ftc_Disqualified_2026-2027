package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp
public class TestDrivetrain extends OpMode {

    DcMotor frontLeftDrive;
    DcMotor frontRightDrive;
    DcMotor backLeftDrive;
    DcMotor backRightDrive;

    private int frontRightSpeed, frontLeftSpeed, backRightSpeed, backLeftSpeed;

    public void init() {

        // Hardware Map (Match device name with configuration in DriverHub)
        frontLeftDrive = hardwareMap.get(DcMotor.class, "front_left_drive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "front_right_drive");
        backLeftDrive = hardwareMap.get(DcMotor.class, "back_left_drive");
        backRightDrive = hardwareMap.get(DcMotor.class, "back_right_drive");

        // Change Motor Directions
        frontLeftDrive.setDirection(DcMotor.Direction.FORWARD);
        frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backRightDrive.setDirection(DcMotor.Direction.REVERSE);

    }


    public void loop() {
        frontRightSpeed = 0;
        frontLeftSpeed = 0;
        backRightSpeed = 0;
        backLeftSpeed = 0;

        if (gamepad1.y) {
            frontLeftSpeed = 1;
        }

        if (gamepad1.b) {
            frontRightSpeed = 1;
        }

        if (gamepad1.x) {
            backLeftSpeed = 1;
        }

        if (gamepad1.a) {
            backRightSpeed = 1;
        }

        frontRightDrive.setPower(frontRightSpeed);
        frontLeftDrive.setPower(frontLeftSpeed);
        backRightDrive.setPower(backRightSpeed);
        backLeftDrive.setPower(backLeftSpeed);
    }
}

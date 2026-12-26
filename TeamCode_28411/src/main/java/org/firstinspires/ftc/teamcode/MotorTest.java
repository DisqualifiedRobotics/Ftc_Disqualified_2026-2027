package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp
public class MotorTest  extends OpMode {
    DcMotor shooterMotor;
    DcMotor intakeMotor;

    private static float shooterSpeed, intakeSpeed;
    private static boolean isA = false;


    @Override
    public void init() {
        shooterMotor = hardwareMap.get(DcMotor.class, "shooter_motor");
        intakeMotor = hardwareMap.get(DcMotor.class, "intake_motor");
    }

    @Override
    public void loop() {
        if (gamepad1.dpadUpWasPressed())
            shooterSpeed = 0.7F;
        else if (gamepad1.dpadDownWasPressed())
            shooterSpeed = -0.F;

        shooterMotor.setPower(shooterSpeed); // trigger buttons do not work

        /* == james' testing this = //
        if (gamepad1.aWasPressed()) { isA = !isA; }

        if (isA) {
            shooterMotor.setPower(1); // no clue if this is safe
        } else {
            shooterMotor.setPower(0);
        }

         */

        telemetry.addData("a", isA);
        telemetry.addData("Flywheel Speed -> ", shooterSpeed);

//        if (gamepad1.aWasPressed() || gamepad1.yWasPressed())
//            intakeSpeed = 0.5F;
//        else if (gamepad1.yWasPressed())
//            intakeSpeed = 0.5F;
//
//        intakeMotor.setPower(intakeSpeed * gamepad2.left_trigger);
    }
}

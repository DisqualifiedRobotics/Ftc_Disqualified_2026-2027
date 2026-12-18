package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name="32964 Main Teleop")
public class MainTeleop extends OpMode {

    boolean is_Intake = false;

    int targetVelocity = 1190;

    private DcMotor intakeMotor;
    private DcMotor flywheel;
    private CRServo crServo;
    private Servo pollenServo;

    MecanumDrive drivetrain;

    @Override
    public void init() {
        // Initialize Constructor, pass hardwareMap
        drivetrain = new MecanumDrive(hardwareMap);

        intakeMotor = hardwareMap.get(DcMotor.class, "intake_motor");
        flywheel = hardwareMap.get(DcMotor.class, "shooter_motor");
        crServo = hardwareMap.get(CRServo.class, "shooter_servo");
        pollenServo = hardwareMap.get(Servo.class, "pollen_servo");

        flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheel.setDirection(DcMotorSimple.Direction.FORWARD);
        crServo.setDirection(DcMotorSimple.Direction.REVERSE);
        pollenServo.setPosition(1);

        telemetry.addLine("$$$$$$\\ $$\\   $$\\ $$$$$$\\ $$$$$$$$\\ \n" +
                "\\_$$  _|$$$\\  $$ |\\_$$  _|\\__$$  __|\n" +
                "  $$ |  $$$$\\ $$ |  $$ |     $$ |   \n" +
                "  $$ |  $$ $$\\$$ |  $$ |     $$ |   \n" +
                "  $$ |  $$ \\$$$$ |  $$ |     $$ |   \n" +
                "  $$ |  $$ |\\$$$ |  $$ |     $$ |   \n" +
                "$$$$$$\\ $$ | \\$$ |$$$$$$\\    $$ |   \n" +
                "\\______|\\__|  \\__|\\______|   \\__|   \n" +
                "                                    \n" +
                "                                    \n" +
                "                                    ");
    }

    @Override
    public void loop() {
        telemetry.addLine("$$$$$$$\\  $$\\        $$$$$$\\ $$\\     $$\\ \n" +
                "$$  __$$\\ $$ |      $$  __$$\\\\$$\\   $$  |\n" +
                "$$ |  $$ |$$ |      $$ /  $$ |\\$$\\ $$  / \n" +
                "$$$$$$$  |$$ |      $$$$$$$$ | \\$$$$  /  \n" +
                "$$  ____/ $$ |      $$  __$$ |  \\$$  /   \n" +
                "$$ |      $$ |      $$ |  $$ |   $$ |    \n" +
                "$$ |      $$$$$$$$\\ $$ |  $$ |   $$ |    \n" +
                "\\__|      \\________|\\__|  \\__|   \\__|    \n" +
                "                                         \n" +
                "                                         \n" +
                "                                         ");

        intakeControls();
        pollenPoker();
        flywheelControls();


        // Continuously update the drive logic with gamepad inputs
        drivetrain.drive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
    }


    /**
     * Intake Controls
     * This function contains the controls for the intake system using the Core Hex.
     */
    private void intakeControls() {

        if (gamepad1.rightTriggerWasReleased()) {
            is_Intake = !is_Intake;
        }


        // Intake in and out
        if (is_Intake) {
            intakeMotor.setPower(1);
        } else if (gamepad1.right_trigger_pressed) {
            intakeMotor.setPower(-1);
        } else {
            intakeMotor.setPower(0);
        }
    }

    /**
     * Controls for the Pollen poking servo
     * This function contains the code for the servo powered pollen poker on the front of the robot.
     */
    private void pollenPoker() {
        // Servo control for poking out pollen
        if (gamepad1.crossWasPressed()) {
            pollenServo.setPosition(0);
        } else if (gamepad1.circleWasPressed()) {
            pollenServo.setPosition(1);
        }
    }

    /**
     * Controls for the flywheel - manual and auto sequence
     * This function contains the controls for the flywheel system.
     */
    private void flywheelControls() {
        if (gamepad1.triangle) {
            // Manual control for flywheel motor
            ((DcMotorEx) flywheel).setVelocity(targetVelocity);
        } else if (gamepad1.square) {
            // Reverse flywheel
            flywheel.setPower(-0.55);
        } else if (gamepad1.left_trigger_pressed) {
            ((DcMotorEx) flywheel).setVelocity(targetVelocity);
            // Auto feed into flywheel if within a set velocity range
            if (((DcMotorEx) flywheel).getVelocity() >= targetVelocity - 20 && ((DcMotorEx) flywheel).getVelocity() <= targetVelocity + 20) {
                crServo.setPower(1);
            }
        } else if (gamepad1.dpad_up) {
            // Manual control for feeder servo
            crServo.setPower(1);
        } else if (gamepad1.dpad_down || is_Intake) {
            // Reverse feeder
            crServo.setPower(-1);
        } else {
            // Turn off servo and motor when gamepad is not active
            flywheel.setPower(0);
            crServo.setPower(0);
        }
    }
}

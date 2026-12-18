package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
@Autonomous
public class MainAuto extends OpMode {
    MecanumDrive drive;

    @Override
    public void init() {
        drive = new MecanumDrive(hardwareMap);
    }

    @Override
    public void loop() {
        drive.drive(  1, 0, 0);
    }
}

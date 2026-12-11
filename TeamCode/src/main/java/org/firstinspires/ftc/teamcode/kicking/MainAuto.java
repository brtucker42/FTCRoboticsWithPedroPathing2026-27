package org.firstinspires.ftc.teamcode.kicking;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import androidx.annotation.NonNull;

@Autonomous
public class MainAuto extends OpMode {

    Path1 path1;
    Intake intake;
    Transfer transfer;
    Shooter shooter;
    Turret turret;


    int blueSco = 0;
    int blueAud = 1;
    int redSco = 2;
    int redAud = 3;

    @Override
    public void init() {
        telemetry.addLine("Press X for blue team or B for red team.");
        telemetry.update();
    }

    @Override
    public void init_loop() {
        super.init_loop();
        if (gamepad1.x) {
            TeamStorage.isItRedTeam = false;
            telemetry.addLine("Blue selected.");
            telemetry.update();
        }
        if (gamepad1.b) {
            TeamStorage.isItRedTeam = true;
            telemetry.addLine("Red selected.");
            telemetry.update();
        }
    }

    @Override
    public void loop() {

    }

    @Override
    public void stop() {
        // OpModeStorage.autonomousEndPose = follower.pose();
    }
}

package org.firstinspires.ftc.teamcode.kicking;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import androidx.annotation.NonNull;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous
public class MainAuto extends OpMode {

    Follower follower;
    EzPath1 path1;
    Drivetrain drivetrain;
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
        follower = Constants.create(hardwareMap);

        drivetrain = new Drivetrain(follower);
        path1 = new EzPath1();
        intake = new Intake(hardwareMap);
        transfer = new Transfer(hardwareMap);
        shooter = new Shooter(hardwareMap);
        turret = new Turret(hardwareMap);

        telemetry.addLine("Press X for blue team or B for red team.");
        telemetry.update();

        follower.setPose(path1.start);
        follower.update();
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
        //OpModeStorage.autonomousEndPose = follower.pose();
    }
}

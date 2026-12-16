package org.firstinspires.ftc.teamcode.kicking;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import androidx.annotation.NonNull;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous
public class MainAuto extends OpMode {

    private Follower follower;
    EzPath1 path1;
    //Drivetrain drivetrain;
    Intake intake;
    Transfer transfer;
    Shooter shooter;
    Turret turret;


    int blueSco = 0;
    int blueAud = 1;
    int redSco = 2;
    int redAud = 3;

    private boolean pathStarted = false;

    @Override
    public void init() {
        telemetry.addLine("Press X for blue team or B for red team.");
        follower = Constants.create(hardwareMap);
        telemetry.update();
        //drivetrain = new Drivetrain(hardwareMap);
        path1 = new EzPath1();
        intake = new Intake(hardwareMap);
        transfer = new Transfer(hardwareMap);
        shooter = new Shooter(hardwareMap);
        turret = new Turret(hardwareMap);
        follower.setPose(PoseFactory.degrees().of(8.1707, 73.4189, 90));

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
    public void start() {
        // Replace getPath() with whatever Path or PathChain field/method EzPath1 uses
        follower.follow(path1.path1());
        pathStarted = true;
    }

    @Override
    public void loop() {
        if (pathStarted) {
            follower.update();
        }

        telemetry.addData("Mode", follower.mode());
        telemetry.addData("Busy", follower.isBusy());
        telemetry.addData("Pose", follower.pose());
        telemetry.update();
    }

    @Override
    public void stop() {
        //OpModeStorage.autonomousEndPose = follower.pose();
    }
}

package org.firstinspires.ftc.teamcode.kicking;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp
public class MainTeleOp extends OpMode {

    Follower follower;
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
        intake = new Intake(hardwareMap);
        transfer = new Transfer(hardwareMap);
        shooter = new Shooter(hardwareMap);
        turret = new Turret(hardwareMap);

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
    public void start() {
        drivetrain.applyAutoEndPose();
    }

    @Override
    public void loop() {
        drivetrain.manualDrive(gamepad1);
        intake.intake(gamepad1);
        transfer.manualTransfer(gamepad1);
        shooter.manualFlywheel(gamepad1);
        shooter.manualHood(gamepad1);
        turret.turretAutoAim(follower, telemetry);
        transfer.updateTelemetry(telemetry);
        turret.updateTelemetry(follower, telemetry);
        drivetrain.updateTelemetry(telemetry);
        shooter.updateTelemetry(telemetry);
        telemetry.update();
    }
}
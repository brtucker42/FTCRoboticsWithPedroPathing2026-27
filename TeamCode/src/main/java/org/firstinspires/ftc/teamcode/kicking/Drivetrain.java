package org.firstinspires.ftc.teamcode.kicking;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

// This class is basic bot centric drivetrain code using odometry. It does not keep pose from
// auto (that'll be added later), instead it just starts 24 inches up and right on the field,
// initial heading set to 0 (facing right).

public class Drivetrain {

    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose startPose = poseFactory.of(60, 12, 0);

    public Drivetrain(Follower theFollower) {
        follower = theFollower;
        follower.setPose(startPose);
    }

    public void manualDrive(Gamepad gamepad1) {
        follower.manual(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x * 0.5
        );

        follower.update();
    }

    public void applyAutoEndPose(){
        if (OpModeStorage.autonomousEndPose != null) {
            follower.setPose(OpModeStorage.autonomousEndPose);
        }
        follower.update();
    }

    public void updateTelemetry(Telemetry telemetry) {
        Pose robotPose = follower.pose(); // returns a Pose object

        telemetry.addData("Robot X", robotPose.x());
        telemetry.addData("Robot Y", robotPose.y());
        telemetry.addData("Robot Heading", Math.toDegrees(robotPose.heading()));
    }
}
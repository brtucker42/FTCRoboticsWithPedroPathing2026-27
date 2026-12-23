package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("frontLeftMotor");
        c.frontRightName.set("frontRightMotor");
        c.backLeftName.set("backLeftMotor");
        c.backRightName.set("backRightMotor");
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backRightDirection.set(DcMotorSimple.Direction.REVERSE);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        // c.xPodOffset.set(-5.57845408522238); // Auto-generated
        // c.yPodOffset.set(-0.1199110380307896); // Auto-generated
        c.xPodOffset.set(-4.914558290496586);
        c.yPodOffset.set(-0.6860168336883306);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.40132875522007666);
                Controller secondaryTranslationalForward = Controller.proportional(0.14828025135197762);
                Controller primaryTranslationalLateral = Controller.proportional(0.9864557337878445);
                Controller secondaryTranslationalLateral = Controller.proportional(0.3644690350519487);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.012660382232770028));
                c.brake.set(Controller.proportionalFeedforward(0.010761324897854524));

                c.headingFeedback.set(Controller.proportional(8.441614762347779));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.04477128331911637, 0.009855653047273379));

                c.linearBrakeCoefficients.set(Matrix.diag(0.10059022213717957, 0.08200403835099082));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0016440096848309783, 0.0014807772986475105));

                c.maxAchievableForwardVelocity.set(80.45245475638579);
                c.maxAchievableStrafeVelocity.set(61.11181261022057);
                c.naturalForwardDeceleration.set(35.38310876493725);
                c.naturalStrafeDeceleration.set(76.86264786013764);
            }
    );

    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}
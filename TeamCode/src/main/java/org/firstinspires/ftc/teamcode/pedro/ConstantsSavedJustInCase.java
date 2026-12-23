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

public class ConstantsSavedJustInCase { // These constants are from the bot before we added a bunch of stuff to it.
                                        // (Possibly prior to adding a shooter even?) Saved just in case we need them!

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
        c.xPodOffset.set(-4.914558290496586);
        c.yPodOffset.set(-0.6860168336883306);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.27197458871326546);
                Controller secondaryTranslationalForward = Controller.proportional(0.10048734323469749);
                Controller primaryTranslationalLateral = Controller.proportional(0.38155465639150926);
                Controller secondaryTranslationalLateral = Controller.proportional(0.14097425020847384);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.010071049213234757));
                c.brake.set(Controller.proportionalFeedforward(0.008560391831249544));

                c.headingFeedback.set(Controller.proportional(5.051720634180746));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.053482277827984384, 0.007553517354798133));

                c.linearBrakeCoefficients.set(Matrix.diag(0.08652566480361155, 0.11495978430175409));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0013834596451181664, 7.333304031842873E-4));

                c.maxAchievableForwardVelocity.set(90.0474295828683);
                c.maxAchievableStrafeVelocity.set(75.33925321652403);
                c.naturalForwardDeceleration.set(40.13184281421247);
                c.naturalStrafeDeceleration.set(62.02048411713746);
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
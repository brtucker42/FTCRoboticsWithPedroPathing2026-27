package org.firstinspires.ftc.teamcode.kicking;

import static java.lang.Math.atan;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Turret {

    Camera camera;
    DcMotorEx turretMotor;
    double ticksPerRev = 3.468;

    // 99 = teeth in big gear. 22 = teeth in little gear.
    double conversionFactor = (99.0/22.0)/ticksPerRev;

    public double motorPosition = 0;

    // p = 17.5, i = 0, d = 16, f = 0
    double p = 7.5;
    double i = 0;
    double d = 13;
    double f = 0;

    double turretVelocity = 1000;
    double centerAngle = 0;

    int turretTolerance = 1;

    public double turretPosition = 0.0;

    private static final double turretIncrement = 30.0;

    //Working on getting turret to work well without using run to position. PIDF values might need to be tuned but check them out rn to see if theyre ok
    public Turret (HardwareMap hardwareMap) {
        turretMotor = hardwareMap.get(DcMotorEx.class,"turretMotor");
        turretMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        turretMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        // Use in the future
        turretMotor.setVelocityPIDFCoefficients(p,i,d,f);
        //turretMotor.setVelocity(1, AngleUnit.DEGREES);
        turretMotor.setTargetPositionTolerance(turretTolerance);
        turretMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        //turretMotor.setTargetPosition(0);
        //turretMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        //turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        //turretMotor.setPower(0.5);

        camera = new Camera(hardwareMap);

    }

    public void moveToPosition(double position_deg) {
        turretPosition = position_deg;
        if (turretPosition > 360) {
            turretPosition = turretPosition % 360;
        }
        if (turretPosition < 0) {
            turretPosition += 360;
        }
        motorPosition = turretPosition * conversionFactor;
        turretMotor.setTargetPosition((int) (motorPosition));
        turretMotor.setVelocity(turretVelocity);


    }

    public void moveRelative(double relative_deg) {
        turretPosition -= relative_deg;
        if (turretPosition > 360) {
            turretPosition = turretPosition % 360;
        }
        if (turretPosition < 0) {
            turretPosition += 360;
        }
        motorPosition = turretPosition * conversionFactor;
        turretMotor.setTargetPosition((int) (motorPosition));
        turretMotor.setVelocity(turretVelocity);

    }


    // Shouldn't the if not camera.seeBarcode and if amera .seeBarcode be swapped?
    public void turretAutoAim(Follower follower, Telemetry telemetry) {
        if (!camera.seeBarcode()) {
            double robotX = follower.pose().x();
            double robotY = follower.pose().y();
            double robotHeading = Math.toDegrees(follower.pose().heading());

            double rad = Math.atan2(robotY, robotX);
            double deg = Math.toDegrees(rad);
            if (deg < 0) {
                deg += 360;
            }

            moveToPosition((((deg + 180) % 360) - robotHeading));

            telemetry.addLine("Camera: I SEE THE APRILTAG! :D");
        } else {
            moveRelative(camera.getXOffset());
            telemetry.addLine("Camera: I DON'T SEE THE APRILTAG! :(");
        }
    }

    public void updateTelemetry(Follower follower, Telemetry telemetry) {
        double deg = Math.toDegrees(Math.atan2(follower.pose().y(), follower.pose().x()));

        telemetry.addData("Angle determined from field x,y pos", deg);
        telemetry.addData("Current turret position (angle)", turretPosition);
        telemetry.addData("Turret target position from odometry (angle)", (((deg + 180) % 360) - Math.toDegrees(follower.pose().heading())));
        telemetry.addData("Turret Target Position from camera", (turretPosition + camera.getXOffset()));

        camera.updateTelemetry(telemetry);
    }
}
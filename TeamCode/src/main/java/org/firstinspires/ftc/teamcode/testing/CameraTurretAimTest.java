package org.firstinspires.ftc.teamcode.testing;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

@TeleOp
public class CameraTurretAimTest extends OpMode {

    private Limelight3A limelight;

    DcMotorEx turretMotor;
    double ticksPerRev = 3.468;

    // 99 = teeth in big gear. 22 = teeth in little gear.
    double conversionFactor = (99.0/22.0)/ticksPerRev;

    public double motorPosition = 0;

    double p = 11;
    double i = 1;
    double d = 0.015;
    double f = 5;

    int turretTolerance = 5;

    public double turretPosition = 0.0;

    public void init() {
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        limelight.pipelineSwitch(0);
        limelight.start();


        turretMotor = hardwareMap.get(DcMotorEx.class,"turretMotor");
        turretMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        turretMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        // Use in the future
        turretMotor.setVelocityPIDFCoefficients(p,i,d,f);
        //turretMotor.setVelocity(1, AngleUnit.DEGREES);
        turretMotor.setTargetPositionTolerance(turretTolerance);
        turretMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        turretMotor.setTargetPosition(0);
        turretMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        turretMotor.setPower(0.5);
    }

    public void loop() {
        moveRelative(getXOffset());
        updateTelemetry(telemetry);
        telemetry.update();
    }


    public double getXOffset() {
        LLResult result = limelight.getLatestResult();
        double Tx = 0.0;
        if (result != null) {
            if (result.isValid()) {
                Pose3D botpose = result.getBotpose();
                Tx = result.getTx();
            }
        }
        return Tx;
    }

    public void setTarget(int target) {
        limelight.pipelineSwitch(target);
    }

    public void updateTelemetry(Telemetry telemetry) {
        telemetry.addData("Camera X Offset", getXOffset());
        telemetry.addData("Turret Position", turretPosition);
        telemetry.addData("Turret Target", (turretPosition + getXOffset()));
    }

    public void moveToPosition(double position_deg) {
        if (!turretMotor.isBusy()) {
            turretPosition = position_deg;
            if (turretPosition > 360) {
                turretPosition = turretPosition % 360;
            }
            if (turretPosition < 0) {
                turretPosition += 360;
            }
            motorPosition = turretPosition * conversionFactor;
            turretMotor.setTargetPosition((int) (motorPosition));
        }

    }

    public void moveRelative(double turretIncrement) {
        turretPosition += turretIncrement;
        moveToPosition(turretPosition);
    }
}

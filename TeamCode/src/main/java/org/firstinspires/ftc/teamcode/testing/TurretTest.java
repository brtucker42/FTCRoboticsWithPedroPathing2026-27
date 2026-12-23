package org.firstinspires.ftc.teamcode.testing;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;


public class TurretTest {
    DcMotorEx turretMotor;

    boolean leftPressed = false;
    boolean rightPressed = false;
    boolean upPressed = false;
    boolean downPressed = false;
    boolean leftBumperPressed = false;
    boolean rightBumperPressed = false;
    double ticksPerRev = 3.468;
    double turretVelocity = 1000;

    // 99 = teeth in big gear. 22 = teeth in little gear.
    double conversionFactor = (99.0/22.0)/ticksPerRev;

    public double motorPosition = 0;


    double letter = 0;
    double p = 7.5;
    double i = 0;
    // p = 11, i = 1, d = 0.015, f = 5
    double d = 13;
    double f = 0;


    public double turretPosition = 0.0;

    private static final double turretIncrement = 30.0;

    public TurretTest(HardwareMap hardwareMap) {
        turretMotor = hardwareMap.get(DcMotorEx.class,"turretMotor");
        turretMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        turretMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        turretMotor.setVelocityPIDFCoefficients(p,i,d,f);
        //turretMotor.setVelocity(1, AngleUnit.DEGREES);
        turretMotor.setTargetPositionTolerance(1);
        turretMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        //turretMotor.setTargetPosition(0);
        //turretMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        //turretMotor.setPower(0);
    }

    public void updateTelemetry(Telemetry telemetry) {
        int convertedMotor = turretMotor.getCurrentPosition();
        convertedMotor = (int) (convertedMotor/conversionFactor);

        telemetry.addData("Turret Position", convertedMotor);

        telemetry.addData("Turret Target", turretPosition);

        telemetry.addData("Is Busy? ", turretMotor.isBusy());

        telemetry.addData("Current P ", p);
        telemetry.addData("Current I ", i);
        telemetry.addData("Current D ", d);
        telemetry.addData("Current F ", f);
    }

    /*public void turretManualControl(Gamepad gamepad1) {
        if (gamepad1.dpad_left) {
            if (!leftPressed) {
                turretPosition -= turretIncrement;
                if (turretPosition < 0) {
                    turretPosition += 360;
                }

            }
            leftPressed = true;

        } else {
            leftPressed = false;
        }

        if (gamepad1.dpad_right) {
            if (!rightPressed) {
                turretPosition += turretIncrement;
                turretPosition = turretPosition % 360;
            }
            rightPressed = true;
        } else {
            rightPressed = false;
        }
        motorPosition = turretPosition * conversionFactor;
        turretMotor.setTargetPosition((int) (motorPosition));
    } */

    public void turretManualSetPose (Gamepad gamepad1) {
        if (gamepad1.triangleWasPressed()) {
            moveToPosition(0);
        }
        if (gamepad1.squareWasPressed()) {
            moveToPosition(90);
        }
        if (gamepad1.crossWasPressed()) {
            moveToPosition(180);
        }
        if (gamepad1.circleWasPressed()) {
            moveToPosition(270);
        }
    }


    public void moveToPosition(int position_deg) {
        turretPosition = position_deg;
        motorPosition = position_deg * conversionFactor;
        turretMotor.setTargetPosition((int) (motorPosition));
        turretMotor.setVelocity(turretVelocity);

    }

    public void tuneP(Gamepad gamepad1) {
        if (gamepad1.dpad_up) {
            if (!upPressed) {
                d += 0.1;
                turretMotor.setVelocityPIDFCoefficients(p,i,d, f);
            }
            upPressed = true;

        }
        else {
            upPressed = false;
        }
        if (gamepad1.dpad_down) {
            if (!downPressed) {
                d -= 0.1;
                turretMotor.setVelocityPIDFCoefficients(p,i,d, f);
            }
            downPressed = true;

        }
        else {
            downPressed = false;
        }
        if (gamepad1.dpad_left) {
            if (!leftPressed) {
                p -= 0.1;
                turretMotor.setVelocityPIDFCoefficients(p,i,d, f);
            }
            leftPressed = true;

        }
        else {
            leftPressed = false;
        }
        if (gamepad1.dpad_right) {
            if (!rightPressed) {
                p += 0.1;
                turretMotor.setVelocityPIDFCoefficients(p,i,d, f);
            }
            rightPressed = true;

        }
        else {
            rightPressed = false;
        }


    }




}

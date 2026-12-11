package org.firstinspires.ftc.teamcode.kicking;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import com.qualcomm.robotcore.util.Range;

public class Shooter {
    DcMotorEx flywheelMotor;
    //Servo hoodServo;
    double hoodPosition;
    double hoodTargetPosition;

    private boolean dpadUpWasPressed = false;
    private boolean dpadDownWasPressed = false;


    boolean flywheelOn = false;
    public double TargetVelocity = 1400;

    public double range = 25;
    public double flywheelVelocity;

    public Shooter(HardwareMap hardwareMap) {
        flywheelMotor = hardwareMap.get(DcMotorEx.class,"flywheelMotor");
        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheelMotor.setVelocityPIDFCoefficients(10,0,0,12);
        flywheelMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        flywheelMotor.setPower(0);

        //hoodServo = hardwareMap.get(Servo.class, "hoodServo");
        //hoodServo.setPosition(0);
        hoodTargetPosition = 0;
    }

    public void manualFlywheel(Gamepad gamepad1) {

        if (gamepad1.aWasPressed()) {
            if (!flywheelMotor.isBusy()) {
                flywheelOn = true;
            } else if (flywheelMotor.isBusy()) {
                flywheelOn = false;
            }
        }

        if (gamepad1.bWasPressed()) {
            TargetVelocity += 100;
        }

        if (gamepad1.xWasPressed()) {
            TargetVelocity = Math.max(0, TargetVelocity -100);
        }


        // Set motor
        if (flywheelOn){
            flywheelMotor.setVelocity(TargetVelocity);
        }
        else {
            flywheelMotor.setVelocity(0);
        }

        flywheelVelocity = flywheelMotor.getVelocity();

    }

    public void autoFlywheel() {

    }

    public void manualHood(Gamepad gamepad1) {
        boolean dpadUpPressed = gamepad1.dpad_up;
        boolean dpadDownPressed = gamepad1.dpad_down;

        if (dpadUpPressed && !dpadUpWasPressed) {
            hoodTargetPosition += 0.1;
        } else if (dpadDownPressed && !dpadDownWasPressed) {
            hoodTargetPosition -= 0.1;
        }

        hoodTargetPosition = Range.clip(hoodTargetPosition, 0.0, 1.0);
        // hoodServo.setPosition(hoodTargetPosition);

        dpadUpWasPressed = dpadUpPressed;
        dpadDownWasPressed = dpadDownPressed;
    }


    public void autoHood() {

    }

    public void updateTelemetry(Telemetry telemetry) {
        telemetry.addData("Flywheel velocity: ", flywheelVelocity);
        telemetry.addData("Flywheel target velocity: ", TargetVelocity);
        telemetry.addData("Range: ", range);
    }
}

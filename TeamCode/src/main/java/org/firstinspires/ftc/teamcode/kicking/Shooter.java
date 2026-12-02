package org.firstinspires.ftc.teamcode.kicking;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Shooter {
    DcMotorEx flywheelMotor;
    // Servo hoodServo;
    double hoodPosition;
    double hoodTargetPosition;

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

//        hoodServo = hardwareMap.get(Servo.class, "hoodServo");
//        hoodServo.setPosition(0);
        hoodTargetPosition = 0;
    }

    public void manualFlywheel(Gamepad gamepad1) {

        // Set variables
        if (gamepad1.aWasPressed()) {
            flywheelOn = true;
        }


        if (gamepad1.bWasPressed()) {
            TargetVelocity += 100;
        }

        if (gamepad1.x) {
            TargetVelocity = Math.max(0, TargetVelocity -100);
        }


        // Set motor
        if (flywheelOn){
            flywheelMotor.setVelocity(TargetVelocity);
            // flywheelMotor.setPower(0.5);
        }
        else {
            flywheelMotor.setPower(0);
        }

        flywheelVelocity = flywheelMotor.getVelocity();

    }

    public void autoFlywheel() {

    }

    public void manualHood(Gamepad gamepad1) {
        // hoodPosition = hoodServo.getPosition();

        if (gamepad1.dpad_down) {                       // TBD: Fix so it works as dpad up/down was pressed, not constant
            hoodTargetPosition -= 0.1;
        } else if (gamepad1.dpad_up) {
            hoodTargetPosition += 0.1;
        }
        // hoodServo.setPosition(hoodTargetPosition);
    }

    public void autoHood() {

    }

    public void updateTelemetry(Telemetry telemetry) {
        telemetry.addData("Flywheel velocity: ", flywheelVelocity);
        telemetry.addData("Flywheel target velocity: ", TargetVelocity);
        telemetry.addData("Range: ", range);
    }
}

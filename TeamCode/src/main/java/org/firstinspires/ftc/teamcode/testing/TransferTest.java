package org.firstinspires.ftc.teamcode.testing;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

public class TransferTest {

    DcMotor transferMotor;
    Servo transferServo;
    boolean rightBumperPressed = false;
    boolean leftBumperPressed = false;
    boolean trianglePressed = false;
    boolean motorRunning = false;
    boolean servoUp = false;
    ElapsedTime transferTimer = new ElapsedTime();



    public TransferTest(HardwareMap hardwareMap) {
        transferMotor = hardwareMap.get(DcMotor.class,"transferMotor");
        transferServo = hardwareMap.get(Servo.class, "transferServo");
        transferMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        transferMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        transferMotor.setPower(0);
        transferServo.setDirection(Servo.Direction.FORWARD);
        transferServo.setPosition(45);

    }


    public void transferManualControl(Gamepad gamepad1) {
        if (gamepad1.right_bumper) {
            if (!rightBumperPressed) {
                transferTimer.reset();
                transferServo.setPosition(0);
                motorRunning = true;


            }
            rightBumperPressed = true;
        }
        else {
            rightBumperPressed = false;
        }

        if (gamepad1.left_bumper) {
            if (!leftBumperPressed) {
                transferTimer.reset();
                transferServo.setPosition(45);
                motorRunning = false;


            }
            leftBumperPressed = true;
        }
        else {
            leftBumperPressed = false;
        }

        if (gamepad1.triangleWasPressed()) {
            if (!trianglePressed) {
                if (!servoUp) {
                    transferServo.setPosition(90);
                    servoUp = true;
                } else {
                    transferServo.setPosition(0);
                    servoUp = false;
                }
                trianglePressed = true;
            } else {
                trianglePressed = false;
            }
        }
        runTransferMotor();
    }


    public void runTransferMotor() {
        if (motorRunning && transferTimer.milliseconds() > 499) {
            transferMotor.setPower(0.3);
        }
        if (!motorRunning && transferTimer.milliseconds() > 499) {
            transferMotor.setPower(0.3);
        }
    }



}

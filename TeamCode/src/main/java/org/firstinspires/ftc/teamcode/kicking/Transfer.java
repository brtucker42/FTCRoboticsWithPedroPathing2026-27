package org.firstinspires.ftc.teamcode.kicking;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PwmControl;
import com.qualcomm.robotcore.hardware.ServoImplEx;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;


// This class still needs to be developed once we have the hardware ready.

public class Transfer {

    DcMotor transferMotor;
    ServoImplEx gateServo;
    public double gateposition = 0;

    boolean yPressed  = false;

    //boolean transferForward = false;
    //boolean transferOff = true;
    double power = 1;
    //ElapsedTime transferTimer = new ElapsedTime();
    
    public Transfer(HardwareMap hardwareMap){
        transferMotor = hardwareMap.dcMotor.get("transferMotor");
        transferMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        transferMotor.setPower(0);
        gateServo = hardwareMap.get(ServoImplEx.class, "gateServo");
        gateServo.setDirection(ServoImplEx.Direction.FORWARD);
        gateServo.setPwmRange(new PwmControl.PwmRange(500,2500));
        gateServo.setPosition(0.45);//change this based on what actually works  (54/300) = 0.18

    }

    public void manualTransfer(Gamepad gamepad1) {
        if (gamepad1.right_bumper) {
            /*transferTimer.reset();
            gateServo.setPosition(0);
            transferForward = true;
            transferOff = false;*/
            transferMotor.setDirection (DcMotorSimple.Direction.FORWARD);
            transferMotor.setPower(power);
        }
        else if (gamepad1.left_bumper) {
            //transferForward = false;
            //transferOff = false;
            transferMotor.setDirection (DcMotorSimple.Direction.REVERSE);
            transferMotor.setPower(power);
        }
        else {
            /*transferOff = true;
            transferForward = false;
            gateServo.setPosition(45);
            transferTimer.reset(); */
            transferMotor.setPower(0);
        }

        if (gamepad1.yWasPressed()) {
            if (!yPressed) {
                if (gateServo.getPosition() < 0.1) {
                    gateServo.setPosition(.45);

                } else if (gateServo.getPosition() > 0.1) {
                    gateServo.setPosition(0);
                }

            }
            yPressed = true;

        } else {
            yPressed = false;
        }
        /*if (gamepad1.yWasPressed()) {
            if (gateServo.getPosition() < 0.1) {
                gateServo.setPosition(0);
            } else if (gateServo.getPosition() > 0.1) {
                gateServo.setPosition(45);
            }
        }*/
    }

    /*public  void runTransfer() {

        if (transferTimer.milliseconds() > 499 && transferForward) {
            transferMotor.setDirection (DcMotorSimple.Direction.FORWARD);
            transferMotor.setPower(power);
        }
        if (transferTimer.milliseconds() > 499 && transferOff) {
            transferMotor.setPower(0);
        }

    } */


    //public void updateTelemetry(Telemetry telemetry) {
        //double deg = Math.toDegrees(Math.atan2(follower.pose().y(), follower.pose().x()));
        //gateposition = gateServo.getPosition();
        //telemetry.addData("Angle determined from field x,y pos", deg);
        //telemetry.addData("Current turret position (angle)", turretPosition);
        //telemetry.addData("Turret target position from odometry (angle)", (((deg + 180) % 360) - Math.toDegrees(follower.pose().heading())));
       // telemetry.addData("Gate Position is:", gateposition));

        //telemetry.updateTelemetry(telemetry);
  //  }

    public void updateTelemetry(Telemetry telemetry) {
        gateposition = gateServo.getPosition();
        telemetry.addData("Gate Position is: ",gateposition);
    }
}
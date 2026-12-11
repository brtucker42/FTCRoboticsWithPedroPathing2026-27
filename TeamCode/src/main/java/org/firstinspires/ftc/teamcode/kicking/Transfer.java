package org.firstinspires.ftc.teamcode.kicking;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

// This class still needs to be developed once we have the hardware ready.

public class Transfer {

    DcMotor transferMotor;
    
    double power = 1;
    
    public Transfer(HardwareMap hardwareMap){
        transferMotor = hardwareMap.dcMotor.get ("transferMotor");
        transferMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        transferMotor.setPower(0);
    }

    public void manualTransfer(Gamepad gamepad1) {
        if (gamepad1.right_bumper) {
            transferMotor.setDirection (DcMotorSimple.Direction.FORWARD);
            transferMotor.setPower(power);
        }
        else if (gamepad1.left_trigger_pressed) {
            transferMotor.setDirection (DcMotorSimple.Direction.REVERSE);
            transferMotor.setPower(power);
        }
        else {
            transferMotor.setPower(0);
        }
    }
}

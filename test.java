package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.robot.Robot;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.robot.RobotState;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.util.Range;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.RunCommand;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.arcrobotics.ftclib.drivebase.HDrive;


@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name="test", group="TeleOp")
public class test extends LinearOpMode {

    private DcMotor frontDrive;

    @Override
    public void runOpMode() {
        frontDrive = hardwareMap.get(DcMotor.class, "frontDrive");

        waitForStart();

//        // Run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            frontDrive.setPower(-1.0);

        }
    }
}
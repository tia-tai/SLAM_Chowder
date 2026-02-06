package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name="AutomTest", group="Autom")
public class AutomTest extends LinearOpMode {
    private DcMotorEx linearSlide;
    private DcMotorEx lift;

    @Override
    public void runOpMode() {
        linearSlide = hardwareMap.get(DcMotorEx.class, "extensionSlide");

        lift = hardwareMap.get(DcMotorEx.class, "anglerSlide");

        lift.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        linearSlide.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        waitForStart();

        while (opModeIsActive()) {
            lift.setTargetPosition(-1000);
            lift.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            lift.setVelocity(2000);
        }
    }

}
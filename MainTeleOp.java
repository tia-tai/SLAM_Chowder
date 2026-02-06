package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.CRServo;

// https://youtu.be/n6TWzzj74gk

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name="MainTeleOp", group="TeleOp")
public class MainTeleOp extends LinearOpMode {

    private DcMotor frontDrive;
    private DcMotor backRightDrive;
    private DcMotor backLeftDrive;

    private DcMotor linearSlide;
    private DcMotor lift;

    private CRServo leftWheel;
    private CRServo rightWheel;
    private double sp_multiplier = 1.0;

    @Override
    public void runOpMode() {

        frontDrive = hardwareMap.get(DcMotor.class, "back");
        backRightDrive = hardwareMap.get( DcMotor.class, "right");
        backLeftDrive = hardwareMap.get(DcMotor.class, "left");

        linearSlide = hardwareMap.get(DcMotor.class, "extensionSlide");
        linearSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        lift = hardwareMap.get(DcMotor.class, "anglerSlide");

        frontDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backRightDrive.setDirection(DcMotor.Direction.FORWARD);

        leftWheel = hardwareMap.get(CRServo.class, "leftWheel");
        rightWheel = hardwareMap.get(CRServo.class, "rightWheel");

        waitForStart();

//        // Run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            if (gamepad1.left_bumper) {
                sp_multiplier = 0.25;
            }
            else {
                sp_multiplier = 1.0;
            }

            double leftStickXValue = (-gamepad1.right_trigger + gamepad1.left_trigger)*sp_multiplier;
            double leftStickYValue = -gamepad1.left_stick_y*sp_multiplier;
            double rightStickXValue = -gamepad1.right_stick_x*sp_multiplier;

            drive(leftStickXValue, leftStickYValue, rightStickXValue);

            if (gamepad2.left_stick_y != 0) {
                linearSlide.setPower(-gamepad2.left_stick_y * 0.5);
            }
            else {
                linearSlide.setPower(0);
            }

            if(gamepad2.right_trigger == 1.0) {
                leftWheel.setPower(1.0);
                rightWheel.setPower(-1.0);
            }
            else if (gamepad2.left_trigger == 1.0) {
                leftWheel.setPower(-1.0);
                rightWheel.setPower(1.0);
            }
            else {
                leftWheel.setPower(0);
                rightWheel.setPower(0);
            }

            if (gamepad2.right_stick_y != 0) {
                lift.setPower(-gamepad2.right_stick_y / 0.5);
            }
            else {
                lift.setPower(0);
            }
        }
    }     //balls

    public void drive(double leftStickXValue, double leftStickYValue, double rightStickXValue) {
        double motorOnePower = -leftStickXValue;
        double motorTwoPower = leftStickXValue / 2;
        double motorThreePower = leftStickXValue / 2;

        leftStickYValue = -leftStickYValue * (Math.sqrt(3) / 2);
        motorTwoPower += -leftStickYValue;
        motorThreePower += leftStickYValue;

        motorOnePower += rightStickXValue;
        motorTwoPower += rightStickXValue;
        motorThreePower += rightStickXValue;

        if (Math.abs(motorOnePower) > 1 || Math.abs(motorTwoPower) > 1 || Math.abs(motorThreePower) > 1) {
            double maxPower = findAbsoluteMax(motorOnePower, motorTwoPower, motorTwoPower);
            motorOnePower /= maxPower;
            motorTwoPower /= maxPower;
            motorThreePower /= maxPower;
        }

        frontDrive.setPower(-motorOnePower);
        backRightDrive.setPower(motorTwoPower);
        backLeftDrive.setPower(-motorThreePower);
    }

    double findAbsoluteMax(double p1, double p2, double p3) {
        double max;
        max = Math.max(Math.abs(p1), Math.abs(p2));
        max = Math.max(max, Math.abs(p3));
        return max;
    }
}

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

@com.qualcomm.robotcore.eventloop.opmode.Autonomous(name="MainAutom", group="Autom")
public class MainAutom extends LinearOpMode {

    private DcMotor backDrive;
    private DcMotor rightDrive;
    private DcMotor leftDrive;
    private DcMotorEx linearSlide;
    private DcMotorEx lift;
    private CRServo leftWheel;
    private CRServo rightWheel;
    int position;
    int positionX;
    int cpi = 1045;
    int positionSlide;
    int positionLift;
    ElapsedTime timer;

    @Override
    public void runOpMode() {

        backDrive = hardwareMap.get(DcMotor.class, "back");
        rightDrive = hardwareMap.get(DcMotor.class, "right");
        leftDrive = hardwareMap.get(DcMotor.class, "left");

        backDrive.setDirection(DcMotor.Direction.REVERSE);
        leftDrive.setDirection(DcMotor.Direction.REVERSE);
        rightDrive.setDirection(DcMotor.Direction.FORWARD);

        linearSlide = hardwareMap.get(DcMotorEx.class, "extensionSlide");

        leftWheel = hardwareMap.get(CRServo.class, "leftWheel");
        rightWheel = hardwareMap.get(CRServo.class, "rightWheel");

        lift = hardwareMap.get(DcMotorEx.class, "anglerSlide");
        lift.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        linearSlide.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        backDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        backDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        rightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        rightDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        waitForStart();

        while (opModeIsActive()) {
            position = backDrive.getCurrentPosition();
            positionX = rightDrive.getCurrentPosition();
            positionSlide = linearSlide.getCurrentPosition();
            positionLift = lift.getCurrentPosition();
            telemetry.addData("Bot PositionY", position);
            telemetry.addData("Bot PositionX", positionX);
            telemetry.addData("Slide Position", positionSlide);
            telemetry.addData("Arm Position", positionLift);

            telemetry.update();

            timer = new ElapsedTime();

            while (timer.seconds() < 4) {
                if(backDrive.getCurrentPosition() >= cpi*8.2) {
                    drive(0,0,0);
                } else {
                    drive(0, 0.6, 0);
                }
            }

            while (timer.seconds() < 9 && timer.seconds() > 4) {
                lift.setTargetPosition(3300);
                lift.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                lift.setVelocity(2000);
            }
            while (timer.seconds() < 12 && timer.seconds() > 9) {
                linearSlide.setTargetPosition(2000);
                linearSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                linearSlide.setVelocity(2000);
            }

            while (timer.seconds() < 12.3 && timer.seconds() > 12) {
                leftWheel.setPower(1.0);
                rightWheel.setPower(-1.0);
            }

            leftWheel.setPower(0.0);
            rightWheel.setPower(0.0);

            while (timer.seconds() < 16 && timer.seconds() > 12.1) {
                if(backDrive.getCurrentPosition() <= 0) {
                    drive(0,0,0);
                } else {
                    drive(0, -0.5, 0);
                }
            }

            while (timer.seconds() < 20 && timer.seconds() > 16) {
                if(rightDrive.getCurrentPosition() >= -cpi*14) {
                    drive(-0.6,0,0);
                } else {
                    drive(0, 0, 0);
                }
            }

            while (timer.seconds() < 30 && timer.seconds() > 20) {
                drive(0, 0, 0);
            }

            telemetry.update();
        }
    }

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

        backDrive.setPower(-motorOnePower);
        rightDrive.setPower(motorTwoPower);
        leftDrive.setPower(-motorThreePower);
    }

    double findAbsoluteMax(double p1, double p2, double p3) {
        double max;
        max = Math.max(Math.abs(p1), Math.abs(p2));
        max = Math.max(max, Math.abs(p3));
        return max;
    }
}
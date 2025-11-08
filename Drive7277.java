package org.firstinspires.ftc.teamcode.Teleop;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.List;


@TeleOp(name = "7277")
public class Drive7277 extends LinearOpMode {
    private AprilTagProcessor aprilTagProcessor;
    private VisionPortal visionPortaler;



    private final ElapsedTime runtime = new ElapsedTime();
    private DcMotor FL = null;
    private DcMotor BL = null;
    private DcMotor FR = null;
    private DcMotor BR = null;
    private CRServo Right = null;
    private CRServo Left = null;
    private DcMotor Launcher = null;
    boolean check;
    double speedLimiter = 1.65;
    double limit = 1.65;
    public Boolean movement;
    public float distanceAway = 50;


    private static final int targetID = -1; //for now -1 make sure to change later
    private AprilTagDetection targetTag = null;
    private boolean targetSpotted = false;



// Create a new AprilTagLibrary.Builder object and assigns it to a variable.







    private void initAprilTag() {

        // Create the AprilTag processor.



        aprilTagProcessor = new AprilTagProcessor.Builder()

                // The following default settings are available to un-comment and edit as needed.
                .setDrawAxes(true)
                .setDrawCubeProjection(true)
                .setDrawTagOutline(true)
                .build();




        visionPortaler = new VisionPortal.Builder()
                .setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"))
                .addProcessor(aprilTagProcessor)
                .build();
    }


    @Override
    public void runOpMode() {
        initAprilTag();
        // Create a new AprilTagLibrary.Builder object and assigns it to a variable.


// Create a new AprilTagProcessor.Builder object and assign it to a variable.







        double axial = 0;
        double lateral = 0;
        double yaw = 0;

        // Initialize the hardware variables. Note that the strings used here must correspond
        // to the names assigned during the robot configuration step on the DS or RC devices.
        FL = hardwareMap.get(DcMotor.class, "FL");
        BL = hardwareMap.get(DcMotor.class, "BL");
        FR = hardwareMap.get(DcMotor.class, "FR");
        BR = hardwareMap.get(DcMotor.class, "BR");
        Left = hardwareMap.get(CRServo.class, "Left");
        Right = hardwareMap.get(CRServo.class, "Right");
        Launcher = hardwareMap.get(DcMotor.class, "Launcher");





        // For basic bot
//        FL.setDirection(DcMotor.Direction.FORWARD);
//        BL.setDirection(DcMotor.Direction.FORWARD);
//        FR.setDirection(DcMotor.Direction.FORWARD);
//        BR.setDirection(DcMotor.Direction.FORWARD);

        FL.setDirection(DcMotor.Direction.FORWARD);
        BL.setDirection(DcMotor.Direction.FORWARD);
        FR.setDirection(DcMotor.Direction.REVERSE);
        BR.setDirection(DcMotor.Direction.REVERSE);

        FL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        FR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        BL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        BR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        FL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        FR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        BL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        BR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);




        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());



        // Wait for the game to start (driver presses PLAY)
        telemetry.addData("Status", "Initialized");
        telemetry.update();



        waitForStart();
        runtime.reset();

        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {


            targetTag = null;
            targetSpotted = false;

            List<AprilTagDetection> detected = aprilTagProcessor.getDetections();
            telemetry.addData("# AprilTags Detected", detected.size());
            for(AprilTagDetection aprilTagDetection : detected)
            {
                    telemetry.addData("not", "work", aprilTagDetection.id);

                    if ( ( aprilTagDetection.id == targetID) || (aprilTagDetection.id > 0))
                    {

                        targetSpotted = true;





                        targetTag = aprilTagDetection;
                        break;

                    }

                }
            }



//            if (targetSpotted)
//            {
//                gamepad1.rumble(200);
//
//
//            }
//            if (targetSpotted & gamepad2.a)
//            {
//                //double axialdiff = (targetTag.ftcPose.range - distanceAway);
//                //double lateraldiff = targetTag.ftcPose.bearing;
//                // double yawdiff =  targetTag.ftcPose.yaw;
//                telemetry.addData("it should work mwbe", axial);
//                axial = (targetTag.ftcPose.range - distanceAway);
//                lateral = -targetTag.ftcPose.bearing;
//                yaw=  - targetTag.ftcPose.yaw;
//            }
//            else
//            {
//                axial = -gamepad1.left_stick_y;  // Note: pushing stick forward gives negative value
//                lateral = gamepad1.left_stick_x * 1.1;
//                yaw = gamepad1.right_stick_x;
//            }
        axial = -gamepad1.left_stick_y;  // Note: pushing stick forward gives negative value
        lateral = gamepad1.left_stick_x * 1.1;
        yaw = gamepad1.right_stick_x;

            if (gamepad1.dpad_down) {
                speedLimiter = 2;
            } else if (gamepad1.dpad_up) {
                speedLimiter = 1;
            } else if (gamepad1.dpad_right) {
                speedLimiter = 1.65;
            }

            if(gamepad1.left_bumper)
            {
                gamepad1.rumble(200);
            }
             if(gamepad2.b)
            {
                Left.setPower(1);
                Right.setPower(1);
                Launcher.setPower(gamepad2.left_trigger);
            }



            double max;



            // Combine the joystick requests for each axis-motion to determine each wheel's power.
            // Set up a variable for each drive wheel to save the power level for telemetry.
            double leftFrontPower = axial + lateral + yaw;
            double rightFrontPower = axial - lateral - yaw;
            double leftBackPower = axial - lateral + yaw;
            double rightBackPower = axial + lateral - yaw;

            // Normalize the values so no wheel power exceeds 100%
            // This ensures that the robot maintains the desired motion.
            max = Math.max(Math.abs(leftFrontPower), Math.abs(rightFrontPower));
            max = Math.max(max, Math.abs(leftBackPower));
            max = Math.max(max, Math.abs(rightBackPower));

            if (max > 1.0) {
                leftFrontPower /= max;
                rightFrontPower /= max;
                leftBackPower /= max;
                rightBackPower /= max;
            }

            leftFrontPower /= speedLimiter;
            rightFrontPower /= speedLimiter;
            leftBackPower /= speedLimiter;
            rightBackPower /= speedLimiter;

            // Send calculated power to wheels
            FL.setPower(leftFrontPower);
            FR.setPower(rightFrontPower);
            BL.setPower(leftBackPower);
            BR.setPower(rightBackPower);



            // Show the elapsed game time and wheel power.
            telemetry.addData("Status", "Run Time: " + runtime.toString());
            telemetry.addData("Front left/Right", "%4.2f, %4.2f", leftFrontPower, rightFrontPower);
            telemetry.addData("Back  left/Right", "%4.2f, %4.2f", leftBackPower, rightBackPower);
            telemetry.addData("Current speedLimiter: ", speedLimiter);
            telemetry.addData("Open/Close", check);
            telemetry.update();
        }



    }

























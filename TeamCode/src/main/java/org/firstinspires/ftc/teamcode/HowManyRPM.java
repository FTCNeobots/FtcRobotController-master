package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;


@TeleOp(name = "HowManyRPM")
public class HowManyRPM extends LinearOpMode {
    private DcMotor swingMotor;
    private int countPerRevolution = 28;
    private int a;
    private int b;
    private int c;
    private int divisionFactor = 100;

    @Override
    public void runOpMode() throws InterruptedException {

        swingMotor = hardwareMap.dcMotor.get("swing");

        waitForStart();

        while(opModeIsActive()){
            if(!gamepad1.a){
                swingMotor.setPower(-1);
                while(!gamepad1.a && opModeIsActive()){
                    a = swingMotor.getCurrentPosition();
                    sleep(1000/divisionFactor);
                    b = swingMotor.getCurrentPosition();
                    c = (b - a)/28 * 60 * divisionFactor;

                    telemetry.addData("RPM: ", c);
                    telemetry.update();

                }
            }else if(gamepad1.b){
                swingMotor.setPower(-1);
                while(gamepad1.a){
                    a = swingMotor.getCurrentPosition();
                    sleep(1000);
                    b = swingMotor.getCurrentPosition();
                    c = (b - a)/28 * 60;
                    telemetry.addData("RPM: ", c);
                    telemetry.update();

                }
            }else{
                swingMotor.setPower(0);
            }





        }

    }


}

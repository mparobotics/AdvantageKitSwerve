package frc.robot.subsystems.fclaw;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkMax;

public class FClaw {
    private final SparkBase FClawMotor;
    private final RelativeEncoder FClawEncoder;

    public FClaw() {
        FClawMotor = new SparkMax(0,MotorType.kBrushless);
        FClawEncoder = FClawMotor.getEncoder();
        var config = new SparkMaxConfig();
        config.idleMode(IdleMode.kBrake).voltageCompensation(12.0);
    }
}

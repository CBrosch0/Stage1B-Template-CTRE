package first.robot.mechanisms;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.framework.RobotBase;
import org.wpilib.hardware.bus.CANPort;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.hardware.TalonFX;

import first.robot.simulation.SingleFlywheelSim;

public class IntakeLauncher implements Mechanism {
    private final TalonFX motor = new TalonFX(4, new CANBus(CANPort.CAN_S0));
    private final SingleFlywheelSim sim = SingleFlywheelSim.forIntakeLauncher(motor);

    /***************
     * Constructor
     ***************/
    public IntakeLauncher(){
        setDefaultCommand(idle());
    }

    /***************
     * Periodic
     ***************/
    public void periodic(){
        if(RobotBase.isSimulation()){
            sim.periodic();
        }
    }


    /***************
     * Commands
     ***************/
    public Command shoot() {
        return run(coroutine -> {
            motor.setThrottle(.9);
        }).named("shoot");
    }
    
    public Command intake() {
        return run(coroutine -> {
            motor.setThrottle(.8);
        }).named("intake");
    }
    
    public Command outtake() {
        return run(coroutine -> {
            motor.setThrottle(-.8);
        }).named("outtake");
    }
    
    public Command idle() {
        return run(coroutine -> {
            motor.setThrottle(0);
        }).named("idle");
    }
}

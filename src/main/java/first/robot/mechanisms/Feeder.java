package first.robot.mechanisms;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.framework.RobotBase;
import org.wpilib.hardware.bus.CANPort;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.hardware.TalonFX;

import first.robot.simulation.SingleFlywheelSim;

public class Feeder implements Mechanism {
    private final TalonFX motor = new TalonFX(5, new CANBus(CANPort.CAN_S0));
    private final SingleFlywheelSim sim = SingleFlywheelSim.forFeeder(motor);

    /***************
     * Constructor
     ***************/
    public Feeder() {
        setDefaultCommand(idle());
    }

    /***************
     * Periodic
     ***************/

    public void periodic() { // Update the simulation
        if (RobotBase.isSimulation()) {
            sim.periodic();
        }
    }

    /***************
     * Commands
     ***************/
    public Command Feed() {
        return run(coroutine -> {
            while (true) {
                motor.setThrottle(.75);
                coroutine.yield();
            }
        })
                .named("feed");
    }

    public Command Intake() {
        return run(coroutine -> {
            while (true) {
                motor.setThrottle((1));
                coroutine.yield();
            }
        }).named("intake");
    }

    public Command Outtake() {
        return run(coroutine -> {
            while (true) {
                motor.setThrottle(-1);
                coroutine.yield();
            }
        }).named("outtake");
    }

    public Command Idle() {
        return run(coroutine -> {
            while (true) {
                motor.setThrottle(0);
                coroutine.yield();
            }
        }).named("idle");
    }
}
